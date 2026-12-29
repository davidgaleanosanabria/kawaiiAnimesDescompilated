/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 */
package com.darkdeveloper.kawaiianimes.ui.anime.episodes;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u0018\u001a\u00020\rH\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\r8F\u00a2\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\u00ca\u0001\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0019"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeRange;", "", "index", "", "first", "last", "<init>", "(III)V", "getIndex", "()I", "getFirst", "getLast", "label", "", "getLabel", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class EpisodeRange {
    private final int index;
    private final int first;
    private final int last;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public EpisodeRange(int index, int first, int last) {
        void var3_3;
        void var2_2;
        void var1_1;
        this.index = var1_1;
        this.first = var2_2;
        this.last = var3_3;
    }

    public final int getIndex() {
        return this.index;
    }

    private int getFirst() {
        return this.first;
    }

    private int getLast() {
        return this.last;
    }

    private String getLabel() {
        if (this.first == this.last) {
            return String.valueOf(this.first);
        }
        return this.first + "\u2013" + this.last;
    }

    private int component1() {
        return this.index;
    }

    private int component2() {
        return this.first;
    }

    private int component3() {
        return this.last;
    }

    /*
     * WARNING - void declaration
     */
    private static EpisodeRange copy(int index, int first, int last) {
        void var2_2;
        void var1_1;
        int n;
        return new EpisodeRange(n, (int)var1_1, (int)var2_2);
    }

    private static /* synthetic */ EpisodeRange copy$default$7baaa365(EpisodeRange episodeRange, int n, int n2, int n3, int n4) {
        if ((n4 & 1) != 0) {
            n = episodeRange.index;
        }
        if ((n4 & 2) != 0) {
            n2 = episodeRange.first;
        }
        if ((n4 & 4) != 0) {
            n3 = episodeRange.last;
        }
        int n5 = n;
        int n6 = n2;
        n2 = n3;
        n = n6;
        int n7 = n5;
        return new EpisodeRange(n7, n, n2);
    }

    public final String toString() {
        return "EpisodeRange(index=" + this.index + ", first=" + this.first + ", last=" + this.last + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.index);
        n = n * 31 + Integer.hashCode(this.first);
        n = n * 31 + Integer.hashCode(this.last);
        return n;
    }

    public final boolean equals(Object other) {
        EpisodeRange episodeRange;
        if (this == other) {
            return true;
        }
        if (!(other instanceof EpisodeRange)) {
            return false;
        }
        episodeRange = episodeRange;
        if (this.index != episodeRange.index) {
            return false;
        }
        if (this.first != episodeRange.first) {
            return false;
        }
        return this.last == episodeRange.last;
    }
}

