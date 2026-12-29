/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.domain.cast;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u001e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0001\u00a8\u0006\u0006"}, d2={"castMediaKey", "", "animeId", "", "episodeNumber", "language", "KawaiiAnimesKMP:composeApp"})
public final class CastPlaybackStateKt {
    /*
     * WARNING - void declaration
     */
    public static final String castMediaKey(int animeId, int episodeNumber, String language) {
        void var2_2;
        void var1_1;
        int n;
        Intrinsics.checkNotNullParameter((Object)language, (String)"language");
        return n + ":" + (int)var1_1 + ":" + (String)var2_2;
    }
}

