/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.domain.repository;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u00a2\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0005H\u00c6\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001e\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f\u00ca\u0001\f\b!\u0012\b\b\"\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006 "}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncCursors;", "", "lastEpisodeId", "", "lastAnimeUpdatedAt", "", "lastAnimeId", "lastPlayerUpdatedAt", "lastPlayerId", "lastEpisodeUpdatedAt", "<init>", "(ILjava/lang/String;ILjava/lang/String;ILjava/lang/String;)V", "getLastEpisodeId", "()I", "getLastAnimeUpdatedAt", "()Ljava/lang/String;", "getLastAnimeId", "getLastPlayerUpdatedAt", "getLastPlayerId", "getLastEpisodeUpdatedAt", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class SyncCursors {
    private final int lastEpisodeId;
    private final String lastAnimeUpdatedAt;
    private final int lastAnimeId;
    private final String lastPlayerUpdatedAt;
    private final int lastPlayerId;
    private final String lastEpisodeUpdatedAt;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public SyncCursors(int lastEpisodeId, String lastAnimeUpdatedAt, int lastAnimeId, String lastPlayerUpdatedAt, int lastPlayerId, String lastEpisodeUpdatedAt) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)lastAnimeUpdatedAt, (String)"lastAnimeUpdatedAt");
        Intrinsics.checkNotNullParameter((Object)lastPlayerUpdatedAt, (String)"lastPlayerUpdatedAt");
        Intrinsics.checkNotNullParameter((Object)lastEpisodeUpdatedAt, (String)"lastEpisodeUpdatedAt");
        this.lastEpisodeId = var1_1;
        this.lastAnimeUpdatedAt = var2_2;
        this.lastAnimeId = var3_3;
        this.lastPlayerUpdatedAt = lastPlayerUpdatedAt;
        this.lastPlayerId = lastPlayerId;
        this.lastEpisodeUpdatedAt = lastEpisodeUpdatedAt;
    }

    private /* synthetic */ SyncCursors(int n, String string2, int n2, String string3, int n3, String string4, int n4) {
        string2 = "1970-01-01";
        string3 = "1970-01-01";
        string4 = "1970-01-01";
        this(0, string2, 0, string3, 0, string4);
    }

    public final int getLastEpisodeId() {
        return this.lastEpisodeId;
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

    /*
     * WARNING - void declaration
     */
    private static SyncCursors copy(int lastEpisodeId, String lastAnimeUpdatedAt, int lastAnimeId, String lastPlayerUpdatedAt, int lastPlayerId, String lastEpisodeUpdatedAt) {
        void var3_3;
        void var2_2;
        void var1_1;
        int n;
        Intrinsics.checkNotNullParameter((Object)lastAnimeUpdatedAt, (String)"lastAnimeUpdatedAt");
        Intrinsics.checkNotNullParameter((Object)lastPlayerUpdatedAt, (String)"lastPlayerUpdatedAt");
        Intrinsics.checkNotNullParameter((Object)lastEpisodeUpdatedAt, (String)"lastEpisodeUpdatedAt");
        return new SyncCursors(n, (String)var1_1, (int)var2_2, (String)var3_3, lastPlayerId, lastEpisodeUpdatedAt);
    }

    private static /* synthetic */ SyncCursors copy$default$1aa5d36f(SyncCursors syncCursors, int n, String string2, int n2, String string3, int n3, String string4, int n4) {
        if ((n4 & 1) != 0) {
            n = syncCursors.lastEpisodeId;
        }
        if ((n4 & 2) != 0) {
            string2 = syncCursors.lastAnimeUpdatedAt;
        }
        if ((n4 & 4) != 0) {
            n2 = syncCursors.lastAnimeId;
        }
        if ((n4 & 8) != 0) {
            string3 = syncCursors.lastPlayerUpdatedAt;
        }
        if ((n4 & 0x10) != 0) {
            n3 = syncCursors.lastPlayerId;
        }
        if ((n4 & 0x20) != 0) {
            string4 = syncCursors.lastEpisodeUpdatedAt;
        }
        String string5 = string4;
        int n5 = n3;
        String string6 = string3;
        int n6 = n2;
        String string7 = string2;
        int n7 = n;
        Intrinsics.checkNotNullParameter((Object)string7, (String)"lastAnimeUpdatedAt");
        Intrinsics.checkNotNullParameter((Object)string6, (String)"lastPlayerUpdatedAt");
        Intrinsics.checkNotNullParameter((Object)string5, (String)"lastEpisodeUpdatedAt");
        return new SyncCursors(n7, string7, n6, string6, n5, string5);
    }

    public final String toString() {
        return "SyncCursors(lastEpisodeId=" + this.lastEpisodeId + ", lastAnimeUpdatedAt=" + this.lastAnimeUpdatedAt + ", lastAnimeId=" + this.lastAnimeId + ", lastPlayerUpdatedAt=" + this.lastPlayerUpdatedAt + ", lastPlayerId=" + this.lastPlayerId + ", lastEpisodeUpdatedAt=" + this.lastEpisodeUpdatedAt + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.lastEpisodeId);
        n = n * 31 + this.lastAnimeUpdatedAt.hashCode();
        n = n * 31 + Integer.hashCode(this.lastAnimeId);
        n = n * 31 + this.lastPlayerUpdatedAt.hashCode();
        n = n * 31 + Integer.hashCode(this.lastPlayerId);
        n = n * 31 + this.lastEpisodeUpdatedAt.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        SyncCursors syncCursors;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SyncCursors)) {
            return false;
        }
        syncCursors = syncCursors;
        if (this.lastEpisodeId != syncCursors.lastEpisodeId) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.lastAnimeUpdatedAt, (Object)syncCursors.lastAnimeUpdatedAt)) {
            return false;
        }
        if (this.lastAnimeId != syncCursors.lastAnimeId) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.lastPlayerUpdatedAt, (Object)syncCursors.lastPlayerUpdatedAt)) {
            return false;
        }
        if (this.lastPlayerId != syncCursors.lastPlayerId) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.lastEpisodeUpdatedAt, (Object)syncCursors.lastEpisodeUpdatedAt);
    }

    public SyncCursors() {
        this(0, null, 0, null, 0, null, 63);
    }
}

