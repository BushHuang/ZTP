package com.xuehai.launcher.user.signature;

import android.os.Bundle;
import androidx.navigation.NavArgs;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\u0006\u0010\u000e\u001a\u00020\u000fJ\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0013"}, d2 = {"Lcom/xuehai/launcher/user/signature/SignatureDeviceInfoFragmentArgs;", "Landroidx/navigation/NavArgs;", "partsStatus", "", "(I)V", "getPartsStatus", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toBundle", "Landroid/os/Bundle;", "toString", "", "Companion", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SignatureDeviceInfoFragmentArgs implements NavArgs {

    public static final Companion INSTANCE = new Companion(null);
    private final int partsStatus;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/xuehai/launcher/user/signature/SignatureDeviceInfoFragmentArgs$Companion;", "", "()V", "fromBundle", "Lcom/xuehai/launcher/user/signature/SignatureDeviceInfoFragmentArgs;", "bundle", "Landroid/os/Bundle;", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final SignatureDeviceInfoFragmentArgs fromBundle(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            bundle.setClassLoader(SignatureDeviceInfoFragmentArgs.class.getClassLoader());
            return new SignatureDeviceInfoFragmentArgs(bundle.containsKey("partsStatus") ? bundle.getInt("partsStatus") : 0);
        }
    }

    public SignatureDeviceInfoFragmentArgs() {
        this(0, 1, null);
    }

    public SignatureDeviceInfoFragmentArgs(int i) {
        this.partsStatus = i;
    }

    public SignatureDeviceInfoFragmentArgs(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i);
    }

    public static SignatureDeviceInfoFragmentArgs copy$default(SignatureDeviceInfoFragmentArgs signatureDeviceInfoFragmentArgs, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = signatureDeviceInfoFragmentArgs.partsStatus;
        }
        return signatureDeviceInfoFragmentArgs.copy(i);
    }

    @JvmStatic
    public static final SignatureDeviceInfoFragmentArgs fromBundle(Bundle bundle) {
        return INSTANCE.fromBundle(bundle);
    }

    public final int getPartsStatus() {
        return this.partsStatus;
    }

    public final SignatureDeviceInfoFragmentArgs copy(int partsStatus) {
        return new SignatureDeviceInfoFragmentArgs(partsStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SignatureDeviceInfoFragmentArgs) && this.partsStatus == ((SignatureDeviceInfoFragmentArgs) other).partsStatus;
    }

    public final int getPartsStatus() {
        return this.partsStatus;
    }

    public int hashCode() {
        return this.partsStatus;
    }

    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt("partsStatus", this.partsStatus);
        return bundle;
    }

    public String toString() {
        return "SignatureDeviceInfoFragmentArgs(partsStatus=" + this.partsStatus + ')';
    }
}
