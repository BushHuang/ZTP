package org.apache.commons.compress.archivers.tar;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.commons.compress.archivers.ArchiveEntry;
import org.apache.commons.compress.archivers.ArchiveInputStream;
import org.apache.commons.compress.archivers.zip.ZipEncoding;
import org.apache.commons.compress.archivers.zip.ZipEncodingHelper;
import org.apache.commons.compress.utils.ArchiveUtils;
import org.apache.commons.compress.utils.BoundedInputStream;
import org.apache.commons.compress.utils.IOUtils;

public class TarArchiveInputStream extends ArchiveInputStream {
    private static final int SMALL_BUFFER_SIZE = 256;
    private final int blockSize;
    private TarArchiveEntry currEntry;
    private int currentSparseInputStreamIndex;
    final String encoding;
    private long entryOffset;
    private long entrySize;
    private Map<String, String> globalPaxHeaders;
    private final List<TarArchiveStructSparse> globalSparseHeaders;
    private boolean hasHitEOF;
    private final InputStream inputStream;
    private final boolean lenient;
    private final int recordSize;
    private final byte[] smallBuf;
    private List<InputStream> sparseInputStreams;
    private final ZipEncoding zipEncoding;

    private static class TarArchiveSparseZeroInputStream extends InputStream {
        private TarArchiveSparseZeroInputStream() {
        }

        @Override
        public int read() throws IOException {
            return 0;
        }

        @Override
        public long skip(long j) {
            return j;
        }
    }

    public TarArchiveInputStream(InputStream inputStream) {
        this(inputStream, 10240, 512);
    }

    public TarArchiveInputStream(InputStream inputStream, int i) {
        this(inputStream, i, 512);
    }

    public TarArchiveInputStream(InputStream inputStream, int i, int i2) {
        this(inputStream, i, i2, null);
    }

    public TarArchiveInputStream(InputStream inputStream, int i, int i2, String str) {
        this(inputStream, i, i2, str, false);
    }

    public TarArchiveInputStream(InputStream inputStream, int i, int i2, String str, boolean z) {
        this.smallBuf = new byte[256];
        this.globalPaxHeaders = new HashMap();
        this.globalSparseHeaders = new ArrayList();
        this.inputStream = inputStream;
        this.hasHitEOF = false;
        this.encoding = str;
        this.zipEncoding = ZipEncodingHelper.getZipEncoding(str);
        this.recordSize = i2;
        this.blockSize = i;
        this.lenient = z;
    }

    public TarArchiveInputStream(InputStream inputStream, int i, String str) {
        this(inputStream, i, 512, str);
    }

    public TarArchiveInputStream(InputStream inputStream, String str) {
        this(inputStream, 10240, 512, str);
    }

    public TarArchiveInputStream(InputStream inputStream, boolean z) {
        this(inputStream, 10240, 512, null, z);
    }

    private void applyPaxHeadersToCurrentEntry(Map<String, String> map, List<TarArchiveStructSparse> list) {
        this.currEntry.updateEntryFromPaxHeaders(map);
        this.currEntry.setSparseHeaders(list);
    }

    private void buildSparseInputStreams() throws IOException {
        this.currentSparseInputStreamIndex = -1;
        this.sparseInputStreams = new ArrayList();
        List<TarArchiveStructSparse> sparseHeaders = this.currEntry.getSparseHeaders();
        if (sparseHeaders != null && sparseHeaders.size() > 1) {
            Collections.sort(sparseHeaders, new Comparator<TarArchiveStructSparse>() {
                @Override
                public int compare(TarArchiveStructSparse tarArchiveStructSparse, TarArchiveStructSparse tarArchiveStructSparse2) {
                    return Long.valueOf(tarArchiveStructSparse.getOffset()).compareTo(Long.valueOf(tarArchiveStructSparse2.getOffset()));
                }
            });
        }
        if (sparseHeaders != null) {
            TarArchiveSparseZeroInputStream tarArchiveSparseZeroInputStream = new TarArchiveSparseZeroInputStream();
            long offset = 0;
            for (TarArchiveStructSparse tarArchiveStructSparse : sparseHeaders) {
                if (tarArchiveStructSparse.getOffset() == 0 && tarArchiveStructSparse.getNumbytes() == 0) {
                    break;
                }
                if (tarArchiveStructSparse.getOffset() - offset < 0) {
                    throw new IOException("Corrupted struct sparse detected");
                }
                if (tarArchiveStructSparse.getOffset() - offset > 0) {
                    this.sparseInputStreams.add(new BoundedInputStream(tarArchiveSparseZeroInputStream, tarArchiveStructSparse.getOffset() - offset));
                }
                if (tarArchiveStructSparse.getNumbytes() > 0) {
                    this.sparseInputStreams.add(new BoundedInputStream(this.inputStream, tarArchiveStructSparse.getNumbytes()));
                }
                offset = tarArchiveStructSparse.getOffset() + tarArchiveStructSparse.getNumbytes();
            }
        }
        if (this.sparseInputStreams.size() > 0) {
            this.currentSparseInputStreamIndex = 0;
        }
    }

    private void consumeRemainderOfLastBlock() throws IOException {
        long bytesRead = getBytesRead();
        int i = this.blockSize;
        long j = bytesRead % i;
        if (j > 0) {
            count(IOUtils.skip(this.inputStream, i - j));
        }
    }

    private byte[] getRecord() throws IOException {
        byte[] record = readRecord();
        setAtEOF(isEOFRecord(record));
        if (!isAtEOF() || record == null) {
            return record;
        }
        tryToConsumeSecondEOFRecord();
        consumeRemainderOfLastBlock();
        return null;
    }

    private boolean isDirectory() {
        TarArchiveEntry tarArchiveEntry = this.currEntry;
        return tarArchiveEntry != null && tarArchiveEntry.isDirectory();
    }

    public static boolean matches(byte[] bArr, int i) {
        if (i < 265) {
            return false;
        }
        if (ArchiveUtils.matchAsciiBuffer("ustar\u0000", bArr, 257, 6) && ArchiveUtils.matchAsciiBuffer("00", bArr, 263, 2)) {
            return true;
        }
        if (ArchiveUtils.matchAsciiBuffer("ustar ", bArr, 257, 6) && (ArchiveUtils.matchAsciiBuffer(" \u0000", bArr, 263, 2) || ArchiveUtils.matchAsciiBuffer("0\u0000", bArr, 263, 2))) {
            return true;
        }
        return ArchiveUtils.matchAsciiBuffer("ustar\u0000", bArr, 257, 6) && ArchiveUtils.matchAsciiBuffer("\u0000\u0000", bArr, 263, 2);
    }

    private List<TarArchiveStructSparse> parsePAX01SparseHeaders(String str) throws IOException {
        ArrayList arrayList = new ArrayList();
        String[] strArrSplit = str.split(",");
        for (int i = 0; i < strArrSplit.length; i += 2) {
            arrayList.add(new TarArchiveStructSparse(Long.parseLong(strArrSplit[i]), Long.parseLong(strArrSplit[i + 1])));
        }
        return arrayList;
    }

    private List<TarArchiveStructSparse> parsePAX1XSparseHeaders() throws IOException {
        ArrayList arrayList = new ArrayList();
        long[] lineOfNumberForPax1X = readLineOfNumberForPax1X(this.inputStream);
        long j = lineOfNumberForPax1X[0];
        long j2 = lineOfNumberForPax1X[1] + 0;
        while (true) {
            long j3 = j - 1;
            if (j <= 0) {
                int i = this.recordSize;
                IOUtils.skip(this.inputStream, i - (j2 % i));
                return arrayList;
            }
            long[] lineOfNumberForPax1X2 = readLineOfNumberForPax1X(this.inputStream);
            long j4 = lineOfNumberForPax1X2[0];
            long j5 = j2 + lineOfNumberForPax1X2[1];
            long[] lineOfNumberForPax1X3 = readLineOfNumberForPax1X(this.inputStream);
            long j6 = lineOfNumberForPax1X3[0];
            j2 = j5 + lineOfNumberForPax1X3[1];
            arrayList.add(new TarArchiveStructSparse(j4, j6));
            j = j3;
        }
    }

    private void paxHeaders() throws IOException, NumberFormatException {
        List<TarArchiveStructSparse> arrayList = new ArrayList<>();
        Map<String, String> paxHeaders = parsePaxHeaders(this, arrayList);
        if (paxHeaders.containsKey("GNU.sparse.map")) {
            arrayList = parsePAX01SparseHeaders(paxHeaders.get("GNU.sparse.map"));
        }
        getNextEntry();
        applyPaxHeadersToCurrentEntry(paxHeaders, arrayList);
        if (this.currEntry.isPaxGNU1XSparse()) {
            this.currEntry.setSparseHeaders(parsePAX1XSparseHeaders());
        }
        buildSparseInputStreams();
    }

    private void readGlobalPaxHeaders() throws IOException {
        this.globalPaxHeaders = parsePaxHeaders(this, this.globalSparseHeaders);
        getNextEntry();
    }

    private long[] readLineOfNumberForPax1X(InputStream inputStream) throws IOException {
        long j = 0;
        long j2 = 0;
        while (true) {
            int i = inputStream.read();
            if (i == 10) {
                return new long[]{j2, j + 1};
            }
            j++;
            if (i == -1) {
                throw new IOException("Unexpected EOF when reading parse information of 1.X PAX format");
            }
            j2 = (j2 * 10) + (i - 48);
        }
    }

    private void readOldGNUSparse() throws IOException {
        if (this.currEntry.isExtended()) {
            while (true) {
                byte[] record = getRecord();
                if (record == null) {
                    this.currEntry = null;
                    break;
                }
                TarArchiveSparseEntry tarArchiveSparseEntry = new TarArchiveSparseEntry(record);
                this.currEntry.getSparseHeaders().addAll(tarArchiveSparseEntry.getSparseHeaders());
                if (!tarArchiveSparseEntry.isExtended()) {
                    break;
                }
            }
        }
        buildSparseInputStreams();
    }

    private int readSparse(byte[] bArr, int i, int i2) throws IOException {
        List<InputStream> list = this.sparseInputStreams;
        if (list == null || list.size() == 0) {
            return this.inputStream.read(bArr, i, i2);
        }
        if (this.currentSparseInputStreamIndex >= this.sparseInputStreams.size()) {
            return -1;
        }
        int i3 = this.sparseInputStreams.get(this.currentSparseInputStreamIndex).read(bArr, i, i2);
        if (this.currentSparseInputStreamIndex == this.sparseInputStreams.size() - 1) {
            return i3;
        }
        if (i3 == -1) {
            this.currentSparseInputStreamIndex++;
            return readSparse(bArr, i, i2);
        }
        if (i3 >= i2) {
            return i3;
        }
        this.currentSparseInputStreamIndex++;
        int sparse = readSparse(bArr, i + i3, i2 - i3);
        return sparse == -1 ? i3 : i3 + sparse;
    }

    private void skipRecordPadding() throws IOException {
        if (isDirectory()) {
            return;
        }
        long j = this.entrySize;
        if (j > 0) {
            int i = this.recordSize;
            if (j % i != 0) {
                count(IOUtils.skip(this.inputStream, (((j / i) + 1) * i) - j));
            }
        }
    }

    private long skipSparse(long j) throws IOException {
        List<InputStream> list = this.sparseInputStreams;
        if (list == null || list.size() == 0) {
            return this.inputStream.skip(j);
        }
        long jSkip = 0;
        while (jSkip < j && this.currentSparseInputStreamIndex < this.sparseInputStreams.size()) {
            jSkip += this.sparseInputStreams.get(this.currentSparseInputStreamIndex).skip(j - jSkip);
            if (jSkip < j) {
                this.currentSparseInputStreamIndex++;
            }
        }
        return jSkip;
    }

    private void tryToConsumeSecondEOFRecord() throws IOException {
        boolean zMarkSupported = this.inputStream.markSupported();
        if (zMarkSupported) {
            this.inputStream.mark(this.recordSize);
        }
        try {
            if ((!isEOFRecord(readRecord())) && zMarkSupported) {
            }
        } finally {
            if (zMarkSupported) {
                pushedBackBytes(this.recordSize);
                this.inputStream.reset();
            }
        }
    }

    @Override
    public int available() throws IOException {
        if (isDirectory()) {
            return 0;
        }
        if (this.currEntry.getRealSize() - this.entryOffset > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) (this.currEntry.getRealSize() - this.entryOffset);
    }

    @Override
    public boolean canReadEntryData(ArchiveEntry archiveEntry) {
        if (archiveEntry instanceof TarArchiveEntry) {
            return !((TarArchiveEntry) archiveEntry).isSparse();
        }
        return false;
    }

    @Override
    public void close() throws IOException {
        List<InputStream> list = this.sparseInputStreams;
        if (list != null) {
            Iterator<InputStream> it = list.iterator();
            while (it.hasNext()) {
                it.next().close();
            }
        }
        this.inputStream.close();
    }

    public TarArchiveEntry getCurrentEntry() {
        return this.currEntry;
    }

    protected byte[] getLongNameData() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int i = read(this.smallBuf);
            if (i < 0) {
                break;
            }
            byteArrayOutputStream.write(this.smallBuf, 0, i);
        }
        getNextEntry();
        if (this.currEntry == null) {
            return null;
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        int length = byteArray.length;
        while (length > 0 && byteArray[length - 1] == 0) {
            length--;
        }
        if (length == byteArray.length) {
            return byteArray;
        }
        byte[] bArr = new byte[length];
        System.arraycopy(byteArray, 0, bArr, 0, length);
        return bArr;
    }

    @Override
    public ArchiveEntry getNextEntry() throws IOException {
        return getNextTarEntry();
    }

    public TarArchiveEntry getNextTarEntry() throws IOException, NumberFormatException {
        if (isAtEOF()) {
            return null;
        }
        if (this.currEntry != null) {
            IOUtils.skip(this, Long.MAX_VALUE);
            skipRecordPadding();
        }
        byte[] record = getRecord();
        if (record == null) {
            this.currEntry = null;
            return null;
        }
        try {
            TarArchiveEntry tarArchiveEntry = new TarArchiveEntry(record, this.zipEncoding, this.lenient);
            this.currEntry = tarArchiveEntry;
            this.entryOffset = 0L;
            this.entrySize = tarArchiveEntry.getSize();
            if (this.currEntry.isGNULongLinkEntry()) {
                byte[] longNameData = getLongNameData();
                if (longNameData == null) {
                    return null;
                }
                this.currEntry.setLinkName(this.zipEncoding.decode(longNameData));
            }
            if (this.currEntry.isGNULongNameEntry()) {
                byte[] longNameData2 = getLongNameData();
                if (longNameData2 == null) {
                    return null;
                }
                this.currEntry.setName(this.zipEncoding.decode(longNameData2));
            }
            if (this.currEntry.isGlobalPaxHeader()) {
                readGlobalPaxHeaders();
            }
            if (this.currEntry.isPaxHeader()) {
                paxHeaders();
            } else if (!this.globalPaxHeaders.isEmpty()) {
                applyPaxHeadersToCurrentEntry(this.globalPaxHeaders, this.globalSparseHeaders);
            }
            if (this.currEntry.isOldGNUSparse()) {
                readOldGNUSparse();
            }
            this.entrySize = this.currEntry.getSize();
            return this.currEntry;
        } catch (IllegalArgumentException e) {
            throw new IOException("Error detected parsing the header", e);
        }
    }

    public int getRecordSize() {
        return this.recordSize;
    }

    protected final boolean isAtEOF() {
        return this.hasHitEOF;
    }

    protected boolean isEOFRecord(byte[] bArr) {
        return bArr == null || ArchiveUtils.isArrayZero(bArr, this.recordSize);
    }

    @Override
    public synchronized void mark(int i) {
    }

    @Override
    public boolean markSupported() {
        return false;
    }

    Map<String, String> parsePaxHeaders(InputStream inputStream, List<TarArchiveStructSparse> list) throws IOException, NumberFormatException {
        int i;
        HashMap map = new HashMap(this.globalPaxHeaders);
        Long lValueOf = null;
        do {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                i = inputStream.read();
                if (i == -1) {
                    break;
                }
                i2++;
                if (i == 10) {
                    break;
                }
                if (i == 32) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    while (true) {
                        int i4 = inputStream.read();
                        if (i4 == -1) {
                            break;
                        }
                        i2++;
                        if (i4 == 61) {
                            String string = byteArrayOutputStream.toString("UTF-8");
                            int i5 = i3 - i2;
                            if (i5 == 1) {
                                map.remove(string);
                            } else {
                                byte[] bArr = new byte[i5];
                                int fully = IOUtils.readFully(inputStream, bArr);
                                if (fully != i5) {
                                    throw new IOException("Failed to read Paxheader. Expected " + i5 + " bytes, read " + fully);
                                }
                                String str = new String(bArr, 0, i5 - 1, "UTF-8");
                                map.put(string, str);
                                if (string.equals("GNU.sparse.offset")) {
                                    if (lValueOf != null) {
                                        list.add(new TarArchiveStructSparse(lValueOf.longValue(), 0L));
                                    }
                                    lValueOf = Long.valueOf(str);
                                }
                                if (string.equals("GNU.sparse.numbytes")) {
                                    if (lValueOf == null) {
                                        throw new IOException("Failed to read Paxheader.GNU.sparse.offset is expected before GNU.sparse.numbytes shows up.");
                                    }
                                    list.add(new TarArchiveStructSparse(lValueOf.longValue(), Long.parseLong(str)));
                                    lValueOf = null;
                                }
                            }
                        } else {
                            byteArrayOutputStream.write((byte) i4);
                        }
                    }
                } else {
                    i3 = (i3 * 10) + (i - 48);
                }
            }
        } while (i != -1);
        if (lValueOf != null) {
            list.add(new TarArchiveStructSparse(lValueOf.longValue(), 0L));
        }
        return map;
    }

    @Override
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        if (isAtEOF() || isDirectory()) {
            return -1;
        }
        TarArchiveEntry tarArchiveEntry = this.currEntry;
        if (tarArchiveEntry == null) {
            throw new IllegalStateException("No current tar entry");
        }
        if (tarArchiveEntry.isSparse()) {
            if (this.entryOffset >= this.currEntry.getRealSize()) {
                return -1;
            }
        } else if (this.entryOffset >= this.entrySize) {
            return -1;
        }
        int iMin = Math.min(i2, available());
        int sparse = this.currEntry.isSparse() ? readSparse(bArr, i, iMin) : this.inputStream.read(bArr, i, iMin);
        if (sparse != -1) {
            count(sparse);
            this.entryOffset += sparse;
        } else {
            if (iMin > 0) {
                throw new IOException("Truncated TAR archive");
            }
            setAtEOF(true);
        }
        return sparse;
    }

    protected byte[] readRecord() throws IOException {
        byte[] bArr = new byte[this.recordSize];
        int fully = IOUtils.readFully(this.inputStream, bArr);
        count(fully);
        if (fully != this.recordSize) {
            return null;
        }
        return bArr;
    }

    @Override
    public synchronized void reset() {
    }

    protected final void setAtEOF(boolean z) {
        this.hasHitEOF = z;
    }

    protected final void setCurrentEntry(TarArchiveEntry tarArchiveEntry) {
        this.currEntry = tarArchiveEntry;
    }

    @Override
    public long skip(long j) throws IOException {
        if (j <= 0 || isDirectory()) {
            return 0L;
        }
        long realSize = this.currEntry.getRealSize() - this.entryOffset;
        long jSkip = !this.currEntry.isSparse() ? IOUtils.skip(this.inputStream, Math.min(j, realSize)) : skipSparse(Math.min(j, realSize));
        count(jSkip);
        this.entryOffset += jSkip;
        return jSkip;
    }
}
