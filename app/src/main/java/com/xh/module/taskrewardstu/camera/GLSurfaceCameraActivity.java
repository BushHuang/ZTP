package com.xh.module.taskrewardstu.camera;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.hardware.Camera;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.animation.LinearInterpolator;
import android.view.animation.ScaleAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Toast;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.camera.camera.CameraProxy;
import com.xh.module.taskrewardstu.camera.camera.CameraSurfaceView;
import com.xh.module.taskrewardstu.camera.dao.IPoint;
import com.xh.module.taskrewardstu.camera.dao.IRotateChange;
import com.xh.module.taskrewardstu.camera.dialog.ExposureView;
import com.xh.module.taskrewardstu.camera.util.ImageUtils;
import com.xh.module.taskrewardstu.camera.util.OnClickHelper;
import com.xh.module.taskrewardstu.camera.util.VirtualKeyUtil;
import com.xh.module.taskrewardstu.camera.widget.DragImageView;
import com.xh.module.taskrewardstu.event.TakePhotoResultEvent;
import com.xh.response.libcommon.utils.EventBusUtil;
import com.xh.xhcore.common.adaptation.TextViewAdaptationUtil;
import com.xh.xhcore.common.config.XHAppConfigProxy;
import com.xh.xhcore.common.util.DensityUtil;
import com.xh.xhcore.common.util.XHScreenUtil;
import java.io.File;
import java.io.IOException;

public class GLSurfaceCameraActivity extends Activity implements View.OnClickListener, IRotateChange, IPoint {
    public static final String CAMERA_CACHE_PATH = "cache_path";
    public static final String CAMERA_TAG = "tag";
    private static final int EXPOSURE_DEF = 5;
    private static final int EXPOSURE_MAX = 20;
    private static final int EXPOSURE_MIN = -5;
    private static final int REQ_EDITE = 291;
    private static final String TAG = "TEST";
    private ImageView back;
    private ImageView back1;
    private ImageView back2;
    private ImageView back3;
    private int compensate;
    private DragImageView dragview;
    private DragImageView dragview1;
    private DragImageView dragview2;
    private DragImageView dragview3;
    private ExposureView exposureView;
    private int height;
    private ImageView ivFloat;
    private CameraProxy mCameraProxy;
    private CameraSurfaceView mCameraView;
    private ImageView mTakePictureIv;
    private ImageView mTakePictureIv1;
    private ImageView mTakePictureIv2;
    private ImageView mTakePictureIv3;
    private FrameLayout.LayoutParams params;
    private RelativeLayout parent;
    private RelativeLayout parent1;
    private RelativeLayout parent2;
    private RelativeLayout parent3;
    private String tag;
    private int width;
    private boolean canClick = true;
    private boolean isRun = true;
    private int time = 0;
    private String saveDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM) + File.separator + "Camera" + File.separator;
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
            GLSurfaceCameraActivity.this.getIntent();
            GLSurfaceCameraActivity gLSurfaceCameraActivity = GLSurfaceCameraActivity.this;
            String strSaveBitmap = ImageUtils.saveBitmap(gLSurfaceCameraActivity, bitmapRotateBitmap, gLSurfaceCameraActivity.getSaveDir());
            Log.d("TEST", "saveBitmap time: " + (System.currentTimeMillis() - jCurrentTimeMillis3));
            return strSaveBitmap;
        }

        @Override
        protected void onPostExecute(String str) {
            EventBusUtil.send(new TakePhotoResultEvent(GLSurfaceCameraActivity.this.tag, str));
            GLSurfaceCameraActivity.this.finish();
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

    private void change() {
        this.dragview.postDelayed(new Runnable() {
            @Override
            public final void run() {
                this.f$0.lambda$change$0$GLSurfaceCameraActivity();
            }
        }, 500L);
    }

    private String getSaveDir() {
        return this.saveDir;
    }

    private String getSavePath() {
        return this.saveDir;
    }

    private void initDensityAdaptation() throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        if (XHAppConfigProxy.getInstance().isDensityModeEnable()) {
            DensityUtil.setDefault(this);
        }
        if (TextViewAdaptationUtil.isNoteCreatedNewVersion()) {
            TextViewAdaptationUtil.onActivityCreate(this);
        }
    }

    private void initView() {
        this.compensate = getResources().getDimensionPixelOffset(R.dimen.dp_26);
        this.mTakePictureIv = (ImageView) findViewById(R.id.take_picture_iv);
        this.mTakePictureIv1 = (ImageView) findViewById(R.id.take_picture_iv1);
        this.mTakePictureIv2 = (ImageView) findViewById(R.id.take_picture_iv2);
        this.mTakePictureIv3 = (ImageView) findViewById(R.id.take_picture_iv3);
        this.exposureView = (ExposureView) findViewById(R.id.exposureView);
        this.back = (ImageView) findViewById(R.id.back);
        this.back1 = (ImageView) findViewById(R.id.back1);
        this.back2 = (ImageView) findViewById(R.id.back2);
        this.back3 = (ImageView) findViewById(R.id.back3);
        this.mTakePictureIv.setOnClickListener(this);
        this.mTakePictureIv1.setOnClickListener(this);
        this.mTakePictureIv2.setOnClickListener(this);
        this.mTakePictureIv3.setOnClickListener(this);
        this.back.setOnClickListener(this);
        this.back1.setOnClickListener(this);
        this.back2.setOnClickListener(this);
        this.back3.setOnClickListener(this);
        this.mCameraView = (CameraSurfaceView) findViewById(R.id.camera_view);
        this.dragview = (DragImageView) findViewById(R.id.dragview);
        this.dragview1 = (DragImageView) findViewById(R.id.dragview1);
        this.dragview2 = (DragImageView) findViewById(R.id.dragview2);
        this.dragview3 = (DragImageView) findViewById(R.id.dragview3);
        this.parent = (RelativeLayout) findViewById(R.id.parent);
        this.parent1 = (RelativeLayout) findViewById(R.id.parent1);
        this.parent2 = (RelativeLayout) findViewById(R.id.parent2);
        this.parent3 = (RelativeLayout) findViewById(R.id.parent3);
        ImageView imageView = (ImageView) findViewById(R.id.iv_float);
        this.ivFloat = imageView;
        this.params = (FrameLayout.LayoutParams) imageView.getLayoutParams();
        this.mCameraProxy = this.mCameraView.getCameraProxy();
        this.height = XHScreenUtil.getScreenHeight() + VirtualKeyUtil.getNavigationBarHeight(this);
        this.width = XHScreenUtil.getScreenWidth();
        Intent intent = getIntent();
        if (intent != null) {
            String stringExtra = intent.getStringExtra("cache_path");
            if (!TextUtils.isEmpty(stringExtra)) {
                this.saveDir = stringExtra;
            }
            this.tag = intent.getStringExtra("tag");
        }
    }

    private void initWindow() {
        Window window = getWindow();
        window.clearFlags(201326592);
        window.getDecorView().setSystemUiVisibility(1792);
        window.addFlags(Integer.MIN_VALUE);
        if (Build.VERSION.SDK_INT >= 21) {
            window.setStatusBarColor(0);
            window.setNavigationBarColor(0);
        }
    }

    public static void open(Activity activity, String str, String str2) {
        Intent intent = new Intent(activity, (Class<?>) GLSurfaceCameraActivity.class);
        if (!TextUtils.isEmpty(str2)) {
            intent.putExtra("cache_path", str2);
        }
        intent.putExtra("tag", str);
        activity.startActivity(intent);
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
        this.exposureView.init(i2, i, i3);
        ExposureView.CallBack callBack = new ExposureView.CallBack() {
            @Override
            public void onChange(int i4) {
                if (GLSurfaceCameraActivity.this.mCameraProxy != null) {
                    GLSurfaceCameraActivity.this.mCameraProxy.setExposureCompensation(i4);
                }
            }
        };
        this.exposureView.setMCallBack(callBack);
        if (i3 != 0) {
            callBack.onChange(i3);
        }
    }

    public void lambda$change$0$GLSurfaceCameraActivity() {
        DragImageView dragImageView;
        if (!this.isRun || (dragImageView = this.dragview) == null) {
            return;
        }
        dragImageView.setSelected(!dragImageView.isSelected());
        this.dragview1.setSelected(!r0.isSelected());
        this.dragview2.setSelected(!r0.isSelected());
        this.dragview3.setSelected(!r0.isSelected());
        int i = this.time + 1;
        this.time = i;
        if (i < 4) {
            change();
        }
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
    public void onClick(View view) {
        if (OnClickHelper.isFastDoubleClickShowTips() || view == null) {
            return;
        }
        if (view == this.mTakePictureIv || view == this.mTakePictureIv1 || view == this.mTakePictureIv2 || view == this.mTakePictureIv3) {
            if (!this.canClick) {
                Toast.makeText(this, "已经拍照请稍后", 0).show();
                return;
            } else {
                this.canClick = false;
                this.mCameraProxy.takePicture(this.mPictureCallback);
                return;
            }
        }
        if (view == this.back || view == this.back1 || view == this.back2 || view == this.back3) {
            setResult(0);
            finish();
        }
    }

    @Override
    protected void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        super.onCreate(bundle);
        initWindow();
        initDensityAdaptation();
        setContentView(R.layout.taskrewardstu_glsurface_camera);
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
    protected void onPause() {
        super.onPause();
        this.isRun = false;
    }

    @Override
    protected void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
    }

    @Override
    protected void onStart() {
        super.onStart();
        if (this.time < 4) {
            this.isRun = true;
            change();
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
        int i2 = (450 - i) % 360;
        Log.d("TEST", i2 + "-----" + i);
        ExposureView exposureView = this.exposureView;
        if (exposureView != null) {
            exposureView.changeRotate(i2);
        }
        if (i2 == 0) {
            this.parent.setVisibility(0);
            this.parent1.setVisibility(8);
            this.parent2.setVisibility(8);
            this.parent3.setVisibility(8);
            return;
        }
        if (i2 == 90) {
            this.parent.setVisibility(8);
            this.parent1.setVisibility(0);
            this.parent2.setVisibility(8);
            this.parent3.setVisibility(8);
            return;
        }
        if (i2 == 180) {
            this.parent.setVisibility(8);
            this.parent1.setVisibility(8);
            this.parent2.setVisibility(0);
            this.parent3.setVisibility(8);
            return;
        }
        if (i2 != 270) {
            return;
        }
        this.parent.setVisibility(8);
        this.parent1.setVisibility(8);
        this.parent2.setVisibility(8);
        this.parent3.setVisibility(0);
    }

    public void showExposureDialog(int i) {
        this.exposureView.addMove(i);
    }
}
