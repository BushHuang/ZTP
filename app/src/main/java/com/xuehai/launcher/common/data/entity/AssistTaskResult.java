package com.xuehai.launcher.common.data.entity;

import java.util.ArrayList;
import java.util.List;

public class AssistTaskResult {
    private String assistanceId;
    private List<String> content;
    private List<ResourcesBean> resources;
    private int result;
    private String taskId;

    public interface FileType {
        public static final int FILE = 3;
        public static final int IMAGE = 1;
        public static final int LOG = 2;
    }

    public static class ResourcesBean {
        private int fileType;
        private String url;

        public int getFileType() {
            return this.fileType;
        }

        public String getUrl() {
            return this.url;
        }

        public void setFileType(int i) {
            this.fileType = i;
        }

        public void setUrl(String str) {
            this.url = str;
        }
    }

    public interface Result {
        public static final int ERROR = 2;
        public static final int SUCCESS = 1;
    }

    public void addResources(List<ResourcesBean> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        if (this.resources == null) {
            this.resources = new ArrayList();
        }
        this.resources.addAll(list);
    }

    public String getAssistanceId() {
        return this.assistanceId;
    }

    public List<String> getContent() {
        return this.content;
    }

    public List<ResourcesBean> getResources() {
        return this.resources;
    }

    public int getResult() {
        return this.result;
    }

    public String getTaskId() {
        return this.taskId;
    }

    public void setAssistanceId(String str) {
        this.assistanceId = str;
    }

    public void setContent(List<String> list) {
        this.content = list;
    }

    public void setResources(List<ResourcesBean> list) {
        this.resources = list;
    }

    public void setResult(int i) {
        this.result = i;
    }

    public void setTaskId(String str) {
        this.taskId = str;
    }

    public String toString() {
        return "AssistTaskResult{assistanceId='" + this.assistanceId + "', content='" + this.content + "', result=" + this.result + ", taskId='" + this.taskId + "', resources=" + this.resources + '}';
    }
}
