package com.darkdeveloper.kawaiianimes.ui.anime.episodes;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EpisodeSelection.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/episodes/DownloadRangeText.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u001e\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0018\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0002Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DownloadRangeText;", "", "<init>", "()V", "from", "", "numbers", "", "", "part", "start", "end", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DownloadRangeText {
    public static final DownloadRangeText INSTANCE = new DownloadRangeText();

    @JvmField
    private static int $stable;

    private DownloadRangeText() {
    }

    public final String from(Collection<Integer> numbers) {
        Intrinsics.checkNotNullParameter(numbers, "numbers");
        List sorted = CollectionsKt.sorted(CollectionsKt.distinct(numbers));
        if (sorted.isEmpty()) {
            return "";
        }
        List parts = new ArrayList();
        int iIntValue = ((Number) CollectionsKt.first(sorted)).intValue();
        int start = iIntValue;
        int previous = iIntValue;
        Iterator it = CollectionsKt.drop(sorted, 1).iterator();
        while (it.hasNext()) {
            int number = ((Number) it.next()).intValue();
            if (number == previous + 1) {
                previous = number;
            } else {
                parts.add(part(start, previous));
                start = number;
                previous = number;
            }
        }
        parts.add(part(start, previous));
        return CollectionsKt.joinToString$default(parts, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    private static String part(int start, int end) {
        return start == end ? String.valueOf(start) : start + "-" + end;
    }
}
