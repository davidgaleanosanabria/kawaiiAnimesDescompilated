package com.darkdeveloper.kawaiianimes.db;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectByAnimeAndNumberWithAnime.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/SelectByAnimeAndNumberWithAnime.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b!\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003Jg\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010&\u001a\u00020\t2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010(\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010)\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015Ê\u0001\f\b+\u0012\b\b,\u0012\u0004\b\u0003\u0010\u0002¨\u0006*"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/SelectByAnimeAndNumberWithAnime;", "", "id", "", "number", "anime_id", "created_at", "", "ad_rewarded", "", "updated_at", "anime_name", "anime_poster", "anime_banner", "<init>", "(IIILjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()I", "getNumber", "getAnime_id", "getCreated_at", "()Ljava/lang/String;", "getAd_rewarded", "()Z", "getUpdated_at", "getAnime_name", "getAnime_poster", "getAnime_banner", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class SelectByAnimeAndNumberWithAnime {
    private final int id;
    private final int number;
    private final int anime_id;
    private final String created_at;
    private final boolean ad_rewarded;
    private final String updated_at;
    private final String anime_name;
    private final String anime_poster;
    private final String anime_banner;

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

    private String component7() {
        return this.anime_name;
    }

    private String component8() {
        return this.anime_poster;
    }

    private String component9() {
        return this.anime_banner;
    }

    private static SelectByAnimeAndNumberWithAnime copy(int id, int number, int anime_id, String created_at, boolean ad_rewarded, String updated_at, String anime_name, String anime_poster, String anime_banner) {
        Intrinsics.checkNotNullParameter(created_at, "created_at");
        Intrinsics.checkNotNullParameter(updated_at, "updated_at");
        Intrinsics.checkNotNullParameter(anime_name, "anime_name");
        return new SelectByAnimeAndNumberWithAnime(id, number, anime_id, created_at, ad_rewarded, updated_at, anime_name, anime_poster, anime_banner);
    }

    public final String toString() {
        return "SelectByAnimeAndNumberWithAnime(id=" + this.id + ", number=" + this.number + ", anime_id=" + this.anime_id + ", created_at=" + this.created_at + ", ad_rewarded=" + this.ad_rewarded + ", updated_at=" + this.updated_at + ", anime_name=" + this.anime_name + ", anime_poster=" + this.anime_poster + ", anime_banner=" + this.anime_banner + ")";
    }

    public final int hashCode() {
        return (((((((((((((((Integer.hashCode(this.id) * 31) + Integer.hashCode(this.number)) * 31) + Integer.hashCode(this.anime_id)) * 31) + this.created_at.hashCode()) * 31) + Boolean.hashCode(this.ad_rewarded)) * 31) + this.updated_at.hashCode()) * 31) + this.anime_name.hashCode()) * 31) + (this.anime_poster == null ? 0 : this.anime_poster.hashCode())) * 31) + (this.anime_banner == null ? 0 : this.anime_banner.hashCode());
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectByAnimeAndNumberWithAnime)) {
            return false;
        }
        SelectByAnimeAndNumberWithAnime selectByAnimeAndNumberWithAnime = (SelectByAnimeAndNumberWithAnime) other;
        return this.id == selectByAnimeAndNumberWithAnime.id && this.number == selectByAnimeAndNumberWithAnime.number && this.anime_id == selectByAnimeAndNumberWithAnime.anime_id && Intrinsics.areEqual(this.created_at, selectByAnimeAndNumberWithAnime.created_at) && this.ad_rewarded == selectByAnimeAndNumberWithAnime.ad_rewarded && Intrinsics.areEqual(this.updated_at, selectByAnimeAndNumberWithAnime.updated_at) && Intrinsics.areEqual(this.anime_name, selectByAnimeAndNumberWithAnime.anime_name) && Intrinsics.areEqual(this.anime_poster, selectByAnimeAndNumberWithAnime.anime_poster) && Intrinsics.areEqual(this.anime_banner, selectByAnimeAndNumberWithAnime.anime_banner);
    }

    public SelectByAnimeAndNumberWithAnime(int id, int number, int anime_id, String created_at, boolean ad_rewarded, String updated_at, String anime_name, String anime_poster, String anime_banner) {
        Intrinsics.checkNotNullParameter(created_at, "created_at");
        Intrinsics.checkNotNullParameter(updated_at, "updated_at");
        Intrinsics.checkNotNullParameter(anime_name, "anime_name");
        this.id = id;
        this.number = number;
        this.anime_id = anime_id;
        this.created_at = created_at;
        this.ad_rewarded = ad_rewarded;
        this.updated_at = updated_at;
        this.anime_name = anime_name;
        this.anime_poster = anime_poster;
        this.anime_banner = anime_banner;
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

    private boolean getAd_rewarded() {
        return this.ad_rewarded;
    }

    public final String getUpdated_at() {
        return this.updated_at;
    }

    public final String getAnime_name() {
        return this.anime_name;
    }

    public final String getAnime_poster() {
        return this.anime_poster;
    }

    public final String getAnime_banner() {
        return this.anime_banner;
    }

    private static /* synthetic */ SelectByAnimeAndNumberWithAnime copy$default$2729580b(SelectByAnimeAndNumberWithAnime selectByAnimeAndNumberWithAnime, int i, int i2, int i3, String str, boolean z, String str2, String str3, String str4, String str5, int i4) {
        if ((i4 & 1) != 0) {
            i = selectByAnimeAndNumberWithAnime.id;
        }
        if ((i4 & 2) != 0) {
            i2 = selectByAnimeAndNumberWithAnime.number;
        }
        if ((i4 & 4) != 0) {
            i3 = selectByAnimeAndNumberWithAnime.anime_id;
        }
        if ((i4 & 8) != 0) {
            str = selectByAnimeAndNumberWithAnime.created_at;
        }
        if ((i4 & 16) != 0) {
            z = selectByAnimeAndNumberWithAnime.ad_rewarded;
        }
        if ((i4 & 32) != 0) {
            str2 = selectByAnimeAndNumberWithAnime.updated_at;
        }
        if ((i4 & 64) != 0) {
            str3 = selectByAnimeAndNumberWithAnime.anime_name;
        }
        if ((i4 & 128) != 0) {
            str4 = selectByAnimeAndNumberWithAnime.anime_poster;
        }
        if ((i4 & 256) != 0) {
            str5 = selectByAnimeAndNumberWithAnime.anime_banner;
        }
        String str6 = str;
        String str7 = str2;
        String str8 = str3;
        Intrinsics.checkNotNullParameter(str6, "created_at");
        Intrinsics.checkNotNullParameter(str7, "updated_at");
        Intrinsics.checkNotNullParameter(str8, "anime_name");
        return new SelectByAnimeAndNumberWithAnime(i, i2, i3, str6, z, str7, str8, str4, str5);
    }
}
