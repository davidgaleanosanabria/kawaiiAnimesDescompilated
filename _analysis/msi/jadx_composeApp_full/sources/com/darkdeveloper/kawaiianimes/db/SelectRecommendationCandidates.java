package com.darkdeveloper.kawaiianimes.db;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectRecommendationCandidates.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/SelectRecommendationCandidates.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fÊ\u0001\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/SelectRecommendationCandidates;", "", "id", "", "name", "", "genres", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getGenres", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class SelectRecommendationCandidates {
    private final int id;
    private final String name;
    private final String genres;

    @JvmField
    private static int $stable;

    private int component1() {
        return this.id;
    }

    private String component2() {
        return this.name;
    }

    private String component3() {
        return this.genres;
    }

    private static SelectRecommendationCandidates copy(int id, String name, String genres) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new SelectRecommendationCandidates(id, name, genres);
    }

    public final String toString() {
        return "SelectRecommendationCandidates(id=" + this.id + ", name=" + this.name + ", genres=" + this.genres + ")";
    }

    public final int hashCode() {
        return (((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + (this.genres == null ? 0 : this.genres.hashCode());
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectRecommendationCandidates)) {
            return false;
        }
        SelectRecommendationCandidates selectRecommendationCandidates = (SelectRecommendationCandidates) other;
        return this.id == selectRecommendationCandidates.id && Intrinsics.areEqual(this.name, selectRecommendationCandidates.name) && Intrinsics.areEqual(this.genres, selectRecommendationCandidates.genres);
    }

    public SelectRecommendationCandidates(int id, String name, String genres) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.id = id;
        this.name = name;
        this.genres = genres;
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

    private static /* synthetic */ SelectRecommendationCandidates copy$default$1d4cc699(SelectRecommendationCandidates selectRecommendationCandidates, int i, String str, String str2, int i2) {
        if ((i2 & 1) != 0) {
            i = selectRecommendationCandidates.id;
        }
        if ((i2 & 2) != 0) {
            str = selectRecommendationCandidates.name;
        }
        if ((i2 & 4) != 0) {
            str2 = selectRecommendationCandidates.genres;
        }
        String str3 = str;
        Intrinsics.checkNotNullParameter(str3, "name");
        return new SelectRecommendationCandidates(i, str3, str2);
    }
}
