/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.anime.episodes;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u001e\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0018\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0002\u00ca\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DownloadRangeText;", "", "<init>", "()V", "from", "", "numbers", "", "", "part", "start", "end", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class DownloadRangeText {
    public static final DownloadRangeText INSTANCE = new DownloadRangeText();
    @JvmField
    private static int $stable;

    private DownloadRangeText() {
    }

    /*
     * WARNING - void declaration
     */
    public final String from(Collection<Integer> numbers) {
        void var2_2;
        void var3_3;
        Iterator iterator;
        int start2;
        Intrinsics.checkNotNullParameter(numbers, (String)"numbers");
        List sorted = CollectionsKt.sorted((Iterable)CollectionsKt.distinct((Iterable)numbers));
        if (sorted.isEmpty()) {
            return "";
        }
        List parts = new ArrayList();
        int previous = start2 = ((Number)CollectionsKt.first((List)sorted)).intValue();
        iterator = CollectionsKt.drop((Iterable)((Iterable)((Object)iterator)), (int)1).iterator();
        while (iterator.hasNext()) {
            int number = ((Number)iterator.next()).intValue();
            if (number == previous + 1) {
                previous = number;
                continue;
            }
            ((Collection)parts).add(DownloadRangeText.part(start2, previous));
            start2 = number;
            previous = number;
        }
        ((Collection)parts).add(DownloadRangeText.part((int)var3_3, previous));
        return CollectionsKt.joinToString$default((Iterable)((Iterable)var2_2), (CharSequence)",", null, null, (int)0, null, null, (int)62, null);
    }

    /*
     * WARNING - void declaration
     */
    private static String part(int start2, int end) {
        void var1_1;
        int n;
        if (start2 == end) {
            return String.valueOf(start2);
        }
        return n + "-" + (int)var1_1;
    }
}

