package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: DesktopRecoveryScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/DesktopRecoveryScreenKt$DesktopRecoveryScreen$2$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "DesktopRecoveryScreen.kt", l = {33}, nl = {34}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.auth.DesktopRecoveryScreenKt$DesktopRecoveryScreen$2$1", v = 2)
final class DesktopRecoveryScreenKt$DesktopRecoveryScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ RecoveryStep $step;
    private /* synthetic */ MutableState<RecoveryStep> $previous$delegate;
    private /* synthetic */ MutableState<String> $email$delegate;
    private /* synthetic */ MutableState<AuthFeedback> $notice$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopRecoveryScreenKt$DesktopRecoveryScreen$2$1(RecoveryStep $step, MutableState<RecoveryStep> mutableState, MutableState<String> mutableState2, MutableState<AuthFeedback> mutableState3, Continuation<? super DesktopRecoveryScreenKt$DesktopRecoveryScreen$2$1> continuation) {
        super(2, continuation);
        this.$step = $step;
        this.$previous$delegate = mutableState;
        this.$email$delegate = mutableState2;
        this.$notice$delegate = mutableState3;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new DesktopRecoveryScreenKt$DesktopRecoveryScreen$2$1(this.$step, this.$previous$delegate, this.$email$delegate, this.$notice$delegate, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (DesktopRecoveryScreenKt.access$DesktopRecoveryScreen$lambda$16(this.$previous$delegate) == RecoveryStep.EMAIL && this.$step == RecoveryStep.CODE) {
                    this.$notice$delegate.setValue(new AuthFeedback.Done("Código enviado", "Revisa la bandeja de " + StringsKt.trim(DesktopRecoveryScreenKt.DesktopRecoveryScreen$lambda$2(this.$email$delegate)).toString(), null, 4));
                    this.label = 1;
                    if (DelayKt.delay(1000L, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.$notice$delegate.setValue(null);
                }
                this.$previous$delegate.setValue(this.$step);
                return Unit.INSTANCE;
            case 1:
                ResultKt.throwOnFailure($result);
                this.$notice$delegate.setValue(null);
                this.$previous$delegate.setValue(this.$step);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
