package com.xuehai.launcher.control.v2.widget;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.xh.xhcore.common.util.DensityUtil;
import com.xuehai.launcher.common.widget.ValueUnitLineSelectView;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.v2.data.ControlStatus;
import com.xuehai.launcher.control.v2.utils.RelieveCallback;
import com.zaze.utils.ZOnClickHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u001e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0012\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005H\u0002J\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/xuehai/launcher/control/v2/widget/TempRelieveControlDialog;", "Landroid/app/Dialog;", "context", "Landroid/content/Context;", "packageName", "", "callback", "Lcom/xuehai/launcher/control/v2/utils/RelieveCallback;", "(Landroid/content/Context;Ljava/lang/String;Lcom/xuehai/launcher/control/v2/utils/RelieveCallback;)V", "getCallback", "()Lcom/xuehai/launcher/control/v2/utils/RelieveCallback;", "getPackageName", "()Ljava/lang/String;", "getArraysData", "", "length", "", "isRemoveFirst", "", "getTimeValue", "", "value", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TempRelieveControlDialog extends Dialog {
    private final RelieveCallback callback;
    private final String packageName;

    public TempRelieveControlDialog(Context context, String str, RelieveCallback relieveCallback) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "packageName");
        this.packageName = str;
        this.callback = relieveCallback;
    }

    private final List<String> getArraysData(int length, boolean isRemoveFirst) {
        ArrayList arrayList = new ArrayList();
        if (length >= 0) {
            int i = 0;
            while (true) {
                if (i != 0 || !isRemoveFirst) {
                    arrayList.add(String.valueOf(i));
                }
                if (i == length) {
                    break;
                }
                i++;
            }
        }
        return arrayList;
    }

    private final long getTimeValue(String value) {
        Object objM1512constructorimpl;
        String str = value;
        if (str == null || str.length() == 0) {
            return 0L;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(Long.valueOf(Long.parseLong(value)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1518isFailureimpl(objM1512constructorimpl)) {
            objM1512constructorimpl = null;
        }
        Long l = (Long) objM1512constructorimpl;
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    private static final void m896onCreate$lambda0(TempRelieveControlDialog tempRelieveControlDialog, View view) {
        Intrinsics.checkNotNullParameter(tempRelieveControlDialog, "this$0");
        tempRelieveControlDialog.dismiss();
    }

    private static final void m897onCreate$lambda1(View view, TempRelieveControlDialog tempRelieveControlDialog, View view2) {
        Intrinsics.checkNotNullParameter(tempRelieveControlDialog, "this$0");
        long j = 60;
        long timeValue = (tempRelieveControlDialog.getTimeValue(((ValueUnitLineSelectView) view.findViewById(R.id.select_days)).getCenterValue()) * 24 * j) + (tempRelieveControlDialog.getTimeValue(((ValueUnitLineSelectView) view.findViewById(R.id.select_hours)).getCenterValue()) * j) + tempRelieveControlDialog.getTimeValue(((ValueUnitLineSelectView) view.findViewById(R.id.select_mins)).getCenterValue());
        RelieveCallback relieveCallback = tempRelieveControlDialog.callback;
        if (relieveCallback != null) {
            relieveCallback.switchStateCallback(tempRelieveControlDialog.packageName, ControlStatus.OPEN_CONTROL, Long.valueOf(timeValue));
        }
        tempRelieveControlDialog.dismiss();
    }

    public final RelieveCallback getCallback() {
        return this.callback;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) throws Resources.NotFoundException {
        super.onCreate(savedInstanceState);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(R.color.transparent);
        }
        final View viewInflate = getLayoutInflater().inflate(R.layout.dialog_select_temp_relieve_time, (ViewGroup) null);
        List<String> arraysData = getArraysData(6, false);
        final List<String> arraysData2 = getArraysData(24, false);
        final List<String> arraysData3 = getArraysData(59, false);
        final List listMutableListOf = CollectionsKt.mutableListOf("0");
        final List<String> arraysData4 = getArraysData(59, true);
        Pair<Float, Integer> pair = new Pair<>(Float.valueOf(DensityUtil.sp2px(24.0f)), Integer.valueOf(Color.parseColor("#FF000000")));
        Pair<Float, Integer> pair2 = new Pair<>(Float.valueOf(DensityUtil.sp2px(22.0f)), Integer.valueOf(Color.parseColor("#66000000")));
        float dimension = getContext().getResources().getDimension(R.dimen.dp_168);
        ((ValueUnitLineSelectView) viewInflate.findViewById(R.id.select_mins)).setCenterPaint(pair, pair2, dimension);
        ((ValueUnitLineSelectView) viewInflate.findViewById(R.id.select_hours)).setCenterPaint(pair, pair2, dimension);
        ((ValueUnitLineSelectView) viewInflate.findViewById(R.id.select_days)).setCenterPaint(pair, pair2, dimension);
        ((ValueUnitLineSelectView) viewInflate.findViewById(R.id.select_days)).setUnitName("天");
        ((ValueUnitLineSelectView) viewInflate.findViewById(R.id.select_days)).setValues(arraysData);
        ((ValueUnitLineSelectView) viewInflate.findViewById(R.id.select_hours)).setUnitName("小时");
        ((ValueUnitLineSelectView) viewInflate.findViewById(R.id.select_hours)).setValues(arraysData2);
        ((ValueUnitLineSelectView) viewInflate.findViewById(R.id.select_mins)).setUnitName("分钟");
        ((ValueUnitLineSelectView) viewInflate.findViewById(R.id.select_mins)).setValues(arraysData4);
        ((ValueUnitLineSelectView) viewInflate.findViewById(R.id.select_days)).setOnValueChangedListener(new ValueUnitLineSelectView.OnValueChangedListener() {
            @Override
            public void onValueChanged(String value, int index) {
                Intrinsics.checkNotNullParameter(value, "value");
                ((ValueUnitLineSelectView) viewInflate.findViewById(R.id.select_hours)).setValues(arraysData2);
                ((ValueUnitLineSelectView) viewInflate.findViewById(R.id.select_mins)).setValues(arraysData3);
            }
        });
        ((ValueUnitLineSelectView) viewInflate.findViewById(R.id.select_hours)).setOnValueChangedListener(new ValueUnitLineSelectView.OnValueChangedListener() {
            @Override
            public void onValueChanged(String value, int index) {
                Intrinsics.checkNotNullParameter(value, "value");
                if (index != 0) {
                    if (index == arraysData2.size() - 1) {
                        ((ValueUnitLineSelectView) viewInflate.findViewById(R.id.select_mins)).setValues(listMutableListOf);
                        return;
                    } else {
                        ((ValueUnitLineSelectView) viewInflate.findViewById(R.id.select_mins)).setValues(arraysData3);
                        return;
                    }
                }
                if (this.getTimeValue(((ValueUnitLineSelectView) viewInflate.findViewById(R.id.select_days)).getCenterValue()) > 0) {
                    ((ValueUnitLineSelectView) viewInflate.findViewById(R.id.select_mins)).setValues(arraysData3);
                } else {
                    ((ValueUnitLineSelectView) viewInflate.findViewById(R.id.select_mins)).setValues(arraysData4);
                }
            }
        });
        ZOnClickHelper.setOnClickListener((TextView) viewInflate.findViewById(R.id.tv_cancel), new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                TempRelieveControlDialog.m896onCreate$lambda0(this.f$0, view);
            }
        });
        ZOnClickHelper.setOnClickListener((TextView) viewInflate.findViewById(R.id.tv_sure), new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                TempRelieveControlDialog.m897onCreate$lambda1(viewInflate, this, view);
            }
        });
        setContentView(viewInflate);
    }
}
