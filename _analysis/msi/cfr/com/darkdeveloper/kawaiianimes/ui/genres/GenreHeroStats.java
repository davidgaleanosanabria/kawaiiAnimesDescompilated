/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.comparisons.ComparisonsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.math.MathKt
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.ui.genres;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeStatus;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0001\"B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0012J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u00c6\u0003JH\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u00c6\u0001\u00a2\u0006\u0002\u0010\u001cJ\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010 \u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010!\u001a\u00020\nH\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015\u00ca\u0001\f\b$\u0012\b\b%\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006#"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/genres/GenreHeroStats;", "", "total", "", "airing", "movies", "averageRating", "", "posters", "", "", "<init>", "(IIILjava/lang/Double;Ljava/util/List;)V", "getTotal", "()I", "getAiring", "getMovies", "getAverageRating", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getPosters", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "(IIILjava/lang/Double;Ljava/util/List;)Lcom/darkdeveloper/kawaiianimes/ui/genres/GenreHeroStats;", "equals", "", "other", "hashCode", "toString", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class GenreHeroStats {
    public static final Companion Companion = new Companion(0);
    private final int total;
    private final int airing;
    private final int movies;
    private final Double averageRating;
    private final List<String> posters;
    @JvmField
    public static final int $stable = 8;
    private static int POSTER_LIMIT = 5;

    /*
     * WARNING - void declaration
     */
    public GenreHeroStats(int total, int airing, int movies, Double averageRating, List<String> posters) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(posters, (String)"posters");
        this.total = var1_1;
        this.airing = var2_2;
        this.movies = var3_3;
        this.averageRating = averageRating;
        this.posters = posters;
    }

    public final int getTotal() {
        return this.total;
    }

    public final int getAiring() {
        return this.airing;
    }

    public final int getMovies() {
        return this.movies;
    }

    public final Double getAverageRating() {
        return this.averageRating;
    }

    public final List<String> getPosters() {
        return this.posters;
    }

    private int component1() {
        return this.total;
    }

    private int component2() {
        return this.airing;
    }

    private int component3() {
        return this.movies;
    }

    private Double component4() {
        return this.averageRating;
    }

    private List<String> component5() {
        return this.posters;
    }

    /*
     * WARNING - void declaration
     */
    private static GenreHeroStats copy(int total, int airing, int movies, Double averageRating, List<String> posters) {
        void var3_3;
        void var2_2;
        void var1_1;
        int n;
        Intrinsics.checkNotNullParameter(posters, (String)"posters");
        return new GenreHeroStats(n, (int)var1_1, (int)var2_2, (Double)var3_3, posters);
    }

    private static /* synthetic */ GenreHeroStats copy$default$7fcb0204(GenreHeroStats genreHeroStats, int n, int n2, int n3, Double object, List list, int n4) {
        if ((n4 & 1) != 0) {
            n = genreHeroStats.total;
        }
        if ((n4 & 2) != 0) {
            n2 = genreHeroStats.airing;
        }
        if ((n4 & 4) != 0) {
            n3 = genreHeroStats.movies;
        }
        if ((n4 & 8) != 0) {
            object = genreHeroStats.averageRating;
        }
        if ((n4 & 0x10) != 0) {
            list = genreHeroStats.posters;
        }
        int n5 = n;
        int n6 = n2;
        Double d = object;
        object = list;
        Double d2 = d;
        n2 = n3;
        n = n6;
        int n7 = n5;
        Intrinsics.checkNotNullParameter((Object)object, (String)"posters");
        return new GenreHeroStats(n7, n, n2, d2, (List<String>)object);
    }

    public final String toString() {
        return "GenreHeroStats(total=" + this.total + ", airing=" + this.airing + ", movies=" + this.movies + ", averageRating=" + this.averageRating + ", posters=" + this.posters + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.total);
        n = n * 31 + Integer.hashCode(this.airing);
        n = n * 31 + Integer.hashCode(this.movies);
        n = n * 31 + (this.averageRating == null ? 0 : ((Object)this.averageRating).hashCode());
        n = n * 31 + ((Object)this.posters).hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        GenreHeroStats genreHeroStats;
        if (this == other) {
            return true;
        }
        if (!(other instanceof GenreHeroStats)) {
            return false;
        }
        genreHeroStats = genreHeroStats;
        if (this.total != genreHeroStats.total) {
            return false;
        }
        if (this.airing != genreHeroStats.airing) {
            return false;
        }
        if (this.movies != genreHeroStats.movies) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.averageRating, (Object)genreHeroStats.averageRating)) {
            return false;
        }
        return Intrinsics.areEqual(this.posters, genreHeroStats.posters);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/genres/GenreHeroStats$Companion;", "", "<init>", "()V", "POSTER_LIMIT", "", "compute", "Lcom/darkdeveloper/kawaiianimes/ui/genres/GenreHeroStats;", "animes", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "posterLimit", "KawaiiAnimesKMP:composeApp"})
    @SourceDebugExtension(value={"SMAP\nGenreHeroStats.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenreHeroStats.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/GenreHeroStats$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,34:1\n1745#2:35\n1820#2,3:36\n777#2:39\n873#2,2:40\n2118#2,4:42\n2118#2,4:46\n1801#2,10:51\n2199#2:61\n2200#2:63\n1811#2:64\n1#3:50\n1#3:62\n*S KotlinDebug\n*F\n+ 1 GenreHeroStats.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/GenreHeroStats$Companion\n*L\n19#1:35\n19#1:36,3\n19#1:39\n19#1:40,2\n22#1:42,4\n23#1:46,4\n27#1:51,10\n27#1:61\n27#1:63\n27#1:64\n27#1:62\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        /*
         * WARNING - void declaration
         */
        private static GenreHeroStats compute(List<Anime> animes, int posterLimit) {
            void var1_1;
            void var3_3;
            List list;
            void $this$mapNotNullTo$iv$iv;
            void $this$mapNotNull$iv;
            Comparable<Boolean> comparable;
            String it;
            String string2;
            int n;
            Object object;
            int n2;
            Object $this$count$iv;
            void $this$filterTo$iv$iv;
            Iterable $this$mapTo$iv$iv;
            Iterable $this$map$iv;
            Intrinsics.checkNotNullParameter(animes, (String)"animes");
            Iterable iterable = $this$map$iv = (Iterable)animes;
            Iterable<List> destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                void it2;
                Anime anime = (Anime)item$iv$iv;
                item$iv$iv = destination$iv$iv;
                item$iv$iv.add(it2.getVoteAverage());
            }
            destination$iv$iv = (List)destination$iv$iv;
            $this$mapTo$iv$iv = destination$iv$iv;
            destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                double d;
                double d2 = ((Number)element$iv$iv).doubleValue();
                if (!(d > 0.0)) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            List rated = (List)destination$iv$iv;
            destination$iv$iv = (Iterable)animes;
            int n3 = animes.size();
            if ($this$count$iv instanceof Collection && ((Collection)$this$count$iv).isEmpty()) {
                n2 = 0;
            } else {
                int count$iv = 0;
                $this$count$iv = $this$count$iv.iterator();
                while ($this$count$iv.hasNext()) {
                    object = $this$count$iv.next();
                    if (!(((Anime)(object = (Anime)object)).getStatus() == AnimeStatus.AIRING) || ++count$iv >= 0) continue;
                    CollectionsKt.throwCountOverflow();
                }
                n2 = count$iv;
            }
            int n4 = n2;
            $this$count$iv = (Iterable)animes;
            if ($this$count$iv instanceof Collection && ((Collection)$this$count$iv).isEmpty()) {
                n = 0;
            } else {
                int count$iv = 0;
                $this$count$iv = $this$count$iv.iterator();
                while ($this$count$iv.hasNext()) {
                    object = $this$count$iv.next();
                    if (!(((Anime)(object = (Anime)object)).getType() == AnimeType.MOVIE) || ++count$iv >= 0) continue;
                    CollectionsKt.throwCountOverflow();
                }
                n = count$iv;
            }
            int n5 = n;
            void count$iv = string2;
            Comparable<Boolean> comparable2 = !((Collection)((Object)it)).isEmpty();
            int n6 = n3;
            int n7 = n4;
            int n8 = n5;
            String string3 = comparable2 != false ? string2 : null;
            if (string3 != null) {
                it = string3;
                n5 = n8;
                n4 = n7;
                n3 = n6;
                comparable2 = (double)MathKt.roundToInt((double)(CollectionsKt.averageOfDouble((Iterable)((Iterable)((Object)it))) * 10.0)) / 10.0;
                n6 = n3;
                n7 = n4;
                n8 = n5;
                comparable = comparable2;
            } else {
                comparable = null;
            }
            $this$count$iv = new Comparator(){

                /*
                 * WARNING - void declaration
                 */
                public final int compare(T a, T b) {
                    void var2_2;
                    Comparable comparable;
                    b = (Anime)b;
                    Anime it = (Anime)((Object)comparable);
                    comparable = Long.valueOf(((Anime)b).getViews());
                    return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)Long.valueOf(var2_2.getViews()));
                }
            };
            $this$count$iv = CollectionsKt.sortedWith((Iterable)((Iterable)animes), (Comparator)new Comparator((Comparator)$this$count$iv){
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
                    b = (Anime)b;
                    Anime it = (Anime)((Object)comparable);
                    comparable = Double.valueOf(((Anime)b).getVoteAverage());
                    return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)Double.valueOf(var2_2.getVoteAverage()));
                }
            });
            comparable2 = comparable;
            n5 = n8;
            n4 = n7;
            n3 = n6;
            it = $this$mapNotNull$iv;
            destination$iv$iv = new ArrayList();
            object = $this$mapNotNullTo$iv$iv;
            Iterator iterator = object.iterator();
            while (iterator.hasNext()) {
                Object object2;
                Object t = iterator.next();
                animes = t;
                animes = (Anime)t;
                String string4 = ((Anime)animes).getPoster();
                if (string4 != null) {
                    animes = string4;
                    string2 = string4;
                    object2 = !StringsKt.isBlank((CharSequence)string4) ? animes : null;
                } else {
                    object2 = null;
                }
                if (object2 == null) continue;
                List it$iv$iv = object2;
                destination$iv$iv.add((List)list);
            }
            list = (List)var3_3;
            list = CollectionsKt.take((Iterable)CollectionsKt.distinct((Iterable)list), (int)var1_1);
            Comparable<Boolean> comparable3 = comparable2;
            int n9 = n5;
            int n10 = n4;
            int n11 = n3;
            return new GenreHeroStats(n11, n10, n9, (Double)comparable3, list);
        }

        public static /* synthetic */ GenreHeroStats compute$default$27ec9ea8(Companion object, List list, int n, int n2) {
            Comparable<Boolean> comparable;
            int n3;
            Object object2;
            int n4;
            int n5 = 5;
            object = list;
            Intrinsics.checkNotNullParameter((Object)object, (String)"animes");
            Object object3 = (Iterable)object;
            Iterable iterable = object3;
            object3 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)object3, (int)10));
            for (Object object4 : iterable) {
                Anime anime = (Anime)object4;
                object4 = object3;
                object4.add(anime.getVoteAverage());
            }
            object3 = (List)object3;
            iterable = object3;
            object3 = new ArrayList();
            for (Object t : iterable) {
                double d;
                double d2 = ((Number)t).doubleValue();
                if (!(d > 0.0)) continue;
                object3.add(t);
            }
            Object object5 = (List)object3;
            object3 = (Iterable)object;
            int n6 = object.size();
            if (object3 instanceof Collection && ((Collection)object3).isEmpty()) {
                n4 = 0;
            } else {
                int n7 = 0;
                object3 = object3.iterator();
                while (object3.hasNext()) {
                    object2 = object3.next();
                    if (!(((Anime)(object2 = (Anime)object2)).getStatus() == AnimeStatus.AIRING) || ++n7 >= 0) continue;
                    CollectionsKt.throwCountOverflow();
                }
                n4 = n7;
            }
            int n8 = n4;
            object3 = (Iterable)object;
            if (object3 instanceof Collection && ((Collection)object3).isEmpty()) {
                n3 = 0;
            } else {
                int n9 = 0;
                object3 = object3.iterator();
                while (object3.hasNext()) {
                    object2 = object3.next();
                    if (!(((Anime)(object2 = (Anime)object2)).getType() == AnimeType.MOVIE) || ++n9 >= 0) continue;
                    CollectionsKt.throwCountOverflow();
                }
                n3 = n9;
            }
            int n10 = n3;
            Object object6 = object5;
            Comparable<Boolean> comparable2 = !((Collection)object6).isEmpty();
            int n11 = n6;
            int n12 = n8;
            int n13 = n10;
            Object object7 = comparable2 != false ? object5 : null;
            if (object7 != null) {
                object6 = object7;
                n10 = n13;
                n8 = n12;
                n6 = n11;
                comparable2 = (double)MathKt.roundToInt((double)(CollectionsKt.averageOfDouble((Iterable)((Iterable)object6)) * 10.0)) / 10.0;
                n11 = n6;
                n12 = n8;
                n13 = n10;
                comparable = comparable2;
            } else {
                comparable = null;
            }
            object3 = new /* invalid duplicate definition of identical inner class */;
            object3 = CollectionsKt.sortedWith((Iterable)((Iterable)object), (Comparator)new /* invalid duplicate definition of identical inner class */);
            comparable2 = comparable;
            n10 = n13;
            n8 = n12;
            n6 = n11;
            object6 = object3;
            object3 = new ArrayList();
            object2 = object6;
            Iterator iterator = object2.iterator();
            while (iterator.hasNext()) {
                Object object8;
                Object t = iterator.next();
                object = t;
                object = (Anime)t;
                String string2 = ((Anime)object).getPoster();
                if (string2 != null) {
                    object = string2;
                    object5 = string2;
                    object8 = !StringsKt.isBlank((CharSequence)string2) ? object : null;
                } else {
                    object8 = null;
                }
                if (object8 == null) continue;
                object = object8;
                object3.add(object);
            }
            object = (List)object3;
            object = CollectionsKt.take((Iterable)CollectionsKt.distinct((Iterable)((Iterable)object)), (int)n5);
            Comparable<Boolean> comparable3 = comparable2;
            int n14 = n10;
            int n15 = n8;
            int n16 = n6;
            return new GenreHeroStats(n16, n15, n14, (Double)comparable3, (List<String>)object);
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

