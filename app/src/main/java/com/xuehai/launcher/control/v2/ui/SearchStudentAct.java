package com.xuehai.launcher.control.v2.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.xuehai.launcher.common.adapter.OnItemClickListener;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.common.data.entity.SearchStudentEntity;
import com.xuehai.launcher.common.data.entity.StudentControlInfoEntity;
import com.xuehai.launcher.common.data.entity.StudentSimpleInfo;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.v2.adapter.AppStudentUseTimeAdapter;
import com.xuehai.launcher.control.v2.adapter.SearcherStudentAdapter;
import com.xuehai.launcher.control.v2.adapter.StudentListAdapter;
import com.xuehai.launcher.control.v2.ui.PersonAppControlDetailAct;
import com.xuehai.launcher.control.v2.ui.StudentControlAppsAct;
import com.xuehai.launcher.control.v2.utils.StudentInfoCacheUtils;
import com.xuehai.launcher.control.v2.viewmodel.SearchStudentModel;
import com.xuehai.launcher.data.util.TextWatchAdapter;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0010H\u0002J\b\u0010\u0014\u001a\u00020\u0010H\u0002J\b\u0010\u0015\u001a\u00020\u0010H\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0014R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/xuehai/launcher/control/v2/ui/SearchStudentAct;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "stuAdapter", "Lcom/xuehai/launcher/control/v2/adapter/StudentListAdapter;", "stuBatchControlAdapter", "Lcom/xuehai/launcher/control/v2/adapter/SearcherStudentAdapter;", "getStuBatchControlAdapter", "()Lcom/xuehai/launcher/control/v2/adapter/SearcherStudentAdapter;", "stuBatchControlAdapter$delegate", "Lkotlin/Lazy;", "stuTimeAdapter", "Lcom/xuehai/launcher/control/v2/adapter/AppStudentUseTimeAdapter;", "viewModel", "Lcom/xuehai/launcher/control/v2/viewmodel/SearchStudentModel;", "init", "", "savedInstanceState", "Landroid/os/Bundle;", "initEvent", "initObserve", "initView", "statusBarColor", "", "Companion", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SearchStudentAct extends AbsActivity {

    public static final Companion INSTANCE = new Companion(null);
    public static final String DATA_TYPE = "data_type";
    private StudentListAdapter stuAdapter;
    private AppStudentUseTimeAdapter stuTimeAdapter;
    private SearchStudentModel viewModel;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    private final Lazy stuBatchControlAdapter = LazyKt.lazy(new Function0<SearcherStudentAdapter>() {
        @Override
        public final SearcherStudentAdapter invoke() {
            return new SearcherStudentAdapter();
        }
    });

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/xuehai/launcher/control/v2/ui/SearchStudentAct$Companion;", "", "()V", "DATA_TYPE", "", "startActivity", "", "context", "Landroid/content/Context;", "type", "", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void startActivity(Context context, int type) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) SearchStudentAct.class);
            intent.putExtra("data_type", type);
            context.startActivity(intent);
        }
    }

    private final SearcherStudentAdapter getStuBatchControlAdapter() {
        return (SearcherStudentAdapter) this.stuBatchControlAdapter.getValue();
    }

    private final void initEvent() {
        ((EditText) _$_findCachedViewById(R.id.etFilter)).addTextChangedListener(new TextWatchAdapter() {
            @Override
            public void afterTextChanged(Editable s) {
                String string;
                SearchStudentModel searchStudentModel = SearchStudentAct.this.viewModel;
                if (searchStudentModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    searchStudentModel = null;
                }
                if (s == null || (string = s.toString()) == null) {
                    string = "";
                }
                searchStudentModel.loadDataByText(string);
            }
        });
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.iv_go_back);
        Intrinsics.checkNotNullExpressionValue(imageView, "iv_go_back");
        ViewExtKt.onClick(imageView, new Function1<View, Unit>() {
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
                SearchStudentAct.this.finish();
            }
        });
        StudentListAdapter studentListAdapter = this.stuAdapter;
        if (studentListAdapter != null) {
            studentListAdapter.setOnItemClickListener(new OnItemClickListener() {
                @Override
                public final void onItemClick(View view, Object obj, int i) {
                    SearchStudentAct.m796initEvent$lambda0(this.f$0, view, (StudentSimpleInfo) obj, i);
                }
            });
        }
        AppStudentUseTimeAdapter appStudentUseTimeAdapter = this.stuTimeAdapter;
        if (appStudentUseTimeAdapter != null) {
            appStudentUseTimeAdapter.setOnItemClickListener(new OnItemClickListener() {
                @Override
                public final void onItemClick(View view, Object obj, int i) {
                    SearchStudentAct.m797initEvent$lambda1(this.f$0, view, (StudentControlInfoEntity) obj, i);
                }
            });
        }
        getStuBatchControlAdapter().setOnItemClickListener(new com.chad.library.adapter.base.listener.OnItemClickListener() {
            @Override
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                SearchStudentAct.m798initEvent$lambda2(this.f$0, baseQuickAdapter, view, i);
            }
        });
    }

    private static final void m796initEvent$lambda0(SearchStudentAct searchStudentAct, View view, StudentSimpleInfo studentSimpleInfo, int i) {
        Intrinsics.checkNotNullParameter(searchStudentAct, "this$0");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(studentSimpleInfo, "value");
        StudentControlAppsAct.Companion companion = StudentControlAppsAct.INSTANCE;
        SearchStudentAct searchStudentAct2 = searchStudentAct;
        Long classId = StudentInfoCacheUtils.INSTANCE.getInstance().getClassId();
        long jLongValue = classId != null ? classId.longValue() : 0L;
        SearchStudentModel searchStudentModel = searchStudentAct.viewModel;
        if (searchStudentModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            searchStudentModel = null;
        }
        companion.open(searchStudentAct2, jLongValue, searchStudentModel.getClassName(), studentSimpleInfo.getId(), studentSimpleInfo.getName());
    }

    private static final void m797initEvent$lambda1(SearchStudentAct searchStudentAct, View view, StudentControlInfoEntity studentControlInfoEntity, int i) {
        Intrinsics.checkNotNullParameter(searchStudentAct, "this$0");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(studentControlInfoEntity, "value");
        PersonAppControlDetailAct.Companion companion = PersonAppControlDetailAct.INSTANCE;
        SearchStudentAct searchStudentAct2 = searchStudentAct;
        Long userId = studentControlInfoEntity.getUserId();
        long jLongValue = userId != null ? userId.longValue() : 0L;
        String userName = studentControlInfoEntity.getUserName();
        if (userName == null) {
            userName = "";
        }
        SearchStudentModel searchStudentModel = searchStudentAct.viewModel;
        SearchStudentModel searchStudentModel2 = null;
        if (searchStudentModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            searchStudentModel = null;
        }
        String packageName = searchStudentModel.getPackageName();
        if (packageName == null) {
            packageName = "";
        }
        Long classId = StudentInfoCacheUtils.INSTANCE.getInstance().getClassId();
        long jLongValue2 = classId != null ? classId.longValue() : 0L;
        SearchStudentModel searchStudentModel3 = searchStudentAct.viewModel;
        if (searchStudentModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            searchStudentModel3 = null;
        }
        String className = searchStudentModel3.getClassName();
        String str = className == null ? "" : className;
        SearchStudentModel searchStudentModel4 = searchStudentAct.viewModel;
        if (searchStudentModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            searchStudentModel2 = searchStudentModel4;
        }
        String appName = searchStudentModel2.getAppName();
        if (appName == null) {
            appName = "";
        }
        companion.startPersonAppControlDetail(searchStudentAct2, jLongValue, userName, packageName, jLongValue2, str, appName);
    }

    private static final void m798initEvent$lambda2(SearchStudentAct searchStudentAct, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Intrinsics.checkNotNullParameter(searchStudentAct, "this$0");
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        Object itemOrNull = baseQuickAdapter.getItemOrNull(i);
        SearchStudentEntity searchStudentEntity = itemOrNull instanceof SearchStudentEntity ? (SearchStudentEntity) itemOrNull : null;
        if (searchStudentEntity == null) {
            return;
        }
        Long classId = searchStudentEntity.getClassId();
        long jLongValue = classId != null ? classId.longValue() : 0L;
        StudentControlAppsAct.INSTANCE.open(searchStudentAct, jLongValue, searchStudentEntity.getClassName(), searchStudentEntity.getStuId(), searchStudentEntity.getStuName());
    }

    private final void initObserve() {
        SearchStudentModel searchStudentModel = this.viewModel;
        SearchStudentModel searchStudentModel2 = null;
        if (searchStudentModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            searchStudentModel = null;
        }
        SearchStudentAct searchStudentAct = this;
        searchStudentModel.getStudentControlData().observe(searchStudentAct, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                SearchStudentAct.m799initObserve$lambda3(this.f$0, (List) obj);
            }
        });
        SearchStudentModel searchStudentModel3 = this.viewModel;
        if (searchStudentModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            searchStudentModel3 = null;
        }
        searchStudentModel3.getStudentTimeData().observe(searchStudentAct, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                SearchStudentAct.m800initObserve$lambda4(this.f$0, (List) obj);
            }
        });
        SearchStudentModel searchStudentModel4 = this.viewModel;
        if (searchStudentModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            searchStudentModel4 = null;
        }
        searchStudentModel4.getStudentBatchControlData().observe(searchStudentAct, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                SearchStudentAct.m801initObserve$lambda5(this.f$0, (List) obj);
            }
        });
        SearchStudentModel searchStudentModel5 = this.viewModel;
        if (searchStudentModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            searchStudentModel2 = searchStudentModel5;
        }
        searchStudentModel2.getEmptyData().observe(searchStudentAct, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                SearchStudentAct.m802initObserve$lambda6(this.f$0, (Boolean) obj);
            }
        });
    }

    private static final void m799initObserve$lambda3(SearchStudentAct searchStudentAct, List list) {
        Intrinsics.checkNotNullParameter(searchStudentAct, "this$0");
        RecyclerView recyclerView = (RecyclerView) searchStudentAct._$_findCachedViewById(R.id.rvStuList);
        if (recyclerView != null) {
            recyclerView.setAdapter(searchStudentAct.stuAdapter);
        }
        StudentListAdapter studentListAdapter = searchStudentAct.stuAdapter;
        if (studentListAdapter != null) {
            studentListAdapter.setDataList(list);
        }
    }

    private static final void m800initObserve$lambda4(SearchStudentAct searchStudentAct, List list) {
        Intrinsics.checkNotNullParameter(searchStudentAct, "this$0");
        RecyclerView recyclerView = (RecyclerView) searchStudentAct._$_findCachedViewById(R.id.rvStuList);
        if (recyclerView != null) {
            recyclerView.setAdapter(searchStudentAct.stuTimeAdapter);
        }
        AppStudentUseTimeAdapter appStudentUseTimeAdapter = searchStudentAct.stuTimeAdapter;
        if (appStudentUseTimeAdapter != null) {
            appStudentUseTimeAdapter.setDataList(list);
        }
    }

    private static final void m801initObserve$lambda5(SearchStudentAct searchStudentAct, List list) {
        Intrinsics.checkNotNullParameter(searchStudentAct, "this$0");
        RecyclerView recyclerView = (RecyclerView) searchStudentAct._$_findCachedViewById(R.id.rvStuList);
        if (recyclerView != null) {
            recyclerView.setAdapter(searchStudentAct.getStuBatchControlAdapter());
        }
        searchStudentAct.getStuBatchControlAdapter().setList(list);
    }

    private static final void m802initObserve$lambda6(SearchStudentAct searchStudentAct, Boolean bool) {
        Intrinsics.checkNotNullParameter(searchStudentAct, "this$0");
        RecyclerView recyclerView = (RecyclerView) searchStudentAct._$_findCachedViewById(R.id.rvStuList);
        if (recyclerView != null) {
            ViewExtKt.showView(recyclerView, Boolean.valueOf(!bool.booleanValue()));
        }
        RelativeLayout relativeLayout = (RelativeLayout) searchStudentAct._$_findCachedViewById(R.id.controlFlFindNothing);
        if (relativeLayout != null) {
            ViewExtKt.showView(relativeLayout, bool);
        }
    }

    private final void initView() {
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.rvStuList);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
        }
        SearchStudentAct searchStudentAct = this;
        this.stuAdapter = new StudentListAdapter(searchStudentAct, null);
        this.stuTimeAdapter = new AppStudentUseTimeAdapter(searchStudentAct, null);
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
        setContentView(R.layout.act_search_student);
        SearchStudentModel searchStudentModel = (SearchStudentModel) ViewModelFactoryKt.obtainViewModel(this, SearchStudentModel.class);
        this.viewModel = searchStudentModel;
        if (searchStudentModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            searchStudentModel = null;
        }
        searchStudentModel.setDataType(getIntent().getIntExtra("data_type", 0));
        initView();
        initEvent();
        initObserve();
    }

    @Override
    protected int statusBarColor() {
        return R.color.color_white;
    }
}
