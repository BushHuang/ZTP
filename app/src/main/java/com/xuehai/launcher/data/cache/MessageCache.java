package com.xuehai.launcher.data.cache;

import android.content.Context;
import com.xuehai.provider.core.db.CPVDMessageData;
import com.xuehai.provider.core.dto.CPVDMessage;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0007\u001a\u00020\bJ\u0018\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0016\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u0005J\u0018\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u0005H\u0007J\u0010\u0010\u0011\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005J(\u0010\u0013\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0005H\u0007R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/xuehai/launcher/data/cache/MessageCache;", "", "()V", "CACHE", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/xuehai/provider/core/dto/CPVDMessage;", "clear", "", "getKey", "packageName", "userId", "", "getMessage", "context", "Landroid/content/Context;", "readAllMessage", "removeMessageCache", "cacheKey", "updateMessage", "needCalculate", "", "messageEntity", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MessageCache {
    public static final MessageCache INSTANCE = new MessageCache();
    private static final ConcurrentHashMap<String, CPVDMessage> CACHE = new ConcurrentHashMap<>();

    private MessageCache() {
    }

    private final String getKey(String packageName, long userId) {
        String key = CPVDMessageData.getKey(userId, packageName);
        Intrinsics.checkNotNullExpressionValue(key, "getKey(userId, packageName)");
        return key;
    }

    @JvmStatic
    public static final void readAllMessage(Context context, String packageName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        long userId = SessionData.getUserId();
        CPVDMessageData.readAllMessage(context, userId, packageName);
        CACHE.put(INSTANCE.getKey(packageName, userId), new CPVDMessage(userId, packageName, 0));
    }

    @JvmStatic
    public static final void updateMessage(Context context, String packageName, boolean needCalculate, String messageEntity) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(messageEntity, "messageEntity");
        long userId = SessionData.getUserId();
        CPVDMessage message = CPVDMessageData.getMessage(context, userId, packageName);
        if (message == null) {
            message = new CPVDMessage(userId, packageName, 0);
        }
        if (needCalculate) {
            message.setUnReadCount(message.getUnReadCount() + 1);
        }
        CPVDMessageData.receiverMessage(context, message, messageEntity);
        CACHE.put(INSTANCE.getKey(packageName, userId), message);
    }

    public final void clear() {
    }

    public final CPVDMessage getMessage(Context context, String packageName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        long userId = SessionData.getUserId();
        String key = getKey(packageName, userId);
        if (CACHE.contains(key)) {
            return new CPVDMessage();
        }
        CPVDMessage cPVDMessage = CACHE.get(key);
        if (cPVDMessage != null) {
            return cPVDMessage;
        }
        CPVDMessage message = CPVDMessageData.getMessage(context, userId, packageName);
        if (message == null) {
            message = new CPVDMessage(userId, packageName, 0);
        }
        CPVDMessage cPVDMessage2 = message;
        CACHE.put(key, cPVDMessage2);
        return cPVDMessage2;
    }

    public final void removeMessageCache(String cacheKey) {
        String str = cacheKey;
        if (str == null || str.length() == 0) {
            return;
        }
        CACHE.remove(cacheKey);
    }
}
