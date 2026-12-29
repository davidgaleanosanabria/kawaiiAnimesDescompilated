package com.darkdeveloper.kawaiianimes.db;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectServersForPlayer.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/SelectServersForPlayer.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J[\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0014\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010$\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fÊ\u0001\f\b'\u0012\b\b(\u0012\u0004\b\u0003\u0010\u0002¨\u0006&"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/SelectServersForPlayer;", "", "player_id", "", "server_name", "", "server_position", "server_embed", "link", "language", "anime_id", "episode_number", "<init>", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V", "getPlayer_id", "()I", "getServer_name", "()Ljava/lang/String;", "getServer_position", "getServer_embed", "getLink", "getLanguage", "getAnime_id", "getEpisode_number", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class SelectServersForPlayer {
    private final int player_id;
    private final String server_name;
    private final int server_position;
    private final String server_embed;
    private final String link;
    private final String language;
    private final int anime_id;
    private final int episode_number;

    @JvmField
    private static int $stable;

    private int component1() {
        return this.player_id;
    }

    private String component2() {
        return this.server_name;
    }

    private int component3() {
        return this.server_position;
    }

    private String component4() {
        return this.server_embed;
    }

    private String component5() {
        return this.link;
    }

    private String component6() {
        return this.language;
    }

    private int component7() {
        return this.anime_id;
    }

    private int component8() {
        return this.episode_number;
    }

    private static SelectServersForPlayer copy(int player_id, String server_name, int server_position, String server_embed, String link, String language, int anime_id, int episode_number) {
        Intrinsics.checkNotNullParameter(server_name, "server_name");
        Intrinsics.checkNotNullParameter(link, "link");
        Intrinsics.checkNotNullParameter(language, "language");
        return new SelectServersForPlayer(player_id, server_name, server_position, server_embed, link, language, anime_id, episode_number);
    }

    public final String toString() {
        return "SelectServersForPlayer(player_id=" + this.player_id + ", server_name=" + this.server_name + ", server_position=" + this.server_position + ", server_embed=" + this.server_embed + ", link=" + this.link + ", language=" + this.language + ", anime_id=" + this.anime_id + ", episode_number=" + this.episode_number + ")";
    }

    public final int hashCode() {
        return (((((((((((((Integer.hashCode(this.player_id) * 31) + this.server_name.hashCode()) * 31) + Integer.hashCode(this.server_position)) * 31) + (this.server_embed == null ? 0 : this.server_embed.hashCode())) * 31) + this.link.hashCode()) * 31) + this.language.hashCode()) * 31) + Integer.hashCode(this.anime_id)) * 31) + Integer.hashCode(this.episode_number);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectServersForPlayer)) {
            return false;
        }
        SelectServersForPlayer selectServersForPlayer = (SelectServersForPlayer) other;
        return this.player_id == selectServersForPlayer.player_id && Intrinsics.areEqual(this.server_name, selectServersForPlayer.server_name) && this.server_position == selectServersForPlayer.server_position && Intrinsics.areEqual(this.server_embed, selectServersForPlayer.server_embed) && Intrinsics.areEqual(this.link, selectServersForPlayer.link) && Intrinsics.areEqual(this.language, selectServersForPlayer.language) && this.anime_id == selectServersForPlayer.anime_id && this.episode_number == selectServersForPlayer.episode_number;
    }

    public SelectServersForPlayer(int player_id, String server_name, int server_position, String server_embed, String link, String language, int anime_id, int episode_number) {
        Intrinsics.checkNotNullParameter(server_name, "server_name");
        Intrinsics.checkNotNullParameter(link, "link");
        Intrinsics.checkNotNullParameter(language, "language");
        this.player_id = player_id;
        this.server_name = server_name;
        this.server_position = server_position;
        this.server_embed = server_embed;
        this.link = link;
        this.language = language;
        this.anime_id = anime_id;
        this.episode_number = episode_number;
    }

    public final int getPlayer_id() {
        return this.player_id;
    }

    public final String getServer_name() {
        return this.server_name;
    }

    public final int getServer_position() {
        return this.server_position;
    }

    public final String getServer_embed() {
        return this.server_embed;
    }

    public final String getLink() {
        return this.link;
    }

    public final String getLanguage() {
        return this.language;
    }

    public final int getAnime_id() {
        return this.anime_id;
    }

    public final int getEpisode_number() {
        return this.episode_number;
    }

    private static /* synthetic */ SelectServersForPlayer copy$default$5114a4fe(SelectServersForPlayer selectServersForPlayer, int i, String str, int i2, String str2, String str3, String str4, int i3, int i4, int i5) {
        if ((i5 & 1) != 0) {
            i = selectServersForPlayer.player_id;
        }
        if ((i5 & 2) != 0) {
            str = selectServersForPlayer.server_name;
        }
        if ((i5 & 4) != 0) {
            i2 = selectServersForPlayer.server_position;
        }
        if ((i5 & 8) != 0) {
            str2 = selectServersForPlayer.server_embed;
        }
        if ((i5 & 16) != 0) {
            str3 = selectServersForPlayer.link;
        }
        if ((i5 & 32) != 0) {
            str4 = selectServersForPlayer.language;
        }
        if ((i5 & 64) != 0) {
            i3 = selectServersForPlayer.anime_id;
        }
        if ((i5 & 128) != 0) {
            i4 = selectServersForPlayer.episode_number;
        }
        String str5 = str;
        String str6 = str3;
        String str7 = str4;
        Intrinsics.checkNotNullParameter(str5, "server_name");
        Intrinsics.checkNotNullParameter(str6, "link");
        Intrinsics.checkNotNullParameter(str7, "language");
        return new SelectServersForPlayer(i, str5, i2, str2, str6, str7, i3, i4);
    }
}
