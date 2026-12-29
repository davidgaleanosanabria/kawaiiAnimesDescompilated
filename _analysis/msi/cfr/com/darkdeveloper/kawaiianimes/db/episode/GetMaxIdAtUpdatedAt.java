/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.db.episode;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0007J\u001a\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010\u000bJ\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011H\u00d6\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007\u00ca\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0012"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/episode/GetMaxIdAtUpdatedAt;", "", "MAX", "", "<init>", "(Ljava/lang/Integer;)V", "getMAX", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "copy", "(Ljava/lang/Integer;)Lcom/darkdeveloper/kawaiianimes/db/episode/GetMaxIdAtUpdatedAt;", "equals", "", "other", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class GetMaxIdAtUpdatedAt {
    private final Integer MAX;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public GetMaxIdAtUpdatedAt(Integer MAX) {
        void var1_1;
        this.MAX = var1_1;
    }

    public final Integer getMAX() {
        return this.MAX;
    }

    private Integer component1() {
        return this.MAX;
    }

    private static GetMaxIdAtUpdatedAt copy(Integer MAX) {
        Integer n;
        return new GetMaxIdAtUpdatedAt(n);
    }

    private static /* synthetic */ GetMaxIdAtUpdatedAt copy$default$683b467d(GetMaxIdAtUpdatedAt object, Integer n, int n2) {
        if ((n2 & 1) != 0) {
            n = ((GetMaxIdAtUpdatedAt)object).MAX;
        }
        object = n;
        return new GetMaxIdAtUpdatedAt((Integer)object);
    }

    public final String toString() {
        return "GetMaxIdAtUpdatedAt(MAX=" + this.MAX + ")";
    }

    public final int hashCode() {
        if (this.MAX == null) {
            return 0;
        }
        return ((Object)this.MAX).hashCode();
    }

    public final boolean equals(Object other) {
        GetMaxIdAtUpdatedAt getMaxIdAtUpdatedAt2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetMaxIdAtUpdatedAt)) {
            return false;
        }
        getMaxIdAtUpdatedAt2 = getMaxIdAtUpdatedAt2;
        return Intrinsics.areEqual((Object)this.MAX, (Object)getMaxIdAtUpdatedAt2.MAX);
    }
}

