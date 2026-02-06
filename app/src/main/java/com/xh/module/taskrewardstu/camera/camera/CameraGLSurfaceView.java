package com.xh.module.taskrewardstu.camera.camera;

import android.app.Activity;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import com.xh.module.taskrewardstu.camera.dao.IPoint;
import com.xh.module.taskrewardstu.camera.util.OpenGLUtils;
import java.io.IOException;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

public class CameraGLSurfaceView extends GLSurfaceView implements GLSurfaceView.Renderer, SurfaceTexture.OnFrameAvailableListener {
    private static final String TAG = "CameraGLSurfaceView";
    private Context context;
    private CameraProxy mCameraProxy;
    private CameraDrawer mDrawer;
    private float mLastFocus;
    private float mLastRotation;
    private float mOldDistance;
    private int mRatioHeight;
    private int mRatioWidth;
    private SurfaceTexture mSurfaceTexture;
    private int mTextureId;

    public CameraGLSurfaceView(Context context) {
        this(context, null);
    }

    public CameraGLSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mRatioWidth = 0;
        this.mRatioHeight = 0;
        this.mTextureId = -1;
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
            if (!z2) {
                Object obj = this.context;
                if (obj instanceof IPoint) {
                    ((IPoint) obj).move((int) f3);
                }
            }
            this.mLastFocus = x;
            this.mLastRotation = cameraRotation;
        }
        x = motionEvent.getY();
        f2 = this.mLastFocus;
        f3 = f2 - x;
        if (!z2) {
        }
        this.mLastFocus = x;
        this.mLastRotation = cameraRotation;
    }

    private void init(Context context) {
        this.context = context;
        this.mCameraProxy = new CameraProxy((Activity) context);
        setEGLContextClientVersion(2);
        setRenderer(this);
        setRenderMode(0);
    }

    private void setAspectRatio(int i, int i2) {
        if (i < 0 || i2 < 0) {
            throw new IllegalArgumentException("Size cannot be negative.");
        }
        this.mRatioWidth = i;
        this.mRatioHeight = i2;
        post(new Runnable() {
            @Override
            public void run() {
                CameraGLSurfaceView.this.requestLayout();
            }
        });
    }

    public CameraProxy getCameraProxy() {
        return this.mCameraProxy;
    }

    public float getCameraRotation() {
        return (450.0f - getCameraProxy().getLatestRotation()) % 360.0f;
    }

    public SurfaceTexture getSurfaceTexture() {
        return this.mSurfaceTexture;
    }

    @Override
    public void onDrawFrame(GL10 gl10) {
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16640);
        this.mSurfaceTexture.updateTexImage();
        this.mDrawer.draw(this.mTextureId, this.mCameraProxy.isFrontCamera());
    }

    @Override
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        requestRender();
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
    public void onSurfaceChanged(GL10 gl10, int i, int i2) throws IOException {
        int previewWidth = this.mCameraProxy.getPreviewWidth();
        int previewHeight = this.mCameraProxy.getPreviewHeight();
        Log.d("CameraGLSurfaceView", "onSurfaceChanged. width: " + i + ", height: " + i2 + ", ----" + previewWidth + ", ----" + previewHeight);
        if (i > i2) {
            setAspectRatio(previewWidth, previewHeight);
        } else {
            setAspectRatio(previewHeight, previewWidth);
        }
        GLES20.glViewport(0, 0, i, i2);
        this.mCameraProxy.startPreview(this.mSurfaceTexture);
    }

    @Override
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        this.mTextureId = OpenGLUtils.getExternalOESTextureID();
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.mTextureId);
        this.mSurfaceTexture = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(this);
        this.mCameraProxy.openCamera();
        this.mDrawer = new CameraDrawer();
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() == 1) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.mCameraProxy.focusOnPoint((int) motionEvent.getX(), (int) motionEvent.getY(), getWidth(), getHeight());
                Object obj = this.context;
                if (obj instanceof IPoint) {
                    ((IPoint) obj).point((int) motionEvent.getX(), (int) motionEvent.getY());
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
