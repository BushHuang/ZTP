package com.xh.module.taskrewardstu.modules.usertask.dialog;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.modules.usertask.helper.RepeatHelper;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0014J\b\u0010\t\u001a\u00020\nH\u0014J\b\u0010\u000b\u001a\u00020\fH\u0014J\b\u0010\r\u001a\u00020\u000eH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/usertask/dialog/RepeatDialog;", "Lcom/xh/module/taskrewardstu/modules/usertask/dialog/BaseDialog;", "context", "Landroid/content/Context;", "repeatCallBackListener", "Lcom/xh/module/taskrewardstu/modules/usertask/dialog/OnRepeatCallBackListener;", "(Landroid/content/Context;Lcom/xh/module/taskrewardstu/modules/usertask/dialog/OnRepeatCallBackListener;)V", "getContentResId", "", "getTitle", "", "hideBottomBtn", "", "initView", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class RepeatDialog extends BaseDialog {
    private final OnRepeatCallBackListener repeatCallBackListener;

    public RepeatDialog(Context context, OnRepeatCallBackListener onRepeatCallBackListener) {
        super(context, 0, 2, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onRepeatCallBackListener, "repeatCallBackListener");
        this.repeatCallBackListener = onRepeatCallBackListener;
    }

    private static final void m208initView$lambda0(RepeatDialog repeatDialog, RepeatAdapter repeatAdapter, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Intrinsics.checkNotNullParameter(repeatDialog, "this$0");
        Intrinsics.checkNotNullParameter(repeatAdapter, "$repeatAdapter");
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "$noName_0");
        Intrinsics.checkNotNullParameter(view, "$noName_1");
        repeatDialog.repeatCallBackListener.onCheckRepeatMode(repeatAdapter.getItem(i));
        repeatDialog.dismiss();
    }

    @Override
    protected int getContentResId() {
        return R.layout.taskrewardstu_dialog_repeat_layout;
    }

    @Override
    protected String getTitle() {
        return "重复";
    }

    @Override
    protected boolean hideBottomBtn() {
        return true;
    }

    @Override
    protected void initView() {
        super.initView();
        setBackEnable(true);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        List<RepeatBean> repeatList = RepeatHelper.getRepeatList(context);
        ((RecyclerView) findViewById(R.id.recycle_view)).setLayoutManager(new LinearLayoutManager(getContext()));
        final RepeatAdapter repeatAdapter = new RepeatAdapter(repeatList);
        repeatAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                RepeatDialog.m208initView$lambda0(this.f$0, repeatAdapter, baseQuickAdapter, view, i);
            }
        });
        ((RecyclerView) findViewById(R.id.recycle_view)).setAdapter(repeatAdapter);
    }
}
