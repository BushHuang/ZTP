package com.xuehai.launcher.control.v2.adapter;

import android.view.View;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.xuehai.launcher.common.data.entity.SearchStudentEntity;
import com.xuehai.launcher.common.data.entity.StudentAuthDto;
import com.xuehai.launcher.control.R;
import com.xuehai.launcher.control.v2.data.StudentAuthWarp;
import com.xuehai.launcher.control.v2.utils.CustomAvatarDrawable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001/B\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006J \u0010\f\u001a\u00020\n2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\bJ\u0018\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0018\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0002H\u0014J&\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00022\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u000eH\u0014J\u0018\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0002H\u0002J\u0018\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0002H\u0002J\u001e\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u000eJ\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00020\u000eJ\u0006\u0010!\u001a\u00020\u0013J\u0018\u0010\"\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0018\u0010#\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0006\u0010$\u001a\u00020\bJ\b\u0010%\u001a\u00020\nH\u0002J\u000e\u0010&\u001a\u00020\n2\u0006\u0010'\u001a\u00020\bJ \u0010(\u001a\u00020\n2\u0006\u0010)\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\b2\b\b\u0002\u0010%\u001a\u00020\bJ&\u0010(\u001a\u00020\n2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u0010*\u001a\u00020\b2\b\b\u0002\u0010%\u001a\u00020\bJ\u0018\u0010,\u001a\u00020\n2\u0006\u0010-\u001a\u00020.2\u0006\u0010\u0011\u001a\u00020\u0002H\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/xuehai/launcher/control/v2/adapter/StudentListBatchControlAdapter;", "Lcom/chad/library/adapter/base/BaseMultiItemQuickAdapter;", "Lcom/xuehai/launcher/control/v2/data/StudentAuthWarp;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "()V", "_callBack", "Lcom/xuehai/launcher/control/v2/adapter/StudentListBatchControlAdapter$CallBack;", "_supAll", "", "bindCallBack", "", "callBack", "bindData", "data", "", "supAll", "checkCanSelect", "item", "position", "", "convert", "holder", "payloads", "", "convertClassView", "convertStudentView", "findTopLevel", "Lkotlin/Pair;", "parentCatalogId", "", "getSearchStudentData", "Lcom/xuehai/launcher/common/data/entity/SearchStudentEntity;", "getSelect", "getSelectCount", "handleLevel0Click", "handleLevel1Click", "isCheckedAll", "notifySelectChange", "onCheckAll", "isChecked", "updateSelect", "catalog", "isSelect", "list", "updateSelectView", "view", "Landroid/view/View;", "CallBack", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StudentListBatchControlAdapter extends BaseMultiItemQuickAdapter<StudentAuthWarp, BaseViewHolder> {
    private CallBack _callBack;
    private boolean _supAll;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0016J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0003H&J\u0018\u0010\f\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\r"}, d2 = {"Lcom/xuehai/launcher/control/v2/adapter/StudentListBatchControlAdapter$CallBack;", "", "onCheckCanSelect", "", "count", "", "item", "Lcom/xuehai/launcher/control/v2/data/StudentAuthWarp;", "position", "onSelectChange", "", "isCheckedAll", "onStudentClick", "module-control_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface CallBack {

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public static final class DefaultImpls {
            public static boolean onCheckCanSelect(CallBack callBack, int i, StudentAuthWarp studentAuthWarp, int i2) {
                Intrinsics.checkNotNullParameter(studentAuthWarp, "item");
                return true;
            }
        }

        boolean onCheckCanSelect(int count, StudentAuthWarp item, int position);

        void onSelectChange(int count, boolean isCheckedAll);

        void onStudentClick(int position, StudentAuthWarp item);
    }

    public StudentListBatchControlAdapter() {
        super(null, 1, 0 == true ? 1 : 0);
        this._supAll = true;
        addItemType(0, R.layout.item_student_list_batch_class_info);
        addItemType(1, R.layout.item_student_list_batch_info);
        addChildClickViewIds(R.id.ivSelectClass, R.id.rlStudentInfoItem, R.id.ivSelectStu);
        setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                StudentListBatchControlAdapter.m754_init_$lambda0(this.f$0, baseQuickAdapter, view, i);
            }
        });
    }

    private static final void m754_init_$lambda0(StudentListBatchControlAdapter studentListBatchControlAdapter, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Intrinsics.checkNotNullParameter(studentListBatchControlAdapter, "this$0");
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        Object itemOrNull = baseQuickAdapter.getItemOrNull(i);
        StudentAuthWarp studentAuthWarp = itemOrNull instanceof StudentAuthWarp ? (StudentAuthWarp) itemOrNull : null;
        if (studentAuthWarp == null) {
            return;
        }
        int id = view.getId();
        if (id == R.id.rlStudentInfoItem) {
            CallBack callBack = studentListBatchControlAdapter._callBack;
            if (callBack != null) {
                callBack.onStudentClick(i, studentAuthWarp);
                return;
            }
            return;
        }
        if (id == R.id.ivSelectClass || id == R.id.ivSelectStu) {
            int level = studentAuthWarp.getLevel();
            if (level != 0) {
                if (level != 1) {
                    return;
                }
                studentListBatchControlAdapter.handleLevel1Click(studentAuthWarp, i);
            } else if (studentListBatchControlAdapter._supAll && studentAuthWarp.hasSon()) {
                studentListBatchControlAdapter.handleLevel0Click(studentAuthWarp, i);
            }
        }
    }

    public static void bindData$default(StudentListBatchControlAdapter studentListBatchControlAdapter, List list, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        studentListBatchControlAdapter.bindData(list, z);
    }

    private final boolean checkCanSelect(StudentAuthWarp item, int position) {
        if (!this._supAll) {
            CallBack callBack = this._callBack;
            if (!(callBack != null && callBack.onCheckCanSelect(getSelectCount(), item, position))) {
                return false;
            }
        }
        return true;
    }

    private final void convertClassView(BaseViewHolder holder, StudentAuthWarp item) {
        holder.setGone(R.id.ivSelectClass, (this._supAll && item.hasSon()) ? false : true);
        updateSelectView(holder.getView(R.id.ivSelectClass), item);
        holder.setText(R.id.tvClassName, item.getClassName());
    }

    private final void convertStudentView(BaseViewHolder holder, StudentAuthWarp item) {
        StudentAuthDto student = item.getStudent();
        updateSelectView(holder.getView(R.id.ivSelectStu), item);
        String userName = student.getUserName();
        Long userId = student.getUserId();
        holder.setImageDrawable(R.id.ivStudentHeader, new CustomAvatarDrawable(userName, userId != null ? userId.longValue() : 0L));
        int i = R.id.tvStudentName;
        String userName2 = student.getUserName();
        if (userName2 == null) {
            userName2 = "";
        }
        holder.setText(i, userName2);
        holder.setText(R.id.tvAppNames, student.getAppNamesString());
    }

    private final Pair<Integer, StudentAuthWarp> findTopLevel(long parentCatalogId) {
        Iterator it = getData().iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (((StudentAuthWarp) it.next()).getClassId() == parentCatalogId) {
                break;
            }
            i++;
        }
        if (i != -1) {
            return new Pair<>(Integer.valueOf(getHeaderLayoutCount() + i), getData().get(i));
        }
        return null;
    }

    private final void handleLevel0Click(StudentAuthWarp item, int position) {
        ArrayList arrayList;
        boolean z = !item.isSelect();
        List<StudentAuthWarp> children = item.getChildren();
        if (children != null) {
            List<StudentAuthWarp> list = children;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(Long.valueOf(((StudentAuthWarp) it.next()).getClassId()));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        ArrayList arrayList3 = arrayList;
        if (arrayList3 == null || arrayList3.isEmpty()) {
            return;
        }
        Iterator<T> it2 = children.iterator();
        while (it2.hasNext()) {
            ((StudentAuthWarp) it2.next()).setSelect(z);
        }
        item.setSelect(z);
        notifyItemRangeChanged(position, arrayList.size() + 1, Boolean.valueOf(z));
        notifySelectChange();
    }

    private final void handleLevel1Click(StudentAuthWarp item, int position) {
        Pair<Integer, StudentAuthWarp> pairFindTopLevel;
        boolean z = !item.isSelect();
        if (!z || checkCanSelect(item, position)) {
            item.setSelect(z);
            notifyItemChanged(position, Boolean.valueOf(z));
            notifySelectChange();
            if (!this._supAll || (pairFindTopLevel = findTopLevel(item.getClassId())) == null) {
                return;
            }
            pairFindTopLevel.getSecond().bindSelectWithChild();
            notifyItemChanged(pairFindTopLevel.getFirst().intValue(), Boolean.valueOf(pairFindTopLevel.getSecond().isSelect()));
        }
    }

    private final void notifySelectChange() {
        CallBack callBack = this._callBack;
        if (callBack != null) {
            callBack.onSelectChange(getSelectCount(), isCheckedAll());
        }
    }

    public static void updateSelect$default(StudentListBatchControlAdapter studentListBatchControlAdapter, StudentAuthWarp studentAuthWarp, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z2 = true;
        }
        studentListBatchControlAdapter.updateSelect(studentAuthWarp, z, z2);
    }

    public static void updateSelect$default(StudentListBatchControlAdapter studentListBatchControlAdapter, List list, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z2 = true;
        }
        studentListBatchControlAdapter.updateSelect((List<StudentAuthWarp>) list, z, z2);
    }

    private final void updateSelectView(View view, StudentAuthWarp item) {
        view.setSelected(item.isSelect());
    }

    public final void bindCallBack(CallBack callBack) {
        this._callBack = callBack;
    }

    public final void bindData(List<StudentAuthWarp> data, boolean supAll) {
        this._supAll = supAll;
        setList(data);
        notifySelectChange();
    }

    @Override
    protected void convert(BaseViewHolder holder, StudentAuthWarp item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        int itemViewType = holder.getItemViewType();
        if (itemViewType == 0) {
            convertClassView(holder, item);
        } else {
            if (itemViewType != 1) {
                return;
            }
            convertStudentView(holder, item);
        }
    }

    protected void convert(BaseViewHolder holder, StudentAuthWarp item, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        int itemViewType = holder.getItemViewType();
        if (itemViewType == 0) {
            updateSelectView(holder.getView(R.id.ivSelectClass), item);
        } else {
            if (itemViewType != 1) {
                return;
            }
            updateSelectView(holder.getView(R.id.ivSelectStu), item);
        }
    }

    @Override
    public void convert(BaseViewHolder baseViewHolder, Object obj, List list) {
        convert(baseViewHolder, (StudentAuthWarp) obj, (List<? extends Object>) list);
    }

    public final List<SearchStudentEntity> getSearchStudentData() {
        ArrayList arrayList = new ArrayList();
        Iterable data = getData();
        ArrayList<StudentAuthWarp> arrayList2 = new ArrayList();
        for (Object obj : data) {
            if (!((StudentAuthWarp) obj).isTopLevel()) {
                arrayList2.add(obj);
            }
        }
        for (StudentAuthWarp studentAuthWarp : arrayList2) {
            StudentAuthDto student = studentAuthWarp.getStudent();
            arrayList.add(new SearchStudentEntity(student.getUserName(), student.getUserId(), student.getAvatar(), Long.valueOf(studentAuthWarp.getClassId()), studentAuthWarp.getClassName(), null, student.getCustomer(), 32, null));
        }
        return arrayList;
    }

    public final List<StudentAuthWarp> getSelect() {
        Iterable data = getData();
        ArrayList arrayList = new ArrayList();
        for (Object obj : data) {
            StudentAuthWarp studentAuthWarp = (StudentAuthWarp) obj;
            if (!studentAuthWarp.isTopLevel() && studentAuthWarp.isSelect()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final int getSelectCount() {
        Iterable<StudentAuthWarp> data = getData();
        if ((data instanceof Collection) && ((Collection) data).isEmpty()) {
            return 0;
        }
        int i = 0;
        for (StudentAuthWarp studentAuthWarp : data) {
            if ((!studentAuthWarp.isTopLevel() && studentAuthWarp.isSelect()) && (i = i + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return i;
    }

    public final boolean isCheckedAll() {
        if (getData().isEmpty()) {
            return false;
        }
        Iterable data = getData();
        if (!(data instanceof Collection) || !((Collection) data).isEmpty()) {
            Iterator it = data.iterator();
            while (it.hasNext()) {
                if (!((StudentAuthWarp) it.next()).isSelect()) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void onCheckAll(boolean isChecked) {
        for (StudentAuthWarp studentAuthWarp : getData()) {
            List<StudentAuthWarp> children = studentAuthWarp.getChildren();
            if (children != null) {
                Iterator<T> it = children.iterator();
                while (it.hasNext()) {
                    ((StudentAuthWarp) it.next()).setSelect(isChecked);
                }
            }
            studentAuthWarp.setSelect(isChecked);
        }
        notifyDataSetChanged();
        notifySelectChange();
    }

    public final void updateSelect(StudentAuthWarp catalog, boolean isSelect, boolean notifySelectChange) {
        CallBack callBack;
        Intrinsics.checkNotNullParameter(catalog, "catalog");
        catalog.setSelect(isSelect);
        Iterator it = getData().iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else {
                if (((StudentAuthWarp) it.next()).getClassId() == catalog.getClassId()) {
                    break;
                } else {
                    i++;
                }
            }
        }
        notifyItemChanged(i + getHeaderLayoutCount(), Boolean.valueOf(catalog.isSelect()));
        if (!notifySelectChange || (callBack = this._callBack) == null) {
            return;
        }
        callBack.onSelectChange(getSelectCount(), isCheckedAll());
    }

    public final void updateSelect(List<StudentAuthWarp> list, boolean isSelect, boolean notifySelectChange) {
        CallBack callBack;
        Intrinsics.checkNotNullParameter(list, "list");
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            updateSelect((StudentAuthWarp) it.next(), isSelect, false);
        }
        if (!notifySelectChange || (callBack = this._callBack) == null) {
            return;
        }
        callBack.onSelectChange(getSelectCount(), isCheckedAll());
    }
}
