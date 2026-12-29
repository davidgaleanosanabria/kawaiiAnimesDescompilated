/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.DelayKt
 *  kotlinx.coroutines.Job
 */
package com.darkdeveloper.kawaiianimes.ui.player.viewmodel;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u00a2\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006J\u0010\u0010\u0014\u001a\u00020\u00062\b\b\u0002\u0010\u0015\u001a\u00020\u0006J\u0006\u0010\u0016\u001a\u00020\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlaybackSpeedHoldKey;", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "canBoost", "Lkotlin/Function0;", "", "onHold", "", "onRelease", "onShortPress", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "pending", "held", "job", "Lkotlinx/coroutines/Job;", "keyDown", "allowStart", "repeat", "keyUp", "canceled", "cancel", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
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

    /*
     * WARNING - void declaration
     */
    private PlaybackSpeedHoldKey(CoroutineScope scope, Function0<Boolean> canBoost, Function0<Unit> onHold, Function0<Unit> onRelease, Function0<Unit> onShortPress) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)scope, (String)"scope");
        Intrinsics.checkNotNullParameter(canBoost, (String)"canBoost");
        Intrinsics.checkNotNullParameter(onHold, (String)"onHold");
        Intrinsics.checkNotNullParameter(onRelease, (String)"onRelease");
        Intrinsics.checkNotNullParameter(onShortPress, (String)"onShortPress");
        this.scope = var1_1;
        this.canBoost = var2_2;
        this.onHold = var3_3;
        this.onRelease = onRelease;
        this.onShortPress = onShortPress;
    }

    /*
     * WARNING - void declaration
     */
    private boolean keyDown(boolean allowStart, boolean repeat) {
        void var2_2;
        void var1_1;
        if (this.pending) {
            return true;
        }
        if (var1_1 == false || var2_2 != false || !((Boolean)this.canBoost.invoke()).booleanValue()) {
            return false;
        }
        this.pending = true;
        this.job = BuildersKt.launch$default((CoroutineScope)this.scope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            private int label;
            private /* synthetic */ PlaybackSpeedHoldKey this$0;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                super(2, (Continuation)var2_2);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        if (DelayKt.delay((long)500L, (Continuation)((Continuation)this)) == var2_2) {
                            return var2_2;
                        }
                        ** GOTO lbl11
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)var1_1);
lbl11:
                        // 2 sources

                        if (PlaybackSpeedHoldKey.access$getPending$p(this.this$0) && ((Boolean)PlaybackSpeedHoldKey.access$getCanBoost$p(this.this$0).invoke()).booleanValue()) {
                            PlaybackSpeedHoldKey.access$setHeld$p(this.this$0, true);
                            PlaybackSpeedHoldKey.access$getOnHold$p(this.this$0).invoke();
                        } else {
                            this.this$0.cancel();
                        }
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
        return true;
    }

    /*
     * WARNING - void declaration
     */
    private boolean keyUp(boolean canceled) {
        void var1_1;
        if (!this.pending) {
            return false;
        }
        boolean shortPress = !this.held && !canceled;
        this.cancel();
        if (var1_1 != false && ((Boolean)this.canBoost.invoke()).booleanValue()) {
            this.onShortPress.invoke();
        }
        return true;
    }

    private static /* synthetic */ boolean keyUp$default$3eb94bde(PlaybackSpeedHoldKey playbackSpeedHoldKey, boolean bl, int n) {
        if ((n & 1) != 0) {
            bl = false;
        }
        if (!playbackSpeedHoldKey.pending) {
            return false;
        }
        bl = !playbackSpeedHoldKey.held && !bl;
        playbackSpeedHoldKey.cancel();
        if (bl && ((Boolean)playbackSpeedHoldKey.canBoost.invoke()).booleanValue()) {
            playbackSpeedHoldKey.onShortPress.invoke();
        }
        return true;
    }

    public final void cancel() {
        Job job2 = this.job;
        if (job2 != null) {
            Job.cancel$default((Job)job2, null, (int)1, null);
        }
        this.job = null;
        this.pending = false;
        this.held = false;
        this.onRelease.invoke();
    }

    public static final /* synthetic */ boolean access$getPending$p(PlaybackSpeedHoldKey $this) {
        return $this.pending;
    }

    public static final /* synthetic */ Function0 access$getCanBoost$p(PlaybackSpeedHoldKey $this) {
        return $this.canBoost;
    }

    public static final /* synthetic */ void access$setHeld$p(PlaybackSpeedHoldKey $this, boolean bl) {
        $this.held = true;
    }

    public static final /* synthetic */ Function0 access$getOnHold$p(PlaybackSpeedHoldKey $this) {
        return $this.onHold;
    }
}

