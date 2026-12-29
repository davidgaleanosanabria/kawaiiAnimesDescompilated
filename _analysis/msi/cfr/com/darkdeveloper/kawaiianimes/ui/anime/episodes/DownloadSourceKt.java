/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.anime.episodes;

import com.darkdeveloper.kawaiianimes.ui.anime.episodes.DownloadSource;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a \u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0000\u00a8\u0006\u0005"}, d2={"numbers", "", "", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DownloadSource;", "available", "KawaiiAnimesKMP:composeApp"})
public final class DownloadSourceKt {
    /*
     * WARNING - void declaration
     */
    private static List<Integer> numbers(DownloadSource $this$numbers, List<Integer> available) {
        Intrinsics.checkNotNullParameter((Object)$this$numbers, (String)"<this>");
        Intrinsics.checkNotNullParameter(available, (String)"available");
        DownloadSource downloadSource = $this$numbers;
        if (Intrinsics.areEqual((Object)downloadSource, (Object)DownloadSource.All.INSTANCE)) {
            void var1_1;
            return CollectionsKt.sorted((Iterable)((Iterable)var1_1));
        }
        if (downloadSource instanceof DownloadSource.Selected) {
            DownloadSource downloadSource2;
            return CollectionsKt.sorted((Iterable)((DownloadSource.Selected)downloadSource2).getNumbers());
        }
        throw new NoWhenBranchMatchedException();
    }
}

