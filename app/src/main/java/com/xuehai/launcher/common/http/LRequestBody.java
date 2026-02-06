package com.xuehai.launcher.common.http;

import org.json.JSONArray;
import org.json.JSONObject;

public class LRequestBody {
    private LRequestBody() {
    }

    public static LRequestBody create(final Object obj) {
        return new LRequestBody() {
            {
                super();
            }

            @Override
            public String getContent() {
                Object obj2 = obj;
                if (obj2 instanceof String) {
                    return (String) obj2;
                }
                if ((obj2 instanceof JSONObject) || (obj2 instanceof JSONArray)) {
                    return obj2.toString();
                }
                return null;
            }
        };
    }

    public String getContent() {
        return null;
    }
}
