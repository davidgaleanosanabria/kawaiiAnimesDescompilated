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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012H\u00d6\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00ca\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0014"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarEpisodeLabel;", "", "text", "", "released", "", "<init>", "(Ljava/lang/String;Z)V", "getText", "()Ljava/lang/String;", "getReleased", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class CalendarEpisodeLabel {
    private final String text;
    private final boolean released;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public CalendarEpisodeLabel(String text, boolean released) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)text, (String)"text");
        this.text = var1_1;
        this.released = var2_2;
    }

    public final String getText() {
        return this.text;
    }

    public final boolean getReleased() {
        return this.released;
    }

    private String component1() {
        return this.text;
    }

    private boolean component2() {
        return this.released;
    }

    /*
     * WARNING - void declaration
     */
    private static CalendarEpisodeLabel copy(String text, boolean released) {
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)text, (String)"text");
        return new CalendarEpisodeLabel(string2, (boolean)var1_1);
    }

    private static /* synthetic */ CalendarEpisodeLabel copy$default$1c933f74(CalendarEpisodeLabel object, String string2, boolean bl, int n) {
        if ((n & 1) != 0) {
            string2 = ((CalendarEpisodeLabel)object).text;
        }
        if ((n & 2) != 0) {
            bl = ((CalendarEpisodeLabel)object).released;
        }
        boolean bl2 = bl;
        object = string2;
        Intrinsics.checkNotNullParameter((Object)object, (String)"text");
        return new CalendarEpisodeLabel((String)object, bl2);
    }

    public final String toString() {
        return "CalendarEpisodeLabel(text=" + this.text + ", released=" + this.released + ")";
    }

    public final int hashCode() {
        int n = this.text.hashCode();
        n = n * 31 + Boolean.hashCode(this.released);
        return n;
    }

    public final boolean equals(Object other) {
        CalendarEpisodeLabel calendarEpisodeLabel;
        if (this == other) {
            return true;
        }
        if (!(other instanceof CalendarEpisodeLabel)) {
            return false;
        }
        calendarEpisodeLabel = calendarEpisodeLabel;
        if (!Intrinsics.areEqual((Object)this.text, (Object)calendarEpisodeLabel.text)) {
            return false;
        }
        return this.released == calendarEpisodeLabel.released;
    }
}

