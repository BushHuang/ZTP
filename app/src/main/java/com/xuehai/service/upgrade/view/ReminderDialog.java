package com.xuehai.service.upgrade.view;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.os.Bundle;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.xh.xhcore.common.http.strategy.LogUtils;
import com.xh.xhcore.common.util.XHScreenUtil;
import com.xuehai.provider.core.db.CPVDUserData;
import com.xuehai.provider.core.dto.CPVDUser;
import com.xuehai.service.lib.R;
import com.xuehai.service.webview.WebViewUrlFilter;

public class ReminderDialog extends Dialog {
    private static final String TAG = "ReminderDialog";
    private ImageView backView;
    private CallBack callBack;
    private FrameLayout controlWindowBg;
    private boolean isBlur;
    private ProgressBar progressBar;
    private String url;
    private final WebViewUrlFilter urlFilter;
    private WebView webView;

    public interface CallBack {
        void onSure();
    }

    class WebJsInterface {
        WebJsInterface() {
        }

        @JavascriptInterface
        public String getToken() {
            CPVDUser user = CPVDUserData.getUser(ReminderDialog.this.getContext());
            if (user == null) {
                return "Bearer ";
            }
            return "Bearer " + user.getAccessToken();
        }
    }

    public ReminderDialog(Context context, CallBack callBack) {
        this(context, false, callBack);
    }

    public ReminderDialog(Context context, boolean z, CallBack callBack) {
        super(context, R.style.XmDialog);
        this.isBlur = false;
        this.urlFilter = new WebViewUrlFilter();
        this.isBlur = z;
        setControlCallBack(callBack);
        setCancelable(false);
    }

    private Bitmap blur(Context context, float f, Bitmap bitmap) throws Throwable {
        ScriptIntrinsicBlur scriptIntrinsicBlur;
        RenderScript renderScript;
        Allocation allocationCreateTyped;
        Bitmap bitmap2;
        Allocation allocation = null;
        scriptIntrinsicBlurCreate = null;
        ScriptIntrinsicBlur scriptIntrinsicBlurCreate = null;
        allocation = null;
        allocation = null;
        allocation = null;
        if (Build.VERSION.SDK_INT < 17) {
            return null;
        }
        try {
            RenderScript renderScriptCreate = RenderScript.create(context);
            try {
                try {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap);
                    try {
                        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateBitmap);
                        try {
                            allocationCreateTyped = Allocation.createTyped(renderScriptCreate, allocationCreateFromBitmap.getType());
                            try {
                                scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
                                scriptIntrinsicBlurCreate.setRadius(f);
                                scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
                                scriptIntrinsicBlurCreate.forEach(allocationCreateTyped);
                                allocationCreateTyped.copyTo(bitmapCreateBitmap);
                                if (allocationCreateFromBitmap != null) {
                                    allocationCreateFromBitmap.destroy();
                                }
                                if (allocationCreateTyped != null) {
                                    allocationCreateTyped.destroy();
                                }
                                if (scriptIntrinsicBlurCreate != null) {
                                    scriptIntrinsicBlurCreate.destroy();
                                }
                                if (renderScriptCreate == null) {
                                    return bitmapCreateBitmap;
                                }
                                renderScriptCreate.destroy();
                                return bitmapCreateBitmap;
                            } catch (Exception e) {
                                e = e;
                                renderScript = renderScriptCreate;
                                scriptIntrinsicBlur = scriptIntrinsicBlurCreate;
                                allocation = allocationCreateFromBitmap;
                                bitmap2 = bitmapCreateBitmap;
                                try {
                                    e.printStackTrace();
                                    if (allocation != null) {
                                    }
                                    if (allocationCreateTyped != null) {
                                    }
                                    if (scriptIntrinsicBlur != null) {
                                    }
                                    if (renderScript != null) {
                                    }
                                    return bitmap2;
                                } catch (Throwable th) {
                                    th = th;
                                    if (allocation != null) {
                                        allocation.destroy();
                                    }
                                    if (allocationCreateTyped != null) {
                                        allocationCreateTyped.destroy();
                                    }
                                    if (scriptIntrinsicBlur != null) {
                                        scriptIntrinsicBlur.destroy();
                                    }
                                    if (renderScript != null) {
                                        renderScript.destroy();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                renderScript = renderScriptCreate;
                                scriptIntrinsicBlur = scriptIntrinsicBlurCreate;
                                allocation = allocationCreateFromBitmap;
                                if (allocation != null) {
                                }
                                if (allocationCreateTyped != null) {
                                }
                                if (scriptIntrinsicBlur != null) {
                                }
                                if (renderScript != null) {
                                }
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            allocationCreateTyped = null;
                            allocation = allocationCreateFromBitmap;
                            bitmap2 = bitmapCreateBitmap;
                            renderScript = renderScriptCreate;
                            scriptIntrinsicBlur = allocationCreateTyped;
                            e.printStackTrace();
                            if (allocation != null) {
                            }
                            if (allocationCreateTyped != null) {
                            }
                            if (scriptIntrinsicBlur != null) {
                            }
                            if (renderScript != null) {
                            }
                            return bitmap2;
                        } catch (Throwable th3) {
                            th = th3;
                            renderScript = renderScriptCreate;
                            scriptIntrinsicBlur = null;
                            allocationCreateTyped = null;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        bitmap2 = bitmapCreateBitmap;
                        allocationCreateTyped = null;
                    }
                } catch (Exception e4) {
                    e = e4;
                    renderScript = renderScriptCreate;
                    scriptIntrinsicBlur = null;
                    bitmap2 = null;
                    allocationCreateTyped = bitmap2;
                    e.printStackTrace();
                    if (allocation != null) {
                        allocation.destroy();
                    }
                    if (allocationCreateTyped != null) {
                        allocationCreateTyped.destroy();
                    }
                    if (scriptIntrinsicBlur != null) {
                        scriptIntrinsicBlur.destroy();
                    }
                    if (renderScript != null) {
                        renderScript.destroy();
                    }
                    return bitmap2;
                }
            } catch (Throwable th4) {
                th = th4;
                renderScript = renderScriptCreate;
                scriptIntrinsicBlur = null;
                allocationCreateTyped = null;
            }
        } catch (Exception e5) {
            e = e5;
            scriptIntrinsicBlur = null;
            renderScript = null;
            bitmap2 = null;
        } catch (Throwable th5) {
            th = th5;
            scriptIntrinsicBlur = null;
            renderScript = null;
            allocationCreateTyped = null;
        }
    }

    private Activity getAssociatedActivity() {
        Context context = getContext();
        Activity activity = null;
        while (activity == null && context != null) {
            if (context instanceof Activity) {
                activity = (Activity) context;
            } else {
                context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
            }
        }
        return activity;
    }

    private Bitmap getBlurBitmap() {
        try {
            Activity associatedActivity = getAssociatedActivity();
            if (associatedActivity != null) {
                View decorView = associatedActivity.getWindow().getDecorView();
                decorView.setDrawingCacheEnabled(true);
                decorView.buildDrawingCache();
                Bitmap drawingCache = decorView.getDrawingCache();
                if (drawingCache == null) {
                    return null;
                }
                return blur(getContext(), 20.0f, Bitmap.createBitmap(drawingCache));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    private void goBackOrDismiss() {
        if (this.webView.canGoBack()) {
            this.webView.goBack();
            return;
        }
        dismiss();
        CallBack callBack = this.callBack;
        if (callBack != null) {
            callBack.onSure();
        }
    }

    private void handleProgress(WebView webView) {
        webView.setWebChromeClient(new WebChromeClient() {
            @Override
            public void onProgressChanged(WebView webView2, int i) {
                super.onProgressChanged(webView2, i);
                if (i == 100) {
                    AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                    alphaAnimation.setDuration(500L);
                    alphaAnimation.setAnimationListener(new Animation.AnimationListener() {
                        @Override
                        public void onAnimationEnd(Animation animation) {
                            ReminderDialog.this.progressBar.setVisibility(8);
                        }

                        @Override
                        public void onAnimationRepeat(Animation animation) {
                        }

                        @Override
                        public void onAnimationStart(Animation animation) {
                        }
                    });
                    ReminderDialog.this.progressBar.startAnimation(alphaAnimation);
                } else {
                    ReminderDialog.this.progressBar.setVisibility(0);
                }
                ReminderDialog.this.progressBar.setProgress(i);
            }
        });
    }

    private void handleSecure(WebView webView) {
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView webView2, WebResourceRequest webResourceRequest) {
                String string = (webResourceRequest == null || Build.VERSION.SDK_INT < 21) ? null : webResourceRequest.getUrl().toString();
                LogUtils.i("ReminderDialog", "shouldOverrideUrlLoading: " + string);
                if (ReminderDialog.this.urlFilter.isUrlSupportingDomain(string)) {
                    return false;
                }
                ReminderDialog.this.dismiss();
                return true;
            }

            @Override
            public boolean shouldOverrideUrlLoading(WebView webView2, String str) {
                LogUtils.i("ReminderDialog", "shouldOverrideUrlLoading: " + str);
                if (ReminderDialog.this.urlFilter.isUrlSupportingDomain(str)) {
                    return false;
                }
                ReminderDialog.this.dismiss();
                return true;
            }
        });
    }

    private void initSettings(WebView webView) {
        WebSettings settings = webView.getSettings();
        settings.setSavePassword(false);
        settings.setDomStorageEnabled(true);
        settings.setLoadsImagesAutomatically(true);
        settings.setCacheMode(2);
        settings.setJavaScriptEnabled(true);
        if (Build.VERSION.SDK_INT >= 17) {
            settings.setMediaPlaybackRequiresUserGesture(false);
        }
        if (Build.VERSION.SDK_INT >= 21) {
            settings.setMixedContentMode(0);
        }
        webView.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View view) {
                return true;
            }
        });
        settings.setTextZoom(100);
        webView.addJavascriptInterface(new WebJsInterface(), "js");
    }

    private void refreshBg() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Bitmap blurBitmap = getBlurBitmap();
            LogUtils.d("耗时：" + (System.currentTimeMillis() - jCurrentTimeMillis));
            Window window = getWindow();
            if (window != null) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                if (blurBitmap != null) {
                    window.setBackgroundDrawable(new BitmapDrawable(blurBitmap));
                    attributes.width = blurBitmap.getWidth();
                    attributes.height = blurBitmap.getHeight();
                    window.setAttributes(attributes);
                } else {
                    Activity associatedActivity = getAssociatedActivity();
                    if (associatedActivity != null) {
                        View decorView = associatedActivity.getWindow().getDecorView();
                        attributes.width = decorView.getWidth();
                        attributes.height = decorView.getHeight();
                        window.setAttributes(attributes);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        goBackOrDismiss();
    }

    @Override
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(View.inflate(getContext(), R.layout.reminder_dialog_view, null));
        this.webView = (WebView) findViewById(R.id.webview);
        this.backView = (ImageView) findViewById(R.id.back_btn);
        this.progressBar = (ProgressBar) findViewById(R.id.web_view_progress_bar);
        this.controlWindowBg = (FrameLayout) findViewById(R.id.control_window_bg);
        this.webView.setMinimumHeight((int) (XHScreenUtil.getScreenHeight() * 0.5f));
        initSettings(this.webView);
        handleSecure(this.webView);
        handleProgress(this.webView);
        this.backView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ReminderDialog.this.goBackOrDismiss();
            }
        });
        this.urlFilter.addSourceWhiteList(this.urlFilter.getDomainFromUrl(this.url));
        this.webView.loadUrl(this.url);
        if (this.isBlur) {
            refreshBg();
        }
    }

    @Override
    protected void onStop() {
        super.onStop();
        this.webView.stopLoading();
        this.webView.clearHistory();
    }

    public ReminderDialog setContent(String str) {
        this.url = str;
        return this;
    }

    public void setControlCallBack(CallBack callBack) {
        this.callBack = callBack;
    }

    public ReminderDialog setIsBlur(boolean z) {
        this.isBlur = z;
        return this;
    }

    @Override
    public void show() {
        if (!this.isBlur) {
            super.show();
            return;
        }
        Activity associatedActivity = getAssociatedActivity();
        if (associatedActivity == null) {
            super.show();
        } else {
            associatedActivity.getWindow().getDecorView().post(new Runnable() {
                @Override
                public void run() {
                    ReminderDialog.super.show();
                }
            });
        }
    }
}
