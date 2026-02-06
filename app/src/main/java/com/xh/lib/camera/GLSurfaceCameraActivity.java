package com.xh.lib.camera;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.hardware.Camera;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Environment;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.animation.ScaleAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.xh.lib.camera.camera.CameraProxy;
import com.xh.lib.camera.camera.CameraSurfaceView;
import com.xh.lib.camera.dao.IPoint;
import com.xh.lib.camera.dao.IRotateChange;
import com.xh.lib.camera.util.CameraUtils;
import com.xh.lib.camera.util.ImageUtils;
import com.xh.lib.camera.util.OnClickHelper;
import com.yalantis.ucrop.UCrop;
import com.zaze.utils.FileUtil;
import java.io.File;
import java.io.IOException;

public class GLSurfaceCameraActivity extends AppCompatActivity implements View.OnClickListener, IRotateChange, IPoint {
    public static final String CAMERA_FACING = "CAMERA_FACING";
    private static final int EXPOSURE_DEF = 5;
    private static final int EXPOSURE_MAX = 20;
    private static final int EXPOSURE_MIN = -5;
    private static final String TAG = "TEST";
    private ImageView back;
    private int compensate;
    private int height;
    private ImageView ivFloat;
    private CameraProxy mCameraProxy;
    private CameraSurfaceView mCameraView;
    private ImageView mTakePictureIv;
    private FrameLayout.LayoutParams params;
    private int width;
    private boolean canClick = true;
    private final Camera.PictureCallback mPictureCallback = new Camera.PictureCallback() {
        @Override
        public void onPictureTaken(byte[] bArr, Camera camera) throws IOException {
            Log.d("TEST", "onPictureTaken: callback");
            GLSurfaceCameraActivity.this.mCameraProxy.startPreview(GLSurfaceCameraActivity.this.mCameraView.getHolder());
            new ImageSaveTask().execute(bArr);
        }
    };

    private class ImageSaveTask extends AsyncTask<byte[], Void, String> {
        private ImageSaveTask() {
        }

        @Override
        protected String doInBackground(byte[]... bArr) throws Throwable {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr[0], 0, bArr[0].length);
            Log.d("TEST", "BitmapFactory.decodeByteArray time: " + (System.currentTimeMillis() - jCurrentTimeMillis));
            int latestRotation = GLSurfaceCameraActivity.this.mCameraProxy.getLatestRotation();
            Log.d("TEST", "LatestRotation: " + latestRotation);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            Bitmap bitmapRotateBitmap = ImageUtils.rotateBitmap(bitmapDecodeByteArray, latestRotation, GLSurfaceCameraActivity.this.mCameraProxy.isFrontCamera(), true);
            Log.d("TEST", "rotateBitmap time: " + (System.currentTimeMillis() - jCurrentTimeMillis2));
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            GLSurfaceCameraActivity gLSurfaceCameraActivity = GLSurfaceCameraActivity.this;
            String strSaveBitmap = ImageUtils.saveBitmap(gLSurfaceCameraActivity, bitmapRotateBitmap, gLSurfaceCameraActivity.getCameraCacheDir());
            Log.d("TEST", "saveBitmap time: " + (System.currentTimeMillis() - jCurrentTimeMillis3));
            return strSaveBitmap;
        }

        @Override
        protected void onPostExecute(String str) {
            Log.d("TEST", "onPostExecute path: " + str);
            String cropSavePath = GLSurfaceCameraActivity.this.getCropSavePath();
            FileUtil.reCreateFile(cropSavePath);
            PhotoCropAct.openSimple(UCrop.of(Uri.fromFile(new File(str)), Uri.fromFile(new File(cropSavePath))), GLSurfaceCameraActivity.this);
            GLSurfaceCameraActivity.this.canClick = true;
        }
    }

    private void animate() {
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.3f, 1.0f, 1.3f, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(300L);
        scaleAnimation.setRepeatCount(1);
        scaleAnimation.setRepeatMode(2);
        scaleAnimation.setInterpolator(new LinearInterpolator());
        this.ivFloat.startAnimation(scaleAnimation);
    }

    private String getCameraCacheDir() {
        return getFilesDir().getAbsolutePath() + "/camera";
    }

    private String getCropSavePath() {
        return Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM) + "/crop/temp.jpg";
    }

    public static Intent getIntent(int i) {
        Intent intent = new Intent();
        intent.putExtra("CAMERA_FACING", i);
        return intent;
    }

    private void initDensityAdaptation() {
    }

    private void initView() {
        this.compensate = getResources().getDimensionPixelOffset(R.dimen.compensate);
        this.mTakePictureIv = (ImageView) findViewById(R.id.take_picture_iv);
        this.back = (ImageView) findViewById(R.id.back);
        this.mTakePictureIv.setOnClickListener(this);
        this.back.setOnClickListener(this);
        this.mCameraView = (CameraSurfaceView) findViewById(R.id.camera_view);
        ImageView imageView = (ImageView) findViewById(R.id.iv_float);
        this.ivFloat = imageView;
        this.params = (FrameLayout.LayoutParams) imageView.getLayoutParams();
        this.mCameraProxy = this.mCameraView.getCameraProxy();
        DisplayMetrics defaultDisplay = CameraUtils.INSTANCE.getDefaultDisplay(this);
        this.height = defaultDisplay.heightPixels;
        this.width = defaultDisplay.widthPixels;
        Intent intent = getIntent();
        if (intent != null) {
            if (this.mCameraProxy.getCameraFacing() != intent.getIntExtra("CAMERA_FACING", 0)) {
                this.mCameraProxy.switchCamera();
            }
        }
    }

    private void initWindow() {
        CameraUtils.INSTANCE.setImmersion(this, true, true, false, R.color.transparent, R.color.transparent);
    }

    public static void open(Activity activity, int i, int i2) {
        Intent intent = getIntent(i);
        intent.setClass(activity, GLSurfaceCameraActivity.class);
        activity.startActivityForResult(intent, i2);
    }

    @Override
    public void focus() {
        ImageView imageView = this.ivFloat;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    @Override
    public void initExposure(final int i, final int i2) {
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                int iMin = Math.min(i2, 20);
                int iMax = Math.max(i, -5);
                if (iMin - iMax <= 0) {
                    return;
                }
                GLSurfaceCameraActivity.this.initExposureDialog(iMin, iMax, (5 < iMax || 5 > iMin) ? 0 : 5);
            }
        });
    }

    public void initExposureDialog(int i, int i2, int i3) {
    }

    @Override
    public void move(int i) {
        int i2 = (int) (i * 0.2f);
        if (i2 == 0) {
            return;
        }
        showExposureDialog(i2);
    }

    @Override
    protected void onActivityResult(int i, int i2, Intent intent) {
        Throwable error;
        super.onActivityResult(i, i2, intent);
        if (i2 == -1 && i == 69) {
            Log.i("TEST", "resultUri: " + UCrop.getOutput(intent));
            setResult(i2, intent);
            finish();
            return;
        }
        if (i2 != 96 || (error = UCrop.getError(intent)) == null) {
            return;
        }
        Log.i("TEST", "resultUri cropError", error);
        Toast.makeText(this, "" + error.getMessage(), 1).show();
    }

    @Override
    public void onClick(View view) {
        if (OnClickHelper.isFastDoubleClickShowTips() || view == null) {
            return;
        }
        if (view != this.mTakePictureIv) {
            if (view == this.back) {
                setResult(0);
                finish();
                return;
            }
            return;
        }
        if (!this.canClick) {
            Toast.makeText(this, "已经拍照请稍后", 0).show();
        } else {
            this.canClick = false;
            this.mCameraProxy.takePicture(this.mPictureCallback);
        }
    }

    @Override
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initWindow();
        initDensityAdaptation();
        setContentView(R.layout.activity_glsurface_camera);
        initView();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        CameraProxy cameraProxy = this.mCameraProxy;
        if (cameraProxy != null) {
            cameraProxy.releaseCamera();
        }
    }

    @Override
    public void point(int i, int i2) {
        ImageView imageView = this.ivFloat;
        if (imageView == null || imageView.getVisibility() == 0) {
            return;
        }
        int i3 = this.compensate;
        if (i < i3) {
            this.params.leftMargin = 0;
        } else {
            int i4 = i + i3;
            int i5 = this.width;
            if (i4 > i5) {
                this.params.leftMargin = i5 - (i3 * 2);
            } else {
                this.params.leftMargin = i - i3;
            }
        }
        int i6 = this.compensate;
        if (i2 < i6) {
            this.params.topMargin = 0;
        } else if (i2 + i6 > this.height) {
            this.params.topMargin = i2 - (i6 * 2);
        } else {
            this.params.topMargin = i2 - i6;
        }
        this.ivFloat.setLayoutParams(this.params);
        this.ivFloat.setVisibility(0);
        animate();
    }

    @Override
    public void rotate(int i) {
    }

    public void showExposureDialog(int i) {
    }
}
