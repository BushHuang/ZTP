package com.xh.inputmethod;

import android.app.Application;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.widget.TextView;
import com.xh.inputmethod.constant.BooleanExtras;
import com.xh.inputmethod.model.IMEConfigModel;
import com.xh.inputmethod.util.FileUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

public class InputMethodConfig {
    private static final String CONFIG_FILE_FOLDER = "XHInputMethodConfigs";
    private static final String CONFIG_FILE_NAME = "config";
    private static final String XUE_HAI_FOLDER = "xuehai";
    private static InputMethodConfig inputMethodConfig;
    private JSONObject jsonObject;
    private String packageName;

    private InputMethodConfig(String str) throws IOException {
        this.packageName = str;
        String config = readConfig(str);
        if (TextUtils.isEmpty(config)) {
            this.jsonObject = new JSONObject();
            return;
        }
        try {
            this.jsonObject = new JSONObject(config);
        } catch (JSONException e) {
            this.jsonObject = new JSONObject();
            e.printStackTrace();
        }
    }

    public static void addIMEConfigChangeListener(final Application application, final IMEConfigChangeListener iMEConfigChangeListener) {
        application.getContentResolver().registerContentObserver(InputConfigProvider.CONFIG_CONTENT_URI, true, new ContentObserver(new Handler()) {
            @Override
            public void onChange(boolean z, Uri uri) {
                Cursor cursorQuery = application.getContentResolver().query(uri, null, null, null, null);
                IMEConfigModel.Builder builder = new IMEConfigModel.Builder();
                while (cursorQuery.moveToNext()) {
                    String string = cursorQuery.getString(cursorQuery.getColumnIndex("cursor_name"));
                    String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("cursor_value"));
                    char c = 65535;
                    int iHashCode = string.hashCode();
                    if (iHashCode != -1592280949) {
                        if (iHashCode != 396356410) {
                            if (iHashCode == 939513759 && string.equals("candidatesCount")) {
                                c = 1;
                            }
                        } else if (string.equals("needSuggestion")) {
                            c = 2;
                        }
                    } else if (string.equals("InputKeyboardType")) {
                        c = 0;
                    }
                    if (c == 0) {
                        builder.setKeyboardType(Integer.parseInt(string2));
                    } else if (c == 1) {
                        builder.setCandidatesCount(Integer.parseInt(string2));
                    } else if (c == 2) {
                        builder.setNeedSuggestion(Boolean.parseBoolean(string2));
                    }
                }
                iMEConfigChangeListener.onIMEConfigChanged(builder.build());
            }
        });
    }

    public static void changeKeyboardTypeForQuestionType(Context context, IMEConfigModel iMEConfigModel) {
        try {
            ContentResolver contentResolver = context.getApplicationContext().getContentResolver();
            ContentValues contentValues = new ContentValues();
            contentValues.put("InputKeyboardType", Integer.valueOf(iMEConfigModel.getKeyboardType()));
            contentValues.put("candidatesCount", Integer.valueOf(iMEConfigModel.getCandidatesCount()));
            contentValues.put("needSuggestion", Boolean.valueOf(iMEConfigModel.isNeedSuggestion()));
            contentResolver.insert(InputConfigProvider.CONFIG_CONTENT_URI, contentValues);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static boolean checkTarget(TextView textView) {
        return textView == null;
    }

    public static synchronized InputMethodConfig getInstance(Context context) {
        if (inputMethodConfig == null) {
            inputMethodConfig = new InputMethodConfig(context.getPackageName());
        }
        return inputMethodConfig;
    }

    private static String initConfigFilePath(String str) {
        return FileUtils.getSDCardRoot() + "xuehai" + File.separator + "XHInputMethodConfigs" + File.separator + str + File.separator + "config";
    }

    public static String readConfig(String str) throws IOException {
        File file = new File(initConfigFilePath(str));
        if (!file.exists()) {
            return null;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[fileInputStream.available()];
            str = fileInputStream.read(bArr) != -1 ? new String(bArr) : null;
            fileInputStream.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        return str;
    }

    public static boolean updateCandidatesSize(TextView textView, int i) {
        if (checkTarget(textView)) {
            return false;
        }
        if (i < 1) {
            i = 1;
        }
        if (i > 5) {
            i = 5;
        }
        textView.getInputExtras(true).putInt("CandidateSize", i);
        return true;
    }

    private void updateConfigObject(String str, Object obj) throws JSONException, IOException {
        try {
            this.jsonObject.put(str, obj);
            updateConfigsToFile();
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private boolean updateConfigsToFile() throws IOException {
        File file = new File(initConfigFilePath(this.packageName));
        File file2 = new File(file.getParent());
        if (!file2.exists() && !file2.mkdirs()) {
            return false;
        }
        if (file.exists() && !file.delete()) {
            return false;
        }
        try {
            if (!file.createNewFile()) {
                return false;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        FileUtils.writeStringToFile(file, this.jsonObject.toString());
        return true;
    }

    public static boolean updateInputExtras(TextView textView, int i) {
        if (checkTarget(textView)) {
            return false;
        }
        textView.getInputExtras(true).putInt("InputKeyboardType", i);
        return true;
    }

    public static boolean updateInputExtras(TextView textView, BooleanExtras booleanExtras, boolean z) {
        if (checkTarget(textView)) {
            return false;
        }
        textView.getInputExtras(true).putBoolean(booleanExtras.value, z);
        return true;
    }

    public static boolean updateInputLevelExtras(TextView textView, int i) {
        if (checkTarget(textView)) {
            return false;
        }
        textView.getInputExtras(true).putInt("KeyboardTypeLevel", i);
        return true;
    }

    public void clearConfig() {
        FileUtils.deleteFile(initConfigFilePath(this.packageName));
    }

    public void updateConfig(BooleanExtras booleanExtras, boolean z) throws JSONException, IOException {
        updateConfigObject(booleanExtras.value, Boolean.valueOf(z));
    }
}
