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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001:\u0001 B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0005\u00a2\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0005H\u00c6\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001e\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f\u00ca\u0001\f\b\"\u0012\b\b#\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006!"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/PlayerEntity;", "", "id", "", "link", "", "language", "server_id", "episode_id", "updated_at", "<init>", "(ILjava/lang/String;Ljava/lang/String;IILjava/lang/String;)V", "getId", "()I", "getLink", "()Ljava/lang/String;", "getLanguage", "getServer_id", "getEpisode_id", "getUpdated_at", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "Adapter", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class PlayerEntity {
    private final int id;
    private final String link;
    private final String language;
    private final int server_id;
    private final int episode_id;
    private final String updated_at;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public PlayerEntity(int id, String link, String language, int server_id, int episode_id, String updated_at) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)link, (String)"link");
        Intrinsics.checkNotNullParameter((Object)language, (String)"language");
        Intrinsics.checkNotNullParameter((Object)updated_at, (String)"updated_at");
        this.id = var1_1;
        this.link = var2_2;
        this.language = var3_3;
        this.server_id = server_id;
        this.episode_id = episode_id;
        this.updated_at = updated_at;
    }

    public final int getId() {
        return this.id;
    }

    public final String getLink() {
        return this.link;
    }

    public final String getLanguage() {
        return this.language;
    }

    public final int getServer_id() {
        return this.server_id;
    }

    public final int getEpisode_id() {
        return this.episode_id;
    }

    public final String getUpdated_at() {
        return this.updated_at;
    }

    private int component1() {
        return this.id;
    }

    private String component2() {
        return this.link;
    }

    private String component3() {
        return this.language;
    }

    private int component4() {
        return this.server_id;
    }

    private int component5() {
        return this.episode_id;
    }

    private String component6() {
        return this.updated_at;
    }

    /*
     * WARNING - void declaration
     */
    private static PlayerEntity copy(int id, String link, String language, int server_id, int episode_id, String updated_at) {
        void var3_3;
        void var2_2;
        void var1_1;
        int n;
        Intrinsics.checkNotNullParameter((Object)link, (String)"link");
        Intrinsics.checkNotNullParameter((Object)language, (String)"language");
        Intrinsics.checkNotNullParameter((Object)updated_at, (String)"updated_at");
        return new PlayerEntity(n, (String)var1_1, (String)var2_2, (int)var3_3, episode_id, updated_at);
    }

    private static /* synthetic */ PlayerEntity copy$default$3e7a8323(PlayerEntity playerEntity, int n, String string2, String string3, int n2, int n3, String string4, int n4) {
        if ((n4 & 1) != 0) {
            n = playerEntity.id;
        }
        if ((n4 & 2) != 0) {
            string2 = playerEntity.link;
        }
        if ((n4 & 4) != 0) {
            string3 = playerEntity.language;
        }
        if ((n4 & 8) != 0) {
            n2 = playerEntity.server_id;
        }
        if ((n4 & 0x10) != 0) {
            n3 = playerEntity.episode_id;
        }
        if ((n4 & 0x20) != 0) {
            string4 = playerEntity.updated_at;
        }
        String string5 = string2;
        int n5 = n2;
        String string6 = string4;
        n2 = n3;
        int n6 = n5;
        string2 = string3;
        String string7 = string5;
        int n7 = n;
        Intrinsics.checkNotNullParameter((Object)string7, (String)"link");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"language");
        Intrinsics.checkNotNullParameter((Object)string6, (String)"updated_at");
        return new PlayerEntity(n7, string7, string2, n6, n2, string6);
    }

    public final String toString() {
        return "PlayerEntity(id=" + this.id + ", link=" + this.link + ", language=" + this.language + ", server_id=" + this.server_id + ", episode_id=" + this.episode_id + ", updated_at=" + this.updated_at + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.id);
        n = n * 31 + this.link.hashCode();
        n = n * 31 + this.language.hashCode();
        n = n * 31 + Integer.hashCode(this.server_id);
        n = n * 31 + Integer.hashCode(this.episode_id);
        n = n * 31 + this.updated_at.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        PlayerEntity playerEntity;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayerEntity)) {
            return false;
        }
        playerEntity = playerEntity;
        if (this.id != playerEntity.id) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.link, (Object)playerEntity.link)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.language, (Object)playerEntity.language)) {
            return false;
        }
        if (this.server_id != playerEntity.server_id) {
            return false;
        }
        if (this.episode_id != playerEntity.episode_id) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.updated_at, (Object)playerEntity.updated_at);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001BC\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\u0004\b\b\u0010\tR\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000b\u00ca\u0001\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u000e"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/PlayerEntity$Adapter;", "", "idAdapter", "Lapp/cash/sqldelight/ColumnAdapter;", "", "", "server_idAdapter", "episode_idAdapter", "<init>", "(Lapp/cash/sqldelight/ColumnAdapter;Lapp/cash/sqldelight/ColumnAdapter;Lapp/cash/sqldelight/ColumnAdapter;)V", "getIdAdapter", "()Lapp/cash/sqldelight/ColumnAdapter;", "getServer_idAdapter", "getEpisode_idAdapter", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Adapter {
        private final ColumnAdapter<Integer, Long> idAdapter;
        private final ColumnAdapter<Integer, Long> server_idAdapter;
        private final ColumnAdapter<Integer, Long> episode_idAdapter;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public Adapter(ColumnAdapter<Integer, Long> idAdapter, ColumnAdapter<Integer, Long> server_idAdapter, ColumnAdapter<Integer, Long> episode_idAdapter) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter(idAdapter, (String)"idAdapter");
            Intrinsics.checkNotNullParameter(server_idAdapter, (String)"server_idAdapter");
            Intrinsics.checkNotNullParameter(episode_idAdapter, (String)"episode_idAdapter");
            this.idAdapter = var1_1;
            this.server_idAdapter = var2_2;
            this.episode_idAdapter = var3_3;
        }

        public final ColumnAdapter<Integer, Long> getIdAdapter() {
            return this.idAdapter;
        }

        public final ColumnAdapter<Integer, Long> getServer_idAdapter() {
            return this.server_idAdapter;
        }

        public final ColumnAdapter<Integer, Long> getEpisode_idAdapter() {
            return this.episode_idAdapter;
        }
    }
}

