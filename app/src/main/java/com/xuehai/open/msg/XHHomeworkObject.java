package com.xuehai.open.msg;

import android.os.Bundle;
import com.xuehai.open.msg.XHMediaMessage;

public class XHHomeworkObject implements XHMediaMessage.IMediaObject {
    public String homeworkCreator;
    public String homeworkCreatorId;
    public String homeworkDataUri;
    public String homeworkDate;
    public String homeworkId;
    public String homeworkTitle;
    public String homeworkType;

    @Override
    public boolean checkArgs() {
        return true;
    }

    @Override
    public void fromBundle(Bundle bundle) {
        this.homeworkId = bundle.getString("_xh_homework_object_homeworkId");
        this.homeworkType = bundle.getString("_xh_homework_object_homeworkType");
        this.homeworkTitle = bundle.getString("_xh_homework_object_homeworkTitle");
        this.homeworkCreator = bundle.getString("_xh_homework_object_homeworkCreator");
        this.homeworkDate = bundle.getString("_xh_homework_object_homeworkDate");
        this.homeworkDataUri = bundle.getString("_xh_homework_object_homeworkDataUri");
    }

    @Override
    public String getType() {
        return "homework";
    }

    @Override
    public void toBundle(Bundle bundle) {
        bundle.putString("_xh_homework_object_homeworkId", this.homeworkId);
        bundle.putString("_xh_homework_object_homeworkType", this.homeworkType);
        bundle.putString("_xh_homework_object_homeworkTitle", this.homeworkTitle);
        bundle.putString("_xh_homework_object_homeworkCreator", this.homeworkCreator);
        bundle.putString("_xh_homework_object_homeworkCreatorId", this.homeworkCreatorId);
        bundle.putString("_xh_homework_object_homeworkDataUri", this.homeworkDataUri);
        bundle.putString("_xh_homework_object_homeworkDate", this.homeworkDate);
        bundle.putString("homeWorkId", this.homeworkId);
        bundle.putString("dataUri", this.homeworkDataUri);
        bundle.putString("shareType", this.homeworkType);
        bundle.putString("homeWorkTitle", this.homeworkTitle);
        bundle.putString("homeWorkCreator", this.homeworkCreator);
        bundle.putString("userId", this.homeworkCreatorId);
        bundle.putString("homeWorkDate", this.homeworkDate);
    }

    public String toString() {
        return "XHHomeworkObject{homeworkId='" + this.homeworkId + "', homeworkType='" + this.homeworkType + "', homeworkTitle='" + this.homeworkTitle + "', homeworkCreator='" + this.homeworkCreator + "', homeworkDate=" + this.homeworkDate + ", homeworkDataUri='" + this.homeworkDataUri + "'}";
    }
}
