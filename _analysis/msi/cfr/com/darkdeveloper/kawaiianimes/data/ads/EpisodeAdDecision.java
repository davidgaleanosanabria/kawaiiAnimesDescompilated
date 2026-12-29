/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 */
package com.darkdeveloper.kawaiianimes.data.ads;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/ads/EpisodeAdDecision;", "", "<init>", "(Ljava/lang/String;I)V", "SHOW", "SKIP_ALTERNATE_TURN", "EXEMPT", "KawaiiAnimesKMP:composeApp"})
public final class EpisodeAdDecision
extends Enum<EpisodeAdDecision> {
    public static final /* enum */ EpisodeAdDecision SHOW = new EpisodeAdDecision();
    public static final /* enum */ EpisodeAdDecision SKIP_ALTERNATE_TURN = new EpisodeAdDecision();
    public static final /* enum */ EpisodeAdDecision EXEMPT = new EpisodeAdDecision();
    private static final /* synthetic */ EpisodeAdDecision[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private EpisodeAdDecision() {
        void var2_2;
        void var1_1;
    }

    public static EpisodeAdDecision[] values() {
        return (EpisodeAdDecision[])$VALUES.clone();
    }

    public static EpisodeAdDecision valueOf(String value) {
        String string2;
        return Enum.valueOf(EpisodeAdDecision.class, string2);
    }

    private static EnumEntries<EpisodeAdDecision> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ EpisodeAdDecision[] $values() {
        EpisodeAdDecision[] episodeAdDecisionArray = new EpisodeAdDecision[3];
        EpisodeAdDecision[] episodeAdDecisionArray2 = episodeAdDecisionArray;
        episodeAdDecisionArray[0] = SHOW;
        episodeAdDecisionArray2[1] = SKIP_ALTERNATE_TURN;
        episodeAdDecisionArray2[2] = EXEMPT;
        return episodeAdDecisionArray2;
    }

    static {
        EpisodeAdDecision[] episodeAdDecisionArray = new EpisodeAdDecision[3];
        EpisodeAdDecision[] episodeAdDecisionArray2 = episodeAdDecisionArray;
        episodeAdDecisionArray[0] = SHOW;
        episodeAdDecisionArray2[1] = SKIP_ALTERNATE_TURN;
        episodeAdDecisionArray2[2] = EXEMPT;
        $VALUES = episodeAdDecisionArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])episodeAdDecisionArray2);
    }
}

