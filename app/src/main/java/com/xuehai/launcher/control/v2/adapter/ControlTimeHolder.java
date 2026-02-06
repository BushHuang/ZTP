package com.xuehai.launcher.control.v2.adapter;

import android.view.View;
import android.widget.TextView;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.v2.data.ControlTimeEntity;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001e\u0010\u000e\u001a\u00020\u000f2\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\b\u0012\u0004\u0012\u00020\u0012`\u0013R\u0019\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\n\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0014"}, d2 = {"Lcom/xuehai/launcher/control/v2/adapter/ControlTimeHolder;", "", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "controlTimeDaysTv", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "getControlTimeDaysTv", "()Landroid/widget/TextView;", "controlTimeDescTv", "getControlTimeDescTv", "getView", "()Landroid/view/View;", "buildTimeDesc", "", "timeList", "Ljava/util/ArrayList;", "Lcom/xuehai/launcher/control/v2/data/ControlTimeEntity$TimeRange;", "Lkotlin/collections/ArrayList;", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class ControlTimeHolder {
    private final TextView controlTimeDaysTv;
    private final TextView controlTimeDescTv;
    private final View view;

    public ControlTimeHolder(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
        this.controlTimeDaysTv = (TextView) view.findViewById(R.id.controlTimeDaysTv);
        this.controlTimeDescTv = (TextView) this.view.findViewById(R.id.controlTimeDescTv);
    }

    public final String buildTimeDesc(ArrayList<ControlTimeEntity.TimeRange> timeList) {
        Intrinsics.checkNotNullParameter(timeList, "timeList");
        StringBuffer stringBuffer = new StringBuffer();
        for (ControlTimeEntity.TimeRange timeRange : timeList) {
            if (stringBuffer.length() == 0) {
                stringBuffer.append(timeRange.timeFormat());
            } else {
                stringBuffer.append((char) 12289 + timeRange.timeFormat());
            }
        }
        String string = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "builder.toString()");
        return string;
    }

    public final TextView getControlTimeDaysTv() {
        return this.controlTimeDaysTv;
    }

    public final TextView getControlTimeDescTv() {
        return this.controlTimeDescTv;
    }

    public final View getView() {
        return this.view;
    }
}
