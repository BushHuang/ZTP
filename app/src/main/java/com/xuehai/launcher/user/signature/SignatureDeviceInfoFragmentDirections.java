package com.xuehai.launcher.user.signature;

import androidx.navigation.ActionOnlyNavDirections;
import androidx.navigation.NavDirections;
import com.xuehai.launcher.user.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/xuehai/launcher/user/signature/SignatureDeviceInfoFragmentDirections;", "", "()V", "Companion", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SignatureDeviceInfoFragmentDirections {

    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\u0006"}, d2 = {"Lcom/xuehai/launcher/user/signature/SignatureDeviceInfoFragmentDirections$Companion;", "", "()V", "signatureContactAction", "Landroidx/navigation/NavDirections;", "signaturePartsAction", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final NavDirections signatureContactAction() {
            return new ActionOnlyNavDirections(R.id.signature_contact_action);
        }

        public final NavDirections signaturePartsAction() {
            return new ActionOnlyNavDirections(R.id.signature_parts_action);
        }
    }

    private SignatureDeviceInfoFragmentDirections() {
    }
}
