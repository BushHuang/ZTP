package com.xuehai.launcher.config;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u0013\u0010\u0015\u001a\u00020\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u001a"}, d2 = {"Lcom/xuehai/launcher/config/NetworkLine;", "", "tag", "", "address", "(Ljava/lang/String;Ljava/lang/String;)V", "getAddress", "()Ljava/lang/String;", "setAddress", "(Ljava/lang/String;)V", "getTag", "setTag", "component1", "component2", "copy", "createNetworkLineView", "Landroid/view/View;", "context", "Landroid/content/Context;", "editable", "", "equals", "other", "hashCode", "", "toString", "app_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class NetworkLine {
    private String address;
    private String tag;

    public NetworkLine(String str, String str2) {
        this.tag = str;
        this.address = str2;
    }

    public static NetworkLine copy$default(NetworkLine networkLine, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = networkLine.tag;
        }
        if ((i & 2) != 0) {
            str2 = networkLine.address;
        }
        return networkLine.copy(str, str2);
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getAddress() {
        return this.address;
    }

    public final NetworkLine copy(String tag, String address) {
        return new NetworkLine(tag, address);
    }

    public final View createNetworkLineView(Context context, boolean editable) {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = View.inflate(context, 2131493158, null);
        View viewFindViewById = viewInflate.findViewById(2131297292);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "itemView.findViewById(R.id.networkLineTag)");
        View viewFindViewById2 = viewInflate.findViewById(2131297284);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "itemView.findViewById(R.id.networkLineAddress)");
        EditText editText = (EditText) viewFindViewById2;
        ((TextView) viewFindViewById).setText(this.tag);
        editText.setText(this.address);
        editText.setEnabled(editable);
        editText.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {
                NetworkLine.this.setAddress(s != null ? s.toString() : null);
            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }
        });
        Intrinsics.checkNotNullExpressionValue(viewInflate, "itemView");
        return viewInflate;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NetworkLine)) {
            return false;
        }
        NetworkLine networkLine = (NetworkLine) other;
        return Intrinsics.areEqual(this.tag, networkLine.tag) && Intrinsics.areEqual(this.address, networkLine.address);
    }

    public final String getAddress() {
        return this.address;
    }

    public final String getTag() {
        return this.tag;
    }

    public int hashCode() {
        String str = this.tag;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.address;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setAddress(String str) {
        this.address = str;
    }

    public final void setTag(String str) {
        this.tag = str;
    }

    public String toString() {
        return "NetworkLine(tag=" + this.tag + ", address=" + this.address + ')';
    }
}
