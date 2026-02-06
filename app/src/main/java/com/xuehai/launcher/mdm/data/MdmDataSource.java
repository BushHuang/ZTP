package com.xuehai.launcher.mdm.data;

import com.xuehai.launcher.common.http.LResponse;
import com.xuehai.launcher.data.entity.DeviceStatus;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/xuehai/launcher/mdm/data/MdmDataSource;", "", "Local", "Remote", "mdm-business_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface MdmDataSource {

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&J\u0016\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\nH&J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u000e"}, d2 = {"Lcom/xuehai/launcher/mdm/data/MdmDataSource$Local;", "", "getDeviceStatus", "Lcom/xuehai/launcher/data/entity/DeviceStatus$Item;", "key", "", "getSecretKeyLocalSpecial", "saveDeviceStatus", "", "items", "", "updateSecretKeyLocalSpecial", "", "code", "mdm-business_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface Local {
        DeviceStatus.Item getDeviceStatus(String key);

        String getSecretKeyLocalSpecial();

        void saveDeviceStatus(List<DeviceStatus.Item> items);

        boolean updateSecretKeyLocalSpecial(String code);
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u0006\u0010\b\u001a\u00020\u0005H&J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u0006\u0010\n\u001a\u00020\u000bH&¨\u0006\f"}, d2 = {"Lcom/xuehai/launcher/mdm/data/MdmDataSource$Remote;", "", "checkBrushCode", "Lcom/xuehai/launcher/common/http/LResponse;", "code", "", "getSecretKeyLocalSpecial", "Lio/reactivex/Observable;", "originalKey", "reportDeviceStatus", "deviceStatusReport", "Lcom/xuehai/launcher/data/entity/DeviceStatus$Report;", "mdm-business_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface Remote {
        LResponse checkBrushCode(String code);

        Observable<LResponse> getSecretKeyLocalSpecial(String originalKey);

        Observable<LResponse> reportDeviceStatus(DeviceStatus.Report deviceStatusReport);
    }
}
