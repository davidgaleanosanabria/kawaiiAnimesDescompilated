package com.darkdeveloper.kawaiianimes.domain.model;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Genre.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/model/Genre.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0018\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0012J\u0010\u0010\u001a\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0012JB\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\"\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0007\u001a\u00020\b¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u00020\b¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0012Ê\u0001\f\b%\u0012\b\b&\u0012\u0004\b\u0003\u0010\u0002¨\u0006$"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/model/Genre;", "", "id", "", "name", "", "slug", "colorStart", "Landroidx/compose/ui/graphics/Color;", "colorEnd", "<init>", "(ILjava/lang/String;Ljava/lang/String;JJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getSlug", "getColorStart-0d7_KjU", "()J", "J", "getColorEnd-0d7_KjU", "component1", "component2", "component3", "component4", "component4-0d7_KjU", "component5", "component5-0d7_KjU", "copy", "copy-jZ3TX3s", "(ILjava/lang/String;Ljava/lang/String;JJ)Lcom/darkdeveloper/kawaiianimes/domain/model/Genre;", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class Genre {
    private final int id;
    private final String name;
    private final String slug;
    private final long colorStart;
    private final long colorEnd;

    @JvmField
    public static final int $stable = 0;

    private int component1() {
        return this.id;
    }

    private String component2() {
        return this.name;
    }

    private String component3() {
        return this.slug;
    }

    /* JADX INFO: renamed from: component4-0d7_KjU, reason: not valid java name */
    private long m575component40d7_KjU() {
        return this.colorStart;
    }

    /* JADX INFO: renamed from: component5-0d7_KjU, reason: not valid java name */
    private long m576component50d7_KjU() {
        return this.colorEnd;
    }

    /* JADX INFO: renamed from: copy-jZ3TX3s, reason: not valid java name */
    private static Genre m577copyjZ3TX3s(int id, String name, String slug, long colorStart, long colorEnd) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(slug, "slug");
        return new Genre(id, name, slug, colorStart, colorEnd, (byte) 0);
    }

    public final String toString() {
        return "Genre(id=" + this.id + ", name=" + this.name + ", slug=" + this.slug + ", colorStart=" + Color.toString-impl(this.colorStart) + ", colorEnd=" + Color.toString-impl(this.colorEnd) + ")";
    }

    public final int hashCode() {
        return (((((((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + this.slug.hashCode()) * 31) + Color.hashCode-impl(this.colorStart)) * 31) + Color.hashCode-impl(this.colorEnd);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Genre)) {
            return false;
        }
        Genre genre = (Genre) other;
        return this.id == genre.id && Intrinsics.areEqual(this.name, genre.name) && Intrinsics.areEqual(this.slug, genre.slug) && Color.equals-impl0(this.colorStart, genre.colorStart) && Color.equals-impl0(this.colorEnd, genre.colorEnd);
    }

    public /* synthetic */ Genre(int id, String name, String slug, long colorStart, long colorEnd, byte b) {
        this(id, name, slug, colorStart, colorEnd);
    }

    private Genre(int id, String name, String slug, long colorStart, long colorEnd) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(slug, "slug");
        this.id = id;
        this.name = name;
        this.slug = slug;
        this.colorStart = colorStart;
        this.colorEnd = colorEnd;
    }

    private int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSlug() {
        return this.slug;
    }

    /* JADX INFO: renamed from: getColorStart-0d7_KjU, reason: not valid java name */
    public final long m573getColorStart0d7_KjU() {
        return this.colorStart;
    }

    /* JADX INFO: renamed from: getColorEnd-0d7_KjU, reason: not valid java name */
    public final long m574getColorEnd0d7_KjU() {
        return this.colorEnd;
    }

    /* JADX INFO: renamed from: copy-jZ3TX3s$default$38e15e13, reason: not valid java name */
    private static /* synthetic */ Genre m578copyjZ3TX3s$default$38e15e13(Genre genre, int i, String str, String str2, long j, long j2, int i2) {
        if ((i2 & 1) != 0) {
            i = genre.id;
        }
        if ((i2 & 2) != 0) {
            str = genre.name;
        }
        if ((i2 & 4) != 0) {
            str2 = genre.slug;
        }
        if ((i2 & 8) != 0) {
            j = genre.colorStart;
        }
        if ((i2 & 16) != 0) {
            j2 = genre.colorEnd;
        }
        String str3 = str;
        String str4 = str2;
        Intrinsics.checkNotNullParameter(str3, "name");
        Intrinsics.checkNotNullParameter(str4, "slug");
        return new Genre(i, str3, str4, j, j2, (byte) 0);
    }
}
