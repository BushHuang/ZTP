package com.xuehai.launcher.message;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.xuehai.launcher.common.data.entity.MessageEntity;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.component.webview.WebViewCallback;
import com.xuehai.launcher.component.webview.WebViewStub;
import com.xuehai.launcher.component.webview.WebViewStubFragment;
import com.xuehai.launcher.data.util.ext.FragmentExtKt;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.message.vm.MessageDetailViewModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u001a\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0014"}, d2 = {"Lcom/xuehai/launcher/message/MessageWebDetailFragment;", "Lcom/xuehai/launcher/component/webview/WebViewStubFragment;", "()V", "messageViewModel", "Lcom/xuehai/launcher/message/vm/MessageDetailViewModel;", "getMessageViewModel", "()Lcom/xuehai/launcher/message/vm/MessageDetailViewModel;", "messageViewModel$delegate", "Lkotlin/Lazy;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "module-message_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MessageWebDetailFragment extends WebViewStubFragment {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    private final Lazy messageViewModel;

    public MessageWebDetailFragment() {
        final MessageWebDetailFragment messageWebDetailFragment = this;
        Function0<ComponentActivity> function0 = new Function0<ComponentActivity>() {
            {
                super(0);
            }

            @Override
            public final ComponentActivity invoke() {
                return messageWebDetailFragment.getActivity();
            }
        };
        Function0<ViewModelProvider.Factory> function02 = new Function0<ViewModelProvider.Factory>() {
            @Override
            public final ViewModelProvider.Factory invoke() {
                return ViewModelFactoryKt.obtainViewModelFactory();
            }
        };
        this.messageViewModel = FragmentExtKt.createMyViewModelLazy(messageWebDetailFragment, function0, Reflection.getOrCreateKotlinClass(MessageDetailViewModel.class), new Function0<ViewModelStore>() {
            {
                super(0);
            }

            @Override
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = messageWebDetailFragment.requireActivity().getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, function02 == null ? new Function0<ViewModelProvider.Factory>() {
            {
                super(0);
            }

            @Override
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = messageWebDetailFragment.requireActivity().getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        } : function02);
    }

    private final MessageDetailViewModel getMessageViewModel() {
        return (MessageDetailViewModel) this.messageViewModel.getValue();
    }

    private static final void m1072onViewCreated$lambda0(MessageWebDetailFragment messageWebDetailFragment, String str, View view) {
        Intrinsics.checkNotNullParameter(messageWebDetailFragment, "this$0");
        FrameLayout frameLayout = (FrameLayout) messageWebDetailFragment._$_findCachedViewById(R.id.messageDetailWebErrorLayout);
        Intrinsics.checkNotNullExpressionValue(frameLayout, "messageDetailWebErrorLayout");
        ViewExtKt.gone(frameLayout);
        ((WebViewStub) messageWebDetailFragment._$_findCachedViewById(R.id.messageDetailWebViewStub)).loadUrl(str);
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
        return inflater.inflate(R.layout.message_detail_web_frag, container, false);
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
        WebViewStub webViewStub = (WebViewStub) _$_findCachedViewById(R.id.messageDetailWebViewStub);
        Intrinsics.checkNotNullExpressionValue(webViewStub, "messageDetailWebViewStub");
        ViewExtKt.gone(webViewStub);
        MessageEntity value = getMessageViewModel().getMessage().getValue();
        if (value == null) {
            showToast("无消息内容!");
            return;
        }
        final String loadUrl = value.getLoadUrl();
        String str = loadUrl;
        if (str == null || str.length() == 0) {
            showToast("没有可显示的消息内容!");
            return;
        }
        WebViewStub webViewStub2 = (WebViewStub) _$_findCachedViewById(R.id.messageDetailWebViewStub);
        Intrinsics.checkNotNullExpressionValue(webViewStub2, "messageDetailWebViewStub");
        setupWebViewStub(webViewStub2);
        WebViewStub webViewStub3 = (WebViewStub) _$_findCachedViewById(R.id.messageDetailWebViewStub);
        Intrinsics.checkNotNullExpressionValue(webViewStub3, "messageDetailWebViewStub");
        ViewExtKt.visible(webViewStub3);
        ((WebViewStub) _$_findCachedViewById(R.id.messageDetailWebViewStub)).setWebViewCallback(new WebViewCallback() {
            @Override
            public void onPageFinished(String str2) {
                WebViewCallback.DefaultImpls.onPageFinished(this, str2);
            }

            @Override
            public void onReceivedError() {
                FrameLayout frameLayout = (FrameLayout) MessageWebDetailFragment.this._$_findCachedViewById(R.id.messageDetailWebErrorLayout);
                Intrinsics.checkNotNullExpressionValue(frameLayout, "messageDetailWebErrorLayout");
                ViewExtKt.visible(frameLayout);
            }

            @Override
            public void onReceivedTitle(String str2) {
                WebViewCallback.DefaultImpls.onReceivedTitle(this, str2);
            }
        });
        WebViewStub webViewStub4 = (WebViewStub) _$_findCachedViewById(R.id.messageDetailWebViewStub);
        Intrinsics.checkNotNullExpressionValue(webViewStub4, "messageDetailWebViewStub");
        ViewExtKt.visible(webViewStub4);
        ((WebViewStub) _$_findCachedViewById(R.id.messageDetailWebViewStub)).loadUrl(loadUrl);
        ((TextView) _$_findCachedViewById(R.id.messageDetailWebRefreshTv)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                MessageWebDetailFragment.m1072onViewCreated$lambda0(this.f$0, loadUrl, view2);
            }
        });
    }
}
