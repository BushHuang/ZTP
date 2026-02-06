package com.xh.module.taskrewardstu.widget.ptc;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.ScrollView;
import androidx.appcompat.widget.AppCompatTextView;
import com.oneday.text.core.PowerTextInputConnection;
import com.oneday.text.core.PowerTextMovementMethod;
import com.oneday.text.drawable.CursorDrawable;
import com.oneday.text.listener.InputConnectionCallback;
import com.xh.module.taskrewardstu.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u0000 =2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001=B\u0017\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bB%\b\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0014H\u0016J\u0010\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u0014H\u0016J\b\u0010\u001c\u001a\u00020\u0014H\u0016J\b\u0010\u001d\u001a\u00020\u0014H\u0016J\b\u0010\u001e\u001a\u00020\u0014H\u0016J\b\u0010\u001f\u001a\u0004\u0018\u00010\u000fJ\b\u0010 \u001a\u0004\u0018\u00010\u0016J\u0014\u0010!\u001a\u0004\u0018\u00010\u00122\b\u0010\"\u001a\u0004\u0018\u00010#H\u0002J\u0006\u0010$\u001a\u00020\u0014J\u0018\u0010%\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u0007H\u0002J\u001e\u0010'\u001a\u00020\u00142\u0006\u0010(\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020*J\b\u0010,\u001a\u00020\u0007H\u0016J\u0010\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200H\u0016J\b\u00101\u001a\u00020\u0014H\u0014J\"\u00102\u001a\u00020\u00142\u0006\u00103\u001a\u00020\u00072\u0006\u00104\u001a\u00020\f2\b\u00105\u001a\u0004\u0018\u000106H\u0014J\u0010\u00107\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u000e\u00108\u001a\u00020\u00142\u0006\u0010&\u001a\u00020\u0007J \u00109\u001a\u00020\u00142\u0006\u0010(\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020*H\u0016J\u0010\u0010:\u001a\u00020\u00072\u0006\u0010;\u001a\u00020<H\u0014R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Lcom/xh/module/taskrewardstu/widget/ptc/HandWriteTextInputView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Lcom/xh/module/taskrewardstu/widget/ptc/CustomInputTextViewCallback;", "Lcom/oneday/text/listener/InputConnectionCallback;", "context", "Landroid/content/Context;", "isEllipsis", "", "(Landroid/content/Context;Z)V", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mFocusInputSpan", "Lcom/xh/module/taskrewardstu/widget/ptc/CustomInputSpanListener;", "mIsEllipsis", "mParentScrollView", "Landroid/widget/ScrollView;", "commitText", "", "text", "", "delChar", "dispatchTouchEvent", "event", "Landroid/view/MotionEvent;", "dpadLeft", "dpadRight", "finishComposingText", "forwardDelChar", "getCurrentInputSpan", "getCurrentText", "getParentScrollView", "view", "Landroid/view/View;", "hideCursorDrawable", "init", "isEditable", "initFirstFocus", "inputSpan", "x", "", "y", "onCheckIsTextEditor", "onCreateInputConnection", "Landroid/view/inputmethod/InputConnection;", "outAttrs", "Landroid/view/inputmethod/EditorInfo;", "onDetachedFromWindow", "onFocusChanged", "focused", "direction", "previouslyFocusedRect", "Landroid/graphics/Rect;", "setComposingText", "setEditable", "updateFocus", "verifyDrawable", "who", "Landroid/graphics/drawable/Drawable;", "Companion", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class HandWriteTextInputView extends AppCompatTextView implements CustomInputTextViewCallback, InputConnectionCallback {
    private static final String TAG;
    public Map<Integer, View> _$_findViewCache;
    private CustomInputSpanListener mFocusInputSpan;
    private boolean mIsEllipsis;
    private ScrollView mParentScrollView;

    static {
        String simpleName = HandWriteTextInputView.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "HandWriteTextInputView::class.java.simpleName");
        TAG = simpleName;
    }

    public HandWriteTextInputView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public HandWriteTextInputView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public HandWriteTextInputView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.HandWriteTextInputView);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R.styleable.HandWriteTextInputView_is_ellipsis, false);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.HandWriteTextInputView_is_editable, false);
        typedArrayObtainStyledAttributes.recycle();
        init(z, z2);
    }

    public HandWriteTextInputView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? -1 : i);
    }

    public HandWriteTextInputView(Context context, boolean z) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        init(z, false);
    }

    private final ScrollView getParentScrollView(View view) {
        if (view == null) {
            return null;
        }
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        ScrollView scrollView = view2 instanceof ScrollView ? (ScrollView) view2 : null;
        return scrollView == null ? getParentScrollView(view2) : scrollView;
    }

    private final void init(boolean isEllipsis, boolean isEditable) {
        this.mIsEllipsis = isEllipsis;
        if (!isEllipsis) {
            setMovementMethod(PowerTextMovementMethod.INSTANCE);
        }
        if (isEditable) {
            setFocusable(true);
            setFocusableInTouchMode(true);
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

    @Override
    public void commitText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        CustomInputSpanListener customInputSpanListener = this.mFocusInputSpan;
        if (customInputSpanListener == null) {
            return;
        }
        int limitLength = customInputSpanListener.getLimitLength();
        int length = customInputSpanListener.getText().length();
        if ((limitLength <= 0 || (length < limitLength && length + text.length() <= limitLength)) && customInputSpanListener.commitText(this, text)) {
            invalidate();
        }
    }

    @Override
    public void delChar() {
        CustomInputSpanListener customInputSpanListener = this.mFocusInputSpan;
        if (customInputSpanListener == null) {
            return;
        }
        customInputSpanListener.delChar();
        invalidate();
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int selectionStart = getSelectionStart();
        int selectionEnd = getSelectionEnd();
        if (selectionStart != selectionEnd && event.getActionMasked() == 0) {
            Log.w(TAG, "startSelection = [" + selectionStart + "], endSelection = [" + selectionEnd + ']');
            CharSequence text = getText();
            setText((CharSequence) null);
            setText(text);
        }
        return super.dispatchTouchEvent(event);
    }

    @Override
    public void dpadLeft() {
        CustomInputSpanListener customInputSpanListener = this.mFocusInputSpan;
        if (customInputSpanListener == null) {
            return;
        }
        customInputSpanListener.dpadLeft();
    }

    @Override
    public void dpadRight() {
        CustomInputSpanListener customInputSpanListener = this.mFocusInputSpan;
        if (customInputSpanListener == null) {
            return;
        }
        customInputSpanListener.dpadRight();
    }

    @Override
    public void finishComposingText() {
        CustomInputSpanListener customInputSpanListener = this.mFocusInputSpan;
        if (customInputSpanListener == null) {
            return;
        }
        customInputSpanListener.finishComposingText();
        invalidate();
    }

    @Override
    public void forwardDelChar() {
        CustomInputSpanListener customInputSpanListener = this.mFocusInputSpan;
        if (customInputSpanListener == null) {
            return;
        }
        customInputSpanListener.forwardDelChar();
        invalidate();
    }

    public final CustomInputSpanListener getMFocusInputSpan() {
        return this.mFocusInputSpan;
    }

    public final String getCurrentText() {
        CustomInputSpanListener customInputSpanListener = this.mFocusInputSpan;
        if (customInputSpanListener == null) {
            return null;
        }
        return customInputSpanListener.getText();
    }

    public final void hideCursorDrawable() {
        CustomInputSpanListener customInputSpanListener = this.mFocusInputSpan;
        if (customInputSpanListener == null) {
            return;
        }
        customInputSpanListener.setFocus(false, -1.0f);
    }

    public final void initFirstFocus(CustomInputSpanListener inputSpan, float x, float y) {
        Intrinsics.checkNotNullParameter(inputSpan, "inputSpan");
        inputSpan.initFocus(this, true, x);
        CustomInputSpanListener customInputSpanListener = this.mFocusInputSpan;
        if (customInputSpanListener == null) {
            this.mFocusInputSpan = inputSpan;
        } else if (customInputSpanListener != inputSpan) {
            if (customInputSpanListener != null) {
                customInputSpanListener.setFocus(false, x);
            }
            this.mFocusInputSpan = inputSpan;
        }
    }

    @Override
    public boolean onCheckIsTextEditor() {
        return !this.mIsEllipsis || super.onCheckIsTextEditor();
    }

    @Override
    public InputConnection onCreateInputConnection(EditorInfo outAttrs) {
        Intrinsics.checkNotNullParameter(outAttrs, "outAttrs");
        if (!this.mIsEllipsis) {
            return new PowerTextInputConnection(this, true);
        }
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(outAttrs);
        Intrinsics.checkNotNullExpressionValue(inputConnectionOnCreateInputConnection, "{\n            super.onCr…ction(outAttrs)\n        }");
        return inputConnectionOnCreateInputConnection;
    }

    @Override
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override
    protected void onFocusChanged(boolean focused, int direction, Rect previouslyFocusedRect) {
        CustomInputSpanListener customInputSpanListener;
        super.onFocusChanged(focused, direction, previouslyFocusedRect);
        if (focused || (customInputSpanListener = this.mFocusInputSpan) == null) {
            return;
        }
        customInputSpanListener.setFocus(false, -1.0f);
    }

    @Override
    public void setComposingText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        CustomInputSpanListener customInputSpanListener = this.mFocusInputSpan;
        if (customInputSpanListener != null && customInputSpanListener.setComposingText(this, text)) {
            invalidate();
        }
    }

    public final void setEditable(boolean isEditable) {
        setFocusable(isEditable);
        setFocusableInTouchMode(isEditable);
    }

    @Override
    public void updateFocus(CustomInputSpanListener inputSpan, float x, float y) {
        Intrinsics.checkNotNullParameter(inputSpan, "inputSpan");
        inputSpan.setFocus(true, x);
        CustomInputSpanListener customInputSpanListener = this.mFocusInputSpan;
        if (customInputSpanListener == null) {
            this.mFocusInputSpan = inputSpan;
        } else if (customInputSpanListener != inputSpan) {
            if (customInputSpanListener != null) {
                customInputSpanListener.setFocus(false, x);
            }
            this.mFocusInputSpan = inputSpan;
        }
    }

    @Override
    protected boolean verifyDrawable(Drawable who) {
        Intrinsics.checkNotNullParameter(who, "who");
        return (who instanceof CursorDrawable) || super.verifyDrawable(who);
    }
}
