package com.xuehai.launcher.data;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.xuehai.launcher.assist.AssistNotify;
import com.xuehai.launcher.library.advert.AdvertEntity;
import com.zaze.utils.JsonUtil;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class CheckDataEntity {
    private JSONObject appModules;
    private JSONObject apps;
    private AssistNotify assist;
    private JSONObject config;
    private List<CountDown> countDowns;
    private JSONObject eyeShield;
    private List<DeviceLicense> sdkLicenses;
    private AdvertEntity survey;

    public static CheckDataEntity parser(String str) {
        CheckDataEntity checkDataEntity = new CheckDataEntity();
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("assist");
            if (jSONObjectOptJSONObject != null) {
                checkDataEntity.assist = AssistNotify.parseJsonObject(jSONObjectOptJSONObject);
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("survey");
            if (jSONObjectOptJSONObject2 != null) {
                checkDataEntity.survey = (AdvertEntity) JsonUtil.parseJson(jSONObjectOptJSONObject2.toString(), AdvertEntity.class);
            }
            checkDataEntity.config = jSONObject.optJSONObject("config");
            checkDataEntity.apps = jSONObject.optJSONObject("apps");
            checkDataEntity.eyeShield = jSONObject.optJSONObject("eyeShield");
            checkDataEntity.appModules = jSONObject.optJSONObject("appModules");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("sdkLicenses");
            if (jSONArrayOptJSONArray != null) {
                checkDataEntity.sdkLicenses = JsonUtil.parseJsonArrayToList(jSONArrayOptJSONArray, new TypeToken<List<DeviceLicense>>() {
                }.getType());
            }
            String strOptString = jSONObject.optString("countDowns");
            if (TextUtils.isEmpty(strOptString)) {
                checkDataEntity.countDowns = new ArrayList();
            } else {
                checkDataEntity.countDowns = (List) new Gson().fromJson(strOptString, new TypeToken<List<CountDown>>() {
                }.getType());
            }
            return checkDataEntity;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public JSONObject getAppModules() {
        return this.appModules;
    }

    public JSONObject getApps() {
        return this.apps;
    }

    public AssistNotify getAssist() {
        return this.assist;
    }

    public JSONObject getConfig() {
        return this.config;
    }

    public List<CountDown> getCountDowns() {
        return this.countDowns;
    }

    public JSONObject getEyeShield() {
        return this.eyeShield;
    }

    public List<DeviceLicense> getSdkLicenses() {
        return this.sdkLicenses;
    }

    public AdvertEntity getSurvey() {
        return this.survey;
    }

    public void setAppModules(JSONObject jSONObject) {
        this.appModules = jSONObject;
    }

    public void setApps(JSONObject jSONObject) {
        this.apps = jSONObject;
    }

    public void setAssist(AssistNotify assistNotify) {
        this.assist = assistNotify;
    }

    public void setConfig(JSONObject jSONObject) {
        this.config = jSONObject;
    }

    public void setCountDown(List<CountDown> list) {
        this.countDowns = list;
    }

    public void setEyeShield(JSONObject jSONObject) {
        this.eyeShield = jSONObject;
    }

    public void setSdkLicenses(List<DeviceLicense> list) {
        this.sdkLicenses = list;
    }

    public void setSurvey(AdvertEntity advertEntity) {
        this.survey = advertEntity;
    }
}
