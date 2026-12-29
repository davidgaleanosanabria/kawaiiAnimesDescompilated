/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.data.local;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0003\u00a2\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003JO\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010!\u001a\u00020\"H\u00d6\u0081\u0004J\n\u0010#\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e\u00a8\u0006$"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/local/CatalogSyncBaseline;", "", "episodeId", "", "episodeUpdatedAt", "", "episodeUpdatedId", "animeUpdatedAt", "animeId", "playerUpdatedAt", "playerId", "<init>", "(JLjava/lang/String;JLjava/lang/String;JLjava/lang/String;J)V", "getEpisodeId", "()J", "getEpisodeUpdatedAt", "()Ljava/lang/String;", "getEpisodeUpdatedId", "getAnimeUpdatedAt", "getAnimeId", "getPlayerUpdatedAt", "getPlayerId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp"})
final class CatalogSyncBaseline {
    private final long episodeId;
    private final String episodeUpdatedAt;
    private final long episodeUpdatedId;
    private final String animeUpdatedAt;
    private final long animeId;
    private final String playerUpdatedAt;
    private final long playerId;

    /*
     * WARNING - void declaration
     */
    public CatalogSyncBaseline(long episodeId, String episodeUpdatedAt, long episodeUpdatedId, String animeUpdatedAt, long animeId, String playerUpdatedAt, long playerId) {
        void var3_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)episodeUpdatedAt, (String)"episodeUpdatedAt");
        Intrinsics.checkNotNullParameter((Object)animeUpdatedAt, (String)"animeUpdatedAt");
        Intrinsics.checkNotNullParameter((Object)playerUpdatedAt, (String)"playerUpdatedAt");
        this.episodeId = var1_1;
        this.episodeUpdatedAt = var3_2;
        this.episodeUpdatedId = episodeUpdatedId;
        this.animeUpdatedAt = animeUpdatedAt;
        this.animeId = animeId;
        this.playerUpdatedAt = playerUpdatedAt;
        this.playerId = playerId;
    }

    public final long getEpisodeId() {
        return this.episodeId;
    }

    public final String getEpisodeUpdatedAt() {
        return this.episodeUpdatedAt;
    }

    public final long getEpisodeUpdatedId() {
        return this.episodeUpdatedId;
    }

    public final String getAnimeUpdatedAt() {
        return this.animeUpdatedAt;
    }

    public final long getAnimeId() {
        return this.animeId;
    }

    public final String getPlayerUpdatedAt() {
        return this.playerUpdatedAt;
    }

    public final long getPlayerId() {
        return this.playerId;
    }

    private long component1() {
        return this.episodeId;
    }

    private String component2() {
        return this.episodeUpdatedAt;
    }

    private long component3() {
        return this.episodeUpdatedId;
    }

    private String component4() {
        return this.animeUpdatedAt;
    }

    private long component5() {
        return this.animeId;
    }

    private String component6() {
        return this.playerUpdatedAt;
    }

    private long component7() {
        return this.playerId;
    }

    /*
     * WARNING - void declaration
     */
    private static CatalogSyncBaseline copy(long episodeId, String episodeUpdatedAt, long episodeUpdatedId, String animeUpdatedAt, long animeId, String playerUpdatedAt, long playerId) {
        void var3_2;
        void var2_1;
        long l;
        Intrinsics.checkNotNullParameter((Object)episodeUpdatedAt, (String)"episodeUpdatedAt");
        Intrinsics.checkNotNullParameter((Object)animeUpdatedAt, (String)"animeUpdatedAt");
        Intrinsics.checkNotNullParameter((Object)playerUpdatedAt, (String)"playerUpdatedAt");
        return new CatalogSyncBaseline(l, (String)var2_1, (long)var3_2, animeUpdatedAt, animeId, playerUpdatedAt, playerId);
    }

    private static /* synthetic */ CatalogSyncBaseline copy$default$1da36ab2(CatalogSyncBaseline object, long l, String string2, long l2, String string3, long l3, String string4, long l4, int n) {
        if ((n & 1) != 0) {
            l = ((CatalogSyncBaseline)object).episodeId;
        }
        if ((n & 2) != 0) {
            string2 = ((CatalogSyncBaseline)object).episodeUpdatedAt;
        }
        if ((n & 4) != 0) {
            l2 = ((CatalogSyncBaseline)object).episodeUpdatedId;
        }
        if ((n & 8) != 0) {
            string3 = ((CatalogSyncBaseline)object).animeUpdatedAt;
        }
        if ((n & 0x10) != 0) {
            l3 = ((CatalogSyncBaseline)object).animeId;
        }
        if ((n & 0x20) != 0) {
            string4 = ((CatalogSyncBaseline)object).playerUpdatedAt;
        }
        if ((n & 0x40) != 0) {
            l4 = ((CatalogSyncBaseline)object).playerId;
        }
        long l5 = l4;
        String string5 = string4;
        long l6 = l3;
        String string6 = string3;
        long l7 = l2;
        object = string2;
        long l8 = l;
        Intrinsics.checkNotNullParameter((Object)object, (String)"episodeUpdatedAt");
        Intrinsics.checkNotNullParameter((Object)string6, (String)"animeUpdatedAt");
        Intrinsics.checkNotNullParameter((Object)string5, (String)"playerUpdatedAt");
        return new CatalogSyncBaseline(l8, (String)object, l7, string6, l6, string5, l5);
    }

    public final String toString() {
        return "CatalogSyncBaseline(episodeId=" + this.episodeId + ", episodeUpdatedAt=" + this.episodeUpdatedAt + ", episodeUpdatedId=" + this.episodeUpdatedId + ", animeUpdatedAt=" + this.animeUpdatedAt + ", animeId=" + this.animeId + ", playerUpdatedAt=" + this.playerUpdatedAt + ", playerId=" + this.playerId + ")";
    }

    public final int hashCode() {
        int n = Long.hashCode(this.episodeId);
        n = n * 31 + this.episodeUpdatedAt.hashCode();
        n = n * 31 + Long.hashCode(this.episodeUpdatedId);
        n = n * 31 + this.animeUpdatedAt.hashCode();
        n = n * 31 + Long.hashCode(this.animeId);
        n = n * 31 + this.playerUpdatedAt.hashCode();
        n = n * 31 + Long.hashCode(this.playerId);
        return n;
    }

    public final boolean equals(Object other) {
        CatalogSyncBaseline catalogSyncBaseline;
        if (this == other) {
            return true;
        }
        if (!(other instanceof CatalogSyncBaseline)) {
            return false;
        }
        catalogSyncBaseline = catalogSyncBaseline;
        if (this.episodeId != catalogSyncBaseline.episodeId) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.episodeUpdatedAt, (Object)catalogSyncBaseline.episodeUpdatedAt)) {
            return false;
        }
        if (this.episodeUpdatedId != catalogSyncBaseline.episodeUpdatedId) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.animeUpdatedAt, (Object)catalogSyncBaseline.animeUpdatedAt)) {
            return false;
        }
        if (this.animeId != catalogSyncBaseline.animeId) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.playerUpdatedAt, (Object)catalogSyncBaseline.playerUpdatedAt)) {
            return false;
        }
        return this.playerId == catalogSyncBaseline.playerId;
    }
}

