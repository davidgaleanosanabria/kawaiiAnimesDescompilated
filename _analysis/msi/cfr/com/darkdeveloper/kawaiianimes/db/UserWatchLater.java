/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  app.cash.sqldelight.ColumnAdapter
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.db;

import androidx.compose.runtime.internal.StabilityInferred;
import app.cash.sqldelight.ColumnAdapter;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0017B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0006H\u00c6\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0006H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00ca\u0001\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0018"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/UserWatchLater;", "", "anime_id", "", "user_id", "updated_at", "", "<init>", "(IILjava/lang/String;)V", "getAnime_id", "()I", "getUser_id", "getUpdated_at", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "Adapter", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class UserWatchLater {
    private final int anime_id;
    private final int user_id;
    private final String updated_at;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    private UserWatchLater(int anime_id, int user_id, String updated_at) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)updated_at, (String)"updated_at");
        this.anime_id = var1_1;
        this.user_id = var2_2;
        this.updated_at = var3_3;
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

    private int component1() {
        return this.anime_id;
    }

    private int component2() {
        return this.user_id;
    }

    private String component3() {
        return this.updated_at;
    }

    /*
     * WARNING - void declaration
     */
    private static UserWatchLater copy(int anime_id, int user_id, String updated_at) {
        void var2_2;
        void var1_1;
        int n;
        Intrinsics.checkNotNullParameter((Object)updated_at, (String)"updated_at");
        return new UserWatchLater(n, (int)var1_1, (String)var2_2);
    }

    private static /* synthetic */ UserWatchLater copy$default$6de4f970(UserWatchLater userWatchLater, int n, int n2, String string2, int n3) {
        if ((n3 & 1) != 0) {
            n = userWatchLater.anime_id;
        }
        if ((n3 & 2) != 0) {
            n2 = userWatchLater.user_id;
        }
        if ((n3 & 4) != 0) {
            string2 = userWatchLater.updated_at;
        }
        int n4 = n;
        String string3 = string2;
        n = n2;
        int n5 = n4;
        Intrinsics.checkNotNullParameter((Object)string3, (String)"updated_at");
        return new UserWatchLater(n5, n, string3);
    }

    public final String toString() {
        return "UserWatchLater(anime_id=" + this.anime_id + ", user_id=" + this.user_id + ", updated_at=" + this.updated_at + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.anime_id);
        n = n * 31 + Integer.hashCode(this.user_id);
        n = n * 31 + this.updated_at.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        UserWatchLater userWatchLater;
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserWatchLater)) {
            return false;
        }
        userWatchLater = userWatchLater;
        if (this.anime_id != userWatchLater.anime_id) {
            return false;
        }
        if (this.user_id != userWatchLater.user_id) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.updated_at, (Object)userWatchLater.updated_at);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n\u00ca\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/UserWatchLater$Adapter;", "", "anime_idAdapter", "Lapp/cash/sqldelight/ColumnAdapter;", "", "", "user_idAdapter", "<init>", "(Lapp/cash/sqldelight/ColumnAdapter;Lapp/cash/sqldelight/ColumnAdapter;)V", "getAnime_idAdapter", "()Lapp/cash/sqldelight/ColumnAdapter;", "getUser_idAdapter", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Adapter {
        private final ColumnAdapter<Integer, Long> anime_idAdapter;
        private final ColumnAdapter<Integer, Long> user_idAdapter;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public Adapter(ColumnAdapter<Integer, Long> anime_idAdapter, ColumnAdapter<Integer, Long> user_idAdapter) {
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter(anime_idAdapter, (String)"anime_idAdapter");
            Intrinsics.checkNotNullParameter(user_idAdapter, (String)"user_idAdapter");
            this.anime_idAdapter = var1_1;
            this.user_idAdapter = var2_2;
        }

        public final ColumnAdapter<Integer, Long> getAnime_idAdapter() {
            return this.anime_idAdapter;
        }

        public final ColumnAdapter<Integer, Long> getUser_idAdapter() {
            return this.user_idAdapter;
        }
    }
}

