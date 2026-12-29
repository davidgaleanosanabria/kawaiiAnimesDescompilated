/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.db;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u000bH\u00c6\u0003JS\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000bH\u00c6\u0001J\u0014\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010#\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010$\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017\u00ca\u0001\f\b&\u0012\b\b'\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006%"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/SelectWatchLaterWithAnime;", "", "anime_id", "", "anime_name", "", "anime_name_alternative", "anime_poster", "updated_at", "anime_type", "episode_count", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getAnime_id", "()I", "getAnime_name", "()Ljava/lang/String;", "getAnime_name_alternative", "getAnime_poster", "getUpdated_at", "getAnime_type", "getEpisode_count", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class SelectWatchLaterWithAnime {
    private final int anime_id;
    private final String anime_name;
    private final String anime_name_alternative;
    private final String anime_poster;
    private final String updated_at;
    private final String anime_type;
    private final long episode_count;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public SelectWatchLaterWithAnime(int anime_id, String anime_name, String anime_name_alternative, String anime_poster, String updated_at, String anime_type, long episode_count) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)anime_name, (String)"anime_name");
        Intrinsics.checkNotNullParameter((Object)updated_at, (String)"updated_at");
        Intrinsics.checkNotNullParameter((Object)anime_type, (String)"anime_type");
        this.anime_id = var1_1;
        this.anime_name = var2_2;
        this.anime_name_alternative = var3_3;
        this.anime_poster = anime_poster;
        this.updated_at = updated_at;
        this.anime_type = anime_type;
        this.episode_count = episode_count;
    }

    public final int getAnime_id() {
        return this.anime_id;
    }

    public final String getAnime_name() {
        return this.anime_name;
    }

    public final String getAnime_name_alternative() {
        return this.anime_name_alternative;
    }

    public final String getAnime_poster() {
        return this.anime_poster;
    }

    public final String getUpdated_at() {
        return this.updated_at;
    }

    public final String getAnime_type() {
        return this.anime_type;
    }

    public final long getEpisode_count() {
        return this.episode_count;
    }

    private int component1() {
        return this.anime_id;
    }

    private String component2() {
        return this.anime_name;
    }

    private String component3() {
        return this.anime_name_alternative;
    }

    private String component4() {
        return this.anime_poster;
    }

    private String component5() {
        return this.updated_at;
    }

    private String component6() {
        return this.anime_type;
    }

    private long component7() {
        return this.episode_count;
    }

    /*
     * WARNING - void declaration
     */
    private static SelectWatchLaterWithAnime copy(int anime_id, String anime_name, String anime_name_alternative, String anime_poster, String updated_at, String anime_type, long episode_count) {
        void var3_3;
        void var2_2;
        void var1_1;
        int n;
        Intrinsics.checkNotNullParameter((Object)anime_name, (String)"anime_name");
        Intrinsics.checkNotNullParameter((Object)updated_at, (String)"updated_at");
        Intrinsics.checkNotNullParameter((Object)anime_type, (String)"anime_type");
        return new SelectWatchLaterWithAnime(n, (String)var1_1, (String)var2_2, (String)var3_3, updated_at, anime_type, episode_count);
    }

    private static /* synthetic */ SelectWatchLaterWithAnime copy$default$36da478b(SelectWatchLaterWithAnime selectWatchLaterWithAnime2, int n, String string2, String string3, String string4, String string5, String string6, long l, int n2) {
        if ((n2 & 1) != 0) {
            n = selectWatchLaterWithAnime2.anime_id;
        }
        if ((n2 & 2) != 0) {
            string2 = selectWatchLaterWithAnime2.anime_name;
        }
        if ((n2 & 4) != 0) {
            string3 = selectWatchLaterWithAnime2.anime_name_alternative;
        }
        if ((n2 & 8) != 0) {
            string4 = selectWatchLaterWithAnime2.anime_poster;
        }
        if ((n2 & 0x10) != 0) {
            string5 = selectWatchLaterWithAnime2.updated_at;
        }
        if ((n2 & 0x20) != 0) {
            string6 = selectWatchLaterWithAnime2.anime_type;
        }
        if ((n2 & 0x40) != 0) {
            l = selectWatchLaterWithAnime2.episode_count;
        }
        String string7 = string2;
        String string8 = string3;
        String string9 = string4;
        String string10 = string5;
        long l2 = l;
        string5 = string6;
        string4 = string10;
        string3 = string9;
        string2 = string8;
        String string11 = string7;
        int n3 = n;
        Intrinsics.checkNotNullParameter((Object)string11, (String)"anime_name");
        Intrinsics.checkNotNullParameter((Object)string4, (String)"updated_at");
        Intrinsics.checkNotNullParameter((Object)string5, (String)"anime_type");
        return new SelectWatchLaterWithAnime(n3, string11, string2, string3, string4, string5, l2);
    }

    public final String toString() {
        return "SelectWatchLaterWithAnime(anime_id=" + this.anime_id + ", anime_name=" + this.anime_name + ", anime_name_alternative=" + this.anime_name_alternative + ", anime_poster=" + this.anime_poster + ", updated_at=" + this.updated_at + ", anime_type=" + this.anime_type + ", episode_count=" + this.episode_count + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.anime_id);
        n = n * 31 + this.anime_name.hashCode();
        n = n * 31 + (this.anime_name_alternative == null ? 0 : this.anime_name_alternative.hashCode());
        n = n * 31 + (this.anime_poster == null ? 0 : this.anime_poster.hashCode());
        n = n * 31 + this.updated_at.hashCode();
        n = n * 31 + this.anime_type.hashCode();
        n = n * 31 + Long.hashCode(this.episode_count);
        return n;
    }

    public final boolean equals(Object other) {
        SelectWatchLaterWithAnime selectWatchLaterWithAnime2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectWatchLaterWithAnime)) {
            return false;
        }
        selectWatchLaterWithAnime2 = selectWatchLaterWithAnime2;
        if (this.anime_id != selectWatchLaterWithAnime2.anime_id) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.anime_name, (Object)selectWatchLaterWithAnime2.anime_name)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.anime_name_alternative, (Object)selectWatchLaterWithAnime2.anime_name_alternative)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.anime_poster, (Object)selectWatchLaterWithAnime2.anime_poster)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.updated_at, (Object)selectWatchLaterWithAnime2.updated_at)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.anime_type, (Object)selectWatchLaterWithAnime2.anime_type)) {
            return false;
        }
        return this.episode_count == selectWatchLaterWithAnime2.episode_count;
    }
}

