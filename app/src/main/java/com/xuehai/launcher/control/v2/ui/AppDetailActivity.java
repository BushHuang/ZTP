package com.xuehai.launcher.control.v2.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.ogaclejapan.smarttablayout.SmartTabLayout;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.v2.adapter.AppDetailTabAdapter;
import com.xuehai.launcher.control.v2.ui.fragment.AppDetailFragment;
import com.xuehai.launcher.control.v2.ui.fragment.ControlAppStudentsFragment;
import com.xuehai.launcher.data.util.ext.AppCompatActivityExtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u000eH\u0002J\b\u0010\u0012\u001a\u00020\u000eH\u0002J\b\u0010\u0013\u001a\u00020\u000eH\u0002J\"\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0014J\b\u0010\u001a\u001a\u00020\u0016H\u0014R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/xuehai/launcher/control/v2/ui/AppDetailActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "appId", "", "appName", "classId", "", "Ljava/lang/Long;", "className", "fragments", "", "Landroidx/fragment/app/Fragment;", "init", "", "savedInstanceState", "Landroid/os/Bundle;", "initData", "initView", "initViewPager", "onActivityResult", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "statusBarColor", "Companion", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppDetailActivity extends AbsActivity {
    public static final String CLASS_ID = "class_id";
    public static final String CLASS_NAME = "class_name";

    public static final Companion INSTANCE = new Companion(null);
    public static final int DETAIL_REQUEST_CODE = 1001;
    public static final String PACKAGE_ID = "package_id";
    public static final String PACKAGE_NAME = "package_name";
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private String appId;
    private String appName;
    private Long classId;
    private String className;
    private List<? extends Fragment> fragments;

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J.\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004J0\u0010\u0013\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0007J0\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/xuehai/launcher/control/v2/ui/AppDetailActivity$Companion;", "", "()V", "CLASS_ID", "", "CLASS_NAME", "DETAIL_REQUEST_CODE", "", "PACKAGE_ID", "PACKAGE_NAME", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "classId", "", "className", "packageName", "packageId", "startActivity", "", "fragment", "Landroidx/fragment/app/Fragment;", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent createIntent(Context context, long classId, String className, String packageName, String packageId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(className, "className");
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            Intrinsics.checkNotNullParameter(packageId, "packageId");
            Intent intent = new Intent(context, (Class<?>) AppDetailActivity.class);
            intent.putExtra("class_name", className);
            intent.putExtra("class_id", classId);
            intent.putExtra("package_name", packageName);
            intent.putExtra("package_id", packageId);
            return intent;
        }

        @JvmStatic
        public final void startActivity(Context context, long classId, String className, String packageName, String packageId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(className, "className");
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            Intrinsics.checkNotNullParameter(packageId, "packageId");
            Intent intentCreateIntent = createIntent(context, classId, className, packageName, packageId);
            if (context instanceof Activity) {
                ((Activity) context).startActivityForResult(intentCreateIntent, 1003);
            } else {
                context.startActivity(intentCreateIntent);
            }
        }

        @JvmStatic
        public final void startActivity(Fragment fragment, long classId, String className, String packageName, String packageId) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(className, "className");
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            Intrinsics.checkNotNullParameter(packageId, "packageId");
            Context context = fragment.getContext();
            if (context != null) {
                fragment.startActivityForResult(AppDetailActivity.INSTANCE.createIntent(context, classId, className, packageName, packageId), 1003);
            }
        }
    }

    private final void initData() {
        this.className = getIntent().getStringExtra("class_name");
        this.classId = Long.valueOf(getIntent().getLongExtra("class_id", 0L));
        this.appName = getIntent().getStringExtra("package_name");
        this.appId = getIntent().getStringExtra("package_id");
    }

    private final void initView() {
        ((TextView) _$_findCachedViewById(R.id.tv_title)).setText(this.className + " | " + this.appName);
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
                AppDetailActivity.m758initView$lambda2$lambda1(this.f$0, view);
            }
        });
    }

    private static final void m758initView$lambda2$lambda1(AppDetailActivity appDetailActivity, View view) {
        Intrinsics.checkNotNullParameter(appDetailActivity, "this$0");
        appDetailActivity.onBackPressed();
    }

    private final void initViewPager() throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add("管控设置");
        arrayList.add("学生");
        ArrayList arrayList2 = new ArrayList();
        AppDetailFragment.Companion companion = AppDetailFragment.INSTANCE;
        Long l = this.classId;
        long jLongValue = l != null ? l.longValue() : 0L;
        String str = this.appId;
        if (str == null) {
            str = "";
        }
        arrayList2.add(companion.newInstance(jLongValue, str));
        ControlAppStudentsFragment.Companion companion2 = ControlAppStudentsFragment.INSTANCE;
        Long l2 = this.classId;
        long jLongValue2 = l2 != null ? l2.longValue() : 0L;
        String str2 = this.appId;
        String str3 = str2 == null ? "" : str2;
        String str4 = this.className;
        String str5 = str4 == null ? "" : str4;
        String str6 = this.appName;
        arrayList2.add(companion2.newInstance(jLongValue2, str3, str5, str6 == null ? "" : str6));
        this.fragments = arrayList2;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "supportFragmentManager");
        List<? extends Fragment> list = this.fragments;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragments");
            list = null;
        }
        ((ViewPager) _$_findCachedViewById(R.id.vp_content)).setAdapter(new AppDetailTabAdapter(supportFragmentManager, list, arrayList));
        ((SmartTabLayout) _$_findCachedViewById(R.id.tabLayout)).setViewPager((ViewPager) _$_findCachedViewById(R.id.vp_content));
    }

    @JvmStatic
    public static final void startActivity(Context context, long j, String str, String str2, String str3) {
        INSTANCE.startActivity(context, j, str, str2, str3);
    }

    @JvmStatic
    public static final void startActivity(Fragment fragment, long j, String str, String str2, String str3) {
        INSTANCE.startActivity(fragment, j, str, str2, str3);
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
        setContentView(R.layout.control_package_act);
        initData();
        initView();
        initViewPager();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        List<? extends Fragment> list = this.fragments;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragments");
            list = null;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((Fragment) it.next()).onActivityResult(requestCode, resultCode, data);
        }
    }

    @Override
    protected int statusBarColor() {
        return R.color.white;
    }
}
