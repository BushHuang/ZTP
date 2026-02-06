package com.xh.module.taskrewardstu.modules.taskwards;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.reflect.TypeToken;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.base.BaseFragment;
import com.xh.module.taskrewardstu.base.BaseViewModel;
import com.xh.module.taskrewardstu.http.response.BarrierResult;
import com.xh.module.taskrewardstu.utils.AudioPlayerAnimHelper;
import com.xh.response.libcommon.extension.ViewExtendKt;
import com.xh.xhcore.common.util.JsonUtil;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0011\u001a\u00020\u0012H\u0014J\b\u0010\u0013\u001a\u00020\u0014H\u0014J!\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\u0006\u0010\u0018\u001a\u00020\u0019H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u001aR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0006\u001a\u0004\u0018\u00010\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001d\u0010\f\u001a\u0004\u0018\u00010\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001b"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/taskwards/TranscriptsFragment;", "Lcom/xh/module/taskrewardstu/base/BaseFragment;", "Lcom/xh/module/taskrewardstu/base/BaseViewModel;", "()V", "audioPlayerAnimHelper", "Lcom/xh/module/taskrewardstu/utils/AudioPlayerAnimHelper;", "llEmpty", "Landroid/widget/LinearLayout;", "getLlEmpty", "()Landroid/widget/LinearLayout;", "llEmpty$delegate", "Lkotlin/Lazy;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "recyclerView$delegate", "initView", "", "layoutId", "", "parseToList", "", "Lcom/xh/module/taskrewardstu/http/response/BarrierResult;", "params", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TranscriptsFragment extends BaseFragment<BaseViewModel> {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private final AudioPlayerAnimHelper audioPlayerAnimHelper = new AudioPlayerAnimHelper();

    private final Lazy recyclerView = LazyKt.lazy(new Function0<RecyclerView>() {
        {
            super(0);
        }

        @Override
        public final RecyclerView invoke() {
            View view = this.this$0.mRootView;
            if (view == null) {
                return null;
            }
            return (RecyclerView) view.findViewById(R.id.recycler_view);
        }
    });

    private final Lazy llEmpty = LazyKt.lazy(new Function0<LinearLayout>() {
        {
            super(0);
        }

        @Override
        public final LinearLayout invoke() {
            View view = this.this$0.mRootView;
            if (view == null) {
                return null;
            }
            return (LinearLayout) view.findViewById(R.id.ll_empty);
        }
    });

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.taskwards.TranscriptsFragment$initView$1", f = "TranscriptsFragment.kt", i = {}, l = {44}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final String $params;
        final int $qualityType;
        int label;

        AnonymousClass1(String str, int i, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$params = str;
            this.$qualityType = i;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TranscriptsFragment.this.new AnonymousClass1(this.$params, this.$qualityType, continuation);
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
                this.label = 1;
                obj = TranscriptsFragment.this.parseToList(this.$params, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            List list = (List) obj;
            List list2 = list;
            if (list2 == null || list2.isEmpty()) {
                ViewExtendKt.visible(TranscriptsFragment.this.getLlEmpty());
                ViewExtendKt.gone(TranscriptsFragment.this.getRecyclerView());
                return Unit.INSTANCE;
            }
            TranscriptsFragment.this.getLifecycle().addObserver(TranscriptsFragment.this.audioPlayerAnimHelper);
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (Intrinsics.areEqual(((BarrierResult) obj2).getIsRight(), Boxing.boxBoolean(true))) {
                    arrayList.add(obj2);
                }
            }
            int i2 = arrayList.size() * 2 <= list.size() ? 1 : 0;
            TranscriptsAdapter transcriptsAdapter = new TranscriptsAdapter();
            RecyclerView recyclerView = TranscriptsFragment.this.getRecyclerView();
            if (recyclerView != null) {
                recyclerView.setAdapter(transcriptsAdapter);
            }
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(TranscriptsFragment.this.getActivity());
            linearLayoutManager.setOrientation(1);
            RecyclerView recyclerView2 = TranscriptsFragment.this.getRecyclerView();
            if (recyclerView2 != null) {
                recyclerView2.setLayoutManager(linearLayoutManager);
            }
            transcriptsAdapter.setResult(Boxing.boxInt(i2), Boxing.boxInt(this.$qualityType));
            transcriptsAdapter.setData$com_github_CymChad_brvah(list);
            final TranscriptsFragment transcriptsFragment = TranscriptsFragment.this;
            transcriptsAdapter.setClick(new Function2<BarrierResult, ImageView, Unit>() {
                {
                    super(2);
                }

                @Override
                public Unit invoke(BarrierResult barrierResult, ImageView imageView) {
                    invoke2(barrierResult, imageView);
                    return Unit.INSTANCE;
                }

                public final void invoke2(BarrierResult barrierResult, ImageView imageView) {
                    Intrinsics.checkNotNullParameter(barrierResult, "data");
                    Intrinsics.checkNotNullParameter(imageView, "view");
                    transcriptsFragment.audioPlayerAnimHelper.startPlayAudio(barrierResult, imageView);
                }
            });
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a&\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002 \u0003*\u0012\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0018\u00010\u00040\u0001*\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "Lcom/xh/module/taskrewardstu/http/response/BarrierResult;", "kotlin.jvm.PlatformType", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.taskwards.TranscriptsFragment$parseToList$2", f = "TranscriptsFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<BarrierResult>>, Object> {
        final String $params;
        int label;

        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$params = str;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$params, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<BarrierResult>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return JsonUtil.parseToList(this.$params, new TypeToken<List<BarrierResult>>() {
            }.getType());
        }
    }

    private final LinearLayout getLlEmpty() {
        return (LinearLayout) this.llEmpty.getValue();
    }

    private final RecyclerView getRecyclerView() {
        return (RecyclerView) this.recyclerView.getValue();
    }

    private final Object parseToList(String str, Continuation<? super List<BarrierResult>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str, null), continuation);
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
    protected void initView() {
        Bundle arguments = getArguments();
        String string = arguments == null ? null : arguments.getString("PARAMS_BEAN");
        if (string == null) {
            return;
        }
        Bundle arguments2 = getArguments();
        int i = arguments2 == null ? 0 : arguments2.getInt("PARAMS_TYPE");
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "lifecycle");
        LifecycleKt.getCoroutineScope(lifecycle).launchWhenResumed(new AnonymousClass1(string, i, null));
    }

    @Override
    protected int layoutId() {
        return R.layout.taskrewardstu_fragment_transcripts;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
