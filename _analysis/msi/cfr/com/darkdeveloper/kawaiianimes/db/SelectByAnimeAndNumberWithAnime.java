/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.db;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b!\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001f\u001a\u00020\u0007H\u00c6\u0003J\t\u0010 \u001a\u00020\tH\u00c6\u0003J\t\u0010!\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\"\u001a\u00020\u0007H\u00c6\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003Jg\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001J\u0014\u0010&\u001a\u00020\t2\b\u0010'\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010(\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010)\u001a\u00020\u0007H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015\u00ca\u0001\f\b+\u0012\b\b,\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006*"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/SelectByAnimeAndNumberWithAnime;", "", "id", "", "number", "anime_id", "created_at", "", "ad_rewarded", "", "updated_at", "anime_name", "anime_poster", "anime_banner", "<init>", "(IIILjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()I", "getNumber", "getAnime_id", "getCreated_at", "()Ljava/lang/String;", "getAd_rewarded", "()Z", "getUpdated_at", "getAnime_name", "getAnime_poster", "getAnime_banner", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class SelectByAnimeAndNumberWithAnime {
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

    /*
     * WARNING - void declaration
     */
    public SelectByAnimeAndNumberWithAnime(int id, int number, int anime_id, String created_at, boolean ad_rewarded, String updated_at, String anime_name, String anime_poster, String anime_banner) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)created_at, (String)"created_at");
        Intrinsics.checkNotNullParameter((Object)updated_at, (String)"updated_at");
        Intrinsics.checkNotNullParameter((Object)anime_name, (String)"anime_name");
        this.id = var1_1;
        this.number = var2_2;
        this.anime_id = var3_3;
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

    /*
     * WARNING - void declaration
     */
    private static SelectByAnimeAndNumberWithAnime copy(int id, int number, int anime_id, String created_at, boolean ad_rewarded, String updated_at, String anime_name, String anime_poster, String anime_banner) {
        void var3_3;
        void var2_2;
        void var1_1;
        int n;
        Intrinsics.checkNotNullParameter((Object)created_at, (String)"created_at");
        Intrinsics.checkNotNullParameter((Object)updated_at, (String)"updated_at");
        Intrinsics.checkNotNullParameter((Object)anime_name, (String)"anime_name");
        return new SelectByAnimeAndNumberWithAnime(n, (int)var1_1, (int)var2_2, (String)var3_3, ad_rewarded, updated_at, anime_name, anime_poster, anime_banner);
    }

    private static /* synthetic */ SelectByAnimeAndNumberWithAnime copy$default$2729580b(SelectByAnimeAndNumberWithAnime selectByAnimeAndNumberWithAnime2, int n, int n2, int n3, String string2, boolean bl, String string3, String string4, String string5, String string6, int n4) {
        if ((n4 & 1) != 0) {
            n = selectByAnimeAndNumberWithAnime2.id;
        }
        if ((n4 & 2) != 0) {
            n2 = selectByAnimeAndNumberWithAnime2.number;
        }
        if ((n4 & 4) != 0) {
            n3 = selectByAnimeAndNumberWithAnime2.anime_id;
        }
        if ((n4 & 8) != 0) {
            string2 = selectByAnimeAndNumberWithAnime2.created_at;
        }
        if ((n4 & 0x10) != 0) {
            bl = selectByAnimeAndNumberWithAnime2.ad_rewarded;
        }
        if ((n4 & 0x20) != 0) {
            string3 = selectByAnimeAndNumberWithAnime2.updated_at;
        }
        if ((n4 & 0x40) != 0) {
            string4 = selectByAnimeAndNumberWithAnime2.anime_name;
        }
        if ((n4 & 0x80) != 0) {
            string5 = selectByAnimeAndNumberWithAnime2.anime_poster;
        }
        if ((n4 & 0x100) != 0) {
            string6 = selectByAnimeAndNumberWithAnime2.anime_banner;
        }
        int n5 = n;
        int n6 = n2;
        String string7 = string3;
        String string8 = string4;
        String string9 = string5;
        string5 = string6;
        string4 = string9;
        string3 = string8;
        String string10 = string7;
        boolean bl2 = bl;
        String string11 = string2;
        n2 = n3;
        n = n6;
        int n7 = n5;
        Intrinsics.checkNotNullParameter((Object)string11, (String)"created_at");
        Intrinsics.checkNotNullParameter((Object)string10, (String)"updated_at");
        Intrinsics.checkNotNullParameter((Object)string3, (String)"anime_name");
        return new SelectByAnimeAndNumberWithAnime(n7, n, n2, string11, bl2, string10, string3, string4, string5);
    }

    public final String toString() {
        return "SelectByAnimeAndNumberWithAnime(id=" + this.id + ", number=" + this.number + ", anime_id=" + this.anime_id + ", created_at=" + this.created_at + ", ad_rewarded=" + this.ad_rewarded + ", updated_at=" + this.updated_at + ", anime_name=" + this.anime_name + ", anime_poster=" + this.anime_poster + ", anime_banner=" + this.anime_banner + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.id);
        n = n * 31 + Integer.hashCode(this.number);
        n = n * 31 + Integer.hashCode(this.anime_id);
        n = n * 31 + this.created_at.hashCode();
        n = n * 31 + Boolean.hashCode(this.ad_rewarded);
        n = n * 31 + this.updated_at.hashCode();
        n = n * 31 + this.anime_name.hashCode();
        n = n * 31 + (this.anime_poster == null ? 0 : this.anime_poster.hashCode());
        n = n * 31 + (this.anime_banner == null ? 0 : this.anime_banner.hashCode());
        return n;
    }

    public final boolean equals(Object other) {
        SelectByAnimeAndNumberWithAnime selectByAnimeAndNumberWithAnime2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectByAnimeAndNumberWithAnime)) {
            return false;
        }
        selectByAnimeAndNumberWithAnime2 = selectByAnimeAndNumberWithAnime2;
        if (this.id != selectByAnimeAndNumberWithAnime2.id) {
            return false;
        }
        if (this.number != selectByAnimeAndNumberWithAnime2.number) {
            return false;
        }
        if (this.anime_id != selectByAnimeAndNumberWithAnime2.anime_id) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.created_at, (Object)selectByAnimeAndNumberWithAnime2.created_at)) {
            return false;
        }
        if (this.ad_rewarded != selectByAnimeAndNumberWithAnime2.ad_rewarded) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.updated_at, (Object)selectByAnimeAndNumberWithAnime2.updated_at)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.anime_name, (Object)selectByAnimeAndNumberWithAnime2.anime_name)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.anime_poster, (Object)selectByAnimeAndNumberWithAnime2.anime_poster)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.anime_banner, (Object)selectByAnimeAndNumberWithAnime2.anime_banner);
    }
}

