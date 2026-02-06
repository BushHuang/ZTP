package me.pqpo.smartcropperlib;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import java.io.IOException;
import me.pqpo.smartcropperlib.utils.CropUtils;

public class SmartCropper {
    private static ImageDetector sImageDetector;

    static {
        System.loadLibrary("smart_cropper");
    }

    public static void buildImageDetector(Context context) {
        buildImageDetector(context, null);
    }

    public static void buildImageDetector(Context context, String str) {
        try {
            sImageDetector = new ImageDetector(context, str);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static Bitmap crop(Bitmap bitmap, Point[] pointArr) {
        if (bitmap == null || pointArr == null) {
            throw new IllegalArgumentException("srcBmp and cropPoints cannot be null");
        }
        if (pointArr.length != 4) {
            throw new IllegalArgumentException("The length of cropPoints must be 4 , and sort by leftTop, rightTop, rightBottom, leftBottom");
        }
        Point point = pointArr[0];
        Point point2 = pointArr[1];
        Point point3 = pointArr[2];
        Point point4 = pointArr[3];
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) ((CropUtils.getPointsDistance(point, point2) + CropUtils.getPointsDistance(point4, point3)) / 2.0d), (int) ((CropUtils.getPointsDistance(point, point4) + CropUtils.getPointsDistance(point2, point3)) / 2.0d), Bitmap.Config.ARGB_8888);
        nativeCrop(bitmap, pointArr, bitmapCreateBitmap);
        return bitmapCreateBitmap;
    }

    private static native void nativeCrop(Bitmap bitmap, Point[] pointArr, Bitmap bitmap2);

    private static native void nativeScan(Bitmap bitmap, Point[] pointArr, boolean z);

    public static Point[] scan(Bitmap bitmap) {
        Bitmap bitmapDetectImage;
        if (bitmap == null) {
            throw new IllegalArgumentException("srcBmp cannot be null");
        }
        ImageDetector imageDetector = sImageDetector;
        if (imageDetector != null && (bitmapDetectImage = imageDetector.detectImage(bitmap)) != null) {
            bitmap = Bitmap.createScaledBitmap(bitmapDetectImage, bitmap.getWidth(), bitmap.getHeight(), false);
        }
        Point[] pointArr = new Point[4];
        nativeScan(bitmap, pointArr, sImageDetector == null);
        return pointArr;
    }
}
