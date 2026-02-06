package com.xuehai.launcher.application.applock.verifyuser;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.xuehai.launcher.application.R;
import com.xuehai.launcher.application.applock.unlock.AppLockPasswordActivity;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.TextWatchAdapter;
import com.xuehai.launcher.data.util.bury.BuryDetail;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\t\u001a\u00020\u0006H\u0016J\b\u0010\n\u001a\u00020\u0004H\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/xuehai/launcher/application/applock/verifyuser/VerifyUserActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "()V", "verifyType", "", "init", "", "savedInstanceState", "Landroid/os/Bundle;", "onBackPressed", "statusBarColor", "module-application_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class VerifyUserActivity extends AbsActivity {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private int verifyType;

    private static final void m363init$lambda1(VerifyUserActivity verifyUserActivity, View view) {
        Intrinsics.checkNotNullParameter(verifyUserActivity, "this$0");
        verifyUserActivity.onBackPressed();
    }

    private static final void m364init$lambda3(VerifyUserActivity verifyUserActivity, View view) {
        Intrinsics.checkNotNullParameter(verifyUserActivity, "this$0");
        if (!Intrinsics.areEqual(StringsKt.trim((CharSequence) ((EditText) verifyUserActivity._$_findCachedViewById(R.id.appEtPassword)).getText().toString()).toString(), SessionData.getPassword())) {
            BuryDetail.userVerify(0);
            verifyUserActivity.showToast(R.string.app_username_or_password_error);
            return;
        }
        int i = verifyUserActivity.verifyType == 1 ? 2 : 1;
        BuryDetail.userVerify(1);
        Intent intent = new Intent(verifyUserActivity, (Class<?>) AppLockPasswordActivity.class);
        intent.putExtra("type", i);
        verifyUserActivity.startActivity(intent);
        verifyUserActivity.finish();
    }

    @Override
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override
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
    public void init(Bundle savedInstanceState) {
        setContentView(R.layout.activity_verify_user);
        ((EditText) _$_findCachedViewById(R.id.appEtAccount)).setText(SessionData.getAccountName());
        int intExtra = getIntent().getIntExtra("verify_type", 0);
        this.verifyType = intExtra;
        if (intExtra == 1) {
            TextView textView = (TextView) _$_findCachedViewById(R.id.view_hint);
            if (textView != null) {
                textView.setText("多次输入密码错误，请进行身份验证");
            }
            TextView textView2 = (TextView) _$_findCachedViewById(R.id.tvCancel);
            if (textView2 != null) {
                TextView textView3 = textView2;
                ViewExtKt.visible(textView3);
                ViewExtKt.onClick(textView3, new Function1<View, Unit>() {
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
                        this.this$0.finish();
                    }
                });
            }
        } else {
            ((Toolbar) _$_findCachedViewById(R.id.verifyUserToolbar)).setNavigationIcon(R.drawable.nav_back_grey_selector);
            ((Toolbar) _$_findCachedViewById(R.id.verifyUserToolbar)).setNavigationOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    VerifyUserActivity.m363init$lambda1(this.f$0, view);
                }
            });
        }
        ((EditText) _$_findCachedViewById(R.id.appEtPassword)).addTextChangedListener(new TextWatchAdapter(new Function1<Editable, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(Editable editable) {
                invoke2(editable);
                return Unit.INSTANCE;
            }

            public final void invoke2(Editable editable) {
                ((TextView) VerifyUserActivity.this._$_findCachedViewById(R.id.appTvVerify)).setEnabled(!TextUtils.isEmpty(editable != null ? editable.toString() : null));
            }
        }));
        ((TextView) _$_findCachedViewById(R.id.appTvVerify)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                VerifyUserActivity.m364init$lambda3(this.f$0, view);
            }
        });
        ((TextView) _$_findCachedViewById(R.id.appTvVerify)).setEnabled(false);
    }

    @Override
    public void onBackPressed() {
        BuryDetail.onClick("10057");
        super.onBackPressed();
    }

    @Override
    protected int statusBarColor() {
        return R.color.color_white;
    }
}
