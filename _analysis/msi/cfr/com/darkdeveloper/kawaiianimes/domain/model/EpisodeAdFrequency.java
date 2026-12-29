/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 */
package com.darkdeveloper.kawaiianimes.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/model/EpisodeAdFrequency;", "", "<init>", "(Ljava/lang/String;I)V", "EVERY_EPISODE", "EVERY_TWO_EPISODES", "KawaiiAnimesKMP:composeApp"})
public final class EpisodeAdFrequency
extends Enum<EpisodeAdFrequency> {
    public static final /* enum */ EpisodeAdFrequency EVERY_EPISODE = new EpisodeAdFrequency();
    public static final /* enum */ EpisodeAdFrequency EVERY_TWO_EPISODES = new EpisodeAdFrequency();
    private static final /* synthetic */ EpisodeAdFrequency[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private EpisodeAdFrequency() {
        void var2_2;
        void var1_1;
    }

    public static EpisodeAdFrequency[] values() {
        return (EpisodeAdFrequency[])$VALUES.clone();
    }

    public static EpisodeAdFrequency valueOf(String value) {
        String string2;
        return Enum.valueOf(EpisodeAdFrequency.class, string2);
    }

    public static EnumEntries<EpisodeAdFrequency> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ EpisodeAdFrequency[] $values() {
        EpisodeAdFrequency[] episodeAdFrequencyArray = new EpisodeAdFrequency[2];
        EpisodeAdFrequency[] episodeAdFrequencyArray2 = episodeAdFrequencyArray;
        episodeAdFrequencyArray[0] = EVERY_EPISODE;
        episodeAdFrequencyArray2[1] = EVERY_TWO_EPISODES;
        return episodeAdFrequencyArray2;
    }

    static {
        EpisodeAdFrequency[] episodeAdFrequencyArray = new EpisodeAdFrequency[2];
        EpisodeAdFrequency[] episodeAdFrequencyArray2 = episodeAdFrequencyArray;
        episodeAdFrequencyArray[0] = EVERY_EPISODE;
        episodeAdFrequencyArray2[1] = EVERY_TWO_EPISODES;
        $VALUES = episodeAdFrequencyArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])episodeAdFrequencyArray2);
    }
}

