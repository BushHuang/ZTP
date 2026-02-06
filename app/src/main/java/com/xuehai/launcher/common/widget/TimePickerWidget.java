package com.xuehai.launcher.common.widget;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.xuehai.launcher.common.config.Permission;
import com.xuehai.launcher.common.widget.ValueSelectView;
import com.xuehai.launcher.component.R;
import com.xuehai.launcher.data.util.DayUtils;
import com.xuehai.service.date.DateUtil;
import com.zaze.utils.ZStringUtil;
import java.util.Arrays;
import java.util.Locale;

public class TimePickerWidget extends Dialog {
    private static final int END = 1;
    private static final int START = 0;
    private final String beginAt;
    private final boolean checkTimeRange;
    private int curStatus;
    private final String[] defaultMinutes;
    private final String endAt;
    private final String[] endHours;
    private final String[] endMinutes;
    private ValueSelectView hourPicker;
    private ValueSelectView minutePicker;
    private final String[] startHours;
    private final String[] startMinutes;
    private TextView timePickerCancelTv;
    private View timePickerEndLl;
    private TextView timePickerEndTv;
    private final TimePickerListener timePickerListener;
    private View timePickerStartLl;
    private TextView timePickerStartTv;
    private TextView timePickerSureTv;
    private TextView timePickerTitle;
    private final String title;

    public static class Builder {
        private String beginAt;
        private boolean cancelable = false;
        private boolean checkTimeRange = true;
        private String endAt;
        private String[] endHours;
        private String[] endMinutes;
        private PickerTime endPickerTime;
        private String[] startHours;
        private String[] startMinutes;
        private PickerTime startPickerTime;
        private TimePickerListener timePickerListener;
        private String title;

        private int getMaxHour(int i) {
            if (i < 0 || i > 23) {
                return 23;
            }
            return i;
        }

        private int getMaxMinute(int i) {
            if (i < 0 || i > 59) {
                return 59;
            }
            return i;
        }

        public Builder beginAt(long j) {
            this.beginAt = DateUtil.timeMillisToString(j, "HH:mm");
            return this;
        }

        public Builder beginAt(String str) {
            this.beginAt = str;
            return this;
        }

        public TimePickerWidget build(Context context, TimePickerListener timePickerListener) {
            if (this.startPickerTime == null) {
                this.startPickerTime = new PickerTime();
            }
            this.startHours = this.startPickerTime.getHours();
            this.startMinutes = this.startPickerTime.getStartMinutes();
            if (this.endPickerTime == null) {
                this.endPickerTime = new PickerTime();
            }
            this.endHours = this.endPickerTime.getHours();
            this.endMinutes = this.endPickerTime.getEndMinutes();
            if (TextUtils.isEmpty(this.beginAt)) {
                this.beginAt = this.startPickerTime.minTimeStr;
            }
            if (TextUtils.isEmpty(this.endAt)) {
                this.endAt = this.endPickerTime.maxTimeStr;
            }
            if (TextUtils.isEmpty(this.title)) {
                this.title = "时间选择";
            }
            this.timePickerListener = timePickerListener;
            return new TimePickerWidget(context, this);
        }

        public Builder cancelable(boolean z) {
            this.cancelable = z;
            return this;
        }

        public Builder checkTimeRange(boolean z) {
            this.checkTimeRange = z;
            return this;
        }

        public Builder endAt(long j) {
            this.endAt = DateUtil.timeMillisToString(j, "HH:mm");
            return this;
        }

        public Builder endAt(String str) {
            this.endAt = str;
            return this;
        }

        public Builder endPicker(String str, String str2) {
            if (Permission.checkPermission(8192L)) {
                str = "00:00";
                str2 = "23:59";
            }
            this.endPickerTime = new PickerTime(str, str2);
            return this;
        }

        public Builder startPicker(String str, String str2) {
            if (Permission.checkPermission(8192L)) {
                str = "00:00";
                str2 = "23:59";
            }
            this.startPickerTime = new PickerTime(str, str2);
            return this;
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }
    }

    public static class PickerTime {
        private int maxHour;
        private int maxMinute;
        private String maxTimeStr;
        private int minHour;
        private int minMinute;
        private String minTimeStr;

        public PickerTime() {
            this.minHour = 0;
            this.minMinute = 0;
            this.maxHour = 23;
            this.maxMinute = 59;
        }

        public PickerTime(int i, int i2, int i3, int i4) {
            this.minHour = i;
            this.minMinute = i2;
            this.maxHour = i3;
            this.maxMinute = i4;
        }

        public PickerTime(String str, String str2) {
            this.minTimeStr = str;
            this.maxTimeStr = str2;
            long jCalculateTimeHM = TimePickerWidget.calculateTimeHM(str);
            this.minHour = (int) (jCalculateTimeHM / 3600000);
            this.minMinute = (int) ((jCalculateTimeHM % 3600000) / 60000);
            long jCalculateTimeHM2 = TimePickerWidget.calculateTimeHM(str2);
            this.maxHour = (int) (jCalculateTimeHM2 / 3600000);
            this.maxMinute = (int) ((jCalculateTimeHM2 % 3600000) / 60000);
        }

        private String[] createArray(int i, int i2) {
            if (i2 < i) {
                return new String[0];
            }
            int i3 = (i2 - i) + 1;
            String[] strArr = new String[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                strArr[i4] = String.format(Locale.getDefault(), "%02d", Integer.valueOf(i + i4));
            }
            return strArr;
        }

        public String[] getEndMinutes() {
            return createArray(0, this.maxMinute);
        }

        public String[] getHours() {
            return createArray(this.minHour, this.maxHour);
        }

        public int getMaxHour() {
            return this.maxHour;
        }

        public int getMaxMinute() {
            return this.maxMinute;
        }

        public int getMinHour() {
            return this.minHour;
        }

        public int getMinMinute() {
            return this.minMinute;
        }

        public String[] getStartMinutes() {
            return createArray(this.minMinute, 59);
        }

        public void setMaxHour(int i) {
            this.maxHour = i;
        }

        public void setMaxMinute(int i) {
            this.maxMinute = i;
        }

        public void setMinHour(int i) {
            this.minHour = i;
        }

        public void setMinMinute(int i) {
            this.minMinute = i;
        }
    }

    public interface TimePickerListener {
        void onCancel();

        void onSure(Dialog dialog, long j, long j2);
    }

    private TimePickerWidget(Context context, Builder builder) {
        super(context);
        this.defaultMinutes = buildArrayAndFull(60);
        this.curStatus = 0;
        this.title = builder.title;
        this.beginAt = builder.beginAt;
        this.endAt = builder.endAt;
        this.startHours = builder.startHours;
        this.startMinutes = builder.startMinutes;
        this.endHours = builder.endHours;
        this.endMinutes = builder.endMinutes;
        this.timePickerListener = builder.timePickerListener;
        this.checkTimeRange = builder.checkTimeRange;
        setCancelable(builder.cancelable);
    }

    private String[] buildArrayAndFull(int i) {
        String[] strArr = new String[i];
        for (int i2 = 0; i2 < i; i2++) {
            strArr[i2] = String.format(Locale.getDefault(), "%02d", Integer.valueOf(i2));
        }
        return strArr;
    }

    public static long calculateTime(String str) {
        return DayUtils.floorToDayStart(System.currentTimeMillis()) + calculateTimeHM(str);
    }

    public static long calculateTimeHM(String str) {
        return DateUtil.getTimeMillisByHM(str);
    }

    private int getIndex(String[] strArr, String str) {
        for (int i = 0; i < strArr.length; i++) {
            if (TextUtils.equals(strArr[i], str)) {
                return i;
            }
        }
        return 0;
    }

    private void initPicker(ValueSelectView valueSelectView, String[] strArr, int i) {
        valueSelectView.setValues(Arrays.asList(strArr));
        valueSelectView.setNeedLooper(true);
        valueSelectView.setSelect(i);
    }

    private void reset() {
        if (this.curStatus == 0) {
            resetStart();
        } else {
            resetEnt();
        }
    }

    private void resetEnt() {
        int index;
        updateStatus(this.timePickerStartLl, this.timePickerEndLl);
        String[] strArrSplit = this.timePickerEndTv.getText().toString().trim().split(":");
        String[] strArr = this.endHours;
        String[] strArr2 = this.endMinutes;
        int index2 = 0;
        if (strArrSplit.length == 2) {
            index2 = getIndex(strArr, strArrSplit[0]);
            if (index2 < this.endHours.length - 1) {
                strArr2 = this.defaultMinutes;
            }
            index = getIndex(strArr2, strArrSplit[1]);
        } else {
            index = 0;
        }
        initPicker(this.hourPicker, strArr, index2);
        initPicker(this.minutePicker, strArr2, index);
    }

    private void resetStart() {
        int index;
        updateStatus(this.timePickerEndLl, this.timePickerStartLl);
        String[] strArrSplit = this.timePickerStartTv.getText().toString().trim().split(":");
        String[] strArr = this.startHours;
        String[] strArr2 = this.startMinutes;
        int index2 = 0;
        if (strArrSplit.length == 2) {
            index2 = getIndex(strArr, strArrSplit[0]);
            if (index2 != 0) {
                strArr2 = this.defaultMinutes;
            }
            index = getIndex(strArr2, strArrSplit[1]);
        } else {
            index = 0;
        }
        initPicker(this.hourPicker, strArr, index2);
        initPicker(this.minutePicker, strArr2, index);
    }

    private void updateStatus(View view, View view2) {
        view.setBackgroundColor(ContextCompat.getColor(getContext(), R.color.white));
        view2.setBackgroundColor(Color.parseColor("#EBEBEB"));
    }

    private void updateTimeStr() {
        if (this.curStatus != 0) {
            this.timePickerEndTv.setText(ZStringUtil.format("%s:%s", this.hourPicker.getCenterValue(), this.minutePicker.getCenterValue()));
        } else {
            this.timePickerStartTv.setText(ZStringUtil.format("%s:%s", this.hourPicker.getCenterValue(), this.minutePicker.getCenterValue()));
        }
    }

    @Override
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getWindow() != null) {
            getWindow().setBackgroundDrawableResource(R.color.transparent);
        }
        View viewInflate = getLayoutInflater().inflate(R.layout.time_picker_layout, (ViewGroup) null);
        this.hourPicker = (ValueSelectView) viewInflate.findViewById(R.id.time_picker_hour_sv);
        this.minutePicker = (ValueSelectView) viewInflate.findViewById(R.id.time_picker_minute_sv);
        this.timePickerStartTv = (TextView) viewInflate.findViewById(R.id.time_picker_start_tv);
        this.timePickerEndTv = (TextView) viewInflate.findViewById(R.id.time_picker_end_tv);
        this.timePickerSureTv = (TextView) viewInflate.findViewById(R.id.time_picker_sure_tv);
        this.timePickerCancelTv = (TextView) viewInflate.findViewById(R.id.time_picker_cancel_tv);
        this.timePickerStartLl = viewInflate.findViewById(R.id.time_picker_start_ll);
        this.timePickerEndLl = viewInflate.findViewById(R.id.time_picker_end_ll);
        this.timePickerTitle = (TextView) viewInflate.findViewById(R.id.time_picker_title);
        this.timePickerStartTv.setText(this.beginAt);
        this.timePickerEndTv.setText(this.endAt);
        this.timePickerTitle.setText(this.title);
        reset();
        this.hourPicker.setOnValueChangedListener(new ValueSelectView.OnValueChangedListener() {
            @Override
            public void onValueChanged(String str, int i) {
                TimePickerWidget.this.updateTimeStr();
                TimePickerWidget.this.reset();
            }
        });
        this.minutePicker.setOnValueChangedListener(new ValueSelectView.OnValueChangedListener() {
            @Override
            public void onValueChanged(String str, int i) {
                TimePickerWidget.this.updateTimeStr();
            }
        });
        this.timePickerStartLl.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (TimePickerWidget.this.curStatus != 0) {
                    TimePickerWidget.this.curStatus = 0;
                    TimePickerWidget.this.resetStart();
                }
            }
        });
        this.timePickerEndLl.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (TimePickerWidget.this.curStatus != 1) {
                    TimePickerWidget.this.curStatus = 1;
                    TimePickerWidget.this.resetEnt();
                }
            }
        });
        this.timePickerCancelTv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (TimePickerWidget.this.timePickerListener != null) {
                    TimePickerWidget.this.timePickerListener.onCancel();
                }
                TimePickerWidget.this.dismiss();
            }
        });
        this.timePickerSureTv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (TimePickerWidget.this.timePickerListener != null) {
                    long jCalculateTime = TimePickerWidget.calculateTime(TimePickerWidget.this.timePickerStartTv.getText().toString().trim());
                    long jCalculateTime2 = TimePickerWidget.calculateTime(TimePickerWidget.this.timePickerEndTv.getText().toString().trim());
                    if (!TimePickerWidget.this.checkTimeRange || jCalculateTime < jCalculateTime2) {
                        TimePickerWidget.this.timePickerListener.onSure(TimePickerWidget.this, jCalculateTime, jCalculateTime2);
                    } else {
                        CustomToast.showErrorToast("结束时间不可小于开始时间！");
                    }
                }
            }
        });
        setContentView(viewInflate);
    }
}
