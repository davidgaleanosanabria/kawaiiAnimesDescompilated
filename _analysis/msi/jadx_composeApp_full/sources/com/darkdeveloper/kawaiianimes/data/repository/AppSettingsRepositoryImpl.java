package com.darkdeveloper.kawaiianimes.data.repository;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesKeys;
import androidx.datastore.preferences.core.PreferencesKt;
import com.darkdeveloper.kawaiianimes.domain.model.AppSettings;
import com.darkdeveloper.kawaiianimes.domain.model.EpisodeAdFrequency;
import com.darkdeveloper.kawaiianimes.domain.model.ServerAccessPolicy;
import com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 Q2\u00020\u0001:\u0001QB\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u000eJ \u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0096@¢\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u000eJ\u0016\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u000eJ\u0016\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010\u0019J\u0016\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010\u0019J\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001d\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u0010\u001eJ\u001e\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010 J\u0016\u0010!\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u0010\u001eJ \u0010#\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010$\u001a\u0004\u0018\u00010\u0018H\u0096@¢\u0006\u0002\u0010%J \u0010&\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010'\u001a\u0004\u0018\u00010\rH\u0096@¢\u0006\u0002\u0010(J\u0016\u0010)\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u000eJ\u0010\u0010*\u001a\u0004\u0018\u00010\u0018H\u0096@¢\u0006\u0002\u0010+J\u0016\u0010,\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010\u0019J\u0016\u0010.\u001a\u00020\r2\u0006\u0010-\u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010\u0019J\u0016\u0010/\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010\u0019J\u0016\u00100\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u000eJ\u0016\u00101\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u000eJ\u0016\u00102\u001a\u00020\u000b2\u0006\u00103\u001a\u000204H\u0096@¢\u0006\u0002\u00105J\u000e\u00106\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010+J\u0016\u00107\u001a\u00020\u000b2\u0006\u00108\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u000eJ\u000e\u00109\u001a\u00020:H\u0096@¢\u0006\u0002\u0010+J\u0016\u0010;\u001a\u00020\u000b2\u0006\u0010<\u001a\u00020:H\u0096@¢\u0006\u0002\u0010=J\u000e\u0010>\u001a\u00020:H\u0096@¢\u0006\u0002\u0010+J\u0016\u0010?\u001a\u00020\u000b2\u0006\u0010<\u001a\u00020:H\u0096@¢\u0006\u0002\u0010=J\u000e\u0010@\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010+J\u000e\u0010A\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010+J\u0018\u0010B\u001a\u0004\u0018\u00010\u00182\u0006\u0010C\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u0010\u001eJ\u001e\u0010D\u001a\u00020\u000b2\u0006\u0010C\u001a\u00020\u00122\u0006\u0010E\u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010 J\u0016\u0010F\u001a\u00020\u000b2\u0006\u0010C\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u0010\u001eJ\u0018\u0010G\u001a\u0004\u0018\u00010\u00182\u0006\u0010C\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u0010\u001eJ \u0010H\u001a\u00020\u000b2\u0006\u0010C\u001a\u00020\u00122\b\u0010I\u001a\u0004\u0018\u00010\u0018H\u0096@¢\u0006\u0002\u0010 J\u000e\u0010J\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010+J\u000e\u0010K\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010+J\u000e\u0010L\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010+J\u000e\u0010M\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010+J\u0016\u0010N\u001a\u00020\r2\u0006\u0010C\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u0010\u001eJ\u0016\u0010O\u001a\u00020\u000b2\u0006\u0010C\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u0010\u001eJ\u0016\u0010P\u001a\u00020\u000b2\u0006\u0010C\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u0010\u001eR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\bS\u0012\b\bT\u0012\u0004\b\u0003\u0010\u0000¨\u0006R"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl;", "Lcom/darkdeveloper/kawaiianimes/domain/repository/AppSettingsRepository;", "dataStore", "Landroidx/datastore/core/DataStore;", "Landroidx/datastore/preferences/core/Preferences;", "<init>", "(Landroidx/datastore/core/DataStore;)V", "observeSettings", "Lkotlinx/coroutines/flow/Flow;", "Lcom/darkdeveloper/kawaiianimes/domain/model/AppSettings;", "updateAutoPlay", "", "enabled", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateCountdown", "show", "durationSeconds", "", "(ZLjava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateBrightnessGesture", "updateVolumeGesture", "updatePreferredServer", "server", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updatePreferredLanguage", "languageCode", "getPreferredLanguageForAnime", "animeId", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setPreferredLanguageForAnime", "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateTotalCacheSize", "sizeMb", "updateDoH", "provider", "(ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateChristmasEffects", "animatedSnow", "(ZLjava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateShowBibleVerses", "getSeenChristmasGreetingKey", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setSeenChristmasGreetingKey", "key", "hasSeenChristmasGiftNotice", "markChristmasGiftNoticeSeen", "updateAdsEnabled", "updatePersonalizedAds", "updateEpisodeAdFrequency", "frequency", "Lcom/darkdeveloper/kawaiianimes/domain/model/EpisodeAdFrequency;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/EpisodeAdFrequency;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toggleShowAdNext", "setShowAdNext", "value", "getLastListsSyncTimestamp", "", "setLastListsSyncTimestamp", "timestamp", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLastProgressSyncTimestamp", "setLastProgressSyncTimestamp", "hasUploadedLocalProgress", "setUploadedLocalProgress", "getAccountChangesCursor", "userId", "setAccountChangesCursor", "cursor", "clearAccountChangesCursor", "getPendingWatchProgress", "setPendingWatchProgress", "json", "isFirstLaunch", "setFirstLaunchDone", "hasCompletedInitialSync", "setInitialSyncDone", "hasCompletedReverseSync", "setCompletedReverseSync", "resetReverseSync", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nAppSettingsRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppSettingsRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,308:1\n49#2:309\n51#2:313\n45#3:310\n49#3:312\n105#4:311\n1#5:314\n*S KotlinDebug\n*F\n+ 1 AppSettingsRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl\n*L\n68#1:309\n68#1:313\n68#1:310\n68#1:312\n68#1:311\n*E\n"})
public final class AppSettingsRepositoryImpl implements AppSettingsRepository {
    private final DataStore<Preferences> dataStore;

    @JvmField
    private static int $stable;
    private static final Companion Companion = new Companion(0);
    private static final Preferences.Key<Boolean> KEY_AUTO_PLAY = PreferencesKeys.booleanKey("auto_play_next");
    private static final Preferences.Key<Boolean> KEY_SHOW_COUNTDOWN = PreferencesKeys.booleanKey("show_countdown");
    private static final Preferences.Key<Integer> KEY_COUNTDOWN_DURATION = PreferencesKeys.intKey("countdown_duration");
    private static final Preferences.Key<Boolean> KEY_BRIGHTNESS_GESTURE = PreferencesKeys.booleanKey("brightness_gesture_enabled");
    private static final Preferences.Key<Boolean> KEY_VOLUME_GESTURE = PreferencesKeys.booleanKey("volume_gesture_enabled");
    private static final Preferences.Key<String> KEY_PREFERRED_SERVER = PreferencesKeys.stringKey("preferred_server");
    private static final Preferences.Key<String> KEY_PREFERRED_LANGUAGE = PreferencesKeys.stringKey("preferred_language");
    private static final Preferences.Key<Integer> KEY_TOTAL_CACHE_SIZE = PreferencesKeys.intKey("total_cache_size_mb");
    private static final Preferences.Key<Boolean> KEY_ENABLE_DOH = PreferencesKeys.booleanKey("enable_doh");
    private static final Preferences.Key<String> KEY_DNS_PROVIDER = PreferencesKeys.stringKey("dns_provider");
    private static final Preferences.Key<Boolean> KEY_CHRISTMAS_EFFECTS = PreferencesKeys.booleanKey("christmas_effects_enabled");
    private static final Preferences.Key<Boolean> KEY_CHRISTMAS_SNOW_ANIMATED = PreferencesKeys.booleanKey("christmas_snow_animated");
    private static final Preferences.Key<Boolean> KEY_SHOW_BIBLE_VERSES = PreferencesKeys.booleanKey("show_bible_verses");
    private static final Preferences.Key<String> KEY_SEEN_CHRISTMAS_GREETING = PreferencesKeys.stringKey("seen_christmas_greeting_key");
    private static final Preferences.Key<Set<String>> KEY_SEEN_CHRISTMAS_GIFT = PreferencesKeys.stringSetKey("seen_christmas_gift");
    private static final Preferences.Key<Boolean> KEY_ADS_ENABLED = PreferencesKeys.booleanKey("ads_enabled");
    private static final Preferences.Key<Boolean> KEY_SHOW_AD_NEXT = PreferencesKeys.booleanKey("show_ad_next");
    private static final Preferences.Key<String> KEY_EPISODE_AD_FREQUENCY = PreferencesKeys.stringKey("episode_ad_frequency");
    private static final Preferences.Key<Boolean> KEY_PERSONALIZED_ADS = PreferencesKeys.booleanKey("personalized_ads_enabled");
    private static final Preferences.Key<Boolean> KEY_ADS_PRIVACY_CHOSEN = PreferencesKeys.booleanKey("ads_privacy_chosen");
    private static final Preferences.Key<Long> KEY_LAST_LISTS_SYNC = PreferencesKeys.longKey("last_lists_sync");
    private static final Preferences.Key<Long> KEY_LAST_PROGRESS_SYNC = PreferencesKeys.longKey("last_progress_sync");
    private static final Preferences.Key<Boolean> KEY_UPLOADED_LOCAL_PROGRESS = PreferencesKeys.booleanKey("uploaded_local_progress");
    private static final Preferences.Key<Boolean> KEY_FIRST_LAUNCH = PreferencesKeys.booleanKey("first_launch");
    private static final Preferences.Key<Boolean> KEY_INITIAL_SYNC_DONE = PreferencesKeys.booleanKey("initial_sync_done");

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$clearAccountChangesCursor$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$clearAccountChangesCursor$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {256}, nl = {257}, i = {0}, s = {"I$0"}, n = {"userId"}, m = "clearAccountChangesCursor", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl", v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        /* synthetic */ Object result;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AppSettingsRepositoryImpl.this.clearAccountChangesCursor(0, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$getAccountChangesCursor$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$getAccountChangesCursor$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {249}, nl = {-1}, i = {0}, s = {"I$0"}, n = {"userId"}, m = "getAccountChangesCursor", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl", v = 2)
    static final class C01381 extends ContinuationImpl {
        int I$0;
        /* synthetic */ Object result;
        int label;

        C01381(Continuation<? super C01381> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AppSettingsRepositoryImpl.this.getAccountChangesCursor(0, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$getLastListsSyncTimestamp$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$getLastListsSyncTimestamp$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {222}, nl = {223}, i = {}, s = {}, n = {}, m = "getLastListsSyncTimestamp", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl", v = 2)
    static final class C01391 extends ContinuationImpl {
        /* synthetic */ Object result;
        int label;

        C01391(Continuation<? super C01391> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AppSettingsRepositoryImpl.this.getLastListsSyncTimestamp((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$getLastProgressSyncTimestamp$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$getLastProgressSyncTimestamp$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {231}, nl = {232}, i = {}, s = {}, n = {}, m = "getLastProgressSyncTimestamp", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl", v = 2)
    static final class C01401 extends ContinuationImpl {
        /* synthetic */ Object result;
        int label;

        C01401(Continuation<? super C01401> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AppSettingsRepositoryImpl.this.getLastProgressSyncTimestamp((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$getPendingWatchProgress$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$getPendingWatchProgress$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {260}, nl = {-1}, i = {0}, s = {"I$0"}, n = {"userId"}, m = "getPendingWatchProgress", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl", v = 2)
    static final class C01411 extends ContinuationImpl {
        int I$0;
        /* synthetic */ Object result;
        int label;

        C01411(Continuation<? super C01411> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AppSettingsRepositoryImpl.this.getPendingWatchProgress(0, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$getPreferredLanguageForAnime$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$getPreferredLanguageForAnime$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {141}, nl = {142}, i = {0}, s = {"I$0"}, n = {"animeId"}, m = "getPreferredLanguageForAnime", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl", v = 2)
    static final class C01421 extends ContinuationImpl {
        int I$0;
        /* synthetic */ Object result;
        int label;

        C01421(Continuation<? super C01421> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AppSettingsRepositoryImpl.this.getPreferredLanguageForAnime(0, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$getSeenChristmasGreetingKey$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$getSeenChristmasGreetingKey$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {178}, nl = {-1}, i = {}, s = {}, n = {}, m = "getSeenChristmasGreetingKey", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl", v = 2)
    static final class C01431 extends ContinuationImpl {
        /* synthetic */ Object result;
        int label;

        C01431(Continuation<? super C01431> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AppSettingsRepositoryImpl.this.getSeenChristmasGreetingKey((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$hasCompletedInitialSync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$hasCompletedInitialSync$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {281}, nl = {282}, i = {}, s = {}, n = {}, m = "hasCompletedInitialSync", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl", v = 2)
    static final class C01441 extends ContinuationImpl {
        /* synthetic */ Object result;
        int label;

        C01441(Continuation<? super C01441> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AppSettingsRepositoryImpl.this.hasCompletedInitialSync((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$hasCompletedReverseSync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$hasCompletedReverseSync$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {292}, nl = {293}, i = {0}, s = {"I$0"}, n = {"userId"}, m = "hasCompletedReverseSync", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl", v = 2)
    static final class C01451 extends ContinuationImpl {
        int I$0;
        /* synthetic */ Object result;
        int label;

        C01451(Continuation<? super C01451> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AppSettingsRepositoryImpl.this.hasCompletedReverseSync(0, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$hasSeenChristmasGiftNotice$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$hasSeenChristmasGiftNotice$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {185}, nl = {185}, i = {0}, s = {"L$0"}, n = {"key"}, m = "hasSeenChristmasGiftNotice", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl", v = 2)
    static final class C01461 extends ContinuationImpl {
        Object L$0;
        /* synthetic */ Object result;
        int label;

        C01461(Continuation<? super C01461> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AppSettingsRepositoryImpl.this.hasSeenChristmasGiftNotice(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$hasUploadedLocalProgress$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$hasUploadedLocalProgress$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {240}, nl = {241}, i = {}, s = {}, n = {}, m = "hasUploadedLocalProgress", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl", v = 2)
    static final class C01471 extends ContinuationImpl {
        /* synthetic */ Object result;
        int label;

        C01471(Continuation<? super C01471> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AppSettingsRepositoryImpl.this.hasUploadedLocalProgress((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$isFirstLaunch$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$isFirstLaunch$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {272}, nl = {273}, i = {}, s = {}, n = {}, m = "isFirstLaunch", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl", v = 2)
    static final class C01481 extends ContinuationImpl {
        /* synthetic */ Object result;
        int label;

        C01481(Continuation<? super C01481> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AppSettingsRepositoryImpl.this.isFirstLaunch((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$markChristmasGiftNoticeSeen$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$markChristmasGiftNoticeSeen$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {188}, nl = {189}, i = {0}, s = {"L$0"}, n = {"key"}, m = "markChristmasGiftNoticeSeen", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl", v = 2)
    static final class C01491 extends ContinuationImpl {
        Object L$0;
        /* synthetic */ Object result;
        int label;

        C01491(Continuation<? super C01491> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AppSettingsRepositoryImpl.this.markChristmasGiftNoticeSeen(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$resetReverseSync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$resetReverseSync$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {304}, nl = {305}, i = {0, 0}, s = {"L$0", "I$0"}, n = {"key", "userId"}, m = "resetReverseSync", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl", v = 2)
    static final class C01511 extends ContinuationImpl {
        int I$0;
        Object L$0;
        /* synthetic */ Object result;
        int label;

        C01511(Continuation<? super C01511> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AppSettingsRepositoryImpl.this.resetReverseSync(0, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$setAccountChangesCursor$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$setAccountChangesCursor$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {252}, nl = {253}, i = {0, 0}, s = {"L$0", "I$0"}, n = {"cursor", "userId"}, m = "setAccountChangesCursor", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl", v = 2)
    static final class C01531 extends ContinuationImpl {
        int I$0;
        Object L$0;
        /* synthetic */ Object result;
        int label;

        C01531(Continuation<? super C01531> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AppSettingsRepositoryImpl.this.setAccountChangesCursor(0, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$setCompletedReverseSync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$setCompletedReverseSync$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {299}, nl = {300}, i = {0, 0}, s = {"L$0", "I$0"}, n = {"key", "userId"}, m = "setCompletedReverseSync", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl", v = 2)
    static final class C01551 extends ContinuationImpl {
        int I$0;
        Object L$0;
        /* synthetic */ Object result;
        int label;

        C01551(Continuation<? super C01551> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AppSettingsRepositoryImpl.this.setCompletedReverseSync(0, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$setFirstLaunchDone$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$setFirstLaunchDone$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {277}, nl = {278}, i = {}, s = {}, n = {}, m = "setFirstLaunchDone", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl", v = 2)
    static final class C01571 extends ContinuationImpl {
        /* synthetic */ Object result;
        int label;

        C01571(Continuation<? super C01571> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AppSettingsRepositoryImpl.this.setFirstLaunchDone((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$setInitialSyncDone$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$setInitialSyncDone$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {286}, nl = {287}, i = {}, s = {}, n = {}, m = "setInitialSyncDone", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl", v = 2)
    static final class C01591 extends ContinuationImpl {
        /* synthetic */ Object result;
        int label;

        C01591(Continuation<? super C01591> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AppSettingsRepositoryImpl.this.setInitialSyncDone((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$setLastListsSyncTimestamp$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$setLastListsSyncTimestamp$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {227}, nl = {228}, i = {0}, s = {"J$0"}, n = {"timestamp"}, m = "setLastListsSyncTimestamp", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl", v = 2)
    static final class C01611 extends ContinuationImpl {
        long J$0;
        /* synthetic */ Object result;
        int label;

        C01611(Continuation<? super C01611> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AppSettingsRepositoryImpl.this.setLastListsSyncTimestamp(0L, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$setLastProgressSyncTimestamp$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$setLastProgressSyncTimestamp$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {236}, nl = {237}, i = {0}, s = {"J$0"}, n = {"timestamp"}, m = "setLastProgressSyncTimestamp", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl", v = 2)
    static final class C01631 extends ContinuationImpl {
        long J$0;
        /* synthetic */ Object result;
        int label;

        C01631(Continuation<? super C01631> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AppSettingsRepositoryImpl.this.setLastProgressSyncTimestamp(0L, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$setPendingWatchProgress$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$setPendingWatchProgress$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {263}, nl = {267}, i = {0, 0}, s = {"L$0", "I$0"}, n = {"json", "userId"}, m = "setPendingWatchProgress", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl", v = 2)
    static final class C01651 extends ContinuationImpl {
        int I$0;
        Object L$0;
        /* synthetic */ Object result;
        int label;

        C01651(Continuation<? super C01651> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AppSettingsRepositoryImpl.this.setPendingWatchProgress(0, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$setPreferredLanguageForAnime$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$setPreferredLanguageForAnime$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {147}, nl = {148}, i = {0, 0}, s = {"L$0", "I$0"}, n = {"languageCode", "animeId"}, m = "setPreferredLanguageForAnime", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl", v = 2)
    static final class C01671 extends ContinuationImpl {
        int I$0;
        Object L$0;
        /* synthetic */ Object result;
        int label;

        C01671(Continuation<? super C01671> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AppSettingsRepositoryImpl.this.setPreferredLanguageForAnime(0, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$setSeenChristmasGreetingKey$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$setSeenChristmasGreetingKey$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {181}, nl = {182}, i = {0}, s = {"L$0"}, n = {"key"}, m = "setSeenChristmasGreetingKey", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl", v = 2)
    static final class C01691 extends ContinuationImpl {
        Object L$0;
        /* synthetic */ Object result;
        int label;

        C01691(Continuation<? super C01691> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AppSettingsRepositoryImpl.this.setSeenChristmasGreetingKey(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$setShowAdNext$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$setShowAdNext$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {216}, nl = {217}, i = {0}, s = {"Z$0"}, n = {"value"}, m = "setShowAdNext", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl", v = 2)
    static final class C01711 extends ContinuationImpl {
        boolean Z$0;
        /* synthetic */ Object result;
        int label;

        C01711(Continuation<? super C01711> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AppSettingsRepositoryImpl.this.setShowAdNext(false, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$setUploadedLocalProgress$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$setUploadedLocalProgress$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {245}, nl = {246}, i = {}, s = {}, n = {}, m = "setUploadedLocalProgress", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl", v = 2)
    static final class C01731 extends ContinuationImpl {
        /* synthetic */ Object result;
        int label;

        C01731(Continuation<? super C01731> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AppSettingsRepositoryImpl.this.setUploadedLocalProgress((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$toggleShowAdNext$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$toggleShowAdNext$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {209}, nl = {213}, i = {}, s = {}, n = {}, m = "toggleShowAdNext", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl", v = 2)
    static final class C01751 extends ContinuationImpl {
        /* synthetic */ Object result;
        int label;

        C01751(Continuation<? super C01751> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AppSettingsRepositoryImpl.this.toggleShowAdNext((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$updateAdsEnabled$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$updateAdsEnabled$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {194}, nl = {195}, i = {0}, s = {"Z$0"}, n = {"enabled"}, m = "updateAdsEnabled", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl", v = 2)
    static final class C01771 extends ContinuationImpl {
        boolean Z$0;
        /* synthetic */ Object result;
        int label;

        C01771(Continuation<? super C01771> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AppSettingsRepositoryImpl.this.updateAdsEnabled(false, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$updateAutoPlay$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$updateAutoPlay$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {111}, nl = {112}, i = {0}, s = {"Z$0"}, n = {"enabled"}, m = "updateAutoPlay", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl", v = 2)
    static final class C01791 extends ContinuationImpl {
        boolean Z$0;
        /* synthetic */ Object result;
        int label;

        C01791(Continuation<? super C01791> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AppSettingsRepositoryImpl.this.updateAutoPlay(false, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$updateBrightnessGesture$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$updateBrightnessGesture$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {122}, nl = {123}, i = {0}, s = {"Z$0"}, n = {"enabled"}, m = "updateBrightnessGesture", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl", v = 2)
    static final class C01811 extends ContinuationImpl {
        boolean Z$0;
        /* synthetic */ Object result;
        int label;

        C01811(Continuation<? super C01811> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AppSettingsRepositoryImpl.this.updateBrightnessGesture(false, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$updateChristmasEffects$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$updateChristmasEffects$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {167}, nl = {171}, i = {0, 0}, s = {"L$0", "Z$0"}, n = {"animatedSnow", "enabled"}, m = "updateChristmasEffects", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl", v = 2)
    static final class C01831 extends ContinuationImpl {
        boolean Z$0;
        Object L$0;
        /* synthetic */ Object result;
        int label;

        C01831(Continuation<? super C01831> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AppSettingsRepositoryImpl.this.updateChristmasEffects(false, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$updateCountdown$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$updateCountdown$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {115}, nl = {119}, i = {0, 0}, s = {"L$0", "Z$0"}, n = {"durationSeconds", "show"}, m = "updateCountdown", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl", v = 2)
    static final class C01851 extends ContinuationImpl {
        boolean Z$0;
        Object L$0;
        /* synthetic */ Object result;
        int label;

        C01851(Continuation<? super C01851> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AppSettingsRepositoryImpl.this.updateCountdown(false, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$updateDoH$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$updateDoH$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {158}, nl = {162}, i = {0, 0}, s = {"L$0", "Z$0"}, n = {"provider", "enabled"}, m = "updateDoH", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl", v = 2)
    static final class C01871 extends ContinuationImpl {
        boolean Z$0;
        Object L$0;
        /* synthetic */ Object result;
        int label;

        C01871(Continuation<? super C01871> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AppSettingsRepositoryImpl.this.updateDoH(false, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$updateEpisodeAdFrequency$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$updateEpisodeAdFrequency$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {205}, nl = {206}, i = {0}, s = {"L$0"}, n = {"frequency"}, m = "updateEpisodeAdFrequency", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl", v = 2)
    static final class C01891 extends ContinuationImpl {
        Object L$0;
        /* synthetic */ Object result;
        int label;

        C01891(Continuation<? super C01891> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AppSettingsRepositoryImpl.this.updateEpisodeAdFrequency(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$updatePersonalizedAds$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$updatePersonalizedAds$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {198}, nl = {202}, i = {0}, s = {"Z$0"}, n = {"enabled"}, m = "updatePersonalizedAds", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl", v = 2)
    static final class C01911 extends ContinuationImpl {
        boolean Z$0;
        /* synthetic */ Object result;
        int label;

        C01911(Continuation<? super C01911> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AppSettingsRepositoryImpl.this.updatePersonalizedAds(false, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$updatePreferredLanguage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$updatePreferredLanguage$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {136}, nl = {137}, i = {0}, s = {"L$0"}, n = {"languageCode"}, m = "updatePreferredLanguage", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl", v = 2)
    static final class C01931 extends ContinuationImpl {
        Object L$0;
        /* synthetic */ Object result;
        int label;

        C01931(Continuation<? super C01931> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AppSettingsRepositoryImpl.this.updatePreferredLanguage(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$updatePreferredServer$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$updatePreferredServer$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {131}, nl = {132}, i = {0}, s = {"L$0"}, n = {"server"}, m = "updatePreferredServer", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl", v = 2)
    static final class C01951 extends ContinuationImpl {
        Object L$0;
        /* synthetic */ Object result;
        int label;

        C01951(Continuation<? super C01951> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AppSettingsRepositoryImpl.this.updatePreferredServer(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$updateShowBibleVerses$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$updateShowBibleVerses$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {174}, nl = {175}, i = {0}, s = {"Z$0"}, n = {"show"}, m = "updateShowBibleVerses", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl", v = 2)
    static final class C01971 extends ContinuationImpl {
        boolean Z$0;
        /* synthetic */ Object result;
        int label;

        C01971(Continuation<? super C01971> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AppSettingsRepositoryImpl.this.updateShowBibleVerses(false, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$updateTotalCacheSize$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$updateTotalCacheSize$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {152}, nl = {153}, i = {0}, s = {"I$0"}, n = {"sizeMb"}, m = "updateTotalCacheSize", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl", v = 2)
    static final class C01991 extends ContinuationImpl {
        int I$0;
        /* synthetic */ Object result;
        int label;

        C01991(Continuation<? super C01991> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AppSettingsRepositoryImpl.this.updateTotalCacheSize(0, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$updateVolumeGesture$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$updateVolumeGesture$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {126}, nl = {127}, i = {0}, s = {"Z$0"}, n = {"enabled"}, m = "updateVolumeGesture", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl", v = 2)
    static final class C02011 extends ContinuationImpl {
        boolean Z$0;
        /* synthetic */ Object result;
        int label;

        C02011(Continuation<? super C02011> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AppSettingsRepositoryImpl.this.updateVolumeGesture(false, (Continuation) this);
        }
    }

    public AppSettingsRepositoryImpl(DataStore<Preferences> dataStore) {
        Intrinsics.checkNotNullParameter(dataStore, "dataStore");
        this.dataStore = dataStore;
    }

    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\"\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\n\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\bR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\bR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\bR\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\bR\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\bR\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00130\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\bR\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\bR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\bR\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\bR\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00130\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\bR\u001d\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130&0\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\bR\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\bR\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\bR\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00130\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\bR\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\bR\u0017\u00100\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\bR\u0017\u00102\u001a\b\u0012\u0004\u0012\u0002030\u0005¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\bR\u0017\u00105\u001a\b\u0012\u0004\u0012\u0002030\u0005¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\bR\u0017\u00107\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\bR\u0017\u00109\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b:\u0010\bR\u0017\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b<\u0010\b¨\u0006="}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$Companion;", "", "<init>", "()V", "KEY_AUTO_PLAY", "Landroidx/datastore/preferences/core/Preferences$Key;", "", "getKEY_AUTO_PLAY", "()Landroidx/datastore/preferences/core/Preferences$Key;", "KEY_SHOW_COUNTDOWN", "getKEY_SHOW_COUNTDOWN", "KEY_COUNTDOWN_DURATION", "", "getKEY_COUNTDOWN_DURATION", "KEY_BRIGHTNESS_GESTURE", "getKEY_BRIGHTNESS_GESTURE", "KEY_VOLUME_GESTURE", "getKEY_VOLUME_GESTURE", "KEY_PREFERRED_SERVER", "", "getKEY_PREFERRED_SERVER", "KEY_PREFERRED_LANGUAGE", "getKEY_PREFERRED_LANGUAGE", "KEY_TOTAL_CACHE_SIZE", "getKEY_TOTAL_CACHE_SIZE", "KEY_ENABLE_DOH", "getKEY_ENABLE_DOH", "KEY_DNS_PROVIDER", "getKEY_DNS_PROVIDER", "KEY_CHRISTMAS_EFFECTS", "getKEY_CHRISTMAS_EFFECTS", "KEY_CHRISTMAS_SNOW_ANIMATED", "getKEY_CHRISTMAS_SNOW_ANIMATED", "KEY_SHOW_BIBLE_VERSES", "getKEY_SHOW_BIBLE_VERSES", "KEY_SEEN_CHRISTMAS_GREETING", "getKEY_SEEN_CHRISTMAS_GREETING", "KEY_SEEN_CHRISTMAS_GIFT", "", "getKEY_SEEN_CHRISTMAS_GIFT", "KEY_ADS_ENABLED", "getKEY_ADS_ENABLED", "KEY_SHOW_AD_NEXT", "getKEY_SHOW_AD_NEXT", "KEY_EPISODE_AD_FREQUENCY", "getKEY_EPISODE_AD_FREQUENCY", "KEY_PERSONALIZED_ADS", "getKEY_PERSONALIZED_ADS", "KEY_ADS_PRIVACY_CHOSEN", "getKEY_ADS_PRIVACY_CHOSEN", "KEY_LAST_LISTS_SYNC", "", "getKEY_LAST_LISTS_SYNC", "KEY_LAST_PROGRESS_SYNC", "getKEY_LAST_PROGRESS_SYNC", "KEY_UPLOADED_LOCAL_PROGRESS", "getKEY_UPLOADED_LOCAL_PROGRESS", "KEY_FIRST_LAUNCH", "getKEY_FIRST_LAUNCH", "KEY_INITIAL_SYNC_DONE", "getKEY_INITIAL_SYNC_DONE", "KawaiiAnimesKMP:composeApp"})
    private static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public static Preferences.Key<Boolean> getKEY_AUTO_PLAY() {
            return AppSettingsRepositoryImpl.KEY_AUTO_PLAY;
        }

        public static Preferences.Key<Boolean> getKEY_SHOW_COUNTDOWN() {
            return AppSettingsRepositoryImpl.KEY_SHOW_COUNTDOWN;
        }

        public static Preferences.Key<Integer> getKEY_COUNTDOWN_DURATION() {
            return AppSettingsRepositoryImpl.KEY_COUNTDOWN_DURATION;
        }

        public static Preferences.Key<Boolean> getKEY_BRIGHTNESS_GESTURE() {
            return AppSettingsRepositoryImpl.KEY_BRIGHTNESS_GESTURE;
        }

        public static Preferences.Key<Boolean> getKEY_VOLUME_GESTURE() {
            return AppSettingsRepositoryImpl.KEY_VOLUME_GESTURE;
        }

        public static Preferences.Key<String> getKEY_PREFERRED_SERVER() {
            return AppSettingsRepositoryImpl.KEY_PREFERRED_SERVER;
        }

        public static Preferences.Key<String> getKEY_PREFERRED_LANGUAGE() {
            return AppSettingsRepositoryImpl.KEY_PREFERRED_LANGUAGE;
        }

        public static Preferences.Key<Integer> getKEY_TOTAL_CACHE_SIZE() {
            return AppSettingsRepositoryImpl.KEY_TOTAL_CACHE_SIZE;
        }

        public static Preferences.Key<Boolean> getKEY_ENABLE_DOH() {
            return AppSettingsRepositoryImpl.KEY_ENABLE_DOH;
        }

        public static Preferences.Key<String> getKEY_DNS_PROVIDER() {
            return AppSettingsRepositoryImpl.KEY_DNS_PROVIDER;
        }

        public static Preferences.Key<Boolean> getKEY_CHRISTMAS_EFFECTS() {
            return AppSettingsRepositoryImpl.KEY_CHRISTMAS_EFFECTS;
        }

        public static Preferences.Key<Boolean> getKEY_CHRISTMAS_SNOW_ANIMATED() {
            return AppSettingsRepositoryImpl.KEY_CHRISTMAS_SNOW_ANIMATED;
        }

        public static Preferences.Key<Boolean> getKEY_SHOW_BIBLE_VERSES() {
            return AppSettingsRepositoryImpl.KEY_SHOW_BIBLE_VERSES;
        }

        public static Preferences.Key<String> getKEY_SEEN_CHRISTMAS_GREETING() {
            return AppSettingsRepositoryImpl.KEY_SEEN_CHRISTMAS_GREETING;
        }

        public static Preferences.Key<Set<String>> getKEY_SEEN_CHRISTMAS_GIFT() {
            return AppSettingsRepositoryImpl.KEY_SEEN_CHRISTMAS_GIFT;
        }

        public static Preferences.Key<Boolean> getKEY_ADS_ENABLED() {
            return AppSettingsRepositoryImpl.KEY_ADS_ENABLED;
        }

        public static Preferences.Key<Boolean> getKEY_SHOW_AD_NEXT() {
            return AppSettingsRepositoryImpl.KEY_SHOW_AD_NEXT;
        }

        public static Preferences.Key<String> getKEY_EPISODE_AD_FREQUENCY() {
            return AppSettingsRepositoryImpl.KEY_EPISODE_AD_FREQUENCY;
        }

        public static Preferences.Key<Boolean> getKEY_PERSONALIZED_ADS() {
            return AppSettingsRepositoryImpl.KEY_PERSONALIZED_ADS;
        }

        public static Preferences.Key<Boolean> getKEY_ADS_PRIVACY_CHOSEN() {
            return AppSettingsRepositoryImpl.KEY_ADS_PRIVACY_CHOSEN;
        }

        public static Preferences.Key<Long> getKEY_LAST_LISTS_SYNC() {
            return AppSettingsRepositoryImpl.KEY_LAST_LISTS_SYNC;
        }

        public static Preferences.Key<Long> getKEY_LAST_PROGRESS_SYNC() {
            return AppSettingsRepositoryImpl.KEY_LAST_PROGRESS_SYNC;
        }

        public static Preferences.Key<Boolean> getKEY_UPLOADED_LOCAL_PROGRESS() {
            return AppSettingsRepositoryImpl.KEY_UPLOADED_LOCAL_PROGRESS;
        }

        public static Preferences.Key<Boolean> getKEY_FIRST_LAUNCH() {
            return AppSettingsRepositoryImpl.KEY_FIRST_LAUNCH;
        }

        public static Preferences.Key<Boolean> getKEY_INITIAL_SYNC_DONE() {
            return AppSettingsRepositoryImpl.KEY_INITIAL_SYNC_DONE;
        }
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository
    public final Flow<AppSettings> observeSettings() {
        Flow $this$unsafeTransform$iv$iv = this.dataStore.getData();
        return new AppSettingsRepositoryImpl$observeSettings$$inlined$map$1($this$unsafeTransform$iv$iv);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$updateAutoPlay$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$updateAutoPlay$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"})
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$updateAutoPlay$2", v = 2)
    static final class C01802 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ boolean $enabled;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01802(boolean $enabled, Continuation<? super C01802> continuation) {
            super(2, continuation);
            this.$enabled = $enabled;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c01802 = new C01802(this.$enabled, continuation);
            c01802.L$0 = value;
            return c01802;
        }

        private Object invoke(MutablePreferences p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            MutablePreferences it = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            Companion unused = AppSettingsRepositoryImpl.Companion;
            it.set(Companion.getKEY_AUTO_PLAY(), Boxing.boxBoolean(this.$enabled));
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((MutablePreferences) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository
    public final Object updateAutoPlay(boolean enabled, Continuation<? super Unit> continuation) {
        C01791 c01791;
        if (continuation instanceof C01791) {
            C01791 c01792 = (C01791) continuation;
            c01791 = c01792;
            if ((c01792.label & Integer.MIN_VALUE) != 0) {
                c01791.label -= Integer.MIN_VALUE;
            } else {
                c01791 = new C01791(continuation);
            }
        } else {
            c01791 = new C01791(continuation);
        }
        Object $result = c01791.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01791.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                DataStore<Preferences> dataStore = this.dataStore;
                C01802 c01802 = new C01802(enabled, null);
                C01791 c01793 = c01791;
                c01793.Z$0 = enabled;
                c01791.label = 1;
                if (PreferencesKt.edit(dataStore, c01802, c01793) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                boolean z = c01791.Z$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$updateCountdown$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$updateCountdown$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "prefs", "Landroidx/datastore/preferences/core/MutablePreferences;"})
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$updateCountdown$2", v = 2)
    @SourceDebugExtension({"SMAP\nAppSettingsRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppSettingsRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$updateCountdown$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,308:1\n1#2:309\n*E\n"})
    static final class C01862 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ boolean $show;
        private /* synthetic */ Integer $durationSeconds;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01862(boolean $show, Integer $durationSeconds, Continuation<? super C01862> continuation) {
            super(2, continuation);
            this.$show = $show;
            this.$durationSeconds = $durationSeconds;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c01862 = new C01862(this.$show, this.$durationSeconds, continuation);
            c01862.L$0 = value;
            return c01862;
        }

        private Object invoke(MutablePreferences p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            MutablePreferences prefs = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            Companion unused = AppSettingsRepositoryImpl.Companion;
            prefs.set(Companion.getKEY_SHOW_COUNTDOWN(), Boxing.boxBoolean(this.$show));
            Integer num = this.$durationSeconds;
            if (num != null) {
                int it = num.intValue();
                Companion unused2 = AppSettingsRepositoryImpl.Companion;
                prefs.set(Companion.getKEY_COUNTDOWN_DURATION(), Boxing.boxInt(it));
            }
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((MutablePreferences) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository
    public final Object updateCountdown(boolean show, Integer durationSeconds, Continuation<? super Unit> continuation) {
        C01851 c01851;
        if (continuation instanceof C01851) {
            C01851 c01852 = (C01851) continuation;
            c01851 = c01852;
            if ((c01852.label & Integer.MIN_VALUE) != 0) {
                c01851.label -= Integer.MIN_VALUE;
            } else {
                c01851 = new C01851(continuation);
            }
        } else {
            c01851 = new C01851(continuation);
        }
        Object $result = c01851.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01851.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                DataStore<Preferences> dataStore = this.dataStore;
                C01862 c01862 = new C01862(show, durationSeconds, null);
                C01851 c01853 = c01851;
                c01853.L$0 = SpillingKt.nullOutSpilledVariable(durationSeconds);
                c01851.Z$0 = show;
                c01851.label = 1;
                if (PreferencesKt.edit(dataStore, c01862, c01853) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                boolean z = c01851.Z$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$updateBrightnessGesture$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$updateBrightnessGesture$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"})
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$updateBrightnessGesture$2", v = 2)
    static final class C01822 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ boolean $enabled;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01822(boolean $enabled, Continuation<? super C01822> continuation) {
            super(2, continuation);
            this.$enabled = $enabled;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c01822 = new C01822(this.$enabled, continuation);
            c01822.L$0 = value;
            return c01822;
        }

        private Object invoke(MutablePreferences p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            MutablePreferences it = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            Companion unused = AppSettingsRepositoryImpl.Companion;
            it.set(Companion.getKEY_BRIGHTNESS_GESTURE(), Boxing.boxBoolean(this.$enabled));
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((MutablePreferences) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository
    public final Object updateBrightnessGesture(boolean enabled, Continuation<? super Unit> continuation) {
        C01811 c01811;
        if (continuation instanceof C01811) {
            C01811 c01812 = (C01811) continuation;
            c01811 = c01812;
            if ((c01812.label & Integer.MIN_VALUE) != 0) {
                c01811.label -= Integer.MIN_VALUE;
            } else {
                c01811 = new C01811(continuation);
            }
        } else {
            c01811 = new C01811(continuation);
        }
        Object $result = c01811.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01811.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                DataStore<Preferences> dataStore = this.dataStore;
                C01822 c01822 = new C01822(enabled, null);
                C01811 c01813 = c01811;
                c01813.Z$0 = enabled;
                c01811.label = 1;
                if (PreferencesKt.edit(dataStore, c01822, c01813) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                boolean z = c01811.Z$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$updateVolumeGesture$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$updateVolumeGesture$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"})
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$updateVolumeGesture$2", v = 2)
    static final class C02022 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ boolean $enabled;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02022(boolean $enabled, Continuation<? super C02022> continuation) {
            super(2, continuation);
            this.$enabled = $enabled;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c02022 = new C02022(this.$enabled, continuation);
            c02022.L$0 = value;
            return c02022;
        }

        private Object invoke(MutablePreferences p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            MutablePreferences it = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            Companion unused = AppSettingsRepositoryImpl.Companion;
            it.set(Companion.getKEY_VOLUME_GESTURE(), Boxing.boxBoolean(this.$enabled));
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((MutablePreferences) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository
    public final Object updateVolumeGesture(boolean enabled, Continuation<? super Unit> continuation) {
        C02011 c02011;
        if (continuation instanceof C02011) {
            C02011 c02012 = (C02011) continuation;
            c02011 = c02012;
            if ((c02012.label & Integer.MIN_VALUE) != 0) {
                c02011.label -= Integer.MIN_VALUE;
            } else {
                c02011 = new C02011(continuation);
            }
        } else {
            c02011 = new C02011(continuation);
        }
        Object $result = c02011.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c02011.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                DataStore<Preferences> dataStore = this.dataStore;
                C02022 c02022 = new C02022(enabled, null);
                C02011 c02013 = c02011;
                c02013.Z$0 = enabled;
                c02011.label = 1;
                if (PreferencesKt.edit(dataStore, c02022, c02013) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                boolean z = c02011.Z$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository
    public final Object updatePreferredServer(String server, Continuation<? super Unit> continuation) {
        C01951 c01951;
        if (continuation instanceof C01951) {
            C01951 c01952 = (C01951) continuation;
            c01951 = c01952;
            if ((c01952.label & Integer.MIN_VALUE) != 0) {
                c01951.label -= Integer.MIN_VALUE;
            } else {
                c01951 = new C01951(continuation);
            }
        } else {
            c01951 = new C01951(continuation);
        }
        Object $result = c01951.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01951.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (!ServerAccessPolicy.INSTANCE.isServerEnabled(server)) {
                    return Unit.INSTANCE;
                }
                DataStore<Preferences> dataStore = this.dataStore;
                C01962 c01962 = new C01962(server, null);
                C01951 c01953 = c01951;
                c01953.L$0 = SpillingKt.nullOutSpilledVariable(server);
                c01951.label = 1;
                if (PreferencesKt.edit(dataStore, c01962, c01953) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$updatePreferredServer$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$updatePreferredServer$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"})
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$updatePreferredServer$2", v = 2)
    static final class C01962 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ String $server;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01962(String $server, Continuation<? super C01962> continuation) {
            super(2, continuation);
            this.$server = $server;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c01962 = new C01962(this.$server, continuation);
            c01962.L$0 = value;
            return c01962;
        }

        private Object invoke(MutablePreferences p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            MutablePreferences it = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            Companion unused = AppSettingsRepositoryImpl.Companion;
            it.set(Companion.getKEY_PREFERRED_SERVER(), this.$server);
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((MutablePreferences) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository
    public final Object updatePreferredLanguage(String languageCode, Continuation<? super Unit> continuation) {
        C01931 c01931;
        if (continuation instanceof C01931) {
            C01931 c01932 = (C01931) continuation;
            c01931 = c01932;
            if ((c01932.label & Integer.MIN_VALUE) != 0) {
                c01931.label -= Integer.MIN_VALUE;
            } else {
                c01931 = new C01931(continuation);
            }
        } else {
            c01931 = new C01931(continuation);
        }
        Object $result = c01931.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01931.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                AppSettings.Companion companion = AppSettings.INSTANCE;
                if (!AppSettings.Companion.getLANGUAGE_OPTIONS().contains(languageCode)) {
                    return Unit.INSTANCE;
                }
                DataStore<Preferences> dataStore = this.dataStore;
                C01942 c01942 = new C01942(languageCode, null);
                C01931 c01933 = c01931;
                c01933.L$0 = SpillingKt.nullOutSpilledVariable(languageCode);
                c01931.label = 1;
                if (PreferencesKt.edit(dataStore, c01942, c01933) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$updatePreferredLanguage$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$updatePreferredLanguage$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"})
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$updatePreferredLanguage$2", v = 2)
    static final class C01942 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ String $languageCode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01942(String $languageCode, Continuation<? super C01942> continuation) {
            super(2, continuation);
            this.$languageCode = $languageCode;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c01942 = new C01942(this.$languageCode, continuation);
            c01942.L$0 = value;
            return c01942;
        }

        private Object invoke(MutablePreferences p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            MutablePreferences it = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            Companion unused = AppSettingsRepositoryImpl.Companion;
            it.set(Companion.getKEY_PREFERRED_LANGUAGE(), this.$languageCode);
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((MutablePreferences) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository
    public final Object getPreferredLanguageForAnime(int animeId, Continuation<? super String> continuation) {
        C01421 c01421;
        Object objFirst;
        boolean z;
        if (continuation instanceof C01421) {
            C01421 c01422 = (C01421) continuation;
            c01421 = c01422;
            if ((c01422.label & Integer.MIN_VALUE) != 0) {
                c01421.label -= Integer.MIN_VALUE;
            } else {
                c01421 = new C01421(continuation);
            }
        } else {
            c01421 = new C01421(continuation);
        }
        Object $result = c01421.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01421.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (animeId <= 0) {
                    return null;
                }
                Flow data = this.dataStore.getData();
                C01421 c01423 = c01421;
                c01423.I$0 = animeId;
                c01421.label = 1;
                objFirst = FlowKt.first(data, c01423);
                if (objFirst == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                animeId = c01421.I$0;
                ResultKt.throwOnFailure($result);
                objFirst = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String it = (String) ((Preferences) objFirst).get(PreferencesKeys.stringKey("anime_preferred_lang_" + animeId));
        if (it == null) {
            return null;
        }
        AppSettings.Companion companion = AppSettings.INSTANCE;
        if (AppSettings.Companion.getLANGUAGE_OPTIONS().contains(it)) {
            if (it.length() > 0) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (z) {
            return it;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository
    public final Object setPreferredLanguageForAnime(int animeId, String languageCode, Continuation<? super Unit> continuation) {
        C01671 c01671;
        if (continuation instanceof C01671) {
            C01671 c01672 = (C01671) continuation;
            c01671 = c01672;
            if ((c01672.label & Integer.MIN_VALUE) != 0) {
                c01671.label -= Integer.MIN_VALUE;
            } else {
                c01671 = new C01671(continuation);
            }
        } else {
            c01671 = new C01671(continuation);
        }
        Object $result = c01671.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01671.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (animeId > 0) {
                    AppSettings.Companion companion = AppSettings.INSTANCE;
                    if (AppSettings.Companion.getLANGUAGE_OPTIONS().contains(languageCode)) {
                        if (!(languageCode.length() == 0)) {
                            DataStore<Preferences> dataStore = this.dataStore;
                            C01682 c01682 = new C01682(animeId, languageCode, null);
                            C01671 c01673 = c01671;
                            c01673.L$0 = SpillingKt.nullOutSpilledVariable(languageCode);
                            c01671.I$0 = animeId;
                            c01671.label = 1;
                            if (PreferencesKt.edit(dataStore, c01682, c01673) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            case 1:
                int i = c01671.I$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$setPreferredLanguageForAnime$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$setPreferredLanguageForAnime$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"})
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$setPreferredLanguageForAnime$2", v = 2)
    static final class C01682 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ int $animeId;
        private /* synthetic */ String $languageCode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01682(int $animeId, String $languageCode, Continuation<? super C01682> continuation) {
            super(2, continuation);
            this.$animeId = $animeId;
            this.$languageCode = $languageCode;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c01682 = new C01682(this.$animeId, this.$languageCode, continuation);
            c01682.L$0 = value;
            return c01682;
        }

        private Object invoke(MutablePreferences p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            MutablePreferences it = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            it.set(PreferencesKeys.stringKey("anime_preferred_lang_" + this.$animeId), this.$languageCode);
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((MutablePreferences) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository
    public final Object updateTotalCacheSize(int sizeMb, Continuation<? super Unit> continuation) {
        C01991 c01991;
        if (continuation instanceof C01991) {
            C01991 c01992 = (C01991) continuation;
            c01991 = c01992;
            if ((c01992.label & Integer.MIN_VALUE) != 0) {
                c01991.label -= Integer.MIN_VALUE;
            } else {
                c01991 = new C01991(continuation);
            }
        } else {
            c01991 = new C01991(continuation);
        }
        Object $result = c01991.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01991.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                AppSettings.Companion companion = AppSettings.INSTANCE;
                if (!AppSettings.Companion.getCACHE_OPTIONS_MB().contains(Boxing.boxInt(sizeMb))) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                DataStore<Preferences> dataStore = this.dataStore;
                C02002 c02002 = new C02002(sizeMb, null);
                C01991 c01993 = c01991;
                c01993.I$0 = sizeMb;
                c01991.label = 1;
                if (PreferencesKt.edit(dataStore, c02002, c01993) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                int i = c01991.I$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$updateTotalCacheSize$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$updateTotalCacheSize$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"})
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$updateTotalCacheSize$2", v = 2)
    static final class C02002 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ int $sizeMb;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02002(int $sizeMb, Continuation<? super C02002> continuation) {
            super(2, continuation);
            this.$sizeMb = $sizeMb;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c02002 = new C02002(this.$sizeMb, continuation);
            c02002.L$0 = value;
            return c02002;
        }

        private Object invoke(MutablePreferences p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            MutablePreferences it = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            Companion unused = AppSettingsRepositoryImpl.Companion;
            it.set(Companion.getKEY_TOTAL_CACHE_SIZE(), Boxing.boxInt(this.$sizeMb));
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((MutablePreferences) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$updateDoH$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$updateDoH$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "prefs", "Landroidx/datastore/preferences/core/MutablePreferences;"})
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$updateDoH$2", v = 2)
    @SourceDebugExtension({"SMAP\nAppSettingsRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppSettingsRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$updateDoH$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,308:1\n1#2:309\n*E\n"})
    static final class C01882 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ boolean $enabled;
        private /* synthetic */ String $provider;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01882(boolean $enabled, String $provider, Continuation<? super C01882> continuation) {
            super(2, continuation);
            this.$enabled = $enabled;
            this.$provider = $provider;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c01882 = new C01882(this.$enabled, this.$provider, continuation);
            c01882.L$0 = value;
            return c01882;
        }

        private Object invoke(MutablePreferences p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            MutablePreferences prefs = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            Companion unused = AppSettingsRepositoryImpl.Companion;
            prefs.set(Companion.getKEY_ENABLE_DOH(), Boxing.boxBoolean(this.$enabled));
            String it = this.$provider;
            if (it != null) {
                Companion unused2 = AppSettingsRepositoryImpl.Companion;
                prefs.set(Companion.getKEY_DNS_PROVIDER(), it);
            }
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((MutablePreferences) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository
    public final Object updateDoH(boolean enabled, String provider, Continuation<? super Unit> continuation) {
        C01871 c01871;
        if (continuation instanceof C01871) {
            C01871 c01872 = (C01871) continuation;
            c01871 = c01872;
            if ((c01872.label & Integer.MIN_VALUE) != 0) {
                c01871.label -= Integer.MIN_VALUE;
            } else {
                c01871 = new C01871(continuation);
            }
        } else {
            c01871 = new C01871(continuation);
        }
        Object $result = c01871.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01871.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                DataStore<Preferences> dataStore = this.dataStore;
                C01882 c01882 = new C01882(enabled, provider, null);
                C01871 c01873 = c01871;
                c01873.L$0 = SpillingKt.nullOutSpilledVariable(provider);
                c01871.Z$0 = enabled;
                c01871.label = 1;
                if (PreferencesKt.edit(dataStore, c01882, c01873) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                boolean z = c01871.Z$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$updateChristmasEffects$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$updateChristmasEffects$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "prefs", "Landroidx/datastore/preferences/core/MutablePreferences;"})
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$updateChristmasEffects$2", v = 2)
    @SourceDebugExtension({"SMAP\nAppSettingsRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppSettingsRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$updateChristmasEffects$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,308:1\n1#2:309\n*E\n"})
    static final class C01842 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ boolean $enabled;
        private /* synthetic */ Boolean $animatedSnow;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01842(boolean $enabled, Boolean $animatedSnow, Continuation<? super C01842> continuation) {
            super(2, continuation);
            this.$enabled = $enabled;
            this.$animatedSnow = $animatedSnow;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c01842 = new C01842(this.$enabled, this.$animatedSnow, continuation);
            c01842.L$0 = value;
            return c01842;
        }

        private Object invoke(MutablePreferences p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            MutablePreferences prefs = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            Companion unused = AppSettingsRepositoryImpl.Companion;
            prefs.set(Companion.getKEY_CHRISTMAS_EFFECTS(), Boxing.boxBoolean(this.$enabled));
            Boolean bool = this.$animatedSnow;
            if (bool != null) {
                boolean it = bool.booleanValue();
                Companion unused2 = AppSettingsRepositoryImpl.Companion;
                prefs.set(Companion.getKEY_CHRISTMAS_SNOW_ANIMATED(), Boxing.boxBoolean(it));
            }
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((MutablePreferences) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository
    public final Object updateChristmasEffects(boolean enabled, Boolean animatedSnow, Continuation<? super Unit> continuation) {
        C01831 c01831;
        if (continuation instanceof C01831) {
            C01831 c01832 = (C01831) continuation;
            c01831 = c01832;
            if ((c01832.label & Integer.MIN_VALUE) != 0) {
                c01831.label -= Integer.MIN_VALUE;
            } else {
                c01831 = new C01831(continuation);
            }
        } else {
            c01831 = new C01831(continuation);
        }
        Object $result = c01831.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01831.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                DataStore<Preferences> dataStore = this.dataStore;
                C01842 c01842 = new C01842(enabled, animatedSnow, null);
                C01831 c01833 = c01831;
                c01833.L$0 = SpillingKt.nullOutSpilledVariable(animatedSnow);
                c01831.Z$0 = enabled;
                c01831.label = 1;
                if (PreferencesKt.edit(dataStore, c01842, c01833) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                boolean z = c01831.Z$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$updateShowBibleVerses$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$updateShowBibleVerses$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"})
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$updateShowBibleVerses$2", v = 2)
    static final class C01982 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ boolean $show;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01982(boolean $show, Continuation<? super C01982> continuation) {
            super(2, continuation);
            this.$show = $show;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c01982 = new C01982(this.$show, continuation);
            c01982.L$0 = value;
            return c01982;
        }

        private Object invoke(MutablePreferences p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            MutablePreferences it = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            Companion unused = AppSettingsRepositoryImpl.Companion;
            it.set(Companion.getKEY_SHOW_BIBLE_VERSES(), Boxing.boxBoolean(this.$show));
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((MutablePreferences) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository
    public final Object updateShowBibleVerses(boolean show, Continuation<? super Unit> continuation) {
        C01971 c01971;
        if (continuation instanceof C01971) {
            C01971 c01972 = (C01971) continuation;
            c01971 = c01972;
            if ((c01972.label & Integer.MIN_VALUE) != 0) {
                c01971.label -= Integer.MIN_VALUE;
            } else {
                c01971 = new C01971(continuation);
            }
        } else {
            c01971 = new C01971(continuation);
        }
        Object $result = c01971.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01971.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                DataStore<Preferences> dataStore = this.dataStore;
                C01982 c01982 = new C01982(show, null);
                C01971 c01973 = c01971;
                c01973.Z$0 = show;
                c01971.label = 1;
                if (PreferencesKt.edit(dataStore, c01982, c01973) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                boolean z = c01971.Z$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository
    public final Object getSeenChristmasGreetingKey(Continuation<? super String> continuation) {
        C01431 c01431;
        Object objFirst;
        if (continuation instanceof C01431) {
            C01431 c01432 = (C01431) continuation;
            c01431 = c01432;
            if ((c01432.label & Integer.MIN_VALUE) != 0) {
                c01431.label -= Integer.MIN_VALUE;
            } else {
                c01431 = new C01431(continuation);
            }
        } else {
            c01431 = new C01431(continuation);
        }
        Object $result = c01431.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01431.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Flow data = this.dataStore.getData();
                C01431 c01433 = c01431;
                c01433.label = 1;
                objFirst = FlowKt.first(data, c01433);
                if (objFirst == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objFirst = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return ((Preferences) objFirst).get(KEY_SEEN_CHRISTMAS_GREETING);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$setSeenChristmasGreetingKey$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$setSeenChristmasGreetingKey$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"})
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$setSeenChristmasGreetingKey$2", v = 2)
    static final class C01702 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ String $key;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01702(String $key, Continuation<? super C01702> continuation) {
            super(2, continuation);
            this.$key = $key;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c01702 = new C01702(this.$key, continuation);
            c01702.L$0 = value;
            return c01702;
        }

        private Object invoke(MutablePreferences p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            MutablePreferences it = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            Companion unused = AppSettingsRepositoryImpl.Companion;
            it.set(Companion.getKEY_SEEN_CHRISTMAS_GREETING(), this.$key);
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((MutablePreferences) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository
    public final Object setSeenChristmasGreetingKey(String key, Continuation<? super Unit> continuation) {
        C01691 c01691;
        if (continuation instanceof C01691) {
            C01691 c01692 = (C01691) continuation;
            c01691 = c01692;
            if ((c01692.label & Integer.MIN_VALUE) != 0) {
                c01691.label -= Integer.MIN_VALUE;
            } else {
                c01691 = new C01691(continuation);
            }
        } else {
            c01691 = new C01691(continuation);
        }
        Object $result = c01691.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01691.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                DataStore<Preferences> dataStore = this.dataStore;
                C01702 c01702 = new C01702(key, null);
                C01691 c01693 = c01691;
                c01693.L$0 = SpillingKt.nullOutSpilledVariable(key);
                c01691.label = 1;
                if (PreferencesKt.edit(dataStore, c01702, c01693) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository
    public final Object hasSeenChristmasGiftNotice(String key, Continuation<? super Boolean> continuation) {
        C01461 c01461;
        Object objFirst;
        if (continuation instanceof C01461) {
            C01461 c01462 = (C01461) continuation;
            c01461 = c01462;
            if ((c01462.label & Integer.MIN_VALUE) != 0) {
                c01461.label -= Integer.MIN_VALUE;
            } else {
                c01461 = new C01461(continuation);
            }
        } else {
            c01461 = new C01461(continuation);
        }
        Object $result = c01461.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01461.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Flow data = this.dataStore.getData();
                C01461 c01463 = c01461;
                c01463.L$0 = key;
                c01461.label = 1;
                objFirst = FlowKt.first(data, c01463);
                if (objFirst == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                key = (String) c01461.L$0;
                ResultKt.throwOnFailure($result);
                objFirst = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Set setEmptySet = (Set) ((Preferences) objFirst).get(KEY_SEEN_CHRISTMAS_GIFT);
        if (setEmptySet == null) {
            setEmptySet = SetsKt.emptySet();
        }
        return Boxing.boxBoolean(setEmptySet.contains(key));
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$markChristmasGiftNoticeSeen$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$markChristmasGiftNoticeSeen$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"})
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$markChristmasGiftNoticeSeen$2", v = 2)
    static final class C01502 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ String $key;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01502(String $key, Continuation<? super C01502> continuation) {
            super(2, continuation);
            this.$key = $key;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c01502 = new C01502(this.$key, continuation);
            c01502.L$0 = value;
            return c01502;
        }

        private Object invoke(MutablePreferences p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            MutablePreferences it = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            Companion unused = AppSettingsRepositoryImpl.Companion;
            Preferences.Key<Set<String>> key_seen_christmas_gift = Companion.getKEY_SEEN_CHRISTMAS_GIFT();
            Companion unused2 = AppSettingsRepositoryImpl.Companion;
            Set setEmptySet = (Set) it.get(Companion.getKEY_SEEN_CHRISTMAS_GIFT());
            if (setEmptySet == null) {
                setEmptySet = SetsKt.emptySet();
            }
            it.set(key_seen_christmas_gift, SetsKt.plus(setEmptySet, this.$key));
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((MutablePreferences) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository
    public final Object markChristmasGiftNoticeSeen(String key, Continuation<? super Unit> continuation) {
        C01491 c01491;
        if (continuation instanceof C01491) {
            C01491 c01492 = (C01491) continuation;
            c01491 = c01492;
            if ((c01492.label & Integer.MIN_VALUE) != 0) {
                c01491.label -= Integer.MIN_VALUE;
            } else {
                c01491 = new C01491(continuation);
            }
        } else {
            c01491 = new C01491(continuation);
        }
        Object $result = c01491.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01491.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                DataStore<Preferences> dataStore = this.dataStore;
                C01502 c01502 = new C01502(key, null);
                C01491 c01493 = c01491;
                c01493.L$0 = SpillingKt.nullOutSpilledVariable(key);
                c01491.label = 1;
                if (PreferencesKt.edit(dataStore, c01502, c01493) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$updateAdsEnabled$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$updateAdsEnabled$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"})
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$updateAdsEnabled$2", v = 2)
    static final class C01782 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ boolean $enabled;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01782(boolean $enabled, Continuation<? super C01782> continuation) {
            super(2, continuation);
            this.$enabled = $enabled;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c01782 = new C01782(this.$enabled, continuation);
            c01782.L$0 = value;
            return c01782;
        }

        private Object invoke(MutablePreferences p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            MutablePreferences it = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            Companion unused = AppSettingsRepositoryImpl.Companion;
            it.set(Companion.getKEY_ADS_ENABLED(), Boxing.boxBoolean(this.$enabled));
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((MutablePreferences) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository
    public final Object updateAdsEnabled(boolean enabled, Continuation<? super Unit> continuation) {
        C01771 c01771;
        if (continuation instanceof C01771) {
            C01771 c01772 = (C01771) continuation;
            c01771 = c01772;
            if ((c01772.label & Integer.MIN_VALUE) != 0) {
                c01771.label -= Integer.MIN_VALUE;
            } else {
                c01771 = new C01771(continuation);
            }
        } else {
            c01771 = new C01771(continuation);
        }
        Object $result = c01771.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01771.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                DataStore<Preferences> dataStore = this.dataStore;
                C01782 c01782 = new C01782(false, null);
                C01771 c01773 = c01771;
                c01773.Z$0 = false;
                c01771.label = 1;
                if (PreferencesKt.edit(dataStore, c01782, c01773) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                boolean z = c01771.Z$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$updatePersonalizedAds$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$updatePersonalizedAds$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "prefs", "Landroidx/datastore/preferences/core/MutablePreferences;"})
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$updatePersonalizedAds$2", v = 2)
    static final class C01922 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ boolean $enabled;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01922(boolean $enabled, Continuation<? super C01922> continuation) {
            super(2, continuation);
            this.$enabled = $enabled;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c01922 = new C01922(this.$enabled, continuation);
            c01922.L$0 = value;
            return c01922;
        }

        private Object invoke(MutablePreferences p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            MutablePreferences prefs = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            Companion unused = AppSettingsRepositoryImpl.Companion;
            prefs.set(Companion.getKEY_PERSONALIZED_ADS(), Boxing.boxBoolean(this.$enabled));
            Companion unused2 = AppSettingsRepositoryImpl.Companion;
            prefs.set(Companion.getKEY_ADS_PRIVACY_CHOSEN(), Boxing.boxBoolean(true));
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((MutablePreferences) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository
    public final Object updatePersonalizedAds(boolean enabled, Continuation<? super Unit> continuation) {
        C01911 c01911;
        if (continuation instanceof C01911) {
            C01911 c01912 = (C01911) continuation;
            c01911 = c01912;
            if ((c01912.label & Integer.MIN_VALUE) != 0) {
                c01911.label -= Integer.MIN_VALUE;
            } else {
                c01911 = new C01911(continuation);
            }
        } else {
            c01911 = new C01911(continuation);
        }
        Object $result = c01911.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01911.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                DataStore<Preferences> dataStore = this.dataStore;
                C01922 c01922 = new C01922(enabled, null);
                C01911 c01913 = c01911;
                c01913.Z$0 = enabled;
                c01911.label = 1;
                if (PreferencesKt.edit(dataStore, c01922, c01913) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                boolean z = c01911.Z$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$updateEpisodeAdFrequency$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$updateEpisodeAdFrequency$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"})
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$updateEpisodeAdFrequency$2", v = 2)
    static final class C01902 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ EpisodeAdFrequency $frequency;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01902(EpisodeAdFrequency $frequency, Continuation<? super C01902> continuation) {
            super(2, continuation);
            this.$frequency = $frequency;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c01902 = new C01902(this.$frequency, continuation);
            c01902.L$0 = value;
            return c01902;
        }

        private Object invoke(MutablePreferences p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            MutablePreferences it = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            Companion unused = AppSettingsRepositoryImpl.Companion;
            it.set(Companion.getKEY_EPISODE_AD_FREQUENCY(), this.$frequency.name());
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((MutablePreferences) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository
    public final Object updateEpisodeAdFrequency(EpisodeAdFrequency frequency, Continuation<? super Unit> continuation) {
        C01891 c01891;
        if (continuation instanceof C01891) {
            C01891 c01892 = (C01891) continuation;
            c01891 = c01892;
            if ((c01892.label & Integer.MIN_VALUE) != 0) {
                c01891.label -= Integer.MIN_VALUE;
            } else {
                c01891 = new C01891(continuation);
            }
        } else {
            c01891 = new C01891(continuation);
        }
        Object $result = c01891.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01891.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                DataStore<Preferences> dataStore = this.dataStore;
                C01902 c01902 = new C01902(frequency, null);
                C01891 c01893 = c01891;
                c01893.L$0 = SpillingKt.nullOutSpilledVariable(frequency);
                c01891.label = 1;
                if (PreferencesKt.edit(dataStore, c01902, c01893) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$toggleShowAdNext$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$toggleShowAdNext$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "prefs", "Landroidx/datastore/preferences/core/MutablePreferences;"})
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$toggleShowAdNext$2", v = 2)
    static final class C01762 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;

        C01762(Continuation<? super C01762> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c01762 = new C01762(continuation);
            c01762.L$0 = value;
            return c01762;
        }

        private Object invoke(MutablePreferences p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            MutablePreferences prefs = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            Companion unused = AppSettingsRepositoryImpl.Companion;
            Boolean bool = (Boolean) prefs.get(Companion.getKEY_SHOW_AD_NEXT());
            boolean current = bool != null ? bool.booleanValue() : true;
            Companion unused2 = AppSettingsRepositoryImpl.Companion;
            prefs.set(Companion.getKEY_SHOW_AD_NEXT(), Boxing.boxBoolean(!current));
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((MutablePreferences) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository
    public final Object toggleShowAdNext(Continuation<? super Unit> continuation) {
        C01751 c01751;
        if (continuation instanceof C01751) {
            C01751 c01752 = (C01751) continuation;
            c01751 = c01752;
            if ((c01752.label & Integer.MIN_VALUE) != 0) {
                c01751.label -= Integer.MIN_VALUE;
            } else {
                c01751 = new C01751(continuation);
            }
        } else {
            c01751 = new C01751(continuation);
        }
        Object $result = c01751.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01751.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                DataStore<Preferences> dataStore = this.dataStore;
                C01762 c01762 = new C01762(null);
                C01751 c01753 = c01751;
                c01753.label = 1;
                if (PreferencesKt.edit(dataStore, c01762, c01753) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$setShowAdNext$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$setShowAdNext$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"})
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$setShowAdNext$2", v = 2)
    static final class C01722 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ boolean $value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01722(boolean $value, Continuation<? super C01722> continuation) {
            super(2, continuation);
            this.$value = $value;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c01722 = new C01722(this.$value, continuation);
            c01722.L$0 = value;
            return c01722;
        }

        private Object invoke(MutablePreferences p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            MutablePreferences it = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            Companion unused = AppSettingsRepositoryImpl.Companion;
            it.set(Companion.getKEY_SHOW_AD_NEXT(), Boxing.boxBoolean(this.$value));
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((MutablePreferences) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository
    public final Object setShowAdNext(boolean value, Continuation<? super Unit> continuation) {
        C01711 c01711;
        if (continuation instanceof C01711) {
            C01711 c01712 = (C01711) continuation;
            c01711 = c01712;
            if ((c01712.label & Integer.MIN_VALUE) != 0) {
                c01711.label -= Integer.MIN_VALUE;
            } else {
                c01711 = new C01711(continuation);
            }
        } else {
            c01711 = new C01711(continuation);
        }
        Object $result = c01711.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01711.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                DataStore<Preferences> dataStore = this.dataStore;
                C01722 c01722 = new C01722(value, null);
                C01711 c01713 = c01711;
                c01713.Z$0 = value;
                c01711.label = 1;
                if (PreferencesKt.edit(dataStore, c01722, c01713) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                boolean z = c01711.Z$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository
    public final Object getLastListsSyncTimestamp(Continuation<? super Long> continuation) {
        C01391 c01391;
        Object objFirst;
        if (continuation instanceof C01391) {
            C01391 c01392 = (C01391) continuation;
            c01391 = c01392;
            if ((c01392.label & Integer.MIN_VALUE) != 0) {
                c01391.label -= Integer.MIN_VALUE;
            } else {
                c01391 = new C01391(continuation);
            }
        } else {
            c01391 = new C01391(continuation);
        }
        Object $result = c01391.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01391.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Flow data = this.dataStore.getData();
                C01391 c01393 = c01391;
                c01393.label = 1;
                objFirst = FlowKt.first(data, c01393);
                if (objFirst == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objFirst = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Long l = (Long) ((Preferences) objFirst).get(KEY_LAST_LISTS_SYNC);
        return Boxing.boxLong(l != null ? l.longValue() : 0L);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$setLastListsSyncTimestamp$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$setLastListsSyncTimestamp$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"})
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$setLastListsSyncTimestamp$2", v = 2)
    static final class C01622 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ long $timestamp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01622(long $timestamp, Continuation<? super C01622> continuation) {
            super(2, continuation);
            this.$timestamp = $timestamp;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c01622 = new C01622(this.$timestamp, continuation);
            c01622.L$0 = value;
            return c01622;
        }

        private Object invoke(MutablePreferences p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            MutablePreferences it = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            Companion unused = AppSettingsRepositoryImpl.Companion;
            it.set(Companion.getKEY_LAST_LISTS_SYNC(), Boxing.boxLong(this.$timestamp));
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((MutablePreferences) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository
    public final Object setLastListsSyncTimestamp(long timestamp, Continuation<? super Unit> continuation) {
        C01611 c01611;
        if (continuation instanceof C01611) {
            C01611 c01612 = (C01611) continuation;
            c01611 = c01612;
            if ((c01612.label & Integer.MIN_VALUE) != 0) {
                c01611.label -= Integer.MIN_VALUE;
            } else {
                c01611 = new C01611(continuation);
            }
        } else {
            c01611 = new C01611(continuation);
        }
        Object $result = c01611.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01611.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                DataStore<Preferences> dataStore = this.dataStore;
                C01622 c01622 = new C01622(0L, null);
                C01611 c01613 = c01611;
                c01613.J$0 = 0L;
                c01611.label = 1;
                if (PreferencesKt.edit(dataStore, c01622, c01613) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                long j = c01611.J$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository
    public final Object getLastProgressSyncTimestamp(Continuation<? super Long> continuation) {
        C01401 c01401;
        Object objFirst;
        if (continuation instanceof C01401) {
            C01401 c01402 = (C01401) continuation;
            c01401 = c01402;
            if ((c01402.label & Integer.MIN_VALUE) != 0) {
                c01401.label -= Integer.MIN_VALUE;
            } else {
                c01401 = new C01401(continuation);
            }
        } else {
            c01401 = new C01401(continuation);
        }
        Object $result = c01401.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01401.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Flow data = this.dataStore.getData();
                C01401 c01403 = c01401;
                c01403.label = 1;
                objFirst = FlowKt.first(data, c01403);
                if (objFirst == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objFirst = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Long l = (Long) ((Preferences) objFirst).get(KEY_LAST_PROGRESS_SYNC);
        return Boxing.boxLong(l != null ? l.longValue() : 0L);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$setLastProgressSyncTimestamp$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$setLastProgressSyncTimestamp$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"})
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$setLastProgressSyncTimestamp$2", v = 2)
    static final class C01642 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ long $timestamp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01642(long $timestamp, Continuation<? super C01642> continuation) {
            super(2, continuation);
            this.$timestamp = $timestamp;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c01642 = new C01642(this.$timestamp, continuation);
            c01642.L$0 = value;
            return c01642;
        }

        private Object invoke(MutablePreferences p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            MutablePreferences it = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            Companion unused = AppSettingsRepositoryImpl.Companion;
            it.set(Companion.getKEY_LAST_PROGRESS_SYNC(), Boxing.boxLong(this.$timestamp));
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((MutablePreferences) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository
    public final Object setLastProgressSyncTimestamp(long timestamp, Continuation<? super Unit> continuation) {
        C01631 c01631;
        if (continuation instanceof C01631) {
            C01631 c01632 = (C01631) continuation;
            c01631 = c01632;
            if ((c01632.label & Integer.MIN_VALUE) != 0) {
                c01631.label -= Integer.MIN_VALUE;
            } else {
                c01631 = new C01631(continuation);
            }
        } else {
            c01631 = new C01631(continuation);
        }
        Object $result = c01631.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01631.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                DataStore<Preferences> dataStore = this.dataStore;
                C01642 c01642 = new C01642(0L, null);
                C01631 c01633 = c01631;
                c01633.J$0 = 0L;
                c01631.label = 1;
                if (PreferencesKt.edit(dataStore, c01642, c01633) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                long j = c01631.J$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository
    public final Object hasUploadedLocalProgress(Continuation<? super Boolean> continuation) {
        C01471 c01471;
        Object objFirst;
        if (continuation instanceof C01471) {
            C01471 c01472 = (C01471) continuation;
            c01471 = c01472;
            if ((c01472.label & Integer.MIN_VALUE) != 0) {
                c01471.label -= Integer.MIN_VALUE;
            } else {
                c01471 = new C01471(continuation);
            }
        } else {
            c01471 = new C01471(continuation);
        }
        Object $result = c01471.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01471.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Flow data = this.dataStore.getData();
                C01471 c01473 = c01471;
                c01473.label = 1;
                objFirst = FlowKt.first(data, c01473);
                if (objFirst == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objFirst = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Boolean bool = (Boolean) ((Preferences) objFirst).get(KEY_UPLOADED_LOCAL_PROGRESS);
        return Boxing.boxBoolean(bool != null ? bool.booleanValue() : false);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$setUploadedLocalProgress$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$setUploadedLocalProgress$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"})
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$setUploadedLocalProgress$2", v = 2)
    static final class C01742 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;

        C01742(Continuation<? super C01742> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c01742 = new C01742(continuation);
            c01742.L$0 = value;
            return c01742;
        }

        private Object invoke(MutablePreferences p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            MutablePreferences it = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            Companion unused = AppSettingsRepositoryImpl.Companion;
            it.set(Companion.getKEY_UPLOADED_LOCAL_PROGRESS(), Boxing.boxBoolean(true));
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((MutablePreferences) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository
    public final Object setUploadedLocalProgress(Continuation<? super Unit> continuation) {
        C01731 c01731;
        if (continuation instanceof C01731) {
            C01731 c01732 = (C01731) continuation;
            c01731 = c01732;
            if ((c01732.label & Integer.MIN_VALUE) != 0) {
                c01731.label -= Integer.MIN_VALUE;
            } else {
                c01731 = new C01731(continuation);
            }
        } else {
            c01731 = new C01731(continuation);
        }
        Object $result = c01731.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01731.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                DataStore<Preferences> dataStore = this.dataStore;
                C01742 c01742 = new C01742(null);
                C01731 c01733 = c01731;
                c01733.label = 1;
                if (PreferencesKt.edit(dataStore, c01742, c01733) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository
    public final Object getAccountChangesCursor(int userId, Continuation<? super String> continuation) {
        C01381 c01381;
        Object objFirst;
        if (continuation instanceof C01381) {
            C01381 c01382 = (C01381) continuation;
            c01381 = c01382;
            if ((c01382.label & Integer.MIN_VALUE) != 0) {
                c01381.label -= Integer.MIN_VALUE;
            } else {
                c01381 = new C01381(continuation);
            }
        } else {
            c01381 = new C01381(continuation);
        }
        Object $result = c01381.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01381.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Flow data = this.dataStore.getData();
                C01381 c01383 = c01381;
                c01383.I$0 = userId;
                c01381.label = 1;
                objFirst = FlowKt.first(data, c01383);
                if (objFirst == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                userId = c01381.I$0;
                ResultKt.throwOnFailure($result);
                objFirst = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return ((Preferences) objFirst).get(PreferencesKeys.stringKey("account_changes_cursor_v1_" + userId));
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$setAccountChangesCursor$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$setAccountChangesCursor$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"})
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$setAccountChangesCursor$2", v = 2)
    static final class C01542 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ int $userId;
        private /* synthetic */ String $cursor;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01542(int $userId, String $cursor, Continuation<? super C01542> continuation) {
            super(2, continuation);
            this.$userId = $userId;
            this.$cursor = $cursor;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c01542 = new C01542(this.$userId, this.$cursor, continuation);
            c01542.L$0 = value;
            return c01542;
        }

        private Object invoke(MutablePreferences p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            MutablePreferences it = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            it.set(PreferencesKeys.stringKey("account_changes_cursor_v1_" + this.$userId), this.$cursor);
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((MutablePreferences) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository
    public final Object setAccountChangesCursor(int userId, String cursor, Continuation<? super Unit> continuation) {
        C01531 c01531;
        if (continuation instanceof C01531) {
            C01531 c01532 = (C01531) continuation;
            c01531 = c01532;
            if ((c01532.label & Integer.MIN_VALUE) != 0) {
                c01531.label -= Integer.MIN_VALUE;
            } else {
                c01531 = new C01531(continuation);
            }
        } else {
            c01531 = new C01531(continuation);
        }
        Object $result = c01531.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01531.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                DataStore<Preferences> dataStore = this.dataStore;
                C01542 c01542 = new C01542(userId, cursor, null);
                C01531 c01533 = c01531;
                c01533.L$0 = SpillingKt.nullOutSpilledVariable(cursor);
                c01531.I$0 = userId;
                c01531.label = 1;
                if (PreferencesKt.edit(dataStore, c01542, c01533) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                int i = c01531.I$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$clearAccountChangesCursor$2, reason: invalid class name */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$clearAccountChangesCursor$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"})
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$clearAccountChangesCursor$2", v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ int $userId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(int $userId, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$userId = $userId;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass2 = new AnonymousClass2(this.$userId, continuation);
            anonymousClass2.L$0 = value;
            return anonymousClass2;
        }

        private Object invoke(MutablePreferences p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            MutablePreferences it = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            it.remove(PreferencesKeys.stringKey("account_changes_cursor_v1_" + this.$userId));
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((MutablePreferences) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository
    public final Object clearAccountChangesCursor(int userId, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            AnonymousClass1 anonymousClass2 = (AnonymousClass1) continuation;
            anonymousClass1 = anonymousClass2;
            if ((anonymousClass2.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                DataStore<Preferences> dataStore = this.dataStore;
                AnonymousClass2 anonymousClass3 = new AnonymousClass2(userId, null);
                AnonymousClass1 anonymousClass4 = anonymousClass1;
                anonymousClass4.I$0 = userId;
                anonymousClass1.label = 1;
                if (PreferencesKt.edit(dataStore, anonymousClass3, anonymousClass4) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                int i = anonymousClass1.I$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository
    public final Object getPendingWatchProgress(int userId, Continuation<? super String> continuation) {
        C01411 c01411;
        Object objFirst;
        if (continuation instanceof C01411) {
            C01411 c01412 = (C01411) continuation;
            c01411 = c01412;
            if ((c01412.label & Integer.MIN_VALUE) != 0) {
                c01411.label -= Integer.MIN_VALUE;
            } else {
                c01411 = new C01411(continuation);
            }
        } else {
            c01411 = new C01411(continuation);
        }
        Object $result = c01411.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01411.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Flow data = this.dataStore.getData();
                C01411 c01413 = c01411;
                c01413.I$0 = userId;
                c01411.label = 1;
                objFirst = FlowKt.first(data, c01413);
                if (objFirst == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                userId = c01411.I$0;
                ResultKt.throwOnFailure($result);
                objFirst = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return ((Preferences) objFirst).get(PreferencesKeys.stringKey("pending_watch_progress_" + userId));
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$setPendingWatchProgress$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$setPendingWatchProgress$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "prefs", "Landroidx/datastore/preferences/core/MutablePreferences;"})
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$setPendingWatchProgress$2", v = 2)
    static final class C01662 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ int $userId;
        private /* synthetic */ String $json;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01662(int $userId, String $json, Continuation<? super C01662> continuation) {
            super(2, continuation);
            this.$userId = $userId;
            this.$json = $json;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c01662 = new C01662(this.$userId, this.$json, continuation);
            c01662.L$0 = value;
            return c01662;
        }

        private Object invoke(MutablePreferences p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            MutablePreferences prefs = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            Preferences.Key key = PreferencesKeys.stringKey("pending_watch_progress_" + this.$userId);
            if (this.$json == null) {
                prefs.remove(key);
            } else {
                prefs.set(key, this.$json);
            }
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((MutablePreferences) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository
    public final Object setPendingWatchProgress(int userId, String json, Continuation<? super Unit> continuation) {
        C01651 c01651;
        if (continuation instanceof C01651) {
            C01651 c01652 = (C01651) continuation;
            c01651 = c01652;
            if ((c01652.label & Integer.MIN_VALUE) != 0) {
                c01651.label -= Integer.MIN_VALUE;
            } else {
                c01651 = new C01651(continuation);
            }
        } else {
            c01651 = new C01651(continuation);
        }
        Object $result = c01651.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01651.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                DataStore<Preferences> dataStore = this.dataStore;
                C01662 c01662 = new C01662(userId, json, null);
                C01651 c01653 = c01651;
                c01653.L$0 = SpillingKt.nullOutSpilledVariable(json);
                c01651.I$0 = userId;
                c01651.label = 1;
                if (PreferencesKt.edit(dataStore, c01662, c01653) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                int i = c01651.I$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository
    public final Object isFirstLaunch(Continuation<? super Boolean> continuation) {
        C01481 c01481;
        Object objFirst;
        if (continuation instanceof C01481) {
            C01481 c01482 = (C01481) continuation;
            c01481 = c01482;
            if ((c01482.label & Integer.MIN_VALUE) != 0) {
                c01481.label -= Integer.MIN_VALUE;
            } else {
                c01481 = new C01481(continuation);
            }
        } else {
            c01481 = new C01481(continuation);
        }
        Object $result = c01481.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01481.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Flow data = this.dataStore.getData();
                C01481 c01483 = c01481;
                c01483.label = 1;
                objFirst = FlowKt.first(data, c01483);
                if (objFirst == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objFirst = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Boolean bool = (Boolean) ((Preferences) objFirst).get(KEY_FIRST_LAUNCH);
        return Boxing.boxBoolean(bool != null ? bool.booleanValue() : true);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$setFirstLaunchDone$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$setFirstLaunchDone$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"})
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$setFirstLaunchDone$2", v = 2)
    static final class C01582 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;

        C01582(Continuation<? super C01582> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c01582 = new C01582(continuation);
            c01582.L$0 = value;
            return c01582;
        }

        private Object invoke(MutablePreferences p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            MutablePreferences it = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            Companion unused = AppSettingsRepositoryImpl.Companion;
            it.set(Companion.getKEY_FIRST_LAUNCH(), Boxing.boxBoolean(false));
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((MutablePreferences) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository
    public final Object setFirstLaunchDone(Continuation<? super Unit> continuation) {
        C01571 c01571;
        if (continuation instanceof C01571) {
            C01571 c01572 = (C01571) continuation;
            c01571 = c01572;
            if ((c01572.label & Integer.MIN_VALUE) != 0) {
                c01571.label -= Integer.MIN_VALUE;
            } else {
                c01571 = new C01571(continuation);
            }
        } else {
            c01571 = new C01571(continuation);
        }
        Object $result = c01571.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01571.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                DataStore<Preferences> dataStore = this.dataStore;
                C01582 c01582 = new C01582(null);
                C01571 c01573 = c01571;
                c01573.label = 1;
                if (PreferencesKt.edit(dataStore, c01582, c01573) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository
    public final Object hasCompletedInitialSync(Continuation<? super Boolean> continuation) {
        C01441 c01441;
        Object objFirst;
        if (continuation instanceof C01441) {
            C01441 c01442 = (C01441) continuation;
            c01441 = c01442;
            if ((c01442.label & Integer.MIN_VALUE) != 0) {
                c01441.label -= Integer.MIN_VALUE;
            } else {
                c01441 = new C01441(continuation);
            }
        } else {
            c01441 = new C01441(continuation);
        }
        Object $result = c01441.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01441.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Flow data = this.dataStore.getData();
                C01441 c01443 = c01441;
                c01443.label = 1;
                objFirst = FlowKt.first(data, c01443);
                if (objFirst == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objFirst = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Boolean bool = (Boolean) ((Preferences) objFirst).get(KEY_INITIAL_SYNC_DONE);
        return Boxing.boxBoolean(bool != null ? bool.booleanValue() : false);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$setInitialSyncDone$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$setInitialSyncDone$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"})
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$setInitialSyncDone$2", v = 2)
    static final class C01602 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;

        C01602(Continuation<? super C01602> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c01602 = new C01602(continuation);
            c01602.L$0 = value;
            return c01602;
        }

        private Object invoke(MutablePreferences p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            MutablePreferences it = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            Companion unused = AppSettingsRepositoryImpl.Companion;
            it.set(Companion.getKEY_INITIAL_SYNC_DONE(), Boxing.boxBoolean(true));
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((MutablePreferences) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository
    public final Object setInitialSyncDone(Continuation<? super Unit> continuation) {
        C01591 c01591;
        if (continuation instanceof C01591) {
            C01591 c01592 = (C01591) continuation;
            c01591 = c01592;
            if ((c01592.label & Integer.MIN_VALUE) != 0) {
                c01591.label -= Integer.MIN_VALUE;
            } else {
                c01591 = new C01591(continuation);
            }
        } else {
            c01591 = new C01591(continuation);
        }
        Object $result = c01591.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01591.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                DataStore<Preferences> dataStore = this.dataStore;
                C01602 c01602 = new C01602(null);
                C01591 c01593 = c01591;
                c01593.label = 1;
                if (PreferencesKt.edit(dataStore, c01602, c01593) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository
    public final Object hasCompletedReverseSync(int userId, Continuation<? super Boolean> continuation) {
        C01451 c01451;
        Object objFirst;
        if (continuation instanceof C01451) {
            C01451 c01452 = (C01451) continuation;
            c01451 = c01452;
            if ((c01452.label & Integer.MIN_VALUE) != 0) {
                c01451.label -= Integer.MIN_VALUE;
            } else {
                c01451 = new C01451(continuation);
            }
        } else {
            c01451 = new C01451(continuation);
        }
        Object $result = c01451.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01451.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Flow data = this.dataStore.getData();
                C01451 c01453 = c01451;
                c01453.I$0 = userId;
                c01451.label = 1;
                objFirst = FlowKt.first(data, c01453);
                if (objFirst == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                userId = c01451.I$0;
                ResultKt.throwOnFailure($result);
                objFirst = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Preferences prefs = (Preferences) objFirst;
        Preferences.Key key = PreferencesKeys.booleanKey("reverse_sync_v15_" + userId);
        Boolean bool = (Boolean) prefs.get(key);
        return Boxing.boxBoolean(bool != null ? bool.booleanValue() : false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository
    public final Object setCompletedReverseSync(int userId, Continuation<? super Unit> continuation) {
        C01551 c01551;
        if (continuation instanceof C01551) {
            C01551 c01552 = (C01551) continuation;
            c01551 = c01552;
            if ((c01552.label & Integer.MIN_VALUE) != 0) {
                c01551.label -= Integer.MIN_VALUE;
            } else {
                c01551 = new C01551(continuation);
            }
        } else {
            c01551 = new C01551(continuation);
        }
        Object $result = c01551.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01551.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Preferences.Key key = PreferencesKeys.booleanKey("reverse_sync_v15_" + userId);
                DataStore<Preferences> dataStore = this.dataStore;
                C01562 c01562 = new C01562(key, null);
                C01551 c01553 = c01551;
                c01553.L$0 = SpillingKt.nullOutSpilledVariable(key);
                c01551.I$0 = userId;
                c01551.label = 1;
                if (PreferencesKt.edit(dataStore, c01562, c01553) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                int i = c01551.I$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$setCompletedReverseSync$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$setCompletedReverseSync$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"})
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$setCompletedReverseSync$2", v = 2)
    static final class C01562 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ Preferences.Key<Boolean> $key;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01562(Preferences.Key<Boolean> key, Continuation<? super C01562> continuation) {
            super(2, continuation);
            this.$key = key;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c01562 = new C01562(this.$key, continuation);
            c01562.L$0 = value;
            return c01562;
        }

        private Object invoke(MutablePreferences p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            MutablePreferences it = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            it.set(this.$key, Boxing.boxBoolean(true));
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((MutablePreferences) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository
    public final Object resetReverseSync(int userId, Continuation<? super Unit> continuation) {
        C01511 c01511;
        if (continuation instanceof C01511) {
            C01511 c01512 = (C01511) continuation;
            c01511 = c01512;
            if ((c01512.label & Integer.MIN_VALUE) != 0) {
                c01511.label -= Integer.MIN_VALUE;
            } else {
                c01511 = new C01511(continuation);
            }
        } else {
            c01511 = new C01511(continuation);
        }
        Object $result = c01511.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01511.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Preferences.Key key = PreferencesKeys.booleanKey("reverse_sync_v15_" + 0);
                DataStore<Preferences> dataStore = this.dataStore;
                C01522 c01522 = new C01522(key, null);
                C01511 c01513 = c01511;
                c01513.L$0 = SpillingKt.nullOutSpilledVariable(key);
                c01511.I$0 = 0;
                c01511.label = 1;
                if (PreferencesKt.edit(dataStore, c01522, c01513) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                int i = c01511.I$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$resetReverseSync$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppSettingsRepositoryImpl.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$resetReverseSync$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"})
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$resetReverseSync$2", v = 2)
    static final class C01522 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ Preferences.Key<Boolean> $key;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01522(Preferences.Key<Boolean> key, Continuation<? super C01522> continuation) {
            super(2, continuation);
            this.$key = key;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c01522 = new C01522(this.$key, continuation);
            c01522.L$0 = value;
            return c01522;
        }

        private Object invoke(MutablePreferences p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            MutablePreferences it = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            it.remove(this.$key);
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((MutablePreferences) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }
}
