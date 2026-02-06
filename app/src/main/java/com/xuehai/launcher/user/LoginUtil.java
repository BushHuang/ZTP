package com.xuehai.launcher.user;

import android.text.TextUtils;
import com.xh.xhcore.common.data.XmData;
import com.xuehai.launcher.common.base.XhApplication;
import com.xuehai.launcher.common.config.Configuration;
import com.xuehai.launcher.common.config.KeepConfig;
import com.xuehai.launcher.common.constants.UserType;
import com.xuehai.launcher.common.data.entity.Account;
import com.xuehai.launcher.common.model.ModelFactory;
import com.xuehai.launcher.common.util.FileCheckUtil;
import com.xuehai.launcher.common.widget.CustomToast;
import com.xuehai.launcher.component.utils.PasswordCheckUtil;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.cache.UrlCache;
import com.xuehai.launcher.data.entity.LoginRequest;
import com.xuehai.launcher.data.util.ProviderUtil;
import com.xuehai.provider.core.dto.CPVDOrganization;
import com.xuehai.provider.core.dto.CPVDUser;
import java.util.ArrayList;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u001c\u0010\u000f\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0007J\u001c\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u000bH\u0007R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/xuehai/launcher/user/LoginUtil;", "", "()V", "chinesePattern", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "afterLogin", "", "account", "Lcom/xuehai/launcher/common/data/entity/Account;", "sessionReset", "", "checkLoginFormat", "loginRequest", "Lcom/xuehai/launcher/data/entity/LoginRequest;", "checkPassword", "password1", "", "password2", "checkPwdFormat", "pwd", "needToast", "component_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LoginUtil {
    public static final LoginUtil INSTANCE = new LoginUtil();
    private static final Pattern chinesePattern = Pattern.compile("[一-龥]");

    private LoginUtil() {
    }

    @JvmStatic
    public static final void afterLogin(Account account, boolean sessionReset) throws Throwable {
        int[] intArray;
        Intrinsics.checkNotNullParameter(account, "account");
        CPVDUser cPVDUser = new CPVDUser();
        cPVDUser.setUserId(account.getUserId());
        cPVDUser.setUsername(account.getUserName());
        cPVDUser.setAccessToken(account.getAccessToken());
        cPVDUser.setLoginStatus(1);
        cPVDUser.setUserType(account.getUserType());
        cPVDUser.setPhone(account.getPhone());
        cPVDUser.setSchoolId(account.getSchoolId());
        cPVDUser.setSchoolName(account.getSchoolName());
        cPVDUser.setSchoolFabricated(account.isSchoolFabricated());
        cPVDUser.setGroupId(account.getGroupId());
        cPVDUser.setHost(account.getHost());
        cPVDUser.setIp1(account.getIp1());
        cPVDUser.setIp2(account.getIp2());
        cPVDUser.setIp2(account.getIp2());
        cPVDUser.setIp3(account.getIp3());
        cPVDUser.setAccountName(SessionData.getAccountName());
        long[] classIds = account.getClassIds();
        if (classIds != null) {
            ArrayList arrayList = new ArrayList(classIds.length);
            for (long j : classIds) {
                arrayList.add(Integer.valueOf((int) j));
            }
            intArray = CollectionsKt.toIntArray(arrayList);
            if (intArray == null) {
                intArray = new int[0];
            }
        }
        cPVDUser.setClassIds(intArray);
        cPVDUser.setLongClassIds(account.getClassIds());
        cPVDUser.setAvatarPath(account.getAvatarPath());
        cPVDUser.setAvatarMd5(account.getAvatarMd5());
        cPVDUser.setTraining(account.isTraining());
        cPVDUser.setDynamicCodeLogin(account.isDynamicCodeLogin());
        cPVDUser.setRoles(account.getRoles());
        if (TextUtils.isEmpty(cPVDUser.getRoles())) {
            cPVDUser.setRoles(UserType.role(account.getUserType()));
        }
        cPVDUser.setDeviceNum(XhApplication.getInstance().getDeviceId());
        cPVDUser.setCustom(account.isCustomer());
        cPVDUser.setEnvironment(Configuration.getEnvironmentMode());
        cPVDUser.setMicroService(Configuration.microService());
        cPVDUser.setMicroServerArray(Configuration.microServerArray());
        cPVDUser.setMicroRestfulArray(UrlCache.getMicroServerArray());
        cPVDUser.setOpenId(account.getOpenId());
        cPVDUser.setParentMobile(account.getParentMobile());
        cPVDUser.setActivateDate(account.getActivateDate());
        cPVDUser.setGrade(Integer.valueOf(account.getGrade()));
        cPVDUser.setSex(Integer.valueOf(account.getSex()));
        FileCheckUtil.autoCheckSchoolIdDir(Long.valueOf(account.getSchoolId()));
        KeepConfig.getInstance().savePurpose(String.valueOf(account.getPurpose()));
        ModelFactory.getUserModel().deleteAppEditions();
        XmData.setUser(cPVDUser);
        ProviderUtil.saveUser(cPVDUser);
        if (sessionReset) {
            ProviderUtil.reSetSessionSuccess();
        }
        if (!account.isBorrowing() || account.getTrainSchoolId() <= 0) {
            ProviderUtil.INSTANCE.clearOrganization();
        } else {
            ProviderUtil providerUtil = ProviderUtil.INSTANCE;
            CPVDOrganization cPVDOrganization = new CPVDOrganization();
            cPVDOrganization.setOrganizationId(account.getTrainSchoolId());
            cPVDOrganization.setOrganizationName(account.getUISchoolName());
            providerUtil.updateOrganization(cPVDOrganization);
        }
        ModelFactory.getAppLockModel().refreshUserApplockInfo();
    }

    public static void afterLogin$default(Account account, boolean z, int i, Object obj) throws Throwable {
        if ((i & 2) != 0) {
            z = true;
        }
        afterLogin(account, z);
    }

    @JvmStatic
    public static final boolean checkLoginFormat(LoginRequest loginRequest) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(loginRequest, "loginRequest");
        if (loginRequest.isPhoneSmsLogin()) {
            if (loginRequest.getAccountName().length() == 0) {
                CustomToast.showErrorToast("请输入手机号");
                return false;
            }
            String smsCode = loginRequest.getSmsCode();
            if (smsCode == null || smsCode.length() == 0) {
                CustomToast.showErrorToast("请输入短信验证码!");
                return false;
            }
        } else if (9 == loginRequest.getLoginType()) {
            boolean z = loginRequest.getAccountName().length() == 0;
            boolean z2 = loginRequest.getPassword().length() == 0;
            if (z && z2) {
                CustomToast.showErrorToast("请输入手机号和密码");
                return false;
            }
            if (z) {
                CustomToast.showErrorToast("请输入手机号");
                return false;
            }
            if (z2) {
                CustomToast.showErrorToast("请输入密码");
                return false;
            }
        } else if (13 == loginRequest.getLoginType()) {
            if (loginRequest.getAccountName().length() == 0) {
                CustomToast.showErrorToast("账号为空，请联系学海老师");
                return false;
            }
        } else if (15 == loginRequest.getLoginType()) {
            boolean z3 = loginRequest.getAccountName().length() == 0;
            String state = loginRequest.getState();
            if (state != null) {
                boolValueOf = Boolean.valueOf(state.length() == 0);
            } else {
                boolValueOf = null;
            }
            if (z3 || Intrinsics.areEqual((Object) boolValueOf, (Object) true)) {
                CustomToast.showErrorToast("账号为空，请联系学海老师");
                return false;
            }
        } else {
            boolean z4 = loginRequest.getAccountName().length() == 0;
            boolean z5 = loginRequest.getPassword().length() == 0;
            if (z4 && z5) {
                CustomToast.showErrorToast("请输入用户名和密码");
                return false;
            }
            if (z4) {
                CustomToast.showErrorToast("请输入用户名");
                return false;
            }
            if (z5) {
                CustomToast.showErrorToast("请输入密码");
                return false;
            }
        }
        return true;
    }

    @JvmStatic
    public static final boolean checkPassword(String password1, String password2) {
        if (TextUtils.equals(password1, password2)) {
            return true;
        }
        CustomToast.showErrorToast("密码输入不一致");
        return false;
    }

    @JvmStatic
    public static final boolean checkPwdFormat(String pwd, boolean needToast) {
        String str = pwd;
        boolean z = ((str == null || str.length() == 0) || StringsKt.isBlank(str) || pwd.length() < 8 || pwd.length() > 14 || StringsKt.startsWith$default(pwd, " ", false, 2, (Object) null) || StringsKt.endsWith$default(pwd, " ", false, 2, (Object) null) || !PasswordCheckUtil.validateSimple(pwd) || chinesePattern.matcher(str).find()) ? false : true;
        if (needToast && !z) {
            CustomToast.showErrorToast("请输入8-14位大/小写字母、数字、符号中至少3种的组合作为密码");
        }
        return z;
    }

    public static boolean checkPwdFormat$default(String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return checkPwdFormat(str, z);
    }
}
