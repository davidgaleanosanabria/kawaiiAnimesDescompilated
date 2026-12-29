/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  app.cash.sqldelight.ColumnAdapter
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.db;

import androidx.compose.runtime.internal.StabilityInferred;
import app.cash.sqldelight.ColumnAdapter;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001:\u0001!B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0007\u00a2\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\tH\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0007H\u00c6\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0007H\u00c6\u0001J\u0014\u0010\u001d\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001f\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010 \u001a\u00020\u0007H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012\u00ca\u0001\f\b#\u0012\b\b$\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\""}, d2={"Lcom/darkdeveloper/kawaiianimes/db/EpisodeEntity;", "", "id", "", "number", "anime_id", "created_at", "", "ad_rewarded", "", "updated_at", "<init>", "(IIILjava/lang/String;ZLjava/lang/String;)V", "getId", "()I", "getNumber", "getAnime_id", "getCreated_at", "()Ljava/lang/String;", "getAd_rewarded", "()Z", "getUpdated_at", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "Adapter", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class EpisodeEntity {
    private final int id;
    private final int number;
    private final int anime_id;
    private final String created_at;
    private final boolean ad_rewarded;
    private final String updated_at;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public EpisodeEntity(int id, int number, int anime_id, String created_at, boolean ad_rewarded, String updated_at) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)created_at, (String)"created_at");
        Intrinsics.checkNotNullParameter((Object)updated_at, (String)"updated_at");
        this.id = var1_1;
        this.number = var2_2;
        this.anime_id = var3_3;
        this.created_at = created_at;
        this.ad_rewarded = ad_rewarded;
        this.updated_at = updated_at;
    }

    public final int getId() {
        return this.id;
    }

    public final int getNumber() {
        return this.number;
    }

    public final int getAnime_id() {
        return this.anime_id;
    }

    public final String getCreated_at() {
        return this.created_at;
    }

    public final boolean getAd_rewarded() {
        return this.ad_rewarded;
    }

    public final String getUpdated_at() {
        return this.updated_at;
    }

    private int component1() {
        return this.id;
    }

    private int component2() {
        return this.number;
    }

    private int component3() {
        return this.anime_id;
    }

    private String component4() {
        return this.created_at;
    }

    private boolean component5() {
        return this.ad_rewarded;
    }

    private String component6() {
        return this.updated_at;
    }

    /*
     * WARNING - void declaration
     */
    private static EpisodeEntity copy(int id, int number, int anime_id, String created_at, boolean ad_rewarded, String updated_at) {
        void var3_3;
        void var2_2;
        void var1_1;
        int n;
        Intrinsics.checkNotNullParameter((Object)created_at, (String)"created_at");
        Intrinsics.checkNotNullParameter((Object)updated_at, (String)"updated_at");
        return new EpisodeEntity(n, (int)var1_1, (int)var2_2, (String)var3_3, ad_rewarded, updated_at);
    }

    private static /* synthetic */ EpisodeEntity copy$default$2fa850f3(EpisodeEntity episodeEntity, int n, int n2, int n3, String string2, boolean bl, String string3, int n4) {
        if ((n4 & 1) != 0) {
            n = episodeEntity.id;
        }
        if ((n4 & 2) != 0) {
            n2 = episodeEntity.number;
        }
        if ((n4 & 4) != 0) {
            n3 = episodeEntity.anime_id;
        }
        if ((n4 & 8) != 0) {
            string2 = episodeEntity.created_at;
        }
        if ((n4 & 0x10) != 0) {
            bl = episodeEntity.ad_rewarded;
        }
        if ((n4 & 0x20) != 0) {
            string3 = episodeEntity.updated_at;
        }
        int n5 = n;
        int n6 = n2;
        String string4 = string3;
        boolean bl2 = bl;
        String string5 = string2;
        n2 = n3;
        n = n6;
        int n7 = n5;
        Intrinsics.checkNotNullParameter((Object)string5, (String)"created_at");
        Intrinsics.checkNotNullParameter((Object)string4, (String)"updated_at");
        return new EpisodeEntity(n7, n, n2, string5, bl2, string4);
    }

    public final String toString() {
        return "EpisodeEntity(id=" + this.id + ", number=" + this.number + ", anime_id=" + this.anime_id + ", created_at=" + this.created_at + ", ad_rewarded=" + this.ad_rewarded + ", updated_at=" + this.updated_at + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.id);
        n = n * 31 + Integer.hashCode(this.number);
        n = n * 31 + Integer.hashCode(this.anime_id);
        n = n * 31 + this.created_at.hashCode();
        n = n * 31 + Boolean.hashCode(this.ad_rewarded);
        n = n * 31 + this.updated_at.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        EpisodeEntity episodeEntity;
        if (this == other) {
            return true;
        }
        if (!(other instanceof EpisodeEntity)) {
            return false;
        }
        episodeEntity = episodeEntity;
        if (this.id != episodeEntity.id) {
            return false;
        }
        if (this.number != episodeEntity.number) {
            return false;
        }
        if (this.anime_id != episodeEntity.anime_id) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.created_at, (Object)episodeEntity.created_at)) {
            return false;
        }
        if (this.ad_rewarded != episodeEntity.ad_rewarded) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.updated_at, (Object)episodeEntity.updated_at);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001BC\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\u0004\b\b\u0010\tR\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000b\u00ca\u0001\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u000e"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/EpisodeEntity$Adapter;", "", "idAdapter", "Lapp/cash/sqldelight/ColumnAdapter;", "", "", "numberAdapter", "anime_idAdapter", "<init>", "(Lapp/cash/sqldelight/ColumnAdapter;Lapp/cash/sqldelight/ColumnAdapter;Lapp/cash/sqldelight/ColumnAdapter;)V", "getIdAdapter", "()Lapp/cash/sqldelight/ColumnAdapter;", "getNumberAdapter", "getAnime_idAdapter", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Adapter {
        private final ColumnAdapter<Integer, Long> idAdapter;
        private final ColumnAdapter<Integer, Long> numberAdapter;
        private final ColumnAdapter<Integer, Long> anime_idAdapter;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public Adapter(ColumnAdapter<Integer, Long> idAdapter, ColumnAdapter<Integer, Long> numberAdapter, ColumnAdapter<Integer, Long> anime_idAdapter) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter(idAdapter, (String)"idAdapter");
            Intrinsics.checkNotNullParameter(numberAdapter, (String)"numberAdapter");
            Intrinsics.checkNotNullParameter(anime_idAdapter, (String)"anime_idAdapter");
            this.idAdapter = var1_1;
            this.numberAdapter = var2_2;
            this.anime_idAdapter = var3_3;
        }

        public final ColumnAdapter<Integer, Long> getIdAdapter() {
            return this.idAdapter;
        }

        public final ColumnAdapter<Integer, Long> getNumberAdapter() {
            return this.numberAdapter;
        }

        public final ColumnAdapter<Integer, Long> getAnime_idAdapter() {
            return this.anime_idAdapter;
        }
    }
}

