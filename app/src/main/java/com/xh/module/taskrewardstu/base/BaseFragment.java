package com.xh.module.taskrewardstu.base;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.xh.module.taskrewardstu.TaskRewardStuManager;
import com.xh.module.taskrewardstu.base.BaseViewModel;
import com.xh.response.libcommon.base.LibBaseFragment;
import com.xh.response.libcommon.dialog.TipDialog;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u000b\u001a\u00020\fH\u0014J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J%\u0010\u0010\u001a\u00020\f2\u0016\u0010\u0011\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00130\u0012\"\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0002\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u0006X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/xh/module/taskrewardstu/base/BaseFragment;", "ViewModel", "Lcom/xh/module/taskrewardstu/base/BaseViewModel;", "Lcom/xh/response/libcommon/base/LibBaseFragment;", "()V", "activity", "Landroidx/appcompat/app/AppCompatActivity;", "getActivity", "()Landroidx/appcompat/app/AppCompatActivity;", "setActivity", "(Landroidx/appcompat/app/AppCompatActivity;)V", "getBundleData", "", "onAttach", "context", "Landroid/content/Context;", "requestFailed", "content", "", "", "([Ljava/lang/String;)V", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class BaseFragment<ViewModel extends BaseViewModel> extends LibBaseFragment<ViewModel> {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    protected AppCompatActivity activity;

    private static final void m57requestFailed$lambda2$lambda1(AppCompatActivity appCompatActivity, String[] strArr, final BaseFragment baseFragment) {
        Intrinsics.checkNotNullParameter(appCompatActivity, "$this_apply");
        Intrinsics.checkNotNullParameter(strArr, "$content");
        Intrinsics.checkNotNullParameter(baseFragment, "this$0");
        TipDialog.show(appCompatActivity, strArr, TaskRewardStuManager.INSTANCE.get().getErrorToast(), new TipDialog.MessageCallback() {
            @Override
            public final void showMessage(String str) {
                BaseFragment.m58requestFailed$lambda2$lambda1$lambda0(this.f$0, str);
            }
        });
    }

    private static final void m58requestFailed$lambda2$lambda1$lambda0(BaseFragment baseFragment, String str) {
        Intrinsics.checkNotNullParameter(baseFragment, "this$0");
        String str2 = str;
        if (str2 == null || StringsKt.isBlank(str2)) {
            return;
        }
        baseFragment.showToast(str);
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

    @Override
    protected final AppCompatActivity getActivity() {
        AppCompatActivity appCompatActivity = this.activity;
        if (appCompatActivity != null) {
            return appCompatActivity;
        }
        Intrinsics.throwUninitializedPropertyAccessException("activity");
        return null;
    }

    @Override
    protected void getBundleData() {
    }

    @Override
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        setActivity((AppCompatActivity) context);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override
    public void requestFailed(final String... content) {
        Intrinsics.checkNotNullParameter(content, "content");
        final AppCompatActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        activity.runOnUiThread(new Runnable() {
            @Override
            public final void run() {
                BaseFragment.m57requestFailed$lambda2$lambda1(activity, content, this);
            }
        });
    }

    protected final void setActivity(AppCompatActivity appCompatActivity) {
        Intrinsics.checkNotNullParameter(appCompatActivity, "<set-?>");
        this.activity = appCompatActivity;
    }
}
