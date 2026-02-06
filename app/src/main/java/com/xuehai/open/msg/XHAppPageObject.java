package com.xuehai.open.msg;

import android.os.Bundle;
import com.xuehai.open.msg.XHMediaMessage;

public class XHAppPageObject implements XHMediaMessage.IActionObject {
    public String appPageDataUri;

    @Override
    public boolean checkArgs() {
        return true;
    }

    @Override
    public void fromBundle(Bundle bundle) {
        this.appPageDataUri = bundle.getString("_xh_app_page_object_appPageDataUri");
    }

    @Override
    public String getType() {
        return "app_page";
    }

    @Override
    public void toBundle(Bundle bundle) {
        bundle.putString("_xh_app_page_object_appPageDataUri", this.appPageDataUri);
    }

    public String toString() {
        return "XHAppPageObject{, appPageDataUri='" + this.appPageDataUri + "'}";
    }
}
