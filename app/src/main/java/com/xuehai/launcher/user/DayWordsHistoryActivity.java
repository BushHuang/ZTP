package com.xuehai.launcher.user;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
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
import com.xuehai.launcher.component.ext.NumberExtKt;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.component.pop.MenuPopupWindow;
import com.xuehai.launcher.data.util.ext.AppCompatActivityExtKt;
import com.xuehai.launcher.data.util.ext.MyViewModelLazy;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.router.Postcard;
import com.xuehai.launcher.router.ZRouter;
import com.xuehai.launcher.user.adapter.DayWordsHistoryAdapter;
import com.xuehai.launcher.user.data.entity.Year;
import com.xuehai.launcher.user.databinding.ActivityDayWordsHistoryBinding;
import com.xuehai.launcher.user.vm.DayWordsHistoryViewModel;
import java.util.ArrayList;
import java.util.Collection;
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

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0016H\u0014J\b\u0010\u001a\u001a\u00020\u0016H\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0014J\u001e\u0010\u001d\u001a\u00020\u00162\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020\u000fH\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0010\u001a\u00020\u00118FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\b\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/xuehai/launcher/user/DayWordsHistoryActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "binding", "Lcom/xuehai/launcher/user/databinding/ActivityDayWordsHistoryBinding;", "getBinding", "()Lcom/xuehai/launcher/user/databinding/ActivityDayWordsHistoryBinding;", "binding$delegate", "Lkotlin/Lazy;", "historyAdapter", "Lcom/xuehai/launcher/user/adapter/DayWordsHistoryAdapter;", "getHistoryAdapter", "()Lcom/xuehai/launcher/user/adapter/DayWordsHistoryAdapter;", "historyAdapter$delegate", "isNeedRefresh", "", "viewModel", "Lcom/xuehai/launcher/user/vm/DayWordsHistoryViewModel;", "getViewModel", "()Lcom/xuehai/launcher/user/vm/DayWordsHistoryViewModel;", "viewModel$delegate", "init", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "showSelectYearPopupWindow", "statusBarColor", "", "updateYearsTitleTv", "year", "Lcom/xuehai/launcher/user/data/entity/Year;", "isFold", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DayWordsHistoryActivity extends AbsActivity {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    private final Lazy binding;

    private final Lazy historyAdapter;
    private boolean isNeedRefresh;

    private final Lazy viewModel;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.DayWordsHistoryActivity$init$7", f = "DayWordsHistoryActivity.kt", i = {}, l = {113}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/xuehai/launcher/common/data/entity/DayWordsHistory;"}, k = 3, mv = {1, 6, 0}, xi = 48)
        @DebugMetadata(c = "com.xuehai.launcher.user.DayWordsHistoryActivity$init$7$1", f = "DayWordsHistoryActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<DayWordsHistory, Continuation<? super Unit>, Object> {
            Object L$0;
            int label;
            final DayWordsHistoryActivity this$0;

            AnonymousClass1(DayWordsHistoryActivity dayWordsHistoryActivity, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = dayWordsHistoryActivity;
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
                        } else {
                            this.this$0.getBinding().smartRefreshLayout.setNoMoreData(false);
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

        AnonymousClass7(Continuation<? super AnonymousClass7> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DayWordsHistoryActivity.this.new AnonymousClass7(continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass7) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (FlowKt.collectLatest(DayWordsHistoryActivity.this.getViewModel().getDayWordsHistoryFlow(), new AnonymousClass1(DayWordsHistoryActivity.this, null), this) == coroutine_suspended) {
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

    public DayWordsHistoryActivity() {
        final DayWordsHistoryActivity dayWordsHistoryActivity = this;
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
                return dayWordsHistoryActivity;
            }
        }, Reflection.getOrCreateKotlinClass(DayWordsHistoryViewModel.class), new Function0<ViewModelStore>() {
            {
                super(0);
            }

            @Override
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = dayWordsHistoryActivity.getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "viewModelStore");
                return viewModelStore;
            }
        }, function0 == null ? new Function0<ViewModelProvider.Factory>() {
            {
                super(0);
            }

            @Override
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = dayWordsHistoryActivity.getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        } : function0);
        this.binding = LazyKt.lazy(new Function0<ActivityDayWordsHistoryBinding>() {
            {
                super(0);
            }

            @Override
            public final ActivityDayWordsHistoryBinding invoke() {
                return (ActivityDayWordsHistoryBinding) DataBindingUtil.setContentView(this.this$0, R.layout.activity_day_words_history);
            }
        });
        this.historyAdapter = LazyKt.lazy(new Function0<DayWordsHistoryAdapter>() {
            {
                super(0);
            }

            @Override
            public final DayWordsHistoryAdapter invoke() {
                DayWordsHistoryActivity dayWordsHistoryActivity2 = this.this$0;
                List listEmptyList = CollectionsKt.emptyList();
                final DayWordsHistoryActivity dayWordsHistoryActivity3 = this.this$0;
                return new DayWordsHistoryAdapter(dayWordsHistoryActivity2, listEmptyList, false, new Function2<DayWords, Integer, Unit>() {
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
                            dayWordsHistoryActivity3.getViewModel().reqDayWordsDeleteCollection(dayWords, i);
                        } else {
                            dayWordsHistoryActivity3.getViewModel().reqDayWordsCollection(dayWords, i);
                        }
                    }
                }, 4, null);
            }
        });
    }

    private final ActivityDayWordsHistoryBinding getBinding() {
        Object value = this.binding.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-binding>(...)");
        return (ActivityDayWordsHistoryBinding) value;
    }

    private final DayWordsHistoryAdapter getHistoryAdapter() {
        return (DayWordsHistoryAdapter) this.historyAdapter.getValue();
    }

    private static final void m1190init$lambda0(DayWordsHistoryActivity dayWordsHistoryActivity, View view) {
        Intrinsics.checkNotNullParameter(dayWordsHistoryActivity, "this$0");
        dayWordsHistoryActivity.onBackPressed();
    }

    private static final void m1191init$lambda3$lambda2(DayWordsHistoryActivity dayWordsHistoryActivity, RefreshLayout refreshLayout) {
        Intrinsics.checkNotNullParameter(dayWordsHistoryActivity, "this$0");
        Intrinsics.checkNotNullParameter(refreshLayout, "it");
        MyLog.i("[Lc]::", "每日一言历史列表上拉加载更多！");
        dayWordsHistoryActivity.getViewModel().reqLoadMore();
    }

    private static final void m1192init$lambda5(DayWordsHistoryActivity dayWordsHistoryActivity, Integer num) {
        Intrinsics.checkNotNullParameter(dayWordsHistoryActivity, "this$0");
        DayWordsHistoryAdapter historyAdapter = dayWordsHistoryActivity.getHistoryAdapter();
        Intrinsics.checkNotNullExpressionValue(num, "it");
        historyAdapter.notifyItemChanged(num.intValue());
    }

    private final void showSelectYearPopupWindow() {
        List<Year> historyYears = getViewModel().getHistoryYears();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(historyYears, 10));
        for (final Year year : historyYears) {
            arrayList.add(new MenuPopupWindow.MenuItemSimple(year.getDesc(), year.isSelected(), new Function0<Unit>() {
                {
                    super(0);
                }

                @Override
                public Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                public final void invoke2() {
                    DayWordsHistoryActivity.updateYearsTitleTv$default(this.this$0, year, false, 2, null);
                    this.this$0.getViewModel().updateSelectedYear(year);
                }
            }));
        }
        List mutableList = CollectionsKt.toMutableList((Collection) arrayList);
        MenuPopupWindow menuPopupWindow = new MenuPopupWindow(this, mutableList, new Function0<Unit>() {
            {
                super(0);
            }

            @Override
            public Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            public final void invoke2() {
                DayWordsHistoryActivity.updateYearsTitleTv$default(DayWordsHistoryActivity.this, null, false, 3, null);
            }
        });
        menuPopupWindow.setWidth(NumberExtKt.dp2px(Float.valueOf(166.0f)));
        if (mutableList.size() > 8) {
            menuPopupWindow.setHeight(NumberExtKt.dp2px((Number) 512));
        }
        menuPopupWindow.createPopup();
        TextView textView = getBinding().tvYear;
        Intrinsics.checkNotNullExpressionValue(textView, "binding.tvYear");
        menuPopupWindow.showAtAnchorView(textView, 2, 3, 0, NumberExtKt.dp2px((Number) 24));
    }

    private final void updateYearsTitleTv(Year year, boolean isFold) {
        TextView textView = getBinding().tvYear;
        if (year != null) {
            textView.setText(year.getDesc());
        }
        textView.setTag(Boolean.valueOf(isFold));
        textView.setCompoundDrawablesWithIntrinsicBounds(0, 0, isFold ? R.drawable.ic_arrow_down : R.drawable.ic_arrow_up, 0);
    }

    static void updateYearsTitleTv$default(DayWordsHistoryActivity dayWordsHistoryActivity, Year year, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            year = null;
        }
        if ((i & 2) != 0) {
            z = true;
        }
        dayWordsHistoryActivity.updateYearsTitleTv(year, z);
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

    public final DayWordsHistoryViewModel getViewModel() {
        return (DayWordsHistoryViewModel) this.viewModel.getValue();
    }

    @Override
    public void init(Bundle savedInstanceState) {
        DayWordsHistoryActivity dayWordsHistoryActivity = this;
        getBinding().setLifecycleOwner(dayWordsHistoryActivity);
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
                DayWordsHistoryActivity.m1190init$lambda0(this.f$0, view);
            }
        });
        getViewModel().initData();
        TextView textView = getBinding().tvFavorites;
        Intrinsics.checkNotNullExpressionValue(textView, "binding.tvFavorites");
        ViewExtKt.onClick(textView, new Function1<View, Unit>() {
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
                DayWordsHistoryActivity.this.isNeedRefresh = true;
                Postcard.navigate$default(ZRouter.build("/user/center/dayWordsFavorites"), DayWordsHistoryActivity.this, 0, null, 6, null);
            }
        });
        updateYearsTitleTv$default(this, getViewModel().getCurSelectedYear(), false, 2, null);
        RecyclerView recyclerView = getBinding().historyRv;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(getHistoryAdapter());
        recyclerView.addItemDecoration(new TransItemDecoration(DensityUtil.dp2px(24.0f)));
        SmartRefreshLayout smartRefreshLayout = getBinding().smartRefreshLayout;
        smartRefreshLayout.setEnableRefresh(false);
        smartRefreshLayout.setOnLoadMoreListener(new OnLoadMoreListener() {
            @Override
            public final void onLoadMore(RefreshLayout refreshLayout) {
                DayWordsHistoryActivity.m1191init$lambda3$lambda2(this.f$0, refreshLayout);
            }
        });
        final TextView textView2 = getBinding().tvYear;
        textView2.setTag(true);
        Intrinsics.checkNotNullExpressionValue(textView2, "");
        ViewExtKt.onClick(textView2, new Function1<View, Unit>() {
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
                Object tag = textView2.getTag();
                if (tag == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
                boolean z = !((Boolean) tag).booleanValue();
                DayWordsHistoryActivity.updateYearsTitleTv$default(this, null, z, 1, null);
                if (z) {
                    return;
                }
                this.showSelectYearPopupWindow();
            }
        });
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(dayWordsHistoryActivity), null, null, new AnonymousClass7(null), 3, null);
        getViewModel().getChangedPosition().observe(dayWordsHistoryActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                DayWordsHistoryActivity.m1192init$lambda5(this.f$0, (Integer) obj);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (this.isNeedRefresh) {
            getBinding().smartRefreshLayout.setNoMoreData(false);
            getViewModel().refreshHistoryData();
            this.isNeedRefresh = false;
        }
    }

    @Override
    protected int statusBarColor() {
        return R.color.background_grey;
    }
}
