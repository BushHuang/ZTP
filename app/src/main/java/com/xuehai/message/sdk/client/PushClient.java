package com.xuehai.message.sdk.client;

import android.os.Build;
import android.os.PowerManager;
import com.xuehai.message.oberver.PnStatus;
import com.xuehai.message.oberver.utils.Consts;
import com.xuehai.message.sdk.IDManager;
import com.xuehai.message.sdk.PushActionHelper;
import com.xuehai.message.sdk.PushConfig;
import com.xuehai.message.sdk.PushConstants;
import com.xuehai.message.sdk.SocketEvent;
import com.xuehai.message.sdk.TcpClient;
import com.xuehai.message.sdk.decode.HeaderByteBuf;
import com.xuehai.message.sdk.decode.PacketDecoder;
import com.xuehai.message.sdk.proto.Authorization;
import com.xuehai.message.sdk.proto.Echo;
import com.xuehai.message.sdk.proto.ErrorFeedback;
import com.xuehai.message.sdk.proto.Heartbeat;
import com.xuehai.message.sdk.proto.Message;
import com.xuehai.message.sdk.proto.MessageFeedback;
import com.xuehai.message.sdk.proto.PacketEncoder;
import com.xuehai.message.sdk.proto.Proto;
import com.xuehai.message.sdk.proto.ReturnCodes;
import com.xuehai.message.sdk.receiver.AlarmWalkman;
import com.xuehai.message.sdk.security.Signer;
import com.xuehai.message.sdk.task.PushTaskExecutor;
import com.xuehai.message.utils.PnLog;
import com.xuehai.message.utils.PushJsonUtil;
import com.xuehai.message.utils.PushUtils;
import com.xuehai.message.utils.RetryRuleV1;
import com.xuehai.message.utils.WakeLockUtil;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u001b\u001a\u00020\u001cH\u0002J\u0010\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\b\u0010 \u001a\u00020\u001cH\u0016J\b\u0010!\u001a\u00020\u001cH\u0016J\b\u0010\"\u001a\u00020\u001cH\u0016J\u0010\u0010#\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020%H\u0002J\b\u0010&\u001a\u00020\u001cH\u0002J\u0010\u0010'\u001a\u00020\u001c2\u0006\u0010(\u001a\u00020)H\u0002J\b\u0010*\u001a\u00020\u001cH\u0016J\b\u0010+\u001a\u00020)H\u0016J\u0018\u0010,\u001a\u00020\u001c2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\tH\u0016J\u0010\u00100\u001a\u00020\u001c2\u0006\u0010+\u001a\u00020)H\u0016J\u0010\u00101\u001a\u00020\u001c2\u0006\u00102\u001a\u00020\u0011H\u0016J\u0018\u00103\u001a\u00020\u001c2\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020)H\u0016J\b\u00107\u001a\u00020\u001cH\u0002J\u0010\u00108\u001a\u00020)2\u0006\u00109\u001a\u00020:H\u0016J\u0010\u0010;\u001a\u00020\u001c2\u0006\u0010<\u001a\u00020\u000bH\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0018\u00010\u0019R\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lcom/xuehai/message/sdk/client/PushClient;", "Lcom/xuehai/message/sdk/client/IClient;", "Lcom/xuehai/message/sdk/SocketEvent;", "config", "Lcom/xuehai/message/sdk/PushConfig;", "walkman", "Lcom/xuehai/message/sdk/receiver/AlarmWalkman;", "(Lcom/xuehai/message/sdk/PushConfig;Lcom/xuehai/message/sdk/receiver/AlarmWalkman;)V", "clientId", "", "clientStatus", "Lcom/xuehai/message/sdk/client/ClientStatus;", "heartbeatTask", "Ljava/lang/Runnable;", "idManager", "Lcom/xuehai/message/sdk/IDManager;", "packetDecoder", "Lcom/xuehai/message/sdk/decode/PacketDecoder;", "pnStatus", "Lcom/xuehai/message/oberver/PnStatus;", "reconnectRule", "Lcom/xuehai/message/utils/RetryRuleV1;", "tcpClient", "Lcom/xuehai/message/sdk/TcpClient;", "wakeLock", "Landroid/os/PowerManager$WakeLock;", "Landroid/os/PowerManager;", "auth", "", "authFeedback", "feedback", "Lcom/xuehai/message/sdk/proto/Authorization$Feedback;", "checkConnect", "close", "connect", "dealMessage", "message", "Lcom/xuehai/message/sdk/proto/Message;", "doHeartbeat", "dumpPnStatus", "isEnable", "", "heartbeat", "isConnected", "onEvent", "code", "", "description", "onNetworkChange", "onReceiver", "packageDecoder", "reconnect", "delayTimeMillis", "", "forceClose", "restoreConnect", "send", "proto", "Lcom/xuehai/message/sdk/proto/Proto;", "updateClientStatus", "status", "pn-message-sdk_release"}, k = 1, mv = {1, 1, 15})
public final class PushClient implements IClient, SocketEvent {
    private String clientId;
    private volatile ClientStatus clientStatus;
    private final PushConfig config;
    private final Runnable heartbeatTask;
    private IDManager idManager;
    private final PacketDecoder packetDecoder;
    private final PnStatus pnStatus;
    private final RetryRuleV1 reconnectRule;
    private final TcpClient tcpClient;
    private final PowerManager.WakeLock wakeLock;
    private final AlarmWalkman walkman;

    public PushClient(PushConfig pushConfig, AlarmWalkman alarmWalkman) {
        Intrinsics.checkParameterIsNotNull(pushConfig, "config");
        Intrinsics.checkParameterIsNotNull(alarmWalkman, "walkman");
        this.config = pushConfig;
        this.walkman = alarmWalkman;
        this.clientId = "";
        this.pnStatus = new PnStatus(false);
        this.clientStatus = ClientStatus.UN_KNOW;
        this.packetDecoder = new PacketDecoder();
        this.reconnectRule = new RetryRuleV1(0L, 600000L, 0, 0L, 13, null);
        this.wakeLock = WakeLockUtil.INSTANCE.newPartialWakeLock(this.config.getContext());
        PnLog.d("PnMessage[]", "客户端socket配置: " + this.config);
        TcpClient tcpClient = new TcpClient(this.config.getHost(), this.config.getPort(), this.packetDecoder);
        tcpClient.setEvent(this);
        this.tcpClient = tcpClient;
        this.heartbeatTask = new Runnable() {
            @Override
            public final void run() {
                PushClient.this.doHeartbeat();
            }
        };
    }

    private final void auth() {
        String accessKey = this.config.getAccessKey();
        String deviceId = this.config.getDeviceId();
        String str = this.clientId;
        String strComputeSignature = Signer.computeSignature(this.config.getSecurityKey(), this.config.getDeviceId());
        Intrinsics.checkExpressionValueIsNotNull(strComputeSignature, "Signer.computeSignature(…rityKey, config.deviceId)");
        String strValueOf = String.valueOf(this.config.getUserId());
        StringBuilder sb = new StringBuilder();
        sb.append(this.config.getUserId());
        sb.append(',');
        sb.append(this.config.getSchoolId());
        Authorization authorization = new Authorization(accessKey, deviceId, str, strComputeSignature, "", strValueOf, sb.toString());
        PnLog.i("PnMessage[]", "开始进行认证: " + authorization);
        send(authorization);
    }

    private final void authFeedback(Authorization.Feedback feedback) {
        PnLog.d("PnMessage[]", "AUTHORIZATION_FB_CMD: " + feedback);
        PushActionHelper.INSTANCE.onReceiverAuth(feedback.getCode(), feedback.getClientId());
    }

    private final void dealMessage(Message message) {
        PnLog.i("PnMessage[]", "MESSAGE_CMD: " + message);
        ArrayList arrayList = new ArrayList();
        MessageFeedback messageFeedback = new MessageFeedback();
        List<Message.Entry> entries = message.getEntries();
        if (entries != null) {
            for (Message.Entry entry : entries) {
                messageFeedback.addEntry(entry.getMsgId());
                IDManager iDManager = this.idManager;
                if (iDManager == null || !iDManager.exists(entry.getMsgId())) {
                    arrayList.add(entry);
                }
            }
        }
        boolean zSend = send(messageFeedback);
        PnLog.i("PnMessage[]", "发送消息回执成功: " + messageFeedback);
        if ((!arrayList.isEmpty()) && zSend) {
            for (MessageFeedback.Entry entry2 : messageFeedback.getEntries()) {
                IDManager iDManager2 = this.idManager;
                if (iDManager2 != null) {
                    iDManager2.add(entry2.getMsgId());
                }
            }
            PushActionHelper pushActionHelper = PushActionHelper.INSTANCE;
            String strObjToJson = PushJsonUtil.objToJson(arrayList);
            Intrinsics.checkExpressionValueIsNotNull(strObjToJson, "PushJsonUtil.objToJson(newMessages)");
            pushActionHelper.onReceiverMessage(strObjToJson);
        }
    }

    private final void doHeartbeat() {
        PnLog.d("PnMessage[]", new Date() + " 发送心跳包: " + send(new Heartbeat()));
    }

    private final void dumpPnStatus(boolean isEnable) throws Throwable {
        if (isEnable == this.pnStatus.isEnable()) {
            return;
        }
        this.pnStatus.setEnable(isEnable);
        File file = new File(Consts.PN_MESSAGE_STATUS_FILE);
        PushUtils.INSTANCE.createFileNotExists(file);
        FileWriter fileWriter = (FileWriter) null;
        try {
            try {
                try {
                    FileWriter fileWriter2 = new FileWriter(file, false);
                    try {
                        fileWriter2.write(PushJsonUtil.objToJson(this.pnStatus));
                        fileWriter2.flush();
                        fileWriter2.close();
                    } catch (Exception e) {
                        e = e;
                        fileWriter = fileWriter2;
                        e.printStackTrace();
                        if (fileWriter != null) {
                            fileWriter.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileWriter = fileWriter2;
                        if (fileWriter != null) {
                            try {
                                fileWriter.close();
                            } catch (IOException e2) {
                                e2.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e3) {
                e = e3;
            }
        } catch (IOException e4) {
            e4.printStackTrace();
        }
    }

    private final void restoreConnect() {
        if (this.clientStatus == ClientStatus.CONNECTED || this.clientStatus == ClientStatus.CONNECTING) {
            return;
        }
        PnLog.i("PnMessage[]", "网络恢复, 尝试恢复连接~~");
        reconnect(0L, false);
    }

    private final void updateClientStatus(ClientStatus status) throws Throwable {
        this.clientStatus = status;
        PnLog.i("PnMessage[]", "clientStatus: " + status);
        dumpPnStatus(this.clientStatus == ClientStatus.CONNECTED);
    }

    @Override
    public void checkConnect() {
        Echo echo = new Echo();
        echo.setMessage("1");
        if (send(echo)) {
            PushTaskExecutor.INSTANCE.execute(4, 3000L);
        }
    }

    @Override
    public synchronized void close() {
        PnLog.i("PnMessage[]", "close() 移除所有操作");
        PushTaskExecutor.INSTANCE.clearAll();
        updateClientStatus(ClientStatus.SHUTDOWN);
        this.tcpClient.shutdown();
    }

    @Override
    public synchronized void connect() {
        if (this.clientStatus == ClientStatus.SHUTDOWN) {
            PnLog.INSTANCE.v("PnMessage[]", "connect() 状态已经关闭 停止连接！");
        }
        if (PushUtils.INSTANCE.getNetworkType(this.config.getContext()).isEnable()) {
            WakeLockUtil.INSTANCE.acquire(this.wakeLock, 10000L);
            updateClientStatus(ClientStatus.CONNECTING);
            this.tcpClient.connect();
            WakeLockUtil.INSTANCE.release(this.wakeLock);
        } else {
            PnLog.e("PnMessage[]", "此时网络不可用, 等待网络恢复！");
            updateClientStatus(ClientStatus.DISCONNECTED);
        }
    }

    @Override
    public void heartbeat() {
        PushTaskExecutor.INSTANCE.scheduleAtFixedRate(this.heartbeatTask, 0L, this.config.getHeartbeatPeriod());
    }

    @Override
    public boolean isConnected() {
        return this.tcpClient.isConnected();
    }

    @Override
    public void onEvent(int code, String description) throws Throwable {
        PowerManager powerManager;
        Intrinsics.checkParameterIsNotNull(description, "description");
        if (code == 0) {
            updateClientStatus(ClientStatus.CONNECTED);
            this.reconnectRule.reset();
            if (this.idManager == null) {
                this.idManager = new IDManager();
            }
            auth();
            PushTaskExecutor.INSTANCE.scheduleAtFixedRate(this.heartbeatTask, 1000L, this.config.getHeartbeatPeriod());
            return;
        }
        updateClientStatus(ClientStatus.DISCONNECTED);
        if (Build.VERSION.SDK_INT >= 23 && (powerManager = (PowerManager) this.config.getContext().getSystemService("power")) != null && powerManager.isDeviceIdleMode()) {
            PnLog.INSTANCE.v("PnMessage[]", "PushAlarmReceiver isDeviceIdleMode: true");
            reconnect(0L, false);
        } else {
            long jRetryNext = this.reconnectRule.retryNext();
            this.walkman.wakeup(this.config.getContext(), Math.max(0L, jRetryNext - 10000));
            reconnect(jRetryNext, false);
        }
    }

    @Override
    public void onNetworkChange(boolean isConnected) {
        if (isConnected) {
            restoreConnect();
        }
    }

    @Override
    public void onReceiver(PacketDecoder packageDecoder) {
        Intrinsics.checkParameterIsNotNull(packageDecoder, "packageDecoder");
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(packageDecoder.contentBuf.take());
        HeaderByteBuf headerByteBuf = packageDecoder.headerBuf;
        Intrinsics.checkExpressionValueIsNotNull(headerByteBuf, "packageDecoder.headerBuf");
        byte cmd = headerByteBuf.getCmd();
        if (cmd == -126) {
            Authorization.Feedback feedback = new Authorization.Feedback();
            Intrinsics.checkExpressionValueIsNotNull(byteBufferWrap, "contentBuffer");
            feedback.decode(byteBufferWrap);
            authFeedback(feedback);
            return;
        }
        if (cmd == -117) {
            ErrorFeedback errorFeedback = new ErrorFeedback();
            Intrinsics.checkExpressionValueIsNotNull(byteBufferWrap, "contentBuffer");
            errorFeedback.decode(byteBufferWrap);
            ReturnCodes.INSTANCE.print(errorFeedback.getCode(), errorFeedback.getMessage());
            PnLog.e("PnMessage[]", "收到错误后通过发送心跳来判断连接是否已被关闭");
            heartbeat();
            return;
        }
        if (cmd == 3) {
            Message message = new Message();
            Intrinsics.checkExpressionValueIsNotNull(byteBufferWrap, "contentBuffer");
            message.decode(byteBufferWrap);
            dealMessage(message);
            return;
        }
        if (cmd != 50) {
            return;
        }
        Echo echo = new Echo();
        Intrinsics.checkExpressionValueIsNotNull(byteBufferWrap, "contentBuffer");
        echo.decode(byteBufferWrap);
        PnLog.i("PnMessage[]", "收到echo: " + echo);
        if (echo.isAsk()) {
            PushTaskExecutor.INSTANCE.removeMessages(4);
        } else {
            send(echo);
        }
    }

    @Override
    public synchronized void reconnect(long delayTimeMillis, boolean forceClose) {
        PnLog.INSTANCE.v("PnMessage[]", "PushClient reconnect: delayTimeMillis = " + delayTimeMillis + " forceClose = " + forceClose);
        if (this.clientStatus != ClientStatus.SHUTDOWN && this.clientStatus != ClientStatus.UN_KNOW) {
            if (!forceClose && this.clientStatus != ClientStatus.DISCONNECTED) {
                PnLog.INSTANCE.v("PnMessage[]", "PushClient reconnect forceClose = " + forceClose + " clientStatus = " + this.clientStatus.name() + "  当前状态已经连接成功 不继续执行");
                return;
            }
            PushTaskExecutor.INSTANCE.removeMessages(4);
            PushTaskExecutor.INSTANCE.removeTask(this.heartbeatTask);
            this.tcpClient.close();
            updateClientStatus(ClientStatus.PRE_TO_CONNECT);
            if (PushUtils.INSTANCE.getNetworkType(PushConstants.pushConfig.getContext()).isEnable()) {
                PnLog.i("PnMessage[]", "消息推送将于" + delayTimeMillis + "ms后尝试重连~");
                PushTaskExecutor.INSTANCE.execute(3, delayTimeMillis);
            } else {
                PnLog.e("PnMessage[]", "暂停重连: 网络不可用, 等待网络恢复！");
                updateClientStatus(ClientStatus.DISCONNECTED);
            }
            return;
        }
        PnLog.INSTANCE.v("PnMessage[]", "PushClient reconnect 状态不符合 不需要继续执行: " + this.clientStatus);
    }

    @Override
    public boolean send(Proto proto) {
        Intrinsics.checkParameterIsNotNull(proto, "proto");
        return this.tcpClient.send(PacketEncoder.INSTANCE.encode(proto));
    }
}
