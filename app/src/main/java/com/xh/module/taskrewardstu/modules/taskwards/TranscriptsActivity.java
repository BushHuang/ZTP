package com.xh.module.taskrewardstu.modules.taskwards;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.xh.module.taskrewardstu.R;
import com.xh.module.taskrewardstu.base.BaseActivity;
import com.xh.module.taskrewardstu.widget.FontAdjustTextView;
import com.xh.response.libcommon.extension.ViewExtendKt;
import com.xh.response.libcommon.widget.tab.BaseTabAdapter2;
import com.xh.response.libcommon.widget.tab.LibSimpleTabLayout2;
import com.xuehai.provider.core.font.FontType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0019\u001aB\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0015\u001a\u00020\u0007H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0017H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR6\u0010\u000f\u001a*\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00110\u0010j\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0011`\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/taskwards/TranscriptsActivity;", "Lcom/xh/module/taskrewardstu/base/BaseActivity;", "Lcom/xh/module/taskrewardstu/modules/taskwards/TranscriptsViewModel;", "()V", "endString", "", "qualityType", "", "studentTaskId", "tab", "Lcom/xh/response/libcommon/widget/tab/LibSimpleTabLayout2;", "getTab", "()Lcom/xh/response/libcommon/widget/tab/LibSimpleTabLayout2;", "tab$delegate", "Lkotlin/Lazy;", "tabList", "Ljava/util/ArrayList;", "Lkotlin/Pair;", "Lkotlin/collections/ArrayList;", "vpAdapter", "Lcom/xh/module/taskrewardstu/modules/taskwards/TranscriptsActivity$MyFragmentStateAdapter;", "getLayoutResId", "initView", "", "registerLiveData", "CTBAdapter", "MyFragmentStateAdapter", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TranscriptsActivity extends BaseActivity<TranscriptsViewModel> {
    private int qualityType;
    private MyFragmentStateAdapter vpAdapter;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    private final Lazy tab = LazyKt.lazy(new Function0<LibSimpleTabLayout2<String>>() {
        {
            super(0);
        }

        @Override
        public final LibSimpleTabLayout2<String> invoke() {
            return (LibSimpleTabLayout2) this.this$0.findViewById(R.id.tablayout);
        }
    });
    private ArrayList<Pair<String, String>> tabList = new ArrayList<>();
    private String studentTaskId = "";
    private String endString = "";

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0002\u0010\u0005J6\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u0002H\u0016¨\u0006\u0012"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/taskwards/TranscriptsActivity$CTBAdapter;", "Lcom/xh/response/libcommon/widget/tab/BaseTabAdapter2;", "", "data", "", "(Ljava/util/List;)V", "convert", "", "view", "Landroid/view/View;", "item", "position", "", "isSelect", "", "stl", "Lcom/xh/response/libcommon/widget/tab/LibSimpleTabLayout2;", "getLayoutId", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class CTBAdapter extends BaseTabAdapter2<String> {
        public CTBAdapter(List<String> list) {
            super(list);
            Intrinsics.checkNotNullParameter(list, "data");
        }

        @Override
        public void convert(View view, String item, int position, boolean isSelect, LibSimpleTabLayout2<String> stl) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(stl, "stl");
            FontAdjustTextView fontAdjustTextView = (FontAdjustTextView) view.findViewById(R.id.f7tv);
            fontAdjustTextView.setText(item);
            Intrinsics.checkNotNullExpressionValue(fontAdjustTextView, "textView");
            bindTextView(fontAdjustTextView, isSelect, stl);
            fontAdjustTextView.setFontType(isSelect ? FontType.SANS_MEDIUM : FontType.SANS_REGULAR);
        }

        @Override
        public int getLayoutId(String item) {
            Intrinsics.checkNotNullParameter(item, "item");
            return R.layout.taskrewardstu_tap_handle;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0006H\u0016J\b\u0010\u0011\u001a\u00020\u0006H\u0016R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/xh/module/taskrewardstu/modules/taskwards/TranscriptsActivity$MyFragmentStateAdapter;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "data", "", "", "qualityType", "", "fragment", "Landroidx/fragment/app/FragmentActivity;", "(Ljava/util/List;ILandroidx/fragment/app/FragmentActivity;)V", "getData", "()Ljava/util/List;", "getQualityType", "()I", "createFragment", "Landroidx/fragment/app/Fragment;", "position", "getItemCount", "module_task_reward_stu_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class MyFragmentStateAdapter extends FragmentStateAdapter {
        private final List<String> data;
        private final int qualityType;

        public MyFragmentStateAdapter(List<String> list, int i, FragmentActivity fragmentActivity) {
            super(fragmentActivity);
            Intrinsics.checkNotNullParameter(list, "data");
            Intrinsics.checkNotNullParameter(fragmentActivity, "fragment");
            this.data = list;
            this.qualityType = i;
        }

        @Override
        public Fragment createFragment(int position) {
            TranscriptsFragment transcriptsFragment = new TranscriptsFragment();
            Bundle bundle = new Bundle();
            bundle.putString("PARAMS_BEAN", this.data.get(position));
            bundle.putInt("PARAMS_TYPE", this.qualityType);
            transcriptsFragment.setArguments(bundle);
            return transcriptsFragment;
        }

        public final List<String> getData() {
            return this.data;
        }

        @Override
        public int getLength() {
            return this.data.size();
        }

        public final int getQualityType() {
            return this.qualityType;
        }
    }

    private final LibSimpleTabLayout2<String> getTab() {
        return (LibSimpleTabLayout2) this.tab.getValue();
    }

    private static final void m183registerLiveData$lambda0(TranscriptsActivity transcriptsActivity, String str) {
        Intrinsics.checkNotNullParameter(transcriptsActivity, "this$0");
        transcriptsActivity.showToast(str);
    }

    private static final void m184registerLiveData$lambda5(TranscriptsActivity transcriptsActivity, List list) {
        Intrinsics.checkNotNullParameter(transcriptsActivity, "this$0");
        transcriptsActivity.tabList.clear();
        if (list.isEmpty()) {
            transcriptsActivity.showToast("没有做题数据");
            return;
        }
        Intrinsics.checkNotNullExpressionValue(list, "it");
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            transcriptsActivity.tabList.add(new Pair<>((char) 31532 + i2 + transcriptsActivity.endString, (String) obj));
            i = i2;
        }
        ArrayList<Pair<String, String>> arrayList = transcriptsActivity.tabList;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator<T> it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add((String) ((Pair) it.next()).getSecond());
        }
        transcriptsActivity.vpAdapter = new MyFragmentStateAdapter(arrayList2, transcriptsActivity.qualityType, transcriptsActivity);
        ((ViewPager2) transcriptsActivity._$_findCachedViewById(R.id.vp)).setAdapter(transcriptsActivity.vpAdapter);
        LibSimpleTabLayout2<String> tab = transcriptsActivity.getTab();
        if (tab == null) {
            return;
        }
        tab.setViewPager((ViewPager2) transcriptsActivity._$_findCachedViewById(R.id.vp));
        ArrayList<Pair<String, String>> arrayList3 = transcriptsActivity.tabList;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator<T> it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add((String) ((Pair) it2.next()).getFirst());
        }
        tab.setAdapter(new CTBAdapter(arrayList4));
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
        return R.layout.taskrewardstu_act_transcripts;
    }

    @Override
    public void initView() {
        String stringExtra;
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
                    TranscriptsActivity.this.finish();
                }
            });
        }
        Intent intent = getIntent();
        this.qualityType = intent == null ? 0 : intent.getIntExtra("PARAMS_TYPE", this.qualityType);
        Intent intent2 = getIntent();
        String str = "";
        if (intent2 == null || (stringExtra = intent2.getStringExtra("PARAMS_ID")) == null) {
            stringExtra = "";
        }
        this.studentTaskId = stringExtra;
        int i = this.qualityType;
        if (i == 1) {
            str = "篇";
        } else if (i == 2) {
            str = "局";
        } else if (i == 3) {
            str = "首";
        }
        this.endString = str;
        ((TranscriptsViewModel) getMViewModel()).getQualityDetailInfo(this.studentTaskId, this.qualityType);
    }

    @Override
    public void registerLiveData() {
        super.registerLiveData();
        TranscriptsActivity transcriptsActivity = this;
        ((TranscriptsViewModel) getMViewModel()).getErrorState().observe(transcriptsActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                TranscriptsActivity.m183registerLiveData$lambda0(this.f$0, (String) obj);
            }
        });
        ((TranscriptsViewModel) getMViewModel()).getDatas().observe(transcriptsActivity, new Observer() {
            @Override
            public final void onChanged(Object obj) {
                TranscriptsActivity.m184registerLiveData$lambda5(this.f$0, (List) obj);
            }
        });
    }
}
