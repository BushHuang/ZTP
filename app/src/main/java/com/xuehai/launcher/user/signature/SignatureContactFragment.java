package com.xuehai.launcher.user.signature;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.navigation.NavController;
import androidx.navigation.fragment.FragmentKt;
import androidx.recyclerview.widget.GridLayoutManager;
import com.xuehai.launcher.common.base.AbsFragment;
import com.xuehai.launcher.component.ext.ViewExtKt;
import com.xuehai.launcher.data.util.ext.FragmentExtKt;
import com.xuehai.launcher.data.util.ext.ViewModelFactoryKt;
import com.xuehai.launcher.user.R;
import com.xuehai.launcher.user.adapter.SignatureContactAdapter;
import com.xuehai.launcher.user.databinding.SignatureContactsFragBinding;
import com.xuehai.launcher.user.signature.SignatureContactFragmentDirections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J$\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u001a\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/xuehai/launcher/user/signature/SignatureContactFragment;", "Lcom/xuehai/launcher/common/base/AbsFragment;", "()V", "binding", "Lcom/xuehai/launcher/user/databinding/SignatureContactsFragBinding;", "viewModel", "Lcom/xuehai/launcher/user/signature/SignatureContactViewModel;", "getViewModel", "()Lcom/xuehai/launcher/user/signature/SignatureContactViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SignatureContactFragment extends AbsFragment {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private SignatureContactsFragBinding binding;

    private final Lazy viewModel;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.signature.SignatureContactFragment$onViewCreated$3", f = "SignatureContactFragment.kt", i = {}, l = {73}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final SignatureContactAdapter $adapter;
        int label;

        AnonymousClass3(SignatureContactAdapter signatureContactAdapter, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$adapter = signatureContactAdapter;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SignatureContactFragment.this.new AnonymousClass3(this.$adapter, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow<List<String>> contactChoiceList = SignatureContactFragment.this.getViewModel().getContactChoiceList();
                final SignatureContactAdapter signatureContactAdapter = this.$adapter;
                this.label = 1;
                if (contactChoiceList.collect(new FlowCollector() {
                    @Override
                    public Object emit(Object obj2, Continuation continuation) {
                        return emit((List<String>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(List<String> list, Continuation<? super Unit> continuation) {
                        signatureContactAdapter.setDataList(list);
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

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.signature.SignatureContactFragment$onViewCreated$4", f = "SignatureContactFragment.kt", i = {}, l = {78}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SignatureContactFragment.this.new AnonymousClass4(continuation);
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
                MutableSharedFlow<Boolean> phoneNumberIsError = SignatureContactFragment.this.getViewModel().getPhoneNumberIsError();
                final SignatureContactFragment signatureContactFragment = SignatureContactFragment.this;
                this.label = 1;
                if (phoneNumberIsError.collect(new FlowCollector() {
                    @Override
                    public Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                        SignatureContactsFragBinding signatureContactsFragBinding = signatureContactFragment.binding;
                        if (signatureContactsFragBinding == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            signatureContactsFragBinding = null;
                        }
                        TextView textView = signatureContactsFragBinding.phoneErrorTv;
                        Intrinsics.checkNotNullExpressionValue(textView, "binding.phoneErrorTv");
                        ViewExtKt.showView(textView, Boxing.boxBoolean(z));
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
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.signature.SignatureContactFragment$onViewCreated$5", f = "SignatureContactFragment.kt", i = {}, l = {83}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass5(Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SignatureContactFragment.this.new AnonymousClass5(continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableSharedFlow<Boolean> submitEnable = SignatureContactFragment.this.getViewModel().getSubmitEnable();
                final SignatureContactFragment signatureContactFragment = SignatureContactFragment.this;
                this.label = 1;
                if (submitEnable.collect(new FlowCollector() {
                    @Override
                    public Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                        SignatureContactsFragBinding signatureContactsFragBinding = signatureContactFragment.binding;
                        if (signatureContactsFragBinding == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            signatureContactsFragBinding = null;
                        }
                        signatureContactsFragBinding.submitTv.setEnabled(z);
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
            throw new KotlinNothingValueException();
        }
    }

    public SignatureContactFragment() {
        final SignatureContactFragment signatureContactFragment = this;
        this.viewModel = FragmentExtKt.createMyViewModelLazy(signatureContactFragment, new Function0<ComponentActivity>() {
            {
                super(0);
            }

            @Override
            public final ComponentActivity invoke() {
                return signatureContactFragment.getActivity();
            }
        }, Reflection.getOrCreateKotlinClass(SignatureContactViewModel.class), new Function0<ViewModelStore>() {
            {
                super(0);
            }

            @Override
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = signatureContactFragment.getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "this.viewModelStore");
                return viewModelStore;
            }
        }, new Function0<ViewModelProvider.Factory>() {
            @Override
            public final ViewModelProvider.Factory invoke() {
                return ViewModelFactoryKt.obtainViewModelFactory();
            }
        });
    }

    private final SignatureContactViewModel getViewModel() {
        return (SignatureContactViewModel) this.viewModel.getValue();
    }

    private static final void m1437onViewCreated$lambda1(SignatureContactFragment signatureContactFragment, View view) {
        Intrinsics.checkNotNullParameter(signatureContactFragment, "this$0");
        NavController navControllerFindNavController = FragmentKt.findNavController(signatureContactFragment);
        SignatureContactFragmentDirections.Companion companion = SignatureContactFragmentDirections.INSTANCE;
        String chooseContact = signatureContactFragment.getViewModel().getChooseContact();
        if (chooseContact == null) {
            chooseContact = "";
        }
        String inputPhone = signatureContactFragment.getViewModel().getInputPhone();
        navControllerFindNavController.navigate(companion.signatureSignAction(chooseContact, inputPhone != null ? inputPhone : ""));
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
        SignatureContactsFragBinding signatureContactsFragBindingInflate = SignatureContactsFragBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(signatureContactsFragBindingInflate, "inflate(inflater, container, false)");
        this.binding = signatureContactsFragBindingInflate;
        SignatureContactsFragBinding signatureContactsFragBinding = null;
        if (signatureContactsFragBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            signatureContactsFragBindingInflate = null;
        }
        signatureContactsFragBindingInflate.setTitle(getResources().getText(R.string.user_stu_please_write_parent_contact_way).toString());
        SignatureContactsFragBinding signatureContactsFragBinding2 = this.binding;
        if (signatureContactsFragBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            signatureContactsFragBinding2 = null;
        }
        signatureContactsFragBinding2.setLifecycleOwner(this);
        SignatureContactsFragBinding signatureContactsFragBinding3 = this.binding;
        if (signatureContactsFragBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            signatureContactsFragBinding = signatureContactsFragBinding3;
        }
        View root = signatureContactsFragBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "binding.root");
        return root;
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
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
        SignatureContactAdapter signatureContactAdapter = new SignatureContactAdapter(contextRequireContext, null);
        signatureContactAdapter.setOnItemClickListener(new Function1<String, Unit>() {
            {
                super(1);
            }

            @Override
            public Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            public final void invoke2(String str) {
                Intrinsics.checkNotNullParameter(str, "contact");
                this.this$0.getViewModel().contactSelected(str);
            }
        });
        SignatureContactsFragBinding signatureContactsFragBinding = this.binding;
        if (signatureContactsFragBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            signatureContactsFragBinding = null;
        }
        signatureContactsFragBinding.chooseWhoRv.setLayoutManager(new GridLayoutManager(getContext(), 5));
        SignatureContactsFragBinding signatureContactsFragBinding2 = this.binding;
        if (signatureContactsFragBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            signatureContactsFragBinding2 = null;
        }
        signatureContactsFragBinding2.chooseWhoRv.setAdapter(signatureContactAdapter);
        SignatureContactsFragBinding signatureContactsFragBinding3 = this.binding;
        if (signatureContactsFragBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            signatureContactsFragBinding3 = null;
        }
        signatureContactsFragBinding3.chooseWhoRv.setItemAnimator(null);
        SignatureContactsFragBinding signatureContactsFragBinding4 = this.binding;
        if (signatureContactsFragBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            signatureContactsFragBinding4 = null;
        }
        signatureContactsFragBinding4.phoneInputEt.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {
                SignatureContactFragment.this.getViewModel().phoneNumberChanged(s != null ? s.toString() : null);
            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }
        });
        SignatureContactsFragBinding signatureContactsFragBinding5 = this.binding;
        if (signatureContactsFragBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            signatureContactsFragBinding5 = null;
        }
        signatureContactsFragBinding5.submitTv.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                SignatureContactFragment.m1437onViewCreated$lambda1(this.f$0, view2);
            }
        });
        SignatureContactFragment signatureContactFragment = this;
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(signatureContactFragment), null, null, new AnonymousClass3(signatureContactAdapter, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(signatureContactFragment), null, null, new AnonymousClass4(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(signatureContactFragment), null, null, new AnonymousClass5(null), 3, null);
    }
}
