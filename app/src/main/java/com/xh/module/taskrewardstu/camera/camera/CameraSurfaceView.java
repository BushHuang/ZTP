package com.xh.module.taskrewardstu.camera.camera;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import com.xh.module.taskrewardstu.camera.dao.IPoint;
import java.io.IOException;

public class CameraSurfaceView extends SurfaceView {
    private CameraProxy mCameraProxy;
    private float mLastFocus;
    private float mLastRotation;
    private float mOldDistance;
    private int mRatioHeight;
    private int mRatioWidth;
    private final SurfaceHolder.Callback mSurfaceHolderCallback;

    public CameraSurfaceView(Context context) {
        this(context, null);
    }

    public CameraSurfaceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CameraSurfaceView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mRatioWidth = 0;
        this.mRatioHeight = 0;
        this.mSurfaceHolderCallback = new SurfaceHolder.Callback() {
            @Override
            public void surfaceChanged(SurfaceHolder surfaceHolder, int i2, int i3, int i4) throws IOException {
                int previewWidth = CameraSurfaceView.this.mCameraProxy.getPreviewWidth();
                int previewHeight = CameraSurfaceView.this.mCameraProxy.getPreviewHeight();
                if (i3 > i4) {
                    CameraSurfaceView.this.setAspectRatio(previewWidth, previewHeight);
                } else {
                    CameraSurfaceView.this.setAspectRatio(previewHeight, previewWidth);
                }
                CameraSurfaceView.this.mCameraProxy.startPreview(surfaceHolder);
            }

            @Override
            public void surfaceCreated(SurfaceHolder surfaceHolder) {
                CameraSurfaceView.this.mCameraProxy.openCamera();
            }

            @Override
            public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
                CameraSurfaceView.this.mCameraProxy.releaseCamera();
            }
        };
        this.mLastRotation = 0.0f;
        init(context);
    }

    private static float getFingerSpacing(MotionEvent motionEvent) {
        float x = motionEvent.getX(0) - motionEvent.getX(1);
        float y = motionEvent.getY(0) - motionEvent.getY(1);
        return (float) Math.sqrt((x * x) + (y * y));
    }

    private void handelMove(MotionEvent motionEvent, boolean z) {
        float x;
        float f;
        float f2;
        float f3;
        float cameraRotation = getCameraRotation();
        boolean z2 = cameraRotation != this.mLastRotation || z;
        if (cameraRotation != 0.0f) {
            if (cameraRotation == 90.0f) {
                x = motionEvent.getX();
                f = this.mLastFocus;
            } else if (cameraRotation == 180.0f) {
                x = -motionEvent.getY();
                f2 = this.mLastFocus;
            } else {
                x = -motionEvent.getX();
                f = this.mLastFocus;
            }
            f3 = x - f;
            if (!z2 && (getContext() instanceof IPoint)) {
                ((IPoint) getContext()).move((int) f3);
            }
            this.mLastFocus = x;
            this.mLastRotation = cameraRotation;
        }
        x = motionEvent.getY();
        f2 = this.mLastFocus;
        f3 = f2 - x;
        if (!z2) {
            ((IPoint) getContext()).move((int) f3);
        }
        this.mLastFocus = x;
        this.mLastRotation = cameraRotation;
    }

    private void init(Context context) {
        getHolder().addCallback(this.mSurfaceHolderCallback);
        this.mCameraProxy = new CameraProxy((Activity) context);
    }

    private void setAspectRatio(int i, int i2) {
        if (i < 0 || i2 < 0) {
            throw new IllegalArgumentException("Size cannot be negative.");
        }
        this.mRatioWidth = i;
        this.mRatioHeight = i2;
        requestLayout();
    }

    public CameraProxy getCameraProxy() {
        return this.mCameraProxy;
    }

    public float getCameraRotation() {
        return (450.0f - getCameraProxy().getLatestRotation()) % 360.0f;
    }

    @Override
    protected void onMeasure(int i, int i2) {
        int i3;
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (this.mRatioWidth == 0 || (i3 = this.mRatioHeight) == 0) {
            setMeasuredDimension(size, size2);
        } else if (size < size2) {
            setMeasuredDimension(size, (int) (size / ((Math.min(r0, i3) * 1.0f) / Math.max(this.mRatioWidth, this.mRatioHeight))));
        } else {
            setMeasuredDimension((int) (size2 * ((Math.max(r0, i3) * 1.0f) / Math.min(this.mRatioWidth, this.mRatioHeight))), size2);
        }
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() == 1) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.mCameraProxy.focusOnPoint((int) motionEvent.getX(), (int) motionEvent.getY(), getWidth(), getHeight());
                if (getContext() instanceof IPoint) {
                    ((IPoint) getContext()).point((int) motionEvent.getX(), (int) motionEvent.getY());
                }
                handelMove(motionEvent, true);
            } else if (action == 2) {
                handelMove(motionEvent, false);
            }
            return true;
        }
        int action2 = motionEvent.getAction() & 255;
        if (action2 == 2) {
            float fingerSpacing = getFingerSpacing(motionEvent);
            float f = this.mOldDistance;
            if (fingerSpacing > f) {
                this.mCameraProxy.handleZoom(true);
            } else if (fingerSpacing < f) {
                this.mCameraProxy.handleZoom(false);
            }
            this.mOldDistance = fingerSpacing;
        } else if (action2 == 5) {
            this.mOldDistance = getFingerSpacing(motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }
}
