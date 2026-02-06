package com.xuehai.launcher.mdm.data;

import com.xuehai.launcher.common.constants.FilePath;
import com.xuehai.launcher.component.utils.KeepCode;
import com.xuehai.launcher.data.db.BaseLocalDataSource;
import com.xuehai.launcher.data.entity.DeviceStatus;
import com.xuehai.launcher.mdm.data.MdmDataSource;
import com.zaze.utils.ZStringUtil;
import com.zaze.utils.config.ConfigHelper;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\n\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\u0016\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u0010H\u0016J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u000bH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/xuehai/launcher/mdm/data/MdmLocalDataSource;", "Lcom/xuehai/launcher/data/db/BaseLocalDataSource;", "Lcom/xuehai/launcher/mdm/data/MdmDataSource$Local;", "()V", "deviceStatusSp", "Lcom/zaze/utils/config/ConfigHelper;", "secretKeyLocalSpecial", "Lcom/xuehai/launcher/component/utils/KeepCode;", "getDeviceStatus", "Lcom/xuehai/launcher/data/entity/DeviceStatus$Item;", "key", "", "getSecretKeyLocalSpecial", "saveDeviceStatus", "", "items", "", "updateSecretKeyLocalSpecial", "", "code", "mdm-business_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MdmLocalDataSource extends BaseLocalDataSource implements MdmDataSource.Local {
    private final ConfigHelper deviceStatusSp;
    private final KeepCode secretKeyLocalSpecial;

    public MdmLocalDataSource() {
        ConfigHelper configHelperNewInstance = ConfigHelper.newInstance(FilePath.CONFIG_DIR + "/device_status.ini");
        Intrinsics.checkNotNullExpressionValue(configHelperNewInstance, "newInstance(\"${FilePath.…_DIR}/device_status.ini\")");
        this.deviceStatusSp = configHelperNewInstance;
        this.secretKeyLocalSpecial = new KeepCode(FilePath.KEEP_DIR + "/device", "ls");
    }

    @Override
    public DeviceStatus.Item getDeviceStatus(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String property = this.deviceStatusSp.getProperty(key);
        String str = property;
        if (str == null || str.length() == 0) {
            return null;
        }
        return new DeviceStatus.Item(key, ZStringUtil.parseInt(property, 0));
    }

    @Override
    public String getSecretKeyLocalSpecial() {
        return this.secretKeyLocalSpecial.getCode();
    }

    @Override
    public void saveDeviceStatus(List<DeviceStatus.Item> items) throws Throwable {
        Intrinsics.checkNotNullParameter(items, "items");
        if (items.isEmpty()) {
            return;
        }
        HashMap map = new HashMap();
        for (DeviceStatus.Item item : items) {
            map.put(item.getKey(), String.valueOf(item.getStatus()));
        }
        this.deviceStatusSp.setProperty(map);
    }

    @Override
    public boolean updateSecretKeyLocalSpecial(String code) {
        return this.secretKeyLocalSpecial.updateCode(code);
    }
}
