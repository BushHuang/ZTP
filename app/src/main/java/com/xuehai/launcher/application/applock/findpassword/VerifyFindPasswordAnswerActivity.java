package com.xuehai.launcher.application.applock.findpassword;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import com.xh.view.util.DisplayUtil;
import com.xuehai.launcher.application.R;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.util.bury.BuryDetail;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000eJ\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0015H\u0002J\b\u0010\u0019\u001a\u00020\u0015H\u0016J\b\u0010\u001a\u001a\u00020\u000eH\u0014J\b\u0010\u001b\u001a\u00020\u0015H\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/xuehai/launcher/application/applock/findpassword/VerifyFindPasswordAnswerActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "onFocusChangeListener", "Landroid/view/View$OnFocusChangeListener;", "getOnFocusChangeListener", "()Landroid/view/View$OnFocusChangeListener;", "viewmodel", "Lcom/xuehai/launcher/application/applock/findpassword/VerifyFindPasswordAnswerViewModel;", "getViewmodel", "()Lcom/xuehai/launcher/application/applock/findpassword/VerifyFindPasswordAnswerViewModel;", "setViewmodel", "(Lcom/xuehai/launcher/application/applock/findpassword/VerifyFindPasswordAnswerViewModel;)V", "computerEditTextScroll", "", "editText", "Landroid/view/View;", "scrollView", "Landroid/widget/ScrollView;", "minBottomHeight", "init", "", "savedInstanceState", "Landroid/os/Bundle;", "initViewModel", "onBackPressed", "statusBarColor", "verifySuccess", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class VerifyFindPasswordAnswerActivity extends AbsActivity {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private final View.OnFocusChangeListener onFocusChangeListener = new View.OnFocusChangeListener() {
        @Override
        public final void onFocusChange(View view, boolean z) {
            VerifyFindPasswordAnswerActivity.m333onFocusChangeListener$lambda1(this.f$0, view, z);
        }
    };
    public VerifyFindPasswordAnswerViewModel viewmodel;

    private static final void m326init$lambda2(VerifyFindPasswordAnswerActivity verifyFindPasswordAnswerActivity, View view) {
        Intrinsics.checkNotNullParameter(verifyFindPasswordAnswerActivity, "this$0");
        verifyFindPasswordAnswerActivity.getViewmodel().localVerify(((EditText) verifyFindPasswordAnswerActivity._$_findCachedViewById(R.id.etAnswer1)).getText().toString(), ((EditText) verifyFindPasswordAnswerActivity._$_findCachedViewById(R.id.etAnswer2)).getText().toString(), ((EditText) verifyFindPasswordAnswerActivity._$_findCachedViewById(R.id.etAnswer3)).getText().toString());
    }

    private static final void m327init$lambda3(VerifyFindPasswordAnswerActivity verifyFindPasswordAnswerActivity, View view) {
        Intrinsics.checkNotNullParameter(verifyFindPasswordAnswerActivity, "this$0");
        verifyFindPasswordAnswerActivity.onBackPressed();
    }

    private final void initViewModel() {
        VerifyFindPasswordAnswerViewModel verifyFindPasswordAnswerViewModel = (VerifyFindPasswordAnswerViewModel) ViewModelFactoryKt.obtainViewModel(this, VerifyFindPasswordAnswerViewModel.class);
        VerifyFindPasswordAnswerActivity verifyFindPasswordAnswerActivity = this;
        verifyFindPasswordAnswerViewModel.getQuestionList().observe(verifyFindPasswordAnswerActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                VerifyFindPasswordAnswerActivity.m328initViewModel$lambda6$lambda4(this.f$0, (List) obj);
            }
        });
        verifyFindPasswordAnswerViewModel.getFlowFinish().observe(verifyFindPasswordAnswerActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                VerifyFindPasswordAnswerActivity.m329initViewModel$lambda6$lambda5(this.f$0, (Boolean) obj);
            }
        });
        setViewmodel(verifyFindPasswordAnswerViewModel);
    }

    private static final void m328initViewModel$lambda6$lambda4(VerifyFindPasswordAnswerActivity verifyFindPasswordAnswerActivity, List list) {
        Intrinsics.checkNotNullParameter(verifyFindPasswordAnswerActivity, "this$0");
        if (list == null || list.size() != 3) {
            return;
        }
        ((TextView) verifyFindPasswordAnswerActivity._$_findCachedViewById(R.id.tvQuestion1)).setText((CharSequence) list.get(0));
        ((TextView) verifyFindPasswordAnswerActivity._$_findCachedViewById(R.id.tvQuestion2)).setText((CharSequence) list.get(1));
        ((TextView) verifyFindPasswordAnswerActivity._$_findCachedViewById(R.id.tvQuestion3)).setText((CharSequence) list.get(2));
    }

    private static final void m329initViewModel$lambda6$lambda5(VerifyFindPasswordAnswerActivity verifyFindPasswordAnswerActivity, Boolean bool) {
        Intrinsics.checkNotNullParameter(verifyFindPasswordAnswerActivity, "this$0");
        if (Intrinsics.areEqual((Object) true, (Object) bool)) {
            verifyFindPasswordAnswerActivity.verifySuccess();
        }
    }

    private static final void m333onFocusChangeListener$lambda1(final VerifyFindPasswordAnswerActivity verifyFindPasswordAnswerActivity, final View view, boolean z) {
        Intrinsics.checkNotNullParameter(verifyFindPasswordAnswerActivity, "this$0");
        if (z) {
            ((ScrollView) verifyFindPasswordAnswerActivity._$_findCachedViewById(R.id.appVerifyQuetsionSv)).postDelayed(new Runnable() {
                @Override
                public final void run() {
                    VerifyFindPasswordAnswerActivity.m334onFocusChangeListener$lambda1$lambda0(this.f$0, view);
                }
            }, 100L);
        }
    }

    private static final void m334onFocusChangeListener$lambda1$lambda0(VerifyFindPasswordAnswerActivity verifyFindPasswordAnswerActivity, View view) {
        Intrinsics.checkNotNullParameter(verifyFindPasswordAnswerActivity, "this$0");
        Intrinsics.checkNotNullExpressionValue(view, "v");
        ScrollView scrollView = (ScrollView) verifyFindPasswordAnswerActivity._$_findCachedViewById(R.id.appVerifyQuetsionSv);
        Intrinsics.checkNotNullExpressionValue(scrollView, "appVerifyQuetsionSv");
        ((ScrollView) verifyFindPasswordAnswerActivity._$_findCachedViewById(R.id.appVerifyQuetsionSv)).scrollBy(0, verifyFindPasswordAnswerActivity.computerEditTextScroll(view, scrollView, 180));
    }

    private final void verifySuccess() {
        setResult(-1);
        finish();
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

    public final int computerEditTextScroll(View editText, ScrollView scrollView, int minBottomHeight) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        Intrinsics.checkNotNullParameter(scrollView, "scrollView");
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

    public final View.OnFocusChangeListener getOnFocusChangeListener() {
        return this.onFocusChangeListener;
    }

    public final VerifyFindPasswordAnswerViewModel getViewmodel() {
        VerifyFindPasswordAnswerViewModel verifyFindPasswordAnswerViewModel = this.viewmodel;
        if (verifyFindPasswordAnswerViewModel != null) {
            return verifyFindPasswordAnswerViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewmodel");
        return null;
    }

    @Override
    public void init(Bundle savedInstanceState) {
        initViewModel();
        setContentView(R.layout.activity_verify_question);
        ((TextView) _$_findCachedViewById(R.id.btnCommit)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                VerifyFindPasswordAnswerActivity.m326init$lambda2(this.f$0, view);
            }
        });
        ((Toolbar) _$_findCachedViewById(R.id.toolbar)).setNavigationIcon(R.drawable.nav_back_grey_selector);
        ((Toolbar) _$_findCachedViewById(R.id.toolbar)).setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                VerifyFindPasswordAnswerActivity.m327init$lambda3(this.f$0, view);
            }
        });
        ((EditText) _$_findCachedViewById(R.id.etAnswer1)).setOnFocusChangeListener(this.onFocusChangeListener);
        ((EditText) _$_findCachedViewById(R.id.etAnswer2)).setOnFocusChangeListener(this.onFocusChangeListener);
        ((EditText) _$_findCachedViewById(R.id.etAnswer3)).setOnFocusChangeListener(this.onFocusChangeListener);
        getViewmodel().reqQuestion();
    }

    @Override
    public void onBackPressed() {
        BuryDetail.onClick("10029");
        super.onBackPressed();
    }

    public final void setViewmodel(VerifyFindPasswordAnswerViewModel verifyFindPasswordAnswerViewModel) {
        Intrinsics.checkNotNullParameter(verifyFindPasswordAnswerViewModel, "<set-?>");
        this.viewmodel = verifyFindPasswordAnswerViewModel;
    }

    @Override
    protected int statusBarColor() {
        return R.color.white;
    }
}
