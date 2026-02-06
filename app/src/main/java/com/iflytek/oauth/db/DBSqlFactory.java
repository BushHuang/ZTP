package com.iflytek.oauth.db;

import android.content.ContentValues;
import android.content.Context;
import android.text.TextUtils;
import com.iflytek.oauth.db.annotation.DBField;
import com.iflytek.oauth.db.annotation.DBTable;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class DBSqlFactory {
    public static String[] getConstaints(String[] strArr, String[] strArr2, boolean[] zArr, int i, int i2) {
        StringBuffer stringBuffer = new StringBuffer();
        if (strArr != null) {
            for (String str : strArr) {
                if (str != null) {
                    stringBuffer.append(str);
                    stringBuffer.append(',');
                }
            }
            if (stringBuffer.charAt(stringBuffer.length() - 1) == ',') {
                stringBuffer.deleteCharAt(stringBuffer.length() - 1);
            }
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        for (int i3 = 0; i3 < strArr2.length; i3++) {
            if (strArr2[i3] != null) {
                stringBuffer2.append(strArr2[i3]);
                if (zArr == null || zArr.length <= i3 || zArr[i3]) {
                    stringBuffer2.append(" ASC");
                } else {
                    stringBuffer2.append(" DESC");
                }
                stringBuffer2.append(",");
            }
        }
        if (stringBuffer2.charAt(stringBuffer2.length() - 1) == ',') {
            stringBuffer2.deleteCharAt(stringBuffer2.length() - 1);
        }
        StringBuffer stringBuffer3 = new StringBuffer();
        if (i2 > 0) {
            if (i > 0) {
                stringBuffer3.append(i);
                stringBuffer3.append(',');
            }
            stringBuffer3.append(i2);
        }
        return new String[]{stringBuffer2.toString(), stringBuffer3.toString(), stringBuffer.toString()};
    }

    public static String getCreateTableSql(Class<?> cls) {
        String strDefaultValue;
        boolean zUnique;
        int i;
        boolean zPrimaryKey;
        boolean zIsAutoCreamed;
        boolean zCanBeNull;
        StringBuffer stringBuffer = new StringBuffer();
        DBTable dBTable = (DBTable) cls.getAnnotation(DBTable.class);
        String simpleName = (dBTable == null || TextUtils.isEmpty(dBTable.tableName())) ? cls.getSimpleName() : dBTable.tableName();
        stringBuffer.append("CREATE TABLE IF NOT EXISTS ");
        stringBuffer.append(simpleName);
        stringBuffer.append(" (");
        boolean z = false;
        for (Field field : cls.getDeclaredFields()) {
            if (!Modifier.isStatic(field.getModifiers()) && !Modifier.isFinal(field.getModifiers())) {
                String name = field.getName();
                DBField dBField = (DBField) field.getAnnotation(DBField.class);
                String str = "";
                if (dBField != null) {
                    if (!TextUtils.isEmpty(dBField.columnName().trim())) {
                        name = dBField.columnName().trim();
                    }
                    int iDataSize = dBField.dataSize();
                    String strDataType = dBField.dataType();
                    strDefaultValue = dBField.defaultValue();
                    zPrimaryKey = dBField.primaryKey();
                    zIsAutoCreamed = dBField.isAutoCreamed();
                    zCanBeNull = dBField.canBeNull();
                    zUnique = dBField.unique();
                    i = iDataSize;
                    str = strDataType;
                } else {
                    strDefaultValue = "";
                    zUnique = false;
                    i = 0;
                    zPrimaryKey = false;
                    zIsAutoCreamed = false;
                    zCanBeNull = true;
                }
                if (TextUtils.isEmpty(str)) {
                    Class<?> type = field.getType();
                    if (type == String.class) {
                        if (i <= 0) {
                            i = 64;
                        }
                        str = i < 200 ? "VARCHAR" : "TEXT";
                    } else if (type == Boolean.class || type == Boolean.TYPE) {
                        str = "NUMERIC";
                    } else if (type == Integer.class || type == Integer.TYPE || type == Long.class || type == Long.TYPE) {
                        str = "INTEGER";
                    } else if (type == Double.class || type == Double.TYPE || type == Float.TYPE || type == Float.class) {
                        str = "REAL";
                    } else if (type == Array.class) {
                        str = "BLOB";
                    }
                }
                stringBuffer.append(name + " ");
                stringBuffer.append(str);
                if (i > 0 && i < 200) {
                    stringBuffer.append("(" + i + ")");
                }
                if (!z && zPrimaryKey) {
                    stringBuffer.append(" PRIMARY KEY");
                    if (zIsAutoCreamed || "INTEGER".equals(str)) {
                        stringBuffer.append(" AUTOINCREMENT");
                    }
                    z = true;
                }
                if (!TextUtils.isEmpty(strDefaultValue)) {
                    stringBuffer.append(" DEFAULT ");
                    if (strDefaultValue instanceof String) {
                        stringBuffer.append("'");
                        stringBuffer.append(strDefaultValue);
                        stringBuffer.append("'");
                    } else {
                        stringBuffer.append(strDefaultValue);
                    }
                }
                if (!zCanBeNull) {
                    stringBuffer.append(" NOT NULL");
                }
                if (zUnique) {
                    stringBuffer.append(" UNIQUE");
                }
                stringBuffer.append(",");
            }
        }
        if (stringBuffer.charAt(stringBuffer.length() - 1) == ',') {
            stringBuffer.deleteCharAt(stringBuffer.length() - 1);
        }
        stringBuffer.append(") ");
        return stringBuffer.toString();
    }

    public static List<JSONObject> getDBStructFromCfg(Context context) {
        String strReplaceAll = getFromAssets(context, "db/db_struct.cfg").replaceAll("<!--([\\w\\W]*)-->", "");
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(strReplaceAll).optJSONArray("versions");
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                arrayList.add(jSONArrayOptJSONArray.optJSONObject(i));
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        Collections.sort(arrayList, new Comparator<JSONObject>() {
            @Override
            public int compare(JSONObject jSONObject, JSONObject jSONObject2) {
                return jSONObject.optInt("version") - jSONObject2.optInt("version");
            }
        });
        return arrayList;
    }

    public static String getDropTableSql(Class<?> cls) {
        StringBuffer stringBuffer = new StringBuffer();
        DBTable dBTable = (DBTable) cls.getAnnotation(DBTable.class);
        String simpleName = (dBTable == null || TextUtils.isEmpty(dBTable.tableName())) ? cls.getSimpleName() : dBTable.tableName();
        stringBuffer.append("DROP TABLE ");
        stringBuffer.append(simpleName);
        return stringBuffer.toString();
    }

    private static String getFromAssets(Context context, String str) throws IOException {
        StringBuffer stringBuffer = new StringBuffer();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getResources().getAssets().open(str)));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                stringBuffer.append(line);
            }
            bufferedReader.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return stringBuffer.toString();
    }

    private static String getNonullKey(Object obj) {
        ContentValues fieldsMap = obj instanceof DBSuperEntity ? ((DBSuperEntity) obj).getFieldsMap() : EntityReflect.getContentValues(obj);
        Iterator<String> it = fieldsMap.keySet().iterator();
        String next = "";
        while (it.hasNext()) {
            next = it.next();
            if (fieldsMap.get(next) != null && !fieldsMap.get(next).equals("")) {
                break;
            }
        }
        return next;
    }

    public static String getQueryMultiSql(Object obj, Object obj2) {
        StringBuffer stringBuffer = new StringBuffer();
        Class<?> cls = obj.getClass();
        DBTable dBTable = (DBTable) cls.getAnnotation(DBTable.class);
        String simpleName = (dBTable == null || TextUtils.isEmpty(dBTable.tableName())) ? cls.getSimpleName() : dBTable.tableName();
        DBTable dBTable2 = (DBTable) obj2.getClass().getAnnotation(DBTable.class);
        String simpleName2 = (dBTable == null || TextUtils.isEmpty(dBTable2.tableName())) ? cls.getSimpleName() : dBTable2.tableName();
        stringBuffer.append("SELECT * FROM ");
        stringBuffer.append(simpleName);
        stringBuffer.append(" INNER JOIN ");
        stringBuffer.append(simpleName2);
        stringBuffer.append(" ON ");
        String nonullKey = getNonullKey(obj);
        String nonullKey2 = getNonullKey(obj2);
        stringBuffer.append(simpleName);
        stringBuffer.append('.');
        stringBuffer.append(nonullKey);
        stringBuffer.append('=');
        stringBuffer.append(simpleName2);
        stringBuffer.append('.');
        stringBuffer.append(nonullKey2);
        return stringBuffer.toString();
    }

    public static String getTableExistSql(Class<?> cls) {
        StringBuffer stringBuffer = new StringBuffer();
        DBTable dBTable = (DBTable) cls.getAnnotation(DBTable.class);
        String simpleName = (dBTable == null || TextUtils.isEmpty(dBTable.tableName())) ? cls.getSimpleName() : dBTable.tableName();
        stringBuffer.append("select count(*) as c from sqlite_master where type ='table' and ");
        stringBuffer.append("name ='");
        stringBuffer.append(simpleName.trim());
        stringBuffer.append("'");
        return stringBuffer.toString();
    }

    public static String parseListConditions(List<?> list) {
        ContentValues fieldsMap;
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < list.size(); i++) {
            Object obj = list.get(i);
            if (obj != null) {
                boolean z = true;
                if (obj instanceof ContentValues) {
                    fieldsMap = (ContentValues) obj;
                    z = false;
                } else {
                    fieldsMap = obj instanceof DBSuperEntity ? ((DBSuperEntity) obj).getFieldsMap() : EntityReflect.getContentValues(obj);
                }
                if (fieldsMap != null) {
                    stringBuffer.append("(");
                    stringBuffer.append(parseMapConditions(fieldsMap, z));
                    stringBuffer.append(") OR ");
                }
            }
        }
        if (stringBuffer.lastIndexOf(" OR ") == stringBuffer.length() - 4) {
            stringBuffer.delete(stringBuffer.length() - 4, stringBuffer.length());
        }
        return stringBuffer.toString();
    }

    public static String parseMapConditions(ContentValues contentValues, boolean z) {
        StringBuffer stringBuffer = new StringBuffer();
        if (contentValues == null) {
            return stringBuffer.toString();
        }
        for (String str : contentValues.keySet()) {
            Object objValueOf = contentValues.get(str);
            Pattern patternCompile = Pattern.compile("[0\\.]+");
            if (z) {
                if (objValueOf != null && (!(objValueOf instanceof Number) || !patternCompile.matcher(String.valueOf(objValueOf)).matches())) {
                    if (!(objValueOf instanceof String) || !TextUtils.isEmpty((String) objValueOf)) {
                    }
                }
            }
            if (objValueOf instanceof Boolean) {
                objValueOf = Integer.valueOf(((Boolean) objValueOf).booleanValue() ? 1 : 0);
            }
            stringBuffer.append(str);
            stringBuffer.append('=');
            if (objValueOf instanceof String) {
                stringBuffer.append("'");
                stringBuffer.append(objValueOf);
                stringBuffer.append("'");
            } else if (objValueOf instanceof Date) {
                stringBuffer.append(((Date) objValueOf).getTime());
            } else {
                stringBuffer.append(objValueOf);
            }
            stringBuffer.append(" AND ");
        }
        if (stringBuffer.lastIndexOf(" AND ") == stringBuffer.length() - 5) {
            stringBuffer.delete(stringBuffer.length() - 5, stringBuffer.length());
        }
        return stringBuffer.toString();
    }
}
