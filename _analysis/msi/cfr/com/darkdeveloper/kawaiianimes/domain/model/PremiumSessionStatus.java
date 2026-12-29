/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.domain.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.PremiumDevice;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u00a2\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\nH\u00c6\u0003JA\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\nH\u00c6\u0001J\u0014\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001d\u001a\u00020\nH\u00d6\u0081\u0004J\n\u0010\u001e\u001a\u00020\u001fH\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014\u00ca\u0001\f\b!\u0012\b\b\"\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006 "}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumSessionStatus;", "", "eligible", "", "activeHere", "activeElsewhere", "devices", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumDevice;", "limit", "", "<init>", "(ZZZLjava/util/List;I)V", "getEligible", "()Z", "getActiveHere", "getActiveElsewhere", "getDevices", "()Ljava/util/List;", "getLimit", "()I", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class PremiumSessionStatus {
    private final boolean eligible;
    private final boolean activeHere;
    private final boolean activeElsewhere;
    private final List<PremiumDevice> devices;
    private final int limit;
    @JvmField
    public static final int $stable = 8;

    /*
     * WARNING - void declaration
     */
    public PremiumSessionStatus(boolean eligible, boolean activeHere, boolean activeElsewhere, List<PremiumDevice> devices, int limit) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(devices, (String)"devices");
        this.eligible = var1_1;
        this.activeHere = var2_2;
        this.activeElsewhere = var3_3;
        this.devices = devices;
        this.limit = limit;
    }

    private /* synthetic */ PremiumSessionStatus(boolean bl, boolean bl2, boolean bl3, List list, int n, int n2) {
        if ((n2 & 8) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((n2 & 0x10) != 0) {
            n = 2;
        }
        this(bl, bl2, bl3, list, n);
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

    /*
     * WARNING - void declaration
     */
    private static PremiumSessionStatus copy(boolean eligible, boolean activeHere, boolean activeElsewhere, List<PremiumDevice> devices, int limit) {
        void var3_3;
        void var2_2;
        void var1_1;
        boolean bl;
        Intrinsics.checkNotNullParameter(devices, (String)"devices");
        return new PremiumSessionStatus(bl, (boolean)var1_1, (boolean)var2_2, (List<PremiumDevice>)var3_3, limit);
    }

    private static /* synthetic */ PremiumSessionStatus copy$default$79f69412(PremiumSessionStatus premiumSessionStatus, boolean bl, boolean bl2, boolean bl3, List list, int n, int n2) {
        if ((n2 & 1) != 0) {
            bl = premiumSessionStatus.eligible;
        }
        if ((n2 & 2) != 0) {
            bl2 = premiumSessionStatus.activeHere;
        }
        if ((n2 & 4) != 0) {
            bl3 = premiumSessionStatus.activeElsewhere;
        }
        if ((n2 & 8) != 0) {
            list = premiumSessionStatus.devices;
        }
        if ((n2 & 0x10) != 0) {
            n = premiumSessionStatus.limit;
        }
        boolean bl4 = bl;
        boolean bl5 = bl2;
        int n3 = n;
        List<PremiumDevice> list2 = list;
        bl2 = bl3;
        bl = bl5;
        boolean bl6 = bl4;
        Intrinsics.checkNotNullParameter(list2, (String)"devices");
        return new PremiumSessionStatus(bl6, bl, bl2, list2, n3);
    }

    public final String toString() {
        return "PremiumSessionStatus(eligible=" + this.eligible + ", activeHere=" + this.activeHere + ", activeElsewhere=" + this.activeElsewhere + ", devices=" + this.devices + ", limit=" + this.limit + ")";
    }

    public final int hashCode() {
        int n = Boolean.hashCode(this.eligible);
        n = n * 31 + Boolean.hashCode(this.activeHere);
        n = n * 31 + Boolean.hashCode(this.activeElsewhere);
        n = n * 31 + ((Object)this.devices).hashCode();
        n = n * 31 + Integer.hashCode(this.limit);
        return n;
    }

    public final boolean equals(Object other) {
        PremiumSessionStatus premiumSessionStatus;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremiumSessionStatus)) {
            return false;
        }
        premiumSessionStatus = premiumSessionStatus;
        if (this.eligible != premiumSessionStatus.eligible) {
            return false;
        }
        if (this.activeHere != premiumSessionStatus.activeHere) {
            return false;
        }
        if (this.activeElsewhere != premiumSessionStatus.activeElsewhere) {
            return false;
        }
        if (!Intrinsics.areEqual(this.devices, premiumSessionStatus.devices)) {
            return false;
        }
        return this.limit == premiumSessionStatus.limit;
    }
}

