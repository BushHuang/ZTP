package com.xh.module.taskrewardstu.widget.webview;

import android.view.View;
import android.webkit.WebChromeClient;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0006H&J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&¨\u0006\f"}, d2 = {"Lcom/xh/module/taskrewardstu/widget/webview/IVideo;", "", "isVideoState", "", "onBack", "onHideCustomView", "", "onShowCustomView", "view", "Landroid/view/View;", "callback", "Landroid/webkit/WebChromeClient$CustomViewCallback;", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface IVideo {
    boolean isVideoState();

    boolean onBack();

    void onHideCustomView();

    void onShowCustomView(View view, WebChromeClient.CustomViewCallback callback);
}
