/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.directorio.calendar;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarZone;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0005H\u00c6\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000eJ.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0014J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aH\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000e\u00ca\u0001\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u001b"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/SavedCalendar;", "", "day", "", "zone", "Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarZone;", "focusId", "<init>", "(ILcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarZone;Ljava/lang/Integer;)V", "getDay", "()I", "getZone", "()Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarZone;", "getFocusId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(ILcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarZone;Ljava/lang/Integer;)Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/SavedCalendar;", "equals", "", "other", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class SavedCalendar {
    private final int day;
    private final CalendarZone zone;
    private final Integer focusId;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public SavedCalendar(int day, CalendarZone zone, Integer focusId) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)((Object)zone), (String)"zone");
        this.day = var1_1;
        this.zone = var2_2;
        this.focusId = var3_3;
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

    private int component1() {
        return this.day;
    }

    private CalendarZone component2() {
        return this.zone;
    }

    private Integer component3() {
        return this.focusId;
    }

    /*
     * WARNING - void declaration
     */
    private static SavedCalendar copy(int day, CalendarZone zone, Integer focusId) {
        void var2_2;
        void var1_1;
        int n;
        Intrinsics.checkNotNullParameter((Object)((Object)zone), (String)"zone");
        return new SavedCalendar(n, (CalendarZone)var1_1, (Integer)var2_2);
    }

    private static /* synthetic */ SavedCalendar copy$default$2f0dcfed(SavedCalendar savedCalendar, int n, CalendarZone object, Integer n2, int n3) {
        if ((n3 & 1) != 0) {
            n = savedCalendar.day;
        }
        if ((n3 & 2) != 0) {
            object = savedCalendar.zone;
        }
        if ((n3 & 4) != 0) {
            n2 = savedCalendar.focusId;
        }
        CalendarZone calendarZone = object;
        object = n2;
        CalendarZone calendarZone2 = calendarZone;
        int n4 = n;
        Intrinsics.checkNotNullParameter((Object)((Object)calendarZone2), (String)"zone");
        return new SavedCalendar(n4, calendarZone2, (Integer)object);
    }

    public final String toString() {
        return "SavedCalendar(day=" + this.day + ", zone=" + this.zone + ", focusId=" + this.focusId + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.day);
        n = n * 31 + this.zone.hashCode();
        n = n * 31 + (this.focusId == null ? 0 : ((Object)this.focusId).hashCode());
        return n;
    }

    public final boolean equals(Object other) {
        SavedCalendar savedCalendar;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SavedCalendar)) {
            return false;
        }
        savedCalendar = savedCalendar;
        if (this.day != savedCalendar.day) {
            return false;
        }
        if (this.zone != savedCalendar.zone) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.focusId, (Object)savedCalendar.focusId);
    }
}

