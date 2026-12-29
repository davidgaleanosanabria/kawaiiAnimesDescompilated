/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.player.viewmodel;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\bR\u001c\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/EpisodeCompletionWriteGate;", "", "<init>", "()V", "completedEpisode", "Lkotlin/Pair;", "", "shouldWrite", "", "animeId", "episodeNumber", "isEnded", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class EpisodeCompletionWriteGate {
    private Pair<Integer, Integer> completedEpisode;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public final boolean shouldWrite(int animeId, int episodeNumber, boolean isEnded) {
        void var1_2;
        void var3_4;
        void var2_3;
        Pair episodeKey = TuplesKt.to((Object)animeId, (Object)((int)var2_3));
        if (var3_4 == false) {
            if (Intrinsics.areEqual(this.completedEpisode, (Object)episodeKey)) {
                this.completedEpisode = null;
            }
            return false;
        }
        if (Intrinsics.areEqual(this.completedEpisode, (Object)episodeKey)) {
            return false;
        }
        this.completedEpisode = var1_2;
        return true;
    }
}

