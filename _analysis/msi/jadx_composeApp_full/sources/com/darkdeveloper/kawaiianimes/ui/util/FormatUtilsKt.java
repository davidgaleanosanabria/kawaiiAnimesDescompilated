package com.darkdeveloper.kawaiianimes.ui.util;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: FormatUtils.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/util/FormatUtilsKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0010\u0010\u0004\u001a\u00020\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001\"\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"compactDecimalFormat", "", "value", "", "dateEsp", "date", "spanishMonths", "", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nFormatUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FormatUtils.kt\ncom/darkdeveloper/kawaiianimes/ui/util/FormatUtilsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,52:1\n1#2:53\n*E\n"})
public final class FormatUtilsKt {
    private static final List<String> spanishMonths = CollectionsKt.listOf(new String[]{"enero", "febrero", "marzo", "abril", "mayo", "junio", "julio", "agosto", "septiembre", "octubre", "noviembre", "diciembre"});

    public static final String compactDecimalFormat(long value) {
        if (value >= 1000000000) {
            return (((double) MathKt.roundToInt(value / 1.0E8d)) / 10.0d) + "B";
        }
        if (value >= 1000000) {
            return (((double) MathKt.roundToInt(value / 100000.0d)) / 10.0d) + "M";
        }
        if (value >= 1000) {
            return (((double) MathKt.roundToInt(value / 100.0d)) / 10.0d) + "K";
        }
        return String.valueOf(value);
    }

    public static final String dateEsp(String date) {
        String str;
        String str2 = date;
        if (str2 == null || StringsKt.isBlank(str2)) {
            return "—";
        }
        try {
            List parts = StringsKt.split$default(date, new String[]{"-"}, false, 0, 6, (Object) null);
            if (parts.size() < 3) {
                return date;
            }
            Integer intOrNull = StringsKt.toIntOrNull((String) parts.get(2));
            if (intOrNull == null) {
                return date;
            }
            int day = intOrNull.intValue();
            Integer intOrNull2 = StringsKt.toIntOrNull((String) parts.get(1));
            if (intOrNull2 == null) {
                return date;
            }
            int month = intOrNull2.intValue();
            String year = (String) parts.get(0);
            List<String> list = spanishMonths;
            int i = month - 1;
            boolean z = i >= 0 && i < list.size();
            if (!z) {
                return date;
            }
            String monthName = list.get(i);
            str = day + " de " + monthName + " de " + year;
        } catch (Exception unused) {
            str = date;
        }
        return str;
    }
}
