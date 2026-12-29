/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.ranges.RangesKt
 */
package com.darkdeveloper.kawaiianimes.ui.home;

import kotlin.Metadata;
import kotlin.ranges.RangesKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u001a\u001d\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005\u00a8\u0006\u0006"}, d2={"relativeUpdateLabel", "", "lastUpdatedAt", "", "nowMs", "(Ljava/lang/Long;J)Ljava/lang/String;", "KawaiiAnimesKMP:composeApp"})
public final class HomeRefreshBusKt {
    /*
     * WARNING - void declaration
     */
    public static final String relativeUpdateLabel(Long lastUpdatedAt, long nowMs) {
        void var3_2;
        Long l;
        void var1_1;
        if (lastUpdatedAt == null) {
            return "Sin actualizar";
        }
        long minutes = RangesKt.coerceAtLeast((long)((var1_1 - l) / 60000L), (long)0L);
        if (minutes < 1L) {
            return "Actualizado ahora";
        }
        if (minutes < 60L) {
            return "Hace " + minutes + " min";
        }
        if (minutes < 1440L) {
            return "Hace " + minutes / 60L + " h";
        }
        return "Hace " + (long)(var3_2 / 1440L) + " d";
    }
}

