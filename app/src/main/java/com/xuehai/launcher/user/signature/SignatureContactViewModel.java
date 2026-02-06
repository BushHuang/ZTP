package com.xuehai.launcher.user.signature;

import androidx.lifecycle.ViewModelKt;
import com.xuehai.launcher.common.base.AbsViewModel;
import com.xuehai.launcher.component.MyLog;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0004J\u0012\u0010\u001e\u001a\u00020\u00162\b\u0010\u001f\u001a\u0004\u0018\u00010\u0004H\u0002J\u0012\u0010 \u001a\u00020\u00162\b\u0010\u001f\u001a\u0004\u0018\u00010\u0004H\u0002J\u0010\u0010!\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0004J\b\u0010\"\u001a\u00020\u001cH\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0006\"\u0004\b\u0010\u0010\bR\u0016\u0010\u0011\u001a\n \u0013*\u0004\u0018\u00010\u00120\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018¨\u0006#"}, d2 = {"Lcom/xuehai/launcher/user/signature/SignatureContactViewModel;", "Lcom/xuehai/launcher/common/base/AbsViewModel;", "()V", "chooseContact", "", "getChooseContact", "()Ljava/lang/String;", "setChooseContact", "(Ljava/lang/String;)V", "contactChoiceList", "Lkotlinx/coroutines/flow/Flow;", "", "getContactChoiceList", "()Lkotlinx/coroutines/flow/Flow;", "inputPhone", "getInputPhone", "setInputPhone", "pattern", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "phoneNumberIsError", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "", "getPhoneNumberIsError", "()Lkotlinx/coroutines/flow/MutableSharedFlow;", "submitEnable", "getSubmitEnable", "contactSelected", "", "contact", "isPhone", "phone", "phoneIsError", "phoneNumberChanged", "updateSubmitState", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SignatureContactViewModel extends AbsViewModel {
    private String chooseContact;
    private String inputPhone;
    private final Flow<List<String>> contactChoiceList = FlowKt.flow(new SignatureContactViewModel$contactChoiceList$1(null));
    private final MutableSharedFlow<Boolean> phoneNumberIsError = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
    private final Pattern pattern = Pattern.compile("[0-9]*");
    private final MutableSharedFlow<Boolean> submitEnable = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.xuehai.launcher.user.signature.SignatureContactViewModel$phoneNumberChanged$1", f = "SignatureContactViewModel.kt", i = {}, l = {38}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final String $phone;
        int label;

        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$phone = str;
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SignatureContactViewModel.this.new AnonymousClass1(this.$phone, continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (SignatureContactViewModel.this.getPhoneNumberIsError().emit(Boxing.boxBoolean(SignatureContactViewModel.this.phoneIsError(this.$phone)), this) == coroutine_suspended) {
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
    @DebugMetadata(c = "com.xuehai.launcher.user.signature.SignatureContactViewModel$updateSubmitState$1", f = "SignatureContactViewModel.kt", i = {}, l = {51}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SignatureContactViewModel.this.new AnonymousClass1(continuation);
        }

        @Override
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableSharedFlow<Boolean> submitEnable = SignatureContactViewModel.this.getSubmitEnable();
                SignatureContactViewModel signatureContactViewModel = SignatureContactViewModel.this;
                boolean z = false;
                if (signatureContactViewModel.isPhone(signatureContactViewModel.getInputPhone())) {
                    String chooseContact = SignatureContactViewModel.this.getChooseContact();
                    if (!(chooseContact == null || chooseContact.length() == 0)) {
                        z = true;
                    }
                }
                this.label = 1;
                if (submitEnable.emit(Boxing.boxBoolean(z), this) == coroutine_suspended) {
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

    private final boolean isPhone(String phone) {
        String str = phone;
        return !(str == null || str.length() == 0) && this.pattern.matcher(str).matches() && phone.length() == 11;
    }

    private final boolean phoneIsError(String phone) {
        String str = phone;
        return !(str == null || str.length() == 0) && (!this.pattern.matcher(str).matches() || phone.length() > 11);
    }

    private final void updateSubmitState() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(null), 3, null);
    }

    public final void contactSelected(String contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        MyLog.d("[Lc]::Debug", "选中称呼: " + contact);
        this.chooseContact = contact;
        updateSubmitState();
    }

    public final String getChooseContact() {
        return this.chooseContact;
    }

    public final Flow<List<String>> getContactChoiceList() {
        return this.contactChoiceList;
    }

    public final String getInputPhone() {
        return this.inputPhone;
    }

    public final MutableSharedFlow<Boolean> getPhoneNumberIsError() {
        return this.phoneNumberIsError;
    }

    public final MutableSharedFlow<Boolean> getSubmitEnable() {
        return this.submitEnable;
    }

    public final void phoneNumberChanged(String phone) {
        this.inputPhone = phone;
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(phone, null), 3, null);
        updateSubmitState();
    }

    public final void setChooseContact(String str) {
        this.chooseContact = str;
    }

    public final void setInputPhone(String str) {
        this.inputPhone = str;
    }
}
