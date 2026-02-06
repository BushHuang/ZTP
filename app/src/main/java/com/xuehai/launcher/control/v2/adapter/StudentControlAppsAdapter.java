package com.xuehai.launcher.control.v2.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.adapter.DataRecyclerAdapter;
import com.xuehai.launcher.common.data.entity.IData;
import com.xuehai.launcher.common.data.entity.StudentControlInfoEntity;
import com.xuehai.launcher.common.ext.DateExtKt;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.component.glide.GlideUtils;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.databinding.ControlAppItemBinding;
import com.xuehai.launcher.control.v2.data.PersonControlStateEnum;
import com.zaze.utils.ZOnClickHelper;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001+B!\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010!\u001a\u00020\u0007H\u0016J\u0018\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0007H\u0016J\u0018\u0010$\u001a\u00020\u00032\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0007H\u0016J\u0016\u0010(\u001a\u00020\u00112\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010*Ra\u0010\t\u001aI\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u0006,"}, d2 = {"Lcom/xuehai/launcher/control/v2/adapter/StudentControlAppsAdapter;", "Lcom/xuehai/launcher/common/adapter/DataRecyclerAdapter;", "Lcom/xuehai/launcher/common/data/entity/IData;", "Lcom/xuehai/launcher/control/v2/adapter/StudentControlAppsAdapter$ContentHolder;", "list", "", "lessCount", "", "(Ljava/util/List;I)V", "clickAppItem", "Lkotlin/Function3;", "Landroid/view/View;", "Lkotlin/ParameterName;", "name", "view", "data", "position", "", "getClickAppItem", "()Lkotlin/jvm/functions/Function3;", "setClickAppItem", "(Lkotlin/jvm/functions/Function3;)V", "forceMap", "", "", "Lcom/xuehai/launcher/common/data/entity/StudentControlInfoEntity$UserAuthResponse;", "getForceMap", "()Ljava/util/Map;", "isShowBottomLine", "", "isShowChartLine", "getLessCount", "()I", "getItemCount", "onBindViewHolder", "holder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "setAuthResponseInfo", "userAuthResponse", "", "ContentHolder", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StudentControlAppsAdapter extends DataRecyclerAdapter<IData, ContentHolder> {
    private Function3<? super View, ? super IData, ? super Integer, Unit> clickAppItem;
    private final Map<String, StudentControlInfoEntity.UserAuthResponse> forceMap;
    private boolean isShowBottomLine;
    private boolean isShowChartLine;
    private final int lessCount;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J:\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0013"}, d2 = {"Lcom/xuehai/launcher/control/v2/adapter/StudentControlAppsAdapter$ContentHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/xuehai/launcher/control/databinding/ControlAppItemBinding;", "(Lcom/xuehai/launcher/control/databinding/ControlAppItemBinding;)V", "getBinding", "()Lcom/xuehai/launcher/control/databinding/ControlAppItemBinding;", "setContent", "", "bean", "Lcom/xuehai/launcher/common/data/entity/IData;", "isShowLine", "", "isLastPos", "isShowChartLine", "map", "", "", "Lcom/xuehai/launcher/common/data/entity/StudentControlInfoEntity$UserAuthResponse;", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class ContentHolder extends RecyclerView.ViewHolder {
        private final ControlAppItemBinding binding;

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public class WhenMappings {
            public static final int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[PersonControlStateEnum.values().length];
                iArr[PersonControlStateEnum.PERSON_CLOSE.ordinal()] = 1;
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public ContentHolder(ControlAppItemBinding controlAppItemBinding) {
            super(controlAppItemBinding.getRoot());
            Intrinsics.checkNotNullParameter(controlAppItemBinding, "binding");
            this.binding = controlAppItemBinding;
        }

        public final ControlAppItemBinding getBinding() {
            return this.binding;
        }

        public final void setContent(IData bean, boolean isShowLine, boolean isLastPos, boolean isShowChartLine, Map<String, StudentControlInfoEntity.UserAuthResponse> map) {
            Intrinsics.checkNotNullParameter(bean, "bean");
            Intrinsics.checkNotNullParameter(map, "map");
            if (bean.getDataAppIcon().length() == 0) {
                this.binding.ivAppIcon.setImageResource(0);
            } else {
                GlideUtils glideUtils = GlideUtils.INSTANCE;
                ImageView imageView = this.binding.ivAppIcon;
                Intrinsics.checkNotNullExpressionValue(imageView, "binding.ivAppIcon");
                glideUtils.loadImage(imageView, bean.getDataAppIcon());
            }
            this.binding.tvAppName.setText(bean.getContent());
            View view = this.binding.viewLineChart;
            Intrinsics.checkNotNullExpressionValue(view, "line");
            ViewExtKt.showView(view, Boolean.valueOf(isShowChartLine));
            if (view.getVisibility() == 0) {
                if (isShowLine || !isLastPos) {
                    view.setVisibility(0);
                } else {
                    view.setVisibility(8);
                }
            }
            View view2 = this.binding.viewLine;
            Intrinsics.checkNotNullExpressionValue(view2, "binding.viewLine");
            ViewExtKt.showView(view2, Boolean.valueOf(!isShowChartLine));
            StudentControlInfoEntity.UserAuthResponse userAuthResponse = map.get(bean.getDataPackName());
            if (userAuthResponse == null) {
                TextView textView = this.binding.tvForceAll;
                Intrinsics.checkNotNullExpressionValue(textView, "binding.tvForceAll");
                ViewExtKt.showView(textView, false);
                return;
            }
            Integer forceAll = userAuthResponse.getForceAll();
            int iIntValue = forceAll != null ? forceAll.intValue() : 0;
            Long personDisableUntil = userAuthResponse.getPersonDisableUntil();
            long jLongValue = personDisableUntil != null ? personDisableUntil.longValue() : 0L;
            Long disableUntil = userAuthResponse.getDisableUntil();
            long closeTemporaryTime$default = PersonControlStateEnum.Companion.getCloseTemporaryTime$default(PersonControlStateEnum.INSTANCE, Integer.valueOf(iIntValue), Long.valueOf(jLongValue), Long.valueOf(disableUntil != null ? disableUntil.longValue() : 0L), false, 8, null);
            if (closeTemporaryTime$default > 0) {
                TextView textView2 = this.binding.tvForceAll;
                textView2.setTextColor(ContextCompat.getColor(textView2.getContext(), R.color.black_opaque_40));
                textView2.setText("临时解禁至" + DateExtKt.toCloseTemporaryText(closeTemporaryTime$default));
                Intrinsics.checkNotNullExpressionValue(textView2, "this");
                ViewExtKt.showView(textView2, true);
                return;
            }
            PersonControlStateEnum enumByCode = PersonControlStateEnum.INSTANCE.getEnumByCode(Integer.valueOf(iIntValue));
            if (enumByCode == PersonControlStateEnum.PERSON_OBEY) {
                TextView textView3 = this.binding.tvForceAll;
                Intrinsics.checkNotNullExpressionValue(textView3, "binding.tvForceAll");
                ViewExtKt.showView(textView3, false);
            } else {
                TextView textView4 = this.binding.tvForceAll;
                int i = WhenMappings.$EnumSwitchMapping$0[enumByCode.ordinal()] == 1 ? R.color.red : R.color.black_opaque_40;
                Intrinsics.checkNotNullExpressionValue(textView4, "this");
                ViewExtKt.showView(textView4, true);
                textView4.setTextColor(ContextCompat.getColor(textView4.getContext(), i));
                textView4.setText(enumByCode.getDec());
            }
        }
    }

    public StudentControlAppsAdapter() {
        this(null, 0, 3, 0 == true ? 1 : 0);
    }

    public StudentControlAppsAdapter(List<IData> list, int i) {
        super(list);
        this.lessCount = i;
        this.forceMap = new LinkedHashMap();
    }

    public StudentControlAppsAdapter(List list, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : list, (i2 & 2) != 0 ? 5 : i);
    }

    private static final void m753onBindViewHolder$lambda1(StudentControlAppsAdapter studentControlAppsAdapter, int i, View view) {
        Intrinsics.checkNotNullParameter(studentControlAppsAdapter, "this$0");
        Function3<? super View, ? super IData, ? super Integer, Unit> function3 = studentControlAppsAdapter.clickAppItem;
        if (function3 != null) {
            Intrinsics.checkNotNullExpressionValue(view, "it");
            function3.invoke(view, studentControlAppsAdapter.getDataList().get(i), Integer.valueOf(i));
        }
    }

    public final Function3<View, IData, Integer, Unit> getClickAppItem() {
        return this.clickAppItem;
    }

    public final Map<String, StudentControlInfoEntity.UserAuthResponse> getForceMap() {
        return this.forceMap;
    }

    @Override
    public int getLength() {
        List<IData> dataList = getDataList();
        if (dataList == null || dataList.isEmpty()) {
            return 0;
        }
        return getDataList().size();
    }

    public final int getLessCount() {
        return this.lessCount;
    }

    @Override
    public void onBindViewHolder(ContentHolder holder, final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ZOnClickHelper.setOnClickListener(holder.itemView, new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                StudentControlAppsAdapter.m753onBindViewHolder$lambda1(this.f$0, position, view);
            }
        });
        holder.setContent(getDataList().get(position), this.isShowBottomLine, position == getLength() - 1, this.isShowChartLine, this.forceMap);
    }

    @Override
    public ContentHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ControlAppItemBinding controlAppItemBindingInflate = ControlAppItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(controlAppItemBindingInflate, "inflate(LayoutInflater.f….context), parent, false)");
        return new ContentHolder(controlAppItemBindingInflate);
    }

    public final void setAuthResponseInfo(List<StudentControlInfoEntity.UserAuthResponse> userAuthResponse) {
        if (userAuthResponse != null) {
            for (StudentControlInfoEntity.UserAuthResponse userAuthResponse2 : userAuthResponse) {
                Map<String, StudentControlInfoEntity.UserAuthResponse> map = this.forceMap;
                String packageName = userAuthResponse2.getPackageName();
                if (packageName == null) {
                    packageName = "";
                }
                map.put(packageName, userAuthResponse2);
            }
        }
        notifyDataSetChanged();
    }

    public final void setClickAppItem(Function3<? super View, ? super IData, ? super Integer, Unit> function3) {
        this.clickAppItem = function3;
    }
}
