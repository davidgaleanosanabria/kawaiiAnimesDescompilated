package com.darkdeveloper.kawaiianimes.db;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MaxFavoriteUpdatedAt.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/MaxFavoriteUpdatedAt.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0010"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/MaxFavoriteUpdatedAt;", "", "MAX", "", "<init>", "(Ljava/lang/String;)V", "getMAX", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class MaxFavoriteUpdatedAt {
    private final String MAX;

    @JvmField
    private static int $stable;

    private String component1() {
        return this.MAX;
    }

    private static MaxFavoriteUpdatedAt copy(String MAX) {
        return new MaxFavoriteUpdatedAt(MAX);
    }

    public final String toString() {
        return "MaxFavoriteUpdatedAt(MAX=" + this.MAX + ")";
    }

    public final int hashCode() {
        if (this.MAX == null) {
            return 0;
        }
        return this.MAX.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MaxFavoriteUpdatedAt) && Intrinsics.areEqual(this.MAX, ((MaxFavoriteUpdatedAt) other).MAX);
    }

    public MaxFavoriteUpdatedAt(String MAX) {
        this.MAX = MAX;
    }

    private String getMAX() {
        return this.MAX;
    }

    private static /* synthetic */ MaxFavoriteUpdatedAt copy$default$5fb8bd7c(MaxFavoriteUpdatedAt maxFavoriteUpdatedAt, String str, int i) {
        if ((i & 1) != 0) {
            str = maxFavoriteUpdatedAt.MAX;
        }
        return new MaxFavoriteUpdatedAt(str);
    }
}
