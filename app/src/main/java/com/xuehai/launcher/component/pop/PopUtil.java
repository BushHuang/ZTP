package com.xuehai.launcher.component.pop;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.xh.view.util.DisplayUtil;
import com.xuehai.launcher.common.data.entity.EntryImpl;
import com.xuehai.launcher.common.widget.TransItemDecoration;
import com.xuehai.launcher.component.R;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0010&\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0007J0\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0018\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000b0\n2\u0006\u0010\u001c\u001a\u00020\u001dJ\u001f\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 ¢\u0006\u0002\u0010!J\u000e\u0010\"\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010#\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J2\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00172\u0006\u0010'\u001a\u00020(2\u0018\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000b0\nH\u0007J\u0010\u0010)\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0007J\u0016\u0010*\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u0004R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R \u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR#\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR#\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR \u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/xuehai/launcher/component/pop/PopUtil;", "", "()V", "APP_LOCK_EXPLAIN", "", "getAPP_LOCK_EXPLAIN", "()Ljava/lang/String;", "CLOSE_APP_LOCK_EXPLAIN", "getCLOSE_APP_LOCK_EXPLAIN", "CONTROL_EXPLAIN", "", "", "CONTROL_V2_CURFEW", "getCONTROL_V2_CURFEW", "()Ljava/util/List;", "CONTROL_V2_EXPLAIN", "getCONTROL_V2_EXPLAIN", "CONTROL_V2_SCHOOL_EXPLAIN", "getCONTROL_V2_SCHOOL_EXPLAIN", "DETAIL_CONTROL_EXPLAIN", "EFFECTIVE_CONTROL_EXPLAIN", "FORBIDDEN_EXPLAIN", "getControlExplain", "Landroid/widget/PopupWindow;", "parentView", "Landroid/view/View;", "getControlV2Explain", "datas", "isDown", "", "getCountDown", "countDownDay", "", "(Landroid/view/View;Ljava/lang/Integer;)Landroid/widget/PopupWindow;", "getDetailControl", "getEffectiveControl", "getExplain", "", "popupWindow", "context", "Landroid/content/Context;", "getForbiddenExplain", "getSignatureExplain", "text", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PopUtil {
    public static final PopUtil INSTANCE = new PopUtil();
    private static final List<Map.Entry<String, String>> FORBIDDEN_EXPLAIN = CollectionsKt.mutableListOf(new EntryImpl("功能说明", "夜禁时间段，该班级学生无法使用智通云平台的应用。"), new EntryImpl("时间更改", "学海老师在管理后台更改，或向学海老师申请开通平板更改权限。"));
    private static final List<Map.Entry<String, String>> CONTROL_EXPLAIN = CollectionsKt.mutableListOf(new EntryImpl("功能说明", "1. 总开关开启，则所有应用的管控生效。\n2. 点击进入应用，开启课时开关，则当前班级的学生在该时间段内，无法使用应用。"), new EntryImpl("课时更改", "学海老师在管理后台更改，或向学海老师申请开通平板更改权限。"), new EntryImpl("特别说明", "若学生同属于多个班级时，有管控时间冲突的可能，请慎重操作。"));
    private static final List<Map.Entry<String, String>> DETAIL_CONTROL_EXPLAIN = CollectionsKt.mutableListOf(new EntryImpl("说明", "1. 管控时间按照最新操作的时间倒序显示。\n2. 管控操作（修改时间、开启/关闭开关）遵循最新操作覆盖旧操作的原则。"));
    private static final List<Map.Entry<String, String>> EFFECTIVE_CONTROL_EXPLAIN = CollectionsKt.mutableListOf(new EntryImpl("说明", "实际管控时间为各班级管控时间的并集。"));
    private static final List<Map.Entry<String, String>> CONTROL_V2_SCHOOL_EXPLAIN = CollectionsKt.mutableListOf(new EntryImpl("功能说明", "开启后，使用响应学习派的学生将只能使用智通云，并加入本校管控，无法随意使用平板。"));
    private static final List<Map.Entry<String, String>> CONTROL_V2_EXPLAIN = CollectionsKt.mutableListOf(new EntryImpl("功能说明", "1.开启应用管控开关，则该班级的学生在管控时段内，无法使用此应用。\n2.点击进入应用可单独管理此应用。"), new EntryImpl("特别说明", "若学生同属于多个班级时，有管控时间冲突的可能，请慎重操作。"));
    private static final List<Map.Entry<String, String>> CONTROL_V2_CURFEW = CollectionsKt.mutableListOf(new EntryImpl("功能说明", "夜禁时段内，该班级学生无法使用智通云平台的应用。"), new EntryImpl("时间更改", "可联系学海老师在后台更改，或向其申请开通相应权限。"));
    private static final String APP_LOCK_EXPLAIN = "1. 打开应用对应的开关，即可完成应用加锁；\n\n2. 应用加锁后，每次点亮屏幕后进入该应用时需要验证应用锁密码，多个应用加锁只需解锁一次即可进入所有加锁的应用；\n\n3. 若忘记了应用锁密码，可以通过验证密保问题重置。";
    private static final String CLOSE_APP_LOCK_EXPLAIN = "1. 关闭应用锁后，所有已加锁的应用都不再受应用锁保护；\n\n2. 再次使用应用锁时，需要重新设置应用锁密密码。";

    private PopUtil() {
    }

    @JvmStatic
    public static final PopupWindow getControlExplain(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Context context = parentView.getContext();
        PopupWindow popupWindow = new PopupWindow(DisplayUtil.dp2px(context, 400.0f), -2);
        Intrinsics.checkNotNullExpressionValue(context, "context");
        getExplain(popupWindow, context, CONTROL_EXPLAIN);
        popupWindow.showAsDropDown(parentView, DisplayUtil.dp2px(context, 60.0f), DisplayUtil.dp2px(context, 18.0f));
        return popupWindow;
    }

    private static final void m582getControlV2Explain$lambda1(PopupWindow popupWindow, View view, Context context) {
        Intrinsics.checkNotNullParameter(popupWindow, "$popupWindow");
        Intrinsics.checkNotNullParameter(view, "$parentView");
        popupWindow.getContentView().measure(0, 0);
        int measuredWidth = view.getMeasuredWidth() + DisplayUtil.dp2px(context, 8.0f);
        View contentView = popupWindow.getContentView();
        popupWindow.showAsDropDown(view, measuredWidth, -((contentView != null ? contentView.getMeasuredHeight() : 0) + view.getMeasuredHeight()));
    }

    public static PopupWindow getCountDown$default(PopUtil popUtil, View view, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        return popUtil.getCountDown(view, num);
    }

    @JvmStatic
    public static final void getExplain(PopupWindow popupWindow, Context context, List<Map.Entry<String, String>> datas) {
        Intrinsics.checkNotNullParameter(popupWindow, "popupWindow");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(datas, "datas");
        RecyclerView recyclerView = new RecyclerView(context);
        recyclerView.setBackground(context.getResources().getDrawable(R.drawable.control_pop_bg));
        int iDp2px = DisplayUtil.dp2px(context, 24.0f);
        recyclerView.setPadding(iDp2px, iDp2px, iDp2px, 0);
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        recyclerView.setAdapter(new PopAdapter(context, datas));
        recyclerView.addItemDecoration(new TransItemDecoration().setDivider(DisplayUtil.dp2px(context, 40.0f)));
        popupWindow.setContentView(recyclerView);
        popupWindow.setFocusable(true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
    }

    @JvmStatic
    public static final PopupWindow getForbiddenExplain(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Context context = parentView.getContext();
        PopupWindow popupWindow = new PopupWindow(DisplayUtil.dp2px(context, 400.0f), -2);
        Intrinsics.checkNotNullExpressionValue(context, "context");
        getExplain(popupWindow, context, FORBIDDEN_EXPLAIN);
        popupWindow.showAsDropDown(parentView, DisplayUtil.dp2px(context, 60.0f), DisplayUtil.dp2px(context, 18.0f));
        return popupWindow;
    }

    public final String getAPP_LOCK_EXPLAIN() {
        return APP_LOCK_EXPLAIN;
    }

    public final String getCLOSE_APP_LOCK_EXPLAIN() {
        return CLOSE_APP_LOCK_EXPLAIN;
    }

    public final List<Map.Entry<String, String>> getCONTROL_V2_CURFEW() {
        return CONTROL_V2_CURFEW;
    }

    public final List<Map.Entry<String, String>> getCONTROL_V2_EXPLAIN() {
        return CONTROL_V2_EXPLAIN;
    }

    public final List<Map.Entry<String, String>> getCONTROL_V2_SCHOOL_EXPLAIN() {
        return CONTROL_V2_SCHOOL_EXPLAIN;
    }

    public final PopupWindow getControlV2Explain(final View parentView, List<Map.Entry<String, String>> datas, boolean isDown) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(datas, "datas");
        final Context context = parentView.getContext();
        final PopupWindow popupWindow = new PopupWindow(DisplayUtil.dp2px(context, 400.0f), -2);
        Intrinsics.checkNotNullExpressionValue(context, "context");
        getExplain(popupWindow, context, datas);
        if (isDown) {
            popupWindow.showAsDropDown(parentView, DisplayUtil.dp2px(context, 8.0f), DisplayUtil.dp2px(context, 8.0f));
        } else {
            parentView.post(new Runnable() {
                @Override
                public final void run() {
                    PopUtil.m582getControlV2Explain$lambda1(popupWindow, parentView, context);
                }
            });
        }
        return popupWindow;
    }

    public final PopupWindow getCountDown(View parentView, Integer countDownDay) {
        String string;
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Context context = parentView.getContext();
        PopupWindow popupWindow = new PopupWindow(DisplayUtil.dp2px(context, 268.0f), -2);
        if (countDownDay == null || (string = countDownDay.toString()) == null) {
            string = "**";
        }
        List listMutableListOf = CollectionsKt.mutableListOf(new EntryImpl("", "开启后，距离考试" + string + "天时，桌面显示倒计时。"));
        Intrinsics.checkNotNullExpressionValue(context, "context");
        getExplain(popupWindow, context, listMutableListOf);
        popupWindow.showAsDropDown(parentView, DisplayUtil.dp2px(context, 6.0f), DisplayUtil.dp2px(context, 15.0f));
        return popupWindow;
    }

    public final PopupWindow getDetailControl(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Context context = parentView.getContext();
        PopupWindow popupWindow = new PopupWindow(DisplayUtil.dp2px(context, 400.0f), -2);
        Intrinsics.checkNotNullExpressionValue(context, "context");
        getExplain(popupWindow, context, DETAIL_CONTROL_EXPLAIN);
        popupWindow.showAsDropDown(parentView, DisplayUtil.dp2px(context, 106.0f), DisplayUtil.dp2px(context, 18.0f));
        return popupWindow;
    }

    public final PopupWindow getEffectiveControl(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Context context = parentView.getContext();
        PopupWindow popupWindow = new PopupWindow(DisplayUtil.dp2px(context, 400.0f), -2);
        Intrinsics.checkNotNullExpressionValue(context, "context");
        getExplain(popupWindow, context, EFFECTIVE_CONTROL_EXPLAIN);
        popupWindow.showAsDropDown(parentView, DisplayUtil.dp2px(context, 106.0f), DisplayUtil.dp2px(context, 18.0f));
        return popupWindow;
    }

    public final PopupWindow getSignatureExplain(View parentView, String text) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(text, "text");
        Context context = parentView.getContext();
        PopupWindow popupWindow = new PopupWindow(DisplayUtil.dp2px(context, 400.0f), -2);
        Intrinsics.checkNotNullExpressionValue(context, "context");
        getExplain(popupWindow, context, CollectionsKt.mutableListOf(new EntryImpl("", text)));
        popupWindow.showAsDropDown(parentView, DisplayUtil.dp2px(context, 36.0f), DisplayUtil.dp2px(context, 16.0f));
        return popupWindow;
    }
}
