package com.xuehai.launcher.user.password;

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
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.data.util.TextWatchAdapter;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.user.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 !2\u00020\u0001:\u0001!B\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0010J&\u0010\u0016\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u001a\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010 \u001a\u00020\u001eH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\""}, d2 = {"Lcom/xuehai/launcher/user/password/VerifySecurityQuestionFragment;", "Lcom/xuehai/launcher/common/base/AbsFragment;", "()V", "account", "", "onFocusChangeListener", "Landroid/view/View$OnFocusChangeListener;", "getOnFocusChangeListener", "()Landroid/view/View$OnFocusChangeListener;", "viewModel", "Lcom/xuehai/launcher/user/password/PasswordModifyByQuestionViewModel;", "getViewModel", "()Lcom/xuehai/launcher/user/password/PasswordModifyByQuestionViewModel;", "setViewModel", "(Lcom/xuehai/launcher/user/password/PasswordModifyByQuestionViewModel;)V", "computerEditTextScroll", "", "editText", "Landroid/view/View;", "scrollView", "Landroid/widget/ScrollView;", "minBottomHeight", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "verifyAnswer", "Companion", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class VerifySecurityQuestionFragment extends AbsFragment {

    public static final Companion INSTANCE = new Companion(null);
    private static final String accountKey = "account";
    private String account;
    public PasswordModifyByQuestionViewModel viewModel;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private final View.OnFocusChangeListener onFocusChangeListener = new View.OnFocusChangeListener() {
        @Override
        public final void onFocusChange(View view, boolean z) {
            VerifySecurityQuestionFragment.m1410onFocusChangeListener$lambda1(this.f$0, view, z);
        }
    };

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/xuehai/launcher/user/password/VerifySecurityQuestionFragment$Companion;", "", "()V", "accountKey", "", "getInstance", "Lcom/xuehai/launcher/user/password/VerifySecurityQuestionFragment;", "account", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final VerifySecurityQuestionFragment getInstance(String account) {
            VerifySecurityQuestionFragment verifySecurityQuestionFragment = new VerifySecurityQuestionFragment();
            Bundle bundle = new Bundle();
            bundle.putString("account", account);
            verifySecurityQuestionFragment.setArguments(bundle);
            return verifySecurityQuestionFragment;
        }
    }

    private static final void m1409onCreateView$lambda3$lambda2(final VerifySecurityQuestionFragment verifySecurityQuestionFragment, List list) {
        Intrinsics.checkNotNullParameter(verifySecurityQuestionFragment, "this$0");
        List list2 = list;
        if ((list2 == null || list2.isEmpty()) || list.size() < 3) {
            return;
        }
        ((TextView) verifySecurityQuestionFragment._$_findCachedViewById(R.id.userTvQuestion1)).setText((CharSequence) list.get(0));
        ((TextView) verifySecurityQuestionFragment._$_findCachedViewById(R.id.userTvQuestion2)).setText((CharSequence) list.get(1));
        ((TextView) verifySecurityQuestionFragment._$_findCachedViewById(R.id.userTvQuestion3)).setText((CharSequence) list.get(2));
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
                this.this$0.verifyAnswer();
            }
        });
        ((EditText) verifySecurityQuestionFragment._$_findCachedViewById(R.id.userTvAnswer1)).addTextChangedListener(textWatchAdapter);
        ((EditText) verifySecurityQuestionFragment._$_findCachedViewById(R.id.userTvAnswer2)).addTextChangedListener(textWatchAdapter);
        ((EditText) verifySecurityQuestionFragment._$_findCachedViewById(R.id.userTvAnswer3)).addTextChangedListener(textWatchAdapter);
        ((EditText) verifySecurityQuestionFragment._$_findCachedViewById(R.id.userTvAnswer1)).setOnFocusChangeListener(verifySecurityQuestionFragment.onFocusChangeListener);
        ((EditText) verifySecurityQuestionFragment._$_findCachedViewById(R.id.userTvAnswer2)).setOnFocusChangeListener(verifySecurityQuestionFragment.onFocusChangeListener);
        ((EditText) verifySecurityQuestionFragment._$_findCachedViewById(R.id.userTvAnswer3)).setOnFocusChangeListener(verifySecurityQuestionFragment.onFocusChangeListener);
        TextView textView = (TextView) verifySecurityQuestionFragment._$_findCachedViewById(R.id.userTvVerifyQuestionNext);
        Intrinsics.checkNotNullExpressionValue(textView, "userTvVerifyQuestionNext");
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
                String str = this.this$0.account;
                if (str != null) {
                    VerifySecurityQuestionFragment verifySecurityQuestionFragment2 = this.this$0;
                    verifySecurityQuestionFragment2.getViewModel().reqVerifyStuAnswer(str, ((EditText) verifySecurityQuestionFragment2._$_findCachedViewById(R.id.userTvAnswer1)).getText().toString(), ((EditText) verifySecurityQuestionFragment2._$_findCachedViewById(R.id.userTvAnswer2)).getText().toString(), ((EditText) verifySecurityQuestionFragment2._$_findCachedViewById(R.id.userTvAnswer3)).getText().toString());
                }
            }
        });
        ((TextView) verifySecurityQuestionFragment._$_findCachedViewById(R.id.userTvVerifyQuestionNext)).setEnabled(false);
    }

    private static final void m1410onFocusChangeListener$lambda1(final VerifySecurityQuestionFragment verifySecurityQuestionFragment, final View view, boolean z) {
        Intrinsics.checkNotNullParameter(verifySecurityQuestionFragment, "this$0");
        if (z) {
            ((ScrollView) verifySecurityQuestionFragment._$_findCachedViewById(R.id.userSvVerifyQuestions)).postDelayed(new Runnable() {
                @Override
                public final void run() {
                    VerifySecurityQuestionFragment.m1411onFocusChangeListener$lambda1$lambda0(this.f$0, view);
                }
            }, 100L);
        }
    }

    private static final void m1411onFocusChangeListener$lambda1$lambda0(VerifySecurityQuestionFragment verifySecurityQuestionFragment, View view) {
        Intrinsics.checkNotNullParameter(verifySecurityQuestionFragment, "this$0");
        Intrinsics.checkNotNullExpressionValue(view, "v");
        ScrollView scrollView = (ScrollView) verifySecurityQuestionFragment._$_findCachedViewById(R.id.userSvVerifyQuestions);
        Intrinsics.checkNotNullExpressionValue(scrollView, "userSvVerifyQuestions");
        ((ScrollView) verifySecurityQuestionFragment._$_findCachedViewById(R.id.userSvVerifyQuestions)).scrollBy(0, verifySecurityQuestionFragment.computerEditTextScroll(view, scrollView, 180));
    }

    private final void verifyAnswer() {
        ((TextView) _$_findCachedViewById(R.id.userTvVerifyQuestionNext)).setEnabled((TextUtils.isEmpty(((EditText) _$_findCachedViewById(R.id.userTvAnswer1)).getText()) || TextUtils.isEmpty(((EditText) _$_findCachedViewById(R.id.userTvAnswer2)).getText()) || TextUtils.isEmpty(((EditText) _$_findCachedViewById(R.id.userTvAnswer3)).getText())) ? false : true);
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

    public final int computerEditTextScroll(View editText, ScrollView scrollView, int minBottomHeight) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        Intrinsics.checkNotNullParameter(scrollView, "scrollView");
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

    public final View.OnFocusChangeListener getOnFocusChangeListener() {
        return this.onFocusChangeListener;
    }

    public final PasswordModifyByQuestionViewModel getViewModel() {
        PasswordModifyByQuestionViewModel passwordModifyByQuestionViewModel = this.viewModel;
        if (passwordModifyByQuestionViewModel != null) {
            return passwordModifyByQuestionViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.user_fragment_verify_security_question, container, false);
        PasswordModifyByQuestionViewModel passwordModifyByQuestionViewModel = (PasswordModifyByQuestionViewModel) ViewModelFactoryKt.obtainViewModel(this, PasswordModifyByQuestionViewModel.class);
        passwordModifyByQuestionViewModel.getQuestionListData().observe(this, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                VerifySecurityQuestionFragment.m1409onCreateView$lambda3$lambda2(this.f$0, (List) obj);
            }
        });
        setViewModel(passwordModifyByQuestionViewModel);
        Bundle arguments = getArguments();
        this.account = arguments != null ? arguments.getString("account", "") : null;
        return viewInflate;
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
        getViewModel().reqStudentQuestion(this.account);
    }

    public final void setViewModel(PasswordModifyByQuestionViewModel passwordModifyByQuestionViewModel) {
        Intrinsics.checkNotNullParameter(passwordModifyByQuestionViewModel, "<set-?>");
        this.viewModel = passwordModifyByQuestionViewModel;
    }
}
