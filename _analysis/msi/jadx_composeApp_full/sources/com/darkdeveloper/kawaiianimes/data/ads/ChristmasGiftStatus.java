package com.darkdeveloper.kawaiianimes.data.ads;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChristmasGiftGate.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftStatus.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bÊ\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0014"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftStatus;", "", "active", "Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftWindow;", "upcoming", "<init>", "(Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftWindow;Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftWindow;)V", "getActive", "()Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftWindow;", "getUpcoming", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class ChristmasGiftStatus {
    private final ChristmasGiftWindow active;
    private final ChristmasGiftWindow upcoming;

    @JvmField
    public static final int $stable = 0;

    private ChristmasGiftWindow component1() {
        return this.active;
    }

    private ChristmasGiftWindow component2() {
        return this.upcoming;
    }

    private static ChristmasGiftStatus copy(ChristmasGiftWindow active, ChristmasGiftWindow upcoming) {
        return new ChristmasGiftStatus(active, upcoming);
    }

    public final String toString() {
        return "ChristmasGiftStatus(active=" + this.active + ", upcoming=" + this.upcoming + ")";
    }

    public final int hashCode() {
        return ((this.active == null ? 0 : this.active.hashCode()) * 31) + (this.upcoming == null ? 0 : this.upcoming.hashCode());
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChristmasGiftStatus)) {
            return false;
        }
        ChristmasGiftStatus christmasGiftStatus = (ChristmasGiftStatus) other;
        return Intrinsics.areEqual(this.active, christmasGiftStatus.active) && Intrinsics.areEqual(this.upcoming, christmasGiftStatus.upcoming);
    }

    public ChristmasGiftStatus() {
        this(null, null, 3);
    }

    private ChristmasGiftStatus(ChristmasGiftWindow active, ChristmasGiftWindow upcoming) {
        this.active = active;
        this.upcoming = upcoming;
    }

    public /* synthetic */ ChristmasGiftStatus(ChristmasGiftWindow christmasGiftWindow, ChristmasGiftWindow christmasGiftWindow2, int i) {
        this((i & 1) != 0 ? null : christmasGiftWindow, (i & 2) != 0 ? null : christmasGiftWindow2);
    }

    public final ChristmasGiftWindow getActive() {
        return this.active;
    }

    public final ChristmasGiftWindow getUpcoming() {
        return this.upcoming;
    }

    private static /* synthetic */ ChristmasGiftStatus copy$default$ef5c3bc(ChristmasGiftStatus christmasGiftStatus, ChristmasGiftWindow christmasGiftWindow, ChristmasGiftWindow christmasGiftWindow2, int i) {
        if ((i & 1) != 0) {
            christmasGiftWindow = christmasGiftStatus.active;
        }
        if ((i & 2) != 0) {
            christmasGiftWindow2 = christmasGiftStatus.upcoming;
        }
        return new ChristmasGiftStatus(christmasGiftWindow, christmasGiftWindow2);
    }
}
