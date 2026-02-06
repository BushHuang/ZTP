package com.xuehai.launcher.control.v2.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.xh.view.ToastUtil;
import com.xh.xhcore.common.util.DensityUtil;
import com.xuehai.launcher.common.widget.TimePickerWidget;
import com.xuehai.launcher.common.widget.ValueSelectView;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.data.util.DayUtils;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 @2\u00020\u0001:\u0002@AB\u0005¢\u0006\u0002\u0010\u0002J\u0013\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0002\u0010'J\b\u0010(\u001a\u00020)H\u0002J#\u0010*\u001a\u00020)2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010,\u001a\u00020\u000bH\u0002¢\u0006\u0002\u0010-J\b\u0010.\u001a\u00020)H\u0016J\u0018\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u00182\u0006\u00102\u001a\u00020\u0018H\u0002J\b\u00103\u001a\u000200H\u0002J+\u00104\u001a\u0002002\u0006\u00105\u001a\u00020\u00182\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u00106\u001a\u00020)H\u0002¢\u0006\u0002\u00107J\u0010\u00108\u001a\u0002002\u0006\u00109\u001a\u00020:H\u0016J\b\u0010;\u001a\u000200H\u0002J\b\u0010<\u001a\u000200H\u0002J\b\u0010=\u001a\u000200H\u0002J\u0010\u0010>\u001a\u0002002\u0006\u0010?\u001a\u00020\u0018H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082.¢\u0006\u0004\n\u0002\u0010\fR\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082.¢\u0006\u0004\n\u0002\u0010\fR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0015R\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0015R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0015R\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0015R\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082.¢\u0006\u0004\n\u0002\u0010\fR\u000e\u0010\u001d\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082.¢\u0006\u0004\n\u0002\u0010\fR\u000e\u0010\u001f\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020#X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020#X\u0082.¢\u0006\u0002\n\u0000¨\u0006B"}, d2 = {"Lcom/xuehai/launcher/control/v2/utils/SelectControlTimeDialog;", "Lcom/xuehai/launcher/control/v2/utils/BaseDialog;", "()V", "checkTimeRange", "", "getCheckTimeRange", "()Z", "setCheckTimeRange", "(Z)V", "defaultMinutes", "", "", "[Ljava/lang/String;", "endHourArray", "endMinArray", "endPickerTime", "Lcom/xuehai/launcher/common/widget/TimePickerWidget$PickerTime;", "listener", "Lcom/xuehai/launcher/control/v2/utils/SelectControlTimeDialog$IOnCallbackSelectTime;", "mDefaultEndMin", "", "Ljava/lang/Long;", "mDefaultStartMin", "overHourWheel", "Lcom/xuehai/launcher/common/widget/ValueSelectView;", "overMinWheel", "rangEndTime", "rangStartTime", "startHourArray", "startHourWheel", "startMinArray", "startMinWheel", "startPickerTime", "titleText", "tvCancel", "Landroid/widget/TextView;", "tvConfirm", "tvTitle", "buildArrayAndFull", "()[Ljava/lang/String;", "getCallbackTime", "", "getIndex", "arrays", "value", "([Ljava/lang/String;Ljava/lang/String;)I", "getLayoutId", "initDefaultTime", "", "hourWheel", "minWheel", "initHourAndMinArray", "initPicker", "numberPicker", "position", "(Lcom/xuehai/launcher/common/widget/ValueSelectView;[Ljava/lang/String;I)V", "initView", "view", "Landroid/view/View;", "initWheel", "resetEnt", "resetStart", "setWheel", "wheelView", "Companion", "IOnCallbackSelectTime", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SelectControlTimeDialog extends BaseDialog {

    public static final Companion INSTANCE = new Companion(null);
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private boolean checkTimeRange;
    private final String[] defaultMinutes;
    private String[] endHourArray;
    private String[] endMinArray;
    private TimePickerWidget.PickerTime endPickerTime;
    private IOnCallbackSelectTime listener;
    private Long mDefaultEndMin;
    private Long mDefaultStartMin;
    private ValueSelectView overHourWheel;
    private ValueSelectView overMinWheel;
    private Long rangEndTime;
    private Long rangStartTime;
    private String[] startHourArray;
    private ValueSelectView startHourWheel;
    private String[] startMinArray;
    private ValueSelectView startMinWheel;
    private TimePickerWidget.PickerTime startPickerTime;
    private String titleText;
    private TextView tvCancel;
    private TextView tvConfirm;
    private TextView tvTitle;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bJ(\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\bJ8\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\b¨\u0006\u0011"}, d2 = {"Lcom/xuehai/launcher/control/v2/utils/SelectControlTimeDialog$Companion;", "", "()V", "createTimeControlSelector", "Lcom/xuehai/launcher/control/v2/utils/SelectControlTimeDialog;", "titleText", "", "listener", "Lcom/xuehai/launcher/control/v2/utils/SelectControlTimeDialog$IOnCallbackSelectTime;", "startMin", "", "endMin", "newInstance", "startTime", "endTime", "rangStartTime", "rangEndTime", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SelectControlTimeDialog createTimeControlSelector(String titleText, long startMin, long endMin, IOnCallbackSelectTime listener) {
            Intrinsics.checkNotNullParameter(titleText, "titleText");
            long jFloorToDayStart = DayUtils.floorToDayStart(System.currentTimeMillis());
            return newInstance(titleText, (startMin * 60000) + jFloorToDayStart, jFloorToDayStart + (60000 * endMin), 0L, 1439L, listener);
        }

        public final SelectControlTimeDialog createTimeControlSelector(String titleText, IOnCallbackSelectTime listener) {
            Intrinsics.checkNotNullParameter(titleText, "titleText");
            return createTimeControlSelector(titleText, 0L, 0L, listener);
        }

        public final SelectControlTimeDialog newInstance(String titleText, long startTime, long endTime, long rangStartTime, long rangEndTime, IOnCallbackSelectTime listener) {
            Intrinsics.checkNotNullParameter(titleText, "titleText");
            SelectControlTimeDialog selectControlTimeDialog = new SelectControlTimeDialog();
            selectControlTimeDialog.listener = listener;
            selectControlTimeDialog.titleText = titleText;
            selectControlTimeDialog.mDefaultEndMin = Long.valueOf(endTime);
            selectControlTimeDialog.mDefaultStartMin = Long.valueOf(startTime);
            selectControlTimeDialog.rangStartTime = Long.valueOf(rangStartTime);
            selectControlTimeDialog.rangEndTime = Long.valueOf(rangEndTime);
            return selectControlTimeDialog;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/xuehai/launcher/control/v2/utils/SelectControlTimeDialog$IOnCallbackSelectTime;", "", "callbackTime", "", "startTime", "", "endTime", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface IOnCallbackSelectTime {
        void callbackTime(long startTime, long endTime);
    }

    public SelectControlTimeDialog() {
        super(false, false);
        this.checkTimeRange = true;
        this.defaultMinutes = buildArrayAndFull();
    }

    private final String[] buildArrayAndFull() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 60; i++) {
            if (i < 10) {
                StringBuilder sb = new StringBuilder();
                sb.append('0');
                sb.append(i);
                arrayList.add(sb.toString());
            } else {
                arrayList.add(String.valueOf(i));
            }
        }
        Object[] array = arrayList.toArray(new String[0]);
        if (array != null) {
            return (String[]) array;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }

    private final int getCallbackTime() throws NumberFormatException {
        ValueSelectView valueSelectView = this.startHourWheel;
        ValueSelectView valueSelectView2 = null;
        if (valueSelectView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startHourWheel");
            valueSelectView = null;
        }
        int i = Integer.parseInt(valueSelectView.getCenterValue());
        ValueSelectView valueSelectView3 = this.startMinWheel;
        if (valueSelectView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startMinWheel");
            valueSelectView3 = null;
        }
        int i2 = Integer.parseInt(valueSelectView3.getCenterValue());
        ValueSelectView valueSelectView4 = this.overHourWheel;
        if (valueSelectView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("overHourWheel");
            valueSelectView4 = null;
        }
        int i3 = Integer.parseInt(valueSelectView4.getCenterValue());
        ValueSelectView valueSelectView5 = this.overMinWheel;
        if (valueSelectView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("overMinWheel");
        } else {
            valueSelectView2 = valueSelectView5;
        }
        int i4 = (i * 60) + i2;
        int i5 = (i3 * 60) + Integer.parseInt(valueSelectView2.getCenterValue());
        long currentDayTime = DateTimeUtils.INSTANCE.getCurrentDayTime();
        if (!this.checkTimeRange || i5 > i4) {
            IOnCallbackSelectTime iOnCallbackSelectTime = this.listener;
            if (iOnCallbackSelectTime == null) {
                return 1;
            }
            iOnCallbackSelectTime.callbackTime((i4 * 60 * 1000) + currentDayTime, currentDayTime + (i5 * 60 * 1000));
            return 1;
        }
        Context context = getContext();
        if (context == null) {
            return 0;
        }
        ToastUtil.showShort(context, "结束时间要大于开始时间哟");
        return 0;
    }

    private final int getIndex(String[] arrays, String value) {
        int length = arrays.length;
        for (int i = 0; i < length; i++) {
            if (TextUtils.equals(arrays[i], value)) {
                return i;
            }
        }
        return 0;
    }

    private final void initDefaultTime(ValueSelectView hourWheel, ValueSelectView minWheel) {
        Resources resources;
        Pair<Float, Integer> pair = new Pair<>(Float.valueOf(DensityUtil.sp2px(24.0f)), Integer.valueOf(Color.parseColor("#FF000000")));
        Pair<Float, Integer> pair2 = new Pair<>(Float.valueOf(DensityUtil.sp2px(22.0f)), Integer.valueOf(Color.parseColor("#66000000")));
        Context context = getContext();
        Float fValueOf = (context == null || (resources = context.getResources()) == null) ? null : Float.valueOf(resources.getDimension(R.dimen.dp_168));
        hourWheel.setCenterPaint(pair, pair2, fValueOf != null ? fValueOf.floatValue() : 0.0f);
        minWheel.setCenterPaint(pair, pair2, fValueOf != null ? fValueOf.floatValue() : 0.0f);
    }

    private final void initHourAndMinArray() {
        this.startMinArray = new String[0];
        this.startHourArray = new String[0];
        this.endMinArray = new String[0];
        this.endHourArray = new String[0];
        DateTimeUtils dateTimeUtils = DateTimeUtils.INSTANCE;
        Long l = this.rangStartTime;
        TimePickerWidget.PickerTime pickerTime = new TimePickerWidget.PickerTime(dateTimeUtils.getStrFromMin(l != null ? l.longValue() : 0L), "23:59");
        this.startPickerTime = pickerTime;
        ValueSelectView valueSelectView = null;
        if (pickerTime == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startPickerTime");
            pickerTime = null;
        }
        String[] hours = pickerTime.getHours();
        Intrinsics.checkNotNullExpressionValue(hours, "startPickerTime.hours");
        this.startHourArray = hours;
        TimePickerWidget.PickerTime pickerTime2 = this.startPickerTime;
        if (pickerTime2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startPickerTime");
            pickerTime2 = null;
        }
        String[] startMinutes = pickerTime2.getStartMinutes();
        Intrinsics.checkNotNullExpressionValue(startMinutes, "startPickerTime.startMinutes");
        this.startMinArray = startMinutes;
        DateTimeUtils dateTimeUtils2 = DateTimeUtils.INSTANCE;
        Long l2 = this.rangEndTime;
        TimePickerWidget.PickerTime pickerTime3 = new TimePickerWidget.PickerTime("00:00", dateTimeUtils2.getStrFromMin(l2 != null ? l2.longValue() : 0L));
        this.endPickerTime = pickerTime3;
        if (pickerTime3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endPickerTime");
            pickerTime3 = null;
        }
        String[] hours2 = pickerTime3.getHours();
        Intrinsics.checkNotNullExpressionValue(hours2, "endPickerTime.hours");
        this.endHourArray = hours2;
        TimePickerWidget.PickerTime pickerTime4 = this.endPickerTime;
        if (pickerTime4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endPickerTime");
            pickerTime4 = null;
        }
        String[] endMinutes = pickerTime4.getEndMinutes();
        Intrinsics.checkNotNullExpressionValue(endMinutes, "endPickerTime.endMinutes");
        this.endMinArray = endMinutes;
        ValueSelectView valueSelectView2 = this.startHourWheel;
        if (valueSelectView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startHourWheel");
            valueSelectView2 = null;
        }
        valueSelectView2.setOnValueChangedListener(new ValueSelectView.OnValueChangedListener() {
            @Override
            public void onValueChanged(String value, int index) {
                Intrinsics.checkNotNullParameter(value, "value");
                SelectControlTimeDialog.this.resetStart();
            }
        });
        ValueSelectView valueSelectView3 = this.overHourWheel;
        if (valueSelectView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("overHourWheel");
        } else {
            valueSelectView = valueSelectView3;
        }
        valueSelectView.setOnValueChangedListener(new ValueSelectView.OnValueChangedListener() {
            @Override
            public void onValueChanged(String value, int index) {
                Intrinsics.checkNotNullParameter(value, "value");
                SelectControlTimeDialog.this.resetEnt();
            }
        });
        resetStart();
        resetEnt();
    }

    private final void initPicker(ValueSelectView numberPicker, String[] arrays, int position) {
        numberPicker.setValues(ArraysKt.toList(arrays));
        numberPicker.setNeedLooper(true);
        numberPicker.setSelect(position);
    }

    private static final void m858initView$lambda0(SelectControlTimeDialog selectControlTimeDialog, View view) {
        Intrinsics.checkNotNullParameter(selectControlTimeDialog, "this$0");
        selectControlTimeDialog.dismiss();
    }

    private static final void m859initView$lambda1(SelectControlTimeDialog selectControlTimeDialog, View view) {
        Intrinsics.checkNotNullParameter(selectControlTimeDialog, "this$0");
        if (selectControlTimeDialog.getCallbackTime() > 0) {
            selectControlTimeDialog.dismiss();
        }
    }

    private final void initWheel() {
        ValueSelectView valueSelectView = this.startHourWheel;
        ValueSelectView valueSelectView2 = null;
        if (valueSelectView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startHourWheel");
            valueSelectView = null;
        }
        setWheel(valueSelectView);
        ValueSelectView valueSelectView3 = this.startMinWheel;
        if (valueSelectView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startMinWheel");
            valueSelectView3 = null;
        }
        setWheel(valueSelectView3);
        ValueSelectView valueSelectView4 = this.overHourWheel;
        if (valueSelectView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("overHourWheel");
            valueSelectView4 = null;
        }
        setWheel(valueSelectView4);
        ValueSelectView valueSelectView5 = this.overMinWheel;
        if (valueSelectView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("overMinWheel");
            valueSelectView5 = null;
        }
        setWheel(valueSelectView5);
        ValueSelectView valueSelectView6 = this.startHourWheel;
        if (valueSelectView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startHourWheel");
            valueSelectView6 = null;
        }
        ValueSelectView valueSelectView7 = this.startMinWheel;
        if (valueSelectView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startMinWheel");
            valueSelectView7 = null;
        }
        initDefaultTime(valueSelectView6, valueSelectView7);
        ValueSelectView valueSelectView8 = this.overHourWheel;
        if (valueSelectView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("overHourWheel");
            valueSelectView8 = null;
        }
        ValueSelectView valueSelectView9 = this.overMinWheel;
        if (valueSelectView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("overMinWheel");
        } else {
            valueSelectView2 = valueSelectView9;
        }
        initDefaultTime(valueSelectView8, valueSelectView2);
        initHourAndMinArray();
    }

    private final void resetEnt() {
        String[] strArr;
        int index;
        ValueSelectView valueSelectView = this.overHourWheel;
        ValueSelectView valueSelectView2 = null;
        if (valueSelectView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("overHourWheel");
            valueSelectView = null;
        }
        String centerValue = valueSelectView.getCenterValue();
        ValueSelectView valueSelectView3 = this.overMinWheel;
        if (valueSelectView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("overMinWheel");
            valueSelectView3 = null;
        }
        String centerValue2 = valueSelectView3.getCenterValue();
        int index2 = 0;
        if (centerValue.length() == 0) {
            DateTimeUtils dateTimeUtils = DateTimeUtils.INSTANCE;
            Long l = this.mDefaultEndMin;
            Object[] array = StringsKt.split$default((CharSequence) dateTimeUtils.transformDateTextToHHmm(l != null ? l.longValue() : 0L), new String[]{":"}, false, 0, 6, (Object) null).toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }
            strArr = (String[]) array;
        } else {
            if (!(centerValue2.length() == 0)) {
                Object[] array2 = StringsKt.split$default((CharSequence) (centerValue + ':' + centerValue2), new String[]{":"}, false, 0, 6, (Object) null).toArray(new String[0]);
                if (array2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                }
                strArr = (String[]) array2;
            }
        }
        String[] strArr2 = this.endHourArray;
        if (strArr2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endHourArray");
            strArr2 = null;
        }
        String[] strArr3 = this.endMinArray;
        if (strArr3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endMinArray");
            strArr3 = null;
        }
        if (strArr.length == 2) {
            index2 = getIndex(strArr2, strArr[0]);
            String[] strArr4 = this.endHourArray;
            if (strArr4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("endHourArray");
                strArr4 = null;
            }
            if (index2 < strArr4.length - 1) {
                strArr3 = this.defaultMinutes;
            }
            index = getIndex(strArr3, strArr[1]);
        } else {
            index = 0;
        }
        ValueSelectView valueSelectView4 = this.overHourWheel;
        if (valueSelectView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("overHourWheel");
            valueSelectView4 = null;
        }
        initPicker(valueSelectView4, strArr2, index2);
        ValueSelectView valueSelectView5 = this.overMinWheel;
        if (valueSelectView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("overMinWheel");
        } else {
            valueSelectView2 = valueSelectView5;
        }
        initPicker(valueSelectView2, strArr3, index);
    }

    private final void resetStart() {
        String[] strArr;
        int index;
        ValueSelectView valueSelectView = this.startHourWheel;
        ValueSelectView valueSelectView2 = null;
        if (valueSelectView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startHourWheel");
            valueSelectView = null;
        }
        String centerValue = valueSelectView.getCenterValue();
        ValueSelectView valueSelectView3 = this.startMinWheel;
        if (valueSelectView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startMinWheel");
            valueSelectView3 = null;
        }
        String centerValue2 = valueSelectView3.getCenterValue();
        int index2 = 0;
        if (centerValue.length() == 0) {
            DateTimeUtils dateTimeUtils = DateTimeUtils.INSTANCE;
            Long l = this.mDefaultStartMin;
            Object[] array = StringsKt.split$default((CharSequence) dateTimeUtils.transformDateTextToHHmm(l != null ? l.longValue() : 0L), new String[]{":"}, false, 0, 6, (Object) null).toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }
            strArr = (String[]) array;
        } else {
            if (!(centerValue2.length() == 0)) {
                Object[] array2 = StringsKt.split$default((CharSequence) (centerValue + ':' + centerValue2), new String[]{":"}, false, 0, 6, (Object) null).toArray(new String[0]);
                if (array2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                }
                strArr = (String[]) array2;
            }
        }
        String[] strArr2 = this.startHourArray;
        if (strArr2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startHourArray");
            strArr2 = null;
        }
        String[] strArr3 = this.startMinArray;
        if (strArr3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startMinArray");
            strArr3 = null;
        }
        if (strArr.length == 2) {
            index2 = getIndex(strArr2, strArr[0]);
            if (index2 != 0) {
                strArr3 = this.defaultMinutes;
            }
            index = getIndex(strArr3, strArr[1]);
        } else {
            index = 0;
        }
        ValueSelectView valueSelectView4 = this.startHourWheel;
        if (valueSelectView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startHourWheel");
            valueSelectView4 = null;
        }
        initPicker(valueSelectView4, strArr2, index2);
        ValueSelectView valueSelectView5 = this.startMinWheel;
        if (valueSelectView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startMinWheel");
        } else {
            valueSelectView2 = valueSelectView5;
        }
        initPicker(valueSelectView2, strArr3, index);
    }

    private final void setWheel(ValueSelectView wheelView) {
        wheelView.setNeedLooper(false);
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

    public final boolean getCheckTimeRange() {
        return this.checkTimeRange;
    }

    @Override
    public int getLayoutId() {
        return R.layout.dialog_select_time;
    }

    @Override
    public void initView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewFindViewById = view.findViewById(R.id.wheel_startHour);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "view.findViewById(R.id.wheel_startHour)");
        this.startHourWheel = (ValueSelectView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.wheel_startMin);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "view.findViewById(R.id.wheel_startMin)");
        this.startMinWheel = (ValueSelectView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.wheel_overHour);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "view.findViewById(R.id.wheel_overHour)");
        this.overHourWheel = (ValueSelectView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.wheel_overMin);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "view.findViewById(R.id.wheel_overMin)");
        this.overMinWheel = (ValueSelectView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R.id.tv_dialog_cancel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "view.findViewById(R.id.tv_dialog_cancel)");
        this.tvCancel = (TextView) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(R.id.tv_dialog_confirm);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "view.findViewById(R.id.tv_dialog_confirm)");
        this.tvConfirm = (TextView) viewFindViewById6;
        View viewFindViewById7 = view.findViewById(R.id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "view.findViewById(R.id.tv_title)");
        TextView textView = (TextView) viewFindViewById7;
        this.tvTitle = textView;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            textView = null;
        }
        String str = this.titleText;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleText");
            str = null;
        }
        textView.setText(str);
        TextView textView3 = this.tvCancel;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCancel");
            textView3 = null;
        }
        textView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                SelectControlTimeDialog.m858initView$lambda0(this.f$0, view2);
            }
        });
        TextView textView4 = this.tvConfirm;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvConfirm");
        } else {
            textView2 = textView4;
        }
        textView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                SelectControlTimeDialog.m859initView$lambda1(this.f$0, view2);
            }
        });
        initWheel();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final void setCheckTimeRange(boolean z) {
        this.checkTimeRange = z;
    }
}
