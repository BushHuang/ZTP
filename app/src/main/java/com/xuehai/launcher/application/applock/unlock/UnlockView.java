package com.xuehai.launcher.application.applock.unlock;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.application.R;
import com.xuehai.launcher.application.applock.unlock.UnlockKeyboardAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 &2\u00020\u0001:\u0002&'B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0015J\u0006\u0010\u0017\u001a\u00020\u0015J\u0006\u0010\u0018\u001a\u00020\u0015J\b\u0010\u0019\u001a\u00020\u0015H\u0002J\u0006\u0010\u001a\u001a\u00020\u001bJ\b\u0010\u001c\u001a\u00020\u0015H\u0014J\u0010\u0010\u001d\u001a\u00020\u00152\b\u0010\u001e\u001a\u0004\u0018\u00010\u001bJ\u0010\u0010\u001f\u001a\u00020\u00152\b\u0010 \u001a\u0004\u0018\u00010\u001bJ\u001a\u0010!\u001a\u00020\u00152\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00150\"J\u000e\u0010$\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010%\u001a\u00020\u0015R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\t0\u000ej\b\u0012\u0004\u0012\u00020\t`\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/xuehai/launcher/application/applock/unlock/UnlockView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "listener", "Lcom/xuehai/launcher/application/applock/unlock/UnlockView$OnInputListener;", "passwordList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "runnable", "Ljava/lang/Runnable;", "unlockPasswordAdapter", "Lcom/xuehai/launcher/application/applock/unlock/UnlockPasswordAdapter;", "clearErrorText", "", "clearHintText", "clearPassword", "hideForgetPassword", "initView", "numListToString", "", "onDetachedFromWindow", "setErrorText", "errorText", "setHintText", "hintText", "setOnForgetPasswordClickListener", "Lkotlin/Function1;", "Landroid/view/View;", "setPasswordInputListener", "showForgetPassword", "Companion", "OnInputListener", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UnlockView extends ConstraintLayout {
    private static final long DELAY_CLEAR_TIME = 200;
    private static final int PASSWORD_LENGTH = 4;
    public Map<Integer, View> _$_findViewCache;
    private OnInputListener listener;
    private final ArrayList<Integer> passwordList;
    private final Runnable runnable;
    private UnlockPasswordAdapter unlockPasswordAdapter;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/xuehai/launcher/application/applock/unlock/UnlockView$OnInputListener;", "", "onFinishInput", "", "str", "", "onStartInput", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface OnInputListener {
        void onFinishInput(String str);

        void onStartInput(String str);
    }

    public UnlockView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public UnlockView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public UnlockView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        this.passwordList = new ArrayList<>();
        this.runnable = new Runnable() {
            @Override
            public final void run() {
                UnlockView.m361runnable$lambda0(this.f$0);
            }
        };
        initView();
    }

    private final void initView() {
        LayoutInflater.from(getContext()).inflate(R.layout.framelayout_unlock, (ViewGroup) this, true);
        ((RecyclerView) _$_findCachedViewById(R.id.rvPassword)).setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.unlockPasswordAdapter = new UnlockPasswordAdapter(4);
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.rvPassword);
        UnlockPasswordAdapter unlockPasswordAdapter = this.unlockPasswordAdapter;
        if (unlockPasswordAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("unlockPasswordAdapter");
            unlockPasswordAdapter = null;
        }
        recyclerView.setAdapter(unlockPasswordAdapter);
        ((RecyclerView) _$_findCachedViewById(R.id.rvKeyboard)).setLayoutManager(new GridLayoutManager(getContext(), 3));
        ((RecyclerView) _$_findCachedViewById(R.id.rvKeyboard)).setAdapter(new UnlockKeyboardAdapter(new UnlockKeyboardAdapter.KeyboardListener() {
            @Override
            public void onClear() {
                UnlockView.this.clearPassword();
            }

            @Override
            public void onDelete() {
                if (UnlockView.this.passwordList.size() > 0) {
                    UnlockView.this.passwordList.remove(0);
                    UnlockPasswordAdapter unlockPasswordAdapter2 = UnlockView.this.unlockPasswordAdapter;
                    if (unlockPasswordAdapter2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("unlockPasswordAdapter");
                        unlockPasswordAdapter2 = null;
                    }
                    unlockPasswordAdapter2.setInputLengthAndRefresh(UnlockView.this.passwordList.size());
                }
            }

            @Override
            public void onNumInput(int num) {
                OnInputListener onInputListener;
                if (UnlockView.this.passwordList.size() < 4) {
                    UnlockView.this.passwordList.add(0, Integer.valueOf(num));
                    UnlockPasswordAdapter unlockPasswordAdapter2 = UnlockView.this.unlockPasswordAdapter;
                    if (unlockPasswordAdapter2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("unlockPasswordAdapter");
                        unlockPasswordAdapter2 = null;
                    }
                    unlockPasswordAdapter2.setInputLengthAndRefresh(UnlockView.this.passwordList.size());
                    if (UnlockView.this.passwordList.size() == 1 && (onInputListener = UnlockView.this.listener) != null) {
                        onInputListener.onStartInput(UnlockView.this.numListToString());
                    }
                    if (UnlockView.this.passwordList.size() == 4) {
                        UnlockView unlockView = UnlockView.this;
                        unlockView.postDelayed(unlockView.runnable, 200L);
                    }
                }
            }
        }));
        ((TextView) _$_findCachedViewById(R.id.tvForgetPassword)).getPaint().setFlags(((TextView) _$_findCachedViewById(R.id.tvForgetPassword)).getPaint().getFlags() | 8);
    }

    private static final void m361runnable$lambda0(UnlockView unlockView) {
        Intrinsics.checkNotNullParameter(unlockView, "this$0");
        OnInputListener onInputListener = unlockView.listener;
        if (onInputListener != null) {
            onInputListener.onFinishInput(unlockView.numListToString());
        }
    }

    private static final void m362setOnForgetPasswordClickListener$lambda3(Function1 function1, View view) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(view);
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

    public final void clearErrorText() {
        ((TextView) _$_findCachedViewById(R.id.tvErrorMessage)).setText("");
    }

    public final void clearHintText() {
        ((TextView) _$_findCachedViewById(R.id.tvHint)).setText("");
    }

    public final void clearPassword() {
        this.passwordList.clear();
        UnlockPasswordAdapter unlockPasswordAdapter = this.unlockPasswordAdapter;
        if (unlockPasswordAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("unlockPasswordAdapter");
            unlockPasswordAdapter = null;
        }
        unlockPasswordAdapter.setInputLengthAndRefresh(this.passwordList.size());
    }

    public final void hideForgetPassword() {
        ((TextView) _$_findCachedViewById(R.id.tvForgetPassword)).setVisibility(8);
    }

    public final String numListToString() {
        StringBuffer stringBuffer = new StringBuffer();
        Iterator<T> it = this.passwordList.iterator();
        while (it.hasNext()) {
            stringBuffer.append(((Number) it.next()).intValue());
        }
        String string = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuffer().apply {\n …   }\n        }.toString()");
        return string;
    }

    @Override
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.runnable);
    }

    public final void setErrorText(String errorText) {
        ((TextView) _$_findCachedViewById(R.id.tvErrorMessage)).setText(errorText);
    }

    public final void setHintText(String hintText) {
        ((TextView) _$_findCachedViewById(R.id.tvHint)).setText(hintText);
    }

    public final void setOnForgetPasswordClickListener(final Function1<? super View, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((TextView) _$_findCachedViewById(R.id.tvForgetPassword)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                UnlockView.m362setOnForgetPasswordClickListener$lambda3(listener, view);
            }
        });
    }

    public final void setPasswordInputListener(OnInputListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    public final void showForgetPassword() {
        ((TextView) _$_findCachedViewById(R.id.tvForgetPassword)).setVisibility(0);
    }
}
