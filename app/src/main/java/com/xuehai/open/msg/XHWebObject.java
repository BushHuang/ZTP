package com.xuehai.open.msg;

import android.os.Bundle;
import com.xuehai.open.msg.XHMediaMessage;

public class XHWebObject implements XHMediaMessage.IActionObject {
    public String webUrl;

    @Override
    public boolean checkArgs() {
        return true;
    }

    @Override
    public void fromBundle(Bundle bundle) {
        this.webUrl = bundle.getString("_xh_web_object_webUrl");
    }

    @Override
    public String getType() {
        return "url";
    }

    @Override
    public void toBundle(Bundle bundle) {
        bundle.putString("_xh_web_object_webUrl", this.webUrl);
    }

    public String toString() {
        return "XHWebObject{webUrl='" + this.webUrl + "'}";
    }
}
