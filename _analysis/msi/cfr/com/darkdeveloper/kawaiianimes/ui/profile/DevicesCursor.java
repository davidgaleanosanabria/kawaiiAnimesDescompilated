/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.PremiumDevice;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0007H\u00c6\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0014\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00ca\u0001\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u0019"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/profile/DevicesCursor;", "", "index", "", "confirming", "Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumDevice;", "confirmFocused", "", "<init>", "(ILcom/darkdeveloper/kawaiianimes/domain/model/PremiumDevice;Z)V", "getIndex", "()I", "getConfirming", "()Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumDevice;", "getConfirmFocused", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class DevicesCursor {
    private final int index;
    private final PremiumDevice confirming;
    private final boolean confirmFocused;
    @JvmField
    public static final int $stable = PremiumDevice.$stable;

    /*
     * WARNING - void declaration
     */
    private DevicesCursor(int index, PremiumDevice confirming, boolean confirmFocused) {
        void var3_3;
        void var2_2;
        void var1_1;
        this.index = var1_1;
        this.confirming = var2_2;
        this.confirmFocused = var3_3;
    }

    public /* synthetic */ DevicesCursor(int n, PremiumDevice premiumDevice, boolean bl, int n2) {
        this(0, null, false);
    }

    public final int getIndex() {
        return this.index;
    }

    public final PremiumDevice getConfirming() {
        return this.confirming;
    }

    public final boolean getConfirmFocused() {
        return this.confirmFocused;
    }

    private int component1() {
        return this.index;
    }

    private PremiumDevice component2() {
        return this.confirming;
    }

    private boolean component3() {
        return this.confirmFocused;
    }

    /*
     * WARNING - void declaration
     */
    public static DevicesCursor copy(int index, PremiumDevice confirming, boolean confirmFocused) {
        void var2_2;
        void var1_1;
        int n;
        return new DevicesCursor(n, (PremiumDevice)var1_1, (boolean)var2_2);
    }

    public static /* synthetic */ DevicesCursor copy$default$6da0a00f(DevicesCursor devicesCursor, int n, PremiumDevice premiumDevice, boolean bl, int n2) {
        if ((n2 & 1) != 0) {
            n = devicesCursor.index;
        }
        if ((n2 & 2) != 0) {
            premiumDevice = devicesCursor.confirming;
        }
        if ((n2 & 4) != 0) {
            bl = devicesCursor.confirmFocused;
        }
        return DevicesCursor.copy(n, premiumDevice, bl);
    }

    public final String toString() {
        return "DevicesCursor(index=" + this.index + ", confirming=" + this.confirming + ", confirmFocused=" + this.confirmFocused + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.index);
        n = n * 31 + (this.confirming == null ? 0 : this.confirming.hashCode());
        n = n * 31 + Boolean.hashCode(this.confirmFocused);
        return n;
    }

    public final boolean equals(Object other) {
        DevicesCursor devicesCursor;
        if (this == other) {
            return true;
        }
        if (!(other instanceof DevicesCursor)) {
            return false;
        }
        devicesCursor = devicesCursor;
        if (this.index != devicesCursor.index) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.confirming, (Object)devicesCursor.confirming)) {
            return false;
        }
        return this.confirmFocused == devicesCursor.confirmFocused;
    }

    public DevicesCursor() {
        this(0, null, false, 7);
    }
}

