package com.darkdeveloper.kawaiianimes.ui.genres;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.Genre;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: GenreCatalog.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/genres/GenreCounts.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\tJ(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\tJ$\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\t2\b\b\u0002\u0010\u000f\u001a\u00020\u0007R\u000e\u0010\u0010\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0011"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/genres/GenreCounts;", "", "<init>", "()V", "compute", "", "", "", "genreLists", "", "genres", "Lcom/darkdeveloper/kawaiianimes/domain/model/Genre;", "entries", "Lcom/darkdeveloper/kawaiianimes/ui/genres/GenreEntry;", "popular", "limit", "POPULAR_LIMIT", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nGenreCatalog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenreCatalog.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/GenreCounts\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,51:1\n1364#2,2:52\n1441#2,2:54\n2118#2,4:56\n1444#2:60\n1745#2:61\n1820#2,3:62\n777#2:65\n873#2,2:66\n1239#2:68\n*S KotlinDebug\n*F\n+ 1 GenreCatalog.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/GenreCounts\n*L\n18#1:52,2\n18#1:54,2\n18#1:56,4\n18#1:60\n22#1:61\n22#1:62,3\n26#1:65\n26#1:66,2\n26#1:68\n*E\n"})
public final class GenreCounts {
    public static final GenreCounts INSTANCE = new GenreCounts();
    private static int POPULAR_LIMIT = 5;

    @JvmField
    private static int $stable;

    private GenreCounts() {
    }

    private static Map<String, Integer> compute(List<String> genreLists, List<Genre> genres) {
        int i;
        Intrinsics.checkNotNullParameter(genreLists, "genreLists");
        Intrinsics.checkNotNullParameter(genres, "genres");
        List<Genre> $this$associate$iv = genres;
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv, 10)), 16);
        Map destination$iv$iv = new LinkedHashMap(capacity$iv);
        for (Object element$iv$iv : $this$associate$iv) {
            Genre genre = (Genre) element$iv$iv;
            String slug = genre.getSlug();
            List<String> $this$count$iv = genreLists;
            if (($this$count$iv instanceof Collection) && $this$count$iv.isEmpty()) {
                i = 0;
            } else {
                int count$iv = 0;
                Iterator it = $this$count$iv.iterator();
                while (it.hasNext()) {
                    if (StringsKt.contains((String) it.next(), genre.getSlug(), true)) {
                        count$iv++;
                        if (count$iv < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                i = count$iv;
            }
            Pair pair = TuplesKt.to(slug, Integer.valueOf(i));
            destination$iv$iv.put(pair.getFirst(), pair.getSecond());
        }
        return destination$iv$iv;
    }

    public final List<GenreEntry> entries(List<String> genreLists, List<Genre> genres) {
        Intrinsics.checkNotNullParameter(genreLists, "genreLists");
        Intrinsics.checkNotNullParameter(genres, "genres");
        Map<String, Integer> mapCompute = compute(genreLists, genres);
        List<Genre> $this$map$iv = genres;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Genre it = (Genre) item$iv$iv;
            Integer num = mapCompute.get(it.getSlug());
            destination$iv$iv.add(new GenreEntry(it, num != null ? num.intValue() : 0));
        }
        return (List) destination$iv$iv;
    }

    private static List<GenreEntry> popular(List<GenreEntry> entries, int limit) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        List<GenreEntry> $this$filterTo$iv$iv = entries;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            if (((GenreEntry) element$iv$iv).getCount() > 0) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return CollectionsKt.take(CollectionsKt.sortedWith((List) destination$iv$iv, new GenreCounts$popular$$inlined$sortedByDescending$1()), limit);
    }

    public static /* synthetic */ List popular$default$1426f2e(GenreCounts genreCounts, List list, int i, int i2) {
        Intrinsics.checkNotNullParameter(list, "entries");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((GenreEntry) obj).getCount() > 0) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.take(CollectionsKt.sortedWith(arrayList, new GenreCounts$popular$$inlined$sortedByDescending$1()), 5);
    }
}
