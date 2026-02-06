package com.xuehai.launcher.safe;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.common.crash.CrashLevelManager;
import com.xuehai.launcher.component.R;
import com.xuehai.launcher.data.util.ext.AppCompatActivityExtKt;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.system.mdm.MdmRouter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\b2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H\u0002J\b\u0010\u0015\u001a\u00020\u000eH\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/xuehai/launcher/safe/SafeActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "adapter", "Lcom/xuehai/launcher/safe/SafeAdapter;", "viewModel", "Lcom/xuehai/launcher/safe/SafeViewModel;", "init", "", "savedInstanceState", "Landroid/os/Bundle;", "onKeyDown", "", "keyCode", "", "event", "Landroid/view/KeyEvent;", "showOtherList", "list", "", "Lcom/xuehai/launcher/safe/SafeItem;", "statusBarColor", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SafeActivity extends AbsActivity {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private SafeAdapter adapter;
    private SafeViewModel viewModel;

    private static final void m1181init$lambda2$lambda0(SafeActivity safeActivity, Void r3) {
        Intrinsics.checkNotNullParameter(safeActivity, "this$0");
        new MdmRouter().initSafeView(safeActivity);
        CrashLevelManager.INSTANCE.postClear(5000L);
        safeActivity.finish();
    }

    private static final void m1182init$lambda2$lambda1(SafeActivity safeActivity, List list) {
        Intrinsics.checkNotNullParameter(safeActivity, "this$0");
        safeActivity.showOtherList(list);
    }

    private final void showOtherList(List<SafeItem> list) {
        SafeActivity safeActivity = this;
        this.adapter = new SafeAdapter(safeActivity, list);
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.safeRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(safeActivity));
        SafeAdapter safeAdapter = this.adapter;
        if (safeAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            safeAdapter = null;
        }
        recyclerView.setAdapter(safeAdapter);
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
        setContentView(R.layout.safe_act);
        SafeActivity safeActivity = this;
        Toolbar toolbar = (Toolbar) _$_findCachedViewById(R.id.safeToolbar);
        Intrinsics.checkNotNullExpressionValue(toolbar, "safeToolbar");
        AppCompatActivityExtKt.setupActionBar(safeActivity, toolbar, new Function1<ActionBar, Unit>() {
            @Override
            public Unit invoke(ActionBar actionBar) {
                invoke2(actionBar);
                return Unit.INSTANCE;
            }

            public final void invoke2(ActionBar actionBar) {
                Intrinsics.checkNotNullParameter(actionBar, "$this$setupActionBar");
                actionBar.setDisplayShowTitleEnabled(false);
                actionBar.setDisplayHomeAsUpEnabled(false);
                actionBar.setHomeButtonEnabled(true);
            }
        });
        SafeViewModel safeViewModel = (SafeViewModel) ViewModelFactoryKt.obtainViewModel(safeActivity, SafeViewModel.class);
        SafeActivity safeActivity2 = this;
        safeViewModel.getShowDeviceResetView().observe(safeActivity2, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                SafeActivity.m1181init$lambda2$lambda0(this.f$0, (Void) obj);
            }
        });
        safeViewModel.getListData().observe(safeActivity2, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                SafeActivity.m1182init$lambda2$lambda1(this.f$0, (List) obj);
            }
        });
        this.viewModel = safeViewModel;
        if (safeViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            safeViewModel = null;
        }
        safeViewModel.load();
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (4 == keyCode) {
            return true;
        }
        return super.onKeyDown(keyCode, event);
    }

    @Override
    protected int statusBarColor() {
        return R.color.white;
    }
}
