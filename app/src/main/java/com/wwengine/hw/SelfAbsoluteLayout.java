package com.wwengine.hw;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import com.xuehai.launcher.user.R;
import java.io.IOException;
import java.io.InputStream;

public class SelfAbsoluteLayout extends RelativeLayout {
    public static final int MAX_CAND_NUM = 5;
    private static final float STROKE_WIDTH = 3.0f;
    private static final String TAG = "SelfAbsoluteLayout";
    private static final float TOUCH_TOLERANCE = 4.0f;
    private SelfResultCallBack callBack;
    private Bitmap mBitmap;
    private Canvas mCanvas;
    private Context mContext;
    public int mCount;
    private int mFontSize;
    private Paint mPaint;
    private Paint mPaintText;
    private Path mPath;
    private char[] mResult1;
    private short[] mTracks;
    private float mX;
    private float mY;
    private float mx;
    private float my;
    private StartWritingCallBack startWritingCallBack;

    public interface SelfResultCallBack {
        void result(char[] cArr, short[] sArr, int i);
    }

    public interface StartWritingCallBack {
        void startWriting();
    }

    public SelfAbsoluteLayout(Context context) throws IOException {
        super(context);
        init();
        hwInit();
    }

    public SelfAbsoluteLayout(Context context, AttributeSet attributeSet) throws IOException {
        super(context, attributeSet);
        this.mContext = context;
        this.mFontSize = context.getResources().getDimensionPixelSize(R.dimen.sp_18);
        init();
        hwInit();
    }

    private void hwInit() throws IOException {
        byte[] data = readData(getContext().getAssets(), "hwdata.bin");
        if (data == null) {
            return;
        }
        WWHandWrite.Authorization("浙江学海教育科技有限公司".toCharArray());
        if (WWHandWrite.hwInit(data, 0) != 0) {
            return;
        }
        this.mResult1 = new char[256];
        this.mTracks = new short[1024];
        this.mCount = 0;
    }

    private void init() {
        setBackgroundColor(getResources().getColor(17170445));
        this.mPath = new Path();
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setAntiAlias(true);
        this.mPaint.setDither(true);
        this.mPaint.setColor(-16777216);
        this.mPaint.setStyle(Paint.Style.STROKE);
        this.mPaint.setStrokeJoin(Paint.Join.ROUND);
        this.mPaint.setStrokeCap(Paint.Cap.ROUND);
        this.mPaint.setStrokeWidth(3.0f);
        Paint paint2 = new Paint(1);
        this.mPaintText = paint2;
        paint2.setColor(-65536);
        this.mPaintText.setTextSize(this.mFontSize);
        this.mPaintText.setTextAlign(Paint.Align.LEFT);
    }

    private static byte[] readData(AssetManager assetManager, String str) throws IOException {
        int iAvailable;
        try {
            InputStream inputStreamOpen = assetManager.open(str);
            if (inputStreamOpen == null || (iAvailable = inputStreamOpen.available()) <= 0) {
                return null;
            }
            byte[] bArr = new byte[iAvailable];
            if (inputStreamOpen.read(bArr, 0, iAvailable) == -1) {
                return null;
            }
            inputStreamOpen.close();
            return bArr;
        } catch (Exception unused) {
            return null;
        }
    }

    private void recognize() {
        int i = this.mCount;
        short[] sArr = (short[]) this.mTracks.clone();
        int i2 = i + 1;
        sArr[i] = -1;
        int i3 = i2 + 1;
        sArr[i2] = -1;
        WWHandWrite.hwRecognize(sArr, this.mResult1, 5, 65535);
        SelfResultCallBack selfResultCallBack = this.callBack;
        if (selfResultCallBack != null) {
            selfResultCallBack.result(this.mResult1, sArr, i3);
        }
    }

    private void touchMove(float f, float f2) {
        float fAbs = Math.abs(f - this.mX);
        float fAbs2 = Math.abs(f2 - this.mY);
        if (fAbs >= 4.0f || fAbs2 >= 4.0f) {
            Path path = this.mPath;
            float f3 = this.mX;
            float f4 = this.mY;
            path.quadTo(f3, f4, (f + f3) / 2.0f, (f2 + f4) / 2.0f);
            this.mX = f;
            this.mY = f2;
        }
        int i = this.mCount;
        if (i < 1022) {
            short[] sArr = this.mTracks;
            int i2 = i + 1;
            this.mCount = i2;
            sArr[i] = (short) f;
            this.mCount = i2 + 1;
            sArr[i2] = (short) f2;
        }
    }

    private void touchStart(float f, float f2) {
        this.mPath.moveTo(f, f2);
        this.mX = f;
        this.mY = f2;
        int i = this.mCount;
        if (i < 1022) {
            short[] sArr = this.mTracks;
            int i2 = i + 1;
            this.mCount = i2;
            sArr[i] = (short) f;
            this.mCount = i2 + 1;
            sArr[i2] = (short) f2;
        }
    }

    private void touchUp() {
        this.mPath.lineTo(this.mX, this.mY);
        int i = this.mCount;
        if (i < 1022) {
            short[] sArr = this.mTracks;
            int i2 = i + 1;
            this.mCount = i2;
            sArr[i] = -1;
            this.mCount = i2 + 1;
            sArr[i2] = 0;
        }
        recognize();
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        return super.dispatchTouchEvent(motionEvent);
    }

    public SelfResultCallBack getCallBack() {
        return this.callBack;
    }

    public StartWritingCallBack getStartWritingCallBack() {
        return this.startWritingCallBack;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.mPath, this.mPaint);
    }

    @Override
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            touchStart(x, y);
            StartWritingCallBack startWritingCallBack = this.startWritingCallBack;
            if (startWritingCallBack != null) {
                startWritingCallBack.startWriting();
            }
            invalidate();
        } else if (action == 1) {
            touchUp();
            invalidate();
        } else if (action == 2) {
            touchMove(x, y);
            invalidate();
        }
        return true;
    }

    public void resetRecognize() {
        this.mCount = 0;
        this.mResult1 = new char[256];
        this.mPath.reset();
        invalidate();
    }

    public void setCallBack(SelfResultCallBack selfResultCallBack) {
        this.callBack = selfResultCallBack;
    }

    public void setStartWritingCallBack(StartWritingCallBack startWritingCallBack) {
        this.startWritingCallBack = startWritingCallBack;
    }
}
