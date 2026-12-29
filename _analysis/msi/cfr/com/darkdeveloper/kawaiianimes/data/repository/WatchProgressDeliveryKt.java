/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.ranges.RangesKt
 */
package com.darkdeveloper.kawaiianimes.data.repository;

import kotlin.Metadata;
import kotlin.ranges.RangesKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u001a\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"MAX_PROGRESS_UPLOAD_BATCH", "", "progressRetryDelayMillis", "", "failures", "KawaiiAnimesKMP:composeApp"})
public final class WatchProgressDeliveryKt {
    private static int MAX_PROGRESS_UPLOAD_BATCH = 3;

    public static final long progressRetryDelayMillis(int failures) {
        int n;
        return RangesKt.coerceAtMost((long)(30000L * (1L << RangesKt.coerceIn((int)(n - 1), (int)0, (int)4))), (long)300000L);
    }
}

