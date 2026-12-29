/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  androidx.compose.ui.graphics.Color
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.domain.model;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0005H\u00c6\u0003J\u0010\u0010\u0018\u001a\u00020\bH\u00c6\u0003\u00a2\u0006\u0004\b\u0019\u0010\u0012J\u0010\u0010\u001a\u001a\u00020\bH\u00c6\u0003\u00a2\u0006\u0004\b\u001b\u0010\u0012JB\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bH\u00c6\u0001\u00a2\u0006\u0004\b\u001d\u0010\u001eJ\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\"\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010#\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0007\u001a\u00020\b\u00a2\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u00020\b\u00a2\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0012\u00ca\u0001\f\b%\u0012\b\b&\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006$"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/model/Genre;", "", "id", "", "name", "", "slug", "colorStart", "Landroidx/compose/ui/graphics/Color;", "colorEnd", "<init>", "(ILjava/lang/String;Ljava/lang/String;JJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getSlug", "getColorStart-0d7_KjU", "()J", "J", "getColorEnd-0d7_KjU", "component1", "component2", "component3", "component4", "component4-0d7_KjU", "component5", "component5-0d7_KjU", "copy", "copy-jZ3TX3s", "(ILjava/lang/String;Ljava/lang/String;JJ)Lcom/darkdeveloper/kawaiianimes/domain/model/Genre;", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class Genre {
    private final int id;
    private final String name;
    private final String slug;
    private final long colorStart;
    private final long colorEnd;
    @JvmField
    public static final int $stable;

    /*
     * WARNING - void declaration
     */
    private Genre(int id, String name, String slug, long colorStart, long colorEnd) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)slug, (String)"slug");
        this.id = var1_1;
        this.name = var2_2;
        this.slug = var3_3;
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

    public final long getColorStart-0d7_KjU() {
        return this.colorStart;
    }

    public final long getColorEnd-0d7_KjU() {
        return this.colorEnd;
    }

    private int component1() {
        return this.id;
    }

    private String component2() {
        return this.name;
    }

    private String component3() {
        return this.slug;
    }

    private long component4-0d7_KjU() {
        return this.colorStart;
    }

    private long component5-0d7_KjU() {
        return this.colorEnd;
    }

    /*
     * WARNING - void declaration
     */
    private static Genre copy-jZ3TX3s(int id, String name, String slug, long colorStart, long colorEnd) {
        void var3_3;
        void var2_2;
        void var1_1;
        int n;
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)slug, (String)"slug");
        return new Genre(n, (String)var1_1, (String)var2_2, (long)var3_3, colorEnd, 0);
    }

    private static /* synthetic */ Genre copy-jZ3TX3s$default$38e15e13(Genre genre, int n, String string2, String string3, long l, long l2, int n2) {
        if ((n2 & 1) != 0) {
            n = genre.id;
        }
        if ((n2 & 2) != 0) {
            string2 = genre.name;
        }
        if ((n2 & 4) != 0) {
            string3 = genre.slug;
        }
        if ((n2 & 8) != 0) {
            l = genre.colorStart;
        }
        if ((n2 & 0x10) != 0) {
            l2 = genre.colorEnd;
        }
        String string4 = string2;
        long l3 = l2;
        long l4 = l;
        string2 = string3;
        String string5 = string4;
        int n3 = n;
        Intrinsics.checkNotNullParameter((Object)string5, (String)"name");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"slug");
        return new Genre(n3, string5, string2, l4, l3, 0);
    }

    public final String toString() {
        return "Genre(id=" + this.id + ", name=" + this.name + ", slug=" + this.slug + ", colorStart=" + Color.toString-impl((long)this.colorStart) + ", colorEnd=" + Color.toString-impl((long)this.colorEnd) + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.id);
        n = n * 31 + this.name.hashCode();
        n = n * 31 + this.slug.hashCode();
        n = n * 31 + Color.hashCode-impl((long)this.colorStart);
        n = n * 31 + Color.hashCode-impl((long)this.colorEnd);
        return n;
    }

    public final boolean equals(Object other) {
        Genre genre;
        if (this == other) {
            return true;
        }
        if (!(other instanceof Genre)) {
            return false;
        }
        genre = genre;
        if (this.id != genre.id) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)genre.name)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.slug, (Object)genre.slug)) {
            return false;
        }
        if (!Color.equals-impl0((long)this.colorStart, (long)genre.colorStart)) {
            return false;
        }
        return Color.equals-impl0((long)this.colorEnd, (long)genre.colorEnd);
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ Genre(int id, String name, String slug, long colorStart, long colorEnd, byte by) {
        this((int)var1_1, (String)var2_2, (String)var3_3, colorStart, colorEnd);
        void var3_3;
        void var2_2;
        void var1_1;
    }
}

