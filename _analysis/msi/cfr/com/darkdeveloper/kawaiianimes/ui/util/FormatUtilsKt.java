/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.math.MathKt
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.ui.util;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u0016\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0010\u0010\u0004\u001a\u00020\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001\"\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2={"compactDecimalFormat", "", "value", "", "dateEsp", "date", "spanishMonths", "", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nFormatUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FormatUtils.kt\ncom/darkdeveloper/kawaiianimes/ui/util/FormatUtilsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,52:1\n1#2:53\n*E\n"})
public final class FormatUtilsKt {
    private static final List<String> spanishMonths;

    public static final String compactDecimalFormat(long value) {
        long l;
        if (value >= 1000000000L) {
            double d = (double)MathKt.roundToInt((double)((double)value / 1.0E8)) / 10.0;
            return d + "B";
        }
        if (value >= 1000000L) {
            double d = (double)MathKt.roundToInt((double)((double)value / 100000.0)) / 10.0;
            return d + "M";
        }
        if (value >= 1000L) {
            double d = (double)MathKt.roundToInt((double)((double)value / 100.0)) / 10.0;
            return d + "K";
        }
        return String.valueOf(l);
    }

    /*
     * WARNING - void declaration
     */
    public static final String dateEsp(String date) {
        Object object = date;
        if (object == null || StringsKt.isBlank((CharSequence)object)) {
            return "\u2014";
        }
        try {
            void var3_5;
            void var2_3;
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "-";
            List parts = StringsKt.split$default((CharSequence)date, (String[])stringArray2, (boolean)false, (int)0, (int)6, null);
            if (parts.size() < 3) {
                return date;
            }
            Integer n = StringsKt.toIntOrNull((String)((String)parts.get(2)));
            if (n == null) {
                return date;
            }
            int day = n;
            Integer n2 = StringsKt.toIntOrNull((String)((String)parts.get(1)));
            if (n2 == null) {
                return date;
            }
            int month = n2;
            String year = (String)parts.get(0);
            List<String> list = spanishMonths;
            if (!(--month >= 0 ? month < list.size() : false)) {
                return date;
            }
            String monthName = list.get(month);
            object = (int)var2_3 + " de " + (String)var3_5 + " de " + (String)object;
        }
        catch (Exception exception) {
            String string2;
            object = string2;
        }
        return object;
    }

    static {
        Object[] objectArray = new String[12];
        Object[] objectArray2 = objectArray;
        objectArray[0] = "enero";
        objectArray2[1] = "febrero";
        objectArray2[2] = "marzo";
        objectArray2[3] = "abril";
        objectArray2[4] = "mayo";
        objectArray2[5] = "junio";
        objectArray2[6] = "julio";
        objectArray2[7] = "agosto";
        objectArray2[8] = "septiembre";
        objectArray2[9] = "octubre";
        objectArray2[10] = "noviembre";
        objectArray2[11] = "diciembre";
        spanishMonths = CollectionsKt.listOf((Object[])objectArray2);
    }
}

