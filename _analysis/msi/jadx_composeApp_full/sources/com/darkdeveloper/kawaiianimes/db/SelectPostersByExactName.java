package com.darkdeveloper.kawaiianimes.db;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectPostersByExactName.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/SelectPostersByExactName.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0014"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/SelectPostersByExactName;", "", "id", "", "poster", "", "<init>", "(ILjava/lang/String;)V", "getId", "()I", "getPoster", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class SelectPostersByExactName {
    private final int id;
    private final String poster;

    @JvmField
    private static int $stable;

    private int component1() {
        return this.id;
    }

    private String component2() {
        return this.poster;
    }

    private static SelectPostersByExactName copy(int id, String poster) {
        return new SelectPostersByExactName(id, poster);
    }

    public final String toString() {
        return "SelectPostersByExactName(id=" + this.id + ", poster=" + this.poster + ")";
    }

    public final int hashCode() {
        return (Integer.hashCode(this.id) * 31) + (this.poster == null ? 0 : this.poster.hashCode());
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectPostersByExactName)) {
            return false;
        }
        SelectPostersByExactName selectPostersByExactName = (SelectPostersByExactName) other;
        return this.id == selectPostersByExactName.id && Intrinsics.areEqual(this.poster, selectPostersByExactName.poster);
    }

    public SelectPostersByExactName(int id, String poster) {
        this.id = id;
        this.poster = poster;
    }

    private int getId() {
        return this.id;
    }

    public final String getPoster() {
        return this.poster;
    }

    private static /* synthetic */ SelectPostersByExactName copy$default$61873471(SelectPostersByExactName selectPostersByExactName, int i, String str, int i2) {
        if ((i2 & 1) != 0) {
            i = selectPostersByExactName.id;
        }
        if ((i2 & 2) != 0) {
            str = selectPostersByExactName.poster;
        }
        return new SelectPostersByExactName(i, str);
    }
}
