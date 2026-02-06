package com.xh.module.taskrewardstu.helper;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.LocalDate;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0011B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JX\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n26\u0010\u000b\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\n¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00040\f¨\u0006\u0012"}, d2 = {"Lcom/xh/module/taskrewardstu/helper/DateChangeHelper;", "", "()V", "onDateChange", "", "context", "Landroid/content/Context;", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "initDate", "Lorg/joda/time/LocalDate;", "timeChange", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "last", "cur", "DateTimeChangeWarp", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DateChangeHelper {
    public static final DateChangeHelper INSTANCE = new DateChangeHelper();

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\b\u001a\u00020\tJ\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003H&R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\r"}, d2 = {"Lcom/xh/module/taskrewardstu/helper/DateChangeHelper$DateTimeChangeWarp;", "", "curLocalDate", "Lorg/joda/time/LocalDate;", "(Lorg/joda/time/LocalDate;)V", "getCurLocalDate", "()Lorg/joda/time/LocalDate;", "setCurLocalDate", "checkChange", "", "onDayChange", "oldDate", "newDate", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static abstract class DateTimeChangeWarp {
        private LocalDate curLocalDate;

        public DateTimeChangeWarp(LocalDate localDate) {
            Intrinsics.checkNotNullParameter(localDate, "curLocalDate");
            this.curLocalDate = localDate;
        }

        public final void checkChange() {
            LocalDate localDateNow = LocalDate.now();
            if (this.curLocalDate.isEqual(localDateNow)) {
                return;
            }
            LocalDate localDate = this.curLocalDate;
            Intrinsics.checkNotNullExpressionValue(localDateNow, "newDate");
            onDayChange(localDate, localDateNow);
            this.curLocalDate = localDateNow;
        }

        public final LocalDate getCurLocalDate() {
            return this.curLocalDate;
        }

        public abstract void onDayChange(LocalDate oldDate, LocalDate newDate);

        public final void setCurLocalDate(LocalDate localDate) {
            Intrinsics.checkNotNullParameter(localDate, "<set-?>");
            this.curLocalDate = localDate;
        }
    }

    private DateChangeHelper() {
    }

    public static void onDateChange$default(DateChangeHelper dateChangeHelper, Context context, Lifecycle lifecycle, LocalDate localDate, Function2 function2, int i, Object obj) {
        if ((i & 4) != 0) {
            localDate = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue(localDate, "now()");
        }
        dateChangeHelper.onDateChange(context, lifecycle, localDate, function2);
    }

    public final void onDateChange(final Context context, Lifecycle lifecycle, final LocalDate initDate, final Function2<? super LocalDate, ? super LocalDate, Unit> timeChange) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(initDate, "initDate");
        Intrinsics.checkNotNullParameter(timeChange, "timeChange");
        final ?? r0 = new DateTimeChangeWarp(timeChange) {
            final Function2<LocalDate, LocalDate, Unit> $timeChange;

            {
                super(this.$initDate);
                this.$timeChange = timeChange;
            }

            @Override
            public void onDayChange(LocalDate oldDate, LocalDate newDate) {
                Intrinsics.checkNotNullParameter(oldDate, "oldDate");
                Intrinsics.checkNotNullParameter(newDate, "newDate");
                this.$timeChange.invoke(oldDate, newDate);
            }
        };
        final ?? r4 = new BroadcastReceiver() {
            @Override
            public void onReceive(Context context2, Intent intent) {
                String action = intent == null ? null : intent.getAction();
                if (action != null && Intrinsics.areEqual(action, "android.intent.action.TIME_TICK")) {
                    checkChange();
                }
            }
        };
        lifecycle.addObserver(new DefaultLifecycleObserver() {
            @Override
            public void onCreate(LifecycleOwner owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                DefaultLifecycleObserver.CC.$default$onCreate(this, owner);
                context.registerReceiver(r4, new IntentFilter("android.intent.action.TIME_TICK"));
            }

            @Override
            public void onDestroy(LifecycleOwner owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                DefaultLifecycleObserver.CC.$default$onDestroy(this, owner);
                context.unregisterReceiver(r4);
                owner.getLifecycle().removeObserver(this);
            }

            @Override
            public void onPause(LifecycleOwner lifecycleOwner) {
                DefaultLifecycleObserver.CC.$default$onPause(this, lifecycleOwner);
            }

            @Override
            public void onResume(LifecycleOwner owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                DefaultLifecycleObserver.CC.$default$onResume(this, owner);
                checkChange();
            }

            @Override
            public void onStart(LifecycleOwner lifecycleOwner) {
                DefaultLifecycleObserver.CC.$default$onStart(this, lifecycleOwner);
            }

            @Override
            public void onStop(LifecycleOwner lifecycleOwner) {
                DefaultLifecycleObserver.CC.$default$onStop(this, lifecycleOwner);
            }
        });
    }
}
