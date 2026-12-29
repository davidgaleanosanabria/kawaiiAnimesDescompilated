package com.darkdeveloper.kawaiianimes.data.cache;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.AppSettings;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

/* JADX INFO: compiled from: AppCacheManager.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cache/CacheBudget.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\n\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\bÊ\u0001\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/cache/CacheBudget;", "", "videoBytes", "", "imageBytes", "<init>", "(JJ)V", "getVideoBytes", "()J", "getImageBytes", "totalBytes", "getTotalBytes", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class CacheBudget {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private final long videoBytes;
    private final long imageBytes;

    @JvmField
    private static int $stable;

    private long component1() {
        return this.videoBytes;
    }

    private long component2() {
        return this.imageBytes;
    }

    private static CacheBudget copy(long videoBytes, long imageBytes) {
        return new CacheBudget(videoBytes, imageBytes);
    }

    public final String toString() {
        long j = this.videoBytes;
        long j2 = this.imageBytes;
        return "CacheBudget(videoBytes=" + j + ", imageBytes=" + j + ")";
    }

    public final int hashCode() {
        return (Long.hashCode(this.videoBytes) * 31) + Long.hashCode(this.imageBytes);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CacheBudget)) {
            return false;
        }
        CacheBudget cacheBudget = (CacheBudget) other;
        return this.videoBytes == cacheBudget.videoBytes && this.imageBytes == cacheBudget.imageBytes;
    }

    public CacheBudget(long videoBytes, long imageBytes) {
        this.videoBytes = videoBytes;
        this.imageBytes = imageBytes;
    }

    public final long getVideoBytes() {
        return this.videoBytes;
    }

    public final long getImageBytes() {
        return this.imageBytes;
    }

    /* JADX INFO: compiled from: AppCacheManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cache/CacheBudget$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/cache/CacheBudget$Companion;", "", "<init>", "()V", "fromMb", "Lcom/darkdeveloper/kawaiianimes/data/cache/CacheBudget;", "sizeMb", "", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public static CacheBudget fromMb(int sizeMb) {
            AppSettings.Companion companion = AppSettings.INSTANCE;
            if (!AppSettings.Companion.getCACHE_OPTIONS_MB().contains(Integer.valueOf(sizeMb))) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            long total = (((long) sizeMb) << 10) << 10;
            long images = total / 5;
            return new CacheBudget(total - images, images);
        }
    }

    private long getTotalBytes() {
        return this.videoBytes + this.imageBytes;
    }

    private static /* synthetic */ CacheBudget copy$default$3078dedc(CacheBudget cacheBudget, long j, long j2, int i) {
        if ((i & 1) != 0) {
            j = cacheBudget.videoBytes;
        }
        if ((i & 2) != 0) {
            j2 = cacheBudget.imageBytes;
        }
        return new CacheBudget(j, j2);
    }
}
