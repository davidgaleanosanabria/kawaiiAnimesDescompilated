package com.darkdeveloper.kawaiianimes.ui.navigation;

import androidx.compose.runtime.MonotonicFrameClockKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.lifecycle.Lifecycle;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: AppNavigation.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationKt$AppNavigation$5$startupAwareProvider$1$1$1$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "AppNavigation.kt", l = {198, 201}, nl = {201, 202}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationKt$AppNavigation$5$startupAwareProvider$1$1$1$1$1", v = 2)
final class AppNavigationKt$AppNavigation$5$startupAwareProvider$1$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ State<Boolean> $startupReady;
    private /* synthetic */ Lifecycle $lifecycle;
    private /* synthetic */ State<Function0<Unit>> $onStartupReady;
    private /* synthetic */ MutableState<Boolean> $startupDestinationHandled$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppNavigationKt$AppNavigation$5$startupAwareProvider$1$1$1$1$1(State<Boolean> state, Lifecycle $lifecycle, State<? extends Function0<Unit>> state2, MutableState<Boolean> mutableState, Continuation<? super AppNavigationKt$AppNavigation$5$startupAwareProvider$1$1$1$1$1> continuation) {
        super(2, continuation);
        this.$startupReady = state;
        this.$lifecycle = $lifecycle;
        this.$onStartupReady = state2;
        this.$startupDestinationHandled$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new AppNavigationKt$AppNavigation$5$startupAwareProvider$1$1$1$1$1(this.$startupReady, this.$lifecycle, this.$onStartupReady, this.$startupDestinationHandled$delegate, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0088  */
    /* JADX WARN: Code duplicated, block: B:22:0x0098  */
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (!((Boolean) this.$startupReady.getValue()).booleanValue() || ((Boolean) ((State) this.$startupDestinationHandled$delegate).getValue()).booleanValue()) {
                    return Unit.INSTANCE;
                }
                this.label = 1;
                if (FlowKt.first(this.$lifecycle.getCurrentStateFlow(), new AnonymousClass1(null), (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.label = 2;
                if (MonotonicFrameClockKt.withFrameNanos((v0) -> {
                    return invokeSuspend$lambda$0(v0);
                }, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (!((Boolean) ((State) this.$startupDestinationHandled$delegate).getValue()).booleanValue()) {
                    this.$startupDestinationHandled$delegate.setValue(true);
                    ((Function0) this.$onStartupReady.getValue()).invoke();
                }
                return Unit.INSTANCE;
            case 1:
                ResultKt.throwOnFailure($result);
                this.label = 2;
                if (MonotonicFrameClockKt.withFrameNanos((v0) -> {
                    return invokeSuspend$lambda$0(v0);
                }, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (!((Boolean) ((State) this.$startupDestinationHandled$delegate).getValue()).booleanValue()) {
                    this.$startupDestinationHandled$delegate.setValue(true);
                    ((Function0) this.$onStartupReady.getValue()).invoke();
                }
                return Unit.INSTANCE;
            case 2:
                ResultKt.throwOnFailure($result);
                if (!((Boolean) ((State) this.$startupDestinationHandled$delegate).getValue()).booleanValue()) {
                    this.$startupDestinationHandled$delegate.setValue(true);
                    ((Function0) this.$onStartupReady.getValue()).invoke();
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationKt$AppNavigation$5$startupAwareProvider$1$1$1$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppNavigation.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigationKt$AppNavigation$5$startupAwareProvider$1$1$1$1$1$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/lifecycle/Lifecycle$State;"})
    @DebugMetadata(f = "AppNavigation.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigationKt$AppNavigation$5$startupAwareProvider$1$1$1$1$1$1", v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<Lifecycle.State, Continuation<? super Boolean>, Object> {
        private int label;
        private /* synthetic */ Object L$0;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = value;
            return anonymousClass1;
        }

        private Object invoke(Lifecycle.State p1, Continuation<? super Boolean> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Lifecycle.State it = (Lifecycle.State) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            return Boxing.boxBoolean(it.isAtLeast(Lifecycle.State.RESUMED));
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((Lifecycle.State) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    private static final Unit invokeSuspend$lambda$0(long it) {
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
