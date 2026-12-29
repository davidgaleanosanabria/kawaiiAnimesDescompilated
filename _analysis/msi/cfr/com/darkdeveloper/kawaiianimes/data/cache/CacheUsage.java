/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 */
package com.darkdeveloper.kawaiianimes.data.cache;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013H\u00d6\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\n\u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\b\u000b\u0010\b\u00ca\u0001\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0016"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/cache/CacheUsage;", "", "episodeBytes", "", "appBytes", "<init>", "(JJ)V", "getEpisodeBytes", "()J", "getAppBytes", "totalBytes", "getTotalBytes", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class CacheUsage {
    private final long episodeBytes;
    private final long appBytes;
    @JvmField
    public static final int $stable;

    /*
     * WARNING - void declaration
     */
    public CacheUsage(long episodeBytes, long appBytes) {
        void var3_2;
        void var1_1;
        this.episodeBytes = var1_1;
        this.appBytes = var3_2;
    }

    private /* synthetic */ CacheUsage(long l, long l2, int n) {
        this(0L, 0L);
    }

    public final long getEpisodeBytes() {
        return this.episodeBytes;
    }

    public final long getAppBytes() {
        return this.appBytes;
    }

    public final long getTotalBytes() {
        return this.episodeBytes + this.appBytes;
    }

    private long component1() {
        return this.episodeBytes;
    }

    private long component2() {
        return this.appBytes;
    }

    /*
     * WARNING - void declaration
     */
    private static CacheUsage copy(long episodeBytes, long appBytes) {
        void var2_1;
        long l;
        return new CacheUsage(l, (long)var2_1);
    }

    private static /* synthetic */ CacheUsage copy$default$72bc9216(CacheUsage cacheUsage, long l, long l2, int n) {
        if ((n & 1) != 0) {
            l = cacheUsage.episodeBytes;
        }
        if ((n & 2) != 0) {
            l2 = cacheUsage.appBytes;
        }
        long l3 = l2;
        long l4 = l;
        return new CacheUsage(l4, l3);
    }

    public final String toString() {
        return "CacheUsage(episodeBytes=" + this.episodeBytes + ", appBytes=" + this.appBytes + ")";
    }

    public final int hashCode() {
        int n = Long.hashCode(this.episodeBytes);
        n = n * 31 + Long.hashCode(this.appBytes);
        return n;
    }

    public final boolean equals(Object other) {
        CacheUsage cacheUsage;
        if (this == other) {
            return true;
        }
        if (!(other instanceof CacheUsage)) {
            return false;
        }
        cacheUsage = cacheUsage;
        if (this.episodeBytes != cacheUsage.episodeBytes) {
            return false;
        }
        return this.appBytes == cacheUsage.appBytes;
    }

    public CacheUsage() {
        this(0L, 0L, 3);
    }
}

