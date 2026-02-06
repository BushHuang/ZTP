package com.xh.module.taskrewardstu.helper;

import android.widget.ImageView;
import com.google.gson.reflect.TypeToken;
import com.xh.module.taskrewardstu.base.BaseRequestModel;
import com.xh.module.taskrewardstu.manager.UserManager;
import com.xh.response.libcommon.avatar.LibUserAvatarHelper;
import com.xh.response.libcommon.extension.FlowExtendKt;
import com.xh.response.libcommon.manager.LibUserManager;
import com.xuehai.provider.utils.TextAvatarDrawable;
import com.yzy.http.ApiRequestHelper;
import com.yzy.http.HttpRequestMethod;
import com.yzy.http.callback.IHttpApiRequest;
import defpackage.C$r8$backportedMethods$utility$Long$1$hashCode;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003 !\"B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0007\u001a\u00020\bJA\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0007\u001a\u00020\b2!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u000f0\u0013H\u0086\bø\u0001\u0000JA\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0007\u001a\u00020\b2!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u000f0\u0013H\u0086\bø\u0001\u0000J\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u001aJH\u0010\u001b\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0007\u001a\u0004\u0018\u00010\b2!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u000f0\u0013H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u001cJ\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u001aJ\u000e\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006#"}, d2 = {"Lcom/xh/module/taskrewardstu/helper/UserRelationHelper;", "Lcom/xh/module/taskrewardstu/base/BaseRequestModel;", "()V", "userRelation", "Lcom/xh/module/taskrewardstu/helper/UserRelationHelper$UserRelationDTO;", "checkIsChild", "", "userId", "", "getChildInfo", "Lcom/xh/module/taskrewardstu/helper/UserRelationHelper$UserInfo;", "childId", "getRelation", "Lcom/xh/module/taskrewardstu/helper/UserRelationHelper$RelationDto;", "handleChild", "", "imageView", "Landroid/widget/ImageView;", "call", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "userName", "handleRelation", "initUserRelation", "Lkotlinx/coroutines/flow/Flow;", "loadRelationAvatar", "(Landroid/widget/ImageView;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", "loadUserRelation", "updateUserRelation", "userRelationDTO", "RelationDto", "UserInfo", "UserRelationDTO", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UserRelationHelper extends BaseRequestModel {
    public static final UserRelationHelper INSTANCE = new UserRelationHelper();
    private static UserRelationDTO userRelation;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/xh/module/taskrewardstu/helper/UserRelationHelper$RelationDto;", "", "relationTitle", "", "userInfo", "Lcom/xh/module/taskrewardstu/helper/UserRelationHelper$UserInfo;", "(Ljava/lang/String;Lcom/xh/module/taskrewardstu/helper/UserRelationHelper$UserInfo;)V", "getRelationTitle", "()Ljava/lang/String;", "getUserInfo", "()Lcom/xh/module/taskrewardstu/helper/UserRelationHelper$UserInfo;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class RelationDto {
        private final String relationTitle;
        private final UserInfo userInfo;

        public RelationDto(String str, UserInfo userInfo) {
            this.relationTitle = str;
            this.userInfo = userInfo;
        }

        public static RelationDto copy$default(RelationDto relationDto, String str, UserInfo userInfo, int i, Object obj) {
            if ((i & 1) != 0) {
                str = relationDto.relationTitle;
            }
            if ((i & 2) != 0) {
                userInfo = relationDto.userInfo;
            }
            return relationDto.copy(str, userInfo);
        }

        public final String getRelationTitle() {
            return this.relationTitle;
        }

        public final UserInfo getUserInfo() {
            return this.userInfo;
        }

        public final RelationDto copy(String relationTitle, UserInfo userInfo) {
            return new RelationDto(relationTitle, userInfo);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RelationDto)) {
                return false;
            }
            RelationDto relationDto = (RelationDto) other;
            return Intrinsics.areEqual(this.relationTitle, relationDto.relationTitle) && Intrinsics.areEqual(this.userInfo, relationDto.userInfo);
        }

        public final String getRelationTitle() {
            return this.relationTitle;
        }

        public final UserInfo getUserInfo() {
            return this.userInfo;
        }

        public int hashCode() {
            String str = this.relationTitle;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            UserInfo userInfo = this.userInfo;
            return iHashCode + (userInfo != null ? userInfo.hashCode() : 0);
        }

        public String toString() {
            return "RelationDto(relationTitle=" + ((Object) this.relationTitle) + ", userInfo=" + this.userInfo + ')';
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J5\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\bHÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/xh/module/taskrewardstu/helper/UserRelationHelper$UserInfo;", "", "avatar", "", "id", "", "name", "sex", "", "(Ljava/lang/String;JLjava/lang/String;I)V", "getAvatar", "()Ljava/lang/String;", "getId", "()J", "getName", "getSex", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class UserInfo {
        private final String avatar;
        private final long id;
        private final String name;
        private final int sex;

        public UserInfo(String str, long j, String str2, int i) {
            this.avatar = str;
            this.id = j;
            this.name = str2;
            this.sex = i;
        }

        public static UserInfo copy$default(UserInfo userInfo, String str, long j, String str2, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = userInfo.avatar;
            }
            if ((i2 & 2) != 0) {
                j = userInfo.id;
            }
            long j2 = j;
            if ((i2 & 4) != 0) {
                str2 = userInfo.name;
            }
            String str3 = str2;
            if ((i2 & 8) != 0) {
                i = userInfo.sex;
            }
            return userInfo.copy(str, j2, str3, i);
        }

        public final String getAvatar() {
            return this.avatar;
        }

        public final long getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }

        public final int getSex() {
            return this.sex;
        }

        public final UserInfo copy(String avatar, long id, String name, int sex) {
            return new UserInfo(avatar, id, name, sex);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UserInfo)) {
                return false;
            }
            UserInfo userInfo = (UserInfo) other;
            return Intrinsics.areEqual(this.avatar, userInfo.avatar) && this.id == userInfo.id && Intrinsics.areEqual(this.name, userInfo.name) && this.sex == userInfo.sex;
        }

        public final String getAvatar() {
            return this.avatar;
        }

        public final long getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }

        public final int getSex() {
            return this.sex;
        }

        public int hashCode() {
            String str = this.avatar;
            int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.id)) * 31;
            String str2 = this.name;
            return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.sex;
        }

        public String toString() {
            return "UserInfo(avatar=" + ((Object) this.avatar) + ", id=" + this.id + ", name=" + ((Object) this.name) + ", sex=" + this.sex + ')';
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0006HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/xh/module/taskrewardstu/helper/UserRelationHelper$UserRelationDTO;", "", "relationList", "", "Lcom/xh/module/taskrewardstu/helper/UserRelationHelper$RelationDto;", "studentInfo", "Lcom/xh/module/taskrewardstu/helper/UserRelationHelper$UserInfo;", "(Ljava/util/List;Lcom/xh/module/taskrewardstu/helper/UserRelationHelper$UserInfo;)V", "getRelationList", "()Ljava/util/List;", "getStudentInfo", "()Lcom/xh/module/taskrewardstu/helper/UserRelationHelper$UserInfo;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class UserRelationDTO {
        private final List<RelationDto> relationList;
        private final UserInfo studentInfo;

        public UserRelationDTO() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public UserRelationDTO(List<RelationDto> list, UserInfo userInfo) {
            this.relationList = list;
            this.studentInfo = userInfo;
        }

        public UserRelationDTO(List list, UserInfo userInfo, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : userInfo);
        }

        public static UserRelationDTO copy$default(UserRelationDTO userRelationDTO, List list, UserInfo userInfo, int i, Object obj) {
            if ((i & 1) != 0) {
                list = userRelationDTO.relationList;
            }
            if ((i & 2) != 0) {
                userInfo = userRelationDTO.studentInfo;
            }
            return userRelationDTO.copy(list, userInfo);
        }

        public final List<RelationDto> component1() {
            return this.relationList;
        }

        public final UserInfo getStudentInfo() {
            return this.studentInfo;
        }

        public final UserRelationDTO copy(List<RelationDto> relationList, UserInfo studentInfo) {
            return new UserRelationDTO(relationList, studentInfo);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UserRelationDTO)) {
                return false;
            }
            UserRelationDTO userRelationDTO = (UserRelationDTO) other;
            return Intrinsics.areEqual(this.relationList, userRelationDTO.relationList) && Intrinsics.areEqual(this.studentInfo, userRelationDTO.studentInfo);
        }

        public final List<RelationDto> getRelationList() {
            return this.relationList;
        }

        public final UserInfo getStudentInfo() {
            return this.studentInfo;
        }

        public int hashCode() {
            List<RelationDto> list = this.relationList;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            UserInfo userInfo = this.studentInfo;
            return iHashCode + (userInfo != null ? userInfo.hashCode() : 0);
        }

        public String toString() {
            return "UserRelationDTO(relationList=" + this.relationList + ", studentInfo=" + this.studentInfo + ')';
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/xh/module/taskrewardstu/helper/UserRelationHelper$UserRelationDTO;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xh.module.taskrewardstu.helper.UserRelationHelper$initUserRelation$1", f = "UserRelationHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<UserRelationDTO, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override
        public final Object invoke(UserRelationDTO userRelationDTO, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(userRelationDTO, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            UserRelationHelper.INSTANCE.updateUserRelation((UserRelationDTO) this.L$0);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/xh/module/taskrewardstu/helper/UserRelationHelper$UserRelationDTO;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xh.module.taskrewardstu.helper.UserRelationHelper$initUserRelation$2", f = "UserRelationHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<UserRelationDTO, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override
        public final Object invoke(UserRelationDTO userRelationDTO, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(userRelationDTO, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            UserRelationDTO userRelationDTO = (UserRelationDTO) this.L$0;
            UserRelationHelper userRelationHelper = UserRelationHelper.INSTANCE;
            UserRelationHelper.userRelation = userRelationDTO;
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/xh/module/taskrewardstu/helper/UserRelationHelper$UserRelationDTO;", "it", ""}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xh.module.taskrewardstu.helper.UserRelationHelper$initUserRelation$3", f = "UserRelationHelper.kt", i = {}, l = {47}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super UserRelationDTO>, Throwable, Continuation<? super Unit>, Object> {
        final UserRelationDTO $relation;
        private Object L$0;
        int label;

        AnonymousClass3(UserRelationDTO userRelationDTO, Continuation<? super AnonymousClass3> continuation) {
            super(3, continuation);
            this.$relation = userRelationDTO;
        }

        @Override
        public final Object invoke(FlowCollector<? super UserRelationDTO> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$relation, continuation);
            anonymousClass3.L$0 = flowCollector;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                UserRelationDTO userRelationDTO = this.$relation;
                if (userRelationDTO == null) {
                    userRelationDTO = new UserRelationDTO(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
                }
                this.label = 1;
                if (flowCollector.emit(userRelationDTO, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    private UserRelationHelper() {
    }

    public final boolean checkIsChild(long userId) {
        Long userId2 = LibUserManager.INSTANCE.get().getUserId();
        return userId2 != null && userId2.longValue() == userId;
    }

    public final UserInfo getChildInfo(long childId) {
        UserRelationDTO userRelationDTO = userRelation;
        if (userRelationDTO == null) {
            return null;
        }
        return userRelationDTO.getStudentInfo();
    }

    public final RelationDto getRelation(long userId) {
        List<RelationDto> relationList;
        UserRelationDTO userRelationDTO = userRelation;
        Object obj = null;
        if (userRelationDTO == null || (relationList = userRelationDTO.getRelationList()) == null) {
            return null;
        }
        Iterator<T> it = relationList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            UserInfo userInfo = ((RelationDto) next).getUserInfo();
            boolean z = false;
            if (userInfo != null && userInfo.getId() == userId) {
                z = true;
            }
            if (z) {
                obj = next;
                break;
            }
        }
        return (RelationDto) obj;
    }

    public final void handleChild(ImageView imageView, long userId, Function1<? super String, Unit> call) {
        Object objM1512constructorimpl;
        Intrinsics.checkNotNullParameter(call, "call");
        try {
            Result.Companion companion = Result.INSTANCE;
            String userName = UserManager.getInstance().getUserName();
            if (userName == null) {
                userName = "孩子";
            }
            objM1512constructorimpl = Result.m1512constructorimpl(userName);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        String str = (String) (Result.m1518isFailureimpl(objM1512constructorimpl) ? "孩子" : objM1512constructorimpl);
        if (imageView != null) {
            imageView.setImageDrawable(new TextAvatarDrawable(str, userId));
        }
        call.invoke(str);
    }

    public final void handleRelation(ImageView imageView, long userId, Function1<? super String, Unit> call) {
        Unit unit;
        String relationTitle;
        Intrinsics.checkNotNullParameter(call, "call");
        RelationDto relation = getRelation(userId);
        String str = "家长";
        if (relation != null && (relationTitle = relation.getRelationTitle()) != null) {
            str = relationTitle;
        }
        int resByTitle = LibUserAvatarHelper.INSTANCE.getResByTitle(str);
        try {
            Result.Companion companion = Result.INSTANCE;
            if (imageView == null) {
                unit = null;
            } else {
                imageView.setImageResource(resByTitle);
                unit = Unit.INSTANCE;
            }
            Result.m1512constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        call.invoke(str);
    }

    public final Flow<UserRelationDTO> initUserRelation() {
        return FlowKt.m2971catch(FlowKt.onEach(FlowKt.onEach(loadUserRelation(), new AnonymousClass1(null)), new AnonymousClass2(null)), new AnonymousClass3(userRelation, null));
    }

    public final void loadRelationAvatar(ImageView imageView, Long userId, Function1<? super String, Unit> call) {
        Unit unit;
        String relationTitle;
        Object objM1512constructorimpl;
        Intrinsics.checkNotNullParameter(call, "call");
        if (userId == null) {
            if (imageView != null) {
                imageView.setImageDrawable(new TextAvatarDrawable("", 0L));
            }
            call.invoke("");
            return;
        }
        if (checkIsChild(userId.longValue())) {
            long jLongValue = userId.longValue();
            try {
                Result.Companion companion = Result.INSTANCE;
                String userName = UserManager.getInstance().getUserName();
                if (userName == null) {
                    userName = "孩子";
                }
                objM1512constructorimpl = Result.m1512constructorimpl(userName);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
            }
            String str = (String) (Result.m1518isFailureimpl(objM1512constructorimpl) ? "孩子" : objM1512constructorimpl);
            if (imageView != null) {
                imageView.setImageDrawable(new TextAvatarDrawable(str, jLongValue));
            }
            call.invoke(str);
            return;
        }
        RelationDto relation = getRelation(userId.longValue());
        String str2 = "家长";
        if (relation != null && (relationTitle = relation.getRelationTitle()) != null) {
            str2 = relationTitle;
        }
        int resByTitle = LibUserAvatarHelper.INSTANCE.getResByTitle(str2);
        try {
            Result.Companion companion3 = Result.INSTANCE;
            if (imageView == null) {
                unit = null;
            } else {
                imageView.setImageResource(resByTitle);
                unit = Unit.INSTANCE;
            }
            Result.m1512constructorimpl(unit);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m1512constructorimpl(ResultKt.createFailure(th2));
        }
        call.invoke(str2);
    }

    public final Flow<UserRelationDTO> loadUserRelation() {
        return checkUserId(new Function1<Long, Flow<? extends UserRelationDTO>>() {
            @Override
            public Flow<? extends UserRelationDTO> invoke(Long l) {
                return invoke(l.longValue());
            }

            public final Flow<UserRelationDTO> invoke(long j) {
                IHttpApiRequest iHttpApiRequestAddParams = UserRelationHelper.INSTANCE.getRequest(HttpRequestMethod.GET, "/api/v1/userId/" + j + "/relation").addParams("studentId", Long.valueOf(j)).addParams("userId", Long.valueOf(j));
                ApiRequestHelper apiRequestHelper = ApiRequestHelper.INSTANCE;
                Type type = new TypeToken<UserRelationDTO>() {
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
                return FlowExtendKt.catchXhNetTip(FlowKt.flow(new UserRelationHelper$loadUserRelation$1$invoke$$inlined$sendAsFlowWithTip$2(iHttpApiRequestAddParams, type, null)), "加载用户信息失败");
            }
        });
    }

    public final void updateUserRelation(UserRelationDTO userRelationDTO) {
        Intrinsics.checkNotNullParameter(userRelationDTO, "userRelationDTO");
        userRelation = userRelationDTO;
    }
}
