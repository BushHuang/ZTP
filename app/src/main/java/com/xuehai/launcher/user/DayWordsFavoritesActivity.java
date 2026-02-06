package com.xuehai.launcher.user;

import android.os.Bundle;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnLoadMoreListener;
import com.xh.xhcore.common.util.DensityUtil;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.common.data.entity.DayWords;
import com.xuehai.launcher.common.data.entity.DayWordsHistory;
import com.xuehai.launcher.common.widget.TransItemDecoration;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.ext.AppCompatActivityExtKt;
import com.xuehai.launcher.data.util.ext.MyViewModelLazy;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.user.adapter.DayWordsHistoryAdapter;
import com.xuehai.launcher.user.databinding.ActivityDayWordsFavoritesBinding;
import com.xuehai.launcher.user.vm.DayWordsFavoritesViewModel;
import com.xuehai.launcher.user.vm.DayWordsHistoryViewModel;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0014R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000e\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\b\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001e"}, d2 = {"Lcom/xuehai/launcher/user/DayWordsFavoritesActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "binding", "Lcom/xuehai/launcher/user/databinding/ActivityDayWordsFavoritesBinding;", "getBinding", "()Lcom/xuehai/launcher/user/databinding/ActivityDayWordsFavoritesBinding;", "binding$delegate", "Lkotlin/Lazy;", "historyAdapter", "Lcom/xuehai/launcher/user/adapter/DayWordsHistoryAdapter;", "getHistoryAdapter", "()Lcom/xuehai/launcher/user/adapter/DayWordsHistoryAdapter;", "historyAdapter$delegate", "viewModel", "Lcom/xuehai/launcher/user/vm/DayWordsFavoritesViewModel;", "getViewModel", "()Lcom/xuehai/launcher/user/vm/DayWordsFavoritesViewModel;", "viewModel$delegate", "viewModelHistory", "Lcom/xuehai/launcher/user/vm/DayWordsHistoryViewModel;", "getViewModelHistory", "()Lcom/xuehai/launcher/user/vm/DayWordsHistoryViewModel;", "viewModelHistory$delegate", "init", "", "savedInstanceState", "Landroid/os/Bundle;", "statusBarColor", "", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DayWordsFavoritesActivity extends AbsActivity {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    private final Lazy binding;

    private final Lazy historyAdapter;

    private final Lazy viewModel;

    private final Lazy viewModelHistory;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.DayWordsFavoritesActivity$init$6", f = "DayWordsFavoritesActivity.kt", i = {}, l = {89}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/xuehai/launcher/common/data/entity/DayWordsHistory;"}, k = 3, mv = {1, 6, 0}, xi = 48)
        @DebugMetadata(c = "com.xuehai.launcher.user.DayWordsFavoritesActivity$init$6$1", f = "DayWordsFavoritesActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<DayWordsHistory, Continuation<? super Unit>, Object> {
            Object L$0;
            int label;
            final DayWordsFavoritesActivity this$0;

            AnonymousClass1(DayWordsFavoritesActivity dayWordsFavoritesActivity, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = dayWordsFavoritesActivity;
            }

            @Override
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override
            public final Object invoke(DayWordsHistory dayWordsHistory, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(dayWordsHistory, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                DayWordsHistory dayWordsHistory = (DayWordsHistory) this.L$0;
                if (dayWordsHistory == null || dayWordsHistory.getEmpty()) {
                    this.this$0.getBinding().stateLayout.showEmptyView();
                } else {
                    this.this$0.getBinding().stateLayout.showContentView();
                    if (dayWordsHistory.isReset()) {
                        if (dayWordsHistory.getLast()) {
                            this.this$0.getBinding().smartRefreshLayout.finishLoadMoreWithNoMoreData();
                        }
                        this.this$0.getHistoryAdapter().setDataList(dayWordsHistory.getContent());
                    } else {
                        if (dayWordsHistory.getLast()) {
                            this.this$0.getBinding().smartRefreshLayout.finishLoadMoreWithNoMoreData();
                        } else {
                            this.this$0.getBinding().smartRefreshLayout.finishLoadMore();
                        }
                        this.this$0.getHistoryAdapter().loadMoreList(dayWordsHistory.getContent());
                    }
                }
                return Unit.INSTANCE;
            }
        }

        AnonymousClass6(Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DayWordsFavoritesActivity.this.new AnonymousClass6(continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass6) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (FlowKt.collectLatest(DayWordsFavoritesActivity.this.getViewModel().getDayWordsFavoritesFlow(), new AnonymousClass1(DayWordsFavoritesActivity.this, null), this) == coroutine_suspended) {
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

    public DayWordsFavoritesActivity() {
        final DayWordsFavoritesActivity dayWordsFavoritesActivity = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() {
            @Override
            public final ViewModelProvider.Factory invoke() {
                return ViewModelFactoryKt.obtainViewModelFactory();
            }
        };
        this.viewModel = new MyViewModelLazy(new Function0<ComponentActivity>() {
            {
                super(0);
            }

            @Override
            public final ComponentActivity invoke() {
                return dayWordsFavoritesActivity;
            }
        }, Reflection.getOrCreateKotlinClass(DayWordsFavoritesViewModel.class), new Function0<ViewModelStore>() {
            {
                super(0);
            }

            @Override
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = dayWordsFavoritesActivity.getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "viewModelStore");
                return viewModelStore;
            }
        }, function0 == null ? new Function0<ViewModelProvider.Factory>() {
            {
                super(0);
            }

            @Override
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = dayWordsFavoritesActivity.getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        } : function0);
        Function0<ViewModelProvider.Factory> function02 = new Function0<ViewModelProvider.Factory>() {
            @Override
            public final ViewModelProvider.Factory invoke() {
                return ViewModelFactoryKt.obtainViewModelFactory();
            }
        };
        this.viewModelHistory = new MyViewModelLazy(new Function0<ComponentActivity>() {
            {
                super(0);
            }

            @Override
            public final ComponentActivity invoke() {
                return dayWordsFavoritesActivity;
            }
        }, Reflection.getOrCreateKotlinClass(DayWordsHistoryViewModel.class), new Function0<ViewModelStore>() {
            {
                super(0);
            }

            @Override
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = dayWordsFavoritesActivity.getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "viewModelStore");
                return viewModelStore;
            }
        }, function02 == null ? new Function0<ViewModelProvider.Factory>() {
            {
                super(0);
            }

            @Override
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = dayWordsFavoritesActivity.getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        } : function02);
        this.binding = LazyKt.lazy(new Function0<ActivityDayWordsFavoritesBinding>() {
            {
                super(0);
            }

            @Override
            public final ActivityDayWordsFavoritesBinding invoke() {
                return (ActivityDayWordsFavoritesBinding) DataBindingUtil.setContentView(this.this$0, R.layout.activity_day_words_favorites);
            }
        });
        this.historyAdapter = LazyKt.lazy(new Function0<DayWordsHistoryAdapter>() {
            {
                super(0);
            }

            @Override
            public final DayWordsHistoryAdapter invoke() {
                DayWordsFavoritesActivity dayWordsFavoritesActivity2 = this.this$0;
                List listEmptyList = CollectionsKt.emptyList();
                final DayWordsFavoritesActivity dayWordsFavoritesActivity3 = this.this$0;
                return new DayWordsHistoryAdapter(dayWordsFavoritesActivity2, listEmptyList, false, new Function2<DayWords, Integer, Unit>() {
                    {
                        super(2);
                    }

                    @Override
                    public Unit invoke(DayWords dayWords, Integer num) {
                        invoke(dayWords, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(DayWords dayWords, int i) {
                        Intrinsics.checkNotNullParameter(dayWords, "value");
                        if (dayWords.isCollected()) {
                            dayWordsFavoritesActivity3.getViewModelHistory().reqDayWordsDeleteCollection(dayWords, i);
                        } else {
                            dayWordsFavoritesActivity3.getViewModelHistory().reqDayWordsCollection(dayWords, i);
                        }
                    }
                });
            }
        });
    }

    private final ActivityDayWordsFavoritesBinding getBinding() {
        Object value = this.binding.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-binding>(...)");
        return (ActivityDayWordsFavoritesBinding) value;
    }

    private final DayWordsHistoryAdapter getHistoryAdapter() {
        return (DayWordsHistoryAdapter) this.historyAdapter.getValue();
    }

    private final DayWordsHistoryViewModel getViewModelHistory() {
        return (DayWordsHistoryViewModel) this.viewModelHistory.getValue();
    }

    private static final void m1186init$lambda0(DayWordsFavoritesActivity dayWordsFavoritesActivity, View view) {
        Intrinsics.checkNotNullParameter(dayWordsFavoritesActivity, "this$0");
        dayWordsFavoritesActivity.onBackPressed();
    }

    private static final void m1187init$lambda2(DayWordsFavoritesActivity dayWordsFavoritesActivity, Integer num) {
        Intrinsics.checkNotNullParameter(dayWordsFavoritesActivity, "this$0");
        DayWordsHistoryAdapter historyAdapter = dayWordsFavoritesActivity.getHistoryAdapter();
        Intrinsics.checkNotNullExpressionValue(num, "it");
        historyAdapter.notifyItemChanged(num.intValue());
    }

    private static final void m1188init$lambda4$lambda3(DayWordsFavoritesActivity dayWordsFavoritesActivity, RefreshLayout refreshLayout) {
        Intrinsics.checkNotNullParameter(dayWordsFavoritesActivity, "this$0");
        Intrinsics.checkNotNullParameter(refreshLayout, "it");
        MyLog.i("[Lc]::", "每日一言收藏列表上拉加载更多！");
        dayWordsFavoritesActivity.getViewModel().reqLoadMore();
    }

    @Override
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override
    public View _$_findCachedViewById(int i) {
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public final DayWordsFavoritesViewModel getViewModel() {
        return (DayWordsFavoritesViewModel) this.viewModel.getValue();
    }

    @Override
    public void init(Bundle savedInstanceState) {
        DayWordsFavoritesActivity dayWordsFavoritesActivity = this;
        getBinding().setLifecycleOwner(dayWordsFavoritesActivity);
        getBinding().setViewModel(getViewModel());
        Toolbar toolbar = getBinding().toolbar;
        Intrinsics.checkNotNullExpressionValue(toolbar, "binding.toolbar");
        AppCompatActivityExtKt.setupActionBar(this, toolbar, new Function1<ActionBar, Unit>() {
            @Override
            public Unit invoke(ActionBar actionBar) {
                invoke2(actionBar);
                return Unit.INSTANCE;
            }

            public final void invoke2(ActionBar actionBar) {
                Intrinsics.checkNotNullParameter(actionBar, "$this$setupActionBar");
                actionBar.setHomeButtonEnabled(true);
                actionBar.setDisplayShowTitleEnabled(false);
            }
        });
        getBinding().toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                DayWordsFavoritesActivity.m1186init$lambda0(this.f$0, view);
            }
        });
        RecyclerView recyclerView = getBinding().favoritesRv;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(getHistoryAdapter());
        recyclerView.addItemDecoration(new TransItemDecoration(DensityUtil.dp2px(24.0f)));
        getViewModelHistory().getChangedPosition().observe(dayWordsFavoritesActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                DayWordsFavoritesActivity.m1187init$lambda2(this.f$0, (Integer) obj);
            }
        });
        SmartRefreshLayout smartRefreshLayout = getBinding().smartRefreshLayout;
        smartRefreshLayout.setEnableRefresh(false);
        smartRefreshLayout.setOnLoadMoreListener(new OnLoadMoreListener() {
            @Override
            public final void onLoadMore(RefreshLayout refreshLayout) {
                DayWordsFavoritesActivity.m1188init$lambda4$lambda3(this.f$0, refreshLayout);
            }
        });
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(dayWordsFavoritesActivity), null, null, new AnonymousClass6(null), 3, null);
        getViewModel().initReqDayWordsFavorites();
    }

    @Override
    protected int statusBarColor() {
        return R.color.background_grey;
    }
}
