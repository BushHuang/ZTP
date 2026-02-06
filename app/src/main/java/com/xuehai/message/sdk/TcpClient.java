package com.xuehai.message.sdk;

import android.os.SystemClock;
import android.text.TextUtils;
import com.xuehai.message.sdk.decode.PacketDecoder;
import com.xuehai.message.utils.PnLog;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 '2\u00020\u0001:\u0002'(B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010\u001e\u001a\u00020\u001fJ\u0006\u0010 \u001a\u00020\u001fJ\u0006\u0010!\u001a\u00020\u0012J\b\u0010\"\u001a\u00020\u001fH\u0002J\u000e\u0010#\u001a\u00020\u00122\u0006\u0010$\u001a\u00020%J\u0006\u0010&\u001a\u00020\u001fR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006)"}, d2 = {"Lcom/xuehai/message/sdk/TcpClient;", "", "mHost", "", "mPort", "", "packetDecoder", "Lcom/xuehai/message/sdk/decode/PacketDecoder;", "(Ljava/lang/String;ILcom/xuehai/message/sdk/decode/PacketDecoder;)V", "event", "Lcom/xuehai/message/sdk/SocketEvent;", "getEvent", "()Lcom/xuehai/message/sdk/SocketEvent;", "setEvent", "(Lcom/xuehai/message/sdk/SocketEvent;)V", "inputStream", "Ljava/io/InputStream;", "isRunning", "", "mSocket", "Ljava/net/Socket;", "outputStream", "Ljava/io/OutputStream;", "thread", "Ljava/lang/Thread;", "timeOut", "getTimeOut", "()I", "setTimeOut", "(I)V", "close", "", "connect", "isConnected", "onReceiver", "send", "buffer", "Ljava/nio/ByteBuffer;", "shutdown", "Companion", "EOFAwareInputStream", "pn-message-sdk_release"}, k = 1, mv = {1, 1, 15})
public final class TcpClient {
    private static final long FLUSH_TIME = 100;
    private static final long IDLE_FLUSH_TIME = 500;
    private SocketEvent event;
    private InputStream inputStream;
    private volatile boolean isRunning;
    private final String mHost;
    private final int mPort;
    private Socket mSocket;
    private OutputStream outputStream;
    private final PacketDecoder packetDecoder;
    private final Thread thread;
    private int timeOut;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0007H\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u0007H\u0016J\u0012\u0010\u000e\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\"\u0010\u000e\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007H\u0016J\b\u0010\u0013\u001a\u00020\tH\u0016J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0016R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0017"}, d2 = {"Lcom/xuehai/message/sdk/TcpClient$EOFAwareInputStream;", "Ljava/io/InputStream;", "delegator", "(Ljava/io/InputStream;)V", "getDelegator", "()Ljava/io/InputStream;", "available", "", "close", "", "mark", "readlimit", "markSupported", "", "read", "b", "", "off", "len", "reset", "skip", "", "n", "pn-message-sdk_release"}, k = 1, mv = {1, 1, 15})
    public static final class EOFAwareInputStream extends InputStream {
        private final InputStream delegator;

        public EOFAwareInputStream(InputStream inputStream) {
            Intrinsics.checkParameterIsNotNull(inputStream, "delegator");
            this.delegator = inputStream;
        }

        @Override
        public int available() {
            return this.delegator.available();
        }

        @Override
        public void close() throws IOException {
            this.delegator.close();
        }

        public final InputStream getDelegator() {
            return this.delegator;
        }

        @Override
        public void mark(int readlimit) {
            this.delegator.mark(readlimit);
        }

        @Override
        public boolean markSupported() {
            return this.delegator.markSupported();
        }

        @Override
        public int read() throws IOException {
            int i = this.delegator.read();
            if (i >= 0) {
                return i;
            }
            throw new EOFException();
        }

        @Override
        public int read(byte[] b) throws IOException {
            int i = this.delegator.read(b);
            if (i >= 0) {
                return i;
            }
            throw new EOFException();
        }

        @Override
        public int read(byte[] b, int off, int len) throws IOException {
            int i = this.delegator.read(b, off, len);
            if (i >= 0) {
                return i;
            }
            throw new EOFException();
        }

        @Override
        public void reset() throws IOException {
            this.delegator.reset();
        }

        @Override
        public long skip(long n) {
            return this.delegator.skip(n);
        }
    }

    public TcpClient(String str, int i, PacketDecoder packetDecoder) {
        Intrinsics.checkParameterIsNotNull(str, "mHost");
        Intrinsics.checkParameterIsNotNull(packetDecoder, "packetDecoder");
        this.mHost = str;
        this.mPort = i;
        this.packetDecoder = packetDecoder;
        this.timeOut = 15000;
        this.isRunning = true;
        Thread thread = new Thread(new Runnable() {
            @Override
            public final void run() {
                StringBuilder sb = new StringBuilder();
                sb.append("socket 开始接收数据: ");
                Thread threadCurrentThread = Thread.currentThread();
                Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
                sb.append(threadCurrentThread.getId());
                PnLog.d("PnMessage[]", sb.toString());
                TcpClient.this.onReceiver();
                TcpClient.this.isRunning = false;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("socket 停止接收数据:  ");
                Thread threadCurrentThread2 = Thread.currentThread();
                Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread2, "Thread.currentThread()");
                sb2.append(threadCurrentThread2.getId());
                PnLog.d("PnMessage[]", sb2.toString());
            }
        });
        this.thread = thread;
        thread.start();
    }

    private final void onReceiver() {
        while (this.isRunning) {
            try {
                if (isConnected() && this.packetDecoder.decode(this.inputStream)) {
                    SocketEvent socketEvent = this.event;
                    if (socketEvent != null) {
                        socketEvent.onReceiver(this.packetDecoder);
                    }
                    this.packetDecoder.reset();
                    SystemClock.sleep(100L);
                } else {
                    SystemClock.sleep(500L);
                }
            } catch (Exception e) {
                this.packetDecoder.reset();
                if (this.isRunning) {
                    PnLog.w("PnMessage[]", "接收数据发生异常: ", e);
                    SocketEvent socketEvent2 = this.event;
                    if (socketEvent2 != null) {
                        socketEvent2.onEvent(200, "接收数据发生异常");
                    }
                }
                SystemClock.sleep(500L);
            }
        }
    }

    public final void close() throws IOException {
        PnLog.i("PnMessage[]", "断开socket连接");
        try {
            Socket socket = this.mSocket;
            if (socket != null) {
                PnLog.i("PnMessage[]", "socket 断开连接 localPort=" + socket.getLocalPort() + "  port=" + socket.getPort());
                socket.close();
            }
            this.mSocket = (Socket) null;
            this.inputStream = (InputStream) null;
            this.outputStream = (OutputStream) null;
        } catch (Exception e) {
            e.printStackTrace();
            PnLog.e("PnMessage[]", "断开socket连接失败：" + e.getMessage());
        }
    }

    public final void connect() throws IOException {
        try {
            PnLog.i("PnMessage[]", "开始建立socket连接 " + this.mHost + ':' + this.mPort + " >> timeOut: " + this.timeOut);
            if (TextUtils.isEmpty(this.mHost)) {
                PnLog.e("PnMessage[]", "connect host 不能为空");
                return;
            }
            if (isConnected()) {
                PnLog.i("PnMessage[]", "socket 已连接");
                return;
            }
            Socket socket = new Socket();
            socket.connect(new InetSocketAddress(this.mHost, this.mPort), this.timeOut);
            PnLog.i("PnMessage[]", "socket 连接成功 localPort=" + socket.getLocalPort() + "  port=" + socket.getPort());
            this.mSocket = socket;
            Socket socket2 = this.mSocket;
            if (socket2 == null) {
                Intrinsics.throwNpe();
            }
            InputStream inputStream = socket2.getInputStream();
            Intrinsics.checkExpressionValueIsNotNull(inputStream, "mSocket!!.getInputStream()");
            this.inputStream = new EOFAwareInputStream(inputStream);
            Socket socket3 = this.mSocket;
            this.outputStream = socket3 != null ? socket3.getOutputStream() : null;
            SocketEvent socketEvent = this.event;
            if (socketEvent != null) {
                socketEvent.onEvent(0, "socket连接成功");
            }
        } catch (Exception e) {
            PnLog.w("PnMessage[]", "socket连接失败", e);
            SocketEvent socketEvent2 = this.event;
            if (socketEvent2 != null) {
                socketEvent2.onEvent(100, "socket连接失败");
            }
        }
    }

    public final SocketEvent getEvent() {
        return this.event;
    }

    public final int getTimeOut() {
        return this.timeOut;
    }

    public final boolean isConnected() {
        Socket socket;
        Socket socket2 = this.mSocket;
        return (socket2 == null || !socket2.isConnected() || (socket = this.mSocket) == null || socket.isClosed() || !this.isRunning) ? false : true;
    }

    public final boolean send(ByteBuffer buffer) throws IOException {
        OutputStream outputStream;
        Intrinsics.checkParameterIsNotNull(buffer, "buffer");
        try {
            if (!isConnected() || (outputStream = this.outputStream) == null) {
                return false;
            }
            outputStream.write(buffer.array());
            outputStream.flush();
            return true;
        } catch (Exception e) {
            PnLog.w("PnMessage[]", "发送消息失败: ", e);
            SocketEvent socketEvent = this.event;
            if (socketEvent == null) {
                return false;
            }
            socketEvent.onEvent(300, "发送消息失败");
            return false;
        }
    }

    public final void setEvent(SocketEvent socketEvent) {
        this.event = socketEvent;
    }

    public final void setTimeOut(int i) {
        this.timeOut = i;
    }

    public final void shutdown() throws IOException {
        this.isRunning = false;
        close();
    }
}
