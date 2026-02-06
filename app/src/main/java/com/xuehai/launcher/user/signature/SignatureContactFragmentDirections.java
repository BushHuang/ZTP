package com.xuehai.launcher.user.signature;

import android.os.Bundle;
import androidx.navigation.NavDirections;
import com.xuehai.launcher.user.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00032\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lcom/xuehai/launcher/user/signature/SignatureContactFragmentDirections;", "", "()V", "Companion", "SignatureSignAction", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SignatureContactFragmentDirections {

    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006\b"}, d2 = {"Lcom/xuehai/launcher/user/signature/SignatureContactFragmentDirections$Companion;", "", "()V", "signatureSignAction", "Landroidx/navigation/NavDirections;", "contact", "", "phone", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final NavDirections signatureSignAction(String contact, String phone) {
            Intrinsics.checkNotNullParameter(contact, "contact");
            Intrinsics.checkNotNullParameter(phone, "phone");
            return new SignatureSignAction(contact, phone);
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\t\u0010\u0014\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/xuehai/launcher/user/signature/SignatureContactFragmentDirections$SignatureSignAction;", "Landroidx/navigation/NavDirections;", "contact", "", "phone", "(Ljava/lang/String;Ljava/lang/String;)V", "getContact", "()Ljava/lang/String;", "getPhone", "component1", "component2", "copy", "equals", "", "other", "", "getActionId", "", "getArguments", "Landroid/os/Bundle;", "hashCode", "toString", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    private static final class SignatureSignAction implements NavDirections {
        private final String contact;
        private final String phone;

        public SignatureSignAction(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "contact");
            Intrinsics.checkNotNullParameter(str2, "phone");
            this.contact = str;
            this.phone = str2;
        }

        public static SignatureSignAction copy$default(SignatureSignAction signatureSignAction, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = signatureSignAction.contact;
            }
            if ((i & 2) != 0) {
                str2 = signatureSignAction.phone;
            }
            return signatureSignAction.copy(str, str2);
        }

        public final String getContact() {
            return this.contact;
        }

        public final String getPhone() {
            return this.phone;
        }

        public final SignatureSignAction copy(String contact, String phone) {
            Intrinsics.checkNotNullParameter(contact, "contact");
            Intrinsics.checkNotNullParameter(phone, "phone");
            return new SignatureSignAction(contact, phone);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SignatureSignAction)) {
                return false;
            }
            SignatureSignAction signatureSignAction = (SignatureSignAction) other;
            return Intrinsics.areEqual(this.contact, signatureSignAction.contact) && Intrinsics.areEqual(this.phone, signatureSignAction.phone);
        }

        @Override
        public int getActionId() {
            return R.id.signature_sign_action;
        }

        @Override
        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            bundle.putString("contact", this.contact);
            bundle.putString("phone", this.phone);
            return bundle;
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

        public String toString() {
            return "SignatureSignAction(contact=" + this.contact + ", phone=" + this.phone + ')';
        }
    }

    private SignatureContactFragmentDirections() {
    }
}
