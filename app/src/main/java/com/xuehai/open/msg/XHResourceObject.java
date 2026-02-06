package com.xuehai.open.msg;

import android.os.Bundle;
import android.util.Log;
import com.xuehai.open.msg.XHMediaMessage;

public class XHResourceObject implements XHMediaMessage.IMediaObject {
    public XHMediaMessage.IActionObject resourceAction;
    public String resourceFrom;
    public String resourceId;
    public XHMediaMessage.IMediaObject resourceObject;
    public String resourceSubject;

    @Override
    public boolean checkArgs() {
        return true;
    }

    @Override
    public void fromBundle(Bundle bundle) {
        this.resourceId = bundle.getString("_xh_resource_object_resourceId");
        this.resourceFrom = bundle.getString("_xh_resource_object_resourceFrom");
        this.resourceSubject = bundle.getString("_xh_resource_object_resourceSubject");
        String string = bundle.getString("_xh_resource_object_actionObject_identifier");
        if (string != null && string.length() > 0) {
            try {
                XHMediaMessage.IActionObject iActionObject = (XHMediaMessage.IActionObject) Class.forName(string).newInstance();
                this.resourceAction = iActionObject;
                iActionObject.fromBundle(bundle);
            } catch (Exception e) {
                Log.e("", "read action object from bundle failed", e);
            }
        }
        String string2 = bundle.getString("_xh_resource_object_resourceObject_identifier");
        if (string2 == null || string2.length() <= 0) {
            return;
        }
        try {
            XHMediaMessage.IMediaObject iMediaObject = (XHMediaMessage.IMediaObject) Class.forName(string2).newInstance();
            this.resourceObject = iMediaObject;
            iMediaObject.fromBundle(bundle);
        } catch (Exception e2) {
            Log.e("", "read resource object from bundle failed", e2);
        }
    }

    @Override
    public String getType() {
        return "resource";
    }

    @Override
    public void toBundle(Bundle bundle) {
        bundle.putString("_xh_resource_object_resourceId", this.resourceId);
        bundle.putString("_xh_resource_object_resourceFrom", this.resourceFrom);
        bundle.putString("_xh_resource_object_resourceSubject", this.resourceSubject);
        XHMediaMessage.IMediaObject iMediaObject = this.resourceObject;
        if (iMediaObject != null) {
            bundle.putString("_xh_resource_object_resourceObject_identifier", iMediaObject.getClass().getName());
            this.resourceObject.toBundle(bundle);
        }
        XHMediaMessage.IActionObject iActionObject = this.resourceAction;
        if (iActionObject != null) {
            bundle.putString("_xh_resource_object_actionObject_identifier", iActionObject.getClass().getName());
            this.resourceAction.toBundle(bundle);
        }
    }
}
