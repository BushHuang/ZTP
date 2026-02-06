package com.xuehai.launcher.assist.data;

import com.xuehai.launcher.common.data.entity.AssistTaskResult;
import com.zaze.utils.ZCallback;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/xuehai/launcher/assist/data/AssistDataSource;", "", "Local", "Remote", "module-assist_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface AssistDataSource {

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/xuehai/launcher/assist/data/AssistDataSource$Local;", "", "module-assist_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface Local {
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H&J\u001e\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00062\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u001e\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00062\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J \u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H&¨\u0006\r"}, d2 = {"Lcom/xuehai/launcher/assist/data/AssistDataSource$Remote;", "", "requestAssist", "", "callback", "Lcom/zaze/utils/ZCallback;", "", "requestAssistTask", "assistId", "sendAssistHeart", "upAssistResult", "result", "Lcom/xuehai/launcher/common/data/entity/AssistTaskResult;", "module-assist_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface Remote {
        void requestAssist(ZCallback<String> callback);

        void requestAssistTask(String assistId, ZCallback<String> callback);

        void sendAssistHeart(String assistId, ZCallback<String> callback);

        void upAssistResult(AssistTaskResult result, ZCallback<String> callback);
    }
}
