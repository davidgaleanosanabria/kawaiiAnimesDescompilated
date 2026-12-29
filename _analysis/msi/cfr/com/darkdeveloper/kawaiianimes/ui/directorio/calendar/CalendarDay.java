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
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u00a2\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\tH\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003JE\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\u001c\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001e\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000e\u00ca\u0001\f\b!\u0012\b\b\"\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006 "}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarDay;", "", "number", "", "name", "", "shortName", "dayOfMonth", "isToday", "", "month", "<init>", "(ILjava/lang/String;Ljava/lang/String;IZI)V", "getNumber", "()I", "getName", "()Ljava/lang/String;", "getShortName", "getDayOfMonth", "()Z", "getMonth", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class CalendarDay {
    private final int number;
    private final String name;
    private final String shortName;
    private final int dayOfMonth;
    private final boolean isToday;
    private final int month;
    @JvmField
    public static final int $stable;

    /*
     * WARNING - void declaration
     */
    public CalendarDay(int number, String name, String shortName, int dayOfMonth, boolean isToday, int month) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)shortName, (String)"shortName");
        this.number = var1_1;
        this.name = var2_2;
        this.shortName = var3_3;
        this.dayOfMonth = dayOfMonth;
        this.isToday = isToday;
        this.month = month;
    }

    private /* synthetic */ CalendarDay(int n, String string2, String string3, int n2, boolean bl, int n3, int n4) {
        if ((n4 & 0x20) != 0) {
            n3 = 0;
        }
        this(n, string2, string3, n2, bl, n3);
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

    /*
     * WARNING - void declaration
     */
    private static CalendarDay copy(int number, String name, String shortName, int dayOfMonth, boolean isToday, int month) {
        void var3_3;
        void var2_2;
        void var1_1;
        int n;
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)shortName, (String)"shortName");
        return new CalendarDay(n, (String)var1_1, (String)var2_2, (int)var3_3, isToday, month);
    }

    /*
     * WARNING - void declaration
     */
    private static /* synthetic */ CalendarDay copy$default$36ff4b7(CalendarDay calendarDay, int n, String string2, String string3, int n2, boolean bl, int n3, int n4) {
        int n5;
        boolean bl2;
        void var7_12;
        if ((var7_12 & 1) != 0) {
            n = calendarDay.number;
        }
        if ((var7_12 & 2) != 0) {
            string2 = calendarDay.name;
        }
        if ((var7_12 & 4) != 0) {
            string3 = calendarDay.shortName;
        }
        if ((var7_12 & 8) != 0) {
            n2 = calendarDay.dayOfMonth;
        }
        if ((var7_12 & 0x10) != 0) {
            bl2 = calendarDay.isToday;
        }
        if ((var7_12 & 0x20) != 0) {
            n5 = calendarDay.month;
        }
        String string4 = string2;
        int n6 = n2;
        int n7 = n5;
        n2 = bl2 ? 1 : 0;
        int n62 = n6;
        string2 = string3;
        String string5 = string4;
        int n72 = n;
        Intrinsics.checkNotNullParameter((Object)string5, (String)"name");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"shortName");
        return new CalendarDay(n72, string5, string2, n62, n2 != 0, n7);
    }

    public final String toString() {
        return "CalendarDay(number=" + this.number + ", name=" + this.name + ", shortName=" + this.shortName + ", dayOfMonth=" + this.dayOfMonth + ", isToday=" + this.isToday + ", month=" + this.month + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.number);
        n = n * 31 + this.name.hashCode();
        n = n * 31 + this.shortName.hashCode();
        n = n * 31 + Integer.hashCode(this.dayOfMonth);
        n = n * 31 + Boolean.hashCode(this.isToday);
        n = n * 31 + Integer.hashCode(this.month);
        return n;
    }

    public final boolean equals(Object other) {
        CalendarDay calendarDay;
        if (this == other) {
            return true;
        }
        if (!(other instanceof CalendarDay)) {
            return false;
        }
        calendarDay = calendarDay;
        if (this.number != calendarDay.number) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)calendarDay.name)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.shortName, (Object)calendarDay.shortName)) {
            return false;
        }
        if (this.dayOfMonth != calendarDay.dayOfMonth) {
            return false;
        }
        if (this.isToday != calendarDay.isToday) {
            return false;
        }
        return this.month == calendarDay.month;
    }
}

