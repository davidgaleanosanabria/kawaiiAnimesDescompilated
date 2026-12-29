package com.darkdeveloper.kawaiianimes.db;

import androidx.compose.runtime.internal.StabilityInferred;
import app.cash.sqldelight.ColumnAdapter;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UserWatchLater.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserWatchLater.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0017B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0006HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rÊ\u0001\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0018"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/UserWatchLater;", "", "anime_id", "", "user_id", "updated_at", "", "<init>", "(IILjava/lang/String;)V", "getAnime_id", "()I", "getUser_id", "getUpdated_at", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "Adapter", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class UserWatchLater {
    private final int anime_id;
    private final int user_id;
    private final String updated_at;

    @JvmField
    private static int $stable;

    private int component1() {
        return this.anime_id;
    }

    private int component2() {
        return this.user_id;
    }

    private String component3() {
        return this.updated_at;
    }

    private static UserWatchLater copy(int anime_id, int user_id, String updated_at) {
        Intrinsics.checkNotNullParameter(updated_at, "updated_at");
        return new UserWatchLater(anime_id, user_id, updated_at);
    }

    public final String toString() {
        return "UserWatchLater(anime_id=" + this.anime_id + ", user_id=" + this.user_id + ", updated_at=" + this.updated_at + ")";
    }

    public final int hashCode() {
        return (((Integer.hashCode(this.anime_id) * 31) + Integer.hashCode(this.user_id)) * 31) + this.updated_at.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserWatchLater)) {
            return false;
        }
        UserWatchLater userWatchLater = (UserWatchLater) other;
        return this.anime_id == userWatchLater.anime_id && this.user_id == userWatchLater.user_id && Intrinsics.areEqual(this.updated_at, userWatchLater.updated_at);
    }

    private UserWatchLater(int anime_id, int user_id, String updated_at) {
        Intrinsics.checkNotNullParameter(updated_at, "updated_at");
        this.anime_id = anime_id;
        this.user_id = user_id;
        this.updated_at = updated_at;
    }

    private int getAnime_id() {
        return this.anime_id;
    }

    private int getUser_id() {
        return this.user_id;
    }

    private String getUpdated_at() {
        return this.updated_at;
    }

    /* JADX INFO: compiled from: UserWatchLater.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/UserWatchLater$Adapter.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nÊ\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/UserWatchLater$Adapter;", "", "anime_idAdapter", "Lapp/cash/sqldelight/ColumnAdapter;", "", "", "user_idAdapter", "<init>", "(Lapp/cash/sqldelight/ColumnAdapter;Lapp/cash/sqldelight/ColumnAdapter;)V", "getAnime_idAdapter", "()Lapp/cash/sqldelight/ColumnAdapter;", "getUser_idAdapter", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final class Adapter {
        private final ColumnAdapter<Integer, Long> anime_idAdapter;
        private final ColumnAdapter<Integer, Long> user_idAdapter;

        @JvmField
        private static int $stable;

        public Adapter(ColumnAdapter<Integer, Long> columnAdapter, ColumnAdapter<Integer, Long> columnAdapter2) {
            Intrinsics.checkNotNullParameter(columnAdapter, "anime_idAdapter");
            Intrinsics.checkNotNullParameter(columnAdapter2, "user_idAdapter");
            this.anime_idAdapter = columnAdapter;
            this.user_idAdapter = columnAdapter2;
        }

        public final ColumnAdapter<Integer, Long> getAnime_idAdapter() {
            return this.anime_idAdapter;
        }

        public final ColumnAdapter<Integer, Long> getUser_idAdapter() {
            return this.user_idAdapter;
        }
    }

    private static /* synthetic */ UserWatchLater copy$default$6de4f970(UserWatchLater userWatchLater, int i, int i2, String str, int i3) {
        if ((i3 & 1) != 0) {
            i = userWatchLater.anime_id;
        }
        if ((i3 & 2) != 0) {
            i2 = userWatchLater.user_id;
        }
        if ((i3 & 4) != 0) {
            str = userWatchLater.updated_at;
        }
        String str2 = str;
        Intrinsics.checkNotNullParameter(str2, "updated_at");
        return new UserWatchLater(i, i2, str2);
    }
}
