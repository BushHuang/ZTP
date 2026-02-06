package com.xuehai.launcher.common.util;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.text.TextUtils;
import com.xh.xhcore.common.http.archi.MD5Util;
import com.xuehai.launcher.common.base.BaseApplication;
import java.io.ByteArrayInputStream;
import java.security.MessageDigest;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0003J\u001c\u0010\b\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0007J$\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u00042\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r0\u000fH\u0007J\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012H\u0007J\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0003J\u0012\u0010\u0015\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0004H\u0003J&\u0010\u0017\u001a\u00020\u00182\b\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0004H\u0007J\u0012\u0010\u001a\u001a\u00020\r2\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0007J\u001c\u0010\u001b\u001a\u00020\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/xuehai/launcher/common/util/SignatureValidator;", "", "()V", "TAG", "", "byte2HexFormatted", "arr", "", "getApkSHA1ToMd5Signature", "packageName", "context", "Landroid/content/Context;", "getAppSHA1Signature", "", "block", "Lkotlin/Function1;", "Lcom/xuehai/launcher/common/util/AppSignatureInfo;", "getAppSHA1Signatures", "", "packageNames", "getCertificateSHA1Fingerprint", "getSHA1ToMd5", "hexString", "onCheckApkSignature", "", "sourceSHA1Md5", "onCheckApkSignatureTest", "onValidatorMd5SHA1Value", "apkMd5SHA1", "sourceMd5SHA1", "common_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SignatureValidator {
    public static final SignatureValidator INSTANCE = new SignatureValidator();
    private static final String TAG = "SignatureValidator";

    private SignatureValidator() {
    }

    @JvmStatic
    private static final String byte2HexFormatted(byte[] arr) {
        if (arr == null) {
            return null;
        }
        int length = arr.length;
        StringBuilder sb = new StringBuilder(length * 2);
        int length2 = arr.length;
        int i = 0;
        int i2 = 0;
        while (i < length2) {
            int i3 = i2 + 1;
            String hexString = Integer.toHexString(arr[i]);
            Intrinsics.checkNotNullExpressionValue(hexString, "toHexString(it.toInt())");
            int length3 = hexString.length();
            if (length3 == 1) {
                hexString = '0' + hexString;
            }
            if (length3 > 2) {
                hexString = hexString.substring(length3 - 2, length3);
                Intrinsics.checkNotNullExpressionValue(hexString, "this as java.lang.String…ing(startIndex, endIndex)");
            }
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
            String upperCase = hexString.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(locale)");
            sb.append(upperCase);
            if (i2 < length - 1) {
                sb.append(':');
            }
            i++;
            i2 = i3;
        }
        return sb.toString();
    }

    @JvmStatic
    public static final String getApkSHA1ToMd5Signature(String packageName, Context context) {
        return getSHA1ToMd5(getCertificateSHA1Fingerprint(packageName, context));
    }

    @JvmStatic
    public static final void getAppSHA1Signature(String packageName, Function1<? super AppSignatureInfo, Unit> block) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(block, "block");
        String certificateSHA1Fingerprint = getCertificateSHA1Fingerprint(packageName, BaseApplication.INSTANCE.getInstance().getApplicationContext());
        String str = certificateSHA1Fingerprint;
        if (str == null || str.length() == 0) {
            return;
        }
        block.invoke(new AppSignatureInfo(packageName, getSHA1ToMd5(certificateSHA1Fingerprint)));
    }

    @JvmStatic
    public static final List<AppSignatureInfo> getAppSHA1Signatures(List<String> packageNames) {
        Intrinsics.checkNotNullParameter(packageNames, "packageNames");
        Context applicationContext = BaseApplication.INSTANCE.getInstance().getApplicationContext();
        ArrayList arrayList = new ArrayList();
        for (String str : packageNames) {
            String certificateSHA1Fingerprint = getCertificateSHA1Fingerprint(str, applicationContext);
            String str2 = certificateSHA1Fingerprint;
            if (!(str2 == null || str2.length() == 0)) {
                arrayList.add(new AppSignatureInfo(str, getSHA1ToMd5(certificateSHA1Fingerprint)));
            }
        }
        return arrayList;
    }

    @JvmStatic
    private static final String getCertificateSHA1Fingerprint(String packageName, Context context) {
        Object objM1512constructorimpl;
        Object objM1512constructorimpl2;
        Signature[] signingCertificateHistory;
        byte[] byteArray;
        ByteArrayInputStream byteArrayInputStream;
        Object objM1512constructorimpl3;
        CertificateFactory certificateFactory;
        Object objM1512constructorimpl4;
        X509Certificate x509Certificate;
        byte[] bArrDigest;
        byte[] encoded;
        Signature signature;
        String str = packageName;
        if ((str == null || str.length() == 0) || context == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            PackageManager packageManager = context.getPackageManager();
            int i = Build.VERSION.SDK_INT >= 28 ? 134217728 : 64;
            try {
                Result.Companion companion2 = Result.INSTANCE;
                objM1512constructorimpl2 = Result.m1512constructorimpl(packageManager.getPackageInfo(packageName, i));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM1512constructorimpl2 = Result.m1512constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m1515exceptionOrNullimpl(objM1512constructorimpl2) != null) {
                objM1512constructorimpl2 = null;
            }
            PackageInfo packageInfo = (PackageInfo) objM1512constructorimpl2;
            if (Build.VERSION.SDK_INT >= 28) {
                SigningInfo signingInfo = packageInfo != null ? packageInfo.signingInfo : null;
                signingCertificateHistory = signingInfo != null ? signingInfo.getSigningCertificateHistory() : null;
                byteArray = (signingCertificateHistory != null || (signature = signingCertificateHistory[0]) == null) ? null : signature.toByteArray();
                if (byteArray != null) {
                    byteArray = new byte[0];
                } else {
                    Intrinsics.checkNotNullExpressionValue(byteArray, "signatures?.get(0)?.toByteArray() ?: byteArrayOf()");
                }
                byteArrayInputStream = new ByteArrayInputStream(byteArray);
                try {
                    Result.Companion companion4 = Result.INSTANCE;
                    objM1512constructorimpl3 = Result.m1512constructorimpl(CertificateFactory.getInstance("X509"));
                } catch (Throwable th2) {
                    Result.Companion companion5 = Result.INSTANCE;
                    objM1512constructorimpl3 = Result.m1512constructorimpl(ResultKt.createFailure(th2));
                }
                if (Result.m1515exceptionOrNullimpl(objM1512constructorimpl3) == null) {
                    objM1512constructorimpl3 = null;
                }
                certificateFactory = (CertificateFactory) objM1512constructorimpl3;
                try {
                    Result.Companion companion6 = Result.INSTANCE;
                    Certificate certificateGenerateCertificate = certificateFactory == null ? certificateFactory.generateCertificate(byteArrayInputStream) : null;
                    objM1512constructorimpl4 = Result.m1512constructorimpl(!(certificateGenerateCertificate instanceof X509Certificate) ? (X509Certificate) certificateGenerateCertificate : null);
                } catch (Throwable th3) {
                    Result.Companion companion7 = Result.INSTANCE;
                    objM1512constructorimpl4 = Result.m1512constructorimpl(ResultKt.createFailure(th3));
                }
                if (Result.m1515exceptionOrNullimpl(objM1512constructorimpl4) == null) {
                    objM1512constructorimpl4 = null;
                }
                x509Certificate = (X509Certificate) objM1512constructorimpl4;
                MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
                Intrinsics.checkNotNullExpressionValue(messageDigest, "getInstance(\"SHA1\")");
                if (x509Certificate != null || (encoded = x509Certificate.getEncoded()) == null) {
                    bArrDigest = null;
                } else {
                    Intrinsics.checkNotNullExpressionValue(encoded, "encoded");
                    bArrDigest = messageDigest.digest(encoded);
                }
                objM1512constructorimpl = Result.m1512constructorimpl(byte2HexFormatted(bArrDigest));
            } else {
                if (packageInfo != null) {
                    signingCertificateHistory = packageInfo.signatures;
                }
                if (signingCertificateHistory != null) {
                    if (byteArray != null) {
                    }
                    byteArrayInputStream = new ByteArrayInputStream(byteArray);
                    Result.Companion companion42 = Result.INSTANCE;
                    objM1512constructorimpl3 = Result.m1512constructorimpl(CertificateFactory.getInstance("X509"));
                    if (Result.m1515exceptionOrNullimpl(objM1512constructorimpl3) == null) {
                    }
                    certificateFactory = (CertificateFactory) objM1512constructorimpl3;
                    Result.Companion companion62 = Result.INSTANCE;
                    if (certificateFactory == null) {
                    }
                    objM1512constructorimpl4 = Result.m1512constructorimpl(!(certificateGenerateCertificate instanceof X509Certificate) ? (X509Certificate) certificateGenerateCertificate : null);
                    if (Result.m1515exceptionOrNullimpl(objM1512constructorimpl4) == null) {
                    }
                    x509Certificate = (X509Certificate) objM1512constructorimpl4;
                    MessageDigest messageDigest2 = MessageDigest.getInstance("SHA1");
                    Intrinsics.checkNotNullExpressionValue(messageDigest2, "getInstance(\"SHA1\")");
                    if (x509Certificate != null) {
                        bArrDigest = null;
                        objM1512constructorimpl = Result.m1512constructorimpl(byte2HexFormatted(bArrDigest));
                    }
                }
            }
        } catch (Throwable th4) {
            Result.Companion companion8 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th4));
        }
        return (String) (Result.m1515exceptionOrNullimpl(objM1512constructorimpl) == null ? objM1512constructorimpl : null);
    }

    @JvmStatic
    private static final String getSHA1ToMd5(String hexString) {
        String str = hexString;
        if (str == null || str.length() == 0) {
            return "";
        }
        String strEncode = MD5Util.encode(hexString);
        Intrinsics.checkNotNullExpressionValue(strEncode, "md5Hex");
        return strEncode;
    }

    @JvmStatic
    public static final boolean onCheckApkSignature(String packageName, Context context, String sourceSHA1Md5) {
        return onValidatorMd5SHA1Value(getApkSHA1ToMd5Signature(packageName, context), sourceSHA1Md5);
    }

    @JvmStatic
    public static final void onCheckApkSignatureTest(String packageName) {
        onCheckApkSignature(packageName, BaseApplication.INSTANCE.getInstance().getApplicationContext(), "740fbfa5c13f1c08458131509462c73c");
    }

    @JvmStatic
    public static final boolean onValidatorMd5SHA1Value(String apkMd5SHA1, String sourceMd5SHA1) {
        String str = apkMd5SHA1;
        boolean z = true;
        if (!(str == null || str.length() == 0)) {
            String str2 = sourceMd5SHA1;
            if (str2 != null && str2.length() != 0) {
                z = false;
            }
            if (!z) {
                return TextUtils.equals(str, str2);
            }
        }
        return false;
    }
}
