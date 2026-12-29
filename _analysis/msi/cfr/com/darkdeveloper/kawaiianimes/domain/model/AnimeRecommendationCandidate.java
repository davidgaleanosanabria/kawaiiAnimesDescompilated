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
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0005H\u00c6\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u00c6\u0003J-\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u00c6\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00ca\u0001\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u0019"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeRecommendationCandidate;", "", "id", "", "name", "", "genres", "", "<init>", "(ILjava/lang/String;Ljava/util/List;)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getGenres", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class AnimeRecommendationCandidate {
    private final int id;
    private final String name;
    private final List<String> genres;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public AnimeRecommendationCandidate(int id, String name, List<String> genres) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter(genres, (String)"genres");
        this.id = var1_1;
        this.name = var2_2;
        this.genres = var3_3;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final List<String> getGenres() {
        return this.genres;
    }

    private int component1() {
        return this.id;
    }

    private String component2() {
        return this.name;
    }

    private List<String> component3() {
        return this.genres;
    }

    /*
     * WARNING - void declaration
     */
    private static AnimeRecommendationCandidate copy(int id, String name, List<String> genres) {
        void var2_2;
        void var1_1;
        int n;
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter(genres, (String)"genres");
        return new AnimeRecommendationCandidate(n, (String)var1_1, (List<String>)var2_2);
    }

    private static /* synthetic */ AnimeRecommendationCandidate copy$default$7c309fe0(AnimeRecommendationCandidate animeRecommendationCandidate, int n, String object, List list, int n2) {
        if ((n2 & 1) != 0) {
            n = animeRecommendationCandidate.id;
        }
        if ((n2 & 2) != 0) {
            object = animeRecommendationCandidate.name;
        }
        if ((n2 & 4) != 0) {
            list = animeRecommendationCandidate.genres;
        }
        String string2 = object;
        object = list;
        String string3 = string2;
        int n3 = n;
        Intrinsics.checkNotNullParameter((Object)string3, (String)"name");
        Intrinsics.checkNotNullParameter((Object)object, (String)"genres");
        return new AnimeRecommendationCandidate(n3, string3, (List<String>)object);
    }

    public final String toString() {
        return "AnimeRecommendationCandidate(id=" + this.id + ", name=" + this.name + ", genres=" + this.genres + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.id);
        n = n * 31 + this.name.hashCode();
        n = n * 31 + ((Object)this.genres).hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        AnimeRecommendationCandidate animeRecommendationCandidate;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnimeRecommendationCandidate)) {
            return false;
        }
        animeRecommendationCandidate = animeRecommendationCandidate;
        if (this.id != animeRecommendationCandidate.id) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)animeRecommendationCandidate.name)) {
            return false;
        }
        return Intrinsics.areEqual(this.genres, animeRecommendationCandidate.genres);
    }
}

