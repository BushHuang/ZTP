package com.xh.module.taskrewardstu.base;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.xh.module.taskrewardstu.TaskRewardStuManager;
import com.xh.module.taskrewardstu.base.BaseViewModel;
import com.xh.response.libcommon.base.LibBaseActivity;
import com.xh.response.libcommon.dialog.TipDialog;
import com.xh.response.libcommon.utils.SoftInputUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u000b\u001a\u00020\fH\u0014J\b\u0010\r\u001a\u00020\u000eH\u0014J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0010\u001a\u00020\fH\u0016J\u0012\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0015J\b\u0010\u0014\u001a\u00020\u000eH\u0014J%\u0010\u0015\u001a\u00020\u000e2\u0016\u0010\u0016\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00180\u0017\"\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0002\u0010\u0019J\b\u0010\u001a\u001a\u00020\u000eH\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/xh/module/taskrewardstu/base/BaseActivity;", "ViewModel", "Lcom/xh/module/taskrewardstu/base/BaseViewModel;", "Lcom/xh/response/libcommon/base/LibBaseActivity;", "()V", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "enableBackPressed", "", "initData", "", "initView", "isARouterInject", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "requestFailed", "content", "", "", "([Ljava/lang/String;)V", "workAfterFilePermission", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class BaseActivity<ViewModel extends BaseViewModel> extends LibBaseActivity<ViewModel> {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    protected Context context;

    private static final void m55requestFailed$lambda1(final BaseActivity baseActivity, String[] strArr) {
        Intrinsics.checkNotNullParameter(baseActivity, "this$0");
        Intrinsics.checkNotNullParameter(strArr, "$content");
        TipDialog.show(baseActivity, strArr, TaskRewardStuManager.INSTANCE.get().getErrorToast(), new TipDialog.MessageCallback() {
            @Override
            public final void showMessage(String str) {
                BaseActivity.m56requestFailed$lambda1$lambda0(this.f$0, str);
            }
        });
    }

    private static final void m56requestFailed$lambda1$lambda0(BaseActivity baseActivity, String str) {
        Intrinsics.checkNotNullParameter(baseActivity, "this$0");
        String str2 = str;
        if (str2 == null || StringsKt.isBlank(str2)) {
            return;
        }
        baseActivity.showToast(str);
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

    protected boolean enableBackPressed() {
        return true;
    }

    protected final Context getContext() {
        Context context = this.context;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("context");
        return null;
    }

    protected void initData() {
    }

    @Override
    public void initView() {
    }

    @Override
    public boolean isARouterInject() {
        return true;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        setContext(this);
        super.onCreate(savedInstanceState);
        initData();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        SoftInputUtil.INSTANCE.hideKeyBoard(this);
    }

    @Override
    public void requestFailed(final String... content) {
        Intrinsics.checkNotNullParameter(content, "content");
        runOnUiThread(new Runnable() {
            @Override
            public final void run() {
                BaseActivity.m55requestFailed$lambda1(this.f$0, content);
            }
        });
    }

    protected final void setContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.context = context;
    }

    public void workAfterFilePermission() {
    }
}
