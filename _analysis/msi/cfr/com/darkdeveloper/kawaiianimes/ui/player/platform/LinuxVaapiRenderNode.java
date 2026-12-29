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
import com.darkdeveloper.kawaiianimes.ui.player.platform.LinuxGpuVendor;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013H\u00d6\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00ca\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0015"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxVaapiRenderNode;", "", "vendor", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxGpuVendor;", "devicePath", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxGpuVendor;Ljava/lang/String;)V", "getVendor", "()Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxGpuVendor;", "getDevicePath", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class LinuxVaapiRenderNode {
    private final LinuxGpuVendor vendor;
    private final String devicePath;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public LinuxVaapiRenderNode(LinuxGpuVendor vendor, String devicePath) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)((Object)vendor), (String)"vendor");
        Intrinsics.checkNotNullParameter((Object)devicePath, (String)"devicePath");
        this.vendor = var1_1;
        this.devicePath = var2_2;
    }

    public final LinuxGpuVendor getVendor() {
        return this.vendor;
    }

    public final String getDevicePath() {
        return this.devicePath;
    }

    private LinuxGpuVendor component1() {
        return this.vendor;
    }

    private String component2() {
        return this.devicePath;
    }

    /*
     * WARNING - void declaration
     */
    private static LinuxVaapiRenderNode copy(LinuxGpuVendor vendor, String devicePath) {
        void var1_1;
        LinuxGpuVendor linuxGpuVendor;
        Intrinsics.checkNotNullParameter((Object)((Object)vendor), (String)"vendor");
        Intrinsics.checkNotNullParameter((Object)devicePath, (String)"devicePath");
        return new LinuxVaapiRenderNode(linuxGpuVendor, (String)var1_1);
    }

    private static /* synthetic */ LinuxVaapiRenderNode copy$default$6ed0e509(LinuxVaapiRenderNode object, LinuxGpuVendor object2, String string2, int n) {
        if ((n & 1) != 0) {
            object2 = object.vendor;
        }
        if ((n & 2) != 0) {
            string2 = object.devicePath;
        }
        LinuxGpuVendor linuxGpuVendor = object2;
        object2 = string2;
        object = linuxGpuVendor;
        Intrinsics.checkNotNullParameter((Object)((Object)linuxGpuVendor), (String)"vendor");
        Intrinsics.checkNotNullParameter((Object)object2, (String)"devicePath");
        return new LinuxVaapiRenderNode((LinuxGpuVendor)((Object)object), (String)object2);
    }

    public final String toString() {
        return "LinuxVaapiRenderNode(vendor=" + this.vendor + ", devicePath=" + this.devicePath + ")";
    }

    public final int hashCode() {
        int n = this.vendor.hashCode();
        n = n * 31 + this.devicePath.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        LinuxVaapiRenderNode linuxVaapiRenderNode;
        if (this == other) {
            return true;
        }
        if (!(other instanceof LinuxVaapiRenderNode)) {
            return false;
        }
        linuxVaapiRenderNode = linuxVaapiRenderNode;
        if (this.vendor != linuxVaapiRenderNode.vendor) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.devicePath, (Object)linuxVaapiRenderNode.devicePath);
    }
}

