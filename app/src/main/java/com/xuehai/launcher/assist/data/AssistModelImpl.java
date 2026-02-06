package com.xuehai.launcher.assist.data;

import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import android.text.TextUtils;
import com.xuehai.launcher.assist.AssistInstruction;
import com.xuehai.launcher.assist.AssistManager;
import com.xuehai.launcher.assist.AssistNotify;
import com.xuehai.launcher.assist.AssistService;
import com.xuehai.launcher.assist.antlr.MyVisitor;
import com.xuehai.launcher.assist.antlr.ZAZELexer;
import com.xuehai.launcher.assist.antlr.ZAZEParser;
import com.xuehai.launcher.assist.data.AssistDataSource;
import com.xuehai.launcher.common.base.XhApplication;
import com.xuehai.launcher.common.data.entity.AssistTaskResult;
import com.xuehai.launcher.common.model.AssistModel;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.data.cache.SessionData;
import com.zaze.utils.JsonUtil;
import com.zaze.utils.ZCallback;
import com.zaze.utils.ZStringUtil;
import com.zaze.utils.task.Task;
import com.zaze.utils.task.TaskAsyncAuto;
import com.zaze.utils.task.TaskEntity;
import java.util.concurrent.CountDownLatch;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class AssistModelImpl implements AssistModel {
    private static final TaskAsyncAuto assistTask = Task.create("request_assist_task").executeOnAsyncAuto();
    private final AssistDataSource.Remote remoteDataSource = new AssistRemoteDataSource();

    @Override
    public void bindAssistService(Context context) {
        AssistManager.bindAssist(context, null);
    }

    @Override
    public void quitAssist() {
        XhApplication xhApplication = XhApplication.getInstance();
        Intent intent = new Intent(xhApplication, (Class<?>) AssistService.class);
        intent.putExtra("immediate", true);
        intent.setAction("QUIT");
        xhApplication.startService(intent);
    }

    @Override
    public void requestAssist(final ZCallback<String> zCallback) {
        this.remoteDataSource.requestAssist(new ZCallback<String>() {
            @Override
            public void onCompleted() {
            }

            @Override
            public void onError(int i, String str) {
                super.onError(i, str);
                ZCallback zCallback2 = zCallback;
                if (zCallback2 != null) {
                    zCallback2.onError(i, str);
                }
            }

            @Override
            public void onNext(String str) throws RemoteException {
                if (TextUtils.isEmpty(str)) {
                    ZCallback zCallback2 = zCallback;
                    if (zCallback2 != null) {
                        zCallback2.onError(-1, "后台尚未发起远程协助，请先联系学海老师");
                        return;
                    }
                    return;
                }
                try {
                    AssistModelImpl.this.sendAssistMessage(JsonUtil.objToJson(AssistNotify.parseJsonObject(new JSONObject(str))));
                    if (zCallback != null) {
                        zCallback.onNext(str);
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                    ZCallback zCallback3 = zCallback;
                    if (zCallback3 != null) {
                        zCallback3.onError(-1, "数据解析错误");
                    }
                }
            }
        });
    }

    @Override
    public void requestAssistTask(final String str, final ZCallback<String> zCallback) {
        if (assistTask.isIdle()) {
            MyLog.d("[Lc]::Assist", "请求获取协助具体任务 : " + str);
            this.remoteDataSource.requestAssistTask(str, new ZCallback<String>() {
                @Override
                public void onCompleted() {
                    zCallback.onCompleted();
                }

                @Override
                public void onError(int i, String str2) {
                    MyLog.w("[Lc]::Assist", str2 + " : " + i);
                    zCallback.onError(i, str2);
                }

                @Override
                public void onNext(String str2) {
                    zCallback.onNext(str2);
                }

                @Override
                public String preNext(String str2) throws JSONException {
                    if (!TextUtils.isEmpty(str2)) {
                        try {
                            MyLog.d("[Lc]::Assist", "获取协助任务 : " + str2);
                            JSONArray jSONArray = new JSONArray(str2);
                            int length = jSONArray.length();
                            for (int i = 0; i < length; i++) {
                                JSONObject jSONObject = jSONArray.getJSONObject(i);
                                AssistInstruction assistInstruction = new AssistInstruction();
                                assistInstruction.setAssistId(str);
                                assistInstruction.setTaskId(jSONObject.optString("id", ""));
                                assistInstruction.setInstruction(jSONObject.optString("instruction", ""));
                                assistInstruction.setStep(jSONObject.optInt("step", 1));
                                assistInstruction.setUserId(SessionData.getUserId());
                                assistInstruction.setDeviceId(XhApplication.getInstance().getDeviceId());
                                TaskEntity taskEntity = new TaskEntity(ZStringUtil.format("%s_%s", str, Integer.valueOf(assistInstruction.getStep()))) {
                                    @Override
                                    public void onExecute(TaskEntity taskEntity2) throws Exception {
                                        AssistInstruction assistInstruction2 = (AssistInstruction) JsonUtil.parseJson(taskEntity2.getJsonData(), AssistInstruction.class);
                                        if (assistInstruction2 != null) {
                                            String taskId = assistInstruction2.getTaskId();
                                            String instruction = assistInstruction2.getInstruction();
                                            if (TextUtils.isEmpty(instruction)) {
                                                return;
                                            }
                                            MyLog.i("[Lc]::Assist", "执行协助任务 : " + instruction);
                                            AssistTaskResult assistTaskResult = (AssistTaskResult) new MyVisitor(assistInstruction2).visit(new ZAZEParser(new CommonTokenStream(new ZAZELexer(CharStreams.fromString(instruction, "utf-8")))).prog());
                                            assistTaskResult.setTaskId(taskId);
                                            assistTaskResult.setAssistanceId(assistInstruction2.getAssistId());
                                            final CountDownLatch countDownLatch = new CountDownLatch(1);
                                            AssistModelImpl.this.upAssistResult(assistTaskResult, new ZCallback<String>() {
                                                @Override
                                                public void onCompleted() {
                                                    countDownLatch.countDown();
                                                }

                                                @Override
                                                public void onNext(String str3) {
                                                }
                                            });
                                            countDownLatch.await();
                                        }
                                    }
                                };
                                taskEntity.setJsonData(JsonUtil.objToJson(assistInstruction));
                                AssistModelImpl.assistTask.push(taskEntity);
                            }
                            AssistModelImpl.assistTask.execute();
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                    return (String) super.preNext((AnonymousClass2) str2);
                }
            });
        }
    }

    @Override
    public void sendAssistHeart(String str, ZCallback<String> zCallback) {
        MyLog.d("[Lc]::Assist", "发送心跳 : " + str);
        this.remoteDataSource.sendAssistHeart(str, zCallback);
    }

    @Override
    public void sendAssistMessage(String str) throws RemoteException {
        AssistManager.sendAssistMessage(str);
    }

    @Override
    public void unBindAssistService(Context context) {
        AssistManager.unBindAssist(context);
    }

    @Override
    public void upAssistResult(AssistTaskResult assistTaskResult, ZCallback<String> zCallback) {
        if (assistTaskResult == null) {
            if (zCallback != null) {
                zCallback.onError(-1, "result is null");
                zCallback.onCompleted();
                return;
            }
            return;
        }
        MyLog.d("[Lc]::Assist", "上传协助信息 : " + assistTaskResult.getAssistanceId());
        this.remoteDataSource.upAssistResult(assistTaskResult, zCallback);
    }
}
