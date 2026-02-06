package com.xuehai.launcher.control.v2.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.xh.xhcore.common.util.XHKeyBoardUtil;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.common.data.entity.RecordContentBean;
import com.xuehai.launcher.component.ext.NumberExtKt;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.component.pop.MenuPopupWindow;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.v2.adapter.ModifyRecordAdapter;
import com.xuehai.launcher.control.v2.data.ControlRecordListItemBean;
import com.xuehai.launcher.control.v2.data.FilterRecordPopMenuBean;
import com.xuehai.launcher.control.v2.viewmodel.ControlModifyRecordViewModel;
import com.xuehai.launcher.data.util.ext.AppCompatActivityExtKt;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 .2\u00020\u0001:\u0001.B\u0005¢\u0006\u0002\u0010\u0002J@\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\f0\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u0015H\u0002J\b\u0010\u0016\u001a\u00020\fH\u0002J\n\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002J\u0012\u0010\u0019\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010\u001c\u001a\u00020\fH\u0002J\b\u0010\u001d\u001a\u00020\fH\u0002J\b\u0010\u001e\u001a\u00020\fH\u0002J\b\u0010\u001f\u001a\u00020\fH\u0014J\u0012\u0010 \u001a\u00020\f2\b\b\u0002\u0010!\u001a\u00020\"H\u0002J\b\u0010#\u001a\u00020\fH\u0002J\u0010\u0010$\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u0018H\u0002J\u0010\u0010&\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u0018H\u0002J\u0012\u0010'\u001a\u00020\f2\b\b\u0002\u0010(\u001a\u00020\"H\u0002J\u0010\u0010)\u001a\u00020\f2\u0006\u0010*\u001a\u00020\u000eH\u0002J\u0010\u0010+\u001a\u00020\f2\u0006\u0010*\u001a\u00020\u000eH\u0002J\b\u0010,\u001a\u00020-H\u0014R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/xuehai/launcher/control/v2/ui/ControlModifyRecordAct;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "mAdapter", "Lcom/xuehai/launcher/control/v2/adapter/ModifyRecordAdapter;", "getMAdapter", "()Lcom/xuehai/launcher/control/v2/adapter/ModifyRecordAdapter;", "mAdapter$delegate", "Lkotlin/Lazy;", "viewModel", "Lcom/xuehai/launcher/control/v2/viewmodel/ControlModifyRecordViewModel;", "createMenuPop", "", "anchor", "Landroid/view/View;", "operateMenuItem", "", "Lcom/xuehai/launcher/control/v2/data/FilterRecordPopMenuBean;", "onSelectedAction", "Lkotlin/Function1;", "onDismissAction", "Lkotlin/Function0;", "dealIntent", "getSearchOperateNameText", "", "init", "savedInstanceState", "Landroid/os/Bundle;", "initEvent", "initObserve", "initView", "onPause", "onRefreshLoadRecord", "isInitRefresh", "", "setOperateNameFocusable", "setSelectedAppNameText", "text", "setSelectedClassNameText", "showEmptyView", "isEmpty", "showFilterAppNamesPop", "view", "showFilterClassNamesPop", "statusBarColor", "", "Companion", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ControlModifyRecordAct extends AbsActivity {

    public static final Companion INSTANCE = new Companion(null);
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    private final Lazy mAdapter = LazyKt.lazy(new Function0<ModifyRecordAdapter>() {
        {
            super(0);
        }

        @Override
        public final ModifyRecordAdapter invoke() {
            return new ModifyRecordAdapter(this.this$0, null, 2, null);
        }
    });
    private ControlModifyRecordViewModel viewModel;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J?\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/xuehai/launcher/control/v2/ui/ControlModifyRecordAct$Companion;", "", "()V", "startActivity", "", "context", "Landroid/content/Context;", "classId", "", "studentId", "studentName", "", "packageName", "(Landroid/content/Context;JLjava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void startActivity(Context context, long classId, Long studentId, String studentName, String packageName) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) ControlModifyRecordAct.class);
            intent.putExtra("classId", classId);
            intent.putExtra("studentId", studentId != null ? studentId.longValue() : 0L);
            intent.putExtra("studentName", studentName);
            intent.putExtra("packageName", packageName);
            context.startActivity(intent);
        }
    }

    private final void createMenuPop(View anchor, List<FilterRecordPopMenuBean> operateMenuItem, final Function1<? super FilterRecordPopMenuBean, Unit> onSelectedAction, final Function0<Unit> onDismissAction) {
        List<FilterRecordPopMenuBean> list = operateMenuItem;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (final FilterRecordPopMenuBean filterRecordPopMenuBean : list) {
            arrayList.add(new MenuPopupWindow.MenuItemSimple(filterRecordPopMenuBean.getDesc(), filterRecordPopMenuBean.isSelected(), new Function0<Unit>() {
                {
                    super(0);
                }

                @Override
                public Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                public final void invoke2() {
                    onSelectedAction.invoke(filterRecordPopMenuBean);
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
                onDismissAction.invoke();
            }
        });
        menuPopupWindow.setWidth(NumberExtKt.dp2px(Float.valueOf(166.0f)));
        if (mutableList.size() > 8) {
            menuPopupWindow.setHeight(NumberExtKt.dp2px((Number) 512));
        }
        menuPopupWindow.createPopup();
        menuPopupWindow.showAtAnchorView(anchor, 2, 3, 0, NumberExtKt.dp2px((Number) 24));
    }

    private final void dealIntent() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        ControlModifyRecordViewModel controlModifyRecordViewModel = this.viewModel;
        ControlModifyRecordViewModel controlModifyRecordViewModel2 = null;
        if (controlModifyRecordViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            controlModifyRecordViewModel = null;
        }
        controlModifyRecordViewModel.setClassId(Long.valueOf(extras.getLong("classId", 0L)));
        ControlModifyRecordViewModel controlModifyRecordViewModel3 = this.viewModel;
        if (controlModifyRecordViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            controlModifyRecordViewModel3 = null;
        }
        controlModifyRecordViewModel3.setStudentId(Long.valueOf(extras.getLong("studentId", 0L)));
        ControlModifyRecordViewModel controlModifyRecordViewModel4 = this.viewModel;
        if (controlModifyRecordViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            controlModifyRecordViewModel4 = null;
        }
        controlModifyRecordViewModel4.setStudentName(extras.getString("studentName"));
        ControlModifyRecordViewModel controlModifyRecordViewModel5 = this.viewModel;
        if (controlModifyRecordViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            controlModifyRecordViewModel2 = controlModifyRecordViewModel5;
        }
        controlModifyRecordViewModel2.setMPackageName(extras.getString("packageName"));
    }

    private final ModifyRecordAdapter getMAdapter() {
        return (ModifyRecordAdapter) this.mAdapter.getValue();
    }

    private final String getSearchOperateNameText() {
        String string;
        Editable text = ((EditText) _$_findCachedViewById(R.id.etOperateName)).getText();
        if (text == null || (string = text.toString()) == null) {
            return null;
        }
        return StringsKt.trim((CharSequence) string).toString();
    }

    private final void initEvent() {
        ((SwipeRefreshLayout) _$_findCachedViewById(R.id.refresh_layout)).setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public final void onRefresh() {
                ControlModifyRecordAct.m762initEvent$lambda9(this.f$0);
            }
        });
        ((SwipeRecyclerView) _$_findCachedViewById(R.id.rv_record)).useDefaultLoadMore();
        ((SwipeRecyclerView) _$_findCachedViewById(R.id.rv_record)).setAutoLoadMore(true);
        ((SwipeRecyclerView) _$_findCachedViewById(R.id.rv_record)).setLoadMoreListener(new SwipeRecyclerView.LoadMoreListener() {
            @Override
            public final void onLoadMore() {
                ControlModifyRecordAct.m759initEvent$lambda10(this.f$0);
            }
        });
        RelativeLayout relativeLayout = (RelativeLayout) _$_findCachedViewById(R.id.rlAppNames);
        Intrinsics.checkNotNullExpressionValue(relativeLayout, "rlAppNames");
        ViewExtKt.onClick(relativeLayout, new Function1<View, Unit>() {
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
                ControlModifyRecordAct.this.showFilterAppNamesPop(view);
            }
        });
        RelativeLayout relativeLayout2 = (RelativeLayout) _$_findCachedViewById(R.id.rlClassNames);
        Intrinsics.checkNotNullExpressionValue(relativeLayout2, "rlClassNames");
        ViewExtKt.onClick(relativeLayout2, new Function1<View, Unit>() {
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
                ControlModifyRecordAct.this.showFilterClassNamesPop(view);
            }
        });
        ((EditText) _$_findCachedViewById(R.id.etOperateName)).setOnTouchListener(new View.OnTouchListener() {
            @Override
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return ControlModifyRecordAct.m760initEvent$lambda11(this.f$0, view, motionEvent);
            }
        });
        ((EditText) _$_findCachedViewById(R.id.etOperateName)).setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return ControlModifyRecordAct.m761initEvent$lambda12(this.f$0, textView, i, keyEvent);
            }
        });
    }

    private static final void m759initEvent$lambda10(ControlModifyRecordAct controlModifyRecordAct) {
        Intrinsics.checkNotNullParameter(controlModifyRecordAct, "this$0");
        ControlModifyRecordViewModel controlModifyRecordViewModel = controlModifyRecordAct.viewModel;
        if (controlModifyRecordViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            controlModifyRecordViewModel = null;
        }
        ControlModifyRecordViewModel.loadControlRecord$default(controlModifyRecordViewModel, false, false, controlModifyRecordAct.getSearchOperateNameText(), 2, null);
    }

    private static final boolean m760initEvent$lambda11(ControlModifyRecordAct controlModifyRecordAct, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(controlModifyRecordAct, "this$0");
        controlModifyRecordAct.setOperateNameFocusable();
        return false;
    }

    private static final boolean m761initEvent$lambda12(ControlModifyRecordAct controlModifyRecordAct, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(controlModifyRecordAct, "this$0");
        if (i == 3 || i == 4 || i == 5 || i == 6) {
            onRefreshLoadRecord$default(controlModifyRecordAct, false, 1, null);
        }
        return false;
    }

    private static final void m762initEvent$lambda9(ControlModifyRecordAct controlModifyRecordAct) {
        Intrinsics.checkNotNullParameter(controlModifyRecordAct, "this$0");
        onRefreshLoadRecord$default(controlModifyRecordAct, false, 1, null);
    }

    private final void initObserve() {
        ControlModifyRecordViewModel controlModifyRecordViewModel = this.viewModel;
        ControlModifyRecordViewModel controlModifyRecordViewModel2 = null;
        if (controlModifyRecordViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            controlModifyRecordViewModel = null;
        }
        ControlModifyRecordAct controlModifyRecordAct = this;
        controlModifyRecordViewModel.getUpdateSelectedAppData().observe(controlModifyRecordAct, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                ControlModifyRecordAct.m763initObserve$lambda2(this.f$0, (FilterRecordPopMenuBean) obj);
            }
        });
        ControlModifyRecordViewModel controlModifyRecordViewModel3 = this.viewModel;
        if (controlModifyRecordViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            controlModifyRecordViewModel3 = null;
        }
        controlModifyRecordViewModel3.getUpdateSelectedClassData().observe(controlModifyRecordAct, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                ControlModifyRecordAct.m764initObserve$lambda4(this.f$0, (FilterRecordPopMenuBean) obj);
            }
        });
        ControlModifyRecordViewModel controlModifyRecordViewModel4 = this.viewModel;
        if (controlModifyRecordViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            controlModifyRecordViewModel4 = null;
        }
        controlModifyRecordViewModel4.getRecordDataLiveList().observe(controlModifyRecordAct, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                ControlModifyRecordAct.m765initObserve$lambda5(this.f$0, (ControlRecordListItemBean) obj);
            }
        });
        ControlModifyRecordViewModel controlModifyRecordViewModel5 = this.viewModel;
        if (controlModifyRecordViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            controlModifyRecordViewModel2 = controlModifyRecordViewModel5;
        }
        controlModifyRecordViewModel2.getRefreshState().observe(controlModifyRecordAct, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                ControlModifyRecordAct.m766initObserve$lambda6(this.f$0, (Boolean) obj);
            }
        });
    }

    private static final void m763initObserve$lambda2(ControlModifyRecordAct controlModifyRecordAct, FilterRecordPopMenuBean filterRecordPopMenuBean) {
        Intrinsics.checkNotNullParameter(controlModifyRecordAct, "this$0");
        if (filterRecordPopMenuBean != null) {
            controlModifyRecordAct.setSelectedAppNameText(filterRecordPopMenuBean.getDesc());
        }
    }

    private static final void m764initObserve$lambda4(ControlModifyRecordAct controlModifyRecordAct, FilterRecordPopMenuBean filterRecordPopMenuBean) {
        Intrinsics.checkNotNullParameter(controlModifyRecordAct, "this$0");
        if (filterRecordPopMenuBean != null) {
            controlModifyRecordAct.setSelectedClassNameText(filterRecordPopMenuBean.getDesc());
        }
    }

    private static final void m765initObserve$lambda5(ControlModifyRecordAct controlModifyRecordAct, ControlRecordListItemBean controlRecordListItemBean) {
        Intrinsics.checkNotNullParameter(controlModifyRecordAct, "this$0");
        List<RecordContentBean> content = controlRecordListItemBean != null ? controlRecordListItemBean.getContent() : null;
        boolean z = true;
        boolean zIsRefresh = controlRecordListItemBean != null ? controlRecordListItemBean.isRefresh() : true;
        boolean zIsLastPage = controlRecordListItemBean != null ? controlRecordListItemBean.isLastPage() : false;
        if (zIsRefresh) {
            controlModifyRecordAct.getMAdapter().setDataList(content);
            controlModifyRecordAct.showEmptyView(controlModifyRecordAct.getMAdapter().getDataList().isEmpty());
        } else {
            controlModifyRecordAct.getMAdapter().loadMoreList(content);
        }
        boolean zIsEmpty = controlModifyRecordAct.getMAdapter().getDataList().isEmpty();
        if (!zIsEmpty) {
            if (zIsRefresh) {
                if (zIsLastPage) {
                    z = false;
                }
            } else if (zIsLastPage) {
                List<RecordContentBean> list = content;
                if (list == null || list.isEmpty()) {
                }
            }
        }
        ((SwipeRecyclerView) controlModifyRecordAct._$_findCachedViewById(R.id.rv_record)).loadMoreFinish(zIsEmpty, z);
    }

    private static final void m766initObserve$lambda6(ControlModifyRecordAct controlModifyRecordAct, Boolean bool) {
        Intrinsics.checkNotNullParameter(controlModifyRecordAct, "this$0");
        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) controlModifyRecordAct._$_findCachedViewById(R.id.refresh_layout);
        Intrinsics.checkNotNullExpressionValue(bool, "it");
        swipeRefreshLayout.setRefreshing(bool.booleanValue());
    }

    private final void initView() {
        Toolbar toolbar = (Toolbar) _$_findCachedViewById(R.id.toolbar);
        Intrinsics.checkNotNullExpressionValue(toolbar, "toolbar");
        AppCompatActivityExtKt.setupActionBar(this, toolbar, new Function1<ActionBar, Unit>() {
            @Override
            public Unit invoke(ActionBar actionBar) {
                invoke2(actionBar);
                return Unit.INSTANCE;
            }

            public final void invoke2(ActionBar actionBar) {
                Intrinsics.checkNotNullParameter(actionBar, "$this$setupActionBar");
                actionBar.setDisplayShowTitleEnabled(false);
                actionBar.setDisplayHomeAsUpEnabled(true);
                actionBar.setHomeButtonEnabled(true);
            }
        });
        Toolbar toolbar2 = (Toolbar) _$_findCachedViewById(R.id.toolbar);
        toolbar2.setNavigationIcon(R.drawable.nav_back_grey_selector);
        toolbar2.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                ControlModifyRecordAct.m767initView$lambda8$lambda7(this.f$0, view);
            }
        });
        ((SwipeRecyclerView) _$_findCachedViewById(R.id.rv_record)).setLayoutManager(new LinearLayoutManager(this));
        ((SwipeRecyclerView) _$_findCachedViewById(R.id.rv_record)).setAdapter(getMAdapter());
        ControlModifyRecordViewModel controlModifyRecordViewModel = this.viewModel;
        ControlModifyRecordViewModel controlModifyRecordViewModel2 = null;
        if (controlModifyRecordViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            controlModifyRecordViewModel = null;
        }
        setSelectedAppNameText(((FilterRecordPopMenuBean) CollectionsKt.first((List) controlModifyRecordViewModel.getAppNamesList())).getDesc());
        ControlModifyRecordViewModel controlModifyRecordViewModel3 = this.viewModel;
        if (controlModifyRecordViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            controlModifyRecordViewModel3 = null;
        }
        setSelectedClassNameText(((FilterRecordPopMenuBean) CollectionsKt.first((List) controlModifyRecordViewModel3.getClassNamesList())).getDesc());
        ControlModifyRecordViewModel controlModifyRecordViewModel4 = this.viewModel;
        if (controlModifyRecordViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            controlModifyRecordViewModel2 = controlModifyRecordViewModel4;
        }
        String studentName = controlModifyRecordViewModel2.getStudentName();
        if (studentName == null || studentName.length() == 0) {
            return;
        }
        ((EditText) _$_findCachedViewById(R.id.etOperateName)).setText(studentName);
    }

    private static final void m767initView$lambda8$lambda7(ControlModifyRecordAct controlModifyRecordAct, View view) {
        Intrinsics.checkNotNullParameter(controlModifyRecordAct, "this$0");
        controlModifyRecordAct.onBackPressed();
    }

    private final void onRefreshLoadRecord(boolean isInitRefresh) {
        XHKeyBoardUtil.closeKeybord((EditText) _$_findCachedViewById(R.id.etOperateName), this);
        ((SwipeRefreshLayout) _$_findCachedViewById(R.id.refresh_layout)).setRefreshing(true);
        ControlModifyRecordViewModel controlModifyRecordViewModel = this.viewModel;
        if (controlModifyRecordViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            controlModifyRecordViewModel = null;
        }
        controlModifyRecordViewModel.loadControlRecord(true, isInitRefresh, getSearchOperateNameText());
    }

    static void onRefreshLoadRecord$default(ControlModifyRecordAct controlModifyRecordAct, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        controlModifyRecordAct.onRefreshLoadRecord(z);
    }

    private final void setOperateNameFocusable() {
        EditText editText = (EditText) _$_findCachedViewById(R.id.etOperateName);
        String searchOperateNameText = getSearchOperateNameText();
        editText.setSelection(searchOperateNameText != null ? searchOperateNameText.length() : 0);
        ((EditText) _$_findCachedViewById(R.id.etOperateName)).setFocusable(true);
        ((EditText) _$_findCachedViewById(R.id.etOperateName)).setFocusableInTouchMode(true);
        ((EditText) _$_findCachedViewById(R.id.etOperateName)).requestFocus();
        ((EditText) _$_findCachedViewById(R.id.etOperateName)).requestFocusFromTouch();
        XHKeyBoardUtil.openKeybord((EditText) _$_findCachedViewById(R.id.etOperateName), this);
    }

    private final void setSelectedAppNameText(String text) {
        ((TextView) _$_findCachedViewById(R.id.tvAppName)).setText(text);
    }

    private final void setSelectedClassNameText(String text) {
        ((TextView) _$_findCachedViewById(R.id.tvClassName)).setText(text);
    }

    private final void showEmptyView(boolean isEmpty) {
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.llEmpty);
        if (linearLayout != null) {
            ViewExtKt.showView(linearLayout, Boolean.valueOf(isEmpty));
        }
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) _$_findCachedViewById(R.id.rv_record);
        if (swipeRecyclerView != null) {
            ViewExtKt.showView(swipeRecyclerView, Boolean.valueOf(!isEmpty));
        }
    }

    static void showEmptyView$default(ControlModifyRecordAct controlModifyRecordAct, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        controlModifyRecordAct.showEmptyView(z);
    }

    private final void showFilterAppNamesPop(View view) {
        ((ImageView) _$_findCachedViewById(R.id.ivAppDown)).setSelected(!((ImageView) _$_findCachedViewById(R.id.ivAppDown)).isSelected());
        ControlModifyRecordViewModel controlModifyRecordViewModel = this.viewModel;
        if (controlModifyRecordViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            controlModifyRecordViewModel = null;
        }
        createMenuPop(view, controlModifyRecordViewModel.getAppNamesList(), new Function1<FilterRecordPopMenuBean, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(FilterRecordPopMenuBean filterRecordPopMenuBean) {
                invoke2(filterRecordPopMenuBean);
                return Unit.INSTANCE;
            }

            public final void invoke2(FilterRecordPopMenuBean filterRecordPopMenuBean) {
                Intrinsics.checkNotNullParameter(filterRecordPopMenuBean, "it");
                ((ImageView) ControlModifyRecordAct.this._$_findCachedViewById(R.id.ivAppDown)).setSelected(false);
                ControlModifyRecordAct.this.setSelectedAppNameText(filterRecordPopMenuBean.getDesc());
                ControlModifyRecordViewModel controlModifyRecordViewModel2 = ControlModifyRecordAct.this.viewModel;
                if (controlModifyRecordViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    controlModifyRecordViewModel2 = null;
                }
                final ControlModifyRecordAct controlModifyRecordAct = ControlModifyRecordAct.this;
                controlModifyRecordViewModel2.updateSelectedAppNames(filterRecordPopMenuBean, new Function0<Unit>() {
                    {
                        super(0);
                    }

                    @Override
                    public Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    public final void invoke2() {
                        ControlModifyRecordAct.onRefreshLoadRecord$default(controlModifyRecordAct, false, 1, null);
                    }
                });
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
                ((ImageView) ControlModifyRecordAct.this._$_findCachedViewById(R.id.ivAppDown)).setSelected(false);
            }
        });
    }

    private final void showFilterClassNamesPop(View view) {
        ((ImageView) _$_findCachedViewById(R.id.ivClassDown)).setSelected(!((ImageView) _$_findCachedViewById(R.id.ivClassDown)).isSelected());
        ControlModifyRecordViewModel controlModifyRecordViewModel = this.viewModel;
        if (controlModifyRecordViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            controlModifyRecordViewModel = null;
        }
        createMenuPop(view, controlModifyRecordViewModel.getClassNamesList(), new Function1<FilterRecordPopMenuBean, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(FilterRecordPopMenuBean filterRecordPopMenuBean) {
                invoke2(filterRecordPopMenuBean);
                return Unit.INSTANCE;
            }

            public final void invoke2(FilterRecordPopMenuBean filterRecordPopMenuBean) {
                Intrinsics.checkNotNullParameter(filterRecordPopMenuBean, "it");
                ((ImageView) ControlModifyRecordAct.this._$_findCachedViewById(R.id.ivClassDown)).setSelected(false);
                ControlModifyRecordAct.this.setSelectedClassNameText(filterRecordPopMenuBean.getDesc());
                ControlModifyRecordViewModel controlModifyRecordViewModel2 = ControlModifyRecordAct.this.viewModel;
                if (controlModifyRecordViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    controlModifyRecordViewModel2 = null;
                }
                final ControlModifyRecordAct controlModifyRecordAct = ControlModifyRecordAct.this;
                controlModifyRecordViewModel2.updateSelectedClassNames(filterRecordPopMenuBean, new Function0<Unit>() {
                    {
                        super(0);
                    }

                    @Override
                    public Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    public final void invoke2() {
                        ControlModifyRecordAct.onRefreshLoadRecord$default(controlModifyRecordAct, false, 1, null);
                    }
                });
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
                ((ImageView) ControlModifyRecordAct.this._$_findCachedViewById(R.id.ivClassDown)).setSelected(false);
            }
        });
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

    @Override
    public void init(Bundle savedInstanceState) {
        setContentView(R.layout.act_control_modify_record);
        this.viewModel = (ControlModifyRecordViewModel) ViewModelFactoryKt.obtainViewModel(this, ControlModifyRecordViewModel.class);
        dealIntent();
        initView();
        initEvent();
        initObserve();
        ControlModifyRecordViewModel controlModifyRecordViewModel = this.viewModel;
        if (controlModifyRecordViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            controlModifyRecordViewModel = null;
        }
        controlModifyRecordViewModel.showProgress("请求数据中");
        controlModifyRecordViewModel.loadControlFilterData();
        onRefreshLoadRecord(true);
    }

    @Override
    protected void onPause() {
        super.onPause();
        XHKeyBoardUtil.closeKeybord((EditText) _$_findCachedViewById(R.id.etOperateName), this);
    }

    @Override
    protected int statusBarColor() {
        return R.color.white;
    }
}
