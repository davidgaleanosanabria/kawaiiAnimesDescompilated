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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\r\u001a\u00020\u000eH\u00d6\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00ca\u0001\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0010"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/MaxWatchLaterUpdatedAt;", "", "MAX", "", "<init>", "(Ljava/lang/String;)V", "getMAX", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class MaxWatchLaterUpdatedAt {
    private final String MAX;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public MaxWatchLaterUpdatedAt(String MAX) {
        void var1_1;
        this.MAX = var1_1;
    }

    private String getMAX() {
        return this.MAX;
    }

    private String component1() {
        return this.MAX;
    }

    private static MaxWatchLaterUpdatedAt copy(String MAX) {
        String string2;
        return new MaxWatchLaterUpdatedAt(string2);
    }

    private static /* synthetic */ MaxWatchLaterUpdatedAt copy$default$4d712686(MaxWatchLaterUpdatedAt object, String string2, int n) {
        if ((n & 1) != 0) {
            string2 = ((MaxWatchLaterUpdatedAt)object).MAX;
        }
        object = string2;
        return new MaxWatchLaterUpdatedAt((String)object);
    }

    public final String toString() {
        return "MaxWatchLaterUpdatedAt(MAX=" + this.MAX + ")";
    }

    public final int hashCode() {
        if (this.MAX == null) {
            return 0;
        }
        return this.MAX.hashCode();
    }

    public final boolean equals(Object other) {
        MaxWatchLaterUpdatedAt maxWatchLaterUpdatedAt2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof MaxWatchLaterUpdatedAt)) {
            return false;
        }
        maxWatchLaterUpdatedAt2 = maxWatchLaterUpdatedAt2;
        return Intrinsics.areEqual((Object)this.MAX, (Object)maxWatchLaterUpdatedAt2.MAX);
    }
}

