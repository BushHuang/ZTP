package com.xuehai.launcher.common.sdk;

import android.content.ComponentName;
import android.os.IBinder;
import android.os.ParcelFileDescriptor;
import com.xuehai.launcher.common.sdk.proxy.LocalMdmInterface;
import com.xuehai.system.mdm.AppUsage;
import com.xuehai.system.mdm.AppUsage2;
import com.xuehai.system.mdm.NetworkStatsBean;
import com.xuehai.system.mdm.TrafficInfo;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0010!\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\b\u0014\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0096\u0001J\u0019\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bH\u0096\u0001J5\u0010\n\u001a\u00020\u000b2*\u0010\u0007\u001a&\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b \t*\u0012\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b\u0018\u00010\r0\fH\u0096\u0001J5\u0010\u000e\u001a\u00020\u000b2*\u0010\u0007\u001a&\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b \t*\u0012\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b\u0018\u00010\r0\fH\u0096\u0001J\u008d\u0001\u0010\u000f\u001a\u00020\u000b2*\u0010\u0007\u001a&\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b \t*\u0012\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b\u0018\u00010\r0\f2*\u0010\u0010\u001a&\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b \t*\u0012\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b\u0018\u00010\r0\f2*\u0010\u0011\u001a&\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b \t*\u0012\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b\u0018\u00010\r0\fH\u0096\u0001J5\u0010\u0012\u001a\u00020\u000b2*\u0010\u0007\u001a&\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b \t*\u0012\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b\u0018\u00010\r0\fH\u0096\u0001J5\u0010\u0013\u001a\u00020\u000b2*\u0010\u0007\u001a&\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b \t*\u0012\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b\u0018\u00010\r0\fH\u0096\u0001J5\u0010\u0014\u001a\u00020\u000b2*\u0010\u0007\u001a&\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b \t*\u0012\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b\u0018\u00010\r0\fH\u0096\u0001J5\u0010\u0015\u001a\u00020\u000b2*\u0010\u0007\u001a&\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b \t*\u0012\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b\u0018\u00010\r0\fH\u0096\u0001J\u0019\u0010\u0016\u001a\u00020\u000b2\u000e\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bH\u0096\u0001J5\u0010\u0017\u001a\u00020\u000b2*\u0010\u0007\u001a&\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b \t*\u0012\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b\u0018\u00010\r0\fH\u0096\u0001J5\u0010\u0018\u001a\u00020\u000b2*\u0010\u0007\u001a&\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b \t*\u0012\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b\u0018\u00010\r0\fH\u0096\u0001J!\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u001a2\u0006\u0010\u0010\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u001aH\u0096\u0001J\u0011\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0096\u0001J\u0011\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0096\u0001J\u0019\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u001a2\u0006\u0010\u0010\u001a\u00020\u000bH\u0096\u0001J\u0011\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0096\u0001J\u0011\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0096\u0001J\u0011\u0010 \u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0096\u0001J\u0011\u0010!\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0096\u0001JE\u0010\"\u001a\u00020\u000b2\u000e\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\b2*\u0010\u0010\u001a&\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b \t*\u0012\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b\u0018\u00010\r0\fH\u0096\u0001J\u0011\u0010#\u001a\n \t*\u0004\u0018\u00010$0$H\u0096\u0001J\t\u0010%\u001a\u00020\u000bH\u0096\u0001J\t\u0010&\u001a\u00020\u000bH\u0096\u0001J\t\u0010'\u001a\u00020\u0005H\u0096\u0001J\t\u0010(\u001a\u00020\u000bH\u0096\u0001J\t\u0010)\u001a\u00020\u000bH\u0096\u0001J\t\u0010*\u001a\u00020\u000bH\u0096\u0001J\t\u0010+\u001a\u00020\u0005H\u0096\u0001J\u0011\u0010,\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u000bH\u0096\u0001J\u0011\u0010-\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u000bH\u0096\u0001J\u0011\u0010.\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u000bH\u0096\u0001J\u0011\u0010/\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u001aH\u0096\u0001J\u0019\u00100\u001a\u00020\u00052\u000e\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bH\u0096\u0001J\t\u00101\u001a\u00020\u0005H\u0096\u0001J\u0019\u00102\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u0002032\u0006\u0010\u0010\u001a\u000203H\u0096\u0001J-\u00104\u001a&\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b \t*\u0012\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b\u0018\u00010\r0\fH\u0096\u0001J-\u00105\u001a&\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b \t*\u0012\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b\u0018\u00010\r0\fH\u0096\u0001J=\u00106\u001a&\u0012\f\u0012\n \t*\u0004\u0018\u00010707 \t*\u0012\u0012\f\u0012\n \t*\u0004\u0018\u00010707\u0018\u00010\r0\f2\u0006\u0010\u0007\u001a\u0002032\u0006\u0010\u0010\u001a\u000203H\u0096\u0001J=\u00108\u001a&\u0012\f\u0012\n \t*\u0004\u0018\u00010909 \t*\u0012\u0012\f\u0012\n \t*\u0004\u0018\u00010909\u0018\u00010\r0\f2\u0006\u0010\u0007\u001a\u0002032\u0006\u0010\u0010\u001a\u000203H\u0096\u0001J-\u0010:\u001a&\u0012\f\u0012\n \t*\u0004\u0018\u00010;0; \t*\u0012\u0012\f\u0012\n \t*\u0004\u0018\u00010;0;\u0018\u00010\r0\fH\u0096\u0001J\t\u0010<\u001a\u00020\u000bH\u0096\u0001J\u0011\u0010=\u001a\n \t*\u0004\u0018\u00010\b0\bH\u0096\u0001J-\u0010>\u001a&\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b \t*\u0012\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b\u0018\u00010\r0\fH\u0096\u0001J\u0011\u0010?\u001a\n \t*\u0004\u0018\u00010\b0\bH\u0096\u0001J!\u0010@\u001a\u00020\u001a2\u0006\u0010\u0007\u001a\u00020\u001a2\u000e\u0010\u0010\u001a\n \t*\u0004\u0018\u00010\b0\bH\u0096\u0001J!\u0010A\u001a\u0002032\u0006\u0010\u0007\u001a\u00020\u001a2\u000e\u0010\u0010\u001a\n \t*\u0004\u0018\u00010\b0\bH\u0096\u0001J-\u0010B\u001a&\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b \t*\u0012\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b\u0018\u00010\r0\fH\u0096\u0001J\u0011\u0010C\u001a\n \t*\u0004\u0018\u00010\b0\bH\u0096\u0001J\u0011\u0010D\u001a\n \t*\u0004\u0018\u00010\b0\bH\u0096\u0001J)\u0010E\u001a\n \t*\u0004\u0018\u00010\b0\b2\u0006\u0010\u0007\u001a\u00020\u001a2\u000e\u0010\u0010\u001a\n \t*\u0004\u0018\u00010\b0\bH\u0096\u0001J\u0011\u0010F\u001a\n \t*\u0004\u0018\u00010\b0\bH\u0096\u0001J!\u0010G\u001a\u00020H2\u0006\u0010\u0007\u001a\u00020\u001a2\u000e\u0010\u0010\u001a\n \t*\u0004\u0018\u00010\b0\bH\u0096\u0001J\u0019\u0010I\u001a\u00020\u000b2\u000e\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bH\u0096\u0001J\t\u0010J\u001a\u00020\u000bH\u0096\u0001J\t\u0010K\u001a\u00020\u000bH\u0096\u0001J\t\u0010L\u001a\u00020\u000bH\u0096\u0001J\t\u0010M\u001a\u00020\u000bH\u0096\u0001J\t\u0010N\u001a\u00020\u000bH\u0096\u0001J\t\u0010O\u001a\u00020\u000bH\u0096\u0001J\t\u0010P\u001a\u00020\u000bH\u0096\u0001J\u0011\u0010Q\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u001aH\u0096\u0001J\t\u0010R\u001a\u00020\u000bH\u0096\u0001J\t\u0010S\u001a\u00020\u000bH\u0096\u0001J\t\u0010T\u001a\u00020\u000bH\u0096\u0001J\t\u0010U\u001a\u00020\u000bH\u0096\u0001J\t\u0010V\u001a\u00020\u000bH\u0096\u0001J\t\u0010W\u001a\u00020\u0005H\u0096\u0001J\t\u0010X\u001a\u00020\u000bH\u0096\u0001J\t\u0010Y\u001a\u00020\u0005H\u0096\u0001J)\u0010Z\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u001a2\u000e\u0010\u0010\u001a\n \t*\u0004\u0018\u00010\b0\b2\u0006\u0010\u0011\u001a\u00020HH\u0096\u0001J)\u0010[\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u001a2\u000e\u0010\u0010\u001a\n \t*\u0004\u0018\u00010\b0\b2\u0006\u0010\u0011\u001a\u00020\u001aH\u0096\u0001J)\u0010\\\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u001a2\u000e\u0010\u0010\u001a\n \t*\u0004\u0018\u00010\b0\b2\u0006\u0010\u0011\u001a\u000203H\u0096\u0001J1\u0010]\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u001a2\u000e\u0010\u0010\u001a\n \t*\u0004\u0018\u00010\b0\b2\u000e\u0010\u0011\u001a\n \t*\u0004\u0018\u00010\b0\bH\u0096\u0001J9\u0010^\u001a\n \t*\u0004\u0018\u00010_0_2\u0006\u0010\u0007\u001a\u00020\u001a2\u000e\u0010\u0010\u001a\n \t*\u0004\u0018\u00010\b0\b2\u0006\u0010\u0011\u001a\u0002032\u0006\u0010`\u001a\u000203H\u0096\u0001JA\u0010a\u001a\n \t*\u0004\u0018\u00010_0_2\u0006\u0010\u0007\u001a\u00020\u001a2\u000e\u0010\u0010\u001a\n \t*\u0004\u0018\u00010\b0\b2\u0006\u0010\u0011\u001a\u0002032\u0006\u0010`\u001a\u0002032\u0006\u0010b\u001a\u00020\u001aH\u0096\u0001J!\u0010c\u001a\n \t*\u0004\u0018\u00010d0d2\u000e\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bH\u0096\u0001J\t\u0010e\u001a\u00020\u0005H\u0096\u0001J5\u0010f\u001a\u00020\u000b2*\u0010\u0007\u001a&\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b \t*\u0012\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b\u0018\u00010\r0\fH\u0096\u0001J5\u0010g\u001a\u00020\u000b2*\u0010\u0007\u001a&\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b \t*\u0012\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b\u0018\u00010\r0\fH\u0096\u0001J)\u0010h\u001a\u00020\u000b2\u000e\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\b2\u000e\u0010\u0010\u001a\n \t*\u0004\u0018\u00010\b0\bH\u0096\u0001J\t\u0010i\u001a\u00020\u0005H\u0096\u0001J5\u0010j\u001a\u00020\u000b2*\u0010\u0007\u001a&\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b \t*\u0012\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b\u0018\u00010\r0\fH\u0096\u0001J\t\u0010k\u001a\u00020\u000bH\u0096\u0001J5\u0010l\u001a\u00020\u000b2*\u0010\u0007\u001a&\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b \t*\u0012\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b\u0018\u00010\r0\fH\u0096\u0001J5\u0010m\u001a\u00020\u000b2*\u0010\u0007\u001a&\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b \t*\u0012\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b\u0018\u00010\r0\fH\u0096\u0001J\u0019\u0010n\u001a\u00020\u000b2\u000e\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bH\u0096\u0001J\t\u0010o\u001a\u00020\u000bH\u0096\u0001J\t\u0010p\u001a\u00020\u000bH\u0096\u0001J!\u0010q\u001a\n \t*\u0004\u0018\u00010\b0\b2\u000e\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bH\u0096\u0001J!\u0010r\u001a\u00020\u000b2\u000e\u0010\u0007\u001a\n \t*\u0004\u0018\u00010s0s2\u0006\u0010\u0010\u001a\u00020\u000bH\u0096\u0001J!\u0010t\u001a\u00020\u00052\u000e\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0096\u0001J!\u0010u\u001a\u00020\u00052\u000e\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0096\u0001J\u0011\u0010v\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0096\u0001J\u0011\u0010w\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0096\u0001J\u0011\u0010x\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u000bH\u0096\u0001JA\u0010y\u001a\u00020\u00052\u000e\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\b2\u000e\u0010\u0010\u001a\n \t*\u0004\u0018\u00010\b0\b2\u000e\u0010\u0011\u001a\n \t*\u0004\u0018\u00010\b0\b2\u0006\u0010`\u001a\u000203H\u0096\u0001J\u0011\u0010z\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0096\u0001J\u0011\u0010{\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0096\u0001J\u0011\u0010|\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0096\u0001J\u0011\u0010}\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0096\u0001J)\u0010~\u001a\u00020\u00052\u000e\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\b2\u000e\u0010\u0010\u001a\n \t*\u0004\u0018\u00010\b0\bH\u0096\u0001J)\u0010\u007f\u001a\u00020\u000b2\u000e\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\b2\u000e\u0010\u0010\u001a\n \t*\u0004\u0018\u00010\b0\bH\u0096\u0001J\u0012\u0010\u0080\u0001\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0096\u0001J\u0012\u0010\u0081\u0001\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0096\u0001J\u0012\u0010\u0082\u0001\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0096\u0001J\u0012\u0010\u0083\u0001\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0096\u0001J\u001a\u0010\u0084\u0001\u001a\u00020\u000b2\u000e\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bH\u0096\u0001J\u0012\u0010\u0085\u0001\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0096\u0001J\u0012\u0010\u0086\u0001\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0096\u0001J\u0012\u0010\u0087\u0001\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0096\u0001J\u0012\u0010\u0088\u0001\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0096\u0001J\u0012\u0010\u0089\u0001\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0096\u0001J\u0012\u0010\u008a\u0001\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0096\u0001J\u0012\u0010\u008b\u0001\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u001aH\u0096\u0001J\u0012\u0010\u008c\u0001\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0096\u0001J\u0012\u0010\u008d\u0001\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0096\u0001J\u0012\u0010\u008e\u0001\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0096\u0001J\u0012\u0010\u008f\u0001\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0096\u0001J*\u0010\u0090\u0001\u001a\u00020\u00052\u000e\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\b2\u000e\u0010\u0010\u001a\n \t*\u0004\u0018\u00010\b0\bH\u0096\u0001J\u0012\u0010\u0091\u0001\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0096\u0001J<\u0010\u0092\u0001\u001a\u00020\u000520\u0010\u0007\u001a,\u0012\u0007\u0012\u0005\u0018\u00010\u0094\u0001\u0012\u0007\u0012\u0005\u0018\u00010\u0094\u0001 \t*\u0010\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0095\u0001¨\u0006\u00010\u0093\u0001¨\u0006\u0001H\u0096\u0001J\"\u0010\u0096\u0001\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u001a2\u0006\u0010\u0010\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u001aH\u0096\u0001J\u0012\u0010\u0097\u0001\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0096\u0001J\u0012\u0010\u0098\u0001\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u000203H\u0096\u0001J\u0012\u0010\u0099\u0001\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0096\u0001J\u001a\u0010\u009a\u0001\u001a\u00020\u000b2\u000e\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bH\u0096\u0001J\u0012\u0010\u009b\u0001\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0096\u0001J\u0012\u0010\u009c\u0001\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0096\u0001J\n\u0010\u009d\u0001\u001a\u00020\u0005H\u0096\u0001J\u0012\u0010\u009e\u0001\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0096\u0001J\u001a\u0010\u009f\u0001\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u001a2\u0006\u0010\u0010\u001a\u00020\u001aH\u0096\u0001J\u001a\u0010 \u0001\u001a\u00020\u000b2\u000e\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bH\u0096\u0001J\u001a\u0010¡\u0001\u001a\u00020\u000b2\u000e\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bH\u0096\u0001J\n\u0010¢\u0001\u001a\u00020\u000bH\u0096\u0001J\u001a\u0010£\u0001\u001a\u00020\u000b2\u000e\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bH\u0096\u0001J\n\u0010¤\u0001\u001a\u00020\u0005H\u0096\u0001J2\u0010¥\u0001\u001a\u00020\u000b2\u000e\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\b2\u000e\u0010\u0010\u001a\n \t*\u0004\u0018\u00010\b0\b2\u0006\u0010\u0011\u001a\u00020\u001aH\u0096\u0001J\"\u0010¦\u0001\u001a\u00020\u000b2\u000e\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\b2\u0006\u0010\u0010\u001a\u00020\u001aH\u0096\u0001J\u001a\u0010§\u0001\u001a\u00020\u000b2\u000e\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bH\u0096\u0001J\n\u0010¨\u0001\u001a\u00020\u000bH\u0096\u0001R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006©\u0001"}, d2 = {"Lcom/xuehai/launcher/common/sdk/MdmProxy;", "Lcom/xuehai/launcher/common/sdk/proxy/LocalMdmInterface;", "mdm", "(Lcom/xuehai/launcher/common/sdk/proxy/LocalMdmInterface;)V", "activateFreeLicense", "", "activatePayLicense", "p0", "", "kotlin.jvm.PlatformType", "addAppAlwaysRunningList", "", "", "", "addAppAutoRunningList", "addAppDomainsRules", "p1", "p2", "addDomainsRules", "addFirewallAllowApps", "addFirewallDenyApps", "addIgnoreFrequentRelaunchAppList", "addPackageToBatteryOptimizationWhiteList", "addPackagesToNotificationWhiteList", "addRuntimePermissionFixAppList", "adjustStreamVolume", "", "allowFactoryReset", "allowFirmwareRecovery", "allowHardwareKey", "allowMultiWindowMode", "allowMultipleUsers", "allowOTAUpgrade", "allowSafeMode", "applyRuntimePermissions", "asBinder", "Landroid/os/IBinder;", "cleanAppDomainRules", "cleanFirewallApps", "clearBootingAnimation", "clearIgnoreFrequentRelaunchAppList", "clearPackagesFromNotificationList", "clearRuntimePermissionFixAppList", "clearShuttingDownAnimation", "controlAirplaneMode", "controlChangeHome", "controlEyeMode", "controlRingerMode", "controlSettingsTopLevelMenu", "deactivateDevice", "dumpAppUsageEventsSnapshot", "", "getAppAlwaysRunningList", "getAppAutoRunningList", "getAppUsage", "Lcom/xuehai/system/mdm/AppUsage;", "getAppUsageV2", "Lcom/xuehai/system/mdm/AppUsage2;", "getApplicationNetworkStats", "Lcom/xuehai/system/mdm/NetworkStatsBean;", "getAutomaticTime", "getDeviceMacAddress", "getIgnoreFrequentRelaunchAppList", "getImei", "getIntSettingsSystemValue", "getLongSettingsSystemValue", "getRuntimePermissionFixAppList", "getSerialNumber", "getSimSerialNumber", "getStringSettingsSystemValue", "getTopAppPackageName", "gettFloatSettingsSystemValue", "", "installApplication", "isBluetoothEnabled", "isClipboardAllowed", "isDeviceAdminActivated", "isExternalStorageEnable", "isFactoryResetAllowed", "isFirmwareRecoveryAllowed", "isFreeLicenseActivated", "isHardwareKeyAllow", "isMTPAvailable", "isMdmSupport", "isOsVersionRemoteValid", "isPayLicenseActivated", "isUsbDebuggingEnabled", "lockScreen", "multipleUsersAllowed", "openSoftUpdateView", "putFloatSettingsSystemValue", "putIntSettingsSystemValue", "putLongSettingsSystemValue", "putStringSettingsSystemValue", "queryTrafficDetailBySummary", "Lcom/xuehai/system/mdm/TrafficInfo;", "p3", "queryTrafficDetailByUid", "p4", "readFileFromData", "Landroid/os/ParcelFileDescriptor;", "reboot", "removeAppAlwaysRunningList", "removeAppAutoRunningList", "removeDefaultLauncher", "removeDevicePassword", "removeIgnoreFrequentRelaunchAppList", "removeLockScreen", "removePackagesFromNotificationWhiteList", "removeRuntimePermissionFixAppList", "resetFactory", "resetLocalActivateState", "resetNetworkSetting", "runBugReport", "setApplicationComponentState", "Landroid/content/ComponentName;", "setApplicationState", "setApplicationUninstalltionState", "setAutomaticTime", "setBixbyShortcutEnabled", "setBluetoothEnable", "setBootingAnimation", "setCameraShortcutEnabled", "setCameraState", "setClipboardEnabled", "setDateTimeChangeEnabled", "setDefaultHome", "setDefaultLauncher", "setDevelopHiddenState", "setDropMenuHiddenState", "setEmergencyCallOnly", "setFileShareDisabled", "setInputMethod", "setIptablesOption", "setKanbanEnabled", "setLockScreenItems", "setMTPEnabled", "setMobileDataState", "setNetworkSpeedState", "setPowerSavingMode", "setScreenCapture", "setSdCardState", "setSettingEnabled", "setSettingsHiddenState", "setShuttingDownAnimation", "setSpenPointImageState", "setStatusBarButtonState", "", "", "", "setStreamVolume", "setSwitchInputMethodEnabled", "setSystemTime", "setTaskBarEnabled", "setTimeZone", "setUsbDebuggingEnabled", "setWiFiState", "shoutdown", "startGPS", "startSoftUpdate", "startTcpdump", "stopApp", "stopTcpdump", "uninstallApplication", "unlockScreen", "verifyDynamicCode", "verifyDynamicToken", "wipeApplicationData", "wipeRecentTasks", "mdm-proxy_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MdmProxy implements LocalMdmInterface {
    private final LocalMdmInterface mdm;

    public MdmProxy(LocalMdmInterface localMdmInterface) {
        Intrinsics.checkNotNullParameter(localMdmInterface, "mdm");
        this.mdm = localMdmInterface;
    }

    @Override
    public void activateFreeLicense() {
        this.mdm.activateFreeLicense();
    }

    @Override
    public void activatePayLicense(String p0) {
        this.mdm.activatePayLicense(p0);
    }

    @Override
    public boolean addAppAlwaysRunningList(List<String> p0) {
        return this.mdm.addAppAlwaysRunningList(p0);
    }

    @Override
    public boolean addAppAutoRunningList(List<String> p0) {
        return this.mdm.addAppAutoRunningList(p0);
    }

    @Override
    public boolean addAppDomainsRules(List<String> p0, List<String> p1, List<String> p2) {
        return this.mdm.addAppDomainsRules(p0, p1, p2);
    }

    @Override
    public boolean addDomainsRules(List<String> p0) {
        return this.mdm.addDomainsRules(p0);
    }

    @Override
    public boolean addFirewallAllowApps(List<String> p0) {
        return this.mdm.addFirewallAllowApps(p0);
    }

    @Override
    public boolean addFirewallDenyApps(List<String> p0) {
        return this.mdm.addFirewallDenyApps(p0);
    }

    @Override
    public boolean addIgnoreFrequentRelaunchAppList(List<String> p0) {
        return this.mdm.addIgnoreFrequentRelaunchAppList(p0);
    }

    @Override
    public boolean addPackageToBatteryOptimizationWhiteList(String p0) {
        return this.mdm.addPackageToBatteryOptimizationWhiteList(p0);
    }

    @Override
    public boolean addPackagesToNotificationWhiteList(List<String> p0) {
        return this.mdm.addPackagesToNotificationWhiteList(p0);
    }

    @Override
    public boolean addRuntimePermissionFixAppList(List<String> p0) {
        return this.mdm.addRuntimePermissionFixAppList(p0);
    }

    @Override
    public boolean adjustStreamVolume(int p0, int p1, int p2) {
        return this.mdm.adjustStreamVolume(p0, p1, p2);
    }

    @Override
    public boolean allowFactoryReset(boolean p0) {
        return this.mdm.allowFactoryReset(p0);
    }

    @Override
    public boolean allowFirmwareRecovery(boolean p0) {
        return this.mdm.allowFirmwareRecovery(p0);
    }

    @Override
    public boolean allowHardwareKey(int p0, boolean p1) {
        return this.mdm.allowHardwareKey(p0, p1);
    }

    @Override
    public boolean allowMultiWindowMode(boolean p0) {
        return this.mdm.allowMultiWindowMode(p0);
    }

    @Override
    public boolean allowMultipleUsers(boolean p0) {
        return this.mdm.allowMultipleUsers(p0);
    }

    @Override
    public boolean allowOTAUpgrade(boolean p0) {
        return this.mdm.allowOTAUpgrade(p0);
    }

    @Override
    public boolean allowSafeMode(boolean p0) {
        return this.mdm.allowSafeMode(p0);
    }

    @Override
    public boolean applyRuntimePermissions(String p0, List<String> p1) {
        return this.mdm.applyRuntimePermissions(p0, p1);
    }

    @Override
    public IBinder asBinder() {
        return this.mdm.asBinder();
    }

    @Override
    public boolean cleanAppDomainRules() {
        return this.mdm.cleanAppDomainRules();
    }

    @Override
    public boolean cleanFirewallApps() {
        return this.mdm.cleanFirewallApps();
    }

    @Override
    public void clearBootingAnimation() {
        this.mdm.clearBootingAnimation();
    }

    @Override
    public boolean clearIgnoreFrequentRelaunchAppList() {
        return this.mdm.clearIgnoreFrequentRelaunchAppList();
    }

    @Override
    public boolean clearPackagesFromNotificationList() {
        return this.mdm.clearPackagesFromNotificationList();
    }

    @Override
    public boolean clearRuntimePermissionFixAppList() {
        return this.mdm.clearRuntimePermissionFixAppList();
    }

    @Override
    public void clearShuttingDownAnimation() {
        this.mdm.clearShuttingDownAnimation();
    }

    @Override
    public void controlAirplaneMode(boolean p0) {
        this.mdm.controlAirplaneMode(p0);
    }

    @Override
    public void controlChangeHome(boolean p0) {
        this.mdm.controlChangeHome(p0);
    }

    @Override
    public void controlEyeMode(boolean p0) {
        this.mdm.controlEyeMode(p0);
    }

    @Override
    public void controlRingerMode(int p0) {
        this.mdm.controlRingerMode(p0);
    }

    @Override
    public void controlSettingsTopLevelMenu(String p0) {
        this.mdm.controlSettingsTopLevelMenu(p0);
    }

    @Override
    public void deactivateDevice() {
        this.mdm.deactivateDevice();
    }

    @Override
    public void dumpAppUsageEventsSnapshot(long p0, long p1) {
        this.mdm.dumpAppUsageEventsSnapshot(p0, p1);
    }

    @Override
    public List<String> getAppAlwaysRunningList() {
        return this.mdm.getAppAlwaysRunningList();
    }

    @Override
    public List<String> getAppAutoRunningList() {
        return this.mdm.getAppAutoRunningList();
    }

    @Override
    public List<AppUsage> getAppUsage(long p0, long p1) {
        return this.mdm.getAppUsage(p0, p1);
    }

    @Override
    public List<AppUsage2> getAppUsageV2(long p0, long p1) {
        return this.mdm.getAppUsageV2(p0, p1);
    }

    @Override
    public List<NetworkStatsBean> getApplicationNetworkStats() {
        return this.mdm.getApplicationNetworkStats();
    }

    @Override
    public boolean getAutomaticTime() {
        return this.mdm.getAutomaticTime();
    }

    @Override
    public String getDeviceMacAddress() {
        return this.mdm.getDeviceMacAddress();
    }

    @Override
    public List<String> getIgnoreFrequentRelaunchAppList() {
        return this.mdm.getIgnoreFrequentRelaunchAppList();
    }

    @Override
    public String getImei() {
        return this.mdm.getImei();
    }

    @Override
    public int getIntSettingsSystemValue(int p0, String p1) {
        return this.mdm.getIntSettingsSystemValue(p0, p1);
    }

    @Override
    public long getLongSettingsSystemValue(int p0, String p1) {
        return this.mdm.getLongSettingsSystemValue(p0, p1);
    }

    @Override
    public List<String> getRuntimePermissionFixAppList() {
        return this.mdm.getRuntimePermissionFixAppList();
    }

    @Override
    public String getSerialNumber() {
        return this.mdm.getSerialNumber();
    }

    @Override
    public String getSimSerialNumber() {
        return this.mdm.getSimSerialNumber();
    }

    @Override
    public String getStringSettingsSystemValue(int p0, String p1) {
        return this.mdm.getStringSettingsSystemValue(p0, p1);
    }

    @Override
    public String getTopAppPackageName() {
        return this.mdm.getTopAppPackageName();
    }

    @Override
    public float gettFloatSettingsSystemValue(int p0, String p1) {
        return this.mdm.gettFloatSettingsSystemValue(p0, p1);
    }

    @Override
    public boolean installApplication(String p0) {
        return this.mdm.installApplication(p0);
    }

    @Override
    public boolean isBluetoothEnabled() {
        return this.mdm.isBluetoothEnabled();
    }

    @Override
    public boolean isClipboardAllowed() {
        return this.mdm.isClipboardAllowed();
    }

    @Override
    public boolean isDeviceAdminActivated() {
        return this.mdm.isDeviceAdminActivated();
    }

    @Override
    public boolean isExternalStorageEnable() {
        return this.mdm.isExternalStorageEnable();
    }

    @Override
    public boolean isFactoryResetAllowed() {
        return this.mdm.isFactoryResetAllowed();
    }

    @Override
    public boolean isFirmwareRecoveryAllowed() {
        return this.mdm.isFirmwareRecoveryAllowed();
    }

    @Override
    public boolean isFreeLicenseActivated() {
        return this.mdm.isFreeLicenseActivated();
    }

    @Override
    public boolean isHardwareKeyAllow(int p0) {
        return this.mdm.isHardwareKeyAllow(p0);
    }

    @Override
    public boolean isMTPAvailable() {
        return this.mdm.isMTPAvailable();
    }

    @Override
    public boolean isMdmSupport() {
        return this.mdm.isMdmSupport();
    }

    @Override
    public boolean isOsVersionRemoteValid() {
        return this.mdm.isOsVersionRemoteValid();
    }

    @Override
    public boolean isPayLicenseActivated() {
        return this.mdm.isPayLicenseActivated();
    }

    @Override
    public boolean isUsbDebuggingEnabled() {
        return this.mdm.isUsbDebuggingEnabled();
    }

    @Override
    public void lockScreen() {
        this.mdm.lockScreen();
    }

    @Override
    public boolean multipleUsersAllowed() {
        return this.mdm.multipleUsersAllowed();
    }

    @Override
    public void openSoftUpdateView() {
        this.mdm.openSoftUpdateView();
    }

    @Override
    public boolean putFloatSettingsSystemValue(int p0, String p1, float p2) {
        return this.mdm.putFloatSettingsSystemValue(p0, p1, p2);
    }

    @Override
    public boolean putIntSettingsSystemValue(int p0, String p1, int p2) {
        return this.mdm.putIntSettingsSystemValue(p0, p1, p2);
    }

    @Override
    public boolean putLongSettingsSystemValue(int p0, String p1, long p2) {
        return this.mdm.putLongSettingsSystemValue(p0, p1, p2);
    }

    @Override
    public boolean putStringSettingsSystemValue(int p0, String p1, String p2) {
        return this.mdm.putStringSettingsSystemValue(p0, p1, p2);
    }

    @Override
    public TrafficInfo queryTrafficDetailBySummary(int p0, String p1, long p2, long p3) {
        return this.mdm.queryTrafficDetailBySummary(p0, p1, p2, p3);
    }

    @Override
    public TrafficInfo queryTrafficDetailByUid(int p0, String p1, long p2, long p3, int p4) {
        return this.mdm.queryTrafficDetailByUid(p0, p1, p2, p3, p4);
    }

    @Override
    public ParcelFileDescriptor readFileFromData(String p0) {
        return this.mdm.readFileFromData(p0);
    }

    @Override
    public void reboot() {
        this.mdm.reboot();
    }

    @Override
    public boolean removeAppAlwaysRunningList(List<String> p0) {
        return this.mdm.removeAppAlwaysRunningList(p0);
    }

    @Override
    public boolean removeAppAutoRunningList(List<String> p0) {
        return this.mdm.removeAppAutoRunningList(p0);
    }

    @Override
    public boolean removeDefaultLauncher(String p0, String p1) {
        return this.mdm.removeDefaultLauncher(p0, p1);
    }

    @Override
    public void removeDevicePassword() {
        this.mdm.removeDevicePassword();
    }

    @Override
    public boolean removeIgnoreFrequentRelaunchAppList(List<String> p0) {
        return this.mdm.removeIgnoreFrequentRelaunchAppList(p0);
    }

    @Override
    public boolean removeLockScreen() {
        return this.mdm.removeLockScreen();
    }

    @Override
    public boolean removePackagesFromNotificationWhiteList(List<String> p0) {
        return this.mdm.removePackagesFromNotificationWhiteList(p0);
    }

    @Override
    public boolean removeRuntimePermissionFixAppList(List<String> p0) {
        return this.mdm.removeRuntimePermissionFixAppList(p0);
    }

    @Override
    public boolean resetFactory(String p0) {
        return this.mdm.resetFactory(p0);
    }

    @Override
    public boolean resetLocalActivateState() {
        return this.mdm.resetLocalActivateState();
    }

    @Override
    public boolean resetNetworkSetting() {
        return this.mdm.resetNetworkSetting();
    }

    @Override
    public String runBugReport(String p0) {
        return this.mdm.runBugReport(p0);
    }

    @Override
    public boolean setApplicationComponentState(ComponentName p0, boolean p1) {
        return this.mdm.setApplicationComponentState(p0, p1);
    }

    @Override
    public void setApplicationState(String p0, boolean p1) {
        this.mdm.setApplicationState(p0, p1);
    }

    @Override
    public void setApplicationUninstalltionState(String p0, boolean p1) {
        this.mdm.setApplicationUninstalltionState(p0, p1);
    }

    @Override
    public boolean setAutomaticTime(boolean p0) {
        return this.mdm.setAutomaticTime(p0);
    }

    @Override
    public boolean setBixbyShortcutEnabled(boolean p0) {
        return this.mdm.setBixbyShortcutEnabled(p0);
    }

    @Override
    public void setBluetoothEnable(boolean p0) {
        this.mdm.setBluetoothEnable(p0);
    }

    @Override
    public void setBootingAnimation(String p0, String p1, String p2, long p3) {
        this.mdm.setBootingAnimation(p0, p1, p2, p3);
    }

    @Override
    public boolean setCameraShortcutEnabled(boolean p0) {
        return this.mdm.setCameraShortcutEnabled(p0);
    }

    @Override
    public boolean setCameraState(boolean p0) {
        return this.mdm.setCameraState(p0);
    }

    @Override
    public boolean setClipboardEnabled(boolean p0) {
        return this.mdm.setClipboardEnabled(p0);
    }

    @Override
    public boolean setDateTimeChangeEnabled(boolean p0) {
        return this.mdm.setDateTimeChangeEnabled(p0);
    }

    @Override
    public void setDefaultHome(String p0, String p1) {
        this.mdm.setDefaultHome(p0, p1);
    }

    @Override
    public boolean setDefaultLauncher(String p0, String p1) {
        return this.mdm.setDefaultLauncher(p0, p1);
    }

    @Override
    public boolean setDevelopHiddenState(boolean p0) {
        return this.mdm.setDevelopHiddenState(p0);
    }

    @Override
    public boolean setDropMenuHiddenState(boolean p0) {
        return this.mdm.setDropMenuHiddenState(p0);
    }

    @Override
    public boolean setEmergencyCallOnly(boolean p0) {
        return this.mdm.setEmergencyCallOnly(p0);
    }

    @Override
    public boolean setFileShareDisabled(boolean p0) {
        return this.mdm.setFileShareDisabled(p0);
    }

    @Override
    public boolean setInputMethod(String p0) {
        return this.mdm.setInputMethod(p0);
    }

    @Override
    public boolean setIptablesOption(boolean p0) {
        return this.mdm.setIptablesOption(p0);
    }

    @Override
    public boolean setKanbanEnabled(boolean p0) {
        return this.mdm.setKanbanEnabled(p0);
    }

    @Override
    public boolean setLockScreenItems(boolean p0) {
        return this.mdm.setLockScreenItems(p0);
    }

    @Override
    public boolean setMTPEnabled(boolean p0) {
        return this.mdm.setMTPEnabled(p0);
    }

    @Override
    public boolean setMobileDataState(boolean p0) {
        return this.mdm.setMobileDataState(p0);
    }

    @Override
    public boolean setNetworkSpeedState(boolean p0) {
        return this.mdm.setNetworkSpeedState(p0);
    }

    @Override
    public void setPowerSavingMode(int p0) {
        this.mdm.setPowerSavingMode(p0);
    }

    @Override
    public boolean setScreenCapture(boolean p0) {
        return this.mdm.setScreenCapture(p0);
    }

    @Override
    public boolean setSdCardState(boolean p0) {
        return this.mdm.setSdCardState(p0);
    }

    @Override
    public boolean setSettingEnabled(boolean p0) {
        return this.mdm.setSettingEnabled(p0);
    }

    @Override
    public boolean setSettingsHiddenState(boolean p0) {
        return this.mdm.setSettingsHiddenState(p0);
    }

    @Override
    public void setShuttingDownAnimation(String p0, String p1) {
        this.mdm.setShuttingDownAnimation(p0, p1);
    }

    @Override
    public boolean setSpenPointImageState(boolean p0) {
        return this.mdm.setSpenPointImageState(p0);
    }

    @Override
    public void setStatusBarButtonState(Map p0) {
        this.mdm.setStatusBarButtonState(p0);
    }

    @Override
    public boolean setStreamVolume(int p0, int p1, int p2) {
        return this.mdm.setStreamVolume(p0, p1, p2);
    }

    @Override
    public boolean setSwitchInputMethodEnabled(boolean p0) {
        return this.mdm.setSwitchInputMethodEnabled(p0);
    }

    @Override
    public boolean setSystemTime(long p0) {
        return this.mdm.setSystemTime(p0);
    }

    @Override
    public boolean setTaskBarEnabled(boolean p0) {
        return this.mdm.setTaskBarEnabled(p0);
    }

    @Override
    public boolean setTimeZone(String p0) {
        return this.mdm.setTimeZone(p0);
    }

    @Override
    public boolean setUsbDebuggingEnabled(boolean p0) {
        return this.mdm.setUsbDebuggingEnabled(p0);
    }

    @Override
    public boolean setWiFiState(boolean p0) {
        return this.mdm.setWiFiState(p0);
    }

    @Override
    public void shoutdown() {
        this.mdm.shoutdown();
    }

    @Override
    public boolean startGPS(boolean p0) {
        return this.mdm.startGPS(p0);
    }

    @Override
    public void startSoftUpdate(int p0, int p1) {
        this.mdm.startSoftUpdate(p0, p1);
    }

    @Override
    public boolean startTcpdump(String p0) {
        return this.mdm.startTcpdump(p0);
    }

    @Override
    public boolean stopApp(String p0) {
        return this.mdm.stopApp(p0);
    }

    @Override
    public boolean stopTcpdump() {
        return this.mdm.stopTcpdump();
    }

    @Override
    public boolean uninstallApplication(String p0) {
        return this.mdm.uninstallApplication(p0);
    }

    @Override
    public void unlockScreen() {
        this.mdm.unlockScreen();
    }

    @Override
    public boolean verifyDynamicCode(String p0, String p1, int p2) {
        return this.mdm.verifyDynamicCode(p0, p1, p2);
    }

    @Override
    public boolean verifyDynamicToken(String p0, int p1) {
        return this.mdm.verifyDynamicToken(p0, p1);
    }

    @Override
    public boolean wipeApplicationData(String p0) {
        return this.mdm.wipeApplicationData(p0);
    }

    @Override
    public boolean wipeRecentTasks() {
        return this.mdm.wipeRecentTasks();
    }
}
