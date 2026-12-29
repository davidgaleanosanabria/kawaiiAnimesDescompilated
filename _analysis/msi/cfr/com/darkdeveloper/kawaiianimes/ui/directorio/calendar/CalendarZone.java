/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 */
package com.darkdeveloper.kawaiianimes.ui.directorio.calendar;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarZone;", "", "<init>", "(Ljava/lang/String;I)V", "Days", "Grid", "KawaiiAnimesKMP:composeApp"})
public final class CalendarZone
extends Enum<CalendarZone> {
    public static final /* enum */ CalendarZone Days = new CalendarZone();
    public static final /* enum */ CalendarZone Grid = new CalendarZone();
    private static final /* synthetic */ CalendarZone[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    /*
     * WARNING - void declaration
     */
    private CalendarZone() {
        void var2_2;
        void var1_1;
    }

    public static CalendarZone[] values() {
        return (CalendarZone[])$VALUES.clone();
    }

    public static CalendarZone valueOf(String value) {
        String string2;
        return Enum.valueOf(CalendarZone.class, string2);
    }

    private static EnumEntries<CalendarZone> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ CalendarZone[] $values() {
        CalendarZone[] calendarZoneArray = new CalendarZone[2];
        CalendarZone[] calendarZoneArray2 = calendarZoneArray;
        calendarZoneArray[0] = Days;
        calendarZoneArray2[1] = Grid;
        return calendarZoneArray2;
    }

    static {
        CalendarZone[] calendarZoneArray = new CalendarZone[2];
        CalendarZone[] calendarZoneArray2 = calendarZoneArray;
        calendarZoneArray[0] = Days;
        calendarZoneArray2[1] = Grid;
        $VALUES = calendarZoneArray2;
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])calendarZoneArray2);
    }
}

