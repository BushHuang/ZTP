package com.xuehai.launcher.data.util;

import com.xh.xhcore.common.statistic.BuryEvent;
import com.xh.xhcore.common.statistic.ConstStatistics;
import com.xh.xhcore.common.statistic.DataCollectionUtil;
import com.zaze.utils.date.DateUtil;
import org.json.JSONException;
import org.json.JSONObject;

public class BuryUtil {
    public static final String ABNORMAL_CANCEL = "非正常结束护眼模式";
    public static final String CHOICE_AVATAR = "点击列表中的头像";
    public static final int CHOICE_AVATAR_TYPE = 2202;
    public static final String CLICK_AVATAR = "点击更换头像";
    public static final int CLICK_AVATAR_TYPE = 2201;
    private static final String FIRST_CANCEL = "忽略首次护眼弹窗";
    private static final String FIRST_DIALOG = "首次护眼弹窗";
    private static final String FIRST_ENTER = "首次弹窗进入护眼";
    public static final String NORMAL_CANCEL = "正常结束护眼模式";
    private static final String SECOND_CANCEL = "忽略二次护眼弹窗";
    private static final String SECOND_DIALOG = "二次护眼弹窗";
    private static final String SECOND_ENTER = "二次弹窗进入护眼";
    public static final String SET_AVATAR = "成功更换头像";
    public static final int SET_AVATAR_TYPE = 2203;
    public static final String SHUTDOWN_CANCEL = "关机结束护眼模式";
    private static final String THIRD_CANCEL = "忽略三次护眼弹窗";
    private static final String THIRD_DIALOG = "三次护眼弹窗";
    private static final String THIRD_ENTER = "三次弹窗进入护眼";
    public static final String[] DIALOG_ARRAY = {"首次护眼弹窗", "二次护眼弹窗", "三次护眼弹窗"};
    public static final String[] CANCEL_ARRAY = {"忽略首次护眼弹窗", "忽略二次护眼弹窗", "忽略三次护眼弹窗"};
    public static final String[] ENTER_ARRAY = {"首次弹窗进入护眼", "二次弹窗进入护眼", "三次弹窗进入护眼"};

    public static void savaAvatarBury(int i, String str, String str2) throws JSONException {
        BuryEvent buryEvent = new BuryEvent();
        if (str2 != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("url", str2);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            buryEvent.setData(jSONObject.toString());
        }
        buryEvent.setType(i);
        buryEvent.setName(str);
        DataCollectionUtil.setBury(buryEvent);
    }

    @Deprecated
    public static void saveBury(int i, String str) {
        DataCollectionUtil.setBury(i, str);
    }

    public static void saveBury(String str, String str2) {
        DataCollectionUtil.setBury(1, str, str2);
    }

    public static void saveEyeShieldBury(String str) {
        saveBury(0, str);
    }

    public static void saveTrafficBury(long j, long j2, long j3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("totalNetworkTrafficIn", j2);
            jSONObject.put("totalNetworkTrafficOut", j3);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        DataCollectionUtil.setBury(new BuryEvent(ConstStatistics.INSTANCE.getWHOLE_LINK_BASE_TYPE() + 4, "平板出入总流量", jSONObject.toString(), DateUtil.getDayEnd(j)));
    }
}
