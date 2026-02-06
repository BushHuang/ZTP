package com.xh.module.taskrewardstu.modules.focus;

import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import com.gyf.immersionbar.BarHide;
import com.gyf.immersionbar.ImmersionBar;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.base.BaseActivity;
import com.xh.module.taskrewardstu.base.BaseViewModel;
import com.xh.module.taskrewardstu.widget.FontAdjustTextView;
import com.xh.response.libcommon.extension.ViewExtendKt;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0016¨\u0006\n"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/focus/StopDialog;", "Lcom/xh/module/taskrewardstu/base/BaseActivity;", "Lcom/xh/module/taskrewardstu/base/BaseViewModel;", "()V", "finish", "", "getLayoutResId", "", "initStatusBar", "initView", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StopDialog extends BaseActivity<BaseViewModel> {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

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
    public void finish() {
        super.finish();
        overridePendingTransition(17432576, 17432577);
    }

    @Override
    public int getLayoutResId() {
        return R.layout.taskrewardstu_dialog_focus_end_prompt;
    }

    @Override
    public void initStatusBar() {
        ImmersionBar.with(this).statusBarDarkFont(false).transparentStatusBar().hideBar(BarHide.FLAG_HIDE_NAVIGATION_BAR).init();
    }

    @Override
    public void initView() throws Resources.NotFoundException {
        String str;
        String stringExtra;
        super.initView();
        Intent intent = getIntent();
        String str2 = "专注";
        if (intent != null && (stringExtra = intent.getStringExtra("PARAMS_TITLE")) != null) {
            str2 = stringExtra;
        }
        Intent intent2 = getIntent();
        if (intent2 == null ? false : intent2.getBooleanExtra("PARAMS_CLOSE", false)) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = getContext().getResources().getString(R.string.taskrewardstu_end_prompt1);
            Intrinsics.checkNotNullExpressionValue(string, "context.resources.getStr…askrewardstu_end_prompt1)");
            str = String.format(string, Arrays.copyOf(new Object[]{str2}, 1));
        } else {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String string2 = getContext().getResources().getString(R.string.taskrewardstu_end_prompt);
            Intrinsics.checkNotNullExpressionValue(string2, "context.resources.getStr…taskrewardstu_end_prompt)");
            str = String.format(string2, Arrays.copyOf(new Object[]{str2}, 1));
        }
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        ((FontAdjustTextView) _$_findCachedViewById(R.id.tv_content)).setText(str);
        ViewExtendKt.shakeClickNoMsg((FontAdjustTextView) _$_findCachedViewById(R.id.cancelText), new Function1<View, Unit>() {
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
                StopDialog.this.setResult(0);
                StopDialog.this.finish();
            }
        });
        ViewExtendKt.shakeClickNoMsg((FontAdjustTextView) _$_findCachedViewById(R.id.confirmText), new Function1<View, Unit>() {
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
                StopDialog.this.setResult(-1);
                StopDialog.this.finish();
            }
        });
    }
}
