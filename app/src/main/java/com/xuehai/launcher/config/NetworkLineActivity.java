package com.xuehai.launcher.config;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.R;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.data.util.ext.AppCompatActivityExtKt;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/xuehai/launcher/config/NetworkLineActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "viewModel", "Lcom/xuehai/launcher/config/NetworkLineViewModel;", "getPermissionsToRequest", "", "", "init", "", "savedInstanceState", "Landroid/os/Bundle;", "app_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class NetworkLineActivity extends AbsActivity {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private NetworkLineViewModel viewModel;

    private static final void m600init$lambda1$lambda0(NetworkLineActivity networkLineActivity, View view) {
        Intrinsics.checkNotNullParameter(networkLineActivity, "this$0");
        networkLineActivity.onBackPressed();
    }

    private static final void m601init$lambda6$lambda2(NetworkLineActivity networkLineActivity, NetworkLineScheme networkLineScheme) {
        Intrinsics.checkNotNullParameter(networkLineActivity, "this$0");
        ((LinearLayout) networkLineActivity._$_findCachedViewById(R.id.networkLineSelectedLayout)).removeAllViews();
        if (networkLineScheme != null) {
            LinearLayout linearLayout = (LinearLayout) networkLineActivity._$_findCachedViewById(R.id.networkLineSelectedLayout);
            Intrinsics.checkNotNullExpressionValue(linearLayout, "networkLineSelectedLayout");
            networkLineScheme.addView(linearLayout, true);
        }
    }

    private static final void m602init$lambda6$lambda4(NetworkLineActivity networkLineActivity, NetworkLineViewModel networkLineViewModel, List list) {
        Intrinsics.checkNotNullParameter(networkLineActivity, "this$0");
        Intrinsics.checkNotNullParameter(networkLineViewModel, "$this_apply");
        RecyclerView recyclerView = (RecyclerView) networkLineActivity._$_findCachedViewById(R.id.networkLineRv);
        NetworkLineActivity networkLineActivity2 = networkLineActivity;
        recyclerView.setLayoutManager(new LinearLayoutManager(networkLineActivity2));
        recyclerView.setAdapter(new NetworkLineAdapter(networkLineActivity2, list, networkLineViewModel));
    }

    private static final void m603init$lambda6$lambda5(NetworkLineActivity networkLineActivity, Boolean bool) {
        Intrinsics.checkNotNullParameter(networkLineActivity, "this$0");
        ((CheckBox) networkLineActivity._$_findCachedViewById(R.id.networkLineRemoteCb)).setChecked(bool == null ? true : bool.booleanValue());
    }

    private static final void m604init$lambda7(NetworkLineActivity networkLineActivity, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(networkLineActivity, "this$0");
        NetworkLineViewModel networkLineViewModel = networkLineActivity.viewModel;
        if (networkLineViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            networkLineViewModel = null;
        }
        networkLineViewModel.setRemoteEnable(z);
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
        setContentView(2131493157);
        Toolbar toolbar = (Toolbar) _$_findCachedViewById(R.id.networkLineToolbar);
        NetworkLineActivity networkLineActivity = this;
        Intrinsics.checkNotNullExpressionValue(toolbar, "it");
        AppCompatActivityExtKt.setupActionBar(networkLineActivity, toolbar, new Function1<ActionBar, Unit>() {
            @Override
            public Unit invoke(ActionBar actionBar) {
                invoke2(actionBar);
                return Unit.INSTANCE;
            }

            public final void invoke2(ActionBar actionBar) {
                Intrinsics.checkNotNullParameter(actionBar, "$this$setupActionBar");
                actionBar.setDisplayHomeAsUpEnabled(true);
                actionBar.setHomeButtonEnabled(true);
            }
        });
        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                NetworkLineActivity.m600init$lambda1$lambda0(this.f$0, view);
            }
        });
        final NetworkLineViewModel networkLineViewModel = (NetworkLineViewModel) ViewModelFactoryKt.obtainViewModel(networkLineActivity, NetworkLineViewModel.class);
        NetworkLineActivity networkLineActivity2 = this;
        networkLineViewModel.getCurrentNetworkSchema().observe(networkLineActivity2, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                NetworkLineActivity.m601init$lambda6$lambda2(this.f$0, (NetworkLineScheme) obj);
            }
        });
        networkLineViewModel.getNetworkSchemaListData().observe(networkLineActivity2, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                NetworkLineActivity.m602init$lambda6$lambda4(this.f$0, networkLineViewModel, (List) obj);
            }
        });
        networkLineViewModel.isRemoteUrlEnable().observe(networkLineActivity2, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                NetworkLineActivity.m603init$lambda6$lambda5(this.f$0, (Boolean) obj);
            }
        });
        this.viewModel = networkLineViewModel;
        if (networkLineViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            networkLineViewModel = null;
        }
        networkLineViewModel.load();
        Button button = (Button) _$_findCachedViewById(R.id.networkLineSaveBtn);
        Intrinsics.checkNotNullExpressionValue(button, "networkLineSaveBtn");
        ViewExtKt.onClick(button, new Function1<View, Unit>() {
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
                NetworkLineViewModel networkLineViewModel2 = NetworkLineActivity.this.viewModel;
                if (networkLineViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    networkLineViewModel2 = null;
                }
                networkLineViewModel2.save();
            }
        });
        Button button2 = (Button) _$_findCachedViewById(R.id.networkLineClearBtn);
        Intrinsics.checkNotNullExpressionValue(button2, "networkLineClearBtn");
        ViewExtKt.onClick(button2, new Function1<View, Unit>() {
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
                NetworkLineViewModel networkLineViewModel2 = NetworkLineActivity.this.viewModel;
                if (networkLineViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    networkLineViewModel2 = null;
                }
                networkLineViewModel2.clear();
            }
        });
        ((CheckBox) _$_findCachedViewById(R.id.networkLineRemoteCb)).setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                NetworkLineActivity.m604init$lambda7(this.f$0, compoundButton, z);
            }
        });
    }
}
