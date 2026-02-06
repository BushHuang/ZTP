package com.xuehai.service.file;

public class FileServiceStatus {

    public static class DownRequest extends FileServiceRequest {
        public static final int AUTO_RETRY = 2;
        public static final int ONLY_FROM_BOX = 1;
        private String apkPackage;
        private int apkVersionCode;
        private String apkVersionName;
        private String md5;
        private String savePath;
        private String tag;
        private int type;

        public DownRequest(int i, String str, String str2) {
            this.type = FileType.OTHER.getType();
            setClassId(i);
            setUrl(str);
            this.savePath = str2;
        }

        public DownRequest(String str, String str2) {
            this(0, str, str2);
        }

        public String getApkPackage() {
            return this.apkPackage;
        }

        public int getApkVersionCode() {
            return this.apkVersionCode;
        }

        public String getApkVersionName() {
            return this.apkVersionName;
        }

        public String getMd5() {
            return this.md5;
        }

        public String getSavePath() {
            return this.savePath;
        }

        public String getTag() {
            return this.tag;
        }

        public int getType() {
            return this.type;
        }

        @Override
        public boolean isAutoRetry() {
            return hasFlag(2);
        }

        public void setApkPackage(String str) {
            this.apkPackage = str;
        }

        public void setApkVersionCode(int i) {
            this.apkVersionCode = i;
        }

        public void setApkVersionName(String str) {
            this.apkVersionName = str;
        }

        public DownRequest setAppInfo(String str, String str2, int i) {
            this.apkPackage = str;
            this.apkVersionName = str2;
            this.apkVersionCode = i;
            this.type = FileType.APK.getType();
            return this;
        }

        public void setAutoRetry(boolean z) {
            if (z) {
                addFlag(2);
            } else {
                removeFlag(2);
            }
        }

        @Override
        public FileServiceRequest setClassId(int i) {
            super.setClassId(i);
            return this;
        }

        public DownRequest setMd5(String str) {
            this.md5 = str;
            return this;
        }

        public DownRequest setTag(String str) {
            this.tag = str;
            return this;
        }

        public DownRequest setType(FileType fileType) {
            if (fileType != null) {
                this.type = fileType.getType();
            }
            return this;
        }
    }

    public enum FileType {
        APK(0, "apk"),
        QUESTION_BANK(1, ""),
        OTHER(2, "other");

        private int type;
        private String typeName;

        FileType(int i, String str) {
            this.type = i;
            this.typeName = str;
        }

        public int getType() {
            return this.type;
        }

        public String getTypeName() {
            return this.typeName;
        }

        public void setType(int i) {
            this.type = i;
        }

        public void setTypeName(String str) {
            this.typeName = str;
        }
    }

    public static class TransformRequest {
        private String apkPackage;
        private int apkVersionCode;
        private String apkVersionName;
        private int classId;
        private String md5;
        private String tag;
        private int type;
        private String url;

        public TransformRequest(int i, String str) {
            this.type = FileType.OTHER.getType();
            this.classId = i;
            this.url = str;
        }

        public TransformRequest(String str) {
            this(0, str);
        }

        public String getApkPackage() {
            return this.apkPackage;
        }

        public int getApkVersionCode() {
            return this.apkVersionCode;
        }

        public String getApkVersionName() {
            return this.apkVersionName;
        }

        public int getClassId() {
            return this.classId;
        }

        public String getMd5() {
            return this.md5;
        }

        public String getTag() {
            return this.tag;
        }

        public int getType() {
            return this.type;
        }

        public String getUrl() {
            return this.url;
        }

        public void setApkPackage(String str) {
            this.apkPackage = str;
        }

        public void setApkVersionCode(int i) {
            this.apkVersionCode = i;
        }

        public void setApkVersionName(String str) {
            this.apkVersionName = str;
        }

        public TransformRequest setAppInfo(String str, String str2, int i) {
            this.apkPackage = str;
            this.apkVersionName = str2;
            this.apkVersionCode = i;
            this.type = FileType.APK.getType();
            return this;
        }

        public TransformRequest setClassId(int i) {
            this.classId = i;
            return this;
        }

        public TransformRequest setMd5(String str) {
            this.md5 = str;
            return this;
        }

        public TransformRequest setTag(String str) {
            this.tag = str;
            return this;
        }

        public TransformRequest setType(FileType fileType) {
            if (fileType != null) {
                this.type = fileType.getType();
            }
            return this;
        }

        public TransformRequest setUrl(String str) {
            this.url = str;
            return this;
        }
    }

    public static class TransformResponse {
        private int code;
        private String url;
        private long waitTime;

        public boolean boxDownloadEnable() {
            return this.code == 4;
        }

        public int getCode() {
            return this.code;
        }

        public String getCodeDesc() {
            int i = this.code;
            return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? "" : "从盒子下载" : "该下载资源找不到" : "建议自行下载" : "等待盒子下载" : "盒子资源不存在请自行下载";
        }

        public String getUrl() {
            return this.url;
        }

        public long getWaitTime() {
            return this.waitTime;
        }

        public boolean needWaiting() {
            return this.code == 1 && this.waitTime > 0;
        }

        public void setCode(int i) {
            this.code = i;
        }

        public void setUrl(String str) {
            this.url = str;
        }

        public void setWaitTime(long j) {
            this.waitTime = j;
        }

        public String toString() {
            return "DownResponse{url='" + this.url + "', waitTime=" + this.waitTime + ", code=" + this.code + '}';
        }
    }

    public static class UploadRequest {
        private String appId;
        private int classId;
        private String folder;
        private String localPath;
        private String md5;
        private int syncType;
        private int syncWaitTime;
        private String tag;
        private int type;

        public UploadRequest() {
            this.type = FileType.OTHER.getType();
            this.syncType = 1;
        }

        public UploadRequest(String str, int i, String str2) {
            this.type = FileType.OTHER.getType();
            this.syncType = 1;
            this.appId = str;
            this.classId = i;
            this.localPath = str2;
        }

        public UploadRequest(String str, String str2) {
            this(str, 0, str2);
        }

        public String getAppId() {
            return this.appId;
        }

        public int getClassId() {
            return this.classId;
        }

        public String getFolder() {
            return this.folder;
        }

        public String getLocalPath() {
            return this.localPath;
        }

        public String getMd5() {
            return this.md5;
        }

        public int getSyncType() {
            return this.syncType;
        }

        public int getSyncWaitTime() {
            return this.syncWaitTime;
        }

        public String getTag() {
            return this.tag;
        }

        public int getType() {
            return this.type;
        }

        public UploadRequest setAppId(String str) {
            this.appId = str;
            return this;
        }

        public UploadRequest setClassId(int i) {
            this.classId = i;
            return this;
        }

        public UploadRequest setFolder(String str) {
            this.folder = str;
            return this;
        }

        public UploadRequest setLocalPath(String str) {
            this.localPath = str;
            return this;
        }

        public UploadRequest setMd5(String str) {
            this.md5 = str;
            return this;
        }

        public UploadRequest setSyncType(int i) {
            this.syncType = i;
            return this;
        }

        public UploadRequest setSyncWaitTime(int i) {
            this.syncWaitTime = i;
            return this;
        }

        public UploadRequest setTag(String str) {
            this.tag = str;
            return this;
        }

        public UploadRequest setType(int i) {
            this.type = i;
            return this;
        }
    }

    public class UploadResponse {
        private int code;
        private String message;
        private int status;
        private String url;

        public UploadResponse() {
        }

        public boolean checkCode() {
            return this.code == 1;
        }

        public boolean checkStatus() {
            return this.status == 1000;
        }

        public int getCode() {
            return this.code;
        }

        public String getCodeDesc() {
            int i = this.code;
            return i != 0 ? i != 1 ? i != 2 ? "" : "上传本地成功,同步资源失败" : "上传成功" : "上传盒子失败";
        }

        public String getMessage() {
            return this.message;
        }

        public int getStatus() {
            return this.status;
        }

        public String getUrl() {
            return this.url;
        }

        public boolean remoteFailed() {
            return this.code == 2;
        }

        public void setCode(int i) {
            this.code = i;
        }

        public void setMessage(String str) {
            this.message = str;
        }

        public void setStatus(int i) {
            this.status = i;
        }

        public void setUrl(String str) {
            this.url = str;
        }

        public String toString() {
            return "UploadResponse{status=" + this.status + ", message='" + this.message + "', code=" + this.code + ", url='" + this.url + "'}";
        }
    }
}
