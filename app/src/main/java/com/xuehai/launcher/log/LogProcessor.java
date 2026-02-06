package com.xuehai.launcher.log;

import com.xuehai.launcher.component.MyLog;
import com.zaze.utils.FileUtil;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0002J\u001c\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\tJ\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eJ\u001e\u0010\u000f\u001a\u00020\u00062\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u00112\u0006\u0010\u0012\u001a\u00020\tH\u0002¨\u0006\u0013"}, d2 = {"Lcom/xuehai/launcher/log/LogProcessor;", "", "()V", "getSuffix", "", "mergeFile", "", "fileList", "", "Ljava/io/File;", "outFile", "splitFile", "sourceFile", "limitSize", "", "writeLines", "lines", "Ljava/util/Stack;", "destFile", "module-log_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LogProcessor {
    public static final LogProcessor INSTANCE = new LogProcessor();

    private LogProcessor() {
    }

    private final String getSuffix() {
        return "patch";
    }

    private final void writeLines(Stack<String> lines, File destFile) throws Throwable {
        FileWriter fileWriter = null;
        try {
            try {
                FileWriter fileWriter2 = new FileWriter(destFile, true);
                while (!lines.isEmpty()) {
                    try {
                        fileWriter2.write(lines.pop());
                    } catch (Exception unused) {
                        fileWriter = fileWriter2;
                        if (fileWriter != null) {
                            fileWriter.close();
                        }
                        return;
                    } catch (Throwable th) {
                        th = th;
                        fileWriter = fileWriter2;
                        if (fileWriter != null) {
                            try {
                                fileWriter.close();
                            } catch (Exception unused2) {
                            }
                        }
                        throw th;
                    }
                }
                fileWriter2.flush();
                fileWriter2.close();
            } catch (Exception unused3) {
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception unused4) {
        }
    }

    public final void mergeFile(List<? extends File> fileList, File outFile) throws Throwable {
        Intrinsics.checkNotNullParameter(fileList, "fileList");
        Intrinsics.checkNotNullParameter(outFile, "outFile");
        FileUtil.createFileNotExists(outFile);
        for (File file : fileList) {
            FileUtil.writeToFile(outFile, (InputStream) new FileInputStream(file), true);
            FileUtil.deleteFile(file);
        }
    }

    public final List<File> splitFile(File sourceFile, long limitSize) throws Throwable {
        BufferedReader bufferedReader;
        long length;
        Intrinsics.checkNotNullParameter(sourceFile, "sourceFile");
        if (sourceFile.isDirectory()) {
            MyLog.i("[Lc]::Log", "文件夹不需要分割");
            return CollectionsKt.emptyList();
        }
        if (sourceFile.length() < limitSize) {
            MyLog.i("[Lc]::Log", "文件 < limitSize(" + limitSize + "), 不必分割");
            return CollectionsKt.listOf(sourceFile);
        }
        MyLog.i("[Lc]::Log", "file split start.... ");
        MyLog.i("[Lc]::Log", "sourceFile: " + sourceFile.getName() + '(' + sourceFile.length() + '/' + limitSize + ')');
        ArrayList<File> arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        sb.append(sourceFile.getParent());
        sb.append('/');
        sb.append(FilesKt.getNameWithoutExtension(sourceFile));
        sb.append('.');
        sb.append(getSuffix());
        String string = sb.toString();
        File file = new File(string + arrayList.size());
        String absolutePath = file.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "destFile.absolutePath");
        FileUtil.reCreateFile(absolutePath);
        Stack<String> stack = new Stack<>();
        long length2 = file.length();
        double d = limitSize * 0.8d;
        try {
            bufferedReader = new BufferedReader(new FileReader(sourceFile));
        } catch (Exception unused) {
            bufferedReader = null;
        } catch (Throwable th) {
            th = th;
            bufferedReader = null;
        }
        try {
            String line = bufferedReader.readLine();
            long length3 = length2;
            File file2 = file;
            while (line != null) {
                String str = line + '\n';
                double d2 = d;
                if (str.length() + length3 >= limitSize) {
                    writeLines(stack, file2);
                    arrayList.add(file2);
                    stack.push(str);
                    File file3 = new File(string + arrayList.size());
                    String absolutePath2 = file3.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath2, "destFile.absolutePath");
                    FileUtil.reCreateFile(absolutePath2);
                    length = file3.length() + str.length();
                    MyLog.i("[Lc]::Log", "nextPage: " + file3.getAbsolutePath());
                    file2 = file3;
                } else {
                    stack.push(str);
                    if (length3 > d2) {
                        writeLines(stack, file2);
                        length = file2.length();
                    } else {
                        length3 += str.length();
                        line = bufferedReader.readLine();
                        d = d2;
                    }
                }
                length3 = length;
                line = bufferedReader.readLine();
                d = d2;
            }
            writeLines(stack, file2);
            arrayList.add(file2);
        } catch (Exception unused2) {
            if (bufferedReader != null) {
                bufferedReader.close();
            }
            ArrayList arrayList2 = new ArrayList();
            while (r2.hasNext()) {
            }
            MyLog.i("[Lc]::Log", "file split end.");
            FileUtil.deleteFile(sourceFile);
            return arrayList2;
        } catch (Throwable th2) {
            th = th2;
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (Exception unused3) {
                }
            }
            throw th;
        }
        try {
            bufferedReader.close();
        } catch (Exception unused4) {
        }
        ArrayList arrayList22 = new ArrayList();
        for (File file4 : arrayList) {
            File file5 = new File(file4.getParent() + '/' + FilesKt.getNameWithoutExtension(file4) + '_' + FilesKt.getExtension(file4) + '.' + FilesKt.getExtension(sourceFile));
            file4.renameTo(file5);
            arrayList22.add(file5);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(file5.getName());
            sb2.append(">> ");
            sb2.append(file5.length());
            MyLog.i("[Lc]::Log", sb2.toString());
        }
        MyLog.i("[Lc]::Log", "file split end.");
        FileUtil.deleteFile(sourceFile);
        return arrayList22;
    }
}
