package com.xuehai.open.msg;

import android.os.Bundle;
import com.xuehai.open.msg.XHMediaMessage;

public class XHCourseObject implements XHMediaMessage.IMediaObject {
    public String courseDate;
    public String courseDuration;
    public String courseId;
    public String courseSubTitle;
    public String courseTitle;
    public String courseUrl;
    public String lectureId;
    public String microTitle;
    public String topicId;
    public String username;
    public String workId;

    @Override
    public boolean checkArgs() {
        return true;
    }

    @Override
    public void fromBundle(Bundle bundle) {
        this.courseId = bundle.getString("_xh_course_object_courseId");
        this.courseTitle = bundle.getString("_xh_course_object_courseTitle");
        this.courseSubTitle = bundle.getString("_xh_course_object_courseSubTitle");
        this.courseUrl = bundle.getString("_xh_course_object_courseUrl");
        this.courseDuration = bundle.getString("_xh_course_object_courseDuration");
        this.courseDate = bundle.getString("_xh_course_object_courseDate");
        this.microTitle = bundle.getString("_xh_course_object_microTitle");
        this.username = bundle.getString("_xh_course_object_username");
        this.lectureId = bundle.getString("_xh_course_object_lectureId");
        this.topicId = bundle.getString("_xh_course_object_topicId");
        this.workId = bundle.getString("_xh_course_object_workId");
    }

    @Override
    public String getType() {
        return "course";
    }

    @Override
    public void toBundle(Bundle bundle) {
        bundle.putString("_xh_course_object_courseId", this.courseId);
        bundle.putString("_xh_course_object_courseUrl", this.courseUrl);
        bundle.putString("_xh_course_object_courseTitle", this.courseTitle);
        bundle.putString("_xh_course_object_courseSubTitle", this.courseSubTitle);
        bundle.putString("_xh_course_object_courseDuration", this.courseDuration);
        bundle.putString("_xh_course_object_courseDate", this.courseDate);
        bundle.putString("_xh_course_object_microTitle", this.microTitle);
        bundle.putString("_xh_course_object_username", this.username);
        bundle.putString("_xh_course_object_lectureId", this.lectureId);
        bundle.putString("_xh_course_object_topicId", this.topicId);
        bundle.putString("_xh_course_object_workId", this.workId);
        bundle.putString("courseId", this.courseId);
        bundle.putString("url", this.courseUrl);
        bundle.putString("shareType", "MCRO_COURSE");
        bundle.putString("courseTitle", this.courseTitle);
        bundle.putString("courseSubTitle", this.courseSubTitle);
        bundle.putString("courseDuration", this.courseDuration);
        bundle.putString("courseDate", this.courseDate);
        bundle.putString("microTitle", this.microTitle);
        bundle.putString("userName", this.username);
        bundle.putString("lectureId", this.lectureId);
        bundle.putString("topicId", this.topicId);
        bundle.putString("workId", this.workId);
    }
}
