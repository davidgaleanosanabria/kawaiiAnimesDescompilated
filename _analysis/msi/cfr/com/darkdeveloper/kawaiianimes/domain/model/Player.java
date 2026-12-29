/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.domain.model;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u00a2\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0005H\u00c6\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001e\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f\u00ca\u0001\f\b!\u0012\b\b\"\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006 "}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/model/Player;", "", "id", "", "link", "", "language", "serverId", "episodeId", "updatedAt", "<init>", "(ILjava/lang/String;Ljava/lang/String;IILjava/lang/String;)V", "getId", "()I", "getLink", "()Ljava/lang/String;", "getLanguage", "getServerId", "getEpisodeId", "getUpdatedAt", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class Player {
    private final int id;
    private final String link;
    private final String language;
    private final int serverId;
    private final int episodeId;
    private final String updatedAt;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public Player(int id, String link, String language, int serverId, int episodeId, String updatedAt) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)link, (String)"link");
        Intrinsics.checkNotNullParameter((Object)language, (String)"language");
        Intrinsics.checkNotNullParameter((Object)updatedAt, (String)"updatedAt");
        this.id = var1_1;
        this.link = var2_2;
        this.language = var3_3;
        this.serverId = serverId;
        this.episodeId = episodeId;
        this.updatedAt = updatedAt;
    }

    private /* synthetic */ Player(int n, String string2, String string3, int n2, int n3, String string4, int n4) {
        if ((n4 & 0x20) != 0) {
            string4 = "";
        }
        this(n, string2, string3, n2, n3, string4);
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

    /*
     * WARNING - void declaration
     */
    private static Player copy(int id, String link, String language, int serverId, int episodeId, String updatedAt) {
        void var3_3;
        void var2_2;
        void var1_1;
        int n;
        Intrinsics.checkNotNullParameter((Object)link, (String)"link");
        Intrinsics.checkNotNullParameter((Object)language, (String)"language");
        Intrinsics.checkNotNullParameter((Object)updatedAt, (String)"updatedAt");
        return new Player(n, (String)var1_1, (String)var2_2, (int)var3_3, episodeId, updatedAt);
    }

    private static /* synthetic */ Player copy$default$450a1e83(Player player, int n, String string2, String string3, int n2, int n3, String string4, int n4) {
        if ((n4 & 1) != 0) {
            n = player.id;
        }
        if ((n4 & 2) != 0) {
            string2 = player.link;
        }
        if ((n4 & 4) != 0) {
            string3 = player.language;
        }
        if ((n4 & 8) != 0) {
            n2 = player.serverId;
        }
        if ((n4 & 0x10) != 0) {
            n3 = player.episodeId;
        }
        if ((n4 & 0x20) != 0) {
            string4 = player.updatedAt;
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
        Intrinsics.checkNotNullParameter((Object)string6, (String)"updatedAt");
        return new Player(n7, string7, string2, n6, n2, string6);
    }

    public final String toString() {
        return "Player(id=" + this.id + ", link=" + this.link + ", language=" + this.language + ", serverId=" + this.serverId + ", episodeId=" + this.episodeId + ", updatedAt=" + this.updatedAt + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.id);
        n = n * 31 + this.link.hashCode();
        n = n * 31 + this.language.hashCode();
        n = n * 31 + Integer.hashCode(this.serverId);
        n = n * 31 + Integer.hashCode(this.episodeId);
        n = n * 31 + this.updatedAt.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        Player player;
        if (this == other) {
            return true;
        }
        if (!(other instanceof Player)) {
            return false;
        }
        player = player;
        if (this.id != player.id) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.link, (Object)player.link)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.language, (Object)player.language)) {
            return false;
        }
        if (this.serverId != player.serverId) {
            return false;
        }
        if (this.episodeId != player.episodeId) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.updatedAt, (Object)player.updatedAt);
    }
}

