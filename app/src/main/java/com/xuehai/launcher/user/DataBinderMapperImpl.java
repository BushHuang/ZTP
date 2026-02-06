package com.xuehai.launcher.user;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.xuehai.launcher.user.databinding.ActivityAboutBindingImpl;
import com.xuehai.launcher.user.databinding.ActivityApplicationBindingImpl;
import com.xuehai.launcher.user.databinding.ActivityCountDownBindingImpl;
import com.xuehai.launcher.user.databinding.ActivityDayWordsFavoritesBindingImpl;
import com.xuehai.launcher.user.databinding.ActivityDayWordsHistoryBindingImpl;
import com.xuehai.launcher.user.databinding.ActivityModifyPwdBindingImpl;
import com.xuehai.launcher.user.databinding.ActivityRegisterByWebBindingImpl;
import com.xuehai.launcher.user.databinding.ActivityWechatLoginBindInfoBindingImpl;
import com.xuehai.launcher.user.databinding.IncludeBgBindingImpl;
import com.xuehai.launcher.user.databinding.IncludeToolbarWhiteBindingImpl;
import com.xuehai.launcher.user.databinding.ProtocolActBindingImpl;
import com.xuehai.launcher.user.databinding.ProtocolFragBindingImpl;
import com.xuehai.launcher.user.databinding.ProtocolListFragBindingImpl;
import com.xuehai.launcher.user.databinding.ProtocolSignFragBindingImpl;
import com.xuehai.launcher.user.databinding.ProtocolTabLayoutBindingImpl;
import com.xuehai.launcher.user.databinding.SignatureActBindingImpl;
import com.xuehai.launcher.user.databinding.SignatureContactsFragBindingImpl;
import com.xuehai.launcher.user.databinding.SignatureDeviceInfoFragBindingImpl;
import com.xuehai.launcher.user.databinding.SignaturePartsFragBindingImpl;
import com.xuehai.launcher.user.databinding.SignatureSignFragBindingImpl;
import com.xuehai.launcher.user.databinding.UserActivityForgotPasswordBindingImpl;
import com.xuehai.launcher.user.databinding.UserAgreementActBindingImpl;
import com.xuehai.launcher.user.databinding.UserAgreementFragBindingImpl;
import com.xuehai.launcher.user.databinding.UserAgreementListFragBindingImpl;
import com.xuehai.launcher.user.databinding.UserCenterActBindingImpl;
import com.xuehai.launcher.user.databinding.UserCenterItemBindingImpl;
import com.xuehai.launcher.user.databinding.UserFragmentInputAccountBindingImpl;
import com.xuehai.launcher.user.databinding.UserFragmentSetNewPasswordBindingImpl;
import com.xuehai.launcher.user.databinding.UserFragmentVerifySecurityQuestionBindingImpl;
import com.xuehai.launcher.user.databinding.UserLoginActBindingImpl;
import com.xuehai.launcher.user.databinding.UserLoginByAccountFragBindingImpl;
import com.xuehai.launcher.user.databinding.UserLoginModeFragBindingImpl;
import com.xuehai.launcher.user.databinding.UserMyQrcodeActBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class DataBinderMapperImpl extends DataBinderMapper {
    private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP;
    private static final int LAYOUT_ACTIVITYABOUT = 1;
    private static final int LAYOUT_ACTIVITYAPPLICATION = 2;
    private static final int LAYOUT_ACTIVITYCOUNTDOWN = 3;
    private static final int LAYOUT_ACTIVITYDAYWORDSFAVORITES = 4;
    private static final int LAYOUT_ACTIVITYDAYWORDSHISTORY = 5;
    private static final int LAYOUT_ACTIVITYMODIFYPWD = 6;
    private static final int LAYOUT_ACTIVITYREGISTERBYWEB = 7;
    private static final int LAYOUT_ACTIVITYWECHATLOGINBINDINFO = 8;
    private static final int LAYOUT_INCLUDEBG = 9;
    private static final int LAYOUT_INCLUDETOOLBARWHITE = 10;
    private static final int LAYOUT_PROTOCOLACT = 11;
    private static final int LAYOUT_PROTOCOLFRAG = 12;
    private static final int LAYOUT_PROTOCOLLISTFRAG = 13;
    private static final int LAYOUT_PROTOCOLSIGNFRAG = 14;
    private static final int LAYOUT_PROTOCOLTABLAYOUT = 15;
    private static final int LAYOUT_SIGNATUREACT = 16;
    private static final int LAYOUT_SIGNATURECONTACTSFRAG = 17;
    private static final int LAYOUT_SIGNATUREDEVICEINFOFRAG = 18;
    private static final int LAYOUT_SIGNATUREPARTSFRAG = 19;
    private static final int LAYOUT_SIGNATURESIGNFRAG = 20;
    private static final int LAYOUT_USERACTIVITYFORGOTPASSWORD = 21;
    private static final int LAYOUT_USERAGREEMENTACT = 22;
    private static final int LAYOUT_USERAGREEMENTFRAG = 23;
    private static final int LAYOUT_USERAGREEMENTLISTFRAG = 24;
    private static final int LAYOUT_USERCENTERACT = 25;
    private static final int LAYOUT_USERCENTERITEM = 26;
    private static final int LAYOUT_USERFRAGMENTINPUTACCOUNT = 27;
    private static final int LAYOUT_USERFRAGMENTSETNEWPASSWORD = 28;
    private static final int LAYOUT_USERFRAGMENTVERIFYSECURITYQUESTION = 29;
    private static final int LAYOUT_USERLOGINACT = 30;
    private static final int LAYOUT_USERLOGINBYACCOUNTFRAG = 31;
    private static final int LAYOUT_USERLOGINMODEFRAG = 32;
    private static final int LAYOUT_USERMYQRCODEACT = 33;

    private static class InnerBrLookup {
        static final SparseArray<String> sKeys;

        static {
            SparseArray<String> sparseArray = new SparseArray<>(3);
            sKeys = sparseArray;
            sparseArray.put(0, "_all");
            sKeys.put(1, "title");
            sKeys.put(2, "viewModel");
        }

        private InnerBrLookup() {
        }
    }

    private static class InnerLayoutIdLookup {
        static final HashMap<String, Integer> sKeys;

        static {
            HashMap<String, Integer> map = new HashMap<>(33);
            sKeys = map;
            map.put("layout/activity_about_0", Integer.valueOf(R.layout.activity_about));
            sKeys.put("layout/activity_application_0", Integer.valueOf(R.layout.activity_application));
            sKeys.put("layout/activity_count_down_0", Integer.valueOf(R.layout.activity_count_down));
            sKeys.put("layout/activity_day_words_favorites_0", Integer.valueOf(R.layout.activity_day_words_favorites));
            sKeys.put("layout/activity_day_words_history_0", Integer.valueOf(R.layout.activity_day_words_history));
            sKeys.put("layout/activity_modify_pwd_0", Integer.valueOf(R.layout.activity_modify_pwd));
            sKeys.put("layout/activity_register_by_web_0", Integer.valueOf(R.layout.activity_register_by_web));
            sKeys.put("layout/activity_wechat_login_bind_info_0", Integer.valueOf(R.layout.activity_wechat_login_bind_info));
            sKeys.put("layout/include_bg_0", Integer.valueOf(R.layout.include_bg));
            sKeys.put("layout/include_toolbar_white_0", Integer.valueOf(R.layout.include_toolbar_white));
            sKeys.put("layout/protocol_act_0", Integer.valueOf(R.layout.protocol_act));
            sKeys.put("layout/protocol_frag_0", Integer.valueOf(R.layout.protocol_frag));
            sKeys.put("layout/protocol_list_frag_0", Integer.valueOf(R.layout.protocol_list_frag));
            sKeys.put("layout/protocol_sign_frag_0", Integer.valueOf(R.layout.protocol_sign_frag));
            sKeys.put("layout/protocol_tab_layout_0", Integer.valueOf(R.layout.protocol_tab_layout));
            sKeys.put("layout/signature_act_0", Integer.valueOf(R.layout.signature_act));
            sKeys.put("layout/signature_contacts_frag_0", Integer.valueOf(R.layout.signature_contacts_frag));
            sKeys.put("layout/signature_device_info_frag_0", Integer.valueOf(R.layout.signature_device_info_frag));
            sKeys.put("layout/signature_parts_frag_0", Integer.valueOf(R.layout.signature_parts_frag));
            sKeys.put("layout/signature_sign_frag_0", Integer.valueOf(R.layout.signature_sign_frag));
            sKeys.put("layout/user_activity_forgot_password_0", Integer.valueOf(R.layout.user_activity_forgot_password));
            sKeys.put("layout/user_agreement_act_0", Integer.valueOf(R.layout.user_agreement_act));
            sKeys.put("layout/user_agreement_frag_0", Integer.valueOf(R.layout.user_agreement_frag));
            sKeys.put("layout/user_agreement_list_frag_0", Integer.valueOf(R.layout.user_agreement_list_frag));
            sKeys.put("layout/user_center_act_0", Integer.valueOf(R.layout.user_center_act));
            sKeys.put("layout/user_center_item_0", Integer.valueOf(R.layout.user_center_item));
            sKeys.put("layout/user_fragment_input_account_0", Integer.valueOf(R.layout.user_fragment_input_account));
            sKeys.put("layout/user_fragment_set_new_password_0", Integer.valueOf(R.layout.user_fragment_set_new_password));
            sKeys.put("layout/user_fragment_verify_security_question_0", Integer.valueOf(R.layout.user_fragment_verify_security_question));
            sKeys.put("layout/user_login_act_0", Integer.valueOf(R.layout.user_login_act));
            sKeys.put("layout/user_login_by_account_frag_0", Integer.valueOf(R.layout.user_login_by_account_frag));
            sKeys.put("layout/user_login_mode_frag_0", Integer.valueOf(R.layout.user_login_mode_frag));
            sKeys.put("layout/user_my_qrcode_act_0", Integer.valueOf(R.layout.user_my_qrcode_act));
        }

        private InnerLayoutIdLookup() {
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(33);
        INTERNAL_LAYOUT_ID_LOOKUP = sparseIntArray;
        sparseIntArray.put(R.layout.activity_about, 1);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.activity_application, 2);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.activity_count_down, 3);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.activity_day_words_favorites, 4);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.activity_day_words_history, 5);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.activity_modify_pwd, 6);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.activity_register_by_web, 7);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.activity_wechat_login_bind_info, 8);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.include_bg, 9);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.include_toolbar_white, 10);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.protocol_act, 11);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.protocol_frag, 12);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.protocol_list_frag, 13);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.protocol_sign_frag, 14);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.protocol_tab_layout, 15);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.signature_act, 16);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.signature_contacts_frag, 17);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.signature_device_info_frag, 18);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.signature_parts_frag, 19);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.signature_sign_frag, 20);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.user_activity_forgot_password, 21);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.user_agreement_act, 22);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.user_agreement_frag, 23);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.user_agreement_list_frag, 24);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.user_center_act, 25);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.user_center_item, 26);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.user_fragment_input_account, 27);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.user_fragment_set_new_password, 28);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.user_fragment_verify_security_question, 29);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.user_login_act, 30);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.user_login_by_account_frag, 31);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.user_login_mode_frag, 32);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.user_my_qrcode_act, 33);
    }

    @Override
    public List<DataBinderMapper> collectDependencies() {
        ArrayList arrayList = new ArrayList(10);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.chad.library.DataBinderMapperImpl());
        arrayList.add(new com.xuehai.launcher.common.DataBinderMapperImpl());
        arrayList.add(new com.xuehai.launcher.component.DataBinderMapperImpl());
        arrayList.add(new com.xuehai.launcher.data.cache.DataBinderMapperImpl());
        arrayList.add(new com.xuehai.launcher.db.room.DataBinderMapperImpl());
        arrayList.add(new com.xuehai.mdm.config.DataBinderMapperImpl());
        arrayList.add(new com.xuehai.system.mdm.DataBinderMapperImpl());
        arrayList.add(new com.xuehal.launcher.mdm.proxy.DataBinderMapperImpl());
        arrayList.add(new com.zaze.utils.DataBinderMapperImpl());
        return arrayList;
    }

    @Override
    public String convertBrIdToString(int i) {
        return InnerBrLookup.sKeys.get(i);
    }

    @Override
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = INTERNAL_LAYOUT_ID_LOOKUP.get(i);
        if (i2 <= 0) {
            return null;
        }
        Object tag = view.getTag();
        if (tag == null) {
            throw new RuntimeException("view must have a tag");
        }
        switch (i2) {
            case 1:
                if ("layout/activity_about_0".equals(tag)) {
                    return new ActivityAboutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_about is invalid. Received: " + tag);
            case 2:
                if ("layout/activity_application_0".equals(tag)) {
                    return new ActivityApplicationBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_application is invalid. Received: " + tag);
            case 3:
                if ("layout/activity_count_down_0".equals(tag)) {
                    return new ActivityCountDownBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_count_down is invalid. Received: " + tag);
            case 4:
                if ("layout/activity_day_words_favorites_0".equals(tag)) {
                    return new ActivityDayWordsFavoritesBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_day_words_favorites is invalid. Received: " + tag);
            case 5:
                if ("layout/activity_day_words_history_0".equals(tag)) {
                    return new ActivityDayWordsHistoryBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_day_words_history is invalid. Received: " + tag);
            case 6:
                if ("layout/activity_modify_pwd_0".equals(tag)) {
                    return new ActivityModifyPwdBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_modify_pwd is invalid. Received: " + tag);
            case 7:
                if ("layout/activity_register_by_web_0".equals(tag)) {
                    return new ActivityRegisterByWebBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_register_by_web is invalid. Received: " + tag);
            case 8:
                if ("layout/activity_wechat_login_bind_info_0".equals(tag)) {
                    return new ActivityWechatLoginBindInfoBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for activity_wechat_login_bind_info is invalid. Received: " + tag);
            case 9:
                if ("layout/include_bg_0".equals(tag)) {
                    return new IncludeBgBindingImpl(dataBindingComponent, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for include_bg is invalid. Received: " + tag);
            case 10:
                if ("layout/include_toolbar_white_0".equals(tag)) {
                    return new IncludeToolbarWhiteBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for include_toolbar_white is invalid. Received: " + tag);
            case 11:
                if ("layout/protocol_act_0".equals(tag)) {
                    return new ProtocolActBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for protocol_act is invalid. Received: " + tag);
            case 12:
                if ("layout/protocol_frag_0".equals(tag)) {
                    return new ProtocolFragBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for protocol_frag is invalid. Received: " + tag);
            case 13:
                if ("layout/protocol_list_frag_0".equals(tag)) {
                    return new ProtocolListFragBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for protocol_list_frag is invalid. Received: " + tag);
            case 14:
                if ("layout/protocol_sign_frag_0".equals(tag)) {
                    return new ProtocolSignFragBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for protocol_sign_frag is invalid. Received: " + tag);
            case 15:
                if ("layout/protocol_tab_layout_0".equals(tag)) {
                    return new ProtocolTabLayoutBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for protocol_tab_layout is invalid. Received: " + tag);
            case 16:
                if ("layout/signature_act_0".equals(tag)) {
                    return new SignatureActBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for signature_act is invalid. Received: " + tag);
            case 17:
                if ("layout/signature_contacts_frag_0".equals(tag)) {
                    return new SignatureContactsFragBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for signature_contacts_frag is invalid. Received: " + tag);
            case 18:
                if ("layout/signature_device_info_frag_0".equals(tag)) {
                    return new SignatureDeviceInfoFragBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for signature_device_info_frag is invalid. Received: " + tag);
            case 19:
                if ("layout/signature_parts_frag_0".equals(tag)) {
                    return new SignaturePartsFragBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for signature_parts_frag is invalid. Received: " + tag);
            case 20:
                if ("layout/signature_sign_frag_0".equals(tag)) {
                    return new SignatureSignFragBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for signature_sign_frag is invalid. Received: " + tag);
            case 21:
                if ("layout/user_activity_forgot_password_0".equals(tag)) {
                    return new UserActivityForgotPasswordBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for user_activity_forgot_password is invalid. Received: " + tag);
            case 22:
                if ("layout/user_agreement_act_0".equals(tag)) {
                    return new UserAgreementActBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for user_agreement_act is invalid. Received: " + tag);
            case 23:
                if ("layout/user_agreement_frag_0".equals(tag)) {
                    return new UserAgreementFragBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for user_agreement_frag is invalid. Received: " + tag);
            case 24:
                if ("layout/user_agreement_list_frag_0".equals(tag)) {
                    return new UserAgreementListFragBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for user_agreement_list_frag is invalid. Received: " + tag);
            case 25:
                if ("layout/user_center_act_0".equals(tag)) {
                    return new UserCenterActBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for user_center_act is invalid. Received: " + tag);
            case 26:
                if ("layout/user_center_item_0".equals(tag)) {
                    return new UserCenterItemBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for user_center_item is invalid. Received: " + tag);
            case 27:
                if ("layout/user_fragment_input_account_0".equals(tag)) {
                    return new UserFragmentInputAccountBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for user_fragment_input_account is invalid. Received: " + tag);
            case 28:
                if ("layout/user_fragment_set_new_password_0".equals(tag)) {
                    return new UserFragmentSetNewPasswordBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for user_fragment_set_new_password is invalid. Received: " + tag);
            case 29:
                if ("layout/user_fragment_verify_security_question_0".equals(tag)) {
                    return new UserFragmentVerifySecurityQuestionBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for user_fragment_verify_security_question is invalid. Received: " + tag);
            case 30:
                if ("layout/user_login_act_0".equals(tag)) {
                    return new UserLoginActBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for user_login_act is invalid. Received: " + tag);
            case 31:
                if ("layout/user_login_by_account_frag_0".equals(tag)) {
                    return new UserLoginByAccountFragBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for user_login_by_account_frag is invalid. Received: " + tag);
            case 32:
                if ("layout/user_login_mode_frag_0".equals(tag)) {
                    return new UserLoginModeFragBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for user_login_mode_frag is invalid. Received: " + tag);
            case 33:
                if ("layout/user_my_qrcode_act_0".equals(tag)) {
                    return new UserMyQrcodeActBindingImpl(dataBindingComponent, view);
                }
                throw new IllegalArgumentException("The tag for user_my_qrcode_act is invalid. Received: " + tag);
            default:
                return null;
        }
    }

    @Override
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2;
        if (viewArr != null && viewArr.length != 0 && (i2 = INTERNAL_LAYOUT_ID_LOOKUP.get(i)) > 0) {
            Object tag = viewArr[0].getTag();
            if (tag == null) {
                throw new RuntimeException("view must have a tag");
            }
            if (i2 == 9) {
                if ("layout/include_bg_0".equals(tag)) {
                    return new IncludeBgBindingImpl(dataBindingComponent, viewArr);
                }
                throw new IllegalArgumentException("The tag for include_bg is invalid. Received: " + tag);
            }
        }
        return null;
    }

    @Override
    public int getLayoutId(String str) {
        Integer num;
        if (str == null || (num = InnerLayoutIdLookup.sKeys.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }
}
