package com.xuehai.launcher.message;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.common.data.entity.BaseMessage;
import com.xuehai.launcher.common.widget.UnusualStatusFragment;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.data.util.RippleUtil;
import com.xuehai.launcher.data.util.ext.AppCompatActivityExtKt;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.message.adapter.MessageAdapter;
import com.xuehai.launcher.message.util.MessageManager;
import com.xuehai.launcher.message.vm.MessageViewModel;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010&\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J\b\u0010)\u001a\u00020&H\u0002J\b\u0010*\u001a\u00020&H\u0014J\b\u0010+\u001a\u00020&H\u0014J\b\u0010,\u001a\u00020-H\u0014J \u0010.\u001a\u00020&2\u0016\u0010/\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u000101\u0012\u0004\u0012\u00020-\u0018\u000100H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u000eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u000eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R\u001a\u0010\u001f\u001a\u00020 X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u00062"}, d2 = {"Lcom/xuehai/launcher/message/MessageActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "appsAdapter", "Lcom/xuehai/launcher/message/adapter/MessageAdapter;", "getAppsAdapter", "()Lcom/xuehai/launcher/message/adapter/MessageAdapter;", "setAppsAdapter", "(Lcom/xuehai/launcher/message/adapter/MessageAdapter;)V", "format", "Ljava/text/SimpleDateFormat;", "getFormat", "()Ljava/text/SimpleDateFormat;", "messageSelfNoReadCountTv", "Landroid/widget/TextView;", "getMessageSelfNoReadCountTv", "()Landroid/widget/TextView;", "setMessageSelfNoReadCountTv", "(Landroid/widget/TextView;)V", "messageSelfNotificationContentTv", "getMessageSelfNotificationContentTv", "setMessageSelfNotificationContentTv", "messageSelfNotificationGroup", "Landroidx/constraintlayout/widget/Group;", "getMessageSelfNotificationGroup", "()Landroidx/constraintlayout/widget/Group;", "setMessageSelfNotificationGroup", "(Landroidx/constraintlayout/widget/Group;)V", "messageSelfNotificationTimeTv", "getMessageSelfNotificationTimeTv", "setMessageSelfNotificationTimeTv", "messageViewModel", "Lcom/xuehai/launcher/message/vm/MessageViewModel;", "getMessageViewModel", "()Lcom/xuehai/launcher/message/vm/MessageViewModel;", "setMessageViewModel", "(Lcom/xuehai/launcher/message/vm/MessageViewModel;)V", "init", "", "savedInstanceState", "Landroid/os/Bundle;", "initViewModel", "onDestroy", "onResume", "statusBarColor", "", "updateSelfNotification", "message", "", "Lcom/xuehai/launcher/common/data/entity/BaseMessage;", "module-message_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MessageActivity extends AbsActivity {
    public MessageAdapter appsAdapter;
    public TextView messageSelfNoReadCountTv;
    public TextView messageSelfNotificationContentTv;
    public Group messageSelfNotificationGroup;
    public TextView messageSelfNotificationTimeTv;
    public MessageViewModel messageViewModel;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private final SimpleDateFormat format = new SimpleDateFormat("yyyy/MM/dd");

    private static final void m1062init$lambda0(MessageActivity messageActivity, View view) {
        Intrinsics.checkNotNullParameter(messageActivity, "this$0");
        messageActivity.onBackPressed();
    }

    private final void initViewModel() {
        MessageViewModel messageViewModel = (MessageViewModel) ViewModelFactoryKt.obtainViewModel(this, MessageViewModel.class);
        MessageActivity messageActivity = this;
        messageViewModel.getAppsNotificationInfos().observe(messageActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                MessageActivity.m1063initViewModel$lambda4$lambda1(this.f$0, (List) obj);
            }
        });
        messageViewModel.getSelfNotificationInfo().observe(messageActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                MessageActivity.m1064initViewModel$lambda4$lambda2(this.f$0, (Map.Entry) obj);
            }
        });
        messageViewModel.getShowEmptyPage().observe(messageActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                MessageActivity.m1065initViewModel$lambda4$lambda3(this.f$0, (Boolean) obj);
            }
        });
        setMessageViewModel(messageViewModel);
    }

    private static final void m1063initViewModel$lambda4$lambda1(MessageActivity messageActivity, List list) {
        Intrinsics.checkNotNullParameter(messageActivity, "this$0");
        messageActivity.getAppsAdapter().setNewInstance(list);
    }

    private static final void m1064initViewModel$lambda4$lambda2(MessageActivity messageActivity, Map.Entry entry) {
        Intrinsics.checkNotNullParameter(messageActivity, "this$0");
        messageActivity.updateSelfNotification(entry);
    }

    private static final void m1065initViewModel$lambda4$lambda3(MessageActivity messageActivity, Boolean bool) {
        Intrinsics.checkNotNullParameter(messageActivity, "this$0");
        ((FrameLayout) messageActivity._$_findCachedViewById(R.id.messageFlEmptyPage)).setVisibility(Intrinsics.areEqual((Object) bool, (Object) true) ? 0 : 8);
    }

    private final void updateSelfNotification(Map.Entry<? extends BaseMessage, Integer> message) {
        BaseMessage key = message != null ? message.getKey() : null;
        if (key == null) {
            getMessageSelfNotificationGroup().setVisibility(8);
            getMessageSelfNoReadCountTv().setVisibility(8);
            return;
        }
        getMessageSelfNotificationGroup().setVisibility(0);
        getMessageSelfNotificationContentTv().setText(key.getMessageContent());
        getMessageSelfNotificationTimeTv().setText(this.format.format(new Date(key.getMessageReceiveTime())));
        if (message.getValue().intValue() == 0) {
            getMessageSelfNoReadCountTv().setVisibility(8);
        } else {
            getMessageSelfNoReadCountTv().setVisibility(0);
            getMessageSelfNoReadCountTv().setText(String.valueOf(message.getValue().intValue()));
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

    public final MessageAdapter getAppsAdapter() {
        MessageAdapter messageAdapter = this.appsAdapter;
        if (messageAdapter != null) {
            return messageAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appsAdapter");
        return null;
    }

    public final SimpleDateFormat getFormat() {
        return this.format;
    }

    public final TextView getMessageSelfNoReadCountTv() {
        TextView textView = this.messageSelfNoReadCountTv;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("messageSelfNoReadCountTv");
        return null;
    }

    public final TextView getMessageSelfNotificationContentTv() {
        TextView textView = this.messageSelfNotificationContentTv;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("messageSelfNotificationContentTv");
        return null;
    }

    public final Group getMessageSelfNotificationGroup() {
        Group group = this.messageSelfNotificationGroup;
        if (group != null) {
            return group;
        }
        Intrinsics.throwUninitializedPropertyAccessException("messageSelfNotificationGroup");
        return null;
    }

    public final TextView getMessageSelfNotificationTimeTv() {
        TextView textView = this.messageSelfNotificationTimeTv;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("messageSelfNotificationTimeTv");
        return null;
    }

    public final MessageViewModel getMessageViewModel() {
        MessageViewModel messageViewModel = this.messageViewModel;
        if (messageViewModel != null) {
            return messageViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("messageViewModel");
        return null;
    }

    @Override
    public void init(Bundle savedInstanceState) {
        setContentView(R.layout.message_act);
        Toolbar toolbar = (Toolbar) _$_findCachedViewById(R.id.messageToolbar);
        Intrinsics.checkNotNullExpressionValue(toolbar, "messageToolbar");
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
        ((Toolbar) _$_findCachedViewById(R.id.messageToolbar)).setNavigationIcon(R.drawable.nav_back_grey_selector);
        ((Toolbar) _$_findCachedViewById(R.id.messageToolbar)).setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MessageActivity.m1062init$lambda0(this.f$0, view);
            }
        });
        initViewModel();
        Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(R.id.messageFragmentEmptyPage);
        if (fragmentFindFragmentById == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.xuehai.launcher.common.widget.UnusualStatusFragment");
        }
        ((UnusualStatusFragment) fragmentFindFragmentById).setUi(new UnusualStatusFragment.UnusualStatus(Integer.valueOf(R.drawable.empty_nothing_img), "暂无通知", null, 4, null));
        LayoutInflater layoutInflater = getLayoutInflater();
        int i = R.layout.message_head_layout;
        ViewParent parent = ((RecyclerView) _$_findCachedViewById(R.id.messageAppNotificationRv)).getParent();
        if (parent == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
        }
        View viewInflate = layoutInflater.inflate(i, (ViewGroup) parent, false);
        View viewFindViewById = viewInflate.findViewById(R.id.messageSelfNotificationItem);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "header.findViewById(R.id…sageSelfNotificationItem)");
        ViewExtKt.onClick(viewFindViewById, new Function1<View, Unit>() {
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
                MessageActivity.this.startActivity(new Intent(MessageActivity.this, (Class<?>) SelfNotificationListActivity.class));
            }
        });
        RippleUtil.convertToRippleDrawable(viewFindViewById, R.color.ripple_color_white);
        View viewFindViewById2 = viewInflate.findViewById(R.id.messageSelfNotificationGroup);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "header.findViewById(R.id…ageSelfNotificationGroup)");
        setMessageSelfNotificationGroup((Group) viewFindViewById2);
        View viewFindViewById3 = viewInflate.findViewById(R.id.messageSelfNoReadCountTv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "header.findViewById(R.id.messageSelfNoReadCountTv)");
        setMessageSelfNoReadCountTv((TextView) viewFindViewById3);
        View viewFindViewById4 = viewInflate.findViewById(R.id.messageSelfNotificationContentTv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "header.findViewById(R.id…elfNotificationContentTv)");
        setMessageSelfNotificationContentTv((TextView) viewFindViewById4);
        View viewFindViewById5 = viewInflate.findViewById(R.id.messageSelfNotificationTimeTv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "header.findViewById(R.id…geSelfNotificationTimeTv)");
        setMessageSelfNotificationTimeTv((TextView) viewFindViewById5);
        FrameLayout frameLayout = (FrameLayout) _$_findCachedViewById(R.id.messageFlEmptyPage);
        Intrinsics.checkNotNullExpressionValue(frameLayout, "messageFlEmptyPage");
        ViewExtKt.onClick(frameLayout, new Function1<View, Unit>() {
            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
            }
        });
        ((RecyclerView) _$_findCachedViewById(R.id.messageAppNotificationRv)).setLayoutManager(new LinearLayoutManager(this));
        final MessageAdapter messageAdapter = new MessageAdapter(new ArrayList(), this.format);
        messageAdapter.setOnItemClick(new Function1<Integer, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i2) {
                Unit unit;
                String packageName = messageAdapter.getData().get(i2).getKey().getPackageName();
                if (packageName != null) {
                    AppNotificationListActivity.INSTANCE.skipToAppNotificationListActivity(this, packageName);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    this.showToast("应用信息有误");
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(viewInflate, "header");
        BaseQuickAdapter.setHeaderView$default(messageAdapter, viewInflate, 0, 0, 6, null);
        ((RecyclerView) _$_findCachedViewById(R.id.messageAppNotificationRv)).setAdapter(messageAdapter);
        setAppsAdapter(messageAdapter);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        MessageManager.INSTANCE.refreshRedPoint();
    }

    @Override
    protected void onResume() {
        super.onResume();
        getMessageViewModel().refreshCenterData();
    }

    public final void setAppsAdapter(MessageAdapter messageAdapter) {
        Intrinsics.checkNotNullParameter(messageAdapter, "<set-?>");
        this.appsAdapter = messageAdapter;
    }

    public final void setMessageSelfNoReadCountTv(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.messageSelfNoReadCountTv = textView;
    }

    public final void setMessageSelfNotificationContentTv(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.messageSelfNotificationContentTv = textView;
    }

    public final void setMessageSelfNotificationGroup(Group group) {
        Intrinsics.checkNotNullParameter(group, "<set-?>");
        this.messageSelfNotificationGroup = group;
    }

    public final void setMessageSelfNotificationTimeTv(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.messageSelfNotificationTimeTv = textView;
    }

    public final void setMessageViewModel(MessageViewModel messageViewModel) {
        Intrinsics.checkNotNullParameter(messageViewModel, "<set-?>");
        this.messageViewModel = messageViewModel;
    }

    @Override
    protected int statusBarColor() {
        return R.color.white;
    }
}
