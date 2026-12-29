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
import com.darkdeveloper.kawaiianimes.domain.model.AppSettings;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013H\u00d6\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\n\u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\b\u000b\u0010\b\u00ca\u0001\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/cache/CacheBudget;", "", "videoBytes", "", "imageBytes", "<init>", "(JJ)V", "getVideoBytes", "()J", "getImageBytes", "totalBytes", "getTotalBytes", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class CacheBudget {
    public static final Companion Companion = new Companion(0);
    private final long videoBytes;
    private final long imageBytes;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public CacheBudget(long videoBytes, long imageBytes) {
        void var3_2;
        void var1_1;
        this.videoBytes = var1_1;
        this.imageBytes = var3_2;
    }

    public final long getVideoBytes() {
        return this.videoBytes;
    }

    public final long getImageBytes() {
        return this.imageBytes;
    }

    private long getTotalBytes() {
        return this.videoBytes + this.imageBytes;
    }

    private long component1() {
        return this.videoBytes;
    }

    private long component2() {
        return this.imageBytes;
    }

    /*
     * WARNING - void declaration
     */
    private static CacheBudget copy(long videoBytes, long imageBytes) {
        void var2_1;
        long l;
        return new CacheBudget(l, (long)var2_1);
    }

    private static /* synthetic */ CacheBudget copy$default$3078dedc(CacheBudget cacheBudget, long l, long l2, int n) {
        if ((n & 1) != 0) {
            l = cacheBudget.videoBytes;
        }
        if ((n & 2) != 0) {
            l2 = cacheBudget.imageBytes;
        }
        long l3 = l2;
        long l4 = l;
        return new CacheBudget(l4, l3);
    }

    public final String toString() {
        return "CacheBudget(videoBytes=" + this.videoBytes + ", imageBytes=" + this.imageBytes + ")";
    }

    public final int hashCode() {
        int n = Long.hashCode(this.videoBytes);
        n = n * 31 + Long.hashCode(this.imageBytes);
        return n;
    }

    public final boolean equals(Object other) {
        CacheBudget cacheBudget;
        if (this == other) {
            return true;
        }
        if (!(other instanceof CacheBudget)) {
            return false;
        }
        cacheBudget = cacheBudget;
        if (this.videoBytes != cacheBudget.videoBytes) {
            return false;
        }
        return this.imageBytes == cacheBudget.imageBytes;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007\u00a8\u0006\b"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/cache/CacheBudget$Companion;", "", "<init>", "()V", "fromMb", "Lcom/darkdeveloper/kawaiianimes/data/cache/CacheBudget;", "sizeMb", "", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        /*
         * WARNING - void declaration
         */
        public static CacheBudget fromMb(int sizeMb) {
            void var3_3;
            void var1_2;
            int n;
            if (!AppSettings.Companion.getCACHE_OPTIONS_MB().contains(sizeMb)) {
                String string2 = "Failed requirement.";
                throw new IllegalArgumentException(string2.toString());
            }
            long total = (long)n << 10 << 10;
            long images = total / 5L;
            return new CacheBudget((long)(var1_2 - images), (long)var3_3);
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

