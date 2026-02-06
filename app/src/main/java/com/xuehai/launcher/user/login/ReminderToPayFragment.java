package com.xuehai.launcher.user.login;

import android.app.Dialog;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.UnderlineSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.drawable.GlideDrawable;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import com.xuehai.launcher.user.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J&\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u001a\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016¨\u0006\u0018"}, d2 = {"Lcom/xuehai/launcher/user/login/ReminderToPayFragment;", "Landroidx/fragment/app/DialogFragment;", "()V", "loadReminderQrcodeImage", "", "imagePath", "", "tvImageHint", "Landroid/widget/TextView;", "qrcode", "Landroid/widget/ImageView;", "onCreateDialog", "Landroid/app/Dialog;", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "Companion", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ReminderToPayFragment extends DialogFragment {

    public static final Companion INSTANCE = new Companion(null);
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¨\u0006\b"}, d2 = {"Lcom/xuehai/launcher/user/login/ReminderToPayFragment$Companion;", "", "()V", "getInstance", "Lcom/xuehai/launcher/user/login/ReminderToPayFragment;", "message", "", "imageUrl", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ReminderToPayFragment getInstance(String message, String imageUrl) {
            ReminderToPayFragment reminderToPayFragment = new ReminderToPayFragment();
            Bundle bundle = new Bundle();
            bundle.putString("message", message);
            bundle.putString("imageUrl", imageUrl);
            reminderToPayFragment.setArguments(bundle);
            return reminderToPayFragment;
        }
    }

    private final void loadReminderQrcodeImage(final String imagePath, final TextView tvImageHint, final ImageView qrcode) {
        tvImageHint.setText("加载中...");
        tvImageHint.setOnClickListener(null);
        Glide.with(getContext()).load(imagePath).placeholder(R.drawable.bg_square_loading).error(R.drawable.bg_square_loading).skipMemoryCache(true).diskCacheStrategy(DiskCacheStrategy.NONE).listener((RequestListener<? super String, GlideDrawable>) new RequestListener<String, GlideDrawable>() {
            @Override
            public boolean onException(Exception e, String model, Target<GlideDrawable> target, boolean isFirstResource) {
                TextView textView = tvImageHint;
                SpannableString spannableString = new SpannableString("二维码加载失败\n请点击文字刷新");
                ReminderToPayFragment reminderToPayFragment = this;
                spannableString.setSpan(new UnderlineSpan(), 13, 15, 33);
                spannableString.setSpan(new ForegroundColorSpan(reminderToPayFragment.getResources().getColor(R.color.subject_color)), 13, 15, 33);
                textView.setText(spannableString);
                final TextView textView2 = tvImageHint;
                final ReminderToPayFragment reminderToPayFragment2 = this;
                final String str = imagePath;
                final ImageView imageView = qrcode;
                ViewExtKt.onClick(textView2, new Function1<View, Unit>() {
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
                        reminderToPayFragment2.loadReminderQrcodeImage(str, textView2, imageView);
                    }
                });
                return false;
            }

            @Override
            public boolean onResourceReady(GlideDrawable resource, String model, Target<GlideDrawable> target, boolean isFromMemoryCache, boolean isFirstResource) {
                tvImageHint.setText("");
                tvImageHint.setOnClickListener(null);
                return false;
            }
        }).into(qrcode);
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public View _$_findCachedViewById(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        setStyle(0, R.style.TransparentDialog);
        setCancelable(false);
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "super.onCreateDialog(savedInstanceState)");
        return dialogOnCreateDialog;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return getLayoutInflater().inflate(R.layout.user_dialog_login_reminder, container, false);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        TextView textView = (TextView) view.findViewById(R.id.userLoginReminderMessage);
        ImageView imageView = (ImageView) view.findViewById(R.id.userLoginReminderQrcode);
        final TextView textView2 = (TextView) view.findViewById(R.id.userLoginReminderFinish);
        TextView textView3 = (TextView) view.findViewById(R.id.userLoginLoadingHint);
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("message", null) : null;
        Bundle arguments2 = getArguments();
        String string2 = arguments2 != null ? arguments2.getString("imageUrl", null) : null;
        textView.setText(string);
        String str = string2;
        if (str == null || str.length() == 0) {
            imageView.setVisibility(8);
        } else {
            Intrinsics.checkNotNullExpressionValue(textView3, "tvImageHint");
            Intrinsics.checkNotNullExpressionValue(imageView, "qrcode");
            loadReminderQrcodeImage(string2, textView3, imageView);
        }
        Intrinsics.checkNotNullExpressionValue(textView2, "tvFinish");
        ViewExtKt.onClick(textView2, new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view2) {
                invoke2(view2);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view2) {
                Intrinsics.checkNotNullParameter(view2, "it");
                FragmentActivity activity = ReminderToPayFragment.this.getActivity();
                if (activity != null) {
                    activity.setResult(-1);
                }
                FragmentActivity activity2 = ReminderToPayFragment.this.getActivity();
                if (activity2 != null) {
                    activity2.finish();
                }
                Dialog dialog = ReminderToPayFragment.this.getDialog();
                if (dialog != null) {
                    dialog.dismiss();
                }
            }
        });
        textView2.setClickable(false);
        textView2.setSelected(true);
        Observable.interval(1L, 1L, TimeUnit.SECONDS).take(10L).observeOn(AndroidSchedulers.mainThread()).subscribe(new MyObserver<Long>() {
            {
                super(null, 1, null);
            }

            @Override
            public void onComplete() {
                super.onComplete();
                textView2.setText("我知道了");
                textView2.setClickable(true);
                textView2.setSelected(false);
            }

            public void onNext(long result) {
                textView2.setText("我知道了(" + (9 - result) + ')');
            }

            @Override
            public void onNext(Object obj) {
                onNext(((Number) obj).longValue());
            }

            @Override
            public void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                super.onSubscribe(d);
                textView2.setText("我知道了(10)");
            }
        });
    }
}
