package com.xuehai.launcher.control.v2.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.core.content.ContextCompat;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.data.util.ScreenUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010#\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B#\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\t00J\b\u00101\u001a\u000202H\u0002J\u0012\u00103\u001a\u0002022\b\u00104\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u00105\u001a\u000202H\u0002J\"\u00106\u001a\u0002022\f\u00107\u001a\b\u0012\u0004\u0012\u00020\t002\f\u00108\u001a\b\u0012\u0004\u0012\u00020\t00J\u0010\u00109\u001a\u0002022\u0006\u0010:\u001a\u00020\u000eH\u0002R*\u0010\u000b\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\fj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r`\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001dX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001dX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001dX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u001dX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u001dX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u001dX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0&X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020(X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020(X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020(X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020(X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020(X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020(X\u0082.¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/xuehai/launcher/control/v2/widget/WeekDaySelectView;", "Landroid/widget/LinearLayout;", "Landroid/view/View$OnClickListener;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "allViews", "Ljava/util/ArrayList;", "", "Landroid/view/View;", "Lkotlin/collections/ArrayList;", "defaultColor", "disableColor", "flFriday", "Landroid/widget/FrameLayout;", "flMonday", "flSaturday", "flSunday", "flThursday", "flTuesday", "flWednesday", "flow", "Landroidx/constraintlayout/helper/widget/Flow;", "ivFriday", "Landroid/widget/ImageView;", "ivMonday", "ivSaturday", "ivSunday", "ivThursday", "ivTuesday", "ivWednesday", "selectColor", "selectedDayViews", "", "tvFriday", "Landroid/widget/TextView;", "tvMonday", "tvSaturday", "tvSunday", "tvThursday", "tvTuesday", "tvWednesday", "getSelectWeekDay", "", "initView", "", "onClick", "v", "setChildWidth", "setData", "disableDays", "selectedDays", "updateTextColor", "view", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class WeekDaySelectView extends LinearLayout implements View.OnClickListener {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private final ArrayList<View[]> allViews;
    private final int defaultColor;
    private final int disableColor;
    private FrameLayout flFriday;
    private FrameLayout flMonday;
    private FrameLayout flSaturday;
    private FrameLayout flSunday;
    private FrameLayout flThursday;
    private FrameLayout flTuesday;
    private FrameLayout flWednesday;
    private Flow flow;
    private ImageView ivFriday;
    private ImageView ivMonday;
    private ImageView ivSaturday;
    private ImageView ivSunday;
    private ImageView ivThursday;
    private ImageView ivTuesday;
    private ImageView ivWednesday;
    private final int selectColor;
    private final Set<View[]> selectedDayViews;
    private TextView tvFriday;
    private TextView tvMonday;
    private TextView tvSaturday;
    private TextView tvSunday;
    private TextView tvThursday;
    private TextView tvTuesday;
    private TextView tvWednesday;

    public WeekDaySelectView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.defaultColor = ContextCompat.getColor(getContext(), R.color.black_opaque_80);
        this.selectColor = ContextCompat.getColor(getContext(), R.color.dark_blue);
        this.disableColor = Color.parseColor("#c2c2c2");
        this.selectedDayViews = new LinkedHashSet();
        this.allViews = new ArrayList<>();
        initView();
    }

    public WeekDaySelectView(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        this.defaultColor = ContextCompat.getColor(getContext(), R.color.black_opaque_80);
        this.selectColor = ContextCompat.getColor(getContext(), R.color.dark_blue);
        this.disableColor = Color.parseColor("#c2c2c2");
        this.selectedDayViews = new LinkedHashSet();
        this.allViews = new ArrayList<>();
        initView();
    }

    private final void initView() throws Resources.NotFoundException {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.view_week_select, (ViewGroup) this, false);
        addView(viewInflate);
        View viewFindViewById = viewInflate.findViewById(R.id.fl_monday);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "rootView.findViewById(R.id.fl_monday)");
        this.flMonday = (FrameLayout) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.fl_tuesday);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "rootView.findViewById(R.id.fl_tuesday)");
        this.flTuesday = (FrameLayout) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.fl_wednesday);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "rootView.findViewById(R.id.fl_wednesday)");
        this.flWednesday = (FrameLayout) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.fl_thursday);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "rootView.findViewById(R.id.fl_thursday)");
        this.flThursday = (FrameLayout) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R.id.fl_friday);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "rootView.findViewById(R.id.fl_friday)");
        this.flFriday = (FrameLayout) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R.id.fl_saturday);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "rootView.findViewById(R.id.fl_saturday)");
        this.flSaturday = (FrameLayout) viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(R.id.fl_sunday);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "rootView.findViewById(R.id.fl_sunday)");
        this.flSunday = (FrameLayout) viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(R.id.iv_monday);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "rootView.findViewById(R.id.iv_monday)");
        this.ivMonday = (ImageView) viewFindViewById8;
        View viewFindViewById9 = viewInflate.findViewById(R.id.iv_tuesday);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "rootView.findViewById(R.id.iv_tuesday)");
        this.ivTuesday = (ImageView) viewFindViewById9;
        View viewFindViewById10 = viewInflate.findViewById(R.id.iv_wednesday);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "rootView.findViewById(R.id.iv_wednesday)");
        this.ivWednesday = (ImageView) viewFindViewById10;
        View viewFindViewById11 = viewInflate.findViewById(R.id.iv_thursday);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "rootView.findViewById(R.id.iv_thursday)");
        this.ivThursday = (ImageView) viewFindViewById11;
        View viewFindViewById12 = viewInflate.findViewById(R.id.iv_friday);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "rootView.findViewById(R.id.iv_friday)");
        this.ivFriday = (ImageView) viewFindViewById12;
        View viewFindViewById13 = viewInflate.findViewById(R.id.iv_saturday);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "rootView.findViewById(R.id.iv_saturday)");
        this.ivSaturday = (ImageView) viewFindViewById13;
        View viewFindViewById14 = viewInflate.findViewById(R.id.iv_sunday);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "rootView.findViewById(R.id.iv_sunday)");
        this.ivSunday = (ImageView) viewFindViewById14;
        View viewFindViewById15 = viewInflate.findViewById(R.id.tv_monday);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "rootView.findViewById(R.id.tv_monday)");
        this.tvMonday = (TextView) viewFindViewById15;
        View viewFindViewById16 = viewInflate.findViewById(R.id.tv_tuesday);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "rootView.findViewById(R.id.tv_tuesday)");
        this.tvTuesday = (TextView) viewFindViewById16;
        View viewFindViewById17 = viewInflate.findViewById(R.id.tv_wednesday);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "rootView.findViewById(R.id.tv_wednesday)");
        this.tvWednesday = (TextView) viewFindViewById17;
        View viewFindViewById18 = viewInflate.findViewById(R.id.tv_thursday);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "rootView.findViewById(R.id.tv_thursday)");
        this.tvThursday = (TextView) viewFindViewById18;
        View viewFindViewById19 = viewInflate.findViewById(R.id.tv_friday);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById19, "rootView.findViewById(R.id.tv_friday)");
        this.tvFriday = (TextView) viewFindViewById19;
        View viewFindViewById20 = viewInflate.findViewById(R.id.tv_saturday);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById20, "rootView.findViewById(R.id.tv_saturday)");
        this.tvSaturday = (TextView) viewFindViewById20;
        View viewFindViewById21 = viewInflate.findViewById(R.id.tv_sunday);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById21, "rootView.findViewById(R.id.tv_sunday)");
        this.tvSunday = (TextView) viewFindViewById21;
        View viewFindViewById22 = viewInflate.findViewById(R.id.flow);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById22, "rootView.findViewById(R.id.flow)");
        this.flow = (Flow) viewFindViewById22;
        TextView textView = this.tvMonday;
        ImageView imageView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvMonday");
            textView = null;
        }
        textView.setTag(0);
        TextView textView2 = this.tvTuesday;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTuesday");
            textView2 = null;
        }
        textView2.setTag(1);
        TextView textView3 = this.tvWednesday;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvWednesday");
            textView3 = null;
        }
        textView3.setTag(2);
        TextView textView4 = this.tvThursday;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvThursday");
            textView4 = null;
        }
        textView4.setTag(3);
        TextView textView5 = this.tvFriday;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvFriday");
            textView5 = null;
        }
        textView5.setTag(4);
        TextView textView6 = this.tvSaturday;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSaturday");
            textView6 = null;
        }
        textView6.setTag(5);
        TextView textView7 = this.tvSunday;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSunday");
            textView7 = null;
        }
        textView7.setTag(6);
        TextView textView8 = this.tvMonday;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvMonday");
            textView8 = null;
        }
        WeekDaySelectView weekDaySelectView = this;
        textView8.setOnClickListener(weekDaySelectView);
        TextView textView9 = this.tvTuesday;
        if (textView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTuesday");
            textView9 = null;
        }
        textView9.setOnClickListener(weekDaySelectView);
        TextView textView10 = this.tvWednesday;
        if (textView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvWednesday");
            textView10 = null;
        }
        textView10.setOnClickListener(weekDaySelectView);
        TextView textView11 = this.tvThursday;
        if (textView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvThursday");
            textView11 = null;
        }
        textView11.setOnClickListener(weekDaySelectView);
        TextView textView12 = this.tvFriday;
        if (textView12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvFriday");
            textView12 = null;
        }
        textView12.setOnClickListener(weekDaySelectView);
        TextView textView13 = this.tvSaturday;
        if (textView13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSaturday");
            textView13 = null;
        }
        textView13.setOnClickListener(weekDaySelectView);
        TextView textView14 = this.tvSunday;
        if (textView14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSunday");
            textView14 = null;
        }
        textView14.setOnClickListener(weekDaySelectView);
        this.allViews.clear();
        ArrayList<View[]> arrayList = this.allViews;
        View[] viewArr = new View[3];
        FrameLayout frameLayout = this.flMonday;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flMonday");
            frameLayout = null;
        }
        viewArr[0] = frameLayout;
        TextView textView15 = this.tvMonday;
        if (textView15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvMonday");
            textView15 = null;
        }
        viewArr[1] = textView15;
        ImageView imageView2 = this.ivMonday;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivMonday");
            imageView2 = null;
        }
        viewArr[2] = imageView2;
        arrayList.add(viewArr);
        ArrayList<View[]> arrayList2 = this.allViews;
        View[] viewArr2 = new View[3];
        FrameLayout frameLayout2 = this.flTuesday;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flTuesday");
            frameLayout2 = null;
        }
        viewArr2[0] = frameLayout2;
        TextView textView16 = this.tvTuesday;
        if (textView16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTuesday");
            textView16 = null;
        }
        viewArr2[1] = textView16;
        ImageView imageView3 = this.ivTuesday;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivTuesday");
            imageView3 = null;
        }
        viewArr2[2] = imageView3;
        arrayList2.add(viewArr2);
        ArrayList<View[]> arrayList3 = this.allViews;
        View[] viewArr3 = new View[3];
        FrameLayout frameLayout3 = this.flWednesday;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flWednesday");
            frameLayout3 = null;
        }
        viewArr3[0] = frameLayout3;
        TextView textView17 = this.tvWednesday;
        if (textView17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvWednesday");
            textView17 = null;
        }
        viewArr3[1] = textView17;
        ImageView imageView4 = this.ivWednesday;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivWednesday");
            imageView4 = null;
        }
        viewArr3[2] = imageView4;
        arrayList3.add(viewArr3);
        ArrayList<View[]> arrayList4 = this.allViews;
        View[] viewArr4 = new View[3];
        FrameLayout frameLayout4 = this.flThursday;
        if (frameLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flThursday");
            frameLayout4 = null;
        }
        viewArr4[0] = frameLayout4;
        TextView textView18 = this.tvThursday;
        if (textView18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvThursday");
            textView18 = null;
        }
        viewArr4[1] = textView18;
        ImageView imageView5 = this.ivThursday;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivThursday");
            imageView5 = null;
        }
        viewArr4[2] = imageView5;
        arrayList4.add(viewArr4);
        ArrayList<View[]> arrayList5 = this.allViews;
        View[] viewArr5 = new View[3];
        FrameLayout frameLayout5 = this.flFriday;
        if (frameLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flFriday");
            frameLayout5 = null;
        }
        viewArr5[0] = frameLayout5;
        TextView textView19 = this.tvFriday;
        if (textView19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvFriday");
            textView19 = null;
        }
        viewArr5[1] = textView19;
        ImageView imageView6 = this.ivFriday;
        if (imageView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivFriday");
            imageView6 = null;
        }
        viewArr5[2] = imageView6;
        arrayList5.add(viewArr5);
        ArrayList<View[]> arrayList6 = this.allViews;
        View[] viewArr6 = new View[3];
        FrameLayout frameLayout6 = this.flSaturday;
        if (frameLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flSaturday");
            frameLayout6 = null;
        }
        viewArr6[0] = frameLayout6;
        TextView textView20 = this.tvSaturday;
        if (textView20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSaturday");
            textView20 = null;
        }
        viewArr6[1] = textView20;
        ImageView imageView7 = this.ivSaturday;
        if (imageView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivSaturday");
            imageView7 = null;
        }
        viewArr6[2] = imageView7;
        arrayList6.add(viewArr6);
        ArrayList<View[]> arrayList7 = this.allViews;
        View[] viewArr7 = new View[3];
        FrameLayout frameLayout7 = this.flSunday;
        if (frameLayout7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flSunday");
            frameLayout7 = null;
        }
        viewArr7[0] = frameLayout7;
        TextView textView21 = this.tvSunday;
        if (textView21 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSunday");
            textView21 = null;
        }
        viewArr7[1] = textView21;
        ImageView imageView8 = this.ivSunday;
        if (imageView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivSunday");
        } else {
            imageView = imageView8;
        }
        viewArr7[2] = imageView;
        arrayList7.add(viewArr7);
        setChildWidth();
    }

    private final void setChildWidth() throws Resources.NotFoundException {
        ScreenUtils screenUtils = ScreenUtils.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        float screenWidth = ((screenUtils.getScreenWidth(context) - getContext().getResources().getDimension(R.dimen.dp_32)) - getContext().getResources().getDimension(R.dimen.dp_16)) / 8;
        for (View[] viewArr : this.allViews) {
            ViewGroup.LayoutParams layoutParams = viewArr[0].getLayoutParams();
            ViewGroup.LayoutParams layoutParams2 = viewArr[1].getLayoutParams();
            int i = (int) screenWidth;
            layoutParams2.width = i;
            layoutParams.width = i;
            viewArr[0].setLayoutParams(layoutParams);
            viewArr[1].setLayoutParams(layoutParams2);
        }
    }

    private final void updateTextColor(View view) {
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            textView.setTextColor(textView.isSelected() ? this.selectColor : !textView.isEnabled() ? this.disableColor : this.defaultColor);
        }
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public View _$_findCachedViewById(int i) {
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public final Set<Integer> getSelectWeekDay() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = this.selectedDayViews.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(Integer.valueOf(this.allViews.indexOf((View[]) it.next()) + 1));
        }
        return linkedHashSet;
    }

    @Override
    public void onClick(View v) {
        Object tag = v != null ? v.getTag() : null;
        if (tag == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
        }
        View[] viewArr = this.allViews.get(((Integer) tag).intValue());
        Intrinsics.checkNotNullExpressionValue(viewArr, "allViews[tag]");
        View[] viewArr2 = viewArr;
        viewArr2[1].setSelected(!viewArr2[1].isSelected());
        ViewExtKt.showView(viewArr2[2], Boolean.valueOf(viewArr2[1].isSelected()));
        if (viewArr2[1].isSelected()) {
            if (!this.selectedDayViews.contains(viewArr2)) {
                this.selectedDayViews.add(viewArr2);
            }
        } else if (this.selectedDayViews.contains(viewArr2)) {
            this.selectedDayViews.remove(viewArr2);
        }
        updateTextColor(viewArr2[1]);
    }

    public final void setData(Set<Integer> disableDays, Set<Integer> selectedDays) {
        Intrinsics.checkNotNullParameter(disableDays, "disableDays");
        Intrinsics.checkNotNullParameter(selectedDays, "selectedDays");
        int i = 0;
        for (Object obj : this.allViews) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            View[] viewArr = (View[]) obj;
            viewArr[1].setEnabled(!disableDays.contains(Integer.valueOf(i2)));
            viewArr[1].setSelected(selectedDays.contains(Integer.valueOf(i2)));
            ViewExtKt.showView(viewArr[2], Boolean.valueOf(selectedDays.contains(Integer.valueOf(i2))));
            TextView textView = (TextView) viewArr[1];
            updateTextColor(viewArr[1]);
            if (!textView.isEnabled()) {
                textView.setTextColor(this.disableColor);
            }
            if (selectedDays.contains(Integer.valueOf(i2))) {
                this.selectedDayViews.add(viewArr);
            }
            i = i2;
        }
    }
}
