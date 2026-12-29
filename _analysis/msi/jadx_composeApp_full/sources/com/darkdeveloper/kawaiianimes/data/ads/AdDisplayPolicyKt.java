package com.darkdeveloper.kawaiianimes.data.ads;

import com.darkdeveloper.kawaiianimes.domain.model.EpisodeAdFrequency;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AdDisplayPolicy.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/ads/AdDisplayPolicyKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a@\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0000¨\u0006\u000b"}, d2 = {"decideEpisodeAd", "Lcom/darkdeveloper/kawaiianimes/data/ads/EpisodeAdDecision;", "frequency", "Lcom/darkdeveloper/kawaiianimes/domain/model/EpisodeAdFrequency;", "adBlockerDetected", "", "isPremium", "adRewarded", "isGateRewarded", "pointUnlocked", "showAdNext", "KawaiiAnimesKMP:composeApp"})
public final class AdDisplayPolicyKt {
    public static final EpisodeAdDecision decideEpisodeAd(EpisodeAdFrequency frequency, boolean adBlockerDetected, boolean isPremium, boolean adRewarded, boolean isGateRewarded, boolean pointUnlocked, boolean showAdNext) {
        Intrinsics.checkNotNullParameter(frequency, "frequency");
        if (!((adBlockerDetected || isPremium || adRewarded || isGateRewarded || pointUnlocked) ? false : true)) {
            return EpisodeAdDecision.EXEMPT;
        }
        if (frequency == EpisodeAdFrequency.EVERY_EPISODE) {
            return EpisodeAdDecision.SHOW;
        }
        if (showAdNext) {
            return EpisodeAdDecision.SHOW;
        }
        return EpisodeAdDecision.SKIP_ALTERNATE_TURN;
    }
}
