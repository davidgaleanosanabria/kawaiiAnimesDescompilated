/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.ranges.RangesKt
 */
package com.darkdeveloper.kawaiianimes.data.time;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\fR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u000e"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/time/ElapsedCountdown;", "", "elapsed", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "started", "duration", "start", "", "seconds", "", "remainingSeconds", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class ElapsedCountdown {
    private final Function0<Long> elapsed;
    private long started;
    private long duration;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public ElapsedCountdown(Function0<Long> elapsed) {
        void var1_1;
        Intrinsics.checkNotNullParameter(elapsed, (String)"elapsed");
        this.elapsed = var1_1;
    }

    private /* synthetic */ ElapsedCountdown(Function0 function0, int n) {
        function0 = 1.INSTANCE;
        this((Function0<Long>)function0);
    }

    /*
     * WARNING - void declaration
     */
    public final void start(int seconds) {
        void var1_1;
        this.started = ((Number)this.elapsed.invoke()).longValue();
        this.duration = (long)RangesKt.coerceAtLeast((int)var1_1, (int)0) * 1000L;
    }

    /*
     * WARNING - void declaration
     */
    public final int remainingSeconds() {
        void var1_1;
        long passed = RangesKt.coerceAtLeast((long)(((Number)this.elapsed.invoke()).longValue() - this.started), (long)0L);
        return (int)((RangesKt.coerceAtLeast((long)(this.duration - var1_1), (long)0L) + 999L) / 1000L);
    }

    public ElapsedCountdown() {
        this(null, 1);
    }
}

