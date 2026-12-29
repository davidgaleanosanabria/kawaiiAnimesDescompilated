package com.darkdeveloper.kawaiianimes.ui.components.common;

import androidx.compose.runtime.MonotonicFrameClockKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.ui.MotionDurationScale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: compiled from: PremiumProfileImage.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/common/PremiumProfileImageKt$rememberAppearancePhase$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "PremiumProfileImage.kt", l = {349}, nl = {360}, i = {0, 0, 0}, s = {"L$0", "L$1", "L$2"}, n = {"$this$LaunchedEffect", "origin", "lastUpdate"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.components.common.PremiumProfileImageKt$rememberAppearancePhase$1$1", v = 2)
final class PremiumProfileImageKt$rememberAppearancePhase$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private Ref.LongRef L$1$5f790d9c;
    private Ref.LongRef L$2$5f790d9c;
    private int label;
    private /* synthetic */ Object L$0;
    private /* synthetic */ int $durationMillis;
    private /* synthetic */ MutableFloatState $phase;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PremiumProfileImageKt$rememberAppearancePhase$1$1(int $durationMillis, MutableFloatState $phase, Continuation<? super PremiumProfileImageKt$rememberAppearancePhase$1$1> continuation) {
        super(2, continuation);
        this.$durationMillis = $durationMillis;
        this.$phase = $phase;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        Continuation<Unit> premiumProfileImageKt$rememberAppearancePhase$1$1 = new PremiumProfileImageKt$rememberAppearancePhase$1$1(this.$durationMillis, this.$phase, continuation);
        premiumProfileImageKt$rememberAppearancePhase$1$1.L$0 = value;
        return premiumProfileImageKt$rememberAppearancePhase$1$1;
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Ref.LongRef lastUpdate;
        Ref.LongRef origin;
        CoroutineScope $this$LaunchedEffect = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                origin = new Ref.LongRef();
                lastUpdate = new Ref.LongRef();
                break;
            case 1:
                lastUpdate = this.L$2$5f790d9c;
                origin = this.L$1$5f790d9c;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (CoroutineScopeKt.isActive($this$LaunchedEffect)) {
            Ref.LongRef longRef = origin;
            Ref.LongRef longRef2 = lastUpdate;
            int i = this.$durationMillis;
            MutableFloatState mutableFloatState = this.$phase;
            this.L$0 = $this$LaunchedEffect;
            this.L$1$5f790d9c = origin;
            this.L$2$5f790d9c = lastUpdate;
            this.label = 1;
            if (MonotonicFrameClockKt.withFrameNanos((v5) -> {
                return invokeSuspend$lambda$0(r0, r1, r2, r3, r4, v5);
            }, (Continuation) this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit invokeSuspend$lambda$0(Ref.LongRef $origin, Ref.LongRef $lastUpdate, CoroutineScope $$this$LaunchedEffect, int $durationMillis, MutableFloatState $phase, long now) {
        if ($origin.element == 0) {
            $origin.element = now;
        }
        if (now - $lastUpdate.element >= 33333330) {
            MotionDurationScale motionDurationScale = $$this$LaunchedEffect.getCoroutineContext().get(MotionDurationScale.Key);
            float scale = motionDurationScale != null ? motionDurationScale.getScaleFactor() : 1.0f;
            long duration = (long) (((long) $durationMillis) * 1000000 * RangesKt.coerceAtLeast(scale, 0.01f));
            $phase.setFloatValue(((now - $origin.element) % duration) / duration);
            $lastUpdate.element = now;
        }
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
