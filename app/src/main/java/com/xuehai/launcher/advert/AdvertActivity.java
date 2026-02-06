package com.xuehai.launcher.advert;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.xuehai.launcher.component.webview.WebViewStub;
import com.xuehai.launcher.component.webview.WebViewStubActivity;
import com.xuehai.launcher.library.advert.AdvertEntity;
import com.xuehai.launcher.platform.R;
import com.zaze.utils.ZOnClickHelper;

public class AdvertActivity extends WebViewStubActivity {
    private static final String URL = "url";
    private TextView advertExitTv;
    private WebViewStub advertWebView;

    public static Intent buildIntent(Context context, AdvertEntity advertEntity) {
        Intent intent = new Intent(context, (Class<?>) AdvertActivity.class);
        if (advertEntity != null) {
            intent.putExtra("url", advertEntity.getUrl());
        }
        return intent;
    }

    public static void start(Activity activity, AdvertEntity advertEntity) {
        activity.startActivity(buildIntent(activity, advertEntity));
    }

    @Override
    public void init(Bundle bundle) {
        setContentView(R.layout.activity_advert);
        this.advertWebView = (WebViewStub) findViewById(R.id.advert_web_view);
        TextView textView = (TextView) findViewById(R.id.advert_exit_tv);
        this.advertExitTv = textView;
        ZOnClickHelper.setOnClickListener(textView, new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AdvertActivity.this.finish();
            }
        });
        String stringExtra = getIntent().getStringExtra("url");
        setupWebViewStub(this.advertWebView);
        if (TextUtils.isEmpty(stringExtra)) {
            finish();
        } else {
            this.advertWebView.loadUrl(stringExtra);
        }
    }
}
