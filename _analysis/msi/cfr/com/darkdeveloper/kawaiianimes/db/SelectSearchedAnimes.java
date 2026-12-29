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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r\u00ca\u0001\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u001a"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/SelectSearchedAnimes;", "", "anime_id", "", "visited_at", "", "name", "poster", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAnime_id", "()I", "getVisited_at", "()Ljava/lang/String;", "getName", "getPoster", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class SelectSearchedAnimes {
    private final int anime_id;
    private final String visited_at;
    private final String name;
    private final String poster;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public SelectSearchedAnimes(int anime_id, String visited_at, String name, String poster) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)visited_at, (String)"visited_at");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        this.anime_id = var1_1;
        this.visited_at = var2_2;
        this.name = var3_3;
        this.poster = poster;
    }

    public final int getAnime_id() {
        return this.anime_id;
    }

    public final String getVisited_at() {
        return this.visited_at;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPoster() {
        return this.poster;
    }

    private int component1() {
        return this.anime_id;
    }

    private String component2() {
        return this.visited_at;
    }

    private String component3() {
        return this.name;
    }

    private String component4() {
        return this.poster;
    }

    /*
     * WARNING - void declaration
     */
    private static SelectSearchedAnimes copy(int anime_id, String visited_at, String name, String poster) {
        void var3_3;
        void var2_2;
        void var1_1;
        int n;
        Intrinsics.checkNotNullParameter((Object)visited_at, (String)"visited_at");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        return new SelectSearchedAnimes(n, (String)var1_1, (String)var2_2, (String)var3_3);
    }

    private static /* synthetic */ SelectSearchedAnimes copy$default$6efa663d(SelectSearchedAnimes selectSearchedAnimes2, int n, String string2, String string3, String string4, int n2) {
        if ((n2 & 1) != 0) {
            n = selectSearchedAnimes2.anime_id;
        }
        if ((n2 & 2) != 0) {
            string2 = selectSearchedAnimes2.visited_at;
        }
        if ((n2 & 4) != 0) {
            string3 = selectSearchedAnimes2.name;
        }
        if ((n2 & 8) != 0) {
            string4 = selectSearchedAnimes2.poster;
        }
        String string5 = string2;
        String string6 = string3;
        string3 = string4;
        string2 = string6;
        String string7 = string5;
        int n3 = n;
        Intrinsics.checkNotNullParameter((Object)string7, (String)"visited_at");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"name");
        return new SelectSearchedAnimes(n3, string7, string2, string3);
    }

    public final String toString() {
        return "SelectSearchedAnimes(anime_id=" + this.anime_id + ", visited_at=" + this.visited_at + ", name=" + this.name + ", poster=" + this.poster + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.anime_id);
        n = n * 31 + this.visited_at.hashCode();
        n = n * 31 + this.name.hashCode();
        n = n * 31 + (this.poster == null ? 0 : this.poster.hashCode());
        return n;
    }

    public final boolean equals(Object other) {
        SelectSearchedAnimes selectSearchedAnimes2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectSearchedAnimes)) {
            return false;
        }
        selectSearchedAnimes2 = selectSearchedAnimes2;
        if (this.anime_id != selectSearchedAnimes2.anime_id) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.visited_at, (Object)selectSearchedAnimes2.visited_at)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)selectSearchedAnimes2.name)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.poster, (Object)selectSearchedAnimes2.poster);
    }
}

