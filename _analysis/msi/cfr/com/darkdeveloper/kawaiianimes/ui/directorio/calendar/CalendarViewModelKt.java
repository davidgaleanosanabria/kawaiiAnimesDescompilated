/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 */
package com.darkdeveloper.kawaiianimes.ui.directorio.calendar;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0003"}, d2={"DAY_NAMES", "", "", "KawaiiAnimesKMP:composeApp"})
public final class CalendarViewModelKt {
    private static final List<String> DAY_NAMES;

    public static final /* synthetic */ List access$getDAY_NAMES$p() {
        return DAY_NAMES;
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
        DAY_NAMES = CollectionsKt.listOf((Object[])objectArray2);
    }
}

