package com.xuehai.launcher.user.center;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.bumptech.glide.DrawableRequestBuilder;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.common.data.entity.AvatarEntity;
import com.xuehai.launcher.common.event.LogoutEvent;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.widget.dialog.CustomInputDialog;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.data.util.BuryUtil;
import com.xuehai.launcher.data.util.DialogUtil;
import com.xuehai.launcher.data.util.bury.BuryDetail;
import com.xuehai.launcher.data.util.ext.MyViewModelLazy;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.router.Postcard;
import com.xuehai.launcher.router.ZRouter;
import com.xuehai.launcher.theme.widgets.TintImageView;
import com.xuehai.launcher.user.R;
import com.xuehai.launcher.user.databinding.UserCenterActBinding;
import com.xuehai.launcher.user.info.UserAvatarChoiceFragment;
import com.xuehai.launcher.user.utils.UserCenterItem;
import com.xuehai.launcher.user.vm.UserAvatarViewModel;
import com.xuehai.service.upgrade.ReleaseNoteReminder;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0015H\u0002J\u0010\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u001bH\u0007J\"\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010 \u001a\u0004\u0018\u00010!H\u0014J\u0012\u0010\"\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0014J\b\u0010#\u001a\u00020\u0015H\u0014J\u0010\u0010$\u001a\u00020\u00152\u0006\u0010%\u001a\u00020&H\u0002J\u0010\u0010'\u001a\u00020\u00152\u0006\u0010(\u001a\u00020&H\u0002J\u0010\u0010)\u001a\u00020\u00152\u0006\u0010*\u001a\u00020\u001eH\u0002J\b\u0010+\u001a\u00020\u001eH\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0011\u0010\u0012¨\u0006,"}, d2 = {"Lcom/xuehai/launcher/user/center/UserCenterActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "databinding", "Lcom/xuehai/launcher/user/databinding/UserCenterActBinding;", "dialog", "Lcom/xuehai/launcher/common/widget/dialog/CustomInputDialog;", "userAvatarChoiceFragment", "Lcom/xuehai/launcher/user/info/UserAvatarChoiceFragment;", "userAvatarViewModel", "Lcom/xuehai/launcher/user/vm/UserAvatarViewModel;", "getUserAvatarViewModel", "()Lcom/xuehai/launcher/user/vm/UserAvatarViewModel;", "userAvatarViewModel$delegate", "Lkotlin/Lazy;", "userCenterViewModel", "Lcom/xuehai/launcher/user/center/UserCenterViewModel;", "getUserCenterViewModel", "()Lcom/xuehai/launcher/user/center/UserCenterViewModel;", "userCenterViewModel$delegate", "init", "", "savedInstanceState", "Landroid/os/Bundle;", "initView", "logout", "event", "Lcom/xuehai/launcher/common/event/LogoutEvent;", "onActivityResult", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "onCreate", "onDestroy", "showConfirmUnBindingPhoneDialog", "phone", "", "showConfirmUnBindingWeChatDialog", "nickName", "showPsdVerDialog", "type", "statusBarColor", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UserCenterActivity extends AbsActivity {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private UserCenterActBinding databinding;
    private CustomInputDialog dialog;
    private UserAvatarChoiceFragment userAvatarChoiceFragment;

    private final Lazy userAvatarViewModel;

    private final Lazy userCenterViewModel;

    public UserCenterActivity() {
        final UserCenterActivity userCenterActivity = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() {
            @Override
            public final ViewModelProvider.Factory invoke() {
                return ViewModelFactoryKt.obtainViewModelFactory();
            }
        };
        this.userCenterViewModel = new MyViewModelLazy(new Function0<ComponentActivity>() {
            {
                super(0);
            }

            @Override
            public final ComponentActivity invoke() {
                return userCenterActivity;
            }
        }, Reflection.getOrCreateKotlinClass(UserCenterViewModel.class), new Function0<ViewModelStore>() {
            {
                super(0);
            }

            @Override
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = userCenterActivity.getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "viewModelStore");
                return viewModelStore;
            }
        }, function0 == null ? new Function0<ViewModelProvider.Factory>() {
            {
                super(0);
            }

            @Override
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = userCenterActivity.getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        } : function0);
        Function0<ViewModelProvider.Factory> function02 = new Function0<ViewModelProvider.Factory>() {
            @Override
            public final ViewModelProvider.Factory invoke() {
                return ViewModelFactoryKt.obtainViewModelFactory();
            }
        };
        this.userAvatarViewModel = new MyViewModelLazy(new Function0<ComponentActivity>() {
            {
                super(0);
            }

            @Override
            public final ComponentActivity invoke() {
                return userCenterActivity;
            }
        }, Reflection.getOrCreateKotlinClass(UserAvatarViewModel.class), new Function0<ViewModelStore>() {
            {
                super(0);
            }

            @Override
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = userCenterActivity.getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "viewModelStore");
                return viewModelStore;
            }
        }, function02 == null ? new Function0<ViewModelProvider.Factory>() {
            {
                super(0);
            }

            @Override
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = userCenterActivity.getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        } : function02);
    }

    private final UserAvatarViewModel getUserAvatarViewModel() {
        return (UserAvatarViewModel) this.userAvatarViewModel.getValue();
    }

    private final UserCenterViewModel getUserCenterViewModel() {
        return (UserCenterViewModel) this.userCenterViewModel.getValue();
    }

    private static final void m1211init$lambda0(UserCenterActivity userCenterActivity, Integer num) {
        Intrinsics.checkNotNullParameter(userCenterActivity, "this$0");
        UserCenterActBinding userCenterActBinding = null;
        if (num == null || num.intValue() <= 0) {
            UserCenterActBinding userCenterActBinding2 = userCenterActivity.databinding;
            if (userCenterActBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("databinding");
            } else {
                userCenterActBinding = userCenterActBinding2;
            }
            TextView textView = userCenterActBinding.userCenterMessageCountTv;
            Intrinsics.checkNotNullExpressionValue(textView, "databinding.userCenterMessageCountTv");
            ViewExtKt.gone(textView);
            return;
        }
        UserCenterActBinding userCenterActBinding3 = userCenterActivity.databinding;
        if (userCenterActBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("databinding");
            userCenterActBinding3 = null;
        }
        userCenterActBinding3.userCenterMessageCountTv.setText(num.intValue() > 99 ? "99+" : String.valueOf(num));
        UserCenterActBinding userCenterActBinding4 = userCenterActivity.databinding;
        if (userCenterActBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("databinding");
        } else {
            userCenterActBinding = userCenterActBinding4;
        }
        TextView textView2 = userCenterActBinding.userCenterMessageCountTv;
        Intrinsics.checkNotNullExpressionValue(textView2, "databinding.userCenterMessageCountTv");
        ViewExtKt.visible(textView2);
    }

    private static final void m1212init$lambda2(UserCenterActivity userCenterActivity, List list) {
        Intrinsics.checkNotNullParameter(userCenterActivity, "this$0");
        UserCenterActBinding userCenterActBinding = userCenterActivity.databinding;
        if (userCenterActBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("databinding");
            userCenterActBinding = null;
        }
        userCenterActBinding.userCenterContentLl.removeAllViews();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                UserCenterItem userCenterItem = (UserCenterItem) it.next();
                UserCenterActBinding userCenterActBinding2 = userCenterActivity.databinding;
                if (userCenterActBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("databinding");
                    userCenterActBinding2 = null;
                }
                userCenterActBinding2.userCenterContentLl.addView(userCenterItem.create(userCenterActivity));
            }
        }
    }

    private static final void m1213init$lambda3(UserCenterActivity userCenterActivity, String str) {
        Intrinsics.checkNotNullParameter(userCenterActivity, "this$0");
        Intrinsics.checkNotNullExpressionValue(str, "it");
        userCenterActivity.showConfirmUnBindingPhoneDialog(str);
    }

    private static final void m1214init$lambda4(UserCenterActivity userCenterActivity, String str) {
        Intrinsics.checkNotNullParameter(userCenterActivity, "this$0");
        Intrinsics.checkNotNullExpressionValue(str, "it");
        userCenterActivity.showConfirmUnBindingWeChatDialog(str);
    }

    private static final void m1215init$lambda5(UserCenterActivity userCenterActivity, String str) {
        Intrinsics.checkNotNullParameter(userCenterActivity, "this$0");
        CustomInputDialog customInputDialog = userCenterActivity.dialog;
        if (customInputDialog != null) {
            customInputDialog.dismiss();
        }
    }

    private static final void m1216init$lambda6(UserCenterActivity userCenterActivity, String str) {
        Intrinsics.checkNotNullParameter(userCenterActivity, "this$0");
        CustomInputDialog customInputDialog = userCenterActivity.dialog;
        if (customInputDialog != null) {
            customInputDialog.setErrorInfo(str);
        }
    }

    private static final void m1217init$lambda7(UserCenterActivity userCenterActivity, Object obj) {
        Intrinsics.checkNotNullParameter(userCenterActivity, "this$0");
        ReleaseNoteReminder.showVersionHistoryList(userCenterActivity);
    }

    private static final void m1218init$lambda8(UserCenterActivity userCenterActivity, List list) {
        Intrinsics.checkNotNullParameter(userCenterActivity, "this$0");
        if (list == null) {
            UserAvatarChoiceFragment userAvatarChoiceFragment = userCenterActivity.userAvatarChoiceFragment;
            if (userAvatarChoiceFragment != null) {
                userAvatarChoiceFragment.dismiss();
                return;
            }
            return;
        }
        if (userCenterActivity.userAvatarChoiceFragment == null) {
            userCenterActivity.userAvatarChoiceFragment = new UserAvatarChoiceFragment();
        }
        UserAvatarChoiceFragment userAvatarChoiceFragment2 = userCenterActivity.userAvatarChoiceFragment;
        if (userAvatarChoiceFragment2 != null) {
            FragmentManager supportFragmentManager = userCenterActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "supportFragmentManager");
            userAvatarChoiceFragment2.show(supportFragmentManager, (List<? extends AvatarEntity>) list);
        }
    }

    private static final void m1219init$lambda9(UserCenterActivity userCenterActivity, AvatarEntity avatarEntity) {
        Intrinsics.checkNotNullParameter(userCenterActivity, "this$0");
        DrawableRequestBuilder<String> drawableRequestBuilderLoadAvatar = userCenterActivity.getUserAvatarViewModel().loadAvatar();
        UserCenterActBinding userCenterActBinding = userCenterActivity.databinding;
        if (userCenterActBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("databinding");
            userCenterActBinding = null;
        }
        drawableRequestBuilderLoadAvatar.into(userCenterActBinding.userCenterAvatarIv);
    }

    private final void initView() {
        UserCenterActBinding userCenterActBinding = this.databinding;
        UserCenterActBinding userCenterActBinding2 = null;
        if (userCenterActBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("databinding");
            userCenterActBinding = null;
        }
        userCenterActBinding.userCenterBackIv.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                UserCenterActivity.m1220initView$lambda10(this.f$0, view);
            }
        });
        UserCenterActBinding userCenterActBinding3 = this.databinding;
        if (userCenterActBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("databinding");
            userCenterActBinding3 = null;
        }
        TextView textView = userCenterActBinding3.userCenterLogoutTv;
        Intrinsics.checkNotNullExpressionValue(textView, "databinding.userCenterLogoutTv");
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
                BuryDetail.onClick("10021");
                UserCenterActivity.this.getUserCenterViewModel().logout();
                UserCenterActivity.this.finish();
            }
        });
        UserCenterActBinding userCenterActBinding4 = this.databinding;
        if (userCenterActBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("databinding");
            userCenterActBinding4 = null;
        }
        TintImageView tintImageView = userCenterActBinding4.userCenterAvatarIv;
        Intrinsics.checkNotNullExpressionValue(tintImageView, "databinding.userCenterAvatarIv");
        ViewExtKt.onClick(tintImageView, new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view) throws JSONException {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) throws JSONException {
                Intrinsics.checkNotNullParameter(view, "it");
                UserCenterActivity.this.getUserAvatarViewModel().getAvatarList();
                BuryUtil.savaAvatarBury(2201, "点击更换头像", null);
            }
        });
        UserCenterActBinding userCenterActBinding5 = this.databinding;
        if (userCenterActBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("databinding");
        } else {
            userCenterActBinding2 = userCenterActBinding5;
        }
        FrameLayout frameLayout = userCenterActBinding2.userCenterMessageView;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "databinding.userCenterMessageView");
        ViewExtKt.onClick(frameLayout, new Function1<View, Unit>() {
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
                Postcard.navigate$default(ZRouter.build("/message"), UserCenterActivity.this, 0, null, 6, null);
            }
        });
    }

    private static final void m1220initView$lambda10(UserCenterActivity userCenterActivity, View view) {
        Intrinsics.checkNotNullParameter(userCenterActivity, "this$0");
        userCenterActivity.onBackPressed();
    }

    private final void showConfirmUnBindingPhoneDialog(String phone) {
        DialogUtil.showCustomBtnNameDialog(this, "已绑定手机:" + phone, "取消", "更换手机号", new DialogUtil.BaseCallBack() {
            @Override
            public void onPositive() {
                UserCenterActivity.this.showPsdVerDialog(0);
            }
        });
    }

    private final void showConfirmUnBindingWeChatDialog(String nickName) {
        DialogUtil.showCustomBtnNameDialog(this, "已绑定微信:" + nickName, "取消", "解绑", new DialogUtil.BaseCallBack() {
            @Override
            public void onPositive() {
                UserCenterActivity.this.showPsdVerDialog(1);
            }
        });
    }

    private final void showPsdVerDialog(final int type) {
        this.dialog = DialogUtil.showInputDialog(this, "身份验证", "请输入登录密码", "取消", "确定", new CustomInputDialog.InputDialogCallBack() {
            @Override
            public void onPositive(String inputContent) {
                if (inputContent != null) {
                    int i = type;
                    UserCenterActivity userCenterActivity = this;
                    if (i == 0) {
                        userCenterActivity.getUserCenterViewModel().unBindPhone(inputContent);
                    } else {
                        userCenterActivity.getUserCenterViewModel().unBindWeChat(inputContent);
                    }
                }
            }
        });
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
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.user_center_act);
        Intrinsics.checkNotNullExpressionValue(contentView, "setContentView(this, R.layout.user_center_act)");
        UserCenterActBinding userCenterActBinding = (UserCenterActBinding) contentView;
        this.databinding = userCenterActBinding;
        UserCenterActBinding userCenterActBinding2 = null;
        if (userCenterActBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("databinding");
            userCenterActBinding = null;
        }
        UserCenterActivity userCenterActivity = this;
        userCenterActBinding.setLifecycleOwner(userCenterActivity);
        UserCenterActBinding userCenterActBinding3 = this.databinding;
        if (userCenterActBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("databinding");
            userCenterActBinding3 = null;
        }
        userCenterActBinding3.setViewModel(getUserCenterViewModel());
        getUserCenterViewModel().getMessageRedCount().observe(userCenterActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                UserCenterActivity.m1211init$lambda0(this.f$0, (Integer) obj);
            }
        });
        getUserCenterViewModel().getContentItemsData().observe(userCenterActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                UserCenterActivity.m1212init$lambda2(this.f$0, (List) obj);
            }
        });
        getUserCenterViewModel().getShowUnBindPhone().observe(userCenterActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                UserCenterActivity.m1213init$lambda3(this.f$0, (String) obj);
            }
        });
        getUserCenterViewModel().getShowUnBindWeChat().observe(userCenterActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                UserCenterActivity.m1214init$lambda4(this.f$0, (String) obj);
            }
        });
        getUserCenterViewModel().getDismissDialogEvent().observe(userCenterActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                UserCenterActivity.m1215init$lambda5(this.f$0, (String) obj);
            }
        });
        getUserCenterViewModel().getShowErrorToDialogEvent().observe(userCenterActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                UserCenterActivity.m1216init$lambda6(this.f$0, (String) obj);
            }
        });
        getUserCenterViewModel().getShowUpdateContentDialogEvent().observe(userCenterActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                UserCenterActivity.m1217init$lambda7(this.f$0, obj);
            }
        });
        getUserAvatarViewModel().getShowAvatarListData().observe(userCenterActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                UserCenterActivity.m1218init$lambda8(this.f$0, (List) obj);
            }
        });
        getUserAvatarViewModel().getUserAvatarEntity().observe(userCenterActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                UserCenterActivity.m1219init$lambda9(this.f$0, (AvatarEntity) obj);
            }
        });
        initView();
        DrawableRequestBuilder<String> drawableRequestBuilderLoadAvatar = getUserAvatarViewModel().loadAvatar();
        UserCenterActBinding userCenterActBinding4 = this.databinding;
        if (userCenterActBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("databinding");
        } else {
            userCenterActBinding2 = userCenterActBinding4;
        }
        drawableRequestBuilderLoadAvatar.into(userCenterActBinding2.userCenterAvatarIv);
        getUserCenterViewModel().loadData();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void logout(LogoutEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        finish();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        getUserCenterViewModel().onActivityResult(requestCode, resultCode);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        setTheme(ModelFactory.getViewPageModel().getPageTheme().getUserCenter());
        super.onCreate(savedInstanceState);
    }

    @Override
    protected void onDestroy() {
        CustomInputDialog customInputDialog;
        super.onDestroy();
        CustomInputDialog customInputDialog2 = this.dialog;
        if (!(customInputDialog2 != null && customInputDialog2.isShowing()) || (customInputDialog = this.dialog) == null) {
            return;
        }
        customInputDialog.dismiss();
    }

    @Override
    protected int statusBarColor() {
        return R.color.dark_blue;
    }
}
