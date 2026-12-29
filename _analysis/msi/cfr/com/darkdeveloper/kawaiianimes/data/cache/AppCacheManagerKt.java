/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.ranges.RangesKt
 */
package com.darkdeveloper.kawaiianimes.data.cache;

import kotlin.Metadata;
import kotlin.ranges.RangesKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u0016\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"cacheSizeLabel", "", "sizeMb", "", "cacheUsageLabel", "bytes", "", "KawaiiAnimesKMP:composeApp"})
public final class AppCacheManagerKt {
    public static final String cacheSizeLabel(int sizeMb) {
        int n;
        if (sizeMb == 1024) {
            return "1 GB";
        }
        return n + " MB";
    }

    public static final String cacheUsageLabel(long bytes) {
        long l;
        if (bytes < 0x100000L) {
            return RangesKt.coerceAtLeast((long)bytes, (long)0L) / 1024L + " KB";
        }
        long l2 = bytes - 0x40000000L;
        int cfr_ignored_1 = l2 == 0L ? 0 : (l2 < 0L ? -1 : 1);
        return l / 0x100000L + " MB";
    }
}

