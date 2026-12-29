package com.darkdeveloper.kawaiianimes.ui.branding;

import androidx.compose.runtime.MutableFloatState;
import androidx.compose.ui.MotionDurationScale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChristmasSnow.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/branding/ChristmasSnowKt$christmasSnow$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "ChristmasSnow.kt", l = {103, 106, 109}, nl = {104, 107, 124}, i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2}, s = {"L$0", "L$1", "J$0", "L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "L$3", "J$0"}, n = {"$this$LaunchedEffect", "lastDraw", "sleepMillis", "$this$LaunchedEffect", "lastDraw", "nextDraw", "sleepMillis", "$this$LaunchedEffect", "lastDraw", "nextDraw", "drew", "sleepMillis"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.branding.ChristmasSnowKt$christmasSnow$1$1", v = 2)
final class ChristmasSnowKt$christmasSnow$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private Ref.LongRef L$1$5f790d9c;
    private Ref.LongRef L$2$5f790d9c;
    private Ref.BooleanRef L$3$5f790d9c;
    private long J$0;
    private int label;
    private /* synthetic */ Object L$0;
    private /* synthetic */ long $frameIntervalNanos;
    private /* synthetic */ MotionDurationScale $motionScale;
    private /* synthetic */ MutableFloatState $seconds;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChristmasSnowKt$christmasSnow$1$1(long $frameIntervalNanos, MotionDurationScale $motionScale, MutableFloatState $seconds, Continuation<? super ChristmasSnowKt$christmasSnow$1$1> continuation) {
        super(2, continuation);
        this.$frameIntervalNanos = $frameIntervalNanos;
        this.$motionScale = $motionScale;
        this.$seconds = $seconds;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        Continuation<Unit> christmasSnowKt$christmasSnow$1$1 = new ChristmasSnowKt$christmasSnow$1$1(this.$frameIntervalNanos, this.$motionScale, this.$seconds, continuation);
        christmasSnowKt$christmasSnow$1$1.L$0 = value;
        return christmasSnowKt$christmasSnow$1$1;
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:14:0x00f4  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0120 -> B:10:0x00c0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0127 -> B:10:0x00c0). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:19:0x0120
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            Method dump skipped, instruction units count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.ui.branding.ChristmasSnowKt$christmasSnow$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    private static final long invokeSuspend$lambda$0(long it) {
        return it;
    }

    private static final Unit invokeSuspend$lambda$1(Ref.LongRef $nextDraw, Ref.LongRef $lastDraw, long $frameIntervalNanos, MotionDurationScale $motionScale, MutableFloatState $seconds, Ref.BooleanRef $drew, long now) {
        if (now + 500000 >= $nextDraw.element) {
            long elapsed = now - $lastDraw.element;
            long periods = (((now + 500000) - $nextDraw.element) / $frameIntervalNanos) + 1;
            $nextDraw.element += periods * $frameIntervalNanos;
            $lastDraw.element = now;
            float scaleFactor = $motionScale != null ? $motionScale.getScaleFactor() : 1.0f;
            float scale = scaleFactor;
            if (scaleFactor > 0.0f) {
                $seconds.setFloatValue($seconds.getFloatValue() + (RangesKt.coerceAtMost(elapsed / 1.0E9f, 0.1f) / scale));
            }
            $drew.element = true;
        }
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
