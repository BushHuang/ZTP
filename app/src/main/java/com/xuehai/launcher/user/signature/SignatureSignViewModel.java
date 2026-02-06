package com.xuehai.launcher.user.signature;

import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Environment;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.google.gson.JsonObject;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.base.AbsViewModel;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.base.XhApplication;
import com.xuehai.launcher.common.constants.FilePath;
import com.xuehai.launcher.common.download.DownloadCallback;
import com.xuehai.launcher.common.http.UploadHelper;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.network.NetworkType;
import com.xuehai.launcher.common.widget.dialog.DialogProvider;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.entity.SignatureInfo;
import com.xuehai.launcher.data.util.app.SpecialApp;
import com.xuehai.launcher.data.util.bury.BuryDetail;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import com.xuehai.launcher.user.R;
import com.xuehai.launcher.user.data.SignatureRepository;
import com.zaze.utils.DeviceUtil;
import com.zaze.utils.FileUtil;
import com.zaze.utils.ZCallback;
import com.zaze.utils.ZStringUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0001,B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00072\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002J\u0006\u0010\u0017\u001a\u00020\rJ\u0006\u0010\u0018\u001a\u00020\rJ\u000e\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u001bJ\u0012\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00150\u001dJ\b\u0010\u001e\u001a\u00020\rH\u0002J\b\u0010\u001f\u001a\u00020\rH\u0002J\"\u0010 \u001a\u00020\r2\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010\u0007H\u0002J\u0010\u0010$\u001a\u00020\r2\u0006\u0010%\u001a\u00020&H\u0002J2\u0010'\u001a\u00020\r2\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u00072\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00070\u00152\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015J\u0016\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00110\u00152\u0006\u0010+\u001a\u00020\u0007H\u0002R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\tR\u001e\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/xuehai/launcher/user/signature/SignatureSignViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "handwritingErrorHint", "Landroidx/lifecycle/MutableLiveData;", "", "getHandwritingErrorHint", "()Landroidx/lifecycle/MutableLiveData;", "signatureRepository", "Lcom/xuehai/launcher/user/data/SignatureRepository;", "toNextAction", "", "getToNextAction", "userNameRarelyWordList", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "compoundBitmaps", "bitmaps", "", "Landroid/graphics/Bitmap;", "downloadRarelyWordsFile", "getRarelyWords", "isRarelyWord", "index", "", "loadSignInfo", "Lkotlinx/coroutines/flow/Flow;", "openWifi", "readRarelyWordFile", "reqPostSignatureInfo", "contact", "phone", "result", "reqRarelyWordFileChangeTime", "localFileTime", "", "submit", "words", "bitmapList", "userNameRarelyWordArray", "reqRarelyWords", "Companion", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SignatureSignViewModel extends AbsAndroidViewModel {

    public static final Companion INSTANCE = new Companion(null);
    private static final String RARELY_WORD_PATH = FilePath.DOWNLOAD_DIR + "/RarelyWord.txt";
    private final MutableLiveData<String> handwritingErrorHint;
    private final SignatureRepository signatureRepository;
    private final MutableLiveData<Unit> toNextAction;
    private final ArrayList<Boolean> userNameRarelyWordList;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/xuehai/launcher/user/signature/SignatureSignViewModel$Companion;", "", "()V", "RARELY_WORD_PATH", "", "getRARELY_WORD_PATH", "()Ljava/lang/String;", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getRARELY_WORD_PATH() {
            return SignatureSignViewModel.RARELY_WORD_PATH;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.signature.SignatureSignViewModel$submit$2", f = "SignatureSignViewModel.kt", i = {}, l = {115}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final List<Bitmap> $bitmapList;
        final String $contact;
        final String $phone;
        final List<String> $words;
        int label;
        final SignatureSignViewModel this$0;

        AnonymousClass2(List<String> list, SignatureSignViewModel signatureSignViewModel, List<Bitmap> list2, String str, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$words = list;
            this.this$0 = signatureSignViewModel;
            this.$bitmapList = list2;
            this.$contact = str;
            this.$phone = str2;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$words, this.this$0, this.$bitmapList, this.$contact, this.$phone, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String username = SessionData.getUsername();
                StringBuffer stringBuffer = new StringBuffer();
                List<String> list = this.$words;
                SignatureSignViewModel signatureSignViewModel = this.this$0;
                for (String str : list) {
                    if (TextUtils.isEmpty(str)) {
                        LiveDataExtKt.set(signatureSignViewModel.getHandwritingErrorHint(), signatureSignViewModel.getApplication().getResources().getString(R.string.user_signature_error2));
                        return Unit.INSTANCE;
                    }
                    stringBuffer.append(str);
                }
                if (!Intrinsics.areEqual(stringBuffer.toString(), username)) {
                    LiveDataExtKt.set(this.this$0.getHandwritingErrorHint(), this.this$0.getApplication().getResources().getString(R.string.user_signature_error));
                    BuryDetail.signatureClickCommitButton(false);
                    return Unit.INSTANCE;
                }
                LiveDataExtKt.set(this.this$0.getHandwritingErrorHint(), null);
                BuryDetail.signatureClickCommitButton(true);
                LiveDataExtKt.set(this.this$0.getDataLoading(), Boxing.boxBoolean(true));
                this.label = 1;
                obj = BuildersKt.withContext(ThreadPlugins.INSTANCE.getFileDispatcher(), new SignatureSignViewModel$submit$2$bmpFile$1(this.this$0, this.$bitmapList, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            String str2 = (String) obj;
            String str3 = str2;
            if (str3 == null || str3.length() == 0) {
                this.this$0.toastMessage("生成手写图片失败");
                AbsViewModel.hideProgress$default(this.this$0, 0L, 1, null);
                return Unit.INSTANCE;
            }
            final SignatureSignViewModel signatureSignViewModel2 = this.this$0;
            final String str4 = this.$contact;
            final String str5 = this.$phone;
            UploadHelper.uploadFileLogService(str2, new ZCallback<String>() {
                @Override
                public void onCompleted() {
                }

                @Override
                public void onError(int errorCode, String errorMsg) {
                    super.onError(errorCode, errorMsg);
                    LiveDataExtKt.set(signatureSignViewModel2.getShowMessage(), "上传签名文件失败，请重新上传");
                    LiveDataExtKt.set(signatureSignViewModel2.getDataLoading(), false);
                }

                @Override
                public void onNext(String result) {
                    signatureSignViewModel2.reqPostSignatureInfo(str4, str5, result);
                }
            });
            return Unit.INSTANCE;
        }
    }

    public SignatureSignViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.signatureRepository = new SignatureRepository();
        this.handwritingErrorHint = new MutableLiveData<>();
        this.userNameRarelyWordList = new ArrayList<>();
        this.toNextAction = new MutableLiveData<>();
    }

    private final String compoundBitmaps(List<Bitmap> bitmaps) {
        if (bitmaps.isEmpty()) {
            return null;
        }
        try {
            int width = 0;
            int iMax = 0;
            for (Bitmap bitmap : bitmaps) {
                width += bitmap.getWidth();
                iMax = Math.max(iMax, bitmap.getHeight());
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, iMax, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            Iterator<Bitmap> it = bitmaps.iterator();
            float width2 = 0.0f;
            while (it.hasNext()) {
                canvas.drawBitmap(it.next(), width2, 0.0f, (Paint) null);
                width2 += r5.getWidth();
            }
            String str = Environment.getExternalStorageDirectory().getAbsolutePath() + "/bitmap.png";
            FileOutputStream fileOutputStream = new FileOutputStream(str);
            bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            fileOutputStream.close();
            return str;
        } catch (Throwable unused) {
            return null;
        }
    }

    private final void openWifi() {
        SpecialApp.INSTANCE.startConnectWifi(BaseApplication.INSTANCE.getInstance(), new Function1<String, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            public final void invoke2(String str) {
                Intrinsics.checkNotNullParameter(str, "it");
                SignatureSignViewModel.this.showProgress(str);
            }
        }, new Function0<Unit>() {
            {
                super(0);
            }

            @Override
            public Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            public final void invoke2() {
                AbsViewModel.hideProgress$default(SignatureSignViewModel.this, 0L, 1, null);
            }
        });
    }

    private final void readRarelyWordFile() {
        String text;
        File file = new File(RARELY_WORD_PATH);
        if (file.exists()) {
            FileReader fileReader = new FileReader(file);
            text = TextStreamsKt.readText(fileReader);
            fileReader.close();
        } else {
            text = "";
        }
        userNameRarelyWordArray(text);
    }

    private final void reqPostSignatureInfo(String contact, String phone, String result) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("userId", Long.valueOf(SessionData.getUserId()));
        jsonObject.addProperty("deviceNumber", XhApplication.getInstance().getDeviceId());
        jsonObject.addProperty("imei", ZStringUtil.parseString(DeviceUtil.getDeviceId(BaseApplication.INSTANCE.getInstance())));
        jsonObject.addProperty("contact", contact);
        jsonObject.addProperty("contactPhoneNumber", phone);
        jsonObject.addProperty("signature", SessionData.getUsername());
        jsonObject.addProperty("signatureUrl", result);
        jsonObject.addProperty("date", String.valueOf(System.currentTimeMillis()));
        String string = jsonObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "JsonObject().apply {\n   …g())\n        }.toString()");
        this.signatureRepository.uploadSignatureForm(string, new ZCallback<String>() {
            @Override
            public void onCompleted() {
                LiveDataExtKt.set(SignatureSignViewModel.this.getDataLoading(), false);
            }

            @Override
            public void onError(int errorCode, String errorMsg) {
                super.onError(errorCode, errorMsg);
                LiveDataExtKt.set(SignatureSignViewModel.this.getShowMessage(), "签收失败:\n" + errorMsg);
                if (Intrinsics.areEqual("联系人手机号不正确", errorMsg)) {
                    BuryDetail.onClick("10132");
                }
            }

            @Override
            public void onNext(String result2) {
                ModelFactory.getSignatureModel().saveSignatureStatus(SignatureInfo.SignatureStatus.FINISH_SIGNATURE);
                BuryDetail.onClick("10131");
                LiveDataExtKt.action(SignatureSignViewModel.this.getToNextAction());
            }
        });
    }

    private final void reqRarelyWordFileChangeTime(final long localFileTime) {
        this.signatureRepository.getRarelyWordsChangeTime().subscribe(new MyObserver<Long>(getCompositeDisposable()) {
            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.downloadRarelyWordsFile();
            }

            public void onNext(long result) {
                if (result <= localFileTime && result != -1) {
                    this.readRarelyWordFile();
                    return;
                }
                MyLog.i("[Lc]::Debug", "远程生僻字有更新，本地版本：" + localFileTime);
                FileUtil.deleteFile(SignatureSignViewModel.INSTANCE.getRARELY_WORD_PATH());
                this.downloadRarelyWordsFile();
            }

            @Override
            public void onNext(Object obj) {
                onNext(((Number) obj).longValue());
            }
        });
    }

    private final List<Boolean> userNameRarelyWordArray(String reqRarelyWords) {
        String username = SessionData.getUsername();
        this.userNameRarelyWordList.clear();
        int length = username.length();
        for (int i = 0; i < length; i++) {
            if (StringsKt.contains$default((CharSequence) reqRarelyWords, (CharSequence) String.valueOf(username.charAt(i)), false, 2, (Object) null)) {
                this.userNameRarelyWordList.add(true);
            } else {
                this.userNameRarelyWordList.add(false);
            }
        }
        return this.userNameRarelyWordList;
    }

    public final void downloadRarelyWordsFile() {
        this.signatureRepository.downloadRarelyWordFile(RARELY_WORD_PATH, new DownloadCallback() {
            @Override
            public void onFailed(int id, int code, String s, String savePath) {
                Intrinsics.checkNotNullParameter(savePath, "savePath");
                MyLog.i("[Lc]::Download", "生僻字文件下载失败");
            }

            @Override
            public void onProgress(int id, double fileTotalSize, double fileDownSize, String s) {
            }

            @Override
            public void onStart(int id) {
            }

            @Override
            public void onSuccess(int id, String s, String savePath) {
                Intrinsics.checkNotNullParameter(savePath, "savePath");
                MyLog.i("[Lc]::Download", "生僻字文件下载成功");
                SignatureSignViewModel.this.readRarelyWordFile();
            }
        });
    }

    public final MutableLiveData<String> getHandwritingErrorHint() {
        return this.handwritingErrorHint;
    }

    public final void getRarelyWords() {
        File file = new File(RARELY_WORD_PATH);
        if (file.exists()) {
            reqRarelyWordFileChangeTime(new Date(file.lastModified()).getTime());
        } else {
            downloadRarelyWordsFile();
        }
    }

    public final MutableLiveData<Unit> getToNextAction() {
        return this.toNextAction;
    }

    public final boolean isRarelyWord(int index) {
        try {
            Boolean bool = this.userNameRarelyWordList.get(index);
            Intrinsics.checkNotNullExpressionValue(bool, "{\n            userNameRa…WordList[index]\n        }");
            return bool.booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    public final Flow<List<String>> loadSignInfo() {
        final Flow flowFlowOn = FlowKt.flowOn(FlowKt.flowOf(SessionData.getUsername()), ThreadPlugins.INSTANCE.getIoDispatcher());
        return new Flow<ArrayList<String>>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                final FlowCollector $this_unsafeFlow;

                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xuehai.launcher.user.signature.SignatureSignViewModel$loadSignInfo$$inlined$map$1$2", f = "SignatureSignViewModel.kt", i = {}, l = {224}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                @Override
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        ArrayList arrayList = new ArrayList();
                        int length = ((String) obj).length();
                        for (int i2 = 0; i2 < length; i2++) {
                            arrayList.add("");
                        }
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(arrayList, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override
            public Object collect(FlowCollector<? super ArrayList<String>> flowCollector, Continuation continuation) {
                Object objCollect = flowFlowOn.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
    }

    public final void submit(String contact, String phone, List<String> words, List<Bitmap> bitmapList) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(words, "words");
        Intrinsics.checkNotNullParameter(bitmapList, "bitmapList");
        if (Intrinsics.areEqual(SessionData.INSTANCE.getEnableNetwork(), NetworkType.Null.INSTANCE)) {
            getTipDialog().postValue(DialogProvider.Builder.negative$default(DialogProvider.Builder.message$default(new DialogProvider.Builder().tag("openWifi"), getString(R.string.wifi_offline_warn), 0, 2, null), "确定", null, 2, null).positive("连接网络", new Function1<View, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(View view) {
                    invoke2(view);
                    return Unit.INSTANCE;
                }

                public final void invoke2(View view) {
                    Intrinsics.checkNotNullParameter(view, "it");
                    SignatureSignViewModel.this.openWifi();
                }
            }));
        } else {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass2(words, this, bitmapList, contact, phone, null), 3, null);
        }
    }
}
