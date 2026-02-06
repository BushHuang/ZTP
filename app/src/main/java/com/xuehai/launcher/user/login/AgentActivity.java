package com.xuehai.launcher.user.login;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import com.xuehai.launcher.data.util.ProviderUtil;
import com.xuehai.launcher.user.R;
import com.xuehai.provider.core.dto.CPVDUser;
import com.zaze.utils.EncryptionUtil;
import com.zaze.utils.config.ConfigHelper;
import org.json.JSONObject;

public class AgentActivity extends Activity {
    public static final String KEY_ERROR_CODE = "key_error_code";
    public static final String KEY_ERROR_DETAIL = "key_error_detail";
    public static final String KEY_ERROR_MSG = "key_error_msg";
    public static final String KEY_REQUEST_CODE = "key_request_code";
    public static final String KEY_RESPONSE = "key_response";
    private String appId = "";
    private String appSecret = "";

    private void setResultData(boolean z, String str, int i) {
        Intent intent = new Intent();
        if (!z) {
            intent.putExtra("key_error_code", i);
            intent.putExtra("key_error_msg", str);
            intent.putExtra("key_error_detail", str);
            setResult(0, intent);
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("userId", 11111);
            String strOptString = jSONObject.optString("username", "未知");
            String strOptString2 = jSONObject.optString("schoolName", "未知");
            String md5 = EncryptionUtil.getMD5(String.valueOf(iOptInt));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("ret", i);
            jSONObject2.put("openid", md5);
            jSONObject2.put("expires_in", 172800000L);
            jSONObject2.put("access_token", EncryptionUtil.getMD5(Base64.encode(String.valueOf(iOptInt).getBytes(), 0)));
            intent.putExtra("key_response", jSONObject2.toString());
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("username", strOptString);
            jSONObject3.put("schoolName", strOptString2);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("appId", this.appId);
            jSONObject4.put("appSecret", this.appSecret);
            jSONObject4.put("userInfo", jSONObject3.toString());
            ConfigHelper.newInstance("/sdcard/xuehai/open/openInfo.ini").setProperty(EncryptionUtil.getMD5(this.appId + "_" + this.appSecret + "_" + md5), new String(Base64.encode(jSONObject4.toString().getBytes(), 0)));
        } catch (Throwable th) {
            th.printStackTrace();
        }
        setResult(-1, intent);
    }

    @Override
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_agent);
        this.appId = getIntent().getStringExtra("appId");
        this.appSecret = getIntent().getStringExtra("appSecret");
        findViewById(R.id.agent_login_btn).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                CPVDUser cPVDUserLoadUser = ProviderUtil.loadUser(AgentActivity.this);
                if (cPVDUserLoadUser != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("userId", cPVDUserLoadUser.getUserId());
                        jSONObject.put("username", cPVDUserLoadUser.getUsername());
                        jSONObject.put("schoolName", cPVDUserLoadUser.getSchoolName());
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    AgentActivity.this.setResultData(true, jSONObject.toString(), 200);
                } else {
                    AgentActivity.this.setResultData(false, "智通平台已掉线,请重新登录", -1000);
                }
                AgentActivity.this.finish();
            }
        });
    }
}
