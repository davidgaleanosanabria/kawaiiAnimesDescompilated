package com.darkdeveloper.kawaiianimes.domain.model;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnimeWithCount.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/model/AnimeWithCount.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0015"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeWithCount;", "", "anime", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "episodeCount", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;I)V", "getAnime", "()Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "getEpisodeCount", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class AnimeWithCount {
    private final Anime anime;
    private final int episodeCount;

    @JvmField
    private static int $stable;

    private Anime component1() {
        return this.anime;
    }

    private int component2() {
        return this.episodeCount;
    }

    private static AnimeWithCount copy(Anime anime, int episodeCount) {
        Intrinsics.checkNotNullParameter(anime, "anime");
        return new AnimeWithCount(anime, episodeCount);
    }

    public final String toString() {
        return "AnimeWithCount(anime=" + this.anime + ", episodeCount=" + this.episodeCount + ")";
    }

    public final int hashCode() {
        return (this.anime.hashCode() * 31) + Integer.hashCode(this.episodeCount);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnimeWithCount)) {
            return false;
        }
        AnimeWithCount animeWithCount = (AnimeWithCount) other;
        return Intrinsics.areEqual(this.anime, animeWithCount.anime) && this.episodeCount == animeWithCount.episodeCount;
    }

    static {
        int i = Anime.$stable;
    }

    public AnimeWithCount(Anime anime, int episodeCount) {
        Intrinsics.checkNotNullParameter(anime, "anime");
        this.anime = anime;
        this.episodeCount = episodeCount;
    }

    public final Anime getAnime() {
        return this.anime;
    }

    public final int getEpisodeCount() {
        return this.episodeCount;
    }

    private static /* synthetic */ AnimeWithCount copy$default$8251d48(AnimeWithCount animeWithCount, Anime anime, int i, int i2) {
        if ((i2 & 1) != 0) {
            anime = animeWithCount.anime;
        }
        if ((i2 & 2) != 0) {
            i = animeWithCount.episodeCount;
        }
        Anime anime2 = anime;
        Intrinsics.checkNotNullParameter(anime2, "anime");
        return new AnimeWithCount(anime2, i);
    }
}
