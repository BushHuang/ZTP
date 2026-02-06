package com.xuehai.launcher.common.data.entity;

import com.xuehai.launcher.data.CountDown;
import java.util.List;

public class UserCenterConfig {
    private ArchiveBean archive;
    private List<CountDown> countDowns;
    private NoteBean note;

    public static class ArchiveBean {
        private int archives;
        private String archivesUrl;

        public int getArchives() {
            return this.archives;
        }

        public String getArchivesUrl() {
            return this.archivesUrl;
        }

        public boolean isShow() {
            return this.archives == 1;
        }

        public void setArchives(int i) {
            this.archives = i;
        }

        public void setArchivesUrl(String str) {
            this.archivesUrl = str;
        }
    }

    public static class NoteBean {
        private String content;
        private int noteId;

        public String getContent() {
            return this.content;
        }

        public int getNoteId() {
            return this.noteId;
        }

        public void setContent(String str) {
            this.content = str;
        }

        public void setNoteId(int i) {
            this.noteId = i;
        }
    }

    public ArchiveBean getArchive() {
        return this.archive;
    }

    public List<CountDown> getCountDown() {
        return this.countDowns;
    }

    public NoteBean getNote() {
        return this.note;
    }

    public void setArchive(ArchiveBean archiveBean) {
        this.archive = archiveBean;
    }

    public void setCountDown(List<CountDown> list) {
        this.countDowns = list;
    }

    public void setNote(NoteBean noteBean) {
        this.note = noteBean;
    }
}
