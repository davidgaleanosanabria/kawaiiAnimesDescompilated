/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.data.ads;

import com.darkdeveloper.kawaiianimes.data.ads.EpisodeAdDecision;
import com.darkdeveloper.kawaiianimes.domain.model.EpisodeAdFrequency;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a@\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0000\u00a8\u0006\u000b"}, d2={"decideEpisodeAd", "Lcom/darkdeveloper/kawaiianimes/data/ads/EpisodeAdDecision;", "frequency", "Lcom/darkdeveloper/kawaiianimes/domain/model/EpisodeAdFrequency;", "adBlockerDetected", "", "isPremium", "adRewarded", "isGateRewarded", "pointUnlocked", "showAdNext", "KawaiiAnimesKMP:composeApp"})
public final class AdDisplayPolicyKt {
    /*
     * WARNING - void declaration
     */
    public static final EpisodeAdDecision decideEpisodeAd(EpisodeAdFrequency frequency, boolean adBlockerDetected, boolean isPremium2, boolean adRewarded, boolean isGateRewarded, boolean pointUnlocked, boolean showAdNext) {
        EpisodeAdFrequency episodeAdFrequency;
        void var3_3;
        void var2_2;
        boolean bl;
        Intrinsics.checkNotNullParameter((Object)((Object)frequency), (String)"frequency");
        if (!(bl = !bl && var2_2 == false && var3_3 == false && !isGateRewarded && !pointUnlocked)) {
            return EpisodeAdDecision.EXEMPT;
        }
        if (episodeAdFrequency == EpisodeAdFrequency.EVERY_EPISODE) {
            return EpisodeAdDecision.SHOW;
        }
        if (showAdNext) {
            return EpisodeAdDecision.SHOW;
        }
        return EpisodeAdDecision.SKIP_ALTERNATE_TURN;
    }
}

