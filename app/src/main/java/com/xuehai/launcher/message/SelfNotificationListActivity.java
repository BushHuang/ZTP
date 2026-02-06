package com.xuehai.launcher.message;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.common.data.entity.AppNotification;
import com.xuehai.launcher.common.data.entity.BaseMessage;
import com.xuehai.launcher.common.data.entity.MessageEntity;
import com.xuehai.launcher.common.widget.refresh.PullToRefreshView;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.data.util.ext.AppCompatActivityExtKt;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.message.adapter.NotificationListAdapter;
import com.xuehai.launcher.message.util.MessageDialogUtils;
import com.xuehai.launcher.message.util.MessageUtil;
import com.xuehai.launcher.message.vm.SelfNotificationListViewModel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0010H\u0002J\u0012\u0010\u0014\u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0014J\b\u0010\u0017\u001a\u00020\u0018H\u0014R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/xuehai/launcher/message/SelfNotificationListActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "mAdapter", "Lcom/xuehai/launcher/message/adapter/NotificationListAdapter;", "getMAdapter", "()Lcom/xuehai/launcher/message/adapter/NotificationListAdapter;", "setMAdapter", "(Lcom/xuehai/launcher/message/adapter/NotificationListAdapter;)V", "viewModel", "Lcom/xuehai/launcher/message/vm/SelfNotificationListViewModel;", "getViewModel", "()Lcom/xuehai/launcher/message/vm/SelfNotificationListViewModel;", "setViewModel", "(Lcom/xuehai/launcher/message/vm/SelfNotificationListViewModel;)V", "init", "", "savedInstanceState", "Landroid/os/Bundle;", "initViewModel", "onNewIntent", "intent", "Landroid/content/Intent;", "statusBarColor", "", "module-message_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SelfNotificationListActivity extends AbsActivity {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public NotificationListAdapter mAdapter;
    public SelfNotificationListViewModel viewModel;

    private static final void m1073init$lambda0(SelfNotificationListActivity selfNotificationListActivity, View view) {
        Intrinsics.checkNotNullParameter(selfNotificationListActivity, "this$0");
        selfNotificationListActivity.onBackPressed();
    }

    private static final void m1074init$lambda1(SelfNotificationListActivity selfNotificationListActivity) {
        Intrinsics.checkNotNullParameter(selfNotificationListActivity, "this$0");
        selfNotificationListActivity.getViewModel().loadMore();
    }

    private static final void m1075init$lambda2(SelfNotificationListActivity selfNotificationListActivity) {
        Intrinsics.checkNotNullParameter(selfNotificationListActivity, "this$0");
        selfNotificationListActivity.getViewModel().reqRemoteMessageList();
    }

    private final void initViewModel() {
        SelfNotificationListViewModel selfNotificationListViewModel = (SelfNotificationListViewModel) ViewModelFactoryKt.obtainViewModel(this, SelfNotificationListViewModel.class);
        SelfNotificationListActivity selfNotificationListActivity = this;
        selfNotificationListViewModel.getMessageList().observe(selfNotificationListActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                SelfNotificationListActivity.m1076initViewModel$lambda6$lambda3(this.f$0, (List) obj);
            }
        });
        selfNotificationListViewModel.getLoadMoreFinish().observe(selfNotificationListActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                SelfNotificationListActivity.m1077initViewModel$lambda6$lambda4(this.f$0, (Boolean) obj);
            }
        });
        selfNotificationListViewModel.getDataLoading().observe(selfNotificationListActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                SelfNotificationListActivity.m1078initViewModel$lambda6$lambda5(this.f$0, (Boolean) obj);
            }
        });
        setViewModel(selfNotificationListViewModel);
    }

    private static final void m1076initViewModel$lambda6$lambda3(SelfNotificationListActivity selfNotificationListActivity, List list) {
        Intrinsics.checkNotNullParameter(selfNotificationListActivity, "this$0");
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNullExpressionValue(list, "it");
        arrayList.addAll(list);
        selfNotificationListActivity.getMAdapter().setNewInstance(arrayList);
    }

    private static final void m1077initViewModel$lambda6$lambda4(SelfNotificationListActivity selfNotificationListActivity, Boolean bool) {
        Intrinsics.checkNotNullParameter(selfNotificationListActivity, "this$0");
        if (Intrinsics.areEqual((Object) true, (Object) bool)) {
            selfNotificationListActivity.getMAdapter().getLoadMoreModule().loadMoreComplete();
        } else {
            BaseLoadMoreModule.loadMoreEnd$default(selfNotificationListActivity.getMAdapter().getLoadMoreModule(), false, 1, null);
        }
    }

    private static final void m1078initViewModel$lambda6$lambda5(SelfNotificationListActivity selfNotificationListActivity, Boolean bool) {
        Intrinsics.checkNotNullParameter(selfNotificationListActivity, "this$0");
        ((PullToRefreshView) selfNotificationListActivity._$_findCachedViewById(R.id.messageNotificationSelfRefreshView)).setRefreshing(bool == null ? false : bool.booleanValue());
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

    public final SelfNotificationListViewModel getViewModel() {
        SelfNotificationListViewModel selfNotificationListViewModel = this.viewModel;
        if (selfNotificationListViewModel != null) {
            return selfNotificationListViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    @Override
    public void init(Bundle savedInstanceState) {
        setContentView(R.layout.message_notification_self_act);
        initViewModel();
        Toolbar toolbar = (Toolbar) _$_findCachedViewById(R.id.messageNotificationSelfToolbar);
        Intrinsics.checkNotNullExpressionValue(toolbar, "messageNotificationSelfToolbar");
        AppCompatActivityExtKt.setupActionBar(this, toolbar, new Function1<ActionBar, Unit>() {
            @Override
            public Unit invoke(ActionBar actionBar) {
                invoke2(actionBar);
                return Unit.INSTANCE;
            }

            public final void invoke2(ActionBar actionBar) {
                Intrinsics.checkNotNullParameter(actionBar, "$this$setupActionBar");
                actionBar.setDisplayShowTitleEnabled(false);
            }
        });
        ((Toolbar) _$_findCachedViewById(R.id.messageNotificationSelfToolbar)).setNavigationIcon(R.drawable.nav_back_grey_selector);
        ((Toolbar) _$_findCachedViewById(R.id.messageNotificationSelfToolbar)).setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                SelfNotificationListActivity.m1073init$lambda0(this.f$0, view);
            }
        });
        ((TextView) _$_findCachedViewById(R.id.messageNotificationSelfTitleTv)).setText("公告");
        TextView textView = (TextView) _$_findCachedViewById(R.id.messageNotificationSelfReadAllTv);
        Intrinsics.checkNotNullExpressionValue(textView, "messageNotificationSelfReadAllTv");
        ViewExtKt.onClick(textView, new Function1<View, Unit>() {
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
                SelfNotificationListActivity.this.getViewModel().readAll();
            }
        });
        ((RecyclerView) _$_findCachedViewById(R.id.messageNotificationSelfRv)).setLayoutManager(new LinearLayoutManager(this));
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

            public final void invoke(final int i) {
                BaseMessage baseMessage = SelfNotificationListActivity.this.getMAdapter().getData().get(i);
                if (baseMessage instanceof AppNotification) {
                    AppNotification appNotification = (AppNotification) baseMessage;
                    if (appNotification.isMessageRead()) {
                        return;
                    }
                    appNotification.setHasRead(1);
                    SelfNotificationListActivity.this.getMAdapter().notifyItemChanged(i);
                    SelfNotificationListActivity.this.getViewModel().setMessageHasRead(appNotification);
                    return;
                }
                if (baseMessage instanceof MessageEntity) {
                    MessageEntity messageEntity = (MessageEntity) baseMessage;
                    if (messageEntity.getType() != 4) {
                        MessageUtil.skipToDetailActivity$default(MessageUtil.INSTANCE, messageEntity, SelfNotificationListActivity.this, false, 4, null);
                    } else {
                        final SelfNotificationListActivity selfNotificationListActivity = SelfNotificationListActivity.this;
                        MessageDialogUtils.showAlertDialog(selfNotificationListActivity, messageEntity, new Function0<Unit>() {
                            {
                                super(0);
                            }

                            @Override
                            public Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            public final void invoke2() {
                                selfNotificationListActivity.getMAdapter().notifyItemChanged(i);
                            }
                        });
                    }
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
                BaseMessage baseMessage = SelfNotificationListActivity.this.getMAdapter().getData().get(i);
                if (baseMessage instanceof AppNotification) {
                    SelfNotificationListActivity.this.getViewModel().deleteItem((AppNotification) baseMessage);
                    SelfNotificationListActivity.this.getMAdapter().removeAt(i);
                }
            }
        });
        ((RecyclerView) _$_findCachedViewById(R.id.messageNotificationSelfRv)).setAdapter(getMAdapter());
        getMAdapter().getLoadMoreModule().setOnLoadMoreListener(new OnLoadMoreListener() {
            @Override
            public final void onLoadMore() {
                SelfNotificationListActivity.m1074init$lambda1(this.f$0);
            }
        });
        getMAdapter().getLoadMoreModule().setEnableLoadMoreIfNotFullPage(false);
        ((PullToRefreshView) _$_findCachedViewById(R.id.messageNotificationSelfRefreshView)).setOnRefreshListener(new PullToRefreshView.OnRefreshListener() {
            @Override
            public final void onRefresh() {
                SelfNotificationListActivity.m1075init$lambda2(this.f$0);
            }
        });
        getViewModel().reqRemoteMessageList();
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        try {
            Result.Companion companion = Result.INSTANCE;
            ((PullToRefreshView) _$_findCachedViewById(R.id.messageNotificationSelfRefreshView)).setRefreshing(true, true);
            Result.m1512constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void setMAdapter(NotificationListAdapter notificationListAdapter) {
        Intrinsics.checkNotNullParameter(notificationListAdapter, "<set-?>");
        this.mAdapter = notificationListAdapter;
    }

    public final void setViewModel(SelfNotificationListViewModel selfNotificationListViewModel) {
        Intrinsics.checkNotNullParameter(selfNotificationListViewModel, "<set-?>");
        this.viewModel = selfNotificationListViewModel;
    }

    @Override
    protected int statusBarColor() {
        return R.color.white;
    }
}
