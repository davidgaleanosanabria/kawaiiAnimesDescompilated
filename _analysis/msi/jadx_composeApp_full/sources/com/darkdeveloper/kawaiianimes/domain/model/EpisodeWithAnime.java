package com.darkdeveloper.kawaiianimes.domain.model;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Episode.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/model/EpisodeWithAnime.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rÊ\u0001\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001b"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/model/EpisodeWithAnime;", "", "episode", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "animeName", "", "animePoster", "animeBanner", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEpisode", "()Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "getAnimeName", "()Ljava/lang/String;", "getAnimePoster", "getAnimeBanner", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class EpisodeWithAnime {
    private final Episode episode;
    private final String animeName;
    private final String animePoster;
    private final String animeBanner;

    @JvmField
    public static final int $stable = 0;

    private Episode component1() {
        return this.episode;
    }

    private String component2() {
        return this.animeName;
    }

    private String component3() {
        return this.animePoster;
    }

    private String component4() {
        return this.animeBanner;
    }

    private static EpisodeWithAnime copy(Episode episode, String animeName, String animePoster, String animeBanner) {
        Intrinsics.checkNotNullParameter(episode, "episode");
        Intrinsics.checkNotNullParameter(animeName, "animeName");
        return new EpisodeWithAnime(episode, animeName, animePoster, animeBanner);
    }

    public final String toString() {
        return "EpisodeWithAnime(episode=" + this.episode + ", animeName=" + this.animeName + ", animePoster=" + this.animePoster + ", animeBanner=" + this.animeBanner + ")";
    }

    public final int hashCode() {
        return (((((this.episode.hashCode() * 31) + this.animeName.hashCode()) * 31) + (this.animePoster == null ? 0 : this.animePoster.hashCode())) * 31) + (this.animeBanner == null ? 0 : this.animeBanner.hashCode());
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EpisodeWithAnime)) {
            return false;
        }
        EpisodeWithAnime episodeWithAnime = (EpisodeWithAnime) other;
        return Intrinsics.areEqual(this.episode, episodeWithAnime.episode) && Intrinsics.areEqual(this.animeName, episodeWithAnime.animeName) && Intrinsics.areEqual(this.animePoster, episodeWithAnime.animePoster) && Intrinsics.areEqual(this.animeBanner, episodeWithAnime.animeBanner);
    }

    public EpisodeWithAnime(Episode episode, String animeName, String animePoster, String animeBanner) {
        Intrinsics.checkNotNullParameter(episode, "episode");
        Intrinsics.checkNotNullParameter(animeName, "animeName");
        this.episode = episode;
        this.animeName = animeName;
        this.animePoster = animePoster;
        this.animeBanner = animeBanner;
    }

    public final Episode getEpisode() {
        return this.episode;
    }

    public final String getAnimeName() {
        return this.animeName;
    }

    public final String getAnimePoster() {
        return this.animePoster;
    }

    public final String getAnimeBanner() {
        return this.animeBanner;
    }

    private static /* synthetic */ EpisodeWithAnime copy$default$663838f0(EpisodeWithAnime episodeWithAnime, Episode episode, String str, String str2, String str3, int i) {
        if ((i & 1) != 0) {
            episode = episodeWithAnime.episode;
        }
        if ((i & 2) != 0) {
            str = episodeWithAnime.animeName;
        }
        if ((i & 4) != 0) {
            str2 = episodeWithAnime.animePoster;
        }
        if ((i & 8) != 0) {
            str3 = episodeWithAnime.animeBanner;
        }
        Episode episode2 = episode;
        String str4 = str;
        Intrinsics.checkNotNullParameter(episode2, "episode");
        Intrinsics.checkNotNullParameter(str4, "animeName");
        return new EpisodeWithAnime(episode2, str4, str2, str3);
    }
}
