package com.xh.module.taskrewardstu.modules.plan.helper;

import android.content.Context;
import android.content.DialogInterface;
import com.xh.module.taskrewardstu.modules.plan.dialog.StudyPlanDownDialog;
import com.xh.module.taskrewardstu.modules.plan.helper.StudyPlanDownHelper;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/content/Context;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
final class StudyPlanDownHelper$showDownDialog$2$1 extends Lambda implements Function1<Context, Unit> {
    final StudyPlanDownHelper.PlanDownResponse $data;

    StudyPlanDownHelper$showDownDialog$2$1(StudyPlanDownHelper.PlanDownResponse planDownResponse) {
        super(1);
        this.$data = planDownResponse;
    }

    private static final void m130invoke$lambda3$lambda2$lambda0(DialogInterface dialogInterface) {
        StudyPlanDownHelper studyPlanDownHelper = StudyPlanDownHelper.INSTANCE;
        StudyPlanDownHelper.studyPlanDownDialog = null;
    }

    private static final void m131invoke$lambda3$lambda2$lambda1(DialogInterface dialogInterface) {
        StudyPlanDownHelper studyPlanDownHelper = StudyPlanDownHelper.INSTANCE;
        StudyPlanDownHelper.studyPlanDownDialog = null;
    }

    @Override
    public Unit invoke(Context context) {
        invoke2(context);
        return Unit.INSTANCE;
    }

    public final void invoke2(Context context) {
        Unit unit;
        Intrinsics.checkNotNullParameter(context, "it");
        StudyPlanDownHelper.PlanDownResponse planDownResponse = this.$data;
        try {
            Result.Companion companion = Result.INSTANCE;
            StudyPlanDownHelper studyPlanDownHelper = StudyPlanDownHelper.INSTANCE;
            StudyPlanDownDialog studyPlanDownDialogNewInstance = StudyPlanDownDialog.INSTANCE.newInstance(context, planDownResponse);
            studyPlanDownDialogNewInstance.setOnDismissListener(new DialogInterface.OnDismissListener() {
                @Override
                public final void onDismiss(DialogInterface dialogInterface) {
                    StudyPlanDownHelper$showDownDialog$2$1.m130invoke$lambda3$lambda2$lambda0(dialogInterface);
                }
            });
            studyPlanDownDialogNewInstance.setOnCancelListener(new DialogInterface.OnCancelListener() {
                @Override
                public final void onCancel(DialogInterface dialogInterface) {
                    StudyPlanDownHelper$showDownDialog$2$1.m131invoke$lambda3$lambda2$lambda1(dialogInterface);
                }
            });
            StudyPlanDownHelper.studyPlanDownDialog = studyPlanDownDialogNewInstance;
            StudyPlanDownDialog studyPlanDownDialog = StudyPlanDownHelper.studyPlanDownDialog;
            if (studyPlanDownDialog == null) {
                unit = null;
            } else {
                studyPlanDownDialog.show();
                unit = Unit.INSTANCE;
            }
            Result.m1512constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
    }
}
