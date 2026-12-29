package com.darkdeveloper.kawaiianimes.ui.directorio.calendar;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CalendarLogic.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarDay.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003JE\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001c\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eÊ\u0001\f\b!\u0012\b\b\"\u0012\u0004\b\u0003\u0010\u0002¨\u0006 "}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarDay;", "", "number", "", "name", "", "shortName", "dayOfMonth", "isToday", "", "month", "<init>", "(ILjava/lang/String;Ljava/lang/String;IZI)V", "getNumber", "()I", "getName", "()Ljava/lang/String;", "getShortName", "getDayOfMonth", "()Z", "getMonth", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class CalendarDay {
    private final int number;
    private final String name;
    private final String shortName;
    private final int dayOfMonth;
    private final boolean isToday;
    private final int month;

    @JvmField
    public static final int $stable = 0;

    private int component1() {
        return this.number;
    }

    private String component2() {
        return this.name;
    }

    private String component3() {
        return this.shortName;
    }

    private int component4() {
        return this.dayOfMonth;
    }

    private boolean component5() {
        return this.isToday;
    }

    private int component6() {
        return this.month;
    }

    private static CalendarDay copy(int number, String name, String shortName, int dayOfMonth, boolean isToday, int month) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(shortName, "shortName");
        return new CalendarDay(number, name, shortName, dayOfMonth, isToday, month);
    }

    public final String toString() {
        return "CalendarDay(number=" + this.number + ", name=" + this.name + ", shortName=" + this.shortName + ", dayOfMonth=" + this.dayOfMonth + ", isToday=" + this.isToday + ", month=" + this.month + ")";
    }

    public final int hashCode() {
        return (((((((((Integer.hashCode(this.number) * 31) + this.name.hashCode()) * 31) + this.shortName.hashCode()) * 31) + Integer.hashCode(this.dayOfMonth)) * 31) + Boolean.hashCode(this.isToday)) * 31) + Integer.hashCode(this.month);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CalendarDay)) {
            return false;
        }
        CalendarDay calendarDay = (CalendarDay) other;
        return this.number == calendarDay.number && Intrinsics.areEqual(this.name, calendarDay.name) && Intrinsics.areEqual(this.shortName, calendarDay.shortName) && this.dayOfMonth == calendarDay.dayOfMonth && this.isToday == calendarDay.isToday && this.month == calendarDay.month;
    }

    public CalendarDay(int number, String name, String shortName, int dayOfMonth, boolean isToday, int month) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(shortName, "shortName");
        this.number = number;
        this.name = name;
        this.shortName = shortName;
        this.dayOfMonth = dayOfMonth;
        this.isToday = isToday;
        this.month = month;
    }

    private /* synthetic */ CalendarDay(int i, String str, String str2, int i2, boolean z, int i3, int i4) {
        this(i, str, str2, i2, z, (i4 & 32) != 0 ? 0 : i3);
    }

    public final int getNumber() {
        return this.number;
    }

    private String getName() {
        return this.name;
    }

    public final String getShortName() {
        return this.shortName;
    }

    public final int getDayOfMonth() {
        return this.dayOfMonth;
    }

    public final boolean isToday() {
        return this.isToday;
    }

    public final int getMonth() {
        return this.month;
    }

    private static /* synthetic */ CalendarDay copy$default$36ff4b7(CalendarDay calendarDay, int i, String str, String str2, int i2, boolean z, int i3, int i4) {
        if ((i4 & 1) != 0) {
            i = calendarDay.number;
        }
        if ((i4 & 2) != 0) {
            str = calendarDay.name;
        }
        if ((i4 & 4) != 0) {
            str2 = calendarDay.shortName;
        }
        if ((i4 & 8) != 0) {
            i2 = calendarDay.dayOfMonth;
        }
        if ((i4 & 16) != 0) {
            z = calendarDay.isToday;
        }
        if ((i4 & 32) != 0) {
            i3 = calendarDay.month;
        }
        String str3 = str;
        String str4 = str2;
        Intrinsics.checkNotNullParameter(str3, "name");
        Intrinsics.checkNotNullParameter(str4, "shortName");
        return new CalendarDay(i, str3, str4, i2, z, i3);
    }
}
