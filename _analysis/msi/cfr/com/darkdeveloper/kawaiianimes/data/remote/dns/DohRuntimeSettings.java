/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.data.remote.dns;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012H\u00d6\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00ca\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0014"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dns/DohRuntimeSettings;", "", "enabled", "", "provider", "", "<init>", "(ZLjava/lang/String;)V", "getEnabled", "()Z", "getProvider", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class DohRuntimeSettings {
    private final boolean enabled;
    private final String provider;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public DohRuntimeSettings(boolean enabled, String provider) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)provider, (String)"provider");
        this.enabled = var1_1;
        this.provider = var2_2;
    }

    public /* synthetic */ DohRuntimeSettings(boolean bl, String string2, int n) {
        string2 = "Cloudflare";
        this(false, string2);
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final String getProvider() {
        return this.provider;
    }

    private boolean component1() {
        return this.enabled;
    }

    private String component2() {
        return this.provider;
    }

    /*
     * WARNING - void declaration
     */
    private static DohRuntimeSettings copy(boolean enabled, String provider) {
        void var1_1;
        boolean bl;
        Intrinsics.checkNotNullParameter((Object)provider, (String)"provider");
        return new DohRuntimeSettings(bl, (String)var1_1);
    }

    private static /* synthetic */ DohRuntimeSettings copy$default$3be668c0(DohRuntimeSettings dohRuntimeSettings, boolean bl, String string2, int n) {
        if ((n & 1) != 0) {
            bl = dohRuntimeSettings.enabled;
        }
        if ((n & 2) != 0) {
            string2 = dohRuntimeSettings.provider;
        }
        String string3 = string2;
        boolean bl2 = bl;
        Intrinsics.checkNotNullParameter((Object)string3, (String)"provider");
        return new DohRuntimeSettings(bl2, string3);
    }

    public final String toString() {
        return "DohRuntimeSettings(enabled=" + this.enabled + ", provider=" + this.provider + ")";
    }

    public final int hashCode() {
        int n = Boolean.hashCode(this.enabled);
        n = n * 31 + this.provider.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        DohRuntimeSettings dohRuntimeSettings;
        if (this == other) {
            return true;
        }
        if (!(other instanceof DohRuntimeSettings)) {
            return false;
        }
        dohRuntimeSettings = dohRuntimeSettings;
        if (this.enabled != dohRuntimeSettings.enabled) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.provider, (Object)dohRuntimeSettings.provider);
    }

    public DohRuntimeSettings() {
        this(false, null, 3);
    }
}

