package com.oneday.text.utils;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.bumptech.glide.BitmapTypeRequest;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.animation.GlideAnimation;
import com.bumptech.glide.request.target.SimpleTarget;
import com.oneday.text.PowerTextCore;
import com.oneday.text.R;
import com.oneday.text.drawable.AsyncBitmapDrawable;
import com.oneday.text.listener.AsyncImgCallback;
import com.oneday.text.listener.AsyncImgReloadCallback;
import com.oneday.text.span.ImageSpan;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JJ\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0014H\u0002JX\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00120\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00142\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0002JX\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00142\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/oneday/text/utils/GlideUtils;", "", "()V", "FAIL", "", "GLIDE", "", "LOADING", "SUCCESS", "mMainHandler", "Landroid/os/Handler;", "mResources", "Landroid/content/res/Resources;", "fillAsyncBitmapDrawable", "", "asyncBitmapDrawable", "Lcom/oneday/text/drawable/AsyncBitmapDrawable;", "bitmap", "Landroid/graphics/Bitmap;", "srcWidth", "", "srcHeight", "imgMaxWidthPx", "imgMaxHeightPx", "imgScale", "density", "getTarget", "Lcom/bumptech/glide/request/target/SimpleTarget;", "imageSpan", "Lcom/oneday/text/span/ImageSpan;", "asyncCallback", "Lcom/oneday/text/listener/AsyncImgCallback;", "load", "src", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
public final class GlideUtils {
    public static final int FAIL = 2;
    private static final String GLIDE = "Glide";
    public static final int LOADING = 0;
    public static final int SUCCESS = 1;
    private static final Resources mResources;
    public static final GlideUtils INSTANCE = new GlideUtils();
    private static final Handler mMainHandler = new Handler(Looper.getMainLooper());

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\"\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\tH\u0016J\"\u0010\f\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u00022\u000e\u0010\u000e\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00020\u000fH\u0016¨\u0006\u0010"}, d2 = {"com/oneday/text/utils/GlideUtils$getTarget$1", "Lcom/bumptech/glide/request/target/SimpleTarget;", "Landroid/graphics/Bitmap;", "onLoadFailed", "", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "errorDrawable", "Landroid/graphics/drawable/Drawable;", "onLoadStarted", "placeholder", "onResourceReady", "resource", "glideAnimation", "Lcom/bumptech/glide/request/animation/GlideAnimation;", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
    public static final class AnonymousClass1 extends SimpleTarget<Bitmap> {
        final AsyncBitmapDrawable $asyncBitmapDrawable;
        final AsyncImgCallback $asyncCallback;
        final float $density;
        final ImageSpan $imageSpan;
        final float $imgMaxHeightPx;
        final float $imgMaxWidthPx;
        final float $imgScale;
        final float $srcHeight;
        final float $srcWidth;

        AnonymousClass1(AsyncBitmapDrawable asyncBitmapDrawable, float f, float f2, float f3, float f4, float f5, float f6, ImageSpan imageSpan, AsyncImgCallback asyncImgCallback) {
            this.$asyncBitmapDrawable = asyncBitmapDrawable;
            this.$srcWidth = f;
            this.$srcHeight = f2;
            this.$imgMaxWidthPx = f3;
            this.$imgMaxHeightPx = f4;
            this.$imgScale = f5;
            this.$density = f6;
            this.$imageSpan = imageSpan;
            this.$asyncCallback = asyncImgCallback;
        }

        @Override
        public void onLoadFailed(Exception e, Drawable errorDrawable) {
            Log.e("Glide", "Glide load failed >>> [" + (e == null ? "null" : e.getMessage()) + "]; asyncBitmapDrawable.getSrc() = " + this.$asyncBitmapDrawable.getSrc());
            GlideUtils.INSTANCE.fillAsyncBitmapDrawable(this.$asyncBitmapDrawable, BitmapFactory.decodeResource(GlideUtils.access$getMResources$p(GlideUtils.INSTANCE), R.mipmap.qt_ic_img_retry), this.$srcWidth, this.$srcHeight, this.$imgMaxWidthPx, this.$imgMaxHeightPx, this.$imgScale, this.$density);
            this.$imageSpan.addReloadListener(new AsyncImgReloadCallback() {
                @Override
                public void onReload() {
                    String src = this.this$0.$asyncBitmapDrawable.getSrc();
                    if (src != null) {
                        AsyncImgCallback asyncImgCallback = this.this$0.$asyncCallback;
                        if (asyncImgCallback != null) {
                            asyncImgCallback.onLoadStarted(this.this$0.$asyncBitmapDrawable);
                        }
                        GlideUtils.INSTANCE.load(src, this.this$0.$imageSpan, this.this$0.$asyncBitmapDrawable, this.this$0.$srcWidth, this.this$0.$srcHeight, this.this$0.$imgMaxWidthPx, this.this$0.$imgMaxHeightPx, this.this$0.$imgScale, this.this$0.$density, this.this$0.$asyncCallback);
                    }
                }
            });
            AsyncImgCallback asyncImgCallback = this.$asyncCallback;
            if (asyncImgCallback != null) {
                asyncImgCallback.onLoadFinished(this.$asyncBitmapDrawable, 2);
            }
        }

        @Override
        public void onLoadStarted(Drawable placeholder) {
            GlideUtils.INSTANCE.fillAsyncBitmapDrawable(this.$asyncBitmapDrawable, BitmapFactory.decodeResource(GlideUtils.access$getMResources$p(GlideUtils.INSTANCE), R.mipmap.qt_ic_img_loading), this.$srcWidth, this.$srcHeight, this.$imgMaxWidthPx, this.$imgMaxHeightPx, this.$imgScale, this.$density);
            this.$imageSpan.removeReloadListener();
        }

        public void onResourceReady(Bitmap resource, GlideAnimation<? super Bitmap> glideAnimation) {
            Intrinsics.checkParameterIsNotNull(glideAnimation, "glideAnimation");
            GlideUtils.INSTANCE.fillAsyncBitmapDrawable(this.$asyncBitmapDrawable, resource, this.$srcWidth, this.$srcHeight, this.$imgMaxWidthPx, this.$imgMaxHeightPx, this.$imgScale, this.$density);
            AsyncImgCallback asyncImgCallback = this.$asyncCallback;
            if (asyncImgCallback != null) {
                asyncImgCallback.onLoadFinished(this.$asyncBitmapDrawable, 1);
            }
            this.$imageSpan.removeReloadListener();
        }

        @Override
        public void onResourceReady(Object obj, GlideAnimation glideAnimation) {
            onResourceReady((Bitmap) obj, (GlideAnimation<? super Bitmap>) glideAnimation);
        }
    }

    static {
        Resources resources = PowerTextCore.INSTANCE.getContext().getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources, "PowerTextCore.getContext().resources");
        mResources = resources;
    }

    private GlideUtils() {
    }

    public static final Resources access$getMResources$p(GlideUtils glideUtils) {
        return mResources;
    }

    private final void fillAsyncBitmapDrawable(AsyncBitmapDrawable asyncBitmapDrawable, Bitmap bitmap, float srcWidth, float srcHeight, float imgMaxWidthPx, float imgMaxHeightPx, float imgScale, float density) {
        float width;
        float height;
        if (bitmap != null) {
            float f = 0;
            if (srcWidth <= f || srcHeight <= f) {
                width = bitmap.getWidth();
                height = bitmap.getHeight();
            } else {
                width = srcWidth;
                height = srcHeight;
            }
            int[] iArrAdaptationDimens = SizeUtils.INSTANCE.adaptationDimens(width, height, density * imgScale, imgMaxWidthPx, imgMaxHeightPx);
            asyncBitmapDrawable.setBitmap(ImgUtils.validate$default(ImgUtils.INSTANCE, bitmap, iArrAdaptationDimens[0], iArrAdaptationDimens[1], 0.0f, 0.0f, 24, null));
        }
    }

    private final SimpleTarget<Bitmap> getTarget(ImageSpan imageSpan, AsyncBitmapDrawable asyncBitmapDrawable, float srcWidth, float srcHeight, float imgMaxWidthPx, float imgMaxHeightPx, float imgScale, float density, AsyncImgCallback asyncCallback) {
        return new AnonymousClass1(asyncBitmapDrawable, srcWidth, srcHeight, imgMaxWidthPx, imgMaxHeightPx, imgScale, density, imageSpan, asyncCallback);
    }

    public final void load(final String src, final ImageSpan imageSpan, final AsyncBitmapDrawable asyncBitmapDrawable, final float srcWidth, final float srcHeight, final float imgMaxWidthPx, final float imgMaxHeightPx, final float imgScale, final float density, final AsyncImgCallback asyncCallback) {
        Intrinsics.checkParameterIsNotNull(src, "src");
        Intrinsics.checkParameterIsNotNull(imageSpan, "imageSpan");
        Intrinsics.checkParameterIsNotNull(asyncBitmapDrawable, "asyncBitmapDrawable");
        mMainHandler.post(new Runnable() {
            @Override
            public final void run() {
                Glide.with(PowerTextCore.INSTANCE.getContext()).load(src).asBitmap().into((BitmapTypeRequest<String>) GlideUtils.INSTANCE.getTarget(imageSpan, asyncBitmapDrawable, srcWidth, srcHeight, imgMaxWidthPx, imgMaxHeightPx, imgScale, density, asyncCallback));
            }
        });
    }
}
