package com.xuehai.launcher.user.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.Fragment;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.integration.android.IntentIntegrator;
import com.google.zxing.integration.android.IntentResult;
import com.journeyapps.barcodescanner.BarcodeEncoder;
import com.xuehai.launcher.common.qr.LoginQr;
import com.xuehai.launcher.user.login.ui.impl.QrScannerActivity;
import com.zaze.utils.JsonUtil;

public class QrUtil {
    public static Bitmap createBitmap(String str, int i, int i2) {
        try {
            return new BarcodeEncoder().createBitmap(deleteWhite(new MultiFormatWriter().encode(str, BarcodeFormat.QR_CODE, i, i2)));
        } catch (WriterException e) {
            e.printStackTrace();
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Intent createScanIntent(Context context) {
        Intent intent = new Intent(context, (Class<?>) QrScannerActivity.class);
        intent.setAction("com.google.zxing.client.android.SCAN");
        intent.addFlags(67108864);
        intent.addFlags(524288);
        intent.putExtra("SCAN_ORIENTATION_LOCKED", false);
        return intent;
    }

    public static BitMatrix deleteWhite(BitMatrix bitMatrix) {
        try {
            int[] enclosingRectangle = bitMatrix.getEnclosingRectangle();
            int i = enclosingRectangle[2] + 1;
            int i2 = enclosingRectangle[3] + 1;
            BitMatrix bitMatrix2 = new BitMatrix(i, i2);
            bitMatrix2.clear();
            for (int i3 = 0; i3 < i; i3++) {
                for (int i4 = 0; i4 < i2; i4++) {
                    if (bitMatrix.get(enclosingRectangle[0] + i3, enclosingRectangle[1] + i4)) {
                        bitMatrix2.set(i3, i4);
                    }
                }
            }
            return bitMatrix2;
        } catch (Throwable unused) {
            return bitMatrix;
        }
    }

    public static LoginQr onActivityResult(int i, int i2, Intent intent) {
        return (LoginQr) JsonUtil.parseJson(parseActivityResult(i, i2, intent), LoginQr.class);
    }

    public static LoginQr onActivityResult(ActivityResult activityResult) {
        return (LoginQr) JsonUtil.parseJson(parseActivityResult(activityResult), LoginQr.class);
    }

    public static String parseActivityResult(int i, int i2, Intent intent) {
        IntentResult activityResult = IntentIntegrator.parseActivityResult(i, i2, intent);
        if (activityResult == null || -1 != i2) {
            return null;
        }
        return activityResult.getContents();
    }

    public static String parseActivityResult(ActivityResult activityResult) {
        return parseActivityResult(49374, activityResult.getResultCode(), activityResult.getData());
    }

    public static void scanner(Activity activity) {
        activity.startActivityForResult(createScanIntent(activity), 49374);
    }

    @Deprecated
    public static void scanner(Fragment fragment) {
        fragment.startActivityForResult(createScanIntent(fragment.requireContext()), 49374);
    }
}
