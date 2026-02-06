package com.xh.module.taskrewardstu.flutter.channel;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.xh.module.taskrewardstu.event.OpenAiClassRoomEvent;
import com.xh.module.taskrewardstu.manager.TaskRewardAppJumpManager;
import com.xh.module.taskrewardstu.modules.RouterManager;
import com.xh.module.taskrewardstu.modules.taskwards.Dialogs;
import com.xh.response.libcommon.extension.ToastExtendKt;
import com.xh.response.libcommon.utils.EventBusUtil;
import com.xh.xhcore.common.http.strategy.LogUtils;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 $2\u00020\u00012\u00020\u0002:\u0001$B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J8\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0012H\u0002J\u0010\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u000bH\u0002J\u001c\u0010\u0016\u001a\u00020\t2\b\b\u0001\u0010\r\u001a\u00020\u000e2\b\b\u0001\u0010\u000f\u001a\u00020\u0010H\u0016J&\u0010\u0017\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002J[\u0010\u0017\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002¢\u0006\u0002\u0010 J \u0010!\u001a\u00020\t*\u00020\u00102\b\u0010\"\u001a\u0004\u0018\u00010#2\b\b\u0001\u0010\r\u001a\u00020\u000eH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/xh/module/taskrewardstu/flutter/channel/PlanMethodChannel;", "Lio/flutter/plugin/common/MethodChannel;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "context", "Landroid/content/Context;", "messenger", "Lio/flutter/plugin/common/BinaryMessenger;", "(Landroid/content/Context;Lio/flutter/plugin/common/BinaryMessenger;)V", "checkAndLaunchApp", "", "packageName", "", "defAppName", "call", "Lio/flutter/plugin/common/MethodCall;", "result", "Lio/flutter/plugin/common/MethodChannel$Result;", "buildIntent", "Lkotlin/Function0;", "Landroid/content/Intent;", "log", "msg", "onMethodCall", "openCoreRead", "userId", "", "bookId", "studyPlanId", "subStudyPlanId", "electronic", "", "todayFirst", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;ZLio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "successWithLog", "obj", "", "Companion", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PlanMethodChannel extends MethodChannel implements MethodChannel.MethodCallHandler {
    private static final String TAG = "PlanMethodChannel";
    private final Context context;

    public PlanMethodChannel(Context context, BinaryMessenger binaryMessenger) {
        super(binaryMessenger, "com.xh.flutter/plan");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(binaryMessenger, "messenger");
        this.context = context;
        setMethodCallHandler(this);
    }

    private final void checkAndLaunchApp(String packageName, String defAppName, final MethodCall call, final MethodChannel.Result result, final Function0<? extends Intent> buildIntent) {
        TaskRewardAppJumpManager.INSTANCE.get().checkAndLaunchApp(this.context, packageName, defAppName, new Function1<String, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            public final void invoke2(String str) {
                Intrinsics.checkNotNullParameter(str, "it");
                Intent intentInvoke = buildIntent.invoke();
                if (intentInvoke != null) {
                    this.context.startActivity(intentInvoke);
                }
                this.successWithLog(result, true, call);
            }
        }, new Function2<String, String, Unit>() {
            {
                super(2);
            }

            @Override
            public Unit invoke(String str, String str2) {
                invoke2(str, str2);
                return Unit.INSTANCE;
            }

            public final void invoke2(String str, String str2) {
                Object objM1512constructorimpl;
                Intrinsics.checkNotNullParameter(str, "$noName_0");
                Intrinsics.checkNotNullParameter(str2, "msg");
                PlanMethodChannel planMethodChannel = PlanMethodChannel.this;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Dialogs.showLaunchAppErrorDialog(planMethodChannel.context, str2);
                    objM1512constructorimpl = Result.m1512constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m1515exceptionOrNullimpl(objM1512constructorimpl) != null) {
                    ToastExtendKt.toast$default(str2, false, 1, (Object) null);
                }
                PlanMethodChannel.this.successWithLog(result, false, call);
            }
        });
    }

    private final void log(String msg) {
        LogUtils.Companion.i$default(LogUtils.INSTANCE, "PlanMethodChannel", msg, null, 4, null);
    }

    private final void openCoreRead(MethodCall call, MethodChannel.Result result, Function0<? extends Intent> buildIntent) {
        checkAndLaunchApp("com.xh.coreread", "核心阅读", call, result, buildIntent);
    }

    private final void openCoreRead(final Long userId, final String bookId, final String studyPlanId, final String subStudyPlanId, final Boolean electronic, final boolean todayFirst, MethodCall call, MethodChannel.Result result) {
        openCoreRead(call, result, new Function0<Intent>() {
            {
                super(0);
            }

            @Override
            public final Intent invoke() {
                StringBuilder sb = new StringBuilder();
                sb.append("read://com.xh.coreread/register?bookId=");
                sb.append((Object) bookId);
                sb.append("&studyPlanId=");
                sb.append((Object) studyPlanId);
                sb.append("&subStudyPlanId=");
                sb.append((Object) subStudyPlanId);
                sb.append("&todayFirst=");
                sb.append(todayFirst);
                sb.append("&userId=");
                sb.append(userId);
                Boolean bool = electronic;
                sb.append(bool != null ? Intrinsics.stringPlus("&electronic=", bool) : "");
                String string = sb.toString();
                this.log(string);
                return new Intent("android.intent.action.VIEW", Uri.parse(string));
            }
        });
    }

    private final void successWithLog(MethodChannel.Result result, Object obj, MethodCall methodCall) {
        log("onMethodCall return ->method(" + ((Object) methodCall.method) + ") success(" + obj + ')');
        result.success(obj);
    }

    @Override
    public void onMethodCall(MethodCall call, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        log("onMethodCall->(method:" + ((Object) call.method) + ",arguments=" + call.arguments + ')');
        String str = call.method;
        if (str != null) {
            switch (str.hashCode()) {
                case -2060609855:
                    if (str.equals("toWriteBookReport")) {
                        final String strValueOf = String.valueOf(call.argument("bookId"));
                        final String str2 = (String) call.argument("studyPlanId");
                        final String str3 = (String) call.argument("subStudyPlanId");
                        final Long lValueOf = ((Integer) call.argument("userId")) != null ? Long.valueOf(r0.intValue()) : null;
                        openCoreRead(call, result, new Function0<Intent>() {
                            {
                                super(0);
                            }

                            @Override
                            public final Intent invoke() {
                                String str4 = "book_report://com.xh.coreread/collate?bookId=" + strValueOf + "&studyPlanId=" + ((Object) str2) + "&subStudyPlanId=" + ((Object) str3) + "&userId=" + lValueOf;
                                this.log(str4);
                                return new Intent("android.intent.action.VIEW", Uri.parse(str4));
                            }
                        });
                        break;
                    }
                    break;
                case -1881272946:
                    if (str.equals("toHxReader")) {
                        Boolean bool = (Boolean) call.argument("electronic");
                        boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
                        openCoreRead(((Integer) call.argument("userId")) == null ? null : Long.valueOf(r0.intValue()), String.valueOf(call.argument("bookId")), (String) call.argument("studyPlanId"), (String) call.argument("subStudyPlanId"), Boolean.valueOf(zBooleanValue), false, call, result);
                        break;
                    }
                    break;
                case -1241554848:
                    if (str.equals("goChat")) {
                        checkAndLaunchApp("com.xh.arespunc", "响应", call, result, new Function0<Intent>() {
                            {
                                super(0);
                            }

                            @Override
                            public final Intent invoke() {
                                PlanMethodChannel.this.log("arespunc://com.xh.arespunc?guideType=true");
                                return new Intent("android.intent.action.VIEW", Uri.parse("arespunc://com.xh.arespunc?guideType=true"));
                            }
                        });
                        break;
                    }
                    break;
                case -659527499:
                    if (str.equals("launchQualityApp")) {
                        final String strValueOf2 = String.valueOf(call.argument("qualityId"));
                        Integer num = (Integer) call.argument("qualityType");
                        if (num != null) {
                            num.intValue();
                        }
                        Integer num2 = (Integer) call.argument("createFrom");
                        final int iIntValue = num2 == null ? 2 : num2.intValue();
                        Long l = (Long) call.argument("datetime");
                        final long jCurrentTimeMillis = l == null ? System.currentTimeMillis() : l.longValue();
                        checkAndLaunchApp("com.xh.basicliteracy", "基础素养", call, result, new Function0<Intent>() {
                            {
                                super(0);
                            }

                            @Override
                            public final Intent invoke() {
                                String str4 = "bl://com.xh.basicliteracy/gwt?qualityId=" + strValueOf2 + "&createFrom=" + iIntValue + "&datetime=" + jCurrentTimeMillis;
                                this.log(str4);
                                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str4));
                                intent.setFlags(268435456);
                                return intent;
                            }
                        });
                        break;
                    }
                    break;
                case -285410776:
                    if (str.equals("toTodayClock")) {
                        String strValueOf3 = String.valueOf(call.argument("bookId"));
                        String str4 = (String) call.argument("studyPlanId");
                        String str5 = (String) call.argument("subStudyPlanId");
                        Long lValueOf2 = ((Integer) call.argument("userId")) == null ? null : Long.valueOf(r0.intValue());
                        Boolean bool2 = (Boolean) call.argument("isFirst");
                        openCoreRead(lValueOf2, strValueOf3, str4, str5, null, bool2 == null ? false : bool2.booleanValue(), call, result);
                        break;
                    }
                    break;
                case 862716336:
                    if (str.equals("toTakePhoto")) {
                        openCoreRead(((Integer) call.argument("userId")) == null ? null : Long.valueOf(r0.intValue()), String.valueOf(call.argument("bookId")), (String) call.argument("studyPlanId"), (String) call.argument("subStudyPlanId"), null, false, call, result);
                        break;
                    }
                    break;
                case 1026458201:
                    if (str.equals("openWebPage")) {
                        String str6 = (String) call.argument("url");
                        String str7 = str6;
                        if (!(str7 == null || str7.length() == 0)) {
                            RouterManager.INSTANCE.openStudyPlanWeb(str6);
                            successWithLog(result, true, call);
                            break;
                        } else {
                            ToastExtendKt.toast$default("打开地址不能为空", false, 1, (Object) null);
                            successWithLog(result, false, call);
                            break;
                        }
                    }
                    break;
                case 1464176080:
                    if (str.equals("toAIClassRoom")) {
                        String str8 = (String) call.argument("classId");
                        String str9 = str8;
                        if (!(str9 == null || str9.length() == 0)) {
                            EventBusUtil.send(new OpenAiClassRoomEvent(str8));
                            successWithLog(result, true, call);
                            break;
                        } else {
                            ToastExtendKt.toast$default("课堂id不能为空", false, 1, (Object) null);
                            successWithLog(result, false, call);
                            break;
                        }
                    }
                    break;
                case 2067272455:
                    if (str.equals("showLog")) {
                        Object obj = call.arguments;
                        log(Intrinsics.stringPlus("showLog->", obj != null ? obj.toString() : null));
                        break;
                    }
                    break;
                case 2128686063:
                    if (str.equals("openDailyCommendUrl")) {
                        String str10 = (String) call.argument("path");
                        String str11 = (String) call.argument("id");
                        String str12 = str10;
                        if (!(str12 == null || str12.length() == 0)) {
                            RouterManager.INSTANCE.openDailyRecommendLinkDetail(str10, str11);
                            break;
                        }
                    }
                    break;
            }
        }
    }
}
