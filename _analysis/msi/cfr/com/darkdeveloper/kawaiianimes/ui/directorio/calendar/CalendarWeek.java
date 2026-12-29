/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.IntIterator
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.IntRange
 *  kotlin.ranges.RangesKt
 */
package com.darkdeveloper.kawaiianimes.ui.directorio.calendar;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarDay;
import com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarEpisodeKt;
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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bJ\u0010\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u0007\u001a\u00020\bJ\u0016\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nR\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0011"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarWeek;", "", "<init>", "()V", "days", "", "Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarDay;", "today", "Ljava/time/LocalDate;", "todayNumber", "", "step", "current", "direction", "NAMES", "", "SHORT_NAMES", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nCalendarLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CalendarLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarWeek\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,54:1\n1745#2:55\n1820#2,3:56\n*S KotlinDebug\n*F\n+ 1 CalendarLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarWeek\n*L\n17#1:55\n17#1:56,3\n*E\n"})
public final class CalendarWeek {
    public static final CalendarWeek INSTANCE = new CalendarWeek();
    private static final List<String> NAMES;
    private static final List<String> SHORT_NAMES;
    @JvmField
    private static int $stable;

    private CalendarWeek() {
    }

    /*
     * WARNING - void declaration
     */
    public static List<CalendarDay> days(LocalDate today) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)today, (String)"today");
        Iterable $this$map$iv = (Iterable)new IntRange(0, 6);
        Object object = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        object = object.iterator();
        while (object.hasNext()) {
            void var3_3;
            void offset;
            int item$iv$iv = ((IntIterator)object).nextInt();
            Collection collection = destination$iv$iv;
            LocalDate date = LocalDate.ofEpochDay(CalendarEpisodeKt.upcomingCalendarEpochDay((int)(offset + true), today.toEpochDay()));
            collection.add(new CalendarDay((int)(offset + true), NAMES.get((int)offset), SHORT_NAMES.get((int)var3_3), date.getDayOfMonth(), Intrinsics.areEqual((Object)date, (Object)today), date.getMonthValue()));
        }
        return (List)var1_1;
    }

    private static /* synthetic */ List days$default$7a9aa085(CalendarWeek calendarWeek, LocalDate localDate, int n) {
        if ((n & 1) != 0) {
            LocalDate localDate2 = LocalDate.now(ZoneOffset.UTC);
            Intrinsics.checkNotNullExpressionValue((Object)localDate2, (String)"now(...)");
            localDate = localDate2;
        }
        return CalendarWeek.days(localDate);
    }

    public static int todayNumber(LocalDate today) {
        LocalDate localDate;
        Intrinsics.checkNotNullParameter((Object)today, (String)"today");
        return localDate.getDayOfWeek().getValue();
    }

    private static /* synthetic */ int todayNumber$default$12d9cec1(CalendarWeek calendarWeek, LocalDate localDate, int n) {
        if ((n & 1) != 0) {
            LocalDate localDate2 = LocalDate.now(ZoneOffset.UTC);
            Intrinsics.checkNotNullExpressionValue((Object)localDate2, (String)"now(...)");
            localDate = localDate2;
        }
        return CalendarWeek.todayNumber(localDate);
    }

    /*
     * WARNING - void declaration
     */
    public static int step(int current, int direction) {
        void var1_1;
        return RangesKt.coerceIn((int)(current - 1 + var1_1), (int)0, (int)6) + 1;
    }

    static {
        Object[] objectArray = new String[7];
        Object[] objectArray2 = objectArray;
        objectArray[0] = "Lunes";
        objectArray2[1] = "Martes";
        objectArray2[2] = "Mi\u00e9rcoles";
        objectArray2[3] = "Jueves";
        objectArray2[4] = "Viernes";
        objectArray2[5] = "S\u00e1bado";
        objectArray2[6] = "Domingo";
        NAMES = CollectionsKt.listOf((Object[])objectArray2);
        String[] stringArray = new String[7];
        objectArray2 = stringArray;
        stringArray[0] = "Lun";
        objectArray2[1] = "Mar";
        objectArray2[2] = "Mi\u00e9";
        objectArray2[3] = "Jue";
        objectArray2[4] = "Vie";
        objectArray2[5] = "S\u00e1b";
        objectArray2[6] = "Dom";
        SHORT_NAMES = CollectionsKt.listOf((Object[])objectArray2);
    }
}

