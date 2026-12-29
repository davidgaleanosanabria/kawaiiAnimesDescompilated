package com.darkdeveloper.kawaiianimes.domain.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.utils.User32;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AppSettings.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/model/AppSettings.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b:\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 R2\u00020\u0001:\u0001RBÙ\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0019\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0019\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0006HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0006HÆ\u0003J\t\u0010>\u001a\u00020\u000bHÆ\u0003J\t\u0010?\u001a\u00020\u000bHÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u000bHÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u0015HÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u0003HÆ\u0003J\t\u0010J\u001a\u00020\u0019HÆ\u0003J\t\u0010K\u001a\u00020\u0019HÆ\u0003J\t\u0010L\u001a\u00020\u0003HÆ\u0003JÛ\u0001\u0010M\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u0003HÆ\u0001J\u0014\u0010N\u001a\u00020\u00032\b\u0010O\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010P\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010Q\u001a\u00020\u000bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001fR\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\"R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010'R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001fR\u0011\u0010\u000e\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b*\u0010'R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001fR\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001fR\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001fR\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001fR\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001fR\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u001fR\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u001fR\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0011\u0010\u001a\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b6\u00105R\u0011\u0010\u001b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\u001fÊ\u0001\f\bT\u0012\b\bU\u0012\u0004\b\u0003\u0010\u0002¨\u0006S"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/model/AppSettings;", "", "autoPlayNextEpisode", "", "showCountdownOverlay", "countdownDurationSeconds", "", "brightnessGestureEnabled", "volumeGestureEnabled", "totalCacheSizeMb", "preferredServer", "", "preferredLanguage", "enableDoH", "dnsProvider", "christmasEffectsEnabled", "christmasSnowAnimated", "showBibleVerses", "adsEnabled", "showAdNext", "episodeAdFrequency", "Lcom/darkdeveloper/kawaiianimes/domain/model/EpisodeAdFrequency;", "personalizedAdsEnabled", "hasChosenAdsPrivacy", "lastListsSyncTimestamp", "", "lastProgressSyncTimestamp", "uploadedLocalProgress", "<init>", "(ZZIZZILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZZZZZLcom/darkdeveloper/kawaiianimes/domain/model/EpisodeAdFrequency;ZZJJZ)V", "getAutoPlayNextEpisode", "()Z", "getShowCountdownOverlay", "getCountdownDurationSeconds", "()I", "getBrightnessGestureEnabled", "getVolumeGestureEnabled", "getTotalCacheSizeMb", "getPreferredServer", "()Ljava/lang/String;", "getPreferredLanguage", "getEnableDoH", "getDnsProvider", "getChristmasEffectsEnabled", "getChristmasSnowAnimated", "getShowBibleVerses", "getAdsEnabled", "getShowAdNext", "getEpisodeAdFrequency", "()Lcom/darkdeveloper/kawaiianimes/domain/model/EpisodeAdFrequency;", "getPersonalizedAdsEnabled", "getHasChosenAdsPrivacy", "getLastListsSyncTimestamp", "()J", "getLastProgressSyncTimestamp", "getUploadedLocalProgress", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "copy", "equals", "other", "hashCode", "toString", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class AppSettings {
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
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final AppSettings DEFAULT = new AppSettings(false, false, 0, false, false, 0, null, null, false, null, false, false, false, false, false, null, false, false, 0, 0, false, 2097151);
    private static final List<Integer> CACHE_OPTIONS_MB = CollectionsKt.listOf(new Integer[]{300, 500, 1024});
    private static final List<Integer> COUNTDOWN_OPTIONS = CollectionsKt.listOf(new Integer[]{5, 10, 15, 20});
    private static final List<String> SERVER_OPTIONS = CollectionsKt.listOf(new String[]{"", "Delta", "Epsilon"});
    private static final List<String> LANGUAGE_OPTIONS = CollectionsKt.listOf(new String[]{"", "0", "1", "2"});
    private static final List<String> DNS_PROVIDERS = CollectionsKt.listOf(new String[]{"Cloudflare", "Google", "AdGuard", "Quad9"});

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

    private static AppSettings copy(boolean autoPlayNextEpisode, boolean showCountdownOverlay, int countdownDurationSeconds, boolean brightnessGestureEnabled, boolean volumeGestureEnabled, int totalCacheSizeMb, String preferredServer, String preferredLanguage, boolean enableDoH, String dnsProvider, boolean christmasEffectsEnabled, boolean christmasSnowAnimated, boolean showBibleVerses, boolean adsEnabled, boolean showAdNext, EpisodeAdFrequency episodeAdFrequency, boolean personalizedAdsEnabled, boolean hasChosenAdsPrivacy, long lastListsSyncTimestamp, long lastProgressSyncTimestamp, boolean uploadedLocalProgress) {
        Intrinsics.checkNotNullParameter(preferredServer, "preferredServer");
        Intrinsics.checkNotNullParameter(preferredLanguage, "preferredLanguage");
        Intrinsics.checkNotNullParameter(dnsProvider, "dnsProvider");
        Intrinsics.checkNotNullParameter(episodeAdFrequency, "episodeAdFrequency");
        return new AppSettings(autoPlayNextEpisode, showCountdownOverlay, countdownDurationSeconds, brightnessGestureEnabled, volumeGestureEnabled, totalCacheSizeMb, preferredServer, preferredLanguage, enableDoH, dnsProvider, christmasEffectsEnabled, christmasSnowAnimated, showBibleVerses, adsEnabled, showAdNext, episodeAdFrequency, personalizedAdsEnabled, hasChosenAdsPrivacy, lastListsSyncTimestamp, lastProgressSyncTimestamp, uploadedLocalProgress);
    }

    public final String toString() {
        boolean z = this.autoPlayNextEpisode;
        boolean z2 = this.showCountdownOverlay;
        int i = this.countdownDurationSeconds;
        boolean z3 = this.brightnessGestureEnabled;
        boolean z4 = this.volumeGestureEnabled;
        int i2 = this.totalCacheSizeMb;
        String str = this.preferredServer;
        String str2 = this.preferredLanguage;
        boolean z5 = this.enableDoH;
        String str3 = this.dnsProvider;
        boolean z6 = this.christmasEffectsEnabled;
        boolean z7 = this.christmasSnowAnimated;
        boolean z8 = this.showBibleVerses;
        boolean z9 = this.adsEnabled;
        boolean z10 = this.showAdNext;
        EpisodeAdFrequency episodeAdFrequency = this.episodeAdFrequency;
        boolean z11 = this.personalizedAdsEnabled;
        boolean z12 = this.hasChosenAdsPrivacy;
        long j = this.lastListsSyncTimestamp;
        long j2 = this.lastProgressSyncTimestamp;
        boolean z13 = this.uploadedLocalProgress;
        return "AppSettings(autoPlayNextEpisode=" + z + ", showCountdownOverlay=" + z2 + ", countdownDurationSeconds=" + i + ", brightnessGestureEnabled=" + z3 + ", volumeGestureEnabled=" + z4 + ", totalCacheSizeMb=" + i2 + ", preferredServer=" + str + ", preferredLanguage=" + str2 + ", enableDoH=" + z5 + ", dnsProvider=" + str3 + ", christmasEffectsEnabled=" + z6 + ", christmasSnowAnimated=" + z7 + ", showBibleVerses=" + z8 + ", adsEnabled=" + z9 + ", showAdNext=" + z10 + ", episodeAdFrequency=" + episodeAdFrequency + ", personalizedAdsEnabled=" + z11 + ", hasChosenAdsPrivacy=" + z12 + ", lastListsSyncTimestamp=" + j + ", lastProgressSyncTimestamp=" + z + ", uploadedLocalProgress=" + j2 + ")";
    }

    public final int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((Boolean.hashCode(this.autoPlayNextEpisode) * 31) + Boolean.hashCode(this.showCountdownOverlay)) * 31) + Integer.hashCode(this.countdownDurationSeconds)) * 31) + Boolean.hashCode(this.brightnessGestureEnabled)) * 31) + Boolean.hashCode(this.volumeGestureEnabled)) * 31) + Integer.hashCode(this.totalCacheSizeMb)) * 31) + this.preferredServer.hashCode()) * 31) + this.preferredLanguage.hashCode()) * 31) + Boolean.hashCode(this.enableDoH)) * 31) + this.dnsProvider.hashCode()) * 31) + Boolean.hashCode(this.christmasEffectsEnabled)) * 31) + Boolean.hashCode(this.christmasSnowAnimated)) * 31) + Boolean.hashCode(this.showBibleVerses)) * 31) + Boolean.hashCode(this.adsEnabled)) * 31) + Boolean.hashCode(this.showAdNext)) * 31) + this.episodeAdFrequency.hashCode()) * 31) + Boolean.hashCode(this.personalizedAdsEnabled)) * 31) + Boolean.hashCode(this.hasChosenAdsPrivacy)) * 31) + Long.hashCode(this.lastListsSyncTimestamp)) * 31) + Long.hashCode(this.lastProgressSyncTimestamp)) * 31) + Boolean.hashCode(this.uploadedLocalProgress);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppSettings)) {
            return false;
        }
        AppSettings appSettings = (AppSettings) other;
        return this.autoPlayNextEpisode == appSettings.autoPlayNextEpisode && this.showCountdownOverlay == appSettings.showCountdownOverlay && this.countdownDurationSeconds == appSettings.countdownDurationSeconds && this.brightnessGestureEnabled == appSettings.brightnessGestureEnabled && this.volumeGestureEnabled == appSettings.volumeGestureEnabled && this.totalCacheSizeMb == appSettings.totalCacheSizeMb && Intrinsics.areEqual(this.preferredServer, appSettings.preferredServer) && Intrinsics.areEqual(this.preferredLanguage, appSettings.preferredLanguage) && this.enableDoH == appSettings.enableDoH && Intrinsics.areEqual(this.dnsProvider, appSettings.dnsProvider) && this.christmasEffectsEnabled == appSettings.christmasEffectsEnabled && this.christmasSnowAnimated == appSettings.christmasSnowAnimated && this.showBibleVerses == appSettings.showBibleVerses && this.adsEnabled == appSettings.adsEnabled && this.showAdNext == appSettings.showAdNext && this.episodeAdFrequency == appSettings.episodeAdFrequency && this.personalizedAdsEnabled == appSettings.personalizedAdsEnabled && this.hasChosenAdsPrivacy == appSettings.hasChosenAdsPrivacy && this.lastListsSyncTimestamp == appSettings.lastListsSyncTimestamp && this.lastProgressSyncTimestamp == appSettings.lastProgressSyncTimestamp && this.uploadedLocalProgress == appSettings.uploadedLocalProgress;
    }

    public AppSettings() {
        this(false, false, 0, false, false, 0, null, null, false, null, false, false, false, false, false, null, false, false, 0L, 0L, false, 2097151);
    }

    public AppSettings(boolean autoPlayNextEpisode, boolean showCountdownOverlay, int countdownDurationSeconds, boolean brightnessGestureEnabled, boolean volumeGestureEnabled, int totalCacheSizeMb, String preferredServer, String preferredLanguage, boolean enableDoH, String dnsProvider, boolean christmasEffectsEnabled, boolean christmasSnowAnimated, boolean showBibleVerses, boolean adsEnabled, boolean showAdNext, EpisodeAdFrequency episodeAdFrequency, boolean personalizedAdsEnabled, boolean hasChosenAdsPrivacy, long lastListsSyncTimestamp, long lastProgressSyncTimestamp, boolean uploadedLocalProgress) {
        Intrinsics.checkNotNullParameter(preferredServer, "preferredServer");
        Intrinsics.checkNotNullParameter(preferredLanguage, "preferredLanguage");
        Intrinsics.checkNotNullParameter(dnsProvider, "dnsProvider");
        Intrinsics.checkNotNullParameter(episodeAdFrequency, "episodeAdFrequency");
        this.autoPlayNextEpisode = autoPlayNextEpisode;
        this.showCountdownOverlay = showCountdownOverlay;
        this.countdownDurationSeconds = countdownDurationSeconds;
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

    private /* synthetic */ AppSettings(boolean z, boolean z2, int i, boolean z3, boolean z4, int i2, String str, String str2, boolean z5, String str3, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, EpisodeAdFrequency episodeAdFrequency, boolean z11, boolean z12, long j, long j2, boolean z13, int i3) {
        this(true, true, 10, true, true, 300, "", "", false, "Cloudflare", true, true, true, true, true, EpisodeAdFrequency.EVERY_TWO_EPISODES, false, false, 0L, 0L, false);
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

    /* JADX INFO: compiled from: AppSettings.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/model/AppSettings$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nJ\u000e\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u0012J\u000e\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\fR\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\f¨\u0006\u001b"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/model/AppSettings$Companion;", "", "<init>", "()V", "DEFAULT", "Lcom/darkdeveloper/kawaiianimes/domain/model/AppSettings;", "getDEFAULT", "()Lcom/darkdeveloper/kawaiianimes/domain/model/AppSettings;", "CACHE_OPTIONS_MB", "", "", "getCACHE_OPTIONS_MB", "()Ljava/util/List;", "validTotalCacheSizeMb", "value", "COUNTDOWN_OPTIONS", "getCOUNTDOWN_OPTIONS", "SERVER_OPTIONS", "", "getSERVER_OPTIONS", "LANGUAGE_OPTIONS", "getLANGUAGE_OPTIONS", "validPreferredLanguage", "preferredLanguageLabel", "code", "DNS_PROVIDERS", "getDNS_PROVIDERS", "KawaiiAnimesKMP:composeApp"})
    @SourceDebugExtension({"SMAP\nAppSettings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppSettings.kt\ncom/darkdeveloper/kawaiianimes/domain/model/AppSettings$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,73:1\n1#2:74\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public static AppSettings getDEFAULT() {
            return AppSettings.DEFAULT;
        }

        public static List<Integer> getCACHE_OPTIONS_MB() {
            return AppSettings.CACHE_OPTIONS_MB;
        }

        public final int validTotalCacheSizeMb(int value) {
            Integer numValueOf = Integer.valueOf(value);
            int it = numValueOf.intValue();
            Companion companion = AppSettings.INSTANCE;
            Integer num = AppSettings.CACHE_OPTIONS_MB.contains(Integer.valueOf(it)) ? numValueOf : null;
            return num != null ? num.intValue() : AppSettings.DEFAULT.getTotalCacheSizeMb();
        }

        public static List<Integer> getCOUNTDOWN_OPTIONS() {
            return AppSettings.COUNTDOWN_OPTIONS;
        }

        public static List<String> getSERVER_OPTIONS() {
            return AppSettings.SERVER_OPTIONS;
        }

        public static List<String> getLANGUAGE_OPTIONS() {
            return AppSettings.LANGUAGE_OPTIONS;
        }

        public final String validPreferredLanguage(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            Companion companion = AppSettings.INSTANCE;
            String str = AppSettings.LANGUAGE_OPTIONS.contains(value) ? value : null;
            return str == null ? AppSettings.DEFAULT.getPreferredLanguage() : str;
        }

        public static String preferredLanguageLabel(String code) {
            Intrinsics.checkNotNullParameter(code, "code");
            switch (code) {
                case "0":
                    return "Subtitulado (SUB)";
                case "1":
                    return "Español Latino (LAT)";
                case "2":
                    return "Castellano (CAST)";
                default:
                    return "Automático (último por serie)";
            }
        }

        public static List<String> getDNS_PROVIDERS() {
            return AppSettings.DNS_PROVIDERS;
        }
    }

    private static /* synthetic */ AppSettings copy$default$7331cc5(AppSettings appSettings, boolean z, boolean z2, int i, boolean z3, boolean z4, int i2, String str, String str2, boolean z5, String str3, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, EpisodeAdFrequency episodeAdFrequency, boolean z11, boolean z12, long j, long j2, boolean z13, int i3) {
        if ((i3 & 1) != 0) {
            z = appSettings.autoPlayNextEpisode;
        }
        if ((i3 & 2) != 0) {
            z2 = appSettings.showCountdownOverlay;
        }
        if ((i3 & 4) != 0) {
            i = appSettings.countdownDurationSeconds;
        }
        if ((i3 & 8) != 0) {
            z3 = appSettings.brightnessGestureEnabled;
        }
        if ((i3 & 16) != 0) {
            z4 = appSettings.volumeGestureEnabled;
        }
        if ((i3 & 32) != 0) {
            i2 = appSettings.totalCacheSizeMb;
        }
        if ((i3 & 64) != 0) {
            str = appSettings.preferredServer;
        }
        if ((i3 & 128) != 0) {
            str2 = appSettings.preferredLanguage;
        }
        if ((i3 & 256) != 0) {
            z5 = appSettings.enableDoH;
        }
        if ((i3 & 512) != 0) {
            str3 = appSettings.dnsProvider;
        }
        if ((i3 & 1024) != 0) {
            z6 = appSettings.christmasEffectsEnabled;
        }
        if ((i3 & 2048) != 0) {
            z7 = appSettings.christmasSnowAnimated;
        }
        if ((i3 & 4096) != 0) {
            z8 = appSettings.showBibleVerses;
        }
        if ((i3 & 8192) != 0) {
            z9 = appSettings.adsEnabled;
        }
        if ((i3 & 16384) != 0) {
            z10 = appSettings.showAdNext;
        }
        if ((i3 & 32768) != 0) {
            episodeAdFrequency = appSettings.episodeAdFrequency;
        }
        if ((i3 & 65536) != 0) {
            z11 = appSettings.personalizedAdsEnabled;
        }
        if ((i3 & 131072) != 0) {
            z12 = appSettings.hasChosenAdsPrivacy;
        }
        if ((i3 & User32.WS_THICKFRAME) != 0) {
            j = appSettings.lastListsSyncTimestamp;
        }
        if ((i3 & 524288) != 0) {
            j2 = appSettings.lastProgressSyncTimestamp;
        }
        if ((i3 & 1048576) != 0) {
            z13 = appSettings.uploadedLocalProgress;
        }
        String str4 = str;
        String str5 = str2;
        String str6 = str3;
        EpisodeAdFrequency episodeAdFrequency2 = episodeAdFrequency;
        Intrinsics.checkNotNullParameter(str4, "preferredServer");
        Intrinsics.checkNotNullParameter(str5, "preferredLanguage");
        Intrinsics.checkNotNullParameter(str6, "dnsProvider");
        Intrinsics.checkNotNullParameter(episodeAdFrequency2, "episodeAdFrequency");
        return new AppSettings(z, z2, i, z3, z4, i2, str4, str5, z5, str6, z6, z7, z8, z9, z10, episodeAdFrequency2, z11, z12, j, j2, z13);
    }
}
