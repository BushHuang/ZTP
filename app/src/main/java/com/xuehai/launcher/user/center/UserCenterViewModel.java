package com.xuehai.launcher.user.center;

import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.FlowLiveDataConversions;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.base.AbsViewModel;
import com.xuehai.launcher.common.config.ClientConfig;
import com.xuehai.launcher.common.data.entity.Account;
import com.xuehai.launcher.common.data.entity.UserCenterConfig;
import com.xuehai.launcher.common.device.DeviceSupportCompat;
import com.xuehai.launcher.common.event.EventObject;
import com.xuehai.launcher.common.model.AppLockModel;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.CountDown;
import com.xuehai.launcher.data.CountDownConfig;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.bury.BuryDetail;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.ext.SingleLiveEvent;
import com.xuehai.launcher.data.util.plugins.rx.MyLogoutObserver;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import com.xuehai.launcher.router.Postcard;
import com.xuehai.launcher.router.ZRouter;
import com.xuehai.launcher.user.R;
import com.xuehai.launcher.user.center.qrcode.MyQrcodeActivity;
import com.xuehai.launcher.user.data.AccountRepository;
import com.xuehai.launcher.user.utils.UserCenterItem;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\u0018\u0000 X2\u00020\u0001:\u0001XB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u00105\u001a\u000206H\u0002J*\u00107\u001a\u0002082\u0016\u00109\u001a\u0012\u0012\u0004\u0012\u00020\n0:j\b\u0012\u0004\u0012\u00020\n`;2\b\u0010<\u001a\u0004\u0018\u00010\nH\u0002J\u0012\u0010=\u001a\u0004\u0018\u00010\n2\u0006\u0010>\u001a\u00020?H\u0002J\b\u0010@\u001a\u000206H\u0002J\u0010\u0010A\u001a\u0002062\u0006\u0010>\u001a\u00020?H\u0002J\u0010\u0010B\u001a\u0002062\u0006\u0010>\u001a\u00020?H\u0002J\u0010\u0010C\u001a\u0002062\u0006\u0010>\u001a\u00020?H\u0002J\b\u0010D\u001a\u00020\nH\u0002J\n\u0010E\u001a\u0004\u0018\u000106H\u0002J\b\u0010F\u001a\u000208H\u0002J\u0006\u0010G\u001a\u000208J\u0010\u0010H\u001a\u0002082\u0006\u0010>\u001a\u00020?H\u0002J\u0006\u0010I\u001a\u000208J\b\u0010J\u001a\u000206H\u0002J\b\u0010K\u001a\u000206H\u0002J\b\u0010L\u001a\u000206H\u0002J\u0016\u0010M\u001a\u0002082\u0006\u0010N\u001a\u00020\u00192\u0006\u0010O\u001a\u00020\u0019J\b\u0010P\u001a\u000206H\u0002J\u0010\u0010Q\u001a\u0002062\u0006\u0010>\u001a\u00020?H\u0002J\n\u0010R\u001a\u0004\u0018\u000106H\u0002J\u000e\u0010S\u001a\u0002082\u0006\u0010T\u001a\u00020\u0015J\u000e\u0010U\u001a\u0002082\u0006\u0010T\u001a\u00020\u0015J\b\u0010V\u001a\u000206H\u0002J\n\u0010'\u001a\u0004\u0018\u00010\nH\u0002J\n\u0010W\u001a\u0004\u0018\u00010\nH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00150\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\fR\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00150\b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\fR\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00150\b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\fR\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\fR\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00190\b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\fR\u001c\u0010'\u001a\u0004\u0018\u00010(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00150\b¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\fR\u001c\u0010/\u001a\u0004\u0018\u000100X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104¨\u0006Y"}, d2 = {"Lcom/xuehai/launcher/user/center/UserCenterViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "accountRepository", "Lcom/xuehai/launcher/user/data/AccountRepository;", "contentItemsData", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/xuehai/launcher/user/utils/UserCenterItem;", "getContentItemsData", "()Landroidx/lifecycle/MutableLiveData;", "countDowns", "", "Lcom/xuehai/launcher/data/CountDown;", "getCountDowns", "()Ljava/util/List;", "setCountDowns", "(Ljava/util/List;)V", "dismissDialogEvent", "", "getDismissDialogEvent", "messageRedCount", "Landroidx/lifecycle/LiveData;", "", "getMessageRedCount", "()Landroidx/lifecycle/LiveData;", "showErrorToDialogEvent", "getShowErrorToDialogEvent", "showUnBindPhone", "getShowUnBindPhone", "showUnBindWeChat", "getShowUnBindWeChat", "showUpdateContentDialogEvent", "", "getShowUpdateContentDialogEvent", "themeData", "getThemeData", "userGrowthRecord", "Lcom/xuehai/launcher/common/data/entity/UserCenterConfig$ArchiveBean;", "getUserGrowthRecord", "()Lcom/xuehai/launcher/common/data/entity/UserCenterConfig$ArchiveBean;", "setUserGrowthRecord", "(Lcom/xuehai/launcher/common/data/entity/UserCenterConfig$ArchiveBean;)V", "userNicknameAndRole", "getUserNicknameAndRole", "userNoticeContent", "Lcom/xuehai/launcher/common/data/entity/UserCenterConfig$NoteBean;", "getUserNoticeContent", "()Lcom/xuehai/launcher/common/data/entity/UserCenterConfig$NoteBean;", "setUserNoticeContent", "(Lcom/xuehai/launcher/common/data/entity/UserCenterConfig$NoteBean;)V", "aboutUs", "Lcom/xuehai/launcher/user/utils/UserCenterItem$DataItem;", "add", "", "list", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "item", "appLock", "account", "Lcom/xuehai/launcher/common/data/entity/Account;", "applicationList", "bindEduCloud", "bindPhone", "bindWeChat", "dayWorkItem", "examCountDown", "loadContentItem", "loadData", "loadStudentItems", "logout", "modifyPassword", "myQrcode", "oauthModifyPassword", "onActivityResult", "requestCode", "resultCode", "remoteAssist", "replenishMessage", "systemUpdate", "unBindPhone", "password", "unBindWeChat", "updateContent", "userNotice", "Companion", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UserCenterViewModel extends AbsAndroidViewModel {
    private static final int CHANGE_PHONE_CODE = 1003;
    private static final int EMPTY_ITEM_HEIGHT = 16;
    private static final int WE_CHAT_BIND_CODE = 1002;
    private final AccountRepository accountRepository;
    private final MutableLiveData<List<UserCenterItem>> contentItemsData;
    private List<CountDown> countDowns;
    private final MutableLiveData<String> dismissDialogEvent;
    private final LiveData<Integer> messageRedCount;
    private final MutableLiveData<String> showErrorToDialogEvent;
    private final MutableLiveData<String> showUnBindPhone;
    private final MutableLiveData<String> showUnBindWeChat;
    private final MutableLiveData<Object> showUpdateContentDialogEvent;
    private final MutableLiveData<Integer> themeData;
    private UserCenterConfig.ArchiveBean userGrowthRecord;
    private final MutableLiveData<String> userNicknameAndRole;
    private UserCenterConfig.NoteBean userNoticeContent;

    public UserCenterViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.accountRepository = new AccountRepository();
        this.messageRedCount = FlowLiveDataConversions.asLiveData$default(ModelFactory.getMessageModel().getMessageRedCount(), (CoroutineContext) null, 0L, 3, (Object) null);
        this.contentItemsData = new MutableLiveData<>();
        this.showUnBindPhone = new MutableLiveData<>();
        this.showUnBindWeChat = new MutableLiveData<>();
        this.dismissDialogEvent = new MutableLiveData<>();
        this.showErrorToDialogEvent = new MutableLiveData<>();
        this.userNicknameAndRole = new MutableLiveData<>();
        this.themeData = new MutableLiveData<>();
        this.showUpdateContentDialogEvent = new MutableLiveData<>();
        this.countDowns = new ArrayList();
    }

    private final UserCenterItem.DataItem aboutUs() {
        return new UserCenterItem.DataItem(R.string.title_about_us, R.mipmap.ic_about, null, new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                UserCenterViewModel.m1225aboutUs$lambda33(this.f$0, view);
            }
        }, 4, null);
    }

    private static final void m1225aboutUs$lambda33(UserCenterViewModel userCenterViewModel, View view) {
        Intrinsics.checkNotNullParameter(userCenterViewModel, "this$0");
        BuryDetail.onClick("10020");
        LiveDataExtKt.set(userCenterViewModel.getPostcard(), ZRouter.build$default(AboutActivity.class, null, 2, null));
    }

    private final void add(ArrayList<UserCenterItem> list, UserCenterItem item) {
        if (item != null) {
            list.add(item);
        }
    }

    private final UserCenterItem appLock(final Account account) {
        if (ModelFactory.getSystemModel().getSysAuthority().isAppLockEnable()) {
            return new UserCenterItem.DataItem(R.string.title_app_lock, R.mipmap.app_lock_icon, null, new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    UserCenterViewModel.m1226appLock$lambda25(account, this, view);
                }
            }, 4, null);
        }
        MyLog.i("[Lc]::", "当前版本不支持应用锁!!!");
        return null;
    }

    private static final void m1226appLock$lambda25(Account account, UserCenterViewModel userCenterViewModel, View view) {
        Intrinsics.checkNotNullParameter(account, "$account");
        Intrinsics.checkNotNullParameter(userCenterViewModel, "this$0");
        if (!account.checkCompleted()) {
            BuryDetail.isNeedComplementedUserInfo(1);
            LiveDataExtKt.set(userCenterViewModel.getShowMessage(), "请先补全信息");
            return;
        }
        BuryDetail.isNeedComplementedUserInfo(0);
        AppLockModel appLockModel = ModelFactory.getAppLockModel();
        if (!appLockModel.isHadAppLock()) {
            BuryDetail.onClick("10055");
            LiveDataExtKt.set(userCenterViewModel.getPostcard(), ZRouter.build("/application/applock/verifyUser"));
            return;
        }
        if (appLockModel.getVerifyContinuousFailNum() >= 3) {
            Bundle bundle = new Bundle();
            bundle.putInt("verify_type", 1);
            SingleLiveEvent<Postcard> postcard = userCenterViewModel.getPostcard();
            Postcard postcardBuild = ZRouter.build("/application/applock/verifyUser");
            postcardBuild.setExtras(bundle);
            LiveDataExtKt.set(postcard, postcardBuild);
            return;
        }
        BuryDetail.onClick("10051");
        Bundle bundle2 = new Bundle();
        bundle2.putInt("type", 2);
        SingleLiveEvent<Postcard> postcard2 = userCenterViewModel.getPostcard();
        Postcard postcardBuild2 = ZRouter.build("/application/applock/password");
        postcardBuild2.setExtras(bundle2);
        LiveDataExtKt.set(postcard2, postcardBuild2);
    }

    private final UserCenterItem.DataItem applicationList() {
        return new UserCenterItem.DataItem(R.string.title_application, R.mipmap.ic_application, null, new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                UserCenterViewModel.m1227applicationList$lambda30(this.f$0, view);
            }
        }, 4, null);
    }

    private static final void m1227applicationList$lambda30(UserCenterViewModel userCenterViewModel, View view) {
        Intrinsics.checkNotNullParameter(userCenterViewModel, "this$0");
        BuryDetail.onClick("10019");
        LiveDataExtKt.set(userCenterViewModel.getPostcard(), ZRouter.build("/user/app"));
    }

    private final UserCenterItem.DataItem bindEduCloud(final Account account) {
        UserCenterItem.DataItem dataItem = new UserCenterItem.DataItem(R.string.user_bind_edu_cloud, R.mipmap.ic_user_zjh, null, null, 12, null);
        if (Intrinsics.areEqual((Object) account.getWeChatVerified(), (Object) true)) {
            String weChatNickname = account.getWeChatNickname();
            if (weChatNickname == null) {
                weChatNickname = "";
            }
            dataItem.setStatusStr(weChatNickname);
            dataItem.setArrowEnable(true);
            dataItem.setClick(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    UserCenterViewModel.m1228bindEduCloud$lambda14(this.f$0, account, view);
                }
            });
        } else {
            dataItem.setClick(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    UserCenterViewModel.m1229bindEduCloud$lambda16(this.f$0, view);
                }
            });
        }
        return dataItem;
    }

    private static final void m1228bindEduCloud$lambda14(UserCenterViewModel userCenterViewModel, Account account, View view) {
        Intrinsics.checkNotNullParameter(userCenterViewModel, "this$0");
        Intrinsics.checkNotNullParameter(account, "$account");
        MutableLiveData<String> mutableLiveData = userCenterViewModel.showUnBindWeChat;
        String weChatNickname = account.getWeChatNickname();
        if (weChatNickname == null) {
            weChatNickname = "";
        }
        mutableLiveData.postValue(weChatNickname);
    }

    private static final void m1229bindEduCloud$lambda16(UserCenterViewModel userCenterViewModel, View view) {
        Intrinsics.checkNotNullParameter(userCenterViewModel, "this$0");
        SingleLiveEvent<Postcard> postcard = userCenterViewModel.getPostcard();
        Postcard postcardBuild = ZRouter.build("/user/center/bind/WeChat");
        postcardBuild.setRequestCode(1002);
        LiveDataExtKt.set(postcard, postcardBuild);
    }

    private final UserCenterItem.DataItem bindPhone(final Account account) {
        UserCenterItem.DataItem dataItem = new UserCenterItem.DataItem(R.string.user_bind_phone, R.mipmap.phone_icon, null, null, 12, null);
        if (account.checkCompleted()) {
            dataItem.setArrowEnable(true);
            String phone = account.getPhone();
            Intrinsics.checkNotNullExpressionValue(phone, "account.phone");
            dataItem.setStatusStr(phone);
            dataItem.setClick(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    UserCenterViewModel.m1231bindPhone$lambda7(this.f$0, account, view);
                }
            });
        } else {
            dataItem.setClick(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    UserCenterViewModel.m1230bindPhone$lambda10(this.f$0, view);
                }
            });
        }
        return dataItem;
    }

    private static final void m1230bindPhone$lambda10(UserCenterViewModel userCenterViewModel, View view) {
        Intrinsics.checkNotNullParameter(userCenterViewModel, "this$0");
        SingleLiveEvent<Postcard> postcard = userCenterViewModel.getPostcard();
        Postcard postcardBuild = ZRouter.build("/library/user/info/replenish");
        Bundle bundle = new Bundle();
        bundle.putBoolean("statusIsLogin", true);
        postcardBuild.setExtras(bundle);
        LiveDataExtKt.set(postcard, postcardBuild);
    }

    private static final void m1231bindPhone$lambda7(UserCenterViewModel userCenterViewModel, Account account, View view) {
        Intrinsics.checkNotNullParameter(userCenterViewModel, "this$0");
        Intrinsics.checkNotNullParameter(account, "$account");
        userCenterViewModel.showUnBindPhone.postValue(account.getPhone());
    }

    private final UserCenterItem.DataItem bindWeChat(final Account account) {
        UserCenterItem.DataItem dataItem = new UserCenterItem.DataItem(R.string.user_bind_wechat, R.mipmap.wechat_icon, null, null, 12, null);
        if (Intrinsics.areEqual((Object) account.getWeChatVerified(), (Object) true)) {
            String weChatNickname = account.getWeChatNickname();
            if (weChatNickname == null) {
                weChatNickname = "";
            }
            dataItem.setStatusStr(weChatNickname);
            dataItem.setArrowEnable(true);
            dataItem.setClick(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    UserCenterViewModel.m1232bindWeChat$lambda11(this.f$0, account, view);
                }
            });
        } else {
            dataItem.setClick(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    UserCenterViewModel.m1233bindWeChat$lambda13(this.f$0, view);
                }
            });
        }
        return dataItem;
    }

    private static final void m1232bindWeChat$lambda11(UserCenterViewModel userCenterViewModel, Account account, View view) {
        Intrinsics.checkNotNullParameter(userCenterViewModel, "this$0");
        Intrinsics.checkNotNullParameter(account, "$account");
        MutableLiveData<String> mutableLiveData = userCenterViewModel.showUnBindWeChat;
        String weChatNickname = account.getWeChatNickname();
        if (weChatNickname == null) {
            weChatNickname = "";
        }
        mutableLiveData.postValue(weChatNickname);
    }

    private static final void m1233bindWeChat$lambda13(UserCenterViewModel userCenterViewModel, View view) {
        Intrinsics.checkNotNullParameter(userCenterViewModel, "this$0");
        SingleLiveEvent<Postcard> postcard = userCenterViewModel.getPostcard();
        Postcard postcardBuild = ZRouter.build("/user/center/bind/WeChat");
        postcardBuild.setRequestCode(1002);
        LiveDataExtKt.set(postcard, postcardBuild);
    }

    private final UserCenterItem dayWorkItem() {
        return new UserCenterItem.DataItem(R.string.title_day_work, R.mipmap.ic_32_day_work, null, new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                UserCenterViewModel.m1234dayWorkItem$lambda28(this.f$0, view);
            }
        }, 4, null);
    }

    private static final void m1234dayWorkItem$lambda28(UserCenterViewModel userCenterViewModel, View view) {
        Intrinsics.checkNotNullParameter(userCenterViewModel, "this$0");
        BuryDetail.onClick("10025");
        LiveDataExtKt.set(userCenterViewModel.getPostcard(), ZRouter.build("/user/center/dayWordsHistory"));
    }

    private final UserCenterItem.DataItem examCountDown() {
        List<CountDown> list = this.countDowns;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((CountDown) obj).isEnabled()) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new UserCenterItem.DataItem(R.string.title_count_down, R.mipmap.ic_32_countdown, null, new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                UserCenterViewModel.m1235examCountDown$lambda19(this.f$0, view);
            }
        }, 4, null);
    }

    private static final void m1235examCountDown$lambda19(UserCenterViewModel userCenterViewModel, View view) {
        Intrinsics.checkNotNullParameter(userCenterViewModel, "this$0");
        LiveDataExtKt.set(userCenterViewModel.getPostcard(), ZRouter.build("/user/count/down"));
    }

    private final void loadContentItem() {
        loadStudentItems(SessionData.reloadAccountInfo());
    }

    private final void loadStudentItems(Account account) {
        ArrayList<UserCenterItem> arrayList = new ArrayList<>();
        add(arrayList, myQrcode());
        if (account.isOauthUserCenter()) {
            add(arrayList, oauthModifyPassword());
        } else {
            add(arrayList, replenishMessage(account));
            add(arrayList, modifyPassword());
        }
        add(arrayList, examCountDown());
        add(arrayList, userGrowthRecord());
        add(arrayList, new UserCenterItem.EmptyItem(16));
        if (!account.isOauthUserCenter()) {
            add(arrayList, appLock(account));
        }
        add(arrayList, dayWorkItem());
        add(arrayList, remoteAssist());
        add(arrayList, new UserCenterItem.EmptyItem(16));
        add(arrayList, applicationList());
        add(arrayList, systemUpdate());
        add(arrayList, new UserCenterItem.EmptyItem(16));
        add(arrayList, userNotice());
        add(arrayList, aboutUs());
        add(arrayList, updateContent());
        LiveDataExtKt.set(this.contentItemsData, arrayList);
    }

    private static final void m1243logout$lambda36(UserCenterViewModel userCenterViewModel) {
        Intrinsics.checkNotNullParameter(userCenterViewModel, "this$0");
        AbsViewModel.hideProgress$default(userCenterViewModel, 0L, 1, null);
        LiveDataExtKt.action(userCenterViewModel.getFinish());
    }

    private static final void m1244logout$lambda37(UserCenterViewModel userCenterViewModel) {
        Intrinsics.checkNotNullParameter(userCenterViewModel, "this$0");
        AbsViewModel.hideProgress$default(userCenterViewModel, 0L, 1, null);
    }

    private final UserCenterItem.DataItem modifyPassword() {
        return new UserCenterItem.DataItem(R.string.title_modify_pwd, R.mipmap.ic_password, null, new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                UserCenterViewModel.m1245modifyPassword$lambda17(this.f$0, view);
            }
        }, 4, null);
    }

    private static final void m1245modifyPassword$lambda17(UserCenterViewModel userCenterViewModel, View view) {
        Intrinsics.checkNotNullParameter(userCenterViewModel, "this$0");
        BuryDetail.onClick("10018");
        LiveDataExtKt.set(userCenterViewModel.getPostcard(), ZRouter.build("/user/password/modify"));
    }

    private final UserCenterItem.DataItem myQrcode() {
        return new UserCenterItem.DataItem(R.string.title_my_qrcode, R.drawable.ic_32_cq, null, new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                UserCenterViewModel.m1246myQrcode$lambda0(this.f$0, view);
            }
        }, 4, null);
    }

    private static final void m1246myQrcode$lambda0(UserCenterViewModel userCenterViewModel, View view) {
        Intrinsics.checkNotNullParameter(userCenterViewModel, "this$0");
        BuryDetail.onClick("10018");
        LiveDataExtKt.set(userCenterViewModel.getPostcard(), ZRouter.build$default(MyQrcodeActivity.class, null, 2, null));
    }

    private final UserCenterItem.DataItem oauthModifyPassword() {
        return new UserCenterItem.DataItem(R.string.title_oauth_modify_pwd, R.mipmap.ic_password, null, new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                UserCenterViewModel.m1247oauthModifyPassword$lambda3(view);
            }
        }, 4, null);
    }

    private static final void m1247oauthModifyPassword$lambda3(View view) {
        Postcard postcardBuild = ZRouter.build("/ty/webview");
        Bundle bundle = new Bundle();
        bundle.putInt("source", 2);
        postcardBuild.setExtras(bundle);
        Postcard.navigate$default(postcardBuild, null, 0, null, 7, null);
    }

    private final UserCenterItem.DataItem remoteAssist() {
        return new UserCenterItem.DataItem(R.string.title_remote_assist, R.mipmap.remote_assist_icon, null, new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                UserCenterViewModel.m1248remoteAssist$lambda29(this.f$0, view);
            }
        }, 4, null);
    }

    private static final void m1248remoteAssist$lambda29(UserCenterViewModel userCenterViewModel, View view) {
        Intrinsics.checkNotNullParameter(userCenterViewModel, "this$0");
        BuryDetail.onClick("10022");
        LiveDataExtKt.set(userCenterViewModel.getPostcard(), ZRouter.build("/app/assist"));
    }

    private final UserCenterItem.DataItem replenishMessage(Account account) {
        UserCenterItem.DataItem dataItem = new UserCenterItem.DataItem(R.string.title_security_question, R.mipmap.ic_replenish, null, null, 12, null);
        if (account.checkCompleted()) {
            dataItem.setArrowEnable(false);
            dataItem.setStatusStr("信息已完善");
        } else {
            dataItem.setClick(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    UserCenterViewModel.m1249replenishMessage$lambda6(this.f$0, view);
                }
            });
        }
        return dataItem;
    }

    private static final void m1249replenishMessage$lambda6(UserCenterViewModel userCenterViewModel, View view) {
        Intrinsics.checkNotNullParameter(userCenterViewModel, "this$0");
        BuryDetail.INSTANCE.userCenterClickComplementedUserInfo(false);
        SingleLiveEvent<Postcard> postcard = userCenterViewModel.getPostcard();
        Postcard postcardBuild = ZRouter.build("/user/info/security");
        Bundle bundle = new Bundle();
        bundle.putBoolean("modifyPassword", false);
        bundle.putBoolean("statusIsLogin", true);
        postcardBuild.setExtras(bundle);
        LiveDataExtKt.set(postcard, postcardBuild);
    }

    private final UserCenterItem.DataItem systemUpdate() {
        if (DeviceSupportCompat.INSTANCE.isHuaWeiSupportDevice() || DeviceSupportCompat.INSTANCE.isHuaWeiHEMSupportDevice()) {
            return new UserCenterItem.DataItem(R.string.title_system_update, R.mipmap.ic_system_update, null, new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    UserCenterViewModel.m1250systemUpdate$lambda32(this.f$0, view);
                }
            }, 4, null);
        }
        return null;
    }

    private static final void m1250systemUpdate$lambda32(UserCenterViewModel userCenterViewModel, View view) {
        Intrinsics.checkNotNullParameter(userCenterViewModel, "this$0");
        try {
            Application application = userCenterViewModel.getApplication();
            Intent intent = new Intent();
            intent.setClassName("com.huawei.android.hwouc", "com.huawei.android.hwouc.ui.activities.MainEntranceActivity");
            intent.setFlags(268435456);
            application.startActivity(intent);
        } catch (Exception e) {
            MyLog.w("[Lc]::Debug", "跳转系统更新错误，原因:\n" + e);
        }
    }

    private static final void m1251unBindPhone$lambda38(UserCenterViewModel userCenterViewModel) {
        Intrinsics.checkNotNullParameter(userCenterViewModel, "this$0");
        AbsViewModel.hideProgress$default(userCenterViewModel, 0L, 1, null);
    }

    private static final void m1252unBindWeChat$lambda39(UserCenterViewModel userCenterViewModel) {
        Intrinsics.checkNotNullParameter(userCenterViewModel, "this$0");
        AbsViewModel.hideProgress$default(userCenterViewModel, 0L, 1, null);
    }

    private final UserCenterItem.DataItem updateContent() {
        return new UserCenterItem.DataItem(R.string.title_update_content, R.mipmap.ic_update_icon, null, new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                UserCenterViewModel.m1253updateContent$lambda34(this.f$0, view);
            }
        }, 4, null);
    }

    private static final void m1253updateContent$lambda34(UserCenterViewModel userCenterViewModel, View view) {
        Intrinsics.checkNotNullParameter(userCenterViewModel, "this$0");
        BuryDetail.onClick("10062");
        userCenterViewModel.showUpdateContentDialogEvent.postValue(1);
    }

    private final UserCenterItem userGrowthRecord() {
        final UserCenterConfig.ArchiveBean archiveBean = this.userGrowthRecord;
        if (archiveBean != null && archiveBean.isShow()) {
            return new UserCenterItem.DataItem(R.string.user_growth_record, R.mipmap.ic_file, null, new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    UserCenterViewModel.m1254userGrowthRecord$lambda22(archiveBean, this, view);
                }
            }, 4, null);
        }
        return null;
    }

    private static final void m1254userGrowthRecord$lambda22(UserCenterConfig.ArchiveBean archiveBean, UserCenterViewModel userCenterViewModel, View view) {
        Intrinsics.checkNotNullParameter(userCenterViewModel, "this$0");
        if (archiveBean.getArchivesUrl() == null) {
            LiveDataExtKt.set(userCenterViewModel.getShowMessage(), "成长档案信息有误");
            return;
        }
        SingleLiveEvent<Postcard> postcard = userCenterViewModel.getPostcard();
        Postcard postcardBuild = ZRouter.build("/user/center/growthRecord");
        Bundle bundle = new Bundle();
        bundle.putString("url", archiveBean.getArchivesUrl());
        postcardBuild.setExtras(bundle);
        LiveDataExtKt.set(postcard, postcardBuild);
    }

    private final UserCenterItem userNotice() {
        final UserCenterConfig.NoteBean noteBean = this.userNoticeContent;
        if (noteBean == null || ClientConfig.is2C()) {
            return null;
        }
        return new UserCenterItem.DataItem(R.string.title_user_need_know, R.mipmap.ic_notice, null, new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                UserCenterViewModel.m1255userNotice$lambda27(noteBean, this, view);
            }
        }, 4, null);
    }

    private static final void m1255userNotice$lambda27(UserCenterConfig.NoteBean noteBean, UserCenterViewModel userCenterViewModel, View view) {
        Intrinsics.checkNotNullParameter(noteBean, "$userNotice");
        Intrinsics.checkNotNullParameter(userCenterViewModel, "this$0");
        String content = noteBean.getContent();
        String str = content;
        if (str == null || str.length() == 0) {
            LiveDataExtKt.set(userCenterViewModel.getShowMessage(), "用户须知内容错误");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("content", content);
        SingleLiveEvent<Postcard> postcard = userCenterViewModel.getPostcard();
        Postcard postcardBuild = ZRouter.build("/user/direction");
        postcardBuild.setExtras(bundle);
        LiveDataExtKt.set(postcard, postcardBuild);
    }

    public final MutableLiveData<List<UserCenterItem>> getContentItemsData() {
        return this.contentItemsData;
    }

    public final List<CountDown> getCountDowns() {
        return this.countDowns;
    }

    public final MutableLiveData<String> getDismissDialogEvent() {
        return this.dismissDialogEvent;
    }

    public final LiveData<Integer> getMessageRedCount() {
        return this.messageRedCount;
    }

    public final MutableLiveData<String> getShowErrorToDialogEvent() {
        return this.showErrorToDialogEvent;
    }

    public final MutableLiveData<String> getShowUnBindPhone() {
        return this.showUnBindPhone;
    }

    public final MutableLiveData<String> getShowUnBindWeChat() {
        return this.showUnBindWeChat;
    }

    public final MutableLiveData<Object> getShowUpdateContentDialogEvent() {
        return this.showUpdateContentDialogEvent;
    }

    public final MutableLiveData<Integer> getThemeData() {
        return this.themeData;
    }

    public final UserCenterConfig.ArchiveBean getUserGrowthRecord() {
        return this.userGrowthRecord;
    }

    public final MutableLiveData<String> getUserNicknameAndRole() {
        return this.userNicknameAndRole;
    }

    public final UserCenterConfig.NoteBean getUserNoticeContent() {
        return this.userNoticeContent;
    }

    public final void loadData() {
        loadContentItem();
        LiveDataExtKt.set(this.userNicknameAndRole, SessionData.getUsername() + " · " + SessionData.getUserTypeName());
        LiveDataExtKt.set(this.themeData, Integer.valueOf(ModelFactory.getViewPageModel().getPageTheme().getUserCenter()));
        showProgress("");
        ModelFactory.getSystemModel().reqUserCenterConfig(SessionData.getUserId(), SessionData.getSchoolId()).subscribe(new MyObserver<UserCenterConfig>(getCompositeDisposable()) {
            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                AbsViewModel.hideProgress$default(UserCenterViewModel.this, 0L, 1, null);
                LiveDataExtKt.set(UserCenterViewModel.this.getShowMessage(), "获取用户信息配置失败" + e.getMessage());
            }

            @Override
            public void onNext(UserCenterConfig result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass1) result);
                UserCenterViewModel.this.setUserNoticeContent(result.getNote());
                UserCenterViewModel.this.setUserGrowthRecord(result.getArchive());
                UserCenterViewModel userCenterViewModel = UserCenterViewModel.this;
                List<CountDown> countDown = result.getCountDown();
                Intrinsics.checkNotNullExpressionValue(countDown, "result.countDown");
                userCenterViewModel.setCountDowns(countDown);
                UserCenterViewModel.this.loadContentItem();
                if (CountDownConfig.getInstance().isChanged(result.getCountDown())) {
                    CountDownConfig.getInstance().saveCountDowns(UserCenterViewModel.this.getCountDowns());
                    EventBus.getDefault().post(EventObject.CountDownSwitchEvent.INSTANCE);
                }
                AbsViewModel.hideProgress$default(UserCenterViewModel.this, 0L, 1, null);
            }
        });
    }

    public final void logout() {
        showProgress("登出中...");
        AccountRepository.userLogout$default(this.accountRepository, false, false, false, 5, null).doOnComplete(new Action() {
            @Override
            public final void run() {
                UserCenterViewModel.m1243logout$lambda36(this.f$0);
            }
        }).doFinally(new Action() {
            @Override
            public final void run() {
                UserCenterViewModel.m1244logout$lambda37(this.f$0);
            }
        }).subscribe(new MyLogoutObserver(getCompositeDisposable()));
    }

    public final void onActivityResult(int requestCode, int resultCode) {
        if (requestCode == 1002 || requestCode == 1003) {
            loadContentItem();
        }
    }

    public final void setCountDowns(List<CountDown> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.countDowns = list;
    }

    public final void setUserGrowthRecord(UserCenterConfig.ArchiveBean archiveBean) {
        this.userGrowthRecord = archiveBean;
    }

    public final void setUserNoticeContent(UserCenterConfig.NoteBean noteBean) {
        this.userNoticeContent = noteBean;
    }

    public final void unBindPhone(String password) {
        Intrinsics.checkNotNullParameter(password, "password");
        showProgress("密码验证中...");
        this.accountRepository.getPhoneBindCode(password).doFinally(new Action() {
            @Override
            public final void run() {
                UserCenterViewModel.m1251unBindPhone$lambda38(this.f$0);
            }
        }).subscribe(new MyObserver<String>(getCompositeDisposable()) {
            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                LiveDataExtKt.set(UserCenterViewModel.this.getShowErrorToDialogEvent(), e.getMessage());
            }

            @Override
            public void onNext(String result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass2) result);
                LiveDataExtKt.set(UserCenterViewModel.this.getDismissDialogEvent(), "");
                SingleLiveEvent postcard = UserCenterViewModel.this.getPostcard();
                Postcard postcardBuild = ZRouter.build("/library/user/info/replenish");
                Bundle bundle = new Bundle();
                bundle.putBoolean("statusIsLogin", true);
                bundle.putString("authCode", result);
                postcardBuild.setExtras(bundle);
                postcardBuild.setRequestCode(1003);
                LiveDataExtKt.set(postcard, postcardBuild);
            }
        });
    }

    public final void unBindWeChat(String password) {
        Intrinsics.checkNotNullParameter(password, "password");
        showProgress("解绑中...");
        this.accountRepository.unBindAccountInfo(password, 1).doFinally(new Action() {
            @Override
            public final void run() {
                UserCenterViewModel.m1252unBindWeChat$lambda39(this.f$0);
            }
        }).subscribe(new MyObserver<Boolean>(getCompositeDisposable()) {
            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                LiveDataExtKt.set(UserCenterViewModel.this.getShowErrorToDialogEvent(), e.getMessage());
            }

            @Override
            public void onNext(Object obj) {
                onNext(((Boolean) obj).booleanValue());
            }

            public void onNext(boolean result) {
                super.onNext((AnonymousClass2) Boolean.valueOf(result));
                LiveDataExtKt.set(UserCenterViewModel.this.getDismissDialogEvent(), "");
                LiveDataExtKt.set(UserCenterViewModel.this.getShowMessage(), "解绑成功");
                Account latelyAccount = UserCenterViewModel.this.accountRepository.getLatelyAccount();
                if (latelyAccount != null) {
                    UserCenterViewModel userCenterViewModel = UserCenterViewModel.this;
                    latelyAccount.setWechatMediaPlatformVerified(false);
                    latelyAccount.setWeChatVerified(false);
                    latelyAccount.setWeChatNickname("");
                    latelyAccount.setWeChatHeadImgUrl("");
                    userCenterViewModel.accountRepository.saveLatelyAccount(latelyAccount);
                    userCenterViewModel.loadContentItem();
                }
            }
        });
    }
}
