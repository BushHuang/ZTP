package com.xuehai.message.sdk.proto;

import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u001dB=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u0018H\u0016J\b\u0010\u001c\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/xuehai/message/sdk/proto/Authorization;", "Lcom/xuehai/message/sdk/proto/Proto;", "accessKey", "", "deviceId", "clientId", "signature", "token", "uid", "tags", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccessKey", "()Ljava/lang/String;", "getClientId", "getDeviceId", "getSignature", "getTags", "getToken", "getUid", "encodeContent", "", "buf", "Ljava/nio/ByteBuffer;", "getCMD", "", "getLength", "", "getVersion", "toString", "Feedback", "pn-message-sdk_release"}, k = 1, mv = {1, 1, 15})
public final class Authorization extends Proto {
    private final String accessKey;
    private final String clientId;
    private final String deviceId;
    private final String signature;
    private final String tags;
    private final String token;
    private final String uid;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\n\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0017J\b\u0010\u0018\u001a\u00020\u0004H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\b¨\u0006\u0019"}, d2 = {"Lcom/xuehai/message/sdk/proto/Authorization$Feedback;", "", "()V", "clientId", "", "getClientId", "()Ljava/lang/String;", "setClientId", "(Ljava/lang/String;)V", "code", "", "getCode", "()S", "setCode", "(S)V", "token", "getToken", "setToken", "decode", "", "buf", "Ljava/nio/ByteBuffer;", "success", "", "toString", "pn-message-sdk_release"}, k = 1, mv = {1, 1, 15})
    public static final class Feedback {
        private short code;
        private String clientId = "";
        private String token = "";

        public final void decode(ByteBuffer buf) {
            Intrinsics.checkParameterIsNotNull(buf, "buf");
            this.clientId = Proto.INSTANCE.readString(buf);
            this.token = Proto.INSTANCE.readString(buf);
            this.code = buf.getShort();
        }

        public final String getClientId() {
            return this.clientId;
        }

        public final short getCode() {
            return this.code;
        }

        public final String getToken() {
            return this.token;
        }

        public final void setClientId(String str) {
            Intrinsics.checkParameterIsNotNull(str, "<set-?>");
            this.clientId = str;
        }

        public final void setCode(short s) {
            this.code = s;
        }

        public final void setToken(String str) {
            Intrinsics.checkParameterIsNotNull(str, "<set-?>");
            this.token = str;
        }

        public final boolean success() {
            return ReturnCodes.INSTANCE.isSuccess(this.code);
        }

        public String toString() {
            return "Feedback(clientId='" + this.clientId + "', token='" + this.token + "', code=" + ((int) this.code) + ')';
        }
    }

    public Authorization(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        Intrinsics.checkParameterIsNotNull(str, "accessKey");
        Intrinsics.checkParameterIsNotNull(str2, "deviceId");
        Intrinsics.checkParameterIsNotNull(str3, "clientId");
        Intrinsics.checkParameterIsNotNull(str4, "signature");
        Intrinsics.checkParameterIsNotNull(str5, "token");
        Intrinsics.checkParameterIsNotNull(str6, "uid");
        Intrinsics.checkParameterIsNotNull(str7, "tags");
        this.accessKey = str;
        this.deviceId = str2;
        this.clientId = str3;
        this.signature = str4;
        this.token = str5;
        this.uid = str6;
        this.tags = str7;
    }

    @Override
    public void encodeContent(ByteBuffer buf) {
        Intrinsics.checkParameterIsNotNull(buf, "buf");
        Proto.INSTANCE.writeStringAndLength(buf, this.accessKey);
        Proto.INSTANCE.writeStringAndLength(buf, this.deviceId);
        Proto.INSTANCE.writeStringAndLength(buf, this.clientId);
        Proto.INSTANCE.writeStringAndLength(buf, this.signature);
        Proto.INSTANCE.writeStringAndLength(buf, this.token);
        Proto.INSTANCE.writeStringAndLength(buf, this.uid);
        Proto.INSTANCE.writeStringAndLength(buf, this.tags);
    }

    public final String getAccessKey() {
        return this.accessKey;
    }

    @Override
    public byte getCMD() {
        return (byte) 2;
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    @Override
    public int getLength() {
        return this.accessKey.length() + 10 + this.deviceId.length() + this.clientId.length() + this.signature.length() + this.token.length() + this.uid.length() + this.tags.length();
    }

    public final String getSignature() {
        return this.signature;
    }

    public final String getTags() {
        return this.tags;
    }

    public final String getToken() {
        return this.token;
    }

    public final String getUid() {
        return this.uid;
    }

    @Override
    public byte getVersion() {
        return (byte) 3;
    }

    public String toString() {
        return "Authorization(accessKey='" + this.accessKey + "', deviceId='" + this.deviceId + "', clientId='" + this.clientId + "', signature='" + this.signature + "', token='" + this.token + "', uid='" + this.uid + "', tags='" + this.tags + "')";
    }
}
