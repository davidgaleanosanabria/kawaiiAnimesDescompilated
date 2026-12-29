package com.darkdeveloper.kawaiianimes.data.repository;

import androidx.datastore.preferences.core.Preferences;
import com.darkdeveloper.kawaiianimes.domain.model.AppSettings;
import com.darkdeveloper.kawaiianimes.domain.model.EpisodeAdFrequency;
import com.darkdeveloper.kawaiianimes.domain.model.ServerAccessPolicy;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: SafeCollector.common.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$observeSettings$$inlined$map$1.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@¢\u0006\u0002\u0010\u0006¨\u0006\u0007¸\u0006\t"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$$inlined$unsafeFlow$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1"})
@SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,111:1\n46#2,4:112\n*E\n"})
public final class AppSettingsRepositoryImpl$observeSettings$$inlined$map$1 implements Flow<AppSettings> {
    private /* synthetic */ Flow $this_unsafeTransform$inlined;

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$observeSettings$$inlined$map$1$1, reason: invalid class name */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$observeSettings$$inlined$map$1$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
    @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {112}, nl = {115}, i = {0, 0, 0}, s = {"L$0", "L$1", "L$2"}, n = {"collector", "$completion", "$this$unsafeTransform_u24lambda_u240"}, m = "collect", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$observeSettings$$inlined$map$1", v = 2)
    public static final class AnonymousClass1 extends ContinuationImpl {
        /* synthetic */ Object result;
        int label;
        Object L$0;
        Object L$1;
        Object L$2;

        public AnonymousClass1(Continuation $completion) {
            super($completion);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AppSettingsRepositoryImpl$observeSettings$$inlined$map$1.this.collect(null, (Continuation) this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    public final Object collect(FlowCollector collector, Continuation $completion) {
        AnonymousClass1 anonymousClass1;
        if ($completion instanceof AnonymousClass1) {
            AnonymousClass1 anonymousClass2 = (AnonymousClass1) $completion;
            anonymousClass1 = anonymousClass2;
            if ((anonymousClass2.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1($completion);
            }
        } else {
            anonymousClass1 = new AnonymousClass1($completion);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Flow flow = this.$this_unsafeTransform$inlined;
                AnonymousClass2 anonymousClass3 = new AnonymousClass2(collector);
                AnonymousClass1 anonymousClass4 = anonymousClass1;
                anonymousClass4.L$0 = SpillingKt.nullOutSpilledVariable(collector);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(collector);
                anonymousClass1.label = 1;
                if (flow.collect(anonymousClass3, anonymousClass4) == coroutine_suspended) {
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

    public AppSettingsRepositoryImpl$observeSettings$$inlined$map$1(Flow flow) {
        this.$this_unsafeTransform$inlined = flow;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$observeSettings$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: Emitters.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$observeSettings$$inlined$map$1$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
    @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 AppSettingsRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,216:1\n50#2:217\n69#3,13:218\n82#3,14:232\n97#3,9:248\n1#4:231\n296#5,2:246\n*S KotlinDebug\n*F\n+ 1 AppSettingsRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl\n*L\n95#1:246,2\n*E\n"})
    public static final class AnonymousClass2<T> implements FlowCollector {
        private /* synthetic */ FlowCollector $this_unsafeFlow;

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$observeSettings$$inlined$map$1$2$1, reason: invalid class name */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AppSettingsRepositoryImpl$observeSettings$$inlined$map$1$2$1.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
        @DebugMetadata(f = "AppSettingsRepositoryImpl.kt", l = {217}, nl = {47}, i = {0, 0, 0, 0}, s = {"L$0", "L$1", "L$2", "L$3"}, n = {"value", "$completion", "value", "$this$map_u24lambda_u240"}, m = "emit", c = "com.darkdeveloper.kawaiianimes.data.repository.AppSettingsRepositoryImpl$observeSettings$$inlined$map$1$2", v = 2)
        public static final class AnonymousClass1 extends ContinuationImpl {
            Object L$0;
            /* synthetic */ Object result;
            int label;
            Object L$1;
            Object L$2;
            Object L$3;
            private Object L$4;
            private int I$0;

            public AnonymousClass1(Continuation $completion) {
                super($completion);
            }

            public final Object invokeSuspend(Object $result) {
                this.result = $result;
                this.label |= Integer.MIN_VALUE;
                return AnonymousClass2.this.emit(null, (Continuation) this);
            }
        }

        public AnonymousClass2(FlowCollector $receiver) {
            this.$this_unsafeFlow = $receiver;
        }

        /* JADX WARN: Code duplicated, block: B:51:0x01c8 A[PHI: r0 r1 r2 r3 r4 r5
  0x01c8: PHI (r0v32 boolean) = (r0v31 boolean), (r0v57 boolean) binds: [B:43:0x0181, B:49:0x01c0] A[DONT_GENERATE, DONT_INLINE]
  0x01c8: PHI (r1v16 boolean) = (r1v15 boolean), (r1v30 boolean) binds: [B:43:0x0181, B:49:0x01c0] A[DONT_GENERATE, DONT_INLINE]
  0x01c8: PHI (r2v12 int) = (r2v11 int), (r2v23 int) binds: [B:43:0x0181, B:49:0x01c0] A[DONT_GENERATE, DONT_INLINE]
  0x01c8: PHI (r3v10 boolean) = (r3v9 boolean), (r3v24 boolean) binds: [B:43:0x0181, B:49:0x01c0] A[DONT_GENERATE, DONT_INLINE]
  0x01c8: PHI (r4v9 boolean) = (r4v8 boolean), (r4v24 boolean) binds: [B:43:0x0181, B:49:0x01c0] A[DONT_GENERATE, DONT_INLINE]
  0x01c8: PHI (r5v15 int) = (r5v14 int), (r5v24 int) binds: [B:43:0x0181, B:49:0x01c0] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:7:0x0024  */
        /* JADX WARN: Code duplicated, block: B:94:0x036a A[PHI: r0 r1 r2 r3 r4 r5 r6 r7 r8 r9 r10 r11 r12 r13 r14
  0x036a: PHI (r0v34 boolean) = (r0v33 boolean), (r0v48 boolean) binds: [B:83:0x02da, B:92:0x0362] A[DONT_GENERATE, DONT_INLINE]
  0x036a: PHI (r1v18 boolean) = (r1v17 boolean), (r1v25 boolean) binds: [B:83:0x02da, B:92:0x0362] A[DONT_GENERATE, DONT_INLINE]
  0x036a: PHI (r2v14 int) = (r2v13 int), (r2v22 int) binds: [B:83:0x02da, B:92:0x0362] A[DONT_GENERATE, DONT_INLINE]
  0x036a: PHI (r3v12 boolean) = (r3v11 boolean), (r3v23 boolean) binds: [B:83:0x02da, B:92:0x0362] A[DONT_GENERATE, DONT_INLINE]
  0x036a: PHI (r4v11 boolean) = (r4v10 boolean), (r4v23 boolean) binds: [B:83:0x02da, B:92:0x0362] A[DONT_GENERATE, DONT_INLINE]
  0x036a: PHI (r5v17 int) = (r5v16 int), (r5v23 int) binds: [B:83:0x02da, B:92:0x0362] A[DONT_GENERATE, DONT_INLINE]
  0x036a: PHI (r6v18 java.lang.String) = (r6v17 java.lang.String), (r6v24 java.lang.String) binds: [B:83:0x02da, B:92:0x0362] A[DONT_GENERATE, DONT_INLINE]
  0x036a: PHI (r7v6 java.lang.String) = (r7v5 java.lang.String), (r7v9 java.lang.String) binds: [B:83:0x02da, B:92:0x0362] A[DONT_GENERATE, DONT_INLINE]
  0x036a: PHI (r8v11 boolean) = (r8v10 boolean), (r8v14 boolean) binds: [B:83:0x02da, B:92:0x0362] A[DONT_GENERATE, DONT_INLINE]
  0x036a: PHI (r9v8 java.lang.String) = (r9v7 java.lang.String), (r9v11 java.lang.String) binds: [B:83:0x02da, B:92:0x0362] A[DONT_GENERATE, DONT_INLINE]
  0x036a: PHI (r10v9 boolean) = (r10v8 boolean), (r10v15 boolean) binds: [B:83:0x02da, B:92:0x0362] A[DONT_GENERATE, DONT_INLINE]
  0x036a: PHI (r11v9 boolean) = (r11v8 boolean), (r11v12 boolean) binds: [B:83:0x02da, B:92:0x0362] A[DONT_GENERATE, DONT_INLINE]
  0x036a: PHI (r12v9 boolean) = (r12v8 boolean), (r12v15 boolean) binds: [B:83:0x02da, B:92:0x0362] A[DONT_GENERATE, DONT_INLINE]
  0x036a: PHI (r13v9 boolean) = (r13v8 boolean), (r13v15 boolean) binds: [B:83:0x02da, B:92:0x0362] A[DONT_GENERATE, DONT_INLINE]
  0x036a: PHI (r14v9 boolean) = (r14v8 boolean), (r14v15 boolean) binds: [B:83:0x02da, B:92:0x0362] A[DONT_GENERATE, DONT_INLINE]] */
        public final Object emit(Object value, Continuation $completion) {
            AnonymousClass1 anonymousClass1;
            boolean autoPlayNextEpisode;
            boolean showCountdownOverlay;
            int countdownDurationSeconds;
            boolean brightnessGestureEnabled;
            boolean volumeGestureEnabled;
            int totalCacheSizeMb;
            String preferredServer;
            boolean enableDoH;
            boolean christmasEffectsEnabled;
            boolean christmasSnowAnimated;
            boolean showBibleVerses;
            boolean adsEnabled;
            boolean showAdNext;
            EpisodeAdFrequency episodeAdFrequency;
            boolean personalizedAdsEnabled;
            boolean hasChosenAdsPrivacy;
            long lastListsSyncTimestamp;
            long lastProgressSyncTimestamp;
            boolean uploadedLocalProgress;
            Object obj;
            if ($completion instanceof AnonymousClass1) {
                AnonymousClass1 anonymousClass2 = (AnonymousClass1) $completion;
                anonymousClass1 = anonymousClass2;
                if ((anonymousClass2.label & Integer.MIN_VALUE) != 0) {
                    anonymousClass1.label -= Integer.MIN_VALUE;
                } else {
                    anonymousClass1 = new AnonymousClass1($completion);
                }
            } else {
                anonymousClass1 = new AnonymousClass1($completion);
            }
            Object $result = anonymousClass1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (anonymousClass1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    FlowCollector $this$map_u24lambda_u240 = this.$this_unsafeFlow;
                    AnonymousClass1 anonymousClass3 = anonymousClass1;
                    Preferences prefs = (Preferences) value;
                    Boolean bool = (Boolean) prefs.get(AppSettingsRepositoryImpl.KEY_AUTO_PLAY);
                    if (bool != null) {
                        autoPlayNextEpisode = bool.booleanValue();
                    } else {
                        AppSettings.Companion companion = AppSettings.INSTANCE;
                        autoPlayNextEpisode = AppSettings.Companion.getDEFAULT().getAutoPlayNextEpisode();
                    }
                    Boolean bool2 = (Boolean) prefs.get(AppSettingsRepositoryImpl.KEY_SHOW_COUNTDOWN);
                    if (bool2 != null) {
                        showCountdownOverlay = bool2.booleanValue();
                    } else {
                        AppSettings.Companion companion2 = AppSettings.INSTANCE;
                        showCountdownOverlay = AppSettings.Companion.getDEFAULT().getShowCountdownOverlay();
                    }
                    Integer num = (Integer) prefs.get(AppSettingsRepositoryImpl.KEY_COUNTDOWN_DURATION);
                    if (num != null) {
                        countdownDurationSeconds = num.intValue();
                    } else {
                        AppSettings.Companion companion3 = AppSettings.INSTANCE;
                        countdownDurationSeconds = AppSettings.Companion.getDEFAULT().getCountdownDurationSeconds();
                    }
                    Boolean bool3 = (Boolean) prefs.get(AppSettingsRepositoryImpl.KEY_BRIGHTNESS_GESTURE);
                    if (bool3 != null) {
                        brightnessGestureEnabled = bool3.booleanValue();
                    } else {
                        AppSettings.Companion companion4 = AppSettings.INSTANCE;
                        brightnessGestureEnabled = AppSettings.Companion.getDEFAULT().getBrightnessGestureEnabled();
                    }
                    Boolean bool4 = (Boolean) prefs.get(AppSettingsRepositoryImpl.KEY_VOLUME_GESTURE);
                    if (bool4 != null) {
                        volumeGestureEnabled = bool4.booleanValue();
                    } else {
                        AppSettings.Companion companion5 = AppSettings.INSTANCE;
                        volumeGestureEnabled = AppSettings.Companion.getDEFAULT().getVolumeGestureEnabled();
                    }
                    AppSettings.Companion companion6 = AppSettings.INSTANCE;
                    Integer num2 = (Integer) prefs.get(AppSettingsRepositoryImpl.KEY_TOTAL_CACHE_SIZE);
                    if (num2 != null) {
                        totalCacheSizeMb = num2.intValue();
                    } else {
                        AppSettings.Companion companion7 = AppSettings.INSTANCE;
                        totalCacheSizeMb = AppSettings.Companion.getDEFAULT().getTotalCacheSizeMb();
                    }
                    Integer numValueOf = Integer.valueOf(totalCacheSizeMb);
                    int iIntValue = numValueOf.intValue();
                    AppSettings.Companion companion8 = AppSettings.INSTANCE;
                    Integer num3 = AppSettings.Companion.getCACHE_OPTIONS_MB().contains(Integer.valueOf(iIntValue)) ? numValueOf : null;
                    int iIntValue2 = num3 != null ? num3.intValue() : AppSettings.Companion.getDEFAULT().getTotalCacheSizeMb();
                    String p0 = (String) prefs.get(AppSettingsRepositoryImpl.KEY_PREFERRED_SERVER);
                    if (p0 != null) {
                        autoPlayNextEpisode = autoPlayNextEpisode;
                        showCountdownOverlay = showCountdownOverlay;
                        countdownDurationSeconds = countdownDurationSeconds;
                        brightnessGestureEnabled = brightnessGestureEnabled;
                        volumeGestureEnabled = volumeGestureEnabled;
                        iIntValue2 = iIntValue2;
                        String str = ServerAccessPolicy.INSTANCE.isServerEnabled(p0) ? p0 : null;
                        String str2 = str;
                        if (str != null) {
                            preferredServer = str2;
                        } else {
                            AppSettings.Companion companion9 = AppSettings.INSTANCE;
                            preferredServer = AppSettings.Companion.getDEFAULT().getPreferredServer();
                        }
                    } else {
                        AppSettings.Companion companion10 = AppSettings.INSTANCE;
                        preferredServer = AppSettings.Companion.getDEFAULT().getPreferredServer();
                    }
                    AppSettings.Companion companion11 = AppSettings.INSTANCE;
                    String preferredLanguage = (String) prefs.get(AppSettingsRepositoryImpl.KEY_PREFERRED_LANGUAGE);
                    if (preferredLanguage == null) {
                        AppSettings.Companion companion12 = AppSettings.INSTANCE;
                        preferredLanguage = AppSettings.Companion.getDEFAULT().getPreferredLanguage();
                    }
                    String strValidPreferredLanguage = companion11.validPreferredLanguage(preferredLanguage);
                    Boolean bool5 = (Boolean) prefs.get(AppSettingsRepositoryImpl.KEY_ENABLE_DOH);
                    if (bool5 != null) {
                        enableDoH = bool5.booleanValue();
                    } else {
                        AppSettings.Companion companion13 = AppSettings.INSTANCE;
                        enableDoH = AppSettings.Companion.getDEFAULT().getEnableDoH();
                    }
                    String dnsProvider = (String) prefs.get(AppSettingsRepositoryImpl.KEY_DNS_PROVIDER);
                    if (dnsProvider == null) {
                        AppSettings.Companion companion14 = AppSettings.INSTANCE;
                        dnsProvider = AppSettings.Companion.getDEFAULT().getDnsProvider();
                    }
                    Boolean bool6 = (Boolean) prefs.get(AppSettingsRepositoryImpl.KEY_CHRISTMAS_EFFECTS);
                    if (bool6 != null) {
                        christmasEffectsEnabled = bool6.booleanValue();
                    } else {
                        AppSettings.Companion companion15 = AppSettings.INSTANCE;
                        christmasEffectsEnabled = AppSettings.Companion.getDEFAULT().getChristmasEffectsEnabled();
                    }
                    Boolean bool7 = (Boolean) prefs.get(AppSettingsRepositoryImpl.KEY_CHRISTMAS_SNOW_ANIMATED);
                    if (bool7 != null) {
                        christmasSnowAnimated = bool7.booleanValue();
                    } else {
                        AppSettings.Companion companion16 = AppSettings.INSTANCE;
                        christmasSnowAnimated = AppSettings.Companion.getDEFAULT().getChristmasSnowAnimated();
                    }
                    Boolean bool8 = (Boolean) prefs.get(AppSettingsRepositoryImpl.KEY_SHOW_BIBLE_VERSES);
                    if (bool8 != null) {
                        showBibleVerses = bool8.booleanValue();
                    } else {
                        AppSettings.Companion companion17 = AppSettings.INSTANCE;
                        showBibleVerses = AppSettings.Companion.getDEFAULT().getShowBibleVerses();
                    }
                    Boolean bool9 = (Boolean) prefs.get(AppSettingsRepositoryImpl.KEY_ADS_ENABLED);
                    if (bool9 != null) {
                        adsEnabled = bool9.booleanValue();
                    } else {
                        AppSettings.Companion companion18 = AppSettings.INSTANCE;
                        adsEnabled = AppSettings.Companion.getDEFAULT().getAdsEnabled();
                    }
                    Boolean bool10 = (Boolean) prefs.get(AppSettingsRepositoryImpl.KEY_SHOW_AD_NEXT);
                    if (bool10 != null) {
                        showAdNext = bool10.booleanValue();
                    } else {
                        AppSettings.Companion companion19 = AppSettings.INSTANCE;
                        showAdNext = AppSettings.Companion.getDEFAULT().getShowAdNext();
                    }
                    String stored = (String) prefs.get(AppSettingsRepositoryImpl.KEY_EPISODE_AD_FREQUENCY);
                    if (stored != null) {
                        boolean z = showAdNext;
                        boolean z2 = adsEnabled;
                        boolean z3 = showBibleVerses;
                        boolean z4 = christmasSnowAnimated;
                        boolean z5 = christmasEffectsEnabled;
                        String str3 = dnsProvider;
                        boolean z6 = enableDoH;
                        String str4 = preferredServer;
                        int i = iIntValue2;
                        boolean z7 = volumeGestureEnabled;
                        boolean z8 = brightnessGestureEnabled;
                        int i2 = countdownDurationSeconds;
                        boolean z9 = showCountdownOverlay;
                        boolean z10 = autoPlayNextEpisode;
                        Iterator<T> it = EpisodeAdFrequency.getEntries().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object element$iv = it.next();
                                if (Intrinsics.areEqual(((EpisodeAdFrequency) element$iv).name(), stored)) {
                                    obj = element$iv;
                                }
                            } else {
                                obj = null;
                            }
                        }
                        EpisodeAdFrequency episodeAdFrequency2 = (EpisodeAdFrequency) obj;
                        autoPlayNextEpisode = z10;
                        showCountdownOverlay = z9;
                        countdownDurationSeconds = i2;
                        brightnessGestureEnabled = z8;
                        volumeGestureEnabled = z7;
                        iIntValue2 = i;
                        preferredServer = str4;
                        strValidPreferredLanguage = strValidPreferredLanguage;
                        enableDoH = z6;
                        dnsProvider = str3;
                        christmasEffectsEnabled = z5;
                        christmasSnowAnimated = z4;
                        showBibleVerses = z3;
                        adsEnabled = z2;
                        showAdNext = z;
                        if (episodeAdFrequency2 != null) {
                            episodeAdFrequency = episodeAdFrequency2;
                        } else {
                            AppSettings.Companion companion20 = AppSettings.INSTANCE;
                            episodeAdFrequency = AppSettings.Companion.getDEFAULT().getEpisodeAdFrequency();
                        }
                    } else {
                        AppSettings.Companion companion21 = AppSettings.INSTANCE;
                        episodeAdFrequency = AppSettings.Companion.getDEFAULT().getEpisodeAdFrequency();
                    }
                    Boolean bool11 = (Boolean) prefs.get(AppSettingsRepositoryImpl.KEY_PERSONALIZED_ADS);
                    if (bool11 != null) {
                        personalizedAdsEnabled = bool11.booleanValue();
                    } else {
                        AppSettings.Companion companion22 = AppSettings.INSTANCE;
                        personalizedAdsEnabled = AppSettings.Companion.getDEFAULT().getPersonalizedAdsEnabled();
                    }
                    Boolean bool12 = (Boolean) prefs.get(AppSettingsRepositoryImpl.KEY_ADS_PRIVACY_CHOSEN);
                    if (bool12 != null) {
                        hasChosenAdsPrivacy = bool12.booleanValue();
                    } else {
                        AppSettings.Companion companion23 = AppSettings.INSTANCE;
                        hasChosenAdsPrivacy = AppSettings.Companion.getDEFAULT().getHasChosenAdsPrivacy();
                    }
                    Long l = (Long) prefs.get(AppSettingsRepositoryImpl.KEY_LAST_LISTS_SYNC);
                    if (l != null) {
                        lastListsSyncTimestamp = l.longValue();
                    } else {
                        AppSettings.Companion companion24 = AppSettings.INSTANCE;
                        lastListsSyncTimestamp = AppSettings.Companion.getDEFAULT().getLastListsSyncTimestamp();
                    }
                    Long l2 = (Long) prefs.get(AppSettingsRepositoryImpl.KEY_LAST_PROGRESS_SYNC);
                    if (l2 != null) {
                        lastProgressSyncTimestamp = l2.longValue();
                    } else {
                        AppSettings.Companion companion25 = AppSettings.INSTANCE;
                        lastProgressSyncTimestamp = AppSettings.Companion.getDEFAULT().getLastProgressSyncTimestamp();
                    }
                    Boolean bool13 = (Boolean) prefs.get(AppSettingsRepositoryImpl.KEY_UPLOADED_LOCAL_PROGRESS);
                    if (bool13 != null) {
                        uploadedLocalProgress = bool13.booleanValue();
                    } else {
                        AppSettings.Companion companion26 = AppSettings.INSTANCE;
                        uploadedLocalProgress = AppSettings.Companion.getDEFAULT().getUploadedLocalProgress();
                    }
                    AppSettings appSettings = new AppSettings(autoPlayNextEpisode, showCountdownOverlay, countdownDurationSeconds, brightnessGestureEnabled, volumeGestureEnabled, iIntValue2, preferredServer, strValidPreferredLanguage, enableDoH, dnsProvider, christmasEffectsEnabled, christmasSnowAnimated, showBibleVerses, adsEnabled, showAdNext, episodeAdFrequency, personalizedAdsEnabled, hasChosenAdsPrivacy, lastListsSyncTimestamp, lastProgressSyncTimestamp, uploadedLocalProgress);
                    AnonymousClass1 anonymousClass4 = anonymousClass1;
                    anonymousClass4.L$0 = SpillingKt.nullOutSpilledVariable(value);
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass3);
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(value);
                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable($this$map_u24lambda_u240);
                    anonymousClass1.label = 1;
                    if ($this$map_u24lambda_u240.emit(appSettings, anonymousClass4) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    Object obj2 = anonymousClass1.L$2;
                    Object obj3 = anonymousClass1.L$0;
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }
}
