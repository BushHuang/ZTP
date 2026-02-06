package com.xh.module.taskrewardstu.modules.notification;

import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.xh.module.taskrewardstu.R;
import com.xh.response.libcommon.extension.ViewExtendKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u000b\u001a\u00020\fH\u0014J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\b\u0010\u0012\u001a\u00020\u0010H\u0016J\b\u0010\u0013\u001a\u00020\u000eH\u0016R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/notification/NotificationListActivity;", "Lcom/xh/module/taskrewardstu/modules/notification/BaseRefreshListActivity;", "Lcom/xh/module/taskrewardstu/modules/notification/NotificationListViewModel;", "Lcom/xh/module/taskrewardstu/modules/notification/NotificationDTO;", "()V", "backImage", "Landroid/widget/ImageView;", "getBackImage", "()Landroid/widget/ImageView;", "backImage$delegate", "Lkotlin/Lazy;", "createAdapter", "Lcom/xh/module/taskrewardstu/modules/notification/NotificationListAdapter;", "getLayoutResId", "", "initListener", "", "initView", "registerLiveData", "statusBarColor", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class NotificationListActivity extends BaseRefreshListActivity<NotificationListViewModel, NotificationDTO> {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    private final Lazy backImage = LazyKt.lazy(new Function0<ImageView>() {
        {
            super(0);
        }

        @Override
        public final ImageView invoke() {
            return (ImageView) this.this$0.findViewById(R.id.back);
        }
    });

    private final ImageView getBackImage() {
        Object value = this.backImage.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-backImage>(...)");
        return (ImageView) value;
    }

    private static final void m101registerLiveData$lambda0(NotificationListActivity notificationListActivity, NotificationResp notificationResp) {
        Intrinsics.checkNotNullParameter(notificationListActivity, "this$0");
        notificationListActivity.refreshComplete(notificationResp.getContent());
    }

    private static final void m102registerLiveData$lambda1(NotificationListActivity notificationListActivity, Throwable th) {
        Intrinsics.checkNotNullParameter(notificationListActivity, "this$0");
        Intrinsics.checkNotNullExpressionValue(th, "it");
        notificationListActivity.refreshError(th);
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
    protected BaseQuickAdapter<NotificationDTO, BaseViewHolder> createAdapter() {
        return new NotificationListAdapter();
    }

    @Override
    public int getLayoutResId() {
        return R.layout.taskrewardstu_activity_notification_list;
    }

    @Override
    public void initListener() {
        super.initListener();
        ViewExtendKt.shakeClickNoMsg(getBackImage(), new Function1<View, Unit>() {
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
                NotificationListActivity.this.finish();
            }
        });
        setOnRefreshListener(new Function1<Integer, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i) {
                ((NotificationListViewModel) NotificationListActivity.this.getMViewModel()).getList(i);
            }
        });
    }

    @Override
    public void initView() {
        super.initView();
        getRecyclerView().setLayoutManager(new LinearLayoutManager(getContext()));
        setLoadMoreEnable(true);
    }

    @Override
    public void registerLiveData() {
        super.registerLiveData();
        NotificationListActivity notificationListActivity = this;
        ((NotificationListViewModel) getMViewModel()).getNotificationList().observe(notificationListActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                NotificationListActivity.m101registerLiveData$lambda0(this.f$0, (NotificationResp) obj);
            }
        });
        ((NotificationListViewModel) getMViewModel()).getErrorLiveData().observe(notificationListActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                NotificationListActivity.m102registerLiveData$lambda1(this.f$0, (Throwable) obj);
            }
        });
    }

    @Override
    public int statusBarColor() {
        return Color.parseColor("#ffffff");
    }
}
