package com.xuehai.message.utils;

import android.os.Environment;
import android.text.TextUtils;
import com.xuehai.message.sdk.entity.BuryType;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class RecordUtil {
    public static String PATH = Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + "push.txt";
    public static SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    public static void setBury(BuryType buryType, String str) throws IOException {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(sdf.format(new Date()));
        stringBuffer.append("   ");
        stringBuffer.append(buryType.getName());
        if (!TextUtils.isEmpty(str)) {
            stringBuffer.append(":");
            stringBuffer.append(str);
        }
        write(stringBuffer.toString());
    }

    public static void write(String str) throws IOException {
        try {
            FileWriter fileWriter = new FileWriter(new File(PATH), true);
            fileWriter.append((CharSequence) str).append((CharSequence) "\n");
            fileWriter.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
