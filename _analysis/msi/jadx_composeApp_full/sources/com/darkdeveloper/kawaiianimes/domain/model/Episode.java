package com.darkdeveloper.kawaiianimes.domain.model;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Episode.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/model/Episode.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u001d\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012Ê\u0001\f\b\"\u0012\b\b#\u0012\u0004\b\u0003\u0010\u0002¨\u0006!"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "", "id", "", "number", "animeId", "createdAt", "", "adRewarded", "", "updatedAt", "<init>", "(IIILjava/lang/String;ZLjava/lang/String;)V", "getId", "()I", "getNumber", "getAnimeId", "getCreatedAt", "()Ljava/lang/String;", "getAdRewarded", "()Z", "getUpdatedAt", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class Episode {
    private final int id;
    private final int number;
    private final int animeId;
    private final String createdAt;
    private final boolean adRewarded;
    private final String updatedAt;

    @JvmField
    public static final int $stable = 0;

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

    private static Episode copy(int id, int number, int animeId, String createdAt, boolean adRewarded, String updatedAt) {
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        return new Episode(id, number, animeId, createdAt, adRewarded, updatedAt);
    }

    public final String toString() {
        return "Episode(id=" + this.id + ", number=" + this.number + ", animeId=" + this.animeId + ", createdAt=" + this.createdAt + ", adRewarded=" + this.adRewarded + ", updatedAt=" + this.updatedAt + ")";
    }

    public final int hashCode() {
        return (((((((((Integer.hashCode(this.id) * 31) + Integer.hashCode(this.number)) * 31) + Integer.hashCode(this.animeId)) * 31) + this.createdAt.hashCode()) * 31) + Boolean.hashCode(this.adRewarded)) * 31) + this.updatedAt.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Episode)) {
            return false;
        }
        Episode episode = (Episode) other;
        return this.id == episode.id && this.number == episode.number && this.animeId == episode.animeId && Intrinsics.areEqual(this.createdAt, episode.createdAt) && this.adRewarded == episode.adRewarded && Intrinsics.areEqual(this.updatedAt, episode.updatedAt);
    }

    public Episode(int id, int number, int animeId, String createdAt, boolean adRewarded, String updatedAt) {
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        this.id = id;
        this.number = number;
        this.animeId = animeId;
        this.createdAt = createdAt;
        this.adRewarded = adRewarded;
        this.updatedAt = updatedAt;
    }

    public /* synthetic */ Episode(int i, int i2, int i3, String str, boolean z, String str2, int i4) {
        this(i, i2, i3, str, false, str2);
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

    private static /* synthetic */ Episode copy$default$214218ad(Episode episode, int i, int i2, int i3, String str, boolean z, String str2, int i4) {
        if ((i4 & 1) != 0) {
            i = episode.id;
        }
        if ((i4 & 2) != 0) {
            i2 = episode.number;
        }
        if ((i4 & 4) != 0) {
            i3 = episode.animeId;
        }
        if ((i4 & 8) != 0) {
            str = episode.createdAt;
        }
        if ((i4 & 16) != 0) {
            z = episode.adRewarded;
        }
        if ((i4 & 32) != 0) {
            str2 = episode.updatedAt;
        }
        String str3 = str;
        String str4 = str2;
        Intrinsics.checkNotNullParameter(str3, "createdAt");
        Intrinsics.checkNotNullParameter(str4, "updatedAt");
        return new Episode(i, i2, i3, str3, z, str4);
    }
}
