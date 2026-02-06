package com.xh.module.taskrewardstu.modules.quality.helper;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.tencent.mmkv.MMKV;
import com.xh.module.taskrewardstu.base.BaseViewModel;
import com.xh.module.taskrewardstu.mmkv.MMKVHelper;
import com.xh.module.taskrewardstu.modules.quality.QualityTaskTypeEnum;
import com.xh.module.taskrewardstu.modules.quality.bean.QualityTaskRangeBean;
import com.xh.module.taskrewardstu.modules.quality.helper.QualityTaskRangeHelper;
import com.xh.module.taskrewardstu.modules.usertask.bean.GradeBean;
import com.xh.module.taskrewardstu.modules.usertask.model.UserTaskModel;
import com.xh.response.libcommon.base.core.ViewModelReqBuilder;
import com.xh.response.libcommon.base.core.ViewModelReqsKt;
import com.xh.response.libcommon.event.UserChildChangeEvent;
import com.xh.response.libcommon.extension.ToastExtendKt;
import com.xh.response.libcommon.helper.GsonHelper;
import com.xh.response.libcommon.manager.LibUserManager;
import com.xh.response.libcommon.utils.EventBusUtil;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.greenrobot.eventbus.Subscribe;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003,-.B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006J,\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060\rH\u0002J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0019\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0002\u0010\u0015J$\u0010\u0016\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\rH\u0002J\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\b\u0010\u001a\u001a\u00020\u0012H\u0002J\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u0018J\u0019\u0010\u001c\u001a\u00020\u00122\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0002\u0010\u0015J\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00120\u0018J\u0010\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0012J\u0010\u0010\"\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0012J6\u0010#\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u000e2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060\rJ\u0010\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020'H\u0007J\u0012\u0010(\u001a\u0004\u0018\u00010\u000e2\b\u0010)\u001a\u0004\u0018\u00010\u0010J\u001a\u0010*\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010+\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020\u000eH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/helper/QualityTaskRangeHelper;", "", "()V", "defDefNetItemConfig", "Lcom/xh/module/taskrewardstu/modules/quality/helper/QualityTaskRangeHelper$DefNetItemConfig;", "clear", "", "createDefRange", "vm", "Lcom/xh/module/taskrewardstu/base/BaseViewModel;", "type", "Lcom/xh/module/taskrewardstu/modules/quality/QualityTaskTypeEnum;", "success", "Lkotlin/Function1;", "Lcom/xh/module/taskrewardstu/modules/quality/helper/QualityTaskRangeHelper$SelectRange;", "createKey", "", "getGradeDef", "Lcom/xh/module/taskrewardstu/modules/quality/helper/QualityTaskRangeHelper$Item;", "grade", "", "(Ljava/lang/Integer;)Lcom/xh/module/taskrewardstu/modules/quality/helper/QualityTaskRangeHelper$Item;", "getGradeItemFromNet", "getGradeList", "", "getLocalRange", "getRangeDef", "getRangeList", "getSemesterDef", "semester", "getSemesterList", "isExtracurricular", "", "item", "isInClass", "loadDefRange", "def", "onChildChangeEvent", "event", "Lcom/xh/response/libcommon/event/UserChildChangeEvent;", "reversalToRange", "range", "saveLocalRange", "useBefore", "DefNetItemConfig", "Item", "SelectRange", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class QualityTaskRangeHelper {
    public static final QualityTaskRangeHelper INSTANCE;
    private static volatile DefNetItemConfig defDefNetItemConfig;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/helper/QualityTaskRangeHelper$DefNetItemConfig;", "", "grade", "Lcom/xh/module/taskrewardstu/modules/quality/helper/QualityTaskRangeHelper$Item;", "semester", "(Lcom/xh/module/taskrewardstu/modules/quality/helper/QualityTaskRangeHelper$Item;Lcom/xh/module/taskrewardstu/modules/quality/helper/QualityTaskRangeHelper$Item;)V", "getGrade", "()Lcom/xh/module/taskrewardstu/modules/quality/helper/QualityTaskRangeHelper$Item;", "getSemester", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class DefNetItemConfig {
        private final Item grade;
        private final Item semester;

        public DefNetItemConfig(Item item, Item item2) {
            Intrinsics.checkNotNullParameter(item, "grade");
            Intrinsics.checkNotNullParameter(item2, "semester");
            this.grade = item;
            this.semester = item2;
        }

        public static DefNetItemConfig copy$default(DefNetItemConfig defNetItemConfig, Item item, Item item2, int i, Object obj) {
            if ((i & 1) != 0) {
                item = defNetItemConfig.grade;
            }
            if ((i & 2) != 0) {
                item2 = defNetItemConfig.semester;
            }
            return defNetItemConfig.copy(item, item2);
        }

        public final Item getGrade() {
            return this.grade;
        }

        public final Item getSemester() {
            return this.semester;
        }

        public final DefNetItemConfig copy(Item grade, Item semester) {
            Intrinsics.checkNotNullParameter(grade, "grade");
            Intrinsics.checkNotNullParameter(semester, "semester");
            return new DefNetItemConfig(grade, semester);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DefNetItemConfig)) {
                return false;
            }
            DefNetItemConfig defNetItemConfig = (DefNetItemConfig) other;
            return Intrinsics.areEqual(this.grade, defNetItemConfig.grade) && Intrinsics.areEqual(this.semester, defNetItemConfig.semester);
        }

        public final Item getGrade() {
            return this.grade;
        }

        public final Item getSemester() {
            return this.semester;
        }

        public int hashCode() {
            return (this.grade.hashCode() * 31) + this.semester.hashCode();
        }

        public String toString() {
            return "DefNetItemConfig(grade=" + this.grade + ", semester=" + this.semester + ')';
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\u0006\u0010\u0015\u001a\u00020\u0005J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/helper/QualityTaskRangeHelper$Item;", "", "index", "", "name", "", "subName", "(ILjava/lang/String;Ljava/lang/String;)V", "getIndex", "()I", "getName", "()Ljava/lang/String;", "getSubName", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "showName", "toString", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Item {
        private final int index;
        private final String name;
        private final String subName;

        public Item(int i, String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "name");
            this.index = i;
            this.name = str;
            this.subName = str2;
        }

        public Item(int i, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, str, (i2 & 4) != 0 ? null : str2);
        }

        public static Item copy$default(Item item, int i, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = item.index;
            }
            if ((i2 & 2) != 0) {
                str = item.name;
            }
            if ((i2 & 4) != 0) {
                str2 = item.subName;
            }
            return item.copy(i, str, str2);
        }

        public final int getIndex() {
            return this.index;
        }

        public final String getName() {
            return this.name;
        }

        public final String getSubName() {
            return this.subName;
        }

        public final Item copy(int index, String name, String subName) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new Item(index, name, subName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return this.index == item.index && Intrinsics.areEqual(this.name, item.name) && Intrinsics.areEqual(this.subName, item.subName);
        }

        public final int getIndex() {
            return this.index;
        }

        public final String getName() {
            return this.name;
        }

        public final String getSubName() {
            return this.subName;
        }

        public int hashCode() {
            int iHashCode = ((this.index * 31) + this.name.hashCode()) * 31;
            String str = this.subName;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public final String showName() {
            String str = this.subName;
            return str == null ? this.name : str;
        }

        public String toString() {
            return "Item(index=" + this.index + ", name=" + this.name + ", subName=" + ((Object) this.subName) + ')';
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u0014\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\u0006\u0010\u001b\u001a\u00020\u0017J\u0010\u0010\u001c\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0000J\u0006\u0010\u001d\u001a\u00020\u001eJ\u0010\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010 \u001a\u00020\u001eJ\t\u0010!\u001a\u00020\u001eHÖ\u0001R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\n¨\u0006\""}, d2 = {"Lcom/xh/module/taskrewardstu/modules/quality/helper/QualityTaskRangeHelper$SelectRange;", "", "range", "Lcom/xh/module/taskrewardstu/modules/quality/helper/QualityTaskRangeHelper$Item;", "grade", "semester", "(Lcom/xh/module/taskrewardstu/modules/quality/helper/QualityTaskRangeHelper$Item;Lcom/xh/module/taskrewardstu/modules/quality/helper/QualityTaskRangeHelper$Item;Lcom/xh/module/taskrewardstu/modules/quality/helper/QualityTaskRangeHelper$Item;)V", "getGrade", "()Lcom/xh/module/taskrewardstu/modules/quality/helper/QualityTaskRangeHelper$Item;", "setGrade", "(Lcom/xh/module/taskrewardstu/modules/quality/helper/QualityTaskRangeHelper$Item;)V", "getRange", "getSemester", "setSemester", "checkUse", "", "canUse", "Lkotlin/Function0;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "isInClass", "isSame", "toSaveRange", "", "toShow", "Symbol", "toString", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class SelectRange {
        private Item grade;
        private final Item range;
        private Item semester;

        public SelectRange(Item item, Item item2, Item item3) {
            this.range = item;
            this.grade = item2;
            this.semester = item3;
        }

        public static SelectRange copy$default(SelectRange selectRange, Item item, Item item2, Item item3, int i, Object obj) {
            if ((i & 1) != 0) {
                item = selectRange.range;
            }
            if ((i & 2) != 0) {
                item2 = selectRange.grade;
            }
            if ((i & 4) != 0) {
                item3 = selectRange.semester;
            }
            return selectRange.copy(item, item2, item3);
        }

        public static String toShow$default(SelectRange selectRange, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = "/";
            }
            return selectRange.toShow(str);
        }

        public final void checkUse(Function0<Unit> canUse) {
            Intrinsics.checkNotNullParameter(canUse, "canUse");
            if (this.range == null) {
                ToastExtendKt.toast$default("请选择范围", false, 1, (Object) null);
                return;
            }
            if (!isInClass()) {
                if (this.grade == null) {
                    ToastExtendKt.toast$default("请选择年级", false, 1, (Object) null);
                    return;
                } else if (this.semester == null) {
                    ToastExtendKt.toast$default("请选择学期", false, 1, (Object) null);
                    return;
                }
            }
            canUse.invoke();
        }

        public final Item getRange() {
            return this.range;
        }

        public final Item getGrade() {
            return this.grade;
        }

        public final Item getSemester() {
            return this.semester;
        }

        public final SelectRange copy(Item range, Item grade, Item semester) {
            return new SelectRange(range, grade, semester);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SelectRange)) {
                return false;
            }
            SelectRange selectRange = (SelectRange) other;
            return Intrinsics.areEqual(this.range, selectRange.range) && Intrinsics.areEqual(this.grade, selectRange.grade) && Intrinsics.areEqual(this.semester, selectRange.semester);
        }

        public final Item getGrade() {
            return this.grade;
        }

        public final Item getRange() {
            return this.range;
        }

        public final Item getSemester() {
            return this.semester;
        }

        public int hashCode() {
            Item item = this.range;
            int iHashCode = (item == null ? 0 : item.hashCode()) * 31;
            Item item2 = this.grade;
            int iHashCode2 = (iHashCode + (item2 == null ? 0 : item2.hashCode())) * 31;
            Item item3 = this.semester;
            return iHashCode2 + (item3 != null ? item3.hashCode() : 0);
        }

        public final boolean isInClass() {
            return QualityTaskRangeHelper.INSTANCE.isInClass(this.range);
        }

        public final boolean isSame(SelectRange other) {
            if (other == null) {
                return false;
            }
            Item item = this.range;
            Integer numValueOf = item == null ? null : Integer.valueOf(item.getIndex());
            Item item2 = other.range;
            if (!Intrinsics.areEqual(numValueOf, item2 == null ? null : Integer.valueOf(item2.getIndex()))) {
                return false;
            }
            Item item3 = this.grade;
            Integer numValueOf2 = item3 == null ? null : Integer.valueOf(item3.getIndex());
            Item item4 = other.grade;
            if (!Intrinsics.areEqual(numValueOf2, item4 == null ? null : Integer.valueOf(item4.getIndex()))) {
                return false;
            }
            Item item5 = this.semester;
            Integer numValueOf3 = item5 == null ? null : Integer.valueOf(item5.getIndex());
            Item item6 = other.semester;
            return Intrinsics.areEqual(numValueOf3, item6 != null ? Integer.valueOf(item6.getIndex()) : null);
        }

        public final void setGrade(Item item) {
            this.grade = item;
        }

        public final void setSemester(Item item) {
            this.semester = item;
        }

        public final String toSaveRange() {
            GsonHelper gsonHelper = GsonHelper.INSTANCE;
            Item item = this.range;
            Integer numValueOf = item == null ? null : Integer.valueOf(item.getIndex());
            Item item2 = this.grade;
            Integer numValueOf2 = item2 == null ? null : Integer.valueOf(item2.getIndex());
            Item item3 = this.semester;
            return gsonHelper.toJsonExt(new QualityTaskRangeBean(numValueOf, numValueOf2, item3 != null ? Integer.valueOf(item3.getIndex()) : null));
        }

        public final String toShow(String Symbol) {
            String name;
            String name2;
            String name3;
            Intrinsics.checkNotNullParameter(Symbol, "Symbol");
            Item item = this.range;
            String str = "";
            if (item != null && (name3 = item.getName()) != null) {
                str = name3;
            }
            StringBuilder sb = new StringBuilder(str);
            if (isInClass()) {
                Item item2 = this.grade;
                if (item2 != null && (name2 = item2.getName()) != null) {
                    sb.append(Symbol);
                    sb.append(name2);
                }
                Item item3 = this.semester;
                if (item3 != null && (name = item3.getName()) != null) {
                    sb.append(Symbol);
                    sb.append(name);
                }
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
            return string;
        }

        public String toString() {
            return "SelectRange(range=" + this.range + ", grade=" + this.grade + ", semester=" + this.semester + ')';
        }
    }

    static {
        QualityTaskRangeHelper qualityTaskRangeHelper = new QualityTaskRangeHelper();
        INSTANCE = qualityTaskRangeHelper;
        EventBusUtil.register(qualityTaskRangeHelper);
    }

    private QualityTaskRangeHelper() {
    }

    private final void createDefRange(BaseViewModel vm, QualityTaskTypeEnum type, final Function1<? super SelectRange, Unit> success) {
        final Item rangeDef = getRangeDef();
        DefNetItemConfig defNetItemConfig = defDefNetItemConfig;
        if (defNetItemConfig != null) {
            success.invoke(new SelectRange(rangeDef, defNetItemConfig.getGrade(), defNetItemConfig.getSemester()));
        } else {
            getGradeItemFromNet(vm, new Function1<DefNetItemConfig, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(DefNetItemConfig defNetItemConfig2) {
                    invoke2(defNetItemConfig2);
                    return Unit.INSTANCE;
                }

                public final void invoke2(DefNetItemConfig defNetItemConfig2) {
                    Intrinsics.checkNotNullParameter(defNetItemConfig2, "it");
                    success.invoke(new SelectRange(rangeDef, defNetItemConfig2.getGrade(), defNetItemConfig2.getSemester()));
                }
            });
        }
    }

    private final String createKey(QualityTaskTypeEnum type) {
        StringBuilder sb = new StringBuilder();
        sb.append("QUALITY_TASK_RANGE_LAST_");
        Long childUserId = LibUserManager.INSTANCE.get().getChildUserId();
        sb.append(childUserId == null ? 0L : childUserId.longValue());
        sb.append('_');
        sb.append(type.getValue());
        return sb.toString();
    }

    private final Item getGradeDef(Integer grade) {
        Item item;
        List<Item> gradeList = getGradeList();
        Object obj = null;
        if ((((((grade != null && grade.intValue() == 11) || (grade != null && grade.intValue() == 12)) || (grade != null && grade.intValue() == 13)) || (grade != null && grade.intValue() == 14)) || (grade != null && grade.intValue() == 15)) || (grade != null && grade.intValue() == 16)) {
            int iIntValue = grade.intValue() - 10;
            Iterator<T> it = gradeList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((Item) next).getIndex() == iIntValue) {
                    obj = next;
                    break;
                }
            }
            item = (Item) obj;
        } else {
            if (((grade != null && grade.intValue() == 21) || (grade != null && grade.intValue() == 22)) || (grade != null && grade.intValue() == 23)) {
                int iIntValue2 = (grade.intValue() - 20) + 6;
                Iterator<T> it2 = gradeList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next2 = it2.next();
                    if (((Item) next2).getIndex() == iIntValue2) {
                        obj = next2;
                        break;
                    }
                }
                item = (Item) obj;
            } else {
                item = (Item) null;
            }
        }
        return item == null ? (Item) CollectionsKt.first((List) gradeList) : item;
    }

    static Item getGradeDef$default(QualityTaskRangeHelper qualityTaskRangeHelper, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        return qualityTaskRangeHelper.getGradeDef(num);
    }

    private final void getGradeItemFromNet(BaseViewModel vm, final Function1<? super DefNetItemConfig, Unit> success) {
        final Flow<GradeBean> userGrade = new UserTaskModel().getUserGrade();
        ViewModelReqsKt.request$default(vm, FlowKt.m2971catch(new Flow<DefNetItemConfig>() {

            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                final FlowCollector $this_unsafeFlow;

                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.quality.helper.QualityTaskRangeHelper$getGradeItemFromNet$$inlined$map$1$2", f = "QualityTaskRangeHelper.kt", i = {}, l = {224}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                @Override
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        GradeBean gradeBean = (GradeBean) obj;
                        QualityTaskRangeHelper.DefNetItemConfig defNetItemConfig = new QualityTaskRangeHelper.DefNetItemConfig(QualityTaskRangeHelper.INSTANCE.getGradeDef(gradeBean == null ? null : gradeBean.getGrade()), QualityTaskRangeHelper.INSTANCE.getSemesterDef(gradeBean != null ? gradeBean.getSemester() : null));
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(defNetItemConfig, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override
            public Object collect(FlowCollector<? super QualityTaskRangeHelper.DefNetItemConfig> flowCollector, Continuation continuation) {
                Object objCollect = userGrade.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, new QualityTaskRangeHelper$getGradeItemFromNet$req$2(null)), null, new Function1<ViewModelReqBuilder<DefNetItemConfig>, Unit>() {

            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/xh/module/taskrewardstu/modules/quality/helper/QualityTaskRangeHelper$DefNetItemConfig;"}, k = 3, mv = {1, 6, 0}, xi = 48)
            @DebugMetadata(c = "com.xh.module.taskrewardstu.modules.quality.helper.QualityTaskRangeHelper$getGradeItemFromNet$1$1", f = "QualityTaskRangeHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C00631 extends SuspendLambda implements Function2<DefNetItemConfig, Continuation<? super Unit>, Object> {
                final Function1<DefNetItemConfig, Unit> $success;
                Object L$0;
                int label;

                C00631(Function1<? super DefNetItemConfig, Unit> function1, Continuation<? super C00631> continuation) {
                    super(2, continuation);
                    this.$success = function1;
                }

                @Override
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C00631 c00631 = new C00631(this.$success, continuation);
                    c00631.L$0 = obj;
                    return c00631;
                }

                @Override
                public final Object invoke(DefNetItemConfig defNetItemConfig, Continuation<? super Unit> continuation) {
                    return ((C00631) create(defNetItemConfig, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    DefNetItemConfig defNetItemConfig = (DefNetItemConfig) this.L$0;
                    QualityTaskRangeHelper qualityTaskRangeHelper = QualityTaskRangeHelper.INSTANCE;
                    QualityTaskRangeHelper.defDefNetItemConfig = defNetItemConfig;
                    this.$success.invoke(defNetItemConfig);
                    return Unit.INSTANCE;
                }
            }

            {
                super(1);
            }

            @Override
            public Unit invoke(ViewModelReqBuilder<DefNetItemConfig> viewModelReqBuilder) {
                invoke2(viewModelReqBuilder);
                return Unit.INSTANCE;
            }

            public final void invoke2(ViewModelReqBuilder<DefNetItemConfig> viewModelReqBuilder) {
                Intrinsics.checkNotNullParameter(viewModelReqBuilder, "$this$request");
                viewModelReqBuilder.success(new C00631(success, null));
            }
        }, 2, null);
    }

    private final SelectRange getLocalRange(QualityTaskTypeEnum type) {
        Object objM1512constructorimpl;
        String strCreateKey = createKey(type);
        MMKVHelper mMKVHelper = MMKVHelper.INSTANCE;
        MMKV mmkv = MMKVHelper.getMMKV();
        GsonHelper gsonHelper = GsonHelper.INSTANCE;
        String string = mmkv == null ? null : mmkv.getString(strCreateKey, null);
        try {
            Result.Companion companion = Result.INSTANCE;
            Gson gson = GsonHelper.INSTANCE.getGson();
            GsonHelper gsonHelper2 = GsonHelper.INSTANCE;
            Type type2 = new TypeToken<SelectRange>() {
            }.getType();
            Intrinsics.checkNotNullExpressionValue(type2, "object : TypeToken<T>() {}.type");
            objM1512constructorimpl = Result.m1512constructorimpl(gson.fromJson(string, type2));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        return (SelectRange) (Result.m1518isFailureimpl(objM1512constructorimpl) ? null : objM1512constructorimpl);
    }

    private final Item getRangeDef() {
        return (Item) CollectionsKt.first((List) getRangeList());
    }

    private final Item getSemesterDef(Integer semester) {
        Object next;
        List<Item> semesterList = getSemesterList();
        Iterator<T> it = semesterList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (semester != null && ((Item) next).getIndex() == semester.intValue()) {
                break;
            }
        }
        Item item = (Item) next;
        return item == null ? (Item) CollectionsKt.first((List) semesterList) : item;
    }

    static Item getSemesterDef$default(QualityTaskRangeHelper qualityTaskRangeHelper, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            num = 1;
        }
        return qualityTaskRangeHelper.getSemesterDef(num);
    }

    public static void loadDefRange$default(QualityTaskRangeHelper qualityTaskRangeHelper, BaseViewModel baseViewModel, QualityTaskTypeEnum qualityTaskTypeEnum, SelectRange selectRange, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            selectRange = null;
        }
        qualityTaskRangeHelper.loadDefRange(baseViewModel, qualityTaskTypeEnum, selectRange, function1);
    }

    public static void saveLocalRange$default(QualityTaskRangeHelper qualityTaskRangeHelper, QualityTaskTypeEnum qualityTaskTypeEnum, SelectRange selectRange, int i, Object obj) {
        if ((i & 2) != 0) {
            selectRange = null;
        }
        qualityTaskRangeHelper.saveLocalRange(qualityTaskTypeEnum, selectRange);
    }

    private final SelectRange useBefore(SelectRange range) {
        if (range.getGrade() == null) {
            range.setGrade(getGradeDef$default(this, null, 1, null));
        }
        if (range.getSemester() == null) {
            range.setSemester(getSemesterDef$default(this, null, 1, null));
        }
        return range;
    }

    public final void clear() {
        defDefNetItemConfig = null;
    }

    public final List<Item> getGradeList() {
        int i = 4;
        DefaultConstructorMarker defaultConstructorMarker = null;
        return CollectionsKt.arrayListOf(new Item(1, "一年级", null, 4, null), new Item(2, "二年级", null, 4, null), new Item(3, "三年级", 0 == true ? 1 : 0, i, defaultConstructorMarker), new Item(4, "四年级", 0 == true ? 1 : 0, i, defaultConstructorMarker), new Item(5, "五年级", 0 == true ? 1 : 0, i, defaultConstructorMarker), new Item(6, "六年级", 0 == true ? 1 : 0, i, defaultConstructorMarker), new Item(7, "七年级", 0 == true ? 1 : 0, i, defaultConstructorMarker), new Item(8, "八年级", 0 == true ? 1 : 0, i, defaultConstructorMarker), new Item(9, "九年级", 0 == true ? 1 : 0, i, defaultConstructorMarker));
    }

    public final List<Item> getRangeList() {
        return CollectionsKt.arrayListOf(new Item(1, "课内", "课内(部编)"), new Item(2, "课外", null, 4, null));
    }

    public final List<Item> getSemesterList() {
        return CollectionsKt.arrayListOf(new Item(1, "上学期", null, 4, null), new Item(2, "下学期", null, 4, null));
    }

    public final boolean isExtracurricular(Item item) {
        return item != null && item.getIndex() == 2;
    }

    public final boolean isInClass(Item item) {
        return item != null && item.getIndex() == 1;
    }

    public final void loadDefRange(BaseViewModel vm, QualityTaskTypeEnum type, SelectRange def, final Function1<? super SelectRange, Unit> success) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(success, "success");
        if (def != null) {
            success.invoke(useBefore(def));
            return;
        }
        SelectRange localRange = getLocalRange(type);
        if (localRange != null) {
            success.invoke(useBefore(localRange));
        } else {
            createDefRange(vm, type, new Function1<SelectRange, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(SelectRange selectRange) {
                    invoke2(selectRange);
                    return Unit.INSTANCE;
                }

                public final void invoke2(SelectRange selectRange) {
                    Intrinsics.checkNotNullParameter(selectRange, "it");
                    success.invoke(QualityTaskRangeHelper.INSTANCE.useBefore(selectRange));
                }
            });
        }
    }

    @Subscribe
    public final void onChildChangeEvent(UserChildChangeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        clear();
    }

    public final SelectRange reversalToRange(String range) {
        Object objM1512constructorimpl;
        Object next;
        Object next2;
        String str = range;
        Object obj = null;
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            Gson gson = GsonHelper.INSTANCE.getGson();
            GsonHelper gsonHelper = GsonHelper.INSTANCE;
            Type type = new TypeToken<QualityTaskRangeBean>() {
            }.getType();
            Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<T>() {}.type");
            objM1512constructorimpl = Result.m1512constructorimpl(gson.fromJson(range, type));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1518isFailureimpl(objM1512constructorimpl)) {
            objM1512constructorimpl = null;
        }
        QualityTaskRangeBean qualityTaskRangeBean = (QualityTaskRangeBean) objM1512constructorimpl;
        if (qualityTaskRangeBean == null) {
            return null;
        }
        Iterator<T> it = getRangeList().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Integer range2 = qualityTaskRangeBean.getRange();
            if (range2 != null && range2.intValue() == ((Item) next).getIndex()) {
                break;
            }
        }
        Item item = (Item) next;
        Iterator<T> it2 = getGradeList().iterator();
        while (true) {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
            Integer grade = qualityTaskRangeBean.getGrade();
            if (grade != null && grade.intValue() == ((Item) next2).getIndex()) {
                break;
            }
        }
        Item item2 = (Item) next2;
        Iterator<T> it3 = getSemesterList().iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            Object next3 = it3.next();
            Integer semester = qualityTaskRangeBean.getSemester();
            if (semester != null && semester.intValue() == ((Item) next3).getIndex()) {
                obj = next3;
                break;
            }
        }
        return new SelectRange(item, item2, (Item) obj);
    }

    public final void saveLocalRange(QualityTaskTypeEnum type, SelectRange range) {
        Intrinsics.checkNotNullParameter(type, "type");
        MMKVHelper.putKv$default(createKey(type), range, null, 4, null);
    }
}
