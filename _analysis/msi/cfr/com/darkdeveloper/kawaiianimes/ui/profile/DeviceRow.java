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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007\u00a8\u0006\b\u00c0\u0006\u0003"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/profile/DeviceRow;", "", "Device", "Refresh", "ActivateHere", "Lcom/darkdeveloper/kawaiianimes/ui/profile/DeviceRow$ActivateHere;", "Lcom/darkdeveloper/kawaiianimes/ui/profile/DeviceRow$Device;", "Lcom/darkdeveloper/kawaiianimes/ui/profile/DeviceRow$Refresh;", "KawaiiAnimesKMP:composeApp"})
public sealed interface DeviceRow {

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\n\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00d6\u0083\u0004J\n\u0010\b\u001a\u00020\tH\u00d6\u0081\u0004J\n\u0010\n\u001a\u00020\u000bH\u00d6\u0081\u0004\u00ca\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/profile/DeviceRow$ActivateHere;", "Lcom/darkdeveloper/kawaiianimes/ui/profile/DeviceRow;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class ActivateHere
    implements DeviceRow {
        public static final ActivateHere INSTANCE = new ActivateHere();
        @JvmField
        private static int $stable;

        private ActivateHere() {
        }

        public final String toString() {
            return "ActivateHere";
        }

        public final int hashCode() {
            return -1492370492;
        }

        /*
         * WARNING - void declaration
         */
        public final boolean equals(Object other) {
            void var1_1;
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActivateHere)) {
                return false;
            }
            ActivateHere cfr_ignored_0 = (ActivateHere)var1_1;
            return true;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u00d6\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fH\u00d6\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00ca\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u0012"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/profile/DeviceRow$Device;", "Lcom/darkdeveloper/kawaiianimes/ui/profile/DeviceRow;", "device", "Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumDevice;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumDevice;)V", "getDevice", "()Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumDevice;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=0)
    public static final class Device
    implements DeviceRow {
        private final PremiumDevice device;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public Device(PremiumDevice device) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)device, (String)"device");
            this.device = var1_1;
        }

        public final PremiumDevice getDevice() {
            return this.device;
        }

        private PremiumDevice component1() {
            return this.device;
        }

        private static Device copy(PremiumDevice device) {
            PremiumDevice premiumDevice;
            Intrinsics.checkNotNullParameter((Object)device, (String)"device");
            return new Device(premiumDevice);
        }

        private static /* synthetic */ Device copy$default$6c1b0980(Device object, PremiumDevice premiumDevice, int n) {
            if ((n & 1) != 0) {
                premiumDevice = ((Device)object).device;
            }
            object = premiumDevice;
            Intrinsics.checkNotNullParameter((Object)object, (String)"device");
            return new Device((PremiumDevice)object);
        }

        public final String toString() {
            return "Device(device=" + this.device + ")";
        }

        public final int hashCode() {
            return this.device.hashCode();
        }

        public final boolean equals(Object other) {
            Device device;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Device)) {
                return false;
            }
            device = device;
            return Intrinsics.areEqual((Object)this.device, (Object)device.device);
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\n\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00d6\u0083\u0004J\n\u0010\b\u001a\u00020\tH\u00d6\u0081\u0004J\n\u0010\n\u001a\u00020\u000bH\u00d6\u0081\u0004\u00ca\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/profile/DeviceRow$Refresh;", "Lcom/darkdeveloper/kawaiianimes/ui/profile/DeviceRow;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Refresh
    implements DeviceRow {
        public static final Refresh INSTANCE = new Refresh();
        @JvmField
        private static int $stable;

        private Refresh() {
        }

        public final String toString() {
            return "Refresh";
        }

        public final int hashCode() {
            return 1962236410;
        }

        /*
         * WARNING - void declaration
         */
        public final boolean equals(Object other) {
            void var1_1;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Refresh)) {
                return false;
            }
            Refresh cfr_ignored_0 = (Refresh)var1_1;
            return true;
        }
    }
}

