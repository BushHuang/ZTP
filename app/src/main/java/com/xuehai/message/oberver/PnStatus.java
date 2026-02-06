package com.xuehai.message.oberver;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

public class PnStatus {
    private boolean isEnable;

    public PnStatus(boolean z) {
        this.isEnable = z;
    }

    public static PnStatus obtainByJsonStr(String str) {
        PnStatus pnStatus = new PnStatus(false);
        if (!TextUtils.isEmpty(str)) {
            try {
                pnStatus.setEnable(new JSONObject(str).optBoolean("isEnable", false));
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return pnStatus;
    }

    public boolean isEnable() {
        return this.isEnable;
    }

    public void setEnable(boolean z) {
        this.isEnable = z;
    }

    public String toString() {
        return "PnStatus{isEnable=" + this.isEnable + '}';
    }
}
