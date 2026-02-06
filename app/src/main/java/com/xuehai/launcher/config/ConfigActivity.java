package com.xuehai.launcher.config;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.R;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.common.config.Configuration;
import com.xuehai.launcher.common.widget.SegmentedGroup;
import com.xuehai.launcher.data.cache.CacheManager;
import com.xuehai.launcher.data.util.ActivityUtil;
import com.xuehai.launcher.data.util.LauncherUtil;
import com.xuehai.launcher.data.util.SegmentGroupHelper;
import com.xuehai.launcher.data.util.ext.AppCompatActivityExtKt;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.developer.DeveloperActivity;
import com.xuehai.provider.core.db.CPVDUserData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\f\u001a\u00020\tH\u0014J\u0018\u0010\r\u001a\u00020\t2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0006H\u0002J\u0018\u0010\u0010\u001a\u00020\t2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0006H\u0002J\b\u0010\u0013\u001a\u00020\u000fH\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/xuehai/launcher/config/ConfigActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "viewModel", "Lcom/xuehai/launcher/config/ConfigViewModel;", "getPermissionsToRequest", "", "", "init", "", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "showConfigEnvironment", "envs", "", "showConfigProperty", "configProperties", "Lcom/xuehai/launcher/config/ConfigProperty;", "statusBarColor", "app_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ConfigActivity extends AbsActivity {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private ConfigViewModel viewModel;

    private static final void m590init$lambda1$lambda0(ConfigActivity configActivity, View view) {
        Intrinsics.checkNotNullParameter(configActivity, "this$0");
        configActivity.onBackPressed();
    }

    private static final void m591init$lambda4$lambda2(ConfigActivity configActivity, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(configActivity, "this$0");
        configActivity.showConfigEnvironment(arrayList);
    }

    private static final void m592init$lambda4$lambda3(ConfigActivity configActivity, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(configActivity, "this$0");
        configActivity.showConfigProperty(arrayList);
    }

    private static final void m593init$lambda5(ConfigActivity configActivity, RadioGroup radioGroup, int i) {
        Intrinsics.checkNotNullParameter(configActivity, "this$0");
        ConfigViewModel configViewModel = configActivity.viewModel;
        if (configViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            configViewModel = null;
        }
        configViewModel.saveEnvironment(i);
    }

    private static final void m594init$lambda6(ConfigActivity configActivity, View view) {
        Intrinsics.checkNotNullParameter(configActivity, "this$0");
        ActivityUtil.startActivity(configActivity, (Class<?>) DeveloperActivity.class);
    }

    private final void showConfigEnvironment(List<Integer> envs) {
        ((SegmentedGroup) _$_findCachedViewById(R.id.config_segment_group)).removeAllViews();
        if (envs != null) {
            Iterator<T> it = envs.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                RadioButton radioButtonCreateRadioButton = SegmentGroupHelper.createRadioButton(this, iIntValue, Configuration.getEnvironmentDesc(iIntValue));
                if (Configuration.getEnvironmentMode() == iIntValue) {
                    radioButtonCreateRadioButton.setChecked(true);
                }
                ((SegmentedGroup) _$_findCachedViewById(R.id.config_segment_group)).addView(radioButtonCreateRadioButton);
            }
        }
        ((SegmentedGroup) _$_findCachedViewById(R.id.config_segment_group)).updateBackground();
    }

    private final void showConfigProperty(List<? extends ConfigProperty> configProperties) {
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.config_property_list);
        ConfigActivity configActivity = this;
        recyclerView.setLayoutManager(new LinearLayoutManager(configActivity));
        List<? extends ConfigProperty> list = configProperties;
        ConfigViewModel configViewModel = this.viewModel;
        if (configViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            configViewModel = null;
        }
        recyclerView.setAdapter(new ConfigPropertyAdapter(configActivity, list, configViewModel));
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
        setContentView(2131492906);
        Toolbar toolbar = (Toolbar) _$_findCachedViewById(R.id.config_toolbar);
        ConfigActivity configActivity = this;
        Intrinsics.checkNotNullExpressionValue(toolbar, "it");
        AppCompatActivityExtKt.setupActionBar(configActivity, toolbar, new Function1<ActionBar, Unit>() {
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
                ConfigActivity.m590init$lambda1$lambda0(this.f$0, view);
            }
        });
        ConfigViewModel configViewModel = (ConfigViewModel) ViewModelFactoryKt.obtainViewModel(configActivity, ConfigViewModel.class);
        ConfigActivity configActivity2 = this;
        configViewModel.getEnvironmentData().observe(configActivity2, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                ConfigActivity.m591init$lambda4$lambda2(this.f$0, (ArrayList) obj);
            }
        });
        configViewModel.getPropertyData().observe(configActivity2, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                ConfigActivity.m592init$lambda4$lambda3(this.f$0, (ArrayList) obj);
            }
        });
        this.viewModel = configViewModel;
        if (configViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            configViewModel = null;
        }
        configViewModel.initConfig();
        ((SegmentedGroup) _$_findCachedViewById(R.id.config_segment_group)).setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public final void onCheckedChanged(RadioGroup radioGroup, int i) {
                ConfigActivity.m593init$lambda5(this.f$0, radioGroup, i);
            }
        });
        ((Button) _$_findCachedViewById(R.id.config_btn)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                ConfigActivity.m594init$lambda6(this.f$0, view);
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        CacheManager.clearCache();
        CPVDUserData.clearCache(CPVDUserData.getKey());
        LauncherUtil.INSTANCE.exitNormally();
    }

    @Override
    protected int statusBarColor() {
        return 2131099822;
    }
}
