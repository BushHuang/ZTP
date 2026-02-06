package com.xuehai.open;

import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.util.ArrayList;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0007J\u0018\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0007J\u0010\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\u0010\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0011H\u0007J\u0010\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0016H\u0007J\u0010\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0011H\u0007J\u0010\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0016H\u0007J\u0010\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0011H\u0007J\u0010\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0016H\u0007J\u0012\u0010\u001e\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0016H\u0007J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0007J\u0010\u0010#\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0007J\u0010\u0010$\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0007J\u0010\u0010%\u001a\u00020 2\u0006\u0010\u0018\u001a\u00020\u0011H\u0007J\b\u0010&\u001a\u00020\u0016H\u0007J\u0010\u0010'\u001a\u00020 2\u0006\u0010\u0018\u001a\u00020\u0011H\u0007J\u0012\u0010(\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0016H\u0007J\u0012\u0010)\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0016H\u0007J\u0010\u0010*\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\u0010\u0010+\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\b\u0010,\u001a\u00020\u0006H\u0007J\u0018\u0010-\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u00162\u0006\u0010/\u001a\u00020\u0016H\u0007J\u0010\u00100\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0016H\u0007J\u0010\u00101\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0016H\u0007J\u0010\u00102\u001a\u0002032\u0006\u00104\u001a\u000205H\u0007J\u0010\u00106\u001a\u0002032\u0006\u0010\u0019\u001a\u00020\u0016H\u0007J\u0010\u00107\u001a\u0002032\u0006\u00108\u001a\u000209H\u0007J\u0010\u0010:\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020;H\u0002J\u0010\u0010<\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020;H\u0002J\u0018\u0010=\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010>\u001a\u00020\u0016H\u0007J\u0018\u0010?\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u00162\u0006\u0010/\u001a\u00020\u0016H\u0003J(\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00110A2\u0006\u0010B\u001a\u00020\u00112\u0006\u0010C\u001a\u00020\u00162\b\b\u0002\u0010D\u001a\u00020\u0006H\u0007J(\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00110A2\u0006\u0010F\u001a\u00020\u00112\u0006\u0010G\u001a\u00020\u00162\b\b\u0002\u0010D\u001a\u00020\u0006H\u0007J(\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00110A2\u0006\u0010H\u001a\u00020\u00162\u0006\u0010G\u001a\u00020\u00162\b\b\u0002\u0010D\u001a\u00020\u0006H\u0007J\u0010\u0010I\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020;H\u0002J\"\u0010J\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u00104\u001a\u0002052\b\b\u0002\u0010K\u001a\u00020\u0006H\u0007J\"\u0010J\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010L\u001a\u00020\u00162\b\b\u0002\u0010K\u001a\u00020\u0006H\u0007J \u0010J\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u00104\u001a\u0002052\u0006\u0010M\u001a\u00020 H\u0007J\"\u0010J\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010L\u001a\u00020\u00162\b\b\u0002\u0010K\u001a\u00020\u0006H\u0007J \u0010J\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010L\u001a\u00020\u00162\u0006\u0010M\u001a\u00020 H\u0007J\u0010\u0010N\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020;H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\n¨\u0006O"}, d2 = {"Lcom/xuehai/open/FileUtil;", "", "()V", "lock", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "needLock", "", "getNeedLock", "()Z", "setNeedLock", "(Z)V", "showLog", "getShowLog", "setShowLog", "copyDir", "", "from", "Ljava/io/File;", "to", "copyFile", "createDirNotExists", "path", "", "createFileNotExists", "file", "filePath", "createParentDir", "savePath", "deleteFile", "destFile", "exists", "getAvailableBlocks", "", "statFs", "Landroid/os/StatFs;", "getBlockCount", "getBlockSize", "getFreeSpace", "getSDCardRoot", "getTotalSpace", "isCanRead", "isCanWrite", "isDirectory", "isFile", "isSdcardEnable", "move", "source", "target", "reCreateDir", "reCreateFile", "readByBytes", "Ljava/lang/StringBuffer;", "inputStream", "Ljava/io/InputStream;", "readFromFile", "readLine", "reader", "Ljava/io/Reader;", "readLock", "Ljava/util/concurrent/locks/ReadWriteLock;", "readUnlock", "rename", "newFileName", "renameFile", "searchFileAndDir", "Ljava/util/ArrayList;", "dir", "fileName", "isDeep", "searchFileBySuffix", "dirFile", "suffix", "dirPath", "writeLock", "writeToFile", "append", "dataStr", "maxSize", "writeUnlock", "open_release"}, k = 1, mv = {1, 1, 15})
public final class FileUtil {
    private static boolean showLog;
    public static final FileUtil INSTANCE = new FileUtil();
    private static boolean needLock = true;
    private static final ReentrantReadWriteLock lock = new ReentrantReadWriteLock();

    private FileUtil() {
    }

    @JvmStatic
    public static final void copyDir(File from, File to) {
        File[] fileArrListFiles;
        Intrinsics.checkParameterIsNotNull(from, "from");
        Intrinsics.checkParameterIsNotNull(to, "to");
        if (!from.exists() || from.isFile() || (fileArrListFiles = from.listFiles()) == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            Intrinsics.checkExpressionValueIsNotNull(file, "it");
            if (file.isDirectory()) {
                copyDir(file, new File(to.getAbsoluteFile() + '/' + file.getName()));
            } else {
                copyFile(file, new File(to.getAbsoluteFile() + '/' + file.getName()));
            }
        }
    }

    @JvmStatic
    public static final void copyFile(File from, File to) {
        Intrinsics.checkParameterIsNotNull(from, "from");
        Intrinsics.checkParameterIsNotNull(to, "to");
        if (from.exists()) {
            writeToFile$default(to, (InputStream) new FileInputStream(from), false, 4, (Object) null);
        }
    }

    @JvmStatic
    public static final boolean createDirNotExists(String path) {
        Intrinsics.checkParameterIsNotNull(path, "path");
        File file = new File(path);
        return file.exists() ? file.isDirectory() : file.mkdirs();
    }

    @JvmStatic
    public static final boolean createFileNotExists(File file) {
        Intrinsics.checkParameterIsNotNull(file, "file");
        if (file.exists()) {
            return true;
        }
        if (!createParentDir(file)) {
            return false;
        }
        try {
            return file.createNewFile();
        } catch (Exception unused) {
            return false;
        }
    }

    @JvmStatic
    public static final boolean createFileNotExists(String filePath) {
        Intrinsics.checkParameterIsNotNull(filePath, "filePath");
        return createFileNotExists(new File(filePath));
    }

    @JvmStatic
    public static final boolean createParentDir(File file) {
        Intrinsics.checkParameterIsNotNull(file, "file");
        File parentFile = file.getParentFile();
        if (parentFile == null || !parentFile.exists()) {
            return parentFile.mkdirs();
        }
        return true;
    }

    @JvmStatic
    public static final boolean createParentDir(String savePath) {
        Intrinsics.checkParameterIsNotNull(savePath, "savePath");
        return createParentDir(new File(savePath));
    }

    @JvmStatic
    public static final void deleteFile(String filePath) {
        Intrinsics.checkParameterIsNotNull(filePath, "filePath");
        deleteFile(new File(filePath));
    }

    @JvmStatic
    public static final boolean deleteFile(File destFile) {
        File[] fileArrListFiles;
        Intrinsics.checkParameterIsNotNull(destFile, "destFile");
        if (TextUtils.equals(getSDCardRoot(), destFile.getAbsolutePath())) {
            return false;
        }
        if (destFile.isFile()) {
            return destFile.delete();
        }
        if (destFile.isDirectory() && (fileArrListFiles = destFile.listFiles()) != null) {
            if (!(fileArrListFiles.length == 0)) {
                for (File file : fileArrListFiles) {
                    Intrinsics.checkExpressionValueIsNotNull(file, "file");
                    deleteFile(file);
                }
            }
        }
        return destFile.delete();
    }

    @JvmStatic
    public static final boolean exists(String filePath) {
        return new File(filePath).exists();
    }

    @JvmStatic
    public static final long getAvailableBlocks(StatFs statFs) {
        Intrinsics.checkParameterIsNotNull(statFs, "statFs");
        return Build.VERSION.SDK_INT >= 18 ? statFs.getAvailableBlocksLong() : statFs.getAvailableBlocks();
    }

    @JvmStatic
    public static final long getBlockCount(StatFs statFs) {
        Intrinsics.checkParameterIsNotNull(statFs, "statFs");
        return Build.VERSION.SDK_INT >= 18 ? statFs.getBlockCountLong() : statFs.getBlockCount();
    }

    @JvmStatic
    public static final long getBlockSize(StatFs statFs) {
        Intrinsics.checkParameterIsNotNull(statFs, "statFs");
        return Build.VERSION.SDK_INT >= 18 ? statFs.getBlockSizeLong() : statFs.getBlockSize();
    }

    @JvmStatic
    public static final long getFreeSpace(File file) {
        Intrinsics.checkParameterIsNotNull(file, "file");
        StatFs statFs = new StatFs(file.getPath());
        return getBlockSize(statFs) * getAvailableBlocks(statFs);
    }

    @JvmStatic
    public static final String getSDCardRoot() {
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        Intrinsics.checkExpressionValueIsNotNull(externalStorageDirectory, "Environment.getExternalStorageDirectory()");
        String absolutePath = externalStorageDirectory.getAbsolutePath();
        Intrinsics.checkExpressionValueIsNotNull(absolutePath, "Environment.getExternalS…eDirectory().absolutePath");
        return absolutePath;
    }

    @JvmStatic
    public static final long getTotalSpace(File file) {
        Intrinsics.checkParameterIsNotNull(file, "file");
        StatFs statFs = new StatFs(file.getPath());
        return getBlockSize(statFs) * getBlockCount(statFs);
    }

    @JvmStatic
    public static final boolean isCanRead(String filePath) {
        return exists(filePath) && new File(filePath).canRead();
    }

    @JvmStatic
    public static final boolean isCanWrite(String filePath) {
        return exists(filePath) && new File(filePath).canWrite();
    }

    @JvmStatic
    public static final boolean isDirectory(String path) {
        Intrinsics.checkParameterIsNotNull(path, "path");
        return new File(path).isDirectory();
    }

    @JvmStatic
    public static final boolean isFile(String path) {
        Intrinsics.checkParameterIsNotNull(path, "path");
        return new File(path).isFile();
    }

    @JvmStatic
    public static final boolean isSdcardEnable() {
        return Intrinsics.areEqual(Environment.getExternalStorageState(), "mounted");
    }

    @JvmStatic
    public static final boolean move(String source, String target) {
        Intrinsics.checkParameterIsNotNull(source, "source");
        Intrinsics.checkParameterIsNotNull(target, "target");
        return renameFile(source, target);
    }

    @JvmStatic
    public static final boolean reCreateDir(String filePath) {
        Intrinsics.checkParameterIsNotNull(filePath, "filePath");
        if (exists(filePath)) {
            deleteFile(filePath);
        }
        return createDirNotExists(filePath);
    }

    @JvmStatic
    public static final boolean reCreateFile(String filePath) {
        Intrinsics.checkParameterIsNotNull(filePath, "filePath");
        if (exists(filePath)) {
            deleteFile(filePath);
        }
        return createFileNotExists(filePath);
    }

    @JvmStatic
    public static final StringBuffer readByBytes(InputStream inputStream) throws IOException {
        Intrinsics.checkParameterIsNotNull(inputStream, "inputStream");
        INSTANCE.readLock(lock);
        StringBuffer stringBuffer = new StringBuffer();
        try {
            try {
                try {
                    byte[] bArr = new byte[1024];
                    int i = inputStream.read(bArr);
                    while (i != -1) {
                        stringBuffer.append(new String(bArr, 0, i, Charsets.UTF_8));
                        i = inputStream.read(bArr);
                    }
                    inputStream.close();
                    inputStream.close();
                } catch (Throwable th) {
                    try {
                        inputStream.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    throw th;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                inputStream.close();
            }
        } catch (IOException e3) {
            e3.printStackTrace();
        }
        INSTANCE.readUnlock(lock);
        return stringBuffer;
    }

    @JvmStatic
    public static final StringBuffer readFromFile(String filePath) {
        Intrinsics.checkParameterIsNotNull(filePath, "filePath");
        File file = new File(filePath);
        StringBuffer stringBuffer = new StringBuffer();
        if (!exists(filePath)) {
            return stringBuffer;
        }
        try {
            return readLine(new FileReader(file));
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return stringBuffer;
        }
    }

    @JvmStatic
    public static final StringBuffer readLine(Reader reader) throws Throwable {
        Intrinsics.checkParameterIsNotNull(reader, "reader");
        INSTANCE.readLock(lock);
        BufferedReader bufferedReader = (BufferedReader) null;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            try {
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(reader);
                    try {
                        for (String line = bufferedReader2.readLine(); line != null; line = bufferedReader2.readLine()) {
                            stringBuffer.append(line + '\n');
                        }
                        bufferedReader2.close();
                        bufferedReader2.close();
                    } catch (Exception e) {
                        e = e;
                        bufferedReader = bufferedReader2;
                        e.printStackTrace();
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        INSTANCE.readUnlock(lock);
                        return stringBuffer;
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e2) {
                                e2.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e3) {
                e = e3;
            }
        } catch (IOException e4) {
            e4.printStackTrace();
        }
        INSTANCE.readUnlock(lock);
        return stringBuffer;
    }

    private final void readLock(ReadWriteLock lock2) {
        if (needLock) {
            lock2.readLock().lock();
        }
    }

    private final void readUnlock(ReadWriteLock lock2) {
        if (needLock) {
            lock2.readLock().unlock();
        }
    }

    @JvmStatic
    public static final boolean rename(String filePath, String newFileName) {
        Intrinsics.checkParameterIsNotNull(filePath, "filePath");
        Intrinsics.checkParameterIsNotNull(newFileName, "newFileName");
        File file = new File(filePath);
        if (!file.exists()) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        File parentFile = file.getParentFile();
        Intrinsics.checkExpressionValueIsNotNull(parentFile, "file.parentFile");
        sb.append(parentFile.getAbsolutePath());
        sb.append(File.separator);
        sb.append(newFileName);
        return renameFile(filePath, sb.toString());
    }

    @JvmStatic
    private static final boolean renameFile(String source, String target) {
        File file = new File(source);
        if (!file.exists()) {
            return false;
        }
        reCreateFile(target);
        createParentDir(target);
        return file.renameTo(new File(target));
    }

    @JvmStatic
    public static final ArrayList<File> searchFileAndDir(File file, String str) {
        return searchFileAndDir$default(file, str, false, 4, null);
    }

    @JvmStatic
    public static final ArrayList<File> searchFileAndDir(File dir, String fileName, boolean isDeep) {
        Intrinsics.checkParameterIsNotNull(dir, "dir");
        Intrinsics.checkParameterIsNotNull(fileName, "fileName");
        ArrayList<File> arrayList = new ArrayList<>();
        if (dir.exists() && dir.isDirectory()) {
            for (File file : dir.listFiles()) {
                Intrinsics.checkExpressionValueIsNotNull(file, "childFile");
                if (Intrinsics.areEqual(file.getName(), fileName)) {
                    arrayList.add(file);
                }
                if (isDeep && file.isDirectory()) {
                    arrayList.addAll(searchFileAndDir(file, fileName, isDeep));
                }
            }
        }
        return arrayList;
    }

    public static ArrayList searchFileAndDir$default(File file, String str, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return searchFileAndDir(file, str, z);
    }

    @JvmStatic
    public static final ArrayList<File> searchFileBySuffix(File file, String str) {
        return searchFileBySuffix$default(file, str, false, 4, (Object) null);
    }

    @JvmStatic
    public static final ArrayList<File> searchFileBySuffix(File dirFile, String suffix, boolean isDeep) {
        Intrinsics.checkParameterIsNotNull(dirFile, "dirFile");
        Intrinsics.checkParameterIsNotNull(suffix, "suffix");
        ArrayList<File> arrayList = new ArrayList<>();
        if (dirFile.exists() && dirFile.isDirectory()) {
            for (File file : dirFile.listFiles()) {
                Intrinsics.checkExpressionValueIsNotNull(file, "childFile");
                if (file.isFile()) {
                    String name = file.getName();
                    Intrinsics.checkExpressionValueIsNotNull(name, "childFile.name");
                    if (StringsKt.endsWith(name, '.' + suffix, true)) {
                        arrayList.add(file);
                    }
                }
                if (isDeep && file.isDirectory()) {
                    arrayList.addAll(searchFileBySuffix(file, suffix, isDeep));
                }
            }
        }
        return arrayList;
    }

    @JvmStatic
    public static final ArrayList<File> searchFileBySuffix(String str, String str2) {
        return searchFileBySuffix$default(str, str2, false, 4, (Object) null);
    }

    @JvmStatic
    public static final ArrayList<File> searchFileBySuffix(String dirPath, String suffix, boolean isDeep) {
        Intrinsics.checkParameterIsNotNull(dirPath, "dirPath");
        Intrinsics.checkParameterIsNotNull(suffix, "suffix");
        return searchFileBySuffix(new File(dirPath), suffix, isDeep);
    }

    public static ArrayList searchFileBySuffix$default(File file, String str, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return searchFileBySuffix(file, str, z);
    }

    public static ArrayList searchFileBySuffix$default(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return searchFileBySuffix(str, str2, z);
    }

    private final void writeLock(ReadWriteLock lock2) {
        if (needLock) {
            lock2.writeLock().lock();
        }
    }

    @JvmStatic
    public static final boolean writeToFile(File file, InputStream inputStream) {
        return writeToFile$default(file, inputStream, false, 4, (Object) null);
    }

    @JvmStatic
    public static final boolean writeToFile(File file, InputStream inputStream, boolean append) throws Throwable {
        Intrinsics.checkParameterIsNotNull(file, "file");
        Intrinsics.checkParameterIsNotNull(inputStream, "inputStream");
        INSTANCE.writeLock(lock);
        ?? r0 = (OutputStream) 0;
        boolean z = false;
        try {
            try {
                createFileNotExists(file);
                FileOutputStream fileOutputStream = new FileOutputStream(file, append);
                try {
                    byte[] bArr = new byte[4096];
                    int i = inputStream.read(bArr);
                    while (true) {
                        r0 = -1;
                        if (i == -1) {
                            break;
                        }
                        fileOutputStream.write(bArr, 0, i);
                        i = inputStream.read(bArr);
                    }
                    fileOutputStream.flush();
                    try {
                        inputStream.close();
                        fileOutputStream.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    z = true;
                } catch (IOException e2) {
                    e = e2;
                    r0 = fileOutputStream;
                    e.printStackTrace();
                    try {
                        inputStream.close();
                        r0 = r0;
                        if (r0 != 0) {
                            r0.close();
                            r0 = r0;
                        }
                    } catch (IOException e3) {
                        e3.printStackTrace();
                        r0 = r0;
                    }
                    ?? r3 = INSTANCE;
                    inputStream = lock;
                    r3.writeUnlock(inputStream);
                    return z;
                } catch (Throwable th) {
                    th = th;
                    r0 = fileOutputStream;
                    try {
                        inputStream.close();
                        if (r0 != 0) {
                            r0.close();
                        }
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                    throw th;
                }
            } catch (IOException e5) {
                e = e5;
            }
            ?? r32 = INSTANCE;
            inputStream = lock;
            r32.writeUnlock(inputStream);
            return z;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @JvmStatic
    public static final boolean writeToFile(File file, String str) {
        return writeToFile$default(file, str, false, 4, (Object) null);
    }

    @JvmStatic
    public static final boolean writeToFile(File file, String dataStr, boolean append) {
        Intrinsics.checkParameterIsNotNull(file, "file");
        Intrinsics.checkParameterIsNotNull(dataStr, "dataStr");
        byte[] bytes = dataStr.getBytes(Charsets.UTF_8);
        Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
        return writeToFile(file, new ByteArrayInputStream(bytes), append);
    }

    @JvmStatic
    public static final boolean writeToFile(String filePath, InputStream inputStream, long maxSize) throws Throwable {
        Intrinsics.checkParameterIsNotNull(filePath, "filePath");
        Intrinsics.checkParameterIsNotNull(inputStream, "inputStream");
        File file = new File(filePath);
        if (maxSize > 0) {
            if (!file.exists()) {
                createFileNotExists(filePath);
            } else if (file.length() > maxSize) {
                reCreateFile(filePath + ".1");
                writeToFile(file, (InputStream) new FileInputStream(filePath), true);
                deleteFile(filePath);
            }
        }
        writeToFile(file, inputStream, true);
        return true;
    }

    @JvmStatic
    public static final boolean writeToFile(String str, String str2) {
        return writeToFile$default(str, str2, false, 4, (Object) null);
    }

    @JvmStatic
    public static final boolean writeToFile(String filePath, String dataStr, long maxSize) {
        Intrinsics.checkParameterIsNotNull(filePath, "filePath");
        Intrinsics.checkParameterIsNotNull(dataStr, "dataStr");
        byte[] bytes = dataStr.getBytes(Charsets.UTF_8);
        Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
        return writeToFile(filePath, new ByteArrayInputStream(bytes), maxSize);
    }

    @JvmStatic
    public static final boolean writeToFile(String filePath, String dataStr, boolean append) {
        Intrinsics.checkParameterIsNotNull(filePath, "filePath");
        Intrinsics.checkParameterIsNotNull(dataStr, "dataStr");
        return writeToFile(new File(filePath), dataStr, append);
    }

    public static boolean writeToFile$default(File file, InputStream inputStream, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return writeToFile(file, inputStream, z);
    }

    public static boolean writeToFile$default(File file, String str, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return writeToFile(file, str, z);
    }

    public static boolean writeToFile$default(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return writeToFile(str, str2, z);
    }

    private final void writeUnlock(ReadWriteLock lock2) {
        if (needLock) {
            lock2.writeLock().unlock();
        }
    }

    public final boolean getNeedLock() {
        return needLock;
    }

    public final boolean getShowLog() {
        return showLog;
    }

    public final void setNeedLock(boolean z) {
        needLock = z;
    }

    public final void setShowLog(boolean z) {
        showLog = z;
    }
}
