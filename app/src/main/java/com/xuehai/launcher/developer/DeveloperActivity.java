package com.xuehai.launcher.developer;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.component.R;
import com.xuehai.launcher.data.util.ext.AppCompatActivityExtKt;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.debug.DebugAdapter;
import com.xuehai.launcher.debug.DebugBean;
import com.xuehai.system.mdm.MdmRouter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0018\u0010\u000e\u001a\u00020\u000b2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\bH\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0014R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/xuehai/launcher/developer/DeveloperActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "adapter", "Lcom/xuehai/launcher/debug/DebugAdapter;", "viewModel", "Lcom/xuehai/launcher/developer/DeveloperViewModel;", "getPermissionsToRequest", "", "", "init", "", "savedInstanceState", "Landroid/os/Bundle;", "showList", "list", "Lcom/xuehai/launcher/debug/DebugBean;", "statusBarColor", "", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DeveloperActivity extends AbsActivity {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private DebugAdapter adapter;
    private DeveloperViewModel viewModel;

    private static final void m971init$lambda3$lambda0(DeveloperActivity developerActivity, List list) {
        Intrinsics.checkNotNullParameter(developerActivity, "this$0");
        developerActivity.showList(list);
    }

    private static final void m972init$lambda3$lambda1(DeveloperActivity developerActivity, List list) {
        Intrinsics.checkNotNullParameter(developerActivity, "this$0");
        new MdmRouter().initGuideView(developerActivity);
    }

    private static final void m973init$lambda3$lambda2(DeveloperActivity developerActivity, Unit unit) {
        Intrinsics.checkNotNullParameter(developerActivity, "this$0");
        new MdmRouter().initSafeView(developerActivity);
    }

    private static final void m974init$lambda5$lambda4(DeveloperActivity developerActivity, View view) {
        Intrinsics.checkNotNullParameter(developerActivity, "this$0");
        developerActivity.onBackPressed();
    }

    private final void showList(List<DebugBean> list) {
        Unit unit;
        DebugAdapter debugAdapter = this.adapter;
        if (debugAdapter != null) {
            debugAdapter.setDataList(list);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            DeveloperActivity developerActivity = this;
            DebugAdapter debugAdapter2 = new DebugAdapter(developerActivity, list);
            RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.developerRecyclerView);
            recyclerView.setLayoutManager(new LinearLayoutManager(developerActivity));
            recyclerView.setAdapter(debugAdapter2);
            this.adapter = debugAdapter2;
        }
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
    public List<String> getPermissionsToRequest() {
        return new ArrayList();
    }

    @Override
    public void init(Bundle savedInstanceState) {
        setContentView(R.layout.activity_developer);
        DeveloperActivity developerActivity = this;
        DeveloperViewModel developerViewModel = (DeveloperViewModel) ViewModelFactoryKt.obtainViewModel(developerActivity, DeveloperViewModel.class);
        DeveloperActivity developerActivity2 = this;
        developerViewModel.getDataList().observe(developerActivity2, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                DeveloperActivity.m971init$lambda3$lambda0(this.f$0, (List) obj);
            }
        });
        developerViewModel.getActivite().observe(developerActivity2, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                DeveloperActivity.m972init$lambda3$lambda1(this.f$0, (List) obj);
            }
        });
        developerViewModel.getSkipToMdm().observe(developerActivity2, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                DeveloperActivity.m973init$lambda3$lambda2(this.f$0, (Unit) obj);
            }
        });
        this.viewModel = developerViewModel;
        ((TextView) _$_findCachedViewById(R.id.developerToolbarTitle)).setText("开发者模式");
        Toolbar toolbar = (Toolbar) _$_findCachedViewById(R.id.developerToolbar);
        Intrinsics.checkNotNullExpressionValue(toolbar, "this");
        AppCompatActivityExtKt.setupActionBar(developerActivity, toolbar, new Function1<ActionBar, Unit>() {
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
        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                DeveloperActivity.m974init$lambda5$lambda4(this.f$0, view);
            }
        });
        DeveloperViewModel developerViewModel2 = this.viewModel;
        DeveloperViewModel developerViewModel3 = null;
        if (developerViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            developerViewModel2 = null;
        }
        developerViewModel2.setMToken(getIntent().getStringExtra("token"));
        DeveloperViewModel developerViewModel4 = this.viewModel;
        if (developerViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            developerViewModel3 = developerViewModel4;
        }
        developerViewModel3.load();
    }

    @Override
    protected int statusBarColor() {
        return R.color.colorPrimary;
    }
}
