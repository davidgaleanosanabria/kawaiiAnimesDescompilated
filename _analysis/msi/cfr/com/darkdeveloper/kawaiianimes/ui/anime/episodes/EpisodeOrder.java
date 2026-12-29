/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 */
package com.darkdeveloper.kawaiianimes.ui.anime.episodes;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t\u00a8\u0006\n"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeOrder;", "", "label", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "Oldest", "Newest", "KawaiiAnimesKMP:composeApp"})
public final class EpisodeOrder
extends Enum<EpisodeOrder> {
    private final String label;
    public static final /* enum */ EpisodeOrder Oldest = new EpisodeOrder("Primero el 1");
    public static final /* enum */ EpisodeOrder Newest = new EpisodeOrder("M\u00e1s nuevos");
    private static final /* synthetic */ EpisodeOrder[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private EpisodeOrder(String label) {
        void var3_3;
        void var2_2;
        void var1_1;
        this.label = var3_3;
    }

    public final String getLabel() {
        return this.label;
    }

    public static EpisodeOrder[] values() {
        return (EpisodeOrder[])$VALUES.clone();
    }

    public static EpisodeOrder valueOf(String value) {
        String string2;
        return Enum.valueOf(EpisodeOrder.class, string2);
    }

    private static EnumEntries<EpisodeOrder> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ EpisodeOrder[] $values() {
        EpisodeOrder[] episodeOrderArray = new EpisodeOrder[2];
        EpisodeOrder[] episodeOrderArray2 = episodeOrderArray;
        episodeOrderArray[0] = Oldest;
        episodeOrderArray2[1] = Newest;
        return episodeOrderArray2;
    }

    static {
        EpisodeOrder[] episodeOrderArray = new EpisodeOrder[2];
        EpisodeOrder[] episodeOrderArray2 = episodeOrderArray;
        episodeOrderArray[0] = Oldest;
        episodeOrderArray2[1] = Newest;
        $VALUES = episodeOrderArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])episodeOrderArray2);
    }
}

