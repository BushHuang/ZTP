package me.pqpo.smartcropperlib;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.text.TextUtils;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import org.tensorflow.lite.Interpreter;

public class ImageDetector {
    private static final String MODEL_FILE = "models/hed_lite_model_quantize.tflite";
    private int desiredSize;
    protected ByteBuffer imgData;
    private int[] intValues;
    protected ByteBuffer outImgData;
    protected Interpreter tflite;

    public ImageDetector(Context context) throws IOException {
        this(context, "models/hed_lite_model_quantize.tflite");
    }

    public ImageDetector(Context context, String str) throws IOException {
        this.desiredSize = 256;
        this.intValues = new int[256 * 256];
        this.imgData = null;
        this.outImgData = null;
        this.tflite = new Interpreter(loadModelFile(context, TextUtils.isEmpty(str) ? "models/hed_lite_model_quantize.tflite" : str), new Interpreter.Options());
        int i = this.desiredSize;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect((((i * i) * 3) * 32) / 8);
        this.imgData = byteBufferAllocateDirect;
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        int i2 = this.desiredSize;
        ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(((i2 * i2) * 32) / 8);
        this.outImgData = byteBufferAllocateDirect2;
        byteBufferAllocateDirect2.order(ByteOrder.nativeOrder());
    }

    private void convertBitmapToByteBuffer(Bitmap bitmap) {
        if (this.imgData == null) {
            return;
        }
        int[] iArr = this.intValues;
        int i = this.desiredSize;
        bitmap.getPixels(iArr, 0, i, 0, 0, i, i);
        this.imgData.rewind();
        int i2 = 0;
        for (int i3 = 0; i3 < this.desiredSize; i3++) {
            int i4 = 0;
            while (i4 < this.desiredSize) {
                int i5 = i2 + 1;
                int i6 = this.intValues[i2];
                this.imgData.putFloat((i6 >> 16) & 255);
                this.imgData.putFloat((i6 >> 8) & 255);
                this.imgData.putFloat(i6 & 255);
                i4++;
                i2 = i5;
            }
        }
    }

    private Bitmap convertOutputBufferToBitmap(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return null;
        }
        byteBuffer.rewind();
        int i = this.desiredSize;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
        int i2 = this.desiredSize;
        int[] iArr = new int[i2 * i2];
        int i3 = 0;
        while (true) {
            int i4 = this.desiredSize;
            if (i3 >= i4 * i4) {
                bitmapCreateBitmap.setPixels(iArr, 0, i4, 0, 0, i4, i4);
                return bitmapCreateBitmap;
            }
            if (byteBuffer.getFloat() > 0.2d) {
                iArr[i3] = -1;
            } else {
                iArr[i3] = -16777216;
            }
            i3++;
        }
    }

    private MappedByteBuffer loadModelFile(Context context, String str) throws IOException {
        AssetFileDescriptor assetFileDescriptorOpenFd = context.getAssets().openFd(str);
        return new FileInputStream(assetFileDescriptorOpenFd.getFileDescriptor()).getChannel().map(FileChannel.MapMode.READ_ONLY, assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getDeclaredLength());
    }

    public synchronized Bitmap detectImage(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        this.imgData.clear();
        this.outImgData.clear();
        convertBitmapToByteBuffer(Bitmap.createScaledBitmap(bitmap, this.desiredSize, this.desiredSize, false));
        this.tflite.run(this.imgData, this.outImgData);
        return convertOutputBufferToBitmap(this.outImgData);
    }
}
