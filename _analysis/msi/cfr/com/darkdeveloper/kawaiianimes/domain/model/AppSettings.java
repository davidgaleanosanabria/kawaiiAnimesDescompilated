/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.domain.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.EpisodeAdFrequency;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b:\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 R2\u00020\u0001:\u0001RB\u00d9\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0019\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0019\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0003\u00a2\u0006\u0004\b\u001c\u0010\u001dJ\t\u00108\u001a\u00020\u0003H\u00c6\u0003J\t\u00109\u001a\u00020\u0003H\u00c6\u0003J\t\u0010:\u001a\u00020\u0006H\u00c6\u0003J\t\u0010;\u001a\u00020\u0003H\u00c6\u0003J\t\u0010<\u001a\u00020\u0003H\u00c6\u0003J\t\u0010=\u001a\u00020\u0006H\u00c6\u0003J\t\u0010>\u001a\u00020\u000bH\u00c6\u0003J\t\u0010?\u001a\u00020\u000bH\u00c6\u0003J\t\u0010@\u001a\u00020\u0003H\u00c6\u0003J\t\u0010A\u001a\u00020\u000bH\u00c6\u0003J\t\u0010B\u001a\u00020\u0003H\u00c6\u0003J\t\u0010C\u001a\u00020\u0003H\u00c6\u0003J\t\u0010D\u001a\u00020\u0003H\u00c6\u0003J\t\u0010E\u001a\u00020\u0003H\u00c6\u0003J\t\u0010F\u001a\u00020\u0003H\u00c6\u0003J\t\u0010G\u001a\u00020\u0015H\u00c6\u0003J\t\u0010H\u001a\u00020\u0003H\u00c6\u0003J\t\u0010I\u001a\u00020\u0003H\u00c6\u0003J\t\u0010J\u001a\u00020\u0019H\u00c6\u0003J\t\u0010K\u001a\u00020\u0019H\u00c6\u0003J\t\u0010L\u001a\u00020\u0003H\u00c6\u0003J\u00db\u0001\u0010M\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010N\u001a\u00020\u00032\b\u0010O\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010P\u001a\u00020\u0006H\u00d6\u0081\u0004J\n\u0010Q\u001a\u00020\u000bH\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001fR\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001fR\u0011\u0010\t\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\"R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\f\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010'R\u0011\u0010\r\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001fR\u0011\u0010\u000e\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010'R\u0011\u0010\u000f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001fR\u0011\u0010\u0010\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001fR\u0011\u0010\u0011\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001fR\u0011\u0010\u0012\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001fR\u0011\u0010\u0013\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001fR\u0011\u0010\u0014\u001a\u00020\u0015\u00a2\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\u0016\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b2\u0010\u001fR\u0011\u0010\u0017\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b3\u0010\u001fR\u0011\u0010\u0018\u001a\u00020\u0019\u00a2\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0011\u0010\u001a\u001a\u00020\u0019\u00a2\u0006\b\n\u0000\u001a\u0004\b6\u00105R\u0011\u0010\u001b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b7\u0010\u001f\u00ca\u0001\f\bT\u0012\b\bU\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006S"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/model/AppSettings;", "", "autoPlayNextEpisode", "", "showCountdownOverlay", "countdownDurationSeconds", "", "brightnessGestureEnabled", "volumeGestureEnabled", "totalCacheSizeMb", "preferredServer", "", "preferredLanguage", "enableDoH", "dnsProvider", "christmasEffectsEnabled", "christmasSnowAnimated", "showBibleVerses", "adsEnabled", "showAdNext", "episodeAdFrequency", "Lcom/darkdeveloper/kawaiianimes/domain/model/EpisodeAdFrequency;", "personalizedAdsEnabled", "hasChosenAdsPrivacy", "lastListsSyncTimestamp", "", "lastProgressSyncTimestamp", "uploadedLocalProgress", "<init>", "(ZZIZZILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZZZZZLcom/darkdeveloper/kawaiianimes/domain/model/EpisodeAdFrequency;ZZJJZ)V", "getAutoPlayNextEpisode", "()Z", "getShowCountdownOverlay", "getCountdownDurationSeconds", "()I", "getBrightnessGestureEnabled", "getVolumeGestureEnabled", "getTotalCacheSizeMb", "getPreferredServer", "()Ljava/lang/String;", "getPreferredLanguage", "getEnableDoH", "getDnsProvider", "getChristmasEffectsEnabled", "getChristmasSnowAnimated", "getShowBibleVerses", "getAdsEnabled", "getShowAdNext", "getEpisodeAdFrequency", "()Lcom/darkdeveloper/kawaiianimes/domain/model/EpisodeAdFrequency;", "getPersonalizedAdsEnabled", "getHasChosenAdsPrivacy", "getLastListsSyncTimestamp", "()J", "getLastProgressSyncTimestamp", "getUploadedLocalProgress", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "copy", "equals", "other", "hashCode", "toString", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class AppSettings {
    public static final Companion Companion = new Companion(0);
    private final boolean autoPlayNextEpisode;
    private final boolean showCountdownOverlay;
    private final int countdownDurationSeconds;
    private final boolean brightnessGestureEnabled;
    private final boolean volumeGestureEnabled;
    private final int totalCacheSizeMb;
    private final String preferredServer;
    private final String preferredLanguage;
    private final boolean enableDoH;
    private final String dnsProvider;
    private final boolean christmasEffectsEnabled;
    private final boolean christmasSnowAnimated;
    private final boolean showBibleVerses;
    private final boolean adsEnabled;
    private final boolean showAdNext;
    private final EpisodeAdFrequency episodeAdFrequency;
    private final boolean personalizedAdsEnabled;
    private final boolean hasChosenAdsPrivacy;
    private final long lastListsSyncTimestamp;
    private final long lastProgressSyncTimestamp;
    private final boolean uploadedLocalProgress;
    @JvmField
    public static final int $stable;
    private static final AppSettings DEFAULT;
    private static final List<Integer> CACHE_OPTIONS_MB;
    private static final List<Integer> COUNTDOWN_OPTIONS;
    private static final List<String> SERVER_OPTIONS;
    private static final List<String> LANGUAGE_OPTIONS;
    private static final List<String> DNS_PROVIDERS;

    /*
     * WARNING - void declaration
     */
    public AppSettings(boolean autoPlayNextEpisode, boolean showCountdownOverlay, int countdownDurationSeconds, boolean brightnessGestureEnabled, boolean volumeGestureEnabled, int totalCacheSizeMb, String preferredServer, String preferredLanguage, boolean enableDoH, String dnsProvider, boolean christmasEffectsEnabled, boolean christmasSnowAnimated, boolean showBibleVerses, boolean adsEnabled, boolean showAdNext, EpisodeAdFrequency episodeAdFrequency, boolean personalizedAdsEnabled, boolean hasChosenAdsPrivacy, long lastListsSyncTimestamp, long lastProgressSyncTimestamp, boolean uploadedLocalProgress) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)preferredServer, (String)"preferredServer");
        Intrinsics.checkNotNullParameter((Object)preferredLanguage, (String)"preferredLanguage");
        Intrinsics.checkNotNullParameter((Object)dnsProvider, (String)"dnsProvider");
        Intrinsics.checkNotNullParameter((Object)((Object)episodeAdFrequency), (String)"episodeAdFrequency");
        this.autoPlayNextEpisode = var1_1;
        this.showCountdownOverlay = var2_2;
        this.countdownDurationSeconds = var3_3;
        this.brightnessGestureEnabled = brightnessGestureEnabled;
        this.volumeGestureEnabled = volumeGestureEnabled;
        this.totalCacheSizeMb = totalCacheSizeMb;
        this.preferredServer = preferredServer;
        this.preferredLanguage = preferredLanguage;
        this.enableDoH = enableDoH;
        this.dnsProvider = dnsProvider;
        this.christmasEffectsEnabled = christmasEffectsEnabled;
        this.christmasSnowAnimated = christmasSnowAnimated;
        this.showBibleVerses = showBibleVerses;
        this.adsEnabled = adsEnabled;
        this.showAdNext = showAdNext;
        this.episodeAdFrequency = episodeAdFrequency;
        this.personalizedAdsEnabled = personalizedAdsEnabled;
        this.hasChosenAdsPrivacy = hasChosenAdsPrivacy;
        this.lastListsSyncTimestamp = lastListsSyncTimestamp;
        this.lastProgressSyncTimestamp = lastProgressSyncTimestamp;
        this.uploadedLocalProgress = uploadedLocalProgress;
    }

    private /* synthetic */ AppSettings(boolean bl, boolean bl2, int n, boolean bl3, boolean bl4, int n2, String string2, String string3, boolean bl5, String string4, boolean bl6, boolean bl7, boolean bl8, boolean bl9, boolean bl10, EpisodeAdFrequency episodeAdFrequency, boolean bl11, boolean bl12, long l, long l2, boolean bl13, int n3) {
        string2 = "";
        string3 = "";
        string4 = "Cloudflare";
        episodeAdFrequency = EpisodeAdFrequency.EVERY_TWO_EPISODES;
        this(true, true, 10, true, true, 300, string2, string3, false, string4, true, true, true, true, true, episodeAdFrequency, false, false, 0L, 0L, false);
    }

    public final boolean getAutoPlayNextEpisode() {
        return this.autoPlayNextEpisode;
    }

    public final boolean getShowCountdownOverlay() {
        return this.showCountdownOverlay;
    }

    public final int getCountdownDurationSeconds() {
        return this.countdownDurationSeconds;
    }

    public final boolean getBrightnessGestureEnabled() {
        return this.brightnessGestureEnabled;
    }

    public final boolean getVolumeGestureEnabled() {
        return this.volumeGestureEnabled;
    }

    public final int getTotalCacheSizeMb() {
        return this.totalCacheSizeMb;
    }

    public final String getPreferredServer() {
        return this.preferredServer;
    }

    public final String getPreferredLanguage() {
        return this.preferredLanguage;
    }

    public final boolean getEnableDoH() {
        return this.enableDoH;
    }

    public final String getDnsProvider() {
        return this.dnsProvider;
    }

    public final boolean getChristmasEffectsEnabled() {
        return this.christmasEffectsEnabled;
    }

    public final boolean getChristmasSnowAnimated() {
        return this.christmasSnowAnimated;
    }

    public final boolean getShowBibleVerses() {
        return this.showBibleVerses;
    }

    public final boolean getAdsEnabled() {
        return this.adsEnabled;
    }

    public final boolean getShowAdNext() {
        return this.showAdNext;
    }

    public final EpisodeAdFrequency getEpisodeAdFrequency() {
        return this.episodeAdFrequency;
    }

    public final boolean getPersonalizedAdsEnabled() {
        return this.personalizedAdsEnabled;
    }

    public final boolean getHasChosenAdsPrivacy() {
        return this.hasChosenAdsPrivacy;
    }

    public final long getLastListsSyncTimestamp() {
        return this.lastListsSyncTimestamp;
    }

    public final long getLastProgressSyncTimestamp() {
        return this.lastProgressSyncTimestamp;
    }

    public final boolean getUploadedLocalProgress() {
        return this.uploadedLocalProgress;
    }

    private boolean component1() {
        return this.autoPlayNextEpisode;
    }

    private boolean component2() {
        return this.showCountdownOverlay;
    }

    private int component3() {
        return this.countdownDurationSeconds;
    }

    private boolean component4() {
        return this.brightnessGestureEnabled;
    }

    private boolean component5() {
        return this.volumeGestureEnabled;
    }

    private int component6() {
        return this.totalCacheSizeMb;
    }

    private String component7() {
        return this.preferredServer;
    }

    private String component8() {
        return this.preferredLanguage;
    }

    private boolean component9() {
        return this.enableDoH;
    }

    private String component10() {
        return this.dnsProvider;
    }

    private boolean component11() {
        return this.christmasEffectsEnabled;
    }

    private boolean component12() {
        return this.christmasSnowAnimated;
    }

    private boolean component13() {
        return this.showBibleVerses;
    }

    private boolean component14() {
        return this.adsEnabled;
    }

    private boolean component15() {
        return this.showAdNext;
    }

    private EpisodeAdFrequency component16() {
        return this.episodeAdFrequency;
    }

    private boolean component17() {
        return this.personalizedAdsEnabled;
    }

    private boolean component18() {
        return this.hasChosenAdsPrivacy;
    }

    private long component19() {
        return this.lastListsSyncTimestamp;
    }

    private long component20() {
        return this.lastProgressSyncTimestamp;
    }

    private boolean component21() {
        return this.uploadedLocalProgress;
    }

    /*
     * WARNING - void declaration
     */
    private static AppSettings copy(boolean autoPlayNextEpisode, boolean showCountdownOverlay, int countdownDurationSeconds, boolean brightnessGestureEnabled, boolean volumeGestureEnabled, int totalCacheSizeMb, String preferredServer, String preferredLanguage, boolean enableDoH, String dnsProvider, boolean christmasEffectsEnabled, boolean christmasSnowAnimated, boolean showBibleVerses, boolean adsEnabled, boolean showAdNext, EpisodeAdFrequency episodeAdFrequency, boolean personalizedAdsEnabled, boolean hasChosenAdsPrivacy, long lastListsSyncTimestamp, long lastProgressSyncTimestamp, boolean uploadedLocalProgress) {
        void var3_3;
        void var2_2;
        void var1_1;
        boolean bl;
        Intrinsics.checkNotNullParameter((Object)preferredServer, (String)"preferredServer");
        Intrinsics.checkNotNullParameter((Object)preferredLanguage, (String)"preferredLanguage");
        Intrinsics.checkNotNullParameter((Object)dnsProvider, (String)"dnsProvider");
        Intrinsics.checkNotNullParameter((Object)((Object)episodeAdFrequency), (String)"episodeAdFrequency");
        return new AppSettings(bl, (boolean)var1_1, (int)var2_2, (boolean)var3_3, volumeGestureEnabled, totalCacheSizeMb, preferredServer, preferredLanguage, enableDoH, dnsProvider, christmasEffectsEnabled, christmasSnowAnimated, showBibleVerses, adsEnabled, showAdNext, episodeAdFrequency, personalizedAdsEnabled, hasChosenAdsPrivacy, lastListsSyncTimestamp, lastProgressSyncTimestamp, uploadedLocalProgress);
    }

    /*
     * WARNING - void declaration
     */
    private static /* synthetic */ AppSettings copy$default$7331cc5(AppSettings appSettings, boolean bl, boolean bl2, int n, boolean bl3, boolean bl4, int n2, String string2, String string3, boolean bl5, String string4, boolean bl6, boolean bl7, boolean bl8, boolean bl9, boolean bl10, EpisodeAdFrequency episodeAdFrequency, boolean bl11, boolean bl12, long l, long l2, boolean bl13, int n3) {
        boolean bl14;
        long l3;
        long l4;
        boolean bl15;
        boolean bl16;
        EpisodeAdFrequency episodeAdFrequency2;
        boolean bl17;
        boolean bl18;
        boolean bl19;
        boolean bl20;
        boolean bl21;
        String string5;
        boolean bl22;
        String string6;
        String string7;
        int n4;
        boolean bl23;
        boolean bl24;
        boolean bl25;
        boolean bl26;
        void var24_33;
        if ((var24_33 & 1) != 0) {
            bl = appSettings.autoPlayNextEpisode;
        }
        if ((var24_33 & 2) != 0) {
            bl26 = appSettings.showCountdownOverlay;
        }
        if ((var24_33 & 4) != 0) {
            bl25 = appSettings.countdownDurationSeconds;
        }
        if ((var24_33 & 8) != 0) {
            bl24 = appSettings.brightnessGestureEnabled;
        }
        if ((var24_33 & 0x10) != 0) {
            bl23 = appSettings.volumeGestureEnabled;
        }
        if ((var24_33 & 0x20) != 0) {
            n4 = appSettings.totalCacheSizeMb;
        }
        if ((var24_33 & 0x40) != 0) {
            string7 = appSettings.preferredServer;
        }
        if ((var24_33 & 0x80) != 0) {
            string6 = appSettings.preferredLanguage;
        }
        if ((var24_33 & 0x100) != 0) {
            bl22 = appSettings.enableDoH;
        }
        if ((var24_33 & 0x200) != 0) {
            string5 = appSettings.dnsProvider;
        }
        if ((var24_33 & 0x400) != 0) {
            bl21 = appSettings.christmasEffectsEnabled;
        }
        if ((var24_33 & 0x800) != 0) {
            bl20 = appSettings.christmasSnowAnimated;
        }
        if ((var24_33 & 0x1000) != 0) {
            bl19 = appSettings.showBibleVerses;
        }
        if ((var24_33 & 0x2000) != 0) {
            bl18 = appSettings.adsEnabled;
        }
        if ((var24_33 & 0x4000) != 0) {
            bl17 = appSettings.showAdNext;
        }
        if ((var24_33 & 0x8000) != 0) {
            episodeAdFrequency2 = appSettings.episodeAdFrequency;
        }
        if ((var24_33 & 0x10000) != 0) {
            bl16 = appSettings.personalizedAdsEnabled;
        }
        if ((var24_33 & 0x20000) != 0) {
            bl15 = appSettings.hasChosenAdsPrivacy;
        }
        if ((var24_33 & 0x40000) != 0) {
            l4 = appSettings.lastListsSyncTimestamp;
        }
        if ((var24_33 & 0x80000) != 0) {
            l3 = appSettings.lastProgressSyncTimestamp;
        }
        if ((var24_33 & 0x100000) != 0) {
            bl14 = appSettings.uploadedLocalProgress;
        }
        boolean bl27 = bl;
        boolean bl28 = bl25;
        boolean bl29 = bl24;
        String string8 = string7;
        boolean bl30 = bl21;
        boolean bl31 = bl20;
        boolean bl32 = bl19;
        boolean bl33 = bl18;
        boolean bl34 = bl16;
        boolean bl35 = bl15;
        bl15 = bl14;
        long l5 = l3;
        long l6 = l4;
        bl16 = bl35;
        boolean bl36 = bl34;
        EpisodeAdFrequency episodeAdFrequency3 = episodeAdFrequency2;
        bl18 = bl17;
        bl19 = bl33;
        bl20 = bl32;
        bl21 = bl31;
        boolean bl37 = bl30;
        String string9 = string5;
        boolean bl38 = bl22;
        string7 = string6;
        String string10 = string8;
        int n5 = n4;
        bl24 = bl23;
        bl25 = bl29;
        boolean bl39 = bl28;
        bl = bl26;
        boolean bl272 = bl27;
        Intrinsics.checkNotNullParameter((Object)string10, (String)"preferredServer");
        Intrinsics.checkNotNullParameter((Object)string7, (String)"preferredLanguage");
        Intrinsics.checkNotNullParameter((Object)string9, (String)"dnsProvider");
        Intrinsics.checkNotNullParameter((Object)((Object)episodeAdFrequency3), (String)"episodeAdFrequency");
        return new AppSettings(bl272, bl, bl39 ? 1 : 0, bl25, bl24, n5, string10, string7, bl38, string9, bl37, bl21, bl20, bl19, bl18, episodeAdFrequency3, bl36, bl16, l6, l5, bl15);
    }

    public final String toString() {
        return "AppSettings(autoPlayNextEpisode=" + this.autoPlayNextEpisode + ", showCountdownOverlay=" + this.showCountdownOverlay + ", countdownDurationSeconds=" + this.countdownDurationSeconds + ", brightnessGestureEnabled=" + this.brightnessGestureEnabled + ", volumeGestureEnabled=" + this.volumeGestureEnabled + ", totalCacheSizeMb=" + this.totalCacheSizeMb + ", preferredServer=" + this.preferredServer + ", preferredLanguage=" + this.preferredLanguage + ", enableDoH=" + this.enableDoH + ", dnsProvider=" + this.dnsProvider + ", christmasEffectsEnabled=" + this.christmasEffectsEnabled + ", christmasSnowAnimated=" + this.christmasSnowAnimated + ", showBibleVerses=" + this.showBibleVerses + ", adsEnabled=" + this.adsEnabled + ", showAdNext=" + this.showAdNext + ", episodeAdFrequency=" + this.episodeAdFrequency + ", personalizedAdsEnabled=" + this.personalizedAdsEnabled + ", hasChosenAdsPrivacy=" + this.hasChosenAdsPrivacy + ", lastListsSyncTimestamp=" + this.lastListsSyncTimestamp + ", lastProgressSyncTimestamp=" + this.lastProgressSyncTimestamp + ", uploadedLocalProgress=" + this.uploadedLocalProgress + ")";
    }

    public final int hashCode() {
        int n = Boolean.hashCode(this.autoPlayNextEpisode);
        n = n * 31 + Boolean.hashCode(this.showCountdownOverlay);
        n = n * 31 + Integer.hashCode(this.countdownDurationSeconds);
        n = n * 31 + Boolean.hashCode(this.brightnessGestureEnabled);
        n = n * 31 + Boolean.hashCode(this.volumeGestureEnabled);
        n = n * 31 + Integer.hashCode(this.totalCacheSizeMb);
        n = n * 31 + this.preferredServer.hashCode();
        n = n * 31 + this.preferredLanguage.hashCode();
        n = n * 31 + Boolean.hashCode(this.enableDoH);
        n = n * 31 + this.dnsProvider.hashCode();
        n = n * 31 + Boolean.hashCode(this.christmasEffectsEnabled);
        n = n * 31 + Boolean.hashCode(this.christmasSnowAnimated);
        n = n * 31 + Boolean.hashCode(this.showBibleVerses);
        n = n * 31 + Boolean.hashCode(this.adsEnabled);
        n = n * 31 + Boolean.hashCode(this.showAdNext);
        n = n * 31 + this.episodeAdFrequency.hashCode();
        n = n * 31 + Boolean.hashCode(this.personalizedAdsEnabled);
        n = n * 31 + Boolean.hashCode(this.hasChosenAdsPrivacy);
        n = n * 31 + Long.hashCode(this.lastListsSyncTimestamp);
        n = n * 31 + Long.hashCode(this.lastProgressSyncTimestamp);
        n = n * 31 + Boolean.hashCode(this.uploadedLocalProgress);
        return n;
    }

    public final boolean equals(Object other) {
        AppSettings appSettings;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppSettings)) {
            return false;
        }
        appSettings = appSettings;
        if (this.autoPlayNextEpisode != appSettings.autoPlayNextEpisode) {
            return false;
        }
        if (this.showCountdownOverlay != appSettings.showCountdownOverlay) {
            return false;
        }
        if (this.countdownDurationSeconds != appSettings.countdownDurationSeconds) {
            return false;
        }
        if (this.brightnessGestureEnabled != appSettings.brightnessGestureEnabled) {
            return false;
        }
        if (this.volumeGestureEnabled != appSettings.volumeGestureEnabled) {
            return false;
        }
        if (this.totalCacheSizeMb != appSettings.totalCacheSizeMb) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.preferredServer, (Object)appSettings.preferredServer)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.preferredLanguage, (Object)appSettings.preferredLanguage)) {
            return false;
        }
        if (this.enableDoH != appSettings.enableDoH) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.dnsProvider, (Object)appSettings.dnsProvider)) {
            return false;
        }
        if (this.christmasEffectsEnabled != appSettings.christmasEffectsEnabled) {
            return false;
        }
        if (this.christmasSnowAnimated != appSettings.christmasSnowAnimated) {
            return false;
        }
        if (this.showBibleVerses != appSettings.showBibleVerses) {
            return false;
        }
        if (this.adsEnabled != appSettings.adsEnabled) {
            return false;
        }
        if (this.showAdNext != appSettings.showAdNext) {
            return false;
        }
        if (this.episodeAdFrequency != appSettings.episodeAdFrequency) {
            return false;
        }
        if (this.personalizedAdsEnabled != appSettings.personalizedAdsEnabled) {
            return false;
        }
        if (this.hasChosenAdsPrivacy != appSettings.hasChosenAdsPrivacy) {
            return false;
        }
        if (this.lastListsSyncTimestamp != appSettings.lastListsSyncTimestamp) {
            return false;
        }
        if (this.lastProgressSyncTimestamp != appSettings.lastProgressSyncTimestamp) {
            return false;
        }
        return this.uploadedLocalProgress == appSettings.uploadedLocalProgress;
    }

    public AppSettings() {
        this(false, false, 0, false, false, 0, null, null, false, null, false, false, false, false, false, null, false, false, 0L, 0L, false, 0x1FFFFF);
    }

    static {
        DEFAULT = new AppSettings(false, false, 0, false, false, 0, null, null, false, null, false, false, false, false, false, null, false, false, 0L, 0L, false, 0x1FFFFF);
        Object[] objectArray = new Integer[3];
        Object[] objectArray2 = objectArray;
        objectArray[0] = 300;
        objectArray2[1] = 500;
        objectArray2[2] = 1024;
        CACHE_OPTIONS_MB = CollectionsKt.listOf((Object[])objectArray2);
        Integer[] integerArray = new Integer[4];
        objectArray2 = integerArray;
        integerArray[0] = 5;
        objectArray2[1] = 10;
        objectArray2[2] = 15;
        objectArray2[3] = 20;
        COUNTDOWN_OPTIONS = CollectionsKt.listOf((Object[])objectArray2);
        String[] stringArray = new String[3];
        objectArray2 = stringArray;
        stringArray[0] = "";
        objectArray2[1] = "Delta";
        objectArray2[2] = "Epsilon";
        SERVER_OPTIONS = CollectionsKt.listOf((Object[])objectArray2);
        String[] stringArray2 = new String[4];
        objectArray2 = stringArray2;
        stringArray2[0] = "";
        objectArray2[1] = "0";
        objectArray2[2] = "1";
        objectArray2[3] = "2";
        LANGUAGE_OPTIONS = CollectionsKt.listOf((Object[])objectArray2);
        String[] stringArray3 = new String[4];
        objectArray2 = stringArray3;
        stringArray3[0] = "Cloudflare";
        objectArray2[1] = "Google";
        objectArray2[2] = "AdGuard";
        objectArray2[3] = "Quad9";
        DNS_PROVIDERS = CollectionsKt.listOf((Object[])objectArray2);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nJ\u000e\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u0012J\u000e\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0012R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\fR\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\f\u00a8\u0006\u001b"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/model/AppSettings$Companion;", "", "<init>", "()V", "DEFAULT", "Lcom/darkdeveloper/kawaiianimes/domain/model/AppSettings;", "getDEFAULT", "()Lcom/darkdeveloper/kawaiianimes/domain/model/AppSettings;", "CACHE_OPTIONS_MB", "", "", "getCACHE_OPTIONS_MB", "()Ljava/util/List;", "validTotalCacheSizeMb", "value", "COUNTDOWN_OPTIONS", "getCOUNTDOWN_OPTIONS", "SERVER_OPTIONS", "", "getSERVER_OPTIONS", "LANGUAGE_OPTIONS", "getLANGUAGE_OPTIONS", "validPreferredLanguage", "preferredLanguageLabel", "code", "DNS_PROVIDERS", "getDNS_PROVIDERS", "KawaiiAnimesKMP:composeApp"})
    @SourceDebugExtension(value={"SMAP\nAppSettings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppSettings.kt\ncom/darkdeveloper/kawaiianimes/domain/model/AppSettings$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,73:1\n1#2:74\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        public static AppSettings getDEFAULT() {
            return DEFAULT;
        }

        public static List<Integer> getCACHE_OPTIONS_MB() {
            return CACHE_OPTIONS_MB;
        }

        /*
         * WARNING - void declaration
         */
        public final int validTotalCacheSizeMb(int value) {
            void var2_3;
            Integer n = value;
            int it = ((Number)n).intValue();
            Integer n2 = CACHE_OPTIONS_MB.contains((int)var2_3) ? n : null;
            if (n2 != null) {
                return n2;
            }
            return DEFAULT.getTotalCacheSizeMb();
        }

        public static List<Integer> getCOUNTDOWN_OPTIONS() {
            return COUNTDOWN_OPTIONS;
        }

        public static List<String> getSERVER_OPTIONS() {
            return SERVER_OPTIONS;
        }

        public static List<String> getLANGUAGE_OPTIONS() {
            return LANGUAGE_OPTIONS;
        }

        /*
         * WARNING - void declaration
         */
        public final String validPreferredLanguage(String value) {
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)value, (String)"value");
            void it = var1_1;
            Object object = LANGUAGE_OPTIONS.contains(var2_2) ? var1_1 : null;
            if (object == null) {
                object = DEFAULT.getPreferredLanguage();
            }
            return object;
        }

        public static String preferredLanguageLabel(String code) {
            String string2;
            Intrinsics.checkNotNullParameter((Object)code, (String)"code");
            int n = -1;
            switch (string2.hashCode()) {
                case 48: {
                    if (string2.equals("0")) {
                        n = 1;
                    }
                    break;
                }
                case 49: {
                    if (string2.equals("1")) {
                        n = 2;
                    }
                    break;
                }
                case 50: {
                    if (string2.equals("2")) {
                        n = 3;
                    }
                    break;
                }
            }
            switch (n) {
                case 1: {
                    return "Subtitulado (SUB)";
                }
                case 2: {
                    return "Espa\u00f1ol Latino (LAT)";
                }
                case 3: {
                    return "Castellano (CAST)";
                }
            }
            return "Autom\u00e1tico (\u00faltimo por serie)";
        }

        public static List<String> getDNS_PROVIDERS() {
            return DNS_PROVIDERS;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

