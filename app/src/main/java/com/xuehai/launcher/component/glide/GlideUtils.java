package com.xuehai.launcher.component.glide;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.RoundedBitmapDrawable;
import androidx.core.graphics.drawable.RoundedBitmapDrawableFactory;
import com.bumptech.glide.BitmapRequestBuilder;
import com.bumptech.glide.DrawableRequestBuilder;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.BitmapImageViewTarget;
import com.bumptech.glide.signature.StringSignature;
import com.xh.xhcore.common.base.XhBaseApplication;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.R;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.db.room.entities.UserInfo;
import com.xuehai.provider.utils.CPVDAvatar;
import com.xuehai.provider.utils.TextAvatarDrawable;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableSharedFlow;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bJ(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006J \u0010\u0010\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0012\u001a\u00020\u0013J$\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\f\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\u0018\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\u0018\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J*\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0006J\u001c\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001dJ\u0014\u0010\u001e\u001a\u0004\u0018\u00010\u00162\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002¨\u0006\u001f"}, d2 = {"Lcom/xuehai/launcher/component/glide/GlideUtils;", "", "()V", "load2Bitmap", "Lkotlinx/coroutines/Job;", "url", "", "bitmapFlow", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Landroid/graphics/drawable/BitmapDrawable;", "loadAvatar", "Lcom/bumptech/glide/DrawableRequestBuilder;", "context", "Landroid/content/Context;", "avatarUrl", "avatarMd5", "loadCircle", "", "view", "Landroid/widget/ImageView;", "loadIcon", "Lcom/bumptech/glide/BitmapRequestBuilder;", "Landroid/graphics/Bitmap;", "loadImage", "loadImageWithDefError", "loadMyAvatar", "md5", "loadUserAvatar", "userInfo", "Lcom/xuehai/launcher/db/room/entities/UserInfo;", "syncGetBitmap", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class GlideUtils {
    public static final GlideUtils INSTANCE = new GlideUtils();

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.component.glide.GlideUtils$load2Bitmap$1", f = "GlideUtils.kt", i = {}, l = {165}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final MutableSharedFlow<BitmapDrawable> $bitmapFlow;
        final String $url;
        private Object L$0;
        int label;

        AnonymousClass1(String str, MutableSharedFlow<BitmapDrawable> mutableSharedFlow, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$url = str;
            this.$bitmapFlow = mutableSharedFlow;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$url, this.$bitmapFlow, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Bitmap bitmapSyncGetBitmap = null;
                for (int i2 = 0; i2 < 4 && (bitmapSyncGetBitmap = GlideUtils.INSTANCE.syncGetBitmap(this.$url)) == null; i2++) {
                    if (i2 > 0) {
                        MyLog.w("[Lc]::Theme", "syncGetBitmap() >>> " + this.$url + " ，已重试了" + i2 + "次，仍然加载失败！");
                    }
                }
                if (bitmapSyncGetBitmap == null) {
                    MyLog.e("[Lc]::Theme", "load2Bitmap() >>> " + this.$url + " == NULL");
                    CoroutineScopeKt.cancel$default(coroutineScope, "load2Bitmap() >>> " + this.$url + " == NULL", null, 2, null);
                    return Unit.INSTANCE;
                }
                this.label = 1;
                if (this.$bitmapFlow.emit(new BitmapDrawable((Resources) null, bitmapSyncGetBitmap), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    private GlideUtils() {
    }

    public static DrawableRequestBuilder loadMyAvatar$default(GlideUtils glideUtils, Context context, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        return glideUtils.loadMyAvatar(context, str, str2);
    }

    private final Bitmap syncGetBitmap(String url) {
        Object objM1512constructorimpl;
        String str = url;
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            GlideUtils glideUtils = this;
            objM1512constructorimpl = Result.m1512constructorimpl(Glide.with(XhBaseApplication.mContext).load(url).asBitmap().into(Integer.MIN_VALUE, Integer.MIN_VALUE).get());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        return (Bitmap) (Result.m1518isFailureimpl(objM1512constructorimpl) ? null : objM1512constructorimpl);
    }

    public final Job load2Bitmap(String url, MutableSharedFlow<BitmapDrawable> bitmapFlow) {
        Intrinsics.checkNotNullParameter(bitmapFlow, "bitmapFlow");
        String str = url;
        if (str == null || str.length() == 0) {
            return null;
        }
        return ThreadPlugins.INSTANCE.getMyScope().launchInRequest(new AnonymousClass1(url, bitmapFlow, null));
    }

    public final DrawableRequestBuilder<String> loadAvatar(Context context, String avatarUrl, String avatarMd5) {
        Intrinsics.checkNotNullParameter(context, "context");
        DrawableRequestBuilder<String> drawableRequestBuilderDiskCacheStrategy = Glide.with(context).load(avatarUrl).diskCacheStrategy(DiskCacheStrategy.ALL);
        String str = avatarMd5;
        if (!(str == null || str.length() == 0)) {
            drawableRequestBuilderDiskCacheStrategy.signature((Key) new StringSignature(avatarMd5));
        }
        drawableRequestBuilderDiskCacheStrategy.bitmapTransform(new GlideCircleTransform(context)).placeholder(CPVDAvatar.getPlaceholderAvatar()).dontAnimate();
        Intrinsics.checkNotNullExpressionValue(drawableRequestBuilderDiskCacheStrategy, "builder");
        return drawableRequestBuilderDiskCacheStrategy;
    }

    public final void loadCircle(Context context, String url, ImageView view) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        String str = url;
        if (str == null || StringsKt.isBlank(str)) {
            return;
        }
        Glide.with(context).load(url).asBitmap().centerCrop().diskCacheStrategy(DiskCacheStrategy.SOURCE).into((BitmapRequestBuilder<String, Bitmap>) new BitmapImageViewTarget(view, context) {
            final Context $context;
            final ImageView $view;

            {
                super(view);
                this.$view = view;
                this.$context = context;
            }

            @Override
            protected void setResource(Bitmap resource) {
                if (resource != null) {
                    Context context2 = this.$context;
                    ImageView imageView = this.$view;
                    RoundedBitmapDrawable roundedBitmapDrawableCreate = RoundedBitmapDrawableFactory.create(context2.getResources(), resource);
                    roundedBitmapDrawableCreate.setCircular(true);
                    imageView.setImageDrawable(roundedBitmapDrawableCreate);
                }
            }
        });
    }

    public final BitmapRequestBuilder<String, Bitmap> loadIcon(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        BitmapRequestBuilder<String, Bitmap> bitmapRequestBuilderError = Glide.with(context).load(url).asBitmap().centerCrop().diskCacheStrategy(DiskCacheStrategy.SOURCE).error(R.drawable.ic_app_logo_default);
        Intrinsics.checkNotNullExpressionValue(bitmapRequestBuilderError, "with(context).load(url).…able.ic_app_logo_default)");
        return bitmapRequestBuilderError;
    }

    public final void loadImage(ImageView view, String url) {
        Intrinsics.checkNotNullParameter(view, "view");
        String str = url;
        if (str == null || StringsKt.isBlank(str)) {
            return;
        }
        Glide.with(view.getContext()).load(url).asBitmap().centerCrop().diskCacheStrategy(DiskCacheStrategy.SOURCE).into(view);
    }

    public final void loadImageWithDefError(ImageView view, String url) {
        Intrinsics.checkNotNullParameter(view, "view");
        String str = url;
        if (str == null || StringsKt.isBlank(str)) {
            return;
        }
        Glide.with(view.getContext()).load(url).asBitmap().centerCrop().diskCacheStrategy(DiskCacheStrategy.SOURCE).error(R.drawable.def_loading_failed).into(view);
    }

    public final DrawableRequestBuilder<String> loadMyAvatar(Context context, String avatarUrl, String md5) {
        Intrinsics.checkNotNullParameter(context, "context");
        UserInfo userInfo = new UserInfo(SessionData.getUserId(), SessionData.getUsername(), 0, 0, null, avatarUrl == null ? "" : avatarUrl, md5 == null ? "" : md5, 28, null);
        DrawableRequestBuilder<String> drawableRequestBuilderError = loadUserAvatar(context, userInfo).error(SessionData.isStudent() ? new TextAvatarDrawable(userInfo.getUsername(), userInfo.getUserId()) : ContextCompat.getDrawable(context, CPVDAvatar.getErrorAvatar()));
        Intrinsics.checkNotNullExpressionValue(drawableRequestBuilderError, "loadUserAvatar(context, …          }\n            )");
        return drawableRequestBuilderError;
    }

    public final DrawableRequestBuilder<String> loadUserAvatar(Context context, UserInfo userInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        DrawableRequestBuilder<String> drawableRequestBuilderError = loadAvatar(context, userInfo.getAvatarUrl(), userInfo.getAvatarMd5()).dontAnimate().error((Drawable) new TextAvatarDrawable(userInfo.getUsername(), userInfo.getUserId()));
        Intrinsics.checkNotNullExpressionValue(drawableRequestBuilderError, "loadAvatar(context, user…nfo.userId)\n            )");
        return drawableRequestBuilderError;
    }
}
