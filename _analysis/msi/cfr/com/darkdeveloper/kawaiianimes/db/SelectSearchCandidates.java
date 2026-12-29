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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\tH\u00c6\u0003J?\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\tH\u00c6\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001d\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013\u00ca\u0001\f\b \u0012\b\b!\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u001f"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/SelectSearchCandidates;", "", "id", "", "name", "", "name_alternative", "genres", "views", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getName_alternative", "getGenres", "getViews", "()J", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class SelectSearchCandidates {
    private final int id;
    private final String name;
    private final String name_alternative;
    private final String genres;
    private final long views;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public SelectSearchCandidates(int id, String name, String name_alternative, String genres, long views) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        this.id = var1_1;
        this.name = var2_2;
        this.name_alternative = var3_3;
        this.genres = genres;
        this.views = views;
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

    public final String getGenres() {
        return this.genres;
    }

    public final long getViews() {
        return this.views;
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
        return this.genres;
    }

    private long component5() {
        return this.views;
    }

    /*
     * WARNING - void declaration
     */
    private static SelectSearchCandidates copy(int id, String name, String name_alternative, String genres, long views) {
        void var3_3;
        void var2_2;
        void var1_1;
        int n;
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        return new SelectSearchCandidates(n, (String)var1_1, (String)var2_2, (String)var3_3, views);
    }

    private static /* synthetic */ SelectSearchCandidates copy$default$6d4f15f1(SelectSearchCandidates selectSearchCandidates2, int n, String string2, String string3, String string4, long l, int n2) {
        if ((n2 & 1) != 0) {
            n = selectSearchCandidates2.id;
        }
        if ((n2 & 2) != 0) {
            string2 = selectSearchCandidates2.name;
        }
        if ((n2 & 4) != 0) {
            string3 = selectSearchCandidates2.name_alternative;
        }
        if ((n2 & 8) != 0) {
            string4 = selectSearchCandidates2.genres;
        }
        if ((n2 & 0x10) != 0) {
            l = selectSearchCandidates2.views;
        }
        String string5 = string2;
        String string6 = string3;
        long l2 = l;
        string3 = string4;
        string2 = string6;
        String string7 = string5;
        int n3 = n;
        Intrinsics.checkNotNullParameter((Object)string7, (String)"name");
        return new SelectSearchCandidates(n3, string7, string2, string3, l2);
    }

    public final String toString() {
        return "SelectSearchCandidates(id=" + this.id + ", name=" + this.name + ", name_alternative=" + this.name_alternative + ", genres=" + this.genres + ", views=" + this.views + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.id);
        n = n * 31 + this.name.hashCode();
        n = n * 31 + (this.name_alternative == null ? 0 : this.name_alternative.hashCode());
        n = n * 31 + (this.genres == null ? 0 : this.genres.hashCode());
        n = n * 31 + Long.hashCode(this.views);
        return n;
    }

    public final boolean equals(Object other) {
        SelectSearchCandidates selectSearchCandidates2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectSearchCandidates)) {
            return false;
        }
        selectSearchCandidates2 = selectSearchCandidates2;
        if (this.id != selectSearchCandidates2.id) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)selectSearchCandidates2.name)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name_alternative, (Object)selectSearchCandidates2.name_alternative)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.genres, (Object)selectSearchCandidates2.genres)) {
            return false;
        }
        return this.views == selectSearchCandidates2.views;
    }
}

