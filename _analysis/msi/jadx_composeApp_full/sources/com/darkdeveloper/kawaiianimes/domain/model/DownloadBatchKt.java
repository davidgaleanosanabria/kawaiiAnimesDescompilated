package com.darkdeveloper.kawaiianimes.domain.model;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: DownloadBatch.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/model/DownloadBatchKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\"\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a<\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00040\u00012\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00010\u00062\u0006\u0010\t\u001a\u00020\b¨\u0006\n"}, d2 = {"planDownloadRanges", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadEpisodeRange;", "episodes", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "episodeLanguages", "", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;", "language", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nDownloadBatch.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadBatch.kt\ncom/darkdeveloper/kawaiianimes/domain/model/DownloadBatchKt\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,38:1\n783#2:39\n*S KotlinDebug\n*F\n+ 1 DownloadBatch.kt\ncom/darkdeveloper/kawaiianimes/domain/model/DownloadBatchKt\n*L\n34#1:39\n*E\n"})
public final class DownloadBatchKt {
    public static final List<DownloadEpisodeRange> planDownloadRanges(List<Episode> list, Map<Integer, ? extends List<? extends AnimeLanguage>> map, AnimeLanguage language) {
        Intrinsics.checkNotNullParameter(list, "episodes");
        Intrinsics.checkNotNullParameter(map, "episodeLanguages");
        Intrinsics.checkNotNullParameter(language, "language");
        return SequencesKt.toList(SequencesKt.map(SequencesKt.chunked(SequencesKt.sortedWith(SequencesKt.distinctBy(SequencesKt.filter(CollectionsKt.asSequence(list), (v2) -> {
            return planDownloadRanges$lambda$0(r1, r2, v2);
        }), new PropertyReference1Impl() { // from class: com.darkdeveloper.kawaiianimes.domain.model.DownloadBatchKt.planDownloadRanges.2
            public final Object get(Object receiver0) {
                return Integer.valueOf(((Episode) receiver0).getId());
            }
        }), new Comparator() { // from class: com.darkdeveloper.kawaiianimes.domain.model.DownloadBatchKt$planDownloadRanges$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Episode p0 = (Episode) t2;
                return ComparisonsKt.compareValues(Integer.valueOf(((Episode) t).getNumber()), Integer.valueOf(p0.getNumber()));
            }
        }), 20), AnonymousClass4.INSTANCE));
    }

    private static final boolean planDownloadRanges$lambda$0(Map $episodeLanguages, AnimeLanguage $language, Episode episode) {
        Intrinsics.checkNotNullParameter(episode, "episode");
        List listEmptyList = (List) $episodeLanguages.get(Integer.valueOf(episode.getId()));
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        return listEmptyList.contains($language);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.domain.model.DownloadBatchKt$planDownloadRanges$4, reason: invalid class name */
    /* JADX INFO: compiled from: DownloadBatch.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/model/DownloadBatchKt$planDownloadRanges$4.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function1<List<? extends Episode>, DownloadEpisodeRange> {
        public static final AnonymousClass4 INSTANCE = new AnonymousClass4();

        AnonymousClass4() {
            super(1, DownloadEpisodeRange.class, "<init>", "<init>(Ljava/util/List;)V", 0);
        }

        private static DownloadEpisodeRange invoke(List<Episode> list) {
            Intrinsics.checkNotNullParameter(list, "p0");
            return new DownloadEpisodeRange(list);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
            List list = (List) p1;
            Intrinsics.checkNotNullParameter(list, "p0");
            return new DownloadEpisodeRange(list);
        }
    }
}
