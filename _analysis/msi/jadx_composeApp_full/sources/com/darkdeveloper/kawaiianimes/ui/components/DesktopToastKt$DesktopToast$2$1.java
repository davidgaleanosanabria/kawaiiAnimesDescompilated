package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: DesktopToast.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/DesktopToastKt$DesktopToast$2$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "DesktopToast.kt", l = {73, 75}, nl = {74, 76}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.components.DesktopToastKt$DesktopToast$2$1", v = 2)
final class DesktopToastKt$DesktopToast$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ String $message;
    private /* synthetic */ long $durationMs;
    private /* synthetic */ Function0<Unit> $onDismiss;
    private /* synthetic */ MutableState<Boolean> $visible$delegate;
    private /* synthetic */ MutableState<DesktopToastContent> $content$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopToastKt$DesktopToast$2$1(String $message, long $durationMs, Function0<Unit> function0, MutableState<Boolean> mutableState, MutableState<DesktopToastContent> mutableState2, Continuation<? super DesktopToastKt$DesktopToast$2$1> continuation) {
        super(2, continuation);
        this.$message = $message;
        this.$durationMs = $durationMs;
        this.$onDismiss = function0;
        this.$visible$delegate = mutableState;
        this.$content$delegate = mutableState2;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new DesktopToastKt$DesktopToast$2$1(this.$message, this.$durationMs, this.$onDismiss, this.$visible$delegate, this.$content$delegate, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0089  */
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (this.$message == null) {
                    DesktopToastKt.DesktopToast$lambda$3(this.$visible$delegate, false);
                    return Unit.INSTANCE;
                }
                this.$content$delegate.setValue(DesktopToastParser.INSTANCE.parse(this.$message));
                DesktopToastKt.DesktopToast$lambda$3(this.$visible$delegate, true);
                this.label = 1;
                if (DelayKt.delay(this.$durationMs, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                DesktopToastKt.DesktopToast$lambda$3(this.$visible$delegate, false);
                this.label = 2;
                if (DelayKt.delay(220L, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.$onDismiss.invoke();
                return Unit.INSTANCE;
            case 1:
                ResultKt.throwOnFailure($result);
                DesktopToastKt.DesktopToast$lambda$3(this.$visible$delegate, false);
                this.label = 2;
                if (DelayKt.delay(220L, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.$onDismiss.invoke();
                return Unit.INSTANCE;
            case 2:
                ResultKt.throwOnFailure($result);
                this.$onDismiss.invoke();
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
