package com.xuehai.launcher.user.utils;

import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.user.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"setupPasswordTransformation", "", "Landroid/widget/EditText;", "operator", "Landroid/widget/ImageView;", "module-user_studentToBRelease"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class UserCenterExtKt {
    public static final void setupPasswordTransformation(final EditText editText, final ImageView imageView) {
        Intrinsics.checkNotNullParameter(editText, "<this>");
        Intrinsics.checkNotNullParameter(imageView, "operator");
        ViewExtKt.onClick(imageView, new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                Intrinsics.checkNotNullParameter(view, "it");
                if (editText.getTransformationMethod() instanceof HideReturnsTransformationMethod) {
                    imageView.setImageResource(R.mipmap.login_eyeclose_btn);
                    editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    imageView.setImageResource(R.mipmap.login_eye_btn);
                    editText.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                }
                EditText editText2 = editText;
                editText2.setSelection(editText2.getText().length());
            }
        });
    }
}
