package com.xuehai.open.msg;

import android.os.Bundle;
import com.xuehai.open.msg.XHMediaMessage;

public class XHAnswerCardObject implements XHMediaMessage.IMediaObject {
    public String answerCardCreator;
    public String answerCardCreatorId;
    public String answerCardDate;
    public String answerCardId;
    public String answerCardTitle;
    public XHAppPageObject answerCardUri;

    @Override
    public boolean checkArgs() {
        return true;
    }

    @Override
    public void fromBundle(Bundle bundle) {
        this.answerCardId = bundle.getString("_xh_answerCard_object_answerCardId");
        this.answerCardTitle = bundle.getString("_xh_answerCard_object_answerCardTitle");
        this.answerCardCreator = bundle.getString("_xh_answerCard_object_answerCardCreator");
        this.answerCardCreatorId = bundle.getString("_xh_answerCard_object_answerCardCreatorId");
        this.answerCardDate = bundle.getString("_xh_answerCard_object_answerCardDate");
        XHAppPageObject xHAppPageObject = new XHAppPageObject();
        this.answerCardUri = xHAppPageObject;
        xHAppPageObject.fromBundle(bundle);
    }

    @Override
    public String getType() {
        return "answer_card";
    }

    @Override
    public void toBundle(Bundle bundle) {
        bundle.putString("_xh_answerCard_object_answerCardId", this.answerCardId);
        bundle.putString("_xh_answerCard_object_answerCardTitle", this.answerCardTitle);
        bundle.putString("_xh_answerCard_object_answerCardCreator", this.answerCardCreator);
        bundle.putString("_xh_answerCard_object_answerCardCreatorId", this.answerCardCreatorId);
        bundle.putString("_xh_answerCard_object_answerCardDate", this.answerCardDate);
        XHAppPageObject xHAppPageObject = this.answerCardUri;
        if (xHAppPageObject != null) {
            xHAppPageObject.toBundle(bundle);
        }
        bundle.putString("homeWorkId", this.answerCardId);
        XHAppPageObject xHAppPageObject2 = this.answerCardUri;
        if (xHAppPageObject2 != null) {
            bundle.putString("dataUri", xHAppPageObject2.appPageDataUri);
        }
        bundle.putString("shareType", "HOME_ANSWER_SHEET");
        bundle.putString("homeWorkTitle", this.answerCardTitle);
        bundle.putString("homeWorkCreator", this.answerCardCreator);
        bundle.putString("userId", this.answerCardCreatorId);
        bundle.putString("homeWorkDate", this.answerCardDate);
    }

    public String toString() {
        return "XHAnswerCardObject{answerCardId='" + this.answerCardId + "', answerCardTitle='" + this.answerCardTitle + "', answerCardCreator='" + this.answerCardCreator + "', answerCardDate=" + this.answerCardDate + ", appPageObject=" + this.answerCardUri + '}';
    }
}
