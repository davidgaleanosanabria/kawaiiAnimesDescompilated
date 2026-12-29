package com.darkdeveloper.kawaiianimes.db;

import androidx.compose.runtime.internal.StabilityInferred;
import app.cash.sqldelight.ColumnAdapter;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EpisodeEntity.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/EpisodeEntity.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001:\u0001!B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u001d\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012Ê\u0001\f\b#\u0012\b\b$\u0012\u0004\b\u0003\u0010\u0002¨\u0006\""}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/EpisodeEntity;", "", "id", "", "number", "anime_id", "created_at", "", "ad_rewarded", "", "updated_at", "<init>", "(IIILjava/lang/String;ZLjava/lang/String;)V", "getId", "()I", "getNumber", "getAnime_id", "getCreated_at", "()Ljava/lang/String;", "getAd_rewarded", "()Z", "getUpdated_at", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "Adapter", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class EpisodeEntity {
    private final int id;
    private final int number;
    private final int anime_id;
    private final String created_at;
    private final boolean ad_rewarded;
    private final String updated_at;

    @JvmField
    private static int $stable;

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

    private static EpisodeEntity copy(int id, int number, int anime_id, String created_at, boolean ad_rewarded, String updated_at) {
        Intrinsics.checkNotNullParameter(created_at, "created_at");
        Intrinsics.checkNotNullParameter(updated_at, "updated_at");
        return new EpisodeEntity(id, number, anime_id, created_at, ad_rewarded, updated_at);
    }

    public final String toString() {
        return "EpisodeEntity(id=" + this.id + ", number=" + this.number + ", anime_id=" + this.anime_id + ", created_at=" + this.created_at + ", ad_rewarded=" + this.ad_rewarded + ", updated_at=" + this.updated_at + ")";
    }

    public final int hashCode() {
        return (((((((((Integer.hashCode(this.id) * 31) + Integer.hashCode(this.number)) * 31) + Integer.hashCode(this.anime_id)) * 31) + this.created_at.hashCode()) * 31) + Boolean.hashCode(this.ad_rewarded)) * 31) + this.updated_at.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EpisodeEntity)) {
            return false;
        }
        EpisodeEntity episodeEntity = (EpisodeEntity) other;
        return this.id == episodeEntity.id && this.number == episodeEntity.number && this.anime_id == episodeEntity.anime_id && Intrinsics.areEqual(this.created_at, episodeEntity.created_at) && this.ad_rewarded == episodeEntity.ad_rewarded && Intrinsics.areEqual(this.updated_at, episodeEntity.updated_at);
    }

    public EpisodeEntity(int id, int number, int anime_id, String created_at, boolean ad_rewarded, String updated_at) {
        Intrinsics.checkNotNullParameter(created_at, "created_at");
        Intrinsics.checkNotNullParameter(updated_at, "updated_at");
        this.id = id;
        this.number = number;
        this.anime_id = anime_id;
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

    /* JADX INFO: compiled from: EpisodeEntity.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/EpisodeEntity$Adapter.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001BC\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\b\u0010\tR\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bÊ\u0001\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u000e"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/EpisodeEntity$Adapter;", "", "idAdapter", "Lapp/cash/sqldelight/ColumnAdapter;", "", "", "numberAdapter", "anime_idAdapter", "<init>", "(Lapp/cash/sqldelight/ColumnAdapter;Lapp/cash/sqldelight/ColumnAdapter;Lapp/cash/sqldelight/ColumnAdapter;)V", "getIdAdapter", "()Lapp/cash/sqldelight/ColumnAdapter;", "getNumberAdapter", "getAnime_idAdapter", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final class Adapter {
        private final ColumnAdapter<Integer, Long> idAdapter;
        private final ColumnAdapter<Integer, Long> numberAdapter;
        private final ColumnAdapter<Integer, Long> anime_idAdapter;

        @JvmField
        private static int $stable;

        public Adapter(ColumnAdapter<Integer, Long> columnAdapter, ColumnAdapter<Integer, Long> columnAdapter2, ColumnAdapter<Integer, Long> columnAdapter3) {
            Intrinsics.checkNotNullParameter(columnAdapter, "idAdapter");
            Intrinsics.checkNotNullParameter(columnAdapter2, "numberAdapter");
            Intrinsics.checkNotNullParameter(columnAdapter3, "anime_idAdapter");
            this.idAdapter = columnAdapter;
            this.numberAdapter = columnAdapter2;
            this.anime_idAdapter = columnAdapter3;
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

    private static /* synthetic */ EpisodeEntity copy$default$2fa850f3(EpisodeEntity episodeEntity, int i, int i2, int i3, String str, boolean z, String str2, int i4) {
        if ((i4 & 1) != 0) {
            i = episodeEntity.id;
        }
        if ((i4 & 2) != 0) {
            i2 = episodeEntity.number;
        }
        if ((i4 & 4) != 0) {
            i3 = episodeEntity.anime_id;
        }
        if ((i4 & 8) != 0) {
            str = episodeEntity.created_at;
        }
        if ((i4 & 16) != 0) {
            z = episodeEntity.ad_rewarded;
        }
        if ((i4 & 32) != 0) {
            str2 = episodeEntity.updated_at;
        }
        String str3 = str;
        String str4 = str2;
        Intrinsics.checkNotNullParameter(str3, "created_at");
        Intrinsics.checkNotNullParameter(str4, "updated_at");
        return new EpisodeEntity(i, i2, i3, str3, z, str4);
    }
}
