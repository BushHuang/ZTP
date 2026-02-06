package com.xuehai.launcher.data.db;

import android.content.Context;
import android.content.ContextWrapper;
import android.database.DatabaseErrorHandler;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.xh.xhcore.common.util.XHStringUtil;
import com.xuehai.greendao.DaoMaster;
import com.xuehai.launcher.component.MyLog;
import com.zaze.utils.FileUtil;
import com.zaze.utils.ZStringUtil;
import java.io.File;
import org.greenrobot.greendao.database.Database;

public class MyDaoMaster extends DaoMaster {

    public static class SdCardOpenHelper extends DaoMaster.OpenHelper {
        public SdCardOpenHelper(Context context, String str, String str2) {
            super(MyDaoMaster.getContentWrapper(context, str), str2);
        }

        @Override
        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
            MyLog.i("[Lc]::Db", ZStringUtil.format("onDowngrade ->> oldVersion : %s, newVersion : %s", Integer.valueOf(i), Integer.valueOf(i2)));
            DaoMaster.dropAllTables(wrap(sQLiteDatabase), true);
            onCreate(sQLiteDatabase);
        }

        @Override
        public void onUpgrade(Database database, int i, int i2) throws SQLException {
            super.onUpgrade(database, i, i2);
            MyLog.i("[Lc]::Db", ZStringUtil.format("onUpgrade ->> oldVersion : %s, newVersion : %s", Integer.valueOf(i), Integer.valueOf(i2)));
            DaoMaster.dropAllTables(database, true);
            onCreate(database);
        }
    }

    public MyDaoMaster(SQLiteDatabase sQLiteDatabase) {
        super(sQLiteDatabase);
    }

    public MyDaoMaster(Database database) {
        super(database);
    }

    private static ContextWrapper getContentWrapper(Context context, final String str) {
        return new ContextWrapper(context) {
            @Override
            public File getDatabasePath(String str2) {
                StringBuilder sb;
                String str3;
                if (!FileUtil.isSdcardEnable()) {
                    MyLog.e("[Lc]::Error", "Sdcard不可用!!");
                } else if (!XHStringUtil.isEmpty(str)) {
                    if (str.endsWith(File.separator)) {
                        sb = new StringBuilder();
                        str3 = str;
                    } else {
                        sb = new StringBuilder();
                        sb.append(str);
                        str3 = File.separator;
                    }
                    sb.append(str3);
                    sb.append(str2);
                    String string = sb.toString();
                    try {
                        FileUtil.createFileNotExists(string);
                        return new File(string);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                return super.getDatabasePath(str2);
            }

            @Override
            public SQLiteDatabase openOrCreateDatabase(String str2, int i, SQLiteDatabase.CursorFactory cursorFactory) {
                return SQLiteDatabase.openOrCreateDatabase(getDatabasePath(str2), (SQLiteDatabase.CursorFactory) null);
            }

            @Override
            public SQLiteDatabase openOrCreateDatabase(String str2, int i, SQLiteDatabase.CursorFactory cursorFactory, DatabaseErrorHandler databaseErrorHandler) {
                return SQLiteDatabase.openOrCreateDatabase(getDatabasePath(str2), (SQLiteDatabase.CursorFactory) null);
            }
        };
    }
}
