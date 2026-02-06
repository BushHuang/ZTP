package com.xuehai.launcher.user.signature;

import android.os.Bundle;
import androidx.navigation.NavArgs;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\u0006\u0010\u0012\u001a\u00020\u0013J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/xuehai/launcher/user/signature/SignatureSignFragmentArgs;", "Landroidx/navigation/NavArgs;", "contact", "", "phone", "(Ljava/lang/String;Ljava/lang/String;)V", "getContact", "()Ljava/lang/String;", "getPhone", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toBundle", "Landroid/os/Bundle;", "toString", "Companion", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SignatureSignFragmentArgs implements NavArgs {

    public static final Companion INSTANCE = new Companion(null);
    private final String contact;
    private final String phone;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/xuehai/launcher/user/signature/SignatureSignFragmentArgs$Companion;", "", "()V", "fromBundle", "Lcom/xuehai/launcher/user/signature/SignatureSignFragmentArgs;", "bundle", "Landroid/os/Bundle;", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final SignatureSignFragmentArgs fromBundle(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            bundle.setClassLoader(SignatureSignFragmentArgs.class.getClassLoader());
            if (!bundle.containsKey("contact")) {
                throw new IllegalArgumentException("Required argument \"contact\" is missing and does not have an android:defaultValue");
            }
            String string = bundle.getString("contact");
            if (string == null) {
                throw new IllegalArgumentException("Argument \"contact\" is marked as non-null but was passed a null value.");
            }
            if (!bundle.containsKey("phone")) {
                throw new IllegalArgumentException("Required argument \"phone\" is missing and does not have an android:defaultValue");
            }
            String string2 = bundle.getString("phone");
            if (string2 != null) {
                return new SignatureSignFragmentArgs(string, string2);
            }
            throw new IllegalArgumentException("Argument \"phone\" is marked as non-null but was passed a null value.");
        }
    }

    public SignatureSignFragmentArgs(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "contact");
        Intrinsics.checkNotNullParameter(str2, "phone");
        this.contact = str;
        this.phone = str2;
    }

    public static SignatureSignFragmentArgs copy$default(SignatureSignFragmentArgs signatureSignFragmentArgs, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = signatureSignFragmentArgs.contact;
        }
        if ((i & 2) != 0) {
            str2 = signatureSignFragmentArgs.phone;
        }
        return signatureSignFragmentArgs.copy(str, str2);
    }

    @JvmStatic
    public static final SignatureSignFragmentArgs fromBundle(Bundle bundle) {
        return INSTANCE.fromBundle(bundle);
    }

    public final String getContact() {
        return this.contact;
    }

    public final String getPhone() {
        return this.phone;
    }

    public final SignatureSignFragmentArgs copy(String contact, String phone) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        Intrinsics.checkNotNullParameter(phone, "phone");
        return new SignatureSignFragmentArgs(contact, phone);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SignatureSignFragmentArgs)) {
            return false;
        }
        SignatureSignFragmentArgs signatureSignFragmentArgs = (SignatureSignFragmentArgs) other;
        return Intrinsics.areEqual(this.contact, signatureSignFragmentArgs.contact) && Intrinsics.areEqual(this.phone, signatureSignFragmentArgs.phone);
    }

    public final String getContact() {
        return this.contact;
    }

    public final String getPhone() {
        return this.phone;
    }

    public int hashCode() {
        return (this.contact.hashCode() * 31) + this.phone.hashCode();
    }

    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putString("contact", this.contact);
        bundle.putString("phone", this.phone);
        return bundle;
    }

    public String toString() {
        return "SignatureSignFragmentArgs(contact=" + this.contact + ", phone=" + this.phone + ')';
    }
}
