/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.IntIterator
 *  kotlin.collections.SetsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.ui.search;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import com.darkdeveloper.kawaiianimes.domain.model.FilterOptions;
import com.darkdeveloper.kawaiianimes.domain.model.Genre;
import com.darkdeveloper.kawaiianimes.domain.model.GenreKt;
import com.darkdeveloper.kawaiianimes.ui.search.FilterKind;
import com.darkdeveloper.kawaiianimes.ui.search.FilterOption;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\n2\u0006\u0010\u0014\u001a\u00020\u0011J\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u00162\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0018J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u0018J\u001e\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u0005J\u0016\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0018J\u0016\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0018J \u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\n*\b\u0012\u0004\u0012\u00020\u00050\n2\u0006\u0010!\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R \u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000b0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000b0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R6\u0010\u000f\u001a*\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\n0\u0010j\u0014\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\n`\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b#\u0012\b\b$\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\""}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/search/SearchFilters;", "", "<init>", "()V", "ALL", "", "FIRST_YEAR", "", "LAST_YEAR", "types", "", "Lkotlin/Pair;", "statuses", "allOption", "Lcom/darkdeveloper/kawaiianimes/ui/search/FilterOption;", "optionCache", "Ljava/util/HashMap;", "Lcom/darkdeveloper/kawaiianimes/ui/search/FilterKind;", "Lkotlin/collections/HashMap;", "options", "kind", "selectedIds", "", "filters", "Lcom/darkdeveloper/kawaiianimes/domain/model/FilterOptions;", "isActive", "", "anyActive", "toggle", "optionId", "clear", "summary", "toggled", "id", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nSearchLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/search/SearchFilters\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,207:1\n460#2,3:208\n463#2,4:231\n1745#3:211\n1820#3,3:212\n1745#3:215\n1820#3,3:216\n1745#3:219\n1820#3,3:220\n1745#3:223\n1820#3,3:224\n1745#3:227\n1820#3,3:228\n1745#3:236\n1820#3,2:237\n296#3,2:239\n1822#3:241\n1#4:235\n*S KotlinDebug\n*F\n+ 1 SearchLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/search/SearchFilters\n*L\n34#1:208,3\n34#1:231,4\n36#1:211\n36#1:212,3\n37#1:215\n37#1:216,3\n38#1:219\n38#1:220,3\n39#1:223\n39#1:224,3\n40#1:227\n40#1:228,3\n76#1:236\n76#1:237,2\n76#1:239,2\n76#1:241\n*E\n"})
public final class SearchFilters {
    public static final SearchFilters INSTANCE = new SearchFilters();
    private static String ALL = "";
    private static final int FIRST_YEAR = 1990;
    private static final int LAST_YEAR = 2026;
    private static final List<Pair<String, String>> types;
    private static final List<Pair<String, String>> statuses;
    private static final FilterOption allOption;
    private static final HashMap<FilterKind, List<FilterOption>> optionCache;
    @JvmField
    private static int $stable;

    private SearchFilters() {
    }

    /*
     * WARNING - void declaration
     */
    public static List<FilterOption> options(FilterKind kind) {
        List list;
        void $this$getOrPut$iv;
        Intrinsics.checkNotNullParameter((Object)((Object)kind), (String)"kind");
        Map map2 = optionCache;
        FilterKind key$iv = kind;
        Object value$iv = $this$getOrPut$iv.get((Object)key$iv);
        if (value$iv == null) {
            List list2;
            void var2_2;
            List answer$iv = switch (WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
                case 1 -> {
                    List var6_10;
                    Object $this$mapTo$iv$iv;
                    List $this$map$iv = types;
                    value$iv = CollectionsKt.listOf((Object)allOption);
                    Object var4_4 = $this$map$iv;
                    List destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    $this$mapTo$iv$iv = $this$mapTo$iv$iv.iterator();
                    while ($this$mapTo$iv$iv.hasNext()) {
                        void it;
                        Object item$iv$iv = $this$mapTo$iv$iv.next();
                        item$iv$iv = (Pair)item$iv$iv;
                        var6_10 = destination$iv$iv;
                        var6_10.add(new FilterOption((String)it.getFirst(), (String)it.getSecond()));
                    }
                    yield CollectionsKt.plus(value$iv, (Iterable)destination$iv$iv);
                }
                case 2 -> {
                    List var6_10;
                    List $this$map$iv = statuses;
                    value$iv = CollectionsKt.listOf((Object)allOption);
                    Object $this$mapTo$iv$iv = $this$map$iv;
                    List destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    $this$mapTo$iv$iv = $this$mapTo$iv$iv.iterator();
                    while ($this$mapTo$iv$iv.hasNext()) {
                        void it;
                        Object item$iv$iv = $this$mapTo$iv$iv.next();
                        item$iv$iv = (Pair)item$iv$iv;
                        var6_10 = destination$iv$iv;
                        var6_10.add(new FilterOption((String)it.getFirst(), (String)it.getSecond()));
                    }
                    yield CollectionsKt.plus(value$iv, (Iterable)destination$iv$iv);
                }
                case 3 -> {
                    List var6_10;
                    List $this$map$iv = (Iterable)RangesKt.downTo((int)2026, (int)1990);
                    value$iv = CollectionsKt.listOf((Object)allOption);
                    Object $this$mapTo$iv$iv = $this$map$iv;
                    List destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    $this$mapTo$iv$iv = $this$mapTo$iv$iv.iterator();
                    while ($this$mapTo$iv$iv.hasNext()) {
                        void it;
                        int item$iv$iv = ((IntIterator)$this$mapTo$iv$iv).nextInt();
                        var6_10 = destination$iv$iv;
                        var6_10.add(new FilterOption(String.valueOf((int)it), String.valueOf((int)it)));
                    }
                    yield CollectionsKt.plus(value$iv, (Iterable)destination$iv$iv);
                }
                case 4 -> {
                    List $this$map$iv;
                    Object $this$mapTo$iv$iv = $this$map$iv = (Iterable)AnimeLanguage.getEntries();
                    List destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    $this$mapTo$iv$iv = $this$mapTo$iv$iv.iterator();
                    while ($this$mapTo$iv$iv.hasNext()) {
                        void it;
                        Object item$iv$iv = $this$mapTo$iv$iv.next();
                        item$iv$iv = (AnimeLanguage)((Object)item$iv$iv);
                        value$iv = destination$iv$iv;
                        value$iv.add((FilterOption)new FilterOption(it.getCode(), it.getDisplayName()));
                    }
                    yield destination$iv$iv;
                }
                case 5 -> {
                    List $this$map$iv;
                    Object $this$mapTo$iv$iv = $this$map$iv = (Iterable)GenreKt.getGeneros();
                    List destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    Object var4_4 = $this$mapTo$iv$iv.iterator();
                    while (var4_4.hasNext()) {
                        void it;
                        Object item$iv$iv = var4_4.next();
                        item$iv$iv = (Genre)item$iv$iv;
                        value$iv = destination$iv$iv;
                        value$iv.add(new FilterOption(it.getSlug(), it.getName()));
                    }
                    yield destination$iv$iv;
                }
                default -> throw new NoWhenBranchMatchedException();
            };
            map2.put(var2_2, answer$iv);
            list = list2;
        } else {
            void var3_3;
            list = var3_3;
        }
        return list;
    }

    /*
     * WARNING - void declaration
     */
    public static Set<String> selectedIds(FilterKind kind, FilterOptions filters) {
        FilterKind filterKind;
        Intrinsics.checkNotNullParameter((Object)((Object)kind), (String)"kind");
        Intrinsics.checkNotNullParameter((Object)filters, (String)"filters");
        switch (WhenMappings.$EnumSwitchMapping$0[filterKind.ordinal()]) {
            case 1: {
                return SetsKt.setOfNotNull((Object)filters.getType());
            }
            case 2: {
                Integer n = filters.getStatus();
                return SetsKt.setOfNotNull((Object)(n != null ? String.valueOf(n) : null));
            }
            case 3: {
                return SetsKt.setOfNotNull((Object)filters.getYear());
            }
            case 4: {
                return CollectionsKt.toSet((Iterable)filters.getLanguages());
            }
            case 5: {
                void var1_1;
                return CollectionsKt.toSet((Iterable)var1_1.getGenres());
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    /*
     * WARNING - void declaration
     */
    public final boolean isActive(FilterKind kind, FilterOptions filters) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)((Object)kind), (String)"kind");
        Intrinsics.checkNotNullParameter((Object)filters, (String)"filters");
        return !((Collection)SearchFilters.selectedIds((FilterKind)var1_1, (FilterOptions)var2_2)).isEmpty();
    }

    public static boolean anyActive(FilterOptions filters) {
        FilterOptions filterOptions;
        Intrinsics.checkNotNullParameter((Object)filters, (String)"filters");
        return filterOptions.getHasActiveFilters();
    }

    /*
     * WARNING - void declaration
     */
    public final FilterOptions toggle(FilterKind kind, FilterOptions filters, String optionId) {
        Object object;
        Intrinsics.checkNotNullParameter((Object)((Object)kind), (String)"kind");
        Intrinsics.checkNotNullParameter((Object)filters, (String)"filters");
        Intrinsics.checkNotNullParameter((Object)optionId, (String)"optionId");
        switch (WhenMappings.$EnumSwitchMapping$0[((Enum)object).ordinal()]) {
            case 1: {
                CharSequence charSequence;
                Object object2 = filters;
                String string2 = null;
                object = optionId;
                if (object.length() == 0) {
                    object2 = object = object2;
                    string2 = null;
                    charSequence = null;
                } else {
                    charSequence = object;
                }
                return FilterOptions.copy$default$22fbc995((FilterOptions)object2, string2, (String)charSequence, null, null, null, null, 61);
            }
            case 2: {
                return FilterOptions.copy$default$22fbc995(filters, null, null, StringsKt.toIntOrNull((String)optionId), null, null, null, 59);
            }
            case 3: {
                Object object3;
                Object object4 = filters;
                String string3 = null;
                Object v5 = null;
                Object v6 = null;
                object = optionId;
                if (object.length() == 0) {
                    object4 = object = object4;
                    string3 = null;
                    v5 = null;
                    v6 = null;
                    object3 = null;
                } else {
                    object3 = object;
                }
                return FilterOptions.copy$default$22fbc995((FilterOptions)object4, string3, v5, v6, (String)object3, null, null, 55);
            }
            case 4: {
                return FilterOptions.copy$default$22fbc995(filters, null, null, null, null, null, SearchFilters.toggled(filters.getLanguages(), optionId), 31);
            }
            case 5: {
                void var3_3;
                void var2_2;
                return FilterOptions.copy$default$22fbc995(filters, null, null, null, null, SearchFilters.toggled(var2_2.getGenres(), (String)var3_3), null, 47);
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    /*
     * WARNING - void declaration
     */
    public static FilterOptions clear(FilterKind kind, FilterOptions filters) {
        FilterKind filterKind;
        Intrinsics.checkNotNullParameter((Object)((Object)kind), (String)"kind");
        Intrinsics.checkNotNullParameter((Object)filters, (String)"filters");
        switch (WhenMappings.$EnumSwitchMapping$0[filterKind.ordinal()]) {
            case 1: {
                return FilterOptions.copy$default$22fbc995(filters, null, null, null, null, null, null, 61);
            }
            case 2: {
                return FilterOptions.copy$default$22fbc995(filters, null, null, null, null, null, null, 59);
            }
            case 3: {
                return FilterOptions.copy$default$22fbc995(filters, null, null, null, null, null, null, 55);
            }
            case 4: {
                return FilterOptions.copy$default$22fbc995(filters, null, null, null, null, null, CollectionsKt.emptyList(), 31);
            }
            case 5: {
                void var1_1;
                return FilterOptions.copy$default$22fbc995((FilterOptions)var1_1, null, null, null, null, CollectionsKt.emptyList(), null, 47);
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    /*
     * WARNING - void declaration
     */
    public final String summary(FilterKind kind, FilterOptions filters) {
        void var1_1;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)((Object)kind), (String)"kind");
        Intrinsics.checkNotNullParameter((Object)filters, (String)"filters");
        Set<String> ids = SearchFilters.selectedIds(kind, filters);
        if (ids.isEmpty()) {
            return "Todos";
        }
        List<FilterOption> options = SearchFilters.options(kind);
        Iterable $this$map$iv = ids;
        Object object = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        object = object.iterator();
        while (object.hasNext()) {
            Object object2;
            Object v0;
            void id;
            Collection collection;
            block5: {
                Object item$iv$iv = object.next();
                item$iv$iv = (String)item$iv$iv;
                collection = destination$iv$iv;
                Object object3 = options;
                object3 = object3.iterator();
                while (object3.hasNext()) {
                    Object element$iv = object3.next();
                    FilterOption filterOption = (FilterOption)element$iv;
                    if (!Intrinsics.areEqual((Object)filterOption.getId(), (Object)id)) continue;
                    v0 = element$iv;
                    break block5;
                }
                v0 = null;
            }
            if ((object2 = (FilterOption)v0) == null || (object2 = ((FilterOption)object2).getLabel()) == null) {
                object2 = id;
            }
            collection.add(object2);
        }
        List labels = (List)var2_2;
        if (labels.size() == 1) {
            return (String)CollectionsKt.first((List)labels);
        }
        return var1_1.size() + " elegidos";
    }

    /*
     * WARNING - void declaration
     */
    private static List<String> toggled(List<String> $this$toggled, String id) {
        void var1_1;
        List<String> list;
        if ($this$toggled.contains(id)) {
            return CollectionsKt.minus((Iterable)$this$toggled, (Object)id);
        }
        return CollectionsKt.plus((Collection)list, (Object)var1_1);
    }

    static {
        Object[] objectArray = new Pair[5];
        Object[] objectArray2 = objectArray;
        objectArray[0] = TuplesKt.to((Object)"TV", (Object)"TV");
        objectArray2[1] = TuplesKt.to((Object)"Movie", (Object)"Pel\u00edcula");
        objectArray2[2] = TuplesKt.to((Object)"OVA", (Object)"OVA");
        objectArray2[3] = TuplesKt.to((Object)"Special", (Object)"Especial");
        objectArray2[4] = TuplesKt.to((Object)"ONA", (Object)"ONA");
        types = CollectionsKt.listOf((Object[])objectArray2);
        Pair[] pairArray = new Pair[3];
        objectArray2 = pairArray;
        pairArray[0] = TuplesKt.to((Object)"1", (Object)"En emisi\u00f3n");
        objectArray2[1] = TuplesKt.to((Object)"0", (Object)"Finalizado");
        objectArray2[2] = TuplesKt.to((Object)"2", (Object)"Pausado");
        statuses = CollectionsKt.listOf((Object[])objectArray2);
        allOption = new FilterOption("", "Todos");
        optionCache = new HashMap();
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[FilterKind.values().length];
            try {
                nArray[FilterKind.Type.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[FilterKind.Status.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[FilterKind.Year.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[FilterKind.Language.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[FilterKind.Genre.ordinal()] = 5;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

