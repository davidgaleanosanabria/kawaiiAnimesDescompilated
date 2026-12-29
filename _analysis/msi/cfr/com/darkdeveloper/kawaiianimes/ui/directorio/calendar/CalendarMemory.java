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
import com.darkdeveloper.kawaiianimes.ui.directorio.calendar.SavedCalendar;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J%\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0002\u0010\u000eR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u000f"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarMemory;", "", "<init>", "()V", "saved", "Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/SavedCalendar;", "get", "put", "", "day", "", "zone", "Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarZone;", "focusId", "(ILcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarZone;Ljava/lang/Integer;)V", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class CalendarMemory {
    private SavedCalendar saved;
    @JvmField
    private static int $stable;

    public final SavedCalendar get() {
        return this.saved;
    }

    /*
     * WARNING - void declaration
     */
    public final void put(int day, CalendarZone zone, Integer focusId) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)((Object)zone), (String)"zone");
        this.saved = new SavedCalendar((int)var1_1, (CalendarZone)var2_2, (Integer)var3_3);
    }
}

