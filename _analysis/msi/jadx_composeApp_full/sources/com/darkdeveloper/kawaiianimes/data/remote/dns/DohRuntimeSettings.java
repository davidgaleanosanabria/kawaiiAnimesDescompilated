package com.darkdeveloper.kawaiianimes.data.remote.dns;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DohRuntimeConfig.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dns/DohRuntimeSettings.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0014"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dns/DohRuntimeSettings;", "", "enabled", "", "provider", "", "<init>", "(ZLjava/lang/String;)V", "getEnabled", "()Z", "getProvider", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class DohRuntimeSettings {
    private final boolean enabled;
    private final String provider;

    @JvmField
    private static int $stable;

    private boolean component1() {
        return this.enabled;
    }

    private String component2() {
        return this.provider;
    }

    private static DohRuntimeSettings copy(boolean enabled, String provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new DohRuntimeSettings(enabled, provider);
    }

    public final String toString() {
        return "DohRuntimeSettings(enabled=" + this.enabled + ", provider=" + this.provider + ")";
    }

    public final int hashCode() {
        return (Boolean.hashCode(this.enabled) * 31) + this.provider.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DohRuntimeSettings)) {
            return false;
        }
        DohRuntimeSettings dohRuntimeSettings = (DohRuntimeSettings) other;
        return this.enabled == dohRuntimeSettings.enabled && Intrinsics.areEqual(this.provider, dohRuntimeSettings.provider);
    }

    public DohRuntimeSettings() {
        this(false, null, 3);
    }

    public DohRuntimeSettings(boolean enabled, String provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.enabled = enabled;
        this.provider = provider;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public /* synthetic */ DohRuntimeSettings(boolean z, String str, int i) {
        this(false, "Cloudflare");
    }

    public final String getProvider() {
        return this.provider;
    }

    private static /* synthetic */ DohRuntimeSettings copy$default$3be668c0(DohRuntimeSettings dohRuntimeSettings, boolean z, String str, int i) {
        if ((i & 1) != 0) {
            z = dohRuntimeSettings.enabled;
        }
        if ((i & 2) != 0) {
            str = dohRuntimeSettings.provider;
        }
        String str2 = str;
        Intrinsics.checkNotNullParameter(str2, "provider");
        return new DohRuntimeSettings(z, str2);
    }
}
