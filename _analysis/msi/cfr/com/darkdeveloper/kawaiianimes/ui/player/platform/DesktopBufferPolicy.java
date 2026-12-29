/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.JvmField
 */
package com.darkdeveloper.kawaiianimes.ui.player.platform;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmField;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00ca\u0001\f\b\n\u0012\b\b\u000b\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\t"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopBufferPolicy;", "", "<init>", "()V", "options", "", "", "getOptions", "()Ljava/util/Map;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class DesktopBufferPolicy {
    public static final DesktopBufferPolicy INSTANCE = new DesktopBufferPolicy();
    private static final Map<String, String> options;
    @JvmField
    private static int $stable;

    private DesktopBufferPolicy() {
    }

    public static Map<String, String> getOptions() {
        return options;
    }

    static {
        Pair[] pairArray = new Pair[8];
        Pair[] pairArray2 = pairArray;
        pairArray[0] = TuplesKt.to((Object)"cache", (Object)"yes");
        pairArray2[1] = TuplesKt.to((Object)"demuxer-max-bytes", (Object)"100M");
        pairArray2[2] = TuplesKt.to((Object)"demuxer-max-back-bytes", (Object)"50M");
        pairArray2[3] = TuplesKt.to((Object)"demuxer-readahead-secs", (Object)"3");
        pairArray2[4] = TuplesKt.to((Object)"cache-secs", (Object)"60");
        pairArray2[5] = TuplesKt.to((Object)"cache-pause", (Object)"yes");
        pairArray2[6] = TuplesKt.to((Object)"cache-pause-initial", (Object)"no");
        pairArray2[7] = TuplesKt.to((Object)"cache-pause-wait", (Object)"5");
        options = MapsKt.linkedMapOf((Pair[])pairArray2);
    }
}

