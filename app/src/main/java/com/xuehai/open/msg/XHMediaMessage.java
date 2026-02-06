package com.xuehai.open.msg;

import android.os.Bundle;
import android.util.Log;

public final class XHMediaMessage {
    private static final String TAG = "XHAPI.XHMediaMessage";
    public String description;
    public IMediaObject mediaObject;
    public byte[] thumbData;
    public String title;

    public static class Builder {
        public static XHMediaMessage fromBundle(Bundle bundle) {
            XHMediaMessage xHMediaMessage = new XHMediaMessage();
            xHMediaMessage.title = bundle.getString("_xh_object_title");
            xHMediaMessage.description = bundle.getString("_xh_object_description");
            xHMediaMessage.thumbData = bundle.getByteArray("_xh_object_thumbData");
            String string = bundle.getString("_xh_object_identifier");
            if (string != null && string.length() > 0) {
                try {
                    xHMediaMessage.mediaObject = (IMediaObject) Class.forName(string).newInstance();
                    xHMediaMessage.mediaObject.fromBundle(bundle);
                } catch (Exception e) {
                    Log.e("XHAPI.XHMediaMessage", "read media object from bundle failed", e);
                }
            }
            return xHMediaMessage;
        }

        public static Bundle toBundle(XHMediaMessage xHMediaMessage) {
            Bundle bundle = new Bundle();
            bundle.putString("_xh_object_title", xHMediaMessage.title);
            bundle.putString("_xh_object_description", xHMediaMessage.description);
            bundle.putByteArray("_xh_object_thumbData", xHMediaMessage.thumbData);
            if (xHMediaMessage.mediaObject != null) {
                bundle.putString("_xh_object_identifier", xHMediaMessage.mediaObject.getClass().getName());
                xHMediaMessage.mediaObject.toBundle(bundle);
            }
            return bundle;
        }
    }

    public interface IActionObject extends IMediaObject {
    }

    public interface IMediaObject {
        public static final String TYPE_ANSWER_CARD = "answer_card";
        public static final String TYPE_APP_PAGE = "app_page";
        public static final String TYPE_COURSE = "course";
        public static final String TYPE_EXAM = "exam";
        public static final String TYPE_HOMEWORK = "homework";
        public static final String TYPE_IMAGE = "image";
        public static final String TYPE_RESOURCE = "resource";
        public static final String TYPE_TEXT = "text";
        public static final String TYPE_UNKNOWN = "";
        public static final String TYPE_URL = "url";

        boolean checkArgs();

        void fromBundle(Bundle bundle);

        String getType();

        void toBundle(Bundle bundle);
    }

    public final String getType() {
        IMediaObject iMediaObject = this.mediaObject;
        return iMediaObject == null ? "" : iMediaObject.getType();
    }
}
