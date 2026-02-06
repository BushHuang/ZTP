package com.xuehai.launcher.message;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.common.data.entity.AppNotification;
import com.xuehai.launcher.common.data.entity.BaseMessage;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.data.util.app.ApplicationManager;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.message.adapter.NotificationListAdapter;
import com.xuehai.launcher.message.notification.NotificationStateChangeReceiver;
import com.xuehai.launcher.message.vm.AppNotificationListViewModel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0010H\u0002J\b\u0010\u0014\u001a\u00020\u0010H\u0014J\b\u0010\u0015\u001a\u00020\u0016H\u0014R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/xuehai/launcher/message/AppNotificationListActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "mAdapter", "Lcom/xuehai/launcher/message/adapter/NotificationListAdapter;", "getMAdapter", "()Lcom/xuehai/launcher/message/adapter/NotificationListAdapter;", "setMAdapter", "(Lcom/xuehai/launcher/message/adapter/NotificationListAdapter;)V", "viewModel", "Lcom/xuehai/launcher/message/vm/AppNotificationListViewModel;", "getViewModel", "()Lcom/xuehai/launcher/message/vm/AppNotificationListViewModel;", "setViewModel", "(Lcom/xuehai/launcher/message/vm/AppNotificationListViewModel;)V", "init", "", "savedInstanceState", "Landroid/os/Bundle;", "initViewModel", "onResume", "statusBarColor", "", "Companion", "module-message_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AppNotificationListActivity extends AbsActivity {

    public static final Companion INSTANCE = new Companion(null);
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public NotificationListAdapter mAdapter;
    public AppNotificationListViewModel viewModel;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/xuehai/launcher/message/AppNotificationListActivity$Companion;", "", "()V", "skipToAppNotificationListActivity", "", "context", "Landroid/content/Context;", "packageName", "", "module-message_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void skipToAppNotificationListActivity(Context context, String packageName) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            Intent intent = new Intent(context, (Class<?>) AppNotificationListActivity.class);
            intent.putExtra("packageName", packageName);
            context.startActivity(intent);
        }
    }

    private static final void m1051init$lambda0(AppNotificationListActivity appNotificationListActivity, View view) {
        Intrinsics.checkNotNullParameter(appNotificationListActivity, "this$0");
        appNotificationListActivity.onBackPressed();
    }

    private static final void m1052init$lambda1(AppNotificationListActivity appNotificationListActivity) {
        Intrinsics.checkNotNullParameter(appNotificationListActivity, "this$0");
        appNotificationListActivity.getViewModel().loadMore();
    }

    private final void initViewModel() {
        AppNotificationListViewModel appNotificationListViewModel = (AppNotificationListViewModel) ViewModelFactoryKt.obtainViewModel(this, AppNotificationListViewModel.class);
        AppNotificationListActivity appNotificationListActivity = this;
        appNotificationListViewModel.getMessageList().observe(appNotificationListActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                AppNotificationListActivity.m1053initViewModel$lambda4$lambda2(this.f$0, (List) obj);
            }
        });
        appNotificationListViewModel.getLoadMoreFinish().observe(appNotificationListActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                AppNotificationListActivity.m1054initViewModel$lambda4$lambda3(this.f$0, (Boolean) obj);
            }
        });
        setViewModel(appNotificationListViewModel);
    }

    private static final void m1053initViewModel$lambda4$lambda2(AppNotificationListActivity appNotificationListActivity, List list) {
        Intrinsics.checkNotNullParameter(appNotificationListActivity, "this$0");
        if (list == null) {
            list = new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        appNotificationListActivity.getMAdapter().setNewInstance(arrayList);
    }

    private static final void m1054initViewModel$lambda4$lambda3(AppNotificationListActivity appNotificationListActivity, Boolean bool) {
        Intrinsics.checkNotNullParameter(appNotificationListActivity, "this$0");
        Intrinsics.checkNotNullExpressionValue(bool, "isLoadMoreFinish");
        if (bool.booleanValue()) {
            appNotificationListActivity.getMAdapter().getLoadMoreModule().loadMoreComplete();
        } else {
            BaseLoadMoreModule.loadMoreEnd$default(appNotificationListActivity.getMAdapter().getLoadMoreModule(), false, 1, null);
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

    public final NotificationListAdapter getMAdapter() {
        NotificationListAdapter notificationListAdapter = this.mAdapter;
        if (notificationListAdapter != null) {
            return notificationListAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        return null;
    }

    public final AppNotificationListViewModel getViewModel() {
        AppNotificationListViewModel appNotificationListViewModel = this.viewModel;
        if (appNotificationListViewModel != null) {
            return appNotificationListViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    @Override
    public void init(Bundle savedInstanceState) {
        setContentView(R.layout.message_notification_app_act);
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("packageName") : null;
        String str = stringExtra;
        if (str == null || str.length() == 0) {
            showToast("参数错误");
            finish();
            return;
        }
        initViewModel();
        getViewModel().setPackageName(stringExtra);
        ((Toolbar) _$_findCachedViewById(R.id.messageNotificationAppToolbar)).setNavigationIcon(R.drawable.nav_back_grey_selector);
        ((Toolbar) _$_findCachedViewById(R.id.messageNotificationAppToolbar)).setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                AppNotificationListActivity.m1051init$lambda0(this.f$0, view);
            }
        });
        TextView textView = (TextView) _$_findCachedViewById(R.id.messageNotificationAppTitleTv);
        String appName = ApplicationManager.getAppShortcut(stringExtra).getAppName();
        if (appName == null) {
            appName = "未知";
        }
        textView.setText(appName);
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.messageNotificationAppReadAllTv);
        Intrinsics.checkNotNullExpressionValue(textView2, "messageNotificationAppReadAllTv");
        ViewExtKt.onClick(textView2, new Function1<View, Unit>() {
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
                AppNotificationListActivity.this.getViewModel().readAll();
            }
        });
        ((RecyclerView) _$_findCachedViewById(R.id.messageNotificationAppRv)).setLayoutManager(new LinearLayoutManager(this));
        setMAdapter(new NotificationListAdapter(new ArrayList()));
        getMAdapter().setOnItemClickListener(new Function1<Integer, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i) {
                BaseMessage baseMessage = AppNotificationListActivity.this.getMAdapter().getData().get(i);
                if (baseMessage instanceof AppNotification) {
                    AppNotificationListActivity appNotificationListActivity = AppNotificationListActivity.this;
                    NotificationStateChangeReceiver.Companion companion = NotificationStateChangeReceiver.INSTANCE;
                    Long id = ((AppNotification) baseMessage).getId();
                    Intrinsics.checkNotNullExpressionValue(id, "baseMessage.id");
                    appNotificationListActivity.sendBroadcast(companion.createClickIntent(id.longValue()));
                }
            }
        });
        getMAdapter().setOnItemDeleteListener(new Function1<Integer, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i) {
                BaseMessage baseMessage = AppNotificationListActivity.this.getMAdapter().getData().get(i);
                if (baseMessage instanceof AppNotification) {
                    AppNotificationListActivity.this.getViewModel().deleteItem((AppNotification) baseMessage);
                    AppNotificationListActivity.this.getMAdapter().removeAt(i);
                }
            }
        });
        ((RecyclerView) _$_findCachedViewById(R.id.messageNotificationAppRv)).setAdapter(getMAdapter());
        getMAdapter().getLoadMoreModule().setOnLoadMoreListener(new OnLoadMoreListener() {
            @Override
            public final void onLoadMore() {
                AppNotificationListActivity.m1052init$lambda1(this.f$0);
            }
        });
        getMAdapter().getLoadMoreModule().setEnableLoadMoreIfNotFullPage(false);
    }

    @Override
    protected void onResume() {
        super.onResume();
        getViewModel().refresh();
    }

    public final void setMAdapter(NotificationListAdapter notificationListAdapter) {
        Intrinsics.checkNotNullParameter(notificationListAdapter, "<set-?>");
        this.mAdapter = notificationListAdapter;
    }

    public final void setViewModel(AppNotificationListViewModel appNotificationListViewModel) {
        Intrinsics.checkNotNullParameter(appNotificationListViewModel, "<set-?>");
        this.viewModel = appNotificationListViewModel;
    }

    @Override
    protected int statusBarColor() {
        return R.color.white;
    }
}
