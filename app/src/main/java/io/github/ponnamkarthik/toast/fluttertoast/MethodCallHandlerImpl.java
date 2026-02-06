package io.github.ponnamkarthik.toast.fluttertoast;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0006\u0010\u0010\u001a\u00020\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lio/github/ponnamkarthik/toast/fluttertoast/MethodCallHandlerImpl;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "setContext", "mToast", "Landroid/widget/Toast;", "onMethodCall", "", "call", "Lio/flutter/plugin/common/MethodCall;", "result", "Lio/flutter/plugin/common/MethodChannel$Result;", "resetToast", "fluttertoast_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MethodCallHandlerImpl implements MethodChannel.MethodCallHandler {
    private Context context;
    private Toast mToast;

    public MethodCallHandlerImpl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    private static final void m1506onMethodCall$lambda0(MethodCallHandlerImpl methodCallHandlerImpl) {
        Intrinsics.checkNotNullParameter(methodCallHandlerImpl, "this$0");
        Toast toast = methodCallHandlerImpl.mToast;
        if (toast == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mToast");
            toast = null;
        }
        toast.show();
    }

    private static final void m1507resetToast$lambda1(MethodCallHandlerImpl methodCallHandlerImpl) {
        Intrinsics.checkNotNullParameter(methodCallHandlerImpl, "this$0");
        methodCallHandlerImpl.resetToast();
    }

    public final Context getContext() {
        return this.context;
    }

    @Override
    public void onMethodCall(MethodCall call, MethodChannel.Result result) throws Resources.NotFoundException {
        Toast toast;
        Toast toast2;
        Drawable drawable;
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        String str = call.method;
        if (!Intrinsics.areEqual(str, "showToast")) {
            if (!Intrinsics.areEqual(str, "cancel")) {
                result.notImplemented();
                return;
            }
            Toast toast3 = this.mToast;
            if (toast3 != null) {
                if (toast3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mToast");
                    toast = null;
                } else {
                    toast = toast3;
                }
                toast.cancel();
            }
            result.success(true);
            return;
        }
        String strValueOf = String.valueOf(call.argument("msg"));
        String strValueOf2 = String.valueOf(call.argument("length"));
        String strValueOf3 = String.valueOf(call.argument("gravity"));
        Number number = (Number) call.argument("bgcolor");
        Number number2 = (Number) call.argument("textcolor");
        Number number3 = (Number) call.argument("fontSize");
        int i = Intrinsics.areEqual(strValueOf3, "top") ? 48 : Intrinsics.areEqual(strValueOf3, "center") ? 17 : 80;
        boolean zAreEqual = Intrinsics.areEqual(strValueOf2, "long");
        if (number == null || Build.VERSION.SDK_INT > 31) {
            Toast toastMakeText = Toast.makeText(this.context, strValueOf, zAreEqual ? 1 : 0);
            Intrinsics.checkNotNullExpressionValue(toastMakeText, "makeText(context, mMessage, mDuration)");
            this.mToast = toastMakeText;
            if (Build.VERSION.SDK_INT <= 31) {
                try {
                    Toast toast4 = this.mToast;
                    if (toast4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mToast");
                        toast4 = null;
                    }
                    View view = toast4.getView();
                    Intrinsics.checkNotNull(view);
                    View viewFindViewById = view.findViewById(16908299);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "mToast.view!!.findViewById(android.R.id.message)");
                    TextView textView = (TextView) viewFindViewById;
                    if (number3 != null) {
                        textView.setTextSize(number3.floatValue());
                    }
                    if (number2 != null) {
                        textView.setTextColor(number2.intValue());
                    }
                } catch (Exception unused) {
                }
            }
        } else {
            Object systemService = this.context.getSystemService("layout_inflater");
            if (systemService == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.LayoutInflater");
            }
            View viewInflate = ((LayoutInflater) systemService).inflate(R.layout.toast_custom, (ViewGroup) null);
            TextView textView2 = (TextView) viewInflate.findViewById(R.id.text);
            textView2.setText(strValueOf);
            if (Build.VERSION.SDK_INT >= 21) {
                drawable = this.context.getDrawable(R.drawable.corner);
                Intrinsics.checkNotNull(drawable);
                Intrinsics.checkNotNullExpressionValue(drawable, "{\n                      …)!!\n                    }");
            } else {
                drawable = this.context.getResources().getDrawable(R.drawable.corner);
                Intrinsics.checkNotNullExpressionValue(drawable, "{\n                      …er)\n                    }");
            }
            drawable.setColorFilter(number.intValue(), PorterDuff.Mode.SRC_IN);
            textView2.setBackground(drawable);
            if (number3 != null) {
                textView2.setTextSize(number3.floatValue());
            }
            if (number2 != null) {
                textView2.setTextColor(number2.intValue());
            }
            Toast toast5 = new Toast(this.context);
            this.mToast = toast5;
            if (toast5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mToast");
                toast5 = null;
            }
            toast5.setDuration(zAreEqual ? 1 : 0);
            Toast toast6 = this.mToast;
            if (toast6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mToast");
                toast6 = null;
            }
            toast6.setView(viewInflate);
        }
        if (Build.VERSION.SDK_INT <= 31) {
            if (i == 17) {
                Toast toast7 = this.mToast;
                if (toast7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mToast");
                    toast7 = null;
                }
                toast7.setGravity(i, 0, 0);
            } else if (i != 48) {
                Toast toast8 = this.mToast;
                if (toast8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mToast");
                    toast8 = null;
                }
                toast8.setGravity(i, 0, 100);
            } else {
                Toast toast9 = this.mToast;
                if (toast9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mToast");
                    toast9 = null;
                }
                toast9.setGravity(i, 0, 100);
            }
        }
        Context context = this.context;
        if (context instanceof Activity) {
            ((Activity) context).runOnUiThread(new Runnable() {
                @Override
                public final void run() {
                    MethodCallHandlerImpl.m1506onMethodCall$lambda0(this.f$0);
                }
            });
        } else {
            Toast toast10 = this.mToast;
            if (toast10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mToast");
                toast2 = null;
            } else {
                toast2 = toast10;
            }
            toast2.show();
        }
        resetToast();
        result.success(true);
    }

    public final void resetToast() {
        Toast toast = this.mToast;
        if (toast != null) {
            if (toast == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mToast");
            }
            Toast toast2 = this.mToast;
            if (toast2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mToast");
                toast2 = null;
            }
            View view = toast2.getView();
            boolean z = false;
            if (view != null && view.getVisibility() == 0) {
                z = true;
            }
            if (z) {
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public final void run() {
                        MethodCallHandlerImpl.m1507resetToast$lambda1(this.f$0);
                    }
                }, 1000L);
            } else if (this.mToast == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mToast");
            }
        }
    }

    public final void setContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.context = context;
    }
}
