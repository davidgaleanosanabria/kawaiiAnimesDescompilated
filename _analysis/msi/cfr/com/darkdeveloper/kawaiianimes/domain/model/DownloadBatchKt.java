/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.comparisons.ComparisonsKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.sequences.Sequence
 *  kotlin.sequences.SequencesKt
 */
package com.darkdeveloper.kawaiianimes.domain.model;

import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadBatchKt;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadEpisodeRange;
import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\"\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a<\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00040\u00012\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00010\u00062\u0006\u0010\t\u001a\u00020\b\u00a8\u0006\n"}, d2={"planDownloadRanges", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadEpisodeRange;", "episodes", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "episodeLanguages", "", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;", "language", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nDownloadBatch.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadBatch.kt\ncom/darkdeveloper/kawaiianimes/domain/model/DownloadBatchKt\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,38:1\n783#2:39\n*S KotlinDebug\n*F\n+ 1 DownloadBatch.kt\ncom/darkdeveloper/kawaiianimes/domain/model/DownloadBatchKt\n*L\n34#1:39\n*E\n"})
public final class DownloadBatchKt {
    /*
     * WARNING - void declaration
     */
    public static final List<DownloadEpisodeRange> planDownloadRanges(List<Episode> episodes, Map<Integer, ? extends List<? extends AnimeLanguage>> episodeLanguages, AnimeLanguage language) {
        void var2_2;
        void var1_1;
        Sequence sequence;
        Intrinsics.checkNotNullParameter(episodes, (String)"episodes");
        Intrinsics.checkNotNullParameter(episodeLanguages, (String)"episodeLanguages");
        Intrinsics.checkNotNullParameter((Object)((Object)language), (String)"language");
        sequence = SequencesKt.distinctBy((Sequence)SequencesKt.filter((Sequence)CollectionsKt.asSequence((Iterable)((Iterable)sequence)), arg_0 -> DownloadBatchKt.planDownloadRanges$lambda$0((Map)var1_1, (AnimeLanguage)var2_2, arg_0)), (Function1)((Function1)planDownloadRanges.2.INSTANCE));
        return SequencesKt.toList((Sequence)SequencesKt.map((Sequence)SequencesKt.chunked((Sequence)SequencesKt.sortedWith((Sequence)sequence, (Comparator)new Comparator(){

            /*
             * WARNING - void declaration
             */
            public final int compare(T a, T b) {
                void var1_1;
                Comparable comparable;
                a = (Episode)a;
                Episode p0 = (Episode)((Object)comparable);
                comparable = Integer.valueOf(((Episode)a).getNumber());
                return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)Integer.valueOf(var1_1.getNumber()));
            }
        }), (int)20), (Function1)planDownloadRanges.4.INSTANCE));
    }

    /*
     * WARNING - void declaration
     */
    private static final boolean planDownloadRanges$lambda$0(Map $episodeLanguages, AnimeLanguage $language, Episode episode) {
        void var1_1;
        void var2_2;
        Map map2;
        Intrinsics.checkNotNullParameter((Object)episode, (String)"episode");
        List list = (List)map2.get(var2_2.getId());
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        return list.contains(var1_1);
    }
}

