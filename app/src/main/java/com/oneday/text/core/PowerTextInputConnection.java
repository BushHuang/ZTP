package com.oneday.text.core;

import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import com.oneday.text.listener.InputConnectionCallback;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u0019*\f\b\u0000\u0010\u0001*\u00020\u0002*\u00020\u00032\u00020\u0004:\u0001\u0019B\u0015\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0018\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0010H\u0016J\b\u0010\u0014\u001a\u00020\u0007H\u0016J\u0010\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0018\u0010\u0018\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u0013\u0010\u0005\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/oneday/text/core/PowerTextInputConnection;", "I", "Lcom/oneday/text/listener/InputConnectionCallback;", "Landroid/view/View;", "Landroid/view/inputmethod/BaseInputConnection;", "callback", "fullEditor", "", "(Landroid/view/View;Z)V", "getCallback", "()Landroid/view/View;", "Landroid/view/View;", "commitText", "text", "", "newCursorPosition", "", "deleteSurroundingText", "beforeLength", "afterLength", "finishComposingText", "sendKeyEvent", "event", "Landroid/view/KeyEvent;", "setComposingText", "Companion", "power-text-core_release"}, k = 1, mv = {1, 1, 15})
public final class PowerTextInputConnection<I extends View & InputConnectionCallback> extends BaseInputConnection {
    private static final String TAG = PowerTextInputConnection.class.getSimpleName();
    private final I callback;

    public PowerTextInputConnection(I i, boolean z) {
        super(i, z);
        Intrinsics.checkParameterIsNotNull(i, "callback");
        this.callback = i;
    }

    @Override
    public boolean commitText(CharSequence text, int newCursorPosition) {
        Intrinsics.checkParameterIsNotNull(text, "text");
        if (TextUtils.isEmpty(text)) {
            return true;
        }
        super.commitText(text, newCursorPosition);
        this.callback.commitText(text.toString());
        return true;
    }

    @Override
    public boolean deleteSurroundingText(int beforeLength, int afterLength) {
        return (beforeLength == 1 && afterLength == 0) ? sendKeyEvent(new KeyEvent(0, 67)) && sendKeyEvent(new KeyEvent(1, 67)) : super.deleteSurroundingText(beforeLength, afterLength);
    }

    @Override
    public boolean finishComposingText() {
        super.finishComposingText();
        this.callback.finishComposingText();
        return true;
    }

    public final I getCallback() {
        return this.callback;
    }

    @Override
    public boolean sendKeyEvent(KeyEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        if (event.getAction() == 1) {
            int keyCode = event.getKeyCode();
            if (keyCode >= 7 && keyCode <= 16) {
                this.callback.commitText(String.valueOf(keyCode - 7));
            }
            if (keyCode == 21) {
                this.callback.dpadLeft();
            } else if (keyCode == 22) {
                this.callback.dpadRight();
            } else if (keyCode == 67) {
                this.callback.delChar();
            } else if (keyCode == 112) {
                this.callback.forwardDelChar();
            }
            this.callback.postInvalidate();
        }
        return true;
    }

    @Override
    public boolean setComposingText(CharSequence text, int newCursorPosition) {
        Intrinsics.checkParameterIsNotNull(text, "text");
        super.setComposingText(text, newCursorPosition);
        this.callback.setComposingText(text.toString());
        return true;
    }
}
