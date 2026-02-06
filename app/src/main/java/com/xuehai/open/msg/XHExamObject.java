package com.xuehai.open.msg;

import android.os.Bundle;
import com.xuehai.open.msg.XHMediaMessage;

public class XHExamObject implements XHMediaMessage.IMediaObject {
    public String examCreator;
    public String examCreatorId;
    public String examDate;
    public String examId;
    public String examTitle;
    public XHAppPageObject examUri;

    @Override
    public boolean checkArgs() {
        return true;
    }

    @Override
    public void fromBundle(Bundle bundle) {
        this.examId = bundle.getString("_xh_exam_object_examId");
        this.examTitle = bundle.getString("_xh_exam_object_examTitle");
        this.examCreator = bundle.getString("_xh_exam_object_examCreatorName");
        this.examCreatorId = bundle.getString("_xh_exam_object_examCreatorId");
        this.examDate = bundle.getString("_xh_exam_object_examDate");
        XHAppPageObject xHAppPageObject = new XHAppPageObject();
        this.examUri = xHAppPageObject;
        xHAppPageObject.fromBundle(bundle);
    }

    @Override
    public String getType() {
        return "exam";
    }

    @Override
    public void toBundle(Bundle bundle) {
        bundle.putString("_xh_exam_object_examId", this.examId);
        bundle.putString("_xh_exam_object_examTitle", this.examTitle);
        bundle.putString("_xh_exam_object_examCreatorName", this.examCreator);
        bundle.putString("_xh_exam_object_examCreatorId", this.examCreatorId);
        bundle.putString("_xh_exam_object_examDate", this.examDate);
        XHAppPageObject xHAppPageObject = this.examUri;
        if (xHAppPageObject != null) {
            xHAppPageObject.toBundle(bundle);
        }
        bundle.putString("examId", this.examId);
        bundle.putString("examTitle", this.examTitle);
        bundle.putString("examCreatorName", this.examCreator);
        bundle.putString("examCreatorId", this.examCreatorId);
        bundle.putString("examDate", this.examDate);
        XHAppPageObject xHAppPageObject2 = this.examUri;
        if (xHAppPageObject2 != null) {
            bundle.putString("dataUri", xHAppPageObject2.appPageDataUri);
        }
        bundle.putString("shareType", "EXAM_LINK");
    }

    public String toString() {
        return "XHExamObject{examId='" + this.examId + "', examTitle='" + this.examTitle + "', examCreatorId='" + this.examCreatorId + "', examCreatorName='" + this.examCreator + "', appPageObject=" + this.examUri + ", examDate=" + this.examDate + '}';
    }
}
