/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.Immutable
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 */
package com.darkdeveloper.kawaiianimes.ui.branding;

import androidx.compose.runtime.Immutable;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t\u00ca\u0001\u0002\b\u0017\u00a8\u0006\u0016"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/branding/LocalCalendarDate;", "", "year", "", "month", "dayOfMonth", "<init>", "(III)V", "getYear", "()I", "getMonth", "getDayOfMonth", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/Immutable;"})
@Immutable
public final class LocalCalendarDate {
    private final int year;
    private final int month;
    private final int dayOfMonth;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public LocalCalendarDate(int year, int month, int dayOfMonth) {
        void var3_3;
        void var2_2;
        void var1_1;
        this.year = var1_1;
        this.month = var2_2;
        this.dayOfMonth = var3_3;
    }

    public final int getYear() {
        return this.year;
    }

    public final int getMonth() {
        return this.month;
    }

    public final int getDayOfMonth() {
        return this.dayOfMonth;
    }

    private int component1() {
        return this.year;
    }

    private int component2() {
        return this.month;
    }

    private int component3() {
        return this.dayOfMonth;
    }

    /*
     * WARNING - void declaration
     */
    private static LocalCalendarDate copy(int year, int month, int dayOfMonth) {
        void var2_2;
        void var1_1;
        int n;
        return new LocalCalendarDate(n, (int)var1_1, (int)var2_2);
    }

    private static /* synthetic */ LocalCalendarDate copy$default$2dd2131b(LocalCalendarDate localCalendarDate, int n, int n2, int n3, int n4) {
        if ((n4 & 1) != 0) {
            n = localCalendarDate.year;
        }
        if ((n4 & 2) != 0) {
            n2 = localCalendarDate.month;
        }
        if ((n4 & 4) != 0) {
            n3 = localCalendarDate.dayOfMonth;
        }
        int n5 = n;
        int n6 = n2;
        n2 = n3;
        n = n6;
        int n7 = n5;
        return new LocalCalendarDate(n7, n, n2);
    }

    public final String toString() {
        return "LocalCalendarDate(year=" + this.year + ", month=" + this.month + ", dayOfMonth=" + this.dayOfMonth + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.year);
        n = n * 31 + Integer.hashCode(this.month);
        n = n * 31 + Integer.hashCode(this.dayOfMonth);
        return n;
    }

    public final boolean equals(Object other) {
        LocalCalendarDate localCalendarDate;
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocalCalendarDate)) {
            return false;
        }
        localCalendarDate = localCalendarDate;
        if (this.year != localCalendarDate.year) {
            return false;
        }
        if (this.month != localCalendarDate.month) {
            return false;
        }
        return this.dayOfMonth == localCalendarDate.dayOfMonth;
    }
}

