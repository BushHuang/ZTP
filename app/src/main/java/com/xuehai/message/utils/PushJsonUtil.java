package com.xuehai.message.utils;

import com.google.gson.Gson;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;
import java.util.Vector;
import org.json.JSONArray;

public class PushJsonUtil {
    private static String decode(String str) {
        return str;
    }

    public static <T> String objToJson(T t) {
        if (t == null) {
            return null;
        }
        try {
            return new Gson().toJson(t);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static <T> T parseJson(String str, Class<T> cls) {
        if (str != null && cls != null) {
            try {
                return (T) new Gson().fromJson(decode(str), (Class) cls);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return null;
    }

    public static <T> List<T> parseJsonToList(String str, Type type) {
        List<T> jsonToListHasNull = parseJsonToListHasNull(str, type);
        if (jsonToListHasNull != null) {
            Vector vector = new Vector();
            vector.add(null);
            jsonToListHasNull.removeAll(vector);
        }
        return jsonToListHasNull;
    }

    public static <T> List<T> parseJsonToListHasNull(String str, Type type) {
        if (str != null && type != null) {
            try {
                return (List) new Gson().fromJson(decode(str), type);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return null;
    }

    public static <T> JSONArray toJsonArray(Collection<T> collection) {
        JSONArray jSONArray = new JSONArray();
        if (collection != null) {
            for (T t : collection) {
                if (t != null) {
                    jSONArray.put(t);
                }
            }
        }
        return jSONArray;
    }

    public static <T> JSONArray toJsonArray(T[] tArr) {
        JSONArray jSONArray = new JSONArray();
        if (tArr != null) {
            for (T t : tArr) {
                if (t != null) {
                    jSONArray.put(t);
                }
            }
        }
        return jSONArray;
    }
}
