package com.xh.module.taskrewardstu.camera.camera;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.util.Log;
import android.view.OrientationEventListener;
import android.view.SurfaceHolder;
import com.xh.module.taskrewardstu.camera.dao.IPoint;
import com.xh.module.taskrewardstu.camera.dao.IRotateChange;
import com.xh.module.taskrewardstu.camera.util.VirtualKeyUtil;
import com.xh.xhcore.common.util.DensityUtil;
import com.xh.xhcore.common.util.XHScreenUtil;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CameraProxy implements Camera.AutoFocusCallback {
    private static final String TAG = "CameraProxy";
    private Activity mActivity;
    private Camera mCamera;
    private OrientationEventListener mOrientationEventListener;
    private Camera.Parameters mParameters;
    private byte[] mPreviewBuffer;
    private Camera.PreviewCallback mPreviewCallback;
    private float mPreviewScale;
    private Camera.CameraInfo mCameraInfo = new Camera.CameraInfo();
    private int mCameraId = 0;
    private int mPreviewWidth = 1440;
    private int mPreviewHeight = 1080;
    private int mLatestRotation = -1;

    public CameraProxy(Activity activity) {
        this.mActivity = activity;
        this.mOrientationEventListener = new OrientationEventListener(this.mActivity) {
            @Override
            public void onOrientationChanged(int i) {
                CameraProxy.this.setPictureRotate(i);
            }
        };
    }

    private Camera.Size getSuitableSize(List<Camera.Size> list) {
        double densityScale = DensityUtil.getDensityScale();
        double d = 2.147483647E9d;
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            Camera.Size size = list.get(i2);
            double d2 = size.height - (size.width * this.mPreviewScale);
            Log.v("CameraProxy", "SupportedSize, width: " + size.width + ", height: " + size.height);
            if (0.0d == d2) {
                double dAbs = Math.abs(this.mPreviewWidth - (size.width * densityScale));
                if (dAbs == 0.0d) {
                    return size;
                }
                if (d > dAbs) {
                    i = i2;
                    d = dAbs;
                }
            }
        }
        return list.get(i);
    }

    private Camera.Size getSuitableSize1(List<Camera.Size> list) {
        double d = 1.0d;
        double d2 = 2.147483647E9d;
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            Camera.Size size = list.get(i2);
            double dAbs = Math.abs(((size.width * 1.0f) / size.height) - ((Math.max(this.mPreviewWidth, this.mPreviewHeight) * 1.0f) / Math.min(this.mPreviewWidth, this.mPreviewHeight)));
            Log.v("CameraProxy", "SupportedSize, width: " + size.width + ", height: " + size.height);
            double dAbs2 = (double) Math.abs(Math.min(this.mPreviewWidth, this.mPreviewHeight) - size.height);
            if (0.0d == dAbs && dAbs2 == 0.0d) {
                return size;
            }
            if (d2 > dAbs2 && d > dAbs) {
                i = i2;
                d = dAbs;
                d2 = dAbs2;
            }
        }
        return list.get(i);
    }

    private void initConfig() {
        Log.v("CameraProxy", "initConfig");
        try {
            Camera.Parameters parameters = this.mCamera.getParameters();
            this.mParameters = parameters;
            if (this.mActivity instanceof IPoint) {
                ((IPoint) this.mActivity).initExposure(parameters.getMinExposureCompensation(), this.mParameters.getMaxExposureCompensation());
            }
            List<String> supportedFlashModes = this.mParameters.getSupportedFlashModes();
            if (supportedFlashModes != null && supportedFlashModes.contains("off")) {
                this.mParameters.setFlashMode("off");
            }
            List<String> supportedFocusModes = this.mParameters.getSupportedFocusModes();
            if (supportedFocusModes != null && supportedFocusModes.contains("auto")) {
                this.mParameters.setFocusMode("auto");
            }
            this.mParameters.setPreviewFormat(17);
            this.mParameters.setPictureFormat(256);
            this.mParameters.setExposureCompensation(0);
            this.mPreviewWidth = XHScreenUtil.getScreenHeight() + VirtualKeyUtil.getNavigationBarHeight(this.mActivity);
            int screenWidth = XHScreenUtil.getScreenWidth();
            this.mPreviewHeight = screenWidth;
            this.mPreviewScale = (screenWidth * 1.0f) / this.mPreviewWidth;
            Log.d("CameraProxy", "screenWidth: " + this.mPreviewWidth + ", screenHeight: " + this.mPreviewHeight + ",scale：" + this.mPreviewScale);
            Camera.Size suitableSize1 = getSuitableSize1(this.mParameters.getSupportedPreviewSizes());
            this.mPreviewWidth = suitableSize1.width;
            int i = suitableSize1.height;
            this.mPreviewHeight = i;
            this.mParameters.setPreviewSize(this.mPreviewWidth, i);
            Log.d("CameraProxy", "previewWidth: " + this.mPreviewWidth + ", previewHeight: " + this.mPreviewHeight);
            Camera.Size suitableSize12 = getSuitableSize1(this.mParameters.getSupportedPictureSizes());
            this.mParameters.setPictureSize(suitableSize12.width, suitableSize12.height);
            Log.d("CameraProxy", "pictureWidth: " + suitableSize12.width + ", pictureHeight: " + suitableSize12.height);
            this.mCamera.setParameters(this.mParameters);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void setDisplayOrientation() {
        if (this.mCamera == null) {
            return;
        }
        int rotation = this.mActivity.getWindowManager().getDefaultDisplay().getRotation();
        int i = 0;
        if (rotation != 0) {
            if (rotation == 1) {
                i = 90;
            } else if (rotation == 2) {
                i = 180;
            } else if (rotation == 3) {
                i = 270;
            }
        }
        this.mCamera.setDisplayOrientation(this.mCameraInfo.facing == 1 ? (360 - ((this.mCameraInfo.orientation + i) % 360)) % 360 : ((this.mCameraInfo.orientation - i) + 360) % 360);
    }

    private void setPictureRotate(int i) {
        if (i == -1) {
            return;
        }
        int i2 = ((i + 45) / 90) * 90;
        int i3 = this.mCameraInfo.facing == 1 ? ((this.mCameraInfo.orientation - i2) + 360) % 360 : (this.mCameraInfo.orientation + i2) % 360;
        if (this.mLatestRotation != i3) {
            this.mLatestRotation = i3;
            ComponentCallbacks2 componentCallbacks2 = this.mActivity;
            if (componentCallbacks2 instanceof IRotateChange) {
                ((IRotateChange) componentCallbacks2).rotate(i3);
            }
        }
    }

    public void focusOnPoint(int i, int i2, int i3, int i4) {
        Log.v("CameraProxy", "touch point (" + i + ", " + i2 + ")");
        Camera camera = this.mCamera;
        if (camera == null) {
            return;
        }
        try {
            Camera.Parameters parameters = camera.getParameters();
            if (parameters.getMaxNumFocusAreas() > 0) {
                int iMin = Math.min(i3, i4) >> 3;
                int i5 = i - iMin;
                int i6 = i2 - iMin;
                int i7 = i + iMin;
                int i8 = i2 + iMin;
                int i9 = 1000;
                int i10 = ((i5 * 2000) / i3) - 1000;
                int i11 = ((i6 * 2000) / i4) - 1000;
                int i12 = ((i7 * 2000) / i3) - 1000;
                int i13 = ((i8 * 2000) / i4) - 1000;
                if (i10 < -1000) {
                    i10 = -1000;
                }
                if (i11 < -1000) {
                    i11 = -1000;
                }
                if (i12 > 1000) {
                    i12 = 1000;
                }
                if (i13 <= 1000) {
                    i9 = i13;
                }
                Log.d("CameraProxy", "focus area (" + i10 + ", " + i11 + ", " + i12 + ", " + i9 + ")");
                ArrayList arrayList = new ArrayList();
                arrayList.add(new Camera.Area(new Rect(i10, i11, i12, i9), 600));
                parameters.setFocusAreas(arrayList);
            }
            try {
                this.mCamera.cancelAutoFocus();
                this.mCamera.setParameters(parameters);
                this.mCamera.autoFocus(this);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public Camera getCamera() {
        return this.mCamera;
    }

    public int getLatestRotation() {
        int i = this.mLatestRotation;
        if (-1 == i) {
            return 90;
        }
        return i;
    }

    public int getPreviewHeight() {
        return this.mPreviewHeight;
    }

    public int getPreviewWidth() {
        return this.mPreviewWidth;
    }

    public void handleZoom(boolean z) {
        try {
            if (this.mParameters == null || !this.mParameters.isZoomSupported()) {
                Log.i("CameraProxy", "zoom not supported");
                return;
            }
            int maxZoom = this.mParameters.getMaxZoom();
            int zoom = this.mParameters.getZoom();
            if (z && zoom < maxZoom) {
                zoom++;
            } else if (zoom > 0) {
                zoom--;
            }
            Log.d("CameraProxy", "handleZoom: zoom: " + zoom);
            this.mParameters.setZoom(zoom);
            this.mCamera.setParameters(this.mParameters);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean isFrontCamera() {
        return this.mCameraInfo.facing == 1;
    }

    @Override
    public void onAutoFocus(boolean z, Camera camera) {
        Log.d("CameraProxy", "onAutoFocus: " + z);
        ComponentCallbacks2 componentCallbacks2 = this.mActivity;
        if (componentCallbacks2 instanceof IPoint) {
            ((IPoint) componentCallbacks2).focus();
        }
    }

    public void openCamera() {
        Log.d("CameraProxy", "openCamera cameraId: " + this.mCameraId);
        this.mCamera = Camera.open(this.mCameraId);
        Camera.getCameraInfo(this.mCameraId, this.mCameraInfo);
        initConfig();
        setDisplayOrientation();
        Log.d("CameraProxy", "openCamera enable mOrientationEventListener");
        this.mOrientationEventListener.enable();
    }

    public void releaseCamera() {
        if (this.mCamera != null) {
            Log.v("CameraProxy", "releaseCamera");
            this.mCamera.setPreviewCallback(null);
            this.mCamera.stopPreview();
            this.mCamera.release();
            this.mCamera = null;
        }
        this.mOrientationEventListener.disable();
    }

    public void setExposureCompensation(int i) {
        try {
            Log.d("CameraProxy", "setExposureCompensation() called with: exp = [" + i + "]");
            this.mParameters.setExposureCompensation(i);
            this.mCamera.setParameters(this.mParameters);
        } catch (Exception unused) {
        }
    }

    public void setPreviewCallback(Camera.PreviewCallback previewCallback) {
        this.mPreviewCallback = previewCallback;
        if (this.mPreviewBuffer == null) {
            this.mPreviewBuffer = new byte[((this.mPreviewWidth * this.mPreviewHeight) * 3) / 2];
        }
        Camera camera = this.mCamera;
        if (camera == null) {
            return;
        }
        camera.addCallbackBuffer(this.mPreviewBuffer);
        this.mCamera.setPreviewCallbackWithBuffer(this.mPreviewCallback);
    }

    public void startPreview(SurfaceTexture surfaceTexture) throws IOException {
        if (this.mCamera != null) {
            Log.v("CameraProxy", "startPreview");
            try {
                this.mCamera.setPreviewTexture(surfaceTexture);
            } catch (IOException e) {
                e.printStackTrace();
            }
            try {
                this.mCamera.startPreview();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public void startPreview(SurfaceHolder surfaceHolder) throws IOException {
        if (this.mCamera != null) {
            Log.v("CameraProxy", "startPreview");
            try {
                this.mCamera.setPreviewDisplay(surfaceHolder);
            } catch (IOException e) {
                e.printStackTrace();
            }
            this.mCamera.startPreview();
        }
    }

    public void stopPreview() {
        if (this.mCamera != null) {
            Log.v("CameraProxy", "stopPreview");
            this.mCamera.stopPreview();
        }
    }

    public void switchCamera() {
        this.mCameraId ^= 1;
        releaseCamera();
        openCamera();
    }

    public void takePicture(Camera.PictureCallback pictureCallback) {
        try {
            if (this.mCamera == null) {
                return;
            }
            this.mCamera.takePicture(null, null, pictureCallback);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
