/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.time.Clock$System
 */
package com.darkdeveloper.kawaiianimes.ui.directorio.calendar;

import com.darkdeveloper.kawaiianimes.data.util.TimeProviderKt;
import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasDecorKt;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasSpecialDay;
import com.darkdeveloper.kawaiianimes.ui.directorio.calendar.CalendarEpisodeLabel;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Clock;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u00004\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\b\u0010\u0002\u001a\u00020\u0001H\u0000\u001a\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0001H\u0000\u001a\u0016\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0001\u001a\"\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u0001H\u0000\u001a\u001c\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000e2\u0006\u0010\u000f\u001a\u00020\u0001H\u0000\u001a\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0001H\u0000\u001a\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0001H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2={"MILLIS_PER_DAY", "", "currentUtcEpochDay", "calendarWeekday", "", "utcEpochDay", "upcomingCalendarEpochDay", "dayOfWeek", "calendarEpisodeLabel", "Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarEpisodeLabel;", "day", "latest", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "utcEpochDayToMonthDay", "Lkotlin/Pair;", "epochDay", "calendarDaySpecial", "Lcom/darkdeveloper/kawaiianimes/ui/branding/ChristmasSpecialDay;", "calendarDaySpecialLabel", "", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nCalendarEpisode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CalendarEpisode.kt\ncom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarEpisodeKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,53:1\n1#2:54\n*E\n"})
public final class CalendarEpisodeKt {
    private static final long MILLIS_PER_DAY = 86400000L;

    public static final long currentUtcEpochDay() {
        long l = Clock.System.INSTANCE.now().toEpochMilliseconds();
        long l2 = l / 86400000L;
        if ((l ^ 0x5265C00L) < 0L && l2 * 86400000L != l) {
            l2 += -1L;
        }
        return l2;
    }

    private static int calendarWeekday(long utcEpochDay) {
        long l;
        long l2 = utcEpochDay + 3L;
        long l3 = l = l2 % 7L;
        return (int)(l + (7L & ((l ^ 7L) & (l3 | -l3)) >> 63)) + 1;
    }

    /*
     * WARNING - void declaration
     */
    public static final long upcomingCalendarEpochDay(int dayOfWeek, long utcEpochDay) {
        int n;
        void var1_1;
        n -= CalendarEpisodeKt.calendarWeekday((long)var1_1);
        int n2 = n %= 7;
        return utcEpochDay + (long)(n + (7 & ((n ^ 7) & (n2 | -n2)) >> 31));
    }

    /*
     * Unable to fully structure code
     */
    public static final CalendarEpisodeLabel calendarEpisodeLabel(int day, Episode latest, long utcEpochDay) {
        v0 = latest;
        if (v0 != null) {
            var6_3 = v0;
            var8_6 = TimeProviderKt.parseUtcToMillis(v0.getCreatedAt());
            var10_8 = var8_6 / 86400000L;
            if ((var8_6 ^ 86400000L) < 0L && var10_8 * 86400000L != var8_6) {
                var10_8 += -1L;
            }
            v1 = var10_8;
        } else {
            v1 = episodeDay = null;
        }
        if (day != CalendarEpisodeKt.calendarWeekday(utcEpochDay)) ** GOTO lbl-1000
        v2 = episodeDay;
        var6_4 = var2_2;
        if (v2 != null && v2.longValue() == var6_4) {
            v3 = 1;
        } else lbl-1000:
        // 2 sources

        {
            v3 = 0;
        }
        released = v3;
        v4 = var1_1;
        if (v4 != null) {
            it = v4;
            v5 = released != 0 ? it.getNumber() : it.getNumber() + 1;
        } else {
            v5 = null;
        }
        number = v5;
        status = released != 0 ? "Emitido" : "Pr\u00f3ximamente";
        v6 = number;
        return new CalendarEpisodeLabel((String)(v6 != null ? status + " \u00b7 Episodio " + v6 : status), (boolean)var0);
    }

    /*
     * WARNING - void declaration
     */
    private static Pair<Integer, Integer> utcEpochDayToMonthDay(long epochDay) {
        void var0_1;
        void var2_2;
        long z = epochDay + 719468L;
        long era = (z >= 0L ? z : z - 146096L) / 146097L;
        void doe = var2_2 - era * 146097L;
        void yoe = (doe - doe / 1460L + doe / 36524L - doe / 146096L) / 365L;
        void doy = doe - (365L * yoe + yoe / 4L - yoe / 100L);
        long mp = (5L * doy + 2L) / 153L;
        int day = (int)(doy - (153L * mp + 2L) / 5L + 1L);
        long l = mp;
        int n = (int)(l + (l < 10L ? 3L : -9L));
        return TuplesKt.to((Object)n, (Object)((int)var0_1));
    }

    /*
     * WARNING - void declaration
     */
    public static final ChristmasSpecialDay calendarDaySpecial(int dayOfWeek2, long utcEpochDay2) {
        void var0_2;
        void var1_4;
        long l = CalendarEpisodeKt.upcomingCalendarEpochDay(dayOfWeek2, utcEpochDay2);
        long l2 = l + 719468L;
        long l3 = (l2 >= 0L ? l2 : l2 - 146096L) / 146097L;
        long l4 = l2 - l3 * 146097L;
        long l5 = (l4 - l4 / 1460L + l4 / 36524L - l4 / 146096L) / 365L;
        long l6 = l4 - (365L * l5 + l5 / 4L - l5 / 100L);
        long l7 = (5L * l6 + 2L) / 153L;
        dayOfWeek2 = (int)(l6 - (153L * l7 + 2L) / 5L + 1L);
        long l8 = l7;
        int utcEpochDay2 = (int)(l8 + (l8 < 10L ? 3L : -9L));
        Pair dayOfWeek2 = TuplesKt.to((Object)utcEpochDay2, (Object)dayOfWeek2);
        int month = ((Number)dayOfWeek2.component1()).intValue();
        int dayOfMonth = ((Number)dayOfWeek2.component2()).intValue();
        return ChristmasDecorKt.christmasSpecialDay((int)var1_4, (int)var0_2);
    }

    /*
     * WARNING - void declaration
     */
    private static String calendarDaySpecialLabel(int dayOfWeek, long utcEpochDay) {
        void var1_1;
        ChristmasSpecialDay christmasSpecialDay = CalendarEpisodeKt.calendarDaySpecial(dayOfWeek, (long)var1_1);
        if (christmasSpecialDay != null) {
            return christmasSpecialDay.getBadgeText();
        }
        return null;
    }
}

