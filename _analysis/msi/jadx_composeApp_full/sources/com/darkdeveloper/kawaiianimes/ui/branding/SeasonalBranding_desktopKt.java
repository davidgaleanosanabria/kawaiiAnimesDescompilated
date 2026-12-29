package com.darkdeveloper.kawaiianimes.ui.branding;

import java.time.Month;
import java.time.ZonedDateTime;
import kotlin.Metadata;

/* JADX INFO: compiled from: SeasonalBranding.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/branding/SeasonalBranding_desktopKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0006\u0010\u0000\u001a\u00020\u0001\u001a\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u0004"}, d2 = {"isChristmasSeasonNow", "", "currentLocalCalendarDate", "Lcom/darkdeveloper/kawaiianimes/ui/branding/LocalCalendarDate;", "KawaiiAnimesKMP:composeApp"})
public final class SeasonalBranding_desktopKt {
    public static final boolean isChristmasSeasonNow() {
        return ZonedDateTime.now().getMonth() == Month.DECEMBER;
    }

    public static final LocalCalendarDate currentLocalCalendarDate() {
        ZonedDateTime now = ZonedDateTime.now();
        return new LocalCalendarDate(now.getYear(), now.getMonthValue(), now.getDayOfMonth());
    }
}
