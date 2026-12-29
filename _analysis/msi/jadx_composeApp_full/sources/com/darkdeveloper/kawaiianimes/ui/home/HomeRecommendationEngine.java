package com.darkdeveloper.kawaiianimes.ui.home;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeRecommendationCandidate;
import com.darkdeveloper.kawaiianimes.domain.model.KeepWatchingItem;
import com.darkdeveloper.kawaiianimes.domain.model.SearchedAnime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: HomeRecommendationEngine.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/HomeRecommendationEngine.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JZ\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u000bJ\u0088\u0001\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00050\u00152\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u00152\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u000b2\u0018\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00190\u0015H\u0002J\u0012\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u0019*\u00020\fH\u0002J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000Ê\u0001\f\b \u0012\b\b!\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/home/HomeRecommendationEngine;", "", "<init>", "()V", "MIN_SECTION_SIZE", "", "SECTION_LIMIT", "RECENT_CANDIDATE_LIMIT", "build", "Lcom/darkdeveloper/kawaiianimes/ui/home/HomeRecommendations;", "catalog", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeRecommendationCandidate;", "keepWatching", "Lcom/darkdeveloper/kawaiianimes/domain/model/KeepWatchingItem;", "favorites", "watching", "completed", "searchHistory", "Lcom/darkdeveloper/kawaiianimes/domain/model/SearchedAnime;", "buildGenreWeights", "", "", "animeById", "genresByAnimeId", "", "normalizedGenres", "stableOrderKey", "", "seedId", "animeId", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nHomeRecommendationEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeRecommendationEngine.kt\ncom/darkdeveloper/kawaiianimes/ui/home/HomeRecommendationEngine\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,150:1\n1379#2,2:151\n1408#2,4:153\n1364#2,2:157\n1441#2,4:159\n1745#2:163\n1820#2,3:164\n1745#2:167\n1820#2,3:168\n1745#2:171\n1820#2,3:172\n1745#2:175\n1820#2,3:176\n777#2:179\n873#2,2:180\n1820#2,3:183\n2199#2,2:187\n2199#2,2:189\n2199#2,2:191\n2199#2,2:193\n2208#2,3:195\n2199#2,2:198\n2118#2,4:200\n1#3:182\n797#4:186\n*S KotlinDebug\n*F\n+ 1 HomeRecommendationEngine.kt\ncom/darkdeveloper/kawaiianimes/ui/home/HomeRecommendationEngine\n*L\n39#1:151,2\n39#1:153,4\n40#1:157,2\n40#1:159,4\n41#1:163\n41#1:164,3\n43#1:167\n43#1:168,3\n45#1:171\n45#1:172,3\n46#1:175\n46#1:176,3\n46#1:179\n46#1:180,2\n75#1:183,3\n132#1:187,2\n133#1:189,2\n134#1:191,2\n135#1:193,2\n136#1:195,3\n127#1:198,2\n61#1:200,4\n91#1:186\n*E\n"})
public final class HomeRecommendationEngine {
    public static final HomeRecommendationEngine INSTANCE = new HomeRecommendationEngine();
    private static final int MIN_SECTION_SIZE = 3;
    private static final int SECTION_LIMIT = 20;
    private static final int RECENT_CANDIDATE_LIMIT = 200;

    @JvmField
    private static int $stable;

    private static final String normalizedGenres$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String lowerCase = StringsKt.trim(it).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    private HomeRecommendationEngine() {
    }

    /* JADX WARN: Code duplicated, block: B:119:0x071c  */
    public final HomeRecommendations build(List<AnimeRecommendationCandidate> catalog, List<KeepWatchingItem> keepWatching, List<Integer> favorites, List<Integer> watching, List<Integer> completed, List<SearchedAnime> searchHistory) {
        Pair pair;
        List listEmptyList;
        String name;
        Pair pair2;
        Intrinsics.checkNotNullParameter(catalog, "catalog");
        Intrinsics.checkNotNullParameter(keepWatching, "keepWatching");
        Intrinsics.checkNotNullParameter(favorites, "favorites");
        Intrinsics.checkNotNullParameter(watching, "watching");
        Intrinsics.checkNotNullParameter(completed, "completed");
        Intrinsics.checkNotNullParameter(searchHistory, "searchHistory");
        if (catalog.isEmpty()) {
            return new HomeRecommendations(null, null, null, 7);
        }
        List<AnimeRecommendationCandidate> $this$associateBy$iv = catalog;
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
        Map destination$iv$iv = new LinkedHashMap(capacity$iv);
        for (Object element$iv$iv : $this$associateBy$iv) {
            AnimeRecommendationCandidate p0 = (AnimeRecommendationCandidate) element$iv$iv;
            destination$iv$iv.put(Integer.valueOf(p0.getId()), element$iv$iv);
        }
        List<AnimeRecommendationCandidate> $this$associate$iv = catalog;
        int capacity$iv2 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv, 10)), 16);
        final Map destination$iv$iv2 = new LinkedHashMap(capacity$iv2);
        for (AnimeRecommendationCandidate it : $this$associate$iv) {
            Pair pair3 = TuplesKt.to(Integer.valueOf(it.getId()), SequencesKt.toSet(SequencesKt.filter(SequencesKt.map(CollectionsKt.asSequence(it.getGenres()), HomeRecommendationEngine::normalizedGenres$lambda$0), AnonymousClass2.INSTANCE)));
            destination$iv$iv2.put(pair3.getFirst(), pair3.getSecond());
        }
        List listPlus = CollectionsKt.plus(watching, completed);
        List<KeepWatchingItem> $this$map$iv = keepWatching;
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            KeepWatchingItem it2 = (KeepWatchingItem) item$iv$iv;
            destination$iv$iv3.add(Integer.valueOf(it2.getProgress().getAnimeId()));
        }
        HashSet excludedIds = CollectionsKt.toHashSet(CollectionsKt.plus(listPlus, (List) destination$iv$iv3));
        List listPlus2 = CollectionsKt.plus(watching, completed);
        List<KeepWatchingItem> $this$map$iv2 = keepWatching;
        Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            KeepWatchingItem it3 = (KeepWatchingItem) item$iv$iv2;
            destination$iv$iv4.add(Integer.valueOf(it3.getProgress().getAnimeId()));
        }
        HashSet watchedOrWatchingIds = CollectionsKt.toHashSet(CollectionsKt.plus(listPlus2, (List) destination$iv$iv4));
        List $this$build_u24lambda_u244 = CollectionsKt.createListBuilder();
        List<KeepWatchingItem> $this$map$iv3 = keepWatching;
        Collection destination$iv$iv5 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
        for (Object item$iv$iv3 : $this$map$iv3) {
            KeepWatchingItem it4 = (KeepWatchingItem) item$iv$iv3;
            destination$iv$iv5.add(Integer.valueOf(it4.getProgress().getAnimeId()));
        }
        $this$build_u24lambda_u244.addAll((List) destination$iv$iv5);
        List<SearchedAnime> $this$map$iv4 = searchHistory;
        Collection destination$iv$iv6 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv4, 10));
        for (Object item$iv$iv4 : $this$map$iv4) {
            SearchedAnime it5 = (SearchedAnime) item$iv$iv4;
            destination$iv$iv6.add(Integer.valueOf(it5.getAnimeId()));
        }
        Iterable $this$filter$iv = (List) destination$iv$iv6;
        Collection destination$iv$iv7 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv) {
            Integer p1 = (Integer) element$iv$iv2;
            if (watchedOrWatchingIds.contains(p1)) {
                destination$iv$iv7.add(element$iv$iv2);
            }
        }
        $this$build_u24lambda_u244.addAll((List) destination$iv$iv7);
        $this$build_u24lambda_u244.addAll(completed);
        $this$build_u24lambda_u244.addAll(watching);
        Iterator it6 = CollectionsKt.take(CollectionsKt.distinct(CollectionsKt.build($this$build_u24lambda_u244)), 30).iterator();
        while (true) {
            if (!it6.hasNext()) {
                pair = null;
                break;
            }
            int seedId = ((Number) it6.next()).intValue();
            final AnimeRecommendationCandidate seed = (AnimeRecommendationCandidate) destination$iv$iv.get(Integer.valueOf(seedId));
            if (seed == null) {
                pair2 = null;
            } else {
                Set setEmptySet = (Set) destination$iv$iv2.get(Integer.valueOf(seedId));
                if (setEmptySet == null) {
                    setEmptySet = SetsKt.emptySet();
                }
                final Set seedGenres = setEmptySet;
                if (setEmptySet.size() < 2) {
                    pair2 = null;
                } else {
                    Sequence sequenceFilter = SequencesKt.filter(CollectionsKt.asSequence(catalog), (v4) -> {
                        return build$lambda$5$0(r1, r2, r3, r4, v4);
                    });
                    final Comparator comparator = new Comparator() { // from class: com.darkdeveloper.kawaiianimes.ui.home.HomeRecommendationEngine$build$lambda$5$$inlined$compareByDescending$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            int i;
                            int i2;
                            Set setEmptySet2 = (Set) destination$iv$iv2.get(Integer.valueOf(((AnimeRecommendationCandidate) t2).getId()));
                            if (setEmptySet2 == null) {
                                setEmptySet2 = SetsKt.emptySet();
                            }
                            Set set = setEmptySet2;
                            if ((set instanceof Collection) && set.isEmpty()) {
                                i = 0;
                            } else {
                                int i3 = 0;
                                Iterator<T> it7 = set.iterator();
                                while (it7.hasNext()) {
                                    if (seedGenres.contains((String) it7.next())) {
                                        i3++;
                                        if (i3 < 0) {
                                            CollectionsKt.throwCountOverflow();
                                        }
                                    }
                                }
                                i = i3;
                            }
                            Integer numValueOf = Integer.valueOf(i);
                            Set setEmptySet3 = (Set) destination$iv$iv2.get(Integer.valueOf(((AnimeRecommendationCandidate) t).getId()));
                            if (setEmptySet3 == null) {
                                setEmptySet3 = SetsKt.emptySet();
                            }
                            Set set2 = setEmptySet3;
                            if ((set2 instanceof Collection) && set2.isEmpty()) {
                                i2 = 0;
                            } else {
                                int i4 = 0;
                                Iterator<T> it8 = set2.iterator();
                                while (it8.hasNext()) {
                                    if (seedGenres.contains((String) it8.next())) {
                                        i4++;
                                        if (i4 < 0) {
                                            CollectionsKt.throwCountOverflow();
                                        }
                                    }
                                }
                                i2 = i4;
                            }
                            return ComparisonsKt.compareValues(numValueOf, Integer.valueOf(i2));
                        }
                    };
                    List list = SequencesKt.toList(SequencesKt.take(SequencesKt.sortedWith(sequenceFilter, new Comparator() { // from class: com.darkdeveloper.kawaiianimes.ui.home.HomeRecommendationEngine$build$lambda$5$$inlined$thenBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            int previousCompare = comparator.compare(t, t2);
                            if (previousCompare != 0) {
                                return previousCompare;
                            }
                            AnimeRecommendationCandidate candidate = (AnimeRecommendationCandidate) t;
                            AnimeRecommendationCandidate candidate2 = (AnimeRecommendationCandidate) t2;
                            return ComparisonsKt.compareValues(Long.valueOf(HomeRecommendationEngine.access$stableOrderKey(HomeRecommendationEngine.INSTANCE, seed.getId(), candidate.getId())), Long.valueOf(HomeRecommendationEngine.access$stableOrderKey(HomeRecommendationEngine.INSTANCE, seed.getId(), candidate2.getId())));
                        }
                    }), 20));
                    List list2 = list.size() >= 3 ? list : null;
                    if (list2 != null) {
                        List it7 = list2;
                        pair2 = TuplesKt.to(seed, it7);
                    } else {
                        pair2 = null;
                    }
                }
            }
            Pair pair4 = pair2;
            if (pair2 != null) {
                pair = pair4;
                break;
            }
        }
        Pair becauseResult = pair;
        List listEmptyList2 = pair != null ? (List) pair.getSecond() : null;
        if (listEmptyList2 == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        List becauseYouWatched = listEmptyList2;
        List $this$mapTo$iv = listEmptyList2;
        Collection destination$iv = new HashSet();
        for (Object item$iv : $this$mapTo$iv) {
            AnimeRecommendationCandidate p2 = (AnimeRecommendationCandidate) item$iv;
            destination$iv.add(Integer.valueOf(p2.getId()));
        }
        HashSet becauseIds = (HashSet) destination$iv;
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        Iterator<T> it8 = keepWatching.iterator();
        while (it8.hasNext()) {
            buildGenreWeights$lambda$0$addAnime(destination$iv$iv, destination$iv$iv2, mapCreateMapBuilder, ((KeepWatchingItem) it8.next()).getProgress().getAnimeId(), 5);
        }
        Iterator<T> it9 = watching.iterator();
        while (it9.hasNext()) {
            buildGenreWeights$lambda$0$addAnime(destination$iv$iv, destination$iv$iv2, mapCreateMapBuilder, ((Number) it9.next()).intValue(), 4);
        }
        Iterator<T> it10 = favorites.iterator();
        while (it10.hasNext()) {
            buildGenreWeights$lambda$0$addAnime(destination$iv$iv, destination$iv$iv2, mapCreateMapBuilder, ((Number) it10.next()).intValue(), 3);
        }
        Iterator<T> it11 = completed.iterator();
        while (it11.hasNext()) {
            buildGenreWeights$lambda$0$addAnime(destination$iv$iv, destination$iv$iv2, mapCreateMapBuilder, ((Number) it11.next()).intValue(), 2);
        }
        int i = 0;
        for (Object obj : CollectionsKt.take(searchHistory, 10)) {
            int i2 = i;
            i++;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            buildGenreWeights$lambda$0$addAnime(destination$iv$iv, destination$iv$iv2, mapCreateMapBuilder, ((SearchedAnime) obj).getAnimeId(), i2 < 3 ? 2 : 1);
        }
        Map genreWeights = MapsKt.build(mapCreateMapBuilder);
        if (genreWeights.isEmpty()) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            Sequence sequenceFilter2 = SequencesKt.filter(SequencesKt.map(SequencesKt.filter(SequencesKt.take(SequencesKt.sortedWith(CollectionsKt.asSequence(catalog), new Comparator() { // from class: com.darkdeveloper.kawaiianimes.ui.home.HomeRecommendationEngine$build$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    AnimeRecommendationCandidate p3 = (AnimeRecommendationCandidate) t;
                    return ComparisonsKt.compareValues(Integer.valueOf(((AnimeRecommendationCandidate) t2).getId()), Integer.valueOf(p3.getId()));
                }
            }), RECENT_CANDIDATE_LIMIT), (v2) -> {
                return build$lambda$8(r1, r2, v2);
            }), (v2) -> {
                return build$lambda$9(r1, r2, v2);
            }), HomeRecommendationEngine::build$lambda$10);
            final Comparator comparator2 = new Comparator() { // from class: com.darkdeveloper.kawaiianimes.ui.home.HomeRecommendationEngine$build$$inlined$compareByDescending$1
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    Pair it12 = (Pair) t;
                    return ComparisonsKt.compareValues((Comparable) ((Pair) t2).getSecond(), (Comparable) it12.getSecond());
                }
            };
            List list3 = SequencesKt.toList(SequencesKt.take(SequencesKt.map(SequencesKt.sortedWith(sequenceFilter2, new Comparator() { // from class: com.darkdeveloper.kawaiianimes.ui.home.HomeRecommendationEngine$build$$inlined$thenByDescending$1
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    int previousCompare = comparator2.compare(t, t2);
                    if (previousCompare != 0) {
                        return previousCompare;
                    }
                    Pair it12 = (Pair) t;
                    return ComparisonsKt.compareValues(Integer.valueOf(((AnimeRecommendationCandidate) ((Pair) t2).getFirst()).getId()), Integer.valueOf(((AnimeRecommendationCandidate) it12.getFirst()).getId()));
                }
            }), new PropertyReference1Impl() { // from class: com.darkdeveloper.kawaiianimes.ui.home.HomeRecommendationEngine$build$newForYou$7
                public final Object get(Object receiver0) {
                    return ((Pair) receiver0).getFirst();
                }
            }), 20));
            listEmptyList = list3.size() >= 3 ? list3 : null;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
        }
        List newForYou = listEmptyList;
        if (becauseResult != null) {
            AnimeRecommendationCandidate animeRecommendationCandidate = (AnimeRecommendationCandidate) becauseResult.getFirst();
            if (animeRecommendationCandidate != null) {
                name = animeRecommendationCandidate.getName();
            } else {
                name = null;
            }
        } else {
            name = null;
        }
        return new HomeRecommendations(name, becauseYouWatched, newForYou);
    }

    private static final boolean build$lambda$5$0(AnimeRecommendationCandidate $seed, HashSet $excludedIds, Map $genresByAnimeId, Set $seedGenres, AnimeRecommendationCandidate candidate) {
        int i;
        Intrinsics.checkNotNullParameter(candidate, "candidate");
        if (candidate.getId() == $seed.getId() || $excludedIds.contains(Integer.valueOf(candidate.getId()))) {
            return false;
        }
        Iterable iterableEmptySet = (Set) $genresByAnimeId.get(Integer.valueOf(candidate.getId()));
        if (iterableEmptySet == null) {
            iterableEmptySet = SetsKt.emptySet();
        }
        Iterable<String> $this$count$iv = iterableEmptySet;
        if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
            i = 0;
        } else {
            int count$iv = 0;
            for (String p0 : $this$count$iv) {
                if ($seedGenres.contains(p0)) {
                    count$iv++;
                    if (count$iv < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            i = count$iv;
        }
        return i >= 2;
    }

    private static final boolean build$lambda$8(HashSet $excludedIds, HashSet $becauseIds, AnimeRecommendationCandidate it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ($excludedIds.contains(Integer.valueOf(it.getId())) || $becauseIds.contains(Integer.valueOf(it.getId()))) ? false : true;
    }

    private static final Pair build$lambda$9(Map $genresByAnimeId, Map $genreWeights, AnimeRecommendationCandidate anime) {
        Intrinsics.checkNotNullParameter(anime, "anime");
        Set setEmptySet = (Set) $genresByAnimeId.get(Integer.valueOf(anime.getId()));
        if (setEmptySet == null) {
            setEmptySet = SetsKt.emptySet();
        }
        int iIntValue = 0;
        for (Object obj : setEmptySet) {
            int i = iIntValue;
            String it = (String) obj;
            Integer num = (Integer) $genreWeights.get(it);
            iIntValue = i + (num != null ? num.intValue() : 0);
        }
        return TuplesKt.to(anime, Integer.valueOf(iIntValue));
    }

    private static final boolean build$lambda$10(Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        return ((Number) pair.component2()).intValue() > 0;
    }

    private static Map<String, Integer> buildGenreWeights(Map<Integer, AnimeRecommendationCandidate> animeById, List<KeepWatchingItem> keepWatching, List<Integer> favorites, List<Integer> watching, List<Integer> completed, List<SearchedAnime> searchHistory, Map<Integer, ? extends Set<String>> genresByAnimeId) {
        Map $this$buildGenreWeights_u24lambda_u240 = MapsKt.createMapBuilder();
        for (KeepWatchingItem it : keepWatching) {
            buildGenreWeights$lambda$0$addAnime(animeById, genresByAnimeId, $this$buildGenreWeights_u24lambda_u240, it.getProgress().getAnimeId(), 5);
        }
        Iterator<T> it2 = watching.iterator();
        while (it2.hasNext()) {
            int it3 = ((Number) it2.next()).intValue();
            buildGenreWeights$lambda$0$addAnime(animeById, genresByAnimeId, $this$buildGenreWeights_u24lambda_u240, it3, 4);
        }
        Iterator<T> it4 = favorites.iterator();
        while (it4.hasNext()) {
            int it5 = ((Number) it4.next()).intValue();
            buildGenreWeights$lambda$0$addAnime(animeById, genresByAnimeId, $this$buildGenreWeights_u24lambda_u240, it5, 3);
        }
        Iterator<T> it6 = completed.iterator();
        while (it6.hasNext()) {
            int it7 = ((Number) it6.next()).intValue();
            buildGenreWeights$lambda$0$addAnime(animeById, genresByAnimeId, $this$buildGenreWeights_u24lambda_u240, it7, 2);
        }
        Iterable $this$forEachIndexed$iv = CollectionsKt.take(searchHistory, 10);
        int index$iv = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index = index$iv;
            index$iv++;
            if (index < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            SearchedAnime item = (SearchedAnime) item$iv;
            buildGenreWeights$lambda$0$addAnime(animeById, genresByAnimeId, $this$buildGenreWeights_u24lambda_u240, item.getAnimeId(), index < 3 ? 2 : 1);
        }
        return MapsKt.build($this$buildGenreWeights_u24lambda_u240);
    }

    private static final void buildGenreWeights$lambda$0$addAnime(Map<Integer, AnimeRecommendationCandidate> map, Map<Integer, ? extends Set<String>> map2, Map<String, Integer> map3, int animeId, int weight) {
        if (map.containsKey(Integer.valueOf(animeId))) {
            Set<String> setEmptySet = map2.get(Integer.valueOf(animeId));
            if (setEmptySet == null) {
                setEmptySet = SetsKt.emptySet();
            }
            for (String genre : setEmptySet) {
                Integer num = map3.get(genre);
                map3.put(genre, Integer.valueOf((num != null ? num.intValue() : 0) + weight));
            }
        }
    }

    private static Set<String> normalizedGenres(AnimeRecommendationCandidate $this$normalizedGenres) {
        return SequencesKt.toSet(SequencesKt.filter(SequencesKt.map(CollectionsKt.asSequence($this$normalizedGenres.getGenres()), HomeRecommendationEngine::normalizedGenres$lambda$0), AnonymousClass2.INSTANCE));
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.home.HomeRecommendationEngine$normalizedGenres$2, reason: invalid class name */
    /* JADX INFO: compiled from: HomeRecommendationEngine.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/HomeRecommendationEngine$normalizedGenres$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<String, Boolean> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        AnonymousClass2() {
            super(1, StringsKt.class, "isNotEmpty", "isNotEmpty(Ljava/lang/CharSequence;)Z", 1);
        }

        private static Boolean invoke(String p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return Boolean.valueOf(p0.length() > 0);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
            String str = (String) p1;
            Intrinsics.checkNotNullParameter(str, "p0");
            return Boolean.valueOf(str.length() > 0);
        }
    }

    private static long stableOrderKey(int seedId, int animeId) {
        return ((((long) animeId) * 1103515245) + (((long) seedId) * 12345)) & 2147483647L;
    }

    public static final /* synthetic */ long access$stableOrderKey(HomeRecommendationEngine $this, int seedId, int animeId) {
        return ((((long) animeId) * 1103515245) + (((long) seedId) * 12345)) & 2147483647L;
    }
}
