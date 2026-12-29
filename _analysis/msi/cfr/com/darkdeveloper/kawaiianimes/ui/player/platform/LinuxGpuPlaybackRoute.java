/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.player.platform;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.player.platform.LinuxGpuRenderer;
import com.darkdeveloper.kawaiianimes.ui.player.platform.LinuxGpuVendor;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J=\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eH\u00d6\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r\u00ca\u0001\f\b!\u0012\b\b\"\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006 "}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxGpuPlaybackRoute;", "", "vulkanDeviceName", "", "vendor", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxGpuVendor;", "renderer", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxGpuRenderer;", "hardwareDecoder", "vaapiDevice", "<init>", "(Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxGpuVendor;Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxGpuRenderer;Ljava/lang/String;Ljava/lang/String;)V", "getVulkanDeviceName", "()Ljava/lang/String;", "getVendor", "()Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxGpuVendor;", "getRenderer", "()Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxGpuRenderer;", "getHardwareDecoder", "getVaapiDevice", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class LinuxGpuPlaybackRoute {
    private final String vulkanDeviceName;
    private final LinuxGpuVendor vendor;
    private final LinuxGpuRenderer renderer;
    private final String hardwareDecoder;
    private final String vaapiDevice;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public LinuxGpuPlaybackRoute(String vulkanDeviceName, LinuxGpuVendor vendor, LinuxGpuRenderer renderer, String hardwareDecoder, String vaapiDevice) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)vulkanDeviceName, (String)"vulkanDeviceName");
        Intrinsics.checkNotNullParameter((Object)((Object)vendor), (String)"vendor");
        Intrinsics.checkNotNullParameter((Object)renderer, (String)"renderer");
        Intrinsics.checkNotNullParameter((Object)hardwareDecoder, (String)"hardwareDecoder");
        this.vulkanDeviceName = var1_1;
        this.vendor = var2_2;
        this.renderer = var3_3;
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

    /*
     * WARNING - void declaration
     */
    private static LinuxGpuPlaybackRoute copy(String vulkanDeviceName, LinuxGpuVendor vendor, LinuxGpuRenderer renderer, String hardwareDecoder, String vaapiDevice) {
        void var3_3;
        void var2_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)vulkanDeviceName, (String)"vulkanDeviceName");
        Intrinsics.checkNotNullParameter((Object)((Object)vendor), (String)"vendor");
        Intrinsics.checkNotNullParameter((Object)renderer, (String)"renderer");
        Intrinsics.checkNotNullParameter((Object)hardwareDecoder, (String)"hardwareDecoder");
        return new LinuxGpuPlaybackRoute(string2, (LinuxGpuVendor)var1_1, (LinuxGpuRenderer)var2_2, (String)var3_3, vaapiDevice);
    }

    private static /* synthetic */ LinuxGpuPlaybackRoute copy$default$3c162d59(LinuxGpuPlaybackRoute object, String object2, LinuxGpuVendor object3, LinuxGpuRenderer object4, String string2, String string3, int n) {
        if ((n & 1) != 0) {
            object2 = ((LinuxGpuPlaybackRoute)object).vulkanDeviceName;
        }
        if ((n & 2) != 0) {
            object3 = ((LinuxGpuPlaybackRoute)object).vendor;
        }
        if ((n & 4) != 0) {
            object4 = ((LinuxGpuPlaybackRoute)object).renderer;
        }
        if ((n & 8) != 0) {
            string2 = ((LinuxGpuPlaybackRoute)object).hardwareDecoder;
        }
        if ((n & 0x10) != 0) {
            string3 = ((LinuxGpuPlaybackRoute)object).vaapiDevice;
        }
        String string4 = object2;
        LinuxGpuVendor linuxGpuVendor = object3;
        LinuxGpuRenderer linuxGpuRenderer = object4;
        String string5 = string2;
        string2 = string3;
        object4 = string5;
        object3 = linuxGpuRenderer;
        object2 = linuxGpuVendor;
        object = string4;
        Intrinsics.checkNotNullParameter((Object)string4, (String)"vulkanDeviceName");
        Intrinsics.checkNotNullParameter((Object)object2, (String)"vendor");
        Intrinsics.checkNotNullParameter((Object)object3, (String)"renderer");
        Intrinsics.checkNotNullParameter((Object)object4, (String)"hardwareDecoder");
        return new LinuxGpuPlaybackRoute((String)object, (LinuxGpuVendor)((Object)object2), (LinuxGpuRenderer)object3, (String)object4, string2);
    }

    public final String toString() {
        return "LinuxGpuPlaybackRoute(vulkanDeviceName=" + this.vulkanDeviceName + ", vendor=" + this.vendor + ", renderer=" + this.renderer + ", hardwareDecoder=" + this.hardwareDecoder + ", vaapiDevice=" + this.vaapiDevice + ")";
    }

    public final int hashCode() {
        int n = this.vulkanDeviceName.hashCode();
        n = n * 31 + this.vendor.hashCode();
        n = n * 31 + this.renderer.hashCode();
        n = n * 31 + this.hardwareDecoder.hashCode();
        n = n * 31 + (this.vaapiDevice == null ? 0 : this.vaapiDevice.hashCode());
        return n;
    }

    public final boolean equals(Object other) {
        LinuxGpuPlaybackRoute linuxGpuPlaybackRoute;
        if (this == other) {
            return true;
        }
        if (!(other instanceof LinuxGpuPlaybackRoute)) {
            return false;
        }
        linuxGpuPlaybackRoute = linuxGpuPlaybackRoute;
        if (!Intrinsics.areEqual((Object)this.vulkanDeviceName, (Object)linuxGpuPlaybackRoute.vulkanDeviceName)) {
            return false;
        }
        if (this.vendor != linuxGpuPlaybackRoute.vendor) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.renderer, (Object)linuxGpuPlaybackRoute.renderer)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.hardwareDecoder, (Object)linuxGpuPlaybackRoute.hardwareDecoder)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.vaapiDevice, (Object)linuxGpuPlaybackRoute.vaapiDevice);
    }
}

