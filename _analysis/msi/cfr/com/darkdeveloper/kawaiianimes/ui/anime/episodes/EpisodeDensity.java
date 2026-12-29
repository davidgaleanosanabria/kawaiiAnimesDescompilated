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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B)\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012\u00a8\u0006\u0013"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeDensity;", "", "minTileDp", "", "heightDp", "gapDp", "maxColumns", "", "<init>", "(Ljava/lang/String;IFFFI)V", "getMinTileDp", "()F", "getHeightDp", "getGapDp", "getMaxColumns", "()I", "Comfortable", "Compact", "Dense", "KawaiiAnimesKMP:composeApp"})
public final class EpisodeDensity
extends Enum<EpisodeDensity> {
    private final float minTileDp;
    private final float heightDp;
    private final float gapDp;
    private final int maxColumns;
    public static final /* enum */ EpisodeDensity Comfortable = new EpisodeDensity(128.0f, 104.0f, 12.0f, 8);
    public static final /* enum */ EpisodeDensity Compact = new EpisodeDensity(92.0f, 70.0f, 10.0f, 11);
    public static final /* enum */ EpisodeDensity Dense = new EpisodeDensity(76.0f, 64.0f, 8.0f, 14);
    private static final /* synthetic */ EpisodeDensity[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private EpisodeDensity(float minTileDp, float heightDp, float gapDp, int maxColumns) {
        void var3_3;
        void var2_2;
        void var1_1;
        this.minTileDp = var3_3;
        this.heightDp = heightDp;
        this.gapDp = gapDp;
        this.maxColumns = maxColumns;
    }

    public final float getMinTileDp() {
        return this.minTileDp;
    }

    public final float getHeightDp() {
        return this.heightDp;
    }

    public final float getGapDp() {
        return this.gapDp;
    }

    public final int getMaxColumns() {
        return this.maxColumns;
    }

    public static EpisodeDensity[] values() {
        return (EpisodeDensity[])$VALUES.clone();
    }

    public static EpisodeDensity valueOf(String value) {
        String string2;
        return Enum.valueOf(EpisodeDensity.class, string2);
    }

    private static EnumEntries<EpisodeDensity> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ EpisodeDensity[] $values() {
        EpisodeDensity[] episodeDensityArray = new EpisodeDensity[3];
        EpisodeDensity[] episodeDensityArray2 = episodeDensityArray;
        episodeDensityArray[0] = Comfortable;
        episodeDensityArray2[1] = Compact;
        episodeDensityArray2[2] = Dense;
        return episodeDensityArray2;
    }

    static {
        EpisodeDensity[] episodeDensityArray = new EpisodeDensity[3];
        EpisodeDensity[] episodeDensityArray2 = episodeDensityArray;
        episodeDensityArray[0] = Comfortable;
        episodeDensityArray2[1] = Compact;
        episodeDensityArray2[2] = Dense;
        $VALUES = episodeDensityArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])episodeDensityArray2);
    }
}

