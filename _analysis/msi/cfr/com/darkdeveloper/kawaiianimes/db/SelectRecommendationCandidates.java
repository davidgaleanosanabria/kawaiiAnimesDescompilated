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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f\u00ca\u0001\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/SelectRecommendationCandidates;", "", "id", "", "name", "", "genres", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getGenres", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class SelectRecommendationCandidates {
    private final int id;
    private final String name;
    private final String genres;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public SelectRecommendationCandidates(int id, String name, String genres) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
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

    public final String getGenres() {
        return this.genres;
    }

    private int component1() {
        return this.id;
    }

    private String component2() {
        return this.name;
    }

    private String component3() {
        return this.genres;
    }

    /*
     * WARNING - void declaration
     */
    private static SelectRecommendationCandidates copy(int id, String name, String genres) {
        void var2_2;
        void var1_1;
        int n;
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        return new SelectRecommendationCandidates(n, (String)var1_1, (String)var2_2);
    }

    private static /* synthetic */ SelectRecommendationCandidates copy$default$1d4cc699(SelectRecommendationCandidates selectRecommendationCandidates2, int n, String string2, String string3, int n2) {
        if ((n2 & 1) != 0) {
            n = selectRecommendationCandidates2.id;
        }
        if ((n2 & 2) != 0) {
            string2 = selectRecommendationCandidates2.name;
        }
        if ((n2 & 4) != 0) {
            string3 = selectRecommendationCandidates2.genres;
        }
        String string4 = string2;
        string2 = string3;
        String string5 = string4;
        int n3 = n;
        Intrinsics.checkNotNullParameter((Object)string5, (String)"name");
        return new SelectRecommendationCandidates(n3, string5, string2);
    }

    public final String toString() {
        return "SelectRecommendationCandidates(id=" + this.id + ", name=" + this.name + ", genres=" + this.genres + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.id);
        n = n * 31 + this.name.hashCode();
        n = n * 31 + (this.genres == null ? 0 : this.genres.hashCode());
        return n;
    }

    public final boolean equals(Object other) {
        SelectRecommendationCandidates selectRecommendationCandidates2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectRecommendationCandidates)) {
            return false;
        }
        selectRecommendationCandidates2 = selectRecommendationCandidates2;
        if (this.id != selectRecommendationCandidates2.id) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)selectRecommendationCandidates2.name)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.genres, (Object)selectRecommendationCandidates2.genres);
    }
}

