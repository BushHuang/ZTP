package com.oneday.text.core;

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
import com.oneday.text.R;
import com.oneday.text.drawable.CursorDrawable;
import com.oneday.text.listener.InputConnectionCallback;
import com.oneday.text.listener.InputSpanListener;
import com.oneday.text.listener.InputTextViewCallback;
import com.oneday.text.listener.KeyboardLayoutListener;
import com.oneday.text.utils.IMUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u0000 B2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001BB\u0017\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tB%\b\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0017H\u0016J\u0010\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u0017H\u0016J\b\u0010\u001f\u001a\u00020\u0017H\u0016J\b\u0010 \u001a\u00020\u0017H\u0016J\b\u0010!\u001a\u00020\u0017H\u0016J\u0014\u0010\"\u001a\u0004\u0018\u00010\u00152\b\u0010#\u001a\u0004\u0018\u00010$H\u0002J\u0006\u0010%\u001a\u00020\u0017J\u0018\u0010&\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010'\u001a\u00020\bH\u0002J\u0010\u0010(\u001a\u00020\u00172\u0006\u0010)\u001a\u00020*H\u0002J\b\u0010+\u001a\u00020\bH\u0016J\u0010\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/H\u0016J\b\u00100\u001a\u00020\u0017H\u0014J\"\u00101\u001a\u00020\u00172\u0006\u00102\u001a\u00020\b2\u0006\u00103\u001a\u00020\r2\b\u00104\u001a\u0004\u0018\u000105H\u0014J \u00106\u001a\u00020\u00172\u0006\u00107\u001a\u00020\b2\u0006\u00108\u001a\u00020*2\u0006\u00109\u001a\u00020\rH\u0016J\u0010\u0010:\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u000e\u0010;\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\bJ \u0010<\u001a\u00020\u00172\u0006\u0010=\u001a\u00020\u00102\u0006\u0010>\u001a\u00020*2\u0006\u0010)\u001a\u00020*H\u0016J\u0010\u0010?\u001a\u00020\b2\u0006\u0010@\u001a\u00020AH\u0014R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006C"}, d2 = {"Lcom/oneday/text/core/TextInputView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Lcom/oneday/text/listener/InputTextViewCallback;", "Lcom/oneday/text/listener/InputConnectionCallback;", "Lcom/oneday/text/listener/KeyboardLayoutListener;", "context", "Landroid/content/Context;", "isEllipsis", "", "(Landroid/content/Context;Z)V", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mFocusInputSpan", "Lcom/oneday/text/listener/InputSpanListener;", "mIsEllipsis", "mKeyboardChangeListener", "Lcom/oneday/text/core/KeyboardOnGlobalChangeListener;", "mParentScrollView", "Landroid/widget/ScrollView;", "commitText", "", "text", "", "delChar", "dispatchTouchEvent", "event", "Landroid/view/MotionEvent;", "dpadLeft", "dpadRight", "finishComposingText", "forwardDelChar", "getParentScrollView", "view", "Landroid/view/View;", "hideCursorDrawable", "init", "isEditable", "initKeyboardChangeListener", "y", "", "onCheckIsTextEditor", "onCreateInputConnection", "Landroid/view/inputmethod/InputConnection;", "outAttrs", "Landroid/view/inputmethod/EditorInfo;", "onDetachedFromWindow", "onFocusChanged", "focused", "direction", "previouslyFocusedRect", "Landroid/graphics/Rect;", "onKeyboardStateChanged", "isActive", "focusY", "keyboardHeight", "setComposingText", "setEditable", "updateFocus", "inputSpan", "x", "verifyDrawable", "who", "Landroid/graphics/drawable/Drawable;", "Companion", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
public class TextInputView extends AppCompatTextView implements InputTextViewCallback, InputConnectionCallback, KeyboardLayoutListener {
    private static final String TAG = TextInputView.class.getSimpleName();
    private HashMap _$_findViewCache;
    private InputSpanListener mFocusInputSpan;
    private boolean mIsEllipsis;
    private KeyboardOnGlobalChangeListener mKeyboardChangeListener;
    private ScrollView mParentScrollView;

    public TextInputView(Context context) {
        this(context, null, 0, 6, null);
    }

    public TextInputView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public TextInputView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkParameterIsNotNull(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.TextInputView);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R.styleable.TextInputView_is_ellipsis, false);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.TextInputView_is_editable, false);
        typedArrayObtainStyledAttributes.recycle();
        init(z, z2);
    }

    public TextInputView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? (AttributeSet) null : attributeSet, (i2 & 4) != 0 ? -1 : i);
    }

    public TextInputView(Context context, boolean z) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        init(z, false);
    }

    private final ScrollView getParentScrollView(View view) {
        if (view == null) {
            return null;
        }
        Object parent = view.getParent();
        if (!(parent instanceof View)) {
            parent = null;
        }
        View view2 = (View) parent;
        ScrollView scrollView = (ScrollView) (view2 instanceof ScrollView ? view2 : null);
        return scrollView != null ? scrollView : getParentScrollView(view2);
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

    private final void initKeyboardChangeListener(float y) {
        if (this.mKeyboardChangeListener == null) {
            KeyboardOnGlobalChangeListener keyboardOnGlobalChangeListener = new KeyboardOnGlobalChangeListener(this);
            this.mKeyboardChangeListener = keyboardOnGlobalChangeListener;
            if (keyboardOnGlobalChangeListener != null) {
                keyboardOnGlobalChangeListener.setKeyboardLayoutListener(this);
            }
            getViewTreeObserver().addOnGlobalLayoutListener(this.mKeyboardChangeListener);
        }
        KeyboardOnGlobalChangeListener keyboardOnGlobalChangeListener2 = this.mKeyboardChangeListener;
        if (keyboardOnGlobalChangeListener2 != null) {
            keyboardOnGlobalChangeListener2.setFocusY(y);
        }
    }

    public void _$_clearFindViewByIdCache() {
        HashMap map = this._$_findViewCache;
        if (map != null) {
            map.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override
    public void commitText(String text) {
        Intrinsics.checkParameterIsNotNull(text, "text");
        InputSpanListener inputSpanListener = this.mFocusInputSpan;
        if (inputSpanListener != null) {
            int limitLength = inputSpanListener.getLimitLength();
            int length = inputSpanListener.getText().length();
            if (limitLength > 0 && (length >= limitLength || length + text.length() > limitLength)) {
                IMUtils.INSTANCE.hideSoftInput(this);
                inputSpanListener.setFocus(false, -1.0f);
            } else if (inputSpanListener.commitText(this, text)) {
                invalidate();
            }
        }
    }

    @Override
    public void delChar() {
        InputSpanListener inputSpanListener = this.mFocusInputSpan;
        if (inputSpanListener != null) {
            inputSpanListener.delChar();
            invalidate();
        }
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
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
        InputSpanListener inputSpanListener = this.mFocusInputSpan;
        if (inputSpanListener != null) {
            inputSpanListener.dpadLeft();
        }
    }

    @Override
    public void dpadRight() {
        InputSpanListener inputSpanListener = this.mFocusInputSpan;
        if (inputSpanListener != null) {
            inputSpanListener.dpadRight();
        }
    }

    @Override
    public void finishComposingText() {
        InputSpanListener inputSpanListener = this.mFocusInputSpan;
        if (inputSpanListener != null) {
            inputSpanListener.finishComposingText();
            invalidate();
        }
    }

    @Override
    public void forwardDelChar() {
        InputSpanListener inputSpanListener = this.mFocusInputSpan;
        if (inputSpanListener != null) {
            inputSpanListener.forwardDelChar();
            invalidate();
        }
    }

    public final void hideCursorDrawable() {
        InputSpanListener inputSpanListener = this.mFocusInputSpan;
        if (inputSpanListener != null) {
            inputSpanListener.setFocus(false, -1.0f);
        }
    }

    @Override
    public boolean onCheckIsTextEditor() {
        return !this.mIsEllipsis || super.onCheckIsTextEditor();
    }

    @Override
    public InputConnection onCreateInputConnection(EditorInfo outAttrs) {
        Intrinsics.checkParameterIsNotNull(outAttrs, "outAttrs");
        if (!this.mIsEllipsis) {
            return new PowerTextInputConnection(this, true);
        }
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(outAttrs);
        Intrinsics.checkExpressionValueIsNotNull(inputConnectionOnCreateInputConnection, "super.onCreateInputConnection(outAttrs)");
        return inputConnectionOnCreateInputConnection;
    }

    @Override
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        KeyboardOnGlobalChangeListener keyboardOnGlobalChangeListener = this.mKeyboardChangeListener;
        if (keyboardOnGlobalChangeListener != null) {
            getViewTreeObserver().removeOnGlobalLayoutListener(keyboardOnGlobalChangeListener);
            this.mKeyboardChangeListener = (KeyboardOnGlobalChangeListener) null;
        }
    }

    @Override
    protected void onFocusChanged(boolean focused, int direction, Rect previouslyFocusedRect) {
        super.onFocusChanged(focused, direction, previouslyFocusedRect);
        if (focused) {
            return;
        }
        InputSpanListener inputSpanListener = this.mFocusInputSpan;
        if (inputSpanListener != null) {
            inputSpanListener.setFocus(false, -1.0f);
        }
        IMUtils.INSTANCE.hideSoftInput(this);
    }

    @Override
    public void onKeyboardStateChanged(boolean isActive, float focusY, int keyboardHeight) {
        if (!isActive) {
            hideCursorDrawable();
            return;
        }
        float f = keyboardHeight;
        if (focusY > f) {
            if (this.mParentScrollView == null) {
                this.mParentScrollView = getParentScrollView(this);
            }
            ScrollView scrollView = this.mParentScrollView;
            if (scrollView != null) {
                scrollView.smoothScrollTo(0, (int) (focusY - f));
            }
        }
    }

    @Override
    public void setComposingText(String text) {
        Intrinsics.checkParameterIsNotNull(text, "text");
        InputSpanListener inputSpanListener = this.mFocusInputSpan;
        if (inputSpanListener == null || !inputSpanListener.setComposingText(this, text)) {
            return;
        }
        invalidate();
    }

    public final void setEditable(boolean isEditable) {
        setFocusable(isEditable);
        setFocusableInTouchMode(isEditable);
    }

    @Override
    public void updateFocus(InputSpanListener inputSpan, float x, float y) {
        Intrinsics.checkParameterIsNotNull(inputSpan, "inputSpan");
        inputSpan.setFocus(true, x);
        InputSpanListener inputSpanListener = this.mFocusInputSpan;
        if (inputSpanListener == null) {
            this.mFocusInputSpan = inputSpan;
            IMUtils.INSTANCE.restartSoftInput(this);
        } else if (inputSpanListener != inputSpan) {
            if (inputSpanListener != null) {
                inputSpanListener.setFocus(false, x);
            }
            this.mFocusInputSpan = inputSpan;
            IMUtils.INSTANCE.restartSoftInput(this);
        }
        initKeyboardChangeListener(y);
        IMUtils.INSTANCE.showSoftInput(this);
    }

    @Override
    protected boolean verifyDrawable(Drawable who) {
        Intrinsics.checkParameterIsNotNull(who, "who");
        return (who instanceof CursorDrawable) || super.verifyDrawable(who);
    }
}
