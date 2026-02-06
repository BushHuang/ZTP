package com.xuehai.launcher.component.glide;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.Downsampler;
import com.bumptech.glide.load.resource.bitmap.ImageHeaderParser;
import com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream;
import com.bumptech.glide.load.resource.bitmap.TransformationUtils;
import com.bumptech.glide.util.ByteArrayPool;
import com.bumptech.glide.util.ExceptionCatchingInputStream;
import com.bumptech.glide.util.MarkEnforcingInputStream;
import com.bumptech.glide.util.Util;
import com.xuehai.launcher.component.MyLog;
import java.io.IOException;
import java.io.InputStream;
import java.util.EnumSet;
import java.util.Queue;
import java.util.Set;

public abstract class SamplingDownsampler extends Downsampler {
    private static final int MARK_POSITION = 5242880;
    private static final String TAG = "Downsampler";
    private static final Set<ImageHeaderParser.ImageType> TYPES_THAT_USE_POOL = EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG);
    private static final Queue<BitmapFactory.Options> OPTIONS_QUEUE = Util.createQueue(0);
    public static final Downsampler AT_LEAST = new SamplingDownsampler() {
        @Override
        public Bitmap decode(InputStream inputStream, BitmapPool bitmapPool, int i, int i2, DecodeFormat decodeFormat) throws Exception {
            return super.decode(inputStream, bitmapPool, i, i2, decodeFormat);
        }

        @Override
        public String getId() {
            return "AT_LEAST.com.bumptech.glide.load.data.bitmap";
        }

        @Override
        protected int getSampleSize(int i, int i2, int i3, int i4) {
            return Math.min(i2 / i4, i / i3);
        }
    };
    public static final Downsampler AT_MOST = new SamplingDownsampler() {
        @Override
        public Bitmap decode(InputStream inputStream, BitmapPool bitmapPool, int i, int i2, DecodeFormat decodeFormat) throws Exception {
            return super.decode(inputStream, bitmapPool, i, i2, decodeFormat);
        }

        @Override
        public String getId() {
            return "AT_MOST.com.bumptech.glide.load.data.bitmap";
        }

        @Override
        protected int getSampleSize(int i, int i2, int i3, int i4) {
            int iCeil = (int) Math.ceil(Math.max(i2 / i4, i / i3));
            int iMax = Math.max(1, Integer.highestOneBit(iCeil));
            return iMax << (iMax >= iCeil ? 0 : 1);
        }
    };
    public static final Downsampler NONE = new SamplingDownsampler() {
        @Override
        public Bitmap decode(InputStream inputStream, BitmapPool bitmapPool, int i, int i2, DecodeFormat decodeFormat) throws Exception {
            return super.decode(inputStream, bitmapPool, i, i2, decodeFormat);
        }

        @Override
        public String getId() {
            return "NONE.com.bumptech.glide.load.data.bitmap";
        }

        @Override
        protected int getSampleSize(int i, int i2, int i3, int i4) {
            return 0;
        }
    };

    private Bitmap decodeStream(InputStream inputStream, int i, int i2, int i3, BitmapFactory.Options options, DecodeFormat decodeFormat, BitmapPool bitmapPool) throws IOException {
        Bitmap bitmap;
        Bitmap.Config config = getConfig(inputStream, decodeFormat);
        options.inPreferredConfig = config;
        Matrix matrix = new Matrix();
        float f = 1.0f / i3;
        matrix.setScale(f, f);
        int i4 = i * i2;
        if (i4 < 1000000 || i3 == 1) {
            if (shouldUsePool(inputStream)) {
                setInBitmap(options, bitmapPool.get(i, i, config));
            }
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStream, null, options);
            if (i3 == 1 || i4 * 8 < 1000000) {
                return bitmapDecodeStream;
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeStream, 0, 0, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight(), matrix, true);
            if (!bitmapPool.put(bitmapDecodeStream)) {
                bitmapDecodeStream.recycle();
            }
            return bitmapCreateBitmap;
        }
        try {
            inputStream.mark(5242880);
            BitmapRegionDecoder bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance(inputStream, false);
            int i5 = 1000000 / i;
            int i6 = i5 - (i5 % i3);
            int i7 = i / i3;
            int i8 = i2 / i3;
            Bitmap bitmapCreateBitmap2 = bitmapPool.get(i7, i8, config);
            if (bitmapCreateBitmap2 == null) {
                bitmapCreateBitmap2 = Bitmap.createBitmap(i7, i8, config);
            }
            Canvas canvas = new Canvas(bitmapCreateBitmap2);
            canvas.concat(matrix);
            Paint paint = new Paint(1);
            paint.setFilterBitmap(true);
            Rect rect = new Rect();
            Rect rect2 = new Rect();
            RectF rectF = new RectF();
            int i9 = 0;
            for (int i10 = (i2 / i6) + 1; i9 < i10; i10 = i10) {
                int i11 = i6 * i9;
                int i12 = i9 == i10 + (-1) ? i2 : i11 + i6;
                int i13 = i6;
                rect.set(0, i11, i, i12);
                setInBitmap(options, bitmapPool.getDirty(i, i12 - i11, config));
                Bitmap bitmapDecodeRegion = bitmapRegionDecoderNewInstance.decodeRegion(rect, options);
                rect2.set(0, 0, bitmapDecodeRegion.getWidth(), bitmapDecodeRegion.getHeight());
                rectF.set(0.0f, i11, i, i12);
                canvas.drawBitmap(bitmapDecodeRegion, rect2, rectF, paint);
                bitmapPool.put(bitmapDecodeRegion);
                i9++;
                rect = rect;
                i6 = i13;
                bitmapRegionDecoderNewInstance = bitmapRegionDecoderNewInstance;
            }
            canvas.setBitmap(null);
            return bitmapCreateBitmap2;
        } catch (IOException e) {
            e.printStackTrace();
            try {
                inputStream.reset();
                if (shouldUsePool(inputStream)) {
                    setInBitmap(options, bitmapPool.get(i, i, config));
                }
                bitmap = null;
                try {
                    return BitmapFactory.decodeStream(inputStream, null, options);
                } catch (IOException e2) {
                    e = e2;
                    e.printStackTrace();
                    return bitmap;
                }
            } catch (IOException e3) {
                e = e3;
                bitmap = null;
            }
        }
    }

    private static Bitmap.Config getConfig(InputStream inputStream, DecodeFormat decodeFormat) throws IOException {
        if (decodeFormat == DecodeFormat.ALWAYS_ARGB_8888 || decodeFormat == DecodeFormat.PREFER_ARGB_8888 || Build.VERSION.SDK_INT == 16) {
            return Bitmap.Config.ARGB_8888;
        }
        boolean zHasAlpha = false;
        inputStream.mark(1024);
        try {
            try {
                try {
                    zHasAlpha = new ImageHeaderParser(inputStream).hasAlpha();
                    inputStream.reset();
                    inputStream = inputStream;
                } catch (IOException e) {
                    MyLog.w("Downsampler", "Cannot determine whether the image has alpha or not from header for format " + decodeFormat, e);
                    inputStream.reset();
                    inputStream = inputStream;
                }
            } catch (IOException e2) {
                MyLog.w("Downsampler", "Cannot reset the input stream", e2);
                inputStream = e2;
            }
            return zHasAlpha ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
        } catch (Throwable th) {
            try {
                inputStream.reset();
            } catch (IOException e3) {
                MyLog.w("Downsampler", "Cannot reset the input stream", e3);
            }
            throw th;
        }
    }

    private static synchronized BitmapFactory.Options getDefaultOptions() {
        BitmapFactory.Options optionsPoll;
        synchronized (OPTIONS_QUEUE) {
            optionsPoll = OPTIONS_QUEUE.poll();
        }
        if (optionsPoll == null) {
            optionsPoll = new BitmapFactory.Options();
            resetOptions(optionsPoll);
        }
        return optionsPoll;
    }

    private int getRoundedSampleSize(int i, int i2, int i3, int i4, int i5) {
        if (i5 == Integer.MIN_VALUE) {
            i5 = i3;
        }
        if (i4 == Integer.MIN_VALUE) {
            i4 = i2;
        }
        int sampleSize = (i == 90 || i == 270) ? getSampleSize(i3, i2, i4, i5) : getSampleSize(i2, i3, i4, i5);
        return Math.max(1, sampleSize == 0 ? 0 : Integer.highestOneBit(sampleSize));
    }

    private static void measureBitmapStream(MarkEnforcingInputStream markEnforcingInputStream, BitmapFactory.Options options) {
        markEnforcingInputStream.mark(5242880);
        BitmapFactory.decodeStream(markEnforcingInputStream, null, options);
        try {
            markEnforcingInputStream.reset();
        } catch (IOException e) {
            MyLog.e("Downsampler", "Exception loading inDecodeBounds=" + options.inJustDecodeBounds + " sample=" + options.inSampleSize, e);
        }
    }

    private static void releaseOptions(BitmapFactory.Options options) {
        resetOptions(options);
        synchronized (OPTIONS_QUEUE) {
            OPTIONS_QUEUE.offer(options);
        }
    }

    private static void resetOptions(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        if (11 <= Build.VERSION.SDK_INT) {
            options.inBitmap = null;
            options.inMutable = true;
        }
    }

    private static void setInBitmap(BitmapFactory.Options options, Bitmap bitmap) {
        if (11 <= Build.VERSION.SDK_INT) {
            options.inBitmap = bitmap;
        }
    }

    private static boolean shouldUsePool(InputStream inputStream) throws IOException {
        if (19 <= Build.VERSION.SDK_INT) {
            return true;
        }
        inputStream.mark(1024);
        try {
            try {
                return TYPES_THAT_USE_POOL.contains(new ImageHeaderParser(inputStream).getType());
            } catch (IOException e) {
                MyLog.w("Downsampler", "Cannot determine the image type from header", e);
                try {
                    inputStream.reset();
                    return false;
                } catch (IOException e2) {
                    MyLog.w("Downsampler", "Cannot reset the input stream", e2);
                    return false;
                }
            }
        } finally {
            try {
                inputStream.reset();
            } catch (IOException e3) {
                MyLog.w("Downsampler", "Cannot reset the input stream", e3);
            }
        }
    }

    @Override
    public Bitmap decode(InputStream inputStream, BitmapPool bitmapPool, int i, int i2, DecodeFormat decodeFormat) {
        int i3;
        String strDecodeStream = "Cannot reset the input stream";
        String exception = "Downsampler";
        ByteArrayPool byteArrayPool = ByteArrayPool.get();
        byte[] bytes = byteArrayPool.getBytes();
        byte[] bytes2 = byteArrayPool.getBytes();
        BitmapFactory.Options defaultOptions = getDefaultOptions();
        RecyclableBufferedInputStream recyclableBufferedInputStream = new RecyclableBufferedInputStream(inputStream, bytes2);
        ExceptionCatchingInputStream exceptionCatchingInputStreamObtain = ExceptionCatchingInputStream.obtain(recyclableBufferedInputStream);
        MarkEnforcingInputStream markEnforcingInputStream = new MarkEnforcingInputStream(exceptionCatchingInputStreamObtain);
        try {
            exceptionCatchingInputStreamObtain.mark(5242880);
            try {
                try {
                    int orientation = new ImageHeaderParser(exceptionCatchingInputStreamObtain).getOrientation();
                    try {
                        exceptionCatchingInputStreamObtain.reset();
                    } catch (IOException e) {
                        MyLog.w("Downsampler", "Cannot reset the input stream", e);
                    }
                    i3 = orientation;
                } catch (IOException e2) {
                    MyLog.w("Downsampler", "Cannot determine the image orientation from header", e2);
                    try {
                        exceptionCatchingInputStreamObtain.reset();
                    } catch (IOException e3) {
                        MyLog.w("Downsampler", "Cannot reset the input stream", e3);
                    }
                    i3 = 0;
                }
                defaultOptions.inTempStorage = bytes;
                int[] dimensions = getDimensions(markEnforcingInputStream, recyclableBufferedInputStream, defaultOptions);
                int i4 = dimensions[0];
                int i5 = dimensions[1];
                strDecodeStream = decodeStream(markEnforcingInputStream, i4, i5, getRoundedSampleSize(TransformationUtils.getExifOrientationDegrees(i3), i4, i5, i, i2), defaultOptions, decodeFormat, bitmapPool);
                exception = exceptionCatchingInputStreamObtain.getException();
                if (exception != 0) {
                    throw new RuntimeException((Throwable) exception);
                }
                Bitmap bitmapRotateImageExif = null;
                if (strDecodeStream != 0) {
                    bitmapRotateImageExif = TransformationUtils.rotateImageExif(strDecodeStream, bitmapPool, i3);
                    if (!strDecodeStream.equals(bitmapRotateImageExif) && !bitmapPool.put(strDecodeStream)) {
                        strDecodeStream.recycle();
                    }
                }
                return bitmapRotateImageExif;
            } finally {
            }
        } finally {
            byteArrayPool.releaseBytes(bytes);
            byteArrayPool.releaseBytes(bytes2);
            exceptionCatchingInputStreamObtain.release();
            releaseOptions(defaultOptions);
        }
    }

    @Override
    public int[] getDimensions(MarkEnforcingInputStream markEnforcingInputStream, RecyclableBufferedInputStream recyclableBufferedInputStream, BitmapFactory.Options options) {
        options.inJustDecodeBounds = true;
        measureBitmapStream(markEnforcingInputStream, options);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    @Override
    protected abstract int getSampleSize(int i, int i2, int i3, int i4);
}
