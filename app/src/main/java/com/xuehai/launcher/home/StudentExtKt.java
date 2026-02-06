package com.xuehai.launcher.home;

import android.graphics.Color;
import android.widget.TextView;
import com.xh.response.libcommon.extension.ViewExtendKt;
import com.xuehai.launcher.common.widget.TextBannerView;
import com.xuehai.launcher.data.CountDown;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.DateTime;
import org.joda.time.Days;
import org.joda.time.format.DateTimeFormat;

@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a+\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"startCountDown", "", "Lcom/xuehai/launcher/common/widget/TextBannerView;", "countDowns", "", "Lcom/xuehai/launcher/data/CountDown;", "isQiWang", "", "(Lcom/xuehai/launcher/common/widget/TextBannerView;Ljava/util/List;Ljava/lang/Boolean;)V", "app-platform_studentToBRelease"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class StudentExtKt {
    public static final void startCountDown(TextBannerView textBannerView, List<? extends CountDown> list, Boolean bool) {
        List<TextView> textViews;
        List<TextView> textViews2;
        Intrinsics.checkNotNullParameter(list, "countDowns");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            CountDown countDown = (CountDown) it.next();
            countDown.getExamType();
            String examDate = countDown.getExamDate();
            Integer countDownDay = countDown.getCountDownDay();
            String examName = countDown.getExamName();
            if (examDate != null) {
                int days = Days.daysBetween(DateTimeFormat.forPattern("yyyy-MM-dd").parseDateTime(DateTime.now().toString(DateTimeFormat.forPattern("yyyy-MM-dd"))), DateTimeFormat.forPattern("yyyy-MM-dd").parseDateTime(examDate)).getDays();
                Integer numValueOf = countDownDay != null ? Integer.valueOf(countDownDay.intValue() - days) : null;
                if (numValueOf != null && numValueOf.intValue() >= 0 && days > 0) {
                    arrayList.add("距离" + examName + "还有 " + days + " 天");
                }
            }
        }
        if (textBannerView != null) {
            textBannerView.stopViewAnimator();
        }
        if (arrayList.size() <= 0) {
            if (textBannerView != null) {
                ViewExtendKt.gone(textBannerView);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual((Object) bool, (Object) true)) {
            if (textBannerView != null) {
                textBannerView.setTextColor(1307375359);
            }
            if (textBannerView != null) {
                textBannerView.setDatas(arrayList);
            }
            if (textBannerView != null && (textViews2 = textBannerView.getTextViews()) != null) {
                for (TextView textView : textViews2) {
                    if (textView != null) {
                        textView.setTextColor(Color.parseColor("#ECF6FF"));
                    }
                    textView.setTypeface(null, 1);
                }
            }
        } else {
            if (textBannerView != null) {
                textBannerView.setTextColor(1295929459);
            }
            if (textBannerView != null) {
                textBannerView.setDatas(arrayList);
            }
            if (textBannerView != null && (textViews = textBannerView.getTextViews()) != null) {
                for (TextView textView2 : textViews) {
                    if (textView2 != null) {
                        textView2.setTextColor(Color.parseColor("#3E5073"));
                    }
                    textView2.setTypeface(null, 1);
                }
            }
        }
        if (textBannerView != null) {
            textBannerView.startViewAnimator();
        }
        if (textBannerView != null) {
            ViewExtendKt.visible(textBannerView);
        }
    }

    public static void startCountDown$default(TextBannerView textBannerView, List list, Boolean bool, int i, Object obj) {
        if ((i & 2) != 0) {
            bool = false;
        }
        startCountDown(textBannerView, list, bool);
    }
}
