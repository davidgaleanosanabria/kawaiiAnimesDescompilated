package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.PremiumDevice;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DevicesLogic.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/DeviceRow.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/profile/DeviceRow;", "", "Device", "Refresh", "ActivateHere", "Lcom/darkdeveloper/kawaiianimes/ui/profile/DeviceRow$ActivateHere;", "Lcom/darkdeveloper/kawaiianimes/ui/profile/DeviceRow$Device;", "Lcom/darkdeveloper/kawaiianimes/ui/profile/DeviceRow$Refresh;", "KawaiiAnimesKMP:composeApp"})
public interface DeviceRow {

    /* JADX INFO: compiled from: DevicesLogic.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/DeviceRow$Device.class */
    @StabilityInferred(parameters = 0)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0012"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/profile/DeviceRow$Device;", "Lcom/darkdeveloper/kawaiianimes/ui/profile/DeviceRow;", "device", "Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumDevice;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumDevice;)V", "getDevice", "()Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumDevice;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class Device implements DeviceRow {
        private final PremiumDevice device;

        @JvmField
        private static int $stable;

        private PremiumDevice component1() {
            return this.device;
        }

        private static Device copy(PremiumDevice device) {
            Intrinsics.checkNotNullParameter(device, "device");
            return new Device(device);
        }

        public final String toString() {
            return "Device(device=" + this.device + ")";
        }

        public final int hashCode() {
            return this.device.hashCode();
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Device) && Intrinsics.areEqual(this.device, ((Device) other).device);
        }

        static {
            int i = PremiumDevice.$stable;
        }

        public Device(PremiumDevice device) {
            Intrinsics.checkNotNullParameter(device, "device");
            this.device = device;
        }

        public final PremiumDevice getDevice() {
            return this.device;
        }

        private static /* synthetic */ Device copy$default$6c1b0980(Device device, PremiumDevice premiumDevice, int i) {
            if ((i & 1) != 0) {
                premiumDevice = device.device;
            }
            PremiumDevice premiumDevice2 = premiumDevice;
            Intrinsics.checkNotNullParameter(premiumDevice2, "device");
            return new Device(premiumDevice2);
        }
    }

    /* JADX INFO: compiled from: DevicesLogic.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/DeviceRow$Refresh.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/profile/DeviceRow$Refresh;", "Lcom/darkdeveloper/kawaiianimes/ui/profile/DeviceRow;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class Refresh implements DeviceRow {
        public static final Refresh INSTANCE = new Refresh();

        @JvmField
        private static int $stable;

        public final String toString() {
            return "Refresh";
        }

        public final int hashCode() {
            return 1962236410;
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Refresh)) {
                return false;
            }
            return true;
        }

        private Refresh() {
        }
    }

    /* JADX INFO: compiled from: DevicesLogic.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/DeviceRow$ActivateHere.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/profile/DeviceRow$ActivateHere;", "Lcom/darkdeveloper/kawaiianimes/ui/profile/DeviceRow;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class ActivateHere implements DeviceRow {
        public static final ActivateHere INSTANCE = new ActivateHere();

        @JvmField
        private static int $stable;

        public final String toString() {
            return "ActivateHere";
        }

        public final int hashCode() {
            return -1492370492;
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActivateHere)) {
                return false;
            }
            return true;
        }

        private ActivateHere() {
        }
    }
}
