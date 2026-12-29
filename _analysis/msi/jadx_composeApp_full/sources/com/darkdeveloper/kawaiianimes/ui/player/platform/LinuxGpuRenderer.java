package com.darkdeveloper.kawaiianimes.ui.player.platform;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LinuxVideoAccelerationSupport.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/LinuxGpuRenderer.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bÊ\u0001\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0013"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxGpuRenderer;", "", "api", "", "context", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getApi", "()Ljava/lang/String;", "getContext", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class LinuxGpuRenderer {
    private final String api;
    private final String context;

    @JvmField
    private static int $stable;

    private String component1() {
        return this.api;
    }

    private String component2() {
        return this.context;
    }

    private static LinuxGpuRenderer copy(String api, String context) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(context, "context");
        return new LinuxGpuRenderer(api, context);
    }

    public final String toString() {
        return "LinuxGpuRenderer(api=" + this.api + ", context=" + this.context + ")";
    }

    public final int hashCode() {
        return (this.api.hashCode() * 31) + this.context.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LinuxGpuRenderer)) {
            return false;
        }
        LinuxGpuRenderer linuxGpuRenderer = (LinuxGpuRenderer) other;
        return Intrinsics.areEqual(this.api, linuxGpuRenderer.api) && Intrinsics.areEqual(this.context, linuxGpuRenderer.context);
    }

    public LinuxGpuRenderer(String api, String context) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(context, "context");
        this.api = api;
        this.context = context;
    }

    public final String getApi() {
        return this.api;
    }

    public final String getContext() {
        return this.context;
    }

    private static /* synthetic */ LinuxGpuRenderer copy$default$3a56d484(LinuxGpuRenderer linuxGpuRenderer, String str, String str2, int i) {
        if ((i & 1) != 0) {
            str = linuxGpuRenderer.api;
        }
        if ((i & 2) != 0) {
            str2 = linuxGpuRenderer.context;
        }
        String str3 = str;
        String str4 = str2;
        Intrinsics.checkNotNullParameter(str3, "api");
        Intrinsics.checkNotNullParameter(str4, "context");
        return new LinuxGpuRenderer(str3, str4);
    }
}
