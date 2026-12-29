/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 */
package com.darkdeveloper.kawaiianimes.ui.branding;

import com.darkdeveloper.kawaiianimes.ui.branding.LocalCalendarDate;
import java.time.Month;
import java.time.ZonedDateTime;
import kotlin.Metadata;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0006\u0010\u0000\u001a\u00020\u0001\u001a\u0006\u0010\u0002\u001a\u00020\u0003\u00a8\u0006\u0004"}, d2={"isChristmasSeasonNow", "", "currentLocalCalendarDate", "Lcom/darkdeveloper/kawaiianimes/ui/branding/LocalCalendarDate;", "KawaiiAnimesKMP:composeApp"})
public final class SeasonalBranding_desktopKt {
    public static final boolean isChristmasSeasonNow() {
        return ZonedDateTime.now().getMonth() == Month.DECEMBER;
    }

    /*
     * WARNING - void declaration
     */
    public static final LocalCalendarDate currentLocalCalendarDate() {
        void var0;
        ZonedDateTime now = ZonedDateTime.now();
        return new LocalCalendarDate(now.getYear(), now.getMonthValue(), var0.getDayOfMonth());
    }
}

