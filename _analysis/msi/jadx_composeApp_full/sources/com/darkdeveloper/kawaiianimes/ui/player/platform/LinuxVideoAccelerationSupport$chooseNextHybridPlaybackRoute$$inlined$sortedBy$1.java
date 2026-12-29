package com.darkdeveloper.kawaiianimes.ui.player.platform;

import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Comparisons.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/LinuxVideoAccelerationSupport$chooseNextHybridPlaybackRoute$$inlined$sortedBy$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 816)
@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 LinuxVideoAccelerationSupport.kt\ncom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxVideoAccelerationSupport\n*L\n1#1,325:1\n405#2:326\n*E\n"})
public final class LinuxVideoAccelerationSupport$chooseNextHybridPlaybackRoute$$inlined$sortedBy$1<T> implements Comparator {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        LinuxGpuPlaybackRoute route = (LinuxGpuPlaybackRoute) t2;
        return ComparisonsKt.compareValues(Integer.valueOf(((LinuxGpuPlaybackRoute) t).getVendor() == LinuxGpuVendor.NVIDIA ? 1 : 0), Integer.valueOf(route.getVendor() == LinuxGpuVendor.NVIDIA ? 1 : 0));
    }
}
