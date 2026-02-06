package com.xuehai.launcher.control.conflict;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.adapter.OnItemClickListener;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.common.data.entity.StudentSimpleInfo;
import com.xuehai.launcher.common.widget.UnusualStatusFragment;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.adapter.ChoiceStudentAdapter;
import com.xuehai.launcher.control.conflict.StudentControlDetailActivity;
import com.xuehai.launcher.data.util.TextWatchAdapter;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0018\u0010\u000b\u001a\u00020\b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0014R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/xuehai/launcher/control/conflict/ChoiceStudentActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "adapter", "Lcom/xuehai/launcher/control/adapter/ChoiceStudentAdapter;", "viewModel", "Lcom/xuehai/launcher/control/conflict/ConflictViewModel;", "init", "", "savedInstanceState", "Landroid/os/Bundle;", "refreshStuList", "list", "", "Lcom/xuehai/launcher/common/data/entity/StudentSimpleInfo;", "statusBarColor", "", "Companion", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ChoiceStudentActivity extends AbsActivity {

    public static final Companion INSTANCE = new Companion(null);
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private ChoiceStudentAdapter adapter;
    private ConflictViewModel viewModel;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\t"}, d2 = {"Lcom/xuehai/launcher/control/conflict/ChoiceStudentActivity$Companion;", "", "()V", "skipToThis", "", "context", "Landroid/content/Context;", "classId", "", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void skipToThis(Context context, long classId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) ChoiceStudentActivity.class);
            intent.putExtra("classId", classId);
            context.startActivity(intent);
        }
    }

    private static final void m650init$lambda3$lambda0(ChoiceStudentActivity choiceStudentActivity, ConflictViewModel conflictViewModel, List list) {
        Intrinsics.checkNotNullParameter(choiceStudentActivity, "this$0");
        Intrinsics.checkNotNullParameter(conflictViewModel, "$this_apply");
        choiceStudentActivity.refreshStuList((List) LiveDataExtKt.get(conflictViewModel.getShowStuInfoList()));
    }

    private static final void m651init$lambda3$lambda2(ChoiceStudentActivity choiceStudentActivity, UnusualStatusFragment.UnusualStatus unusualStatus) {
        Intrinsics.checkNotNullParameter(choiceStudentActivity, "this$0");
        if (unusualStatus == null) {
            ((FrameLayout) choiceStudentActivity._$_findCachedViewById(R.id.controlFlFindNothing)).setVisibility(8);
            return;
        }
        ((FrameLayout) choiceStudentActivity._$_findCachedViewById(R.id.controlFlFindNothing)).setVisibility(0);
        Fragment fragmentFindFragmentById = choiceStudentActivity.getSupportFragmentManager().findFragmentById(R.id.controlFragmentUnusual);
        if (fragmentFindFragmentById != null) {
            ((UnusualStatusFragment) fragmentFindFragmentById).setUi(unusualStatus);
        }
    }

    private static final void m652init$lambda4(ChoiceStudentActivity choiceStudentActivity, View view) {
        Intrinsics.checkNotNullParameter(choiceStudentActivity, "this$0");
        choiceStudentActivity.onBackPressed();
    }

    private final void refreshStuList(List<StudentSimpleInfo> list) {
        ChoiceStudentAdapter choiceStudentAdapter = this.adapter;
        if (choiceStudentAdapter != null) {
            choiceStudentAdapter.setDataList(list);
            return;
        }
        ChoiceStudentAdapter choiceStudentAdapter2 = new ChoiceStudentAdapter(this, list);
        ((RecyclerView) _$_findCachedViewById(R.id.rvStuList)).setAdapter(choiceStudentAdapter2);
        this.adapter = choiceStudentAdapter2;
        choiceStudentAdapter2.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public final void onItemClick(View view, Object obj, int i) {
                ChoiceStudentActivity.m653refreshStuList$lambda6$lambda5(this.f$0, view, (StudentSimpleInfo) obj, i);
            }
        });
    }

    private static final void m653refreshStuList$lambda6$lambda5(ChoiceStudentActivity choiceStudentActivity, View view, StudentSimpleInfo studentSimpleInfo, int i) {
        Intrinsics.checkNotNullParameter(choiceStudentActivity, "this$0");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(studentSimpleInfo, "value");
        if (studentSimpleInfo.getName() == null || studentSimpleInfo.getId() == null) {
            choiceStudentActivity.showToast("学生信息为空！");
            return;
        }
        StudentControlDetailActivity.Companion companion = StudentControlDetailActivity.INSTANCE;
        ChoiceStudentActivity choiceStudentActivity2 = choiceStudentActivity;
        String name = studentSimpleInfo.getName();
        if (name == null) {
            name = "";
        }
        String str = name;
        Long id = studentSimpleInfo.getId();
        long jLongValue = id != null ? id.longValue() : 0L;
        ConflictViewModel conflictViewModel = choiceStudentActivity.viewModel;
        if (conflictViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            conflictViewModel = null;
        }
        companion.skipToThis(choiceStudentActivity2, str, jLongValue, conflictViewModel.getClassId());
    }

    @JvmStatic
    public static final void skipToThis(Context context, long j) {
        INSTANCE.skipToThis(context, j);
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
        setContentView(R.layout.control_conflict_act);
        final ConflictViewModel conflictViewModel = (ConflictViewModel) ViewModelFactoryKt.obtainViewModel(this, ConflictViewModel.class);
        ChoiceStudentActivity choiceStudentActivity = this;
        conflictViewModel.getShowStuInfoList().observe(choiceStudentActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                ChoiceStudentActivity.m650init$lambda3$lambda0(this.f$0, conflictViewModel, (List) obj);
            }
        });
        conflictViewModel.getUnusualStatus().observe(choiceStudentActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                ChoiceStudentActivity.m651init$lambda3$lambda2(this.f$0, (UnusualStatusFragment.UnusualStatus) obj);
            }
        });
        this.viewModel = conflictViewModel;
        ConflictViewModel conflictViewModel2 = null;
        if (conflictViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            conflictViewModel = null;
        }
        conflictViewModel.setClassId(getIntent().getLongExtra("classId", -1L));
        ((RecyclerView) _$_findCachedViewById(R.id.rvStuList)).setLayoutManager(new LinearLayoutManager(this));
        ((EditText) _$_findCachedViewById(R.id.etFilter)).addTextChangedListener(new TextWatchAdapter() {
            @Override
            public void afterTextChanged(Editable s) {
                String string;
                ConflictViewModel conflictViewModel3 = ChoiceStudentActivity.this.viewModel;
                if (conflictViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    conflictViewModel3 = null;
                }
                if (s == null || (string = s.toString()) == null) {
                    string = "";
                }
                conflictViewModel3.filterStudentInfo(string);
            }
        });
        ((Toolbar) _$_findCachedViewById(R.id.controlToolbar)).setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                ChoiceStudentActivity.m652init$lambda4(this.f$0, view);
            }
        });
        ConflictViewModel conflictViewModel3 = this.viewModel;
        if (conflictViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            conflictViewModel3 = null;
        }
        conflictViewModel3.setClassId(getIntent().getLongExtra("classId", -1L));
        ConflictViewModel conflictViewModel4 = this.viewModel;
        if (conflictViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            conflictViewModel2 = conflictViewModel4;
        }
        conflictViewModel2.reqStudentList();
    }

    @Override
    protected int statusBarColor() {
        return R.color.color_white;
    }
}
