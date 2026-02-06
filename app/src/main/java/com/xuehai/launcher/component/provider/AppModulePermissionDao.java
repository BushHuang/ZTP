package com.xuehai.launcher.component.provider;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import com.xuehai.launcher.common.data.entity.ModulePermission;
import com.xuehai.launcher.common.model.ModelFactory;
import java.util.List;

public class AppModulePermissionDao extends BaseDao {
    private static final String[] COLUMN_NAMES = {"packageName", "modulePermissions"};
    private static final String MODULE_KEY = "modulePermissions";
    private static final String PACKAGE_NAME = "packageName";

    public AppModulePermissionDao(SQLiteDatabase sQLiteDatabase) {
        super(sQLiteDatabase);
    }

    @Override
    public void createTable() {
    }

    @Override
    public int delete(String str, String[] strArr) {
        return super.delete(str, strArr);
    }

    @Override
    public void deleteAll() throws SQLException {
        super.deleteAll();
    }

    @Override
    public void dropTable() {
    }

    @Override
    public void execSQL(String str) throws SQLException {
        super.execSQL(str);
    }

    @Override
    public String format(String str, Object[] objArr) {
        return super.format(str, objArr);
    }

    @Override
    protected String getTableName() {
        return "control";
    }

    @Override
    public long insert(ContentValues contentValues) {
        return super.insert(contentValues);
    }

    @Override
    public Cursor query(Uri uri, String[] strArr, Bundle bundle, CancellationSignal cancellationSignal) {
        return super.query(uri, strArr, bundle, cancellationSignal);
    }

    @Override
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2, String str3, String str4) {
        String string;
        if (Build.VERSION.SDK_INT < 19 || (string = selectionToBundle(str, strArr2).getString("packageName")) == null) {
            return null;
        }
        List<ModulePermission> appModulePermissions = ModelFactory.getAppModel().getAppModulePermissions(string);
        StringBuilder sb = new StringBuilder();
        if (appModulePermissions != null) {
            for (ModulePermission modulePermission : appModulePermissions) {
                if (sb.length() <= 0) {
                    sb.append(modulePermission.getModuleKey());
                } else {
                    sb.append(",");
                    sb.append(modulePermission.getModuleKey());
                }
            }
        }
        MatrixCursor matrixCursor = new MatrixCursor(COLUMN_NAMES);
        matrixCursor.newRow().add("packageName", string).add("modulePermissions", sb.toString());
        return matrixCursor;
    }

    @Override
    public Cursor rawQuery(String str, String[] strArr) {
        return super.rawQuery(str, strArr);
    }

    @Override
    public int update(ContentValues contentValues, String str, String[] strArr) {
        return super.update(contentValues, str, strArr);
    }

    @Override
    public void updateColumn(String str, String str2) {
        super.updateColumn(str, str2);
    }

    @Override
    public void updateTable() {
    }
}
