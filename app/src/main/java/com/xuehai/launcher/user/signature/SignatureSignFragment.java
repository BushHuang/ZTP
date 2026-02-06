package com.xuehai.launcher.user.signature;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.navigation.NavArgsLazy;
import androidx.navigation.fragment.FragmentKt;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.xh.xhcore.common.util.DensityUtil;
import com.xuehai.launcher.common.base.AbsFragment;
import com.xuehai.launcher.common.widget.TransItemDecoration;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.BitmapUtil;
import com.xuehai.launcher.data.util.ext.FragmentExtKt;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.user.R;
import com.xuehai.launcher.user.adapter.SignatureHandWritingAdapter;
import com.xuehai.launcher.user.adapter.SignaturePreviewAdapter;
import com.xuehai.launcher.user.adapter.SignatureSelectAdapter;
import com.xuehai.launcher.user.databinding.SignatureSignFragBinding;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000eH\u0002J$\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u001a\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u001d²\u0006\n\u0010\u001e\u001a\u00020\u001fX\u008a\u0084\u0002"}, d2 = {"Lcom/xuehai/launcher/user/signature/SignatureSignFragment;", "Lcom/xuehai/launcher/common/base/AbsFragment;", "()V", "binding", "Lcom/xuehai/launcher/user/databinding/SignatureSignFragBinding;", "viewModel", "Lcom/xuehai/launcher/user/signature/SignatureSignViewModel;", "getViewModel", "()Lcom/xuehai/launcher/user/signature/SignatureSignViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getHandwritingBitmaps", "Ljava/util/ArrayList;", "Landroid/graphics/Bitmap;", "Lkotlin/collections/ArrayList;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onHiddenChanged", "", "hidden", "", "onViewCreated", "view", "module-user_studentToBRelease", "safeArgs", "Lcom/xuehai/launcher/user/signature/SignatureSignFragmentArgs;"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SignatureSignFragment extends AbsFragment {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private SignatureSignFragBinding binding;

    private final Lazy viewModel;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.signature.SignatureSignFragment$onViewCreated$4", f = "SignatureSignFragment.kt", i = {}, l = {88}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final NavArgsLazy<SignatureSignFragmentArgs> $safeArgs$delegate;
        int label;

        AnonymousClass4(NavArgsLazy<SignatureSignFragmentArgs> navArgsLazy, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$safeArgs$delegate = navArgsLazy;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SignatureSignFragment.this.new AnonymousClass4(this.$safeArgs$delegate, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow<List<String>> flowLoadSignInfo = SignatureSignFragment.this.getViewModel().loadSignInfo();
                final SignatureSignFragment signatureSignFragment = SignatureSignFragment.this;
                final NavArgsLazy<SignatureSignFragmentArgs> navArgsLazy = this.$safeArgs$delegate;
                this.label = 1;
                if (flowLoadSignInfo.collect(new FlowCollector() {
                    @Override
                    public Object emit(Object obj2, Continuation continuation) {
                        return emit((List<String>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(List<String> list, Continuation<? super Unit> continuation) {
                        Context contextRequireContext = signatureSignFragment.requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
                        final SignaturePreviewAdapter signaturePreviewAdapter = new SignaturePreviewAdapter(contextRequireContext, list);
                        SignatureSignFragBinding signatureSignFragBinding = signatureSignFragment.binding;
                        SignatureSignFragBinding signatureSignFragBinding2 = null;
                        if (signatureSignFragBinding == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            signatureSignFragBinding = null;
                        }
                        signatureSignFragBinding.rvPreview.setAdapter(signaturePreviewAdapter);
                        Context contextRequireContext2 = signatureSignFragment.requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext()");
                        final SignatureSelectAdapter signatureSelectAdapter = new SignatureSelectAdapter(contextRequireContext2, new ArrayList());
                        final SignatureSignFragment signatureSignFragment2 = signatureSignFragment;
                        signatureSelectAdapter.setOnItemSelectedListener(new Function2<Character, Boolean, Unit>() {
                            {
                                super(2);
                            }

                            @Override
                            public Unit invoke(Character ch, Boolean bool) {
                                invoke(ch.charValue(), bool.booleanValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(char c, boolean z) {
                                if (!z) {
                                    SignatureSignFragBinding signatureSignFragBinding3 = signatureSignFragment2.binding;
                                    if (signatureSignFragBinding3 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        signatureSignFragBinding3 = null;
                                    }
                                    signatureSignFragBinding3.rvSelect.setVisibility(8);
                                }
                                signaturePreviewAdapter.getDataList().set(signaturePreviewAdapter.getCurrentWritingIndex(), String.valueOf(c));
                                SignaturePreviewAdapter signaturePreviewAdapter2 = signaturePreviewAdapter;
                                signaturePreviewAdapter2.notifyItemChanged(signaturePreviewAdapter2.getCurrentWritingIndex());
                            }
                        });
                        SignatureSignFragBinding signatureSignFragBinding3 = signatureSignFragment.binding;
                        if (signatureSignFragBinding3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            signatureSignFragBinding3 = null;
                        }
                        signatureSignFragBinding3.rvSelect.setAdapter(signatureSelectAdapter);
                        Context contextRequireContext3 = signatureSignFragment.requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext()");
                        SignatureHandWritingAdapter signatureHandWritingAdapter = new SignatureHandWritingAdapter(contextRequireContext3, list);
                        final SignatureSignFragment signatureSignFragment3 = signatureSignFragment;
                        signatureHandWritingAdapter.setListener(new SignatureHandWritingAdapter.SignatureHandWritingListener() {
                            @Override
                            public void onHandWritingResult(char[] charArray, int index) {
                                Intrinsics.checkNotNullParameter(charArray, "charArray");
                                SignatureSignFragBinding signatureSignFragBinding4 = signatureSignFragment3.binding;
                                if (signatureSignFragBinding4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    signatureSignFragBinding4 = null;
                                }
                                RecyclerView recyclerView = signatureSignFragBinding4.rvSelect;
                                Intrinsics.checkNotNullExpressionValue(recyclerView, "binding.rvSelect");
                                ViewExtKt.visible(recyclerView);
                                ArrayList arrayList = new ArrayList();
                                arrayList.addAll(ArraysKt.toList(charArray));
                                if (signatureSignFragment3.getViewModel().isRarelyWord(index)) {
                                    arrayList.add(Character.valueOf(SessionData.getUsername().charAt(index)));
                                }
                                signatureSelectAdapter.setDataList(arrayList);
                            }

                            @Override
                            public void onRewritingClick(int index, boolean isSelected) {
                                if (isSelected) {
                                    signatureSelectAdapter.setDataList(ArraysKt.toMutableList(new char[0]));
                                    SignatureSignFragBinding signatureSignFragBinding4 = signatureSignFragment3.binding;
                                    if (signatureSignFragBinding4 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        signatureSignFragBinding4 = null;
                                    }
                                    signatureSignFragBinding4.rvSelect.setVisibility(8);
                                }
                                signaturePreviewAdapter.getDataList().set(index, "");
                                signaturePreviewAdapter.notifyItemChanged(index);
                            }

                            @Override
                            public void onStartWriting(int oldIndex, int currentIndex) {
                                signaturePreviewAdapter.setCurrentWritingIndex(currentIndex);
                            }
                        });
                        if (list.size() > 3) {
                            SignatureSignFragBinding signatureSignFragBinding4 = signatureSignFragment.binding;
                            if (signatureSignFragBinding4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                signatureSignFragBinding4 = null;
                            }
                            signatureSignFragBinding4.rvHandWriting.getLayoutParams().height = DensityUtil.dp2px(304.0f);
                        }
                        SignatureSignFragBinding signatureSignFragBinding5 = signatureSignFragment.binding;
                        if (signatureSignFragBinding5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            signatureSignFragBinding5 = null;
                        }
                        signatureSignFragBinding5.rvHandWriting.setAdapter(signatureHandWritingAdapter);
                        SignatureSignFragBinding signatureSignFragBinding6 = signatureSignFragment.binding;
                        if (signatureSignFragBinding6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            signatureSignFragBinding2 = signatureSignFragBinding6;
                        }
                        TextView textView = signatureSignFragBinding2.tvFinish;
                        Intrinsics.checkNotNullExpressionValue(textView, "binding.tvFinish");
                        final SignatureSignFragment signatureSignFragment4 = signatureSignFragment;
                        final NavArgsLazy<SignatureSignFragmentArgs> navArgsLazy2 = navArgsLazy;
                        ViewExtKt.onClick(textView, new Function1<View, Unit>() {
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
                                signatureSignFragment4.getViewModel().submit(SignatureSignFragment.m1452onViewCreated$lambda4(navArgsLazy2).getContact(), SignatureSignFragment.m1452onViewCreated$lambda4(navArgsLazy2).getPhone(), signaturePreviewAdapter.getDataList(), signatureSignFragment4.getHandwritingBitmaps());
                            }
                        });
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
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

    public SignatureSignFragment() {
        final SignatureSignFragment signatureSignFragment = this;
        Function0<ComponentActivity> function0 = new Function0<ComponentActivity>() {
            {
                super(0);
            }

            @Override
            public final ComponentActivity invoke() {
                return signatureSignFragment.getActivity();
            }
        };
        Function0<ViewModelProvider.Factory> function02 = new Function0<ViewModelProvider.Factory>() {
            @Override
            public final ViewModelProvider.Factory invoke() {
                return ViewModelFactoryKt.obtainViewModelFactory();
            }
        };
        this.viewModel = FragmentExtKt.createMyViewModelLazy(signatureSignFragment, function0, Reflection.getOrCreateKotlinClass(SignatureSignViewModel.class), new Function0<ViewModelStore>() {
            {
                super(0);
            }

            @Override
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = signatureSignFragment.requireActivity().getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, function02 == null ? new Function0<ViewModelProvider.Factory>() {
            {
                super(0);
            }

            @Override
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = signatureSignFragment.requireActivity().getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        } : function02);
    }

    private final ArrayList<Bitmap> getHandwritingBitmaps() {
        ArrayList<Bitmap> arrayList = new ArrayList<>();
        SignatureSignFragBinding signatureSignFragBinding = this.binding;
        if (signatureSignFragBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            signatureSignFragBinding = null;
        }
        RecyclerView recyclerView = signatureSignFragBinding.rvHandWriting;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "binding.rvHandWriting");
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            RecyclerView.ViewHolder childViewHolder = recyclerView.getChildViewHolder(recyclerView.getChildAt(i));
            if (childViewHolder == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.xuehai.launcher.user.adapter.SignatureHandWritingAdapter.SignatureHandWritingHolder");
            }
            Bitmap viewBitmap = BitmapUtil.INSTANCE.getViewBitmap(((SignatureHandWritingAdapter.SignatureHandWritingHolder) childViewHolder).getHandWritingView());
            if (viewBitmap != null) {
                arrayList.add(viewBitmap);
            }
        }
        return arrayList;
    }

    private final SignatureSignViewModel getViewModel() {
        return (SignatureSignViewModel) this.viewModel.getValue();
    }

    private static final void m1450onViewCreated$lambda2(SignatureSignFragment signatureSignFragment, Unit unit) {
        Intrinsics.checkNotNullParameter(signatureSignFragment, "this$0");
        FragmentKt.findNavController(signatureSignFragment).navigate(SignatureSignFragmentDirections.INSTANCE.signatureFinishAction());
    }

    private static final void m1451onViewCreated$lambda3(SignatureSignFragment signatureSignFragment, String str) {
        Intrinsics.checkNotNullParameter(signatureSignFragment, "this$0");
        SignatureSignFragBinding signatureSignFragBinding = signatureSignFragment.binding;
        SignatureSignFragBinding signatureSignFragBinding2 = null;
        if (signatureSignFragBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            signatureSignFragBinding = null;
        }
        String str2 = str;
        signatureSignFragBinding.signErrorTv.setText(str2);
        SignatureSignFragBinding signatureSignFragBinding3 = signatureSignFragment.binding;
        if (signatureSignFragBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            signatureSignFragBinding2 = signatureSignFragBinding3;
        }
        TextView textView = signatureSignFragBinding2.signErrorTv;
        Intrinsics.checkNotNullExpressionValue(textView, "binding.signErrorTv");
        ViewExtKt.showView(textView, Boolean.valueOf(!(str2 == null || str2.length() == 0)));
    }

    private static final SignatureSignFragmentArgs m1452onViewCreated$lambda4(NavArgsLazy<SignatureSignFragmentArgs> navArgsLazy) {
        return navArgsLazy.getValue();
    }

    @Override
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override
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
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        SignatureSignFragBinding signatureSignFragBindingInflate = SignatureSignFragBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(signatureSignFragBindingInflate, "inflate(inflater, container, false)");
        this.binding = signatureSignFragBindingInflate;
        SignatureSignFragBinding signatureSignFragBinding = null;
        if (signatureSignFragBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            signatureSignFragBindingInflate = null;
        }
        signatureSignFragBindingInflate.setTitle(getResources().getText(R.string.user_please_sure_signature).toString());
        SignatureSignFragBinding signatureSignFragBinding2 = this.binding;
        if (signatureSignFragBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            signatureSignFragBinding2 = null;
        }
        signatureSignFragBinding2.setLifecycleOwner(this);
        SignatureSignFragBinding signatureSignFragBinding3 = this.binding;
        if (signatureSignFragBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            signatureSignFragBinding = signatureSignFragBinding3;
        }
        View root = signatureSignFragBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "binding.root");
        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (hidden) {
            return;
        }
        getViewModel().getRarelyWords();
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        SignatureSignFragBinding signatureSignFragBinding = this.binding;
        if (signatureSignFragBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            signatureSignFragBinding = null;
        }
        signatureSignFragBinding.rvPreview.setLayoutManager(new LinearLayoutManager(getActivity(), 0, false));
        SignatureSignFragBinding signatureSignFragBinding2 = this.binding;
        if (signatureSignFragBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            signatureSignFragBinding2 = null;
        }
        signatureSignFragBinding2.rvSelect.setLayoutManager(new LinearLayoutManager(getActivity(), 0, false));
        SignatureSignFragBinding signatureSignFragBinding3 = this.binding;
        if (signatureSignFragBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            signatureSignFragBinding3 = null;
        }
        signatureSignFragBinding3.rvSelect.addItemDecoration(new TransItemDecoration().setDivider(8));
        SignatureSignFragBinding signatureSignFragBinding4 = this.binding;
        if (signatureSignFragBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            signatureSignFragBinding4 = null;
        }
        signatureSignFragBinding4.rvSelect.setItemAnimator(null);
        SignatureSignFragBinding signatureSignFragBinding5 = this.binding;
        if (signatureSignFragBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            signatureSignFragBinding5 = null;
        }
        signatureSignFragBinding5.rvHandWriting.setItemViewCacheSize(100);
        SignatureSignFragBinding signatureSignFragBinding6 = this.binding;
        if (signatureSignFragBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            signatureSignFragBinding6 = null;
        }
        signatureSignFragBinding6.rvHandWriting.setLayoutManager(new GridLayoutManager(getActivity(), 3));
        SignatureSignFragBinding signatureSignFragBinding7 = this.binding;
        if (signatureSignFragBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            signatureSignFragBinding7 = null;
        }
        signatureSignFragBinding7.rvHandWriting.setItemAnimator(null);
        SignatureSignFragBinding signatureSignFragBinding8 = this.binding;
        if (signatureSignFragBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            signatureSignFragBinding8 = null;
        }
        RecyclerView recyclerView = signatureSignFragBinding8.rvHandWriting;
        DividerItemDecoration dividerItemDecoration = new DividerItemDecoration(getActivity(), 1);
        Drawable drawable = ContextCompat.getDrawable(requireContext(), R.drawable.divider_handwriting_list);
        if (drawable != null) {
            dividerItemDecoration.setDrawable(drawable);
        }
        recyclerView.addItemDecoration(dividerItemDecoration);
        getViewModel().getToNextAction().observe(getViewLifecycleOwner(), new Observer() {
            @Override
            public final void onChanged(Object obj) {
                SignatureSignFragment.m1450onViewCreated$lambda2(this.f$0, (Unit) obj);
            }
        });
        getViewModel().getHandwritingErrorHint().observe(getViewLifecycleOwner(), new Observer() {
            @Override
            public final void onChanged(Object obj) {
                SignatureSignFragment.m1451onViewCreated$lambda3(this.f$0, (String) obj);
            }
        });
        getViewModel().getRarelyWords();
        final SignatureSignFragment signatureSignFragment = this;
        LifecycleOwnerKt.getLifecycleScope(this).launchWhenResumed(new AnonymousClass4(new NavArgsLazy(Reflection.getOrCreateKotlinClass(SignatureSignFragmentArgs.class), new Function0<Bundle>() {
            {
                super(0);
            }

            @Override
            public final Bundle invoke() {
                Bundle arguments = signatureSignFragment.getArguments();
                if (arguments != null) {
                    return arguments;
                }
                throw new IllegalStateException("Fragment " + signatureSignFragment + " has null arguments");
            }
        }), null));
    }
}
