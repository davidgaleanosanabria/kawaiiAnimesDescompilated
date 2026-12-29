package com.darkdeveloper.kawaiianimes.ui.anime.episodes;

import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DownloadSource.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/episodes/DownloadSourceKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a \u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0000¨\u0006\u0005"}, d2 = {"numbers", "", "", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DownloadSource;", "available", "KawaiiAnimesKMP:composeApp"})
public final class DownloadSourceKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static List<Integer> numbers(DownloadSource $this$numbers, List<Integer> list) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter($this$numbers, "<this>");
        Intrinsics.checkNotNullParameter(list, "available");
        if (Intrinsics.areEqual($this$numbers, DownloadSource.All.INSTANCE)) {
            return CollectionsKt.sorted(list);
        }
        if ($this$numbers instanceof DownloadSource.Selected) {
            return CollectionsKt.sorted(((DownloadSource.Selected) $this$numbers).getNumbers());
        }
        throw new NoWhenBranchMatchedException();
    }
}
