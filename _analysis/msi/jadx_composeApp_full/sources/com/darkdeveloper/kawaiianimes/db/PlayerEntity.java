package com.darkdeveloper.kawaiianimes.db;

import androidx.compose.runtime.internal.StabilityInferred;
import app.cash.sqldelight.ColumnAdapter;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlayerEntity.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/PlayerEntity.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001:\u0001 B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fÊ\u0001\f\b\"\u0012\b\b#\u0012\u0004\b\u0003\u0010\u0002¨\u0006!"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/PlayerEntity;", "", "id", "", "link", "", "language", "server_id", "episode_id", "updated_at", "<init>", "(ILjava/lang/String;Ljava/lang/String;IILjava/lang/String;)V", "getId", "()I", "getLink", "()Ljava/lang/String;", "getLanguage", "getServer_id", "getEpisode_id", "getUpdated_at", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "Adapter", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class PlayerEntity {
    private final int id;
    private final String link;
    private final String language;
    private final int server_id;
    private final int episode_id;
    private final String updated_at;

    @JvmField
    private static int $stable;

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

    private static PlayerEntity copy(int id, String link, String language, int server_id, int episode_id, String updated_at) {
        Intrinsics.checkNotNullParameter(link, "link");
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(updated_at, "updated_at");
        return new PlayerEntity(id, link, language, server_id, episode_id, updated_at);
    }

    public final String toString() {
        return "PlayerEntity(id=" + this.id + ", link=" + this.link + ", language=" + this.language + ", server_id=" + this.server_id + ", episode_id=" + this.episode_id + ", updated_at=" + this.updated_at + ")";
    }

    public final int hashCode() {
        return (((((((((Integer.hashCode(this.id) * 31) + this.link.hashCode()) * 31) + this.language.hashCode()) * 31) + Integer.hashCode(this.server_id)) * 31) + Integer.hashCode(this.episode_id)) * 31) + this.updated_at.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayerEntity)) {
            return false;
        }
        PlayerEntity playerEntity = (PlayerEntity) other;
        return this.id == playerEntity.id && Intrinsics.areEqual(this.link, playerEntity.link) && Intrinsics.areEqual(this.language, playerEntity.language) && this.server_id == playerEntity.server_id && this.episode_id == playerEntity.episode_id && Intrinsics.areEqual(this.updated_at, playerEntity.updated_at);
    }

    public PlayerEntity(int id, String link, String language, int server_id, int episode_id, String updated_at) {
        Intrinsics.checkNotNullParameter(link, "link");
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(updated_at, "updated_at");
        this.id = id;
        this.link = link;
        this.language = language;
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

    /* JADX INFO: compiled from: PlayerEntity.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/PlayerEntity$Adapter.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001BC\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\b\u0010\tR\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bÊ\u0001\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u000e"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/PlayerEntity$Adapter;", "", "idAdapter", "Lapp/cash/sqldelight/ColumnAdapter;", "", "", "server_idAdapter", "episode_idAdapter", "<init>", "(Lapp/cash/sqldelight/ColumnAdapter;Lapp/cash/sqldelight/ColumnAdapter;Lapp/cash/sqldelight/ColumnAdapter;)V", "getIdAdapter", "()Lapp/cash/sqldelight/ColumnAdapter;", "getServer_idAdapter", "getEpisode_idAdapter", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final class Adapter {
        private final ColumnAdapter<Integer, Long> idAdapter;
        private final ColumnAdapter<Integer, Long> server_idAdapter;
        private final ColumnAdapter<Integer, Long> episode_idAdapter;

        @JvmField
        private static int $stable;

        public Adapter(ColumnAdapter<Integer, Long> columnAdapter, ColumnAdapter<Integer, Long> columnAdapter2, ColumnAdapter<Integer, Long> columnAdapter3) {
            Intrinsics.checkNotNullParameter(columnAdapter, "idAdapter");
            Intrinsics.checkNotNullParameter(columnAdapter2, "server_idAdapter");
            Intrinsics.checkNotNullParameter(columnAdapter3, "episode_idAdapter");
            this.idAdapter = columnAdapter;
            this.server_idAdapter = columnAdapter2;
            this.episode_idAdapter = columnAdapter3;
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

    private static /* synthetic */ PlayerEntity copy$default$3e7a8323(PlayerEntity playerEntity, int i, String str, String str2, int i2, int i3, String str3, int i4) {
        if ((i4 & 1) != 0) {
            i = playerEntity.id;
        }
        if ((i4 & 2) != 0) {
            str = playerEntity.link;
        }
        if ((i4 & 4) != 0) {
            str2 = playerEntity.language;
        }
        if ((i4 & 8) != 0) {
            i2 = playerEntity.server_id;
        }
        if ((i4 & 16) != 0) {
            i3 = playerEntity.episode_id;
        }
        if ((i4 & 32) != 0) {
            str3 = playerEntity.updated_at;
        }
        String str4 = str;
        String str5 = str2;
        String str6 = str3;
        Intrinsics.checkNotNullParameter(str4, "link");
        Intrinsics.checkNotNullParameter(str5, "language");
        Intrinsics.checkNotNullParameter(str6, "updated_at");
        return new PlayerEntity(i, str4, str5, i2, i3, str6);
    }
}
