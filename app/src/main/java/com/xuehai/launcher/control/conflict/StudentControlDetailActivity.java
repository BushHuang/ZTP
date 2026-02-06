package com.xuehai.launcher.control.conflict;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Observer;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.xh.view.util.DisplayUtil;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.adapter.StuControlDetailAdapter;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/xuehai/launcher/control/conflict/StudentControlDetailActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "pagerAdapter", "Lcom/xuehai/launcher/control/adapter/StuControlDetailAdapter;", "viewModel", "Lcom/xuehai/launcher/control/conflict/ConflictViewModel;", "init", "", "savedInstanceState", "Landroid/os/Bundle;", "statusBarColor", "", "Companion", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StudentControlDetailActivity extends AbsActivity {

    public static final Companion INSTANCE = new Companion(null);
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private StuControlDetailAdapter pagerAdapter;
    private ConflictViewModel viewModel;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0007¨\u0006\f"}, d2 = {"Lcom/xuehai/launcher/control/conflict/StudentControlDetailActivity$Companion;", "", "()V", "skipToThis", "", "activity", "Landroid/app/Activity;", "stuName", "", "stuId", "", "classId", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void skipToThis(Activity activity, String stuName, long stuId, long classId) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(stuName, "stuName");
            Intent intent = new Intent(activity, (Class<?>) StudentControlDetailActivity.class);
            intent.putExtra("stuName", stuName);
            intent.putExtra("stuId", stuId);
            intent.putExtra("classId", classId);
            activity.startActivity(intent);
        }
    }

    private static final void m677init$lambda1$lambda0(StudentControlDetailActivity studentControlDetailActivity, Boolean bool) {
        Intrinsics.checkNotNullParameter(studentControlDetailActivity, "this$0");
        studentControlDetailActivity.progress(bool);
    }

    private static final void m678init$lambda2(StudentControlDetailActivity studentControlDetailActivity, View view) {
        Intrinsics.checkNotNullParameter(studentControlDetailActivity, "this$0");
        studentControlDetailActivity.onBackPressed();
    }

    @JvmStatic
    public static final void skipToThis(Activity activity, String str, long j, long j2) {
        INSTANCE.skipToThis(activity, str, j, j2);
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
    public void init(Bundle savedInstanceState) throws Resources.NotFoundException {
        setContentView(R.layout.activity_student_control_detail);
        ConflictViewModel conflictViewModel = (ConflictViewModel) ViewModelFactoryKt.obtainViewModel(this, ConflictViewModel.class);
        conflictViewModel.getDataLoading().observe(this, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                StudentControlDetailActivity.m677init$lambda1$lambda0(this.f$0, (Boolean) obj);
            }
        });
        this.viewModel = conflictViewModel;
        String stringExtra = getIntent().getStringExtra("stuName");
        long longExtra = getIntent().getLongExtra("stuId", -1L);
        long longExtra2 = getIntent().getLongExtra("classId", -1L);
        ConflictViewModel conflictViewModel2 = this.viewModel;
        ConflictViewModel conflictViewModel3 = null;
        if (conflictViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            conflictViewModel2 = null;
        }
        conflictViewModel2.setStudentId(longExtra);
        ConflictViewModel conflictViewModel4 = this.viewModel;
        if (conflictViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            conflictViewModel4 = null;
        }
        conflictViewModel4.setClassId(longExtra2);
        MyLog.i("[Lc]::Debug", "班级id:" + longExtra2 + ",学生姓名:" + stringExtra + ",学生id:" + longExtra);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "supportFragmentManager");
        this.pagerAdapter = new StuControlDetailAdapter(supportFragmentManager);
        ViewPager viewPager = (ViewPager) _$_findCachedViewById(R.id.vpContent);
        StuControlDetailAdapter stuControlDetailAdapter = this.pagerAdapter;
        if (stuControlDetailAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagerAdapter");
            stuControlDetailAdapter = null;
        }
        viewPager.setAdapter(stuControlDetailAdapter);
        ((TabLayout) _$_findCachedViewById(R.id.tabTitle)).setTabTextColors(getResources().getColor(R.color.gray_dark), getResources().getColor(R.color.subject_color));
        ((TabLayout) _$_findCachedViewById(R.id.tabTitle)).setSelectedTabIndicatorColor(getResources().getColor(R.color.subject_color));
        ((TabLayout) _$_findCachedViewById(R.id.tabTitle)).setupWithViewPager((ViewPager) _$_findCachedViewById(R.id.vpContent));
        ((TabLayout) _$_findCachedViewById(R.id.tabTitle)).setSelectedTabIndicator(new GradientDrawable() {
            @Override
            public void setBounds(int left, int top, int right, int bottom) {
                int i = (left + right) / 2;
                super.setBounds(i - DisplayUtil.dp2px(StudentControlDetailActivity.this, 44.0f), top, i + DisplayUtil.dp2px(StudentControlDetailActivity.this, 44.0f), bottom);
            }
        });
        ((Toolbar) _$_findCachedViewById(R.id.controlToolbar)).setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                StudentControlDetailActivity.m678init$lambda2(this.f$0, view);
            }
        });
        ((TextView) _$_findCachedViewById(R.id.controlToolbarTitle)).setText(stringExtra);
        ConflictViewModel conflictViewModel5 = this.viewModel;
        if (conflictViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            conflictViewModel3 = conflictViewModel5;
        }
        conflictViewModel3.reqStuControlDetail();
    }

    @Override
    protected int statusBarColor() {
        return R.color.color_white;
    }
}
