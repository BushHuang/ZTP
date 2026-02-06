package com.iflytek.oauth.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.iflytek.oauth.db.annotation.DBField;
import com.iflytek.oauth.db.annotation.DBTable;
import com.iflytek.oauth.db.datatype.DBTypeFactory;
import com.iflytek.oauth.log.Logger;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONObject;

public class DBCipherHelper extends SQLiteOpenHelper {
    private static final String PASSWORD = "iflytek—eduOauth";
    private static DBCipherHelper dbHelper;
    private Context context;
    private String dbName;
    private int newVersion;
    private SQLiteDatabase tempDB;

    public DBCipherHelper(Context context, String str, int i) {
        this(context, str, null, i);
        init(str, context, i);
    }

    public DBCipherHelper(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i) {
        super(context, str, cursorFactory, i);
        this.dbName = "db_default";
        init(str, context, i);
    }

    private ContentValues checkContentValues(ContentValues contentValues) {
        ContentValues contentValues2 = new ContentValues();
        contentValues2.putAll(contentValues);
        for (String str : contentValues.keySet()) {
            Object obj = contentValues.get(str);
            Pattern patternCompile = Pattern.compile("[0\\.]+");
            if (obj == null || (((obj instanceof Number) && patternCompile.matcher(String.valueOf(obj)).matches()) || ((obj instanceof String) && TextUtils.isEmpty((String) obj)))) {
                contentValues2.remove(str);
            } else if (obj instanceof Boolean) {
                contentValues2.put(str, Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0));
            }
        }
        return contentValues2;
    }

    private int delete(Class<?> cls, ContentValues contentValues, boolean z) {
        if (!isTableExist(cls)) {
            return 0;
        }
        DBTable dBTable = (DBTable) cls.getAnnotation(DBTable.class);
        String simpleName = (dBTable == null || TextUtils.isEmpty(dBTable.tableName())) ? cls.getSimpleName() : dBTable.tableName();
        SQLiteDatabase writableDatabase = getWritableDatabase();
        this.tempDB = writableDatabase;
        return writableDatabase.delete(simpleName, DBSqlFactory.parseMapConditions(contentValues, z), null);
    }

    public static DBCipherHelper getInstance() {
        if (dbHelper == null) {
            Logger.log("please initialize the instance first");
        }
        return dbHelper;
    }

    private void init(String str, Context context, int i) {
        this.context = context.getApplicationContext();
        this.newVersion = i;
        this.dbName = str;
    }

    private List<Map<String, Object>> parseCursor(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            try {
                HashMap map = new HashMap();
                for (int i = 0; i < cursor.getColumnCount(); i++) {
                    map.put(cursor.getColumnName(i), new DBTypeFactory(cursor, i).getValue());
                }
                arrayList.add(map);
            } finally {
                cursor.close();
            }
        }
        return arrayList;
    }

    private <T> List<T> parseCursor(Cursor cursor, Class<T> cls) {
        ArrayList arrayList = new ArrayList();
        if (cursor == null) {
            return arrayList;
        }
        while (cursor.moveToNext()) {
            try {
                HashMap map = new HashMap();
                T tNewInstance = null;
                try {
                    tNewInstance = cls.newInstance();
                } catch (IllegalAccessException e) {
                    e.printStackTrace();
                } catch (InstantiationException e2) {
                    e2.printStackTrace();
                }
                for (Field field : cls.getDeclaredFields()) {
                    if (!Modifier.isStatic(field.getModifiers()) && !Modifier.isFinal(field.getModifiers())) {
                        String name = field.getName();
                        DBField dBField = (DBField) field.getAnnotation(DBField.class);
                        if (dBField != null && !TextUtils.isEmpty(dBField.columnName())) {
                            name = dBField.columnName();
                        }
                        map.put(name, new DBTypeFactory(field.getType(), cursor, cursor.getColumnIndex(name)).getValue());
                    }
                }
                if (tNewInstance instanceof DBSuperEntity) {
                    ((DBSuperEntity) tNewInstance).setFieldsMap(map);
                } else {
                    EntityReflect.setContentValues(tNewInstance, map);
                }
                arrayList.add(tNewInstance);
            } finally {
                cursor.close();
            }
        }
        return arrayList;
    }

    public static DBCipherHelper registInstance(Context context, String str, int i) {
        if (dbHelper == null) {
            synchronized (DBCipherHelper.class) {
                if (dbHelper == null) {
                    dbHelper = new DBCipherHelper(context, str, null, i);
                }
            }
        }
        return dbHelper;
    }

    public static void releaseInstance() {
        DBCipherHelper dBCipherHelper = dbHelper;
        if (dBCipherHelper != null) {
            SQLiteDatabase sQLiteDatabase = dBCipherHelper.tempDB;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.close();
                dbHelper.tempDB.releaseReference();
            }
            dbHelper = null;
        }
    }

    private long replace(Object obj) {
        Class<?> cls = obj.getClass();
        if (!isTableExist(cls)) {
            return -1L;
        }
        DBTable dBTable = (DBTable) cls.getAnnotation(DBTable.class);
        String simpleName = (dBTable == null || TextUtils.isEmpty(dBTable.tableName())) ? cls.getSimpleName() : dBTable.tableName();
        ContentValues fieldsMap = obj instanceof DBSuperEntity ? ((DBSuperEntity) obj).getFieldsMap() : EntityReflect.getContentValues(obj);
        SQLiteDatabase writableDatabase = getWritableDatabase();
        this.tempDB = writableDatabase;
        return writableDatabase.replaceOrThrow(simpleName, null, checkContentValues(fieldsMap));
    }

    private int update(Class<?> cls, ContentValues contentValues, ContentValues contentValues2, boolean z) {
        if (!isTableExist(cls)) {
            return -1;
        }
        DBTable dBTable = (DBTable) cls.getAnnotation(DBTable.class);
        String simpleName = (dBTable == null || TextUtils.isEmpty(dBTable.tableName())) ? cls.getSimpleName() : dBTable.tableName();
        SQLiteDatabase writableDatabase = getWritableDatabase();
        this.tempDB = writableDatabase;
        return writableDatabase.update(simpleName, checkContentValues(contentValues), DBSqlFactory.parseMapConditions(contentValues2, z), null);
    }

    public boolean backupMySqlite(String str) throws IOException {
        File file = new File("/data/data" + ("/" + this.context.getPackageName() + "/databases/" + this.dbName));
        File file2 = new File(str + "/" + this.dbName);
        if (file2.exists()) {
            file2.delete();
        }
        try {
            file2.getParentFile().mkdirs();
            file2.createNewFile();
            new FileInputStream(file).getChannel().transferTo(0L, file.length(), new FileOutputStream(file2).getChannel());
            return true;
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return false;
        } catch (IOException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public void createTableIfNotExist(Class<?> cls) throws SQLException {
        execSql(DBSqlFactory.getCreateTableSql(cls));
    }

    public int delete(Class<?> cls, ContentValues contentValues) {
        return delete(cls, contentValues, false);
    }

    public int delete(Object obj) {
        return delete(obj.getClass(), obj instanceof DBSuperEntity ? ((DBSuperEntity) obj).getFieldsMap() : EntityReflect.getContentValues(obj), true);
    }

    public int deleteList(Class<?> cls, List<?> list) {
        if (!isTableExist(cls)) {
            return -1;
        }
        DBTable dBTable = (DBTable) cls.getAnnotation(DBTable.class);
        String simpleName = (dBTable == null || TextUtils.isEmpty(dBTable.tableName())) ? cls.getSimpleName() : dBTable.tableName();
        SQLiteDatabase writableDatabase = getWritableDatabase();
        this.tempDB = writableDatabase;
        return writableDatabase.delete(simpleName, DBSqlFactory.parseListConditions(list), null);
    }

    public int deleteList(List<?> list) {
        if (list == null || list.size() <= 0 || list.get(0) == null) {
            return -1;
        }
        return deleteList(list.get(0).getClass(), list);
    }

    public void dropTable(Class<?> cls) throws SQLException {
        if (isTableExist(cls)) {
            execSql(DBSqlFactory.getDropTableSql(cls));
        }
    }

    public void execSql(String str) throws SQLException {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        this.tempDB = writableDatabase;
        writableDatabase.execSQL(str);
    }

    public int getTableRowsCount(Class<?> cls) {
        int i = 0;
        if (!isTableExist(cls)) {
            return 0;
        }
        DBTable dBTable = (DBTable) cls.getAnnotation(DBTable.class);
        String simpleName = (dBTable == null || TextUtils.isEmpty(dBTable.tableName())) ? cls.getSimpleName() : dBTable.tableName();
        SQLiteDatabase readableDatabase = getReadableDatabase();
        this.tempDB = readableDatabase;
        Cursor cursorRawQuery = readableDatabase.rawQuery("SELECT count(*) FROM " + simpleName, null);
        try {
            if (cursorRawQuery == null) {
                return 0;
            }
            try {
                cursorRawQuery.moveToFirst();
                i = cursorRawQuery.getInt(0);
            } catch (Exception e) {
                e.printStackTrace();
                if (cursorRawQuery != null) {
                }
            }
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            return i;
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    public long insert(Object obj) {
        Class<?> cls = obj.getClass();
        if (!isTableExist(cls)) {
            return -1L;
        }
        DBTable dBTable = (DBTable) cls.getAnnotation(DBTable.class);
        String simpleName = (dBTable == null || TextUtils.isEmpty(dBTable.tableName())) ? cls.getSimpleName() : dBTable.tableName();
        ContentValues fieldsMap = obj instanceof DBSuperEntity ? ((DBSuperEntity) obj).getFieldsMap() : EntityReflect.getContentValues(obj);
        SQLiteDatabase writableDatabase = getWritableDatabase();
        this.tempDB = writableDatabase;
        return writableDatabase.insertOrThrow(simpleName, null, checkContentValues(fieldsMap));
    }

    public long insertOrUpdate(Object obj) throws SQLException {
        if (!isTableExist(obj.getClass())) {
            createTableIfNotExist(obj.getClass());
        }
        return replace(obj);
    }

    public long insertOrUpdateList(List list) throws SQLException {
        long jReplaceOrThrow = -1;
        if (list == null || list.size() <= 0 || list.get(0) == null) {
            return -1L;
        }
        Object obj = list.get(0);
        if (!isTableExist(obj.getClass())) {
            createTableIfNotExist(obj.getClass());
        }
        Class<?> cls = obj.getClass();
        DBTable dBTable = (DBTable) cls.getAnnotation(DBTable.class);
        String simpleName = (dBTable == null || TextUtils.isEmpty(dBTable.tableName())) ? cls.getSimpleName() : dBTable.tableName();
        SQLiteDatabase writableDatabase = getWritableDatabase();
        this.tempDB = writableDatabase;
        writableDatabase.beginTransaction();
        try {
            for (Object obj2 : list) {
                jReplaceOrThrow = this.tempDB.replaceOrThrow(simpleName, null, checkContentValues(obj2 instanceof DBSuperEntity ? ((DBSuperEntity) obj2).getFieldsMap() : EntityReflect.getContentValues(obj2)));
            }
            this.tempDB.setTransactionSuccessful();
            return jReplaceOrThrow;
        } finally {
            this.tempDB.endTransaction();
        }
    }

    public boolean isTableExist(Class<?> cls) {
        Cursor cursorRawQuery = null;
        boolean z = false;
        try {
            try {
                SQLiteDatabase readableDatabase = getReadableDatabase();
                this.tempDB = readableDatabase;
                cursorRawQuery = readableDatabase.rawQuery(DBSqlFactory.getTableExistSql(cls), null);
                if (cursorRawQuery.moveToNext()) {
                    if (cursorRawQuery.getInt(0) > 0) {
                        z = true;
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
                if (cursorRawQuery != null) {
                }
            }
            return z;
        } finally {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        }
    }

    @Override
    public void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
        List<JSONObject> dBStructFromCfg = DBSqlFactory.getDBStructFromCfg(this.context);
        if (dBStructFromCfg == null || dBStructFromCfg.size() <= 0) {
            return;
        }
        JSONObject jSONObject = dBStructFromCfg.get(0);
        if (jSONObject.optInt("version") > 1) {
            return;
        }
        String strOptString = jSONObject.optString("sql");
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        String[] strArrSplit = strOptString.split(";");
        sQLiteDatabase.beginTransaction();
        for (String str : strArrSplit) {
            if (!TextUtils.isEmpty(str)) {
                try {
                    sQLiteDatabase.execSQL(str);
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
        onUpgrade(sQLiteDatabase, 2, this.newVersion);
    }

    @Override
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
        if (!sQLiteDatabase.inTransaction()) {
            sQLiteDatabase.beginTransaction();
        }
        if (i2 <= i) {
            sQLiteDatabase.setTransactionSuccessful();
            sQLiteDatabase.endTransaction();
            return;
        }
        List<JSONObject> dBStructFromCfg = DBSqlFactory.getDBStructFromCfg(this.context);
        for (int i3 = 0; i3 < dBStructFromCfg.size(); i3++) {
            JSONObject jSONObject = dBStructFromCfg.get(i3);
            int iOptInt = jSONObject.optInt("version");
            if (i < iOptInt) {
                if (iOptInt > i2) {
                    break;
                }
                String strOptString = jSONObject.optString("sql");
                if (!TextUtils.isEmpty(strOptString)) {
                    for (String str : strOptString.split(";")) {
                        if (!TextUtils.isEmpty(str)) {
                            try {
                                sQLiteDatabase.execSQL(str);
                            } catch (SQLException e) {
                                e.printStackTrace();
                            }
                        }
                    }
                }
            }
        }
        sQLiteDatabase.setTransactionSuccessful();
        sQLiteDatabase.endTransaction();
    }

    public <T> List<T> query(Class<?> cls, ContentValues contentValues) {
        return query(cls, contentValues, null, null, null);
    }

    public <T> List<T> query(Class<?> cls, ContentValues contentValues, String str, String str2, String str3) {
        if (!isTableExist(cls)) {
            return new ArrayList();
        }
        DBTable dBTable = (DBTable) cls.getAnnotation(DBTable.class);
        String simpleName = (dBTable == null || TextUtils.isEmpty(dBTable.tableName())) ? cls.getSimpleName() : dBTable.tableName();
        SQLiteDatabase readableDatabase = getReadableDatabase();
        this.tempDB = readableDatabase;
        return parseCursor(readableDatabase.query(simpleName, null, DBSqlFactory.parseMapConditions(contentValues, true), null, str, null, str2, str3), cls);
    }

    public <T> List<T> query(Class<?> cls, ContentValues contentValues, String[] strArr, String[] strArr2, boolean[] zArr, int i, int i2) {
        String[] constaints = DBSqlFactory.getConstaints(strArr, strArr2, zArr, i, i2);
        return query(cls, contentValues, constaints[2], constaints[0], constaints[1]);
    }

    public <T> List<T> query(T t) {
        return query(t, null, null, null);
    }

    public List<Map<String, Object>> query(Object obj, Object obj2) {
        return rawQuery(DBSqlFactory.getQueryMultiSql(obj, obj2), null);
    }

    public <T> List<T> query(T t, String str, String str2, String str3) {
        return query(t.getClass(), t instanceof DBSuperEntity ? ((DBSuperEntity) t).getFieldsMap() : EntityReflect.getContentValues(t), str, str2, str3);
    }

    public <T> List<T> query(T t, String[] strArr, String[] strArr2, boolean[] zArr, int i, int i2) {
        String[] constaints = DBSqlFactory.getConstaints(strArr, strArr2, zArr, i, i2);
        return query(t, constaints[2], constaints[0], constaints[1]);
    }

    public <T> List<T> queryList(Class<T> cls, List<ContentValues> list) {
        return queryList(cls, list, null, null, null);
    }

    public <T> List<T> queryList(Class<T> cls, List<ContentValues> list, String str, String str2, String str3) {
        ArrayList arrayList = new ArrayList();
        if (list == null || list.size() <= 0 || list.get(0) == null) {
            return arrayList;
        }
        if (!isTableExist(cls)) {
            return new ArrayList();
        }
        DBTable dBTable = (DBTable) cls.getAnnotation(DBTable.class);
        String simpleName = (dBTable == null || TextUtils.isEmpty(dBTable.tableName())) ? cls.getSimpleName() : dBTable.tableName();
        SQLiteDatabase readableDatabase = getReadableDatabase();
        this.tempDB = readableDatabase;
        return parseCursor(readableDatabase.query(simpleName, null, DBSqlFactory.parseListConditions(list), null, str, null, str2, str3), cls);
    }

    public <T> List<T> queryList(Class<T> cls, List<ContentValues> list, String[] strArr, String[] strArr2, boolean[] zArr, int i, int i2) {
        String[] constaints = DBSqlFactory.getConstaints(strArr, strArr2, zArr, i, i2);
        return queryList(cls, list, constaints[2], constaints[0], constaints[1]);
    }

    public <T> List<T> queryList(List<T> list) {
        return queryList(list, null, null, null);
    }

    public <T> List<T> queryList(List<T> list, String str, String str2, String str3) {
        ArrayList arrayList = new ArrayList();
        if (list == null || list.size() <= 0 || list.get(0) == null) {
            return arrayList;
        }
        Class<?> cls = list.get(0).getClass();
        if (!isTableExist(cls)) {
            return new ArrayList();
        }
        DBTable dBTable = (DBTable) cls.getAnnotation(DBTable.class);
        String simpleName = (dBTable == null || TextUtils.isEmpty(dBTable.tableName())) ? cls.getSimpleName() : dBTable.tableName();
        SQLiteDatabase readableDatabase = getReadableDatabase();
        this.tempDB = readableDatabase;
        return parseCursor(readableDatabase.query(simpleName, null, DBSqlFactory.parseListConditions(list), null, str, null, str2, str3), cls);
    }

    public <T> List<T> queryList(List<T> list, String[] strArr, String[] strArr2, boolean[] zArr, int i, int i2) {
        String[] constaints = DBSqlFactory.getConstaints(strArr, strArr2, zArr, i, i2);
        return queryList(list, constaints[2], constaints[0], constaints[1]);
    }

    public List<Map<String, Object>> rawQuery(String str, String[] strArr) {
        ArrayList arrayList = new ArrayList();
        SQLiteDatabase readableDatabase = getReadableDatabase();
        this.tempDB = readableDatabase;
        Cursor cursorRawQuery = readableDatabase.rawQuery(str, strArr);
        return cursorRawQuery == null ? arrayList : parseCursor(cursorRawQuery);
    }

    public int update(Class<?> cls, ContentValues contentValues, ContentValues contentValues2) {
        return update(cls, contentValues, contentValues2, false);
    }

    public int update(Object obj, Object obj2) {
        return update(obj.getClass(), obj instanceof DBSuperEntity ? ((DBSuperEntity) obj).getFieldsMap() : EntityReflect.getContentValues(obj), obj2 instanceof DBSuperEntity ? ((DBSuperEntity) obj2).getFieldsMap() : EntityReflect.getContentValues(obj2), true);
    }
}
