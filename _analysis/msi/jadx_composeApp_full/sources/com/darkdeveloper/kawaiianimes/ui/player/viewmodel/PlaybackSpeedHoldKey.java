package com.darkdeveloper.kawaiianimes.ui.player.viewmodel;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: PlaybackSpeedHoldKey.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlaybackSpeedHoldKey.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006J\u0010\u0010\u0014\u001a\u00020\u00062\b\b\u0002\u0010\u0015\u001a\u00020\u0006J\u0006\u0010\u0016\u001a\u00020\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlaybackSpeedHoldKey;", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "canBoost", "Lkotlin/Function0;", "", "onHold", "", "onRelease", "onShortPress", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "pending", "held", "job", "Lkotlinx/coroutines/Job;", "keyDown", "allowStart", "repeat", "keyUp", "canceled", "cancel", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class PlaybackSpeedHoldKey {
    private final CoroutineScope scope;
    private final Function0<Boolean> canBoost;
    private final Function0<Unit> onHold;
    private final Function0<Unit> onRelease;
    private final Function0<Unit> onShortPress;
    private boolean pending;
    private boolean held;
    private Job job;

    @JvmField
    private static int $stable;

    private PlaybackSpeedHoldKey(CoroutineScope scope, Function0<Boolean> function0, Function0<Unit> function1, Function0<Unit> function2, Function0<Unit> function3) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(function0, "canBoost");
        Intrinsics.checkNotNullParameter(function1, "onHold");
        Intrinsics.checkNotNullParameter(function2, "onRelease");
        Intrinsics.checkNotNullParameter(function3, "onShortPress");
        this.scope = scope;
        this.canBoost = function0;
        this.onHold = function1;
        this.onRelease = function2;
        this.onShortPress = function3;
    }

    private boolean keyDown(boolean allowStart, boolean repeat) {
        if (this.pending) {
            return true;
        }
        if (!allowStart || repeat || !((Boolean) this.canBoost.invoke()).booleanValue()) {
            return false;
        }
        this.pending = true;
        this.job = BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
        return true;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlaybackSpeedHoldKey$keyDown$1, reason: invalid class name */
    /* JADX INFO: compiled from: PlaybackSpeedHoldKey.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlaybackSpeedHoldKey$keyDown$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PlaybackSpeedHoldKey.kt", l = {25}, nl = {26}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlaybackSpeedHoldKey$keyDown$1", v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return PlaybackSpeedHoldKey.this.new AnonymousClass1(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (DelayKt.delay(500L, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            if (PlaybackSpeedHoldKey.this.pending && ((Boolean) PlaybackSpeedHoldKey.this.canBoost.invoke()).booleanValue()) {
                PlaybackSpeedHoldKey.this.held = true;
                PlaybackSpeedHoldKey.this.onHold.invoke();
            } else {
                PlaybackSpeedHoldKey.this.cancel();
            }
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    private boolean keyUp(boolean canceled) {
        if (!this.pending) {
            return false;
        }
        boolean shortPress = (this.held || canceled) ? false : true;
        cancel();
        if (!shortPress || !((Boolean) this.canBoost.invoke()).booleanValue()) {
            return true;
        }
        this.onShortPress.invoke();
        return true;
    }

    public final void cancel() {
        Job job = this.job;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.job = null;
        this.pending = false;
        this.held = false;
        this.onRelease.invoke();
    }

    private static /* synthetic */ boolean keyUp$default$3eb94bde(PlaybackSpeedHoldKey playbackSpeedHoldKey, boolean z, int i) {
        if ((i & 1) != 0) {
            z = false;
        }
        boolean z2 = z;
        if (!playbackSpeedHoldKey.pending) {
            return false;
        }
        boolean z3 = (playbackSpeedHoldKey.held || z2) ? false : true;
        playbackSpeedHoldKey.cancel();
        if (z3 && ((Boolean) playbackSpeedHoldKey.canBoost.invoke()).booleanValue()) {
            playbackSpeedHoldKey.onShortPress.invoke();
            return true;
        }
        return true;
    }
}
