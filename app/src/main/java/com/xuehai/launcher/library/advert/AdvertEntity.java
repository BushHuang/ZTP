package com.xuehai.launcher.library.advert;

import android.text.TextUtils;
import java.util.List;

public class AdvertEntity {
    private List<String> remind;
    private String target;
    private int total;
    private String url;

    public List<String> getRemind() {
        return this.remind;
    }

    public String getTarget() {
        return this.target;
    }

    public String getTitle() {
        List<String> list = this.remind;
        String str = (list == null || list.size() <= 0) ? null : this.remind.get(0);
        return TextUtils.isEmpty(str) ? "问卷调查" : str;
    }

    public int getTotal() {
        return this.total;
    }

    public String getUrl() {
        return this.url;
    }

    public void setRemind(List<String> list) {
        this.remind = list;
    }

    public void setTarget(String str) {
        this.target = str;
    }

    public void setTotal(int i) {
        this.total = i;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public String toString() {
        return "AdvertEntity{total=" + this.total + ", url='" + this.url + "', target='" + this.target + "'}";
    }
}
