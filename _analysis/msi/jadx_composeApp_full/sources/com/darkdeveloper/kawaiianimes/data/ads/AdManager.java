package com.darkdeveloper.kawaiianimes.data.ads;

import androidx.compose.runtime.internal.StabilityInferred;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AdManager.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/ads/AdManager.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\tJt\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u00112\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00070\u00152\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00070\u00152\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u0011J\u0006\u0010\u001a\u001a\u00020\u0007J\u0006\u0010\u001b\u001a\u00020\tJ\u000e\u0010\u001c\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\u001dJ\u0006\u0010\u001e\u001a\u00020\u001fJ\u0012\u0010 \u001a\u00020\u00072\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\rJ\u0006\u0010\"\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b$\u0012\b\b%\u0012\u0004\b\u0003\u0010\u0000¨\u0006#"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/ads/AdManager;", "", "<init>", "()V", "log", "Lco/touchlab/kermit/Logger;", "setPersonalizedAdsEnabled", "", "enabled", "", "initialize", "isTestMode", "loadAd", "", "placement", "Lcom/darkdeveloper/kawaiianimes/data/ads/AdPlacement;", "onAdStarted", "Lkotlin/Function0;", "onRewardEarned", "onAdClosed", "onAdFailed", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/data/ads/AdFailure;", "onLoadStageChanged", "Lcom/darkdeveloper/kawaiianimes/data/ads/AdLoadStage;", "canShowAd", "tryShowIfReady", "hasAdInProgress", "awaitIdle", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "maxLoadAttempts", "", "reset", "token", "resetForRetry", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nAdManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdManager.kt\ncom/darkdeveloper/kawaiianimes/data/ads/AdManager\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,39:1\n71#2,2:40\n73#2:51\n31#3,9:42\n*S KotlinDebug\n*F\n+ 1 AdManager.kt\ncom/darkdeveloper/kawaiianimes/data/ads/AdManager\n*L\n16#1:40,2\n16#1:51\n16#1:42,9\n*E\n"})
public final class AdManager {
    private final Logger log = Logger.Companion.withTag("AdManager");

    @JvmField
    public static final int $stable = 8;

    public static void setPersonalizedAdsEnabled$1385ff() {
    }

    private static /* synthetic */ void initialize$default$185ac056(AdManager adManager, boolean z, int i) {
        BaseLogger baseLogger = adManager.log;
        baseLogger.getTag();
        BaseLogger baseLogger2 = baseLogger;
        baseLogger2.getConfig().getMinSeverity().compareTo(Severity.Debug);
    }

    private void initialize$1385ff() {
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug);
    }

    public static String loadAd(AdPlacement placement, Function0<Unit> onAdStarted, Function0<Unit> onRewardEarned, Function0<Unit> onAdClosed, Function1<? super AdFailure, Unit> onAdFailed, Function1<? super AdLoadStage, Unit> onLoadStageChanged, Function0<Boolean> canShowAd) {
        Intrinsics.checkNotNullParameter(placement, "placement");
        Intrinsics.checkNotNullParameter(onAdStarted, "onAdStarted");
        Intrinsics.checkNotNullParameter(onRewardEarned, "onRewardEarned");
        Intrinsics.checkNotNullParameter(onAdClosed, "onAdClosed");
        Intrinsics.checkNotNullParameter(onAdFailed, "onAdFailed");
        Intrinsics.checkNotNullParameter(onLoadStageChanged, "onLoadStageChanged");
        Intrinsics.checkNotNullParameter(canShowAd, "canShowAd");
        onAdFailed.invoke(AdFailure.LOAD);
        return "desktop_noop";
    }

    private static void tryShowIfReady() {
    }

    public static boolean hasAdInProgress() {
        return false;
    }

    public static int maxLoadAttempts() {
        return 5;
    }

    public static void reset$552c4e01() {
    }

    public static /* synthetic */ void reset$default$3ee082ea(AdManager adManager, String str, int i) {
    }

    public static void resetForRetry() {
    }

    private static final Unit loadAd$lambda$0(AdLoadStage it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    private static final boolean loadAd$lambda$1() {
        return true;
    }
}
