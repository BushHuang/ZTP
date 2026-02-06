package com.xuehai.launcher.user;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.base.AbsFragment;
import com.xuehai.launcher.common.event.PersonalAppsEvent;
import com.xuehai.launcher.common.util.TraceHelper;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.data.entity.AppShortcut;
import com.xuehai.launcher.data.util.ext.FragmentExtKt;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.user.adapter.PersonalApplicationAdapter;
import com.xuehai.launcher.user.vm.PersonalApplicationViewModel;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 )2\u00020\u0001:\u0001)B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0002J\b\u0010\u0018\u001a\u00020\u0017H\u0002J&\u0010\u0019\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u0010\u0010 \u001a\u00020\u00172\u0006\u0010!\u001a\u00020\"H\u0007J\u001a\u0010#\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u000e2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u0010\u0010%\u001a\u00020\u00172\u0006\u0010&\u001a\u00020'H\u0002J\b\u0010(\u001a\u00020'H\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\f\u001a\u0004\b\u0013\u0010\u0014¨\u0006*"}, d2 = {"Lcom/xuehai/launcher/user/PersonalApplicationFragment;", "Lcom/xuehai/launcher/common/base/AbsFragment;", "()V", "llEmptyView", "Landroid/widget/LinearLayout;", "loadAppJob", "Lkotlinx/coroutines/Job;", "mAdapter", "Lcom/xuehai/launcher/user/adapter/PersonalApplicationAdapter;", "getMAdapter", "()Lcom/xuehai/launcher/user/adapter/PersonalApplicationAdapter;", "mAdapter$delegate", "Lkotlin/Lazy;", "mRootView", "Landroid/view/View;", "rlApplication", "Landroidx/recyclerview/widget/RecyclerView;", "viewModel", "Lcom/xuehai/launcher/user/vm/PersonalApplicationViewModel;", "getViewModel", "()Lcom/xuehai/launcher/user/vm/PersonalApplicationViewModel;", "viewModel$delegate", "initView", "", "loadData", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onPersonalAppsEvent", "event", "Lcom/xuehai/launcher/common/event/PersonalAppsEvent;", "onViewCreated", "view", "showEmptyView", "isEmpty", "", "useEventBus", "Companion", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PersonalApplicationFragment extends AbsFragment {

    public static final Companion INSTANCE = new Companion(null);
    private LinearLayout llEmptyView;
    private Job loadAppJob;
    private View mRootView;
    private RecyclerView rlApplication;

    private final Lazy viewModel;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    private final Lazy mAdapter = LazyKt.lazy(new Function0<PersonalApplicationAdapter>() {
        @Override
        public final PersonalApplicationAdapter invoke() {
            return new PersonalApplicationAdapter();
        }
    });

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lcom/xuehai/launcher/user/PersonalApplicationFragment$Companion;", "", "()V", "newInstance", "Lcom/xuehai/launcher/user/PersonalApplicationFragment;", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final PersonalApplicationFragment newInstance() {
            return new PersonalApplicationFragment();
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.PersonalApplicationFragment$loadData$1", f = "PersonalApplicationFragment.kt", i = {}, l = {89}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PersonalApplicationFragment.this.new AnonymousClass1(continuation);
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
                TraceHelper.beginSection("PersonalApplicationFragment:loadPersonalAppList");
                Flow<List<AppShortcut>> flowLoadPersonalAppList = PersonalApplicationFragment.this.getViewModel().loadPersonalAppList();
                final PersonalApplicationFragment personalApplicationFragment = PersonalApplicationFragment.this;
                this.label = 1;
                if (flowLoadPersonalAppList.collect(new FlowCollector() {
                    @Override
                    public Object emit(Object obj2, Continuation continuation) {
                        return emit((List<AppShortcut>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(List<AppShortcut> list, Continuation<? super Unit> continuation) {
                        personalApplicationFragment.getMAdapter().setList(list);
                        PersonalApplicationFragment personalApplicationFragment2 = personalApplicationFragment;
                        personalApplicationFragment2.showEmptyView(personalApplicationFragment2.getMAdapter().getData().isEmpty());
                        TraceHelper.beginSection("PersonalApplicationFragment:loadPersonalAppList");
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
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

    public PersonalApplicationFragment() {
        final PersonalApplicationFragment personalApplicationFragment = this;
        this.viewModel = FragmentExtKt.createMyViewModelLazy(personalApplicationFragment, new Function0<ComponentActivity>() {
            {
                super(0);
            }

            @Override
            public final ComponentActivity invoke() {
                return personalApplicationFragment.getActivity();
            }
        }, Reflection.getOrCreateKotlinClass(PersonalApplicationViewModel.class), new Function0<ViewModelStore>() {
            {
                super(0);
            }

            @Override
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = personalApplicationFragment.getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "this.viewModelStore");
                return viewModelStore;
            }
        }, new Function0<ViewModelProvider.Factory>() {
            @Override
            public final ViewModelProvider.Factory invoke() {
                return ViewModelFactoryKt.obtainViewModelFactory();
            }
        });
    }

    private final PersonalApplicationAdapter getMAdapter() {
        return (PersonalApplicationAdapter) this.mAdapter.getValue();
    }

    private final PersonalApplicationViewModel getViewModel() {
        return (PersonalApplicationViewModel) this.viewModel.getValue();
    }

    private final void initView() {
        TextView textView;
        TextView textView2;
        View view = this.mRootView;
        this.rlApplication = view != null ? (RecyclerView) view.findViewById(R.id.rlApplication) : null;
        View view2 = this.mRootView;
        this.llEmptyView = view2 != null ? (LinearLayout) view2.findViewById(R.id.llEmptyView) : null;
        View view3 = this.mRootView;
        if (view3 != null && (textView2 = (TextView) view3.findViewById(R.id.tvUseHelp)) != null) {
            ViewExtKt.onClick(textView2, new Function1<View, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(View view4) {
                    invoke2(view4);
                    return Unit.INSTANCE;
                }

                public final void invoke2(View view4) {
                    Intrinsics.checkNotNullParameter(view4, "it");
                    PersonalApplicationHelpAct.INSTANCE.start(PersonalApplicationFragment.this.getContext());
                }
            });
        }
        View view4 = this.mRootView;
        if (view4 != null && (textView = (TextView) view4.findViewById(R.id.tvAddApp)) != null) {
            ViewExtKt.onClick(textView, new Function1<View, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(View view5) {
                    invoke2(view5);
                    return Unit.INSTANCE;
                }

                public final void invoke2(View view5) {
                    Intrinsics.checkNotNullParameter(view5, "it");
                    EditPersonalApplicationAct.INSTANCE.start(PersonalApplicationFragment.this.getContext());
                }
            });
        }
        RecyclerView recyclerView = this.rlApplication;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            recyclerView.setAdapter(getMAdapter());
        }
        loadData();
    }

    private final void loadData() {
        Job job = this.loadAppJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.loadAppJob = LifecycleOwnerKt.getLifecycleScope(this).launchWhenResumed(new AnonymousClass1(null));
    }

    @JvmStatic
    public static final PersonalApplicationFragment newInstance() {
        return INSTANCE.newInstance();
    }

    private final void showEmptyView(boolean isEmpty) {
        if (isEmpty) {
            LinearLayout linearLayout = this.llEmptyView;
            if (linearLayout != null) {
                ViewExtKt.visible(linearLayout);
            }
            RecyclerView recyclerView = this.rlApplication;
            if (recyclerView != null) {
                ViewExtKt.gone(recyclerView);
                return;
            }
            return;
        }
        LinearLayout linearLayout2 = this.llEmptyView;
        if (linearLayout2 != null) {
            ViewExtKt.gone(linearLayout2);
        }
        RecyclerView recyclerView2 = this.rlApplication;
        if (recyclerView2 != null) {
            ViewExtKt.visible(recyclerView2);
        }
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
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_personal_application_layout, container, false);
        this.mRootView = viewInflate;
        return viewInflate;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPersonalAppsEvent(PersonalAppsEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        loadData();
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initView();
    }

    @Override
    public boolean useEventBus() {
        return true;
    }
}
