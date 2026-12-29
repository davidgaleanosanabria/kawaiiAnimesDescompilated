package com.darkdeveloper.kawaiianimes.domain.model;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Player.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/model/ServerPlayer.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J[\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0014\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010$\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fÊ\u0001\f\b'\u0012\b\b(\u0012\u0004\b\u0003\u0010\u0002¨\u0006&"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/model/ServerPlayer;", "", "playerId", "", "serverName", "", "serverPosition", "serverEmbed", "link", "language", "animeId", "episodeNumber", "<init>", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V", "getPlayerId", "()I", "getServerName", "()Ljava/lang/String;", "getServerPosition", "getServerEmbed", "getLink", "getLanguage", "getAnimeId", "getEpisodeNumber", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class ServerPlayer {
    private final int playerId;
    private final String serverName;
    private final int serverPosition;
    private final String serverEmbed;
    private final String link;
    private final String language;
    private final int animeId;
    private final int episodeNumber;

    @JvmField
    private static int $stable;

    private int component1() {
        return this.playerId;
    }

    private String component2() {
        return this.serverName;
    }

    private int component3() {
        return this.serverPosition;
    }

    private String component4() {
        return this.serverEmbed;
    }

    private String component5() {
        return this.link;
    }

    private String component6() {
        return this.language;
    }

    private int component7() {
        return this.animeId;
    }

    private int component8() {
        return this.episodeNumber;
    }

    private static ServerPlayer copy(int playerId, String serverName, int serverPosition, String serverEmbed, String link, String language, int animeId, int episodeNumber) {
        Intrinsics.checkNotNullParameter(serverName, "serverName");
        Intrinsics.checkNotNullParameter(link, "link");
        Intrinsics.checkNotNullParameter(language, "language");
        return new ServerPlayer(playerId, serverName, serverPosition, serverEmbed, link, language, animeId, episodeNumber);
    }

    public final String toString() {
        return "ServerPlayer(playerId=" + this.playerId + ", serverName=" + this.serverName + ", serverPosition=" + this.serverPosition + ", serverEmbed=" + this.serverEmbed + ", link=" + this.link + ", language=" + this.language + ", animeId=" + this.animeId + ", episodeNumber=" + this.episodeNumber + ")";
    }

    public final int hashCode() {
        return (((((((((((((Integer.hashCode(this.playerId) * 31) + this.serverName.hashCode()) * 31) + Integer.hashCode(this.serverPosition)) * 31) + (this.serverEmbed == null ? 0 : this.serverEmbed.hashCode())) * 31) + this.link.hashCode()) * 31) + this.language.hashCode()) * 31) + Integer.hashCode(this.animeId)) * 31) + Integer.hashCode(this.episodeNumber);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServerPlayer)) {
            return false;
        }
        ServerPlayer serverPlayer = (ServerPlayer) other;
        return this.playerId == serverPlayer.playerId && Intrinsics.areEqual(this.serverName, serverPlayer.serverName) && this.serverPosition == serverPlayer.serverPosition && Intrinsics.areEqual(this.serverEmbed, serverPlayer.serverEmbed) && Intrinsics.areEqual(this.link, serverPlayer.link) && Intrinsics.areEqual(this.language, serverPlayer.language) && this.animeId == serverPlayer.animeId && this.episodeNumber == serverPlayer.episodeNumber;
    }

    public ServerPlayer(int playerId, String serverName, int serverPosition, String serverEmbed, String link, String language, int animeId, int episodeNumber) {
        Intrinsics.checkNotNullParameter(serverName, "serverName");
        Intrinsics.checkNotNullParameter(link, "link");
        Intrinsics.checkNotNullParameter(language, "language");
        this.playerId = playerId;
        this.serverName = serverName;
        this.serverPosition = serverPosition;
        this.serverEmbed = serverEmbed;
        this.link = link;
        this.language = language;
        this.animeId = animeId;
        this.episodeNumber = episodeNumber;
    }

    public final int getPlayerId() {
        return this.playerId;
    }

    public final String getServerName() {
        return this.serverName;
    }

    public final int getServerPosition() {
        return this.serverPosition;
    }

    public final String getServerEmbed() {
        return this.serverEmbed;
    }

    public final String getLink() {
        return this.link;
    }

    private String getLanguage() {
        return this.language;
    }

    private int getAnimeId() {
        return this.animeId;
    }

    private int getEpisodeNumber() {
        return this.episodeNumber;
    }

    private static /* synthetic */ ServerPlayer copy$default$3db833a2(ServerPlayer serverPlayer, int i, String str, int i2, String str2, String str3, String str4, int i3, int i4, int i5) {
        if ((i5 & 1) != 0) {
            i = serverPlayer.playerId;
        }
        if ((i5 & 2) != 0) {
            str = serverPlayer.serverName;
        }
        if ((i5 & 4) != 0) {
            i2 = serverPlayer.serverPosition;
        }
        if ((i5 & 8) != 0) {
            str2 = serverPlayer.serverEmbed;
        }
        if ((i5 & 16) != 0) {
            str3 = serverPlayer.link;
        }
        if ((i5 & 32) != 0) {
            str4 = serverPlayer.language;
        }
        if ((i5 & 64) != 0) {
            i3 = serverPlayer.animeId;
        }
        if ((i5 & 128) != 0) {
            i4 = serverPlayer.episodeNumber;
        }
        String str5 = str;
        String str6 = str3;
        String str7 = str4;
        Intrinsics.checkNotNullParameter(str5, "serverName");
        Intrinsics.checkNotNullParameter(str6, "link");
        Intrinsics.checkNotNullParameter(str7, "language");
        return new ServerPlayer(i, str5, i2, str2, str6, str7, i3, i4);
    }
}
