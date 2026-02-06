package com.xuehai.launcher.user.data;

import com.xuehai.launcher.common.download.DownloadCallback;
import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.data.entity.SignatureInfo;
import com.xuehai.launcher.db.room.entities.Counting;
import com.zaze.utils.ZCallback;
import io.reactivex.Observable;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/xuehai/launcher/user/data/SignatureDataSource;", "", "Local", "Remote", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface SignatureDataSource {

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0007H&J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0005H&J\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0005H&¨\u0006\u0012"}, d2 = {"Lcom/xuehai/launcher/user/data/SignatureDataSource$Local;", "", "getSignIgnoreCount", "Lcom/xuehai/launcher/db/room/entities/Counting;", "getSignIgnoreTipDate", "", "getSignatureStatus", "Lcom/xuehai/launcher/data/entity/SignatureInfo$SignatureStatus;", "saveSignatureInfo", "", "signatureInfo", "Lcom/xuehai/launcher/data/entity/SignatureInfo;", "saveSignatureStatus", "signatureStatus", "updateSignIgnoreCount", "count", "updateSignIgnoreTipDate", "timeMillis", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface Local {
        Counting getSignIgnoreCount();

        long getSignIgnoreTipDate();

        SignatureInfo.SignatureStatus getSignatureStatus();

        void saveSignatureInfo(SignatureInfo signatureInfo);

        void saveSignatureStatus(SignatureInfo.SignatureStatus signatureStatus);

        void updateSignIgnoreCount(long count);

        void updateSignIgnoreTipDate(long timeMillis);
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&J\u0016\u0010\u000b\u001a\u00020\u00032\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\rH&J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\tH&J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011H&J\u001e\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\rH&¨\u0006\u0014"}, d2 = {"Lcom/xuehai/launcher/user/data/SignatureDataSource$Remote;", "", "downloadRarelyWordFile", "", "safePath", "", "downloadCallback", "Lcom/xuehai/launcher/common/download/DownloadCallback;", "getRarelyWordsChangeTime", "Lio/reactivex/Observable;", "", "reqFittingsInfos", "callback", "Lcom/zaze/utils/ZCallback;", "reqSignatureState", "Lcom/xuehai/launcher/common/http/LResponse;", "signedIgnored", "Lkotlinx/coroutines/flow/Flow;", "uploadSignatureForm", "json", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface Remote {
        void downloadRarelyWordFile(String safePath, DownloadCallback downloadCallback);

        Observable<Long> getRarelyWordsChangeTime();

        void reqFittingsInfos(ZCallback<String> callback);

        Observable<LResponse> reqSignatureState();

        Flow<LResponse> signedIgnored();

        void uploadSignatureForm(String json, ZCallback<String> callback);
    }
}
