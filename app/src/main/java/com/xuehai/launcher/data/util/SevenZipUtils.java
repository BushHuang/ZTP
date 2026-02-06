package com.xuehai.launcher.data.util;

import com.zaze.utils.FileUtil;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry;
import org.apache.commons.compress.archivers.sevenz.SevenZFile;
import org.apache.commons.compress.archivers.sevenz.SevenZOutputFile;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nH\u0002J\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\n¨\u0006\u000f"}, d2 = {"Lcom/xuehai/launcher/data/util/SevenZipUtils;", "", "()V", "compress", "", "input", "Ljava/io/File;", "out", "Lorg/apache/commons/compress/archivers/sevenz/SevenZOutputFile;", "name", "", "unCompress", "", "sevenZFile", "destDirPath", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SevenZipUtils {
    public static final SevenZipUtils INSTANCE = new SevenZipUtils();

    private SevenZipUtils() {
    }

    private final void compress(File input, SevenZOutputFile out, String name) throws IOException {
        if (!input.isDirectory()) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(input));
            out.putArchiveEntry(out.createArchiveEntry(input, name));
            byte[] bArr = new byte[1024];
            for (int i = bufferedInputStream.read(bArr); i != -1; i = bufferedInputStream.read(bArr)) {
                out.write(bArr, 0, i);
            }
            out.closeArchiveEntry();
            bufferedInputStream.close();
            return;
        }
        File[] fileArrListFiles = input.listFiles();
        boolean z = true;
        if (fileArrListFiles != null) {
            if (!(fileArrListFiles.length == 0)) {
                z = false;
            }
        }
        if (z) {
            out.putArchiveEntry(out.createArchiveEntry(input, name + '/'));
            out.closeArchiveEntry();
            return;
        }
        Intrinsics.checkNotNullExpressionValue(fileArrListFiles, "flist");
        for (File file : fileArrListFiles) {
            SevenZipUtils sevenZipUtils = INSTANCE;
            Intrinsics.checkNotNullExpressionValue(file, "it");
            sevenZipUtils.compress(file, out, name + '/' + file.getName());
        }
    }

    static void compress$default(SevenZipUtils sevenZipUtils, File file, SevenZOutputFile sevenZOutputFile, String str, int i, Object obj) throws IOException {
        if ((i & 4) != 0) {
            str = file.getName();
            Intrinsics.checkNotNullExpressionValue(str, "input.name");
        }
        sevenZipUtils.compress(file, sevenZOutputFile, str);
    }

    public final void compress(File input, File out) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(out, "out");
        try {
            FileUtil.deleteFile(out);
            SevenZOutputFile sevenZOutputFile = new SevenZOutputFile(out);
            if (input.isDirectory()) {
                File[] fileArrListFiles = input.listFiles();
                if (fileArrListFiles != null) {
                    for (File file : fileArrListFiles) {
                        SevenZipUtils sevenZipUtils = INSTANCE;
                        Intrinsics.checkNotNullExpressionValue(file, "it");
                        compress$default(sevenZipUtils, file, sevenZOutputFile, null, 4, null);
                    }
                }
            } else {
                compress$default(this, input, sevenZOutputFile, null, 4, null);
            }
            sevenZOutputFile.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final List<File> unCompress(File sevenZFile, String destDirPath) throws IOException {
        Intrinsics.checkNotNullParameter(sevenZFile, "sevenZFile");
        Intrinsics.checkNotNullParameter(destDirPath, "destDirPath");
        ArrayList arrayList = new ArrayList();
        SevenZFile sevenZFile2 = new SevenZFile(sevenZFile);
        for (SevenZArchiveEntry nextEntry = sevenZFile2.getNextEntry(); nextEntry != null; nextEntry = sevenZFile2.getNextEntry()) {
            if (!nextEntry.isDirectory()) {
                File file = new File(destDirPath, nextEntry.getName());
                String absolutePath = file.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "file.absolutePath");
                FileUtil.createParentDir(absolutePath);
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                byte[] bArr = new byte[1024];
                for (int i = sevenZFile2.read(bArr); i != -1; i = sevenZFile2.read(bArr)) {
                    bufferedOutputStream.write(bArr, 0, i);
                }
                bufferedOutputStream.close();
                fileOutputStream.close();
                arrayList.add(file);
            }
        }
        return arrayList;
    }
}
