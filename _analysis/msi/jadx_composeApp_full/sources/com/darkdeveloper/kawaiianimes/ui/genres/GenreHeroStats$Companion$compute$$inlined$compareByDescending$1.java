package com.darkdeveloper.kawaiianimes.ui.genres;

import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Comparisons.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/genres/GenreHeroStats$Companion$compute$$inlined$compareByDescending$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 816)
@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 GenreHeroStats.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/GenreHeroStats$Companion\n*L\n1#1,325:1\n26#2:326\n*E\n"})
public final class GenreHeroStats$Companion$compute$$inlined$compareByDescending$1<T> implements Comparator {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        Anime it = (Anime) t;
        return ComparisonsKt.compareValues(Long.valueOf(((Anime) t2).getViews()), Long.valueOf(it.getViews()));
    }
}
