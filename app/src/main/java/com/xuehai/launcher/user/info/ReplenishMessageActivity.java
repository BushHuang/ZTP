package com.xuehai.launcher.user.info;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.Group;
import androidx.lifecycle.Observer;
import com.xh.view.util.DisplayUtil;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.common.event.LogoutEvent;
import com.xuehai.launcher.common.widget.IntervalButtonWidget;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.TextWatchAdapter;
import com.xuehai.launcher.data.util.bury.BuryDetail;
import com.xuehai.launcher.data.util.ext.AppCompatActivityExtKt;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.data.util.plugins.rx.MyLogoutObserver;
import com.xuehai.launcher.user.R;
import com.xuehai.launcher.user.data.AccountRepository;
import com.xuehai.launcher.user.vm.ReplenishMessageViewModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000eH\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\nH\u0002J\u0012\u0010\u0018\u001a\u00020\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u0015H\u0002J\b\u0010\u001c\u001a\u00020\u0015H\u0002J\u0010\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001fH\u0007J\b\u0010 \u001a\u00020\u0015H\u0016J\b\u0010!\u001a\u00020\u0015H\u0014J\b\u0010\"\u001a\u00020\u000eH\u0014J\b\u0010#\u001a\u00020\nH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/xuehai/launcher/user/info/ReplenishMessageActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "authCode", "", "intervalButtonWidget", "Lcom/xuehai/launcher/common/widget/IntervalButtonWidget;", "onFocusChangeListener", "Landroid/view/View$OnFocusChangeListener;", "statusIsLogin", "", "viewModel", "Lcom/xuehai/launcher/user/vm/ReplenishMessageViewModel;", "computerEditTextScroll", "", "editText", "Landroid/view/View;", "scrollView", "Landroid/widget/ScrollView;", "minBottomHeight", "editChanged", "", "finishThisPage", "success", "init", "savedInstanceState", "Landroid/os/Bundle;", "initView", "initViewModel", "logout", "event", "Lcom/xuehai/launcher/common/event/LogoutEvent;", "onBackPressed", "onDestroy", "statusBarColor", "verifyEdit", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ReplenishMessageActivity extends AbsActivity {
    private IntervalButtonWidget intervalButtonWidget;
    private boolean statusIsLogin;
    private ReplenishMessageViewModel viewModel;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private String authCode = "";
    private final View.OnFocusChangeListener onFocusChangeListener = new View.OnFocusChangeListener() {
        @Override
        public final void onFocusChange(View view, boolean z) {
            ReplenishMessageActivity.m1323onFocusChangeListener$lambda1(this.f$0, view, z);
        }
    };

    private final int computerEditTextScroll(View editText, ScrollView scrollView, int minBottomHeight) {
        int[] iArr = new int[2];
        editText.getLocationOnScreen(iArr);
        int i = iArr[1];
        scrollView.getLocationOnScreen(iArr);
        int height = ((iArr[1] + scrollView.getHeight()) - i) - editText.getHeight();
        MyLog.d("[Lc]::Debug", "rangeBottom= " + height + ' ');
        int iDp2px = DisplayUtil.dp2px(this, (float) minBottomHeight) - height;
        if (iDp2px < 0) {
            return 0;
        }
        return iDp2px;
    }

    private final void editChanged() {
        ((TextView) _$_findCachedViewById(R.id.tvFinish)).setEnabled(verifyEdit());
    }

    private final void finishThisPage(boolean success) {
        if (!this.statusIsLogin) {
            setResult(success ? -1 : 0);
            finish();
        } else if (success) {
            AccountRepository.userLogout$default(new AccountRepository(), false, false, false, 7, null).subscribe(new MyLogoutObserver(null, 1, null));
        } else {
            finish();
        }
    }

    private final void initView() {
        ((TextView) _$_findCachedViewById(R.id.tvTitle)).setText(R.string.title_info_supply);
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
                ReplenishMessageActivity.m1318initView$lambda2(this.f$0, view);
            }
        });
        IntervalButtonWidget intervalButtonWidget = new IntervalButtonWidget((TextView) _$_findCachedViewById(R.id.tvGetCaptcha), "获取验证码");
        intervalButtonWidget.setFormatStr("%s秒后重新发送");
        this.intervalButtonWidget = intervalButtonWidget;
        TextView textView = (TextView) _$_findCachedViewById(R.id.tvFinish);
        Intrinsics.checkNotNullExpressionValue(textView, "tvFinish");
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
                String string;
                String string2;
                String string3;
                String string4;
                Intrinsics.checkNotNullParameter(view, "it");
                ReplenishMessageViewModel replenishMessageViewModel = null;
                String str = "";
                if (ReplenishMessageActivity.this.authCode.length() == 0) {
                    ReplenishMessageViewModel replenishMessageViewModel2 = ReplenishMessageActivity.this.viewModel;
                    if (replenishMessageViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    } else {
                        replenishMessageViewModel = replenishMessageViewModel2;
                    }
                    Editable text = ((EditText) ReplenishMessageActivity.this._$_findCachedViewById(R.id.etPhoneNumber)).getText();
                    if (text == null || (string3 = text.toString()) == null) {
                        string3 = "";
                    }
                    Editable text2 = ((EditText) ReplenishMessageActivity.this._$_findCachedViewById(R.id.etCaptcha)).getText();
                    if (text2 != null && (string4 = text2.toString()) != null) {
                        str = string4;
                    }
                    replenishMessageViewModel.commit(string3, str);
                    return;
                }
                ReplenishMessageViewModel replenishMessageViewModel3 = ReplenishMessageActivity.this.viewModel;
                if (replenishMessageViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    replenishMessageViewModel = replenishMessageViewModel3;
                }
                Editable text3 = ((EditText) ReplenishMessageActivity.this._$_findCachedViewById(R.id.etPhoneNumber)).getText();
                if (text3 == null || (string = text3.toString()) == null) {
                    string = "";
                }
                Editable text4 = ((EditText) ReplenishMessageActivity.this._$_findCachedViewById(R.id.etCaptcha)).getText();
                if (text4 != null && (string2 = text4.toString()) != null) {
                    str = string2;
                }
                replenishMessageViewModel.changeBindPhone(string, str, ReplenishMessageActivity.this.authCode);
            }
        });
        ((TextView) _$_findCachedViewById(R.id.tvFinish)).setEnabled(false);
        ((EditText) _$_findCachedViewById(R.id.etUserName)).setText(SessionData.getUsername());
        ((EditText) _$_findCachedViewById(R.id.etPhoneNumber)).setOnFocusChangeListener(this.onFocusChangeListener);
        ((EditText) _$_findCachedViewById(R.id.etCaptcha)).setOnFocusChangeListener(this.onFocusChangeListener);
        ((TextView) _$_findCachedViewById(R.id.tvFinish)).setText("完成");
        ((Group) _$_findCachedViewById(R.id.groupTeacher)).setVisibility(0);
        ((EditText) _$_findCachedViewById(R.id.etPhoneNumber)).addTextChangedListener(new TextWatchAdapter(new Function1<Editable, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(Editable editable) {
                invoke2(editable);
                return Unit.INSTANCE;
            }

            public final void invoke2(Editable editable) {
                ((TextView) ReplenishMessageActivity.this._$_findCachedViewById(R.id.tvGetCaptcha)).setEnabled(!TextUtils.isEmpty(editable));
                ReplenishMessageActivity.this.editChanged();
            }
        }));
        ((EditText) _$_findCachedViewById(R.id.etCaptcha)).addTextChangedListener(new TextWatchAdapter(new Function1<Editable, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(Editable editable) {
                invoke2(editable);
                return Unit.INSTANCE;
            }

            public final void invoke2(Editable editable) {
                ReplenishMessageActivity.this.editChanged();
            }
        }));
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.tvGetCaptcha);
        Intrinsics.checkNotNullExpressionValue(textView2, "tvGetCaptcha");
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
                IntervalButtonWidget intervalButtonWidget2 = ReplenishMessageActivity.this.intervalButtonWidget;
                if (intervalButtonWidget2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("intervalButtonWidget");
                    intervalButtonWidget2 = null;
                }
                intervalButtonWidget2.start();
                if (ReplenishMessageActivity.this.authCode.length() == 0) {
                    ReplenishMessageViewModel replenishMessageViewModel = ReplenishMessageActivity.this.viewModel;
                    if (replenishMessageViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        replenishMessageViewModel = null;
                    }
                    Editable text = ((EditText) ReplenishMessageActivity.this._$_findCachedViewById(R.id.etPhoneNumber)).getText();
                    replenishMessageViewModel.getCaptcha(text != null ? text.toString() : null);
                    return;
                }
                ReplenishMessageViewModel replenishMessageViewModel2 = ReplenishMessageActivity.this.viewModel;
                if (replenishMessageViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    replenishMessageViewModel2 = null;
                }
                Editable text2 = ((EditText) ReplenishMessageActivity.this._$_findCachedViewById(R.id.etPhoneNumber)).getText();
                replenishMessageViewModel2.getSmsCode(text2 != null ? text2.toString() : null);
            }
        });
        ((TextView) _$_findCachedViewById(R.id.tvGetCaptcha)).setEnabled(false);
    }

    private static final void m1318initView$lambda2(ReplenishMessageActivity replenishMessageActivity, View view) {
        Intrinsics.checkNotNullParameter(replenishMessageActivity, "this$0");
        replenishMessageActivity.onBackPressed();
    }

    private final void initViewModel() {
        ReplenishMessageViewModel replenishMessageViewModel = (ReplenishMessageViewModel) ViewModelFactoryKt.obtainViewModel(this, ReplenishMessageViewModel.class);
        ReplenishMessageActivity replenishMessageActivity = this;
        replenishMessageViewModel.getReplenishFinish().observe(replenishMessageActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                ReplenishMessageActivity.m1319initViewModel$lambda6$lambda4(this.f$0, (Void) obj);
            }
        });
        replenishMessageViewModel.getChangePhoneFinish().observe(replenishMessageActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                ReplenishMessageActivity.m1320initViewModel$lambda6$lambda5(this.f$0, (Void) obj);
            }
        });
        this.viewModel = replenishMessageViewModel;
    }

    private static final void m1319initViewModel$lambda6$lambda4(ReplenishMessageActivity replenishMessageActivity, Void r1) {
        Intrinsics.checkNotNullParameter(replenishMessageActivity, "this$0");
        replenishMessageActivity.finishThisPage(true);
    }

    private static final void m1320initViewModel$lambda6$lambda5(ReplenishMessageActivity replenishMessageActivity, Void r1) {
        Intrinsics.checkNotNullParameter(replenishMessageActivity, "this$0");
        replenishMessageActivity.finishThisPage(false);
    }

    private static final void m1323onFocusChangeListener$lambda1(final ReplenishMessageActivity replenishMessageActivity, final View view, boolean z) {
        Intrinsics.checkNotNullParameter(replenishMessageActivity, "this$0");
        if (z) {
            ((ScrollView) replenishMessageActivity._$_findCachedViewById(R.id.scrollView)).postDelayed(new Runnable() {
                @Override
                public final void run() {
                    ReplenishMessageActivity.m1324onFocusChangeListener$lambda1$lambda0(this.f$0, view);
                }
            }, 100L);
        }
    }

    private static final void m1324onFocusChangeListener$lambda1$lambda0(ReplenishMessageActivity replenishMessageActivity, View view) {
        Intrinsics.checkNotNullParameter(replenishMessageActivity, "this$0");
        Intrinsics.checkNotNullExpressionValue(view, "v");
        ScrollView scrollView = (ScrollView) replenishMessageActivity._$_findCachedViewById(R.id.scrollView);
        Intrinsics.checkNotNullExpressionValue(scrollView, "scrollView");
        ((ScrollView) replenishMessageActivity._$_findCachedViewById(R.id.scrollView)).scrollBy(0, replenishMessageActivity.computerEditTextScroll(view, scrollView, 130));
    }

    private final boolean verifyEdit() {
        if (SessionData.isStudent()) {
            return true;
        }
        return (TextUtils.isEmpty(((EditText) _$_findCachedViewById(R.id.etPhoneNumber)).getText()) || TextUtils.isEmpty(((EditText) _$_findCachedViewById(R.id.etCaptcha)).getText())) ? false : true;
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
        setContentView(R.layout.activity_replenish_message);
        EventBus.getDefault().register(this);
        initViewModel();
        this.statusIsLogin = getIntent().getBooleanExtra("statusIsLogin", false);
        if (getIntent().hasExtra("authCode")) {
            String stringExtra = getIntent().getStringExtra("authCode");
            Intrinsics.checkNotNullExpressionValue(stringExtra, "intent.getStringExtra(\"authCode\")");
            this.authCode = stringExtra;
        }
        initView();
        BuryDetail.onClick(!SessionData.isStudent() ? "10188" : "10208");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void logout(LogoutEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        finish();
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finishThisPage(false);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
        IntervalButtonWidget intervalButtonWidget = this.intervalButtonWidget;
        if (intervalButtonWidget == null) {
            Intrinsics.throwUninitializedPropertyAccessException("intervalButtonWidget");
            intervalButtonWidget = null;
        }
        intervalButtonWidget.stop();
    }

    @Override
    protected int statusBarColor() {
        return R.color.white;
    }
}
