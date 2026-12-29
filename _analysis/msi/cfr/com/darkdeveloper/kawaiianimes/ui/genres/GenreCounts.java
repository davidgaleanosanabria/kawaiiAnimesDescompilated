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
 *  kotlin.comparisons.ComparisonsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.ui.genres;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.Genre;
import com.darkdeveloper.kawaiianimes.ui.genres.GenreEntry;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\tJ(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\tJ$\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\t2\b\b\u0002\u0010\u000f\u001a\u00020\u0007R\u000e\u0010\u0010\u001a\u00020\u0007X\u0086T\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0011"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/genres/GenreCounts;", "", "<init>", "()V", "compute", "", "", "", "genreLists", "", "genres", "Lcom/darkdeveloper/kawaiianimes/domain/model/Genre;", "entries", "Lcom/darkdeveloper/kawaiianimes/ui/genres/GenreEntry;", "popular", "limit", "POPULAR_LIMIT", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nGenreCatalog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenreCatalog.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/GenreCounts\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,51:1\n1364#2,2:52\n1441#2,2:54\n2118#2,4:56\n1444#2:60\n1745#2:61\n1820#2,3:62\n777#2:65\n873#2,2:66\n1239#2:68\n*S KotlinDebug\n*F\n+ 1 GenreCatalog.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/GenreCounts\n*L\n18#1:52,2\n18#1:54,2\n18#1:56,4\n18#1:60\n22#1:61\n22#1:62,3\n26#1:65\n26#1:66,2\n26#1:68\n*E\n"})
public final class GenreCounts {
    public static final GenreCounts INSTANCE = new GenreCounts();
    private static int POPULAR_LIMIT = 5;
    @JvmField
    private static int $stable;

    private GenreCounts() {
    }

    /*
     * WARNING - void declaration
     */
    private static Map<String, Integer> compute(List<String> genreLists, List<Genre> genres) {
        void var2_3;
        Iterator iterator;
        Intrinsics.checkNotNullParameter(genreLists, (String)"genreLists");
        Intrinsics.checkNotNullParameter(genres, (String)"genres");
        Iterable $this$associate$iv = genres;
        int capacity$iv = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associate$iv, (int)10)), (int)16);
        Map destination$iv$iv = new LinkedHashMap(capacity$iv);
        iterator = iterator.iterator();
        while (iterator.hasNext()) {
            int n;
            void $this$count$iv;
            Object element$iv$iv = iterator.next();
            Map map2 = destination$iv$iv;
            Genre genre = (Genre)element$iv$iv;
            Iterable iterable = genreLists;
            String string2 = genre.getSlug();
            if ($this$count$iv instanceof Collection && ((Collection)$this$count$iv).isEmpty()) {
                n = 0;
            } else {
                int count$iv = 0;
                for (Object object : $this$count$iv) {
                    if (!StringsKt.contains((CharSequence)((CharSequence)(object = (String)object)), (CharSequence)genre.getSlug(), (boolean)true) || ++count$iv >= 0) continue;
                    CollectionsKt.throwCountOverflow();
                }
                n = count$iv;
            }
            int n2 = n;
            Pair pair = TuplesKt.to((Object)string2, (Object)n2);
            map2.put(pair.getFirst(), pair.getSecond());
        }
        return var2_3;
    }

    /*
     * WARNING - void declaration
     */
    public final List<GenreEntry> entries(List<String> genreLists, List<Genre> genres) {
        void var2_2;
        Intrinsics.checkNotNullParameter(genreLists, (String)"genreLists");
        Intrinsics.checkNotNullParameter(genres, (String)"genres");
        Map<String, Integer> counts = GenreCounts.compute(genreLists, genres);
        Iterable $this$map$iv = genres;
        Object object = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        object = object.iterator();
        while (object.hasNext()) {
            void it;
            Object item$iv$iv = object.next();
            item$iv$iv = (Genre)item$iv$iv;
            Collection collection = destination$iv$iv;
            Integer n = counts.get(it.getSlug());
            collection.add(new GenreEntry((Genre)it, n != null ? n : 0));
        }
        return (List)var2_2;
    }

    /*
     * WARNING - void declaration
     */
    private static List<GenreEntry> popular(List<GenreEntry> entries2, int limit) {
        void var1_1;
        void var2_2;
        Object object;
        Intrinsics.checkNotNullParameter(entries2, (String)"entries");
        entries2 = entries2;
        Collection destination$iv$iv = new ArrayList();
        object = object.iterator();
        while (object.hasNext()) {
            void var3_3;
            Object element$iv$iv = object.next();
            GenreEntry genreEntry = (GenreEntry)element$iv$iv;
            if (!(genreEntry.getCount() > 0)) continue;
            destination$iv$iv.add(var3_3);
        }
        object = (List)var2_2;
        return CollectionsKt.take((Iterable)CollectionsKt.sortedWith((Iterable)object, (Comparator)new Comparator(){

            /*
             * WARNING - void declaration
             */
            public final int compare(T a, T b) {
                void var2_2;
                Comparable comparable;
                b = (GenreEntry)b;
                GenreEntry it = (GenreEntry)((Object)comparable);
                comparable = Integer.valueOf(((GenreEntry)b).getCount());
                return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)Integer.valueOf(var2_2.getCount()));
            }
        }), (int)var1_1);
    }

    public static /* synthetic */ List popular$default$1426f2e(GenreCounts object, List list, int n, int n2) {
        int n3 = 5;
        object = list;
        Intrinsics.checkNotNullParameter((Object)object, (String)"entries");
        object = (Iterable)object;
        Collection collection = new ArrayList();
        object = object.iterator();
        while (object.hasNext()) {
            Object t = object.next();
            GenreEntry genreEntry = (GenreEntry)t;
            if (!(genreEntry.getCount() > 0)) continue;
            collection.add(t);
        }
        object = (List)collection;
        return CollectionsKt.take((Iterable)CollectionsKt.sortedWith((Iterable)object, (Comparator)new /* invalid duplicate definition of identical inner class */), (int)n3);
    }
}

