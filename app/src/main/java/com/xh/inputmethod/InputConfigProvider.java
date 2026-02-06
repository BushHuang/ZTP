package com.xh.inputmethod;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import com.xh.inputmethod.model.IMEConfigModel;

public class InputConfigProvider extends ContentProvider {
    public static final String AUTHORITY = "InputMethodConfig";
    public static final Uri BASE_CONTENT_URI = Uri.parse("content://InputMethodConfig");
    public static final Uri CONFIG_CONTENT_URI = Uri.parse("content://InputMethodConfig/InputMethodConfig");
    public static final String CURSOR_COLUMN_NAME = "cursor_name";
    public static final String CURSOR_COLUMN_VALUE = "cursor_value";
    public static final int INPUTCONFIG = 1;
    public static final String INPUTMETHODCONFIG = "InputMethodConfig";
    private static final UriMatcher URI_MATCHER;
    static IMEConfigModel configModel;

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        URI_MATCHER = uriMatcher;
        uriMatcher.addURI("InputMethodConfig", "InputMethodConfig", 1);
    }

    @Override
    public int delete(Uri uri, String str, String[] strArr) {
        throw new UnsupportedOperationException("不允许删除数据");
    }

    @Override
    public String getType(Uri uri) {
        URI_MATCHER.match(uri);
        return null;
    }

    @Override
    public Uri insert(Uri uri, ContentValues contentValues) {
        if (URI_MATCHER.match(uri) == 1) {
            configModel = new IMEConfigModel.Builder().setKeyboardType(contentValues.getAsInteger("InputKeyboardType").intValue()).setCandidatesCount(contentValues.getAsInteger("candidatesCount").intValue()).setNeedSuggestion(contentValues.getAsBoolean("needSuggestion").booleanValue()).build();
            getContext().getContentResolver().notifyChange(uri, null);
        }
        return null;
    }

    @Override
    public boolean onCreate() {
        return true;
    }

    @Override
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        MatrixCursor matrixCursor = new MatrixCursor(new String[]{"cursor_name", "cursor_value"});
        try {
            if (URI_MATCHER.match(uri) == 1) {
                Object[] objArr = {"InputKeyboardType", String.valueOf(configModel.getKeyboardType())};
                matrixCursor.addRow(objArr);
                objArr[0] = "candidatesCount";
                objArr[1] = String.valueOf(configModel.getCandidatesCount());
                matrixCursor.addRow(objArr);
                objArr[0] = "needSuggestion";
                objArr[1] = String.valueOf(configModel.isNeedSuggestion());
                matrixCursor.addRow(objArr);
            }
            return matrixCursor;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new UnsupportedOperationException("不允许更新数据");
    }
}
