package com.xh.lib.camera;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.animation.AccelerateInterpolator;
import androidx.appcompat.app.AppCompatActivity;
import com.xh.lib.camera.util.CameraUtils;
import com.yalantis.ucrop.UCrop;
import com.yalantis.ucrop.UCropActivity;
import com.yalantis.ucrop.callback.BitmapCropCallback;
import com.yalantis.ucrop.model.AspectRatio;
import com.yalantis.ucrop.view.GestureCropImageView;
import com.yalantis.ucrop.view.OverlayView;
import com.yalantis.ucrop.view.TransformImageView;
import com.yalantis.ucrop.view.UCropView;
import com.zaze.utils.DisplayUtil;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0016\u0018\u0000 82\u00020\u0001:\u00018B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0002J\b\u0010\u001f\u001a\u00020\u001eH\u0002J\b\u0010 \u001a\u00020\u001eH\u0002J\u000e\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u0004J\u000e\u0010#\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u0004J\u0012\u0010$\u001a\u00020\u001e2\b\u0010%\u001a\u0004\u0018\u00010&H\u0014J\b\u0010'\u001a\u00020\u001eH\u0014J\u0010\u0010(\u001a\u00020\u001e2\u0006\u0010)\u001a\u00020*H\u0002J\u0010\u0010+\u001a\u00020\u001e2\u0006\u0010)\u001a\u00020*H\u0002J\u0012\u0010,\u001a\u00020\u001e2\b\u0010-\u001a\u0004\u0018\u00010.H\u0004J:\u0010/\u001a\u00020\u001e2\b\u00100\u001a\u0004\u0018\u0001012\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\r2\u0006\u00105\u001a\u00020\r2\u0006\u00106\u001a\u00020\r2\u0006\u00107\u001a\u00020\rH\u0004R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\b\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\b\u001a\u0004\b\u001a\u0010\u001b¨\u00069"}, d2 = {"Lcom/xh/lib/camera/PhotoCropAct;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "mBlockingView", "Landroid/view/View;", "getMBlockingView", "()Landroid/view/View;", "mBlockingView$delegate", "Lkotlin/Lazy;", "mCompressFormat", "Landroid/graphics/Bitmap$CompressFormat;", "kotlin.jvm.PlatformType", "mCompressQuality", "", "mGestureCropImageView", "Lcom/yalantis/ucrop/view/GestureCropImageView;", "getMGestureCropImageView", "()Lcom/yalantis/ucrop/view/GestureCropImageView;", "mGestureCropImageView$delegate", "mOverlayView", "Lcom/yalantis/ucrop/view/OverlayView;", "getMOverlayView", "()Lcom/yalantis/ucrop/view/OverlayView;", "mOverlayView$delegate", "mUCropView", "Lcom/yalantis/ucrop/view/UCropView;", "getMUCropView", "()Lcom/yalantis/ucrop/view/UCropView;", "mUCropView$delegate", "cropAndSaveImage", "", "initView", "initWindow", "onCancel", "view", "onConfirm", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onStop", "processOptions", "intent", "Landroid/content/Intent;", "setImageData", "setResultError", "throwable", "", "setResultUri", "uri", "Landroid/net/Uri;", "resultAspectRatio", "", "offsetX", "offsetY", "imageWidth", "imageHeight", "Companion", "module-camera_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class PhotoCropAct extends AppCompatActivity {

    public static final Companion INSTANCE = new Companion(null);

    private final Lazy mUCropView = LazyKt.lazy(new Function0<UCropView>() {
        {
            super(0);
        }

        @Override
        public final UCropView invoke() {
            return (UCropView) this.this$0.findViewById(R.id.uCropView);
        }
    });

    private final Lazy mGestureCropImageView = LazyKt.lazy(new Function0<GestureCropImageView>() {
        {
            super(0);
        }

        @Override
        public final GestureCropImageView invoke() {
            GestureCropImageView cropImageView = this.this$0.getMUCropView().getCropImageView();
            Intrinsics.checkNotNullExpressionValue(cropImageView, "mUCropView.cropImageView");
            return cropImageView;
        }
    });

    private final Lazy mOverlayView = LazyKt.lazy(new Function0<OverlayView>() {
        {
            super(0);
        }

        @Override
        public final OverlayView invoke() {
            OverlayView overlayView = this.this$0.getMUCropView().getOverlayView();
            Intrinsics.checkNotNullExpressionValue(overlayView, "mUCropView.overlayView");
            return overlayView;
        }
    });

    private final Lazy mBlockingView = LazyKt.lazy(new Function0<View>() {
        {
            super(0);
        }

        @Override
        public final View invoke() {
            return this.this$0.findViewById(R.id.view_blocking);
        }
    });
    private Bitmap.CompressFormat mCompressFormat = UCropActivity.DEFAULT_COMPRESS_FORMAT;
    private int mCompressQuality = 90;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nH\u0007J\"\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nH\u0007¨\u0006\f"}, d2 = {"Lcom/xh/lib/camera/PhotoCropAct$Companion;", "", "()V", "open", "", "uCrop", "Lcom/yalantis/ucrop/UCrop;", "activity", "Landroid/app/Activity;", "requestCode", "", "openSimple", "module-camera_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static void open$default(Companion companion, UCrop uCrop, Activity activity, int i, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                i = 69;
            }
            companion.open(uCrop, activity, i);
        }

        public static void openSimple$default(Companion companion, UCrop uCrop, Activity activity, int i, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                i = 69;
            }
            companion.openSimple(uCrop, activity, i);
        }

        @JvmStatic
        public final void open(UCrop uCrop, Activity activity) {
            Intrinsics.checkNotNullParameter(uCrop, "uCrop");
            Intrinsics.checkNotNullParameter(activity, "activity");
            open$default(this, uCrop, activity, 0, 4, null);
        }

        @JvmStatic
        public final void open(UCrop uCrop, Activity activity, int requestCode) {
            Intrinsics.checkNotNullParameter(uCrop, "uCrop");
            Intrinsics.checkNotNullParameter(activity, "activity");
            Activity activity2 = activity;
            Intent intent = uCrop.getIntent(activity2);
            if (intent != null) {
                intent.setClass(activity2, PhotoCropAct.class);
            } else {
                intent = null;
            }
            activity.startActivityForResult(intent, requestCode);
        }

        @JvmStatic
        public final void openSimple(UCrop uCrop, Activity activity) {
            Intrinsics.checkNotNullParameter(uCrop, "uCrop");
            Intrinsics.checkNotNullParameter(activity, "activity");
            openSimple$default(this, uCrop, activity, 0, 4, null);
        }

        @JvmStatic
        public final void openSimple(UCrop uCrop, Activity activity, int requestCode) {
            Intrinsics.checkNotNullParameter(uCrop, "uCrop");
            Intrinsics.checkNotNullParameter(activity, "activity");
            UCrop.Options options = new UCrop.Options();
            options.setCropFrameColor(Color.parseColor("#186498"));
            Intent intent = null;
            options.setCropFrameStrokeWidth((int) DisplayUtil.pxFromDp$default(2.0f, null, 2, null));
            options.setShowCropGrid(false);
            uCrop.withOptions(options).withAspectRatio(1.0f, 1.0f);
            Activity activity2 = activity;
            Intent intent2 = uCrop.getIntent(activity2);
            if (intent2 != null) {
                intent2.setClass(activity2, PhotoCropAct.class);
                intent = intent2;
            }
            activity.startActivityForResult(intent, requestCode);
        }
    }

    private final void cropAndSaveImage() {
        getMBlockingView().setClickable(true);
        getMGestureCropImageView().cropAndSaveImage(this.mCompressFormat, this.mCompressQuality, new BitmapCropCallback() {
            @Override
            public void onBitmapCropped(Uri resultUri, int offsetX, int offsetY, int imageWidth, int imageHeight) {
                Intrinsics.checkNotNullParameter(resultUri, "resultUri");
                PhotoCropAct photoCropAct = PhotoCropAct.this;
                photoCropAct.setResultUri(resultUri, photoCropAct.getMGestureCropImageView().getTargetAspectRatio(), offsetX, offsetY, imageWidth, imageHeight);
                PhotoCropAct.this.finish();
            }

            @Override
            public void onCropFailure(Throwable t) {
                Intrinsics.checkNotNullParameter(t, "t");
                PhotoCropAct.this.setResultError(t);
                PhotoCropAct.this.finish();
            }
        });
    }

    private final View getMBlockingView() {
        Object value = this.mBlockingView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-mBlockingView>(...)");
        return (View) value;
    }

    private final GestureCropImageView getMGestureCropImageView() {
        return (GestureCropImageView) this.mGestureCropImageView.getValue();
    }

    private final OverlayView getMOverlayView() {
        return (OverlayView) this.mOverlayView.getValue();
    }

    private final UCropView getMUCropView() {
        Object value = this.mUCropView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-mUCropView>(...)");
        return (UCropView) value;
    }

    private final void initView() {
        getMGestureCropImageView().setTransformImageListener(new TransformImageView.TransformImageListener() {
            @Override
            public void onLoadComplete() {
                PhotoCropAct.this.getMUCropView().animate().alpha(1.0f).setDuration(300L).setInterpolator(new AccelerateInterpolator());
                PhotoCropAct.this.getMBlockingView().setClickable(false);
            }

            @Override
            public void onLoadFailure(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
                PhotoCropAct.this.setResultError(e);
                PhotoCropAct.this.finish();
            }

            @Override
            public void onRotate(float currentAngle) {
            }

            @Override
            public void onScale(float currentScale) {
            }
        });
        getMGestureCropImageView().setRotateEnabled(false);
    }

    private final void initWindow() {
        Window window = getWindow();
        window.getDecorView().setSystemUiVisibility(1792);
        if (Build.VERSION.SDK_INT >= 21) {
            window.addFlags(Integer.MIN_VALUE);
        }
        if (Build.VERSION.SDK_INT >= 21) {
            window.setStatusBarColor(0);
            window.setNavigationBarColor(0);
        }
        CameraUtils.INSTANCE.setImmersion(this, true, true, false, R.color.transparent, R.color.transparent);
    }

    @JvmStatic
    public static final void open(UCrop uCrop, Activity activity) {
        INSTANCE.open(uCrop, activity);
    }

    @JvmStatic
    public static final void open(UCrop uCrop, Activity activity, int i) {
        INSTANCE.open(uCrop, activity, i);
    }

    @JvmStatic
    public static final void openSimple(UCrop uCrop, Activity activity) {
        INSTANCE.openSimple(uCrop, activity);
    }

    @JvmStatic
    public static final void openSimple(UCrop uCrop, Activity activity, int i) {
        INSTANCE.openSimple(uCrop, activity, i);
    }

    private final void processOptions(Intent intent) {
        Bitmap.CompressFormat compressFormatValueOf;
        String stringExtra = intent.getStringExtra("com.yalantis.ucrop.CompressionFormatName");
        if (TextUtils.isEmpty(stringExtra)) {
            compressFormatValueOf = null;
        } else {
            Intrinsics.checkNotNullExpressionValue(stringExtra, "compressionFormatName");
            compressFormatValueOf = Bitmap.CompressFormat.valueOf(stringExtra);
        }
        if (compressFormatValueOf == null) {
            compressFormatValueOf = UCropActivity.DEFAULT_COMPRESS_FORMAT;
        }
        this.mCompressFormat = compressFormatValueOf;
        this.mCompressQuality = intent.getIntExtra("com.yalantis.ucrop.CompressionQuality", 90);
        getMGestureCropImageView().setMaxBitmapSize(intent.getIntExtra("com.yalantis.ucrop.MaxBitmapSize", 0));
        getMGestureCropImageView().setMaxScaleMultiplier(intent.getFloatExtra("com.yalantis.ucrop.MaxScaleMultiplier", 10.0f));
        getMGestureCropImageView().setImageToWrapCropBoundsAnimDuration(intent.getIntExtra("com.yalantis.ucrop.ImageToCropBoundsAnimDuration", 500));
        getMOverlayView().setFreestyleCropEnabled(intent.getBooleanExtra("com.yalantis.ucrop.FreeStyleCrop", false));
        getMOverlayView().setDimmedColor(intent.getIntExtra("com.yalantis.ucrop.DimmedLayerColor", getResources().getColor(R.color.ucrop_color_default_dimmed)));
        getMOverlayView().setCircleDimmedLayer(intent.getBooleanExtra("com.yalantis.ucrop.CircleDimmedLayer", false));
        getMOverlayView().setShowCropFrame(intent.getBooleanExtra("com.yalantis.ucrop.ShowCropFrame", true));
        getMOverlayView().setCropFrameColor(intent.getIntExtra("com.yalantis.ucrop.CropFrameColor", getResources().getColor(R.color.ucrop_color_default_crop_frame)));
        getMOverlayView().setCropFrameStrokeWidth(intent.getIntExtra("com.yalantis.ucrop.CropFrameStrokeWidth", getResources().getDimensionPixelSize(R.dimen.ucrop_default_crop_frame_stoke_width)));
        getMOverlayView().setShowCropGrid(intent.getBooleanExtra("com.yalantis.ucrop.ShowCropGrid", true));
        getMOverlayView().setCropGridRowCount(intent.getIntExtra("com.yalantis.ucrop.CropGridRowCount", 2));
        getMOverlayView().setCropGridColumnCount(intent.getIntExtra("com.yalantis.ucrop.CropGridColumnCount", 2));
        getMOverlayView().setCropGridColor(intent.getIntExtra("com.yalantis.ucrop.CropGridColor", getResources().getColor(R.color.ucrop_color_default_crop_grid)));
        getMOverlayView().setCropGridStrokeWidth(intent.getIntExtra("com.yalantis.ucrop.CropGridStrokeWidth", getResources().getDimensionPixelSize(R.dimen.ucrop_default_crop_grid_stoke_width)));
        float floatExtra = intent.getFloatExtra("com.yalantis.ucrop.AspectRatioX", 0.0f);
        float floatExtra2 = intent.getFloatExtra("com.yalantis.ucrop.AspectRatioY", 0.0f);
        int intExtra = intent.getIntExtra("com.yalantis.ucrop.AspectRatioSelectedByDefault", 0);
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("com.yalantis.ucrop.AspectRatioOptions");
        if (floatExtra > 0.0f && floatExtra2 > 0.0f) {
            getMGestureCropImageView().setTargetAspectRatio(floatExtra / floatExtra2);
        } else if (parcelableArrayListExtra == null || intExtra >= parcelableArrayListExtra.size()) {
            getMGestureCropImageView().setTargetAspectRatio(0.0f);
        } else {
            getMGestureCropImageView().setTargetAspectRatio(((AspectRatio) parcelableArrayListExtra.get(intExtra)).getAspectRatioX() / ((AspectRatio) parcelableArrayListExtra.get(intExtra)).getAspectRatioY());
        }
        int intExtra2 = intent.getIntExtra("com.yalantis.ucrop.MaxSizeX", 0);
        int intExtra3 = intent.getIntExtra("com.yalantis.ucrop.MaxSizeY", 0);
        if (intExtra2 <= 0 || intExtra3 <= 0) {
            return;
        }
        getMGestureCropImageView().setMaxResultImageSizeX(intExtra2);
        getMGestureCropImageView().setMaxResultImageSizeY(intExtra3);
    }

    private final void setImageData(Intent intent) {
        Uri uri = (Uri) intent.getParcelableExtra("com.yalantis.ucrop.InputUri");
        Uri uri2 = (Uri) intent.getParcelableExtra("com.yalantis.ucrop.OutputUri");
        processOptions(intent);
        if (uri == null || uri2 == null) {
            setResultError(new NullPointerException(getString(R.string.ucrop_error_input_data_is_absent)));
            finish();
            return;
        }
        try {
            getMGestureCropImageView().setImageUri(uri, uri2);
        } catch (Exception e) {
            setResultError(e);
            finish();
        }
    }

    public final void onCancel(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        finish();
    }

    public final void onConfirm(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        cropAndSaveImage();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initWindow();
        setContentView(R.layout.activity_photo_crop);
        initView();
        getMBlockingView().setClickable(true);
        Intent intent = getIntent();
        if (intent == null) {
            intent = new Intent();
        }
        setImageData(intent);
    }

    @Override
    protected void onStop() {
        super.onStop();
        getMGestureCropImageView().cancelAllAnimations();
    }

    protected final void setResultError(Throwable throwable) {
        setResult(96, new Intent().putExtra("com.yalantis.ucrop.Error", throwable));
    }

    protected final void setResultUri(Uri uri, float resultAspectRatio, int offsetX, int offsetY, int imageWidth, int imageHeight) {
        setResult(-1, new Intent().putExtra("com.yalantis.ucrop.OutputUri", uri).putExtra("com.yalantis.ucrop.CropAspectRatio", resultAspectRatio).putExtra("com.yalantis.ucrop.ImageWidth", imageWidth).putExtra("com.yalantis.ucrop.ImageHeight", imageHeight).putExtra("com.yalantis.ucrop.OffsetX", offsetX).putExtra("com.yalantis.ucrop.OffsetY", offsetY));
    }
}
