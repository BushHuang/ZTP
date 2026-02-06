package com.xh.module.taskrewardstu.modules.taskwards.dialog;

import android.graphics.Rect;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.camera.GLSurfaceCameraActivity;
import com.xh.module.taskrewardstu.event.TakePhotoResultEvent;
import com.xh.module.taskrewardstu.helper.PermissionHelper;
import com.xh.module.taskrewardstu.helper.UploadLocalHelper;
import com.xh.module.taskrewardstu.modules.RouterManager;
import com.xh.module.taskrewardstu.widget.FontAdjustTextView;
import com.xh.response.libcommon.base.BaseDialog;
import com.xh.response.libcommon.base.LibBaseViewModel;
import com.xh.response.libcommon.base.core.ViewModelReqBuilder;
import com.xh.response.libcommon.base.core.ViewModelReqsKt;
import com.xh.response.libcommon.extension.CommonExtendKt;
import com.xh.response.libcommon.extension.StringExtendKt;
import com.xh.response.libcommon.extension.ViewExtendKt;
import com.xh.response.libcommon.helper.TimeIntervalHelper;
import com.xh.response.libcommon.helper.ToastHelper;
import com.xh.response.libcommon.http.upload.UploadHelper;
import com.xh.response.libcommon.utils.EventBusUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

@Metadata(d1 = {"\u0000S\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0017\u0018\u0000 :2\u00020\u0001:\u0001:B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010+\u001a\u00020\u0005H\u0016J\u000e\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002J\u0010\u0010-\u001a\u00020\b2\u0006\u0010.\u001a\u00020&H\u0002J\b\u0010/\u001a\u00020\bH\u0002J\u0010\u00100\u001a\u00020\b2\u0006\u00101\u001a\u00020&H\u0016J\b\u00102\u001a\u00020\bH\u0002J\b\u00103\u001a\u00020\bH\u0016J\u0010\u00104\u001a\u00020\b2\u0006\u00105\u001a\u000206H\u0007J\u0010\u00107\u001a\u00020\b2\u0006\u00108\u001a\u00020\u0007H\u0002J\b\u00109\u001a\u00020\bH\u0002R4\u0010\u0003\u001a\u001c\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0004\u0012\u00020\b\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u001d\u0010\u001a\u001a\u0004\u0018\u00010\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010 \u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u001f\u001a\u0004\b\"\u0010#R\u001c\u0010%\u001a\u0004\u0018\u00010&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006;"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/taskwards/dialog/TaskRewardDonePromptDialog;", "Lcom/xh/response/libcommon/base/BaseDialog;", "()V", "mCallBack", "Lkotlin/Function2;", "", "", "", "", "getMCallBack", "()Lkotlin/jvm/functions/Function2;", "setMCallBack", "(Lkotlin/jvm/functions/Function2;)V", "maxCount", "getMaxCount", "()I", "model", "Lcom/xh/response/libcommon/base/LibBaseViewModel;", "getModel", "()Lcom/xh/response/libcommon/base/LibBaseViewModel;", "setModel", "(Lcom/xh/response/libcommon/base/LibBaseViewModel;)V", "photoAdapter", "com/xh/module/taskrewardstu/modules/taskwards/dialog/TaskRewardDonePromptDialog$photoAdapter$1", "Lcom/xh/module/taskrewardstu/modules/taskwards/dialog/TaskRewardDonePromptDialog$photoAdapter$1;", "photoTag", "rcvPhoto", "Landroidx/recyclerview/widget/RecyclerView;", "getRcvPhoto", "()Landroidx/recyclerview/widget/RecyclerView;", "rcvPhoto$delegate", "Lkotlin/Lazy;", "timeIntervalHelper", "Lcom/xh/response/libcommon/helper/TimeIntervalHelper;", "getTimeIntervalHelper", "()Lcom/xh/response/libcommon/helper/TimeIntervalHelper;", "timeIntervalHelper$delegate", "viewEvaluate", "Landroid/view/View;", "getViewEvaluate", "()Landroid/view/View;", "setViewEvaluate", "(Landroid/view/View;)V", "getLayoutId", "getPhoto", "initEvaluate", "view1", "initPhoto", "initView", "view", "onConfirm", "onDestroyView", "onEvent", "event", "Lcom/xh/module/taskrewardstu/event/TakePhotoResultEvent;", "onPhotoCall", "photo", "openTakePhoto", "Companion", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TaskRewardDonePromptDialog extends BaseDialog {

    public static final Companion INSTANCE = new Companion(null);
    private Function2<? super Integer, ? super List<String>, Unit> mCallBack;
    private LibBaseViewModel model;
    private final TaskRewardDonePromptDialog$photoAdapter$1 photoAdapter;
    private View viewEvaluate;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private final int maxCount = 3;

    private final Lazy rcvPhoto = LazyKt.lazy(new Function0<RecyclerView>() {
        {
            super(0);
        }

        @Override
        public final RecyclerView invoke() {
            return (RecyclerView) this.this$0.findViewById(R.id.rcv_photo);
        }
    });

    private final Lazy timeIntervalHelper = LazyKt.lazy(new Function0<TimeIntervalHelper>() {
        @Override
        public final TimeIntervalHelper invoke() {
            return new TimeIntervalHelper(0L, null, 3, null);
        }
    });
    private final String photoTag = "TaskRewardDonePrompt";

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J.\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u001e\u0010\u0007\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\f0\b¨\u0006\r"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/taskwards/dialog/TaskRewardDonePromptDialog$Companion;", "", "()V", "show", "Lcom/xh/module/taskrewardstu/modules/taskwards/dialog/TaskRewardDonePromptDialog;", "mViewModel", "Lcom/xh/response/libcommon/base/LibBaseViewModel;", "callBack", "Lkotlin/Function2;", "", "", "", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TaskRewardDonePromptDialog show(LibBaseViewModel mViewModel, Function2<? super Integer, ? super List<String>, Unit> callBack) {
            Intrinsics.checkNotNullParameter(mViewModel, "mViewModel");
            Intrinsics.checkNotNullParameter(callBack, "callBack");
            TaskRewardDonePromptDialog taskRewardDonePromptDialog = new TaskRewardDonePromptDialog();
            taskRewardDonePromptDialog.setModel(mViewModel);
            taskRewardDonePromptDialog.setMCallBack(callBack);
            return taskRewardDonePromptDialog;
        }
    }

    public TaskRewardDonePromptDialog() {
        final int i = R.layout.taskrewardstu_view_photo_select;
        this.photoAdapter = new BaseQuickAdapter<String, BaseViewHolder>(i) {
            @Override
            protected void convert(BaseViewHolder holder, String item) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                boolean z = item.length() > 0;
                holder.setGone(R.id.iv_del, !z);
                holder.setGone(R.id.v_photo, !z);
                holder.setGone(R.id.iv_add, z);
                if (z) {
                    ImageView imageView = (ImageView) holder.getView(R.id.iv_photo);
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        Result.m1512constructorimpl(Glide.with(imageView.getContext()).load(item).placeholder(R.drawable.taskrewardstu_pic_loading).into(imageView));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m1512constructorimpl(ResultKt.createFailure(th));
                    }
                }
            }
        };
    }

    private final List<String> getPhoto() {
        List<String> data = getData();
        ArrayList arrayList = new ArrayList();
        for (Object obj : data) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final RecyclerView getRcvPhoto() {
        return (RecyclerView) this.rcvPhoto.getValue();
    }

    private final TimeIntervalHelper getTimeIntervalHelper() {
        return (TimeIntervalHelper) this.timeIntervalHelper.getValue();
    }

    private final void initEvaluate(View view1) {
        final FontAdjustTextView fontAdjustTextView = (FontAdjustTextView) view1.findViewById(R.id.one);
        final FontAdjustTextView fontAdjustTextView2 = (FontAdjustTextView) view1.findViewById(R.id.two);
        final FontAdjustTextView fontAdjustTextView3 = (FontAdjustTextView) view1.findViewById(R.id.three);
        ViewExtendKt.shakeClickNoMsg(fontAdjustTextView, new Function1<View, Unit>() {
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
                if (Intrinsics.areEqual(TaskRewardDonePromptDialog.this.getViewEvaluate(), fontAdjustTextView)) {
                    return;
                }
                View viewEvaluate = TaskRewardDonePromptDialog.this.getViewEvaluate();
                if (viewEvaluate != null) {
                    viewEvaluate.setSelected(false);
                }
                TaskRewardDonePromptDialog.this.setViewEvaluate(fontAdjustTextView);
                View viewEvaluate2 = TaskRewardDonePromptDialog.this.getViewEvaluate();
                if (viewEvaluate2 == null) {
                    return;
                }
                viewEvaluate2.setSelected(true);
            }
        });
        ViewExtendKt.shakeClickNoMsg(fontAdjustTextView2, new Function1<View, Unit>() {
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
                if (Intrinsics.areEqual(TaskRewardDonePromptDialog.this.getViewEvaluate(), fontAdjustTextView2)) {
                    return;
                }
                View viewEvaluate = TaskRewardDonePromptDialog.this.getViewEvaluate();
                if (viewEvaluate != null) {
                    viewEvaluate.setSelected(false);
                }
                TaskRewardDonePromptDialog.this.setViewEvaluate(fontAdjustTextView2);
                View viewEvaluate2 = TaskRewardDonePromptDialog.this.getViewEvaluate();
                if (viewEvaluate2 == null) {
                    return;
                }
                viewEvaluate2.setSelected(true);
            }
        });
        ViewExtendKt.shakeClickNoMsg(fontAdjustTextView3, new Function1<View, Unit>() {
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
                if (Intrinsics.areEqual(TaskRewardDonePromptDialog.this.getViewEvaluate(), fontAdjustTextView3)) {
                    return;
                }
                View viewEvaluate = TaskRewardDonePromptDialog.this.getViewEvaluate();
                if (viewEvaluate != null) {
                    viewEvaluate.setSelected(false);
                }
                TaskRewardDonePromptDialog.this.setViewEvaluate(fontAdjustTextView3);
                View viewEvaluate2 = TaskRewardDonePromptDialog.this.getViewEvaluate();
                if (viewEvaluate2 == null) {
                    return;
                }
                viewEvaluate2.setSelected(true);
            }
        });
    }

    private final void initPhoto() {
        addChildClickViewIds(R.id.iv_del, R.id.iv_add, R.id.iv_photo);
        RecyclerView rcvPhoto = getRcvPhoto();
        if (rcvPhoto != null) {
            rcvPhoto.setAdapter(this.photoAdapter);
            rcvPhoto.setLayoutManager(new LinearLayoutManager(rcvPhoto.getContext(), 0, false));
            rcvPhoto.setHasFixedSize(true);
            rcvPhoto.addItemDecoration(new RecyclerView.ItemDecoration() {
                @Override
                public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    outRect.right = CommonExtendKt.dp2px(Float.valueOf(12.0f));
                }
            });
        }
        setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                TaskRewardDonePromptDialog.m188initPhoto$lambda3(this.f$0, baseQuickAdapter, view, i);
            }
        });
        addData((TaskRewardDonePromptDialog$photoAdapter$1) "");
    }

    private static final void m188initPhoto$lambda3(TaskRewardDonePromptDialog taskRewardDonePromptDialog, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Intrinsics.checkNotNullParameter(taskRewardDonePromptDialog, "this$0");
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        if (taskRewardDonePromptDialog.getTimeIntervalHelper().canDo()) {
            try {
                Result.Companion companion = Result.INSTANCE;
                int id = view.getId();
                if (id == R.id.iv_del) {
                    baseQuickAdapter.removeAt(i);
                    List<String> data = taskRewardDonePromptDialog.photoAdapter.getData();
                    boolean z = false;
                    if (!(data instanceof Collection) || !data.isEmpty()) {
                        Iterator<T> it = data.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            } else if (StringExtendKt.isEmpty((String) it.next())) {
                                z = true;
                                break;
                            }
                        }
                    }
                    if (!z && CollectionsKt.getLastIndex(taskRewardDonePromptDialog.photoAdapter.getData()) < taskRewardDonePromptDialog.getMaxCount() - 1) {
                        taskRewardDonePromptDialog.photoAdapter.addData((TaskRewardDonePromptDialog$photoAdapter$1) "");
                    }
                } else if (id == R.id.iv_add) {
                    if (StringExtendKt.isEmpty(taskRewardDonePromptDialog.photoAdapter.getItem(i))) {
                        taskRewardDonePromptDialog.openTakePhoto();
                    }
                } else if (id == R.id.iv_photo) {
                    RouterManager.INSTANCE.openImagePreview(taskRewardDonePromptDialog.getPhoto(), i);
                }
                Result.m1512constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m1512constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    private final void onConfirm() {
        Object tag;
        String string;
        LibBaseViewModel libBaseViewModel = this.model;
        if (libBaseViewModel == null) {
            return;
        }
        List<String> photo = getPhoto();
        View view = this.viewEvaluate;
        Integer intOrNull = (view == null || (tag = view.getTag()) == null || (string = tag.toString()) == null) ? null : StringsKt.toIntOrNull(string);
        if (intOrNull == null) {
            ToastHelper.showToast$default("请选择一个评价", false, 2, null);
            return;
        }
        final int iIntValue = intOrNull.intValue();
        if (!photo.isEmpty()) {
            final Flow flowUploadWithSuccess$default = UploadLocalHelper.uploadWithSuccess$default(UploadLocalHelper.INSTANCE, photo, null, null, 6, null);
            ViewModelReqsKt.request$default(libBaseViewModel, new Flow<List<? extends String>>() {

                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
                public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                    final FlowCollector $this_unsafeFlow;

                    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                    @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.taskwards.dialog.TaskRewardDonePromptDialog$onConfirm$$inlined$map$1$2", f = "TaskRewardDonePromptDialog.kt", i = {}, l = {224}, m = "emit", n = {}, s = {})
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
                            List<UploadHelper.UploadResult.SuccessFile> files = ((UploadHelper.UploadResult.Success) obj).getFiles();
                            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(files, 10));
                            Iterator<T> it = files.iterator();
                            while (it.hasNext()) {
                                arrayList.add(((UploadHelper.UploadResult.SuccessFile) it.next()).getUrl());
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
                public Object collect(FlowCollector<? super List<? extends String>> flowCollector, Continuation continuation) {
                    Object objCollect = flowUploadWithSuccess$default.collect(new AnonymousClass2(flowCollector), continuation);
                    return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                }
            }, null, new Function1<ViewModelReqBuilder<List<? extends String>>, Unit>() {

                @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.taskwards.dialog.TaskRewardDonePromptDialog$onConfirm$2$1", f = "TaskRewardDonePromptDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                static final class AnonymousClass1 extends SuspendLambda implements Function2<List<? extends String>, Continuation<? super Unit>, Object> {
                    final int $evaluate;
                    Object L$0;
                    int label;
                    final TaskRewardDonePromptDialog this$0;

                    AnonymousClass1(TaskRewardDonePromptDialog taskRewardDonePromptDialog, int i, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.this$0 = taskRewardDonePromptDialog;
                        this.$evaluate = i;
                    }

                    @Override
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$evaluate, continuation);
                        anonymousClass1.L$0 = obj;
                        return anonymousClass1;
                    }

                    @Override
                    public Object invoke(List<? extends String> list, Continuation<? super Unit> continuation) {
                        return invoke2((List<String>) list, continuation);
                    }

                    public final Object invoke2(List<String> list, Continuation<? super Unit> continuation) {
                        return ((AnonymousClass1) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override
                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        List<String> list = (List) this.L$0;
                        Function2<Integer, List<String>, Unit> mCallBack = this.this$0.getMCallBack();
                        if (mCallBack != null) {
                            mCallBack.invoke(Boxing.boxInt(this.$evaluate), list);
                        }
                        this.this$0.dismissDialog();
                        return Unit.INSTANCE;
                    }
                }

                {
                    super(1);
                }

                @Override
                public Unit invoke(ViewModelReqBuilder<List<? extends String>> viewModelReqBuilder) {
                    invoke2((ViewModelReqBuilder<List<String>>) viewModelReqBuilder);
                    return Unit.INSTANCE;
                }

                public final void invoke2(ViewModelReqBuilder<List<String>> viewModelReqBuilder) {
                    Intrinsics.checkNotNullParameter(viewModelReqBuilder, "$this$request");
                    viewModelReqBuilder.success(new AnonymousClass1(TaskRewardDonePromptDialog.this, iIntValue, null));
                }
            }, 2, null);
        } else {
            Function2<? super Integer, ? super List<String>, Unit> function2 = this.mCallBack;
            if (function2 != null) {
                function2.invoke(Integer.valueOf(iIntValue), new ArrayList());
            }
            dismissDialog();
        }
    }

    private final void onPhotoCall(String photo) {
        int lastIndex = CollectionsKt.getLastIndex(getData());
        getData().set(lastIndex, photo);
        notifyItemChanged(lastIndex);
        if (lastIndex < this.maxCount - 1) {
            addData((TaskRewardDonePromptDialog$photoAdapter$1) "");
        }
    }

    private final void openTakePhoto() throws NoSuchMethodException, SecurityException {
        final FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        PermissionHelper.INSTANCE.checkCameraPermission(activity, new PermissionHelper.IPermissionCallBack() {
            @Override
            public void onGranted() {
                GLSurfaceCameraActivity.open(activity, this.photoTag, null);
            }
        });
    }

    @Override
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override
    public View _$_findCachedViewById(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override
    public int getLayoutId() {
        return R.layout.taskrewardstu_dialog_done_prompt;
    }

    public final Function2<Integer, List<String>, Unit> getMCallBack() {
        return this.mCallBack;
    }

    public final int getMaxCount() {
        return this.maxCount;
    }

    public final LibBaseViewModel getModel() {
        return this.model;
    }

    public final View getViewEvaluate() {
        return this.viewEvaluate;
    }

    @Override
    public void initView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        initEvaluate(view);
        initPhoto();
        EventBusUtil.register(this);
        FontAdjustTextView fontAdjustTextView = (FontAdjustTextView) view.findViewById(R.id.cancelText);
        FontAdjustTextView fontAdjustTextView2 = (FontAdjustTextView) view.findViewById(R.id.confirmText);
        ViewExtendKt.shakeClickNoMsg(fontAdjustTextView, new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view2) {
                invoke2(view2);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view2) {
                Intrinsics.checkNotNullParameter(view2, "it");
                TaskRewardDonePromptDialog.this.dismissDialog();
            }
        });
        ViewExtendKt.shakeClickNoMsg(fontAdjustTextView2, new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view2) {
                invoke2(view2);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view2) {
                Intrinsics.checkNotNullParameter(view2, "it");
                TaskRewardDonePromptDialog.this.onConfirm();
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        EventBusUtil.unregister(this);
        _$_clearFindViewByIdCache();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(TakePhotoResultEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.getTag(), this.photoTag)) {
            onPhotoCall(event.getPhoto());
        }
    }

    public final void setMCallBack(Function2<? super Integer, ? super List<String>, Unit> function2) {
        this.mCallBack = function2;
    }

    public final void setModel(LibBaseViewModel libBaseViewModel) {
        this.model = libBaseViewModel;
    }

    public final void setViewEvaluate(View view) {
        this.viewEvaluate = view;
    }
}
