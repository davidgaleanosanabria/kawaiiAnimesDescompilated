package com.darkdeveloper.kawaiianimes.data.cache;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

/* JADX INFO: compiled from: AppCacheManager.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cache/CacheUsage.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\n\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\bÊ\u0001\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0016"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/cache/CacheUsage;", "", "episodeBytes", "", "appBytes", "<init>", "(JJ)V", "getEpisodeBytes", "()J", "getAppBytes", "totalBytes", "getTotalBytes", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class CacheUsage {
    private final long episodeBytes;
    private final long appBytes;

    @JvmField
    public static final int $stable = 0;

    private long component1() {
        return this.episodeBytes;
    }

    private long component2() {
        return this.appBytes;
    }

    private static CacheUsage copy(long episodeBytes, long appBytes) {
        return new CacheUsage(episodeBytes, appBytes);
    }

    public final String toString() {
        long j = this.episodeBytes;
        long j2 = this.appBytes;
        return "CacheUsage(episodeBytes=" + j + ", appBytes=" + j + ")";
    }

    public final int hashCode() {
        return (Long.hashCode(this.episodeBytes) * 31) + Long.hashCode(this.appBytes);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CacheUsage)) {
            return false;
        }
        CacheUsage cacheUsage = (CacheUsage) other;
        return this.episodeBytes == cacheUsage.episodeBytes && this.appBytes == cacheUsage.appBytes;
    }

    public CacheUsage() {
        this(0L, 0L, 3);
    }

    public CacheUsage(long episodeBytes, long appBytes) {
        this.episodeBytes = episodeBytes;
        this.appBytes = appBytes;
    }

    private /* synthetic */ CacheUsage(long j, long j2, int i) {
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

    private static /* synthetic */ CacheUsage copy$default$72bc9216(CacheUsage cacheUsage, long j, long j2, int i) {
        if ((i & 1) != 0) {
            j = cacheUsage.episodeBytes;
        }
        if ((i & 2) != 0) {
            j2 = cacheUsage.appBytes;
        }
        return new CacheUsage(j, j2);
    }
}
