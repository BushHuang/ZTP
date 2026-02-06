package com.xuehai.launcher.component.webview;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.xh.lib.camera.GLSurfaceCameraActivity;
import com.xuehai.launcher.common.base.AbsFragment;
import com.xuehai.launcher.component.webview.js.JsCallback;
import com.xuehai.launcher.data.util.ActivityUtil;
import com.xuehai.launcher.data.util.RequestCode;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\"\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\f\u001a\u00020\u0006H\u0016J\u000e\u0010\r\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/xuehai/launcher/component/webview/WebViewStubFragment;", "Lcom/xuehai/launcher/common/base/AbsFragment;", "()V", "webViewStub", "Lcom/xuehai/launcher/component/webview/WebViewStub;", "onActivityResult", "", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "onDestroy", "setupWebViewStub", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class WebViewStubFragment extends AbsFragment {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private WebViewStub webViewStub;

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
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        WebViewStub webViewStub = this.webViewStub;
        if (webViewStub != null) {
            webViewStub.onActivityResult(requestCode, resultCode, data);
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        WebViewStub webViewStub = this.webViewStub;
        if (webViewStub != null) {
            webViewStub.destroy();
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final void setupWebViewStub(WebViewStub webViewStub) {
        Intrinsics.checkNotNullParameter(webViewStub, "webViewStub");
        this.webViewStub = webViewStub;
        webViewStub.initJs(new JsCallback() {
            @Override
            public void finish() {
                ActivityUtil.finish((Context) WebViewStubFragment.this.requireActivity());
            }

            @Override
            public void openCamera(int cameraFacing) {
                Intent intent = GLSurfaceCameraActivity.getIntent(cameraFacing);
                intent.setClass(WebViewStubFragment.this.requireContext(), GLSurfaceCameraActivity.class);
                ActivityUtil.startActivityForResult(WebViewStubFragment.this, intent, RequestCode.INSTANCE.getCAMERA());
            }

            @Override
            public void toLogin(String account, String password) {
            }
        });
    }
}
