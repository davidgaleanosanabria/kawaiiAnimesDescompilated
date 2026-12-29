package com.darkdeveloper.kawaiianimes.ui.anime.episodes;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

/* JADX INFO: compiled from: EpisodeBrowserLogic.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeRange.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\rHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fÊ\u0001\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0019"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeRange;", "", "index", "", "first", "last", "<init>", "(III)V", "getIndex", "()I", "getFirst", "getLast", "label", "", "getLabel", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class EpisodeRange {
    private final int index;
    private final int first;
    private final int last;

    @JvmField
    private static int $stable;

    private int component1() {
        return this.index;
    }

    private int component2() {
        return this.first;
    }

    private int component3() {
        return this.last;
    }

    private static EpisodeRange copy(int index, int first, int last) {
        return new EpisodeRange(index, first, last);
    }

    public final String toString() {
        return "EpisodeRange(index=" + this.index + ", first=" + this.first + ", last=" + this.last + ")";
    }

    public final int hashCode() {
        return (((Integer.hashCode(this.index) * 31) + Integer.hashCode(this.first)) * 31) + Integer.hashCode(this.last);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EpisodeRange)) {
            return false;
        }
        EpisodeRange episodeRange = (EpisodeRange) other;
        return this.index == episodeRange.index && this.first == episodeRange.first && this.last == episodeRange.last;
    }

    public EpisodeRange(int index, int first, int last) {
        this.index = index;
        this.first = first;
        this.last = last;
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
        return this.first == this.last ? String.valueOf(this.first) : this.first + "–" + this.last;
    }

    private static /* synthetic */ EpisodeRange copy$default$7baaa365(EpisodeRange episodeRange, int i, int i2, int i3, int i4) {
        if ((i4 & 1) != 0) {
            i = episodeRange.index;
        }
        if ((i4 & 2) != 0) {
            i2 = episodeRange.first;
        }
        if ((i4 & 4) != 0) {
            i3 = episodeRange.last;
        }
        return new EpisodeRange(i, i2, i3);
    }
}
