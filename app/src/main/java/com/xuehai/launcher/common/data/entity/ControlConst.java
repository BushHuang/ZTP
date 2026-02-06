package com.xuehai.launcher.common.data.entity;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public interface ControlConst {
    public static final String EDIT_RULE_TIME_AREA = "rule_time_area";
    public static final String KEY_CHART_DATA = "chart_data_key";
    public static final String KEY_CLASS_ID = "class_id";
    public static final String KEY_CONFIG_ID = "config_id";
    public static final String KEY_CONTROL_ROLE = "key_control_role";
    public static final String KEY_DISABLE_WEEK_DAY = "key_disable_week_day";
    public static final String KEY_DISPLAY_JSON = "display_list_json";
    public static final String KEY_HAS_CHECK_WEEK_DAY = "key_has_check_day";
    public static final String KEY_IS_HAVE_EVERY = "is_have_every";
    public static final String KEY_IS_OPEN_NIGHT_FORBID = "key_is_open_night_forbid";
    public static final String KEY_IS_TEACHER_OPEN = "key_is_tch_control";
    public static final String KEY_NEW_ADD = "is_new_add";
    public static final String KEY_NIGHT_END_TIME = "key_end_time";
    public static final String KEY_NIGHT_START_TIME = "key_start_time";
    public static final String KEY_ONLINE_TIME = "online_time";
    public static final String KEY_PACKAGE_NAME = "packageName";
    public static final String KEY_USE_TIME_LIST_JSON = "use_time_list_json";

    @Retention(RetentionPolicy.SOURCE)
    public @interface DataType {
        public static final int APP_LIST_DATA = 2;
        public static final int FOOTER_TEXT = 3;
        public static final int USE_TIME_DATA = 1;
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ForbidState {
        public static final int SHORT_STOP = 3;
        public static final int START_FORBID = 1;
        public static final int STOP_FORBID = 2;
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ItemType {
        public static final int CONTENT = 1;
        public static final int FOOTER = 2;
    }
}
