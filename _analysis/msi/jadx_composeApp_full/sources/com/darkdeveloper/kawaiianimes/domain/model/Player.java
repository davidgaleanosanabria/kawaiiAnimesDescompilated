package com.darkdeveloper.kawaiianimes.domain.model;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Player.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/model/Player.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fÊ\u0001\f\b!\u0012\b\b\"\u0012\u0004\b\u0003\u0010\u0002¨\u0006 "}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/model/Player;", "", "id", "", "link", "", "language", "serverId", "episodeId", "updatedAt", "<init>", "(ILjava/lang/String;Ljava/lang/String;IILjava/lang/String;)V", "getId", "()I", "getLink", "()Ljava/lang/String;", "getLanguage", "getServerId", "getEpisodeId", "getUpdatedAt", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class Player {
    private final int id;
    private final String link;
    private final String language;
    private final int serverId;
    private final int episodeId;
    private final String updatedAt;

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
        return this.serverId;
    }

    private int component5() {
        return this.episodeId;
    }

    private String component6() {
        return this.updatedAt;
    }

    private static Player copy(int id, String link, String language, int serverId, int episodeId, String updatedAt) {
        Intrinsics.checkNotNullParameter(link, "link");
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        return new Player(id, link, language, serverId, episodeId, updatedAt);
    }

    public final String toString() {
        return "Player(id=" + this.id + ", link=" + this.link + ", language=" + this.language + ", serverId=" + this.serverId + ", episodeId=" + this.episodeId + ", updatedAt=" + this.updatedAt + ")";
    }

    public final int hashCode() {
        return (((((((((Integer.hashCode(this.id) * 31) + this.link.hashCode()) * 31) + this.language.hashCode()) * 31) + Integer.hashCode(this.serverId)) * 31) + Integer.hashCode(this.episodeId)) * 31) + this.updatedAt.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Player)) {
            return false;
        }
        Player player = (Player) other;
        return this.id == player.id && Intrinsics.areEqual(this.link, player.link) && Intrinsics.areEqual(this.language, player.language) && this.serverId == player.serverId && this.episodeId == player.episodeId && Intrinsics.areEqual(this.updatedAt, player.updatedAt);
    }

    public Player(int id, String link, String language, int serverId, int episodeId, String updatedAt) {
        Intrinsics.checkNotNullParameter(link, "link");
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        this.id = id;
        this.link = link;
        this.language = language;
        this.serverId = serverId;
        this.episodeId = episodeId;
        this.updatedAt = updatedAt;
    }

    private /* synthetic */ Player(int i, String str, String str2, int i2, int i3, String str3, int i4) {
        this(i, str, str2, i2, i3, (i4 & 32) != 0 ? "" : str3);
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

    public final int getServerId() {
        return this.serverId;
    }

    public final int getEpisodeId() {
        return this.episodeId;
    }

    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    private static /* synthetic */ Player copy$default$450a1e83(Player player, int i, String str, String str2, int i2, int i3, String str3, int i4) {
        if ((i4 & 1) != 0) {
            i = player.id;
        }
        if ((i4 & 2) != 0) {
            str = player.link;
        }
        if ((i4 & 4) != 0) {
            str2 = player.language;
        }
        if ((i4 & 8) != 0) {
            i2 = player.serverId;
        }
        if ((i4 & 16) != 0) {
            i3 = player.episodeId;
        }
        if ((i4 & 32) != 0) {
            str3 = player.updatedAt;
        }
        String str4 = str;
        String str5 = str2;
        String str6 = str3;
        Intrinsics.checkNotNullParameter(str4, "link");
        Intrinsics.checkNotNullParameter(str5, "language");
        Intrinsics.checkNotNullParameter(str6, "updatedAt");
        return new Player(i, str4, str5, i2, i3, str6);
    }
}
