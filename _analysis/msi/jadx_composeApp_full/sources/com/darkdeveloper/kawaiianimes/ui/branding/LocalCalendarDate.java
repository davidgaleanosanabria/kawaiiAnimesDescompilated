package com.darkdeveloper.kawaiianimes.ui.branding;

import androidx.compose.runtime.Immutable;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

/* JADX INFO: compiled from: SeasonalBranding.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/branding/LocalCalendarDate.class */
@Immutable
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tÊ\u0001\u0002\b\u0017¨\u0006\u0016"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/branding/LocalCalendarDate;", "", "year", "", "month", "dayOfMonth", "<init>", "(III)V", "getYear", "()I", "getMonth", "getDayOfMonth", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/Immutable;"})
public final /* data */ class LocalCalendarDate {
    private final int year;
    private final int month;
    private final int dayOfMonth;

    @JvmField
    private static int $stable;

    private int component1() {
        return this.year;
    }

    private int component2() {
        return this.month;
    }

    private int component3() {
        return this.dayOfMonth;
    }

    private static LocalCalendarDate copy(int year, int month, int dayOfMonth) {
        return new LocalCalendarDate(year, month, dayOfMonth);
    }

    public final String toString() {
        return "LocalCalendarDate(year=" + this.year + ", month=" + this.month + ", dayOfMonth=" + this.dayOfMonth + ")";
    }

    public final int hashCode() {
        return (((Integer.hashCode(this.year) * 31) + Integer.hashCode(this.month)) * 31) + Integer.hashCode(this.dayOfMonth);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocalCalendarDate)) {
            return false;
        }
        LocalCalendarDate localCalendarDate = (LocalCalendarDate) other;
        return this.year == localCalendarDate.year && this.month == localCalendarDate.month && this.dayOfMonth == localCalendarDate.dayOfMonth;
    }

    public LocalCalendarDate(int year, int month, int dayOfMonth) {
        this.year = year;
        this.month = month;
        this.dayOfMonth = dayOfMonth;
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

    private static /* synthetic */ LocalCalendarDate copy$default$2dd2131b(LocalCalendarDate localCalendarDate, int i, int i2, int i3, int i4) {
        if ((i4 & 1) != 0) {
            i = localCalendarDate.year;
        }
        if ((i4 & 2) != 0) {
            i2 = localCalendarDate.month;
        }
        if ((i4 & 4) != 0) {
            i3 = localCalendarDate.dayOfMonth;
        }
        return new LocalCalendarDate(i, i2, i3);
    }
}
