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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b)\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0004\b\u0011\u0010\u0012J\t\u0010$\u001a\u00020\u0003H\u00c6\u0003J\t\u0010%\u001a\u00020\u0003H\u00c6\u0003J\t\u0010&\u001a\u00020\u0003H\u00c6\u0003J\t\u0010'\u001a\u00020\u0007H\u00c6\u0003J\t\u0010(\u001a\u00020\u0007H\u00c6\u0003J\t\u0010)\u001a\u00020\nH\u00c6\u0003J\t\u0010*\u001a\u00020\fH\u00c6\u0003J\t\u0010+\u001a\u00020\fH\u00c6\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\fH\u00c6\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\fH\u00c6\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\"J\u0082\u0001\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u00100J\u0014\u00101\u001a\u00020\n2\b\u00102\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u00103\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u00104\u001a\u00020\fH\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\r\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\f\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"\u00ca\u0001\f\b6\u0012\b\b7\u0012\u0004\b\u0003\u0010\u0002\u00a8\u00065"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/SelectKeepWatchingWithAnime;", "", "episode_id", "", "anime_id", "episode_number", "position_ms", "", "duration_ms", "completed", "", "updated_at", "", "anime_name", "anime_poster", "anime_banner", "next_episode_number", "<init>", "(IIIJJZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getEpisode_id", "()I", "getAnime_id", "getEpisode_number", "getPosition_ms", "()J", "getDuration_ms", "getCompleted", "()Z", "getUpdated_at", "()Ljava/lang/String;", "getAnime_name", "getAnime_poster", "getAnime_banner", "getNext_episode_number", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(IIIJJZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/darkdeveloper/kawaiianimes/db/SelectKeepWatchingWithAnime;", "equals", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class SelectKeepWatchingWithAnime {
    private final int episode_id;
    private final int anime_id;
    private final int episode_number;
    private final long position_ms;
    private final long duration_ms;
    private final boolean completed;
    private final String updated_at;
    private final String anime_name;
    private final String anime_poster;
    private final String anime_banner;
    private final Integer next_episode_number;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public SelectKeepWatchingWithAnime(int episode_id, int anime_id, int episode_number, long position_ms, long duration_ms, boolean completed, String updated_at, String anime_name, String anime_poster, String anime_banner, Integer next_episode_number) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)updated_at, (String)"updated_at");
        Intrinsics.checkNotNullParameter((Object)anime_name, (String)"anime_name");
        this.episode_id = var1_1;
        this.anime_id = var2_2;
        this.episode_number = var3_3;
        this.position_ms = position_ms;
        this.duration_ms = duration_ms;
        this.completed = completed;
        this.updated_at = updated_at;
        this.anime_name = anime_name;
        this.anime_poster = anime_poster;
        this.anime_banner = anime_banner;
        this.next_episode_number = next_episode_number;
    }

    public final int getEpisode_id() {
        return this.episode_id;
    }

    public final int getAnime_id() {
        return this.anime_id;
    }

    public final int getEpisode_number() {
        return this.episode_number;
    }

    public final long getPosition_ms() {
        return this.position_ms;
    }

    public final long getDuration_ms() {
        return this.duration_ms;
    }

    public final boolean getCompleted() {
        return this.completed;
    }

    public final String getUpdated_at() {
        return this.updated_at;
    }

    public final String getAnime_name() {
        return this.anime_name;
    }

    public final String getAnime_poster() {
        return this.anime_poster;
    }

    public final String getAnime_banner() {
        return this.anime_banner;
    }

    public final Integer getNext_episode_number() {
        return this.next_episode_number;
    }

    private int component1() {
        return this.episode_id;
    }

    private int component2() {
        return this.anime_id;
    }

    private int component3() {
        return this.episode_number;
    }

    private long component4() {
        return this.position_ms;
    }

    private long component5() {
        return this.duration_ms;
    }

    private boolean component6() {
        return this.completed;
    }

    private String component7() {
        return this.updated_at;
    }

    private String component8() {
        return this.anime_name;
    }

    private String component9() {
        return this.anime_poster;
    }

    private String component10() {
        return this.anime_banner;
    }

    private Integer component11() {
        return this.next_episode_number;
    }

    /*
     * WARNING - void declaration
     */
    private static SelectKeepWatchingWithAnime copy(int episode_id, int anime_id, int episode_number, long position_ms, long duration_ms, boolean completed, String updated_at, String anime_name, String anime_poster, String anime_banner, Integer next_episode_number) {
        void var3_3;
        void var2_2;
        void var1_1;
        int n;
        Intrinsics.checkNotNullParameter((Object)updated_at, (String)"updated_at");
        Intrinsics.checkNotNullParameter((Object)anime_name, (String)"anime_name");
        return new SelectKeepWatchingWithAnime(n, (int)var1_1, (int)var2_2, (long)var3_3, duration_ms, completed, updated_at, anime_name, anime_poster, anime_banner, next_episode_number);
    }

    private static /* synthetic */ SelectKeepWatchingWithAnime copy$default$29d371be(SelectKeepWatchingWithAnime selectKeepWatchingWithAnime2, int n, int n2, int n3, long l, long l2, boolean bl, String string2, String string3, String string4, String string5, Integer n4, int n5) {
        if ((n5 & 1) != 0) {
            n = selectKeepWatchingWithAnime2.episode_id;
        }
        if ((n5 & 2) != 0) {
            n2 = selectKeepWatchingWithAnime2.anime_id;
        }
        if ((n5 & 4) != 0) {
            n3 = selectKeepWatchingWithAnime2.episode_number;
        }
        if ((n5 & 8) != 0) {
            l = selectKeepWatchingWithAnime2.position_ms;
        }
        if ((n5 & 0x10) != 0) {
            l2 = selectKeepWatchingWithAnime2.duration_ms;
        }
        if ((n5 & 0x20) != 0) {
            bl = selectKeepWatchingWithAnime2.completed;
        }
        if ((n5 & 0x40) != 0) {
            string2 = selectKeepWatchingWithAnime2.updated_at;
        }
        if ((n5 & 0x80) != 0) {
            string3 = selectKeepWatchingWithAnime2.anime_name;
        }
        if ((n5 & 0x100) != 0) {
            string4 = selectKeepWatchingWithAnime2.anime_poster;
        }
        if ((n5 & 0x200) != 0) {
            string5 = selectKeepWatchingWithAnime2.anime_banner;
        }
        if ((n5 & 0x400) != 0) {
            n4 = selectKeepWatchingWithAnime2.next_episode_number;
        }
        int n6 = n;
        int n7 = n2;
        int n8 = n3;
        Integer n9 = n4;
        String string6 = string5;
        String string7 = string4;
        String string8 = string3;
        String string9 = string2;
        n3 = bl ? 1 : 0;
        long l3 = l2;
        long l4 = l;
        n2 = n8;
        n = n7;
        int n10 = n6;
        Intrinsics.checkNotNullParameter((Object)string9, (String)"updated_at");
        Intrinsics.checkNotNullParameter((Object)string8, (String)"anime_name");
        return new SelectKeepWatchingWithAnime(n10, n, n2, l4, l3, n3 != 0, string9, string8, string7, string6, n9);
    }

    public final String toString() {
        return "SelectKeepWatchingWithAnime(episode_id=" + this.episode_id + ", anime_id=" + this.anime_id + ", episode_number=" + this.episode_number + ", position_ms=" + this.position_ms + ", duration_ms=" + this.duration_ms + ", completed=" + this.completed + ", updated_at=" + this.updated_at + ", anime_name=" + this.anime_name + ", anime_poster=" + this.anime_poster + ", anime_banner=" + this.anime_banner + ", next_episode_number=" + this.next_episode_number + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.episode_id);
        n = n * 31 + Integer.hashCode(this.anime_id);
        n = n * 31 + Integer.hashCode(this.episode_number);
        n = n * 31 + Long.hashCode(this.position_ms);
        n = n * 31 + Long.hashCode(this.duration_ms);
        n = n * 31 + Boolean.hashCode(this.completed);
        n = n * 31 + this.updated_at.hashCode();
        n = n * 31 + this.anime_name.hashCode();
        n = n * 31 + (this.anime_poster == null ? 0 : this.anime_poster.hashCode());
        n = n * 31 + (this.anime_banner == null ? 0 : this.anime_banner.hashCode());
        n = n * 31 + (this.next_episode_number == null ? 0 : ((Object)this.next_episode_number).hashCode());
        return n;
    }

    public final boolean equals(Object other) {
        SelectKeepWatchingWithAnime selectKeepWatchingWithAnime2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectKeepWatchingWithAnime)) {
            return false;
        }
        selectKeepWatchingWithAnime2 = selectKeepWatchingWithAnime2;
        if (this.episode_id != selectKeepWatchingWithAnime2.episode_id) {
            return false;
        }
        if (this.anime_id != selectKeepWatchingWithAnime2.anime_id) {
            return false;
        }
        if (this.episode_number != selectKeepWatchingWithAnime2.episode_number) {
            return false;
        }
        if (this.position_ms != selectKeepWatchingWithAnime2.position_ms) {
            return false;
        }
        if (this.duration_ms != selectKeepWatchingWithAnime2.duration_ms) {
            return false;
        }
        if (this.completed != selectKeepWatchingWithAnime2.completed) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.updated_at, (Object)selectKeepWatchingWithAnime2.updated_at)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.anime_name, (Object)selectKeepWatchingWithAnime2.anime_name)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.anime_poster, (Object)selectKeepWatchingWithAnime2.anime_poster)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.anime_banner, (Object)selectKeepWatchingWithAnime2.anime_banner)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.next_episode_number, (Object)selectKeepWatchingWithAnime2.next_episode_number);
    }
}

