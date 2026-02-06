package com.xh.module.taskrewardstu.jsinterface;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.webkit.JavascriptInterface;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXWebpageObject;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.base.BaseViewModel;
import com.xh.module.taskrewardstu.helper.SystemAlbumHelper;
import com.xh.module.taskrewardstu.manager.TaskRewardWXShareManager;
import com.xh.response.libcommon.base.core.ViewModelReqBuilder;
import com.xh.response.libcommon.base.core.ViewModelReqsKt;
import com.xh.response.libcommon.extension.PhoneXXPermissionsExtendKt;
import com.xh.response.libcommon.extension.ToastExtendKt;
import com.xh.xhcore.common.util.JsonUtil;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001!B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J7\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0002\u0010\u0019J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0002\u0010\u001cJ\u0012\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0014H\u0007J\u0012\u0010 \u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0014H\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\""}, d2 = {"Lcom/xh/module/taskrewardstu/jsinterface/XHShareJsInterface;", "", "activity", "Landroidx/fragment/app/FragmentActivity;", "viewModel", "Lcom/xh/module/taskrewardstu/base/BaseViewModel;", "(Landroidx/fragment/app/FragmentActivity;Lcom/xh/module/taskrewardstu/base/BaseViewModel;)V", "getActivity", "()Landroidx/fragment/app/FragmentActivity;", "getViewModel", "()Lcom/xh/module/taskrewardstu/base/BaseViewModel;", "bmpToByteArray", "", "bmp", "Landroid/graphics/Bitmap;", "needRecycle", "", "buildWxMessage", "Lcom/tencent/mm/opensdk/modelmsg/WXMediaMessage;", "url", "", "title", "description", "thumbId", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/tencent/mm/opensdk/modelmsg/WXMediaMessage;", "getThumbBit", "id", "(Ljava/lang/Integer;)[B", "saveToAlbum", "", "data", "shareUrl", "ShareUrlParam", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class XHShareJsInterface {
    private final FragmentActivity activity;
    private final BaseViewModel viewModel;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\bJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J>\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/xh/module/taskrewardstu/jsinterface/XHShareJsInterface$ShareUrlParam;", "", "type", "", "url", "", "title", "des", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDes", "()Ljava/lang/String;", "getTitle", "getType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getUrl", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/xh/module/taskrewardstu/jsinterface/XHShareJsInterface$ShareUrlParam;", "equals", "", "other", "hashCode", "toString", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class ShareUrlParam {
        private final String des;
        private final String title;
        private final Integer type;
        private final String url;

        public ShareUrlParam(Integer num, String str, String str2, String str3) {
            this.type = num;
            this.url = str;
            this.title = str2;
            this.des = str3;
        }

        public static ShareUrlParam copy$default(ShareUrlParam shareUrlParam, Integer num, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                num = shareUrlParam.type;
            }
            if ((i & 2) != 0) {
                str = shareUrlParam.url;
            }
            if ((i & 4) != 0) {
                str2 = shareUrlParam.title;
            }
            if ((i & 8) != 0) {
                str3 = shareUrlParam.des;
            }
            return shareUrlParam.copy(num, str, str2, str3);
        }

        public final Integer getType() {
            return this.type;
        }

        public final String getUrl() {
            return this.url;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getDes() {
            return this.des;
        }

        public final ShareUrlParam copy(Integer type, String url, String title, String des) {
            return new ShareUrlParam(type, url, title, des);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShareUrlParam)) {
                return false;
            }
            ShareUrlParam shareUrlParam = (ShareUrlParam) other;
            return Intrinsics.areEqual(this.type, shareUrlParam.type) && Intrinsics.areEqual(this.url, shareUrlParam.url) && Intrinsics.areEqual(this.title, shareUrlParam.title) && Intrinsics.areEqual(this.des, shareUrlParam.des);
        }

        public final String getDes() {
            return this.des;
        }

        public final String getTitle() {
            return this.title;
        }

        public final Integer getType() {
            return this.type;
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            Integer num = this.type;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            String str = this.url;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.title;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.des;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            return "ShareUrlParam(type=" + this.type + ", url=" + ((Object) this.url) + ", title=" + ((Object) this.title) + ", des=" + ((Object) this.des) + ')';
        }
    }

    public XHShareJsInterface(FragmentActivity fragmentActivity, BaseViewModel baseViewModel) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "activity");
        Intrinsics.checkNotNullParameter(baseViewModel, "viewModel");
        this.activity = fragmentActivity;
        this.viewModel = baseViewModel;
    }

    private final byte[] bmpToByteArray(Bitmap bmp, boolean needRecycle) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bmp.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        if (needRecycle) {
            bmp.recycle();
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        Intrinsics.checkNotNullExpressionValue(byteArray, "result");
        return byteArray;
    }

    private final WXMediaMessage buildWxMessage(String url, String title, String description, Integer thumbId) {
        WXWebpageObject wXWebpageObject = new WXWebpageObject();
        wXWebpageObject.webpageUrl = url;
        WXMediaMessage wXMediaMessage = new WXMediaMessage(wXWebpageObject);
        String str = title;
        if (!(str == null || StringsKt.isBlank(str))) {
            wXMediaMessage.title = title;
        }
        String str2 = description;
        if (!(str2 == null || StringsKt.isBlank(str2))) {
            wXMediaMessage.description = description;
        }
        byte[] thumbBit = getThumbBit(thumbId);
        if (thumbBit != null) {
            wXMediaMessage.thumbData = thumbBit;
        }
        return wXMediaMessage;
    }

    static WXMediaMessage buildWxMessage$default(XHShareJsInterface xHShareJsInterface, String str, String str2, String str3, Integer num, int i, Object obj) {
        if ((i & 8) != 0) {
            num = null;
        }
        return xHShareJsInterface.buildWxMessage(str, str2, str3, num);
    }

    private final byte[] getThumbBit(Integer id) {
        Object objM1512constructorimpl;
        if (id == null) {
            return null;
        }
        id.intValue();
        try {
            Result.Companion companion = Result.INSTANCE;
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getActivity().getResources(), id.intValue());
            Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource, "bitmap");
            objM1512constructorimpl = Result.m1512constructorimpl(bmpToByteArray(bitmapDecodeResource, true));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        return (byte[]) (Result.m1518isFailureimpl(objM1512constructorimpl) ? null : objM1512constructorimpl);
    }

    public final FragmentActivity getActivity() {
        return this.activity;
    }

    public final BaseViewModel getViewModel() {
        return this.viewModel;
    }

    @JavascriptInterface
    public final void saveToAlbum(final String data) throws NoSuchMethodException, SecurityException {
        String str = data;
        if (str == null || StringsKt.isBlank(str)) {
            ToastExtendKt.toast$default("图片不能为空", false, 1, (Object) null);
        } else {
            PhoneXXPermissionsExtendKt.phoneFilePermission$default(this.activity, null, new Function0<Unit>() {
                {
                    super(0);
                }

                @Override
                public Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                public final void invoke2() {
                    ViewModelReqsKt.request$default(XHShareJsInterface.this.getViewModel(), SystemAlbumHelper.saveToAlbum$default(SystemAlbumHelper.INSTANCE, XHShareJsInterface.this.getActivity(), data, (String) null, 4, (Object) null), null, new Function1<ViewModelReqBuilder<File>, Unit>() {

                        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Ljava/io/File;"}, k = 3, mv = {1, 6, 0}, xi = 48)
                        @DebugMetadata(c = "com.xh.module.taskrewardstu.jsinterface.XHShareJsInterface$saveToAlbum$1$1$1", f = "XHShareJsInterface.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                        static final class C00331 extends SuspendLambda implements Function2<File, Continuation<? super Unit>, Object> {
                            Object L$0;
                            int label;

                            C00331(Continuation<? super C00331> continuation) {
                                super(2, continuation);
                            }

                            @Override
                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                C00331 c00331 = new C00331(continuation);
                                c00331.L$0 = obj;
                                return c00331;
                            }

                            @Override
                            public final Object invoke(File file, Continuation<? super Unit> continuation) {
                                return ((C00331) create(file, continuation)).invokeSuspend(Unit.INSTANCE);
                            }

                            @Override
                            public final Object invokeSuspend(Object obj) {
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                if (this.label != 0) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj);
                                ToastExtendKt.toast$default(Intrinsics.stringPlus("保存到相册成功，地址：", ((File) this.L$0).getPath()), false, 1, (Object) null);
                                return Unit.INSTANCE;
                            }
                        }

                        @Override
                        public Unit invoke(ViewModelReqBuilder<File> viewModelReqBuilder) {
                            invoke2(viewModelReqBuilder);
                            return Unit.INSTANCE;
                        }

                        public final void invoke2(ViewModelReqBuilder<File> viewModelReqBuilder) {
                            Intrinsics.checkNotNullParameter(viewModelReqBuilder, "$this$request");
                            viewModelReqBuilder.success(new C00331(null));
                        }
                    }, 2, null);
                }
            }, 1, null);
        }
    }

    @JavascriptInterface
    public final void shareUrl(String data) {
        ShareUrlParam shareUrlParam;
        Integer type;
        if (data == null || (type = (shareUrlParam = (ShareUrlParam) JsonUtil.parseObject(data, ShareUrlParam.class)).getType()) == null) {
            return;
        }
        int iIntValue = type.intValue();
        String url = shareUrlParam.getUrl();
        if (url == null) {
            return;
        }
        if (iIntValue == 2) {
            TaskRewardWXShareManager.INSTANCE.get().shareToSession(this.activity, buildWxMessage(url, shareUrlParam.getTitle(), shareUrlParam.getDes(), Integer.valueOf(R.mipmap.taskrewardstu_ic_share_plan)), "webpage");
        } else if (iIntValue != 3) {
            ToastExtendKt.toast$default("暂不支持该分享平台", false, 1, (Object) null);
        } else {
            TaskRewardWXShareManager.INSTANCE.get().shareToMoments(this.activity, buildWxMessage(url, shareUrlParam.getTitle(), shareUrlParam.getDes(), Integer.valueOf(R.mipmap.taskrewardstu_ic_share_plan)), "webpage");
        }
    }
}
