package com.darkdeveloper.kawaiianimes.data.repository;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: WatchProgressDelivery.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/ProgressRetryGate.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\bJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\bJ\u0016\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\bR\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0010"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/repository/ProgressRetryGate;", "", "<init>", "()V", "failures", "", "", "nextAttempt", "", "tryStart", "", "userId", "nowMs", "succeeded", "", "failed", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class ProgressRetryGate {
    private final Map<Integer, Integer> failures = new LinkedHashMap();
    private final Map<Integer, Long> nextAttempt = new LinkedHashMap();

    @JvmField
    private static int $stable;

    public final boolean tryStart(int userId, long nowMs) {
        Long l = this.nextAttempt.get(Integer.valueOf(userId));
        if (nowMs < (l != null ? l.longValue() : 0L)) {
            return false;
        }
        this.nextAttempt.put(Integer.valueOf(userId), Long.valueOf(nowMs + 30000));
        return true;
    }

    public final void succeeded(int userId, long nowMs) {
        this.failures.remove(Integer.valueOf(userId));
        this.nextAttempt.put(Integer.valueOf(userId), Long.valueOf(nowMs + 30000));
    }

    public final void failed(int userId, long nowMs) {
        Integer num = this.failures.get(Integer.valueOf(userId));
        int count = RangesKt.coerceAtMost((num != null ? num.intValue() : 0) + 1, 5);
        this.failures.put(Integer.valueOf(userId), Integer.valueOf(count));
        this.nextAttempt.put(Integer.valueOf(userId), Long.valueOf(nowMs + WatchProgressDeliveryKt.progressRetryDelayMillis(count)));
    }
}
