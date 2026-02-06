package com.xuehai.launcher.common.data.entity;

import defpackage.C$r8$backportedMethods$utility$Long$1$hashCode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00112\u00020\u0001:\u0003\u0010\u0011\u0012B\u0005¢\u0006\u0002\u0010\u0002R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/xuehai/launcher/common/data/entity/CurfewTime;", "", "()V", "classCurfewList", "", "Lcom/xuehai/launcher/common/data/entity/CurfewTime$ClassCurfew;", "getClassCurfewList", "()Ljava/util/List;", "setClassCurfewList", "(Ljava/util/List;)V", "curfew", "Lcom/xuehai/launcher/common/data/entity/CurfewTime$Curfew;", "getCurfew", "()Lcom/xuehai/launcher/common/data/entity/CurfewTime$Curfew;", "setCurfew", "(Lcom/xuehai/launcher/common/data/entity/CurfewTime$Curfew;)V", "ClassCurfew", "Companion", "Curfew", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CurfewTime {

    public static final Companion INSTANCE = new Companion(null);
    private List<ClassCurfew> classCurfewList;
    private Curfew curfew;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/xuehai/launcher/common/data/entity/CurfewTime$ClassCurfew;", "", "classId", "", "className", "", "curfew", "Lcom/xuehai/launcher/common/data/entity/CurfewTime$Curfew;", "(JLjava/lang/String;Lcom/xuehai/launcher/common/data/entity/CurfewTime$Curfew;)V", "getClassId", "()J", "getClassName", "()Ljava/lang/String;", "getCurfew", "()Lcom/xuehai/launcher/common/data/entity/CurfewTime$Curfew;", "Companion", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class ClassCurfew {

        public static final Companion INSTANCE = new Companion(null);
        private final long classId;
        private final String className;
        private final Curfew curfew;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/xuehai/launcher/common/data/entity/CurfewTime$ClassCurfew$Companion;", "", "()V", "obtain", "Lcom/xuehai/launcher/common/data/entity/CurfewTime$ClassCurfew;", "json", "Lorg/json/JSONObject;", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final ClassCurfew obtain(JSONObject json) {
                Intrinsics.checkNotNullParameter(json, "json");
                return new ClassCurfew(json.optLong("classId"), json.optString("className"), Curfew.INSTANCE.obtain(json));
            }
        }

        public ClassCurfew(long j, String str, Curfew curfew) {
            Intrinsics.checkNotNullParameter(curfew, "curfew");
            this.classId = j;
            this.className = str;
            this.curfew = curfew;
        }

        public final long getClassId() {
            return this.classId;
        }

        public final String getClassName() {
            return this.className;
        }

        public final Curfew getCurfew() {
            return this.curfew;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/xuehai/launcher/common/data/entity/CurfewTime$Companion;", "", "()V", "obtain", "Lcom/xuehai/launcher/common/data/entity/CurfewTime;", "json", "Lorg/json/JSONObject;", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final CurfewTime obtain(JSONObject json) throws JSONException {
            Intrinsics.checkNotNullParameter(json, "json");
            CurfewTime curfewTime = new CurfewTime();
            curfewTime.setCurfew(Curfew.INSTANCE.obtain(json));
            JSONArray jSONArrayOptJSONArray = json.optJSONArray("curfewClassDetailResponses");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                curfewTime.setClassCurfewList(new ArrayList());
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    List<ClassCurfew> classCurfewList = curfewTime.getClassCurfewList();
                    if (classCurfewList != null) {
                        ClassCurfew.Companion companion = ClassCurfew.INSTANCE;
                        JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i);
                        Intrinsics.checkNotNullExpressionValue(jSONObject, "jsonArray.getJSONObject(i)");
                        classCurfewList.add(companion.obtain(jSONObject));
                    }
                }
            }
            return curfewTime;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 $2\u00020\u0001:\u0001$B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J;\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0006HÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lcom/xuehai/launcher/common/data/entity/CurfewTime$Curfew;", "", "beginTime", "", "endTime", "status", "", "disableUntil", "personDisableUntil", "(JJIJJ)V", "getBeginTime", "()J", "setBeginTime", "(J)V", "getDisableUntil", "setDisableUntil", "getEndTime", "setEndTime", "getPersonDisableUntil", "setPersonDisableUntil", "getStatus", "()I", "setStatus", "(I)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Curfew {

        public static final Companion INSTANCE = new Companion(null);
        private long beginTime;
        private long disableUntil;
        private long endTime;
        private long personDisableUntil;
        private int status;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/xuehai/launcher/common/data/entity/CurfewTime$Curfew$Companion;", "", "()V", "obtain", "Lcom/xuehai/launcher/common/data/entity/CurfewTime$Curfew;", "json", "Lorg/json/JSONObject;", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final Curfew obtain(JSONObject json) {
                Intrinsics.checkNotNullParameter(json, "json");
                return new Curfew(json.optLong("beginTime"), json.optLong("endTime"), json.optInt("status"), json.optLong("disableUntil"), json.optLong("personDisableUntil"));
            }
        }

        public Curfew(long j, long j2, int i, long j3, long j4) {
            this.beginTime = j;
            this.endTime = j2;
            this.status = i;
            this.disableUntil = j3;
            this.personDisableUntil = j4;
        }

        public final long getBeginTime() {
            return this.beginTime;
        }

        public final long getEndTime() {
            return this.endTime;
        }

        public final int getStatus() {
            return this.status;
        }

        public final long getDisableUntil() {
            return this.disableUntil;
        }

        public final long getPersonDisableUntil() {
            return this.personDisableUntil;
        }

        public final Curfew copy(long beginTime, long endTime, int status, long disableUntil, long personDisableUntil) {
            return new Curfew(beginTime, endTime, status, disableUntil, personDisableUntil);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Curfew)) {
                return false;
            }
            Curfew curfew = (Curfew) other;
            return this.beginTime == curfew.beginTime && this.endTime == curfew.endTime && this.status == curfew.status && this.disableUntil == curfew.disableUntil && this.personDisableUntil == curfew.personDisableUntil;
        }

        public final long getBeginTime() {
            return this.beginTime;
        }

        public final long getDisableUntil() {
            return this.disableUntil;
        }

        public final long getEndTime() {
            return this.endTime;
        }

        public final long getPersonDisableUntil() {
            return this.personDisableUntil;
        }

        public final int getStatus() {
            return this.status;
        }

        public int hashCode() {
            return (((((((C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.beginTime) * 31) + C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.endTime)) * 31) + this.status) * 31) + C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.disableUntil)) * 31) + C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.personDisableUntil);
        }

        public final void setBeginTime(long j) {
            this.beginTime = j;
        }

        public final void setDisableUntil(long j) {
            this.disableUntil = j;
        }

        public final void setEndTime(long j) {
            this.endTime = j;
        }

        public final void setPersonDisableUntil(long j) {
            this.personDisableUntil = j;
        }

        public final void setStatus(int i) {
            this.status = i;
        }

        public String toString() {
            return "Curfew(beginTime=" + this.beginTime + ", endTime=" + this.endTime + ", status=" + this.status + ", disableUntil=" + this.disableUntil + ", personDisableUntil=" + this.personDisableUntil + ')';
        }
    }

    public final List<ClassCurfew> getClassCurfewList() {
        return this.classCurfewList;
    }

    public final Curfew getCurfew() {
        return this.curfew;
    }

    public final void setClassCurfewList(List<ClassCurfew> list) {
        this.classCurfewList = list;
    }

    public final void setCurfew(Curfew curfew) {
        this.curfew = curfew;
    }
}
