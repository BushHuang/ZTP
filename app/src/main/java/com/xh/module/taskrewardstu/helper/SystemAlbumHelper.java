package com.xh.module.taskrewardstu.helper;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Environment;
import android.util.Base64;
import com.hjq.permissions.XXPermissions;
import com.xh.response.libcommon.exception.CustomException;
import com.xh.response.libcommon.exception.CustomExceptionKt;
import com.xh.xhcore.common.http.strategy.LogUtils;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.KotlinNothingValueException;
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
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.joda.time.LocalDateTime;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0004H\u0002J\u0006\u0010\b\u001a\u00020\u0004J$\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u0004H\u0002J&\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u0004J&\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/xh/module/taskrewardstu/helper/SystemAlbumHelper;", "", "()V", "TAG", "", "base64ToBitmap", "Landroid/graphics/Bitmap;", "base64", "createName", "saveBitmapToAlbum", "Ljava/io/File;", "context", "Landroid/content/Context;", "bitmap", "fileName", "saveToAlbum", "Lkotlinx/coroutines/flow/Flow;", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SystemAlbumHelper {
    public static final SystemAlbumHelper INSTANCE = new SystemAlbumHelper();
    private static final String TAG = "SystemAlbumHelper";

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Ljava/io/File;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xh.module.taskrewardstu.helper.SystemAlbumHelper$saveToAlbum$1", f = "SystemAlbumHelper.kt", i = {}, l = {52}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super File>, Continuation<? super Unit>, Object> {
        final Bitmap $bitmap;
        final Context $context;
        final String $fileName;
        private Object L$0;
        int label;

        AnonymousClass1(Context context, Bitmap bitmap, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$bitmap = bitmap;
            this.$fileName = str;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$context, this.$bitmap, this.$fileName, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override
        public final Object invoke(FlowCollector<? super File> flowCollector, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) throws CustomException, IOException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                File fileSaveBitmapToAlbum = SystemAlbumHelper.INSTANCE.saveBitmapToAlbum(this.$context, this.$bitmap, this.$fileName);
                if (fileSaveBitmapToAlbum == null) {
                    CustomExceptionKt.customError("保存到相册失败，请授予保存权限");
                    throw new KotlinNothingValueException();
                }
                this.label = 1;
                if (flowCollector.emit(fileSaveBitmapToAlbum, this) == coroutine_suspended) {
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

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Ljava/io/File;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xh.module.taskrewardstu.helper.SystemAlbumHelper$saveToAlbum$2", f = "SystemAlbumHelper.kt", i = {}, l = {71}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<FlowCollector<? super File>, Continuation<? super Unit>, Object> {
        final String $base64;
        final Context $context;
        final String $fileName;
        private Object L$0;
        int label;

        AnonymousClass2(String str, Context context, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$base64 = str;
            this.$context = context;
            this.$fileName = str2;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$base64, this.$context, this.$fileName, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override
        public final Object invoke(FlowCollector<? super File> flowCollector, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) throws CustomException, IOException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                Bitmap bitmapBase64ToBitmap = SystemAlbumHelper.INSTANCE.base64ToBitmap(this.$base64);
                if (bitmapBase64ToBitmap == null) {
                    CustomExceptionKt.customError("图片生成失败，请稍后再试");
                    throw new KotlinNothingValueException();
                }
                File fileSaveBitmapToAlbum = SystemAlbumHelper.INSTANCE.saveBitmapToAlbum(this.$context, bitmapBase64ToBitmap, this.$fileName);
                if (fileSaveBitmapToAlbum == null) {
                    CustomExceptionKt.customError("保存到相册失败，请授予保存权限");
                    throw new KotlinNothingValueException();
                }
                this.label = 1;
                if (flowCollector.emit(fileSaveBitmapToAlbum, this) == coroutine_suspended) {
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

    private SystemAlbumHelper() {
    }

    private final Bitmap base64ToBitmap(String base64) {
        Object objM1512constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            byte[] bArrDecode = Base64.decode((String) StringsKt.split$default((CharSequence) base64, new String[]{","}, false, 0, 6, (Object) null).get(1), 0);
            objM1512constructorimpl = Result.m1512constructorimpl(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM1515exceptionOrNullimpl = Result.m1515exceptionOrNullimpl(objM1512constructorimpl);
        if (thM1515exceptionOrNullimpl != null) {
            LogUtils.Companion.e$default(LogUtils.INSTANCE, "SystemAlbumHelper", Intrinsics.stringPlus("base64 转成 bitmap 失败 ", thM1515exceptionOrNullimpl.getMessage()), null, 4, null);
        }
        if (Result.m1518isFailureimpl(objM1512constructorimpl)) {
            objM1512constructorimpl = null;
        }
        return (Bitmap) objM1512constructorimpl;
    }

    private final File saveBitmapToAlbum(Context context, Bitmap bitmap, String fileName) throws IOException {
        if (!XXPermissions.isGranted(context, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            LogUtils.Companion.e$default(LogUtils.INSTANCE, "SystemAlbumHelper", "判断没有写入权限", null, 4, null);
            return null;
        }
        File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getPath() + '/' + fileName);
        if (file.exists()) {
            file.delete();
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            if (bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream)) {
                fileOutputStream.flush();
                fileOutputStream.close();
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(file)));
        return file;
    }

    static File saveBitmapToAlbum$default(SystemAlbumHelper systemAlbumHelper, Context context, Bitmap bitmap, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = systemAlbumHelper.createName();
        }
        return systemAlbumHelper.saveBitmapToAlbum(context, bitmap, str);
    }

    public static Flow saveToAlbum$default(SystemAlbumHelper systemAlbumHelper, Context context, Bitmap bitmap, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = systemAlbumHelper.createName();
        }
        return systemAlbumHelper.saveToAlbum(context, bitmap, str);
    }

    public static Flow saveToAlbum$default(SystemAlbumHelper systemAlbumHelper, Context context, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = systemAlbumHelper.createName();
        }
        return systemAlbumHelper.saveToAlbum(context, str, str2);
    }

    public final String createName() {
        return Intrinsics.stringPlus(LocalDateTime.now().toString("yyyyMMddHHmmss"), ".JPEG");
    }

    public final Flow<File> saveToAlbum(Context context, Bitmap bitmap, String fileName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        return FlowKt.flowOn(FlowKt.flow(new AnonymousClass1(context, bitmap, fileName, null)), Dispatchers.getIO());
    }

    public final Flow<File> saveToAlbum(Context context, String base64, String fileName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(base64, "base64");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        return FlowKt.flowOn(FlowKt.flow(new AnonymousClass2(base64, context, fileName, null)), Dispatchers.getIO());
    }
}
