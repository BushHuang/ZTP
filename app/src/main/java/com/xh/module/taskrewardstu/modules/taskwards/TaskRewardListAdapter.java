package com.xh.module.taskrewardstu.modules.taskwards;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.ext.TimeExtKt;
import com.xh.module.taskrewardstu.http.response.DailyTaskDto;
import com.xh.module.taskrewardstu.http.response.QuickMultipleEntity;
import com.xh.module.taskrewardstu.modules.IAdapterClick;
import com.xh.module.taskrewardstu.modules.plan.util.ScreenUtils;
import com.xh.module.taskrewardstu.modules.quality.helper.QualityTaskHelper;
import com.xh.module.taskrewardstu.utils.TimeUtils;
import com.xh.module.taskrewardstu.widget.FontAdjustTextView;
import com.xh.module.taskrewardstu.widget.MainSwipeMenuLayout;
import com.xh.response.libcommon.extension.CommonExtendKt;
import com.xh.response.libcommon.extension.ViewExtendKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.joda.time.LocalDate;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J \u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0015H\u0003J\u0018\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0002H\u0014J\u0018\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0007H\u0002J\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u001aJ\u0006\u0010\u001b\u001a\u00020\u0015J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u0007H\u0002J\u0018\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0007H\u0002J\u0018\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0007H\u0002J\u0018\u0010 \u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0007H\u0002J\u0018\u0010!\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0007H\u0002J\u0010\u0010\"\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0007H\u0002J\u001c\u0010#\u001a\u00020\u00112\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00020\u001a2\u0006\u0010%\u001a\u00020&R\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/taskwards/TaskRewardListAdapter;", "Lcom/chad/library/adapter/base/BaseMultiItemQuickAdapter;", "Lcom/xh/module/taskrewardstu/http/response/QuickMultipleEntity;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "()V", "click", "Lcom/xh/module/taskrewardstu/modules/IAdapterClick;", "Lcom/xh/module/taskrewardstu/http/response/DailyTaskDto;", "getClick", "()Lcom/xh/module/taskrewardstu/modules/IAdapterClick;", "setClick", "(Lcom/xh/module/taskrewardstu/modules/IAdapterClick;)V", "future", "", "isToday", "isWhetherWeek", "bindStar", "", "holder", "isSelected", "count", "", "convert", "item", "convertDailyTask", "getDailyTaskDtoList", "", "getImportantPosition", "getShowName", "", "handleDrag", "handleState", "handleSwipeMenu", "handleTimeAndName", "hasInHand", "notify", "datas", "time", "", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TaskRewardListAdapter extends BaseMultiItemQuickAdapter<QuickMultipleEntity, BaseViewHolder> {
    private IAdapterClick<DailyTaskDto> click;
    private boolean future;
    private boolean isToday;
    private boolean isWhetherWeek;

    public TaskRewardListAdapter() {
        super(null, 1, 0 == true ? 1 : 0);
        addItemType(0, R.layout.taskrewardstu_item_taskrewardlist);
        addItemType(2, R.layout.taskrewardstu_item_plan_divding_line);
    }

    private final void bindStar(BaseViewHolder holder, boolean isSelected, int count) {
        ImageView imageView = (ImageView) holder.getView(R.id.tv_star);
        ImageView imageView2 = (ImageView) holder.getView(R.id.tv_star1);
        ImageView imageView3 = (ImageView) holder.getView(R.id.tv_star2);
        FontAdjustTextView fontAdjustTextView = (FontAdjustTextView) holder.getView(R.id.tv_star_count);
        imageView.setSelected(isSelected);
        imageView2.setSelected(isSelected);
        imageView3.setSelected(isSelected);
        fontAdjustTextView.setText(Intrinsics.stringPlus("x", Integer.valueOf(count)));
        if (count > 3) {
            ViewExtendKt.visible(fontAdjustTextView);
            ViewExtendKt.visible(imageView);
            ViewExtendKt.gone(imageView2);
            ViewExtendKt.gone(imageView3);
            return;
        }
        if (count == 3) {
            ViewExtendKt.gone(fontAdjustTextView);
            ViewExtendKt.visible(imageView);
            ViewExtendKt.visible(imageView2);
            ViewExtendKt.visible(imageView3);
            return;
        }
        if (count == 2) {
            ViewExtendKt.gone(fontAdjustTextView);
            ViewExtendKt.visible(imageView);
            ViewExtendKt.visible(imageView2);
            ViewExtendKt.gone(imageView3);
            return;
        }
        if (count == 1) {
            ViewExtendKt.gone(fontAdjustTextView);
            ViewExtendKt.visible(imageView);
            ViewExtendKt.gone(imageView2);
            ViewExtendKt.gone(imageView3);
            return;
        }
        ViewExtendKt.gone(fontAdjustTextView);
        ViewExtendKt.gone(imageView);
        ViewExtendKt.gone(imageView2);
        ViewExtendKt.gone(imageView3);
    }

    private final void convertDailyTask(BaseViewHolder holder, final DailyTaskDto item) {
        handleSwipeMenu(holder, item);
        handleDrag(holder, item);
        handleTimeAndName(holder, item);
        handleState(holder, item);
        ViewExtendKt.shakeClickNoMsg(holder.getView(R.id.ll_parent), new Function1<View, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            public final void invoke2(View view) {
                IAdapterClick<DailyTaskDto> click;
                Intrinsics.checkNotNullParameter(view, "it");
                if ((item.isQualityTask() || item.isQualityTaskByInstitution()) && item.getTaskStatus() == 2) {
                    IAdapterClick<DailyTaskDto> click2 = this.getClick();
                    if (click2 == null) {
                        return;
                    }
                    click2.openQualityTranscripts(item.getQualityTaskType(), item);
                    return;
                }
                if (item.isClassroomTask() && item.getTaskStatus() != 2 && this.isToday) {
                    IAdapterClick<DailyTaskDto> click3 = this.getClick();
                    if (click3 == null) {
                        return;
                    }
                    click3.openAiClassroom(item);
                    return;
                }
                if (item.isClassroomTask() && item.isPlanTask() && item.getTaskStatus() != 2 && !this.future) {
                    IAdapterClick<DailyTaskDto> click4 = this.getClick();
                    if (click4 == null) {
                        return;
                    }
                    click4.openAiClassroom(item);
                    return;
                }
                if (item.isReadPlanTask()) {
                    IAdapterClick<DailyTaskDto> click5 = this.getClick();
                    if (click5 == null) {
                        return;
                    }
                    click5.goReadPlanDetail(item);
                    return;
                }
                if (item.isComTask() && item.getDoneStatus() == 3) {
                    IAdapterClick<DailyTaskDto> click6 = this.getClick();
                    if (click6 == null) {
                        return;
                    }
                    click6.goTaskDetail(item);
                    return;
                }
                if (item.isComTask() && item.getDoneStatus() < 2) {
                    IAdapterClick<DailyTaskDto> click7 = this.getClick();
                    if (click7 == null) {
                        return;
                    }
                    DailyTaskDto dailyTaskDto = item;
                    click7.click("ACTION_TO_EDIT", dailyTaskDto, this.getItemPosition(dailyTaskDto), view);
                    return;
                }
                if (!item.isQualityTask() || item.isAcademicGuidanceTask() || item.getTaskStatus() == 2 || (click = this.getClick()) == null) {
                    return;
                }
                click.editQualityTask(item);
            }
        });
    }

    private final String getShowName(DailyTaskDto item) {
        String name = item.getName();
        if ((name == null || name.length() == 0) && item.isQualityTask()) {
            item.setName(QualityTaskHelper.genQualityTaskName$default(QualityTaskHelper.INSTANCE, item.getQualityTaskType(), item.getStudyTarget(), null, 4, null));
        }
        String name2 = item.getName();
        return name2 == null ? "" : name2;
    }

    private final void handleDrag(BaseViewHolder holder, DailyTaskDto item) {
        View view = holder.getView(R.id.ll_parent);
        if (this.isToday && item.isComTask()) {
            DragHelper.INSTANCE.bindDragClick(view, item, this.click);
        } else {
            DragHelper.INSTANCE.disEnableDrag(view);
        }
    }

    private final void handleState(BaseViewHolder holder, final DailyTaskDto item) {
        ImageView imageView = (ImageView) holder.getView(R.id.iv_state);
        FontAdjustTextView fontAdjustTextView = (FontAdjustTextView) holder.getView(R.id.tv_name);
        FontAdjustTextView fontAdjustTextView2 = (FontAdjustTextView) holder.getView(R.id.tv_tag);
        ImageView imageView2 = (ImageView) holder.getView(R.id.icon);
        ImageView imageView3 = (ImageView) holder.getView(R.id.iv_mark);
        ImageView imageView4 = imageView;
        ViewExtendKt.visible(imageView4);
        imageView.setClickable(false);
        imageView.setEnabled(false);
        if (Intrinsics.areEqual((Object) item.getTurnDown(), (Object) true)) {
            ViewExtendKt.visible(fontAdjustTextView2);
        } else {
            ViewExtendKt.gone(fontAdjustTextView2);
        }
        if (item.isAcademicGuidanceTask() && this.isWhetherWeek) {
            if (item.getTaskStatus() == 2) {
                fontAdjustTextView.setSelected(true);
                imageView2.setSelected(true);
                imageView3.setSelected(true);
                bindStar(holder, true, item.getRewardStar());
                imageView.setImageResource(R.mipmap.taskrewardstu_ic_task_dis);
                return;
            }
            fontAdjustTextView.setSelected(false);
            imageView2.setSelected(false);
            imageView3.setSelected(false);
            bindStar(holder, false, item.getRewardStar());
            imageView.setImageResource(R.mipmap.taskrewardstu_ic_suyang_nor);
            imageView.setClickable(true);
            imageView.setEnabled(true);
            ViewExtendKt.shakeClickNoMsg(imageView4, new Function1<View, Unit>() {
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
                    IAdapterClick<DailyTaskDto> click = TaskRewardListAdapter.this.getClick();
                    if (click == null) {
                        return;
                    }
                    click.openQualityApp(item.getQualityTaskType(), item);
                }
            });
            return;
        }
        if (this.future) {
            imageView2.setSelected(false);
            ViewExtendKt.gone(imageView4);
            fontAdjustTextView.setSelected(false);
            imageView3.setSelected(false);
            bindStar(holder, false, item.getRewardStar());
            return;
        }
        if (item.isComTask()) {
            int doneStatus = item.getDoneStatus();
            if (doneStatus == 2) {
                fontAdjustTextView.setSelected(true);
                imageView2.setSelected(true);
                imageView3.setSelected(true);
                imageView.setImageResource(R.mipmap.taskrewardstu_ic_jichu_shenhe);
                bindStar(holder, true, item.getRewardStar());
                return;
            }
            if (doneStatus == 3) {
                fontAdjustTextView.setSelected(true);
                imageView2.setSelected(true);
                imageView3.setSelected(true);
                imageView.setImageResource(R.mipmap.taskrewardstu_ic_task_dis);
                bindStar(holder, true, item.getActualRewardStar());
                return;
            }
            fontAdjustTextView.setSelected(false);
            imageView2.setSelected(false);
            imageView3.setSelected(false);
            imageView.setImageResource(R.mipmap.taskrewardstu_ic_task_nor);
            bindStar(holder, false, item.getRewardStar());
            imageView.setClickable(true);
            imageView.setEnabled(true);
            ViewExtendKt.shakeClickNoMsg(imageView4, new Function1<View, Unit>() {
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
                    IAdapterClick<DailyTaskDto> click = TaskRewardListAdapter.this.getClick();
                    if (click == null) {
                        return;
                    }
                    DailyTaskDto dailyTaskDto = item;
                    click.click("ACTION_COMMENT_UNCOMMET", dailyTaskDto, TaskRewardListAdapter.this.getItemPosition(dailyTaskDto), view);
                }
            });
            return;
        }
        if (item.getTaskStatus() == 2) {
            fontAdjustTextView.setSelected(true);
            imageView2.setSelected(true);
            imageView3.setSelected(true);
            bindStar(holder, true, item.getRewardStar());
            if (item.isClassroomTask() && item.isPlanTask() && this.isToday) {
                imageView.setImageResource(R.mipmap.taskrewardstu_ic_share);
                imageView.setClickable(true);
                imageView.setEnabled(true);
                ViewExtendKt.shakeClickNoMsg(imageView4, new Function1<View, Unit>() {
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
                        IAdapterClick<DailyTaskDto> click = TaskRewardListAdapter.this.getClick();
                        if (click == null) {
                            return;
                        }
                        click.sharePlan(item);
                    }
                });
                return;
            }
            if (item.isReadPlanTask()) {
                imageView.setImageResource(R.mipmap.taskrewardstu_ic_home_mingshi_arrow);
                return;
            } else {
                imageView.setImageResource(R.mipmap.taskrewardstu_ic_task_dis);
                return;
            }
        }
        fontAdjustTextView.setSelected(false);
        imageView2.setSelected(false);
        imageView3.setSelected(false);
        bindStar(holder, false, item.getRewardStar());
        if (item.isQualityTask() && this.isToday) {
            imageView.setImageResource(R.mipmap.taskrewardstu_ic_suyang_nor);
            imageView.setClickable(true);
            imageView.setEnabled(true);
            ViewExtendKt.shakeClickNoMsg(imageView4, new Function1<View, Unit>() {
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
                    IAdapterClick<DailyTaskDto> click = TaskRewardListAdapter.this.getClick();
                    if (click == null) {
                        return;
                    }
                    click.openQualityApp(item.getQualityTaskType(), item);
                }
            });
            return;
        }
        if (item.isClassroomTask() && (item.isPlanTask() || this.isToday)) {
            imageView.setImageResource(R.mipmap.taskrewardstu_ic_suyang_nor);
        } else if (item.isReadPlanTask()) {
            imageView.setImageResource(R.mipmap.taskrewardstu_ic_home_mingshi_arrow);
        } else {
            ViewExtendKt.gone(imageView4);
        }
    }

    private final void handleSwipeMenu(BaseViewHolder holder, final DailyTaskDto item) {
        final MainSwipeMenuLayout mainSwipeMenuLayout = (MainSwipeMenuLayout) holder.getView(R.id.swip);
        mainSwipeMenuLayout.setSwipeEnable(item.isComTask() || (item.isQualityTask() && !item.isAcademicGuidanceTask()));
        final FontAdjustTextView fontAdjustTextView = (FontAdjustTextView) holder.getView(R.id.tag_sign);
        fontAdjustTextView.setTag(mainSwipeMenuLayout);
        ViewExtendKt.shakeClickNoMsg(fontAdjustTextView, new Function1<View, Unit>() {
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
                mainSwipeMenuLayout.smoothClose();
                IAdapterClick<DailyTaskDto> click = this.getClick();
                if (click == null) {
                    return;
                }
                DailyTaskDto dailyTaskDto = item;
                click.click("ACTION_SIGN_UNSIGN", dailyTaskDto, this.getItemPosition(dailyTaskDto), fontAdjustTextView);
            }
        });
        fontAdjustTextView.setText(item.getImportant() == 1 ? fontAdjustTextView.getContext().getResources().getText(R.string.taskrewardstu_cancel_sign) : fontAdjustTextView.getContext().getResources().getText(R.string.taskrewardstu_sign));
        FontAdjustTextView fontAdjustTextView2 = (FontAdjustTextView) holder.getView(R.id.tag_delete);
        fontAdjustTextView2.setTag(mainSwipeMenuLayout);
        ViewExtendKt.shakeClickNoMsg(fontAdjustTextView2, new Function1<View, Unit>() {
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
                mainSwipeMenuLayout.smoothClose();
                IAdapterClick<DailyTaskDto> click = this.getClick();
                if (click == null) {
                    return;
                }
                DailyTaskDto dailyTaskDto = item;
                click.deleteTask(dailyTaskDto, this.getItemPosition(dailyTaskDto));
            }
        });
    }

    private final void handleTimeAndName(BaseViewHolder holder, DailyTaskDto item) {
        TextView textView;
        String continueTime;
        String showName;
        String string;
        FontAdjustTextView fontAdjustTextView = (FontAdjustTextView) holder.getView(R.id.tv_time);
        FontAdjustTextView fontAdjustTextView2 = (FontAdjustTextView) holder.getView(R.id.tv_name);
        ImageView imageView = (ImageView) holder.getView(R.id.icon);
        TextView textView2 = (TextView) holder.getView(R.id.tv_plan_name);
        if (item.isAcademicGuidanceTask()) {
            imageView.setImageResource(R.drawable.taskrewardstu_icon_home_xyzd);
        } else if (item.isClassroomTask()) {
            imageView.setImageResource(R.drawable.taskrewardstu_icon_home_ketang);
        } else if (item.isQualityTask()) {
            imageView.setImageResource(R.drawable.taskrewardstu_icon_home_suyang);
        } else if (item.isReadTask()) {
            imageView.setImageResource(R.drawable.taskrewardstu_icon_home_yuedu);
        } else {
            imageView.setImageResource(R.drawable.taskrewardstu_icon_home_jichu);
        }
        fontAdjustTextView.setSelected(false);
        fontAdjustTextView2.setSelected(false);
        Long startTaskTime = item.getStartTaskTime();
        long continueTime2 = item.getContinueTime();
        if (item.isComTask()) {
            if (startTaskTime != null || 0 != continueTime2) {
                if (startTaskTime == null) {
                    string = TimeUtils.INSTANCE.getContinueTime(continueTime2);
                } else if (0 == continueTime2) {
                    string = TimeUtils.INSTANCE.getHourAndMinite(startTaskTime.longValue());
                } else {
                    StringBuilder sb = new StringBuilder();
                    textView = textView2;
                    sb.append(TimeUtils.INSTANCE.getHourAndMinite(startTaskTime.longValue()));
                    sb.append('-');
                    sb.append(TimeUtils.INSTANCE.getHourAndMinite(startTaskTime.longValue() + continueTime2));
                    string = sb.toString();
                    fontAdjustTextView.setText(string);
                    fontAdjustTextView2.setEnabled(item.getDoneStatus() == 3);
                }
            }
            textView = textView2;
            fontAdjustTextView.setText(string);
            fontAdjustTextView2.setEnabled(item.getDoneStatus() == 3);
        } else {
            textView = textView2;
            Long endTaskTime = item.getEndTaskTime();
            if (endTaskTime == null || startTaskTime == null) {
                continueTime = continueTime2 > 0 ? TimeUtils.INSTANCE.getContinueTime(continueTime2) : "";
            } else {
                continueTime = TimeUtils.INSTANCE.getHourAndMinite(startTaskTime.longValue()) + '-' + TimeUtils.INSTANCE.getHourAndMinite(endTaskTime.longValue());
            }
            fontAdjustTextView.setText(continueTime);
            fontAdjustTextView2.setEnabled(item.getTaskStatus() != 2);
        }
        boolean zIsPlanTask = item.isPlanTask();
        ViewExtendKt.show(textView, zIsPlanTask);
        ViewExtendKt.show(fontAdjustTextView, !zIsPlanTask);
        if (zIsPlanTask) {
            String planName = item.getPlanName();
            TextView textView3 = textView;
            textView3.setText(planName == null ? "" : planName);
            textView3.setSelected(item.getTaskStatus() == 2);
        }
        String remark = item.getRemark();
        if (remark == null || StringsKt.isBlank(remark)) {
            showName = getShowName(item);
        } else {
            showName = getShowName(item) + '-' + ((Object) item.getRemark());
        }
        fontAdjustTextView2.setText(showName);
        ScreenUtils screenUtils = ScreenUtils.INSTANCE;
        Context context = fontAdjustTextView2.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "tvName.context");
        int screenWidth = screenUtils.getScreenWidth(context) - CommonExtendKt.dp2px(Float.valueOf(434.0f));
        if (item.getImportant() == 1) {
            screenWidth -= CommonExtendKt.dp2px(Float.valueOf(32.0f));
        }
        if (Intrinsics.areEqual((Object) item.getTurnDown(), (Object) true)) {
            screenWidth -= CommonExtendKt.dp2px(Float.valueOf(66.0f));
        }
        fontAdjustTextView2.setMaxWidth(screenWidth);
        holder.setGone(R.id.iv_mark, item.getImportant() != 1);
    }

    private final boolean hasInHand(DailyTaskDto item) {
        Long startTaskTime = item.getStartTaskTime();
        if (!this.isToday || startTaskTime == null) {
            return false;
        }
        if (!item.isComTask()) {
            return item.getTaskStatus() == 1;
        }
        if (item.getDoneStatus() == 3) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - TimeUtils.INSTANCE.getStartOfToday();
        return jCurrentTimeMillis >= startTaskTime.longValue() && jCurrentTimeMillis < (((startTaskTime.longValue() + item.getContinueTime()) > TimeUtils.INSTANCE.getDAY() ? 1 : ((startTaskTime.longValue() + item.getContinueTime()) == TimeUtils.INSTANCE.getDAY() ? 0 : -1)) > 0 ? TimeUtils.INSTANCE.getDAY() - TimeUtils.INSTANCE.getMIN() : startTaskTime.longValue() + item.getContinueTime());
    }

    @Override
    protected void convert(BaseViewHolder holder, QuickMultipleEntity item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        if (item instanceof DailyTaskDto) {
            convertDailyTask(holder, (DailyTaskDto) item);
        }
    }

    public final IAdapterClick<DailyTaskDto> getClick() {
        return this.click;
    }

    public final List<DailyTaskDto> getDailyTaskDtoList() {
        Iterable data = getData();
        ArrayList arrayList = new ArrayList();
        for (Object obj : data) {
            if (obj instanceof DailyTaskDto) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final int getImportantPosition() {
        int i = 0;
        for (T t : getData()) {
            if ((t instanceof DailyTaskDto) && ((DailyTaskDto) t).getImportant() == 1) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public final void notify(List<? extends QuickMultipleEntity> datas, long time) {
        Intrinsics.checkNotNullParameter(datas, "datas");
        long startOfToday = TimeUtils.INSTANCE.getStartOfToday();
        this.future = time > startOfToday;
        this.isToday = time == startOfToday;
        this.isWhetherWeek = TimeExtKt.isEqualWeek(new LocalDate(time), new LocalDate(startOfToday));
        setList(datas);
    }

    public final void setClick(IAdapterClick<DailyTaskDto> iAdapterClick) {
        this.click = iAdapterClick;
    }
}
