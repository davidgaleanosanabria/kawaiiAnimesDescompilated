package com.darkdeveloper.kawaiianimes.ui.player.viewmodel;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.player.error.PlayerError;
import com.darkdeveloper.kawaiianimes.utils.User32;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlayerUiState.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerUiState.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b[\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Bù\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\f\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u001b\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010!\u001a\u00020\"\u0012\b\b\u0002\u0010#\u001a\u00020\u0003\u0012\b\b\u0002\u0010$\u001a\u00020\u0003\u0012\b\b\u0002\u0010%\u001a\u00020\u0003\u0012\b\b\u0002\u0010&\u001a\u00020\u0003\u0012\b\b\u0002\u0010'\u001a\u00020\u0003\u0012\b\b\u0002\u0010(\u001a\u00020\u0003\u0012\b\b\u0002\u0010)\u001a\u00020\u0005\u0012\b\b\u0002\u0010*\u001a\u00020\u0003\u0012\b\b\u0002\u0010+\u001a\u00020\u0003¢\u0006\u0004\b,\u0010-J\t\u0010W\u001a\u00020\u0003HÆ\u0003J\t\u0010X\u001a\u00020\u0005HÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0015\u0010Z\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\bHÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000f\u0010\\\u001a\b\u0012\u0004\u0012\u00020\n0\fHÆ\u0003J\t\u0010]\u001a\u00020\u0005HÆ\u0003J\u000f\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00050\fHÆ\u0003J\u000f\u0010_\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010HÆ\u0003J\u000f\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010HÆ\u0003J\t\u0010a\u001a\u00020\u0013HÆ\u0003J\t\u0010b\u001a\u00020\u0013HÆ\u0003J\t\u0010c\u001a\u00020\u0013HÆ\u0003J\t\u0010d\u001a\u00020\u0005HÆ\u0003J\t\u0010e\u001a\u00020\u0005HÆ\u0003J\u0010\u0010f\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0002\u0010DJ\u0010\u0010g\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0002\u0010DJ\t\u0010h\u001a\u00020\u001bHÆ\u0003J\t\u0010i\u001a\u00020\u0003HÆ\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010\u001eHÆ\u0003J\u000b\u0010k\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010l\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0002\u0010DJ\t\u0010m\u001a\u00020\"HÆ\u0003J\t\u0010n\u001a\u00020\u0003HÆ\u0003J\t\u0010o\u001a\u00020\u0003HÆ\u0003J\t\u0010p\u001a\u00020\u0003HÆ\u0003J\t\u0010q\u001a\u00020\u0003HÆ\u0003J\t\u0010r\u001a\u00020\u0003HÆ\u0003J\t\u0010s\u001a\u00020\u0003HÆ\u0003J\t\u0010t\u001a\u00020\u0005HÆ\u0003J\t\u0010u\u001a\u00020\u0003HÆ\u0003J\t\u0010v\u001a\u00020\u0003HÆ\u0003J\u0080\u0003\u0010w\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f2\b\b\u0002\u0010\r\u001a\u00020\u00052\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00102\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u00052\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020\u00032\b\b\u0002\u0010$\u001a\u00020\u00032\b\b\u0002\u0010%\u001a\u00020\u00032\b\b\u0002\u0010&\u001a\u00020\u00032\b\b\u0002\u0010'\u001a\u00020\u00032\b\b\u0002\u0010(\u001a\u00020\u00032\b\b\u0002\u0010)\u001a\u00020\u00052\b\b\u0002\u0010*\u001a\u00020\u00032\b\b\u0002\u0010+\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010xJ\u0014\u0010y\u001a\u00020\u00032\b\u0010z\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010{\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010|\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010.R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b1\u00100R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b8\u00100R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\f¢\u0006\b\n\u0000\u001a\u0004\b9\u00107R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010¢\u0006\b\n\u0000\u001a\u0004\b<\u0010;R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0011\u0010\u0014\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b?\u0010>R\u0011\u0010\u0015\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b@\u0010>R\u0011\u0010\u0016\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bA\u00100R\u0011\u0010\u0017\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bB\u00100R\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0013¢\u0006\n\n\u0002\u0010E\u001a\u0004\bC\u0010DR\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u0013¢\u0006\n\n\u0002\u0010E\u001a\u0004\bF\u0010DR\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\bG\u0010HR\u0011\u0010\u001c\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010.R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u001e¢\u0006\b\n\u0000\u001a\u0004\bI\u0010JR\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bK\u00100R\u0015\u0010 \u001a\u0004\u0018\u00010\u0013¢\u0006\n\n\u0002\u0010E\u001a\u0004\bL\u0010DR\u0011\u0010!\u001a\u00020\"¢\u0006\b\n\u0000\u001a\u0004\bM\u0010NR\u0011\u0010#\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010.R\u0011\u0010$\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010.R\u0011\u0010%\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bO\u0010.R\u0011\u0010&\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bP\u0010.R\u0011\u0010'\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010.R\u0011\u0010(\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010.R\u0011\u0010)\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bR\u00100R\u0011\u0010*\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010.R\u0011\u0010+\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010.R\u0011\u0010S\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\bT\u0010.R\u0011\u0010U\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\bV\u0010.Ê\u0001\f\b~\u0012\b\b\u007f\u0012\u0004\b\u0003\u0010\u0000¨\u0006}"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerUiState;", "", "isLoading", "", "loadingMessage", "", "streamUrl", "streamHeaders", "", "currentServer", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/ResolvedServer;", "availableServers", "", "selectedLanguage", "availableLanguages", "cachedLanguages", "", "downloadedLanguages", "animeId", "", "episodeNumber", "episodeId", "animeName", "animePoster", "nextEpisodeNumber", "previousEpisodeNumber", "videoScaleMode", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/VideoScaleMode;", "isControlsLocked", "error", "Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError;", "networkBanner", "countdownSeconds", "playbackSpeed", "", "isSpeedBoostActive", "isAdPending", "adInProgress", "adRewarded", "pointUnlocked", "isAdBlockerDetected", "anime4KQuality", "isSpendingPoint", "isOfflineMode", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/ResolvedServer;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/Set;Ljava/util/Set;IIILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/VideoScaleMode;ZLcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError;Ljava/lang/String;Ljava/lang/Integer;FZZZZZZLjava/lang/String;ZZ)V", "()Z", "getLoadingMessage", "()Ljava/lang/String;", "getStreamUrl", "getStreamHeaders", "()Ljava/util/Map;", "getCurrentServer", "()Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/ResolvedServer;", "getAvailableServers", "()Ljava/util/List;", "getSelectedLanguage", "getAvailableLanguages", "getCachedLanguages", "()Ljava/util/Set;", "getDownloadedLanguages", "getAnimeId", "()I", "getEpisodeNumber", "getEpisodeId", "getAnimeName", "getAnimePoster", "getNextEpisodeNumber", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPreviousEpisodeNumber", "getVideoScaleMode", "()Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/VideoScaleMode;", "getError", "()Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError;", "getNetworkBanner", "getCountdownSeconds", "getPlaybackSpeed", "()F", "getAdInProgress", "getAdRewarded", "getPointUnlocked", "getAnime4KQuality", "hasNextEpisode", "getHasNextEpisode", "hasPreviousEpisode", "getHasPreviousEpisode", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "copy", "(ZLjava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/ResolvedServer;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/Set;Ljava/util/Set;IIILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/VideoScaleMode;ZLcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError;Ljava/lang/String;Ljava/lang/Integer;FZZZZZZLjava/lang/String;ZZ)Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerUiState;", "equals", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class PlayerUiState {
    private final boolean isLoading;
    private final String loadingMessage;
    private final String streamUrl;
    private final Map<String, String> streamHeaders;
    private final ResolvedServer currentServer;
    private final List<ResolvedServer> availableServers;
    private final String selectedLanguage;
    private final List<String> availableLanguages;
    private final Set<String> cachedLanguages;
    private final Set<String> downloadedLanguages;
    private final int animeId;
    private final int episodeNumber;
    private final int episodeId;
    private final String animeName;
    private final String animePoster;
    private final Integer nextEpisodeNumber;
    private final Integer previousEpisodeNumber;
    private final VideoScaleMode videoScaleMode;
    private final boolean isControlsLocked;
    private final PlayerError error;
    private final String networkBanner;
    private final Integer countdownSeconds;
    private final float playbackSpeed;
    private final boolean isSpeedBoostActive;
    private final boolean isAdPending;
    private final boolean adInProgress;
    private final boolean adRewarded;
    private final boolean pointUnlocked;
    private final boolean isAdBlockerDetected;
    private final String anime4KQuality;
    private final boolean isSpendingPoint;
    private final boolean isOfflineMode;

    @JvmField
    public static final int $stable = PlayerError.$stable;

    private boolean component1() {
        return this.isLoading;
    }

    private String component2() {
        return this.loadingMessage;
    }

    private String component3() {
        return this.streamUrl;
    }

    private Map<String, String> component4() {
        return this.streamHeaders;
    }

    private ResolvedServer component5() {
        return this.currentServer;
    }

    private List<ResolvedServer> component6() {
        return this.availableServers;
    }

    private String component7() {
        return this.selectedLanguage;
    }

    private List<String> component8() {
        return this.availableLanguages;
    }

    private Set<String> component9() {
        return this.cachedLanguages;
    }

    private Set<String> component10() {
        return this.downloadedLanguages;
    }

    private int component11() {
        return this.animeId;
    }

    private int component12() {
        return this.episodeNumber;
    }

    private int component13() {
        return this.episodeId;
    }

    private String component14() {
        return this.animeName;
    }

    private String component15() {
        return this.animePoster;
    }

    private Integer component16() {
        return this.nextEpisodeNumber;
    }

    private Integer component17() {
        return this.previousEpisodeNumber;
    }

    private VideoScaleMode component18() {
        return this.videoScaleMode;
    }

    private boolean component19() {
        return this.isControlsLocked;
    }

    private PlayerError component20() {
        return this.error;
    }

    private String component21() {
        return this.networkBanner;
    }

    private Integer component22() {
        return this.countdownSeconds;
    }

    private float component23() {
        return this.playbackSpeed;
    }

    private boolean component24() {
        return this.isSpeedBoostActive;
    }

    private boolean component25() {
        return this.isAdPending;
    }

    private boolean component26() {
        return this.adInProgress;
    }

    private boolean component27() {
        return this.adRewarded;
    }

    private boolean component28() {
        return this.pointUnlocked;
    }

    private boolean component29() {
        return this.isAdBlockerDetected;
    }

    private String component30() {
        return this.anime4KQuality;
    }

    private boolean component31() {
        return this.isSpendingPoint;
    }

    private boolean component32() {
        return this.isOfflineMode;
    }

    private static PlayerUiState copy(boolean isLoading, String loadingMessage, String streamUrl, Map<String, String> streamHeaders, ResolvedServer currentServer, List<ResolvedServer> availableServers, String selectedLanguage, List<String> availableLanguages, Set<String> cachedLanguages, Set<String> downloadedLanguages, int animeId, int episodeNumber, int episodeId, String animeName, String animePoster, Integer nextEpisodeNumber, Integer previousEpisodeNumber, VideoScaleMode videoScaleMode, boolean isControlsLocked, PlayerError error, String networkBanner, Integer countdownSeconds, float playbackSpeed, boolean isSpeedBoostActive, boolean isAdPending, boolean adInProgress, boolean adRewarded, boolean pointUnlocked, boolean isAdBlockerDetected, String anime4KQuality, boolean isSpendingPoint, boolean isOfflineMode) {
        Intrinsics.checkNotNullParameter(loadingMessage, "loadingMessage");
        Intrinsics.checkNotNullParameter(streamHeaders, "streamHeaders");
        Intrinsics.checkNotNullParameter(availableServers, "availableServers");
        Intrinsics.checkNotNullParameter(selectedLanguage, "selectedLanguage");
        Intrinsics.checkNotNullParameter(availableLanguages, "availableLanguages");
        Intrinsics.checkNotNullParameter(cachedLanguages, "cachedLanguages");
        Intrinsics.checkNotNullParameter(downloadedLanguages, "downloadedLanguages");
        Intrinsics.checkNotNullParameter(animeName, "animeName");
        Intrinsics.checkNotNullParameter(animePoster, "animePoster");
        Intrinsics.checkNotNullParameter(videoScaleMode, "videoScaleMode");
        Intrinsics.checkNotNullParameter(anime4KQuality, "anime4KQuality");
        return new PlayerUiState(isLoading, loadingMessage, streamUrl, streamHeaders, currentServer, availableServers, selectedLanguage, availableLanguages, cachedLanguages, downloadedLanguages, animeId, episodeNumber, episodeId, animeName, animePoster, nextEpisodeNumber, previousEpisodeNumber, videoScaleMode, isControlsLocked, error, networkBanner, countdownSeconds, playbackSpeed, isSpeedBoostActive, isAdPending, adInProgress, adRewarded, pointUnlocked, isAdBlockerDetected, anime4KQuality, isSpendingPoint, isOfflineMode);
    }

    public final String toString() {
        return "PlayerUiState(isLoading=" + this.isLoading + ", loadingMessage=" + this.loadingMessage + ", streamUrl=" + this.streamUrl + ", streamHeaders=" + this.streamHeaders + ", currentServer=" + this.currentServer + ", availableServers=" + this.availableServers + ", selectedLanguage=" + this.selectedLanguage + ", availableLanguages=" + this.availableLanguages + ", cachedLanguages=" + this.cachedLanguages + ", downloadedLanguages=" + this.downloadedLanguages + ", animeId=" + this.animeId + ", episodeNumber=" + this.episodeNumber + ", episodeId=" + this.episodeId + ", animeName=" + this.animeName + ", animePoster=" + this.animePoster + ", nextEpisodeNumber=" + this.nextEpisodeNumber + ", previousEpisodeNumber=" + this.previousEpisodeNumber + ", videoScaleMode=" + this.videoScaleMode + ", isControlsLocked=" + this.isControlsLocked + ", error=" + this.error + ", networkBanner=" + this.networkBanner + ", countdownSeconds=" + this.countdownSeconds + ", playbackSpeed=" + this.playbackSpeed + ", isSpeedBoostActive=" + this.isSpeedBoostActive + ", isAdPending=" + this.isAdPending + ", adInProgress=" + this.adInProgress + ", adRewarded=" + this.adRewarded + ", pointUnlocked=" + this.pointUnlocked + ", isAdBlockerDetected=" + this.isAdBlockerDetected + ", anime4KQuality=" + this.anime4KQuality + ", isSpendingPoint=" + this.isSpendingPoint + ", isOfflineMode=" + this.isOfflineMode + ")";
    }

    public final int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((Boolean.hashCode(this.isLoading) * 31) + this.loadingMessage.hashCode()) * 31) + (this.streamUrl == null ? 0 : this.streamUrl.hashCode())) * 31) + this.streamHeaders.hashCode()) * 31) + (this.currentServer == null ? 0 : this.currentServer.hashCode())) * 31) + this.availableServers.hashCode()) * 31) + this.selectedLanguage.hashCode()) * 31) + this.availableLanguages.hashCode()) * 31) + this.cachedLanguages.hashCode()) * 31) + this.downloadedLanguages.hashCode()) * 31) + Integer.hashCode(this.animeId)) * 31) + Integer.hashCode(this.episodeNumber)) * 31) + Integer.hashCode(this.episodeId)) * 31) + this.animeName.hashCode()) * 31) + this.animePoster.hashCode()) * 31) + (this.nextEpisodeNumber == null ? 0 : this.nextEpisodeNumber.hashCode())) * 31) + (this.previousEpisodeNumber == null ? 0 : this.previousEpisodeNumber.hashCode())) * 31) + this.videoScaleMode.hashCode()) * 31) + Boolean.hashCode(this.isControlsLocked)) * 31) + (this.error == null ? 0 : this.error.hashCode())) * 31) + (this.networkBanner == null ? 0 : this.networkBanner.hashCode())) * 31) + (this.countdownSeconds == null ? 0 : this.countdownSeconds.hashCode())) * 31) + Float.hashCode(this.playbackSpeed)) * 31) + Boolean.hashCode(this.isSpeedBoostActive)) * 31) + Boolean.hashCode(this.isAdPending)) * 31) + Boolean.hashCode(this.adInProgress)) * 31) + Boolean.hashCode(this.adRewarded)) * 31) + Boolean.hashCode(this.pointUnlocked)) * 31) + Boolean.hashCode(this.isAdBlockerDetected)) * 31) + this.anime4KQuality.hashCode()) * 31) + Boolean.hashCode(this.isSpendingPoint)) * 31) + Boolean.hashCode(this.isOfflineMode);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayerUiState)) {
            return false;
        }
        PlayerUiState playerUiState = (PlayerUiState) other;
        return this.isLoading == playerUiState.isLoading && Intrinsics.areEqual(this.loadingMessage, playerUiState.loadingMessage) && Intrinsics.areEqual(this.streamUrl, playerUiState.streamUrl) && Intrinsics.areEqual(this.streamHeaders, playerUiState.streamHeaders) && Intrinsics.areEqual(this.currentServer, playerUiState.currentServer) && Intrinsics.areEqual(this.availableServers, playerUiState.availableServers) && Intrinsics.areEqual(this.selectedLanguage, playerUiState.selectedLanguage) && Intrinsics.areEqual(this.availableLanguages, playerUiState.availableLanguages) && Intrinsics.areEqual(this.cachedLanguages, playerUiState.cachedLanguages) && Intrinsics.areEqual(this.downloadedLanguages, playerUiState.downloadedLanguages) && this.animeId == playerUiState.animeId && this.episodeNumber == playerUiState.episodeNumber && this.episodeId == playerUiState.episodeId && Intrinsics.areEqual(this.animeName, playerUiState.animeName) && Intrinsics.areEqual(this.animePoster, playerUiState.animePoster) && Intrinsics.areEqual(this.nextEpisodeNumber, playerUiState.nextEpisodeNumber) && Intrinsics.areEqual(this.previousEpisodeNumber, playerUiState.previousEpisodeNumber) && this.videoScaleMode == playerUiState.videoScaleMode && this.isControlsLocked == playerUiState.isControlsLocked && Intrinsics.areEqual(this.error, playerUiState.error) && Intrinsics.areEqual(this.networkBanner, playerUiState.networkBanner) && Intrinsics.areEqual(this.countdownSeconds, playerUiState.countdownSeconds) && Float.compare(this.playbackSpeed, playerUiState.playbackSpeed) == 0 && this.isSpeedBoostActive == playerUiState.isSpeedBoostActive && this.isAdPending == playerUiState.isAdPending && this.adInProgress == playerUiState.adInProgress && this.adRewarded == playerUiState.adRewarded && this.pointUnlocked == playerUiState.pointUnlocked && this.isAdBlockerDetected == playerUiState.isAdBlockerDetected && Intrinsics.areEqual(this.anime4KQuality, playerUiState.anime4KQuality) && this.isSpendingPoint == playerUiState.isSpendingPoint && this.isOfflineMode == playerUiState.isOfflineMode;
    }

    public PlayerUiState() {
        this(false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -1);
    }

    private PlayerUiState(boolean isLoading, String loadingMessage, String streamUrl, Map<String, String> map, ResolvedServer currentServer, List<ResolvedServer> list, String selectedLanguage, List<String> list2, Set<String> set, Set<String> set2, int animeId, int episodeNumber, int episodeId, String animeName, String animePoster, Integer nextEpisodeNumber, Integer previousEpisodeNumber, VideoScaleMode videoScaleMode, boolean isControlsLocked, PlayerError error, String networkBanner, Integer countdownSeconds, float playbackSpeed, boolean isSpeedBoostActive, boolean isAdPending, boolean adInProgress, boolean adRewarded, boolean pointUnlocked, boolean isAdBlockerDetected, String anime4KQuality, boolean isSpendingPoint, boolean isOfflineMode) {
        Intrinsics.checkNotNullParameter(loadingMessage, "loadingMessage");
        Intrinsics.checkNotNullParameter(map, "streamHeaders");
        Intrinsics.checkNotNullParameter(list, "availableServers");
        Intrinsics.checkNotNullParameter(selectedLanguage, "selectedLanguage");
        Intrinsics.checkNotNullParameter(list2, "availableLanguages");
        Intrinsics.checkNotNullParameter(set, "cachedLanguages");
        Intrinsics.checkNotNullParameter(set2, "downloadedLanguages");
        Intrinsics.checkNotNullParameter(animeName, "animeName");
        Intrinsics.checkNotNullParameter(animePoster, "animePoster");
        Intrinsics.checkNotNullParameter(videoScaleMode, "videoScaleMode");
        Intrinsics.checkNotNullParameter(anime4KQuality, "anime4KQuality");
        this.isLoading = isLoading;
        this.loadingMessage = loadingMessage;
        this.streamUrl = streamUrl;
        this.streamHeaders = map;
        this.currentServer = currentServer;
        this.availableServers = list;
        this.selectedLanguage = selectedLanguage;
        this.availableLanguages = list2;
        this.cachedLanguages = set;
        this.downloadedLanguages = set2;
        this.animeId = animeId;
        this.episodeNumber = episodeNumber;
        this.episodeId = episodeId;
        this.animeName = animeName;
        this.animePoster = animePoster;
        this.nextEpisodeNumber = nextEpisodeNumber;
        this.previousEpisodeNumber = previousEpisodeNumber;
        this.videoScaleMode = videoScaleMode;
        this.isControlsLocked = isControlsLocked;
        this.error = error;
        this.networkBanner = networkBanner;
        this.countdownSeconds = countdownSeconds;
        this.playbackSpeed = playbackSpeed;
        this.isSpeedBoostActive = isSpeedBoostActive;
        this.isAdPending = isAdPending;
        this.adInProgress = adInProgress;
        this.adRewarded = adRewarded;
        this.pointUnlocked = pointUnlocked;
        this.isAdBlockerDetected = isAdBlockerDetected;
        this.anime4KQuality = anime4KQuality;
        this.isSpendingPoint = isSpendingPoint;
        this.isOfflineMode = isOfflineMode;
    }

    public /* synthetic */ PlayerUiState(boolean z, String str, String str2, Map map, ResolvedServer resolvedServer, List list, String str3, List list2, Set set, Set set2, int i, int i2, int i3, String str4, String str5, Integer num, Integer num2, VideoScaleMode videoScaleMode, boolean z2, PlayerError playerError, String str6, Integer num3, float f, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, String str7, boolean z9, boolean z10, int i4) {
        this((i4 & 1) != 0 ? true : z, (i4 & 2) != 0 ? "" : str, null, (i4 & 8) != 0 ? MapsKt.emptyMap() : map, null, (i4 & 32) != 0 ? CollectionsKt.emptyList() : list, (i4 & 64) != 0 ? "sub" : str3, (i4 & 128) != 0 ? CollectionsKt.emptyList() : list2, (i4 & 256) != 0 ? SetsKt.emptySet() : set, (i4 & 512) != 0 ? SetsKt.emptySet() : set2, 0, 0, 0, (i4 & 8192) != 0 ? "" : str4, (i4 & 16384) != 0 ? "" : str5, null, null, (i4 & 131072) != 0 ? VideoScaleMode.FIT : videoScaleMode, false, null, null, null, (i4 & 4194304) != 0 ? 1.0f : f, false, false, false, false, false, false, (i4 & 536870912) != 0 ? "OFF" : str7, false, (i4 & Integer.MIN_VALUE) != 0 ? false : z10);
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    private String getLoadingMessage() {
        return this.loadingMessage;
    }

    public final String getStreamUrl() {
        return this.streamUrl;
    }

    public final Map<String, String> getStreamHeaders() {
        return this.streamHeaders;
    }

    public final ResolvedServer getCurrentServer() {
        return this.currentServer;
    }

    public final List<ResolvedServer> getAvailableServers() {
        return this.availableServers;
    }

    public final String getSelectedLanguage() {
        return this.selectedLanguage;
    }

    public final List<String> getAvailableLanguages() {
        return this.availableLanguages;
    }

    public final Set<String> getCachedLanguages() {
        return this.cachedLanguages;
    }

    public final Set<String> getDownloadedLanguages() {
        return this.downloadedLanguages;
    }

    public final int getAnimeId() {
        return this.animeId;
    }

    public final int getEpisodeNumber() {
        return this.episodeNumber;
    }

    public final int getEpisodeId() {
        return this.episodeId;
    }

    public final String getAnimeName() {
        return this.animeName;
    }

    public final String getAnimePoster() {
        return this.animePoster;
    }

    public final Integer getNextEpisodeNumber() {
        return this.nextEpisodeNumber;
    }

    public final Integer getPreviousEpisodeNumber() {
        return this.previousEpisodeNumber;
    }

    public final VideoScaleMode getVideoScaleMode() {
        return this.videoScaleMode;
    }

    public final boolean isControlsLocked() {
        return this.isControlsLocked;
    }

    public final PlayerError getError() {
        return this.error;
    }

    public final String getNetworkBanner() {
        return this.networkBanner;
    }

    public final Integer getCountdownSeconds() {
        return this.countdownSeconds;
    }

    public final float getPlaybackSpeed() {
        return this.playbackSpeed;
    }

    public final boolean isSpeedBoostActive() {
        return this.isSpeedBoostActive;
    }

    public final boolean isAdPending() {
        return this.isAdPending;
    }

    public final boolean getAdInProgress() {
        return this.adInProgress;
    }

    public final boolean getAdRewarded() {
        return this.adRewarded;
    }

    public final boolean getPointUnlocked() {
        return this.pointUnlocked;
    }

    public final boolean isAdBlockerDetected() {
        return this.isAdBlockerDetected;
    }

    private String getAnime4KQuality() {
        return this.anime4KQuality;
    }

    public final boolean isSpendingPoint() {
        return this.isSpendingPoint;
    }

    public final boolean isOfflineMode() {
        return this.isOfflineMode;
    }

    public final boolean getHasNextEpisode() {
        return this.nextEpisodeNumber != null;
    }

    public final boolean getHasPreviousEpisode() {
        return this.previousEpisodeNumber != null;
    }

    public static /* synthetic */ PlayerUiState copy$default$d738bed(PlayerUiState playerUiState, boolean z, String str, String str2, Map map, ResolvedServer resolvedServer, List list, String str3, List list2, Set set, Set set2, int i, int i2, int i3, String str4, String str5, Integer num, Integer num2, VideoScaleMode videoScaleMode, boolean z2, PlayerError playerError, String str6, Integer num3, float f, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, String str7, boolean z9, boolean z10, int i4) {
        if ((i4 & 1) != 0) {
            z = playerUiState.isLoading;
        }
        if ((i4 & 2) != 0) {
            str = playerUiState.loadingMessage;
        }
        if ((i4 & 4) != 0) {
            str2 = playerUiState.streamUrl;
        }
        if ((i4 & 8) != 0) {
            map = playerUiState.streamHeaders;
        }
        if ((i4 & 16) != 0) {
            resolvedServer = playerUiState.currentServer;
        }
        if ((i4 & 32) != 0) {
            list = playerUiState.availableServers;
        }
        if ((i4 & 64) != 0) {
            str3 = playerUiState.selectedLanguage;
        }
        if ((i4 & 128) != 0) {
            list2 = playerUiState.availableLanguages;
        }
        if ((i4 & 256) != 0) {
            set = playerUiState.cachedLanguages;
        }
        if ((i4 & 512) != 0) {
            set2 = playerUiState.downloadedLanguages;
        }
        if ((i4 & 1024) != 0) {
            i = playerUiState.animeId;
        }
        if ((i4 & 2048) != 0) {
            i2 = playerUiState.episodeNumber;
        }
        if ((i4 & 4096) != 0) {
            i3 = playerUiState.episodeId;
        }
        if ((i4 & 8192) != 0) {
            str4 = playerUiState.animeName;
        }
        if ((i4 & 16384) != 0) {
            str5 = playerUiState.animePoster;
        }
        if ((i4 & 32768) != 0) {
            num = playerUiState.nextEpisodeNumber;
        }
        if ((i4 & 65536) != 0) {
            num2 = playerUiState.previousEpisodeNumber;
        }
        if ((i4 & 131072) != 0) {
            videoScaleMode = playerUiState.videoScaleMode;
        }
        if ((i4 & User32.WS_THICKFRAME) != 0) {
            z2 = playerUiState.isControlsLocked;
        }
        if ((i4 & 524288) != 0) {
            playerError = playerUiState.error;
        }
        if ((i4 & 1048576) != 0) {
            str6 = playerUiState.networkBanner;
        }
        if ((i4 & 2097152) != 0) {
            num3 = playerUiState.countdownSeconds;
        }
        if ((i4 & 4194304) != 0) {
            f = playerUiState.playbackSpeed;
        }
        if ((i4 & 8388608) != 0) {
            z3 = playerUiState.isSpeedBoostActive;
        }
        if ((i4 & 16777216) != 0) {
            z4 = playerUiState.isAdPending;
        }
        if ((i4 & 33554432) != 0) {
            z5 = playerUiState.adInProgress;
        }
        if ((i4 & 67108864) != 0) {
            z6 = playerUiState.adRewarded;
        }
        if ((i4 & 134217728) != 0) {
            z7 = playerUiState.pointUnlocked;
        }
        if ((i4 & 268435456) != 0) {
            z8 = playerUiState.isAdBlockerDetected;
        }
        if ((i4 & 536870912) != 0) {
            str7 = playerUiState.anime4KQuality;
        }
        if ((i4 & 1073741824) != 0) {
            z9 = playerUiState.isSpendingPoint;
        }
        if ((i4 & Integer.MIN_VALUE) != 0) {
            z10 = playerUiState.isOfflineMode;
        }
        String str8 = str;
        Map map2 = map;
        List list3 = list;
        String str9 = str3;
        List list4 = list2;
        Set set3 = set;
        Set set4 = set2;
        String str10 = str4;
        String str11 = str5;
        VideoScaleMode videoScaleMode2 = videoScaleMode;
        String str12 = str7;
        Intrinsics.checkNotNullParameter(str8, "loadingMessage");
        Intrinsics.checkNotNullParameter(map2, "streamHeaders");
        Intrinsics.checkNotNullParameter(list3, "availableServers");
        Intrinsics.checkNotNullParameter(str9, "selectedLanguage");
        Intrinsics.checkNotNullParameter(list4, "availableLanguages");
        Intrinsics.checkNotNullParameter(set3, "cachedLanguages");
        Intrinsics.checkNotNullParameter(set4, "downloadedLanguages");
        Intrinsics.checkNotNullParameter(str10, "animeName");
        Intrinsics.checkNotNullParameter(str11, "animePoster");
        Intrinsics.checkNotNullParameter(videoScaleMode2, "videoScaleMode");
        Intrinsics.checkNotNullParameter(str12, "anime4KQuality");
        return new PlayerUiState(z, str8, str2, map2, resolvedServer, list3, str9, list4, set3, set4, i, i2, i3, str10, str11, num, num2, videoScaleMode2, z2, playerError, str6, num3, f, z3, z4, z5, z6, z7, z8, str12, z9, z10);
    }
}
