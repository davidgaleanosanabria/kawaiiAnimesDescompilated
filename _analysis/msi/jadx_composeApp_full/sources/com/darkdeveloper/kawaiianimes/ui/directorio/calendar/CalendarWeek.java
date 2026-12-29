package com.darkdeveloper.kawaiianimes.ui.directorio.calendar;

import androidx.compose.runtime.internal.StabilityInferred;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CalendarLogic.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarWeek.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bJ\u0010\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u0007\u001a\u00020\bJ\u0016\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nR\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0011"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarWeek;", "", "<init>", "()V", "days", "", "Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarDay;", "today", "Ljava/time/LocalDate;", "todayNumber", "", "step", "current", "direction", "NAMES", "", "SHORT_NAMES", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nCalendarLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CalendarLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarWeek\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,54:1\n1745#2:55\n1820#2,3:56\n*S KotlinDebug\n*F\n+ 1 CalendarLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarWeek\n*L\n17#1:55\n17#1:56,3\n*E\n"})
public final class CalendarWeek {
    public static final CalendarWeek INSTANCE = new CalendarWeek();
    private static final List<String> NAMES = CollectionsKt.listOf(new String[]{"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"});
    private static final List<String> SHORT_NAMES = CollectionsKt.listOf(new String[]{"Lun", "Mar", "Mié", "Jue", "Vie", "Sáb", "Dom"});

    @JvmField
    private static int $stable;

    private CalendarWeek() {
    }

    private static /* synthetic */ List days$default$7a9aa085(CalendarWeek calendarWeek, LocalDate localDate, int i) {
        if ((i & 1) != 0) {
            LocalDate localDateNow = LocalDate.now(ZoneOffset.UTC);
            Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
            localDate = localDateNow;
        }
        return days(localDate);
    }

    public static List<CalendarDay> days(LocalDate today) {
        Intrinsics.checkNotNullParameter(today, "today");
        Iterable $this$map$iv = new IntRange(0, 6);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        IntIterator it = $this$map$iv.iterator();
        while (it.hasNext()) {
            int item$iv$iv = it.nextInt();
            LocalDate date = LocalDate.ofEpochDay(CalendarEpisodeKt.upcomingCalendarEpochDay(item$iv$iv + 1, today.toEpochDay()));
            destination$iv$iv.add(new CalendarDay(item$iv$iv + 1, NAMES.get(item$iv$iv), SHORT_NAMES.get(item$iv$iv), date.getDayOfMonth(), Intrinsics.areEqual(date, today), date.getMonthValue()));
        }
        return (List) destination$iv$iv;
    }

    public static int todayNumber(LocalDate today) {
        Intrinsics.checkNotNullParameter(today, "today");
        return today.getDayOfWeek().getValue();
    }

    private static /* synthetic */ int todayNumber$default$12d9cec1(CalendarWeek calendarWeek, LocalDate localDate, int i) {
        if ((i & 1) != 0) {
            LocalDate localDateNow = LocalDate.now(ZoneOffset.UTC);
            Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
            localDate = localDateNow;
        }
        return todayNumber(localDate);
    }

    public static int step(int current, int direction) {
        return RangesKt.coerceIn((current - 1) + direction, 0, 6) + 1;
    }
}
