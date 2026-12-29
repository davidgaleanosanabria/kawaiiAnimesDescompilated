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
import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J5\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019H\u00d6\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r\u00ca\u0001\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u001b"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/model/EpisodeWithAnime;", "", "episode", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "animeName", "", "animePoster", "animeBanner", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEpisode", "()Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "getAnimeName", "()Ljava/lang/String;", "getAnimePoster", "getAnimeBanner", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class EpisodeWithAnime {
    private final Episode episode;
    private final String animeName;
    private final String animePoster;
    private final String animeBanner;
    @JvmField
    public static final int $stable;

    /*
     * WARNING - void declaration
     */
    public EpisodeWithAnime(Episode episode, String animeName, String animePoster, String animeBanner) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)episode, (String)"episode");
        Intrinsics.checkNotNullParameter((Object)animeName, (String)"animeName");
        this.episode = var1_1;
        this.animeName = var2_2;
        this.animePoster = var3_3;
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

    /*
     * WARNING - void declaration
     */
    private static EpisodeWithAnime copy(Episode episode, String animeName, String animePoster, String animeBanner) {
        void var3_3;
        void var2_2;
        void var1_1;
        Episode episode2;
        Intrinsics.checkNotNullParameter((Object)episode, (String)"episode");
        Intrinsics.checkNotNullParameter((Object)animeName, (String)"animeName");
        return new EpisodeWithAnime(episode2, (String)var1_1, (String)var2_2, (String)var3_3);
    }

    private static /* synthetic */ EpisodeWithAnime copy$default$663838f0(EpisodeWithAnime object, Episode object2, String string2, String string3, String string4, int n) {
        if ((n & 1) != 0) {
            object2 = ((EpisodeWithAnime)object).episode;
        }
        if ((n & 2) != 0) {
            string2 = ((EpisodeWithAnime)object).animeName;
        }
        if ((n & 4) != 0) {
            string3 = ((EpisodeWithAnime)object).animePoster;
        }
        if ((n & 8) != 0) {
            string4 = ((EpisodeWithAnime)object).animeBanner;
        }
        Episode episode = object2;
        String string5 = string2;
        String string6 = string3;
        string3 = string4;
        string2 = string6;
        object2 = string5;
        object = episode;
        Intrinsics.checkNotNullParameter((Object)episode, (String)"episode");
        Intrinsics.checkNotNullParameter((Object)object2, (String)"animeName");
        return new EpisodeWithAnime((Episode)object, (String)object2, string2, string3);
    }

    public final String toString() {
        return "EpisodeWithAnime(episode=" + this.episode + ", animeName=" + this.animeName + ", animePoster=" + this.animePoster + ", animeBanner=" + this.animeBanner + ")";
    }

    public final int hashCode() {
        int n = this.episode.hashCode();
        n = n * 31 + this.animeName.hashCode();
        n = n * 31 + (this.animePoster == null ? 0 : this.animePoster.hashCode());
        n = n * 31 + (this.animeBanner == null ? 0 : this.animeBanner.hashCode());
        return n;
    }

    public final boolean equals(Object other) {
        EpisodeWithAnime episodeWithAnime;
        if (this == other) {
            return true;
        }
        if (!(other instanceof EpisodeWithAnime)) {
            return false;
        }
        episodeWithAnime = episodeWithAnime;
        if (!Intrinsics.areEqual((Object)this.episode, (Object)episodeWithAnime.episode)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.animeName, (Object)episodeWithAnime.animeName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.animePoster, (Object)episodeWithAnime.animePoster)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.animeBanner, (Object)episodeWithAnime.animeBanner);
    }
}

