/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Triple
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  kotlin.time.Clock$System
 */
package com.darkdeveloper.kawaiianimes.data.util;

import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Clock;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u001e\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\u001a\u0006\u0010\u0000\u001a\u00020\u0001\u001a\u000e\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0002\u001a\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0002\u001a\"\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\u000bH\u0002\u001a\f\u0010\r\u001a\u00020\u0001*\u00020\u000bH\u0002\u001a\u000e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0001\u001a \u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000bH\u0002\u00a8\u0006\u0014"}, d2={"getUtcNow", "", "formatUtcMillis", "correctedMs", "", "floorDiv", "a", "b", "floorMod", "epochDaysToDate", "Lkotlin/Triple;", "", "z", "p2", "parseUtcToMillis", "utcString", "dateToEpochDays", "y", "m", "d", "KawaiiAnimesKMP:composeApp"})
public final class TimeProviderKt {
    public static final String getUtcNow() {
        return TimeProviderKt.formatUtcMillis(Clock.System.INSTANCE.now().toEpochMilliseconds());
    }

    /*
     * WARNING - void declaration
     */
    public static final String formatUtcMillis(long correctedMs222) {
        void var2_5;
        void var3_8;
        void var0_3;
        void var1_6;
        long totalSeconds = correctedMs222 / 1000L;
        int correctedMs222 = (int)TimeProviderKt.floorDiv(totalSeconds, 86400L);
        Triple<Integer, Integer, Integer> correctedMs222 = TimeProviderKt.epochDaysToDate(correctedMs222 + 719468);
        int year = ((Number)correctedMs222.component1()).intValue();
        int month = ((Number)correctedMs222.component2()).intValue();
        int day = ((Number)correctedMs222.component3()).intValue();
        int secondOfDay = (int)TimeProviderKt.floorMod(totalSeconds, 86400L);
        int hour = secondOfDay / 3600;
        int minute = secondOfDay % 3600 / 60;
        int second = secondOfDay % 60;
        return (int)var1_6 + "-" + TimeProviderKt.p2(month) + "-" + TimeProviderKt.p2((int)var0_3) + " " + TimeProviderKt.p2((int)var3_8) + ":" + TimeProviderKt.p2(minute) + ":" + TimeProviderKt.p2((int)var2_5);
    }

    /*
     * WARNING - void declaration
     */
    private static final long floorDiv(long a, long b) {
        long l;
        void var2_1;
        long r = a / b;
        if ((a ^ b) < 0L && r * var2_1 != l) {
            return r - 1L;
        }
        return r;
    }

    private static final long floorMod(long a, long b) {
        long l = a;
        return l - TimeProviderKt.floorDiv(l, 86400L) * 86400L;
    }

    /*
     * WARNING - void declaration
     */
    private static final Triple<Integer, Integer, Integer> epochDaysToDate(int z) {
        int n;
        void var2_2;
        void var1_1;
        int era = (z >= 0 ? z : z - 146096) / 146097;
        int doe = z - era * 146097;
        int yoe = (doe - doe / 1460 + doe / 36524 - doe / 146096) / 365;
        int y = yoe + era * 400;
        int doy = doe - (yoe * 365 + yoe / 4 - yoe / 100);
        int mp = (5 * doy + 2) / 153;
        int d = doy - (mp * 153 + 2) / 5 + 1;
        int n2 = mp;
        int m = n2 + (n2 < 10 ? 3 : -9);
        return new Triple((Object)((int)(var1_1 + (m <= 2))), (Object)((int)var2_2), (Object)n);
    }

    private static final String p2(int $this$p2) {
        return StringsKt.padStart((String)String.valueOf($this$p2), (int)2, (char)'0');
    }

    /*
     * WARNING - void declaration
     */
    public static final long parseUtcToMillis(String utcString) {
        Intrinsics.checkNotNullParameter((Object)utcString, (String)"utcString");
        try {
            void var3_6;
            void var1_3;
            void var2_5;
            utcString = StringsKt.replace$default((String)StringsKt.replace$default((String)((Object)StringsKt.trim((CharSequence)utcString)).toString(), (String)"T", (String)" ", (boolean)false, (int)4, null), (String)"Z", (String)"", (boolean)false, (int)4, null);
            String[] stringArray = new String[1];
            Object object = stringArray;
            stringArray[0] = " ";
            List parts = StringsKt.split$default((CharSequence)utcString, (String[])object, (boolean)false, (int)0, (int)6, null);
            if (parts.isEmpty()) {
                return 0L;
            }
            object = (String)parts.get(0);
            String[] stringArray2 = new String[1];
            String[] stringArray3 = stringArray2;
            stringArray2[0] = "-";
            List dateSplit = StringsKt.split$default((CharSequence)((CharSequence)object), (String[])stringArray3, (boolean)false, (int)0, (int)6, null);
            if (dateSplit.size() != 3) {
                return 0L;
            }
            Integer n = StringsKt.toIntOrNull((String)((String)dateSplit.get(0)));
            if (n == null) {
                return 0L;
            }
            int year = n;
            Integer n2 = StringsKt.toIntOrNull((String)((String)dateSplit.get(1)));
            if (n2 == null) {
                return 0L;
            }
            int month = n2;
            Integer n3 = StringsKt.toIntOrNull((String)((String)dateSplit.get(2)));
            if (n3 == null) {
                return 0L;
            }
            int day = n3;
            int hour = 0;
            int minute = 0;
            int second = 0;
            if (parts.size() > 1) {
                List list;
                String[] stringArray4 = new String[1];
                String[] stringArray5 = stringArray4;
                stringArray4[0] = ".";
                String string2 = (String)StringsKt.split$default((CharSequence)((CharSequence)list.get(1)), (String[])stringArray5, (boolean)false, (int)0, (int)6, null).get(0);
                String[] stringArray6 = new String[1];
                String[] stringArray7 = stringArray6;
                stringArray6[0] = ":";
                List timeSplit = StringsKt.split$default((CharSequence)string2, (String[])stringArray7, (boolean)false, (int)0, (int)6, null);
                if (!((Collection)timeSplit).isEmpty()) {
                    Integer n4 = StringsKt.toIntOrNull((String)((String)timeSplit.get(0)));
                    int n5 = hour = n4 != null ? n4 : 0;
                }
                if (timeSplit.size() >= 2) {
                    Integer n6 = StringsKt.toIntOrNull((String)((String)timeSplit.get(1)));
                    int n7 = minute = n6 != null ? n6 : 0;
                }
                if (timeSplit.size() >= 3) {
                    Integer n8 = StringsKt.toIntOrNull((String)((String)timeSplit.get(2)));
                    second = n8 != null ? n8 : 0;
                }
            }
            void v12 = var2_5;
            var2_5 = var1_3;
            var1_3 = var3_6;
            void var0_1 = v12;
            var0_1 = var1_3 <= 2 ? var0_1 - true : var0_1;
            var1_3 = var1_3 <= 2 ? var1_3 + 9 : var1_3 - 3;
            var3_6 = (var0_1 >= 0 ? var0_1 : var0_1 - 399) / 400;
            var0_1 -= var3_6 * 400;
            var1_3 = (var1_3 * 153 + 2) / 5 + var2_5 - true;
            var0_1 = var0_1 * 365 + var0_1 / 4 - var0_1 / 100 + var1_3;
            long l = (long)var3_6 * 146097L + (long)var0_1 - 719468L;
            long l2 = l * 86400L + (long)hour * 3600L + (long)minute * 60L + (long)second;
            return l2 * 1000L;
        }
        catch (Exception exception) {
            return 0L;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final long dateToEpochDays(int y, int m, int d) {
        int n;
        void var3_3;
        void var1_1;
        void var2_2;
        int yAdj;
        yAdj = m <= 2 ? y - 1 : yAdj;
        int mAdj = m <= 2 ? m + 9 : m - 3;
        int era = (yAdj >= 0 ? yAdj : yAdj - 399) / 400;
        int yoe = yAdj - era * 400;
        int doy = (mAdj * 153 + 2) / 5 + var2_2 - 1;
        int doe = yoe * 365 + yoe / 4 - yoe / 100 + var1_1;
        return (long)var3_3 * 146097L + (long)n - 719468L;
    }
}

