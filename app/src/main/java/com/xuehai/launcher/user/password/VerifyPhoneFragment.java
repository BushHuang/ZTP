package com.xuehai.launcher.user.password;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import com.xh.view.util.DisplayUtil;
import com.xuehai.launcher.common.base.AbsFragment;
import com.xuehai.launcher.common.widget.IntervalButtonWidget;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.data.util.TextWatchAdapter;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.user.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 &2\u00020\u0001:\u0001&B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0014H\u0002J&\u0010\u001a\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\b\u0010!\u001a\u00020\"H\u0016J\u001a\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u00162\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\b\u0010%\u001a\u00020\"H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u00020\u000eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006'"}, d2 = {"Lcom/xuehai/launcher/user/password/VerifyPhoneFragment;", "Lcom/xuehai/launcher/common/base/AbsFragment;", "()V", "account", "", "intervalButtonWidget", "Lcom/xuehai/launcher/common/widget/IntervalButtonWidget;", "getIntervalButtonWidget", "()Lcom/xuehai/launcher/common/widget/IntervalButtonWidget;", "setIntervalButtonWidget", "(Lcom/xuehai/launcher/common/widget/IntervalButtonWidget;)V", "onFocusChangeListener", "Landroid/view/View$OnFocusChangeListener;", "viewModel", "Lcom/xuehai/launcher/user/password/PasswordModifyByPhoneViewModel;", "getViewModel", "()Lcom/xuehai/launcher/user/password/PasswordModifyByPhoneViewModel;", "setViewModel", "(Lcom/xuehai/launcher/user/password/PasswordModifyByPhoneViewModel;)V", "computerEditTextScroll", "", "editText", "Landroid/view/View;", "scrollView", "Landroid/widget/ScrollView;", "minBottomHeight", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "", "onViewCreated", "view", "verifyEmpty", "Companion", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class VerifyPhoneFragment extends AbsFragment {

    public static final Companion INSTANCE = new Companion(null);
    private static final String accountKey = "account";
    private String account;
    public IntervalButtonWidget intervalButtonWidget;
    public PasswordModifyByPhoneViewModel viewModel;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private final View.OnFocusChangeListener onFocusChangeListener = new View.OnFocusChangeListener() {
        @Override
        public final void onFocusChange(View view, boolean z) {
            VerifyPhoneFragment.m1405onFocusChangeListener$lambda1(this.f$0, view, z);
        }
    };

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/xuehai/launcher/user/password/VerifyPhoneFragment$Companion;", "", "()V", "accountKey", "", "getInstance", "Lcom/xuehai/launcher/user/password/VerifyPhoneFragment;", "account", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final VerifyPhoneFragment getInstance(String account) {
            VerifyPhoneFragment verifyPhoneFragment = new VerifyPhoneFragment();
            Bundle bundle = new Bundle();
            bundle.putString("account", account);
            verifyPhoneFragment.setArguments(bundle);
            return verifyPhoneFragment;
        }
    }

    private final int computerEditTextScroll(View editText, ScrollView scrollView, int minBottomHeight) {
        int[] iArr = new int[2];
        editText.getLocationOnScreen(iArr);
        int i = iArr[1];
        scrollView.getLocationOnScreen(iArr);
        int height = ((iArr[1] + scrollView.getHeight()) - i) - editText.getHeight();
        MyLog.d("[Lc]::Debug", "rangeBottom= " + height + ' ');
        int iDp2px = DisplayUtil.dp2px(getContext(), (float) minBottomHeight) - height;
        if (iDp2px < 0) {
            return 0;
        }
        return iDp2px;
    }

    private static final void m1403onCreateView$lambda6$lambda3(VerifyPhoneFragment verifyPhoneFragment, String str) {
        Intrinsics.checkNotNullParameter(verifyPhoneFragment, "this$0");
        if (str != null) {
            ((TextView) verifyPhoneFragment._$_findCachedViewById(R.id.userTvGetPicCaptcha)).setText(str);
        }
    }

    private static final void m1404onCreateView$lambda6$lambda5(VerifyPhoneFragment verifyPhoneFragment, String str) {
        Intrinsics.checkNotNullParameter(verifyPhoneFragment, "this$0");
        Context context = verifyPhoneFragment.getContext();
        if (context != null) {
            PasswordSetActivity.INSTANCE.startByPhone(context, verifyPhoneFragment.account, ((EditText) verifyPhoneFragment._$_findCachedViewById(R.id.userEtPhoneNumber)).getText().toString(), str);
        }
    }

    private static final void m1405onFocusChangeListener$lambda1(final VerifyPhoneFragment verifyPhoneFragment, final View view, boolean z) {
        Intrinsics.checkNotNullParameter(verifyPhoneFragment, "this$0");
        if (z) {
            ((ScrollView) verifyPhoneFragment._$_findCachedViewById(R.id.userSvVerifyPhone)).postDelayed(new Runnable() {
                @Override
                public final void run() {
                    VerifyPhoneFragment.m1406onFocusChangeListener$lambda1$lambda0(this.f$0, view);
                }
            }, 100L);
        }
    }

    private static final void m1406onFocusChangeListener$lambda1$lambda0(VerifyPhoneFragment verifyPhoneFragment, View view) {
        Intrinsics.checkNotNullParameter(verifyPhoneFragment, "this$0");
        Intrinsics.checkNotNullExpressionValue(view, "v");
        ScrollView scrollView = (ScrollView) verifyPhoneFragment._$_findCachedViewById(R.id.userSvVerifyPhone);
        Intrinsics.checkNotNullExpressionValue(scrollView, "userSvVerifyPhone");
        ((ScrollView) verifyPhoneFragment._$_findCachedViewById(R.id.userSvVerifyPhone)).scrollBy(0, verifyPhoneFragment.computerEditTextScroll(view, scrollView, 180));
    }

    private final void verifyEmpty() {
        ((TextView) _$_findCachedViewById(R.id.userTvVerifyPhoneNext)).setEnabled((TextUtils.isEmpty(((EditText) _$_findCachedViewById(R.id.userEtPhoneNumber)).getText()) || TextUtils.isEmpty(((EditText) _$_findCachedViewById(R.id.userEtPicVerifyCode)).getText()) || TextUtils.isEmpty(((EditText) _$_findCachedViewById(R.id.userEtVerifyCode)).getText())) ? false : true);
    }

    @Override
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override
    public View _$_findCachedViewById(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public final IntervalButtonWidget getIntervalButtonWidget() {
        IntervalButtonWidget intervalButtonWidget = this.intervalButtonWidget;
        if (intervalButtonWidget != null) {
            return intervalButtonWidget;
        }
        Intrinsics.throwUninitializedPropertyAccessException("intervalButtonWidget");
        return null;
    }

    public final PasswordModifyByPhoneViewModel getViewModel() {
        PasswordModifyByPhoneViewModel passwordModifyByPhoneViewModel = this.viewModel;
        if (passwordModifyByPhoneViewModel != null) {
            return passwordModifyByPhoneViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.user_fragment_verify_phone, container, false);
        Bundle arguments = getArguments();
        this.account = arguments != null ? arguments.getString("account") : null;
        PasswordModifyByPhoneViewModel passwordModifyByPhoneViewModel = (PasswordModifyByPhoneViewModel) ViewModelFactoryKt.obtainViewModel(this, PasswordModifyByPhoneViewModel.class);
        passwordModifyByPhoneViewModel.getImageCodeData().observe(getViewLifecycleOwner(), new Observer() {
            @Override
            public final void onChanged(Object obj) {
                VerifyPhoneFragment.m1403onCreateView$lambda6$lambda3(this.f$0, (String) obj);
            }
        });
        passwordModifyByPhoneViewModel.getVerifyCodeData().observe(getViewLifecycleOwner(), new Observer() {
            @Override
            public final void onChanged(Object obj) {
                VerifyPhoneFragment.m1404onCreateView$lambda6$lambda5(this.f$0, (String) obj);
            }
        });
        setViewModel(passwordModifyByPhoneViewModel);
        PasswordModifyByPhoneViewModel viewModel = getViewModel();
        Bundle arguments2 = getArguments();
        viewModel.setup(arguments2 != null ? arguments2.getString("account") : null);
        return viewInflate;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        getIntervalButtonWidget().stop();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        IntervalButtonWidget intervalButtonWidget = new IntervalButtonWidget((TextView) _$_findCachedViewById(R.id.userTvGetCaptcha), "获取验证码");
        intervalButtonWidget.setFormatStr("%s秒后重新发送");
        setIntervalButtonWidget(intervalButtonWidget);
        TextWatchAdapter textWatchAdapter = new TextWatchAdapter(new Function1<Editable, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(Editable editable) {
                invoke2(editable);
                return Unit.INSTANCE;
            }

            public final void invoke2(Editable editable) {
                this.this$0.verifyEmpty();
            }
        });
        ((EditText) _$_findCachedViewById(R.id.userEtPhoneNumber)).addTextChangedListener(textWatchAdapter);
        ((EditText) _$_findCachedViewById(R.id.userEtPicVerifyCode)).addTextChangedListener(textWatchAdapter);
        ((EditText) _$_findCachedViewById(R.id.userEtVerifyCode)).addTextChangedListener(textWatchAdapter);
        ((EditText) _$_findCachedViewById(R.id.userEtPhoneNumber)).setOnFocusChangeListener(this.onFocusChangeListener);
        ((EditText) _$_findCachedViewById(R.id.userEtPicVerifyCode)).setOnFocusChangeListener(this.onFocusChangeListener);
        ((EditText) _$_findCachedViewById(R.id.userEtVerifyCode)).setOnFocusChangeListener(this.onFocusChangeListener);
        TextView textView = (TextView) _$_findCachedViewById(R.id.userTvGetPicCaptcha);
        Intrinsics.checkNotNullExpressionValue(textView, "userTvGetPicCaptcha");
        ViewExtKt.onClick(textView, new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view2) {
                invoke2(view2);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view2) {
                Intrinsics.checkNotNullParameter(view2, "it");
                VerifyPhoneFragment.this.getViewModel().refreshPicCaptcha();
            }
        });
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.userTvGetCaptcha);
        Intrinsics.checkNotNullExpressionValue(textView2, "userTvGetCaptcha");
        ViewExtKt.onClick(textView2, new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view2) {
                invoke2(view2);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view2) {
                Intrinsics.checkNotNullParameter(view2, "it");
                if (VerifyPhoneFragment.this.getViewModel().reqCaptcha(((EditText) VerifyPhoneFragment.this._$_findCachedViewById(R.id.userEtPhoneNumber)).getText().toString(), ((EditText) VerifyPhoneFragment.this._$_findCachedViewById(R.id.userEtPicVerifyCode)).getText().toString())) {
                    VerifyPhoneFragment.this.getIntervalButtonWidget().start();
                }
            }
        });
        TextView textView3 = (TextView) _$_findCachedViewById(R.id.userTvVerifyPhoneNext);
        Intrinsics.checkNotNullExpressionValue(textView3, "userTvVerifyPhoneNext");
        ViewExtKt.onClick(textView3, new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view2) {
                invoke2(view2);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view2) {
                Intrinsics.checkNotNullParameter(view2, "it");
                VerifyPhoneFragment.this.getViewModel().finishVerifyPhone(((EditText) VerifyPhoneFragment.this._$_findCachedViewById(R.id.userEtPhoneNumber)).getText().toString(), ((EditText) VerifyPhoneFragment.this._$_findCachedViewById(R.id.userEtPicVerifyCode)).getText().toString(), ((EditText) VerifyPhoneFragment.this._$_findCachedViewById(R.id.userEtVerifyCode)).getText().toString());
            }
        });
        ((TextView) _$_findCachedViewById(R.id.userTvVerifyPhoneNext)).setEnabled(false);
        getViewModel().refreshPicCaptcha();
    }

    public final void setIntervalButtonWidget(IntervalButtonWidget intervalButtonWidget) {
        Intrinsics.checkNotNullParameter(intervalButtonWidget, "<set-?>");
        this.intervalButtonWidget = intervalButtonWidget;
    }

    public final void setViewModel(PasswordModifyByPhoneViewModel passwordModifyByPhoneViewModel) {
        Intrinsics.checkNotNullParameter(passwordModifyByPhoneViewModel, "<set-?>");
        this.viewModel = passwordModifyByPhoneViewModel;
    }
}
