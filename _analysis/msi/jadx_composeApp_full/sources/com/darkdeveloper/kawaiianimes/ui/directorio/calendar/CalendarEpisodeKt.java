package com.darkdeveloper.kawaiianimes.ui.directorio.calendar;

import com.darkdeveloper.kawaiianimes.data.util.TimeProviderKt;
import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasDecorKt;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasSpecialDay;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Clock;

/* JADX INFO: compiled from: CalendarEpisode.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarEpisodeKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u00004\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\b\u0010\u0002\u001a\u00020\u0001H\u0000\u001a\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0001H\u0000\u001a\u0016\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0001\u001a\"\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u0001H\u0000\u001a\u001c\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000e2\u0006\u0010\u000f\u001a\u00020\u0001H\u0000\u001a\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0001H\u0000\u001a\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0001H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"MILLIS_PER_DAY", "", "currentUtcEpochDay", "calendarWeekday", "", "utcEpochDay", "upcomingCalendarEpochDay", "dayOfWeek", "calendarEpisodeLabel", "Lcom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarEpisodeLabel;", "day", "latest", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "utcEpochDayToMonthDay", "Lkotlin/Pair;", "epochDay", "calendarDaySpecial", "Lcom/darkdeveloper/kawaiianimes/ui/branding/ChristmasSpecialDay;", "calendarDaySpecialLabel", "", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nCalendarEpisode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CalendarEpisode.kt\ncom/darkdeveloper/kawaiianimes/ui/directorio/calendar/CalendarEpisodeKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,53:1\n1#2:54\n*E\n"})
public final class CalendarEpisodeKt {
    private static final long MILLIS_PER_DAY = 86400000;

    public static final long currentUtcEpochDay() {
        long epochMilliseconds = Clock.System.INSTANCE.now().toEpochMilliseconds();
        long j = epochMilliseconds / MILLIS_PER_DAY;
        if ((epochMilliseconds ^ MILLIS_PER_DAY) < 0 && j * MILLIS_PER_DAY != epochMilliseconds) {
            j--;
        }
        return j;
    }

    private static int calendarWeekday(long utcEpochDay) {
        long j = (utcEpochDay + 3) % 7;
        return ((int) (j + (7 & (((j ^ 7) & (j | (-j))) >> 63)))) + 1;
    }

    public static final long upcomingCalendarEpochDay(int dayOfWeek, long utcEpochDay) {
        int iCalendarWeekday = (dayOfWeek - calendarWeekday(utcEpochDay)) % 7;
        return utcEpochDay + ((long) (iCalendarWeekday + (7 & (((iCalendarWeekday ^ 7) & (iCalendarWeekday | (-iCalendarWeekday))) >> 31))));
    }

    public static final CalendarEpisodeLabel calendarEpisodeLabel(int day, Episode latest, long utcEpochDay) {
        Long lValueOf;
        Integer numValueOf;
        if (latest != null) {
            long utcToMillis = TimeProviderKt.parseUtcToMillis(latest.getCreatedAt());
            long j = utcToMillis / MILLIS_PER_DAY;
            if ((utcToMillis ^ MILLIS_PER_DAY) < 0 && j * MILLIS_PER_DAY != utcToMillis) {
                j--;
            }
            lValueOf = Long.valueOf(j);
        } else {
            lValueOf = null;
        }
        Long episodeDay = lValueOf;
        boolean released = day == calendarWeekday(utcEpochDay) && episodeDay != null && episodeDay.longValue() == utcEpochDay;
        if (latest != null) {
            numValueOf = Integer.valueOf(released ? latest.getNumber() : latest.getNumber() + 1);
        } else {
            numValueOf = null;
        }
        Integer number = numValueOf;
        String status = released ? "Emitido" : "Próximamente";
        return new CalendarEpisodeLabel(number != null ? status + " · Episodio " + number : status, released);
    }

    private static Pair<Integer, Integer> utcEpochDayToMonthDay(long epochDay) {
        long z = epochDay + 719468;
        long era = (z >= 0 ? z : z - 146096) / 146097;
        long doe = z - (era * 146097);
        long yoe = (((doe - (doe / 1460)) + (doe / 36524)) - (doe / 146096)) / 365;
        long doy = doe - (((365 * yoe) + (yoe / 4)) - (yoe / 100));
        long mp = ((5 * doy) + 2) / 153;
        int day = (int) ((doy - (((153 * mp) + 2) / 5)) + 1);
        return TuplesKt.to(Integer.valueOf((int) (mp + (mp < 10 ? 3L : -9L))), Integer.valueOf(day));
    }

    private static String calendarDaySpecialLabel(int dayOfWeek, long utcEpochDay) {
        ChristmasSpecialDay christmasSpecialDayCalendarDaySpecial = calendarDaySpecial(dayOfWeek, utcEpochDay);
        if (christmasSpecialDayCalendarDaySpecial != null) {
            return christmasSpecialDayCalendarDaySpecial.getBadgeText();
        }
        return null;
    }

    public static final ChristmasSpecialDay calendarDaySpecial(int dayOfWeek, long utcEpochDay) {
        long jUpcomingCalendarEpochDay = upcomingCalendarEpochDay(dayOfWeek, utcEpochDay) + 719468;
        long j = jUpcomingCalendarEpochDay - (((jUpcomingCalendarEpochDay >= 0 ? jUpcomingCalendarEpochDay : jUpcomingCalendarEpochDay - 146096) / 146097) * 146097);
        long j2 = (((j - (j / 1460)) + (j / 36524)) - (j / 146096)) / 365;
        long j3 = j - (((365 * j2) + (j2 / 4)) - (j2 / 100));
        long j4 = ((5 * j3) + 2) / 153;
        Pair pair = TuplesKt.to(Integer.valueOf((int) (j4 + (j4 < 10 ? 3L : -9L))), Integer.valueOf((int) ((j3 - (((153 * j4) + 2) / 5)) + 1)));
        int month = ((Number) pair.component1()).intValue();
        int dayOfMonth = ((Number) pair.component2()).intValue();
        return ChristmasDecorKt.christmasSpecialDay(month, dayOfMonth);
    }
}
