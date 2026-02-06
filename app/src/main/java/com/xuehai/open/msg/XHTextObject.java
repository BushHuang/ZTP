package com.xuehai.open.msg;

import android.os.Bundle;
import com.xuehai.open.msg.XHMediaMessage;

public class XHTextObject implements XHMediaMessage.IMediaObject {
    public String content;

    @Override
    public boolean checkArgs() {
        return true;
    }

    @Override
    public void fromBundle(Bundle bundle) {
        this.content = bundle.getString("_xh_text_object_content");
    }

    @Override
    public String getType() {
        return "text";
    }

    @Override
    public void toBundle(Bundle bundle) {
        bundle.putString("_xh_text_object_content", this.content);
    }

    public String toString() {
        return "XHTextObject{content='" + this.content + "'}";
    }
}
