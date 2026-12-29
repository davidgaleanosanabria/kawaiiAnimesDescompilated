package com.darkdeveloper.kawaiianimes.data.local;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DriverFactory.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/local/CatalogSyncBaseline.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003JO\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006$"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/local/CatalogSyncBaseline;", "", "episodeId", "", "episodeUpdatedAt", "", "episodeUpdatedId", "animeUpdatedAt", "animeId", "playerUpdatedAt", "playerId", "<init>", "(JLjava/lang/String;JLjava/lang/String;JLjava/lang/String;J)V", "getEpisodeId", "()J", "getEpisodeUpdatedAt", "()Ljava/lang/String;", "getEpisodeUpdatedId", "getAnimeUpdatedAt", "getAnimeId", "getPlayerUpdatedAt", "getPlayerId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp"})
final /* data */ class CatalogSyncBaseline {
    private final long episodeId;
    private final String episodeUpdatedAt;
    private final long episodeUpdatedId;
    private final String animeUpdatedAt;
    private final long animeId;
    private final String playerUpdatedAt;
    private final long playerId;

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

    private static CatalogSyncBaseline copy(long episodeId, String episodeUpdatedAt, long episodeUpdatedId, String animeUpdatedAt, long animeId, String playerUpdatedAt, long playerId) {
        Intrinsics.checkNotNullParameter(episodeUpdatedAt, "episodeUpdatedAt");
        Intrinsics.checkNotNullParameter(animeUpdatedAt, "animeUpdatedAt");
        Intrinsics.checkNotNullParameter(playerUpdatedAt, "playerUpdatedAt");
        return new CatalogSyncBaseline(episodeId, episodeUpdatedAt, episodeUpdatedId, animeUpdatedAt, animeId, playerUpdatedAt, playerId);
    }

    public final String toString() {
        long j = this.episodeId;
        String str = this.episodeUpdatedAt;
        long j2 = this.episodeUpdatedId;
        String str2 = this.animeUpdatedAt;
        long j3 = this.animeId;
        String str3 = this.playerUpdatedAt;
        long j4 = this.playerId;
        return "CatalogSyncBaseline(episodeId=" + j + ", episodeUpdatedAt=" + j + ", episodeUpdatedId=" + str + ", animeUpdatedAt=" + j2 + ", animeId=" + j + ", playerUpdatedAt=" + str2 + ", playerId=" + j3 + ")";
    }

    public final int hashCode() {
        return (((((((((((Long.hashCode(this.episodeId) * 31) + this.episodeUpdatedAt.hashCode()) * 31) + Long.hashCode(this.episodeUpdatedId)) * 31) + this.animeUpdatedAt.hashCode()) * 31) + Long.hashCode(this.animeId)) * 31) + this.playerUpdatedAt.hashCode()) * 31) + Long.hashCode(this.playerId);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CatalogSyncBaseline)) {
            return false;
        }
        CatalogSyncBaseline catalogSyncBaseline = (CatalogSyncBaseline) other;
        return this.episodeId == catalogSyncBaseline.episodeId && Intrinsics.areEqual(this.episodeUpdatedAt, catalogSyncBaseline.episodeUpdatedAt) && this.episodeUpdatedId == catalogSyncBaseline.episodeUpdatedId && Intrinsics.areEqual(this.animeUpdatedAt, catalogSyncBaseline.animeUpdatedAt) && this.animeId == catalogSyncBaseline.animeId && Intrinsics.areEqual(this.playerUpdatedAt, catalogSyncBaseline.playerUpdatedAt) && this.playerId == catalogSyncBaseline.playerId;
    }

    public CatalogSyncBaseline(long episodeId, String episodeUpdatedAt, long episodeUpdatedId, String animeUpdatedAt, long animeId, String playerUpdatedAt, long playerId) {
        Intrinsics.checkNotNullParameter(episodeUpdatedAt, "episodeUpdatedAt");
        Intrinsics.checkNotNullParameter(animeUpdatedAt, "animeUpdatedAt");
        Intrinsics.checkNotNullParameter(playerUpdatedAt, "playerUpdatedAt");
        this.episodeId = episodeId;
        this.episodeUpdatedAt = episodeUpdatedAt;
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

    private static /* synthetic */ CatalogSyncBaseline copy$default$1da36ab2(CatalogSyncBaseline catalogSyncBaseline, long j, String str, long j2, String str2, long j3, String str3, long j4, int i) {
        if ((i & 1) != 0) {
            j = catalogSyncBaseline.episodeId;
        }
        if ((i & 2) != 0) {
            str = catalogSyncBaseline.episodeUpdatedAt;
        }
        if ((i & 4) != 0) {
            j2 = catalogSyncBaseline.episodeUpdatedId;
        }
        if ((i & 8) != 0) {
            str2 = catalogSyncBaseline.animeUpdatedAt;
        }
        if ((i & 16) != 0) {
            j3 = catalogSyncBaseline.animeId;
        }
        if ((i & 32) != 0) {
            str3 = catalogSyncBaseline.playerUpdatedAt;
        }
        if ((i & 64) != 0) {
            j4 = catalogSyncBaseline.playerId;
        }
        String str4 = str;
        String str5 = str2;
        String str6 = str3;
        Intrinsics.checkNotNullParameter(str4, "episodeUpdatedAt");
        Intrinsics.checkNotNullParameter(str5, "animeUpdatedAt");
        Intrinsics.checkNotNullParameter(str6, "playerUpdatedAt");
        return new CatalogSyncBaseline(j, str4, j2, str5, j3, str6, j4);
    }
}
