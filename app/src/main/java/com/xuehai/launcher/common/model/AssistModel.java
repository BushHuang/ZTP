package com.xuehai.launcher.common.model;

import android.content.Context;
import com.xuehai.launcher.common.data.entity.AssistTaskResult;
import com.zaze.utils.ZCallback;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\u0018\u0010\u0007\u001a\u00020\u00032\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH&J\u001e\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\n2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&J\u001e\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\n2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&J\u0012\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\nH&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J \u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH&¨\u0006\u0014"}, d2 = {"Lcom/xuehai/launcher/common/model/AssistModel;", "", "bindAssistService", "", "context", "Landroid/content/Context;", "quitAssist", "requestAssist", "callback", "Lcom/zaze/utils/ZCallback;", "", "requestAssistTask", "assistId", "sendAssistHeart", "sendAssistMessage", "assistNotify", "unBindAssistService", "upAssistResult", "result", "Lcom/xuehai/launcher/common/data/entity/AssistTaskResult;", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface AssistModel {
    void bindAssistService(Context context);

    void quitAssist();

    void requestAssist(ZCallback<String> callback);

    void requestAssistTask(String assistId, ZCallback<String> callback);

    void sendAssistHeart(String assistId, ZCallback<String> callback);

    void sendAssistMessage(String assistNotify);

    void unBindAssistService(Context context);

    void upAssistResult(AssistTaskResult result, ZCallback<String> callback);
}
