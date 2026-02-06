package com.xuehai.greendao;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.xuehai.launcher.common.convert.AppThemeDTOConvert;
import com.xuehai.launcher.common.data.entity.AppInfo;
import com.xuehai.launcher.common.data.entity.AppThemeDTO;
import java.util.List;
import org.greenrobot.greendao.AbstractDao;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.database.Database;
import org.greenrobot.greendao.database.DatabaseStatement;
import org.greenrobot.greendao.internal.DaoConfig;

public class AppInfoDao extends AbstractDao<AppInfo, Long> {
    public static final String TABLENAME = "app_info";
    private final AppThemeDTOConvert appThemesConverter;

    public static class Properties {
        public static final Property Id = new Property(0, Long.class, "id", true, "_id");
        public static final Property AppName = new Property(1, String.class, "appName", false, "app_name");
        public static final Property PackageName = new Property(2, String.class, "packageName", false, "package_name");
        public static final Property VersionName = new Property(3, String.class, "versionName", false, "version");
        public static final Property VersionCode = new Property(4, Integer.TYPE, "versionCode", false, "version_code");
        public static final Property DownloadUrl = new Property(5, String.class, "downloadUrl", false, "download_url");
        public static final Property Md5 = new Property(6, String.class, "md5", false, "md5");
        public static final Property Show = new Property(7, Boolean.TYPE, "show", false, "show");
        public static final Property NeedUpdate = new Property(8, Boolean.TYPE, "needUpdate", false, "need_update");
        public static final Property UpdatedAt = new Property(9, Long.TYPE, "updatedAt", false, "updated_at");
        public static final Property AppId = new Property(10, String.class, "appId", false, "app_id");
        public static final Property TaskId = new Property(11, String.class, "taskId", false, "task_id");
        public static final Property Type = new Property(12, Integer.TYPE, "type", false, "type");
        public static final Property Network = new Property(13, Integer.TYPE, "network", false, "network");
        public static final Property Order = new Property(14, Integer.TYPE, "order", false, "order");
        public static final Property OrderV2 = new Property(15, Integer.TYPE, "orderV2", false, "orderV2");
        public static final Property ProgramType = new Property(16, Integer.TYPE, "programType", false, "program_type");
        public static final Property UpdateLevel = new Property(17, Integer.TYPE, "updateLevel", false, "update_level");
        public static final Property IgnoreCondition = new Property(18, Integer.TYPE, "ignoreCondition", false, "ignore_condition");
        public static final Property DisplaySize = new Property(19, Integer.TYPE, "displaySize", false, "display_size");
        public static final Property BeautifyIcon = new Property(20, String.class, "beautifyIcon", false, "beautify_icon");
        public static final Property CampusIcon = new Property(21, String.class, "campusIcon", false, "campus_icon");
        public static final Property LayoutAppType = new Property(22, Integer.TYPE, "layoutAppType", false, "layout_app_type");
        public static final Property LayoutAppWeight = new Property(23, Integer.TYPE, "layoutAppWeight", false, "layout_app_weight");
        public static final Property LayoutAppDisplaySize = new Property(24, Integer.TYPE, "layoutAppDisplaySize", false, "layout_app_display_size");
        public static final Property FontColor = new Property(25, String.class, "fontColor", false, "font_color");
        public static final Property BackgroundColor = new Property(26, String.class, "backgroundColor", false, "background_color");
        public static final Property MarkFirstDownLoad = new Property(27, Boolean.TYPE, "markFirstDownLoad", false, "MARK_FIRST_DOWN_LOAD");
        public static final Property AppThemes = new Property(28, String.class, "appThemes", false, "APP_THEMES");
    }

    public AppInfoDao(DaoConfig daoConfig) {
        super(daoConfig);
        this.appThemesConverter = new AppThemeDTOConvert();
    }

    public AppInfoDao(DaoConfig daoConfig, DaoSession daoSession) {
        super(daoConfig, daoSession);
        this.appThemesConverter = new AppThemeDTOConvert();
    }

    public static void createTable(Database database, boolean z) {
        database.execSQL("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"app_info\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"app_name\" TEXT,\"package_name\" TEXT,\"version\" TEXT,\"version_code\" INTEGER NOT NULL ,\"download_url\" TEXT,\"md5\" TEXT,\"show\" INTEGER NOT NULL ,\"need_update\" INTEGER NOT NULL ,\"updated_at\" INTEGER NOT NULL ,\"app_id\" TEXT,\"task_id\" TEXT,\"type\" INTEGER NOT NULL ,\"network\" INTEGER NOT NULL ,\"order\" INTEGER NOT NULL ,\"orderV2\" INTEGER NOT NULL ,\"program_type\" INTEGER NOT NULL ,\"update_level\" INTEGER NOT NULL ,\"ignore_condition\" INTEGER NOT NULL ,\"display_size\" INTEGER NOT NULL ,\"beautify_icon\" TEXT,\"campus_icon\" TEXT,\"layout_app_type\" INTEGER NOT NULL ,\"layout_app_weight\" INTEGER NOT NULL ,\"layout_app_display_size\" INTEGER NOT NULL ,\"font_color\" TEXT,\"background_color\" TEXT,\"MARK_FIRST_DOWN_LOAD\" INTEGER NOT NULL ,\"APP_THEMES\" TEXT);");
    }

    public static void dropTable(Database database, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"app_info\"");
        database.execSQL(sb.toString());
    }

    @Override
    protected final void bindValues(SQLiteStatement sQLiteStatement, AppInfo appInfo) {
        sQLiteStatement.clearBindings();
        Long id = appInfo.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        String appName = appInfo.getAppName();
        if (appName != null) {
            sQLiteStatement.bindString(2, appName);
        }
        String packageName = appInfo.getPackageName();
        if (packageName != null) {
            sQLiteStatement.bindString(3, packageName);
        }
        String versionName = appInfo.getVersionName();
        if (versionName != null) {
            sQLiteStatement.bindString(4, versionName);
        }
        sQLiteStatement.bindLong(5, appInfo.getVersionCode());
        String downloadUrl = appInfo.getDownloadUrl();
        if (downloadUrl != null) {
            sQLiteStatement.bindString(6, downloadUrl);
        }
        String md5 = appInfo.getMd5();
        if (md5 != null) {
            sQLiteStatement.bindString(7, md5);
        }
        sQLiteStatement.bindLong(8, appInfo.getShow() ? 1L : 0L);
        sQLiteStatement.bindLong(9, appInfo.getNeedUpdate() ? 1L : 0L);
        sQLiteStatement.bindLong(10, appInfo.getUpdatedAt());
        String appId = appInfo.getAppId();
        if (appId != null) {
            sQLiteStatement.bindString(11, appId);
        }
        String taskId = appInfo.getTaskId();
        if (taskId != null) {
            sQLiteStatement.bindString(12, taskId);
        }
        sQLiteStatement.bindLong(13, appInfo.getType());
        sQLiteStatement.bindLong(14, appInfo.getNetwork());
        sQLiteStatement.bindLong(15, appInfo.getOrder());
        sQLiteStatement.bindLong(16, appInfo.getOrderV2());
        sQLiteStatement.bindLong(17, appInfo.getProgramType());
        sQLiteStatement.bindLong(18, appInfo.getUpdateLevel());
        sQLiteStatement.bindLong(19, appInfo.getIgnoreCondition());
        sQLiteStatement.bindLong(20, appInfo.getDisplaySize());
        String beautifyIcon = appInfo.getBeautifyIcon();
        if (beautifyIcon != null) {
            sQLiteStatement.bindString(21, beautifyIcon);
        }
        String campusIcon = appInfo.getCampusIcon();
        if (campusIcon != null) {
            sQLiteStatement.bindString(22, campusIcon);
        }
        sQLiteStatement.bindLong(23, appInfo.getLayoutAppType());
        sQLiteStatement.bindLong(24, appInfo.getLayoutAppWeight());
        sQLiteStatement.bindLong(25, appInfo.getLayoutAppDisplaySize());
        String fontColor = appInfo.getFontColor();
        if (fontColor != null) {
            sQLiteStatement.bindString(26, fontColor);
        }
        String backgroundColor = appInfo.getBackgroundColor();
        if (backgroundColor != null) {
            sQLiteStatement.bindString(27, backgroundColor);
        }
        sQLiteStatement.bindLong(28, appInfo.getMarkFirstDownLoad() ? 1L : 0L);
        List<AppThemeDTO> appThemes = appInfo.getAppThemes();
        if (appThemes != null) {
            sQLiteStatement.bindString(29, this.appThemesConverter.convertToDatabaseValue(appThemes));
        }
    }

    @Override
    protected final void bindValues(DatabaseStatement databaseStatement, AppInfo appInfo) {
        databaseStatement.clearBindings();
        Long id = appInfo.getId();
        if (id != null) {
            databaseStatement.bindLong(1, id.longValue());
        }
        String appName = appInfo.getAppName();
        if (appName != null) {
            databaseStatement.bindString(2, appName);
        }
        String packageName = appInfo.getPackageName();
        if (packageName != null) {
            databaseStatement.bindString(3, packageName);
        }
        String versionName = appInfo.getVersionName();
        if (versionName != null) {
            databaseStatement.bindString(4, versionName);
        }
        databaseStatement.bindLong(5, appInfo.getVersionCode());
        String downloadUrl = appInfo.getDownloadUrl();
        if (downloadUrl != null) {
            databaseStatement.bindString(6, downloadUrl);
        }
        String md5 = appInfo.getMd5();
        if (md5 != null) {
            databaseStatement.bindString(7, md5);
        }
        databaseStatement.bindLong(8, appInfo.getShow() ? 1L : 0L);
        databaseStatement.bindLong(9, appInfo.getNeedUpdate() ? 1L : 0L);
        databaseStatement.bindLong(10, appInfo.getUpdatedAt());
        String appId = appInfo.getAppId();
        if (appId != null) {
            databaseStatement.bindString(11, appId);
        }
        String taskId = appInfo.getTaskId();
        if (taskId != null) {
            databaseStatement.bindString(12, taskId);
        }
        databaseStatement.bindLong(13, appInfo.getType());
        databaseStatement.bindLong(14, appInfo.getNetwork());
        databaseStatement.bindLong(15, appInfo.getOrder());
        databaseStatement.bindLong(16, appInfo.getOrderV2());
        databaseStatement.bindLong(17, appInfo.getProgramType());
        databaseStatement.bindLong(18, appInfo.getUpdateLevel());
        databaseStatement.bindLong(19, appInfo.getIgnoreCondition());
        databaseStatement.bindLong(20, appInfo.getDisplaySize());
        String beautifyIcon = appInfo.getBeautifyIcon();
        if (beautifyIcon != null) {
            databaseStatement.bindString(21, beautifyIcon);
        }
        String campusIcon = appInfo.getCampusIcon();
        if (campusIcon != null) {
            databaseStatement.bindString(22, campusIcon);
        }
        databaseStatement.bindLong(23, appInfo.getLayoutAppType());
        databaseStatement.bindLong(24, appInfo.getLayoutAppWeight());
        databaseStatement.bindLong(25, appInfo.getLayoutAppDisplaySize());
        String fontColor = appInfo.getFontColor();
        if (fontColor != null) {
            databaseStatement.bindString(26, fontColor);
        }
        String backgroundColor = appInfo.getBackgroundColor();
        if (backgroundColor != null) {
            databaseStatement.bindString(27, backgroundColor);
        }
        databaseStatement.bindLong(28, appInfo.getMarkFirstDownLoad() ? 1L : 0L);
        List<AppThemeDTO> appThemes = appInfo.getAppThemes();
        if (appThemes != null) {
            databaseStatement.bindString(29, this.appThemesConverter.convertToDatabaseValue(appThemes));
        }
    }

    @Override
    public Long getKey(AppInfo appInfo) {
        if (appInfo != null) {
            return appInfo.getId();
        }
        return null;
    }

    @Override
    public boolean hasKey(AppInfo appInfo) {
        return appInfo.getId() != null;
    }

    @Override
    protected final boolean isEntityUpdateable() {
        return true;
    }

    @Override
    public AppInfo readEntity(Cursor cursor, int i) {
        int i2 = i + 0;
        Long lValueOf = cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2));
        int i3 = i + 1;
        String string = cursor.isNull(i3) ? null : cursor.getString(i3);
        int i4 = i + 2;
        String string2 = cursor.isNull(i4) ? null : cursor.getString(i4);
        int i5 = i + 3;
        String string3 = cursor.isNull(i5) ? null : cursor.getString(i5);
        int i6 = cursor.getInt(i + 4);
        int i7 = i + 5;
        String string4 = cursor.isNull(i7) ? null : cursor.getString(i7);
        int i8 = i + 6;
        String string5 = cursor.isNull(i8) ? null : cursor.getString(i8);
        boolean z = cursor.getShort(i + 7) != 0;
        boolean z2 = cursor.getShort(i + 8) != 0;
        long j = cursor.getLong(i + 9);
        int i9 = i + 10;
        String string6 = cursor.isNull(i9) ? null : cursor.getString(i9);
        int i10 = i + 11;
        String string7 = cursor.isNull(i10) ? null : cursor.getString(i10);
        int i11 = cursor.getInt(i + 12);
        int i12 = cursor.getInt(i + 13);
        int i13 = cursor.getInt(i + 14);
        int i14 = cursor.getInt(i + 15);
        int i15 = cursor.getInt(i + 16);
        int i16 = cursor.getInt(i + 17);
        int i17 = cursor.getInt(i + 18);
        int i18 = cursor.getInt(i + 19);
        int i19 = i + 20;
        String string8 = cursor.isNull(i19) ? null : cursor.getString(i19);
        int i20 = i + 21;
        String string9 = cursor.isNull(i20) ? null : cursor.getString(i20);
        int i21 = cursor.getInt(i + 22);
        int i22 = cursor.getInt(i + 23);
        int i23 = cursor.getInt(i + 24);
        int i24 = i + 25;
        String string10 = cursor.isNull(i24) ? null : cursor.getString(i24);
        int i25 = i + 26;
        String string11 = cursor.isNull(i25) ? null : cursor.getString(i25);
        int i26 = i + 28;
        return new AppInfo(lValueOf, string, string2, string3, i6, string4, string5, z, z2, j, string6, string7, i11, i12, i13, i14, i15, i16, i17, i18, string8, string9, i21, i22, i23, string10, string11, cursor.getShort(i + 27) != 0, cursor.isNull(i26) ? null : this.appThemesConverter.convertToEntityProperty(cursor.getString(i26)));
    }

    @Override
    public void readEntity(Cursor cursor, AppInfo appInfo, int i) {
        int i2 = i + 0;
        appInfo.setId(cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2)));
        int i3 = i + 1;
        appInfo.setAppName(cursor.isNull(i3) ? null : cursor.getString(i3));
        int i4 = i + 2;
        appInfo.setPackageName(cursor.isNull(i4) ? null : cursor.getString(i4));
        int i5 = i + 3;
        appInfo.setVersionName(cursor.isNull(i5) ? null : cursor.getString(i5));
        appInfo.setVersionCode(cursor.getInt(i + 4));
        int i6 = i + 5;
        appInfo.setDownloadUrl(cursor.isNull(i6) ? null : cursor.getString(i6));
        int i7 = i + 6;
        appInfo.setMd5(cursor.isNull(i7) ? null : cursor.getString(i7));
        appInfo.setShow(cursor.getShort(i + 7) != 0);
        appInfo.setNeedUpdate(cursor.getShort(i + 8) != 0);
        appInfo.setUpdatedAt(cursor.getLong(i + 9));
        int i8 = i + 10;
        appInfo.setAppId(cursor.isNull(i8) ? null : cursor.getString(i8));
        int i9 = i + 11;
        appInfo.setTaskId(cursor.isNull(i9) ? null : cursor.getString(i9));
        appInfo.setType(cursor.getInt(i + 12));
        appInfo.setNetwork(cursor.getInt(i + 13));
        appInfo.setOrder(cursor.getInt(i + 14));
        appInfo.setOrderV2(cursor.getInt(i + 15));
        appInfo.setProgramType(cursor.getInt(i + 16));
        appInfo.setUpdateLevel(cursor.getInt(i + 17));
        appInfo.setIgnoreCondition(cursor.getInt(i + 18));
        appInfo.setDisplaySize(cursor.getInt(i + 19));
        int i10 = i + 20;
        appInfo.setBeautifyIcon(cursor.isNull(i10) ? null : cursor.getString(i10));
        int i11 = i + 21;
        appInfo.setCampusIcon(cursor.isNull(i11) ? null : cursor.getString(i11));
        appInfo.setLayoutAppType(cursor.getInt(i + 22));
        appInfo.setLayoutAppWeight(cursor.getInt(i + 23));
        appInfo.setLayoutAppDisplaySize(cursor.getInt(i + 24));
        int i12 = i + 25;
        appInfo.setFontColor(cursor.isNull(i12) ? null : cursor.getString(i12));
        int i13 = i + 26;
        appInfo.setBackgroundColor(cursor.isNull(i13) ? null : cursor.getString(i13));
        appInfo.setMarkFirstDownLoad(cursor.getShort(i + 27) != 0);
        int i14 = i + 28;
        appInfo.setAppThemes(cursor.isNull(i14) ? null : this.appThemesConverter.convertToEntityProperty(cursor.getString(i14)));
    }

    @Override
    public Long readKey(Cursor cursor, int i) {
        int i2 = i + 0;
        if (cursor.isNull(i2)) {
            return null;
        }
        return Long.valueOf(cursor.getLong(i2));
    }

    @Override
    protected final Long updateKeyAfterInsert(AppInfo appInfo, long j) {
        appInfo.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }
}
