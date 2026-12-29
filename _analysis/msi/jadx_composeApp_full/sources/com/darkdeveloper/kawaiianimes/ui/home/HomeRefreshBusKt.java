package com.darkdeveloper.kawaiianimes.ui.home;

import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: HomeRefreshBus.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/HomeRefreshBusKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u001a\u001d\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"relativeUpdateLabel", "", "lastUpdatedAt", "", "nowMs", "(Ljava/lang/Long;J)Ljava/lang/String;", "KawaiiAnimesKMP:composeApp"})
public final class HomeRefreshBusKt {
    public static final String relativeUpdateLabel(Long lastUpdatedAt, long nowMs) {
        if (lastUpdatedAt == null) {
            return "Sin actualizar";
        }
        long minutes = RangesKt.coerceAtLeast((nowMs - lastUpdatedAt.longValue()) / 60000, 0L);
        if (minutes < 1) {
            return "Actualizado ahora";
        }
        if (minutes < 60) {
            return "Hace " + minutes + " min";
        }
        if (minutes < 1440) {
            return "Hace " + (minutes / 60) + " h";
        }
        return "Hace " + (minutes / 1440) + " d";
    }
}
