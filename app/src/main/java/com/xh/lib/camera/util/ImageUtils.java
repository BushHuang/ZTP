package com.xh.lib.camera.util;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Log;
import com.xh.lib.camera.dao.IProgress;
import com.zaze.utils.DisplayUtil;
import com.zaze.utils.FileUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class ImageUtils {
    private static final int DAYS = 14;
    private static final int DEFAULTHEIGHT = 960;
    private static final int DEFAULTWIDTH = 720;
    public static final String IMG_PREFIX = "IMG_XY_";
    private static final String TAG = "ImageUtils";
    public static final String GALLERY_PATH = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM) + File.separator + "Camera";
    private static final String CROP = GALLERY_PATH + File.separator + "crop";
    private static final String CONVERT = GALLERY_PATH + File.separator + "convert";
    private static final String[] STORE_IMAGES = {"_id"};
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyyMMdd_HHmmss");

    public static void clearTwoWeekAgo() {
        deleteFiles(new Date(), new File(GALLERY_PATH));
    }

    public static Bitmap convertToBlackWhite(Bitmap bitmap, IProgress iProgress) {
        return convertToBlackWhite(bitmap, false, iProgress);
    }

    public static Bitmap convertToBlackWhite(Bitmap bitmap, boolean z, IProgress iProgress) {
        long j;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i = width * height;
        int[] iArr = new int[i];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        int[] iArrCopyOf = Arrays.copyOf(iArr, i);
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        int i2 = 0;
        while (i2 < height) {
            Double dValueOf = (Double) map.get(Integer.valueOf(i2));
            long j2 = 4605380978949069210L;
            double d = 0.03d;
            if (dValueOf == null) {
                arrayList.clear();
                for (int i3 = width * i2; i3 < (i2 + 1) * width; i3 += 3) {
                    arrayList.add(Integer.valueOf(iArr[i3]));
                }
                dValueOf = Double.valueOf(getAvg(arrayList) + 0.03d);
                if (dValueOf.doubleValue() > 0.8d) {
                    dValueOf = Double.valueOf(0.5d);
                }
                map.put(Integer.valueOf(i2), dValueOf);
            }
            int i4 = 0;
            while (i4 < width) {
                Double dValueOf2 = (Double) map2.get(Integer.valueOf(i4));
                if (dValueOf2 == null) {
                    arrayList.clear();
                    for (int i5 = i4; i5 < i; i5 += width * 3) {
                        arrayList.add(Integer.valueOf(iArr[i5]));
                    }
                    dValueOf2 = Double.valueOf(getAvg(arrayList) + d);
                    j = 4605380978949069210L;
                    if (dValueOf2.doubleValue() > 0.8d) {
                        dValueOf2 = Double.valueOf(0.5d);
                    }
                    map2.put(Integer.valueOf(i4), dValueOf2);
                } else {
                    j = j2;
                }
                int i6 = (width * i2) + i4;
                int i7 = iArr[i6];
                ArrayList arrayList2 = arrayList;
                int i8 = i;
                int[] iArr2 = iArr;
                HashMap map3 = map;
                double d2 = 1.0d - ((((((i7 & 16711680) >> 16) * 0.299d) + (((i7 & 65280) >> 8) * 0.587d)) + ((i7 & 255) * 0.114d)) / 255.0d);
                if (d2 <= dValueOf.doubleValue() || d2 <= dValueOf2.doubleValue() || d2 <= 0.5d) {
                    iArrCopyOf[i6] = -1;
                } else {
                    iArrCopyOf[i6] = -16777216;
                }
                i4++;
                arrayList = arrayList2;
                i = i8;
                j2 = j;
                iArr = iArr2;
                map = map3;
                d = 0.03d;
            }
            ArrayList arrayList3 = arrayList;
            HashMap map4 = map;
            int i9 = i;
            int[] iArr3 = iArr;
            if (iProgress != null) {
                iProgress.schedule(((i2 + 1) * 100) / height);
            }
            i2++;
            arrayList = arrayList3;
            i = i9;
            iArr = iArr3;
            map = map4;
        }
        map2.clear();
        map.clear();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.setPixels(iArrCopyOf, 0, width, 0, 0, width, height);
        return bitmapCreateBitmap;
    }

    private static void deleteFiles(Date date, File file) {
        if (file.exists()) {
            if (file.isFile()) {
                long jLastModified = file.lastModified();
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(jLastModified);
                if (getDistDates(date, calendar.getTime()) > 14) {
                    file.delete();
                    return;
                }
                return;
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    deleteFiles(date, file2);
                }
            }
        }
    }

    public static int[] denoise(int[] iArr, int[] iArr2, int i, int i2) {
        int i3;
        int i4 = i * 0;
        if (isWhite(iArr[i4 + 1])) {
            int i5 = i * 1;
            if (isWhite(iArr[i5 + 0]) && isWhite(iArr[i5 + 1])) {
                iArr2[i4 + 0] = 16777215;
            }
        }
        int i6 = i - 2;
        if (isWhite(iArr[i6 + i4])) {
            int i7 = i - 1;
            int i8 = i * 1;
            if (isWhite(iArr[i7 + i8]) && isWhite(iArr[i8 + i6])) {
                iArr2[i7 + i4] = 16777215;
            }
        }
        int i9 = (i2 - 2) * i;
        if (isWhite(iArr[i9 + 0])) {
            int i10 = (i2 - 1) * i;
            if (isWhite(iArr[i10 + 1]) && isWhite(iArr[i9 + 1])) {
                iArr2[i10 + 0] = 16777215;
            }
        }
        int i11 = i2 - 1;
        int i12 = i11 * i;
        if (isWhite(iArr[i6 + i12])) {
            int i13 = i - 1;
            if (isWhite(iArr[i13 + i9]) && isWhite(iArr[i6 + i9])) {
                iArr2[i13 + i12] = 16777215;
            }
        }
        int i14 = 1;
        while (true) {
            i3 = i - 1;
            if (i14 >= i3) {
                break;
            }
            int i15 = i14 + i4;
            if (isBlack(iArr[i15])) {
                int i16 = i14 - 1;
                int i17 = isWhite(iArr[i16 + i4]) ? 1 : 0;
                int i18 = i14 + 1;
                if (isWhite(iArr[i18 + i4])) {
                    i17++;
                }
                int i19 = 1 * i;
                if (isWhite(iArr[i14 + i19])) {
                    i17++;
                }
                if (isWhite(iArr[i16 + i19])) {
                    i17++;
                }
                if (isWhite(iArr[i18 + i19])) {
                    i17++;
                }
                if (i17 >= 5) {
                    iArr2[i15] = 16777215;
                }
            }
            i14++;
        }
        for (int i20 = 1; i20 < i3; i20++) {
            int i21 = i20 + i12;
            if (isBlack(iArr[i21])) {
                int i22 = i20 - 1;
                int i23 = isWhite(iArr[i22 + i12]) ? 1 : 0;
                int i24 = i20 + 1;
                if (isWhite(iArr[i24 + i12])) {
                    i23++;
                }
                int i25 = (i11 - 1) * i;
                if (isWhite(iArr[i20 + i25])) {
                    i23++;
                }
                if (isWhite(iArr[i24 + i25])) {
                    i23++;
                }
                if (isWhite(iArr[i22 + i25])) {
                    i23++;
                }
                if (i23 >= 5) {
                    iArr2[i21] = 16777215;
                }
            }
        }
        for (int i26 = 1; i26 < i11; i26++) {
            int i27 = i26 * i;
            int i28 = i27 + 0;
            if (isBlack(iArr[i28])) {
                ?? IsWhite = isWhite(iArr[i27 + 1]);
                int i29 = (i26 + 1) * i;
                int i30 = IsWhite;
                if (isWhite(iArr[0 + i29])) {
                    i30 = IsWhite + 1;
                }
                int i31 = (i26 - 1) * i;
                int i32 = i30;
                if (isWhite(iArr[0 + i31])) {
                    i32 = i30 + 1;
                }
                int i33 = i32;
                if (isWhite(iArr[i31 + 1])) {
                    i33 = i32 + 1;
                }
                int i34 = i33;
                if (isWhite(iArr[i29 + 1])) {
                    i34 = i33 + 1;
                }
                if (i34 >= 5) {
                    iArr2[i28] = 16777215;
                }
            }
        }
        for (int i35 = 1; i35 < i11; i35++) {
            int i36 = i35 * i;
            int i37 = i3 + i36;
            if (isBlack(iArr[i37])) {
                int i38 = i3 - 1;
                int i39 = isWhite(iArr[i36 + i38]) ? 1 : 0;
                int i40 = (i35 + 1) * i;
                if (isWhite(iArr[i3 + i40])) {
                    i39++;
                }
                int i41 = (i35 - 1) * i;
                if (isWhite(iArr[i3 + i41])) {
                    i39++;
                }
                if (isWhite(iArr[i40 + i38])) {
                    i39++;
                }
                if (isWhite(iArr[i38 + i41])) {
                    i39++;
                }
                if (i39 >= 5) {
                    iArr2[i37] = 16777215;
                }
            }
        }
        for (int i42 = 1; i42 < i11; i42++) {
            for (int i43 = 1; i43 < i3; i43++) {
                int i44 = i42 * i;
                int i45 = i43 + i44;
                if (isBlack(iArr[i45])) {
                    int i46 = i43 - 1;
                    int i47 = isWhite(iArr[i46 + i44]) ? 1 : 0;
                    int i48 = i43 + 1;
                    if (isWhite(iArr[i44 + i48])) {
                        i47++;
                    }
                    int i49 = (i42 + 1) * i;
                    if (isWhite(iArr[i43 + i49])) {
                        i47++;
                    }
                    int i50 = (i42 - 1) * i;
                    if (isWhite(iArr[i43 + i50])) {
                        i47++;
                    }
                    if (isWhite(iArr[i46 + i49])) {
                        i47++;
                    }
                    if (isWhite(iArr[i48 + i50])) {
                        i47++;
                    }
                    if (isWhite(iArr[i48 + i49])) {
                        i47++;
                    }
                    if (isWhite(iArr[i46 + i50])) {
                        i47++;
                    }
                    if (i47 >= 8) {
                        iArr2[i45] = 16777215;
                    }
                }
            }
        }
        return iArr2;
    }

    private static double getAvg(List<Integer> list) {
        Iterator<Integer> it = list.iterator();
        double dIsDark = 0.0d;
        while (it.hasNext()) {
            dIsDark += isDark(it.next().intValue());
        }
        return dIsDark / list.size();
    }

    public static int getDegree(String str) {
        try {
            int attributeInt = new ExifInterface(str).getAttributeInt("Orientation", 1);
            if (attributeInt == 3) {
                return 180;
            }
            if (attributeInt != 6) {
                return attributeInt != 8 ? 0 : 270;
            }
            return 90;
        } catch (IOException e) {
            e.printStackTrace();
            return 0;
        }
    }

    private static long getDistDates(Date date, Date date2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        long timeInMillis = calendar.getTimeInMillis();
        calendar.setTime(date2);
        return Math.abs(calendar.getTimeInMillis() - timeInMillis) / 86400000;
    }

    private static String getFileParentPath(String str) {
        int iLastIndexOf;
        return (str == null || str.trim().isEmpty() || (iLastIndexOf = str.lastIndexOf(File.separator)) == -1) ? str : str.substring(0, iLastIndexOf);
    }

    public static Bitmap getLatestThumbBitmap(Context context) {
        Cursor cursorQuery = MediaStore.Images.Media.query(context.getContentResolver(), MediaStore.Images.Media.EXTERNAL_CONTENT_URI, STORE_IMAGES, null, null, "date_modified DESC");
        Bitmap thumbnail = null;
        if (cursorQuery.moveToFirst()) {
            thumbnail = MediaStore.Images.Thumbnails.getThumbnail(context.getContentResolver(), cursorQuery.getLong(0), 3, null);
            Log.d("ImageUtils", "bitmap width: " + thumbnail.getWidth());
            Log.d("ImageUtils", "bitmap height: " + thumbnail.getHeight());
        }
        cursorQuery.close();
        return thumbnail;
    }

    public static String getLocalPath(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (!str.startsWith(CROP) && !str.startsWith(CONVERT)) {
            return str;
        }
        String strSubstring = str.substring(0, str.lastIndexOf(File.separator));
        String strSubstring2 = strSubstring.substring(strSubstring.lastIndexOf(File.separator));
        if (new File(GALLERY_PATH + strSubstring2 + ".jpg").exists()) {
            return GALLERY_PATH + strSubstring2 + ".jpg";
        }
        if (str.startsWith(CONVERT)) {
            String strReplace = str.replace(CONVERT, CROP);
            if (new File(strReplace).exists()) {
                return strReplace;
            }
        }
        return str;
    }

    public static Bitmap getThumbBitmap(Bitmap bitmap, int i) {
        if (bitmap == null) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(i);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    public static Bitmap getThumbBitmap(String str) {
        int degree = getDegree(str);
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str);
        if (bitmapDecodeFile == null) {
            return null;
        }
        return getThumbBitmap(bitmapDecodeFile, degree);
    }

    public static void insertToDB(Context context, String str) {
        ContentValues contentValues = new ContentValues();
        ContentResolver contentResolver = context.getContentResolver();
        contentValues.put("_data", str);
        contentValues.put("title", str.substring(str.lastIndexOf("/") + 1));
        contentValues.put("datetaken", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("mime_type", "image/jpeg");
        contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
    }

    public static int isBlack(int i, int i2) {
        return (((16711680 & i) >> 16) + ((65280 & i) >> 8)) + (i & 255) <= i2 ? 1 : 0;
    }

    public static boolean isBlack(int i) {
        return (((16711680 & i) >> 16) + ((65280 & i) >> 8)) + (i & 255) <= 300;
    }

    public static double isDark(int i) {
        return 1.0d - ((((((16711680 & i) >> 16) * 0.299d) + (((65280 & i) >> 8) * 0.587d)) + ((i & 255) * 0.114d)) / 255.0d);
    }

    private static boolean isDark(List<Integer> list, int i) {
        int size = list.size();
        double d = 0.0d;
        double d2 = 0.0d;
        for (int i2 = 0; i2 < size; i2++) {
            double dIsDark = isDark(list.get(i2).intValue());
            d += dIsDark;
            if (dIsDark > d2) {
                d2 = dIsDark;
            }
        }
        double dIsDark2 = isDark(i);
        return ((double) size) * dIsDark2 > d && dIsDark2 > 0.505d;
    }

    public static boolean isWhite(int i) {
        return (((16711680 & i) >> 16) + ((65280 & i) >> 8)) + (i & 255) > 300;
    }

    public static Bitmap rotateBitmap(Bitmap bitmap, int i, boolean z, boolean z2) {
        if (i == 0 && !z) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(i);
        if (z) {
            matrix.postScale(-1.0f, 1.0f);
        }
        Log.d("ImageUtils", "source width: " + bitmap.getWidth() + ", height: " + bitmap.getHeight());
        StringBuilder sb = new StringBuilder();
        sb.append("rotateBitmap: degree: ");
        sb.append(i);
        Log.d("ImageUtils", sb.toString());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, false);
        Log.d("ImageUtils", "rotate width: " + bitmapCreateBitmap.getWidth() + ", height: " + bitmapCreateBitmap.getHeight());
        if (z2) {
            bitmap.recycle();
        }
        return bitmapCreateBitmap;
    }

    private static void save(Context context, File file, Bitmap bitmap, boolean z) throws Throwable {
        FileOutputStream fileOutputStream = null;
        try {
            try {
                try {
                    FileUtil.createFileNotExists(file);
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                    try {
                        boolean zCompress = bitmap.compress(Bitmap.CompressFormat.JPEG, z ? 80 : 100, fileOutputStream2);
                        Log.d("ImageUtils", "saveBitmap: " + zCompress);
                        if (zCompress) {
                            insertToDB(context, file.getAbsolutePath());
                        }
                        fileOutputStream2.close();
                    } catch (IOException e) {
                        e = e;
                        fileOutputStream = fileOutputStream2;
                        e.printStackTrace();
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e2) {
                                e2.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (IOException e3) {
                e = e3;
            }
        } catch (IOException e4) {
            e4.printStackTrace();
        }
    }

    public static String saveBitmap(Context context, Bitmap bitmap) {
        return saveBitmap(context, bitmap, GALLERY_PATH);
    }

    public static String saveBitmap(Context context, Bitmap bitmap, String str) throws Throwable {
        Bitmap bitmapZoomImage = zoomImage(bitmap, false);
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(str, UUID.randomUUID().toString().replaceAll("-", "") + ".jpg");
        Log.d("ImageUtils", "saveImage. filepath: " + file2.getAbsolutePath());
        save(context, file2, bitmapZoomImage, false);
        return file2.getAbsolutePath();
    }

    public static Map<String, String> saveBitmap(Context context, Bitmap bitmap, Bitmap bitmap2, String str, boolean z) throws Throwable {
        HashMap map = new HashMap();
        Bitmap bitmapZoomImage = zoomImage(bitmap, true);
        String str2 = CROP;
        if (!TextUtils.isEmpty(str)) {
            str2 = getFileParentPath(str) + File.separator + "crop";
        }
        String str3 = str2 + File.separator + DATE_FORMAT.format(new Date(System.currentTimeMillis())) + ".jpg";
        FileUtil.createFileNotExists(str3);
        File file = new File(str3);
        Log.d("ImageUtils", "saveImage. filepath: " + file.getAbsolutePath());
        save(context, file, bitmapZoomImage, false);
        if (!z) {
            map.put("path", file.getAbsolutePath());
            map.put("width", bitmapZoomImage.getWidth() + "");
            map.put("height", bitmapZoomImage.getHeight() + "");
            return map;
        }
        Bitmap bitmapZoomImage2 = zoomImage(bitmap2, true);
        String str4 = CONVERT;
        if (!TextUtils.isEmpty(str)) {
            str4 = getFileParentPath(str) + File.separator + "convert";
        }
        String str5 = str4 + File.separator + DATE_FORMAT.format(new Date(System.currentTimeMillis())) + ".jpg";
        FileUtil.createFileNotExists(str5);
        File file2 = new File(str5);
        save(context, file2, bitmapZoomImage2, true);
        map.put("path", file2.getAbsolutePath());
        map.put("width", bitmapZoomImage2.getWidth() + "");
        map.put("height", bitmapZoomImage2.getHeight() + "");
        return map;
    }

    public static Map<String, String> saveBitmapNew(Context context, Bitmap bitmap, String str) throws Throwable {
        HashMap map = new HashMap();
        Bitmap bitmapZoomImage = zoomImage(bitmap, false);
        String str2 = CROP;
        if (!TextUtils.isEmpty(str)) {
            str2 = getFileParentPath(str) + File.separator + "crop";
        }
        String str3 = str2 + File.separator + DATE_FORMAT.format(new Date(System.currentTimeMillis())) + ".jpg";
        FileUtil.createFileNotExists(str3);
        File file = new File(str3);
        Log.d("ImageUtils", "saveImage. filepath: " + file.getAbsolutePath());
        save(context, file, bitmapZoomImage, false);
        map.put("path", file.getAbsolutePath());
        map.put("width", bitmapZoomImage.getWidth() + "");
        map.put("height", bitmapZoomImage.getHeight() + "");
        return map;
    }

    public static String saveImage(Context context, byte[] bArr) throws Throwable {
        File file = new File(GALLERY_PATH, DATE_FORMAT.format(new Date(System.currentTimeMillis())) + ".jpg");
        Log.d("ImageUtils", "saveImage. filepath: " + file.getAbsolutePath());
        FileOutputStream fileOutputStream = null;
        try {
        } catch (IOException e) {
            e.printStackTrace();
        }
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                try {
                    fileOutputStream2.write(bArr);
                    fileOutputStream2.flush();
                    fileOutputStream2.close();
                    insertToDB(context, file.getAbsolutePath());
                    fileOutputStream2.close();
                } catch (IOException e2) {
                    e = e2;
                    fileOutputStream = fileOutputStream2;
                    e.printStackTrace();
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    return file.getAbsolutePath();
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (IOException e4) {
                e = e4;
            }
            return file.getAbsolutePath();
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static Bitmap sharpenImageAmeliorate(Bitmap bitmap) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int[] iArr = {-1, -1, -1, -1, 9, -1, -1, -1, -1};
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.RGB_565);
        int i = width * height;
        int[] iArr2 = new int[i];
        int[] iArr3 = new int[i];
        bitmap.getPixels(iArr2, 0, width, 0, 0, width, height);
        int i2 = height - 1;
        int i3 = 1;
        int i4 = 1;
        while (i4 < i2) {
            int i5 = width - 1;
            int i6 = 1;
            while (i6 < i5) {
                int i7 = 0;
                int i8 = -1;
                int i9 = 0;
                int i10 = 0;
                int i11 = 0;
                while (i8 <= i3) {
                    int i12 = -1;
                    while (i12 <= i3) {
                        int i13 = iArr2[((i4 + i12) * width) + i6 + i8];
                        int iRed = Color.red(i13);
                        int iGreen = Color.green(i13);
                        int iBlue = Color.blue(i13);
                        i7 += (int) (iRed * iArr[i11] * 1.0f);
                        i9 += (int) (iArr[i11] * iGreen * 1.0f);
                        i10 += (int) (iArr[i11] * iBlue * 1.0f);
                        i11++;
                        i12++;
                        i3 = 1;
                    }
                    i8++;
                    i3 = 1;
                }
                iArr3[(i4 * width) + i6] = Color.argb(255, Math.min(255, Math.max(0, i7)), Math.min(255, Math.max(0, i9)), Math.min(255, Math.max(0, i10)));
                i6++;
                iArr = iArr;
                i3 = 1;
            }
            i4++;
            i3 = 1;
        }
        bitmapCreateBitmap.setPixels(iArr3, 0, width, 0, 0, width, height);
        Log.d("may", "used time=" + (System.currentTimeMillis() - jCurrentTimeMillis));
        return bitmapCreateBitmap;
    }

    public static Bitmap zoomImage(Bitmap bitmap, boolean z) {
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        DisplayUtil.DisplayProfile displayProfile = DisplayUtil.INSTANCE.getDisplayProfile();
        float fMin = z ? Math.min(720.0f / width, 960.0f / height) : width > height ? displayProfile.getHeightPixels() / height : displayProfile.getWidthPixels() / width;
        if (fMin > 1.0f) {
            fMin = 1.0f;
        }
        matrix.postScale(fMin, fMin);
        return Bitmap.createBitmap(bitmap, 0, 0, (int) width, (int) height, matrix, true);
    }
}
