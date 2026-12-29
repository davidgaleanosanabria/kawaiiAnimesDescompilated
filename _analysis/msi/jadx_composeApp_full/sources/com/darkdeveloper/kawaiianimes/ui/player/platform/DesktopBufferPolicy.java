package com.darkdeveloper.kawaiianimes.ui.player.platform;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmField;

/* JADX INFO: compiled from: DesktopBufferPolicy.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/DesktopBufferPolicy.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bÊ\u0001\f\b\n\u0012\b\b\u000b\u0012\u0004\b\u0003\u0010\u0002¨\u0006\t"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopBufferPolicy;", "", "<init>", "()V", "options", "", "", "getOptions", "()Ljava/util/Map;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopBufferPolicy {
    public static final DesktopBufferPolicy INSTANCE = new DesktopBufferPolicy();
    private static final Map<String, String> options = MapsKt.linkedMapOf(new Pair[]{TuplesKt.to("cache", "yes"), TuplesKt.to("demuxer-max-bytes", "100M"), TuplesKt.to("demuxer-max-back-bytes", "50M"), TuplesKt.to("demuxer-readahead-secs", "3"), TuplesKt.to("cache-secs", "60"), TuplesKt.to("cache-pause", "yes"), TuplesKt.to("cache-pause-initial", "no"), TuplesKt.to("cache-pause-wait", "5")});

    @JvmField
    private static int $stable;

    private DesktopBufferPolicy() {
    }

    public static Map<String, String> getOptions() {
        return options;
    }
}
