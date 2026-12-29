/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.collections.SetsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.player.viewmodel;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.player.error.PlayerError;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.ResolvedServer;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.VideoScaleMode;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b[\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u00f9\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\f\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u001b\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010!\u001a\u00020\"\u0012\b\b\u0002\u0010#\u001a\u00020\u0003\u0012\b\b\u0002\u0010$\u001a\u00020\u0003\u0012\b\b\u0002\u0010%\u001a\u00020\u0003\u0012\b\b\u0002\u0010&\u001a\u00020\u0003\u0012\b\b\u0002\u0010'\u001a\u00020\u0003\u0012\b\b\u0002\u0010(\u001a\u00020\u0003\u0012\b\b\u0002\u0010)\u001a\u00020\u0005\u0012\b\b\u0002\u0010*\u001a\u00020\u0003\u0012\b\b\u0002\u0010+\u001a\u00020\u0003\u00a2\u0006\u0004\b,\u0010-J\t\u0010W\u001a\u00020\u0003H\u00c6\u0003J\t\u0010X\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u0015\u0010Z\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\bH\u00c6\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\u000f\u0010\\\u001a\b\u0012\u0004\u0012\u00020\n0\fH\u00c6\u0003J\t\u0010]\u001a\u00020\u0005H\u00c6\u0003J\u000f\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00050\fH\u00c6\u0003J\u000f\u0010_\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010H\u00c6\u0003J\u000f\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010H\u00c6\u0003J\t\u0010a\u001a\u00020\u0013H\u00c6\u0003J\t\u0010b\u001a\u00020\u0013H\u00c6\u0003J\t\u0010c\u001a\u00020\u0013H\u00c6\u0003J\t\u0010d\u001a\u00020\u0005H\u00c6\u0003J\t\u0010e\u001a\u00020\u0005H\u00c6\u0003J\u0010\u0010f\u001a\u0004\u0018\u00010\u0013H\u00c6\u0003\u00a2\u0006\u0002\u0010DJ\u0010\u0010g\u001a\u0004\u0018\u00010\u0013H\u00c6\u0003\u00a2\u0006\u0002\u0010DJ\t\u0010h\u001a\u00020\u001bH\u00c6\u0003J\t\u0010i\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010\u001eH\u00c6\u0003J\u000b\u0010k\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u0010\u0010l\u001a\u0004\u0018\u00010\u0013H\u00c6\u0003\u00a2\u0006\u0002\u0010DJ\t\u0010m\u001a\u00020\"H\u00c6\u0003J\t\u0010n\u001a\u00020\u0003H\u00c6\u0003J\t\u0010o\u001a\u00020\u0003H\u00c6\u0003J\t\u0010p\u001a\u00020\u0003H\u00c6\u0003J\t\u0010q\u001a\u00020\u0003H\u00c6\u0003J\t\u0010r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010s\u001a\u00020\u0003H\u00c6\u0003J\t\u0010t\u001a\u00020\u0005H\u00c6\u0003J\t\u0010u\u001a\u00020\u0003H\u00c6\u0003J\t\u0010v\u001a\u00020\u0003H\u00c6\u0003J\u0080\u0003\u0010w\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f2\b\b\u0002\u0010\r\u001a\u00020\u00052\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00102\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u00052\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020\u00032\b\b\u0002\u0010$\u001a\u00020\u00032\b\b\u0002\u0010%\u001a\u00020\u00032\b\b\u0002\u0010&\u001a\u00020\u00032\b\b\u0002\u0010'\u001a\u00020\u00032\b\b\u0002\u0010(\u001a\u00020\u00032\b\b\u0002\u0010)\u001a\u00020\u00052\b\b\u0002\u0010*\u001a\u00020\u00032\b\b\u0002\u0010+\u001a\u00020\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010xJ\u0014\u0010y\u001a\u00020\u00032\b\u0010z\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010{\u001a\u00020\u0013H\u00d6\u0081\u0004J\n\u0010|\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010.R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u00100R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\b\u00a2\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0013\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0011\u0010\r\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b8\u00100R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\f\u00a2\u0006\b\n\u0000\u001a\u0004\b9\u00107R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b<\u0010;R\u0011\u0010\u0012\u001a\u00020\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0011\u0010\u0014\u001a\u00020\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b?\u0010>R\u0011\u0010\u0015\u001a\u00020\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b@\u0010>R\u0011\u0010\u0016\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\bA\u00100R\u0011\u0010\u0017\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\bB\u00100R\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\n\n\u0002\u0010E\u001a\u0004\bC\u0010DR\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\n\n\u0002\u0010E\u001a\u0004\bF\u0010DR\u0011\u0010\u001a\u001a\u00020\u001b\u00a2\u0006\b\n\u0000\u001a\u0004\bG\u0010HR\u0011\u0010\u001c\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010.R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u00a2\u0006\b\n\u0000\u001a\u0004\bI\u0010JR\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\bK\u00100R\u0015\u0010 \u001a\u0004\u0018\u00010\u0013\u00a2\u0006\n\n\u0002\u0010E\u001a\u0004\bL\u0010DR\u0011\u0010!\u001a\u00020\"\u00a2\u0006\b\n\u0000\u001a\u0004\bM\u0010NR\u0011\u0010#\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010.R\u0011\u0010$\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010.R\u0011\u0010%\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bO\u0010.R\u0011\u0010&\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bP\u0010.R\u0011\u0010'\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bQ\u0010.R\u0011\u0010(\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010.R\u0011\u0010)\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\bR\u00100R\u0011\u0010*\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010.R\u0011\u0010+\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010.R\u0011\u0010S\u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\bT\u0010.R\u0011\u0010U\u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\bV\u0010.\u00ca\u0001\f\b~\u0012\b\b\u007f\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006}"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerUiState;", "", "isLoading", "", "loadingMessage", "", "streamUrl", "streamHeaders", "", "currentServer", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/ResolvedServer;", "availableServers", "", "selectedLanguage", "availableLanguages", "cachedLanguages", "", "downloadedLanguages", "animeId", "", "episodeNumber", "episodeId", "animeName", "animePoster", "nextEpisodeNumber", "previousEpisodeNumber", "videoScaleMode", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/VideoScaleMode;", "isControlsLocked", "error", "Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError;", "networkBanner", "countdownSeconds", "playbackSpeed", "", "isSpeedBoostActive", "isAdPending", "adInProgress", "adRewarded", "pointUnlocked", "isAdBlockerDetected", "anime4KQuality", "isSpendingPoint", "isOfflineMode", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/ResolvedServer;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/Set;Ljava/util/Set;IIILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/VideoScaleMode;ZLcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError;Ljava/lang/String;Ljava/lang/Integer;FZZZZZZLjava/lang/String;ZZ)V", "()Z", "getLoadingMessage", "()Ljava/lang/String;", "getStreamUrl", "getStreamHeaders", "()Ljava/util/Map;", "getCurrentServer", "()Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/ResolvedServer;", "getAvailableServers", "()Ljava/util/List;", "getSelectedLanguage", "getAvailableLanguages", "getCachedLanguages", "()Ljava/util/Set;", "getDownloadedLanguages", "getAnimeId", "()I", "getEpisodeNumber", "getEpisodeId", "getAnimeName", "getAnimePoster", "getNextEpisodeNumber", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPreviousEpisodeNumber", "getVideoScaleMode", "()Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/VideoScaleMode;", "getError", "()Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError;", "getNetworkBanner", "getCountdownSeconds", "getPlaybackSpeed", "()F", "getAdInProgress", "getAdRewarded", "getPointUnlocked", "getAnime4KQuality", "hasNextEpisode", "getHasNextEpisode", "hasPreviousEpisode", "getHasPreviousEpisode", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "copy", "(ZLjava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/ResolvedServer;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/Set;Ljava/util/Set;IIILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/VideoScaleMode;ZLcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError;Ljava/lang/String;Ljava/lang/Integer;FZZZZZZLjava/lang/String;ZZ)Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerUiState;", "equals", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class PlayerUiState {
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

    /*
     * WARNING - void declaration
     */
    private PlayerUiState(boolean isLoading, String loadingMessage, String streamUrl, Map<String, String> streamHeaders, ResolvedServer currentServer, List<ResolvedServer> availableServers, String selectedLanguage, List<String> availableLanguages, Set<String> cachedLanguages2, Set<String> downloadedLanguages, int animeId, int episodeNumber, int episodeId, String animeName, String animePoster, Integer nextEpisodeNumber, Integer previousEpisodeNumber, VideoScaleMode videoScaleMode, boolean isControlsLocked, PlayerError error, String networkBanner, Integer countdownSeconds, float playbackSpeed, boolean isSpeedBoostActive, boolean isAdPending, boolean adInProgress, boolean adRewarded, boolean pointUnlocked, boolean isAdBlockerDetected, String anime4KQuality, boolean isSpendingPoint, boolean isOfflineMode) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)loadingMessage, (String)"loadingMessage");
        Intrinsics.checkNotNullParameter(streamHeaders, (String)"streamHeaders");
        Intrinsics.checkNotNullParameter(availableServers, (String)"availableServers");
        Intrinsics.checkNotNullParameter((Object)selectedLanguage, (String)"selectedLanguage");
        Intrinsics.checkNotNullParameter(availableLanguages, (String)"availableLanguages");
        Intrinsics.checkNotNullParameter(cachedLanguages2, (String)"cachedLanguages");
        Intrinsics.checkNotNullParameter(downloadedLanguages, (String)"downloadedLanguages");
        Intrinsics.checkNotNullParameter((Object)animeName, (String)"animeName");
        Intrinsics.checkNotNullParameter((Object)animePoster, (String)"animePoster");
        Intrinsics.checkNotNullParameter((Object)((Object)videoScaleMode), (String)"videoScaleMode");
        Intrinsics.checkNotNullParameter((Object)anime4KQuality, (String)"anime4KQuality");
        this.isLoading = var1_1;
        this.loadingMessage = var2_2;
        this.streamUrl = var3_3;
        this.streamHeaders = streamHeaders;
        this.currentServer = currentServer;
        this.availableServers = availableServers;
        this.selectedLanguage = selectedLanguage;
        this.availableLanguages = availableLanguages;
        this.cachedLanguages = cachedLanguages2;
        this.downloadedLanguages = downloadedLanguages;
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

    public /* synthetic */ PlayerUiState(boolean bl, String string2, String string3, Map map2, ResolvedServer resolvedServer, List list, String string4, List list2, Set set, Set set2, int n, int n2, int n3, String string5, String string6, Integer n4, Integer n5, VideoScaleMode videoScaleMode, boolean bl2, PlayerError playerError, String string7, Integer n6, float f, boolean bl3, boolean bl4, boolean bl5, boolean bl6, boolean bl7, boolean bl8, String string8, boolean bl9, boolean bl10, int n7) {
        if ((n7 & 1) != 0) {
            bl = true;
        }
        if ((n7 & 2) != 0) {
            string2 = "";
        }
        if ((n7 & 8) != 0) {
            map2 = MapsKt.emptyMap();
        }
        if ((n7 & 0x20) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((n7 & 0x40) != 0) {
            string4 = "sub";
        }
        if ((n7 & 0x80) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        if ((n7 & 0x100) != 0) {
            set = SetsKt.emptySet();
        }
        if ((n7 & 0x200) != 0) {
            set2 = SetsKt.emptySet();
        }
        if ((n7 & 0x2000) != 0) {
            string5 = "";
        }
        if ((n7 & 0x4000) != 0) {
            string6 = "";
        }
        if ((n7 & 0x20000) != 0) {
            videoScaleMode = VideoScaleMode.FIT;
        }
        if ((n7 & 0x400000) != 0) {
            f = 1.0f;
        }
        if ((n7 & 0x20000000) != 0) {
            string8 = "OFF";
        }
        if ((n7 & Integer.MIN_VALUE) != 0) {
            bl10 = false;
        }
        this(bl, string2, null, map2, null, list, string4, list2, set, set2, 0, 0, 0, string5, string6, null, null, videoScaleMode, false, null, null, null, f, false, false, false, false, false, false, string8, false, bl10);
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

    /*
     * WARNING - void declaration
     */
    private static PlayerUiState copy(boolean isLoading, String loadingMessage, String streamUrl, Map<String, String> streamHeaders, ResolvedServer currentServer, List<ResolvedServer> availableServers, String selectedLanguage, List<String> availableLanguages, Set<String> cachedLanguages2, Set<String> downloadedLanguages, int animeId, int episodeNumber, int episodeId, String animeName, String animePoster, Integer nextEpisodeNumber, Integer previousEpisodeNumber, VideoScaleMode videoScaleMode, boolean isControlsLocked, PlayerError error, String networkBanner, Integer countdownSeconds, float playbackSpeed, boolean isSpeedBoostActive, boolean isAdPending, boolean adInProgress, boolean adRewarded, boolean pointUnlocked, boolean isAdBlockerDetected, String anime4KQuality, boolean isSpendingPoint, boolean isOfflineMode) {
        void var3_3;
        void var2_2;
        void var1_1;
        boolean bl;
        Intrinsics.checkNotNullParameter((Object)loadingMessage, (String)"loadingMessage");
        Intrinsics.checkNotNullParameter(streamHeaders, (String)"streamHeaders");
        Intrinsics.checkNotNullParameter(availableServers, (String)"availableServers");
        Intrinsics.checkNotNullParameter((Object)selectedLanguage, (String)"selectedLanguage");
        Intrinsics.checkNotNullParameter(availableLanguages, (String)"availableLanguages");
        Intrinsics.checkNotNullParameter(cachedLanguages2, (String)"cachedLanguages");
        Intrinsics.checkNotNullParameter(downloadedLanguages, (String)"downloadedLanguages");
        Intrinsics.checkNotNullParameter((Object)animeName, (String)"animeName");
        Intrinsics.checkNotNullParameter((Object)animePoster, (String)"animePoster");
        Intrinsics.checkNotNullParameter((Object)((Object)videoScaleMode), (String)"videoScaleMode");
        Intrinsics.checkNotNullParameter((Object)anime4KQuality, (String)"anime4KQuality");
        return new PlayerUiState(bl, (String)var1_1, (String)var2_2, (Map<String, String>)var3_3, currentServer, availableServers, selectedLanguage, availableLanguages, cachedLanguages2, downloadedLanguages, animeId, episodeNumber, episodeId, animeName, animePoster, nextEpisodeNumber, previousEpisodeNumber, videoScaleMode, isControlsLocked, error, networkBanner, countdownSeconds, playbackSpeed, isSpeedBoostActive, isAdPending, adInProgress, adRewarded, pointUnlocked, isAdBlockerDetected, anime4KQuality, isSpendingPoint, isOfflineMode);
    }

    public static /* synthetic */ PlayerUiState copy$default$d738bed(PlayerUiState playerUiState, boolean bl, String string2, String object, Map object2, ResolvedServer object3, List object4, String object5, List collection, Set set, Set set2, int n, int n2, int n3, String string3, String object6, Integer n4, Integer object7, VideoScaleMode videoScaleMode, boolean bl2, PlayerError object8, String object9, Integer n5, float f, boolean bl3, boolean bl4, boolean bl5, boolean bl6, boolean bl7, boolean bl8, String string4, boolean bl9, boolean bl10, int n6) {
        if ((n6 & 1) != 0) {
            bl = playerUiState.isLoading;
        }
        if ((n6 & 2) != 0) {
            string2 = playerUiState.loadingMessage;
        }
        if ((n6 & 4) != 0) {
            object = playerUiState.streamUrl;
        }
        if ((n6 & 8) != 0) {
            object2 = playerUiState.streamHeaders;
        }
        if ((n6 & 0x10) != 0) {
            object3 = playerUiState.currentServer;
        }
        if ((n6 & 0x20) != 0) {
            object4 = playerUiState.availableServers;
        }
        if ((n6 & 0x40) != 0) {
            object5 = playerUiState.selectedLanguage;
        }
        if ((n6 & 0x80) != 0) {
            collection = playerUiState.availableLanguages;
        }
        if ((n6 & 0x100) != 0) {
            set = playerUiState.cachedLanguages;
        }
        if ((n6 & 0x200) != 0) {
            set2 = playerUiState.downloadedLanguages;
        }
        if ((n6 & 0x400) != 0) {
            n = playerUiState.animeId;
        }
        if ((n6 & 0x800) != 0) {
            n2 = playerUiState.episodeNumber;
        }
        if ((n6 & 0x1000) != 0) {
            n3 = playerUiState.episodeId;
        }
        if ((n6 & 0x2000) != 0) {
            string3 = playerUiState.animeName;
        }
        if ((n6 & 0x4000) != 0) {
            object6 = playerUiState.animePoster;
        }
        if ((n6 & 0x8000) != 0) {
            n4 = playerUiState.nextEpisodeNumber;
        }
        if ((n6 & 0x10000) != 0) {
            object7 = playerUiState.previousEpisodeNumber;
        }
        if ((n6 & 0x20000) != 0) {
            videoScaleMode = playerUiState.videoScaleMode;
        }
        if ((n6 & 0x40000) != 0) {
            bl2 = playerUiState.isControlsLocked;
        }
        if ((n6 & 0x80000) != 0) {
            object8 = playerUiState.error;
        }
        if ((n6 & 0x100000) != 0) {
            object9 = playerUiState.networkBanner;
        }
        if ((n6 & 0x200000) != 0) {
            n5 = playerUiState.countdownSeconds;
        }
        if ((n6 & 0x400000) != 0) {
            f = playerUiState.playbackSpeed;
        }
        if ((n6 & 0x800000) != 0) {
            bl3 = playerUiState.isSpeedBoostActive;
        }
        if ((n6 & 0x1000000) != 0) {
            bl4 = playerUiState.isAdPending;
        }
        if ((n6 & 0x2000000) != 0) {
            bl5 = playerUiState.adInProgress;
        }
        if ((n6 & 0x4000000) != 0) {
            bl6 = playerUiState.adRewarded;
        }
        if ((n6 & 0x8000000) != 0) {
            bl7 = playerUiState.pointUnlocked;
        }
        if ((n6 & 0x10000000) != 0) {
            bl8 = playerUiState.isAdBlockerDetected;
        }
        if ((n6 & 0x20000000) != 0) {
            string4 = playerUiState.anime4KQuality;
        }
        if ((n6 & 0x40000000) != 0) {
            bl9 = playerUiState.isSpendingPoint;
        }
        if ((n6 & Integer.MIN_VALUE) != 0) {
            bl10 = playerUiState.isOfflineMode;
        }
        String string5 = string2;
        String string6 = object;
        Map<String, String> map2 = object2;
        ResolvedServer resolvedServer = object3;
        List<ResolvedServer> list = object4;
        String string7 = object5;
        List<String> list2 = collection;
        Set<String> set3 = set;
        int n7 = n;
        int n8 = n2;
        String string8 = string3;
        String string9 = object6;
        Integer n9 = n4;
        Integer n10 = object7;
        PlayerError playerError = object8;
        String string10 = object9;
        boolean bl11 = bl3;
        boolean bl12 = bl4;
        boolean bl13 = bl5;
        boolean bl14 = bl6;
        boolean bl15 = bl7;
        boolean bl16 = bl10;
        boolean bl17 = bl9;
        String string11 = string4;
        bl7 = bl8;
        bl6 = bl15;
        bl5 = bl14;
        bl4 = bl13;
        bl3 = bl12;
        boolean bl18 = bl11;
        float f2 = f;
        object9 = n5;
        object8 = string10;
        PlayerError playerError2 = playerError;
        boolean bl19 = bl2;
        object7 = videoScaleMode;
        n4 = n10;
        object6 = n9;
        string3 = string9;
        String string12 = string8;
        n2 = n3;
        n = n8;
        int n11 = n7;
        set = set2;
        collection = set3;
        object5 = list2;
        object4 = string7;
        object3 = list;
        object2 = resolvedServer;
        object = map2;
        string2 = string6;
        String string13 = string5;
        boolean bl20 = bl;
        Intrinsics.checkNotNullParameter((Object)string13, (String)"loadingMessage");
        Intrinsics.checkNotNullParameter((Object)object, (String)"streamHeaders");
        Intrinsics.checkNotNullParameter((Object)object3, (String)"availableServers");
        Intrinsics.checkNotNullParameter((Object)object4, (String)"selectedLanguage");
        Intrinsics.checkNotNullParameter((Object)object5, (String)"availableLanguages");
        Intrinsics.checkNotNullParameter(collection, (String)"cachedLanguages");
        Intrinsics.checkNotNullParameter(set, (String)"downloadedLanguages");
        Intrinsics.checkNotNullParameter((Object)string12, (String)"animeName");
        Intrinsics.checkNotNullParameter((Object)string3, (String)"animePoster");
        Intrinsics.checkNotNullParameter((Object)object7, (String)"videoScaleMode");
        Intrinsics.checkNotNullParameter((Object)string11, (String)"anime4KQuality");
        return new PlayerUiState(bl20, string13, string2, (Map<String, String>)object, (ResolvedServer)object2, (List<ResolvedServer>)object3, (String)object4, (List<String>)object5, (Set<String>)collection, set, n11, n, n2, string12, string3, (Integer)object6, n4, (VideoScaleMode)((Object)object7), bl19, playerError2, (String)object8, (Integer)object9, f2, bl18, bl3, bl4, bl5, bl6, bl7, string11, bl17, bl16);
    }

    public final String toString() {
        return "PlayerUiState(isLoading=" + this.isLoading + ", loadingMessage=" + this.loadingMessage + ", streamUrl=" + this.streamUrl + ", streamHeaders=" + this.streamHeaders + ", currentServer=" + this.currentServer + ", availableServers=" + this.availableServers + ", selectedLanguage=" + this.selectedLanguage + ", availableLanguages=" + this.availableLanguages + ", cachedLanguages=" + this.cachedLanguages + ", downloadedLanguages=" + this.downloadedLanguages + ", animeId=" + this.animeId + ", episodeNumber=" + this.episodeNumber + ", episodeId=" + this.episodeId + ", animeName=" + this.animeName + ", animePoster=" + this.animePoster + ", nextEpisodeNumber=" + this.nextEpisodeNumber + ", previousEpisodeNumber=" + this.previousEpisodeNumber + ", videoScaleMode=" + this.videoScaleMode + ", isControlsLocked=" + this.isControlsLocked + ", error=" + this.error + ", networkBanner=" + this.networkBanner + ", countdownSeconds=" + this.countdownSeconds + ", playbackSpeed=" + this.playbackSpeed + ", isSpeedBoostActive=" + this.isSpeedBoostActive + ", isAdPending=" + this.isAdPending + ", adInProgress=" + this.adInProgress + ", adRewarded=" + this.adRewarded + ", pointUnlocked=" + this.pointUnlocked + ", isAdBlockerDetected=" + this.isAdBlockerDetected + ", anime4KQuality=" + this.anime4KQuality + ", isSpendingPoint=" + this.isSpendingPoint + ", isOfflineMode=" + this.isOfflineMode + ")";
    }

    public final int hashCode() {
        int n = Boolean.hashCode(this.isLoading);
        n = n * 31 + this.loadingMessage.hashCode();
        n = n * 31 + (this.streamUrl == null ? 0 : this.streamUrl.hashCode());
        n = n * 31 + ((Object)this.streamHeaders).hashCode();
        n = n * 31 + (this.currentServer == null ? 0 : this.currentServer.hashCode());
        n = n * 31 + ((Object)this.availableServers).hashCode();
        n = n * 31 + this.selectedLanguage.hashCode();
        n = n * 31 + ((Object)this.availableLanguages).hashCode();
        n = n * 31 + ((Object)this.cachedLanguages).hashCode();
        n = n * 31 + ((Object)this.downloadedLanguages).hashCode();
        n = n * 31 + Integer.hashCode(this.animeId);
        n = n * 31 + Integer.hashCode(this.episodeNumber);
        n = n * 31 + Integer.hashCode(this.episodeId);
        n = n * 31 + this.animeName.hashCode();
        n = n * 31 + this.animePoster.hashCode();
        n = n * 31 + (this.nextEpisodeNumber == null ? 0 : ((Object)this.nextEpisodeNumber).hashCode());
        n = n * 31 + (this.previousEpisodeNumber == null ? 0 : ((Object)this.previousEpisodeNumber).hashCode());
        n = n * 31 + this.videoScaleMode.hashCode();
        n = n * 31 + Boolean.hashCode(this.isControlsLocked);
        n = n * 31 + (this.error == null ? 0 : this.error.hashCode());
        n = n * 31 + (this.networkBanner == null ? 0 : this.networkBanner.hashCode());
        n = n * 31 + (this.countdownSeconds == null ? 0 : ((Object)this.countdownSeconds).hashCode());
        n = n * 31 + Float.hashCode(this.playbackSpeed);
        n = n * 31 + Boolean.hashCode(this.isSpeedBoostActive);
        n = n * 31 + Boolean.hashCode(this.isAdPending);
        n = n * 31 + Boolean.hashCode(this.adInProgress);
        n = n * 31 + Boolean.hashCode(this.adRewarded);
        n = n * 31 + Boolean.hashCode(this.pointUnlocked);
        n = n * 31 + Boolean.hashCode(this.isAdBlockerDetected);
        n = n * 31 + this.anime4KQuality.hashCode();
        n = n * 31 + Boolean.hashCode(this.isSpendingPoint);
        n = n * 31 + Boolean.hashCode(this.isOfflineMode);
        return n;
    }

    public final boolean equals(Object other) {
        PlayerUiState playerUiState;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayerUiState)) {
            return false;
        }
        playerUiState = playerUiState;
        if (this.isLoading != playerUiState.isLoading) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.loadingMessage, (Object)playerUiState.loadingMessage)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.streamUrl, (Object)playerUiState.streamUrl)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.streamHeaders, playerUiState.streamHeaders)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.currentServer, (Object)playerUiState.currentServer)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.availableServers, playerUiState.availableServers)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.selectedLanguage, (Object)playerUiState.selectedLanguage)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.availableLanguages, playerUiState.availableLanguages)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.cachedLanguages, playerUiState.cachedLanguages)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.downloadedLanguages, playerUiState.downloadedLanguages)) {
            return false;
        }
        if (this.animeId != playerUiState.animeId) {
            return false;
        }
        if (this.episodeNumber != playerUiState.episodeNumber) {
            return false;
        }
        if (this.episodeId != playerUiState.episodeId) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.animeName, (Object)playerUiState.animeName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.animePoster, (Object)playerUiState.animePoster)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.nextEpisodeNumber, (Object)playerUiState.nextEpisodeNumber)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.previousEpisodeNumber, (Object)playerUiState.previousEpisodeNumber)) {
            return false;
        }
        if (this.videoScaleMode != playerUiState.videoScaleMode) {
            return false;
        }
        if (this.isControlsLocked != playerUiState.isControlsLocked) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.error, (Object)playerUiState.error)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.networkBanner, (Object)playerUiState.networkBanner)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.countdownSeconds, (Object)playerUiState.countdownSeconds)) {
            return false;
        }
        if (Float.compare(this.playbackSpeed, playerUiState.playbackSpeed) != 0) {
            return false;
        }
        if (this.isSpeedBoostActive != playerUiState.isSpeedBoostActive) {
            return false;
        }
        if (this.isAdPending != playerUiState.isAdPending) {
            return false;
        }
        if (this.adInProgress != playerUiState.adInProgress) {
            return false;
        }
        if (this.adRewarded != playerUiState.adRewarded) {
            return false;
        }
        if (this.pointUnlocked != playerUiState.pointUnlocked) {
            return false;
        }
        if (this.isAdBlockerDetected != playerUiState.isAdBlockerDetected) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.anime4KQuality, (Object)playerUiState.anime4KQuality)) {
            return false;
        }
        if (this.isSpendingPoint != playerUiState.isSpendingPoint) {
            return false;
        }
        return this.isOfflineMode == playerUiState.isOfflineMode;
    }

    public PlayerUiState() {
        this(false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -1);
    }
}

