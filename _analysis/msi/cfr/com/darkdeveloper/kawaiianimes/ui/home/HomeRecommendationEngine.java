/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.collections.SetsKt
 *  kotlin.comparisons.ComparisonsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.sequences.Sequence
 *  kotlin.sequences.SequencesKt
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.ui.home;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeRecommendationCandidate;
import com.darkdeveloper.kawaiianimes.domain.model.KeepWatchingItem;
import com.darkdeveloper.kawaiianimes.domain.model.SearchedAnime;
import com.darkdeveloper.kawaiianimes.ui.home.HomeRecommendationEngine;
import com.darkdeveloper.kawaiianimes.ui.home.HomeRecommendations;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003JZ\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u000bJ\u0088\u0001\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00050\u00152\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u00152\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u000b2\u0018\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00190\u0015H\u0002J\u0012\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u0019*\u00020\fH\u0002J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b \u0012\b\b!\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u001f"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/home/HomeRecommendationEngine;", "", "<init>", "()V", "MIN_SECTION_SIZE", "", "SECTION_LIMIT", "RECENT_CANDIDATE_LIMIT", "build", "Lcom/darkdeveloper/kawaiianimes/ui/home/HomeRecommendations;", "catalog", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeRecommendationCandidate;", "keepWatching", "Lcom/darkdeveloper/kawaiianimes/domain/model/KeepWatchingItem;", "favorites", "watching", "completed", "searchHistory", "Lcom/darkdeveloper/kawaiianimes/domain/model/SearchedAnime;", "buildGenreWeights", "", "", "animeById", "genresByAnimeId", "", "normalizedGenres", "stableOrderKey", "", "seedId", "animeId", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nHomeRecommendationEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeRecommendationEngine.kt\ncom/darkdeveloper/kawaiianimes/ui/home/HomeRecommendationEngine\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,150:1\n1379#2,2:151\n1408#2,4:153\n1364#2,2:157\n1441#2,4:159\n1745#2:163\n1820#2,3:164\n1745#2:167\n1820#2,3:168\n1745#2:171\n1820#2,3:172\n1745#2:175\n1820#2,3:176\n777#2:179\n873#2,2:180\n1820#2,3:183\n2199#2,2:187\n2199#2,2:189\n2199#2,2:191\n2199#2,2:193\n2208#2,3:195\n2199#2,2:198\n2118#2,4:200\n1#3:182\n797#4:186\n*S KotlinDebug\n*F\n+ 1 HomeRecommendationEngine.kt\ncom/darkdeveloper/kawaiianimes/ui/home/HomeRecommendationEngine\n*L\n39#1:151,2\n39#1:153,4\n40#1:157,2\n40#1:159,4\n41#1:163\n41#1:164,3\n43#1:167\n43#1:168,3\n45#1:171\n45#1:172,3\n46#1:175\n46#1:176,3\n46#1:179\n46#1:180,2\n75#1:183,3\n132#1:187,2\n133#1:189,2\n134#1:191,2\n135#1:193,2\n136#1:195,3\n127#1:198,2\n61#1:200,4\n91#1:186\n*E\n"})
public final class HomeRecommendationEngine {
    public static final HomeRecommendationEngine INSTANCE = new HomeRecommendationEngine();
    private static final int MIN_SECTION_SIZE = 3;
    private static final int SECTION_LIMIT = 20;
    private static final int RECENT_CANDIDATE_LIMIT = 200;
    @JvmField
    private static int $stable;

    private HomeRecommendationEngine() {
    }

    /*
     * WARNING - void declaration
     */
    public final HomeRecommendations build(List<AnimeRecommendationCandidate> catalog, List<KeepWatchingItem> keepWatching, List<Integer> favorites, List<Integer> watching2, List<Integer> completed, List<SearchedAnime> searchHistory) {
        Object object;
        SearchedAnime searchedAnime;
        Object object2;
        Map p0;
        void $this$mapTo$iv;
        List list;
        Iterable becauseResult;
        Iterable iterable;
        Iterable seedId22;
        Iterator iterator;
        HashSet excludedIds;
        Map genresByAnimeId;
        Object object3;
        Map animeById;
        Object object4;
        block27: {
            Object element$iv$iv;
            Iterator $this$filterTo$iv$iv;
            void $this$filter$iv;
            Object item$iv$iv;
            Iterator $this$mapTo$iv$iv;
            void $this$mapTo$iv$iv2;
            Iterable $this$map$iv;
            SearchedAnime it;
            Object item$iv$iv2;
            Object $this$mapTo$iv$iv3;
            void $this$map$iv2;
            Object it2;
            void $this$associateTo$iv$iv;
            void $this$associateByTo$iv$iv;
            Intrinsics.checkNotNullParameter(catalog, (String)"catalog");
            Intrinsics.checkNotNullParameter(keepWatching, (String)"keepWatching");
            Intrinsics.checkNotNullParameter(favorites, (String)"favorites");
            Intrinsics.checkNotNullParameter(watching2, (String)"watching");
            Intrinsics.checkNotNullParameter(completed, (String)"completed");
            Intrinsics.checkNotNullParameter(searchHistory, (String)"searchHistory");
            if (catalog.isEmpty()) {
                return new HomeRecommendations(null, null, null, 7);
            }
            Iterable $this$associateBy$iv = catalog;
            int capacity$iv22 = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associateBy$iv, (int)10)), (int)16);
            Iterable iterable2 = $this$associateBy$iv;
            Object destination$iv$iv = new LinkedHashMap(capacity$iv22);
            for (Object element$iv$iv2 : $this$associateByTo$iv$iv) {
                void p02;
                AnimeRecommendationCandidate animeRecommendationCandidate = (AnimeRecommendationCandidate)element$iv$iv2;
                object4 = destination$iv$iv;
                object4.put(p02.getId(), element$iv$iv2);
            }
            animeById = destination$iv$iv;
            Iterable $this$associate$iv = catalog;
            int capacity$iv32 = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associate$iv, (int)10)), (int)16);
            destination$iv$iv = $this$associate$iv;
            Object destination$iv$iv2 = new LinkedHashMap(capacity$iv32);
            for (Object element$iv$iv3 : $this$associateTo$iv$iv) {
                object3 = destination$iv$iv2;
                it2 = (AnimeRecommendationCandidate)element$iv$iv3;
                element$iv$iv3 = it2;
                it2 = TuplesKt.to((Object)((AnimeRecommendationCandidate)it2).getId(), (Object)SequencesKt.toSet((Sequence)SequencesKt.filter((Sequence)SequencesKt.map((Sequence)CollectionsKt.asSequence((Iterable)((AnimeRecommendationCandidate)element$iv$iv3).getGenres()), HomeRecommendationEngine::normalizedGenres$lambda$0), (Function1)normalizedGenres.2.INSTANCE)));
                object3.put(it2.getFirst(), it2.getSecond());
            }
            genresByAnimeId = destination$iv$iv2;
            Iterable capacity$iv22 = keepWatching;
            object4 = CollectionsKt.plus((Collection)watching2, (Iterable)completed);
            $this$associateTo$iv$iv = $this$map$iv2;
            destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv2, (int)10));
            Object capacity$iv32 = $this$mapTo$iv$iv3.iterator();
            while (capacity$iv32.hasNext()) {
                item$iv$iv2 = capacity$iv32.next();
                object3 = (KeepWatchingItem)item$iv$iv2;
                $this$mapTo$iv$iv3 = destination$iv$iv2;
                $this$mapTo$iv$iv3.add(((KeepWatchingItem)((Object)it)).getProgress().getAnimeId());
            }
            excludedIds = CollectionsKt.toHashSet((Iterable)CollectionsKt.plus((Collection)object4, (Iterable)((List)destination$iv$iv2)));
            capacity$iv32 = keepWatching;
            object4 = CollectionsKt.plus((Collection)watching2, (Iterable)completed);
            destination$iv$iv2 = $this$map$iv;
            Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            for (Object item$iv$iv3 : $this$mapTo$iv$iv2) {
                it2 = (KeepWatchingItem)item$iv$iv3;
                $this$mapTo$iv$iv3 = destination$iv$iv3;
                $this$mapTo$iv$iv3.add(((KeepWatchingItem)it2).getProgress().getAnimeId());
            }
            Object watchedOrWatchingIds = CollectionsKt.toHashSet((Iterable)CollectionsKt.plus((Collection)object4, (Iterable)((List)destination$iv$iv3)));
            $this$mapTo$iv$iv3 = CollectionsKt.createListBuilder();
            List $this$build_u24lambda_u244 = $this$mapTo$iv$iv3;
            $this$map$iv = keepWatching;
            item$iv$iv2 = $this$mapTo$iv$iv3;
            it2 = $this$map$iv;
            Iterable destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            $this$mapTo$iv$iv = $this$mapTo$iv$iv.iterator();
            while ($this$mapTo$iv$iv.hasNext()) {
                Object item$iv$iv3;
                item$iv$iv = $this$mapTo$iv$iv.next();
                item$iv$iv3 = (KeepWatchingItem)item$iv$iv;
                item$iv$iv = destination$iv$iv4;
                item$iv$iv.add(((KeepWatchingItem)((Object)it)).getProgress().getAnimeId());
            }
            item$iv$iv2.addAll((List)destination$iv$iv4);
            destination$iv$iv4 = searchHistory;
            item$iv$iv2 = $this$build_u24lambda_u244;
            $this$mapTo$iv$iv = $this$map$iv;
            destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            $this$mapTo$iv$iv = $this$mapTo$iv$iv.iterator();
            while ($this$mapTo$iv$iv.hasNext()) {
                item$iv$iv = $this$mapTo$iv$iv.next();
                it = (SearchedAnime)item$iv$iv;
                item$iv$iv = destination$iv$iv4;
                item$iv$iv.add(it.getAnimeId());
            }
            destination$iv$iv4 = (List)destination$iv$iv4;
            $this$mapTo$iv$iv = $this$filter$iv;
            destination$iv$iv4 = new ArrayList();
            $this$filterTo$iv$iv = $this$filterTo$iv$iv.iterator();
            while ($this$filterTo$iv$iv.hasNext()) {
                element$iv$iv = $this$filterTo$iv$iv.next();
                Integer p03 = (Integer)element$iv$iv;
                if (!((HashSet)watchedOrWatchingIds).contains(p03)) continue;
                destination$iv$iv4.add(element$iv$iv);
            }
            item$iv$iv2.addAll((List)destination$iv$iv4);
            $this$build_u24lambda_u244.addAll((Collection)completed);
            $this$build_u24lambda_u244.addAll((Collection)watching2);
            destination$iv$iv4 = CollectionsKt.take((Iterable)CollectionsKt.distinct((Iterable)CollectionsKt.build((List)$this$mapTo$iv$iv3)), (int)30);
            watchedOrWatchingIds = ((Iterable)destination$iv$iv4).iterator();
            while (watchedOrWatchingIds.hasNext()) {
                Object object5;
                int seedId22 = ((Number)watchedOrWatchingIds.next()).intValue();
                if ((AnimeRecommendationCandidate)animeById.get(seedId22) == null) {
                    object5 = null;
                } else {
                    Set seedGenres;
                    Set set = (Set)genresByAnimeId.get(seedId22);
                    if (set == null) {
                        set = seedGenres = SetsKt.emptySet();
                    }
                    if (set.size() < 2) {
                        object5 = null;
                    } else {
                        AnimeRecommendationCandidate seed;
                        Object seedId22 = new Comparator(genresByAnimeId, seedGenres){
                            private /* synthetic */ Map $genresByAnimeId$inlined;
                            private /* synthetic */ Set $seedGenres$inlined;
                            {
                                this.$genresByAnimeId$inlined = map2;
                                this.$seedGenres$inlined = set;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final int compare(T a, T b) {
                                int n;
                                Comparable comparable;
                                String p0;
                                int count$iv;
                                int n2;
                                Object $this$count$iv;
                                AnimeRecommendationCandidate candidate2 = (AnimeRecommendationCandidate)b;
                                Set set = (Set)this.$genresByAnimeId$inlined.get(candidate2.getId());
                                if (set == null) {
                                    set = SetsKt.emptySet();
                                }
                                if (($this$count$iv = (Iterable)set) instanceof Collection && ((Collection)$this$count$iv).isEmpty()) {
                                    n2 = 0;
                                } else {
                                    count$iv = 0;
                                    $this$count$iv = $this$count$iv.iterator();
                                    while ($this$count$iv.hasNext()) {
                                        E e = $this$count$iv.next();
                                        p0 = (String)e;
                                        if (!this.$seedGenres$inlined.contains(p0) || ++count$iv >= 0) continue;
                                        CollectionsKt.throwCountOverflow();
                                    }
                                    n2 = count$iv;
                                }
                                candidate2 = (AnimeRecommendationCandidate)((Object)comparable);
                                comparable = Integer.valueOf(n2);
                                Set set2 = (Set)this.$genresByAnimeId$inlined.get(candidate2.getId());
                                if (set2 == null) {
                                    set2 = SetsKt.emptySet();
                                }
                                if (($this$count$iv = (Iterable)set2) instanceof Collection && ((Collection)$this$count$iv).isEmpty()) {
                                    n = 0;
                                } else {
                                    void var3_3;
                                    Iterator<T> iterator;
                                    count$iv = 0;
                                    iterator = iterator.iterator();
                                    while (iterator.hasNext()) {
                                        p0 = iterator.next();
                                        if (!this.$seedGenres$inlined.contains(p0 = (String)p0) || ++count$iv >= 0) continue;
                                        CollectionsKt.throwCountOverflow();
                                    }
                                    n = var3_3;
                                }
                                return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)Integer.valueOf(n));
                            }
                        };
                        seedId22 = SequencesKt.toList((Sequence)SequencesKt.take((Sequence)SequencesKt.sortedWith((Sequence)SequencesKt.filter((Sequence)CollectionsKt.asSequence((Iterable)catalog), arg_0 -> HomeRecommendationEngine.build$lambda$5$0(seed, excludedIds, genresByAnimeId, seedGenres, arg_0)), (Comparator)new Comparator((Comparator)seedId22, seed){
                            private /* synthetic */ Comparator $this_thenBy;
                            private /* synthetic */ AnimeRecommendationCandidate $seed$inlined;
                            {
                                void var1_1;
                                this.$this_thenBy = var1_1;
                                this.$seed$inlined = animeRecommendationCandidate;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final int compare(T a, T b) {
                                void var1_1;
                                Comparable comparable;
                                int previousCompare = this.$this_thenBy.compare(a, b);
                                if (previousCompare != 0) {
                                    void var3_3;
                                    return (int)var3_3;
                                }
                                AnimeRecommendationCandidate candidate2 = (AnimeRecommendationCandidate)a;
                                Comparable comparable2 = Long.valueOf(HomeRecommendationEngine.access$stableOrderKey(HomeRecommendationEngine.INSTANCE, this.$seed$inlined.getId(), candidate2.getId()));
                                candidate2 = (AnimeRecommendationCandidate)((Object)comparable);
                                comparable = comparable2;
                                return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)Long.valueOf(HomeRecommendationEngine.access$stableOrderKey(HomeRecommendationEngine.INSTANCE, this.$seed$inlined.getId(), var1_1.getId())));
                            }
                        }), (int)20));
                        iterator = seedId22;
                        element$iv$iv = seedId22;
                        if ((seedId22.size() >= 3 ? iterator : null) != null) {
                            Iterator it3;
                            it3 = it3;
                            object5 = TuplesKt.to((Object)seed, it3);
                        } else {
                            object5 = seedId22 = null;
                        }
                    }
                }
                if (object5 == null) continue;
                iterable = seedId22;
                break block27;
            }
            iterable = becauseResult = null;
        }
        if ((list = iterable != null ? (List)iterable.getSecond() : null) == null) {
            list = CollectionsKt.emptyList();
        }
        List becauseYouWatched = list;
        seedId22 = list;
        Object destination$iv = new HashSet();
        for (Object item$iv : $this$mapTo$iv) {
            item$iv = (AnimeRecommendationCandidate)item$iv;
            object4 = destination$iv;
            object4.add(((AnimeRecommendationCandidate)((Object)p0)).getId());
        }
        HashSet becauseIds = (HashSet)destination$iv;
        Map map2 = genresByAnimeId;
        List<SearchedAnime> list2 = searchHistory;
        List<Integer> list3 = completed;
        List<Integer> list4 = watching2;
        destination$iv = animeById;
        p0 = MapsKt.createMapBuilder();
        object3 = p0;
        object2 = (Iterable)object2;
        iterator = object2.iterator();
        while (iterator.hasNext()) {
            object2 = iterator.next();
            object4 = (KeepWatchingItem)object2;
            HomeRecommendationEngine.buildGenreWeights$lambda$0$addAnime((Map<Integer, AnimeRecommendationCandidate>)destination$iv, map2, (Map<String, Integer>)object3, ((KeepWatchingItem)object4).getProgress().getAnimeId(), 5);
        }
        object2 = list4;
        iterator = object2.iterator();
        while (iterator.hasNext()) {
            object2 = iterator.next();
            int n = ((Number)object2).intValue();
            HomeRecommendationEngine.buildGenreWeights$lambda$0$addAnime((Map<Integer, AnimeRecommendationCandidate>)destination$iv, map2, (Map<String, Integer>)object3, n, 4);
        }
        object2 = (Iterable)((Object)searchedAnime);
        iterator = object2.iterator();
        while (iterator.hasNext()) {
            object2 = iterator.next();
            int n = ((Number)object2).intValue();
            HomeRecommendationEngine.buildGenreWeights$lambda$0$addAnime((Map<Integer, AnimeRecommendationCandidate>)destination$iv, map2, (Map<String, Integer>)object3, n, 3);
        }
        object2 = list3;
        iterator = object2.iterator();
        while (iterator.hasNext()) {
            object2 = iterator.next();
            int n = ((Number)object2).intValue();
            HomeRecommendationEngine.buildGenreWeights$lambda$0$addAnime((Map<Integer, AnimeRecommendationCandidate>)destination$iv, map2, (Map<String, Integer>)object3, n, 2);
        }
        object2 = CollectionsKt.take((Iterable)list2, (int)10);
        int n = 0;
        object2 = object2.iterator();
        while (object2.hasNext()) {
            int n2;
            Object e = object2.next();
            if ((n2 = n++) < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            searchedAnime = (SearchedAnime)e;
            int n3 = n2;
            HomeRecommendationEngine.buildGenreWeights$lambda$0$addAnime((Map<Integer, AnimeRecommendationCandidate>)destination$iv, map2, (Map<String, Integer>)object3, searchedAnime.getAnimeId(), n3 < 3 ? 2 : 1);
        }
        Map genreWeights = MapsKt.build((Map)p0);
        if (genreWeights.isEmpty()) {
            object = CollectionsKt.emptyList();
        } else {
            void var1_1;
            Sequence sequence = CollectionsKt.asSequence((Iterable)((Iterable)var1_1));
            object3 = sequence;
            object3 = new Comparator(){

                /*
                 * WARNING - void declaration
                 */
                public final int compare(T a, T b) {
                    void var2_2;
                    Comparable comparable;
                    b = (Pair)b;
                    Pair it = (Pair)comparable;
                    comparable = (Comparable)b.getSecond();
                    return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)((Comparable)var2_2.getSecond()));
                }
            };
            object3 = SequencesKt.toList((Sequence)SequencesKt.take((Sequence)SequencesKt.map((Sequence)SequencesKt.sortedWith((Sequence)SequencesKt.filter((Sequence)SequencesKt.map((Sequence)SequencesKt.filter((Sequence)SequencesKt.take((Sequence)SequencesKt.sortedWith((Sequence)sequence, (Comparator)new Comparator(){

                /*
                 * WARNING - void declaration
                 */
                public final int compare(T a, T b) {
                    void var2_2;
                    Comparable comparable;
                    b = (AnimeRecommendationCandidate)b;
                    AnimeRecommendationCandidate p0 = (AnimeRecommendationCandidate)((Object)comparable);
                    comparable = Integer.valueOf(((AnimeRecommendationCandidate)b).getId());
                    return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)Integer.valueOf(var2_2.getId()));
                }
            }), (int)200), arg_0 -> HomeRecommendationEngine.build$lambda$8(excludedIds, becauseIds, arg_0)), arg_0 -> HomeRecommendationEngine.build$lambda$9(genresByAnimeId, genreWeights, arg_0)), HomeRecommendationEngine::build$lambda$10), (Comparator)new Comparator((Comparator)object3){
                private /* synthetic */ Comparator $this_thenByDescending;
                {
                    void var1_1;
                    this.$this_thenByDescending = var1_1;
                }

                /*
                 * WARNING - void declaration
                 */
                public final int compare(T a, T b) {
                    void var2_2;
                    Comparable comparable;
                    int previousCompare = this.$this_thenByDescending.compare(a, b);
                    if (previousCompare != 0) {
                        void var3_3;
                        return (int)var3_3;
                    }
                    b = (Pair)b;
                    Pair it = (Pair)comparable;
                    comparable = Integer.valueOf(((AnimeRecommendationCandidate)b.getFirst()).getId());
                    return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)Integer.valueOf(((AnimeRecommendationCandidate)var2_2.getFirst()).getId()));
                }
            }), (Function1)((Function1)build.newForYou.7.INSTANCE)), (int)20));
            List list5 = object3;
            object = object3.size() >= 3 ? object3 : null;
            if (object == null) {
                object = CollectionsKt.emptyList();
            }
        }
        List newForYou2 = object;
        Object object6 = becauseResult;
        return new HomeRecommendations(object6 != null && (object6 = (AnimeRecommendationCandidate)object6.getFirst()) != null ? ((AnimeRecommendationCandidate)object6).getName() : null, becauseYouWatched, newForYou2);
    }

    /*
     * WARNING - void declaration
     */
    private static Map<String, Integer> buildGenreWeights(Map<Integer, AnimeRecommendationCandidate> animeById, List<KeepWatchingItem> keepWatching22222, List<Integer> favorites, List<Integer> watching2, List<Integer> completed, List<SearchedAnime> searchHistory, Map<Integer, ? extends Set<String>> genresByAnimeId) {
        void var1_14;
        Map map2;
        Map $this$buildGenreWeights_u24lambda_u240 = map2 = MapsKt.createMapBuilder();
        keepWatching22222 = keepWatching22222;
        Iterator<KeepWatchingItem> iterator = keepWatching22222.iterator();
        while (iterator.hasNext()) {
            KeepWatchingItem it = keepWatching22222 = iterator.next();
            HomeRecommendationEngine.buildGenreWeights$lambda$0$addAnime(animeById, (Map<Integer, ? extends Set<String>>)genresByAnimeId, $this$buildGenreWeights_u24lambda_u240, it.getProgress().getAnimeId(), 5);
        }
        Iterable keepWatching22222 = (Iterable)watching2;
        for (KeepWatchingItem keepWatching22222 : keepWatching22222) {
            int it = ((Number)((Object)keepWatching22222)).intValue();
            HomeRecommendationEngine.buildGenreWeights$lambda$0$addAnime(animeById, (Map<Integer, ? extends Set<String>>)genresByAnimeId, $this$buildGenreWeights_u24lambda_u240, it, 4);
        }
        Iterable keepWatching22222 = (Iterable)favorites;
        for (KeepWatchingItem keepWatching22222 : keepWatching22222) {
            int it = ((Number)((Object)keepWatching22222)).intValue();
            HomeRecommendationEngine.buildGenreWeights$lambda$0$addAnime(animeById, (Map<Integer, ? extends Set<String>>)genresByAnimeId, $this$buildGenreWeights_u24lambda_u240, it, 3);
        }
        Iterable keepWatching22222 = (Iterable)completed;
        for (KeepWatchingItem keepWatching22222 : keepWatching22222) {
            int it = ((Number)((Object)keepWatching22222)).intValue();
            HomeRecommendationEngine.buildGenreWeights$lambda$0$addAnime(animeById, (Map<Integer, ? extends Set<String>>)genresByAnimeId, $this$buildGenreWeights_u24lambda_u240, it, 2);
        }
        Iterable $this$forEachIndexed$iv = CollectionsKt.take((Iterable)((Iterable)searchHistory), (int)10);
        int index$iv = 0;
        for (Object item$iv : var1_14) {
            void var3_19;
            void var2_16;
            if ((favorites = index$iv++) < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            SearchedAnime item = (SearchedAnime)item$iv;
            int index = favorites;
            HomeRecommendationEngine.buildGenreWeights$lambda$0$addAnime(animeById, (Map<Integer, ? extends Set<String>>)genresByAnimeId, $this$buildGenreWeights_u24lambda_u240, var2_16.getAnimeId(), var3_19 < 3 ? 2 : 1);
        }
        return MapsKt.build((Map)map2);
    }

    private static Set<String> normalizedGenres(AnimeRecommendationCandidate $this$normalizedGenres) {
        return SequencesKt.toSet((Sequence)SequencesKt.filter((Sequence)SequencesKt.map((Sequence)CollectionsKt.asSequence((Iterable)$this$normalizedGenres.getGenres()), HomeRecommendationEngine::normalizedGenres$lambda$0), (Function1)normalizedGenres.2.INSTANCE));
    }

    private static long stableOrderKey(int seedId, int animeId) {
        int n;
        return (long)animeId * 1103515245L + (long)n * 12345L & Integer.MAX_VALUE;
    }

    /*
     * WARNING - void declaration
     */
    private static final void buildGenreWeights$lambda$0$addAnime(Map<Integer, AnimeRecommendationCandidate> $animeById, Map<Integer, ? extends Set<String>> $genresByAnimeId, Map<String, Integer> $this_buildMap, int animeId, int weight) {
        void var3_3;
        if (!$animeById.containsKey(animeId)) {
            return;
        }
        Set set = $genresByAnimeId.get((int)var3_3);
        if (set == null) {
            set = SetsKt.emptySet();
        }
        Iterator iterator = set;
        iterator = iterator.iterator();
        while (iterator.hasNext()) {
            void var1_1;
            $genresByAnimeId = iterator.next();
            String genre = (String)((Object)$genresByAnimeId);
            Integer n = $this_buildMap.get(var1_1);
            $this_buildMap.put(genre, (n != null ? n : 0) + weight);
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final boolean build$lambda$5$0(AnimeRecommendationCandidate $seed, HashSet $excludedIds, Map $genresByAnimeId, Set $seedGenres, AnimeRecommendationCandidate candidate2) {
        Intrinsics.checkNotNullParameter((Object)candidate2, (String)"candidate");
        if (candidate2.getId() != $seed.getId() && !$excludedIds.contains(candidate2.getId())) {
            int n;
            Iterator $this$count$iv;
            Set set = (Set)$genresByAnimeId.get(candidate2.getId());
            if (set == null) {
                set = SetsKt.emptySet();
            }
            if (($this$count$iv = (Iterable)set) instanceof Collection && ((Collection)((Object)$this$count$iv)).isEmpty()) {
                n = 0;
            } else {
                void var1_2;
                Iterator iterator;
                int count$iv = 0;
                iterator = iterator.iterator();
                while (iterator.hasNext()) {
                    void var2_3;
                    $genresByAnimeId = iterator.next();
                    String p0 = (String)((Object)$genresByAnimeId);
                    if (!$seedGenres.contains(var2_3) || ++count$iv >= 0) continue;
                    CollectionsKt.throwCountOverflow();
                }
                n = var1_2;
            }
            if (n >= 2) {
                return true;
            }
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    private static final boolean build$lambda$8(HashSet $excludedIds, HashSet $becauseIds, AnimeRecommendationCandidate it) {
        void var2_2;
        void var1_1;
        HashSet hashSet;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return !hashSet.contains(it.getId()) && !var1_1.contains(var2_2.getId());
    }

    /*
     * WARNING - void declaration
     */
    private static final Pair build$lambda$9(Map $genresByAnimeId, Map $genreWeights, AnimeRecommendationCandidate anime2) {
        int n;
        int n2;
        Iterator iterator;
        Intrinsics.checkNotNullParameter((Object)anime2, (String)"anime");
        Set set = (Set)iterator.get(anime2.getId());
        if (set == null) {
            set = SetsKt.emptySet();
        }
        iterator = set;
        AnimeRecommendationCandidate animeRecommendationCandidate = anime2;
        int anime2 = 0;
        iterator = iterator.iterator();
        while (iterator.hasNext()) {
            void var2_4;
            Object t = iterator.next();
            String it = (String)t;
            n2 = anime2;
            Integer n3 = (Integer)$genreWeights.get(var2_4);
            n = n3 != null ? n3 : 0;
            n = n2 + n;
        }
        n2 = n;
        return TuplesKt.to((Object)animeRecommendationCandidate, (Object)n2);
    }

    private static final boolean build$lambda$10(Pair pair) {
        Intrinsics.checkNotNullParameter((Object)pair, (String)"<destruct>");
        int n = ((Number)pair.component2()).intValue();
        return n > 0;
    }

    private static final String normalizedGenres$lambda$0(String it) {
        String string2;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        String string3 = ((Object)StringsKt.trim((CharSequence)string2)).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"toLowerCase(...)");
        return string3;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ long access$stableOrderKey(HomeRecommendationEngine $this, int seedId, int animeId) {
        void var2_3;
        void var1_2 = var2_3;
        int n = seedId;
        return (long)var1_2 * 1103515245L + (long)n * 12345L & Integer.MAX_VALUE;
    }
}

