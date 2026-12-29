package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.PremiumDevice;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DevicesLogic.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/DevicesCursor.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fÊ\u0001\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0019"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/profile/DevicesCursor;", "", "index", "", "confirming", "Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumDevice;", "confirmFocused", "", "<init>", "(ILcom/darkdeveloper/kawaiianimes/domain/model/PremiumDevice;Z)V", "getIndex", "()I", "getConfirming", "()Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumDevice;", "getConfirmFocused", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class DevicesCursor {
    private final int index;
    private final PremiumDevice confirming;
    private final boolean confirmFocused;

    @JvmField
    public static final int $stable = PremiumDevice.$stable;

    private int component1() {
        return this.index;
    }

    private PremiumDevice component2() {
        return this.confirming;
    }

    private boolean component3() {
        return this.confirmFocused;
    }

    public static DevicesCursor copy(int index, PremiumDevice confirming, boolean confirmFocused) {
        return new DevicesCursor(index, confirming, confirmFocused);
    }

    public static /* synthetic */ DevicesCursor copy$default$6da0a00f(DevicesCursor devicesCursor, int i, PremiumDevice premiumDevice, boolean z, int i2) {
        if ((i2 & 1) != 0) {
            i = devicesCursor.index;
        }
        if ((i2 & 2) != 0) {
            premiumDevice = devicesCursor.confirming;
        }
        if ((i2 & 4) != 0) {
            z = devicesCursor.confirmFocused;
        }
        return copy(i, premiumDevice, z);
    }

    public final String toString() {
        return "DevicesCursor(index=" + this.index + ", confirming=" + this.confirming + ", confirmFocused=" + this.confirmFocused + ")";
    }

    public final int hashCode() {
        return (((Integer.hashCode(this.index) * 31) + (this.confirming == null ? 0 : this.confirming.hashCode())) * 31) + Boolean.hashCode(this.confirmFocused);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DevicesCursor)) {
            return false;
        }
        DevicesCursor devicesCursor = (DevicesCursor) other;
        return this.index == devicesCursor.index && Intrinsics.areEqual(this.confirming, devicesCursor.confirming) && this.confirmFocused == devicesCursor.confirmFocused;
    }

    public DevicesCursor() {
        this(0, null, false, 7);
    }

    private DevicesCursor(int index, PremiumDevice confirming, boolean confirmFocused) {
        this.index = index;
        this.confirming = confirming;
        this.confirmFocused = confirmFocused;
    }

    public /* synthetic */ DevicesCursor(int i, PremiumDevice premiumDevice, boolean z, int i2) {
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
}
