package com.xh.module.taskrewardstu.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xh.module.taskrewardstu.R;
import com.xh.response.libcommon.extension.ToastExtendKt;
import com.xh.response.libcommon.extension.ViewExtendKt;
import com.xuehai.provider.core.font.FontProvider;
import com.xuehai.provider.core.font.FontType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0012\u001a\u00020\u000bH\u0002J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bH\u0002J\u0006\u0010\u0018\u001a\u00020\bJ\r\u0010\u0019\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\u001aJ\r\u0010\u001b\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\u001aJ\u000e\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\bJ\b\u0010\u001e\u001a\u00020\u0014H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/xh/module/taskrewardstu/widget/InputStatViewAddTask;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "DEFAULT_MAX_STAR", "", "DEFAULT_MIN_STAR", "inputState", "", "maxStar", "getMaxStar", "()I", "setMaxStar", "(I)V", "minStar", "checkCanUse", "checkState", "", "view", "Landroid/widget/ImageView;", "enable", "getCurrent", "getCurrentVal", "()Ljava/lang/Integer;", "getText", "setText", "int", "setViewStatus", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class InputStatViewAddTask extends LinearLayout {
    private final int DEFAULT_MAX_STAR;
    private final int DEFAULT_MIN_STAR;
    public Map<Integer, View> _$_findViewCache;
    private boolean inputState;
    private int maxStar;
    private final int minStar;

    public InputStatViewAddTask(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public InputStatViewAddTask(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        this.DEFAULT_MAX_STAR = 3;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.InputStatView);
        this.maxStar = typedArrayObtainStyledAttributes.getInt(R.styleable.InputStatView_maxStar, this.DEFAULT_MAX_STAR);
        this.minStar = typedArrayObtainStyledAttributes.getInt(R.styleable.InputStatView_minStar, this.DEFAULT_MIN_STAR);
        this.inputState = typedArrayObtainStyledAttributes.getBoolean(R.styleable.InputStatView_input_state, this.inputState);
        int iCoerceAtMost = RangesKt.coerceAtMost(typedArrayObtainStyledAttributes.getInt(R.styleable.InputStatView_defaultStar, this.DEFAULT_MIN_STAR), this.maxStar);
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater.from(context).inflate(R.layout.taskrewardstu_input_start_addtask, (ViewGroup) this, true);
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_num);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_num");
        textView.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {
                if (this.this$0.checkCanUse()) {
                    this.this$0.setViewStatus();
                }
            }

            @Override
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence text, int start, int before, int count) {
            }
        });
        ((TextView) _$_findCachedViewById(R.id.tv_num)).setEnabled(this.inputState);
        ((TextView) _$_findCachedViewById(R.id.tv_num)).setTypeface(FontProvider.getTypeface(FontType.DIN_MEDIUM));
        setText(iCoerceAtMost);
        ((ImageView) _$_findCachedViewById(R.id.tv_add)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                InputStatViewAddTask.m250_init_$lambda2(this.f$0, view);
            }
        });
        ((ImageView) _$_findCachedViewById(R.id.tv_reduce)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                InputStatViewAddTask.m251_init_$lambda4(this.f$0, view);
            }
        });
    }

    public InputStatViewAddTask(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    private static final void m250_init_$lambda2(InputStatViewAddTask inputStatViewAddTask, View view) {
        Intrinsics.checkNotNullParameter(inputStatViewAddTask, "this$0");
        inputStatViewAddTask.setText(RangesKt.coerceAtMost(inputStatViewAddTask.getCurrent() + 1, inputStatViewAddTask.getMaxStar()));
    }

    private static final void m251_init_$lambda4(InputStatViewAddTask inputStatViewAddTask, View view) {
        Intrinsics.checkNotNullParameter(inputStatViewAddTask, "this$0");
        inputStatViewAddTask.setText(RangesKt.coerceAtLeast(inputStatViewAddTask.getCurrent() - 1, inputStatViewAddTask.minStar));
    }

    private final boolean checkCanUse() {
        String strValueOf = String.valueOf(getText());
        Integer intOrNull = StringsKt.toIntOrNull(strValueOf);
        if (intOrNull == null) {
            setText(this.minStar);
            return false;
        }
        int iIntValue = intOrNull.intValue();
        int i = this.minStar;
        if (iIntValue < i) {
            ToastExtendKt.toast$default(Intrinsics.stringPlus("不能低于", Integer.valueOf(i)), false, 1, (Object) null);
            setText(this.minStar);
            return false;
        }
        int iIntValue2 = intOrNull.intValue();
        int i2 = this.maxStar;
        if (iIntValue2 > i2) {
            ToastExtendKt.toast$default(Intrinsics.stringPlus("不能高于", Integer.valueOf(i2)), false, 1, (Object) null);
            setText(this.maxStar);
            return false;
        }
        if (strValueOf.length() == intOrNull.toString().length()) {
            return true;
        }
        setText(intOrNull.intValue());
        return false;
    }

    private final void checkState(ImageView view, boolean enable) {
        if (view.isEnabled() == enable) {
            return;
        }
        view.setEnabled(enable);
    }

    private final void setViewStatus() {
        Integer currentVal = getCurrentVal();
        if (currentVal == null) {
            setText(this.minStar);
            return;
        }
        int iIntValue = currentVal.intValue();
        if (iIntValue == this.maxStar) {
            ImageView imageView = (ImageView) _$_findCachedViewById(R.id.tv_add);
            Intrinsics.checkNotNullExpressionValue(imageView, "tv_add");
            checkState(imageView, false);
            ImageView imageView2 = (ImageView) _$_findCachedViewById(R.id.tv_reduce);
            Intrinsics.checkNotNullExpressionValue(imageView2, "tv_reduce");
            checkState(imageView2, true);
            return;
        }
        if (iIntValue == this.minStar) {
            ImageView imageView3 = (ImageView) _$_findCachedViewById(R.id.tv_add);
            Intrinsics.checkNotNullExpressionValue(imageView3, "tv_add");
            checkState(imageView3, true);
            ImageView imageView4 = (ImageView) _$_findCachedViewById(R.id.tv_reduce);
            Intrinsics.checkNotNullExpressionValue(imageView4, "tv_reduce");
            checkState(imageView4, false);
            return;
        }
        ImageView imageView5 = (ImageView) _$_findCachedViewById(R.id.tv_add);
        Intrinsics.checkNotNullExpressionValue(imageView5, "tv_add");
        checkState(imageView5, true);
        ImageView imageView6 = (ImageView) _$_findCachedViewById(R.id.tv_reduce);
        Intrinsics.checkNotNullExpressionValue(imageView6, "tv_reduce");
        checkState(imageView6, true);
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

    public final int getCurrent() {
        Integer text = getText();
        return text == null ? this.minStar : text.intValue();
    }

    public final Integer getCurrentVal() {
        return getText();
    }

    public final int getMaxStar() {
        return this.maxStar;
    }

    public final Integer getText() {
        return StringsKt.toIntOrNull(StringsKt.replace$default(((TextView) _$_findCachedViewById(R.id.tv_num)).getText().toString(), "x", "", false, 4, (Object) null));
    }

    public final void setMaxStar(int i) {
        this.maxStar = i;
    }

    public final void setText(int i) {
        ((TextView) _$_findCachedViewById(R.id.tv_num)).setText(Intrinsics.stringPlus("x", Integer.valueOf(i)));
        if (i == 0) {
            ViewExtendKt.gone((ImageView) _$_findCachedViewById(R.id.star1));
            ViewExtendKt.gone((ImageView) _$_findCachedViewById(R.id.star2));
            ViewExtendKt.gone((ImageView) _$_findCachedViewById(R.id.star3));
            ViewExtendKt.gone((TextView) _$_findCachedViewById(R.id.tv_num));
            ViewExtendKt.visible((TextView) _$_findCachedViewById(R.id.tv_prompt));
            return;
        }
        if (i == 1) {
            ViewExtendKt.visible((ImageView) _$_findCachedViewById(R.id.star1));
            ViewExtendKt.gone((ImageView) _$_findCachedViewById(R.id.star2));
            ViewExtendKt.gone((ImageView) _$_findCachedViewById(R.id.star3));
            ViewExtendKt.gone((TextView) _$_findCachedViewById(R.id.tv_num));
            ViewExtendKt.gone((TextView) _$_findCachedViewById(R.id.tv_prompt));
            return;
        }
        if (i == 2) {
            ViewExtendKt.visible((ImageView) _$_findCachedViewById(R.id.star1));
            ViewExtendKt.visible((ImageView) _$_findCachedViewById(R.id.star2));
            ViewExtendKt.gone((ImageView) _$_findCachedViewById(R.id.star3));
            ViewExtendKt.gone((TextView) _$_findCachedViewById(R.id.tv_num));
            ViewExtendKt.gone((TextView) _$_findCachedViewById(R.id.tv_prompt));
            return;
        }
        if (i != 3) {
            ViewExtendKt.visible((ImageView) _$_findCachedViewById(R.id.star1));
            ViewExtendKt.gone((ImageView) _$_findCachedViewById(R.id.star2));
            ViewExtendKt.gone((ImageView) _$_findCachedViewById(R.id.star3));
            ViewExtendKt.visible((TextView) _$_findCachedViewById(R.id.tv_num));
            ViewExtendKt.gone((TextView) _$_findCachedViewById(R.id.tv_prompt));
            return;
        }
        ViewExtendKt.visible((ImageView) _$_findCachedViewById(R.id.star1));
        ViewExtendKt.visible((ImageView) _$_findCachedViewById(R.id.star2));
        ViewExtendKt.visible((ImageView) _$_findCachedViewById(R.id.star3));
        ViewExtendKt.gone((TextView) _$_findCachedViewById(R.id.tv_num));
        ViewExtendKt.gone((TextView) _$_findCachedViewById(R.id.tv_prompt));
    }
}
