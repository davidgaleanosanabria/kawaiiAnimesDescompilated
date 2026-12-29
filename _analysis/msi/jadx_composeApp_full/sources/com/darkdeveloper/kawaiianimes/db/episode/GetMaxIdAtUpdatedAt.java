package com.darkdeveloper.kawaiianimes.db.episode;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetMaxIdAtUpdatedAt.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/episode/GetMaxIdAtUpdatedAt.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001a\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0012"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/episode/GetMaxIdAtUpdatedAt;", "", "MAX", "", "<init>", "(Ljava/lang/Integer;)V", "getMAX", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "copy", "(Ljava/lang/Integer;)Lcom/darkdeveloper/kawaiianimes/db/episode/GetMaxIdAtUpdatedAt;", "equals", "", "other", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class GetMaxIdAtUpdatedAt {
    private final Integer MAX;

    @JvmField
    private static int $stable;

    private Integer component1() {
        return this.MAX;
    }

    private static GetMaxIdAtUpdatedAt copy(Integer MAX) {
        return new GetMaxIdAtUpdatedAt(MAX);
    }

    public final String toString() {
        return "GetMaxIdAtUpdatedAt(MAX=" + this.MAX + ")";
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
        return (other instanceof GetMaxIdAtUpdatedAt) && Intrinsics.areEqual(this.MAX, ((GetMaxIdAtUpdatedAt) other).MAX);
    }

    public GetMaxIdAtUpdatedAt(Integer MAX) {
        this.MAX = MAX;
    }

    public final Integer getMAX() {
        return this.MAX;
    }

    private static /* synthetic */ GetMaxIdAtUpdatedAt copy$default$683b467d(GetMaxIdAtUpdatedAt getMaxIdAtUpdatedAt, Integer num, int i) {
        if ((i & 1) != 0) {
            num = getMaxIdAtUpdatedAt.MAX;
        }
        return new GetMaxIdAtUpdatedAt(num);
    }
}
