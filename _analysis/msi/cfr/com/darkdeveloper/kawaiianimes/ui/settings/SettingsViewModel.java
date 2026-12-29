/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  androidx.lifecycle.ViewModel
 *  androidx.lifecycle.ViewModelKt
 *  co.touchlab.kermit.BaseLogger
 *  co.touchlab.kermit.Logger
 *  co.touchlab.kermit.Severity
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.flow.MutableStateFlow
 *  kotlinx.coroutines.flow.SharingStarted
 *  kotlinx.coroutines.flow.SharingStarted$Companion
 *  kotlinx.coroutines.flow.StateFlow
 *  kotlinx.coroutines.flow.StateFlowKt
 */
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
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0004\b\f\u0010\rJ\u0006\u0010(\u001a\u00020)J\u0006\u0010*\u001a\u00020)J\u000e\u0010+\u001a\u00020)2\u0006\u0010,\u001a\u00020-J\u0006\u0010.\u001a\u00020)J\u0006\u0010/\u001a\u00020)J+\u00100\u001a\u00020)2\u001c\u00101\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001703\u0012\u0006\u0012\u0004\u0018\u00010402H\u0002\u00a2\u0006\u0002\u00105J\b\u00108\u001a\u00020)H\u0014J\u000e\u00109\u001a\u00020)2\u0006\u0010:\u001a\u00020\u0014J\u000e\u0010;\u001a\u00020)2\u0006\u0010:\u001a\u00020\u0014J\u000e\u0010<\u001a\u00020)2\u0006\u0010=\u001a\u00020-J\u000e\u0010>\u001a\u00020)2\u0006\u0010:\u001a\u00020\u0014J\u000e\u0010?\u001a\u00020)2\u0006\u0010:\u001a\u00020\u0014J\u000e\u0010@\u001a\u00020)2\u0006\u0010A\u001a\u00020\u0017J\u000e\u0010B\u001a\u00020)2\u0006\u0010C\u001a\u00020\u0017J\u000e\u0010D\u001a\u00020)2\u0006\u0010:\u001a\u00020\u0014J\u000e\u0010E\u001a\u00020)2\u0006\u0010F\u001a\u00020\u0017J\u000e\u0010G\u001a\u00020)2\u0006\u0010:\u001a\u00020\u0014J\u000e\u0010H\u001a\u00020)2\u0006\u0010I\u001a\u00020\u0014J\u000e\u0010J\u001a\u00020)2\u0006\u0010K\u001a\u00020\u0014J\u000e\u0010L\u001a\u00020)2\u0006\u0010:\u001a\u00020\u0014J\u000e\u0010M\u001a\u00020)2\u0006\u0010N\u001a\u00020OR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0016\u001a\u00020\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0012R\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00140\u001eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00140\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0012R\u0016\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u001eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0012R\u000e\u00106\u001a\u000207X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\bQ\u0012\b\bR\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006P"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingsViewModel;", "Landroidx/lifecycle/ViewModel;", "settingsRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/AppSettingsRepository;", "sessionManager", "Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;", "premiumEntitlement", "Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementAuthorizer;", "adManager", "Lcom/darkdeveloper/kawaiianimes/data/ads/AdManager;", "cacheManager", "Lcom/darkdeveloper/kawaiianimes/data/cache/AppCacheManager;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/repository/AppSettingsRepository;Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementAuthorizer;Lcom/darkdeveloper/kawaiianimes/data/ads/AdManager;Lcom/darkdeveloper/kawaiianimes/data/cache/AppCacheManager;)V", "settings", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/darkdeveloper/kawaiianimes/domain/model/AppSettings;", "getSettings", "()Lkotlinx/coroutines/flow/StateFlow;", "canUsePremiumServer", "", "getCanUsePremiumServer", "appVersion", "", "getAppVersion", "()Ljava/lang/String;", "supportsEpisodeCache", "getSupportsEpisodeCache", "()Z", "_cacheUsage", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/darkdeveloper/kawaiianimes/data/cache/CacheUsage;", "cacheUsage", "getCacheUsage", "_cacheBusy", "cacheBusy", "getCacheBusy", "_cacheMessage", "cacheMessage", "getCacheMessage", "refreshCacheUsage", "", "dismissCacheMessage", "setTotalCacheSize", "sizeMb", "", "clearEpisodeCache", "clearAppCache", "cacheAction", "action", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "(Lkotlin/jvm/functions/Function1;)V", "log", "Lco/touchlab/kermit/Logger;", "onCleared", "setAutoPlayNextEpisode", "enabled", "setShowCountdownOverlay", "setCountdownDuration", "seconds", "setBrightnessGestureEnabled", "setVolumeGestureEnabled", "setPreferredServer", "server", "setPreferredLanguage", "languageCode", "setEnableDoH", "setDnsProvider", "provider", "setChristmasEffectsEnabled", "setShowBibleVerses", "show", "setChristmasSnowAnimated", "animated", "setPersonalizedAdsEnabled", "setEpisodeAdFrequency", "frequency", "Lcom/darkdeveloper/kawaiianimes/domain/model/EpisodeAdFrequency;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nSettingsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SettingsViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/settings/SettingsViewModel\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,188:1\n102#2,2:189\n104#2:200\n102#2,2:201\n104#2:212\n133#2,2:213\n135#2:224\n31#3,9:191\n31#3,9:203\n31#3,9:215\n*S KotlinDebug\n*F\n+ 1 SettingsViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/settings/SettingsViewModel\n*L\n102#1:189,2\n102#1:200\n107#1:201,2\n107#1:212\n136#1:213,2\n136#1:224\n102#1:191,9\n107#1:203,9\n136#1:215,9\n*E\n"})
public final class SettingsViewModel
extends ViewModel {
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

    /*
     * WARNING - void declaration
     */
    public SettingsViewModel(AppSettingsRepository settingsRepository, SessionManager sessionManager, PremiumEntitlementAuthorizer premiumEntitlement, AdManager adManager, AppCacheManager cacheManager) {
        void var2_2;
        void var1_1;
        void var3_3;
        Intrinsics.checkNotNullParameter((Object)settingsRepository, (String)"settingsRepository");
        Intrinsics.checkNotNullParameter((Object)sessionManager, (String)"sessionManager");
        Intrinsics.checkNotNullParameter((Object)premiumEntitlement, (String)"premiumEntitlement");
        Intrinsics.checkNotNullParameter((Object)adManager, (String)"adManager");
        Intrinsics.checkNotNullParameter((Object)cacheManager, (String)"cacheManager");
        this.settingsRepository = settingsRepository;
        this.sessionManager = sessionManager;
        this.premiumEntitlement = var3_3;
        this.adManager = adManager;
        this.cacheManager = cacheManager;
        this.settings = FlowKt.stateIn(this.settingsRepository.observeSettings(), (CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), (SharingStarted)SharingStarted.Companion.WhileSubscribed$default((SharingStarted.Companion)SharingStarted.Companion, (long)5000L, (long)0L, (int)2, null), (Object)AppSettings.Companion.getDEFAULT());
        this.canUsePremiumServer = this.premiumEntitlement.isPremium();
        this.appVersion = UpdateChecker_desktopKt.getAppVersionName() + " (" + UpdateChecker_desktopKt.getAppVersionCode() + ")";
        this.supportsEpisodeCache = this.cacheManager.getSupportsEpisodeCache();
        this._cacheUsage = StateFlowKt.MutableStateFlow(null);
        this.cacheUsage = FlowKt.asStateFlow(this._cacheUsage);
        this._cacheBusy = StateFlowKt.MutableStateFlow((Object)Boolean.FALSE);
        this.cacheBusy = FlowKt.asStateFlow(this._cacheBusy);
        this._cacheMessage = StateFlowKt.MutableStateFlow(null);
        this.cacheMessage = FlowKt.asStateFlow(this._cacheMessage);
        Logger $this$iv = this.log = Logger.Companion.withTag("SettingsVM");
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Info;
        var1_1.getConfig().getMinSeverity().compareTo((Enum)var2_2);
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

    public final void refreshCacheUsage() {
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            private MutableStateFlow L$0$5f790d9c;
            private int label;
            private /* synthetic */ SettingsViewModel this$0;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                super(2, (Continuation)var2_2);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var3_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.L$0$5f790d9c = var2_3 = SettingsViewModel.access$get_cacheUsage$p(this.this$0);
                        this.label = 1;
                        v0 = SettingsViewModel.access$getCacheManager$p(this.this$0).usage((Continuation<? super CacheUsage>)((Continuation)this));
                        ** if (v0 != var3_2) goto lbl11
lbl10:
                        // 1 sources

                        return var3_2;
lbl11:
                        // 1 sources

                        ** GOTO lbl17
                    }
                    case 1: {
                        var2_3 = this.L$0$5f790d9c;
                        try {
                            ResultKt.throwOnFailure((Object)$result);
                            v0 = var1_1;
lbl17:
                            // 2 sources

                            var2_3.setValue(v0);
                        }
                        catch (CancellationException v1) {
                            var1_1 = v1;
                            throw v1;
                        }
                        catch (Exception v2) {
                            SettingsViewModel.access$get_cacheMessage$p(this.this$0).setValue((Object)"No se pudo consultar el espacio de cach\u00e9.");
                        }
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    public final void dismissCacheMessage() {
        this._cacheMessage.setValue(null);
    }

    /*
     * WARNING - void declaration
     */
    public final void setTotalCacheSize(int sizeMb) {
        void var1_1;
        this.cacheAction((Function1<? super Continuation<? super String>, ? extends Object>)((Function1)new Function1<Continuation<? super String>, Object>(this, (int)var1_1, null){
            private int label;
            private /* synthetic */ SettingsViewModel this$0;
            private /* synthetic */ int $sizeMb;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$sizeMb = var2_2;
                super(1, (Continuation)var3_3);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        if (SettingsViewModel.access$getCacheManager$p(this.this$0).setTotalLimit(this.$sizeMb, (Continuation<? super Unit>)((Continuation)this)) == var2_2) {
                            return var2_2;
                        }
                        ** GOTO lbl11
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
lbl11:
                        // 2 sources

                        this.label = 2;
                        if (SettingsViewModel.access$getSettingsRepository$p(this.this$0).updateTotalCacheSize(this.$sizeMb, (Continuation<? super Unit>)((Continuation)this)) == var2_2) {
                            return var2_2;
                        }
                        ** GOTO lbl17
                    }
                    case 2: {
                        ResultKt.throwOnFailure((Object)var1_1);
lbl17:
                        // 2 sources

                        return "L\u00edmite de cach\u00e9 actualizado.";
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Continuation<?> $completion) {
                void var1_1;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(Continuation<? super String> p1) {
                void var1_1;
                return (this.create((Continuation)var1_1)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    public final void clearEpisodeCache() {
        this.cacheAction((Function1<? super Continuation<? super String>, ? extends Object>)((Function1)new Function1<Continuation<? super String>, Object>(this, null){
            private int label;
            private /* synthetic */ SettingsViewModel this$0;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                super(1, (Continuation)var2_2);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        if (SettingsViewModel.access$getCacheManager$p(this.this$0).clearEpisodes((Continuation<? super Unit>)((Continuation)this)) != object) return "Cach\u00e9 de episodios eliminada.";
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        ResultKt.throwOnFailure((Object)var1_1);
                        return "Cach\u00e9 de episodios eliminada.";
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Continuation<?> $completion) {
                void var1_1;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(Continuation<? super String> p1) {
                void var1_1;
                return (this.create((Continuation)var1_1)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    public final void clearAppCache() {
        this.cacheAction((Function1<? super Continuation<? super String>, ? extends Object>)((Function1)new Function1<Continuation<? super String>, Object>(this, null){
            private int label;
            private /* synthetic */ SettingsViewModel this$0;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                super(1, (Continuation)var2_2);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        if (SettingsViewModel.access$getCacheManager$p(this.this$0).clearApp((Continuation<? super Unit>)((Continuation)this)) != object) return "Cach\u00e9 de im\u00e1genes eliminada.";
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        ResultKt.throwOnFailure((Object)var1_1);
                        return "Cach\u00e9 de im\u00e1genes eliminada.";
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Continuation<?> $completion) {
                void var1_1;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(Continuation<? super String> p1) {
                void var1_1;
                return (this.create((Continuation)var1_1)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * WARNING - void declaration
     */
    private final void cacheAction(Function1<? super Continuation<? super String>, ? extends Object> action) {
        void var1_1;
        if (((Boolean)this._cacheBusy.getValue()).booleanValue()) {
            return;
        }
        this._cacheBusy.setValue((Object)Boolean.TRUE);
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (Function1<? super Continuation<? super String>, ? extends Object>)var1_1, null){
            private MutableStateFlow L$0$5f790d9c;
            private int label;
            private /* synthetic */ SettingsViewModel this$0;
            private /* synthetic */ Function1<Continuation<? super String>, Object> $action;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$action = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
             * Unable to fully structure code
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public final Object invokeSuspend(Object $result) {
                var3_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        try {
                            this.L$0$5f790d9c = var2_6 = SettingsViewModel.access$get_cacheMessage$p(this.this$0);
                            this.label = 1;
                            v0 = this.$action.invoke((Object)this);
                            v1 = v0;
                        }
                        catch (CancellationException v2) {
                            $result = v2;
                            throw v2;
                            catch (Exception e) {
                                var2_6 = SettingsViewModel.access$getLog$p(this.this$0);
                                (Throwable)e;
                                $this$iv.getTag();
                                e = (BaseLogger)$this$iv;
                                severity$iv$iv = Severity.Error;
                                var1_3.getConfig().getMinSeverity().compareTo((Enum)var2_6);
                                SettingsViewModel.access$get_cacheMessage$p(this.this$0).setValue((Object)"No se pudo completar la operaci\u00f3n. Int\u00e9ntalo de nuevo.");
                                return Unit.INSTANCE;
                            }
                        }
                        if (v0 == var3_5) {
                            return var3_5;
                        }
                        ** GOTO lbl36
                    }
                    case 1: {
                        var2_6 = this.L$0$5f790d9c;
                        {
                            ResultKt.throwOnFailure((Object)$result);
                            v1 = $result;
lbl36:
                            // 2 sources

                            var2_6.setValue(v1);
                            this.L$0$5f790d9c = var2_6 = SettingsViewModel.access$get_cacheUsage$p(this.this$0);
                            this.label = 2;
                            v3 = SettingsViewModel.access$getCacheManager$p(this.this$0).usage((Continuation<? super CacheUsage>)((Continuation)this));
                            ** if (v3 != var3_5) goto lbl42
                        }
lbl41:
                        // 1 sources

                        return var3_5;
lbl42:
                        // 1 sources

                        ** GOTO lbl47
                    }
                    case 2: {
                        var2_6 = this.L$0$5f790d9c;
                        {
                            ResultKt.throwOnFailure((Object)$result);
                            v3 = $result;
lbl47:
                            // 2 sources

                            var2_6.setValue(v3);
                        }
                        SettingsViewModel.access$get_cacheBusy$p(this.this$0).setValue((Object)Boxing.boxBoolean((boolean)false));
                        return Unit.INSTANCE;
                    }
                }
                finally {
                    SettingsViewModel.access$get_cacheBusy$p(this.this$0).setValue((Object)Boxing.boxBoolean((boolean)false));
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    /*
     * WARNING - void declaration
     */
    protected final void onCleared() {
        void var2_2;
        void var1_1;
        super.onCleared();
        Logger $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Info;
        var1_1.getConfig().getMinSeverity().compareTo((Enum)var2_2);
    }

    /*
     * WARNING - void declaration
     */
    public final void setAutoPlayNextEpisode(boolean enabled) {
        void var1_1;
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (boolean)var1_1, null){
            private int label;
            private /* synthetic */ SettingsViewModel this$0;
            private /* synthetic */ boolean $enabled;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$enabled = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        if (SettingsViewModel.access$getSettingsRepository$p(this.this$0).updateAutoPlay(this.$enabled, (Continuation<? super Unit>)((Continuation)this)) != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        ResultKt.throwOnFailure((Object)var1_1);
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    /*
     * WARNING - void declaration
     */
    public final void setShowCountdownOverlay(boolean enabled) {
        void var1_1;
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (boolean)var1_1, null){
            private int label;
            private /* synthetic */ SettingsViewModel this$0;
            private /* synthetic */ boolean $enabled;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$enabled = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        if (AppSettingsRepository.updateCountdown$default(SettingsViewModel.access$getSettingsRepository$p(this.this$0), this.$enabled, null, (Continuation)this, 2, null) != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        ResultKt.throwOnFailure((Object)var1_1);
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    /*
     * WARNING - void declaration
     */
    public final void setCountdownDuration(int seconds) {
        void var1_1;
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (int)var1_1, null){
            private int label;
            private /* synthetic */ SettingsViewModel this$0;
            private /* synthetic */ int $seconds;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$seconds = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        if (SettingsViewModel.access$getSettingsRepository$p(this.this$0).updateCountdown(((AppSettings)this.this$0.getSettings().getValue()).getShowCountdownOverlay(), Boxing.boxInt((int)this.$seconds), (Continuation<? super Unit>)((Continuation)this)) != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        ResultKt.throwOnFailure((Object)var1_1);
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    /*
     * WARNING - void declaration
     */
    public final void setBrightnessGestureEnabled(boolean enabled) {
        void var1_1;
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (boolean)var1_1, null){
            private int label;
            private /* synthetic */ SettingsViewModel this$0;
            private /* synthetic */ boolean $enabled;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$enabled = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        if (SettingsViewModel.access$getSettingsRepository$p(this.this$0).updateBrightnessGesture(this.$enabled, (Continuation<? super Unit>)((Continuation)this)) != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        ResultKt.throwOnFailure((Object)var1_1);
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    /*
     * WARNING - void declaration
     */
    public final void setVolumeGestureEnabled(boolean enabled) {
        void var1_1;
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (boolean)var1_1, null){
            private int label;
            private /* synthetic */ SettingsViewModel this$0;
            private /* synthetic */ boolean $enabled;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$enabled = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        if (SettingsViewModel.access$getSettingsRepository$p(this.this$0).updateVolumeGesture(this.$enabled, (Continuation<? super Unit>)((Continuation)this)) != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        ResultKt.throwOnFailure((Object)var1_1);
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    /*
     * WARNING - void declaration
     */
    public final void setPreferredServer(String server) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)server, (String)"server");
        if (!ServerAccessPolicy.INSTANCE.isServerAllowed(server, this.sessionManager.isLoggedIn(), (Boolean)this.canUsePremiumServer.getValue())) {
            void var2_2;
            Logger $this$iv = this.log;
            $this$iv.getTag();
            $this$iv = (BaseLogger)$this$iv;
            Severity severity$iv$iv = Severity.Warn;
            var1_1.getConfig().getMinSeverity().compareTo((Enum)var2_2);
            return;
        }
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (String)var1_1, null){
            private int label;
            private /* synthetic */ SettingsViewModel this$0;
            private /* synthetic */ String $server;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$server = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        if (SettingsViewModel.access$getSettingsRepository$p(this.this$0).updatePreferredServer(this.$server, (Continuation<? super Unit>)((Continuation)this)) != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        ResultKt.throwOnFailure((Object)var1_1);
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    /*
     * WARNING - void declaration
     */
    public final void setPreferredLanguage(String languageCode) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)languageCode, (String)"languageCode");
        if (!AppSettings.Companion.getLANGUAGE_OPTIONS().contains(languageCode)) {
            return;
        }
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (String)var1_1, null){
            private int label;
            private /* synthetic */ SettingsViewModel this$0;
            private /* synthetic */ String $languageCode;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$languageCode = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        if (SettingsViewModel.access$getSettingsRepository$p(this.this$0).updatePreferredLanguage(this.$languageCode, (Continuation<? super Unit>)((Continuation)this)) != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        ResultKt.throwOnFailure((Object)var1_1);
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    /*
     * WARNING - void declaration
     */
    public final void setEnableDoH(boolean enabled) {
        void var1_1;
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (boolean)var1_1, null){
            private int label;
            private /* synthetic */ SettingsViewModel this$0;
            private /* synthetic */ boolean $enabled;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$enabled = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        if (AppSettingsRepository.updateDoH$default(SettingsViewModel.access$getSettingsRepository$p(this.this$0), this.$enabled, null, (Continuation)this, 2, null) != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        ResultKt.throwOnFailure((Object)var1_1);
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    /*
     * WARNING - void declaration
     */
    public final void setDnsProvider(String provider) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)provider, (String)"provider");
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (String)var1_1, null){
            private int label;
            private /* synthetic */ SettingsViewModel this$0;
            private /* synthetic */ String $provider;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$provider = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        if (SettingsViewModel.access$getSettingsRepository$p(this.this$0).updateDoH(((AppSettings)this.this$0.getSettings().getValue()).getEnableDoH(), this.$provider, (Continuation<? super Unit>)((Continuation)this)) != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        ResultKt.throwOnFailure((Object)var1_1);
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    /*
     * WARNING - void declaration
     */
    public final void setChristmasEffectsEnabled(boolean enabled) {
        void var1_1;
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (boolean)var1_1, null){
            private int label;
            private /* synthetic */ SettingsViewModel this$0;
            private /* synthetic */ boolean $enabled;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$enabled = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        if (AppSettingsRepository.updateChristmasEffects$default(SettingsViewModel.access$getSettingsRepository$p(this.this$0), this.$enabled, null, (Continuation)this, 2, null) != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        ResultKt.throwOnFailure((Object)var1_1);
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    /*
     * WARNING - void declaration
     */
    public final void setShowBibleVerses(boolean show) {
        void var1_1;
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (boolean)var1_1, null){
            private int label;
            private /* synthetic */ SettingsViewModel this$0;
            private /* synthetic */ boolean $show;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$show = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        if (SettingsViewModel.access$getSettingsRepository$p(this.this$0).updateShowBibleVerses(this.$show, (Continuation<? super Unit>)((Continuation)this)) != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        ResultKt.throwOnFailure((Object)var1_1);
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    /*
     * WARNING - void declaration
     */
    public final void setChristmasSnowAnimated(boolean animated) {
        void var1_1;
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (boolean)var1_1, null){
            private int label;
            private /* synthetic */ SettingsViewModel this$0;
            private /* synthetic */ boolean $animated;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$animated = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        if (SettingsViewModel.access$getSettingsRepository$p(this.this$0).updateChristmasEffects(((AppSettings)this.this$0.getSettings().getValue()).getChristmasEffectsEnabled(), Boxing.boxBoolean((boolean)this.$animated), (Continuation<? super Unit>)((Continuation)this)) != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        ResultKt.throwOnFailure((Object)var1_1);
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    /*
     * WARNING - void declaration
     */
    public final void setPersonalizedAdsEnabled(boolean enabled) {
        void var1_1;
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (boolean)var1_1, null){
            private int label;
            private /* synthetic */ SettingsViewModel this$0;
            private /* synthetic */ boolean $enabled;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$enabled = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        if (SettingsViewModel.access$getSettingsRepository$p(this.this$0).updatePersonalizedAds(this.$enabled, (Continuation<? super Unit>)((Continuation)this)) != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        ResultKt.throwOnFailure((Object)var1_1);
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    /*
     * WARNING - void declaration
     */
    public final void setEpisodeAdFrequency(EpisodeAdFrequency frequency) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)((Object)frequency), (String)"frequency");
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (EpisodeAdFrequency)var1_1, null){
            private int label;
            private /* synthetic */ SettingsViewModel this$0;
            private /* synthetic */ EpisodeAdFrequency $frequency;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$frequency = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        if (SettingsViewModel.access$getSettingsRepository$p(this.this$0).updateEpisodeAdFrequency(this.$frequency, (Continuation<? super Unit>)((Continuation)this)) != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        ResultKt.throwOnFailure((Object)var1_1);
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    public static final /* synthetic */ MutableStateFlow access$get_cacheUsage$p(SettingsViewModel $this) {
        return $this._cacheUsage;
    }

    public static final /* synthetic */ AppCacheManager access$getCacheManager$p(SettingsViewModel $this) {
        return $this.cacheManager;
    }

    public static final /* synthetic */ MutableStateFlow access$get_cacheMessage$p(SettingsViewModel $this) {
        return $this._cacheMessage;
    }

    public static final /* synthetic */ AppSettingsRepository access$getSettingsRepository$p(SettingsViewModel $this) {
        return $this.settingsRepository;
    }

    public static final /* synthetic */ Logger access$getLog$p(SettingsViewModel $this) {
        return $this.log;
    }

    public static final /* synthetic */ MutableStateFlow access$get_cacheBusy$p(SettingsViewModel $this) {
        return $this._cacheBusy;
    }
}

