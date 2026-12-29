package com.darkdeveloper.kawaiianimes.data.util;

import java.util.List;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Clock;

/* JADX INFO: compiled from: TimeProvider.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/util/TimeProviderKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\u001a\u0006\u0010\u0000\u001a\u00020\u0001\u001a\u000e\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0002\u001a\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0002\u001a\"\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\u000bH\u0002\u001a\f\u0010\r\u001a\u00020\u0001*\u00020\u000bH\u0002\u001a\u000e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0001\u001a \u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000bH\u0002¨\u0006\u0014"}, d2 = {"getUtcNow", "", "formatUtcMillis", "correctedMs", "", "floorDiv", "a", "b", "floorMod", "epochDaysToDate", "Lkotlin/Triple;", "", "z", "p2", "parseUtcToMillis", "utcString", "dateToEpochDays", "y", "m", "d", "KawaiiAnimesKMP:composeApp"})
public final class TimeProviderKt {
    public static final String getUtcNow() {
        return formatUtcMillis(Clock.System.INSTANCE.now().toEpochMilliseconds());
    }

    public static final String formatUtcMillis(long correctedMs) {
        long totalSeconds = correctedMs / 1000;
        Triple<Integer, Integer, Integer> tripleEpochDaysToDate = epochDaysToDate(((int) floorDiv(totalSeconds, 86400L)) + 719468);
        int year = ((Number) tripleEpochDaysToDate.component1()).intValue();
        int month = ((Number) tripleEpochDaysToDate.component2()).intValue();
        int day = ((Number) tripleEpochDaysToDate.component3()).intValue();
        int secondOfDay = (int) floorMod(totalSeconds, 86400L);
        int hour = secondOfDay / 3600;
        int minute = (secondOfDay % 3600) / 60;
        int second = secondOfDay % 60;
        return year + "-" + p2(month) + "-" + p2(day) + " " + p2(hour) + ":" + p2(minute) + ":" + p2(second);
    }

    private static final long floorDiv(long a, long b) {
        long r = a / b;
        return ((a ^ b) >= 0 || r * b == a) ? r : r - 1;
    }

    private static final long floorMod(long a, long b) {
        return a - (floorDiv(a, 86400L) * 86400);
    }

    private static final Triple<Integer, Integer, Integer> epochDaysToDate(int z) {
        int era = (z >= 0 ? z : z - 146096) / 146097;
        int doe = z - (era * 146097);
        int yoe = (((doe - (doe / 1460)) + (doe / 36524)) - (doe / 146096)) / 365;
        int y = yoe + (era * 400);
        int doy = doe - (((yoe * 365) + (yoe / 4)) - (yoe / 100));
        int mp = ((5 * doy) + 2) / 153;
        int d = (doy - (((mp * 153) + 2) / 5)) + 1;
        int m = mp + (mp < 10 ? 3 : -9);
        return new Triple<>(Integer.valueOf(y + (m <= 2 ? 1 : 0)), Integer.valueOf(m), Integer.valueOf(d));
    }

    private static final String p2(int $this$p2) {
        return StringsKt.padStart(String.valueOf($this$p2), 2, '0');
    }

    public static final long parseUtcToMillis(String utcString) {
        Intrinsics.checkNotNullParameter(utcString, "utcString");
        try {
            List parts = StringsKt.split$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.trim(utcString).toString(), "T", " ", false, 4, (Object) null), "Z", "", false, 4, (Object) null), new String[]{" "}, false, 0, 6, (Object) null);
            if (parts.isEmpty()) {
                return 0L;
            }
            boolean z = false;
            List dateSplit = StringsKt.split$default((String) parts.get(0), new String[]{"-"}, false, 0, 6, (Object) null);
            if (dateSplit.size() != 3) {
                return 0L;
            }
            Integer intOrNull = StringsKt.toIntOrNull((String) dateSplit.get(0));
            if (intOrNull == null) {
                return 0L;
            }
            int year = intOrNull.intValue();
            Integer intOrNull2 = StringsKt.toIntOrNull((String) dateSplit.get(1));
            if (intOrNull2 == null) {
                return 0L;
            }
            int month = intOrNull2.intValue();
            Integer intOrNull3 = StringsKt.toIntOrNull((String) dateSplit.get(2));
            if (intOrNull3 == null) {
                return 0L;
            }
            int day = intOrNull3.intValue();
            int hour = 0;
            int minute = 0;
            int second = 0;
            if (parts.size() > 1) {
                z = false;
                List timeSplit = StringsKt.split$default((String) StringsKt.split$default((CharSequence) parts.get(1), new String[]{"."}, false, 0, 6, (Object) null).get(0), new String[]{":"}, false, 0, 6, (Object) null);
                if (!timeSplit.isEmpty()) {
                    Integer intOrNull4 = StringsKt.toIntOrNull((String) timeSplit.get(0));
                    hour = intOrNull4 != null ? intOrNull4.intValue() : 0;
                }
                if (timeSplit.size() >= 2) {
                    Integer intOrNull5 = StringsKt.toIntOrNull((String) timeSplit.get(1));
                    minute = intOrNull5 != null ? intOrNull5.intValue() : 0;
                }
                if (timeSplit.size() >= 3) {
                    Integer intOrNull6 = StringsKt.toIntOrNull((String) timeSplit.get(2));
                    second = intOrNull6 != null ? intOrNull6.intValue() : 0;
                }
            }
            int i = month <= 2 ? year - 1 : year;
            int i2 = month <= 2 ? month + 9 : month - 3;
            int i3 = (i >= 0 ? i : i - 399) / 400;
            int i4 = i - (i3 * 400);
            return (((((((long) i3) * 146097) + ((long) ((((i4 * 365) + (i4 / 4)) - (i4 / 100)) + (((((i2 * 153) + 2) / 5) + day) - 1)))) - 719468) * 86400) + (((long) hour) * 3600) + (((long) minute) * 60) + ((long) second)) * 1000;
        } catch (Exception unused) {
            return 0L;
        }
    }

    private static final long dateToEpochDays(int y, int m, int d) {
        int yAdj = m <= 2 ? y - 1 : y;
        int mAdj = m <= 2 ? m + 9 : m - 3;
        int era = (yAdj >= 0 ? yAdj : yAdj - 399) / 400;
        int yoe = yAdj - (era * 400);
        int doy = ((((mAdj * 153) + 2) / 5) + d) - 1;
        int doe = (((yoe * 365) + (yoe / 4)) - (yoe / 100)) + doy;
        return ((((long) era) * 146097) + ((long) doe)) - 719468;
    }
}
