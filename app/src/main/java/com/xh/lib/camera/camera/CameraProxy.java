package com.xh.lib.camera.camera;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.SurfaceHolder;
import com.xh.lib.camera.dao.IPoint;
import com.xh.lib.camera.dao.IRotateChange;
import com.xh.lib.camera.util.CameraUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class CameraProxy implements Camera.AutoFocusCallback {
    private static final String TAG = "CameraProxy";
    private final Activity mActivity;
    private Camera mCamera;
    private int mCameraId;
    private final Camera.CameraInfo mCameraInfo;
    private int mLatestRotation;
    private Camera.Parameters mParameters;
    private byte[] mPreviewBuffer;
    private Camera.PreviewCallback mPreviewCallback;
    private int mPreviewHeight;
    private int mPreviewWidth;
    private final Comparator<Camera.Size> sizeComparable;

    public CameraProxy(Activity activity) {
        this(activity, 0);
    }

    public CameraProxy(Activity activity, int i) {
        this.mCameraInfo = new Camera.CameraInfo();
        this.mPreviewWidth = 1440;
        this.mPreviewHeight = 1080;
        this.mLatestRotation = -1;
        this.sizeComparable = new Comparator<Camera.Size>() {
            @Override
            public int compare(Camera.Size size, Camera.Size size2) {
                return size.width - size2.width;
            }
        };
        this.mActivity = activity;
        this.mCameraId = i;
    }

    private Camera.Size findFitPicSize(List<Camera.Size> list, int i, float f) {
        Collections.sort(list, this.sizeComparable);
        return getSuitableSize(list, i, f);
    }

    private Camera.Size findFitPreviewSize(List<Camera.Size> list, float f) {
        Collections.sort(list, this.sizeComparable);
        return getSuitableSize(list, -1, f);
    }

    private Camera.Size getSuitableSize(List<Camera.Size> list, int i, float f) {
        int i2 = i > 0 ? 0 : -1;
        float f2 = 2.14748365E9f;
        for (int i3 = 0; i3 < list.size(); i3++) {
            Camera.Size size = list.get(i3);
            Log.v("CameraProxy", "SupportedSize width: " + size.width + ", height: " + size.height + ", minWidth: " + i);
            if (i <= 0 || i <= size.width) {
                if (f2 == 0.0f) {
                    i2 = i3;
                } else {
                    float fAbs = Math.abs(f - ((size.width * 1.0f) / size.height));
                    if (fAbs <= f2) {
                        i2 = i3;
                        f2 = fAbs;
                    }
                }
            }
        }
        return i2 == -1 ? getSuitableSize(list, -1, f) : list.get(i2);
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
            DisplayMetrics defaultDisplay = CameraUtils.INSTANCE.getDefaultDisplay(this.mActivity);
            this.mPreviewWidth = defaultDisplay.heightPixels;
            int i = defaultDisplay.widthPixels;
            this.mPreviewHeight = i;
            float f = (this.mPreviewWidth * 1.0f) / i;
            Log.d("CameraProxy", "screenWidth: " + this.mPreviewWidth + ", screenHeight: " + this.mPreviewHeight);
            Camera.Size sizeFindFitPreviewSize = findFitPreviewSize(this.mParameters.getSupportedPreviewSizes(), f);
            this.mPreviewWidth = sizeFindFitPreviewSize.width;
            int i2 = sizeFindFitPreviewSize.height;
            this.mPreviewHeight = i2;
            this.mParameters.setPreviewSize(this.mPreviewWidth, i2);
            Log.d("CameraProxy", "PreviewWidth: " + this.mPreviewWidth + ", PreviewHeight: " + this.mPreviewHeight + ", rate: " + f);
            Camera.Size sizeFindFitPicSize = findFitPicSize(this.mParameters.getSupportedPictureSizes(), this.mPreviewWidth, f);
            this.mParameters.setPictureSize(sizeFindFitPicSize.width, sizeFindFitPicSize.height);
            Log.d("CameraProxy", "pictureWidth: " + sizeFindFitPicSize.width + ", pictureHeight: " + sizeFindFitPicSize.height);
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
        int i2 = this.mCameraInfo.facing == 1 ? (360 - ((this.mCameraInfo.orientation + i) % 360)) % 360 : ((this.mCameraInfo.orientation - i) + 360) % 360;
        Log.d("CameraProxy", "setDisplayOrientation rotation: " + rotation + "; result: " + i2);
        this.mCamera.setDisplayOrientation(i2);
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

    public int getCameraFacing() {
        return this.mCameraInfo.facing;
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
        setPictureRotate(this.mActivity.getWindowManager().getDefaultDisplay().getRotation());
    }

    public void releaseCamera() {
        if (this.mCamera != null) {
            Log.v("CameraProxy", "releaseCamera");
            this.mCamera.setPreviewCallback(null);
            this.mCamera.stopPreview();
            this.mCamera.release();
            this.mCamera = null;
        }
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
