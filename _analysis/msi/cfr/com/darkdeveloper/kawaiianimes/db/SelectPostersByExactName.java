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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00ca\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0014"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/SelectPostersByExactName;", "", "id", "", "poster", "", "<init>", "(ILjava/lang/String;)V", "getId", "()I", "getPoster", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class SelectPostersByExactName {
    private final int id;
    private final String poster;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public SelectPostersByExactName(int id, String poster) {
        void var2_2;
        void var1_1;
        this.id = var1_1;
        this.poster = var2_2;
    }

    private int getId() {
        return this.id;
    }

    public final String getPoster() {
        return this.poster;
    }

    private int component1() {
        return this.id;
    }

    private String component2() {
        return this.poster;
    }

    /*
     * WARNING - void declaration
     */
    private static SelectPostersByExactName copy(int id, String poster) {
        void var1_1;
        int n;
        return new SelectPostersByExactName(n, (String)var1_1);
    }

    private static /* synthetic */ SelectPostersByExactName copy$default$61873471(SelectPostersByExactName selectPostersByExactName2, int n, String string2, int n2) {
        if ((n2 & 1) != 0) {
            n = selectPostersByExactName2.id;
        }
        if ((n2 & 2) != 0) {
            string2 = selectPostersByExactName2.poster;
        }
        String string3 = string2;
        int n3 = n;
        return new SelectPostersByExactName(n3, string3);
    }

    public final String toString() {
        return "SelectPostersByExactName(id=" + this.id + ", poster=" + this.poster + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.id);
        n = n * 31 + (this.poster == null ? 0 : this.poster.hashCode());
        return n;
    }

    public final boolean equals(Object other) {
        SelectPostersByExactName selectPostersByExactName2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectPostersByExactName)) {
            return false;
        }
        selectPostersByExactName2 = selectPostersByExactName2;
        if (this.id != selectPostersByExactName2.id) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.poster, (Object)selectPostersByExactName2.poster);
    }
}

