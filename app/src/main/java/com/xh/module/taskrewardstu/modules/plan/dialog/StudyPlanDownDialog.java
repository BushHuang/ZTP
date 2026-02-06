package com.xh.module.taskrewardstu.modules.plan.dialog;

import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.modules.RouterManager;
import com.xh.module.taskrewardstu.modules.plan.helper.StudyPlanDownHelper;
import com.xh.module.taskrewardstu.modules.plan.util.ScreenUtils;
import com.xh.response.libcommon.extension.ToastExtendKt;
import com.xh.response.libcommon.extension.ViewExtendKt;
import com.xh.xhcore.common.http.strategy.LogUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005J\u0006\u0010\n\u001a\u00020\bJ\b\u0010\u000b\u001a\u00020\bH\u0002J\u0006\u0010\f\u001a\u00020\bJ\u0012\u0010\r\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0014J\b\u0010\u0010\u001a\u00020\bH\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/plan/dialog/StudyPlanDownDialog;", "Landroid/app/Dialog;", "realContext", "Landroid/content/Context;", "data", "Lcom/xh/module/taskrewardstu/modules/plan/helper/StudyPlanDownHelper$PlanDownResponse;", "(Landroid/content/Context;Lcom/xh/module/taskrewardstu/modules/plan/helper/StudyPlanDownHelper$PlanDownResponse;)V", "changeData", "", "newData", "initListener", "initParams", "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "updateView", "Companion", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StudyPlanDownDialog extends Dialog {

    public static final Companion INSTANCE = new Companion(null);
    private static final int SHOW_MAX = 999;
    private StudyPlanDownHelper.PlanDownResponse data;
    private final Context realContext;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/plan/dialog/StudyPlanDownDialog$Companion;", "", "()V", "SHOW_MAX", "", "newInstance", "Lcom/xh/module/taskrewardstu/modules/plan/dialog/StudyPlanDownDialog;", "context", "Landroid/content/Context;", "data", "Lcom/xh/module/taskrewardstu/modules/plan/helper/StudyPlanDownHelper$PlanDownResponse;", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final StudyPlanDownDialog newInstance(Context context, StudyPlanDownHelper.PlanDownResponse data) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(data, "data");
            return new StudyPlanDownDialog(context, data);
        }
    }

    public StudyPlanDownDialog(Context context, StudyPlanDownHelper.PlanDownResponse planDownResponse) {
        super(context, R.style.TaskRewardStu_TransparentDialog);
        Intrinsics.checkNotNullParameter(context, "realContext");
        Intrinsics.checkNotNullParameter(planDownResponse, "data");
        this.realContext = context;
        this.data = planDownResponse;
    }

    private final void initParams() {
        Window window;
        if (!(this.realContext instanceof Application) || (window = getWindow()) == null) {
            return;
        }
        window.getDecorView().setSystemUiVisibility(ScreenUtils.INSTANCE.addLayoutFullScreen(window, true));
        if (Build.VERSION.SDK_INT >= 26) {
            window.setType(2038);
        } else {
            window.setType(2003);
        }
        window.setGravity(17);
    }

    private final void updateView() {
        TextView textView = (TextView) findViewById(R.id.tv_name);
        if (textView != null) {
            String planName = this.data.getPlanName();
            textView.setText(planName == null ? "" : planName);
        }
        TextView textView2 = (TextView) findViewById(R.id.tv_time);
        if (textView2 != null) {
            Long studyDuration = this.data.getStudyDuration();
            long jLongValue = studyDuration == null ? 0L : studyDuration.longValue();
            textView2.setText(jLongValue > 999 ? "999+" : String.valueOf(jLongValue));
        }
        TextView textView3 = (TextView) findViewById(R.id.tv_exceed);
        if (textView3 != null) {
            String exceed = this.data.getExceed();
            textView3.setText(exceed == null ? "" : exceed);
        }
        TextView textView4 = (TextView) findViewById(R.id.tv_finishDay);
        if (textView4 == null) {
            return;
        }
        Long finishDay = this.data.getFinishDay();
        long jLongValue2 = finishDay != null ? finishDay.longValue() : 0L;
        textView4.setText(jLongValue2 > 999 ? "999+" : String.valueOf(jLongValue2));
    }

    public final void changeData(StudyPlanDownHelper.PlanDownResponse newData) {
        Intrinsics.checkNotNullParameter(newData, "newData");
        this.data = newData;
        updateView();
    }

    public final void initListener() {
        View viewFindViewById = findViewById(R.id.iv_close);
        if (viewFindViewById != null) {
            ViewExtendKt.shakeClickNoMsg(viewFindViewById, new Function1<View, Unit>() {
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
                    StudyPlanDownDialog.this.dismiss();
                }
            });
        }
        View viewFindViewById2 = findViewById(R.id.tv_show_off);
        if (viewFindViewById2 == null) {
            return;
        }
        ViewExtendKt.shakeClickNoMsg(viewFindViewById2, new Function1<View, Unit>() {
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
                String previewShareUrl$default = StudyPlanDownHelper.PlanDownResponse.getPreviewShareUrl$default(StudyPlanDownDialog.this.data, null, 1, null);
                String str = previewShareUrl$default;
                if (str == null || StringsKt.isBlank(str)) {
                    ToastExtendKt.toast$default("炫耀地址为空，请稍后再试", false, 1, (Object) null);
                    return;
                }
                LogUtils.INSTANCE.i(Intrinsics.stringPlus("访问地址->", previewShareUrl$default));
                RouterManager.INSTANCE.openStudyPlanWeb(previewShareUrl$default);
                StudyPlanDownDialog.this.dismiss();
            }
        });
    }

    public final void initView() {
        updateView();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.taskrewardstu_dialog_study_plan_down);
        initParams();
        initView();
        initListener();
    }
}
