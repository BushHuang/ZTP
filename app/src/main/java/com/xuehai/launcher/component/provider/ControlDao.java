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
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.data.entity.LongTimeAndNightForbid;
import com.xuehai.launcher.common.model.ControlModel;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.service.control.LongTimeControl;
import com.xuehai.service.control.ModuleControl;
import com.xuehai.service.control.NightControl;
import com.xuehai.service.control.SceneControl;
import com.xuehai.service.control.SceneInfo;
import com.xuehai.service.date.DateUtil;
import com.zaze.utils.JsonUtil;

public class ControlDao extends BaseDao {
    private static final String[] COLUMN_NAMES = {"controlType", "controlData"};
    private static final String CONTROL_DATA = "controlData";
    private static final String CONTROL_TYPE = "controlType";

    public ControlDao(SQLiteDatabase sQLiteDatabase) {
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
        Object sceneControl;
        LongTimeAndNightForbid.NightForbid nightForbid;
        Bundle bundleSelectionToBundle = selectionToBundle(str, strArr2);
        String string = bundleSelectionToBundle.getString("controlType");
        String string2 = bundleSelectionToBundle.getString("packageName");
        if (string2 != null && string != null && BaseApplication.INSTANCE.isCreated()) {
            ControlModel controlModel = ModelFactory.getControlModel();
            char c = 65535;
            switch (string.hashCode()) {
                case -1656774075:
                    if (string.equals("NightControl")) {
                        c = 3;
                        break;
                    }
                    break;
                case -1053703343:
                    if (string.equals("SceneControl")) {
                        c = 0;
                        break;
                    }
                    break;
                case -148353644:
                    if (string.equals("LongTimeControl")) {
                        c = 1;
                        break;
                    }
                    break;
                case 117159217:
                    if (string.equals("ModuleControl")) {
                        c = 2;
                        break;
                    }
                    break;
            }
            if (c == 0) {
                SceneInfo localSceneControlDetail = controlModel.getLocalSceneControlDetail(string2);
                if (localSceneControlDetail != null) {
                    sceneControl = new SceneControl(localSceneControlDetail.getStartAt(), localSceneControlDetail.getEndAt(), localSceneControlDetail.getMessage());
                }
                if (Build.VERSION.SDK_INT >= 19) {
                }
            } else if (c == 1) {
                LongTimeAndNightForbid.LongTime longTime = controlModel.getLongTime(string2, DateUtil.transTimeZoneFrom8(System.currentTimeMillis()));
                if (longTime != null) {
                    sceneControl = new LongTimeControl(longTime.getBeginTime(), longTime.getEndTime());
                }
                if (Build.VERSION.SDK_INT >= 19) {
                }
            } else if (c != 2) {
                sceneControl = (c == 3 && (nightForbid = controlModel.getNightForbid(false)) != null) ? new NightControl(nightForbid.getFormatBeginTime(), nightForbid.getFormatEndTime()) : null;
                if (Build.VERSION.SDK_INT >= 19) {
                    MatrixCursor matrixCursor = new MatrixCursor(COLUMN_NAMES);
                    MatrixCursor.RowBuilder rowBuilderAdd = matrixCursor.newRow().add("controlType", string);
                    if (sceneControl == null) {
                        rowBuilderAdd.add("controlData", "");
                    } else {
                        rowBuilderAdd.add("controlData", JsonUtil.objToJson(sceneControl));
                    }
                    return matrixCursor;
                }
            } else {
                LongTimeAndNightForbid.LongTime longTime2 = controlModel.getLongTime(string2, System.currentTimeMillis());
                if (longTime2 != null) {
                    sceneControl = new ModuleControl(longTime2.getBeginTime(), longTime2.getEndTime());
                }
                if (Build.VERSION.SDK_INT >= 19) {
                }
            }
        }
        return null;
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
