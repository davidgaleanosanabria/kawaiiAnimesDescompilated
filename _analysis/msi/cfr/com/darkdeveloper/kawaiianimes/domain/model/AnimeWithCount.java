/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.domain.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0005H\u00d6\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00ca\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u0015"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeWithCount;", "", "anime", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "episodeCount", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;I)V", "getAnime", "()Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "getEpisodeCount", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class AnimeWithCount {
    private final Anime anime;
    private final int episodeCount;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public AnimeWithCount(Anime anime, int episodeCount) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)anime, (String)"anime");
        this.anime = var1_1;
        this.episodeCount = var2_2;
    }

    public final Anime getAnime() {
        return this.anime;
    }

    public final int getEpisodeCount() {
        return this.episodeCount;
    }

    private Anime component1() {
        return this.anime;
    }

    private int component2() {
        return this.episodeCount;
    }

    /*
     * WARNING - void declaration
     */
    private static AnimeWithCount copy(Anime anime, int episodeCount) {
        void var1_1;
        Anime anime2;
        Intrinsics.checkNotNullParameter((Object)anime, (String)"anime");
        return new AnimeWithCount(anime2, (int)var1_1);
    }

    private static /* synthetic */ AnimeWithCount copy$default$8251d48(AnimeWithCount object, Anime anime, int n, int n2) {
        if ((n2 & 1) != 0) {
            anime = ((AnimeWithCount)object).anime;
        }
        if ((n2 & 2) != 0) {
            n = ((AnimeWithCount)object).episodeCount;
        }
        int n3 = n;
        object = anime;
        Intrinsics.checkNotNullParameter((Object)object, (String)"anime");
        return new AnimeWithCount((Anime)object, n3);
    }

    public final String toString() {
        return "AnimeWithCount(anime=" + this.anime + ", episodeCount=" + this.episodeCount + ")";
    }

    public final int hashCode() {
        int n = this.anime.hashCode();
        n = n * 31 + Integer.hashCode(this.episodeCount);
        return n;
    }

    public final boolean equals(Object other) {
        AnimeWithCount animeWithCount;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnimeWithCount)) {
            return false;
        }
        animeWithCount = animeWithCount;
        if (!Intrinsics.areEqual((Object)this.anime, (Object)animeWithCount.anime)) {
            return false;
        }
        return this.episodeCount == animeWithCount.episodeCount;
    }
}

