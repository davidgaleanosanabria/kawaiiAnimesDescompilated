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
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011H\u00d6\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b\u00ca\u0001\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0013"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxGpuRenderer;", "", "api", "", "context", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getApi", "()Ljava/lang/String;", "getContext", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class LinuxGpuRenderer {
    private final String api;
    private final String context;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public LinuxGpuRenderer(String api, String context) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)api, (String)"api");
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        this.api = var1_1;
        this.context = var2_2;
    }

    public final String getApi() {
        return this.api;
    }

    public final String getContext() {
        return this.context;
    }

    private String component1() {
        return this.api;
    }

    private String component2() {
        return this.context;
    }

    /*
     * WARNING - void declaration
     */
    private static LinuxGpuRenderer copy(String api, String context) {
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)api, (String)"api");
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        return new LinuxGpuRenderer(string2, (String)var1_1);
    }

    private static /* synthetic */ LinuxGpuRenderer copy$default$3a56d484(LinuxGpuRenderer object, String string2, String string3, int n) {
        if ((n & 1) != 0) {
            string2 = ((LinuxGpuRenderer)object).api;
        }
        if ((n & 2) != 0) {
            string3 = ((LinuxGpuRenderer)object).context;
        }
        String string4 = string2;
        string2 = string3;
        object = string4;
        Intrinsics.checkNotNullParameter((Object)string4, (String)"api");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"context");
        return new LinuxGpuRenderer((String)object, string2);
    }

    public final String toString() {
        return "LinuxGpuRenderer(api=" + this.api + ", context=" + this.context + ")";
    }

    public final int hashCode() {
        int n = this.api.hashCode();
        n = n * 31 + this.context.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        LinuxGpuRenderer linuxGpuRenderer;
        if (this == other) {
            return true;
        }
        if (!(other instanceof LinuxGpuRenderer)) {
            return false;
        }
        linuxGpuRenderer = linuxGpuRenderer;
        if (!Intrinsics.areEqual((Object)this.api, (Object)linuxGpuRenderer.api)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.context, (Object)linuxGpuRenderer.context);
    }
}

