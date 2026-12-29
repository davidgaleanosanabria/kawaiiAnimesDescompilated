package com.darkdeveloper.kawaiianimes.ui.player.platform;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LinuxVideoAccelerationSupport.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/LinuxGpuPlaybackRoute.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J=\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rÊ\u0001\f\b!\u0012\b\b\"\u0012\u0004\b\u0003\u0010\u0002¨\u0006 "}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxGpuPlaybackRoute;", "", "vulkanDeviceName", "", "vendor", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxGpuVendor;", "renderer", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxGpuRenderer;", "hardwareDecoder", "vaapiDevice", "<init>", "(Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxGpuVendor;Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxGpuRenderer;Ljava/lang/String;Ljava/lang/String;)V", "getVulkanDeviceName", "()Ljava/lang/String;", "getVendor", "()Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxGpuVendor;", "getRenderer", "()Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxGpuRenderer;", "getHardwareDecoder", "getVaapiDevice", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class LinuxGpuPlaybackRoute {
    private final String vulkanDeviceName;
    private final LinuxGpuVendor vendor;
    private final LinuxGpuRenderer renderer;
    private final String hardwareDecoder;
    private final String vaapiDevice;

    @JvmField
    private static int $stable;

    private String component1() {
        return this.vulkanDeviceName;
    }

    private LinuxGpuVendor component2() {
        return this.vendor;
    }

    private LinuxGpuRenderer component3() {
        return this.renderer;
    }

    private String component4() {
        return this.hardwareDecoder;
    }

    private String component5() {
        return this.vaapiDevice;
    }

    private static LinuxGpuPlaybackRoute copy(String vulkanDeviceName, LinuxGpuVendor vendor, LinuxGpuRenderer renderer, String hardwareDecoder, String vaapiDevice) {
        Intrinsics.checkNotNullParameter(vulkanDeviceName, "vulkanDeviceName");
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        Intrinsics.checkNotNullParameter(renderer, "renderer");
        Intrinsics.checkNotNullParameter(hardwareDecoder, "hardwareDecoder");
        return new LinuxGpuPlaybackRoute(vulkanDeviceName, vendor, renderer, hardwareDecoder, vaapiDevice);
    }

    public final String toString() {
        return "LinuxGpuPlaybackRoute(vulkanDeviceName=" + this.vulkanDeviceName + ", vendor=" + this.vendor + ", renderer=" + this.renderer + ", hardwareDecoder=" + this.hardwareDecoder + ", vaapiDevice=" + this.vaapiDevice + ")";
    }

    public final int hashCode() {
        return (((((((this.vulkanDeviceName.hashCode() * 31) + this.vendor.hashCode()) * 31) + this.renderer.hashCode()) * 31) + this.hardwareDecoder.hashCode()) * 31) + (this.vaapiDevice == null ? 0 : this.vaapiDevice.hashCode());
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LinuxGpuPlaybackRoute)) {
            return false;
        }
        LinuxGpuPlaybackRoute linuxGpuPlaybackRoute = (LinuxGpuPlaybackRoute) other;
        return Intrinsics.areEqual(this.vulkanDeviceName, linuxGpuPlaybackRoute.vulkanDeviceName) && this.vendor == linuxGpuPlaybackRoute.vendor && Intrinsics.areEqual(this.renderer, linuxGpuPlaybackRoute.renderer) && Intrinsics.areEqual(this.hardwareDecoder, linuxGpuPlaybackRoute.hardwareDecoder) && Intrinsics.areEqual(this.vaapiDevice, linuxGpuPlaybackRoute.vaapiDevice);
    }

    public LinuxGpuPlaybackRoute(String vulkanDeviceName, LinuxGpuVendor vendor, LinuxGpuRenderer renderer, String hardwareDecoder, String vaapiDevice) {
        Intrinsics.checkNotNullParameter(vulkanDeviceName, "vulkanDeviceName");
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        Intrinsics.checkNotNullParameter(renderer, "renderer");
        Intrinsics.checkNotNullParameter(hardwareDecoder, "hardwareDecoder");
        this.vulkanDeviceName = vulkanDeviceName;
        this.vendor = vendor;
        this.renderer = renderer;
        this.hardwareDecoder = hardwareDecoder;
        this.vaapiDevice = vaapiDevice;
    }

    public final String getVulkanDeviceName() {
        return this.vulkanDeviceName;
    }

    public final LinuxGpuVendor getVendor() {
        return this.vendor;
    }

    public final LinuxGpuRenderer getRenderer() {
        return this.renderer;
    }

    public final String getHardwareDecoder() {
        return this.hardwareDecoder;
    }

    public final String getVaapiDevice() {
        return this.vaapiDevice;
    }

    private static /* synthetic */ LinuxGpuPlaybackRoute copy$default$3c162d59(LinuxGpuPlaybackRoute linuxGpuPlaybackRoute, String str, LinuxGpuVendor linuxGpuVendor, LinuxGpuRenderer linuxGpuRenderer, String str2, String str3, int i) {
        if ((i & 1) != 0) {
            str = linuxGpuPlaybackRoute.vulkanDeviceName;
        }
        if ((i & 2) != 0) {
            linuxGpuVendor = linuxGpuPlaybackRoute.vendor;
        }
        if ((i & 4) != 0) {
            linuxGpuRenderer = linuxGpuPlaybackRoute.renderer;
        }
        if ((i & 8) != 0) {
            str2 = linuxGpuPlaybackRoute.hardwareDecoder;
        }
        if ((i & 16) != 0) {
            str3 = linuxGpuPlaybackRoute.vaapiDevice;
        }
        String str4 = str;
        LinuxGpuVendor linuxGpuVendor2 = linuxGpuVendor;
        LinuxGpuRenderer linuxGpuRenderer2 = linuxGpuRenderer;
        String str5 = str2;
        Intrinsics.checkNotNullParameter(str4, "vulkanDeviceName");
        Intrinsics.checkNotNullParameter(linuxGpuVendor2, "vendor");
        Intrinsics.checkNotNullParameter(linuxGpuRenderer2, "renderer");
        Intrinsics.checkNotNullParameter(str5, "hardwareDecoder");
        return new LinuxGpuPlaybackRoute(str4, linuxGpuVendor2, linuxGpuRenderer2, str5, str3);
    }
}
