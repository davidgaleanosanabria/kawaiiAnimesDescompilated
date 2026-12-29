package com.darkdeveloper.kawaiianimes.ui.genres;

import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Comparisons.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/genres/GenreCounts$popular$$inlined$sortedByDescending$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 816)
@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 GenreCatalog.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/GenreCounts\n*L\n1#1,325:1\n26#2:326\n*E\n"})
public final class GenreCounts$popular$$inlined$sortedByDescending$1<T> implements Comparator {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        GenreEntry it = (GenreEntry) t;
        return ComparisonsKt.compareValues(Integer.valueOf(((GenreEntry) t2).getCount()), Integer.valueOf(it.getCount()));
    }
}
