package com.darkdeveloper.kawaiianimes.db;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectWatchLaterForSync.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/SelectWatchLaterForSync.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0014"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/SelectWatchLaterForSync;", "", "anime_id", "", "updated_at", "", "<init>", "(ILjava/lang/String;)V", "getAnime_id", "()I", "getUpdated_at", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class SelectWatchLaterForSync {
    private final int anime_id;
    private final String updated_at;

    @JvmField
    private static int $stable;

    private int component1() {
        return this.anime_id;
    }

    private String component2() {
        return this.updated_at;
    }

    private static SelectWatchLaterForSync copy(int anime_id, String updated_at) {
        Intrinsics.checkNotNullParameter(updated_at, "updated_at");
        return new SelectWatchLaterForSync(anime_id, updated_at);
    }

    public final String toString() {
        return "SelectWatchLaterForSync(anime_id=" + this.anime_id + ", updated_at=" + this.updated_at + ")";
    }

    public final int hashCode() {
        return (Integer.hashCode(this.anime_id) * 31) + this.updated_at.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectWatchLaterForSync)) {
            return false;
        }
        SelectWatchLaterForSync selectWatchLaterForSync = (SelectWatchLaterForSync) other;
        return this.anime_id == selectWatchLaterForSync.anime_id && Intrinsics.areEqual(this.updated_at, selectWatchLaterForSync.updated_at);
    }

    public SelectWatchLaterForSync(int anime_id, String updated_at) {
        Intrinsics.checkNotNullParameter(updated_at, "updated_at");
        this.anime_id = anime_id;
        this.updated_at = updated_at;
    }

    public final int getAnime_id() {
        return this.anime_id;
    }

    public final String getUpdated_at() {
        return this.updated_at;
    }

    private static /* synthetic */ SelectWatchLaterForSync copy$default$33ee33f3(SelectWatchLaterForSync selectWatchLaterForSync, int i, String str, int i2) {
        if ((i2 & 1) != 0) {
            i = selectWatchLaterForSync.anime_id;
        }
        if ((i2 & 2) != 0) {
            str = selectWatchLaterForSync.updated_at;
        }
        String str2 = str;
        Intrinsics.checkNotNullParameter(str2, "updated_at");
        return new SelectWatchLaterForSync(i, str2);
    }
}
