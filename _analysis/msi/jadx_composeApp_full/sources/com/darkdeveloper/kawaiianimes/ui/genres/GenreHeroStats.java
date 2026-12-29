package com.darkdeveloper.kawaiianimes.ui.genres;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeStatus;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: GenreHeroStats.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/genres/GenreHeroStats.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0001\"B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003JH\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010!\u001a\u00020\nHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015Ê\u0001\f\b$\u0012\b\b%\u0012\u0004\b\u0003\u0010\u0000¨\u0006#"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/genres/GenreHeroStats;", "", "total", "", "airing", "movies", "averageRating", "", "posters", "", "", "<init>", "(IIILjava/lang/Double;Ljava/util/List;)V", "getTotal", "()I", "getAiring", "getMovies", "getAverageRating", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getPosters", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "(IIILjava/lang/Double;Ljava/util/List;)Lcom/darkdeveloper/kawaiianimes/ui/genres/GenreHeroStats;", "equals", "", "other", "hashCode", "toString", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class GenreHeroStats {
    private final int total;
    private final int airing;
    private final int movies;
    private final Double averageRating;
    private final List<String> posters;
    private static int POSTER_LIMIT = 5;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);

    @JvmField
    public static final int $stable = 8;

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

    private static GenreHeroStats copy(int total, int airing, int movies, Double averageRating, List<String> posters) {
        Intrinsics.checkNotNullParameter(posters, "posters");
        return new GenreHeroStats(total, airing, movies, averageRating, posters);
    }

    public final String toString() {
        return "GenreHeroStats(total=" + this.total + ", airing=" + this.airing + ", movies=" + this.movies + ", averageRating=" + this.averageRating + ", posters=" + this.posters + ")";
    }

    public final int hashCode() {
        return (((((((Integer.hashCode(this.total) * 31) + Integer.hashCode(this.airing)) * 31) + Integer.hashCode(this.movies)) * 31) + (this.averageRating == null ? 0 : this.averageRating.hashCode())) * 31) + this.posters.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GenreHeroStats)) {
            return false;
        }
        GenreHeroStats genreHeroStats = (GenreHeroStats) other;
        return this.total == genreHeroStats.total && this.airing == genreHeroStats.airing && this.movies == genreHeroStats.movies && Intrinsics.areEqual(this.averageRating, genreHeroStats.averageRating) && Intrinsics.areEqual(this.posters, genreHeroStats.posters);
    }

    public GenreHeroStats(int total, int airing, int movies, Double averageRating, List<String> list) {
        Intrinsics.checkNotNullParameter(list, "posters");
        this.total = total;
        this.airing = airing;
        this.movies = movies;
        this.averageRating = averageRating;
        this.posters = list;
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

    /* JADX INFO: compiled from: GenreHeroStats.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/genres/GenreHeroStats$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/genres/GenreHeroStats$Companion;", "", "<init>", "()V", "POSTER_LIMIT", "", "compute", "Lcom/darkdeveloper/kawaiianimes/ui/genres/GenreHeroStats;", "animes", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "posterLimit", "KawaiiAnimesKMP:composeApp"})
    @SourceDebugExtension({"SMAP\nGenreHeroStats.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenreHeroStats.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/GenreHeroStats$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,34:1\n1745#2:35\n1820#2,3:36\n777#2:39\n873#2,2:40\n2118#2,4:42\n2118#2,4:46\n1801#2,10:51\n2199#2:61\n2200#2:63\n1811#2:64\n1#3:50\n1#3:62\n*S KotlinDebug\n*F\n+ 1 GenreHeroStats.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/GenreHeroStats$Companion\n*L\n19#1:35\n19#1:36,3\n19#1:39\n19#1:40,2\n22#1:42,4\n23#1:46,4\n27#1:51,10\n27#1:61\n27#1:63\n27#1:64\n27#1:62\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        private static GenreHeroStats compute(List<Anime> animes, int posterLimit) {
            int i;
            int i2;
            Double dValueOf;
            Intrinsics.checkNotNullParameter(animes, "animes");
            List<Anime> $this$map$iv = animes;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                Anime it = (Anime) item$iv$iv;
                destination$iv$iv.add(Double.valueOf(it.getVoteAverage()));
            }
            Iterable $this$filterTo$iv$iv = (List) destination$iv$iv;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                if (((Number) element$iv$iv).doubleValue() > 0.0d) {
                    destination$iv$iv2.add(element$iv$iv);
                }
            }
            List rated = (List) destination$iv$iv2;
            int size = animes.size();
            List<Anime> $this$count$iv = animes;
            if (($this$count$iv instanceof Collection) && $this$count$iv.isEmpty()) {
                i = 0;
            } else {
                int count$iv = 0;
                Iterator it2 = $this$count$iv.iterator();
                while (it2.hasNext()) {
                    if (((Anime) it2.next()).getStatus() == AnimeStatus.AIRING) {
                        count$iv++;
                        if (count$iv < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                i = count$iv;
            }
            int i3 = i;
            List<Anime> $this$count$iv2 = animes;
            if (($this$count$iv2 instanceof Collection) && $this$count$iv2.isEmpty()) {
                i2 = 0;
            } else {
                int count$iv2 = 0;
                Iterator it3 = $this$count$iv2.iterator();
                while (it3.hasNext()) {
                    if (((Anime) it3.next()).getType() == AnimeType.MOVIE) {
                        count$iv2++;
                        if (count$iv2 < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                i2 = count$iv2;
            }
            int i4 = i2;
            Boolean boolValueOf = Boolean.valueOf(!rated.isEmpty());
            int i5 = size;
            int i6 = i3;
            int i7 = i4;
            List list = boolValueOf.booleanValue() ? rated : null;
            if (list != null) {
                List it4 = list;
                i5 = i5;
                i6 = i6;
                i7 = i7;
                dValueOf = Double.valueOf(((double) MathKt.roundToInt(CollectionsKt.averageOfDouble(it4) * 10.0d)) / 10.0d);
            } else {
                dValueOf = null;
            }
            Iterable $this$mapNotNull$iv = CollectionsKt.sortedWith(animes, new GenreHeroStats$Companion$compute$$inlined$thenByDescending$1(new GenreHeroStats$Companion$compute$$inlined$compareByDescending$1()));
            Double d = dValueOf;
            int i8 = i7;
            int i9 = i6;
            int i10 = i5;
            Collection destination$iv$iv3 = new ArrayList();
            Iterator it5 = $this$mapNotNull$iv.iterator();
            while (it5.hasNext()) {
                String poster = ((Anime) it5.next()).getPoster();
                String str = poster != null ? !StringsKt.isBlank(poster) ? poster : null : null;
                if (str != null) {
                    destination$iv$iv3.add(str);
                }
            }
            return new GenreHeroStats(i10, i9, i8, d, CollectionsKt.take(CollectionsKt.distinct((List) destination$iv$iv3), posterLimit));
        }

        public static /* synthetic */ GenreHeroStats compute$default$27ec9ea8(Companion companion, List list, int i, int i2) {
            int i3;
            int i4;
            Double dValueOf;
            Intrinsics.checkNotNullParameter(list, "animes");
            List list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(Double.valueOf(((Anime) it.next()).getVoteAverage()));
            }
            ArrayList arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : arrayList2) {
                if (((Number) obj).doubleValue() > 0.0d) {
                    arrayList3.add(obj);
                }
            }
            ArrayList arrayList4 = arrayList3;
            int size = list.size();
            List list3 = list;
            if ((list3 instanceof Collection) && list3.isEmpty()) {
                i3 = 0;
            } else {
                int i5 = 0;
                Iterator it2 = list3.iterator();
                while (it2.hasNext()) {
                    if (((Anime) it2.next()).getStatus() == AnimeStatus.AIRING) {
                        i5++;
                        if (i5 < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                i3 = i5;
            }
            int i6 = i3;
            List list4 = list;
            if ((list4 instanceof Collection) && list4.isEmpty()) {
                i4 = 0;
            } else {
                int i7 = 0;
                Iterator it3 = list4.iterator();
                while (it3.hasNext()) {
                    if (((Anime) it3.next()).getType() == AnimeType.MOVIE) {
                        i7++;
                        if (i7 < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                i4 = i7;
            }
            int i8 = i4;
            Boolean boolValueOf = Boolean.valueOf(!arrayList4.isEmpty());
            int i9 = size;
            int i10 = i6;
            int i11 = i8;
            ArrayList arrayList5 = boolValueOf.booleanValue() ? arrayList4 : null;
            if (arrayList5 != null) {
                i9 = i9;
                i10 = i10;
                i11 = i11;
                dValueOf = Double.valueOf(((double) MathKt.roundToInt(CollectionsKt.averageOfDouble(arrayList5) * 10.0d)) / 10.0d);
            } else {
                dValueOf = null;
            }
            List listSortedWith = CollectionsKt.sortedWith(list, new GenreHeroStats$Companion$compute$$inlined$thenByDescending$1(new GenreHeroStats$Companion$compute$$inlined$compareByDescending$1()));
            Double d = dValueOf;
            int i12 = i11;
            int i13 = i10;
            int i14 = i9;
            ArrayList arrayList6 = new ArrayList();
            Iterator it4 = listSortedWith.iterator();
            while (it4.hasNext()) {
                String poster = ((Anime) it4.next()).getPoster();
                String str = poster != null ? !StringsKt.isBlank(poster) ? poster : null : null;
                if (str != null) {
                    arrayList6.add(str);
                }
            }
            return new GenreHeroStats(i14, i13, i12, d, CollectionsKt.take(CollectionsKt.distinct(arrayList6), 5));
        }
    }

    private static /* synthetic */ GenreHeroStats copy$default$7fcb0204(GenreHeroStats genreHeroStats, int i, int i2, int i3, Double d, List list, int i4) {
        if ((i4 & 1) != 0) {
            i = genreHeroStats.total;
        }
        if ((i4 & 2) != 0) {
            i2 = genreHeroStats.airing;
        }
        if ((i4 & 4) != 0) {
            i3 = genreHeroStats.movies;
        }
        if ((i4 & 8) != 0) {
            d = genreHeroStats.averageRating;
        }
        if ((i4 & 16) != 0) {
            list = genreHeroStats.posters;
        }
        List list2 = list;
        Intrinsics.checkNotNullParameter(list2, "posters");
        return new GenreHeroStats(i, i2, i3, d, list2);
    }
}
