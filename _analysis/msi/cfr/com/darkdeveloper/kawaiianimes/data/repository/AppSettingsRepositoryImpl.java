/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  androidx.datastore.core.DataStore
 *  androidx.datastore.preferences.core.MutablePreferences
 *  androidx.datastore.preferences.core.Preferences
 *  androidx.datastore.preferences.core.Preferences$Key
 *  androidx.datastore.preferences.core.PreferencesKeys
 *  androidx.datastore.preferences.core.PreferencesKt
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.SetsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowCollector
 *  kotlinx.coroutines.flow.FlowKt
 */
package com.darkdeveloper.kawaiianimes.data.repository;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesKeys;
import androidx.datastore.preferences.core.PreferencesKt;
import com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl;
import com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$observeSettings$;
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
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 Q2\u00020\u0001:\u0001QB\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010\u000eJ \u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0096@\u00a2\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010\u000eJ\u0016\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010\u000eJ\u0016\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0018H\u0096@\u00a2\u0006\u0002\u0010\u0019J\u0016\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u0018H\u0096@\u00a2\u0006\u0002\u0010\u0019J\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001d\u001a\u00020\u0012H\u0096@\u00a2\u0006\u0002\u0010\u001eJ\u001e\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u0018H\u0096@\u00a2\u0006\u0002\u0010 J\u0016\u0010!\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u0012H\u0096@\u00a2\u0006\u0002\u0010\u001eJ \u0010#\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010$\u001a\u0004\u0018\u00010\u0018H\u0096@\u00a2\u0006\u0002\u0010%J \u0010&\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010'\u001a\u0004\u0018\u00010\rH\u0096@\u00a2\u0006\u0002\u0010(J\u0016\u0010)\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010\u000eJ\u0010\u0010*\u001a\u0004\u0018\u00010\u0018H\u0096@\u00a2\u0006\u0002\u0010+J\u0016\u0010,\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u0018H\u0096@\u00a2\u0006\u0002\u0010\u0019J\u0016\u0010.\u001a\u00020\r2\u0006\u0010-\u001a\u00020\u0018H\u0096@\u00a2\u0006\u0002\u0010\u0019J\u0016\u0010/\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u0018H\u0096@\u00a2\u0006\u0002\u0010\u0019J\u0016\u00100\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010\u000eJ\u0016\u00101\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010\u000eJ\u0016\u00102\u001a\u00020\u000b2\u0006\u00103\u001a\u000204H\u0096@\u00a2\u0006\u0002\u00105J\u000e\u00106\u001a\u00020\u000bH\u0096@\u00a2\u0006\u0002\u0010+J\u0016\u00107\u001a\u00020\u000b2\u0006\u00108\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010\u000eJ\u000e\u00109\u001a\u00020:H\u0096@\u00a2\u0006\u0002\u0010+J\u0016\u0010;\u001a\u00020\u000b2\u0006\u0010<\u001a\u00020:H\u0096@\u00a2\u0006\u0002\u0010=J\u000e\u0010>\u001a\u00020:H\u0096@\u00a2\u0006\u0002\u0010+J\u0016\u0010?\u001a\u00020\u000b2\u0006\u0010<\u001a\u00020:H\u0096@\u00a2\u0006\u0002\u0010=J\u000e\u0010@\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010+J\u000e\u0010A\u001a\u00020\u000bH\u0096@\u00a2\u0006\u0002\u0010+J\u0018\u0010B\u001a\u0004\u0018\u00010\u00182\u0006\u0010C\u001a\u00020\u0012H\u0096@\u00a2\u0006\u0002\u0010\u001eJ\u001e\u0010D\u001a\u00020\u000b2\u0006\u0010C\u001a\u00020\u00122\u0006\u0010E\u001a\u00020\u0018H\u0096@\u00a2\u0006\u0002\u0010 J\u0016\u0010F\u001a\u00020\u000b2\u0006\u0010C\u001a\u00020\u0012H\u0096@\u00a2\u0006\u0002\u0010\u001eJ\u0018\u0010G\u001a\u0004\u0018\u00010\u00182\u0006\u0010C\u001a\u00020\u0012H\u0096@\u00a2\u0006\u0002\u0010\u001eJ \u0010H\u001a\u00020\u000b2\u0006\u0010C\u001a\u00020\u00122\b\u0010I\u001a\u0004\u0018\u00010\u0018H\u0096@\u00a2\u0006\u0002\u0010 J\u000e\u0010J\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010+J\u000e\u0010K\u001a\u00020\u000bH\u0096@\u00a2\u0006\u0002\u0010+J\u000e\u0010L\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010+J\u000e\u0010M\u001a\u00020\u000bH\u0096@\u00a2\u0006\u0002\u0010+J\u0016\u0010N\u001a\u00020\r2\u0006\u0010C\u001a\u00020\u0012H\u0096@\u00a2\u0006\u0002\u0010\u001eJ\u0016\u0010O\u001a\u00020\u000b2\u0006\u0010C\u001a\u00020\u0012H\u0096@\u00a2\u0006\u0002\u0010\u001eJ\u0016\u0010P\u001a\u00020\u000b2\u0006\u0010C\u001a\u00020\u0012H\u0096@\u00a2\u0006\u0002\u0010\u001eR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\bS\u0012\b\bT\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006R"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl;", "Lcom/darkdeveloper/kawaiianimes/domain/repository/AppSettingsRepository;", "dataStore", "Landroidx/datastore/core/DataStore;", "Landroidx/datastore/preferences/core/Preferences;", "<init>", "(Landroidx/datastore/core/DataStore;)V", "observeSettings", "Lkotlinx/coroutines/flow/Flow;", "Lcom/darkdeveloper/kawaiianimes/domain/model/AppSettings;", "updateAutoPlay", "", "enabled", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateCountdown", "show", "durationSeconds", "", "(ZLjava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateBrightnessGesture", "updateVolumeGesture", "updatePreferredServer", "server", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updatePreferredLanguage", "languageCode", "getPreferredLanguageForAnime", "animeId", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setPreferredLanguageForAnime", "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateTotalCacheSize", "sizeMb", "updateDoH", "provider", "(ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateChristmasEffects", "animatedSnow", "(ZLjava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateShowBibleVerses", "getSeenChristmasGreetingKey", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setSeenChristmasGreetingKey", "key", "hasSeenChristmasGiftNotice", "markChristmasGiftNoticeSeen", "updateAdsEnabled", "updatePersonalizedAds", "updateEpisodeAdFrequency", "frequency", "Lcom/darkdeveloper/kawaiianimes/domain/model/EpisodeAdFrequency;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/EpisodeAdFrequency;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toggleShowAdNext", "setShowAdNext", "value", "getLastListsSyncTimestamp", "", "setLastListsSyncTimestamp", "timestamp", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLastProgressSyncTimestamp", "setLastProgressSyncTimestamp", "hasUploadedLocalProgress", "setUploadedLocalProgress", "getAccountChangesCursor", "userId", "setAccountChangesCursor", "cursor", "clearAccountChangesCursor", "getPendingWatchProgress", "setPendingWatchProgress", "json", "isFirstLaunch", "setFirstLaunchDone", "hasCompletedInitialSync", "setInitialSyncDone", "hasCompletedReverseSync", "setCompletedReverseSync", "resetReverseSync", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nAppSettingsRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppSettingsRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,308:1\n49#2:309\n51#2:313\n45#3:310\n49#3:312\n105#4:311\n1#5:314\n*S KotlinDebug\n*F\n+ 1 AppSettingsRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl\n*L\n68#1:309\n68#1:313\n68#1:310\n68#1:312\n68#1:311\n*E\n"})
public final class AppSettingsRepositoryImpl
implements AppSettingsRepository {
    private static final Companion Companion = new Companion(0);
    private final DataStore<Preferences> dataStore;
    @JvmField
    private static int $stable;
    private static final Preferences.Key<Boolean> KEY_AUTO_PLAY;
    private static final Preferences.Key<Boolean> KEY_SHOW_COUNTDOWN;
    private static final Preferences.Key<Integer> KEY_COUNTDOWN_DURATION;
    private static final Preferences.Key<Boolean> KEY_BRIGHTNESS_GESTURE;
    private static final Preferences.Key<Boolean> KEY_VOLUME_GESTURE;
    private static final Preferences.Key<String> KEY_PREFERRED_SERVER;
    private static final Preferences.Key<String> KEY_PREFERRED_LANGUAGE;
    private static final Preferences.Key<Integer> KEY_TOTAL_CACHE_SIZE;
    private static final Preferences.Key<Boolean> KEY_ENABLE_DOH;
    private static final Preferences.Key<String> KEY_DNS_PROVIDER;
    private static final Preferences.Key<Boolean> KEY_CHRISTMAS_EFFECTS;
    private static final Preferences.Key<Boolean> KEY_CHRISTMAS_SNOW_ANIMATED;
    private static final Preferences.Key<Boolean> KEY_SHOW_BIBLE_VERSES;
    private static final Preferences.Key<String> KEY_SEEN_CHRISTMAS_GREETING;
    private static final Preferences.Key<Set<String>> KEY_SEEN_CHRISTMAS_GIFT;
    private static final Preferences.Key<Boolean> KEY_ADS_ENABLED;
    private static final Preferences.Key<Boolean> KEY_SHOW_AD_NEXT;
    private static final Preferences.Key<String> KEY_EPISODE_AD_FREQUENCY;
    private static final Preferences.Key<Boolean> KEY_PERSONALIZED_ADS;
    private static final Preferences.Key<Boolean> KEY_ADS_PRIVACY_CHOSEN;
    private static final Preferences.Key<Long> KEY_LAST_LISTS_SYNC;
    private static final Preferences.Key<Long> KEY_LAST_PROGRESS_SYNC;
    private static final Preferences.Key<Boolean> KEY_UPLOADED_LOCAL_PROGRESS;
    private static final Preferences.Key<Boolean> KEY_FIRST_LAUNCH;
    private static final Preferences.Key<Boolean> KEY_INITIAL_SYNC_DONE;

    /*
     * WARNING - void declaration
     */
    public AppSettingsRepositoryImpl(DataStore<Preferences> dataStore) {
        void var1_1;
        Intrinsics.checkNotNullParameter(dataStore, (String)"dataStore");
        this.dataStore = var1_1;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final Flow<AppSettings> observeSettings() {
        void var1_1;
        Flow $this$unsafeTransform$iv$iv = this.dataStore.getData();
        return (Flow)new Flow<AppSettings>((Flow)var1_1){
            private /* synthetic */ Flow $this_unsafeTransform$inlined;
            {
                this.$this_unsafeTransform$inlined = flow;
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object collect(FlowCollector collector, Continuation $completion) {
                if (!($completion instanceof observeSettings$$inlined$map$1$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        private /* synthetic */ observeSettings$$inlined$map$1 this$0;
                        Object L$0;
                        Object L$1;
                        Object L$2;
                        {
                            void var2_2;
                            void var1_1;
                            this.this$0 = var1_1;
                            super((Continuation)var2_2);
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Object invokeSuspend(Object $result) {
                            void var1_1;
                            this.result = var1_1;
                            this.label |= Integer.MIN_VALUE;
                            return this.this$0.collect(null, (Continuation)this);
                        }
                    };
                }
                $result /* !! */  = $continuation.result;
                var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch ($continuation.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result /* !! */ );
                        $result /* !! */  = $continuation;
                        $this$unsafeTransform_u24lambda_u240 = collector;
                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)$this$unsafeTransform_u24lambda_u240);
                        $continuation.label = 1;
                        if (this.$this_unsafeTransform$inlined.collect(new FlowCollector($this$unsafeTransform_u24lambda_u240){
                            private /* synthetic */ FlowCollector $this_unsafeFlow;
                            {
                                void var1_1;
                                this.$this_unsafeFlow = var1_1;
                            }

                            /*
                             * Unable to fully structure code
                             * Could not resolve type clashes
                             */
                            public final Object emit(Object value, Continuation $completion) {
                                if (!($completion instanceof observeSettings$$inlined$map$1$2$1)) ** GOTO lbl-1000
                                var3_3 = $completion;
                                if ((var3_3.label & -2147483648) != 0) {
                                    var3_3.label -= -2147483648;
                                } else lbl-1000:
                                // 2 sources

                                {
                                    $continuation = new ContinuationImpl(this, $completion){
                                        Object L$0;
                                        /* synthetic */ Object result;
                                        int label;
                                        Object L$1;
                                        Object L$2;
                                        Object L$3;
                                        private Object L$4;
                                        private int I$0;
                                        private /* synthetic */ observeSettings$$inlined$map$1$2 this$0;
                                        {
                                            void var2_2;
                                            void var1_1;
                                            this.this$0 = var1_1;
                                            super((Continuation)var2_2);
                                        }

                                        /*
                                         * WARNING - void declaration
                                         */
                                        public final Object invokeSuspend(Object $result) {
                                            void var1_1;
                                            this.result = var1_1;
                                            this.label |= Integer.MIN_VALUE;
                                            return this.this$0.emit(null, (Continuation)this);
                                        }
                                    };
                                }
                                $result /* !! */  = $continuation.result;
                                var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch ($continuation.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)$result /* !! */ );
                                        $result /* !! */  = $continuation;
                                        var5_5 = value;
                                        var7_7 = $this$map_u24lambda_u240 = this.$this_unsafeFlow;
                                        (Continuation)$continuation;
                                        prefs = (Preferences)value;
                                        v0 = (Boolean)prefs.get(AppSettingsRepositoryImpl.access$getKEY_AUTO_PLAY$cp());
                                        v1 = v0 != null ? v0.booleanValue() : AppSettings.Companion.getDEFAULT().getAutoPlayNextEpisode();
                                        v2 = (Boolean)prefs.get(AppSettingsRepositoryImpl.access$getKEY_SHOW_COUNTDOWN$cp());
                                        v3 = v2 != null ? v2.booleanValue() : AppSettings.Companion.getDEFAULT().getShowCountdownOverlay();
                                        v4 = (Integer)prefs.get(AppSettingsRepositoryImpl.access$getKEY_COUNTDOWN_DURATION$cp());
                                        v5 = v4 != null ? v4.intValue() : AppSettings.Companion.getDEFAULT().getCountdownDurationSeconds();
                                        v6 = (Boolean)prefs.get(AppSettingsRepositoryImpl.access$getKEY_BRIGHTNESS_GESTURE$cp());
                                        v7 = v6 != null ? v6.booleanValue() : AppSettings.Companion.getDEFAULT().getBrightnessGestureEnabled();
                                        v8 = (Boolean)prefs.get(AppSettingsRepositoryImpl.access$getKEY_VOLUME_GESTURE$cp());
                                        v9 = v8 != null ? v8.booleanValue() : AppSettings.Companion.getDEFAULT().getVolumeGestureEnabled();
                                        v10 = (Integer)prefs.get(AppSettingsRepositoryImpl.access$getKEY_TOTAL_CACHE_SIZE$cp());
                                        var10_10 = v10 != null ? v10.intValue() : AppSettings.Companion.getDEFAULT().getTotalCacheSizeMb();
                                        var9_14 /* !! */  = AppSettings.Companion;
                                        var9_14 /* !! */  = var10_10;
                                        var10_10 = ((Number)var9_14 /* !! */ ).intValue();
                                        v11 /* !! */  = AppSettings.Companion.getCACHE_OPTIONS_MB().contains(var10_10) != false ? var9_14 /* !! */  : null;
                                        v12 = v11 /* !! */  != null ? v11 /* !! */ .intValue() : AppSettings.Companion.getDEFAULT().getTotalCacheSizeMb();
                                        var9_14 /* !! */  = (String)prefs.get(AppSettingsRepositoryImpl.access$getKEY_PREFERRED_SERVER$cp());
                                        if (var9_14 /* !! */  == null) ** GOTO lbl-1000
                                        var10_11 = ServerAccessPolicy.INSTANCE;
                                        var11_16 = var9_14 /* !! */ ;
                                        var12_20 = v12;
                                        var13_21 = v9;
                                        var14_22 = v7;
                                        var15_23 = v5;
                                        var16_24 = v3;
                                        var17_25 = v1;
                                        var11_17 = var10_11.isServerEnabled((String)p0);
                                        v1 = var17_25;
                                        v3 = var16_24;
                                        v5 = var15_23;
                                        v7 = var14_22;
                                        v9 = var13_21;
                                        v12 = var12_20;
                                        var9_14 /* !! */  = var11_17 != false ? var9_14 /* !! */  : null;
                                        if (var9_14 /* !! */  != null) {
                                            v13 = var9_14 /* !! */ ;
                                        } else lbl-1000:
                                        // 2 sources

                                        {
                                            v13 = AppSettings.Companion.getDEFAULT().getPreferredServer();
                                        }
                                        if ((v14 = (String)prefs.get(AppSettingsRepositoryImpl.access$getKEY_PREFERRED_LANGUAGE$cp())) == null) {
                                            v14 = AppSettings.Companion.getDEFAULT().getPreferredLanguage();
                                        }
                                        v15 = AppSettings.Companion.validPreferredLanguage(v14);
                                        v16 = (Boolean)prefs.get(AppSettingsRepositoryImpl.access$getKEY_ENABLE_DOH$cp());
                                        v17 = v16 != null ? v16.booleanValue() : AppSettings.Companion.getDEFAULT().getEnableDoH();
                                        v18 = (String)prefs.get(AppSettingsRepositoryImpl.access$getKEY_DNS_PROVIDER$cp());
                                        if (v18 == null) {
                                            v18 = AppSettings.Companion.getDEFAULT().getDnsProvider();
                                        }
                                        v19 = (Boolean)prefs.get(AppSettingsRepositoryImpl.access$getKEY_CHRISTMAS_EFFECTS$cp());
                                        v20 = v19 != null ? v19.booleanValue() : AppSettings.Companion.getDEFAULT().getChristmasEffectsEnabled();
                                        v21 = (Boolean)prefs.get(AppSettingsRepositoryImpl.access$getKEY_CHRISTMAS_SNOW_ANIMATED$cp());
                                        v22 = v21 != null ? v21.booleanValue() : AppSettings.Companion.getDEFAULT().getChristmasSnowAnimated();
                                        v23 = (Boolean)prefs.get(AppSettingsRepositoryImpl.access$getKEY_SHOW_BIBLE_VERSES$cp());
                                        v24 = v23 != null ? v23.booleanValue() : AppSettings.Companion.getDEFAULT().getShowBibleVerses();
                                        v25 = (Boolean)prefs.get(AppSettingsRepositoryImpl.access$getKEY_ADS_ENABLED$cp());
                                        v26 = v25 != null ? v25.booleanValue() : AppSettings.Companion.getDEFAULT().getAdsEnabled();
                                        v27 = (Boolean)prefs.get(AppSettingsRepositoryImpl.access$getKEY_SHOW_AD_NEXT$cp());
                                        v28 = v27 != null ? v27.booleanValue() : AppSettings.Companion.getDEFAULT().getShowAdNext();
                                        var9_14 /* !! */  = (String)prefs.get(AppSettingsRepositoryImpl.access$getKEY_EPISODE_AD_FREQUENCY$cp());
                                        if (var9_14 /* !! */  == null) ** GOTO lbl-1000
                                        var10_12 = var9_14 /* !! */ ;
                                        var18_27 = v28;
                                        var19_28 = v26;
                                        var20_30 = v24;
                                        var21_32 = v22;
                                        var22_33 = v20;
                                        var23_34 = v18;
                                        var24_36 = v17;
                                        var25_37 = v15;
                                        var11_18 = v13;
                                        var12_20 = v12;
                                        var13_21 = v9;
                                        var14_22 = v7;
                                        var15_23 = v5;
                                        var16_24 = v3;
                                        var17_25 = v1;
                                        var9_14 /* !! */  = (Iterable)EpisodeAdFrequency.getEntries();
                                        var9_14 /* !! */  = var9_14 /* !! */ .iterator();
                                        while (var9_14 /* !! */ .hasNext()) {
                                            element$iv = var9_14 /* !! */ .next();
                                            var27_41 = (EpisodeAdFrequency)element$iv;
                                            if (!Intrinsics.areEqual((Object)var27_41.name(), (Object)stored)) continue;
                                            v29 = element$iv;
                                            ** GOTO lbl105
                                        }
                                        v29 = null;
lbl105:
                                        // 2 sources

                                        var9_14 /* !! */  = v29;
                                        v1 = var17_25;
                                        v3 = var16_24;
                                        v5 = var15_23;
                                        v7 = var14_22;
                                        v9 = var13_21;
                                        v12 = var12_20;
                                        v13 = var11_18;
                                        v15 = var25_37;
                                        v17 = var24_36;
                                        v18 = var23_34;
                                        v20 = var22_33;
                                        v22 = var21_32;
                                        v24 = var20_30;
                                        v26 = var19_28;
                                        v28 = var18_27;
                                        if (var9_14 /* !! */  != null) {
                                            v30 /* !! */  = var9_14 /* !! */ ;
                                        } else lbl-1000:
                                        // 2 sources

                                        {
                                            v30 /* !! */  = AppSettings.Companion.getDEFAULT().getEpisodeAdFrequency();
                                        }
                                        v31 = (Boolean)prefs.get(AppSettingsRepositoryImpl.access$getKEY_PERSONALIZED_ADS$cp());
                                        v32 = (Boolean)prefs.get(AppSettingsRepositoryImpl.access$getKEY_ADS_PRIVACY_CHOSEN$cp());
                                        v33 = (Long)prefs.get(AppSettingsRepositoryImpl.access$getKEY_LAST_LISTS_SYNC$cp());
                                        v34 = (Long)prefs.get(AppSettingsRepositoryImpl.access$getKEY_LAST_PROGRESS_SYNC$cp());
                                        v35 = (Boolean)prefs.get(AppSettingsRepositoryImpl.access$getKEY_UPLOADED_LOCAL_PROGRESS$cp());
                                        var8_9 = v35 != null ? v35.booleanValue() : AppSettings.Companion.getDEFAULT().getUploadedLocalProgress();
                                        var37_42 = v34 != null ? v34.longValue() : AppSettings.Companion.getDEFAULT().getLastProgressSyncTimestamp();
                                        var39_43 = v33 != null ? v33.longValue() : AppSettings.Companion.getDEFAULT().getLastListsSyncTimestamp();
                                        var9_15 = v32 != null ? v32.booleanValue() : AppSettings.Companion.getDEFAULT().getHasChosenAdsPrivacy();
                                        var10_13 = v31 != null ? v31.booleanValue() : AppSettings.Companion.getDEFAULT().getPersonalizedAdsEnabled();
                                        var11_19 /* !! */  = v30 /* !! */ ;
                                        var12_20 = v28;
                                        var13_21 = v26;
                                        var14_22 = v24;
                                        var15_23 = v22;
                                        var16_24 = v20;
                                        var17_26 = v18;
                                        var18_27 = v17;
                                        var19_29 = v15;
                                        var20_31 = v13;
                                        var21_32 = v12;
                                        var22_33 = v9;
                                        var23_35 = v7;
                                        var24_36 = v5;
                                        var25_38 = v3;
                                        var26_40 = v1;
                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                        $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u240);
                                        $continuation.label = 1;
                                        if (var7_7.emit((Object)new AppSettings(var26_40 != false, var25_38 != false, var24_36, var23_35 != false, var22_33 != false, var21_32, (String)var20_31, var19_29, var18_27 != 0, var17_26, var16_24 != false, var15_23 != 0, var14_22 != false, var13_21 != false, var12_20 != 0, var11_19 /* !! */ , var10_13 != false, var9_15 != false, var39_43, var37_42, var8_9 != false), (Continuation)$continuation) == var4_4) {
                                            return var4_4;
                                        }
                                        ** GOTO lbl169
                                    }
                                    case 1: {
                                        (FlowCollector)$continuation.L$3;
                                        $continuation.L$2;
                                        $continuation.L$1;
                                        var3_3.L$0;
                                        ResultKt.throwOnFailure((Object)var2_2);
lbl169:
                                        // 2 sources

                                        return Unit.INSTANCE;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        }, (Continuation)$continuation) == var4_4) {
                            return var4_4;
                        }
                        ** GOTO lbl29
                    }
                    case 1: {
                        (FlowCollector)$continuation.L$2;
                        $continuation.L$1;
                        (FlowCollector)var3_3.L$0;
                        ResultKt.throwOnFailure((Object)var2_2);
lbl29:
                        // 2 sources

                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        };
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object updateAutoPlay(boolean enabled, Continuation<? super Unit> $completion) {
        if (!($completion instanceof updateAutoPlay.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                boolean Z$0;
                /* synthetic */ Object result;
                private /* synthetic */ AppSettingsRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateAutoPlay(false, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.Z$0 = var1_1;
                $continuation.label = 1;
                if (PreferencesKt.edit(this.dataStore, (Function2)((Function2)new Function2<MutablePreferences, Continuation<? super Unit>, Object>(enabled != false, null){
                    private int label;
                    private /* synthetic */ Object L$0;
                    private /* synthetic */ boolean $enabled;
                    {
                        void var2_2;
                        void var1_1;
                        this.$enabled = var1_1;
                        super(2, (Continuation)var2_2);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        MutablePreferences mutablePreferences = (MutablePreferences)this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        AppSettingsRepositoryImpl.access$getCompanion$p();
                        mutablePreferences.set(com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$Companion.getKEY_AUTO_PLAY(), (Object)Boxing.boxBoolean((boolean)this.$enabled));
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var1_1;
                        updateAutoPlay.2 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.L$0 = var1_1;
                        return (Continuation)var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(MutablePreferences p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation) == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl21
            }
            case 1: {
                var3_3.Z$0;
                ResultKt.throwOnFailure((Object)var2_2);
lbl21:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object updateCountdown(boolean show, Integer durationSeconds, Continuation<? super Unit> $completion) {
        if (!($completion instanceof updateCountdown.1)) ** GOTO lbl-1000
        var4_4 = $completion;
        if ((var4_4.label & -2147483648) != 0) {
            var4_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                boolean Z$0;
                Object L$0;
                /* synthetic */ Object result;
                private /* synthetic */ AppSettingsRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateCountdown(false, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                $continuation.Z$0 = var1_1;
                $continuation.label = 1;
                if (PreferencesKt.edit(this.dataStore, (Function2)((Function2)new Function2<MutablePreferences, Continuation<? super Unit>, Object>(show != false, durationSeconds, null){
                    private int label;
                    private /* synthetic */ Object L$0;
                    private /* synthetic */ boolean $show;
                    private /* synthetic */ Integer $durationSeconds;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$show = var1_1;
                        this.$durationSeconds = var2_2;
                        super(2, (Continuation)var3_3);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        block0: {
                            void var1_2;
                            void prefs;
                            MutablePreferences mutablePreferences = (MutablePreferences)this.L$0;
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            ResultKt.throwOnFailure((Object)$result);
                            AppSettingsRepositoryImpl.access$getCompanion$p();
                            prefs.set(com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$Companion.getKEY_SHOW_COUNTDOWN(), (Object)Boxing.boxBoolean((boolean)this.$show));
                            Integer n = this.$durationSeconds;
                            if (n == null) break block0;
                            int it = ((Number)n).intValue();
                            AppSettingsRepositoryImpl.access$getCompanion$p();
                            mutablePreferences.set(com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$Companion.getKEY_COUNTDOWN_DURATION(), (Object)Boxing.boxInt((int)var1_2));
                        }
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var1_1;
                        updateCountdown.2 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.L$0 = var1_1;
                        return (Continuation)var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(MutablePreferences p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation) == var5_5) {
                    return var5_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                $continuation.Z$0;
                (Integer)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var3_3);
lbl24:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object updateBrightnessGesture(boolean enabled, Continuation<? super Unit> $completion) {
        if (!($completion instanceof updateBrightnessGesture.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                boolean Z$0;
                /* synthetic */ Object result;
                private /* synthetic */ AppSettingsRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateBrightnessGesture(false, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.Z$0 = var1_1;
                $continuation.label = 1;
                if (PreferencesKt.edit(this.dataStore, (Function2)((Function2)new Function2<MutablePreferences, Continuation<? super Unit>, Object>(enabled != false, null){
                    private int label;
                    private /* synthetic */ Object L$0;
                    private /* synthetic */ boolean $enabled;
                    {
                        void var2_2;
                        void var1_1;
                        this.$enabled = var1_1;
                        super(2, (Continuation)var2_2);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        MutablePreferences mutablePreferences = (MutablePreferences)this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        AppSettingsRepositoryImpl.access$getCompanion$p();
                        mutablePreferences.set(com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$Companion.getKEY_BRIGHTNESS_GESTURE(), (Object)Boxing.boxBoolean((boolean)this.$enabled));
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var1_1;
                        updateBrightnessGesture.2 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.L$0 = var1_1;
                        return (Continuation)var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(MutablePreferences p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation) == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl21
            }
            case 1: {
                var3_3.Z$0;
                ResultKt.throwOnFailure((Object)var2_2);
lbl21:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object updateVolumeGesture(boolean enabled, Continuation<? super Unit> $completion) {
        if (!($completion instanceof updateVolumeGesture.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                boolean Z$0;
                /* synthetic */ Object result;
                private /* synthetic */ AppSettingsRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateVolumeGesture(false, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.Z$0 = var1_1;
                $continuation.label = 1;
                if (PreferencesKt.edit(this.dataStore, (Function2)((Function2)new Function2<MutablePreferences, Continuation<? super Unit>, Object>(enabled != false, null){
                    private int label;
                    private /* synthetic */ Object L$0;
                    private /* synthetic */ boolean $enabled;
                    {
                        void var2_2;
                        void var1_1;
                        this.$enabled = var1_1;
                        super(2, (Continuation)var2_2);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        MutablePreferences mutablePreferences = (MutablePreferences)this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        AppSettingsRepositoryImpl.access$getCompanion$p();
                        mutablePreferences.set(com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$Companion.getKEY_VOLUME_GESTURE(), (Object)Boxing.boxBoolean((boolean)this.$enabled));
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var1_1;
                        updateVolumeGesture.2 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.L$0 = var1_1;
                        return (Continuation)var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(MutablePreferences p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation) == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl21
            }
            case 1: {
                var3_3.Z$0;
                ResultKt.throwOnFailure((Object)var2_2);
lbl21:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object updatePreferredServer(String server, Continuation<? super Unit> $completion) {
        if (!($completion instanceof updatePreferredServer.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                private /* synthetic */ AppSettingsRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updatePreferredServer(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (!ServerAccessPolicy.INSTANCE.isServerEnabled(server)) {
                    return Unit.INSTANCE;
                }
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.label = 1;
                if (PreferencesKt.edit(this.dataStore, (Function2)((Function2)new Function2<MutablePreferences, Continuation<? super Unit>, Object>(server, null){
                    private int label;
                    private /* synthetic */ Object L$0;
                    private /* synthetic */ String $server;
                    {
                        void var2_2;
                        void var1_1;
                        this.$server = var1_1;
                        super(2, (Continuation)var2_2);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        MutablePreferences mutablePreferences = (MutablePreferences)this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        AppSettingsRepositoryImpl.access$getCompanion$p();
                        mutablePreferences.set(com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$Companion.getKEY_PREFERRED_SERVER(), (Object)this.$server);
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var1_1;
                        updatePreferredServer.2 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.L$0 = var1_1;
                        return (Continuation)var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(MutablePreferences p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation) == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl23
            }
            case 1: {
                (String)var3_3.L$0;
                ResultKt.throwOnFailure((Object)var2_2);
lbl23:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object updatePreferredLanguage(String languageCode, Continuation<? super Unit> $completion) {
        if (!($completion instanceof updatePreferredLanguage.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                private /* synthetic */ AppSettingsRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updatePreferredLanguage(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (!AppSettings.Companion.getLANGUAGE_OPTIONS().contains(languageCode)) {
                    return Unit.INSTANCE;
                }
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.label = 1;
                if (PreferencesKt.edit(this.dataStore, (Function2)((Function2)new Function2<MutablePreferences, Continuation<? super Unit>, Object>(languageCode, null){
                    private int label;
                    private /* synthetic */ Object L$0;
                    private /* synthetic */ String $languageCode;
                    {
                        void var2_2;
                        void var1_1;
                        this.$languageCode = var1_1;
                        super(2, (Continuation)var2_2);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        MutablePreferences mutablePreferences = (MutablePreferences)this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        AppSettingsRepositoryImpl.access$getCompanion$p();
                        mutablePreferences.set(com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$Companion.getKEY_PREFERRED_LANGUAGE(), (Object)this.$languageCode);
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var1_1;
                        updatePreferredLanguage.2 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.L$0 = var1_1;
                        return (Continuation)var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(MutablePreferences p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation) == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl24
            }
            case 1: {
                (String)var3_3.L$0;
                ResultKt.throwOnFailure((Object)var2_2);
lbl24:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object getPreferredLanguageForAnime(int animeId, Continuation<? super String> $completion) {
        if (!($completion instanceof getPreferredLanguageForAnime.1)) ** GOTO lbl-1000
        var3_4 = $completion;
        if ((var3_4.label & -2147483648) != 0) {
            var3_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                int I$0;
                /* synthetic */ Object result;
                private /* synthetic */ AppSettingsRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getPreferredLanguageForAnime(0, (Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var4_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (animeId <= 0) {
                    return null;
                }
                $continuation.I$0 = animeId;
                $continuation.label = 1;
                v0 = FlowKt.first((Flow)this.dataStore.getData(), (Continuation)$continuation);
                if (v0 == var4_5) {
                    return var4_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                animeId = var3_4.I$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                v1 = var1_2 = (String)((Preferences)v0).get(PreferencesKeys.stringKey((String)("anime_preferred_lang_" + (int)var1_1)));
                if (v1 != null) {
                    var1_2 = v1;
                    it = v1;
                    if (AppSettings.Companion.getLANGUAGE_OPTIONS().contains(it) != false && ((CharSequence)var2_3).length() > 0 != false) {
                        return var1_2;
                    }
                    return null;
                }
                return null;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object setPreferredLanguageForAnime(int animeId, String languageCode, Continuation<? super Unit> $completion) {
        if (!($completion instanceof setPreferredLanguageForAnime.1)) ** GOTO lbl-1000
        var4_4 = $completion;
        if ((var4_4.label & -2147483648) != 0) {
            var4_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                int I$0;
                Object L$0;
                /* synthetic */ Object result;
                private /* synthetic */ AppSettingsRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.setPreferredLanguageForAnime(0, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (animeId <= 0) ** GOTO lbl15
                if (AppSettings.Companion.getLANGUAGE_OPTIONS().contains(languageCode) && !(((CharSequence)languageCode).length() == 0)) ** GOTO lbl16
lbl15:
                // 2 sources

                return Unit.INSTANCE;
lbl16:
                // 1 sources

                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                $continuation.I$0 = var1_1;
                $continuation.label = 1;
                if (PreferencesKt.edit(this.dataStore, (Function2)((Function2)new Function2<MutablePreferences, Continuation<? super Unit>, Object>(animeId, languageCode, null){
                    private int label;
                    private /* synthetic */ Object L$0;
                    private /* synthetic */ int $animeId;
                    private /* synthetic */ String $languageCode;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$animeId = var1_1;
                        this.$languageCode = var2_2;
                        super(2, (Continuation)var3_3);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        MutablePreferences mutablePreferences = (MutablePreferences)this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        mutablePreferences.set(PreferencesKeys.stringKey((String)("anime_preferred_lang_" + this.$animeId)), (Object)this.$languageCode);
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var1_1;
                        setPreferredLanguageForAnime.2 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.L$0 = var1_1;
                        return (Continuation)var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(MutablePreferences p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation) == var5_5) {
                    return var5_5;
                }
                ** GOTO lbl28
            }
            case 1: {
                $continuation.I$0;
                (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var3_3);
lbl28:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object updateTotalCacheSize(int sizeMb, Continuation<? super Unit> $completion) {
        if (!($completion instanceof updateTotalCacheSize.1)) ** GOTO lbl-1000
        var3_4 = $completion;
        if ((var3_4.label & -2147483648) != 0) {
            var3_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                int I$0;
                /* synthetic */ Object result;
                private /* synthetic */ AppSettingsRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateTotalCacheSize(0, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var4_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (!AppSettings.Companion.getCACHE_OPTIONS_MB().contains(Boxing.boxInt((int)sizeMb))) {
                    sizeMb = "Failed requirement.";
                    throw new IllegalArgumentException(sizeMb.toString());
                }
                $continuation.I$0 = var1_1;
                $continuation.label = 1;
                if (PreferencesKt.edit(this.dataStore, (Function2)((Function2)new Function2<MutablePreferences, Continuation<? super Unit>, Object>(sizeMb, null){
                    private int label;
                    private /* synthetic */ Object L$0;
                    private /* synthetic */ int $sizeMb;
                    {
                        void var2_2;
                        void var1_1;
                        this.$sizeMb = var1_1;
                        super(2, (Continuation)var2_2);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        MutablePreferences mutablePreferences = (MutablePreferences)this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        AppSettingsRepositoryImpl.access$getCompanion$p();
                        mutablePreferences.set(com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$Companion.getKEY_TOTAL_CACHE_SIZE(), (Object)Boxing.boxInt((int)this.$sizeMb));
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var1_1;
                        updateTotalCacheSize.2 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.L$0 = var1_1;
                        return (Continuation)var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(MutablePreferences p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation) == var4_5) {
                    return var4_5;
                }
                ** GOTO lbl25
            }
            case 1: {
                var3_4.I$0;
                ResultKt.throwOnFailure((Object)var2_3);
lbl25:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object updateDoH(boolean enabled, String provider, Continuation<? super Unit> $completion) {
        if (!($completion instanceof updateDoH.1)) ** GOTO lbl-1000
        var4_4 = $completion;
        if ((var4_4.label & -2147483648) != 0) {
            var4_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                boolean Z$0;
                Object L$0;
                /* synthetic */ Object result;
                private /* synthetic */ AppSettingsRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateDoH(false, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                $continuation.Z$0 = var1_1;
                $continuation.label = 1;
                if (PreferencesKt.edit(this.dataStore, (Function2)((Function2)new Function2<MutablePreferences, Continuation<? super Unit>, Object>(enabled != false, provider, null){
                    private int label;
                    private /* synthetic */ Object L$0;
                    private /* synthetic */ boolean $enabled;
                    private /* synthetic */ String $provider;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$enabled = var1_1;
                        this.$provider = var2_2;
                        super(2, (Continuation)var3_3);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        block0: {
                            void var1_1;
                            void prefs;
                            MutablePreferences mutablePreferences = (MutablePreferences)this.L$0;
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            ResultKt.throwOnFailure((Object)$result);
                            AppSettingsRepositoryImpl.access$getCompanion$p();
                            prefs.set(com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$Companion.getKEY_ENABLE_DOH(), (Object)Boxing.boxBoolean((boolean)this.$enabled));
                            String string2 = this.$provider;
                            if (string2 == null) break block0;
                            String it = string2;
                            AppSettingsRepositoryImpl.access$getCompanion$p();
                            mutablePreferences.set(com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$Companion.getKEY_DNS_PROVIDER(), (Object)var1_1);
                        }
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var1_1;
                        updateDoH.2 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.L$0 = var1_1;
                        return (Continuation)var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(MutablePreferences p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation) == var5_5) {
                    return var5_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                $continuation.Z$0;
                (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var3_3);
lbl24:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object updateChristmasEffects(boolean enabled, Boolean animatedSnow, Continuation<? super Unit> $completion) {
        if (!($completion instanceof updateChristmasEffects.1)) ** GOTO lbl-1000
        var4_4 = $completion;
        if ((var4_4.label & -2147483648) != 0) {
            var4_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                boolean Z$0;
                Object L$0;
                /* synthetic */ Object result;
                private /* synthetic */ AppSettingsRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateChristmasEffects(false, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                $continuation.Z$0 = var1_1;
                $continuation.label = 1;
                if (PreferencesKt.edit(this.dataStore, (Function2)((Function2)new Function2<MutablePreferences, Continuation<? super Unit>, Object>(enabled != false, animatedSnow, null){
                    private int label;
                    private /* synthetic */ Object L$0;
                    private /* synthetic */ boolean $enabled;
                    private /* synthetic */ Boolean $animatedSnow;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$enabled = var1_1;
                        this.$animatedSnow = var2_2;
                        super(2, (Continuation)var3_3);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        block0: {
                            void var1_2;
                            void prefs;
                            MutablePreferences mutablePreferences = (MutablePreferences)this.L$0;
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            ResultKt.throwOnFailure((Object)$result);
                            AppSettingsRepositoryImpl.access$getCompanion$p();
                            prefs.set(com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$Companion.getKEY_CHRISTMAS_EFFECTS(), (Object)Boxing.boxBoolean((boolean)this.$enabled));
                            Boolean bl = this.$animatedSnow;
                            if (bl == null) break block0;
                            boolean it = bl;
                            AppSettingsRepositoryImpl.access$getCompanion$p();
                            mutablePreferences.set(com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$Companion.getKEY_CHRISTMAS_SNOW_ANIMATED(), (Object)Boxing.boxBoolean((boolean)var1_2));
                        }
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var1_1;
                        updateChristmasEffects.2 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.L$0 = var1_1;
                        return (Continuation)var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(MutablePreferences p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation) == var5_5) {
                    return var5_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                $continuation.Z$0;
                (Boolean)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var3_3);
lbl24:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object updateShowBibleVerses(boolean show, Continuation<? super Unit> $completion) {
        if (!($completion instanceof updateShowBibleVerses.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                boolean Z$0;
                /* synthetic */ Object result;
                private /* synthetic */ AppSettingsRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateShowBibleVerses(false, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.Z$0 = var1_1;
                $continuation.label = 1;
                if (PreferencesKt.edit(this.dataStore, (Function2)((Function2)new Function2<MutablePreferences, Continuation<? super Unit>, Object>(show != false, null){
                    private int label;
                    private /* synthetic */ Object L$0;
                    private /* synthetic */ boolean $show;
                    {
                        void var2_2;
                        void var1_1;
                        this.$show = var1_1;
                        super(2, (Continuation)var2_2);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        MutablePreferences mutablePreferences = (MutablePreferences)this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        AppSettingsRepositoryImpl.access$getCompanion$p();
                        mutablePreferences.set(com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$Companion.getKEY_SHOW_BIBLE_VERSES(), (Object)Boxing.boxBoolean((boolean)this.$show));
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var1_1;
                        updateShowBibleVerses.2 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.L$0 = var1_1;
                        return (Continuation)var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(MutablePreferences p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation) == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl21
            }
            case 1: {
                var3_3.Z$0;
                ResultKt.throwOnFailure((Object)var2_2);
lbl21:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object getSeenChristmasGreetingKey(Continuation<? super String> $completion) {
        if (!($completion instanceof getSeenChristmasGreetingKey.1)) ** GOTO lbl-1000
        var2_2 = $completion;
        if ((var2_2.label & -2147483648) != 0) {
            var2_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                private /* synthetic */ AppSettingsRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getSeenChristmasGreetingKey((Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var3_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var2_2.label = 1;
                v0 = FlowKt.first((Flow)this.dataStore.getData(), (Continuation)var2_2);
                if (v0 == var3_3) {
                    return var3_3;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = var1_1;
lbl20:
                // 2 sources

                return ((Preferences)v0).get(AppSettingsRepositoryImpl.KEY_SEEN_CHRISTMAS_GREETING);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object setSeenChristmasGreetingKey(String key, Continuation<? super Unit> $completion) {
        if (!($completion instanceof setSeenChristmasGreetingKey.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                private /* synthetic */ AppSettingsRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.setSeenChristmasGreetingKey(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.label = 1;
                if (PreferencesKt.edit(this.dataStore, (Function2)((Function2)new Function2<MutablePreferences, Continuation<? super Unit>, Object>(key, null){
                    private int label;
                    private /* synthetic */ Object L$0;
                    private /* synthetic */ String $key;
                    {
                        void var2_2;
                        void var1_1;
                        this.$key = var1_1;
                        super(2, (Continuation)var2_2);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        MutablePreferences mutablePreferences = (MutablePreferences)this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        AppSettingsRepositoryImpl.access$getCompanion$p();
                        mutablePreferences.set(com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$Companion.getKEY_SEEN_CHRISTMAS_GREETING(), (Object)this.$key);
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var1_1;
                        setSeenChristmasGreetingKey.2 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.L$0 = var1_1;
                        return (Continuation)var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(MutablePreferences p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation) == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl21
            }
            case 1: {
                (String)var3_3.L$0;
                ResultKt.throwOnFailure((Object)var2_2);
lbl21:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object hasSeenChristmasGiftNotice(String key, Continuation<? super Boolean> $completion) {
        if (!($completion instanceof hasSeenChristmasGiftNotice.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                private /* synthetic */ AppSettingsRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.hasSeenChristmasGiftNotice(null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = key;
                $continuation.label = 1;
                v0 = FlowKt.first((Flow)this.dataStore.getData(), (Continuation)$continuation);
                if (v0 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                key = (String)var3_3.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = var2_2;
lbl22:
                // 2 sources

                if ((v1 = (Set)((Preferences)v0).get(AppSettingsRepositoryImpl.KEY_SEEN_CHRISTMAS_GIFT)) == null) {
                    v1 = SetsKt.emptySet();
                }
                return Boxing.boxBoolean((boolean)v1.contains(var1_1));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object markChristmasGiftNoticeSeen(String key, Continuation<? super Unit> $completion) {
        if (!($completion instanceof markChristmasGiftNoticeSeen.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                private /* synthetic */ AppSettingsRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.markChristmasGiftNoticeSeen(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.label = 1;
                if (PreferencesKt.edit(this.dataStore, (Function2)((Function2)new Function2<MutablePreferences, Continuation<? super Unit>, Object>(key, null){
                    private int label;
                    private /* synthetic */ Object L$0;
                    private /* synthetic */ String $key;
                    {
                        void var2_2;
                        void var1_1;
                        this.$key = var1_1;
                        super(2, (Continuation)var2_2);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void it;
                        void var1_1;
                        MutablePreferences mutablePreferences = (MutablePreferences)this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        AppSettingsRepositoryImpl.access$getCompanion$p();
                        Preferences.Key<Set<String>> key = com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$Companion.getKEY_SEEN_CHRISTMAS_GIFT();
                        AppSettingsRepositoryImpl.access$getCompanion$p();
                        Set set = (Set)mutablePreferences.get(com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$Companion.getKEY_SEEN_CHRISTMAS_GIFT());
                        if (set == null) {
                            set = SetsKt.emptySet();
                        }
                        it.set(key, (Object)SetsKt.plus((Set)set, (Object)this.$key));
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var1_1;
                        markChristmasGiftNoticeSeen.2 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.L$0 = var1_1;
                        return (Continuation)var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(MutablePreferences p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation) == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl21
            }
            case 1: {
                (String)var3_3.L$0;
                ResultKt.throwOnFailure((Object)var2_2);
lbl21:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object updateAdsEnabled(boolean enabled, Continuation<? super Unit> $completion) {
        if (!($completion instanceof updateAdsEnabled.1)) ** GOTO lbl-1000
        var3_4 = $completion;
        if ((var3_4.label & -2147483648) != 0) {
            var3_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, (Continuation<? super updateAdsEnabled.1>)var2_3){
                boolean Z$0;
                /* synthetic */ Object result;
                private /* synthetic */ AppSettingsRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateAdsEnabled(false, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var2_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.Z$0 = false;
                $continuation.label = 1;
                if (PreferencesKt.edit(this.dataStore, (Function2)((Function2)new Function2<MutablePreferences, Continuation<? super Unit>, Object>(false, null){
                    private int label;
                    private /* synthetic */ Object L$0;
                    private /* synthetic */ boolean $enabled;
                    {
                        void var2_2;
                        void var1_1;
                        this.$enabled = var1_1;
                        super(2, (Continuation)var2_2);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        MutablePreferences mutablePreferences = (MutablePreferences)this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        AppSettingsRepositoryImpl.access$getCompanion$p();
                        mutablePreferences.set(com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$Companion.getKEY_ADS_ENABLED(), (Object)Boxing.boxBoolean((boolean)this.$enabled));
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var1_1;
                        updateAdsEnabled.2 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.L$0 = var1_1;
                        return (Continuation)var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(MutablePreferences p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation) == var2_3) {
                    return var2_3;
                }
                ** GOTO lbl21
            }
            case 1: {
                var3_4.Z$0;
                ResultKt.throwOnFailure((Object)var1_2);
lbl21:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object updatePersonalizedAds(boolean enabled, Continuation<? super Unit> $completion) {
        if (!($completion instanceof updatePersonalizedAds.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                boolean Z$0;
                /* synthetic */ Object result;
                private /* synthetic */ AppSettingsRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updatePersonalizedAds(false, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.Z$0 = var1_1;
                $continuation.label = 1;
                if (PreferencesKt.edit(this.dataStore, (Function2)((Function2)new Function2<MutablePreferences, Continuation<? super Unit>, Object>(enabled != false, null){
                    private int label;
                    private /* synthetic */ Object L$0;
                    private /* synthetic */ boolean $enabled;
                    {
                        void var2_2;
                        void var1_1;
                        this.$enabled = var1_1;
                        super(2, (Continuation)var2_2);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void prefs;
                        void var1_1;
                        MutablePreferences mutablePreferences = (MutablePreferences)this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        AppSettingsRepositoryImpl.access$getCompanion$p();
                        prefs.set(com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$Companion.getKEY_PERSONALIZED_ADS(), (Object)Boxing.boxBoolean((boolean)this.$enabled));
                        AppSettingsRepositoryImpl.access$getCompanion$p();
                        mutablePreferences.set(com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$Companion.getKEY_ADS_PRIVACY_CHOSEN(), (Object)Boxing.boxBoolean((boolean)true));
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var1_1;
                        updatePersonalizedAds.2 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.L$0 = var1_1;
                        return (Continuation)var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(MutablePreferences p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation) == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl21
            }
            case 1: {
                var3_3.Z$0;
                ResultKt.throwOnFailure((Object)var2_2);
lbl21:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object updateEpisodeAdFrequency(EpisodeAdFrequency frequency, Continuation<? super Unit> $completion) {
        if (!($completion instanceof updateEpisodeAdFrequency.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                private /* synthetic */ AppSettingsRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateEpisodeAdFrequency(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.label = 1;
                if (PreferencesKt.edit(this.dataStore, (Function2)((Function2)new Function2<MutablePreferences, Continuation<? super Unit>, Object>(frequency, null){
                    private int label;
                    private /* synthetic */ Object L$0;
                    private /* synthetic */ EpisodeAdFrequency $frequency;
                    {
                        void var2_2;
                        void var1_1;
                        this.$frequency = var1_1;
                        super(2, (Continuation)var2_2);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        MutablePreferences mutablePreferences = (MutablePreferences)this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        AppSettingsRepositoryImpl.access$getCompanion$p();
                        mutablePreferences.set(com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$Companion.getKEY_EPISODE_AD_FREQUENCY(), (Object)this.$frequency.name());
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var1_1;
                        updateEpisodeAdFrequency.2 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.L$0 = var1_1;
                        return (Continuation)var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(MutablePreferences p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation) == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl21
            }
            case 1: {
                (EpisodeAdFrequency)var3_3.L$0;
                ResultKt.throwOnFailure((Object)var2_2);
lbl21:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object toggleShowAdNext(Continuation<? super Unit> $completion) {
        if (!($completion instanceof toggleShowAdNext.1)) ** GOTO lbl-1000
        var2_2 = $completion;
        if ((var2_2.label & -2147483648) != 0) {
            var2_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                private /* synthetic */ AppSettingsRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.toggleShowAdNext((Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var3_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var2_2.label = 1;
                if (PreferencesKt.edit(this.dataStore, (Function2)((Function2)new Function2<MutablePreferences, Continuation<? super Unit>, Object>(null){
                    private int label;
                    private /* synthetic */ Object L$0;
                    {
                        void var1_1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_2;
                        void prefs;
                        MutablePreferences mutablePreferences = (MutablePreferences)this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)$result);
                        AppSettingsRepositoryImpl.access$getCompanion$p();
                        Boolean bl = (Boolean)prefs.get(com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$Companion.getKEY_SHOW_AD_NEXT());
                        boolean current = bl != null ? bl : true;
                        AppSettingsRepositoryImpl.access$getCompanion$p();
                        mutablePreferences.set(com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$Companion.getKEY_SHOW_AD_NEXT(), (Object)Boxing.boxBoolean((var1_2 == false ? 1 : 0) != 0));
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var1_1;
                        toggleShowAdNext.2 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.L$0 = var1_1;
                        return (Continuation)var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(MutablePreferences p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)var2_2) == var3_3) {
                    return var3_3;
                }
                ** GOTO lbl18
            }
            case 1: {
                ResultKt.throwOnFailure((Object)var1_1);
lbl18:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object setShowAdNext(boolean value, Continuation<? super Unit> $completion) {
        if (!($completion instanceof setShowAdNext.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                boolean Z$0;
                /* synthetic */ Object result;
                private /* synthetic */ AppSettingsRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.setShowAdNext(false, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.Z$0 = var1_1;
                $continuation.label = 1;
                if (PreferencesKt.edit(this.dataStore, (Function2)((Function2)new Function2<MutablePreferences, Continuation<? super Unit>, Object>(value != false, null){
                    private int label;
                    private /* synthetic */ Object L$0;
                    private /* synthetic */ boolean $value;
                    {
                        void var2_2;
                        void var1_1;
                        this.$value = var1_1;
                        super(2, (Continuation)var2_2);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        MutablePreferences mutablePreferences = (MutablePreferences)this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        AppSettingsRepositoryImpl.access$getCompanion$p();
                        mutablePreferences.set(com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$Companion.getKEY_SHOW_AD_NEXT(), (Object)Boxing.boxBoolean((boolean)this.$value));
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var1_1;
                        setShowAdNext.2 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.L$0 = var1_1;
                        return (Continuation)var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(MutablePreferences p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation) == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl21
            }
            case 1: {
                var3_3.Z$0;
                ResultKt.throwOnFailure((Object)var2_2);
lbl21:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object getLastListsSyncTimestamp(Continuation<? super Long> $completion) {
        if (!($completion instanceof getLastListsSyncTimestamp.1)) ** GOTO lbl-1000
        var2_2 = $completion;
        if ((var2_2.label & -2147483648) != 0) {
            var2_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                private /* synthetic */ AppSettingsRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getLastListsSyncTimestamp((Continuation<? super Long>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var3_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var2_2.label = 1;
                v0 = FlowKt.first((Flow)this.dataStore.getData(), (Continuation)var2_2);
                if (v0 == var3_3) {
                    return var3_3;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = var1_1;
lbl20:
                // 2 sources

                var1_1 = (Preferences)v0;
                v1 = (Long)var1_1.get(AppSettingsRepositoryImpl.KEY_LAST_LISTS_SYNC);
                return Boxing.boxLong((long)(v1 != null ? v1 : 0L));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object setLastListsSyncTimestamp(long timestamp, Continuation<? super Unit> $completion) {
        if (!($completion instanceof setLastListsSyncTimestamp.1)) ** GOTO lbl-1000
        var2_4 = $completion;
        if ((var2_4.label & -2147483648) != 0) {
            var2_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, (Continuation<? super setLastListsSyncTimestamp.1>)var3_3){
                long J$0;
                /* synthetic */ Object result;
                private /* synthetic */ AppSettingsRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.setLastListsSyncTimestamp(0L, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var3_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.J$0 = 0L;
                $continuation.label = 1;
                if (PreferencesKt.edit(this.dataStore, (Function2)((Function2)new Function2<MutablePreferences, Continuation<? super Unit>, Object>(0L, null){
                    private int label;
                    private /* synthetic */ Object L$0;
                    private /* synthetic */ long $timestamp;
                    {
                        void var3_2;
                        void var1_1;
                        this.$timestamp = var1_1;
                        super(2, (Continuation)var3_2);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        MutablePreferences mutablePreferences = (MutablePreferences)this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        AppSettingsRepositoryImpl.access$getCompanion$p();
                        mutablePreferences.set(com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$Companion.getKEY_LAST_LISTS_SYNC(), (Object)Boxing.boxLong((long)this.$timestamp));
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var1_1;
                        setLastListsSyncTimestamp.2 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.L$0 = var1_1;
                        return (Continuation)var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(MutablePreferences p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation) == var3_3) {
                    return var3_3;
                }
                ** GOTO lbl21
            }
            case 1: {
                var2_4.J$0;
                ResultKt.throwOnFailure((Object)var1_2);
lbl21:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object getLastProgressSyncTimestamp(Continuation<? super Long> $completion) {
        if (!($completion instanceof getLastProgressSyncTimestamp.1)) ** GOTO lbl-1000
        var2_2 = $completion;
        if ((var2_2.label & -2147483648) != 0) {
            var2_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                private /* synthetic */ AppSettingsRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getLastProgressSyncTimestamp((Continuation<? super Long>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var3_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var2_2.label = 1;
                v0 = FlowKt.first((Flow)this.dataStore.getData(), (Continuation)var2_2);
                if (v0 == var3_3) {
                    return var3_3;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = var1_1;
lbl20:
                // 2 sources

                var1_1 = (Preferences)v0;
                v1 = (Long)var1_1.get(AppSettingsRepositoryImpl.KEY_LAST_PROGRESS_SYNC);
                return Boxing.boxLong((long)(v1 != null ? v1 : 0L));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object setLastProgressSyncTimestamp(long timestamp, Continuation<? super Unit> $completion) {
        if (!($completion instanceof setLastProgressSyncTimestamp.1)) ** GOTO lbl-1000
        var2_4 = $completion;
        if ((var2_4.label & -2147483648) != 0) {
            var2_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, (Continuation<? super setLastProgressSyncTimestamp.1>)var3_3){
                long J$0;
                /* synthetic */ Object result;
                private /* synthetic */ AppSettingsRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.setLastProgressSyncTimestamp(0L, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var3_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.J$0 = 0L;
                $continuation.label = 1;
                if (PreferencesKt.edit(this.dataStore, (Function2)((Function2)new Function2<MutablePreferences, Continuation<? super Unit>, Object>(0L, null){
                    private int label;
                    private /* synthetic */ Object L$0;
                    private /* synthetic */ long $timestamp;
                    {
                        void var3_2;
                        void var1_1;
                        this.$timestamp = var1_1;
                        super(2, (Continuation)var3_2);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        MutablePreferences mutablePreferences = (MutablePreferences)this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        AppSettingsRepositoryImpl.access$getCompanion$p();
                        mutablePreferences.set(com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$Companion.getKEY_LAST_PROGRESS_SYNC(), (Object)Boxing.boxLong((long)this.$timestamp));
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var1_1;
                        setLastProgressSyncTimestamp.2 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.L$0 = var1_1;
                        return (Continuation)var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(MutablePreferences p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation) == var3_3) {
                    return var3_3;
                }
                ** GOTO lbl21
            }
            case 1: {
                var2_4.J$0;
                ResultKt.throwOnFailure((Object)var1_2);
lbl21:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object hasUploadedLocalProgress(Continuation<? super Boolean> $completion) {
        if (!($completion instanceof hasUploadedLocalProgress.1)) ** GOTO lbl-1000
        var2_2 = $completion;
        if ((var2_2.label & -2147483648) != 0) {
            var2_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                private /* synthetic */ AppSettingsRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.hasUploadedLocalProgress((Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var3_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var2_2.label = 1;
                v0 = FlowKt.first((Flow)this.dataStore.getData(), (Continuation)var2_2);
                if (v0 == var3_3) {
                    return var3_3;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = var1_1;
lbl20:
                // 2 sources

                var1_1 = (Preferences)v0;
                v1 = (Boolean)var1_1.get(AppSettingsRepositoryImpl.KEY_UPLOADED_LOCAL_PROGRESS);
                return Boxing.boxBoolean((boolean)(v1 != null ? v1 : false));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object setUploadedLocalProgress(Continuation<? super Unit> $completion) {
        if (!($completion instanceof setUploadedLocalProgress.1)) ** GOTO lbl-1000
        var2_2 = $completion;
        if ((var2_2.label & -2147483648) != 0) {
            var2_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                private /* synthetic */ AppSettingsRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.setUploadedLocalProgress((Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var3_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var2_2.label = 1;
                if (PreferencesKt.edit(this.dataStore, (Function2)((Function2)new Function2<MutablePreferences, Continuation<? super Unit>, Object>(null){
                    private int label;
                    private /* synthetic */ Object L$0;
                    {
                        void var1_1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        MutablePreferences mutablePreferences = (MutablePreferences)this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        AppSettingsRepositoryImpl.access$getCompanion$p();
                        mutablePreferences.set(com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$Companion.getKEY_UPLOADED_LOCAL_PROGRESS(), (Object)Boxing.boxBoolean((boolean)true));
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var1_1;
                        setUploadedLocalProgress.2 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.L$0 = var1_1;
                        return (Continuation)var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(MutablePreferences p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)var2_2) == var3_3) {
                    return var3_3;
                }
                ** GOTO lbl18
            }
            case 1: {
                ResultKt.throwOnFailure((Object)var1_1);
lbl18:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object getAccountChangesCursor(int userId, Continuation<? super String> $completion) {
        if (!($completion instanceof getAccountChangesCursor.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                int I$0;
                /* synthetic */ Object result;
                private /* synthetic */ AppSettingsRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getAccountChangesCursor(0, (Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.I$0 = userId;
                $continuation.label = 1;
                v0 = FlowKt.first((Flow)this.dataStore.getData(), (Continuation)$continuation);
                if (v0 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                userId = var3_3.I$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = var2_2;
lbl22:
                // 2 sources

                return ((Preferences)v0).get(PreferencesKeys.stringKey((String)("account_changes_cursor_v1_" + (int)var1_1)));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object setAccountChangesCursor(int userId, String cursor, Continuation<? super Unit> $completion) {
        if (!($completion instanceof setAccountChangesCursor.1)) ** GOTO lbl-1000
        var4_4 = $completion;
        if ((var4_4.label & -2147483648) != 0) {
            var4_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                int I$0;
                Object L$0;
                /* synthetic */ Object result;
                private /* synthetic */ AppSettingsRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.setAccountChangesCursor(0, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                $continuation.I$0 = var1_1;
                $continuation.label = 1;
                if (PreferencesKt.edit(this.dataStore, (Function2)((Function2)new Function2<MutablePreferences, Continuation<? super Unit>, Object>(userId, cursor, null){
                    private int label;
                    private /* synthetic */ Object L$0;
                    private /* synthetic */ int $userId;
                    private /* synthetic */ String $cursor;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$userId = var1_1;
                        this.$cursor = var2_2;
                        super(2, (Continuation)var3_3);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        MutablePreferences mutablePreferences = (MutablePreferences)this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        mutablePreferences.set(PreferencesKeys.stringKey((String)("account_changes_cursor_v1_" + this.$userId)), (Object)this.$cursor);
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var1_1;
                        setAccountChangesCursor.2 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.L$0 = var1_1;
                        return (Continuation)var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(MutablePreferences p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation) == var5_5) {
                    return var5_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                $continuation.I$0;
                (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var3_3);
lbl24:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object clearAccountChangesCursor(int userId, Continuation<? super Unit> $completion) {
        if (!($completion instanceof clearAccountChangesCursor.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                int I$0;
                /* synthetic */ Object result;
                private /* synthetic */ AppSettingsRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.clearAccountChangesCursor(0, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.I$0 = var1_1;
                $continuation.label = 1;
                if (PreferencesKt.edit(this.dataStore, (Function2)((Function2)new Function2<MutablePreferences, Continuation<? super Unit>, Object>(userId, null){
                    private int label;
                    private /* synthetic */ Object L$0;
                    private /* synthetic */ int $userId;
                    {
                        void var2_2;
                        void var1_1;
                        this.$userId = var1_1;
                        super(2, (Continuation)var2_2);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        MutablePreferences mutablePreferences = (MutablePreferences)this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        mutablePreferences.remove(PreferencesKeys.stringKey((String)("account_changes_cursor_v1_" + this.$userId)));
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var1_1;
                        clearAccountChangesCursor.2 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.L$0 = var1_1;
                        return (Continuation)var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(MutablePreferences p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation) == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl21
            }
            case 1: {
                var3_3.I$0;
                ResultKt.throwOnFailure((Object)var2_2);
lbl21:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object getPendingWatchProgress(int userId, Continuation<? super String> $completion) {
        if (!($completion instanceof getPendingWatchProgress.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                int I$0;
                /* synthetic */ Object result;
                private /* synthetic */ AppSettingsRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getPendingWatchProgress(0, (Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.I$0 = userId;
                $continuation.label = 1;
                v0 = FlowKt.first((Flow)this.dataStore.getData(), (Continuation)$continuation);
                if (v0 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                userId = var3_3.I$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = var2_2;
lbl22:
                // 2 sources

                return ((Preferences)v0).get(PreferencesKeys.stringKey((String)("pending_watch_progress_" + (int)var1_1)));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object setPendingWatchProgress(int userId, String json, Continuation<? super Unit> $completion) {
        if (!($completion instanceof setPendingWatchProgress.1)) ** GOTO lbl-1000
        var4_4 = $completion;
        if ((var4_4.label & -2147483648) != 0) {
            var4_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                int I$0;
                Object L$0;
                /* synthetic */ Object result;
                private /* synthetic */ AppSettingsRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.setPendingWatchProgress(0, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                $continuation.I$0 = var1_1;
                $continuation.label = 1;
                if (PreferencesKt.edit(this.dataStore, (Function2)((Function2)new Function2<MutablePreferences, Continuation<? super Unit>, Object>(userId, json, null){
                    private int label;
                    private /* synthetic */ Object L$0;
                    private /* synthetic */ int $userId;
                    private /* synthetic */ String $json;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$userId = var1_1;
                        this.$json = var2_2;
                        super(2, (Continuation)var3_3);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        MutablePreferences mutablePreferences = (MutablePreferences)this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)$result);
                        Preferences.Key key = PreferencesKeys.stringKey((String)("pending_watch_progress_" + this.$userId));
                        if (this.$json == null) {
                            void prefs;
                            prefs.remove(key);
                        } else {
                            void var1_1;
                            mutablePreferences.set((Preferences.Key)var1_1, (Object)this.$json);
                        }
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var1_1;
                        setPendingWatchProgress.2 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.L$0 = var1_1;
                        return (Continuation)var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(MutablePreferences p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation) == var5_5) {
                    return var5_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                $continuation.I$0;
                (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var3_3);
lbl24:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object isFirstLaunch(Continuation<? super Boolean> $completion) {
        if (!($completion instanceof isFirstLaunch.1)) ** GOTO lbl-1000
        var2_2 = $completion;
        if ((var2_2.label & -2147483648) != 0) {
            var2_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                private /* synthetic */ AppSettingsRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.isFirstLaunch((Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var3_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var2_2.label = 1;
                v0 = FlowKt.first((Flow)this.dataStore.getData(), (Continuation)var2_2);
                if (v0 == var3_3) {
                    return var3_3;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = var1_1;
lbl20:
                // 2 sources

                var1_1 = (Preferences)v0;
                v1 = (Boolean)var1_1.get(AppSettingsRepositoryImpl.KEY_FIRST_LAUNCH);
                return Boxing.boxBoolean((boolean)(v1 != null ? v1 : true));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object setFirstLaunchDone(Continuation<? super Unit> $completion) {
        if (!($completion instanceof setFirstLaunchDone.1)) ** GOTO lbl-1000
        var2_2 = $completion;
        if ((var2_2.label & -2147483648) != 0) {
            var2_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                private /* synthetic */ AppSettingsRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.setFirstLaunchDone((Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var3_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var2_2.label = 1;
                if (PreferencesKt.edit(this.dataStore, (Function2)((Function2)new Function2<MutablePreferences, Continuation<? super Unit>, Object>(null){
                    private int label;
                    private /* synthetic */ Object L$0;
                    {
                        void var1_1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        MutablePreferences mutablePreferences = (MutablePreferences)this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        AppSettingsRepositoryImpl.access$getCompanion$p();
                        mutablePreferences.set(com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$Companion.getKEY_FIRST_LAUNCH(), (Object)Boxing.boxBoolean((boolean)false));
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var1_1;
                        setFirstLaunchDone.2 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.L$0 = var1_1;
                        return (Continuation)var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(MutablePreferences p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)var2_2) == var3_3) {
                    return var3_3;
                }
                ** GOTO lbl18
            }
            case 1: {
                ResultKt.throwOnFailure((Object)var1_1);
lbl18:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object hasCompletedInitialSync(Continuation<? super Boolean> $completion) {
        if (!($completion instanceof hasCompletedInitialSync.1)) ** GOTO lbl-1000
        var2_2 = $completion;
        if ((var2_2.label & -2147483648) != 0) {
            var2_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                private /* synthetic */ AppSettingsRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.hasCompletedInitialSync((Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var3_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var2_2.label = 1;
                v0 = FlowKt.first((Flow)this.dataStore.getData(), (Continuation)var2_2);
                if (v0 == var3_3) {
                    return var3_3;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = var1_1;
lbl20:
                // 2 sources

                var1_1 = (Preferences)v0;
                v1 = (Boolean)var1_1.get(AppSettingsRepositoryImpl.KEY_INITIAL_SYNC_DONE);
                return Boxing.boxBoolean((boolean)(v1 != null ? v1 : false));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object setInitialSyncDone(Continuation<? super Unit> $completion) {
        if (!($completion instanceof setInitialSyncDone.1)) ** GOTO lbl-1000
        var2_2 = $completion;
        if ((var2_2.label & -2147483648) != 0) {
            var2_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                private /* synthetic */ AppSettingsRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.setInitialSyncDone((Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var3_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var2_2.label = 1;
                if (PreferencesKt.edit(this.dataStore, (Function2)((Function2)new Function2<MutablePreferences, Continuation<? super Unit>, Object>(null){
                    private int label;
                    private /* synthetic */ Object L$0;
                    {
                        void var1_1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        MutablePreferences mutablePreferences = (MutablePreferences)this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        AppSettingsRepositoryImpl.access$getCompanion$p();
                        mutablePreferences.set(com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$Companion.getKEY_INITIAL_SYNC_DONE(), (Object)Boxing.boxBoolean((boolean)true));
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var1_1;
                        setInitialSyncDone.2 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.L$0 = var1_1;
                        return (Continuation)var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(MutablePreferences p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)var2_2) == var3_3) {
                    return var3_3;
                }
                ** GOTO lbl18
            }
            case 1: {
                ResultKt.throwOnFailure((Object)var1_1);
lbl18:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object hasCompletedReverseSync(int userId, Continuation<? super Boolean> $completion) {
        if (!($completion instanceof hasCompletedReverseSync.1)) ** GOTO lbl-1000
        var3_4 = $completion;
        if ((var3_4.label & -2147483648) != 0) {
            var3_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                int I$0;
                /* synthetic */ Object result;
                private /* synthetic */ AppSettingsRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.hasCompletedReverseSync(0, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var4_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.I$0 = userId;
                $continuation.label = 1;
                v0 = FlowKt.first((Flow)this.dataStore.getData(), (Continuation)$continuation);
                if (v0 == var4_5) {
                    return var4_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                userId = var3_4.I$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                prefs = (Preferences)v0;
                key = PreferencesKeys.booleanKey((String)("reverse_sync_v15_" + userId));
                v1 = (Boolean)var2_3.get((Preferences.Key)var1_2);
                return Boxing.boxBoolean((boolean)(v1 != null ? v1 : false));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object setCompletedReverseSync(int userId, Continuation<? super Unit> $completion) {
        if (!($completion instanceof setCompletedReverseSync.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                int I$0;
                Object L$0;
                /* synthetic */ Object result;
                private /* synthetic */ AppSettingsRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.setCompletedReverseSync(0, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                key = PreferencesKeys.booleanKey((String)("reverse_sync_v15_" + userId));
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                $continuation.I$0 = var1_1;
                $continuation.label = 1;
                if (PreferencesKt.edit(this.dataStore, (Function2)((Function2)new Function2<MutablePreferences, Continuation<? super Unit>, Object>((Preferences.Key<Boolean>)key, null){
                    private int label;
                    private /* synthetic */ Object L$0;
                    private /* synthetic */ Preferences.Key<Boolean> $key;
                    {
                        void var2_2;
                        void var1_1;
                        this.$key = var1_1;
                        super(2, (Continuation)var2_2);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        MutablePreferences mutablePreferences = (MutablePreferences)this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        mutablePreferences.set(this.$key, (Object)Boxing.boxBoolean((boolean)true));
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var1_1;
                        setCompletedReverseSync.2 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.L$0 = var1_1;
                        return (Continuation)var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(MutablePreferences p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation) == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl25
            }
            case 1: {
                $continuation.I$0;
                (Preferences.Key)var3_3.L$0;
                ResultKt.throwOnFailure((Object)var2_2);
lbl25:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object resetReverseSync(int userId, Continuation<? super Unit> $completion) {
        if (!($completion instanceof resetReverseSync.1)) ** GOTO lbl-1000
        var3_4 = $completion;
        if ((var3_4.label & -2147483648) != 0) {
            var3_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, (Continuation<? super resetReverseSync.1>)var2_3){
                int I$0;
                Object L$0;
                /* synthetic */ Object result;
                private /* synthetic */ AppSettingsRepositoryImpl this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.resetReverseSync(0, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var2_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                key = PreferencesKeys.booleanKey((String)("reverse_sync_v15_" + 0));
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_2);
                $continuation.I$0 = 0;
                $continuation.label = 1;
                if (PreferencesKt.edit(this.dataStore, (Function2)((Function2)new Function2<MutablePreferences, Continuation<? super Unit>, Object>((Preferences.Key<Boolean>)key, null){
                    private int label;
                    private /* synthetic */ Object L$0;
                    private /* synthetic */ Preferences.Key<Boolean> $key;
                    {
                        void var2_2;
                        void var1_1;
                        this.$key = var1_1;
                        super(2, (Continuation)var2_2);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        MutablePreferences mutablePreferences = (MutablePreferences)this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        mutablePreferences.remove(this.$key);
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var1_1;
                        resetReverseSync.2 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.L$0 = var1_1;
                        return (Continuation)var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(MutablePreferences p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation) == var2_3) {
                    return var2_3;
                }
                ** GOTO lbl25
            }
            case 1: {
                $continuation.I$0;
                (Preferences.Key)var3_4.L$0;
                ResultKt.throwOnFailure((Object)var1_2);
lbl25:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Companion access$getCompanion$p() {
        return Companion;
    }

    static {
        KEY_AUTO_PLAY = PreferencesKeys.booleanKey((String)"auto_play_next");
        KEY_SHOW_COUNTDOWN = PreferencesKeys.booleanKey((String)"show_countdown");
        KEY_COUNTDOWN_DURATION = PreferencesKeys.intKey((String)"countdown_duration");
        KEY_BRIGHTNESS_GESTURE = PreferencesKeys.booleanKey((String)"brightness_gesture_enabled");
        KEY_VOLUME_GESTURE = PreferencesKeys.booleanKey((String)"volume_gesture_enabled");
        KEY_PREFERRED_SERVER = PreferencesKeys.stringKey((String)"preferred_server");
        KEY_PREFERRED_LANGUAGE = PreferencesKeys.stringKey((String)"preferred_language");
        KEY_TOTAL_CACHE_SIZE = PreferencesKeys.intKey((String)"total_cache_size_mb");
        KEY_ENABLE_DOH = PreferencesKeys.booleanKey((String)"enable_doh");
        KEY_DNS_PROVIDER = PreferencesKeys.stringKey((String)"dns_provider");
        KEY_CHRISTMAS_EFFECTS = PreferencesKeys.booleanKey((String)"christmas_effects_enabled");
        KEY_CHRISTMAS_SNOW_ANIMATED = PreferencesKeys.booleanKey((String)"christmas_snow_animated");
        KEY_SHOW_BIBLE_VERSES = PreferencesKeys.booleanKey((String)"show_bible_verses");
        KEY_SEEN_CHRISTMAS_GREETING = PreferencesKeys.stringKey((String)"seen_christmas_greeting_key");
        KEY_SEEN_CHRISTMAS_GIFT = PreferencesKeys.stringSetKey((String)"seen_christmas_gift");
        KEY_ADS_ENABLED = PreferencesKeys.booleanKey((String)"ads_enabled");
        KEY_SHOW_AD_NEXT = PreferencesKeys.booleanKey((String)"show_ad_next");
        KEY_EPISODE_AD_FREQUENCY = PreferencesKeys.stringKey((String)"episode_ad_frequency");
        KEY_PERSONALIZED_ADS = PreferencesKeys.booleanKey((String)"personalized_ads_enabled");
        KEY_ADS_PRIVACY_CHOSEN = PreferencesKeys.booleanKey((String)"ads_privacy_chosen");
        KEY_LAST_LISTS_SYNC = PreferencesKeys.longKey((String)"last_lists_sync");
        KEY_LAST_PROGRESS_SYNC = PreferencesKeys.longKey((String)"last_progress_sync");
        KEY_UPLOADED_LOCAL_PROGRESS = PreferencesKeys.booleanKey((String)"uploaded_local_progress");
        KEY_FIRST_LAUNCH = PreferencesKeys.booleanKey((String)"first_launch");
        KEY_INITIAL_SYNC_DONE = PreferencesKeys.booleanKey((String)"initial_sync_done");
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\"\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\n\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\bR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\bR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\bR\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\bR\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\bR\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00130\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\bR\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\bR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\bR\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\bR\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00130\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\bR\u001d\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130&0\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010\bR\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010\bR\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010\bR\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00130\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010\bR\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u0010\bR\u0017\u00100\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u0010\bR\u0017\u00102\u001a\b\u0012\u0004\u0012\u0002030\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b4\u0010\bR\u0017\u00105\u001a\b\u0012\u0004\u0012\u0002030\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b6\u0010\bR\u0017\u00107\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b8\u0010\bR\u0017\u00109\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b:\u0010\bR\u0017\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b<\u0010\b\u00a8\u0006="}, d2={"Lcom/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$Companion;", "", "<init>", "()V", "KEY_AUTO_PLAY", "Landroidx/datastore/preferences/core/Preferences$Key;", "", "getKEY_AUTO_PLAY", "()Landroidx/datastore/preferences/core/Preferences$Key;", "KEY_SHOW_COUNTDOWN", "getKEY_SHOW_COUNTDOWN", "KEY_COUNTDOWN_DURATION", "", "getKEY_COUNTDOWN_DURATION", "KEY_BRIGHTNESS_GESTURE", "getKEY_BRIGHTNESS_GESTURE", "KEY_VOLUME_GESTURE", "getKEY_VOLUME_GESTURE", "KEY_PREFERRED_SERVER", "", "getKEY_PREFERRED_SERVER", "KEY_PREFERRED_LANGUAGE", "getKEY_PREFERRED_LANGUAGE", "KEY_TOTAL_CACHE_SIZE", "getKEY_TOTAL_CACHE_SIZE", "KEY_ENABLE_DOH", "getKEY_ENABLE_DOH", "KEY_DNS_PROVIDER", "getKEY_DNS_PROVIDER", "KEY_CHRISTMAS_EFFECTS", "getKEY_CHRISTMAS_EFFECTS", "KEY_CHRISTMAS_SNOW_ANIMATED", "getKEY_CHRISTMAS_SNOW_ANIMATED", "KEY_SHOW_BIBLE_VERSES", "getKEY_SHOW_BIBLE_VERSES", "KEY_SEEN_CHRISTMAS_GREETING", "getKEY_SEEN_CHRISTMAS_GREETING", "KEY_SEEN_CHRISTMAS_GIFT", "", "getKEY_SEEN_CHRISTMAS_GIFT", "KEY_ADS_ENABLED", "getKEY_ADS_ENABLED", "KEY_SHOW_AD_NEXT", "getKEY_SHOW_AD_NEXT", "KEY_EPISODE_AD_FREQUENCY", "getKEY_EPISODE_AD_FREQUENCY", "KEY_PERSONALIZED_ADS", "getKEY_PERSONALIZED_ADS", "KEY_ADS_PRIVACY_CHOSEN", "getKEY_ADS_PRIVACY_CHOSEN", "KEY_LAST_LISTS_SYNC", "", "getKEY_LAST_LISTS_SYNC", "KEY_LAST_PROGRESS_SYNC", "getKEY_LAST_PROGRESS_SYNC", "KEY_UPLOADED_LOCAL_PROGRESS", "getKEY_UPLOADED_LOCAL_PROGRESS", "KEY_FIRST_LAUNCH", "getKEY_FIRST_LAUNCH", "KEY_INITIAL_SYNC_DONE", "getKEY_INITIAL_SYNC_DONE", "KawaiiAnimesKMP:composeApp"})
    private static final class Companion {
        private Companion() {
        }

        public static Preferences.Key<Boolean> getKEY_AUTO_PLAY() {
            return KEY_AUTO_PLAY;
        }

        public static Preferences.Key<Boolean> getKEY_SHOW_COUNTDOWN() {
            return KEY_SHOW_COUNTDOWN;
        }

        public static Preferences.Key<Integer> getKEY_COUNTDOWN_DURATION() {
            return KEY_COUNTDOWN_DURATION;
        }

        public static Preferences.Key<Boolean> getKEY_BRIGHTNESS_GESTURE() {
            return KEY_BRIGHTNESS_GESTURE;
        }

        public static Preferences.Key<Boolean> getKEY_VOLUME_GESTURE() {
            return KEY_VOLUME_GESTURE;
        }

        public static Preferences.Key<String> getKEY_PREFERRED_SERVER() {
            return KEY_PREFERRED_SERVER;
        }

        public static Preferences.Key<String> getKEY_PREFERRED_LANGUAGE() {
            return KEY_PREFERRED_LANGUAGE;
        }

        public static Preferences.Key<Integer> getKEY_TOTAL_CACHE_SIZE() {
            return KEY_TOTAL_CACHE_SIZE;
        }

        public static Preferences.Key<Boolean> getKEY_ENABLE_DOH() {
            return KEY_ENABLE_DOH;
        }

        public static Preferences.Key<String> getKEY_DNS_PROVIDER() {
            return KEY_DNS_PROVIDER;
        }

        public static Preferences.Key<Boolean> getKEY_CHRISTMAS_EFFECTS() {
            return KEY_CHRISTMAS_EFFECTS;
        }

        public static Preferences.Key<Boolean> getKEY_CHRISTMAS_SNOW_ANIMATED() {
            return KEY_CHRISTMAS_SNOW_ANIMATED;
        }

        public static Preferences.Key<Boolean> getKEY_SHOW_BIBLE_VERSES() {
            return KEY_SHOW_BIBLE_VERSES;
        }

        public static Preferences.Key<String> getKEY_SEEN_CHRISTMAS_GREETING() {
            return KEY_SEEN_CHRISTMAS_GREETING;
        }

        public static Preferences.Key<Set<String>> getKEY_SEEN_CHRISTMAS_GIFT() {
            return KEY_SEEN_CHRISTMAS_GIFT;
        }

        public static Preferences.Key<Boolean> getKEY_ADS_ENABLED() {
            return KEY_ADS_ENABLED;
        }

        public static Preferences.Key<Boolean> getKEY_SHOW_AD_NEXT() {
            return KEY_SHOW_AD_NEXT;
        }

        public static Preferences.Key<String> getKEY_EPISODE_AD_FREQUENCY() {
            return KEY_EPISODE_AD_FREQUENCY;
        }

        public static Preferences.Key<Boolean> getKEY_PERSONALIZED_ADS() {
            return KEY_PERSONALIZED_ADS;
        }

        public static Preferences.Key<Boolean> getKEY_ADS_PRIVACY_CHOSEN() {
            return KEY_ADS_PRIVACY_CHOSEN;
        }

        public static Preferences.Key<Long> getKEY_LAST_LISTS_SYNC() {
            return KEY_LAST_LISTS_SYNC;
        }

        public static Preferences.Key<Long> getKEY_LAST_PROGRESS_SYNC() {
            return KEY_LAST_PROGRESS_SYNC;
        }

        public static Preferences.Key<Boolean> getKEY_UPLOADED_LOCAL_PROGRESS() {
            return KEY_UPLOADED_LOCAL_PROGRESS;
        }

        public static Preferences.Key<Boolean> getKEY_FIRST_LAUNCH() {
            return KEY_FIRST_LAUNCH;
        }

        public static Preferences.Key<Boolean> getKEY_INITIAL_SYNC_DONE() {
            return KEY_INITIAL_SYNC_DONE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

