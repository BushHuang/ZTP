package com.xuehai.launcher.compat.crack;

import com.xuehai.launcher.component.MyLog;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J)\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\b\u0012\u00060\u000bj\u0002`\f0\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u000e¢\u0006\u0002\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/xuehai/launcher/compat/crack/ExecUtil;", "", "()V", "SUCCESS", "", "getSUCCESS", "()I", "TAG", "", "exec", "Lkotlin/Pair;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "commands", "", "([Ljava/lang/String;)Lkotlin/Pair;", "mdm-business_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ExecUtil {
    public static final ExecUtil INSTANCE = new ExecUtil();
    private static final int SUCCESS = 0;
    private static final String TAG = "ExecUtil";

    private ExecUtil() {
    }

    public final Pair<Integer, StringBuilder> exec(String[] commands) throws Throwable {
        Process processExec;
        Intrinsics.checkNotNullParameter(commands, "commands");
        StringBuilder sb = new StringBuilder();
        Object objValueOf = null;
        int iWaitFor = -1;
        try {
            try {
                processExec = Runtime.getRuntime().exec(commands[0]);
                try {
                    DataOutputStream dataOutputStream = new DataOutputStream(processExec.getOutputStream());
                    try {
                        int length = commands.length;
                        for (int i = 0; i < length; i++) {
                            String str = commands[i];
                            if (i != 0) {
                                if ((str.length() > 0) && (!StringsKt.isBlank(str))) {
                                    byte[] bytes = str.getBytes(Charsets.UTF_8);
                                    Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                                    dataOutputStream.write(bytes);
                                    dataOutputStream.writeBytes("\n");
                                }
                            }
                        }
                        dataOutputStream.writeBytes("exit\n");
                        dataOutputStream.flush();
                        iWaitFor = processExec.waitFor();
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(iWaitFor == SUCCESS ? processExec.getInputStream() : processExec.getErrorStream()));
                        for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                            sb.append(line + '\n');
                        }
                        try {
                            dataOutputStream.close();
                        } catch (Exception unused) {
                        }
                    } catch (Exception e) {
                        e = e;
                        objValueOf = dataOutputStream;
                        MyLog.e("ExecUtil", "exec error", e);
                        try {
                            DataOutputStream dataOutputStream2 = (DataOutputStream) objValueOf;
                            if (dataOutputStream2 != null) {
                                dataOutputStream2.close();
                            }
                        } catch (Exception unused2) {
                        }
                        if (processExec != null) {
                        }
                        objValueOf = Integer.valueOf(iWaitFor);
                        return new Pair<>(objValueOf, sb);
                    } catch (Throwable th) {
                        th = th;
                        objValueOf = dataOutputStream;
                        try {
                            DataOutputStream dataOutputStream3 = (DataOutputStream) objValueOf;
                            if (dataOutputStream3 != null) {
                                dataOutputStream3.close();
                            }
                        } catch (Exception unused3) {
                        }
                        if (processExec == null) {
                            throw th;
                        }
                        processExec.destroy();
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Exception e3) {
                e = e3;
                processExec = null;
            } catch (Throwable th2) {
                th = th2;
                processExec = null;
            }
            if (processExec != null) {
                processExec.destroy();
            }
            objValueOf = Integer.valueOf(iWaitFor);
            return new Pair<>(objValueOf, sb);
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final int getSUCCESS() {
        return SUCCESS;
    }
}
