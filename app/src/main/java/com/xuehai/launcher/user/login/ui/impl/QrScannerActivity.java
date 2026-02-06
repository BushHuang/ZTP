package com.xuehai.launcher.user.login.ui.impl;

import android.os.Bundle;
import android.os.PersistableBundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import com.journeyapps.barcodescanner.CaptureManager;
import com.journeyapps.barcodescanner.DecoratedBarcodeView;
import com.xuehai.launcher.common.base.AbsActivity;
import com.xuehai.launcher.component.R;
import com.zaze.utils.ZOnClickHelper;

public class QrScannerActivity extends AbsActivity {
    private CaptureManager captureManager;
    private DecoratedBarcodeView qrScannerView;

    @Override
    public void init(Bundle bundle) {
        setContentView(R.layout.activity_qrscanner);
        this.qrScannerView = (DecoratedBarcodeView) findViewById(R.id.qr_scanner_view);
        ZOnClickHelper.setOnClickListener((ImageView) findViewById(R.id.userIvQrBack), new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                QrScannerActivity.this.onBackPressed();
            }
        });
        CaptureManager captureManager = new CaptureManager(this, this.qrScannerView);
        this.captureManager = captureManager;
        captureManager.initializeFromIntent(getIntent(), bundle);
        this.captureManager.decode();
    }

    @Override
    protected boolean isLayoutFullScreen() {
        return true;
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        this.captureManager.onDestroy();
    }

    @Override
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return this.qrScannerView.onKeyDown(i, keyEvent) || super.onKeyDown(i, keyEvent);
    }

    @Override
    protected void onPause() {
        super.onPause();
        this.captureManager.onPause();
    }

    @Override
    protected void onResume() {
        super.onResume();
        this.captureManager.onResume();
    }

    @Override
    public void onSaveInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        super.onSaveInstanceState(bundle, persistableBundle);
        this.captureManager.onSaveInstanceState(bundle);
    }
}
