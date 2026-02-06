package com.xuehai.open.msg;

import android.os.Bundle;
import com.xuehai.open.base.BaseRequest;
import com.xuehai.open.base.BaseResponse;
import com.xuehai.open.msg.XHMediaMessage;

public class SendMessageToXH {

    public static class Req extends BaseRequest {
        public static final String XHSceneAll = "all";
        public XHMediaMessage message;
        public String scene = "all";
        public String targetApp = null;
        public long userId;

        public static String getMediaType(Bundle bundle) {
            if (bundle == null) {
                return null;
            }
            return bundle.getString("_xh_send_message_req_media_type");
        }

        @Override
        public void fromBundle(Bundle bundle) {
            super.fromBundle(bundle);
            this.message = XHMediaMessage.Builder.fromBundle(bundle);
            this.scene = bundle.getString("_xh_send_message_req_scene");
            this.userId = bundle.getLong("_xh_send_message_req_userId");
        }

        @Override
        public int getType() {
            return 1;
        }

        @Override
        public void toBundle(Bundle bundle) {
            super.toBundle(bundle);
            bundle.putString("_xh_send_message_req_media_type", this.message.getType());
            bundle.putAll(XHMediaMessage.Builder.toBundle(this.message));
            bundle.putString("_xh_send_message_req_scene", this.scene);
            bundle.putLong("_xh_send_message_req_userId", this.userId);
        }
    }

    public static class Resp extends BaseResponse {
        public String targetApp;

        @Override
        public void fromBundle(Bundle bundle) {
            super.fromBundle(bundle);
            this.targetApp = bundle.getString("_xh_send_message_resp_targetApp");
        }

        @Override
        public int getType() {
            return 2;
        }

        @Override
        public void toBundle(Bundle bundle) {
            super.toBundle(bundle);
            bundle.putString("_xh_send_message_resp_targetApp", this.targetApp);
        }
    }
}
