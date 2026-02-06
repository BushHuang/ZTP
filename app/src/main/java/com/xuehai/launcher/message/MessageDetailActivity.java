package com.xuehai.launcher.message;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Observer;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.common.data.entity.MessageEntity;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.message.util.MessageManager;
import com.xuehai.launcher.message.vm.MessageDetailViewModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0012\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u0018\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0014R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/xuehai/launcher/message/MessageDetailActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "homeSkip", "", "getHomeSkip", "()Z", "setHomeSkip", "(Z)V", "messageViewModel", "Lcom/xuehai/launcher/message/vm/MessageDetailViewModel;", "getMessageViewModel", "()Lcom/xuehai/launcher/message/vm/MessageDetailViewModel;", "setMessageViewModel", "(Lcom/xuehai/launcher/message/vm/MessageDetailViewModel;)V", "finish", "", "init", "savedInstanceState", "Landroid/os/Bundle;", "initView", "message", "Lcom/xuehai/launcher/common/data/entity/MessageEntity;", "statusBarColor", "", "module-message_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MessageDetailActivity extends AbsActivity {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private boolean homeSkip;
    public MessageDetailViewModel messageViewModel;

    private static final void m1066init$lambda2$lambda1(MessageDetailActivity messageDetailActivity, MessageEntity messageEntity) {
        Intrinsics.checkNotNullParameter(messageDetailActivity, "this$0");
        if (messageEntity != null) {
            messageDetailActivity.initView(messageEntity, messageDetailActivity.getIntent().getBooleanExtra("homeSkip", false));
        }
    }

    private static final void m1067init$lambda3(MessageDetailActivity messageDetailActivity, View view) {
        Intrinsics.checkNotNullParameter(messageDetailActivity, "this$0");
        messageDetailActivity.onBackPressed();
    }

    private final void initView(MessageEntity message, boolean homeSkip) {
        this.homeSkip = homeSkip;
        MessageManager.INSTANCE.setReadStatus(message);
        if (homeSkip) {
            ((TextView) _$_findCachedViewById(R.id.messageDetailCloseTv)).setVisibility(0);
            ((Toolbar) _$_findCachedViewById(R.id.messageDetailToolbar)).setVisibility(8);
            ((TextView) _$_findCachedViewById(R.id.messageDetailCloseTv)).setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    MessageDetailActivity.m1068initView$lambda4(this.f$0, view);
                }
            });
        } else {
            ((TextView) _$_findCachedViewById(R.id.messageDetailTitle)).setText(message.getTitle());
        }
        if (getMessageViewModel().isImagePage(message)) {
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "supportFragmentManager.beginTransaction()");
            fragmentTransactionBeginTransaction.add(R.id.flContent, new MessageImageDetailFragment());
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction2 = getSupportFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction2, "supportFragmentManager.beginTransaction()");
        fragmentTransactionBeginTransaction2.add(R.id.flContent, new MessageWebDetailFragment());
        fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
    }

    private static final void m1068initView$lambda4(MessageDetailActivity messageDetailActivity, View view) {
        Intrinsics.checkNotNullParameter(messageDetailActivity, "this$0");
        messageDetailActivity.onBackPressed();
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
    public void finish() {
        if (this.homeSkip) {
            MessageManager.INSTANCE.clearMessageShow();
        }
        super.finish();
    }

    public final boolean getHomeSkip() {
        return this.homeSkip;
    }

    public final MessageDetailViewModel getMessageViewModel() {
        MessageDetailViewModel messageDetailViewModel = this.messageViewModel;
        if (messageDetailViewModel != null) {
            return messageDetailViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("messageViewModel");
        return null;
    }

    @Override
    public void init(Bundle savedInstanceState) {
        MessageDetailViewModel messageDetailViewModel = (MessageDetailViewModel) ViewModelFactoryKt.obtainViewModel(this, MessageDetailViewModel.class);
        messageDetailViewModel.getMessage().observe(this, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                MessageDetailActivity.m1066init$lambda2$lambda1(this.f$0, (MessageEntity) obj);
            }
        });
        setMessageViewModel(messageDetailViewModel);
        setContentView(R.layout.message_detail_act);
        getMessageViewModel().verifyIntent(getIntent().getStringExtra("messageid"));
        ((Toolbar) _$_findCachedViewById(R.id.messageDetailToolbar)).setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MessageDetailActivity.m1067init$lambda3(this.f$0, view);
            }
        });
    }

    public final void setHomeSkip(boolean z) {
        this.homeSkip = z;
    }

    public final void setMessageViewModel(MessageDetailViewModel messageDetailViewModel) {
        Intrinsics.checkNotNullParameter(messageDetailViewModel, "<set-?>");
        this.messageViewModel = messageDetailViewModel;
    }

    @Override
    protected int statusBarColor() {
        return R.color.white;
    }
}
