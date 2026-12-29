/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.db;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J[\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010$\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010%\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f\u00ca\u0001\f\b'\u0012\b\b(\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006&"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/SelectServersForPlayer;", "", "player_id", "", "server_name", "", "server_position", "server_embed", "link", "language", "anime_id", "episode_number", "<init>", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V", "getPlayer_id", "()I", "getServer_name", "()Ljava/lang/String;", "getServer_position", "getServer_embed", "getLink", "getLanguage", "getAnime_id", "getEpisode_number", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class SelectServersForPlayer {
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

    /*
     * WARNING - void declaration
     */
    public SelectServersForPlayer(int player_id, String server_name, int server_position, String server_embed, String link, String language, int anime_id, int episode_number) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)server_name, (String)"server_name");
        Intrinsics.checkNotNullParameter((Object)link, (String)"link");
        Intrinsics.checkNotNullParameter((Object)language, (String)"language");
        this.player_id = var1_1;
        this.server_name = var2_2;
        this.server_position = var3_3;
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

    /*
     * WARNING - void declaration
     */
    private static SelectServersForPlayer copy(int player_id, String server_name, int server_position, String server_embed, String link, String language, int anime_id, int episode_number) {
        void var3_3;
        void var2_2;
        void var1_1;
        int n;
        Intrinsics.checkNotNullParameter((Object)server_name, (String)"server_name");
        Intrinsics.checkNotNullParameter((Object)link, (String)"link");
        Intrinsics.checkNotNullParameter((Object)language, (String)"language");
        return new SelectServersForPlayer(n, (String)var1_1, (int)var2_2, (String)var3_3, link, language, anime_id, episode_number);
    }

    private static /* synthetic */ SelectServersForPlayer copy$default$5114a4fe(SelectServersForPlayer selectServersForPlayer2, int n, String string2, int n2, String string3, String string4, String string5, int n3, int n4, int n5) {
        if ((n5 & 1) != 0) {
            n = selectServersForPlayer2.player_id;
        }
        if ((n5 & 2) != 0) {
            string2 = selectServersForPlayer2.server_name;
        }
        if ((n5 & 4) != 0) {
            n2 = selectServersForPlayer2.server_position;
        }
        if ((n5 & 8) != 0) {
            string3 = selectServersForPlayer2.server_embed;
        }
        if ((n5 & 0x10) != 0) {
            string4 = selectServersForPlayer2.link;
        }
        if ((n5 & 0x20) != 0) {
            string5 = selectServersForPlayer2.language;
        }
        if ((n5 & 0x40) != 0) {
            n3 = selectServersForPlayer2.anime_id;
        }
        if ((n5 & 0x80) != 0) {
            n4 = selectServersForPlayer2.episode_number;
        }
        String string6 = string3;
        String string7 = string4;
        int n6 = n3;
        n3 = n4;
        int n7 = n6;
        string4 = string5;
        string3 = string7;
        String string8 = string6;
        int n8 = n2;
        String string9 = string2;
        int n9 = n;
        Intrinsics.checkNotNullParameter((Object)string9, (String)"server_name");
        Intrinsics.checkNotNullParameter((Object)string3, (String)"link");
        Intrinsics.checkNotNullParameter((Object)string4, (String)"language");
        return new SelectServersForPlayer(n9, string9, n8, string8, string3, string4, n7, n3);
    }

    public final String toString() {
        return "SelectServersForPlayer(player_id=" + this.player_id + ", server_name=" + this.server_name + ", server_position=" + this.server_position + ", server_embed=" + this.server_embed + ", link=" + this.link + ", language=" + this.language + ", anime_id=" + this.anime_id + ", episode_number=" + this.episode_number + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.player_id);
        n = n * 31 + this.server_name.hashCode();
        n = n * 31 + Integer.hashCode(this.server_position);
        n = n * 31 + (this.server_embed == null ? 0 : this.server_embed.hashCode());
        n = n * 31 + this.link.hashCode();
        n = n * 31 + this.language.hashCode();
        n = n * 31 + Integer.hashCode(this.anime_id);
        n = n * 31 + Integer.hashCode(this.episode_number);
        return n;
    }

    public final boolean equals(Object other) {
        SelectServersForPlayer selectServersForPlayer2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectServersForPlayer)) {
            return false;
        }
        selectServersForPlayer2 = selectServersForPlayer2;
        if (this.player_id != selectServersForPlayer2.player_id) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.server_name, (Object)selectServersForPlayer2.server_name)) {
            return false;
        }
        if (this.server_position != selectServersForPlayer2.server_position) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.server_embed, (Object)selectServersForPlayer2.server_embed)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.link, (Object)selectServersForPlayer2.link)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.language, (Object)selectServersForPlayer2.language)) {
            return false;
        }
        if (this.anime_id != selectServersForPlayer2.anime_id) {
            return false;
        }
        return this.episode_number == selectServersForPlayer2.episode_number;
    }
}

