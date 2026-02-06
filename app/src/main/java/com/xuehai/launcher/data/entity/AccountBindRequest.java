package com.xuehai.launcher.data.entity;

import com.xuehai.launcher.data.cache.SessionData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0006\"\u0004\b\u0012\u0010\bR\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/xuehai/launcher/data/entity/AccountBindRequest;", "", "()V", "account", "", "getAccount", "()Ljava/lang/String;", "setAccount", "(Ljava/lang/String;)V", "bindType", "", "getBindType", "()Ljava/lang/Integer;", "setBindType", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "smsCode", "getSmsCode", "setSmsCode", "userId", "", "getUserId", "()Ljava/lang/Long;", "setUserId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "Companion", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AccountBindRequest {

    public static final Companion INSTANCE = new Companion(null);
    private String account;
    private Integer bindType;
    private String smsCode;
    private Long userId;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\b"}, d2 = {"Lcom/xuehai/launcher/data/entity/AccountBindRequest$Companion;", "", "()V", "phoneBind", "Lcom/xuehai/launcher/data/entity/AccountBindRequest;", "account", "", "weChatBind", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AccountBindRequest phoneBind(String account) {
            Intrinsics.checkNotNullParameter(account, "account");
            AccountBindRequest accountBindRequest = new AccountBindRequest();
            accountBindRequest.setAccount(account);
            accountBindRequest.setUserId(Long.valueOf(SessionData.getUserId()));
            accountBindRequest.setBindType(0);
            return accountBindRequest;
        }

        public final AccountBindRequest weChatBind(String account) {
            Intrinsics.checkNotNullParameter(account, "account");
            AccountBindRequest accountBindRequest = new AccountBindRequest();
            accountBindRequest.setAccount(account);
            accountBindRequest.setUserId(Long.valueOf(SessionData.getUserId()));
            accountBindRequest.setBindType(1);
            return accountBindRequest;
        }
    }

    public final String getAccount() {
        return this.account;
    }

    public final Integer getBindType() {
        return this.bindType;
    }

    public final String getSmsCode() {
        return this.smsCode;
    }

    public final Long getUserId() {
        return this.userId;
    }

    public final void setAccount(String str) {
        this.account = str;
    }

    public final void setBindType(Integer num) {
        this.bindType = num;
    }

    public final void setSmsCode(String str) {
        this.smsCode = str;
    }

    public final void setUserId(Long l) {
        this.userId = l;
    }
}
