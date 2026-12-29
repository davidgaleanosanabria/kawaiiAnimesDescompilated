package com.darkdeveloper.kawaiianimes.domain.model;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProfileAnimeItem.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/model/ProfileAnimeItem.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003JS\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0014\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fÊ\u0001\f\b&\u0012\b\b'\u0012\u0004\b\u0003\u0010\u0002¨\u0006%"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAnimeItem;", "", "animeId", "", "name", "", "nameAlternative", "poster", "updatedAt", "type", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeType;", "episodeCount", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeType;I)V", "getAnimeId", "()I", "getName", "()Ljava/lang/String;", "getNameAlternative", "getPoster", "getUpdatedAt", "getType", "()Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeType;", "getEpisodeCount", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class ProfileAnimeItem {
    private final int animeId;
    private final String name;
    private final String nameAlternative;
    private final String poster;
    private final String updatedAt;
    private final AnimeType type;
    private final int episodeCount;

    @JvmField
    public static final int $stable = 0;

    private int component1() {
        return this.animeId;
    }

    private String component2() {
        return this.name;
    }

    private String component3() {
        return this.nameAlternative;
    }

    private String component4() {
        return this.poster;
    }

    private String component5() {
        return this.updatedAt;
    }

    private AnimeType component6() {
        return this.type;
    }

    private int component7() {
        return this.episodeCount;
    }

    private static ProfileAnimeItem copy(int animeId, String name, String nameAlternative, String poster, String updatedAt, AnimeType type, int episodeCount) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        Intrinsics.checkNotNullParameter(type, "type");
        return new ProfileAnimeItem(animeId, name, nameAlternative, poster, updatedAt, type, episodeCount);
    }

    public final String toString() {
        return "ProfileAnimeItem(animeId=" + this.animeId + ", name=" + this.name + ", nameAlternative=" + this.nameAlternative + ", poster=" + this.poster + ", updatedAt=" + this.updatedAt + ", type=" + this.type + ", episodeCount=" + this.episodeCount + ")";
    }

    public final int hashCode() {
        return (((((((((((Integer.hashCode(this.animeId) * 31) + this.name.hashCode()) * 31) + (this.nameAlternative == null ? 0 : this.nameAlternative.hashCode())) * 31) + (this.poster == null ? 0 : this.poster.hashCode())) * 31) + this.updatedAt.hashCode()) * 31) + this.type.hashCode()) * 31) + Integer.hashCode(this.episodeCount);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileAnimeItem)) {
            return false;
        }
        ProfileAnimeItem profileAnimeItem = (ProfileAnimeItem) other;
        return this.animeId == profileAnimeItem.animeId && Intrinsics.areEqual(this.name, profileAnimeItem.name) && Intrinsics.areEqual(this.nameAlternative, profileAnimeItem.nameAlternative) && Intrinsics.areEqual(this.poster, profileAnimeItem.poster) && Intrinsics.areEqual(this.updatedAt, profileAnimeItem.updatedAt) && this.type == profileAnimeItem.type && this.episodeCount == profileAnimeItem.episodeCount;
    }

    public ProfileAnimeItem(int animeId, String name, String nameAlternative, String poster, String updatedAt, AnimeType type, int episodeCount) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        Intrinsics.checkNotNullParameter(type, "type");
        this.animeId = animeId;
        this.name = name;
        this.nameAlternative = nameAlternative;
        this.poster = poster;
        this.updatedAt = updatedAt;
        this.type = type;
        this.episodeCount = episodeCount;
    }

    private /* synthetic */ ProfileAnimeItem(int i, String str, String str2, String str3, String str4, AnimeType animeType, int i2, int i3) {
        this(i, str, (i3 & 4) != 0 ? null : str2, str3, str4, (i3 & 32) != 0 ? AnimeType.UNKNOWN : animeType, (i3 & 64) != 0 ? 0 : i2);
    }

    public final int getAnimeId() {
        return this.animeId;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNameAlternative() {
        return this.nameAlternative;
    }

    public final String getPoster() {
        return this.poster;
    }

    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    public final AnimeType getType() {
        return this.type;
    }

    public final int getEpisodeCount() {
        return this.episodeCount;
    }

    private static /* synthetic */ ProfileAnimeItem copy$default$6e553c33(ProfileAnimeItem profileAnimeItem, int i, String str, String str2, String str3, String str4, AnimeType animeType, int i2, int i3) {
        if ((i3 & 1) != 0) {
            i = profileAnimeItem.animeId;
        }
        if ((i3 & 2) != 0) {
            str = profileAnimeItem.name;
        }
        if ((i3 & 4) != 0) {
            str2 = profileAnimeItem.nameAlternative;
        }
        if ((i3 & 8) != 0) {
            str3 = profileAnimeItem.poster;
        }
        if ((i3 & 16) != 0) {
            str4 = profileAnimeItem.updatedAt;
        }
        if ((i3 & 32) != 0) {
            animeType = profileAnimeItem.type;
        }
        if ((i3 & 64) != 0) {
            i2 = profileAnimeItem.episodeCount;
        }
        String str5 = str;
        String str6 = str4;
        AnimeType animeType2 = animeType;
        Intrinsics.checkNotNullParameter(str5, "name");
        Intrinsics.checkNotNullParameter(str6, "updatedAt");
        Intrinsics.checkNotNullParameter(animeType2, "type");
        return new ProfileAnimeItem(i, str5, str2, str3, str6, animeType2, i2);
    }
}
