package com.darkdeveloper.kawaiianimes.ui.directorio.calendar;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CalendarLogic.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/directorio/calendar/SavedCalendar.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eÊ\u0001\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001b"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/SavedCalendar;", "", "day", "", "zone", "Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarZone;", "focusId", "<init>", "(ILcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarZone;Ljava/lang/Integer;)V", "getDay", "()I", "getZone", "()Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarZone;", "getFocusId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(ILcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarZone;Ljava/lang/Integer;)Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/SavedCalendar;", "equals", "", "other", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class SavedCalendar {
    private final int day;
    private final CalendarZone zone;
    private final Integer focusId;

    @JvmField
    private static int $stable;

    private int component1() {
        return this.day;
    }

    private CalendarZone component2() {
        return this.zone;
    }

    private Integer component3() {
        return this.focusId;
    }

    private static SavedCalendar copy(int day, CalendarZone zone, Integer focusId) {
        Intrinsics.checkNotNullParameter(zone, "zone");
        return new SavedCalendar(day, zone, focusId);
    }

    public final String toString() {
        return "SavedCalendar(day=" + this.day + ", zone=" + this.zone + ", focusId=" + this.focusId + ")";
    }

    public final int hashCode() {
        return (((Integer.hashCode(this.day) * 31) + this.zone.hashCode()) * 31) + (this.focusId == null ? 0 : this.focusId.hashCode());
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SavedCalendar)) {
            return false;
        }
        SavedCalendar savedCalendar = (SavedCalendar) other;
        return this.day == savedCalendar.day && this.zone == savedCalendar.zone && Intrinsics.areEqual(this.focusId, savedCalendar.focusId);
    }

    public SavedCalendar(int day, CalendarZone zone, Integer focusId) {
        Intrinsics.checkNotNullParameter(zone, "zone");
        this.day = day;
        this.zone = zone;
        this.focusId = focusId;
    }

    public final int getDay() {
        return this.day;
    }

    public final CalendarZone getZone() {
        return this.zone;
    }

    public final Integer getFocusId() {
        return this.focusId;
    }

    private static /* synthetic */ SavedCalendar copy$default$2f0dcfed(SavedCalendar savedCalendar, int i, CalendarZone calendarZone, Integer num, int i2) {
        if ((i2 & 1) != 0) {
            i = savedCalendar.day;
        }
        if ((i2 & 2) != 0) {
            calendarZone = savedCalendar.zone;
        }
        if ((i2 & 4) != 0) {
            num = savedCalendar.focusId;
        }
        CalendarZone calendarZone2 = calendarZone;
        Intrinsics.checkNotNullParameter(calendarZone2, "zone");
        return new SavedCalendar(i, calendarZone2, num);
    }
}
