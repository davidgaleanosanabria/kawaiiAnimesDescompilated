/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlinx.coroutines.flow.Flow
 */
package com.darkdeveloper.kawaiianimes.domain.repository;

import com.darkdeveloper.kawaiianimes.domain.model.AppSettings;
import com.darkdeveloper.kawaiianimes.domain.model.EpisodeAdFrequency;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlinx.coroutines.flow.Flow;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0017\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u00a6@\u00a2\u0006\u0002\u0010\tJ\"\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rH\u00a6@\u00a2\u0006\u0002\u0010\u000eJ\u0016\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u00a6@\u00a2\u0006\u0002\u0010\tJ\u0016\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u00a6@\u00a2\u0006\u0002\u0010\tJ\u0016\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0013H\u00a6@\u00a2\u0006\u0002\u0010\u0014J\u0016\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0013H\u0096@\u00a2\u0006\u0002\u0010\u0014J\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0018\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010\u0019J\u001e\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0013H\u0096@\u00a2\u0006\u0002\u0010\u001bJ\u0016\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\rH\u00a6@\u00a2\u0006\u0002\u0010\u0019J\"\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0013H\u00a6@\u00a2\u0006\u0002\u0010 J\"\u0010!\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\bH\u0096@\u00a2\u0006\u0002\u0010#J\u0016\u0010$\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\tJ\u0010\u0010%\u001a\u0004\u0018\u00010\u0013H\u0096@\u00a2\u0006\u0002\u0010&J\u0016\u0010'\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u0013H\u0096@\u00a2\u0006\u0002\u0010\u0014J\u0016\u0010)\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u0013H\u0096@\u00a2\u0006\u0002\u0010\u0014J\u0016\u0010*\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u0013H\u0096@\u00a2\u0006\u0002\u0010\u0014J\u0016\u0010+\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u00a6@\u00a2\u0006\u0002\u0010\tJ\u0016\u0010,\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u00a6@\u00a2\u0006\u0002\u0010\tJ\u0016\u0010-\u001a\u00020\u00062\u0006\u0010.\u001a\u00020/H\u00a6@\u00a2\u0006\u0002\u00100J\u000e\u00101\u001a\u00020\u0006H\u00a6@\u00a2\u0006\u0002\u0010&J\u0016\u00102\u001a\u00020\u00062\u0006\u00103\u001a\u00020\bH\u00a6@\u00a2\u0006\u0002\u0010\tJ\u000e\u00104\u001a\u000205H\u00a6@\u00a2\u0006\u0002\u0010&J\u0016\u00106\u001a\u00020\u00062\u0006\u00107\u001a\u000205H\u00a6@\u00a2\u0006\u0002\u00108J\u000e\u00109\u001a\u000205H\u00a6@\u00a2\u0006\u0002\u0010&J\u0016\u0010:\u001a\u00020\u00062\u0006\u00107\u001a\u000205H\u00a6@\u00a2\u0006\u0002\u00108J\u000e\u0010;\u001a\u00020\bH\u00a6@\u00a2\u0006\u0002\u0010&J\u000e\u0010<\u001a\u00020\u0006H\u00a6@\u00a2\u0006\u0002\u0010&J\u0018\u0010=\u001a\u0004\u0018\u00010\u00132\u0006\u0010>\u001a\u00020\rH\u00a6@\u00a2\u0006\u0002\u0010\u0019J\u001e\u0010?\u001a\u00020\u00062\u0006\u0010>\u001a\u00020\r2\u0006\u0010@\u001a\u00020\u0013H\u00a6@\u00a2\u0006\u0002\u0010\u001bJ\u0016\u0010A\u001a\u00020\u00062\u0006\u0010>\u001a\u00020\rH\u00a6@\u00a2\u0006\u0002\u0010\u0019J\u0018\u0010B\u001a\u0004\u0018\u00010\u00132\u0006\u0010>\u001a\u00020\rH\u00a6@\u00a2\u0006\u0002\u0010\u0019J \u0010C\u001a\u00020\u00062\u0006\u0010>\u001a\u00020\r2\b\u0010D\u001a\u0004\u0018\u00010\u0013H\u00a6@\u00a2\u0006\u0002\u0010\u001bJ\u000e\u0010E\u001a\u00020\bH\u00a6@\u00a2\u0006\u0002\u0010&J\u000e\u0010F\u001a\u00020\u0006H\u00a6@\u00a2\u0006\u0002\u0010&J\u000e\u0010G\u001a\u00020\bH\u00a6@\u00a2\u0006\u0002\u0010&J\u000e\u0010H\u001a\u00020\u0006H\u00a6@\u00a2\u0006\u0002\u0010&J\u0016\u0010I\u001a\u00020\b2\u0006\u0010>\u001a\u00020\rH\u00a6@\u00a2\u0006\u0002\u0010\u0019J\u0016\u0010J\u001a\u00020\u00062\u0006\u0010>\u001a\u00020\rH\u00a6@\u00a2\u0006\u0002\u0010\u0019J\u0016\u0010K\u001a\u00020\u00062\u0006\u0010>\u001a\u00020\rH\u00a6@\u00a2\u0006\u0002\u0010\u0019\u00a8\u0006L\u00c0\u0006\u0003"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/repository/AppSettingsRepository;", "", "observeSettings", "Lkotlinx/coroutines/flow/Flow;", "Lcom/darkdeveloper/kawaiianimes/domain/model/AppSettings;", "updateAutoPlay", "", "enabled", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateCountdown", "show", "durationSeconds", "", "(ZLjava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateBrightnessGesture", "updateVolumeGesture", "updatePreferredServer", "server", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updatePreferredLanguage", "languageCode", "getPreferredLanguageForAnime", "animeId", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setPreferredLanguageForAnime", "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateTotalCacheSize", "sizeMb", "updateDoH", "provider", "(ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateChristmasEffects", "animatedSnow", "(ZLjava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateShowBibleVerses", "getSeenChristmasGreetingKey", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setSeenChristmasGreetingKey", "key", "hasSeenChristmasGiftNotice", "markChristmasGiftNoticeSeen", "updateAdsEnabled", "updatePersonalizedAds", "updateEpisodeAdFrequency", "frequency", "Lcom/darkdeveloper/kawaiianimes/domain/model/EpisodeAdFrequency;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/EpisodeAdFrequency;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toggleShowAdNext", "setShowAdNext", "value", "getLastListsSyncTimestamp", "", "setLastListsSyncTimestamp", "timestamp", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLastProgressSyncTimestamp", "setLastProgressSyncTimestamp", "hasUploadedLocalProgress", "setUploadedLocalProgress", "getAccountChangesCursor", "userId", "setAccountChangesCursor", "cursor", "clearAccountChangesCursor", "getPendingWatchProgress", "setPendingWatchProgress", "json", "isFirstLaunch", "setFirstLaunchDone", "hasCompletedInitialSync", "setInitialSyncDone", "hasCompletedReverseSync", "setCompletedReverseSync", "resetReverseSync", "KawaiiAnimesKMP:composeApp"})
public interface AppSettingsRepository {
    public Flow<AppSettings> observeSettings();

    public Object updateAutoPlay(boolean var1, Continuation<? super Unit> var2);

    public Object updateCountdown(boolean var1, Integer var2, Continuation<? super Unit> var3);

    public static /* synthetic */ Object updateCountdown$default(AppSettingsRepository appSettingsRepository, boolean bl, Integer n, Continuation continuation, int n2, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateCountdown");
        }
        if ((n2 & 2) != 0) {
            n = null;
        }
        return appSettingsRepository.updateCountdown(bl, n, (Continuation<? super Unit>)continuation);
    }

    public Object updateBrightnessGesture(boolean var1, Continuation<? super Unit> var2);

    public Object updateVolumeGesture(boolean var1, Continuation<? super Unit> var2);

    public Object updatePreferredServer(String var1, Continuation<? super Unit> var2);

    default public Object updatePreferredLanguage(String languageCode, Continuation<? super Unit> $completion) {
        return AppSettingsRepository.updatePreferredLanguage$suspendImpl$4c7a4aa1$356806ce();
    }

    public static /* synthetic */ Object updatePreferredLanguage$suspendImpl$4c7a4aa1$356806ce() {
        return Unit.INSTANCE;
    }

    default public Object getPreferredLanguageForAnime(int animeId, Continuation<? super String> $completion) {
        return null;
    }

    public static /* synthetic */ Object getPreferredLanguageForAnime$suspendImpl$47f55694() {
        return null;
    }

    default public Object setPreferredLanguageForAnime(int animeId, String languageCode, Continuation<? super Unit> $completion) {
        return AppSettingsRepository.setPreferredLanguageForAnime$suspendImpl$4f612d0a$473522a7();
    }

    public static /* synthetic */ Object setPreferredLanguageForAnime$suspendImpl$4f612d0a$473522a7() {
        return Unit.INSTANCE;
    }

    public Object updateTotalCacheSize(int var1, Continuation<? super Unit> var2);

    public Object updateDoH(boolean var1, String var2, Continuation<? super Unit> var3);

    public static /* synthetic */ Object updateDoH$default(AppSettingsRepository appSettingsRepository, boolean bl, String string2, Continuation continuation, int n, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateDoH");
        }
        if ((n & 2) != 0) {
            string2 = null;
        }
        return appSettingsRepository.updateDoH(bl, string2, (Continuation<? super Unit>)continuation);
    }

    default public Object updateChristmasEffects(boolean enabled, Boolean animatedSnow, Continuation<? super Unit> $completion) {
        return AppSettingsRepository.updateChristmasEffects$suspendImpl$63faecd0$3cb7e0df();
    }

    public static /* synthetic */ Object updateChristmasEffects$suspendImpl$63faecd0$3cb7e0df() {
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object updateChristmasEffects$default(AppSettingsRepository appSettingsRepository, boolean bl, Boolean bl2, Continuation continuation, int n, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateChristmasEffects");
        }
        if ((n & 2) != 0) {
            bl2 = null;
        }
        return appSettingsRepository.updateChristmasEffects(bl, bl2, (Continuation<? super Unit>)continuation);
    }

    default public Object updateShowBibleVerses(boolean show, Continuation<? super Unit> $completion) {
        return AppSettingsRepository.updateShowBibleVerses$suspendImpl$535796e3$6547cad2();
    }

    public static /* synthetic */ Object updateShowBibleVerses$suspendImpl$535796e3$6547cad2() {
        return Unit.INSTANCE;
    }

    default public Object getSeenChristmasGreetingKey(Continuation<? super String> $completion) {
        return null;
    }

    public static /* synthetic */ Object getSeenChristmasGreetingKey$suspendImpl$721ba29() {
        return null;
    }

    default public Object setSeenChristmasGreetingKey(String key, Continuation<? super Unit> $completion) {
        return AppSettingsRepository.setSeenChristmasGreetingKey$suspendImpl$4c7a4aa1$356806ce();
    }

    public static /* synthetic */ Object setSeenChristmasGreetingKey$suspendImpl$4c7a4aa1$356806ce() {
        return Unit.INSTANCE;
    }

    default public Object hasSeenChristmasGiftNotice(String key, Continuation<? super Boolean> $completion) {
        return AppSettingsRepository.hasSeenChristmasGiftNotice$suspendImpl$4c7a4aa1();
    }

    public static /* synthetic */ Object hasSeenChristmasGiftNotice$suspendImpl$4c7a4aa1() {
        return Boxing.boxBoolean((boolean)false);
    }

    default public Object markChristmasGiftNoticeSeen(String key, Continuation<? super Unit> $completion) {
        return AppSettingsRepository.markChristmasGiftNoticeSeen$suspendImpl$4c7a4aa1$356806ce();
    }

    public static /* synthetic */ Object markChristmasGiftNoticeSeen$suspendImpl$4c7a4aa1$356806ce() {
        return Unit.INSTANCE;
    }

    public Object updateAdsEnabled(boolean var1, Continuation<? super Unit> var2);

    public Object updatePersonalizedAds(boolean var1, Continuation<? super Unit> var2);

    public Object updateEpisodeAdFrequency(EpisodeAdFrequency var1, Continuation<? super Unit> var2);

    public Object toggleShowAdNext(Continuation<? super Unit> var1);

    public Object setShowAdNext(boolean var1, Continuation<? super Unit> var2);

    public Object getLastListsSyncTimestamp(Continuation<? super Long> var1);

    public Object setLastListsSyncTimestamp(long var1, Continuation<? super Unit> var3);

    public Object getLastProgressSyncTimestamp(Continuation<? super Long> var1);

    public Object setLastProgressSyncTimestamp(long var1, Continuation<? super Unit> var3);

    public Object hasUploadedLocalProgress(Continuation<? super Boolean> var1);

    public Object setUploadedLocalProgress(Continuation<? super Unit> var1);

    public Object getAccountChangesCursor(int var1, Continuation<? super String> var2);

    public Object setAccountChangesCursor(int var1, String var2, Continuation<? super Unit> var3);

    public Object clearAccountChangesCursor(int var1, Continuation<? super Unit> var2);

    public Object getPendingWatchProgress(int var1, Continuation<? super String> var2);

    public Object setPendingWatchProgress(int var1, String var2, Continuation<? super Unit> var3);

    public Object isFirstLaunch(Continuation<? super Boolean> var1);

    public Object setFirstLaunchDone(Continuation<? super Unit> var1);

    public Object hasCompletedInitialSync(Continuation<? super Boolean> var1);

    public Object setInitialSyncDone(Continuation<? super Unit> var1);

    public Object hasCompletedReverseSync(int var1, Continuation<? super Boolean> var2);

    public Object setCompletedReverseSync(int var1, Continuation<? super Unit> var2);

    public Object resetReverseSync(int var1, Continuation<? super Unit> var2);

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ Object access$updatePreferredLanguage$jd(AppSettingsRepository $this, String languageCode, Continuation $completion) {
        void var2_2;
        void var1_1;
        return $this.updatePreferredLanguage((String)var1_1, (Continuation<? super Unit>)var2_2);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ Object access$getPreferredLanguageForAnime$jd(AppSettingsRepository $this, int animeId, Continuation $completion) {
        void var2_2;
        void var1_1;
        return $this.getPreferredLanguageForAnime((int)var1_1, (Continuation<? super String>)var2_2);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ Object access$setPreferredLanguageForAnime$jd(AppSettingsRepository $this, int animeId, String languageCode, Continuation $completion) {
        void var3_3;
        void var2_2;
        void var1_1;
        return $this.setPreferredLanguageForAnime((int)var1_1, (String)var2_2, (Continuation<? super Unit>)var3_3);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ Object access$updateChristmasEffects$jd(AppSettingsRepository $this, boolean enabled, Boolean animatedSnow, Continuation $completion) {
        void var3_3;
        void var2_2;
        void var1_1;
        return $this.updateChristmasEffects((boolean)var1_1, (Boolean)var2_2, (Continuation<? super Unit>)var3_3);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ Object access$updateShowBibleVerses$jd(AppSettingsRepository $this, boolean show, Continuation $completion) {
        void var2_2;
        void var1_1;
        return $this.updateShowBibleVerses((boolean)var1_1, (Continuation<? super Unit>)var2_2);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ Object access$getSeenChristmasGreetingKey$jd(AppSettingsRepository $this, Continuation $completion) {
        void var1_1;
        return $this.getSeenChristmasGreetingKey((Continuation<? super String>)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ Object access$setSeenChristmasGreetingKey$jd(AppSettingsRepository $this, String key, Continuation $completion) {
        void var2_2;
        void var1_1;
        return $this.setSeenChristmasGreetingKey((String)var1_1, (Continuation<? super Unit>)var2_2);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ Object access$hasSeenChristmasGiftNotice$jd(AppSettingsRepository $this, String key, Continuation $completion) {
        void var2_2;
        void var1_1;
        return $this.hasSeenChristmasGiftNotice((String)var1_1, (Continuation<? super Boolean>)var2_2);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ Object access$markChristmasGiftNoticeSeen$jd(AppSettingsRepository $this, String key, Continuation $completion) {
        void var2_2;
        void var1_1;
        return $this.markChristmasGiftNoticeSeen((String)var1_1, (Continuation<? super Unit>)var2_2);
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=816)
    public static final class DefaultImpls {
        private static /* synthetic */ Object updateCountdown$default(AppSettingsRepository appSettingsRepository, boolean bl, Integer n, Continuation continuation, int n2, Object object) {
            return AppSettingsRepository.updateCountdown$default(appSettingsRepository, bl, n, continuation, n2, object);
        }

        /*
         * WARNING - void declaration
         */
        @Deprecated
        private static Object updatePreferredLanguage(AppSettingsRepository $this, String languageCode, Continuation<? super Unit> $completion) {
            void var2_2;
            void var1_1;
            return AppSettingsRepository.access$updatePreferredLanguage$jd($this, (String)var1_1, (Continuation)var2_2);
        }

        /*
         * WARNING - void declaration
         */
        @Deprecated
        private static Object getPreferredLanguageForAnime(AppSettingsRepository $this, int animeId, Continuation<? super String> $completion) {
            void var2_2;
            void var1_1;
            return AppSettingsRepository.access$getPreferredLanguageForAnime$jd($this, (int)var1_1, (Continuation)var2_2);
        }

        /*
         * WARNING - void declaration
         */
        @Deprecated
        private static Object setPreferredLanguageForAnime(AppSettingsRepository $this, int animeId, String languageCode, Continuation<? super Unit> $completion) {
            void var3_3;
            void var2_2;
            void var1_1;
            return AppSettingsRepository.access$setPreferredLanguageForAnime$jd($this, (int)var1_1, (String)var2_2, (Continuation)var3_3);
        }

        private static /* synthetic */ Object updateDoH$default(AppSettingsRepository appSettingsRepository, boolean bl, String string2, Continuation continuation, int n, Object object) {
            return AppSettingsRepository.updateDoH$default(appSettingsRepository, bl, string2, continuation, n, object);
        }

        /*
         * WARNING - void declaration
         */
        @Deprecated
        private static Object updateChristmasEffects(AppSettingsRepository $this, boolean enabled, Boolean animatedSnow, Continuation<? super Unit> $completion) {
            void var3_3;
            void var2_2;
            void var1_1;
            return AppSettingsRepository.access$updateChristmasEffects$jd($this, (boolean)var1_1, (Boolean)var2_2, (Continuation)var3_3);
        }

        private static /* synthetic */ Object updateChristmasEffects$default(AppSettingsRepository appSettingsRepository, boolean bl, Boolean bl2, Continuation continuation, int n, Object object) {
            return AppSettingsRepository.updateChristmasEffects$default(appSettingsRepository, bl, bl2, continuation, n, object);
        }

        /*
         * WARNING - void declaration
         */
        @Deprecated
        private static Object updateShowBibleVerses(AppSettingsRepository $this, boolean show, Continuation<? super Unit> $completion) {
            void var2_2;
            void var1_1;
            return AppSettingsRepository.access$updateShowBibleVerses$jd($this, (boolean)var1_1, (Continuation)var2_2);
        }

        /*
         * WARNING - void declaration
         */
        @Deprecated
        private static Object getSeenChristmasGreetingKey(AppSettingsRepository $this, Continuation<? super String> $completion) {
            void var1_1;
            return AppSettingsRepository.access$getSeenChristmasGreetingKey$jd($this, (Continuation)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        @Deprecated
        private static Object setSeenChristmasGreetingKey(AppSettingsRepository $this, String key, Continuation<? super Unit> $completion) {
            void var2_2;
            void var1_1;
            return AppSettingsRepository.access$setSeenChristmasGreetingKey$jd($this, (String)var1_1, (Continuation)var2_2);
        }

        /*
         * WARNING - void declaration
         */
        @Deprecated
        private static Object hasSeenChristmasGiftNotice(AppSettingsRepository $this, String key, Continuation<? super Boolean> $completion) {
            void var2_2;
            void var1_1;
            return AppSettingsRepository.access$hasSeenChristmasGiftNotice$jd($this, (String)var1_1, (Continuation)var2_2);
        }

        /*
         * WARNING - void declaration
         */
        @Deprecated
        private static Object markChristmasGiftNoticeSeen(AppSettingsRepository $this, String key, Continuation<? super Unit> $completion) {
            void var2_2;
            void var1_1;
            return AppSettingsRepository.access$markChristmasGiftNoticeSeen$jd($this, (String)var1_1, (Continuation)var2_2);
        }
    }
}

