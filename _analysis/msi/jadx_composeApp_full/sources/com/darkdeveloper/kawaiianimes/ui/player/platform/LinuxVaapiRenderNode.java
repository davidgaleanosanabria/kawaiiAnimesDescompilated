package com.darkdeveloper.kawaiianimes.ui.player.platform;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LinuxVideoAccelerationSupport.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/LinuxVaapiRenderNode.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0015"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxVaapiRenderNode;", "", "vendor", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxGpuVendor;", "devicePath", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxGpuVendor;Ljava/lang/String;)V", "getVendor", "()Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxGpuVendor;", "getDevicePath", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class LinuxVaapiRenderNode {
    private final LinuxGpuVendor vendor;
    private final String devicePath;

    @JvmField
    private static int $stable;

    private LinuxGpuVendor component1() {
        return this.vendor;
    }

    private String component2() {
        return this.devicePath;
    }

    private static LinuxVaapiRenderNode copy(LinuxGpuVendor vendor, String devicePath) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        Intrinsics.checkNotNullParameter(devicePath, "devicePath");
        return new LinuxVaapiRenderNode(vendor, devicePath);
    }

    public final String toString() {
        return "LinuxVaapiRenderNode(vendor=" + this.vendor + ", devicePath=" + this.devicePath + ")";
    }

    public final int hashCode() {
        return (this.vendor.hashCode() * 31) + this.devicePath.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LinuxVaapiRenderNode)) {
            return false;
        }
        LinuxVaapiRenderNode linuxVaapiRenderNode = (LinuxVaapiRenderNode) other;
        return this.vendor == linuxVaapiRenderNode.vendor && Intrinsics.areEqual(this.devicePath, linuxVaapiRenderNode.devicePath);
    }

    public LinuxVaapiRenderNode(LinuxGpuVendor vendor, String devicePath) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        Intrinsics.checkNotNullParameter(devicePath, "devicePath");
        this.vendor = vendor;
        this.devicePath = devicePath;
    }

    public final LinuxGpuVendor getVendor() {
        return this.vendor;
    }

    public final String getDevicePath() {
        return this.devicePath;
    }

    private static /* synthetic */ LinuxVaapiRenderNode copy$default$6ed0e509(LinuxVaapiRenderNode linuxVaapiRenderNode, LinuxGpuVendor linuxGpuVendor, String str, int i) {
        if ((i & 1) != 0) {
            linuxGpuVendor = linuxVaapiRenderNode.vendor;
        }
        if ((i & 2) != 0) {
            str = linuxVaapiRenderNode.devicePath;
        }
        LinuxGpuVendor linuxGpuVendor2 = linuxGpuVendor;
        String str2 = str;
        Intrinsics.checkNotNullParameter(linuxGpuVendor2, "vendor");
        Intrinsics.checkNotNullParameter(str2, "devicePath");
        return new LinuxVaapiRenderNode(linuxGpuVendor2, str2);
    }
}
