package com.xuehai.launcher.home;

import com.xuehai.launcher.common.network.NetworkType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b6\u0018\u00002\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\b\u0004¢\u0006\u0002\u0010\u0002¨\u0006\u0007"}, d2 = {"Lcom/xuehai/launcher/home/HomeViewData;", "", "()V", "Battery", "ClockTime", "Network", "UserInfo", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class HomeViewData {

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/xuehai/launcher/home/HomeViewData$Battery;", "", "percent", "", "iconRes", "", "(Ljava/lang/String;I)V", "getIconRes", "()I", "getPercent", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Battery {
        private final int iconRes;
        private final String percent;

        public Battery(String str, int i) {
            Intrinsics.checkNotNullParameter(str, "percent");
            this.percent = str;
            this.iconRes = i;
        }

        public static Battery copy$default(Battery battery, String str, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = battery.percent;
            }
            if ((i2 & 2) != 0) {
                i = battery.iconRes;
            }
            return battery.copy(str, i);
        }

        public final String getPercent() {
            return this.percent;
        }

        public final int getIconRes() {
            return this.iconRes;
        }

        public final Battery copy(String percent, int iconRes) {
            Intrinsics.checkNotNullParameter(percent, "percent");
            return new Battery(percent, iconRes);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Battery)) {
                return false;
            }
            Battery battery = (Battery) other;
            return Intrinsics.areEqual(this.percent, battery.percent) && this.iconRes == battery.iconRes;
        }

        public final int getIconRes() {
            return this.iconRes;
        }

        public final String getPercent() {
            return this.percent;
        }

        public int hashCode() {
            return (this.percent.hashCode() * 31) + this.iconRes;
        }

        public String toString() {
            return "Battery(percent=" + this.percent + ", iconRes=" + this.iconRes + ')';
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/xuehai/launcher/home/HomeViewData$ClockTime;", "", "day", "", "clock", "(Ljava/lang/String;Ljava/lang/String;)V", "getClock", "()Ljava/lang/String;", "getDay", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class ClockTime {
        private final String clock;
        private final String day;

        public ClockTime(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "day");
            Intrinsics.checkNotNullParameter(str2, "clock");
            this.day = str;
            this.clock = str2;
        }

        public static ClockTime copy$default(ClockTime clockTime, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = clockTime.day;
            }
            if ((i & 2) != 0) {
                str2 = clockTime.clock;
            }
            return clockTime.copy(str, str2);
        }

        public final String getDay() {
            return this.day;
        }

        public final String getClock() {
            return this.clock;
        }

        public final ClockTime copy(String day, String clock) {
            Intrinsics.checkNotNullParameter(day, "day");
            Intrinsics.checkNotNullParameter(clock, "clock");
            return new ClockTime(day, clock);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClockTime)) {
                return false;
            }
            ClockTime clockTime = (ClockTime) other;
            return Intrinsics.areEqual(this.day, clockTime.day) && Intrinsics.areEqual(this.clock, clockTime.clock);
        }

        public final String getClock() {
            return this.clock;
        }

        public final String getDay() {
            return this.day;
        }

        public int hashCode() {
            return (this.day.hashCode() * 31) + this.clock.hashCode();
        }

        public String toString() {
            return "ClockTime(day=" + this.day + ", clock=" + this.clock + ')';
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0005¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/xuehai/launcher/home/HomeViewData$Network;", "", "networkType", "Lcom/xuehai/launcher/common/network/NetworkType;", "iconRes", "", "iconTintRes", "backgroundTintRes", "(Lcom/xuehai/launcher/common/network/NetworkType;III)V", "getBackgroundTintRes", "()I", "getIconRes", "getIconTintRes", "getNetworkType", "()Lcom/xuehai/launcher/common/network/NetworkType;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Network {
        private final int backgroundTintRes;
        private final int iconRes;
        private final int iconTintRes;
        private final NetworkType networkType;

        public Network(NetworkType networkType, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(networkType, "networkType");
            this.networkType = networkType;
            this.iconRes = i;
            this.iconTintRes = i2;
            this.backgroundTintRes = i3;
        }

        public Network(NetworkType networkType, int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this(networkType, i, (i4 & 4) != 0 ? -1 : i2, (i4 & 8) != 0 ? -1 : i3);
        }

        public static Network copy$default(Network network, NetworkType networkType, int i, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                networkType = network.networkType;
            }
            if ((i4 & 2) != 0) {
                i = network.iconRes;
            }
            if ((i4 & 4) != 0) {
                i2 = network.iconTintRes;
            }
            if ((i4 & 8) != 0) {
                i3 = network.backgroundTintRes;
            }
            return network.copy(networkType, i, i2, i3);
        }

        public final NetworkType getNetworkType() {
            return this.networkType;
        }

        public final int getIconRes() {
            return this.iconRes;
        }

        public final int getIconTintRes() {
            return this.iconTintRes;
        }

        public final int getBackgroundTintRes() {
            return this.backgroundTintRes;
        }

        public final Network copy(NetworkType networkType, int iconRes, int iconTintRes, int backgroundTintRes) {
            Intrinsics.checkNotNullParameter(networkType, "networkType");
            return new Network(networkType, iconRes, iconTintRes, backgroundTintRes);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Network)) {
                return false;
            }
            Network network = (Network) other;
            return Intrinsics.areEqual(this.networkType, network.networkType) && this.iconRes == network.iconRes && this.iconTintRes == network.iconTintRes && this.backgroundTintRes == network.backgroundTintRes;
        }

        public final int getBackgroundTintRes() {
            return this.backgroundTintRes;
        }

        public final int getIconRes() {
            return this.iconRes;
        }

        public final int getIconTintRes() {
            return this.iconTintRes;
        }

        public final NetworkType getNetworkType() {
            return this.networkType;
        }

        public int hashCode() {
            return (((((this.networkType.hashCode() * 31) + this.iconRes) * 31) + this.iconTintRes) * 31) + this.backgroundTintRes;
        }

        public String toString() {
            return "Network(networkType=" + this.networkType + ", iconRes=" + this.iconRes + ", iconTintRes=" + this.iconTintRes + ", backgroundTintRes=" + this.backgroundTintRes + ')';
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/xuehai/launcher/home/HomeViewData$UserInfo;", "", "username", "", "userType", "", "schoolName", "platformEdition", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getPlatformEdition", "()Ljava/lang/String;", "getSchoolName", "getUserType", "()I", "getUsername", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app-platform_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class UserInfo {
        private final String platformEdition;
        private final String schoolName;
        private final int userType;
        private final String username;

        public UserInfo(String str, int i, String str2, String str3) {
            Intrinsics.checkNotNullParameter(str, "username");
            Intrinsics.checkNotNullParameter(str2, "schoolName");
            Intrinsics.checkNotNullParameter(str3, "platformEdition");
            this.username = str;
            this.userType = i;
            this.schoolName = str2;
            this.platformEdition = str3;
        }

        public static UserInfo copy$default(UserInfo userInfo, String str, int i, String str2, String str3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = userInfo.username;
            }
            if ((i2 & 2) != 0) {
                i = userInfo.userType;
            }
            if ((i2 & 4) != 0) {
                str2 = userInfo.schoolName;
            }
            if ((i2 & 8) != 0) {
                str3 = userInfo.platformEdition;
            }
            return userInfo.copy(str, i, str2, str3);
        }

        public final String getUsername() {
            return this.username;
        }

        public final int getUserType() {
            return this.userType;
        }

        public final String getSchoolName() {
            return this.schoolName;
        }

        public final String getPlatformEdition() {
            return this.platformEdition;
        }

        public final UserInfo copy(String username, int userType, String schoolName, String platformEdition) {
            Intrinsics.checkNotNullParameter(username, "username");
            Intrinsics.checkNotNullParameter(schoolName, "schoolName");
            Intrinsics.checkNotNullParameter(platformEdition, "platformEdition");
            return new UserInfo(username, userType, schoolName, platformEdition);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UserInfo)) {
                return false;
            }
            UserInfo userInfo = (UserInfo) other;
            return Intrinsics.areEqual(this.username, userInfo.username) && this.userType == userInfo.userType && Intrinsics.areEqual(this.schoolName, userInfo.schoolName) && Intrinsics.areEqual(this.platformEdition, userInfo.platformEdition);
        }

        public final String getPlatformEdition() {
            return this.platformEdition;
        }

        public final String getSchoolName() {
            return this.schoolName;
        }

        public final int getUserType() {
            return this.userType;
        }

        public final String getUsername() {
            return this.username;
        }

        public int hashCode() {
            return (((((this.username.hashCode() * 31) + this.userType) * 31) + this.schoolName.hashCode()) * 31) + this.platformEdition.hashCode();
        }

        public String toString() {
            return "UserInfo(username=" + this.username + ", userType=" + this.userType + ", schoolName=" + this.schoolName + ", platformEdition=" + this.platformEdition + ')';
        }
    }

    private HomeViewData() {
    }

    public HomeViewData(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
