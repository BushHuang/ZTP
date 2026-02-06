package com.xuehai.launcher.user.info;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.xuehai.launcher.common.adapter.OnItemClickListener;
import com.xuehai.launcher.common.data.entity.AvatarEntity;
import com.xuehai.launcher.data.util.BuryUtil;
import com.xuehai.launcher.data.util.ext.FragmentExtKt;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.user.R;
import com.xuehai.launcher.user.adapter.ChoiceAvatarAdapter;
import com.xuehai.launcher.user.vm.UserAvatarViewModel;
import com.zaze.utils.ZOnClickHelper;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u001a\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u001e\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001a2\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004R\u0016\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/xuehai/launcher/user/info/UserAvatarChoiceFragment;", "Landroidx/fragment/app/DialogFragment;", "()V", "avatarList", "", "Lcom/xuehai/launcher/common/data/entity/AvatarEntity;", "chosenAvatar", "viewModel", "Lcom/xuehai/launcher/user/vm/UserAvatarViewModel;", "getViewModel", "()Lcom/xuehai/launcher/user/vm/UserAvatarViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "show", "manager", "Landroidx/fragment/app/FragmentManager;", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UserAvatarChoiceFragment extends DialogFragment {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private List<? extends AvatarEntity> avatarList;
    private AvatarEntity chosenAvatar;

    private final Lazy viewModel;

    public UserAvatarChoiceFragment() {
        final UserAvatarChoiceFragment userAvatarChoiceFragment = this;
        Function0<ComponentActivity> function0 = new Function0<ComponentActivity>() {
            {
                super(0);
            }

            @Override
            public final ComponentActivity invoke() {
                return userAvatarChoiceFragment.getActivity();
            }
        };
        Function0<ViewModelProvider.Factory> function02 = new Function0<ViewModelProvider.Factory>() {
            @Override
            public final ViewModelProvider.Factory invoke() {
                return ViewModelFactoryKt.obtainViewModelFactory();
            }
        };
        this.viewModel = FragmentExtKt.createMyViewModelLazy(userAvatarChoiceFragment, function0, Reflection.getOrCreateKotlinClass(UserAvatarViewModel.class), new Function0<ViewModelStore>() {
            {
                super(0);
            }

            @Override
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = userAvatarChoiceFragment.requireActivity().getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, function02 == null ? new Function0<ViewModelProvider.Factory>() {
            {
                super(0);
            }

            @Override
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = userAvatarChoiceFragment.requireActivity().getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        } : function02);
    }

    private final UserAvatarViewModel getViewModel() {
        return (UserAvatarViewModel) this.viewModel.getValue();
    }

    private static final void m1326onViewCreated$lambda1$lambda0(UserAvatarChoiceFragment userAvatarChoiceFragment, View view, AvatarEntity avatarEntity, int i) throws JSONException {
        Intrinsics.checkNotNullParameter(userAvatarChoiceFragment, "this$0");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(avatarEntity, "value");
        String path = avatarEntity.getPath();
        AvatarEntity avatarEntity2 = userAvatarChoiceFragment.chosenAvatar;
        if (Intrinsics.areEqual(path, avatarEntity2 != null ? avatarEntity2.getPath() : null)) {
            return;
        }
        BuryUtil.savaAvatarBury(2202, "点击列表中的头像", avatarEntity.getPath());
        userAvatarChoiceFragment.chosenAvatar = avatarEntity;
    }

    private static final void m1327onViewCreated$lambda3(UserAvatarChoiceFragment userAvatarChoiceFragment, View view) {
        Intrinsics.checkNotNullParameter(userAvatarChoiceFragment, "this$0");
        userAvatarChoiceFragment.dismiss();
    }

    private static final void m1328onViewCreated$lambda5(UserAvatarChoiceFragment userAvatarChoiceFragment, View view) {
        Intrinsics.checkNotNullParameter(userAvatarChoiceFragment, "this$0");
        AvatarEntity avatarEntity = userAvatarChoiceFragment.chosenAvatar;
        if (avatarEntity != null) {
            userAvatarChoiceFragment.getViewModel().changeUserAvatar(avatarEntity);
        }
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public View _$_findCachedViewById(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Window window;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        return inflater.inflate(R.layout.user_avatar_choice_frag, container, false);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "view.context");
        ChoiceAvatarAdapter choiceAvatarAdapter = new ChoiceAvatarAdapter(context, this.avatarList);
        choiceAvatarAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public final void onItemClick(View view2, Object obj, int i) throws JSONException {
                UserAvatarChoiceFragment.m1326onViewCreated$lambda1$lambda0(this.f$0, view2, (AvatarEntity) obj, i);
            }
        });
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.userAvatarChoiceListRv);
        recyclerView.setLayoutManager(new GridLayoutManager(view.getContext(), 3));
        recyclerView.setItemAnimator(null);
        recyclerView.setAdapter(choiceAvatarAdapter);
        ((TextView) _$_findCachedViewById(R.id.userAvatarChoiceCancelTv)).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                UserAvatarChoiceFragment.m1327onViewCreated$lambda3(this.f$0, view2);
            }
        });
        ZOnClickHelper.setOnClickListener((TextView) _$_findCachedViewById(R.id.userAvatarChoiceSureTv), new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                UserAvatarChoiceFragment.m1328onViewCreated$lambda5(this.f$0, view2);
            }
        });
    }

    public final void show(FragmentManager manager, List<? extends AvatarEntity> avatarList) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (isAdded()) {
            return;
        }
        this.avatarList = avatarList;
        this.chosenAvatar = null;
        try {
            super.show(manager, getTag());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
