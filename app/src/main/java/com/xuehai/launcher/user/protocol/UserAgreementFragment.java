package com.xuehai.launcher.user.protocol;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xuehai.launcher.component.webview.WebViewStub;
import com.xuehai.launcher.component.webview.WebViewStubFragment;
import com.xuehai.launcher.user.databinding.UserAgreementFragBinding;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0005¢\u0006\u0002\u0010\u0002J$\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\u001a\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/xuehai/launcher/user/protocol/UserAgreementFragment;", "Lcom/xuehai/launcher/component/webview/WebViewStubFragment;", "()V", "binding", "Lcom/xuehai/launcher/user/databinding/UserAgreementFragBinding;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "Companion", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UserAgreementFragment extends WebViewStubFragment {

    public static final Companion INSTANCE = new Companion(null);
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private UserAgreementFragBinding binding;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006\b"}, d2 = {"Lcom/xuehai/launcher/user/protocol/UserAgreementFragment$Companion;", "", "()V", "newInstance", "Lcom/xuehai/launcher/user/protocol/UserAgreementFragment;", "key", "", "url", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UserAgreementFragment newInstance(String key, String url) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(url, "url");
            UserAgreementFragment userAgreementFragment = new UserAgreementFragment();
            Bundle bundle = new Bundle();
            bundle.putString("key", key);
            bundle.putString("url", url);
            userAgreementFragment.setArguments(bundle);
            return userAgreementFragment;
        }
    }

    @Override
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override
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
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        UserAgreementFragBinding userAgreementFragBindingInflate = UserAgreementFragBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(userAgreementFragBindingInflate, "inflate(inflater, container, false)");
        this.binding = userAgreementFragBindingInflate;
        UserAgreementFragBinding userAgreementFragBinding = null;
        if (userAgreementFragBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            userAgreementFragBindingInflate = null;
        }
        userAgreementFragBindingInflate.webViewStub.setNeedProgressBar(false);
        UserAgreementFragBinding userAgreementFragBinding2 = this.binding;
        if (userAgreementFragBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            userAgreementFragBinding2 = null;
        }
        WebViewStub webViewStub = userAgreementFragBinding2.webViewStub;
        Intrinsics.checkNotNullExpressionValue(webViewStub, "binding.webViewStub");
        setupWebViewStub(webViewStub);
        UserAgreementFragBinding userAgreementFragBinding3 = this.binding;
        if (userAgreementFragBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            userAgreementFragBinding = userAgreementFragBinding3;
        }
        View root = userAgreementFragBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "binding.root");
        return root;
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
        Bundle arguments = getArguments();
        if (arguments != null) {
            UserAgreementFragBinding userAgreementFragBinding = null;
            String string = arguments.getString("url", null);
            if (string != null) {
                UserAgreementFragBinding userAgreementFragBinding2 = this.binding;
                if (userAgreementFragBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    userAgreementFragBinding = userAgreementFragBinding2;
                }
                userAgreementFragBinding.webViewStub.loadUrl(string);
            }
        }
    }
}
