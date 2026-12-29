package com.darkdeveloper.kawaiianimes.domain.repository;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SyncRepository.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/repository/SyncCursors.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fÊ\u0001\f\b!\u0012\b\b\"\u0012\u0004\b\u0003\u0010\u0002¨\u0006 "}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncCursors;", "", "lastEpisodeId", "", "lastAnimeUpdatedAt", "", "lastAnimeId", "lastPlayerUpdatedAt", "lastPlayerId", "lastEpisodeUpdatedAt", "<init>", "(ILjava/lang/String;ILjava/lang/String;ILjava/lang/String;)V", "getLastEpisodeId", "()I", "getLastAnimeUpdatedAt", "()Ljava/lang/String;", "getLastAnimeId", "getLastPlayerUpdatedAt", "getLastPlayerId", "getLastEpisodeUpdatedAt", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class SyncCursors {
    private final int lastEpisodeId;
    private final String lastAnimeUpdatedAt;
    private final int lastAnimeId;
    private final String lastPlayerUpdatedAt;
    private final int lastPlayerId;
    private final String lastEpisodeUpdatedAt;

    @JvmField
    private static int $stable;

    private int component1() {
        return this.lastEpisodeId;
    }

    private String component2() {
        return this.lastAnimeUpdatedAt;
    }

    private int component3() {
        return this.lastAnimeId;
    }

    private String component4() {
        return this.lastPlayerUpdatedAt;
    }

    private int component5() {
        return this.lastPlayerId;
    }

    private String component6() {
        return this.lastEpisodeUpdatedAt;
    }

    private static SyncCursors copy(int lastEpisodeId, String lastAnimeUpdatedAt, int lastAnimeId, String lastPlayerUpdatedAt, int lastPlayerId, String lastEpisodeUpdatedAt) {
        Intrinsics.checkNotNullParameter(lastAnimeUpdatedAt, "lastAnimeUpdatedAt");
        Intrinsics.checkNotNullParameter(lastPlayerUpdatedAt, "lastPlayerUpdatedAt");
        Intrinsics.checkNotNullParameter(lastEpisodeUpdatedAt, "lastEpisodeUpdatedAt");
        return new SyncCursors(lastEpisodeId, lastAnimeUpdatedAt, lastAnimeId, lastPlayerUpdatedAt, lastPlayerId, lastEpisodeUpdatedAt);
    }

    public final String toString() {
        return "SyncCursors(lastEpisodeId=" + this.lastEpisodeId + ", lastAnimeUpdatedAt=" + this.lastAnimeUpdatedAt + ", lastAnimeId=" + this.lastAnimeId + ", lastPlayerUpdatedAt=" + this.lastPlayerUpdatedAt + ", lastPlayerId=" + this.lastPlayerId + ", lastEpisodeUpdatedAt=" + this.lastEpisodeUpdatedAt + ")";
    }

    public final int hashCode() {
        return (((((((((Integer.hashCode(this.lastEpisodeId) * 31) + this.lastAnimeUpdatedAt.hashCode()) * 31) + Integer.hashCode(this.lastAnimeId)) * 31) + this.lastPlayerUpdatedAt.hashCode()) * 31) + Integer.hashCode(this.lastPlayerId)) * 31) + this.lastEpisodeUpdatedAt.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SyncCursors)) {
            return false;
        }
        SyncCursors syncCursors = (SyncCursors) other;
        return this.lastEpisodeId == syncCursors.lastEpisodeId && Intrinsics.areEqual(this.lastAnimeUpdatedAt, syncCursors.lastAnimeUpdatedAt) && this.lastAnimeId == syncCursors.lastAnimeId && Intrinsics.areEqual(this.lastPlayerUpdatedAt, syncCursors.lastPlayerUpdatedAt) && this.lastPlayerId == syncCursors.lastPlayerId && Intrinsics.areEqual(this.lastEpisodeUpdatedAt, syncCursors.lastEpisodeUpdatedAt);
    }

    public SyncCursors() {
        this(0, null, 0, null, 0, null, 63);
    }

    public SyncCursors(int lastEpisodeId, String lastAnimeUpdatedAt, int lastAnimeId, String lastPlayerUpdatedAt, int lastPlayerId, String lastEpisodeUpdatedAt) {
        Intrinsics.checkNotNullParameter(lastAnimeUpdatedAt, "lastAnimeUpdatedAt");
        Intrinsics.checkNotNullParameter(lastPlayerUpdatedAt, "lastPlayerUpdatedAt");
        Intrinsics.checkNotNullParameter(lastEpisodeUpdatedAt, "lastEpisodeUpdatedAt");
        this.lastEpisodeId = lastEpisodeId;
        this.lastAnimeUpdatedAt = lastAnimeUpdatedAt;
        this.lastAnimeId = lastAnimeId;
        this.lastPlayerUpdatedAt = lastPlayerUpdatedAt;
        this.lastPlayerId = lastPlayerId;
        this.lastEpisodeUpdatedAt = lastEpisodeUpdatedAt;
    }

    public final int getLastEpisodeId() {
        return this.lastEpisodeId;
    }

    private /* synthetic */ SyncCursors(int i, String str, int i2, String str2, int i3, String str3, int i4) {
        this(0, "1970-01-01", 0, "1970-01-01", 0, "1970-01-01");
    }

    public final String getLastAnimeUpdatedAt() {
        return this.lastAnimeUpdatedAt;
    }

    public final int getLastAnimeId() {
        return this.lastAnimeId;
    }

    public final String getLastPlayerUpdatedAt() {
        return this.lastPlayerUpdatedAt;
    }

    public final int getLastPlayerId() {
        return this.lastPlayerId;
    }

    public final String getLastEpisodeUpdatedAt() {
        return this.lastEpisodeUpdatedAt;
    }

    private static /* synthetic */ SyncCursors copy$default$1aa5d36f(SyncCursors syncCursors, int i, String str, int i2, String str2, int i3, String str3, int i4) {
        if ((i4 & 1) != 0) {
            i = syncCursors.lastEpisodeId;
        }
        if ((i4 & 2) != 0) {
            str = syncCursors.lastAnimeUpdatedAt;
        }
        if ((i4 & 4) != 0) {
            i2 = syncCursors.lastAnimeId;
        }
        if ((i4 & 8) != 0) {
            str2 = syncCursors.lastPlayerUpdatedAt;
        }
        if ((i4 & 16) != 0) {
            i3 = syncCursors.lastPlayerId;
        }
        if ((i4 & 32) != 0) {
            str3 = syncCursors.lastEpisodeUpdatedAt;
        }
        String str4 = str;
        String str5 = str2;
        String str6 = str3;
        Intrinsics.checkNotNullParameter(str4, "lastAnimeUpdatedAt");
        Intrinsics.checkNotNullParameter(str5, "lastPlayerUpdatedAt");
        Intrinsics.checkNotNullParameter(str6, "lastEpisodeUpdatedAt");
        return new SyncCursors(i, str4, i2, str5, i3, str6);
    }
}
