package com.xuehai.launcher.assist;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.Html;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.widget.IntervalButtonWidget;
import com.xuehai.launcher.data.util.IpcHelper;
import com.xuehai.launcher.data.util.ext.AppCompatActivityExtKt;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000K\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u001cH\u0002J\b\u0010 \u001a\u00020\u001cH\u0002J\b\u0010!\u001a\u00020\u001cH\u0002J\b\u0010\"\u001a\u00020\u001cH\u0014J\b\u0010#\u001a\u00020$H\u0014J\u000e\u0010%\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020$R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R?\u0010\b\u001a&\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\n0\n \u000b*\u0012\u0012\u000e\b\u0001\u0012\n \u000b*\u0004\u0018\u00010\n0\n0\t0\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R?\u0010\u0012\u001a&\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\n0\n \u000b*\u0012\u0012\u000e\b\u0001\u0012\n \u000b*\u0004\u0018\u00010\n0\n0\t0\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0013\u0010\rR\u001a\u0010\u0015\u001a\u00020\u0016X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006'"}, d2 = {"Lcom/xuehai/launcher/assist/RemoteAssistActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "intervalButtonWidget", "Lcom/xuehai/launcher/common/widget/IntervalButtonWidget;", "mBroadcastReceiver", "com/xuehai/launcher/assist/RemoteAssistActivity$mBroadcastReceiver$1", "Lcom/xuehai/launcher/assist/RemoteAssistActivity$mBroadcastReceiver$1;", "mBtnTextArray", "", "", "kotlin.jvm.PlatformType", "getMBtnTextArray", "()[Ljava/lang/String;", "mBtnTextArray$delegate", "Lkotlin/Lazy;", "mImgIdArray", "", "mTxtTextArray", "getMTxtTextArray", "mTxtTextArray$delegate", "viewModel", "Lcom/xuehai/launcher/assist/RemoteViewModel;", "getViewModel", "()Lcom/xuehai/launcher/assist/RemoteViewModel;", "setViewModel", "(Lcom/xuehai/launcher/assist/RemoteViewModel;)V", "init", "", "savedInstanceState", "Landroid/os/Bundle;", "initStatus", "initView", "initViewModel", "onDestroy", "statusBarColor", "", "statusChanged", "status", "module-assist_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class RemoteAssistActivity extends AbsActivity {
    private IntervalButtonWidget intervalButtonWidget;
    public RemoteViewModel viewModel;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    private final Lazy mBtnTextArray = LazyKt.lazy(new Function0<String[]>() {
        {
            super(0);
        }

        @Override
        public final String[] invoke() {
            return this.this$0.getResources().getStringArray(R.array.btn_assist_text);
        }
    });

    private final Lazy mTxtTextArray = LazyKt.lazy(new Function0<String[]>() {
        {
            super(0);
        }

        @Override
        public final String[] invoke() {
            return this.this$0.getResources().getStringArray(R.array.title_assist_text);
        }
    });
    private final int[] mImgIdArray = {R.mipmap.assist_ready, R.mipmap.assisting, R.mipmap.assist_disconnect, R.mipmap.assist_request, R.mipmap.assist_finish, R.mipmap.assist_disconnect};
    private final RemoteAssistActivity$mBroadcastReceiver$1 mBroadcastReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            if (Intrinsics.areEqual(intent.getAction(), "com.xh.common.service.assist")) {
                LiveDataExtKt.set(this.this$0.getViewModel().getReqStatus(), Integer.valueOf(intent.getIntExtra("status", 0)));
            }
        }
    };

    private final String[] getMBtnTextArray() {
        return (String[]) this.mBtnTextArray.getValue();
    }

    private final String[] getMTxtTextArray() {
        return (String[]) this.mTxtTextArray.getValue();
    }

    private final void initStatus() throws RemoteException {
        registerReceiver(this.mBroadcastReceiver, new IntentFilter("com.xh.common.service.assist"));
        AssistManager.bindAssist(BaseApplication.INSTANCE.getInstance(), null);
        IpcHelper.sendGetSTatusMessage(AssistManager.getMessenger());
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
                actionBar.setDisplayHomeAsUpEnabled(false);
                actionBar.setHomeButtonEnabled(true);
            }
        });
        ((Toolbar) _$_findCachedViewById(R.id.toolbar)).setNavigationIcon(R.drawable.nav_back_grey_selector);
        ((Toolbar) _$_findCachedViewById(R.id.toolbar)).setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                RemoteAssistActivity.m493initView$lambda3(this.f$0, view);
            }
        });
        ((TextView) _$_findCachedViewById(R.id.tv_top)).setText(Html.fromHtml(getResources().getString(R.string.assist_msg)));
        this.intervalButtonWidget = new IntervalButtonWidget((TextView) _$_findCachedViewById(R.id.tvStartAssist), "重新获取协助", 10L);
        ((TextView) _$_findCachedViewById(R.id.tvStartAssist)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                RemoteAssistActivity.m494initView$lambda4(this.f$0, view);
            }
        });
    }

    private static final void m493initView$lambda3(RemoteAssistActivity remoteAssistActivity, View view) {
        Intrinsics.checkNotNullParameter(remoteAssistActivity, "this$0");
        remoteAssistActivity.onBackPressed();
    }

    private static final void m494initView$lambda4(RemoteAssistActivity remoteAssistActivity, View view) {
        Intrinsics.checkNotNullParameter(remoteAssistActivity, "this$0");
        IntervalButtonWidget intervalButtonWidget = remoteAssistActivity.intervalButtonWidget;
        if (intervalButtonWidget == null) {
            Intrinsics.throwUninitializedPropertyAccessException("intervalButtonWidget");
            intervalButtonWidget = null;
        }
        intervalButtonWidget.start();
        remoteAssistActivity.getViewModel().reqAssist();
    }

    private final void initViewModel() {
        RemoteViewModel remoteViewModel = (RemoteViewModel) ViewModelFactoryKt.obtainViewModel(this, RemoteViewModel.class);
        remoteViewModel.getReqStatus().observe(this, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                RemoteAssistActivity.m495initViewModel$lambda2$lambda1(this.f$0, (Integer) obj);
            }
        });
        setViewModel(remoteViewModel);
    }

    private static final void m495initViewModel$lambda2$lambda1(RemoteAssistActivity remoteAssistActivity, Integer num) {
        Intrinsics.checkNotNullParameter(remoteAssistActivity, "this$0");
        if (num != null) {
            remoteAssistActivity.statusChanged(num.intValue());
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

    public final RemoteViewModel getViewModel() {
        RemoteViewModel remoteViewModel = this.viewModel;
        if (remoteViewModel != null) {
            return remoteViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    @Override
    public void init(Bundle savedInstanceState) throws RemoteException {
        initViewModel();
        setContentView(R.layout.activity_remote_assist);
        initView();
        initStatus();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        IntervalButtonWidget intervalButtonWidget = this.intervalButtonWidget;
        if (intervalButtonWidget == null) {
            Intrinsics.throwUninitializedPropertyAccessException("intervalButtonWidget");
            intervalButtonWidget = null;
        }
        intervalButtonWidget.stop();
        unregisterReceiver(this.mBroadcastReceiver);
    }

    public final void setViewModel(RemoteViewModel remoteViewModel) {
        Intrinsics.checkNotNullParameter(remoteViewModel, "<set-?>");
        this.viewModel = remoteViewModel;
    }

    @Override
    protected int statusBarColor() {
        return R.color.white;
    }

    public final void statusChanged(int status) {
        if (status == 0) {
            ((TextView) _$_findCachedViewById(R.id.tvStartAssist)).setEnabled(true);
        } else if (status == 1) {
            ((TextView) _$_findCachedViewById(R.id.tvStartAssist)).setEnabled(false);
        } else if (status != 2) {
            if (status != 3) {
                if (status == 4) {
                }
            }
        }
        if (status != 5) {
            ((TextView) _$_findCachedViewById(R.id.tvStartAssist)).setText(getMBtnTextArray()[status]);
        }
        ((TextView) _$_findCachedViewById(R.id.tvStatus)).setText(getMTxtTextArray()[status]);
        ((ImageView) _$_findCachedViewById(R.id.ivStatus)).setImageResource(this.mImgIdArray[status]);
    }
}
