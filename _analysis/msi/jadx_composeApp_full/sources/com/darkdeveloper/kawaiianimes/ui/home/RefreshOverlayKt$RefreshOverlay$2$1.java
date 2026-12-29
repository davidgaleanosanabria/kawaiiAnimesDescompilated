package com.darkdeveloper.kawaiianimes.ui.home;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: RefreshOverlay.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/RefreshOverlayKt$RefreshOverlay$2$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "RefreshOverlay.kt", l = {93, 97, 101}, nl = {94, 98, 102}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.home.RefreshOverlayKt$RefreshOverlay$2$1", v = 2)
final class RefreshOverlayKt$RefreshOverlay$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ boolean $visible;
    private /* synthetic */ HomeRefreshBus $bus;
    private /* synthetic */ MutableState<OverlayPhase> $shown$delegate;

    /* JADX INFO: compiled from: RefreshOverlay.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/RefreshOverlayKt$RefreshOverlay$2$1$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OverlayPhase.values().length];
            try {
                iArr[OverlayPhase.Running.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OverlayPhase.Success.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OverlayPhase.Failure.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RefreshOverlayKt$RefreshOverlay$2$1(boolean $visible, HomeRefreshBus $bus, MutableState<OverlayPhase> mutableState, Continuation<? super RefreshOverlayKt$RefreshOverlay$2$1> continuation) {
        super(2, continuation);
        this.$visible = $visible;
        this.$bus = $bus;
        this.$shown$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new RefreshOverlayKt$RefreshOverlay$2$1(this.$visible, this.$bus, this.$shown$delegate, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object $result) throws NoWhenBranchMatchedException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (!this.$visible) {
                    return Unit.INSTANCE;
                }
                switch (WhenMappings.$EnumSwitchMapping$0[RefreshOverlayKt.RefreshOverlay$lambda$5(this.$shown$delegate).ordinal()]) {
                    case 1:
                        this.label = 1;
                        if (DelayKt.delay(5000L, (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        this.$bus.hideOverlay();
                        return Unit.INSTANCE;
                    case 2:
                        this.label = 2;
                        if (DelayKt.delay(900L, (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        this.$bus.dismissOutcome();
                        return Unit.INSTANCE;
                    case 3:
                        this.label = 3;
                        if (DelayKt.delay(2200L, (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        this.$bus.dismissOutcome();
                        return Unit.INSTANCE;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            case 1:
                ResultKt.throwOnFailure($result);
                this.$bus.hideOverlay();
                return Unit.INSTANCE;
            case 2:
                ResultKt.throwOnFailure($result);
                this.$bus.dismissOutcome();
                return Unit.INSTANCE;
            case 3:
                ResultKt.throwOnFailure($result);
                this.$bus.dismissOutcome();
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
