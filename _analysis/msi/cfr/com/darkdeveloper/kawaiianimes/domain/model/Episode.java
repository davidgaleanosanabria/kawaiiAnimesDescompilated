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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u00a2\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\tH\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0007H\u00c6\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0007H\u00c6\u0001J\u0014\u0010\u001d\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001f\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010 \u001a\u00020\u0007H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012\u00ca\u0001\f\b\"\u0012\b\b#\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006!"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "", "id", "", "number", "animeId", "createdAt", "", "adRewarded", "", "updatedAt", "<init>", "(IIILjava/lang/String;ZLjava/lang/String;)V", "getId", "()I", "getNumber", "getAnimeId", "getCreatedAt", "()Ljava/lang/String;", "getAdRewarded", "()Z", "getUpdatedAt", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class Episode {
    private final int id;
    private final int number;
    private final int animeId;
    private final String createdAt;
    private final boolean adRewarded;
    private final String updatedAt;
    @JvmField
    public static final int $stable;

    /*
     * WARNING - void declaration
     */
    public Episode(int id, int number, int animeId, String createdAt, boolean adRewarded, String updatedAt) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)createdAt, (String)"createdAt");
        Intrinsics.checkNotNullParameter((Object)updatedAt, (String)"updatedAt");
        this.id = var1_1;
        this.number = var2_2;
        this.animeId = var3_3;
        this.createdAt = createdAt;
        this.adRewarded = adRewarded;
        this.updatedAt = updatedAt;
    }

    public /* synthetic */ Episode(int n, int n2, int n3, String string2, boolean bl, String string3, int n4) {
        this(n, n2, n3, string2, false, string3);
    }

    public final int getId() {
        return this.id;
    }

    public final int getNumber() {
        return this.number;
    }

    public final int getAnimeId() {
        return this.animeId;
    }

    public final String getCreatedAt() {
        return this.createdAt;
    }

    public final boolean getAdRewarded() {
        return this.adRewarded;
    }

    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    private int component1() {
        return this.id;
    }

    private int component2() {
        return this.number;
    }

    private int component3() {
        return this.animeId;
    }

    private String component4() {
        return this.createdAt;
    }

    private boolean component5() {
        return this.adRewarded;
    }

    private String component6() {
        return this.updatedAt;
    }

    /*
     * WARNING - void declaration
     */
    private static Episode copy(int id, int number, int animeId, String createdAt, boolean adRewarded, String updatedAt) {
        void var3_3;
        void var2_2;
        void var1_1;
        int n;
        Intrinsics.checkNotNullParameter((Object)createdAt, (String)"createdAt");
        Intrinsics.checkNotNullParameter((Object)updatedAt, (String)"updatedAt");
        return new Episode(n, (int)var1_1, (int)var2_2, (String)var3_3, adRewarded, updatedAt);
    }

    private static /* synthetic */ Episode copy$default$214218ad(Episode episode, int n, int n2, int n3, String string2, boolean bl, String string3, int n4) {
        if ((n4 & 1) != 0) {
            n = episode.id;
        }
        if ((n4 & 2) != 0) {
            n2 = episode.number;
        }
        if ((n4 & 4) != 0) {
            n3 = episode.animeId;
        }
        if ((n4 & 8) != 0) {
            string2 = episode.createdAt;
        }
        if ((n4 & 0x10) != 0) {
            bl = episode.adRewarded;
        }
        if ((n4 & 0x20) != 0) {
            string3 = episode.updatedAt;
        }
        int n5 = n;
        int n6 = n2;
        String string4 = string3;
        boolean bl2 = bl;
        String string5 = string2;
        n2 = n3;
        n = n6;
        int n7 = n5;
        Intrinsics.checkNotNullParameter((Object)string5, (String)"createdAt");
        Intrinsics.checkNotNullParameter((Object)string4, (String)"updatedAt");
        return new Episode(n7, n, n2, string5, bl2, string4);
    }

    public final String toString() {
        return "Episode(id=" + this.id + ", number=" + this.number + ", animeId=" + this.animeId + ", createdAt=" + this.createdAt + ", adRewarded=" + this.adRewarded + ", updatedAt=" + this.updatedAt + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.id);
        n = n * 31 + Integer.hashCode(this.number);
        n = n * 31 + Integer.hashCode(this.animeId);
        n = n * 31 + this.createdAt.hashCode();
        n = n * 31 + Boolean.hashCode(this.adRewarded);
        n = n * 31 + this.updatedAt.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        Episode episode;
        if (this == other) {
            return true;
        }
        if (!(other instanceof Episode)) {
            return false;
        }
        episode = episode;
        if (this.id != episode.id) {
            return false;
        }
        if (this.number != episode.number) {
            return false;
        }
        if (this.animeId != episode.animeId) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.createdAt, (Object)episode.createdAt)) {
            return false;
        }
        if (this.adRewarded != episode.adRewarded) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.updatedAt, (Object)episode.updatedAt);
    }
}

