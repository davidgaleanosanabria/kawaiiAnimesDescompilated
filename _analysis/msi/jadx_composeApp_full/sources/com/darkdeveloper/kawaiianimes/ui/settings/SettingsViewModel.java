package com.darkdeveloper.kawaiianimes.ui.settings;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.ads.AdManager;
import com.darkdeveloper.kawaiianimes.data.cache.AppCacheManager;
import com.darkdeveloper.kawaiianimes.data.cache.CacheUsage;
import com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementAuthorizer;
import com.darkdeveloper.kawaiianimes.data.session.SessionManager;
import com.darkdeveloper.kawaiianimes.data.update.UpdateChecker_desktopKt;
import com.darkdeveloper.kawaiianimes.domain.model.AppSettings;
import com.darkdeveloper.kawaiianimes.domain.model.EpisodeAdFrequency;
import com.darkdeveloper.kawaiianimes.domain.model.ServerAccessPolicy;
import com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: SettingsViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/settings/SettingsViewModel.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010(\u001a\u00020)J\u0006\u0010*\u001a\u00020)J\u000e\u0010+\u001a\u00020)2\u0006\u0010,\u001a\u00020-J\u0006\u0010.\u001a\u00020)J\u0006\u0010/\u001a\u00020)J+\u00100\u001a\u00020)2\u001c\u00101\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001703\u0012\u0006\u0012\u0004\u0018\u00010402H\u0002¢\u0006\u0002\u00105J\b\u00108\u001a\u00020)H\u0014J\u000e\u00109\u001a\u00020)2\u0006\u0010:\u001a\u00020\u0014J\u000e\u0010;\u001a\u00020)2\u0006\u0010:\u001a\u00020\u0014J\u000e\u0010<\u001a\u00020)2\u0006\u0010=\u001a\u00020-J\u000e\u0010>\u001a\u00020)2\u0006\u0010:\u001a\u00020\u0014J\u000e\u0010?\u001a\u00020)2\u0006\u0010:\u001a\u00020\u0014J\u000e\u0010@\u001a\u00020)2\u0006\u0010A\u001a\u00020\u0017J\u000e\u0010B\u001a\u00020)2\u0006\u0010C\u001a\u00020\u0017J\u000e\u0010D\u001a\u00020)2\u0006\u0010:\u001a\u00020\u0014J\u000e\u0010E\u001a\u00020)2\u0006\u0010F\u001a\u00020\u0017J\u000e\u0010G\u001a\u00020)2\u0006\u0010:\u001a\u00020\u0014J\u000e\u0010H\u001a\u00020)2\u0006\u0010I\u001a\u00020\u0014J\u000e\u0010J\u001a\u00020)2\u0006\u0010K\u001a\u00020\u0014J\u000e\u0010L\u001a\u00020)2\u0006\u0010:\u001a\u00020\u0014J\u000e\u0010M\u001a\u00020)2\u0006\u0010N\u001a\u00020OR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u000f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0012R\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00140\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00140\u000f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0012R\u0016\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u000f¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0012R\u000e\u00106\u001a\u000207X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\bQ\u0012\b\bR\u0012\u0004\b\u0003\u0010\u0000¨\u0006P"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingsViewModel;", "Landroidx/lifecycle/ViewModel;", "settingsRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/AppSettingsRepository;", "sessionManager", "Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;", "premiumEntitlement", "Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementAuthorizer;", "adManager", "Lcom/darkdeveloper/kawaiianimes/data/ads/AdManager;", "cacheManager", "Lcom/darkdeveloper/kawaiianimes/data/cache/AppCacheManager;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/repository/AppSettingsRepository;Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementAuthorizer;Lcom/darkdeveloper/kawaiianimes/data/ads/AdManager;Lcom/darkdeveloper/kawaiianimes/data/cache/AppCacheManager;)V", "settings", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/darkdeveloper/kawaiianimes/domain/model/AppSettings;", "getSettings", "()Lkotlinx/coroutines/flow/StateFlow;", "canUsePremiumServer", "", "getCanUsePremiumServer", "appVersion", "", "getAppVersion", "()Ljava/lang/String;", "supportsEpisodeCache", "getSupportsEpisodeCache", "()Z", "_cacheUsage", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/darkdeveloper/kawaiianimes/data/cache/CacheUsage;", "cacheUsage", "getCacheUsage", "_cacheBusy", "cacheBusy", "getCacheBusy", "_cacheMessage", "cacheMessage", "getCacheMessage", "refreshCacheUsage", "", "dismissCacheMessage", "setTotalCacheSize", "sizeMb", "", "clearEpisodeCache", "clearAppCache", "cacheAction", "action", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "(Lkotlin/jvm/functions/Function1;)V", "log", "Lco/touchlab/kermit/Logger;", "onCleared", "setAutoPlayNextEpisode", "enabled", "setShowCountdownOverlay", "setCountdownDuration", "seconds", "setBrightnessGestureEnabled", "setVolumeGestureEnabled", "setPreferredServer", "server", "setPreferredLanguage", "languageCode", "setEnableDoH", "setDnsProvider", "provider", "setChristmasEffectsEnabled", "setShowBibleVerses", "show", "setChristmasSnowAnimated", "animated", "setPersonalizedAdsEnabled", "setEpisodeAdFrequency", "frequency", "Lcom/darkdeveloper/kawaiianimes/domain/model/EpisodeAdFrequency;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nSettingsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SettingsViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/settings/SettingsViewModel\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,188:1\n102#2,2:189\n104#2:200\n102#2,2:201\n104#2:212\n133#2,2:213\n135#2:224\n31#3,9:191\n31#3,9:203\n31#3,9:215\n*S KotlinDebug\n*F\n+ 1 SettingsViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/settings/SettingsViewModel\n*L\n102#1:189,2\n102#1:200\n107#1:201,2\n107#1:212\n136#1:213,2\n136#1:224\n102#1:191,9\n107#1:203,9\n136#1:215,9\n*E\n"})
public final class SettingsViewModel extends ViewModel {
    private final AppSettingsRepository settingsRepository;
    private final SessionManager sessionManager;
    private final PremiumEntitlementAuthorizer premiumEntitlement;
    private final AdManager adManager;
    private final AppCacheManager cacheManager;
    private final StateFlow<AppSettings> settings;
    private final StateFlow<Boolean> canUsePremiumServer;
    private final String appVersion;
    private final boolean supportsEpisodeCache;
    private final MutableStateFlow<CacheUsage> _cacheUsage;
    private final StateFlow<CacheUsage> cacheUsage;
    private final MutableStateFlow<Boolean> _cacheBusy;
    private final StateFlow<Boolean> cacheBusy;
    private final MutableStateFlow<String> _cacheMessage;
    private final StateFlow<String> cacheMessage;
    private final Logger log;

    @JvmField
    public static final int $stable = 8;

    public SettingsViewModel(AppSettingsRepository settingsRepository, SessionManager sessionManager, PremiumEntitlementAuthorizer premiumEntitlement, AdManager adManager, AppCacheManager cacheManager) {
        Intrinsics.checkNotNullParameter(settingsRepository, "settingsRepository");
        Intrinsics.checkNotNullParameter(sessionManager, "sessionManager");
        Intrinsics.checkNotNullParameter(premiumEntitlement, "premiumEntitlement");
        Intrinsics.checkNotNullParameter(adManager, "adManager");
        Intrinsics.checkNotNullParameter(cacheManager, "cacheManager");
        this.settingsRepository = settingsRepository;
        this.sessionManager = sessionManager;
        this.premiumEntitlement = premiumEntitlement;
        this.adManager = adManager;
        this.cacheManager = cacheManager;
        Flow<AppSettings> flowObserveSettings = this.settingsRepository.observeSettings();
        CoroutineScope viewModelScope = ViewModelKt.getViewModelScope(this);
        SharingStarted sharingStartedWhileSubscribed$default = SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 5000L, 0L, 2, (Object) null);
        AppSettings.Companion companion = AppSettings.INSTANCE;
        this.settings = FlowKt.stateIn(flowObserveSettings, viewModelScope, sharingStartedWhileSubscribed$default, AppSettings.Companion.getDEFAULT());
        this.canUsePremiumServer = this.premiumEntitlement.isPremium();
        this.appVersion = UpdateChecker_desktopKt.getAppVersionName() + " (" + UpdateChecker_desktopKt.getAppVersionCode() + ")";
        this.supportsEpisodeCache = this.cacheManager.getSupportsEpisodeCache();
        this._cacheUsage = StateFlowKt.MutableStateFlow((Object) null);
        this.cacheUsage = FlowKt.asStateFlow(this._cacheUsage);
        this._cacheBusy = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this.cacheBusy = FlowKt.asStateFlow(this._cacheBusy);
        this._cacheMessage = StateFlowKt.MutableStateFlow((Object) null);
        this.cacheMessage = FlowKt.asStateFlow(this._cacheMessage);
        this.log = Logger.Companion.withTag("SettingsVM");
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info);
    }

    public final StateFlow<AppSettings> getSettings() {
        return this.settings;
    }

    public final StateFlow<Boolean> getCanUsePremiumServer() {
        return this.canUsePremiumServer;
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final boolean getSupportsEpisodeCache() {
        return this.supportsEpisodeCache;
    }

    public final StateFlow<CacheUsage> getCacheUsage() {
        return this.cacheUsage;
    }

    public final StateFlow<Boolean> getCacheBusy() {
        return this.cacheBusy;
    }

    public final StateFlow<String> getCacheMessage() {
        return this.cacheMessage;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.settings.SettingsViewModel$refreshCacheUsage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SettingsViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/settings/SettingsViewModel$refreshCacheUsage$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "SettingsViewModel.kt", l = {60}, nl = {61}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.settings.SettingsViewModel$refreshCacheUsage$1", v = 2)
    static final class C04581 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private MutableStateFlow L$0$5f790d9c;
        private int label;

        C04581(Continuation<? super C04581> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return SettingsViewModel.this.new C04581(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v15, types: [kotlinx.coroutines.flow.MutableStateFlow] */
        /* JADX WARN: Type inference failed for: r0v2, types: [int] */
        /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Throwable] */
        public final Object invokeSuspend(Object $result) {
            MutableStateFlow mutableStateFlow;
            Object objUsage;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r0 = this.label;
            try {
                switch (r0) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        mutableStateFlow = SettingsViewModel.this._cacheUsage;
                        this.L$0$5f790d9c = mutableStateFlow;
                        this.label = 1;
                        objUsage = SettingsViewModel.this.cacheManager.usage((Continuation) this);
                        if (objUsage == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        mutableStateFlow = this.L$0$5f790d9c;
                        ResultKt.throwOnFailure($result);
                        objUsage = $result;
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj = objUsage;
                r0 = mutableStateFlow;
                r0.setValue(obj);
            } catch (CancellationException e) {
                throw r0;
            } catch (Exception unused) {
                SettingsViewModel.this._cacheMessage.setValue("No se pudo consultar el espacio de caché.");
            }
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void refreshCacheUsage() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04581(null), 3, (Object) null);
    }

    public final void dismissCacheMessage() {
        this._cacheMessage.setValue((Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.settings.SettingsViewModel$setTotalCacheSize$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SettingsViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/settings/SettingsViewModel$setTotalCacheSize$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""})
    @DebugMetadata(f = "SettingsViewModel.kt", l = {69, 70}, nl = {70, 71}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.settings.SettingsViewModel$setTotalCacheSize$1", v = 2)
    static final class C04711 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {
        private int label;
        private /* synthetic */ int $sizeMb;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04711(int $sizeMb, Continuation<? super C04711> continuation) {
            super(1, continuation);
            this.$sizeMb = $sizeMb;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return SettingsViewModel.this.new C04711(this.$sizeMb, continuation);
        }

        private Object invoke(Continuation<? super String> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (SettingsViewModel.this.cacheManager.setTotalLimit(this.$sizeMb, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                case 2:
                    ResultKt.throwOnFailure($result);
                    return "Límite de caché actualizado.";
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this.label = 2;
            return SettingsViewModel.this.settingsRepository.updateTotalCacheSize(this.$sizeMb, (Continuation) this) == coroutine_suspended ? coroutine_suspended : "Límite de caché actualizado.";
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
            return create((Continuation) p1).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void setTotalCacheSize(int sizeMb) {
        cacheAction(new C04711(sizeMb, null));
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.settings.SettingsViewModel$clearEpisodeCache$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SettingsViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/settings/SettingsViewModel$clearEpisodeCache$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""})
    @DebugMetadata(f = "SettingsViewModel.kt", l = {75}, nl = {76}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.settings.SettingsViewModel$clearEpisodeCache$1", v = 2)
    static final class C04571 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {
        private int label;

        C04571(Continuation<? super C04571> continuation) {
            super(1, continuation);
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return SettingsViewModel.this.new C04571(continuation);
        }

        private Object invoke(Continuation<? super String> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (SettingsViewModel.this.cacheManager.clearEpisodes((Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return "Caché de episodios eliminada.";
                case 1:
                    ResultKt.throwOnFailure($result);
                    return "Caché de episodios eliminada.";
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
            return create((Continuation) p1).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void clearEpisodeCache() {
        cacheAction(new C04571(null));
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.settings.SettingsViewModel$clearAppCache$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SettingsViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/settings/SettingsViewModel$clearAppCache$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""})
    @DebugMetadata(f = "SettingsViewModel.kt", l = {80}, nl = {81}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.settings.SettingsViewModel$clearAppCache$1", v = 2)
    static final class C04561 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {
        private int label;

        C04561(Continuation<? super C04561> continuation) {
            super(1, continuation);
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return SettingsViewModel.this.new C04561(continuation);
        }

        private Object invoke(Continuation<? super String> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (SettingsViewModel.this.cacheManager.clearApp((Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return "Caché de imágenes eliminada.";
                case 1:
                    ResultKt.throwOnFailure($result);
                    return "Caché de imágenes eliminada.";
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
            return create((Continuation) p1).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void clearAppCache() {
        cacheAction(new C04561(null));
    }

    private final void cacheAction(Function1<? super Continuation<? super String>, ? extends Object> action) {
        if (((Boolean) this._cacheBusy.getValue()).booleanValue()) {
            return;
        }
        this._cacheBusy.setValue(Boolean.TRUE);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(action, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.settings.SettingsViewModel$cacheAction$1, reason: invalid class name */
    /* JADX INFO: compiled from: SettingsViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/settings/SettingsViewModel$cacheAction$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "SettingsViewModel.kt", l = {89, 90}, nl = {90, 95}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.settings.SettingsViewModel$cacheAction$1", v = 2)
    @SourceDebugExtension({"SMAP\nSettingsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SettingsViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/settings/SettingsViewModel$cacheAction$1\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,188:1\n164#2,2:189\n166#2:200\n31#3,9:191\n*S KotlinDebug\n*F\n+ 1 SettingsViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/settings/SettingsViewModel$cacheAction$1\n*L\n93#1:189,2\n93#1:200\n93#1:191,9\n*E\n"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private MutableStateFlow L$0$5f790d9c;
        private int label;
        private /* synthetic */ Function1<Continuation<? super String>, Object> $action;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Function1<? super Continuation<? super String>, ? extends Object> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$action = function1;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return SettingsViewModel.this.new AnonymousClass1(this.$action, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0086  */
        /* JADX WARN: Type inference failed for: r0v2, types: [int, java.lang.Throwable] */
        public final Object invokeSuspend(Object $result) {
            MutableStateFlow mutableStateFlow;
            Object objUsage;
            MutableStateFlow mutableStateFlow2;
            Object objInvoke;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r0 = this.label;
            try {
                try {
                    try {
                        switch (r0) {
                            case 0:
                                ResultKt.throwOnFailure($result);
                                mutableStateFlow2 = SettingsViewModel.this._cacheMessage;
                                Function1<Continuation<? super String>, Object> function1 = this.$action;
                                this.L$0$5f790d9c = mutableStateFlow2;
                                this.label = 1;
                                objInvoke = function1.invoke(this);
                                if (objInvoke == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                mutableStateFlow2.setValue(objInvoke);
                                mutableStateFlow = SettingsViewModel.this._cacheUsage;
                                this.L$0$5f790d9c = mutableStateFlow;
                                this.label = 2;
                                objUsage = SettingsViewModel.this.cacheManager.usage((Continuation) this);
                                if (objUsage == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                mutableStateFlow.setValue(objUsage);
                                SettingsViewModel.this._cacheBusy.setValue(Boxing.boxBoolean(false));
                                return Unit.INSTANCE;
                            case 1:
                                mutableStateFlow2 = this.L$0$5f790d9c;
                                ResultKt.throwOnFailure($result);
                                objInvoke = $result;
                                mutableStateFlow2.setValue(objInvoke);
                                mutableStateFlow = SettingsViewModel.this._cacheUsage;
                                this.L$0$5f790d9c = mutableStateFlow;
                                this.label = 2;
                                objUsage = SettingsViewModel.this.cacheManager.usage((Continuation) this);
                                if (objUsage == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                mutableStateFlow.setValue(objUsage);
                                SettingsViewModel.this._cacheBusy.setValue(Boxing.boxBoolean(false));
                                return Unit.INSTANCE;
                            case 2:
                                mutableStateFlow = this.L$0$5f790d9c;
                                ResultKt.throwOnFailure($result);
                                objUsage = $result;
                                mutableStateFlow.setValue(objUsage);
                                SettingsViewModel.this._cacheBusy.setValue(Boxing.boxBoolean(false));
                                return Unit.INSTANCE;
                            default:
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } catch (CancellationException e) {
                        throw r0;
                    }
                } catch (Exception e2) {
                    BaseLogger baseLogger = SettingsViewModel.this.log;
                    Exception exc = e2;
                    baseLogger.getTag();
                    BaseLogger this_$iv$iv = baseLogger;
                    this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Error);
                    SettingsViewModel.this._cacheMessage.setValue("No se pudo completar la operación. Inténtalo de nuevo.");
                    SettingsViewModel.this._cacheBusy.setValue(Boxing.boxBoolean(false));
                }
            } catch (Throwable th) {
                SettingsViewModel.this._cacheBusy.setValue(Boxing.boxBoolean(false));
                throw th;
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    protected final void onCleared() {
        super.onCleared();
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.settings.SettingsViewModel$setAutoPlayNextEpisode$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SettingsViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/settings/SettingsViewModel$setAutoPlayNextEpisode$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "SettingsViewModel.kt", l = {113}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.settings.SettingsViewModel$setAutoPlayNextEpisode$1", v = 2)
    static final class C04591 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ boolean $enabled;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04591(boolean $enabled, Continuation<? super C04591> continuation) {
            super(2, continuation);
            this.$enabled = $enabled;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return SettingsViewModel.this.new C04591(this.$enabled, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (SettingsViewModel.this.settingsRepository.updateAutoPlay(this.$enabled, (Continuation) this) == coroutine_suspended) {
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

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void setAutoPlayNextEpisode(boolean enabled) {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04591(enabled, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.settings.SettingsViewModel$setShowCountdownOverlay$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SettingsViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/settings/SettingsViewModel$setShowCountdownOverlay$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "SettingsViewModel.kt", l = {117}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.settings.SettingsViewModel$setShowCountdownOverlay$1", v = 2)
    static final class C04701 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ boolean $enabled;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04701(boolean $enabled, Continuation<? super C04701> continuation) {
            super(2, continuation);
            this.$enabled = $enabled;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return SettingsViewModel.this.new C04701(this.$enabled, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (AppSettingsRepository.updateCountdown$default(SettingsViewModel.this.settingsRepository, this.$enabled, null, (Continuation) this, 2, null) == coroutine_suspended) {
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

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void setShowCountdownOverlay(boolean enabled) {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04701(enabled, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.settings.SettingsViewModel$setCountdownDuration$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SettingsViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/settings/SettingsViewModel$setCountdownDuration$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "SettingsViewModel.kt", l = {121}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.settings.SettingsViewModel$setCountdownDuration$1", v = 2)
    static final class C04631 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ int $seconds;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04631(int $seconds, Continuation<? super C04631> continuation) {
            super(2, continuation);
            this.$seconds = $seconds;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return SettingsViewModel.this.new C04631(this.$seconds, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (SettingsViewModel.this.settingsRepository.updateCountdown(((AppSettings) SettingsViewModel.this.getSettings().getValue()).getShowCountdownOverlay(), Boxing.boxInt(this.$seconds), (Continuation) this) == coroutine_suspended) {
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

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void setCountdownDuration(int seconds) {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04631(seconds, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.settings.SettingsViewModel$setBrightnessGestureEnabled$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SettingsViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/settings/SettingsViewModel$setBrightnessGestureEnabled$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "SettingsViewModel.kt", l = {125}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.settings.SettingsViewModel$setBrightnessGestureEnabled$1", v = 2)
    static final class C04601 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ boolean $enabled;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04601(boolean $enabled, Continuation<? super C04601> continuation) {
            super(2, continuation);
            this.$enabled = $enabled;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return SettingsViewModel.this.new C04601(this.$enabled, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (SettingsViewModel.this.settingsRepository.updateBrightnessGesture(this.$enabled, (Continuation) this) == coroutine_suspended) {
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

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void setBrightnessGestureEnabled(boolean enabled) {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04601(enabled, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.settings.SettingsViewModel$setVolumeGestureEnabled$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SettingsViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/settings/SettingsViewModel$setVolumeGestureEnabled$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "SettingsViewModel.kt", l = {129}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.settings.SettingsViewModel$setVolumeGestureEnabled$1", v = 2)
    static final class C04721 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ boolean $enabled;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04721(boolean $enabled, Continuation<? super C04721> continuation) {
            super(2, continuation);
            this.$enabled = $enabled;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return SettingsViewModel.this.new C04721(this.$enabled, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (SettingsViewModel.this.settingsRepository.updateVolumeGesture(this.$enabled, (Continuation) this) == coroutine_suspended) {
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

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void setVolumeGestureEnabled(boolean enabled) {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04721(enabled, null), 3, (Object) null);
    }

    public final void setPreferredServer(String server) {
        Intrinsics.checkNotNullParameter(server, "server");
        if (!ServerAccessPolicy.INSTANCE.isServerAllowed(server, this.sessionManager.isLoggedIn(), ((Boolean) this.canUsePremiumServer.getValue()).booleanValue())) {
            BaseLogger baseLogger = this.log;
            baseLogger.getTag();
            BaseLogger this_$iv$iv = baseLogger;
            this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn);
            return;
        }
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(server, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.settings.SettingsViewModel$setPreferredServer$2, reason: invalid class name */
    /* JADX INFO: compiled from: SettingsViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/settings/SettingsViewModel$setPreferredServer$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "SettingsViewModel.kt", l = {139}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.settings.SettingsViewModel$setPreferredServer$2", v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ String $server;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String $server, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$server = $server;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return SettingsViewModel.this.new AnonymousClass2(this.$server, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (SettingsViewModel.this.settingsRepository.updatePreferredServer(this.$server, (Continuation) this) == coroutine_suspended) {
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

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.settings.SettingsViewModel$setPreferredLanguage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SettingsViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/settings/SettingsViewModel$setPreferredLanguage$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "SettingsViewModel.kt", l = {144}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.settings.SettingsViewModel$setPreferredLanguage$1", v = 2)
    static final class C04681 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ String $languageCode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04681(String $languageCode, Continuation<? super C04681> continuation) {
            super(2, continuation);
            this.$languageCode = $languageCode;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return SettingsViewModel.this.new C04681(this.$languageCode, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (SettingsViewModel.this.settingsRepository.updatePreferredLanguage(this.$languageCode, (Continuation) this) == coroutine_suspended) {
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

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void setPreferredLanguage(String languageCode) {
        Intrinsics.checkNotNullParameter(languageCode, "languageCode");
        AppSettings.Companion companion = AppSettings.INSTANCE;
        if (AppSettings.Companion.getLANGUAGE_OPTIONS().contains(languageCode)) {
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04681(languageCode, null), 3, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.settings.SettingsViewModel$setEnableDoH$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SettingsViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/settings/SettingsViewModel$setEnableDoH$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "SettingsViewModel.kt", l = {150}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.settings.SettingsViewModel$setEnableDoH$1", v = 2)
    static final class C04651 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ boolean $enabled;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04651(boolean $enabled, Continuation<? super C04651> continuation) {
            super(2, continuation);
            this.$enabled = $enabled;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return SettingsViewModel.this.new C04651(this.$enabled, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (AppSettingsRepository.updateDoH$default(SettingsViewModel.this.settingsRepository, this.$enabled, null, (Continuation) this, 2, null) == coroutine_suspended) {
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

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void setEnableDoH(boolean enabled) {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04651(enabled, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.settings.SettingsViewModel$setDnsProvider$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SettingsViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/settings/SettingsViewModel$setDnsProvider$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "SettingsViewModel.kt", l = {154}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.settings.SettingsViewModel$setDnsProvider$1", v = 2)
    static final class C04641 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ String $provider;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04641(String $provider, Continuation<? super C04641> continuation) {
            super(2, continuation);
            this.$provider = $provider;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return SettingsViewModel.this.new C04641(this.$provider, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (SettingsViewModel.this.settingsRepository.updateDoH(((AppSettings) SettingsViewModel.this.getSettings().getValue()).getEnableDoH(), this.$provider, (Continuation) this) == coroutine_suspended) {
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

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void setDnsProvider(String provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04641(provider, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.settings.SettingsViewModel$setChristmasEffectsEnabled$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SettingsViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/settings/SettingsViewModel$setChristmasEffectsEnabled$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "SettingsViewModel.kt", l = {160}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.settings.SettingsViewModel$setChristmasEffectsEnabled$1", v = 2)
    static final class C04611 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ boolean $enabled;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04611(boolean $enabled, Continuation<? super C04611> continuation) {
            super(2, continuation);
            this.$enabled = $enabled;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return SettingsViewModel.this.new C04611(this.$enabled, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (AppSettingsRepository.updateChristmasEffects$default(SettingsViewModel.this.settingsRepository, this.$enabled, null, (Continuation) this, 2, null) == coroutine_suspended) {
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

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void setChristmasEffectsEnabled(boolean enabled) {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04611(enabled, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.settings.SettingsViewModel$setShowBibleVerses$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SettingsViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/settings/SettingsViewModel$setShowBibleVerses$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "SettingsViewModel.kt", l = {164}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.settings.SettingsViewModel$setShowBibleVerses$1", v = 2)
    static final class C04691 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ boolean $show;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04691(boolean $show, Continuation<? super C04691> continuation) {
            super(2, continuation);
            this.$show = $show;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return SettingsViewModel.this.new C04691(this.$show, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (SettingsViewModel.this.settingsRepository.updateShowBibleVerses(this.$show, (Continuation) this) == coroutine_suspended) {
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

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void setShowBibleVerses(boolean show) {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04691(show, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.settings.SettingsViewModel$setChristmasSnowAnimated$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SettingsViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/settings/SettingsViewModel$setChristmasSnowAnimated$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "SettingsViewModel.kt", l = {169}, nl = {173}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.settings.SettingsViewModel$setChristmasSnowAnimated$1", v = 2)
    static final class C04621 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ boolean $animated;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04621(boolean $animated, Continuation<? super C04621> continuation) {
            super(2, continuation);
            this.$animated = $animated;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return SettingsViewModel.this.new C04621(this.$animated, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (SettingsViewModel.this.settingsRepository.updateChristmasEffects(((AppSettings) SettingsViewModel.this.getSettings().getValue()).getChristmasEffectsEnabled(), Boxing.boxBoolean(this.$animated), (Continuation) this) == coroutine_suspended) {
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

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void setChristmasSnowAnimated(boolean animated) {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04621(animated, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.settings.SettingsViewModel$setPersonalizedAdsEnabled$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SettingsViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/settings/SettingsViewModel$setPersonalizedAdsEnabled$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "SettingsViewModel.kt", l = {181}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.settings.SettingsViewModel$setPersonalizedAdsEnabled$1", v = 2)
    static final class C04671 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ boolean $enabled;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04671(boolean $enabled, Continuation<? super C04671> continuation) {
            super(2, continuation);
            this.$enabled = $enabled;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return SettingsViewModel.this.new C04671(this.$enabled, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (SettingsViewModel.this.settingsRepository.updatePersonalizedAds(this.$enabled, (Continuation) this) == coroutine_suspended) {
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

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void setPersonalizedAdsEnabled(boolean enabled) {
        AdManager adManager = this.adManager;
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04671(enabled, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.settings.SettingsViewModel$setEpisodeAdFrequency$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SettingsViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/settings/SettingsViewModel$setEpisodeAdFrequency$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "SettingsViewModel.kt", l = {185}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.settings.SettingsViewModel$setEpisodeAdFrequency$1", v = 2)
    static final class C04661 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ EpisodeAdFrequency $frequency;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04661(EpisodeAdFrequency $frequency, Continuation<? super C04661> continuation) {
            super(2, continuation);
            this.$frequency = $frequency;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return SettingsViewModel.this.new C04661(this.$frequency, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (SettingsViewModel.this.settingsRepository.updateEpisodeAdFrequency(this.$frequency, (Continuation) this) == coroutine_suspended) {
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

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void setEpisodeAdFrequency(EpisodeAdFrequency frequency) {
        Intrinsics.checkNotNullParameter(frequency, "frequency");
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04661(frequency, null), 3, (Object) null);
    }
}
