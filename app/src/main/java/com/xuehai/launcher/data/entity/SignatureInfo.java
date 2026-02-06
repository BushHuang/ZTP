package com.xuehai.launcher.data.entity;

public class SignatureInfo {
    private int deviceStatus;
    private int partsStatus;
    private int protocolStatus;
    private int signInStatus;

    public enum SignatureStatus {
        NO_STATUS(1),
        NOT_SIGNATURE(2),
        NEEDLESS_SIGNATURE(3),
        FINISH_SIGNATURE(4);

        private final int status;

        SignatureStatus(int i) {
            this.status = i;
        }

        public int getStatus() {
            return this.status;
        }

        public boolean isNotSignature() {
            return NOT_SIGNATURE == this;
        }

        public boolean isOfflineLoginEnable() {
            return isSignatureFinished() || NEEDLESS_SIGNATURE == this;
        }

        public boolean isSignatureFinished() {
            return FINISH_SIGNATURE == this;
        }
    }

    public static SignatureInfo testSignature() {
        SignatureInfo signatureInfo = new SignatureInfo();
        signatureInfo.deviceStatus = 0;
        signatureInfo.signInStatus = 1;
        signatureInfo.protocolStatus = 1;
        signatureInfo.partsStatus = 1;
        return signatureInfo;
    }

    public boolean allowLoginUnReceipt() {
        return this.signInStatus == 0;
    }

    public int getDeviceStatus() {
        return this.deviceStatus;
    }

    public int getPartsStatus() {
        return this.partsStatus;
    }

    public int getProtocolStatus() {
        return this.protocolStatus;
    }

    public int getSignInStatus() {
        return this.signInStatus;
    }

    public boolean isDeviceReceipt() {
        return this.deviceStatus == 1;
    }

    public boolean needDealProtocol() {
        return this.protocolStatus == 1;
    }

    public void setDeviceStatus(int i) {
        this.deviceStatus = i;
    }

    public void setPartsStatus(int i) {
        this.partsStatus = i;
    }

    public void setProtocolStatus(int i) {
        this.protocolStatus = i;
    }

    public void setSignInStatus(int i) {
        this.signInStatus = i;
    }
}
