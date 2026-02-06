package com.xuehai.open.base;

import android.os.Bundle;

public abstract class BaseRequest {
    public String packageName;
    public String transaction;

    public void fromBundle(Bundle bundle) {
        this.transaction = bundle.getString("_xh_base_req_transaction");
        this.packageName = bundle.getString("_xh_base_req_packageName");
    }

    public abstract int getType();

    public void toBundle(Bundle bundle) {
        bundle.putInt("_xh_command_type", getType());
        bundle.putString("_xh_base_req_transaction", this.transaction);
        bundle.putString("_xh_base_req_packageName", this.packageName);
        bundle.putString("packageName", this.packageName);
    }
}
