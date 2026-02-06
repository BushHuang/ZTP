package com.xuehai.launcher.common.data.entity;

import android.text.TextUtils;
import java.util.List;

public class DayWords {
    private boolean collected;
    private Long collectionId;
    private List<String> content;
    private long date;
    private long id;
    private String source;
    private long updateTime;

    public Long getCollectionId() {
        return this.collectionId;
    }

    public List<String> getContent() {
        return this.content;
    }

    public long getDate() {
        return this.date;
    }

    public String getDayWordsContent() {
        List<String> list = this.content;
        if (list == null || list.size() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < this.content.size(); i++) {
            String str = this.content.get(i);
            if (i != 0) {
                sb.append("\n");
            }
            sb.append(str);
        }
        return sb.toString();
    }

    public long getId() {
        return this.id;
    }

    public String getSource() {
        return this.source;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public boolean isCollected() {
        return this.collected;
    }

    public boolean sameContent(DayWords dayWords) {
        if (dayWords == null || !TextUtils.equals(this.source, dayWords.source)) {
            return false;
        }
        List<String> list = dayWords.content;
        List<String> list2 = this.content;
        if (list2 == list) {
            return true;
        }
        if (list2 == null || list == null || list2.size() != list.size()) {
            return false;
        }
        for (int i = 0; i < this.content.size(); i++) {
            if (!TextUtils.equals(this.content.get(i), list.get(i))) {
                return false;
            }
        }
        return true;
    }

    public void setCollected(boolean z) {
        this.collected = z;
    }

    public void setCollectionId(Long l) {
        this.collectionId = l;
    }

    public void setContent(List<String> list) {
        this.content = list;
    }

    public void setDate(long j) {
        this.date = j;
    }

    public void setId(long j) {
        this.id = j;
    }

    public void setSource(String str) {
        this.source = str;
    }

    public void setUpdateTime(long j) {
        this.updateTime = j;
    }

    public String toString() {
        return "DayWords{content=" + this.content + ", source='" + this.source + "', date=" + this.date + ", updateTime=" + this.updateTime + '}';
    }
}
