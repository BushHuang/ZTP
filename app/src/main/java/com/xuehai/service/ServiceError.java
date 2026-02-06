package com.xuehai.service;

public enum ServiceError {
    SERVER_DISABLE(-100, "服务不可用!"),
    REQUEST_PARAM_ERROR(-110, "请求参数错误! "),
    REQUEST_ERROR(-111, "网络请求失败！"),
    RESPONSE_NULL(-112, "服务返回空内容!"),
    NO_SERVER_URL(-120, "请求地址为空"),
    UN_SUPPORT(-130, "尚不支持该接口(L)!"),
    CHECK_FILE_ERROR(-140, "检测文件发生错误！"),
    ONLY_BOX(-150, "该次仅可从盒子下载!");

    private int errorCode;
    private String errorMsg;

    ServiceError(int i, String str) {
        this.errorCode = i;
        this.errorMsg = str;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public void setErrorCode(int i) {
        this.errorCode = i;
    }

    public void setErrorMsg(String str) {
        this.errorMsg = str;
    }
}
