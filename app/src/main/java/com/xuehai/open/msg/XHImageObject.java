package com.xuehai.open.msg;

import android.os.Bundle;
import com.xuehai.open.msg.XHMediaMessage;

public class XHImageObject implements XHMediaMessage.IMediaObject {
    public String imagePath;

    @Override
    public boolean checkArgs() {
        return true;
    }

    @Override
    public void fromBundle(Bundle bundle) {
        this.imagePath = bundle.getString("_xh_image_object_imagePath");
    }

    @Override
    public String getType() {
        return "image";
    }

    @Override
    public void toBundle(Bundle bundle) {
        bundle.putString("_xh_image_object_imagePath", this.imagePath);
        bundle.putString("content", this.imagePath);
        bundle.putString("shareType", "IMAGE");
    }

    public String toString() {
        return "XHImageObject{imagePath='" + this.imagePath + "'}";
    }
}
