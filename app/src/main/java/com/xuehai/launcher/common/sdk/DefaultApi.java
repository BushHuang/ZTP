package com.xuehai.launcher.common.sdk;

import android.app.KeyguardManager;
import android.content.ComponentName;
import android.os.IBinder;
import android.os.ParcelFileDescriptor;
import com.xh.xhcore.common.util.XHDeviceUtil;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.ext.XXPermissionsExtKt;
import com.xuehai.launcher.common.sdk.proxy.LocalMdmInterface;
import com.xuehai.launcher.common.util.SystemUtil;
import com.xuehai.launcher.component.MdmLog;
import com.xuehai.system.mdm.AppUsage;
import com.xuehai.system.mdm.AppUsage2;
import com.xuehai.system.mdm.NetworkStatsBean;
import com.xuehai.system.mdm.TrafficInfo;
import com.zaze.utils.DeviceUtil;
import com.zaze.utils.ZCommand;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010!\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0018\u0010\b\u001a\u00020\t2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\nH\u0016J\u0018\u0010\u000b\u001a\u00020\t2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\nH\u0016J8\u0010\f\u001a\u00020\t2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\n2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\n2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\nH\u0016J\u0018\u0010\u000f\u001a\u00020\t2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\nH\u0016J\u0018\u0010\u0010\u001a\u00020\t2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\nH\u0016J\u0018\u0010\u0011\u001a\u00020\t2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\nH\u0016J\u0018\u0010\u0012\u001a\u00020\t2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\nH\u0016J\u0012\u0010\u0013\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0018\u0010\u0014\u001a\u00020\t2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\nH\u0016J\u0018\u0010\u0015\u001a\u00020\t2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\nH\u0016J \u0010\u0016\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\tH\u0016J\u0010\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\tH\u0016J\u0018\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\tH\u0016J\u0010\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\tH\u0016J\u0010\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\tH\u0016J\u0010\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\tH\u0016J\u0010\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\tH\u0016J\"\u0010\u001f\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\nH\u0016J\n\u0010 \u001a\u0004\u0018\u00010!H\u0016J\b\u0010\"\u001a\u00020\tH\u0016J\b\u0010#\u001a\u00020\tH\u0016J\b\u0010$\u001a\u00020\u0004H\u0016J\b\u0010%\u001a\u00020\tH\u0016J\b\u0010&\u001a\u00020\tH\u0016J\b\u0010'\u001a\u00020\tH\u0016J\b\u0010(\u001a\u00020\u0004H\u0016J\u0010\u0010)\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\tH\u0016J\u0010\u0010*\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\tH\u0016J\u0010\u0010+\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\tH\u0016J\u0010\u0010,\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0017H\u0016J\u0012\u0010-\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010.\u001a\u00020\u0004H\u0016J\u0018\u0010/\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u0002002\u0006\u0010\r\u001a\u000200H\u0016J\u000e\u00101\u001a\b\u0012\u0004\u0012\u00020\u00070\nH\u0016J\u000e\u00102\u001a\b\u0012\u0004\u0012\u00020\u00070\nH\u0016J\u001e\u00103\u001a\b\u0012\u0004\u0012\u0002040\n2\u0006\u0010\u0006\u001a\u0002002\u0006\u0010\r\u001a\u000200H\u0016J\u001e\u00105\u001a\b\u0012\u0004\u0012\u0002060\n2\u0006\u0010\u0006\u001a\u0002002\u0006\u0010\r\u001a\u000200H\u0016J\u000e\u00107\u001a\b\u0012\u0004\u0012\u0002080\nH\u0016J\b\u00109\u001a\u00020\tH\u0016J\b\u0010:\u001a\u00020\u0007H\u0016J\u000e\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00070\nH\u0016J\b\u0010<\u001a\u00020\u0007H\u0016J\u001a\u0010=\u001a\u00020\u00172\u0006\u0010\u0006\u001a\u00020\u00172\b\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0016J\u001a\u0010>\u001a\u0002002\u0006\u0010\u0006\u001a\u00020\u00172\b\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0016J\u000e\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00070\nH\u0016J\b\u0010@\u001a\u00020\u0007H\u0016J\b\u0010A\u001a\u00020\u0007H\u0016J\u001a\u0010B\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00172\b\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010C\u001a\u00020\u0007H\u0016J\u001a\u0010D\u001a\u00020E2\u0006\u0010\u0006\u001a\u00020\u00172\b\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010F\u001a\u00020\t2\b\u0010G\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010H\u001a\u00020\t2\u0006\u0010G\u001a\u00020\u0007H\u0002J\b\u0010I\u001a\u00020\tH\u0016J\b\u0010J\u001a\u00020\tH\u0016J\b\u0010K\u001a\u00020\tH\u0016J\b\u0010L\u001a\u00020\tH\u0016J\b\u0010M\u001a\u00020\tH\u0016J\b\u0010N\u001a\u00020\tH\u0016J\b\u0010O\u001a\u00020\tH\u0016J\u0010\u0010P\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0017H\u0016J\b\u0010Q\u001a\u00020\tH\u0016J\b\u0010R\u001a\u00020\tH\u0016J\b\u0010S\u001a\u00020\tH\u0016J\b\u0010T\u001a\u00020\tH\u0016J\b\u0010U\u001a\u00020\tH\u0016J\b\u0010V\u001a\u00020\u0004H\u0016J\b\u0010W\u001a\u00020\tH\u0016J\b\u0010X\u001a\u00020\u0004H\u0016J\"\u0010Y\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00172\b\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000e\u001a\u00020EH\u0016J\"\u0010Z\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00172\b\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000e\u001a\u00020\u0017H\u0016J\"\u0010[\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00172\b\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000e\u001a\u000200H\u0016J$\u0010\\\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00172\b\u0010\r\u001a\u0004\u0018\u00010\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007H\u0016J,\u0010]\u001a\u0004\u0018\u00010^2\u0006\u0010\u0006\u001a\u00020\u00172\b\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000e\u001a\u0002002\u0006\u0010_\u001a\u000200H\u0016J4\u0010`\u001a\u0004\u0018\u00010^2\u0006\u0010\u0006\u001a\u00020\u00172\b\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000e\u001a\u0002002\u0006\u0010_\u001a\u0002002\u0006\u0010a\u001a\u00020\u0017H\u0016J\u0014\u0010b\u001a\u0004\u0018\u00010c2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010d\u001a\u00020\u0004H\u0016J\u0018\u0010e\u001a\u00020\t2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\nH\u0016J\u0018\u0010f\u001a\u00020\t2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\nH\u0016J\u001c\u0010g\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010h\u001a\u00020\u0004H\u0016J\u0018\u0010i\u001a\u00020\t2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\nH\u0016J\b\u0010j\u001a\u00020\tH\u0016J\u0018\u0010k\u001a\u00020\t2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\nH\u0016J\u0018\u0010l\u001a\u00020\t2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\nH\u0016J\u0012\u0010m\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010n\u001a\u00020\tH\u0016J\b\u0010o\u001a\u00020\tH\u0016J\u0012\u0010p\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u001a\u0010q\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010r2\u0006\u0010\r\u001a\u00020\tH\u0016J\u001a\u0010s\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\r\u001a\u00020\tH\u0016J\u001a\u0010t\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\r\u001a\u00020\tH\u0016J\u0010\u0010u\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\tH\u0016J\u0010\u0010v\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\tH\u0016J\u0010\u0010w\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\tH\u0016J.\u0010x\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010_\u001a\u000200H\u0016J\u0010\u0010y\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\tH\u0016J\u0010\u0010z\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\tH\u0016J\u0010\u0010{\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\tH\u0016J\u0010\u0010|\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\tH\u0016J\u001c\u0010}\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0016J\u001c\u0010~\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010\u007f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\tH\u0016J\u0011\u0010\u0080\u0001\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\tH\u0016J\u0011\u0010\u0081\u0001\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\tH\u0016J\u0011\u0010\u0082\u0001\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\tH\u0016J\u0013\u0010\u0083\u0001\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0011\u0010\u0084\u0001\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\tH\u0016J\u0011\u0010\u0085\u0001\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\tH\u0016J\u0011\u0010\u0086\u0001\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\tH\u0016J\u0011\u0010\u0087\u0001\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\tH\u0016J\u0012\u0010\u0088\u0001\u001a\u00020\t2\u0007\u0010\u0089\u0001\u001a\u00020\tH\u0016J\u0011\u0010\u008a\u0001\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\tH\u0016J\u0011\u0010\u008b\u0001\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0017H\u0016J\u0011\u0010\u008c\u0001\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\tH\u0016J\u0011\u0010\u008d\u0001\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\tH\u0016J\u0011\u0010\u008e\u0001\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\tH\u0016J\u0011\u0010\u008f\u0001\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\tH\u0016J\u001d\u0010\u0090\u0001\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0016J\u0011\u0010\u0091\u0001\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\tH\u0016J&\u0010\u0092\u0001\u001a\u00020\u00042\u001b\u0010\u0006\u001a\u0017\u0012\u0007\u0012\u0005\u0018\u00010\u0094\u0001\u0012\u0007\u0012\u0005\u0018\u00010\u0094\u0001\u0018\u00010\u0093\u0001H\u0016J!\u0010\u0095\u0001\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\u0017H\u0016J\u0011\u0010\u0096\u0001\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\tH\u0016J\u0011\u0010\u0097\u0001\u001a\u00020\t2\u0006\u0010\u0006\u001a\u000200H\u0016J\u0011\u0010\u0098\u0001\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\tH\u0016J\u0013\u0010\u0099\u0001\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0011\u0010\u009a\u0001\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\tH\u0016J\u0011\u0010\u009b\u0001\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\tH\u0016J\t\u0010\u009c\u0001\u001a\u00020\u0004H\u0016J\u0011\u0010\u009d\u0001\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\tH\u0016J\u0019\u0010\u009e\u0001\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\u0017H\u0016J\u0013\u0010\u009f\u0001\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0013\u0010 \u0001\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\t\u0010¡\u0001\u001a\u00020\tH\u0016J\u0014\u0010¢\u0001\u001a\u00020\t2\t\u0010£\u0001\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010¤\u0001\u001a\u00020\t2\u0007\u0010£\u0001\u001a\u00020\u0007H\u0002J\t\u0010¥\u0001\u001a\u00020\u0004H\u0016J%\u0010¦\u0001\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000e\u001a\u00020\u0017H\u0016J\u001b\u0010§\u0001\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\r\u001a\u00020\u0017H\u0016J\u0013\u0010¨\u0001\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\t\u0010©\u0001\u001a\u00020\tH\u0016¨\u0006ª\u0001"}, d2 = {"Lcom/xuehai/launcher/common/sdk/DefaultApi;", "Lcom/xuehai/launcher/common/sdk/proxy/LocalMdmInterface;", "()V", "activateFreeLicense", "", "activatePayLicense", "p0", "", "addAppAlwaysRunningList", "", "", "addAppAutoRunningList", "addAppDomainsRules", "p1", "p2", "addDomainsRules", "addFirewallAllowApps", "addFirewallDenyApps", "addIgnoreFrequentRelaunchAppList", "addPackageToBatteryOptimizationWhiteList", "addPackagesToNotificationWhiteList", "addRuntimePermissionFixAppList", "adjustStreamVolume", "", "allowFactoryReset", "allowFirmwareRecovery", "allowHardwareKey", "allowMultiWindowMode", "allowMultipleUsers", "allowOTAUpgrade", "allowSafeMode", "applyRuntimePermissions", "asBinder", "Landroid/os/IBinder;", "cleanAppDomainRules", "cleanFirewallApps", "clearBootingAnimation", "clearIgnoreFrequentRelaunchAppList", "clearPackagesFromNotificationList", "clearRuntimePermissionFixAppList", "clearShuttingDownAnimation", "controlAirplaneMode", "controlChangeHome", "controlEyeMode", "controlRingerMode", "controlSettingsTopLevelMenu", "deactivateDevice", "dumpAppUsageEventsSnapshot", "", "getAppAlwaysRunningList", "getAppAutoRunningList", "getAppUsage", "Lcom/xuehai/system/mdm/AppUsage;", "getAppUsageV2", "Lcom/xuehai/system/mdm/AppUsage2;", "getApplicationNetworkStats", "Lcom/xuehai/system/mdm/NetworkStatsBean;", "getAutomaticTime", "getDeviceMacAddress", "getIgnoreFrequentRelaunchAppList", "getImei", "getIntSettingsSystemValue", "getLongSettingsSystemValue", "getRuntimePermissionFixAppList", "getSerialNumber", "getSimSerialNumber", "getStringSettingsSystemValue", "getTopAppPackageName", "gettFloatSettingsSystemValue", "", "installApplication", "apkFilePath", "installByRoot", "isBluetoothEnabled", "isClipboardAllowed", "isDeviceAdminActivated", "isExternalStorageEnable", "isFactoryResetAllowed", "isFirmwareRecoveryAllowed", "isFreeLicenseActivated", "isHardwareKeyAllow", "isMTPAvailable", "isMdmSupport", "isOsVersionRemoteValid", "isPayLicenseActivated", "isUsbDebuggingEnabled", "lockScreen", "multipleUsersAllowed", "openSoftUpdateView", "putFloatSettingsSystemValue", "putIntSettingsSystemValue", "putLongSettingsSystemValue", "putStringSettingsSystemValue", "queryTrafficDetailBySummary", "Lcom/xuehai/system/mdm/TrafficInfo;", "p3", "queryTrafficDetailByUid", "p4", "readFileFromData", "Landroid/os/ParcelFileDescriptor;", "reboot", "removeAppAlwaysRunningList", "removeAppAutoRunningList", "removeDefaultLauncher", "removeDevicePassword", "removeIgnoreFrequentRelaunchAppList", "removeLockScreen", "removePackagesFromNotificationWhiteList", "removeRuntimePermissionFixAppList", "resetFactory", "resetLocalActivateState", "resetNetworkSetting", "runBugReport", "setApplicationComponentState", "Landroid/content/ComponentName;", "setApplicationState", "setApplicationUninstalltionState", "setAutomaticTime", "setBixbyShortcutEnabled", "setBluetoothEnable", "setBootingAnimation", "setCameraShortcutEnabled", "setCameraState", "setClipboardEnabled", "setDateTimeChangeEnabled", "setDefaultHome", "setDefaultLauncher", "setDevelopHiddenState", "setDropMenuHiddenState", "setEmergencyCallOnly", "setFileShareDisabled", "setInputMethod", "setIptablesOption", "setKanbanEnabled", "setLockScreenItems", "setMTPEnabled", "setMobileDataState", "enable", "setNetworkSpeedState", "setPowerSavingMode", "setScreenCapture", "setSdCardState", "setSettingEnabled", "setSettingsHiddenState", "setShuttingDownAnimation", "setSpenPointImageState", "setStatusBarButtonState", "", "", "setStreamVolume", "setSwitchInputMethodEnabled", "setSystemTime", "setTaskBarEnabled", "setTimeZone", "setUsbDebuggingEnabled", "setWiFiState", "shoutdown", "startGPS", "startSoftUpdate", "startTcpdump", "stopApp", "stopTcpdump", "uninstallApplication", "packageName", "uninstallByRoot", "unlockScreen", "verifyDynamicCode", "verifyDynamicToken", "wipeApplicationData", "wipeRecentTasks", "mdm-proxy_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DefaultApi implements LocalMdmInterface {
    private final boolean installByRoot(String apkFilePath) {
        MdmLog.i("[Lc]::", "开始静默安装 " + apkFilePath);
        if (ZCommand.execRootCmdForRes("pm install -r " + apkFilePath).isSuccess()) {
            MdmLog.i("[Lc]::", "静默安装成功!");
            return true;
        }
        MdmLog.i("[Lc]::", "静默安装失败!");
        return false;
    }

    private final boolean uninstallByRoot(String packageName) {
        MdmLog.i("[Lc]::", "开始静默卸载 " + packageName);
        if (ZCommand.execRootCmdForRes("pm uninstall " + packageName).isSuccess()) {
            MdmLog.i("[Lc]::", "静默卸载成功!");
            return true;
        }
        MdmLog.i("[Lc]::", "静默卸载失败!");
        return false;
    }

    @Override
    public void activateFreeLicense() {
    }

    @Override
    public void activatePayLicense(String p0) {
    }

    @Override
    public boolean addAppAlwaysRunningList(List<String> p0) {
        return false;
    }

    @Override
    public boolean addAppAutoRunningList(List<String> p0) {
        return false;
    }

    @Override
    public boolean addAppDomainsRules(List<String> p0, List<String> p1, List<String> p2) {
        return false;
    }

    @Override
    public boolean addDomainsRules(List<String> p0) {
        return false;
    }

    @Override
    public boolean addFirewallAllowApps(List<String> p0) {
        return false;
    }

    @Override
    public boolean addFirewallDenyApps(List<String> p0) {
        return false;
    }

    @Override
    public boolean addIgnoreFrequentRelaunchAppList(List<String> p0) {
        return false;
    }

    @Override
    public boolean addPackageToBatteryOptimizationWhiteList(String p0) {
        return false;
    }

    @Override
    public boolean addPackagesToNotificationWhiteList(List<String> p0) {
        return false;
    }

    @Override
    public boolean addRuntimePermissionFixAppList(List<String> p0) {
        return false;
    }

    @Override
    public boolean adjustStreamVolume(int p0, int p1, int p2) {
        return false;
    }

    @Override
    public boolean allowFactoryReset(boolean p0) {
        return false;
    }

    @Override
    public boolean allowFirmwareRecovery(boolean p0) {
        return false;
    }

    @Override
    public boolean allowHardwareKey(int p0, boolean p1) {
        return false;
    }

    @Override
    public boolean allowMultiWindowMode(boolean p0) {
        return false;
    }

    @Override
    public boolean allowMultipleUsers(boolean p0) {
        return false;
    }

    @Override
    public boolean allowOTAUpgrade(boolean p0) {
        return false;
    }

    @Override
    public boolean allowSafeMode(boolean p0) {
        return false;
    }

    @Override
    public boolean applyRuntimePermissions(String p0, List<String> p1) {
        return false;
    }

    @Override
    public IBinder asBinder() {
        return null;
    }

    @Override
    public boolean cleanAppDomainRules() {
        return false;
    }

    @Override
    public boolean cleanFirewallApps() {
        return false;
    }

    @Override
    public void clearBootingAnimation() {
    }

    @Override
    public boolean clearIgnoreFrequentRelaunchAppList() {
        return false;
    }

    @Override
    public boolean clearPackagesFromNotificationList() {
        return false;
    }

    @Override
    public boolean clearRuntimePermissionFixAppList() {
        return false;
    }

    @Override
    public void clearShuttingDownAnimation() {
    }

    @Override
    public void controlAirplaneMode(boolean p0) {
    }

    @Override
    public void controlChangeHome(boolean p0) {
    }

    @Override
    public void controlEyeMode(boolean p0) {
    }

    @Override
    public void controlRingerMode(int p0) {
    }

    @Override
    public void controlSettingsTopLevelMenu(String p0) {
    }

    @Override
    public void deactivateDevice() {
    }

    @Override
    public void dumpAppUsageEventsSnapshot(long p0, long p1) {
    }

    @Override
    public List<String> getAppAlwaysRunningList() {
        return new ArrayList();
    }

    @Override
    public List<String> getAppAutoRunningList() {
        return new ArrayList();
    }

    @Override
    public List<AppUsage> getAppUsage(long p0, long p1) {
        return new ArrayList();
    }

    @Override
    public List<AppUsage2> getAppUsageV2(long p0, long p1) {
        return new ArrayList();
    }

    @Override
    public List<NetworkStatsBean> getApplicationNetworkStats() {
        return new ArrayList();
    }

    @Override
    public boolean getAutomaticTime() {
        return false;
    }

    @Override
    public String getDeviceMacAddress() throws SocketException {
        String wifiMacAddress = XHDeviceUtil.getWifiMacAddress();
        return wifiMacAddress == null ? "" : wifiMacAddress;
    }

    @Override
    public List<String> getIgnoreFrequentRelaunchAppList() {
        return new ArrayList();
    }

    @Override
    public String getImei() {
        String deviceId = DeviceUtil.getDeviceId(BaseApplication.INSTANCE.getInstance());
        return deviceId == null ? "" : deviceId;
    }

    @Override
    public int getIntSettingsSystemValue(int p0, String p1) {
        return 0;
    }

    @Override
    public long getLongSettingsSystemValue(int p0, String p1) {
        return 0L;
    }

    @Override
    public List<String> getRuntimePermissionFixAppList() {
        return new ArrayList();
    }

    @Override
    public String getSerialNumber() {
        try {
            String uuid = XHDeviceUtil.getUUID(BaseApplication.INSTANCE.getInstance());
            return uuid == null ? "" : uuid;
        } catch (Exception unused) {
            return "";
        }
    }

    @Override
    public String getSimSerialNumber() {
        return "";
    }

    @Override
    public String getStringSettingsSystemValue(int p0, String p1) {
        return "";
    }

    @Override
    public String getTopAppPackageName() {
        return "";
    }

    @Override
    public float gettFloatSettingsSystemValue(int p0, String p1) {
        return 0.0f;
    }

    @Override
    public boolean installApplication(final String apkFilePath) throws NoSuchMethodException, SecurityException {
        String str = apkFilePath;
        if (str == null || str.length() == 0) {
            return false;
        }
        final BaseApplication companion = BaseApplication.INSTANCE.getInstance();
        XXPermissionsExtKt.requestInstallPackagesPermission$default(companion, null, new Function0<Unit>() {
            {
                super(0);
            }

            @Override
            public Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            public final void invoke2() {
                SystemUtil.installApp(companion, apkFilePath);
            }
        }, 1, null);
        return false;
    }

    @Override
    public boolean isBluetoothEnabled() {
        return true;
    }

    @Override
    public boolean isClipboardAllowed() {
        return false;
    }

    @Override
    public boolean isDeviceAdminActivated() {
        return true;
    }

    @Override
    public boolean isExternalStorageEnable() {
        return true;
    }

    @Override
    public boolean isFactoryResetAllowed() {
        return true;
    }

    @Override
    public boolean isFirmwareRecoveryAllowed() {
        return true;
    }

    @Override
    public boolean isFreeLicenseActivated() {
        return true;
    }

    @Override
    public boolean isHardwareKeyAllow(int p0) {
        return false;
    }

    @Override
    public boolean isMTPAvailable() {
        return true;
    }

    @Override
    public boolean isMdmSupport() {
        return false;
    }

    @Override
    public boolean isOsVersionRemoteValid() {
        return false;
    }

    @Override
    public boolean isPayLicenseActivated() {
        return true;
    }

    @Override
    public boolean isUsbDebuggingEnabled() {
        return true;
    }

    @Override
    public void lockScreen() {
    }

    @Override
    public boolean multipleUsersAllowed() {
        return true;
    }

    @Override
    public void openSoftUpdateView() {
    }

    @Override
    public boolean putFloatSettingsSystemValue(int p0, String p1, float p2) {
        return false;
    }

    @Override
    public boolean putIntSettingsSystemValue(int p0, String p1, int p2) {
        return false;
    }

    @Override
    public boolean putLongSettingsSystemValue(int p0, String p1, long p2) {
        return false;
    }

    @Override
    public boolean putStringSettingsSystemValue(int p0, String p1, String p2) {
        return false;
    }

    @Override
    public TrafficInfo queryTrafficDetailBySummary(int p0, String p1, long p2, long p3) {
        return null;
    }

    @Override
    public TrafficInfo queryTrafficDetailByUid(int p0, String p1, long p2, long p3, int p4) {
        return null;
    }

    @Override
    public ParcelFileDescriptor readFileFromData(String p0) {
        return null;
    }

    @Override
    public void reboot() {
    }

    @Override
    public boolean removeAppAlwaysRunningList(List<String> p0) {
        return false;
    }

    @Override
    public boolean removeAppAutoRunningList(List<String> p0) {
        return false;
    }

    @Override
    public boolean removeDefaultLauncher(String p0, String p1) {
        return false;
    }

    @Override
    public void removeDevicePassword() {
    }

    @Override
    public boolean removeIgnoreFrequentRelaunchAppList(List<String> p0) {
        return false;
    }

    @Override
    public boolean removeLockScreen() {
        return false;
    }

    @Override
    public boolean removePackagesFromNotificationWhiteList(List<String> p0) {
        return false;
    }

    @Override
    public boolean removeRuntimePermissionFixAppList(List<String> p0) {
        return false;
    }

    @Override
    public boolean resetFactory(String p0) {
        return false;
    }

    @Override
    public boolean resetLocalActivateState() {
        return false;
    }

    @Override
    public boolean resetNetworkSetting() {
        return false;
    }

    @Override
    public String runBugReport(String p0) {
        return "";
    }

    @Override
    public boolean setApplicationComponentState(ComponentName p0, boolean p1) {
        return false;
    }

    @Override
    public void setApplicationState(String p0, boolean p1) {
    }

    @Override
    public void setApplicationUninstalltionState(String p0, boolean p1) {
    }

    @Override
    public boolean setAutomaticTime(boolean p0) {
        return false;
    }

    @Override
    public boolean setBixbyShortcutEnabled(boolean p0) {
        return false;
    }

    @Override
    public void setBluetoothEnable(boolean p0) {
    }

    @Override
    public void setBootingAnimation(String p0, String p1, String p2, long p3) {
    }

    @Override
    public boolean setCameraShortcutEnabled(boolean p0) {
        return false;
    }

    @Override
    public boolean setCameraState(boolean p0) {
        return false;
    }

    @Override
    public boolean setClipboardEnabled(boolean p0) {
        return false;
    }

    @Override
    public boolean setDateTimeChangeEnabled(boolean p0) {
        return false;
    }

    @Override
    public void setDefaultHome(String p0, String p1) {
    }

    @Override
    public boolean setDefaultLauncher(String p0, String p1) {
        return false;
    }

    @Override
    public boolean setDevelopHiddenState(boolean p0) {
        return false;
    }

    @Override
    public boolean setDropMenuHiddenState(boolean p0) {
        return false;
    }

    @Override
    public boolean setEmergencyCallOnly(boolean p0) {
        return false;
    }

    @Override
    public boolean setFileShareDisabled(boolean p0) {
        return true;
    }

    @Override
    public boolean setInputMethod(String p0) {
        return false;
    }

    @Override
    public boolean setIptablesOption(boolean p0) {
        return false;
    }

    @Override
    public boolean setKanbanEnabled(boolean p0) {
        return false;
    }

    @Override
    public boolean setLockScreenItems(boolean p0) {
        return false;
    }

    @Override
    public boolean setMTPEnabled(boolean p0) {
        return false;
    }

    @Override
    public boolean setMobileDataState(boolean enable) {
        return false;
    }

    @Override
    public boolean setNetworkSpeedState(boolean p0) {
        return false;
    }

    @Override
    public void setPowerSavingMode(int p0) {
    }

    @Override
    public boolean setScreenCapture(boolean p0) {
        return false;
    }

    @Override
    public boolean setSdCardState(boolean p0) {
        return false;
    }

    @Override
    public boolean setSettingEnabled(boolean p0) {
        return false;
    }

    @Override
    public boolean setSettingsHiddenState(boolean p0) {
        return false;
    }

    @Override
    public void setShuttingDownAnimation(String p0, String p1) {
    }

    @Override
    public boolean setSpenPointImageState(boolean p0) {
        return false;
    }

    @Override
    public void setStatusBarButtonState(Map<Object, Object> p0) {
    }

    @Override
    public boolean setStreamVolume(int p0, int p1, int p2) {
        return false;
    }

    @Override
    public boolean setSwitchInputMethodEnabled(boolean p0) {
        return false;
    }

    @Override
    public boolean setSystemTime(long p0) {
        return false;
    }

    @Override
    public boolean setTaskBarEnabled(boolean p0) {
        return false;
    }

    @Override
    public boolean setTimeZone(String p0) {
        return false;
    }

    @Override
    public boolean setUsbDebuggingEnabled(boolean p0) {
        return false;
    }

    @Override
    public boolean setWiFiState(boolean p0) {
        return false;
    }

    @Override
    public void shoutdown() {
    }

    @Override
    public boolean startGPS(boolean p0) {
        return false;
    }

    @Override
    public void startSoftUpdate(int p0, int p1) {
    }

    @Override
    public boolean startTcpdump(String p0) {
        return false;
    }

    @Override
    public boolean stopApp(String p0) {
        return false;
    }

    @Override
    public boolean stopTcpdump() {
        return false;
    }

    @Override
    public boolean uninstallApplication(String packageName) {
        String str = packageName;
        if (str == null || str.length() == 0) {
            return false;
        }
        if (ZCommand.isRoot() && uninstallByRoot(packageName)) {
            return true;
        }
        SystemUtil.uninstallApp(packageName);
        return false;
    }

    @Override
    public void unlockScreen() {
        try {
            Object systemService = BaseApplication.INSTANCE.getInstance().getSystemService("keyguard");
            if (systemService == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.app.KeyguardManager");
            }
            ((KeyguardManager) systemService).newKeyguardLock("unLock").disableKeyguard();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override
    public boolean verifyDynamicCode(String p0, String p1, int p2) {
        return true;
    }

    @Override
    public boolean verifyDynamicToken(String p0, int p1) {
        return false;
    }

    @Override
    public boolean wipeApplicationData(String p0) {
        return false;
    }

    @Override
    public boolean wipeRecentTasks() {
        return false;
    }
}
