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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b2\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001:\u0001NB\u00b5\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0019\u0010\u001aJ\t\u00104\u001a\u00020\u0003H\u00c6\u0003J\t\u00105\u001a\u00020\u0005H\u00c6\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010;\u001a\u00020\u0005H\u00c6\u0003J\t\u0010<\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010?\u001a\u00020\u0010H\u00c6\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010A\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010B\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010-J\u0010\u0010C\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010-J\u000b\u0010D\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010E\u001a\u00020\u0017H\u00c6\u0003J\t\u0010F\u001a\u00020\u0005H\u00c6\u0003J\u00e2\u0001\u0010G\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u0005H\u00c6\u0001\u00a2\u0006\u0002\u0010HJ\u0014\u0010I\u001a\u00020J2\b\u0010K\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010L\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010M\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001eR\u0011\u0010\u000b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001eR\u0011\u0010\f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001cR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001eR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001eR\u0011\u0010\u0012\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001cR\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010.\u001a\u0004\b,\u0010-R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010.\u001a\u0004\b/\u0010-R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001eR\u0011\u0010\u0016\u001a\u00020\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0011\u0010\u0018\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b3\u0010\u001e\u00ca\u0001\f\bP\u0012\b\bQ\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006O"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/AnimeEntity;", "", "id", "", "name", "", "name_alternative", "poster", "banner", "overview", "aired", "type", "status", "genres", "rating", "vote_average", "", "season", "broadcast", "prequel", "sequel", "related", "views", "", "updated_at", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;DLjava/lang/String;ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;JLjava/lang/String;)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getName_alternative", "getPoster", "getBanner", "getOverview", "getAired", "getType", "getStatus", "getGenres", "getRating", "getVote_average", "()D", "getSeason", "getBroadcast", "getPrequel", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSequel", "getRelated", "getViews", "()J", "getUpdated_at", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;DLjava/lang/String;ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;JLjava/lang/String;)Lcom/darkdeveloper/kawaiianimes/db/AnimeEntity;", "equals", "", "other", "hashCode", "toString", "Adapter", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class AnimeEntity {
    private final int id;
    private final String name;
    private final String name_alternative;
    private final String poster;
    private final String banner;
    private final String overview;
    private final String aired;
    private final String type;
    private final int status;
    private final String genres;
    private final String rating;
    private final double vote_average;
    private final String season;
    private final int broadcast;
    private final Integer prequel;
    private final Integer sequel;
    private final String related;
    private final long views;
    private final String updated_at;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public AnimeEntity(int id, String name, String name_alternative, String poster, String banner, String overview, String aired, String type, int status, String genres, String rating, double vote_average, String season, int broadcast, Integer prequel, Integer sequel, String related, long views, String updated_at) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)type, (String)"type");
        Intrinsics.checkNotNullParameter((Object)updated_at, (String)"updated_at");
        this.id = var1_1;
        this.name = var2_2;
        this.name_alternative = var3_3;
        this.poster = poster;
        this.banner = banner;
        this.overview = overview;
        this.aired = aired;
        this.type = type;
        this.status = status;
        this.genres = genres;
        this.rating = rating;
        this.vote_average = vote_average;
        this.season = season;
        this.broadcast = broadcast;
        this.prequel = prequel;
        this.sequel = sequel;
        this.related = related;
        this.views = views;
        this.updated_at = updated_at;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getName_alternative() {
        return this.name_alternative;
    }

    public final String getPoster() {
        return this.poster;
    }

    public final String getBanner() {
        return this.banner;
    }

    public final String getOverview() {
        return this.overview;
    }

    public final String getAired() {
        return this.aired;
    }

    public final String getType() {
        return this.type;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getGenres() {
        return this.genres;
    }

    public final String getRating() {
        return this.rating;
    }

    public final double getVote_average() {
        return this.vote_average;
    }

    public final String getSeason() {
        return this.season;
    }

    public final int getBroadcast() {
        return this.broadcast;
    }

    public final Integer getPrequel() {
        return this.prequel;
    }

    public final Integer getSequel() {
        return this.sequel;
    }

    public final String getRelated() {
        return this.related;
    }

    public final long getViews() {
        return this.views;
    }

    public final String getUpdated_at() {
        return this.updated_at;
    }

    private int component1() {
        return this.id;
    }

    private String component2() {
        return this.name;
    }

    private String component3() {
        return this.name_alternative;
    }

    private String component4() {
        return this.poster;
    }

    private String component5() {
        return this.banner;
    }

    private String component6() {
        return this.overview;
    }

    private String component7() {
        return this.aired;
    }

    private String component8() {
        return this.type;
    }

    private int component9() {
        return this.status;
    }

    private String component10() {
        return this.genres;
    }

    private String component11() {
        return this.rating;
    }

    private double component12() {
        return this.vote_average;
    }

    private String component13() {
        return this.season;
    }

    private int component14() {
        return this.broadcast;
    }

    private Integer component15() {
        return this.prequel;
    }

    private Integer component16() {
        return this.sequel;
    }

    private String component17() {
        return this.related;
    }

    private long component18() {
        return this.views;
    }

    private String component19() {
        return this.updated_at;
    }

    /*
     * WARNING - void declaration
     */
    private static AnimeEntity copy(int id, String name, String name_alternative, String poster, String banner, String overview, String aired, String type, int status, String genres, String rating, double vote_average, String season, int broadcast, Integer prequel, Integer sequel, String related, long views, String updated_at) {
        void var3_3;
        void var2_2;
        void var1_1;
        int n;
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)type, (String)"type");
        Intrinsics.checkNotNullParameter((Object)updated_at, (String)"updated_at");
        return new AnimeEntity(n, (String)var1_1, (String)var2_2, (String)var3_3, banner, overview, aired, type, status, genres, rating, vote_average, season, broadcast, prequel, sequel, related, views, updated_at);
    }

    private static /* synthetic */ AnimeEntity copy$default$50fca267(AnimeEntity animeEntity, int n, String string2, String string3, String string4, String string5, String string6, String string7, String string8, int n2, String string9, String string10, double d, String object, int n3, Integer object2, Integer n4, String string11, long l, String string12, int n5) {
        if ((n5 & 1) != 0) {
            n = animeEntity.id;
        }
        if ((n5 & 2) != 0) {
            string2 = animeEntity.name;
        }
        if ((n5 & 4) != 0) {
            string3 = animeEntity.name_alternative;
        }
        if ((n5 & 8) != 0) {
            string4 = animeEntity.poster;
        }
        if ((n5 & 0x10) != 0) {
            string5 = animeEntity.banner;
        }
        if ((n5 & 0x20) != 0) {
            string6 = animeEntity.overview;
        }
        if ((n5 & 0x40) != 0) {
            string7 = animeEntity.aired;
        }
        if ((n5 & 0x80) != 0) {
            string8 = animeEntity.type;
        }
        if ((n5 & 0x100) != 0) {
            n2 = animeEntity.status;
        }
        if ((n5 & 0x200) != 0) {
            string9 = animeEntity.genres;
        }
        if ((n5 & 0x400) != 0) {
            string10 = animeEntity.rating;
        }
        if ((n5 & 0x800) != 0) {
            d = animeEntity.vote_average;
        }
        if ((n5 & 0x1000) != 0) {
            object = animeEntity.season;
        }
        if ((n5 & 0x2000) != 0) {
            n3 = animeEntity.broadcast;
        }
        if ((n5 & 0x4000) != 0) {
            object2 = animeEntity.prequel;
        }
        if ((n5 & 0x8000) != 0) {
            n4 = animeEntity.sequel;
        }
        if ((n5 & 0x10000) != 0) {
            string11 = animeEntity.related;
        }
        if ((n5 & 0x20000) != 0) {
            l = animeEntity.views;
        }
        if ((n5 & 0x40000) != 0) {
            string12 = animeEntity.updated_at;
        }
        String string13 = string2;
        String string14 = string3;
        String string15 = string4;
        String string16 = string5;
        String string17 = string6;
        String string18 = string7;
        String string19 = string9;
        String string20 = string10;
        String string21 = object;
        Integer n6 = object2;
        object2 = string12;
        long l2 = l;
        String string22 = string11;
        object = n4;
        Integer n7 = n6;
        int n8 = n3;
        string10 = string21;
        double d2 = d;
        string9 = string20;
        String string23 = string19;
        int n9 = n2;
        string7 = string8;
        string6 = string18;
        string5 = string17;
        string4 = string16;
        string3 = string15;
        string2 = string14;
        String string24 = string13;
        int n10 = n;
        Intrinsics.checkNotNullParameter((Object)string24, (String)"name");
        Intrinsics.checkNotNullParameter((Object)string7, (String)"type");
        Intrinsics.checkNotNullParameter((Object)object2, (String)"updated_at");
        return new AnimeEntity(n10, string24, string2, string3, string4, string5, string6, string7, n9, string23, string9, d2, string10, n8, n7, (Integer)object, string22, l2, (String)object2);
    }

    public final String toString() {
        return "AnimeEntity(id=" + this.id + ", name=" + this.name + ", name_alternative=" + this.name_alternative + ", poster=" + this.poster + ", banner=" + this.banner + ", overview=" + this.overview + ", aired=" + this.aired + ", type=" + this.type + ", status=" + this.status + ", genres=" + this.genres + ", rating=" + this.rating + ", vote_average=" + this.vote_average + ", season=" + this.season + ", broadcast=" + this.broadcast + ", prequel=" + this.prequel + ", sequel=" + this.sequel + ", related=" + this.related + ", views=" + this.views + ", updated_at=" + this.updated_at + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.id);
        n = n * 31 + this.name.hashCode();
        n = n * 31 + (this.name_alternative == null ? 0 : this.name_alternative.hashCode());
        n = n * 31 + (this.poster == null ? 0 : this.poster.hashCode());
        n = n * 31 + (this.banner == null ? 0 : this.banner.hashCode());
        n = n * 31 + (this.overview == null ? 0 : this.overview.hashCode());
        n = n * 31 + (this.aired == null ? 0 : this.aired.hashCode());
        n = n * 31 + this.type.hashCode();
        n = n * 31 + Integer.hashCode(this.status);
        n = n * 31 + (this.genres == null ? 0 : this.genres.hashCode());
        n = n * 31 + (this.rating == null ? 0 : this.rating.hashCode());
        n = n * 31 + Double.hashCode(this.vote_average);
        n = n * 31 + (this.season == null ? 0 : this.season.hashCode());
        n = n * 31 + Integer.hashCode(this.broadcast);
        n = n * 31 + (this.prequel == null ? 0 : ((Object)this.prequel).hashCode());
        n = n * 31 + (this.sequel == null ? 0 : ((Object)this.sequel).hashCode());
        n = n * 31 + (this.related == null ? 0 : this.related.hashCode());
        n = n * 31 + Long.hashCode(this.views);
        n = n * 31 + this.updated_at.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        AnimeEntity animeEntity;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnimeEntity)) {
            return false;
        }
        animeEntity = animeEntity;
        if (this.id != animeEntity.id) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)animeEntity.name)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name_alternative, (Object)animeEntity.name_alternative)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.poster, (Object)animeEntity.poster)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.banner, (Object)animeEntity.banner)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.overview, (Object)animeEntity.overview)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.aired, (Object)animeEntity.aired)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.type, (Object)animeEntity.type)) {
            return false;
        }
        if (this.status != animeEntity.status) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.genres, (Object)animeEntity.genres)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.rating, (Object)animeEntity.rating)) {
            return false;
        }
        if (Double.compare(this.vote_average, animeEntity.vote_average) != 0) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.season, (Object)animeEntity.season)) {
            return false;
        }
        if (this.broadcast != animeEntity.broadcast) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.prequel, (Object)animeEntity.prequel)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.sequel, (Object)animeEntity.sequel)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.related, (Object)animeEntity.related)) {
            return false;
        }
        if (this.views != animeEntity.views) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.updated_at, (Object)animeEntity.updated_at);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001Bk\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\r\u00ca\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0012"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/AnimeEntity$Adapter;", "", "idAdapter", "Lapp/cash/sqldelight/ColumnAdapter;", "", "", "statusAdapter", "broadcastAdapter", "prequelAdapter", "sequelAdapter", "<init>", "(Lapp/cash/sqldelight/ColumnAdapter;Lapp/cash/sqldelight/ColumnAdapter;Lapp/cash/sqldelight/ColumnAdapter;Lapp/cash/sqldelight/ColumnAdapter;Lapp/cash/sqldelight/ColumnAdapter;)V", "getIdAdapter", "()Lapp/cash/sqldelight/ColumnAdapter;", "getStatusAdapter", "getBroadcastAdapter", "getPrequelAdapter", "getSequelAdapter", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Adapter {
        private final ColumnAdapter<Integer, Long> idAdapter;
        private final ColumnAdapter<Integer, Long> statusAdapter;
        private final ColumnAdapter<Integer, Long> broadcastAdapter;
        private final ColumnAdapter<Integer, Long> prequelAdapter;
        private final ColumnAdapter<Integer, Long> sequelAdapter;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public Adapter(ColumnAdapter<Integer, Long> idAdapter, ColumnAdapter<Integer, Long> statusAdapter, ColumnAdapter<Integer, Long> broadcastAdapter, ColumnAdapter<Integer, Long> prequelAdapter, ColumnAdapter<Integer, Long> sequelAdapter) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter(idAdapter, (String)"idAdapter");
            Intrinsics.checkNotNullParameter(statusAdapter, (String)"statusAdapter");
            Intrinsics.checkNotNullParameter(broadcastAdapter, (String)"broadcastAdapter");
            Intrinsics.checkNotNullParameter(prequelAdapter, (String)"prequelAdapter");
            Intrinsics.checkNotNullParameter(sequelAdapter, (String)"sequelAdapter");
            this.idAdapter = var1_1;
            this.statusAdapter = var2_2;
            this.broadcastAdapter = var3_3;
            this.prequelAdapter = prequelAdapter;
            this.sequelAdapter = sequelAdapter;
        }

        public final ColumnAdapter<Integer, Long> getIdAdapter() {
            return this.idAdapter;
        }

        public final ColumnAdapter<Integer, Long> getStatusAdapter() {
            return this.statusAdapter;
        }

        public final ColumnAdapter<Integer, Long> getBroadcastAdapter() {
            return this.broadcastAdapter;
        }

        public final ColumnAdapter<Integer, Long> getPrequelAdapter() {
            return this.prequelAdapter;
        }

        public final ColumnAdapter<Integer, Long> getSequelAdapter() {
            return this.sequelAdapter;
        }
    }
}

