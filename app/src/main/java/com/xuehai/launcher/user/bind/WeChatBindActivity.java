package com.xuehai.launcher.user.bind;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.entity.WeChatResultStatus;
import com.xuehai.launcher.data.util.ext.AppCompatActivityExtKt;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.user.R;
import com.xuehai.launcher.user.vm.UserBindViewModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\t\u001a\u00020\u0006H\u0014J\b\u0010\n\u001a\u00020\u000bH\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/xuehai/launcher/user/bind/WeChatBindActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "viewModel", "Lcom/xuehai/launcher/user/vm/UserBindViewModel;", "init", "", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "statusBarColor", "", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class WeChatBindActivity extends AbsActivity {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private UserBindViewModel viewModel;

    private static final void m1205init$lambda2$lambda0(WeChatBindActivity weChatBindActivity, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(weChatBindActivity, "this$0");
        ((ImageView) weChatBindActivity._$_findCachedViewById(R.id.userWeChatBindQRCodeIv)).setImageBitmap(bitmap);
        ((LinearLayout) weChatBindActivity._$_findCachedViewById(R.id.llWeChatResult)).setVisibility(8);
        ((TextView) weChatBindActivity._$_findCachedViewById(R.id.userWeChatBindTipTv)).setVisibility(0);
        ((TextView) weChatBindActivity._$_findCachedViewById(R.id.userWeChatBindTipTv)).setTextColor(ContextCompat.getColor(weChatBindActivity, R.color.gray_dark));
        ((TextView) weChatBindActivity._$_findCachedViewById(R.id.userWeChatBindTipTv)).setText(weChatBindActivity.getString(R.string.user_bind_wechat_notice));
        ((ImageView) weChatBindActivity._$_findCachedViewById(R.id.userWeChatBindRetryIv)).setVisibility(8);
    }

    private static final void m1206init$lambda2$lambda1(WeChatBindActivity weChatBindActivity, WeChatResultStatus weChatResultStatus) {
        Intrinsics.checkNotNullParameter(weChatBindActivity, "this$0");
        if (weChatResultStatus == WeChatResultStatus.CODE_ERROR) {
            ((LinearLayout) weChatBindActivity._$_findCachedViewById(R.id.llWeChatResult)).setVisibility(8);
            ((ImageView) weChatBindActivity._$_findCachedViewById(R.id.userWeChatBindRetryIv)).setVisibility(0);
            ((TextView) weChatBindActivity._$_findCachedViewById(R.id.userWeChatBindTipTv)).setVisibility(0);
            ((TextView) weChatBindActivity._$_findCachedViewById(R.id.userWeChatBindTipTv)).setText(weChatResultStatus.getMessage());
            ((TextView) weChatBindActivity._$_findCachedViewById(R.id.userWeChatBindTipTv)).setTextColor(Color.parseColor("#EB6657"));
            return;
        }
        ((ImageView) weChatBindActivity._$_findCachedViewById(R.id.userWeChatBindRetryIv)).setVisibility(8);
        ((TextView) weChatBindActivity._$_findCachedViewById(R.id.userWeChatBindTipTv)).setVisibility(4);
        ((LinearLayout) weChatBindActivity._$_findCachedViewById(R.id.llWeChatResult)).setVisibility(0);
        ((TextView) weChatBindActivity._$_findCachedViewById(R.id.tvWeChatResult)).setText(weChatResultStatus.getMessage());
        ((TextView) weChatBindActivity._$_findCachedViewById(R.id.tvWeChatResult)).setTextColor(weChatResultStatus.getColor());
    }

    private static final void m1207init$lambda3(WeChatBindActivity weChatBindActivity, View view) {
        Intrinsics.checkNotNullParameter(weChatBindActivity, "this$0");
        weChatBindActivity.onBackPressed();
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
        setContentView(R.layout.user_wechat_bind_act);
        WeChatBindActivity weChatBindActivity = this;
        UserBindViewModel userBindViewModel = (UserBindViewModel) ViewModelFactoryKt.obtainViewModel(weChatBindActivity, UserBindViewModel.class);
        WeChatBindActivity weChatBindActivity2 = this;
        userBindViewModel.getWeChatBindQrCodeData().observe(weChatBindActivity2, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                WeChatBindActivity.m1205init$lambda2$lambda0(this.f$0, (Bitmap) obj);
            }
        });
        userBindViewModel.getRetryAction().observe(weChatBindActivity2, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                WeChatBindActivity.m1206init$lambda2$lambda1(this.f$0, (WeChatResultStatus) obj);
            }
        });
        this.viewModel = userBindViewModel;
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.userWeChatBindRetryIv);
        Intrinsics.checkNotNullExpressionValue(imageView, "userWeChatBindRetryIv");
        ViewExtKt.onClick(imageView, new Function1<View, Unit>() {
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
                UserBindViewModel userBindViewModel2 = WeChatBindActivity.this.viewModel;
                if (userBindViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    userBindViewModel2 = null;
                }
                userBindViewModel2.loginByAppWeChatQrCode();
            }
        });
        ImageView imageView2 = (ImageView) _$_findCachedViewById(R.id.userWeChatBindQRCodeIv);
        Intrinsics.checkNotNullExpressionValue(imageView2, "userWeChatBindQRCodeIv");
        ViewExtKt.onClick(imageView2, new Function1<View, Unit>() {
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
                UserBindViewModel userBindViewModel2 = WeChatBindActivity.this.viewModel;
                if (userBindViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    userBindViewModel2 = null;
                }
                userBindViewModel2.loginByAppWeChatQrCode();
            }
        });
        Toolbar toolbar = (Toolbar) _$_findCachedViewById(R.id.userWeChatBindToolbar);
        Intrinsics.checkNotNullExpressionValue(toolbar, "userWeChatBindToolbar");
        AppCompatActivityExtKt.setupActionBar(weChatBindActivity, toolbar, new Function1<ActionBar, Unit>() {
            @Override
            public Unit invoke(ActionBar actionBar) {
                invoke2(actionBar);
                return Unit.INSTANCE;
            }

            public final void invoke2(ActionBar actionBar) {
                Intrinsics.checkNotNullParameter(actionBar, "$this$setupActionBar");
                actionBar.setDisplayShowTitleEnabled(false);
                actionBar.setDisplayHomeAsUpEnabled(true);
                actionBar.setHomeButtonEnabled(true);
            }
        });
        ((Toolbar) _$_findCachedViewById(R.id.userWeChatBindToolbar)).setNavigationIcon(R.drawable.nav_back_grey_selector);
        ((Toolbar) _$_findCachedViewById(R.id.userWeChatBindToolbar)).setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                WeChatBindActivity.m1207init$lambda3(this.f$0, view);
            }
        });
        ((TextView) _$_findCachedViewById(R.id.userAccountName)).setText(SessionData.getUsername());
        UserBindViewModel userBindViewModel2 = this.viewModel;
        if (userBindViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            userBindViewModel2 = null;
        }
        userBindViewModel2.loginByAppWeChatQrCode();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        UserBindViewModel userBindViewModel = this.viewModel;
        if (userBindViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            userBindViewModel = null;
        }
        userBindViewModel.stopWeCode();
    }

    @Override
    protected int statusBarColor() {
        return R.color.white;
    }
}
