/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.ranges.RangesKt
 */
package com.darkdeveloper.kawaiianimes.data.repository;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.repository.WatchProgressDeliveryKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.ranges.RangesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\bJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\bJ\u0016\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\bR\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0010"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/repository/ProgressRetryGate;", "", "<init>", "()V", "failures", "", "", "nextAttempt", "", "tryStart", "", "userId", "nowMs", "succeeded", "", "failed", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class ProgressRetryGate {
    private final Map<Integer, Integer> failures = new LinkedHashMap();
    private final Map<Integer, Long> nextAttempt = new LinkedHashMap();
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public final boolean tryStart(int userId, long nowMs) {
        void var2_2;
        void var1_1;
        Long l = this.nextAttempt.get(userId);
        if (nowMs < (l != null ? l : 0L)) {
            return false;
        }
        this.nextAttempt.put((int)var1_1, (long)(var2_2 + 30000L));
        return true;
    }

    /*
     * WARNING - void declaration
     */
    public final void succeeded(int userId, long nowMs) {
        void var2_2;
        void var1_1;
        this.failures.remove(userId);
        this.nextAttempt.put((int)var1_1, (long)(var2_2 + 30000L));
    }

    /*
     * WARNING - void declaration
     */
    public final void failed(int userId, long nowMs) {
        void var2_2;
        void var1_1;
        Integer n = this.failures.get(userId);
        int count = RangesKt.coerceAtMost((int)((n != null ? n : 0) + 1), (int)5);
        this.failures.put(userId, count);
        this.nextAttempt.put((int)var1_1, (long)(var2_2 + WatchProgressDeliveryKt.progressRetryDelayMillis(count)));
    }
}

