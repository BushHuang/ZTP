package org.apache.commons.compress.archivers.sevenz;

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.CharBuffer;
import java.nio.channels.SeekableByteChannel;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.EnumSet;
import java.util.LinkedList;
import java.util.zip.CRC32;
import org.apache.commons.compress.utils.BoundedInputStream;
import org.apache.commons.compress.utils.CRC32VerifyingInputStream;
import org.apache.commons.compress.utils.IOUtils;
import org.apache.commons.compress.utils.InputStreamStatistics;

public class SevenZFile implements Closeable {
    private static final String DEFAULT_FILE_NAME = "unknown archive";
    static final int SIGNATURE_HEADER_SIZE = 32;
    private final Archive archive;
    private SeekableByteChannel channel;
    private long compressedBytesReadFromCurrentEntry;
    private int currentEntryIndex;
    private int currentFolderIndex;
    private InputStream currentFolderInputStream;
    private final ArrayList<InputStream> deferredBlockStreams;
    private final String fileName;
    private final SevenZFileOptions options;
    private byte[] password;
    private long uncompressedBytesReadFromCurrentEntry;
    static final byte[] sevenZSignature = {55, 122, -68, -81, 39, 28};
    private static final CharsetEncoder PASSWORD_ENCODER = StandardCharsets.UTF_16LE.newEncoder();

    public SevenZFile(File file) throws IOException {
        this(file, SevenZFileOptions.DEFAULT);
    }

    public SevenZFile(File file, SevenZFileOptions sevenZFileOptions) throws IOException {
        this(file, (char[]) null, sevenZFileOptions);
    }

    @Deprecated
    public SevenZFile(File file, byte[] bArr) throws IOException {
        this(Files.newByteChannel(file.toPath(), EnumSet.of(StandardOpenOption.READ), new FileAttribute[0]), file.getAbsolutePath(), bArr, true, SevenZFileOptions.DEFAULT);
    }

    public SevenZFile(File file, char[] cArr) throws IOException {
        this(file, cArr, SevenZFileOptions.DEFAULT);
    }

    public SevenZFile(File file, char[] cArr, SevenZFileOptions sevenZFileOptions) throws IOException {
        this(Files.newByteChannel(file.toPath(), EnumSet.of(StandardOpenOption.READ), new FileAttribute[0]), file.getAbsolutePath(), utf16Decode(cArr), true, sevenZFileOptions);
    }

    public SevenZFile(SeekableByteChannel seekableByteChannel) throws IOException {
        this(seekableByteChannel, SevenZFileOptions.DEFAULT);
    }

    public SevenZFile(SeekableByteChannel seekableByteChannel, String str) throws IOException {
        this(seekableByteChannel, str, SevenZFileOptions.DEFAULT);
    }

    public SevenZFile(SeekableByteChannel seekableByteChannel, String str, SevenZFileOptions sevenZFileOptions) throws IOException {
        this(seekableByteChannel, str, null, false, sevenZFileOptions);
    }

    @Deprecated
    public SevenZFile(SeekableByteChannel seekableByteChannel, String str, byte[] bArr) throws IOException {
        this(seekableByteChannel, str, bArr, false, SevenZFileOptions.DEFAULT);
    }

    private SevenZFile(SeekableByteChannel seekableByteChannel, String str, byte[] bArr, boolean z, SevenZFileOptions sevenZFileOptions) throws IOException {
        this.currentEntryIndex = -1;
        this.currentFolderIndex = -1;
        this.currentFolderInputStream = null;
        this.deferredBlockStreams = new ArrayList<>();
        this.channel = seekableByteChannel;
        this.fileName = str;
        this.options = sevenZFileOptions;
        try {
            this.archive = readHeaders(bArr);
            if (bArr != null) {
                this.password = Arrays.copyOf(bArr, bArr.length);
            } else {
                this.password = null;
            }
        } catch (Throwable th) {
            if (z) {
                this.channel.close();
            }
            throw th;
        }
    }

    public SevenZFile(SeekableByteChannel seekableByteChannel, String str, char[] cArr) throws IOException {
        this(seekableByteChannel, str, cArr, SevenZFileOptions.DEFAULT);
    }

    public SevenZFile(SeekableByteChannel seekableByteChannel, String str, char[] cArr, SevenZFileOptions sevenZFileOptions) throws IOException {
        this(seekableByteChannel, str, utf16Decode(cArr), false, sevenZFileOptions);
    }

    public SevenZFile(SeekableByteChannel seekableByteChannel, SevenZFileOptions sevenZFileOptions) throws IOException {
        this(seekableByteChannel, "unknown archive", (char[]) null, sevenZFileOptions);
    }

    @Deprecated
    public SevenZFile(SeekableByteChannel seekableByteChannel, byte[] bArr) throws IOException {
        this(seekableByteChannel, "unknown archive", bArr);
    }

    public SevenZFile(SeekableByteChannel seekableByteChannel, char[] cArr) throws IOException {
        this(seekableByteChannel, cArr, SevenZFileOptions.DEFAULT);
    }

    public SevenZFile(SeekableByteChannel seekableByteChannel, char[] cArr, SevenZFileOptions sevenZFileOptions) throws IOException {
        this(seekableByteChannel, "unknown archive", cArr, sevenZFileOptions);
    }

    private static void assertFitsIntoInt(String str, long j) throws IOException {
        if (j <= 2147483647L) {
            return;
        }
        throw new IOException("Cannot handle " + str + j);
    }

    private InputStream buildDecoderStack(Folder folder, long j, int i, SevenZArchiveEntry sevenZArchiveEntry) throws IOException {
        this.channel.position(j);
        FilterInputStream filterInputStream = new FilterInputStream(new BufferedInputStream(new BoundedSeekableByteChannelInputStream(this.channel, this.archive.packSizes[i]))) {
            private void count(int i2) {
                SevenZFile.this.compressedBytesReadFromCurrentEntry += i2;
            }

            @Override
            public int read() throws IOException {
                int i2 = this.in.read();
                if (i2 >= 0) {
                    count(1);
                }
                return i2;
            }

            @Override
            public int read(byte[] bArr) throws IOException {
                return read(bArr, 0, bArr.length);
            }

            @Override
            public int read(byte[] bArr, int i2, int i3) throws IOException {
                if (i3 == 0) {
                    return 0;
                }
                int i4 = this.in.read(bArr, i2, i3);
                if (i4 >= 0) {
                    count(i4);
                }
                return i4;
            }
        };
        LinkedList linkedList = new LinkedList();
        InputStream inputStreamAddDecoder = filterInputStream;
        for (Coder coder : folder.getOrderedCoders()) {
            if (coder.numInStreams != 1 || coder.numOutStreams != 1) {
                throw new IOException("Multi input/output stream coders are not yet supported");
            }
            SevenZMethod sevenZMethodById = SevenZMethod.byId(coder.decompressionMethodId);
            inputStreamAddDecoder = Coders.addDecoder(this.fileName, inputStreamAddDecoder, folder.getUnpackSizeForCoder(coder), coder, this.password, this.options.getMaxMemoryLimitInKb());
            linkedList.addFirst(new SevenZMethodConfiguration(sevenZMethodById, Coders.findByMethod(sevenZMethodById).getOptionsFromCoder(coder, inputStreamAddDecoder)));
        }
        sevenZArchiveEntry.setContentMethods(linkedList);
        return folder.hasCrc ? new CRC32VerifyingInputStream(inputStreamAddDecoder, folder.getUnpackSize(), folder.crc) : inputStreamAddDecoder;
    }

    private void buildDecodingStream(int i) throws IOException {
        if (this.archive.streamMap == null) {
            throw new IOException("Archive doesn't contain stream information to read entries");
        }
        int i2 = this.archive.streamMap.fileFolderIndex[i];
        if (i2 < 0) {
            this.deferredBlockStreams.clear();
            return;
        }
        SevenZArchiveEntry sevenZArchiveEntry = this.archive.files[i];
        boolean z = false;
        Folder folder = this.archive.folders[i2];
        int i3 = this.archive.streamMap.folderFirstPackStreamIndex[i2];
        long j = this.archive.packPos + 32 + this.archive.streamMap.packStreamOffsets[i3];
        if (this.currentFolderIndex == i2) {
            sevenZArchiveEntry.setContentMethods(this.archive.files[i - 1].getContentMethods());
            if (this.currentEntryIndex != i && sevenZArchiveEntry.getContentMethods() == null) {
                sevenZArchiveEntry.setContentMethods(this.archive.files[this.archive.streamMap.folderFirstFileIndex[i2]].getContentMethods());
            }
            z = true;
        } else {
            this.currentFolderIndex = i2;
            this.deferredBlockStreams.clear();
            InputStream inputStream = this.currentFolderInputStream;
            if (inputStream != null) {
                inputStream.close();
                this.currentFolderInputStream = null;
            }
            this.currentFolderInputStream = buildDecoderStack(folder, j, i3, sevenZArchiveEntry);
        }
        if (this.currentEntryIndex != i) {
            int i4 = this.archive.streamMap.folderFirstFileIndex[i2];
            if (z) {
                int i5 = this.currentEntryIndex;
                if (i5 < i) {
                    i4 = i5 + 1;
                } else {
                    this.deferredBlockStreams.clear();
                    this.channel.position(j);
                }
            }
            while (i4 < i) {
                SevenZArchiveEntry sevenZArchiveEntry2 = this.archive.files[i4];
                InputStream boundedInputStream = new BoundedInputStream(this.currentFolderInputStream, sevenZArchiveEntry2.getSize());
                if (sevenZArchiveEntry2.getHasCrc()) {
                    boundedInputStream = new CRC32VerifyingInputStream(boundedInputStream, sevenZArchiveEntry2.getSize(), sevenZArchiveEntry2.getCrcValue());
                }
                this.deferredBlockStreams.add(boundedInputStream);
                sevenZArchiveEntry2.setContentMethods(sevenZArchiveEntry.getContentMethods());
                i4++;
            }
        }
        InputStream boundedInputStream2 = new BoundedInputStream(this.currentFolderInputStream, sevenZArchiveEntry.getSize());
        if (sevenZArchiveEntry.getHasCrc()) {
            boundedInputStream2 = new CRC32VerifyingInputStream(boundedInputStream2, sevenZArchiveEntry.getSize(), sevenZArchiveEntry.getCrcValue());
        }
        this.deferredBlockStreams.add(boundedInputStream2);
    }

    private void calculateStreamMap(Archive archive) throws IOException {
        StreamMap streamMap = new StreamMap();
        int length = archive.folders != null ? archive.folders.length : 0;
        streamMap.folderFirstPackStreamIndex = new int[length];
        int length2 = 0;
        for (int i = 0; i < length; i++) {
            streamMap.folderFirstPackStreamIndex[i] = length2;
            length2 += archive.folders[i].packedStreams.length;
        }
        long j = 0;
        int length3 = archive.packSizes != null ? archive.packSizes.length : 0;
        streamMap.packStreamOffsets = new long[length3];
        for (int i2 = 0; i2 < length3; i2++) {
            streamMap.packStreamOffsets[i2] = j;
            j += archive.packSizes[i2];
        }
        streamMap.folderFirstFileIndex = new int[length];
        streamMap.fileFolderIndex = new int[archive.files.length];
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < archive.files.length; i5++) {
            if (archive.files[i5].hasStream() || i3 != 0) {
                if (i3 == 0) {
                    while (i4 < archive.folders.length) {
                        streamMap.folderFirstFileIndex[i4] = i5;
                        if (archive.folders[i4].numUnpackSubStreams > 0) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                    if (i4 >= archive.folders.length) {
                        throw new IOException("Too few folders in archive");
                    }
                }
                streamMap.fileFolderIndex[i5] = i4;
                if (archive.files[i5].hasStream() && (i3 = i3 + 1) >= archive.folders[i4].numUnpackSubStreams) {
                    i4++;
                    i3 = 0;
                }
            } else {
                streamMap.fileFolderIndex[i5] = -1;
            }
        }
        archive.streamMap = streamMap;
    }

    private InputStream getCurrentStream() throws IOException {
        if (this.archive.files[this.currentEntryIndex].getSize() == 0) {
            return new ByteArrayInputStream(new byte[0]);
        }
        if (this.deferredBlockStreams.isEmpty()) {
            throw new IllegalStateException("No current 7z entry (call getNextEntry() first).");
        }
        while (this.deferredBlockStreams.size() > 1) {
            InputStream inputStreamRemove = this.deferredBlockStreams.remove(0);
            try {
                IOUtils.skip(inputStreamRemove, Long.MAX_VALUE);
                if (inputStreamRemove != null) {
                    inputStreamRemove.close();
                }
                this.compressedBytesReadFromCurrentEntry = 0L;
            } finally {
            }
        }
        return this.deferredBlockStreams.get(0);
    }

    private static int getUnsignedByte(ByteBuffer byteBuffer) {
        return byteBuffer.get() & 255;
    }

    private Archive initializeArchive(StartHeader startHeader, byte[] bArr, boolean z) throws IOException {
        assertFitsIntoInt("nextHeaderSize", startHeader.nextHeaderSize);
        int i = (int) startHeader.nextHeaderSize;
        this.channel.position(startHeader.nextHeaderOffset + 32);
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(i).order(ByteOrder.LITTLE_ENDIAN);
        readFully(byteBufferOrder);
        if (z) {
            CRC32 crc32 = new CRC32();
            crc32.update(byteBufferOrder.array());
            if (startHeader.nextHeaderCrc != crc32.getValue()) {
                throw new IOException("NextHeader CRC mismatch");
            }
        }
        Archive archive = new Archive();
        int unsignedByte = getUnsignedByte(byteBufferOrder);
        if (unsignedByte == 23) {
            byteBufferOrder = readEncodedHeader(byteBufferOrder, archive, bArr);
            archive = new Archive();
            unsignedByte = getUnsignedByte(byteBufferOrder);
        }
        if (unsignedByte != 1) {
            throw new IOException("Broken or unsupported archive: no Header");
        }
        readHeader(byteBufferOrder, archive);
        return archive;
    }

    public static boolean matches(byte[] bArr, int i) {
        if (i < sevenZSignature.length) {
            return false;
        }
        int i2 = 0;
        while (true) {
            byte[] bArr2 = sevenZSignature;
            if (i2 >= bArr2.length) {
                return true;
            }
            if (bArr[i2] != bArr2[i2]) {
                return false;
            }
            i2++;
        }
    }

    private BitSet readAllOrBits(ByteBuffer byteBuffer, int i) throws IOException {
        if (getUnsignedByte(byteBuffer) == 0) {
            return readBits(byteBuffer, i);
        }
        BitSet bitSet = new BitSet(i);
        for (int i2 = 0; i2 < i; i2++) {
            bitSet.set(i2, true);
        }
        return bitSet;
    }

    private void readArchiveProperties(ByteBuffer byteBuffer) throws IOException {
        int unsignedByte = getUnsignedByte(byteBuffer);
        while (unsignedByte != 0) {
            long uint64 = readUint64(byteBuffer);
            assertFitsIntoInt("propertySize", uint64);
            byteBuffer.get(new byte[(int) uint64]);
            unsignedByte = getUnsignedByte(byteBuffer);
        }
    }

    private BitSet readBits(ByteBuffer byteBuffer, int i) throws IOException {
        BitSet bitSet = new BitSet(i);
        int i2 = 0;
        int unsignedByte = 0;
        for (int i3 = 0; i3 < i; i3++) {
            if (i2 == 0) {
                i2 = 128;
                unsignedByte = getUnsignedByte(byteBuffer);
            }
            bitSet.set(i3, (unsignedByte & i2) != 0);
            i2 >>>= 1;
        }
        return bitSet;
    }

    private ByteBuffer readEncodedHeader(ByteBuffer byteBuffer, Archive archive, byte[] bArr) throws IOException {
        readStreamsInfo(byteBuffer, archive);
        Folder folder = archive.folders[0];
        this.channel.position(archive.packPos + 32 + 0);
        BoundedSeekableByteChannelInputStream boundedSeekableByteChannelInputStream = new BoundedSeekableByteChannelInputStream(this.channel, archive.packSizes[0]);
        InputStream cRC32VerifyingInputStream = boundedSeekableByteChannelInputStream;
        for (Coder coder : folder.getOrderedCoders()) {
            if (coder.numInStreams != 1 || coder.numOutStreams != 1) {
                throw new IOException("Multi input/output stream coders are not yet supported");
            }
            cRC32VerifyingInputStream = Coders.addDecoder(this.fileName, cRC32VerifyingInputStream, folder.getUnpackSizeForCoder(coder), coder, bArr, this.options.getMaxMemoryLimitInKb());
        }
        if (folder.hasCrc) {
            cRC32VerifyingInputStream = new CRC32VerifyingInputStream(cRC32VerifyingInputStream, folder.getUnpackSize(), folder.crc);
        }
        assertFitsIntoInt("unpackSize", folder.getUnpackSize());
        byte[] bArr2 = new byte[(int) folder.getUnpackSize()];
        DataInputStream dataInputStream = new DataInputStream(cRC32VerifyingInputStream);
        try {
            dataInputStream.readFully(bArr2);
            dataInputStream.close();
            return ByteBuffer.wrap(bArr2).order(ByteOrder.LITTLE_ENDIAN);
        } finally {
        }
    }

    private void readFilesInfo(ByteBuffer byteBuffer, Archive archive) throws IOException {
        Archive archive2 = archive;
        long uint64 = readUint64(byteBuffer);
        assertFitsIntoInt("numFiles", uint64);
        int i = (int) uint64;
        SevenZArchiveEntry[] sevenZArchiveEntryArr = new SevenZArchiveEntry[i];
        boolean z = false;
        for (int i2 = 0; i2 < i; i2++) {
            sevenZArchiveEntryArr[i2] = new SevenZArchiveEntry();
        }
        BitSet bits = null;
        BitSet bits2 = null;
        BitSet bits3 = null;
        while (true) {
            int unsignedByte = getUnsignedByte(byteBuffer);
            if (unsignedByte == 0) {
                int i3 = 0;
                int i4 = 0;
                for (int i5 = 0; i5 < i; i5++) {
                    sevenZArchiveEntryArr[i5].setHasStream(bits == null || !bits.get(i5));
                    if (!sevenZArchiveEntryArr[i5].hasStream()) {
                        sevenZArchiveEntryArr[i5].setDirectory(bits2 == null || !bits2.get(i3));
                        sevenZArchiveEntryArr[i5].setAntiItem(bits3 != null && bits3.get(i3));
                        sevenZArchiveEntryArr[i5].setHasCrc(z);
                        sevenZArchiveEntryArr[i5].setSize(0L);
                        i3++;
                    } else {
                        if (archive2.subStreamsInfo == null) {
                            throw new IOException("Archive contains file with streams but no subStreamsInfo");
                        }
                        sevenZArchiveEntryArr[i5].setDirectory(z);
                        sevenZArchiveEntryArr[i5].setAntiItem(z);
                        sevenZArchiveEntryArr[i5].setHasCrc(archive2.subStreamsInfo.hasCrc.get(i4));
                        sevenZArchiveEntryArr[i5].setCrcValue(archive2.subStreamsInfo.crcs[i4]);
                        sevenZArchiveEntryArr[i5].setSize(archive2.subStreamsInfo.unpackSizes[i4]);
                        i4++;
                    }
                }
                archive2.files = sevenZArchiveEntryArr;
                calculateStreamMap(archive2);
                return;
            }
            long uint642 = readUint64(byteBuffer);
            switch (unsignedByte) {
                case 14:
                    bits = readBits(byteBuffer, i);
                    break;
                case 15:
                    if (bits == null) {
                        throw new IOException("Header format error: kEmptyStream must appear before kEmptyFile");
                    }
                    bits2 = readBits(byteBuffer, bits.cardinality());
                    break;
                case 16:
                    if (bits == null) {
                        throw new IOException("Header format error: kEmptyStream must appear before kAnti");
                    }
                    bits3 = readBits(byteBuffer, bits.cardinality());
                    break;
                case 17:
                    if (getUnsignedByte(byteBuffer) != 0) {
                        throw new IOException("Not implemented");
                    }
                    long j = uint642 - 1;
                    if ((1 & j) != 0) {
                        throw new IOException("File names length invalid");
                    }
                    assertFitsIntoInt("file names length", j);
                    int i6 = (int) j;
                    byte[] bArr = new byte[i6];
                    byteBuffer.get(bArr);
                    int i7 = 0;
                    int i8 = 0;
                    for (int i9 = 0; i9 < i6; i9 += 2) {
                        if (bArr[i9] == 0 && bArr[i9 + 1] == 0) {
                            sevenZArchiveEntryArr[i8].setName(new String(bArr, i7, i9 - i7, "UTF-16LE"));
                            i7 = i9 + 2;
                            i8++;
                        }
                    }
                    if (i7 != i6 || i8 != i) {
                        break;
                    } else {
                        break;
                    }
                    break;
                case 18:
                    BitSet allOrBits = readAllOrBits(byteBuffer, i);
                    if (getUnsignedByte(byteBuffer) != 0) {
                        throw new IOException("Unimplemented");
                    }
                    for (int i10 = 0; i10 < i; i10++) {
                        sevenZArchiveEntryArr[i10].setHasCreationDate(allOrBits.get(i10));
                        if (sevenZArchiveEntryArr[i10].getHasCreationDate()) {
                            sevenZArchiveEntryArr[i10].setCreationDate(byteBuffer.getLong());
                        }
                    }
                    break;
                case 19:
                    BitSet allOrBits2 = readAllOrBits(byteBuffer, i);
                    if (getUnsignedByte(byteBuffer) != 0) {
                        throw new IOException("Unimplemented");
                    }
                    for (int i11 = 0; i11 < i; i11++) {
                        sevenZArchiveEntryArr[i11].setHasAccessDate(allOrBits2.get(i11));
                        if (sevenZArchiveEntryArr[i11].getHasAccessDate()) {
                            sevenZArchiveEntryArr[i11].setAccessDate(byteBuffer.getLong());
                        }
                    }
                    break;
                case 20:
                    BitSet allOrBits3 = readAllOrBits(byteBuffer, i);
                    if (getUnsignedByte(byteBuffer) != 0) {
                        throw new IOException("Unimplemented");
                    }
                    for (int i12 = 0; i12 < i; i12++) {
                        sevenZArchiveEntryArr[i12].setHasLastModifiedDate(allOrBits3.get(i12));
                        if (sevenZArchiveEntryArr[i12].getHasLastModifiedDate()) {
                            sevenZArchiveEntryArr[i12].setLastModifiedDate(byteBuffer.getLong());
                        }
                    }
                    break;
                case 21:
                    BitSet allOrBits4 = readAllOrBits(byteBuffer, i);
                    if (getUnsignedByte(byteBuffer) != 0) {
                        throw new IOException("Unimplemented");
                    }
                    for (int i13 = 0; i13 < i; i13++) {
                        sevenZArchiveEntryArr[i13].setHasWindowsAttributes(allOrBits4.get(i13));
                        if (sevenZArchiveEntryArr[i13].getHasWindowsAttributes()) {
                            sevenZArchiveEntryArr[i13].setWindowsAttributes(byteBuffer.getInt());
                        }
                    }
                    break;
                case 22:
                case 23:
                default:
                    if (skipBytesFully(byteBuffer, uint642) < uint642) {
                        throw new IOException("Incomplete property of type " + unsignedByte);
                    }
                    break;
                case 24:
                    throw new IOException("kStartPos is unsupported, please report");
                case 25:
                    if (skipBytesFully(byteBuffer, uint642) < uint642) {
                        throw new IOException("Incomplete kDummy property");
                    }
                    break;
            }
            archive2 = archive;
            z = false;
        }
    }

    private Folder readFolder(ByteBuffer byteBuffer) throws IOException {
        int i;
        Folder folder = new Folder();
        long uint64 = readUint64(byteBuffer);
        assertFitsIntoInt("numCoders", uint64);
        int i2 = (int) uint64;
        Coder[] coderArr = new Coder[i2];
        long j = 0;
        long j2 = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            coderArr[i3] = new Coder();
            int unsignedByte = getUnsignedByte(byteBuffer);
            int i4 = unsignedByte & 15;
            boolean z = (unsignedByte & 16) == 0;
            boolean z2 = (unsignedByte & 32) != 0;
            boolean z3 = (unsignedByte & 128) != 0;
            coderArr[i3].decompressionMethodId = new byte[i4];
            byteBuffer.get(coderArr[i3].decompressionMethodId);
            if (z) {
                coderArr[i3].numInStreams = 1L;
                coderArr[i3].numOutStreams = 1L;
            } else {
                coderArr[i3].numInStreams = readUint64(byteBuffer);
                coderArr[i3].numOutStreams = readUint64(byteBuffer);
            }
            j += coderArr[i3].numInStreams;
            j2 += coderArr[i3].numOutStreams;
            if (z2) {
                long uint642 = readUint64(byteBuffer);
                assertFitsIntoInt("propertiesSize", uint642);
                coderArr[i3].properties = new byte[(int) uint642];
                byteBuffer.get(coderArr[i3].properties);
            }
            if (z3) {
                throw new IOException("Alternative methods are unsupported, please report. The reference implementation doesn't support them either.");
            }
        }
        folder.coders = coderArr;
        assertFitsIntoInt("totalInStreams", j);
        folder.totalInputStreams = j;
        assertFitsIntoInt("totalOutStreams", j2);
        folder.totalOutputStreams = j2;
        if (j2 == 0) {
            throw new IOException("Total output streams can't be 0");
        }
        long j3 = j2 - 1;
        assertFitsIntoInt("numBindPairs", j3);
        int i5 = (int) j3;
        BindPair[] bindPairArr = new BindPair[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            bindPairArr[i6] = new BindPair();
            bindPairArr[i6].inIndex = readUint64(byteBuffer);
            bindPairArr[i6].outIndex = readUint64(byteBuffer);
        }
        folder.bindPairs = bindPairArr;
        if (j < j3) {
            throw new IOException("Total input streams can't be less than the number of bind pairs");
        }
        long j4 = j - j3;
        assertFitsIntoInt("numPackedStreams", j4);
        int i7 = (int) j4;
        long[] jArr = new long[i7];
        if (j4 == 1) {
            int i8 = 0;
            while (true) {
                i = (int) j;
                if (i8 >= i || folder.findBindPairForInStream(i8) < 0) {
                    break;
                }
                i8++;
            }
            if (i8 == i) {
                throw new IOException("Couldn't find stream's bind pair index");
            }
            jArr[0] = i8;
        } else {
            for (int i9 = 0; i9 < i7; i9++) {
                jArr[i9] = readUint64(byteBuffer);
            }
        }
        folder.packedStreams = jArr;
        return folder;
    }

    private void readFully(ByteBuffer byteBuffer) throws IOException {
        byteBuffer.rewind();
        IOUtils.readFully(this.channel, byteBuffer);
        byteBuffer.flip();
    }

    private void readHeader(ByteBuffer byteBuffer, Archive archive) throws IOException {
        int unsignedByte = getUnsignedByte(byteBuffer);
        if (unsignedByte == 2) {
            readArchiveProperties(byteBuffer);
            unsignedByte = getUnsignedByte(byteBuffer);
        }
        if (unsignedByte == 3) {
            throw new IOException("Additional streams unsupported");
        }
        if (unsignedByte == 4) {
            readStreamsInfo(byteBuffer, archive);
            unsignedByte = getUnsignedByte(byteBuffer);
        }
        if (unsignedByte == 5) {
            readFilesInfo(byteBuffer, archive);
            unsignedByte = getUnsignedByte(byteBuffer);
        }
        if (unsignedByte == 0) {
            return;
        }
        throw new IOException("Badly terminated header, found " + unsignedByte);
    }

    private Archive readHeaders(byte[] bArr) throws IOException {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(12).order(ByteOrder.LITTLE_ENDIAN);
        readFully(byteBufferOrder);
        byte[] bArr2 = new byte[6];
        byteBufferOrder.get(bArr2);
        if (!Arrays.equals(bArr2, sevenZSignature)) {
            throw new IOException("Bad 7z signature");
        }
        byte b = byteBufferOrder.get();
        byte b2 = byteBufferOrder.get();
        boolean z = false;
        if (b != 0) {
            throw new IOException(String.format("Unsupported 7z version (%d,%d)", Byte.valueOf(b), Byte.valueOf(b2)));
        }
        long j = byteBufferOrder.getInt() & 4294967295L;
        if (j != 0) {
            z = true;
            break;
        }
        long jPosition = this.channel.position();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(20);
        readFully(byteBufferAllocate);
        this.channel.position(jPosition);
        while (byteBufferAllocate.hasRemaining()) {
            if (byteBufferAllocate.get() != 0) {
                z = true;
                break;
            }
        }
        return z ? initializeArchive(readStartHeader(j), bArr, true) : tryToLocateEndHeader(bArr);
    }

    private void readPackInfo(ByteBuffer byteBuffer, Archive archive) throws IOException {
        archive.packPos = readUint64(byteBuffer);
        long uint64 = readUint64(byteBuffer);
        assertFitsIntoInt("numPackStreams", uint64);
        int i = (int) uint64;
        int unsignedByte = getUnsignedByte(byteBuffer);
        if (unsignedByte == 9) {
            archive.packSizes = new long[i];
            for (int i2 = 0; i2 < archive.packSizes.length; i2++) {
                archive.packSizes[i2] = readUint64(byteBuffer);
            }
            unsignedByte = getUnsignedByte(byteBuffer);
        }
        if (unsignedByte == 10) {
            archive.packCrcsDefined = readAllOrBits(byteBuffer, i);
            archive.packCrcs = new long[i];
            for (int i3 = 0; i3 < i; i3++) {
                if (archive.packCrcsDefined.get(i3)) {
                    archive.packCrcs[i3] = 4294967295L & byteBuffer.getInt();
                }
            }
            unsignedByte = getUnsignedByte(byteBuffer);
        }
        if (unsignedByte == 0) {
            return;
        }
        throw new IOException("Badly terminated PackInfo (" + unsignedByte + ")");
    }

    private StartHeader readStartHeader(long j) throws IOException {
        StartHeader startHeader = new StartHeader();
        DataInputStream dataInputStream = new DataInputStream(new CRC32VerifyingInputStream(new BoundedSeekableByteChannelInputStream(this.channel, 20L), 20L, j));
        try {
            startHeader.nextHeaderOffset = Long.reverseBytes(dataInputStream.readLong());
            startHeader.nextHeaderSize = Long.reverseBytes(dataInputStream.readLong());
            startHeader.nextHeaderCrc = 4294967295L & Integer.reverseBytes(dataInputStream.readInt());
            dataInputStream.close();
            return startHeader;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                try {
                    dataInputStream.close();
                } catch (Throwable th3) {
                    th.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }

    private void readStreamsInfo(ByteBuffer byteBuffer, Archive archive) throws IOException {
        int unsignedByte = getUnsignedByte(byteBuffer);
        if (unsignedByte == 6) {
            readPackInfo(byteBuffer, archive);
            unsignedByte = getUnsignedByte(byteBuffer);
        }
        if (unsignedByte == 7) {
            readUnpackInfo(byteBuffer, archive);
            unsignedByte = getUnsignedByte(byteBuffer);
        } else {
            archive.folders = new Folder[0];
        }
        if (unsignedByte == 8) {
            readSubStreamsInfo(byteBuffer, archive);
            unsignedByte = getUnsignedByte(byteBuffer);
        }
        if (unsignedByte != 0) {
            throw new IOException("Badly terminated StreamsInfo");
        }
    }

    private void readSubStreamsInfo(ByteBuffer byteBuffer, Archive archive) throws IOException {
        boolean z;
        Folder[] folderArr = archive.folders;
        int length = folderArr.length;
        int i = 0;
        while (true) {
            z = true;
            if (i >= length) {
                break;
            }
            folderArr[i].numUnpackSubStreams = 1;
            i++;
        }
        int length2 = archive.folders.length;
        int unsignedByte = getUnsignedByte(byteBuffer);
        if (unsignedByte == 13) {
            int i2 = 0;
            for (Folder folder : archive.folders) {
                long uint64 = readUint64(byteBuffer);
                assertFitsIntoInt("numStreams", uint64);
                folder.numUnpackSubStreams = (int) uint64;
                i2 = (int) (i2 + uint64);
            }
            unsignedByte = getUnsignedByte(byteBuffer);
            length2 = i2;
        }
        SubStreamsInfo subStreamsInfo = new SubStreamsInfo();
        subStreamsInfo.unpackSizes = new long[length2];
        subStreamsInfo.hasCrc = new BitSet(length2);
        subStreamsInfo.crcs = new long[length2];
        int i3 = 0;
        for (Folder folder2 : archive.folders) {
            if (folder2.numUnpackSubStreams != 0) {
                long j = 0;
                if (unsignedByte == 9) {
                    int i4 = 0;
                    while (i4 < folder2.numUnpackSubStreams - 1) {
                        long uint642 = readUint64(byteBuffer);
                        subStreamsInfo.unpackSizes[i3] = uint642;
                        j += uint642;
                        i4++;
                        i3++;
                    }
                }
                subStreamsInfo.unpackSizes[i3] = folder2.getUnpackSize() - j;
                i3++;
            }
        }
        if (unsignedByte == 9) {
            unsignedByte = getUnsignedByte(byteBuffer);
        }
        int i5 = 0;
        for (Folder folder3 : archive.folders) {
            if (folder3.numUnpackSubStreams != 1 || !folder3.hasCrc) {
                i5 += folder3.numUnpackSubStreams;
            }
        }
        if (unsignedByte == 10) {
            BitSet allOrBits = readAllOrBits(byteBuffer, i5);
            long[] jArr = new long[i5];
            for (int i6 = 0; i6 < i5; i6++) {
                if (allOrBits.get(i6)) {
                    jArr[i6] = 4294967295L & byteBuffer.getInt();
                }
            }
            Folder[] folderArr2 = archive.folders;
            int length3 = folderArr2.length;
            int i7 = 0;
            int i8 = 0;
            int i9 = 0;
            while (i7 < length3) {
                Folder folder4 = folderArr2[i7];
                if (folder4.numUnpackSubStreams == z && folder4.hasCrc) {
                    subStreamsInfo.hasCrc.set(i8, z);
                    subStreamsInfo.crcs[i8] = folder4.crc;
                    i8++;
                } else {
                    for (int i10 = 0; i10 < folder4.numUnpackSubStreams; i10++) {
                        subStreamsInfo.hasCrc.set(i8, allOrBits.get(i9));
                        subStreamsInfo.crcs[i8] = jArr[i9];
                        i8++;
                        i9++;
                    }
                }
                i7++;
                z = true;
            }
            unsignedByte = getUnsignedByte(byteBuffer);
        }
        if (unsignedByte != 0) {
            throw new IOException("Badly terminated SubStreamsInfo");
        }
        archive.subStreamsInfo = subStreamsInfo;
    }

    private static long readUint64(ByteBuffer byteBuffer) throws IOException {
        long unsignedByte = getUnsignedByte(byteBuffer);
        int i = 128;
        long unsignedByte2 = 0;
        for (int i2 = 0; i2 < 8; i2++) {
            if ((i & unsignedByte) == 0) {
                return ((unsignedByte & (i - 1)) << (i2 * 8)) | unsignedByte2;
            }
            unsignedByte2 |= getUnsignedByte(byteBuffer) << (i2 * 8);
            i >>>= 1;
        }
        return unsignedByte2;
    }

    private void readUnpackInfo(ByteBuffer byteBuffer, Archive archive) throws IOException {
        int unsignedByte = getUnsignedByte(byteBuffer);
        if (unsignedByte != 11) {
            throw new IOException("Expected kFolder, got " + unsignedByte);
        }
        long uint64 = readUint64(byteBuffer);
        assertFitsIntoInt("numFolders", uint64);
        int i = (int) uint64;
        Folder[] folderArr = new Folder[i];
        archive.folders = folderArr;
        if (getUnsignedByte(byteBuffer) != 0) {
            throw new IOException("External unsupported");
        }
        for (int i2 = 0; i2 < i; i2++) {
            folderArr[i2] = readFolder(byteBuffer);
        }
        int unsignedByte2 = getUnsignedByte(byteBuffer);
        if (unsignedByte2 != 12) {
            throw new IOException("Expected kCodersUnpackSize, got " + unsignedByte2);
        }
        for (int i3 = 0; i3 < i; i3++) {
            Folder folder = folderArr[i3];
            assertFitsIntoInt("totalOutputStreams", folder.totalOutputStreams);
            folder.unpackSizes = new long[(int) folder.totalOutputStreams];
            for (int i4 = 0; i4 < folder.totalOutputStreams; i4++) {
                folder.unpackSizes[i4] = readUint64(byteBuffer);
            }
        }
        int unsignedByte3 = getUnsignedByte(byteBuffer);
        if (unsignedByte3 == 10) {
            BitSet allOrBits = readAllOrBits(byteBuffer, i);
            for (int i5 = 0; i5 < i; i5++) {
                if (allOrBits.get(i5)) {
                    folderArr[i5].hasCrc = true;
                    folderArr[i5].crc = 4294967295L & byteBuffer.getInt();
                } else {
                    folderArr[i5].hasCrc = false;
                }
            }
            unsignedByte3 = getUnsignedByte(byteBuffer);
        }
        if (unsignedByte3 != 0) {
            throw new IOException("Badly terminated UnpackInfo");
        }
    }

    private static long skipBytesFully(ByteBuffer byteBuffer, long j) throws IOException {
        if (j < 1) {
            return 0L;
        }
        int iPosition = byteBuffer.position();
        long jRemaining = byteBuffer.remaining();
        if (jRemaining < j) {
            j = jRemaining;
        }
        byteBuffer.position(iPosition + ((int) j));
        return j;
    }

    private Archive tryToLocateEndHeader(byte[] bArr) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(1);
        long jPosition = this.channel.position() + 20;
        long jPosition2 = this.channel.position() + 1048576 > this.channel.size() ? this.channel.position() : this.channel.size() - 1048576;
        long size = this.channel.size() - 1;
        while (size > jPosition2) {
            size--;
            this.channel.position(size);
            byteBufferAllocate.rewind();
            this.channel.read(byteBufferAllocate);
            byte b = byteBufferAllocate.array()[0];
            if (b == 23 || b == 1) {
                try {
                    StartHeader startHeader = new StartHeader();
                    startHeader.nextHeaderOffset = size - jPosition;
                    startHeader.nextHeaderSize = this.channel.size() - size;
                    Archive archiveInitializeArchive = initializeArchive(startHeader, bArr, false);
                    if (archiveInitializeArchive.packSizes != null && archiveInitializeArchive.files.length > 0) {
                        return archiveInitializeArchive;
                    }
                } catch (Exception unused) {
                }
            }
        }
        throw new IOException("Start header corrupt and unable to guess end header");
    }

    private static byte[] utf16Decode(char[] cArr) throws IOException {
        if (cArr == null) {
            return null;
        }
        ByteBuffer byteBufferEncode = PASSWORD_ENCODER.encode(CharBuffer.wrap(cArr));
        if (byteBufferEncode.hasArray()) {
            return byteBufferEncode.array();
        }
        byte[] bArr = new byte[byteBufferEncode.remaining()];
        byteBufferEncode.get(bArr);
        return bArr;
    }

    @Override
    public void close() throws IOException {
        SeekableByteChannel seekableByteChannel = this.channel;
        if (seekableByteChannel != null) {
            try {
                seekableByteChannel.close();
            } finally {
                this.channel = null;
                byte[] bArr = this.password;
                if (bArr != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                this.password = null;
            }
        }
    }

    public String getDefaultName() {
        if ("unknown archive".equals(this.fileName) || this.fileName == null) {
            return null;
        }
        String name = new File(this.fileName).getName();
        int iLastIndexOf = name.lastIndexOf(".");
        if (iLastIndexOf > 0) {
            return name.substring(0, iLastIndexOf);
        }
        return name + "~";
    }

    public Iterable<SevenZArchiveEntry> getEntries() {
        return Arrays.asList(this.archive.files);
    }

    public InputStream getInputStream(SevenZArchiveEntry sevenZArchiveEntry) throws IOException {
        int i = 0;
        while (true) {
            if (i >= this.archive.files.length) {
                i = -1;
                break;
            }
            if (sevenZArchiveEntry == this.archive.files[i]) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            buildDecodingStream(i);
            this.currentEntryIndex = i;
            this.currentFolderIndex = this.archive.streamMap.fileFolderIndex[i];
            return getCurrentStream();
        }
        throw new IllegalArgumentException("Can not find " + sevenZArchiveEntry.getName() + " in " + this.fileName);
    }

    public SevenZArchiveEntry getNextEntry() throws IOException {
        if (this.currentEntryIndex >= this.archive.files.length - 1) {
            return null;
        }
        this.currentEntryIndex++;
        SevenZArchiveEntry sevenZArchiveEntry = this.archive.files[this.currentEntryIndex];
        if (sevenZArchiveEntry.getName() == null && this.options.getUseDefaultNameForUnnamedEntries()) {
            sevenZArchiveEntry.setName(getDefaultName());
        }
        buildDecodingStream(this.currentEntryIndex);
        this.compressedBytesReadFromCurrentEntry = 0L;
        this.uncompressedBytesReadFromCurrentEntry = 0L;
        return sevenZArchiveEntry;
    }

    public InputStreamStatistics getStatisticsForCurrentEntry() {
        return new InputStreamStatistics() {
            @Override
            public long getCompressedCount() {
                return SevenZFile.this.compressedBytesReadFromCurrentEntry;
            }

            @Override
            public long getUncompressedCount() {
                return SevenZFile.this.uncompressedBytesReadFromCurrentEntry;
            }
        };
    }

    public int read() throws IOException {
        int i = getCurrentStream().read();
        if (i >= 0) {
            this.uncompressedBytesReadFromCurrentEntry++;
        }
        return i;
    }

    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        int i3 = getCurrentStream().read(bArr, i, i2);
        if (i3 > 0) {
            this.uncompressedBytesReadFromCurrentEntry += i3;
        }
        return i3;
    }

    public String toString() {
        return this.archive.toString();
    }
}
