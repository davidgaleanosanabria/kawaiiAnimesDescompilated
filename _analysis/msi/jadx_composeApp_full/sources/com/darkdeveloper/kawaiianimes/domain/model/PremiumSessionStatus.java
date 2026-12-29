package com.darkdeveloper.kawaiianimes.domain.model;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PremiumSessionStatus.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/model/PremiumSessionStatus.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\nHÆ\u0003JA\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014Ê\u0001\f\b!\u0012\b\b\"\u0012\u0004\b\u0003\u0010\u0000¨\u0006 "}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumSessionStatus;", "", "eligible", "", "activeHere", "activeElsewhere", "devices", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumDevice;", "limit", "", "<init>", "(ZZZLjava/util/List;I)V", "getEligible", "()Z", "getActiveHere", "getActiveElsewhere", "getDevices", "()Ljava/util/List;", "getLimit", "()I", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class PremiumSessionStatus {
    private final boolean eligible;
    private final boolean activeHere;
    private final boolean activeElsewhere;
    private final List<PremiumDevice> devices;
    private final int limit;

    @JvmField
    public static final int $stable = 8;

    private boolean component1() {
        return this.eligible;
    }

    private boolean component2() {
        return this.activeHere;
    }

    private boolean component3() {
        return this.activeElsewhere;
    }

    private List<PremiumDevice> component4() {
        return this.devices;
    }

    private int component5() {
        return this.limit;
    }

    private static PremiumSessionStatus copy(boolean eligible, boolean activeHere, boolean activeElsewhere, List<PremiumDevice> devices, int limit) {
        Intrinsics.checkNotNullParameter(devices, "devices");
        return new PremiumSessionStatus(eligible, activeHere, activeElsewhere, devices, limit);
    }

    public final String toString() {
        return "PremiumSessionStatus(eligible=" + this.eligible + ", activeHere=" + this.activeHere + ", activeElsewhere=" + this.activeElsewhere + ", devices=" + this.devices + ", limit=" + this.limit + ")";
    }

    public final int hashCode() {
        return (((((((Boolean.hashCode(this.eligible) * 31) + Boolean.hashCode(this.activeHere)) * 31) + Boolean.hashCode(this.activeElsewhere)) * 31) + this.devices.hashCode()) * 31) + Integer.hashCode(this.limit);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremiumSessionStatus)) {
            return false;
        }
        PremiumSessionStatus premiumSessionStatus = (PremiumSessionStatus) other;
        return this.eligible == premiumSessionStatus.eligible && this.activeHere == premiumSessionStatus.activeHere && this.activeElsewhere == premiumSessionStatus.activeElsewhere && Intrinsics.areEqual(this.devices, premiumSessionStatus.devices) && this.limit == premiumSessionStatus.limit;
    }

    public PremiumSessionStatus(boolean eligible, boolean activeHere, boolean activeElsewhere, List<PremiumDevice> list, int limit) {
        Intrinsics.checkNotNullParameter(list, "devices");
        this.eligible = eligible;
        this.activeHere = activeHere;
        this.activeElsewhere = activeElsewhere;
        this.devices = list;
        this.limit = limit;
    }

    private /* synthetic */ PremiumSessionStatus(boolean z, boolean z2, boolean z3, List list, int i, int i2) {
        this(z, z2, z3, (i2 & 8) != 0 ? CollectionsKt.emptyList() : list, (i2 & 16) != 0 ? 2 : i);
    }

    public final boolean getEligible() {
        return this.eligible;
    }

    public final boolean getActiveHere() {
        return this.activeHere;
    }

    public final boolean getActiveElsewhere() {
        return this.activeElsewhere;
    }

    public final List<PremiumDevice> getDevices() {
        return this.devices;
    }

    public final int getLimit() {
        return this.limit;
    }

    private static /* synthetic */ PremiumSessionStatus copy$default$79f69412(PremiumSessionStatus premiumSessionStatus, boolean z, boolean z2, boolean z3, List list, int i, int i2) {
        if ((i2 & 1) != 0) {
            z = premiumSessionStatus.eligible;
        }
        if ((i2 & 2) != 0) {
            z2 = premiumSessionStatus.activeHere;
        }
        if ((i2 & 4) != 0) {
            z3 = premiumSessionStatus.activeElsewhere;
        }
        if ((i2 & 8) != 0) {
            list = premiumSessionStatus.devices;
        }
        if ((i2 & 16) != 0) {
            i = premiumSessionStatus.limit;
        }
        List list2 = list;
        Intrinsics.checkNotNullParameter(list2, "devices");
        return new PremiumSessionStatus(z, z2, z3, list2, i);
    }
}
