package com.xuehai.launcher.plugin;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.Observer;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.R;
import com.xuehai.launcher.data.util.ext.AppCompatActivityExtKt;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.open.api.XHAPIFactory;
import com.xuehai.open.msg.SendMessageToXH;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0014J\u0012\u0010\u000b\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0014J\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/xuehai/launcher/plugin/EntryActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "viewModel", "Lcom/xuehai/launcher/plugin/EntryViewModel;", "init", "", "savedInstanceState", "Landroid/os/Bundle;", "isLayoutFullScreen", "", "onNewIntent", "intent", "Landroid/content/Intent;", "replay", "resp", "Lcom/xuehai/open/msg/SendMessageToXH$Resp;", "statusBarColor", "", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class EntryActivity extends AbsActivity {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private EntryViewModel viewModel;

    private static final void m1144init$lambda2$lambda0(EntryActivity entryActivity, Intent intent) {
        Intrinsics.checkNotNullParameter(entryActivity, "this$0");
        if (intent != null) {
            try {
                entryActivity.startActivity(intent);
                entryActivity.finish();
            } catch (Exception unused) {
                EntryViewModel entryViewModel = entryActivity.viewModel;
                if (entryViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    entryViewModel = null;
                }
                entryViewModel.shareError(-1, "分享失败: 启动应用发生异常");
            }
        }
    }

    private static final void m1145init$lambda2$lambda1(EntryActivity entryActivity, SendMessageToXH.Resp resp) {
        Intrinsics.checkNotNullParameter(entryActivity, "this$0");
        if (resp != null) {
            entryActivity.replay(resp);
        }
        entryActivity.finish();
    }

    private final void replay(SendMessageToXH.Resp resp) {
        XHAPIFactory.createXHAPI(this).response(resp);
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
        setContentView(R.layout.entry_act);
        MyLog.i("[Lc]::", "mediaMessage init");
        EntryActivity entryActivity = this;
        AppCompatActivityExtKt.replaceFragmentInActivity(entryActivity, R.id.entryLayout, new ShareFragment());
        EntryViewModel entryViewModel = (EntryViewModel) ViewModelFactoryKt.obtainViewModel(entryActivity, EntryViewModel.class);
        EntryActivity entryActivity2 = this;
        entryViewModel.getShareAction().observe(entryActivity2, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                EntryActivity.m1144init$lambda2$lambda0(this.f$0, (Intent) obj);
            }
        });
        entryViewModel.getResponseData().observe(entryActivity2, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                EntryActivity.m1145init$lambda2$lambda1(this.f$0, (SendMessageToXH.Resp) obj);
            }
        });
        this.viewModel = entryViewModel;
        if (entryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            entryViewModel = null;
        }
        entryViewModel.handleIntent(getIntent());
    }

    @Override
    protected boolean isLayoutFullScreen() {
        return true;
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        MyLog.i("[Lc]::", "mediaMessage onNewIntent");
        setIntent(intent);
        EntryViewModel entryViewModel = this.viewModel;
        if (entryViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            entryViewModel = null;
        }
        entryViewModel.handleIntent(intent);
    }

    @Override
    protected int statusBarColor() {
        return R.color.transparent;
    }
}
