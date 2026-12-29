/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.settings;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.cache.CacheUsage;
import com.darkdeveloper.kawaiianimes.domain.model.AppSettings;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u00a2\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011\u00ca\u0001\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u0018"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingsInput;", "", "settings", "Lcom/darkdeveloper/kawaiianimes/domain/model/AppSettings;", "canUsePremiumServer", "", "dohSupported", "supportsEpisodeCache", "cacheUsage", "Lcom/darkdeveloper/kawaiianimes/data/cache/CacheUsage;", "cacheBusy", "showChristmasSettings", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/model/AppSettings;ZZZLcom/darkdeveloper/kawaiianimes/data/cache/CacheUsage;ZZ)V", "getSettings", "()Lcom/darkdeveloper/kawaiianimes/domain/model/AppSettings;", "getCanUsePremiumServer", "()Z", "getDohSupported", "getSupportsEpisodeCache", "getCacheUsage", "()Lcom/darkdeveloper/kawaiianimes/data/cache/CacheUsage;", "getCacheBusy", "getShowChristmasSettings", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class SettingsInput {
    private final AppSettings settings;
    private final boolean canUsePremiumServer;
    private final boolean dohSupported;
    private final boolean supportsEpisodeCache;
    private final CacheUsage cacheUsage;
    private final boolean cacheBusy;
    private final boolean showChristmasSettings;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public SettingsInput(AppSettings settings, boolean canUsePremiumServer, boolean dohSupported, boolean supportsEpisodeCache, CacheUsage cacheUsage, boolean cacheBusy, boolean showChristmasSettings) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)settings, (String)"settings");
        this.settings = var1_1;
        this.canUsePremiumServer = var2_2;
        this.dohSupported = var3_3;
        this.supportsEpisodeCache = supportsEpisodeCache;
        this.cacheUsage = cacheUsage;
        this.cacheBusy = cacheBusy;
        this.showChristmasSettings = showChristmasSettings;
    }

    public final AppSettings getSettings() {
        return this.settings;
    }

    public final boolean getCanUsePremiumServer() {
        return this.canUsePremiumServer;
    }

    public final boolean getDohSupported() {
        return this.dohSupported;
    }

    public final boolean getSupportsEpisodeCache() {
        return this.supportsEpisodeCache;
    }

    public final CacheUsage getCacheUsage() {
        return this.cacheUsage;
    }

    public final boolean getCacheBusy() {
        return this.cacheBusy;
    }

    public final boolean getShowChristmasSettings() {
        return this.showChristmasSettings;
    }
}

