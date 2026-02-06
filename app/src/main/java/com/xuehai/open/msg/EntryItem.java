package com.xuehai.open.msg;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class EntryItem {
    private String action;
    private String packageName;
    private List<Scene> scenes;

    public static class Media {
        private String type;

        public String getType() {
            return this.type;
        }

        public void setType(String str) {
            this.type = str;
        }

        public String toString() {
            return "Media{type='" + this.type + "'}";
        }
    }

    public static class Scene {
        private String icon;
        private List<Media> medias;
        private String name;
        private String type;

        public String getIcon() {
            return this.icon;
        }

        public List<Media> getMedias() {
            return this.medias;
        }

        public String getName() {
            return this.name;
        }

        public String getType() {
            return this.type;
        }

        public Set<String> mediaSet() {
            List<Media> list = this.medias;
            if (list == null || list.isEmpty()) {
                return new HashSet();
            }
            HashSet hashSet = new HashSet();
            Iterator<Media> it = this.medias.iterator();
            while (it.hasNext()) {
                hashSet.add(it.next().type);
            }
            return hashSet;
        }

        public void setIcon(String str) {
            this.icon = str;
        }

        public void setMedias(List<Media> list) {
            this.medias = list;
        }

        public void setName(String str) {
            this.name = str;
        }

        public void setType(String str) {
            this.type = str;
        }

        public String toString() {
            return "Scene{type='" + this.type + "', name='" + this.name + "', icon='" + this.icon + "', medias=" + this.medias + '}';
        }
    }

    public String getAction() {
        return this.action;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public List<Scene> getScenes() {
        return this.scenes;
    }

    public Set<String> sceneSet() {
        List<Scene> list = this.scenes;
        if (list == null || list.isEmpty()) {
            return new HashSet();
        }
        HashSet hashSet = new HashSet();
        Iterator<Scene> it = this.scenes.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().type);
        }
        return hashSet;
    }

    public void setAction(String str) {
        this.action = str;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public void setScenes(List<Scene> list) {
        this.scenes = list;
    }

    public String toString() {
        return "EntryItem{packageName='" + this.packageName + "', action='" + this.action + "', scenes=" + this.scenes + '}';
    }
}
