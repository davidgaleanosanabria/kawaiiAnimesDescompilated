package com.darkdeveloper.kawaiianimes.db;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectSearchCandidates.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/SelectSearchCandidates.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J?\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013Ê\u0001\f\b \u0012\b\b!\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/SelectSearchCandidates;", "", "id", "", "name", "", "name_alternative", "genres", "views", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getName_alternative", "getGenres", "getViews", "()J", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class SelectSearchCandidates {
    private final int id;
    private final String name;
    private final String name_alternative;
    private final String genres;
    private final long views;

    @JvmField
    private static int $stable;

    private int component1() {
        return this.id;
    }

    private String component2() {
        return this.name;
    }

    private String component3() {
        return this.name_alternative;
    }

    private String component4() {
        return this.genres;
    }

    private long component5() {
        return this.views;
    }

    private static SelectSearchCandidates copy(int id, String name, String name_alternative, String genres, long views) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new SelectSearchCandidates(id, name, name_alternative, genres, views);
    }

    public final String toString() {
        return "SelectSearchCandidates(id=" + this.id + ", name=" + this.name + ", name_alternative=" + this.name_alternative + ", genres=" + this.genres + ", views=" + this.views + ")";
    }

    public final int hashCode() {
        return (((((((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + (this.name_alternative == null ? 0 : this.name_alternative.hashCode())) * 31) + (this.genres == null ? 0 : this.genres.hashCode())) * 31) + Long.hashCode(this.views);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectSearchCandidates)) {
            return false;
        }
        SelectSearchCandidates selectSearchCandidates = (SelectSearchCandidates) other;
        return this.id == selectSearchCandidates.id && Intrinsics.areEqual(this.name, selectSearchCandidates.name) && Intrinsics.areEqual(this.name_alternative, selectSearchCandidates.name_alternative) && Intrinsics.areEqual(this.genres, selectSearchCandidates.genres) && this.views == selectSearchCandidates.views;
    }

    public SelectSearchCandidates(int id, String name, String name_alternative, String genres, long views) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.id = id;
        this.name = name;
        this.name_alternative = name_alternative;
        this.genres = genres;
        this.views = views;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getName_alternative() {
        return this.name_alternative;
    }

    public final String getGenres() {
        return this.genres;
    }

    public final long getViews() {
        return this.views;
    }

    private static /* synthetic */ SelectSearchCandidates copy$default$6d4f15f1(SelectSearchCandidates selectSearchCandidates, int i, String str, String str2, String str3, long j, int i2) {
        if ((i2 & 1) != 0) {
            i = selectSearchCandidates.id;
        }
        if ((i2 & 2) != 0) {
            str = selectSearchCandidates.name;
        }
        if ((i2 & 4) != 0) {
            str2 = selectSearchCandidates.name_alternative;
        }
        if ((i2 & 8) != 0) {
            str3 = selectSearchCandidates.genres;
        }
        if ((i2 & 16) != 0) {
            j = selectSearchCandidates.views;
        }
        String str4 = str;
        Intrinsics.checkNotNullParameter(str4, "name");
        return new SelectSearchCandidates(i, str4, str2, str3, j);
    }
}
