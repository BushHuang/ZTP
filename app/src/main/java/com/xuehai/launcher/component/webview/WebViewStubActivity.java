package com.xuehai.launcher.component.webview;

import android.content.Intent;
import android.view.View;
import com.xh.lib.camera.GLSurfaceCameraActivity;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.webview.js.JsCallback;
import com.xuehai.launcher.data.util.ActivityUtil;
import com.xuehai.launcher.data.util.RequestCode;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0014J\b\u0010\r\u001a\u00020\u0007H\u0014J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\tH\u0016J\u000e\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005J\u001c\u0010\u0011\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/xuehai/launcher/component/webview/WebViewStubActivity;", "Lcom/xuehai/launcher/common/base/AbsActivity;", "Lcom/xuehai/launcher/component/webview/js/JsCallback;", "()V", "webViewStub", "Lcom/xuehai/launcher/component/webview/WebViewStub;", "onActivityResult", "", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "onDestroy", "openCamera", "cameraFacing", "setupWebViewStub", "toLogin", "account", "", "password", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class WebViewStubActivity extends AbsActivity implements JsCallback {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private WebViewStub webViewStub;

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
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        WebViewStub webViewStub = this.webViewStub;
        if (webViewStub != null) {
            webViewStub.onActivityResult(requestCode, resultCode, data);
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        WebViewStub webViewStub = this.webViewStub;
        if (webViewStub != null) {
            webViewStub.destroy();
        }
    }

    @Override
    public void openCamera(int cameraFacing) {
        Intent intent = GLSurfaceCameraActivity.getIntent(cameraFacing);
        WebViewStubActivity webViewStubActivity = this;
        intent.setClass(webViewStubActivity, GLSurfaceCameraActivity.class);
        ActivityUtil.startActivityForResult(webViewStubActivity, intent, RequestCode.INSTANCE.getCAMERA());
    }

    public final void setupWebViewStub(WebViewStub webViewStub) {
        Intrinsics.checkNotNullParameter(webViewStub, "webViewStub");
        this.webViewStub = webViewStub;
        webViewStub.initJs(this);
    }

    @Override
    public void toLogin(String account, String password) {
        MyLog.i("[Lc]::", "account: " + account + "; password: " + password);
    }
}
