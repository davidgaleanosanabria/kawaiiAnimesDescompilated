package com.darkdeveloper.kawaiianimes.ui.directorio.calendar;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CalendarEpisode.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarEpisodeLabel.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0014"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarEpisodeLabel;", "", "text", "", "released", "", "<init>", "(Ljava/lang/String;Z)V", "getText", "()Ljava/lang/String;", "getReleased", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class CalendarEpisodeLabel {
    private final String text;
    private final boolean released;

    @JvmField
    private static int $stable;

    private String component1() {
        return this.text;
    }

    private boolean component2() {
        return this.released;
    }

    private static CalendarEpisodeLabel copy(String text, boolean released) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new CalendarEpisodeLabel(text, released);
    }

    public final String toString() {
        return "CalendarEpisodeLabel(text=" + this.text + ", released=" + this.released + ")";
    }

    public final int hashCode() {
        return (this.text.hashCode() * 31) + Boolean.hashCode(this.released);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CalendarEpisodeLabel)) {
            return false;
        }
        CalendarEpisodeLabel calendarEpisodeLabel = (CalendarEpisodeLabel) other;
        return Intrinsics.areEqual(this.text, calendarEpisodeLabel.text) && this.released == calendarEpisodeLabel.released;
    }

    public CalendarEpisodeLabel(String text, boolean released) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.released = released;
    }

    public final String getText() {
        return this.text;
    }

    public final boolean getReleased() {
        return this.released;
    }

    private static /* synthetic */ CalendarEpisodeLabel copy$default$1c933f74(CalendarEpisodeLabel calendarEpisodeLabel, String str, boolean z, int i) {
        if ((i & 1) != 0) {
            str = calendarEpisodeLabel.text;
        }
        if ((i & 2) != 0) {
            z = calendarEpisodeLabel.released;
        }
        String str2 = str;
        Intrinsics.checkNotNullParameter(str2, "text");
        return new CalendarEpisodeLabel(str2, z);
    }
}
