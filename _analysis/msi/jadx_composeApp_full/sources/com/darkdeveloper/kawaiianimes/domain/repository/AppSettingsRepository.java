package com.darkdeveloper.kawaiianimes.domain.repository;

import com.darkdeveloper.kawaiianimes.domain.model.AppSettings;
import com.darkdeveloper.kawaiianimes.domain.model.EpisodeAdFrequency;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: AppSettingsRepository.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/repository/AppSettingsRepository.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0017\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH¦@¢\u0006\u0002\u0010\tJ\"\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rH¦@¢\u0006\u0002\u0010\u000eJ\u0016\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH¦@¢\u0006\u0002\u0010\tJ\u0016\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH¦@¢\u0006\u0002\u0010\tJ\u0016\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0013H¦@¢\u0006\u0002\u0010\u0014J\u0016\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0014J\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0018\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u0019J\u001e\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u001bJ\u0016\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\rH¦@¢\u0006\u0002\u0010\u0019J\"\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0013H¦@¢\u0006\u0002\u0010 J\"\u0010!\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\bH\u0096@¢\u0006\u0002\u0010#J\u0016\u0010$\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\tJ\u0010\u0010%\u001a\u0004\u0018\u00010\u0013H\u0096@¢\u0006\u0002\u0010&J\u0016\u0010'\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0014J\u0016\u0010)\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0014J\u0016\u0010*\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0014J\u0016\u0010+\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH¦@¢\u0006\u0002\u0010\tJ\u0016\u0010,\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH¦@¢\u0006\u0002\u0010\tJ\u0016\u0010-\u001a\u00020\u00062\u0006\u0010.\u001a\u00020/H¦@¢\u0006\u0002\u00100J\u000e\u00101\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010&J\u0016\u00102\u001a\u00020\u00062\u0006\u00103\u001a\u00020\bH¦@¢\u0006\u0002\u0010\tJ\u000e\u00104\u001a\u000205H¦@¢\u0006\u0002\u0010&J\u0016\u00106\u001a\u00020\u00062\u0006\u00107\u001a\u000205H¦@¢\u0006\u0002\u00108J\u000e\u00109\u001a\u000205H¦@¢\u0006\u0002\u0010&J\u0016\u0010:\u001a\u00020\u00062\u0006\u00107\u001a\u000205H¦@¢\u0006\u0002\u00108J\u000e\u0010;\u001a\u00020\bH¦@¢\u0006\u0002\u0010&J\u000e\u0010<\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010&J\u0018\u0010=\u001a\u0004\u0018\u00010\u00132\u0006\u0010>\u001a\u00020\rH¦@¢\u0006\u0002\u0010\u0019J\u001e\u0010?\u001a\u00020\u00062\u0006\u0010>\u001a\u00020\r2\u0006\u0010@\u001a\u00020\u0013H¦@¢\u0006\u0002\u0010\u001bJ\u0016\u0010A\u001a\u00020\u00062\u0006\u0010>\u001a\u00020\rH¦@¢\u0006\u0002\u0010\u0019J\u0018\u0010B\u001a\u0004\u0018\u00010\u00132\u0006\u0010>\u001a\u00020\rH¦@¢\u0006\u0002\u0010\u0019J \u0010C\u001a\u00020\u00062\u0006\u0010>\u001a\u00020\r2\b\u0010D\u001a\u0004\u0018\u00010\u0013H¦@¢\u0006\u0002\u0010\u001bJ\u000e\u0010E\u001a\u00020\bH¦@¢\u0006\u0002\u0010&J\u000e\u0010F\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010&J\u000e\u0010G\u001a\u00020\bH¦@¢\u0006\u0002\u0010&J\u000e\u0010H\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010&J\u0016\u0010I\u001a\u00020\b2\u0006\u0010>\u001a\u00020\rH¦@¢\u0006\u0002\u0010\u0019J\u0016\u0010J\u001a\u00020\u00062\u0006\u0010>\u001a\u00020\rH¦@¢\u0006\u0002\u0010\u0019J\u0016\u0010K\u001a\u00020\u00062\u0006\u0010>\u001a\u00020\rH¦@¢\u0006\u0002\u0010\u0019¨\u0006LÀ\u0006\u0003"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/repository/AppSettingsRepository;", "", "observeSettings", "Lkotlinx/coroutines/flow/Flow;", "Lcom/darkdeveloper/kawaiianimes/domain/model/AppSettings;", "updateAutoPlay", "", "enabled", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateCountdown", "show", "durationSeconds", "", "(ZLjava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateBrightnessGesture", "updateVolumeGesture", "updatePreferredServer", "server", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updatePreferredLanguage", "languageCode", "getPreferredLanguageForAnime", "animeId", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setPreferredLanguageForAnime", "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateTotalCacheSize", "sizeMb", "updateDoH", "provider", "(ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateChristmasEffects", "animatedSnow", "(ZLjava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateShowBibleVerses", "getSeenChristmasGreetingKey", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setSeenChristmasGreetingKey", "key", "hasSeenChristmasGiftNotice", "markChristmasGiftNoticeSeen", "updateAdsEnabled", "updatePersonalizedAds", "updateEpisodeAdFrequency", "frequency", "Lcom/darkdeveloper/kawaiianimes/domain/model/EpisodeAdFrequency;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/EpisodeAdFrequency;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toggleShowAdNext", "setShowAdNext", "value", "getLastListsSyncTimestamp", "", "setLastListsSyncTimestamp", "timestamp", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLastProgressSyncTimestamp", "setLastProgressSyncTimestamp", "hasUploadedLocalProgress", "setUploadedLocalProgress", "getAccountChangesCursor", "userId", "setAccountChangesCursor", "cursor", "clearAccountChangesCursor", "getPendingWatchProgress", "setPendingWatchProgress", "json", "isFirstLaunch", "setFirstLaunchDone", "hasCompletedInitialSync", "setInitialSyncDone", "hasCompletedReverseSync", "setCompletedReverseSync", "resetReverseSync", "KawaiiAnimesKMP:composeApp"})
public interface AppSettingsRepository {
    Flow<AppSettings> observeSettings();

    Object updateAutoPlay(boolean z, Continuation<? super Unit> continuation);

    Object updateCountdown(boolean z, Integer num, Continuation<? super Unit> continuation);

    Object updateBrightnessGesture(boolean z, Continuation<? super Unit> continuation);

    Object updateVolumeGesture(boolean z, Continuation<? super Unit> continuation);

    Object updatePreferredServer(String str, Continuation<? super Unit> continuation);

    default Object updatePreferredLanguage(String languageCode, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    default Object getPreferredLanguageForAnime(int animeId, Continuation<? super String> continuation) {
        return null;
    }

    default Object setPreferredLanguageForAnime(int animeId, String languageCode, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    Object updateTotalCacheSize(int i, Continuation<? super Unit> continuation);

    Object updateDoH(boolean z, String str, Continuation<? super Unit> continuation);

    default Object updateChristmasEffects(boolean enabled, Boolean animatedSnow, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    default Object updateShowBibleVerses(boolean show, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    default Object getSeenChristmasGreetingKey(Continuation<? super String> continuation) {
        return null;
    }

    default Object setSeenChristmasGreetingKey(String key, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    default Object hasSeenChristmasGiftNotice(String key, Continuation<? super Boolean> continuation) {
        return hasSeenChristmasGiftNotice$suspendImpl$4c7a4aa1();
    }

    default Object markChristmasGiftNoticeSeen(String key, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    Object updateAdsEnabled(boolean z, Continuation<? super Unit> continuation);

    Object updatePersonalizedAds(boolean z, Continuation<? super Unit> continuation);

    Object updateEpisodeAdFrequency(EpisodeAdFrequency episodeAdFrequency, Continuation<? super Unit> continuation);

    Object toggleShowAdNext(Continuation<? super Unit> continuation);

    Object setShowAdNext(boolean z, Continuation<? super Unit> continuation);

    Object getLastListsSyncTimestamp(Continuation<? super Long> continuation);

    Object setLastListsSyncTimestamp(long j, Continuation<? super Unit> continuation);

    Object getLastProgressSyncTimestamp(Continuation<? super Long> continuation);

    Object setLastProgressSyncTimestamp(long j, Continuation<? super Unit> continuation);

    Object hasUploadedLocalProgress(Continuation<? super Boolean> continuation);

    Object setUploadedLocalProgress(Continuation<? super Unit> continuation);

    Object getAccountChangesCursor(int i, Continuation<? super String> continuation);

    Object setAccountChangesCursor(int i, String str, Continuation<? super Unit> continuation);

    Object clearAccountChangesCursor(int i, Continuation<? super Unit> continuation);

    Object getPendingWatchProgress(int i, Continuation<? super String> continuation);

    Object setPendingWatchProgress(int i, String str, Continuation<? super Unit> continuation);

    Object isFirstLaunch(Continuation<? super Boolean> continuation);

    Object setFirstLaunchDone(Continuation<? super Unit> continuation);

    Object hasCompletedInitialSync(Continuation<? super Boolean> continuation);

    Object setInitialSyncDone(Continuation<? super Unit> continuation);

    Object hasCompletedReverseSync(int i, Continuation<? super Boolean> continuation);

    Object setCompletedReverseSync(int i, Continuation<? super Unit> continuation);

    Object resetReverseSync(int i, Continuation<? super Unit> continuation);

    /* JADX INFO: compiled from: AppSettingsRepository.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/repository/AppSettingsRepository$DefaultImpls.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 816)
    public static final class DefaultImpls {
        @Deprecated
        private static Object updatePreferredLanguage(AppSettingsRepository $this, String languageCode, Continuation<? super Unit> continuation) {
            return $this.updatePreferredLanguage(languageCode, continuation);
        }

        @Deprecated
        private static Object getPreferredLanguageForAnime(AppSettingsRepository $this, int animeId, Continuation<? super String> continuation) {
            return $this.getPreferredLanguageForAnime(animeId, continuation);
        }

        @Deprecated
        private static Object setPreferredLanguageForAnime(AppSettingsRepository $this, int animeId, String languageCode, Continuation<? super Unit> continuation) {
            return $this.setPreferredLanguageForAnime(animeId, languageCode, continuation);
        }

        @Deprecated
        private static Object updateChristmasEffects(AppSettingsRepository $this, boolean enabled, Boolean animatedSnow, Continuation<? super Unit> continuation) {
            return $this.updateChristmasEffects(enabled, animatedSnow, continuation);
        }

        @Deprecated
        private static Object updateShowBibleVerses(AppSettingsRepository $this, boolean show, Continuation<? super Unit> continuation) {
            return $this.updateShowBibleVerses(show, continuation);
        }

        @Deprecated
        private static Object getSeenChristmasGreetingKey(AppSettingsRepository $this, Continuation<? super String> continuation) {
            return $this.getSeenChristmasGreetingKey(continuation);
        }

        @Deprecated
        private static Object setSeenChristmasGreetingKey(AppSettingsRepository $this, String key, Continuation<? super Unit> continuation) {
            return $this.setSeenChristmasGreetingKey(key, continuation);
        }

        @Deprecated
        private static Object hasSeenChristmasGiftNotice(AppSettingsRepository $this, String key, Continuation<? super Boolean> continuation) {
            return $this.hasSeenChristmasGiftNotice(key, continuation);
        }

        @Deprecated
        private static Object markChristmasGiftNoticeSeen(AppSettingsRepository $this, String key, Continuation<? super Unit> continuation) {
            return $this.markChristmasGiftNoticeSeen(key, continuation);
        }
    }

    static /* synthetic */ Object updateCountdown$default(AppSettingsRepository appSettingsRepository, boolean z, Integer num, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateCountdown");
        }
        if ((i & 2) != 0) {
            num = null;
        }
        return appSettingsRepository.updateCountdown(z, num, continuation);
    }

    static /* synthetic */ Object getPreferredLanguageForAnime$suspendImpl$47f55694() {
        return null;
    }

    static /* synthetic */ Object updateDoH$default(AppSettingsRepository appSettingsRepository, boolean z, String str, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateDoH");
        }
        if ((i & 2) != 0) {
            str = null;
        }
        return appSettingsRepository.updateDoH(z, str, continuation);
    }

    static /* synthetic */ Object updateChristmasEffects$default(AppSettingsRepository appSettingsRepository, boolean z, Boolean bool, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateChristmasEffects");
        }
        if ((i & 2) != 0) {
            bool = null;
        }
        return appSettingsRepository.updateChristmasEffects(z, bool, continuation);
    }

    static /* synthetic */ Object getSeenChristmasGreetingKey$suspendImpl$721ba29() {
        return null;
    }

    static /* synthetic */ Object hasSeenChristmasGiftNotice$suspendImpl$4c7a4aa1() {
        return Boxing.boxBoolean(false);
    }
}
