package com.xuehai.launcher.common.data.entity;

import android.net.wifi.WifiInfo;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.google.gson.annotations.SerializedName;
import com.xh.xhcore.common.base.XhBaseApplication;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.ext.UtilExtKt;
import com.zaze.utils.HttpUtil;
import com.zaze.utils.NetUtil;
import java.io.Serializable;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

public class MessageEntity implements Serializable, BaseMessage {
    public static final long serialVersionUID = 1;
    private long createTime;
    private String document;
    private String id;

    @SerializedName("imageUrl")
    private String image;
    private long noticeStartTime;
    private long noticeStopTime;
    private int readStatus;

    @SerializedName("messageId")
    private String realId;
    private long receiveTime;
    private int status;
    private String title;
    private String transmitFieldNames;
    private int type;
    private long updateTime;
    private String url;

    public static abstract class Constant {
        public static final int READ_STATUS_READ = 1;
        public static final int READ_STATUS_UNREAD = 0;
        public static final int STATUS_FORBIDDEN = 1;
        public static final int STATUS_USABLE = 0;
        public static final int TYPE_DETAIL = 2;
        public static final int TYPE_DIALOG = 0;
        public static final int TYPE_IMAGE = 1;
        public static final int TYPE_QUESTION = 3;
        public static final int TYPE_TEXT = 4;
    }

    static class TransmitFieldName {
        JSONObject transmitJson = new JSONObject();

        TransmitFieldName() throws JSONException {
            try {
                WifiInfo connectionInfo = NetUtil.getConnectionInfo(BaseApplication.INSTANCE.getInstance());
                this.transmitJson.put("userId", SessionData.getUserId());
                this.transmitJson.put("userName", SessionData.getUsername());
                this.transmitJson.put("userType", SessionData.getUserType());
                this.transmitJson.put("schoolId", SessionData.getSchoolId());
                this.transmitJson.put("classIds", UtilExtKt.toJsonArray(SessionData.getLongClassIds()));
                this.transmitJson.put("token", SessionData.getAccessToken());
                this.transmitJson.put("deviceId", BaseApplication.INSTANCE.getInstance().getDeviceId());
                this.transmitJson.put("deviceOs", Build.DISPLAY);
                this.transmitJson.put("deviceModel", Build.MODEL);
                this.transmitJson.put("mac", BaseApplication.INSTANCE.getInstance().getMacAddress());
                this.transmitJson.put("ssid", connectionInfo.getSSID());
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }

        JSONObject getNeedFiledNames(String str) throws JSONException {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            String[] strArrSplit = str.split(",");
            JSONObject jSONObject = new JSONObject();
            for (String str2 : strArrSplit) {
                try {
                    jSONObject.putOpt(str2, this.transmitJson.get(str2));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
            return jSONObject;
        }
    }

    public MessageEntity() {
    }

    public MessageEntity(String str, String str2, String str3, String str4, String str5, String str6, long j, long j2, long j3, long j4, int i, int i2, String str7, int i3, long j5) {
        this.id = str;
        this.realId = str2;
        this.title = str3;
        this.document = str4;
        this.url = str5;
        this.image = str6;
        this.updateTime = j;
        this.noticeStartTime = j2;
        this.noticeStopTime = j3;
        this.createTime = j4;
        this.type = i;
        this.status = i2;
        this.transmitFieldNames = str7;
        this.readStatus = i3;
        this.receiveTime = j5;
    }

    private String appendInfo(String str) throws JSONException {
        JSONObject needFiledNames = new TransmitFieldName().getNeedFiledNames(this.transmitFieldNames);
        if (needFiledNames == null) {
            return str;
        }
        HashMap map = new HashMap();
        map.put("platform", new String(Base64.encode(needFiledNames.toString().getBytes(), 0)));
        return HttpUtil.buildGetRequest(str, map);
    }

    public static long getSerialVersionUID() {
        return 1L;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MessageEntity messageEntity = (MessageEntity) obj;
        if (this.updateTime != messageEntity.updateTime || this.noticeStartTime != messageEntity.noticeStartTime || this.noticeStopTime != messageEntity.noticeStopTime || this.createTime != messageEntity.createTime || this.type != messageEntity.type || this.status != messageEntity.status || this.readStatus != messageEntity.readStatus || this.receiveTime != messageEntity.receiveTime) {
            return false;
        }
        String str = this.id;
        if (str == null ? messageEntity.id != null : !str.equals(messageEntity.id)) {
            return false;
        }
        String str2 = this.realId;
        if (str2 == null ? messageEntity.realId != null : !str2.equals(messageEntity.realId)) {
            return false;
        }
        String str3 = this.title;
        if (str3 == null ? messageEntity.title != null : !str3.equals(messageEntity.title)) {
            return false;
        }
        String str4 = this.document;
        if (str4 == null ? messageEntity.document != null : !str4.equals(messageEntity.document)) {
            return false;
        }
        String str5 = this.url;
        if (str5 == null ? messageEntity.url != null : !str5.equals(messageEntity.url)) {
            return false;
        }
        String str6 = this.image;
        if (str6 == null ? messageEntity.image != null : !str6.equals(messageEntity.image)) {
            return false;
        }
        String str7 = this.transmitFieldNames;
        String str8 = messageEntity.transmitFieldNames;
        return str7 != null ? str7.equals(str8) : str8 == null;
    }

    public boolean equalsLoseReadStatus(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MessageEntity messageEntity = (MessageEntity) obj;
        if (this.updateTime != messageEntity.updateTime || this.noticeStartTime != messageEntity.noticeStartTime || this.noticeStopTime != messageEntity.noticeStopTime || this.createTime != messageEntity.createTime || this.type != messageEntity.type || this.status != messageEntity.status || this.receiveTime != messageEntity.receiveTime) {
            return false;
        }
        String str = this.id;
        if (str == null ? messageEntity.id != null : !str.equals(messageEntity.id)) {
            return false;
        }
        String str2 = this.realId;
        if (str2 == null ? messageEntity.realId != null : !str2.equals(messageEntity.realId)) {
            return false;
        }
        String str3 = this.title;
        if (str3 == null ? messageEntity.title != null : !str3.equals(messageEntity.title)) {
            return false;
        }
        String str4 = this.document;
        if (str4 == null ? messageEntity.document != null : !str4.equals(messageEntity.document)) {
            return false;
        }
        String str5 = this.url;
        if (str5 == null ? messageEntity.url != null : !str5.equals(messageEntity.url)) {
            return false;
        }
        String str6 = this.image;
        if (str6 == null ? messageEntity.image != null : !str6.equals(messageEntity.image)) {
            return false;
        }
        String str7 = this.transmitFieldNames;
        String str8 = messageEntity.transmitFieldNames;
        return str7 != null ? str7.equals(str8) : str8 == null;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public String getDocument() {
        return this.document;
    }

    public String getId() {
        return this.id;
    }

    public String getImage() {
        return this.image;
    }

    public String getLoadUrl() {
        return appendInfo(this.url);
    }

    @Override
    public String getMessageContent() {
        return this.document;
    }

    @Override
    public String getMessageId() {
        return this.id;
    }

    @Override
    public String getMessagePackageName() {
        return XhBaseApplication.mContext.getPackageName();
    }

    @Override
    public long getMessageReceiveTime() {
        return this.receiveTime;
    }

    @Override
    public String getMessageTitle() {
        return this.title;
    }

    public long getNoticeStartTime() {
        return this.noticeStartTime;
    }

    public long getNoticeStopTime() {
        return this.noticeStopTime;
    }

    public int getReadStatus() {
        return this.readStatus;
    }

    public String getRealId() {
        String str = this.realId;
        return str == null ? this.id : str;
    }

    public long getReceiveTime() {
        return this.receiveTime;
    }

    public int getStatus() {
        return this.status;
    }

    public String getTitle() {
        return this.title;
    }

    public String getTransmitFieldNames() {
        return this.transmitFieldNames;
    }

    public int getType() {
        return this.type;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.realId;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.title;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.document;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.url;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.image;
        int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        long j = this.updateTime;
        int i = (iHashCode6 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.noticeStartTime;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.noticeStopTime;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.createTime;
        int i4 = (((((((i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31) + this.type) * 31) + this.status) * 31) + this.readStatus) * 31;
        long j5 = this.receiveTime;
        int i5 = (i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        String str7 = this.transmitFieldNames;
        return i5 + (str7 != null ? str7.hashCode() : 0);
    }

    public boolean isDialog() {
        return this.type == 0;
    }

    public boolean isEffective() {
        return getNoticeStopTime() > System.currentTimeMillis();
    }

    public boolean isHTML() {
        return this.type == 2;
    }

    public boolean isImg() {
        return this.type == 1;
    }

    @Override
    public boolean isMessageRead() {
        return this.readStatus == 1;
    }

    @Override
    public boolean isMessageValid() {
        return isEffective();
    }

    public void setCreateTime(long j) {
        this.createTime = j;
    }

    public void setDocument(String str) {
        this.document = str;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setImage(String str) {
        this.image = str;
    }

    public void setNoticeStartTime(long j) {
        this.noticeStartTime = j;
    }

    public void setNoticeStopTime(long j) {
        this.noticeStopTime = j;
    }

    public void setReadStatus(int i) {
        this.readStatus = i;
    }

    public void setRealId(String str) {
        this.realId = str;
    }

    public void setReceiveTime(long j) {
        this.receiveTime = j;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setTransmitFieldNames(String str) {
        this.transmitFieldNames = str;
    }

    public void setType(int i) {
        this.type = i;
    }

    public void setUpdateTime(long j) {
        this.updateTime = j;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public String toString() {
        return "MessageEntity{id='" + this.id + "', realId='" + this.realId + "', title='" + this.title + "', document='" + this.document + "', url='" + this.url + "', image='" + this.image + "', updateTime=" + this.updateTime + ", noticeStartTime=" + this.noticeStartTime + ", noticeStopTime=" + this.noticeStopTime + ", createTime=" + this.createTime + ", type=" + this.type + ", status=" + this.status + ", readStatus=" + this.readStatus + ", receiveTime=" + this.receiveTime + ", transmitFieldNames='" + this.transmitFieldNames + "'}";
    }
}
