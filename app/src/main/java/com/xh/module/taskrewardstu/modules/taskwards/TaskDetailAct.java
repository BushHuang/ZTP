package com.xh.module.taskrewardstu.modules.taskwards;

import android.graphics.Color;
import android.graphics.Rect;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.base.BaseActivity;
import com.xh.module.taskrewardstu.base.BaseViewModel;
import com.xh.module.taskrewardstu.ext.TimeExtKt;
import com.xh.module.taskrewardstu.modules.RouterManager;
import com.xh.module.taskrewardstu.modules.taskwards.bean.TaskDetailResponse;
import com.xh.module.taskrewardstu.widget.FontAdjustTextView;
import com.xh.response.libcommon.extension.CommonExtendKt;
import com.xh.response.libcommon.extension.StringExtendKt;
import com.xh.response.libcommon.extension.ViewExtendKt;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\t2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0002J\b\u0010\r\u001a\u00020\tH\u0017R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/taskwards/TaskDetailAct;", "Lcom/xh/module/taskrewardstu/base/BaseActivity;", "Lcom/xh/module/taskrewardstu/base/BaseViewModel;", "()V", "mTaskDetailResponse", "Lcom/xh/module/taskrewardstu/modules/taskwards/bean/TaskDetailResponse;", "getLayoutResId", "", "initPhoto", "", "photo", "", "", "initView", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TaskDetailAct extends BaseActivity<BaseViewModel> {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public TaskDetailResponse mTaskDetailResponse;

    private final void initPhoto(List<String> photo) {
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.rcv_photo);
        if (recyclerView == null) {
            return;
        }
        final int i = R.layout.taskrewardstu_task_award_pic;
        final List mutableList = photo == null ? null : CollectionsKt.toMutableList((Collection) photo);
        recyclerView.setAdapter(new BaseQuickAdapter<String, BaseViewHolder>(i, mutableList) {
            @Override
            protected void convert(final BaseViewHolder holder, String item) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                ImageView imageView = (ImageView) holder.getView(R.id.iv_photo);
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Result.m1512constructorimpl(Glide.with(imageView.getContext()).load(item).placeholder(R.drawable.taskrewardstu_pic_loading).into(imageView));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m1512constructorimpl(ResultKt.createFailure(th));
                }
                ViewExtendKt.shakeClickNoMsg(holder.itemView, new Function1<View, Unit>() {
                    {
                        super(1);
                    }

                    @Override
                    public Unit invoke(View view) {
                        invoke2(view);
                        return Unit.INSTANCE;
                    }

                    public final void invoke2(View view) {
                        Intrinsics.checkNotNullParameter(view, "it");
                        RouterManager.INSTANCE.openImagePreview(getData(), holder.getLayoutPosition());
                    }
                });
            }
        });
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        recyclerView.setHasFixedSize(true);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() {
            @Override
            public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                Float fValueOf = Float.valueOf(8.0f);
                outRect.left = CommonExtendKt.dp2px(fValueOf);
                outRect.right = CommonExtendKt.dp2px(fValueOf);
            }
        });
    }

    @Override
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override
    public View _$_findCachedViewById(int i) {
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override
    public int getLayoutResId() {
        return R.layout.taskrewardstu_act_task_detail;
    }

    @Override
    public void initView() {
        Object objM1512constructorimpl;
        Integer evaluationSelf;
        String parentsMessage;
        Integer actualRewardStar;
        Long studentFinishTaskTime;
        Integer grandTotal;
        String name;
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.back);
        if (imageView != null) {
            ViewExtendKt.shakeClickNoMsg(imageView, new Function1<View, Unit>() {
                {
                    super(1);
                }

                @Override
                public Unit invoke(View view) {
                    invoke2(view);
                    return Unit.INSTANCE;
                }

                public final void invoke2(View view) {
                    Intrinsics.checkNotNullParameter(view, "it");
                    TaskDetailAct.this.finish();
                }
            });
        }
        FontAdjustTextView fontAdjustTextView = (FontAdjustTextView) _$_findCachedViewById(R.id.tv_name);
        String str = "";
        if (fontAdjustTextView != null) {
            TaskDetailResponse taskDetailResponse = this.mTaskDetailResponse;
            fontAdjustTextView.setText((taskDetailResponse == null || (name = taskDetailResponse.getName()) == null) ? "" : name);
        }
        FontAdjustTextView fontAdjustTextView2 = (FontAdjustTextView) _$_findCachedViewById(R.id.tv_tip);
        int iIntValue = 0;
        if (fontAdjustTextView2 != null) {
            StringBuilder sb = new StringBuilder();
            sb.append("已累计坚持");
            TaskDetailResponse taskDetailResponse2 = this.mTaskDetailResponse;
            sb.append((taskDetailResponse2 == null || (grandTotal = taskDetailResponse2.getGrandTotal()) == null) ? 0 : grandTotal.intValue());
            sb.append((char) 22825);
            fontAdjustTextView2.setText(sb.toString());
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            TaskDetailResponse taskDetailResponse3 = this.mTaskDetailResponse;
            objM1512constructorimpl = Result.m1512constructorimpl((taskDetailResponse3 == null || (studentFinishTaskTime = taskDetailResponse3.getStudentFinishTaskTime()) == null) ? null : TimeExtKt.formatMillisecondToMonthDay(studentFinishTaskTime.longValue()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1512constructorimpl = Result.m1512constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1518isFailureimpl(objM1512constructorimpl)) {
            objM1512constructorimpl = "";
        }
        String str2 = (String) objM1512constructorimpl;
        FontAdjustTextView fontAdjustTextView3 = (FontAdjustTextView) _$_findCachedViewById(R.id.tv_down_time);
        if (fontAdjustTextView3 != null) {
            fontAdjustTextView3.setText(Intrinsics.stringPlus("完成时间：", str2));
        }
        FontAdjustTextView fontAdjustTextView4 = (FontAdjustTextView) _$_findCachedViewById(R.id.tv_star_count);
        if (fontAdjustTextView4 != null) {
            TaskDetailResponse taskDetailResponse4 = this.mTaskDetailResponse;
            if (taskDetailResponse4 != null && (actualRewardStar = taskDetailResponse4.getActualRewardStar()) != null) {
                iIntValue = actualRewardStar.intValue();
            }
            fontAdjustTextView4.setText(Intrinsics.stringPlus("X", Integer.valueOf(iIntValue)));
        }
        TaskDetailResponse taskDetailResponse5 = this.mTaskDetailResponse;
        int iIntValue2 = (taskDetailResponse5 == null || (evaluationSelf = taskDetailResponse5.getEvaluationSelf()) == null) ? 1 : evaluationSelf.intValue();
        if (iIntValue2 == 1) {
            ((FontAdjustTextView) _$_findCachedViewById(R.id.tv_ivSelfComment)).setText("优秀");
            ((FontAdjustTextView) _$_findCachedViewById(R.id.tv_ivSelfComment)).setTextColor(Color.parseColor("#08CC4D"));
        } else if (iIntValue2 == 2) {
            ((FontAdjustTextView) _$_findCachedViewById(R.id.tv_ivSelfComment)).setText("良好");
            ((FontAdjustTextView) _$_findCachedViewById(R.id.tv_ivSelfComment)).setTextColor(Color.parseColor("#08CC4D"));
        } else if (iIntValue2 == 3) {
            ((FontAdjustTextView) _$_findCachedViewById(R.id.tv_ivSelfComment)).setText("继续努力");
            ((FontAdjustTextView) _$_findCachedViewById(R.id.tv_ivSelfComment)).setTextColor(Color.parseColor("#FF8833"));
        }
        TaskDetailResponse taskDetailResponse6 = this.mTaskDetailResponse;
        if (taskDetailResponse6 != null && (parentsMessage = taskDetailResponse6.getParentsMessage()) != null) {
            str = parentsMessage;
        }
        if (StringExtendKt.isEmpty(str)) {
            ViewExtendKt.gone((LinearLayout) _$_findCachedViewById(R.id.ll_remake));
            ViewExtendKt.gone(_$_findCachedViewById(R.id.line_remake));
        } else {
            FontAdjustTextView fontAdjustTextView5 = (FontAdjustTextView) _$_findCachedViewById(R.id.tv_remake);
            if (fontAdjustTextView5 != null) {
                fontAdjustTextView5.setText(Intrinsics.stringPlus("家长留言：", str));
            }
        }
        TaskDetailResponse taskDetailResponse7 = this.mTaskDetailResponse;
        initPhoto(taskDetailResponse7 != null ? taskDetailResponse7.getPictureUrlList() : null);
    }
}
