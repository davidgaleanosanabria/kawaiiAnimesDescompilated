package com.darkdeveloper.kawaiianimes.ui.search;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import com.darkdeveloper.kawaiianimes.domain.model.FilterOptions;
import com.darkdeveloper.kawaiianimes.domain.model.Genre;
import com.darkdeveloper.kawaiianimes.domain.model.GenreKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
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

/* JADX INFO: compiled from: SearchLogic.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/SearchFilters.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\n2\u0006\u0010\u0014\u001a\u00020\u0011J\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u00162\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0018J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u0018J\u001e\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u0005J\u0016\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0018J\u0016\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0018J \u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\n*\b\u0012\u0004\u0012\u00020\u00050\n2\u0006\u0010!\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R \u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R6\u0010\u000f\u001a*\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\n0\u0010j\u0014\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\n`\u0012X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b#\u0012\b\b$\u0012\u0004\b\u0003\u0010\u0002¨\u0006\""}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/search/SearchFilters;", "", "<init>", "()V", "ALL", "", "FIRST_YEAR", "", "LAST_YEAR", "types", "", "Lkotlin/Pair;", "statuses", "allOption", "Lcom/darkdeveloper/kawaiianimes/ui/search/FilterOption;", "optionCache", "Ljava/util/HashMap;", "Lcom/darkdeveloper/kawaiianimes/ui/search/FilterKind;", "Lkotlin/collections/HashMap;", "options", "kind", "selectedIds", "", "filters", "Lcom/darkdeveloper/kawaiianimes/domain/model/FilterOptions;", "isActive", "", "anyActive", "toggle", "optionId", "clear", "summary", "toggled", "id", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nSearchLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/search/SearchFilters\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,207:1\n460#2,3:208\n463#2,4:231\n1745#3:211\n1820#3,3:212\n1745#3:215\n1820#3,3:216\n1745#3:219\n1820#3,3:220\n1745#3:223\n1820#3,3:224\n1745#3:227\n1820#3,3:228\n1745#3:236\n1820#3,2:237\n296#3,2:239\n1822#3:241\n1#4:235\n*S KotlinDebug\n*F\n+ 1 SearchLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/search/SearchFilters\n*L\n34#1:208,3\n34#1:231,4\n36#1:211\n36#1:212,3\n37#1:215\n37#1:216,3\n38#1:219\n38#1:220,3\n39#1:223\n39#1:224,3\n40#1:227\n40#1:228,3\n76#1:236\n76#1:237,2\n76#1:239,2\n76#1:241\n*E\n"})
public final class SearchFilters {
    private static String ALL = "";
    private static final int FIRST_YEAR = 1990;
    private static final int LAST_YEAR = 2026;

    @JvmField
    private static int $stable;
    public static final SearchFilters INSTANCE = new SearchFilters();
    private static final List<Pair<String, String>> types = CollectionsKt.listOf(new Pair[]{TuplesKt.to("TV", "TV"), TuplesKt.to("Movie", "Película"), TuplesKt.to("OVA", "OVA"), TuplesKt.to("Special", "Especial"), TuplesKt.to("ONA", "ONA")});
    private static final List<Pair<String, String>> statuses = CollectionsKt.listOf(new Pair[]{TuplesKt.to("1", "En emisión"), TuplesKt.to("0", "Finalizado"), TuplesKt.to("2", "Pausado")});
    private static final FilterOption allOption = new FilterOption("", "Todos");
    private static final HashMap<FilterKind, List<FilterOption>> optionCache = new HashMap<>();

    /* JADX INFO: compiled from: SearchLogic.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/SearchFilters$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FilterKind.values().length];
            try {
                iArr[FilterKind.Type.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FilterKind.Status.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FilterKind.Year.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FilterKind.Language.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[FilterKind.Genre.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private SearchFilters() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static List<FilterOption> options(FilterKind kind) throws NoWhenBranchMatchedException {
        Object obj;
        List<FilterOption> listPlus;
        Intrinsics.checkNotNullParameter(kind, "kind");
        Map $this$getOrPut$iv = optionCache;
        Object value$iv = $this$getOrPut$iv.get(kind);
        if (value$iv == null) {
            switch (WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
                case 1:
                    List listListOf = CollectionsKt.listOf(allOption);
                    Iterable $this$map$iv = types;
                    Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    for (Object item$iv$iv : $this$map$iv) {
                        Pair it = (Pair) item$iv$iv;
                        destination$iv$iv.add(new FilterOption((String) it.getFirst(), (String) it.getSecond()));
                    }
                    listPlus = CollectionsKt.plus(listListOf, (List) destination$iv$iv);
                    break;
                case 2:
                    List listListOf2 = CollectionsKt.listOf(allOption);
                    Iterable $this$map$iv2 = statuses;
                    Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                    for (Object item$iv$iv2 : $this$map$iv2) {
                        Pair it2 = (Pair) item$iv$iv2;
                        destination$iv$iv2.add(new FilterOption((String) it2.getFirst(), (String) it2.getSecond()));
                    }
                    listPlus = CollectionsKt.plus(listListOf2, (List) destination$iv$iv2);
                    break;
                case 3:
                    List listListOf3 = CollectionsKt.listOf(allOption);
                    Iterable $this$map$iv3 = RangesKt.downTo(LAST_YEAR, FIRST_YEAR);
                    Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
                    IntIterator it3 = $this$map$iv3.iterator();
                    while (it3.hasNext()) {
                        int item$iv$iv3 = it3.nextInt();
                        destination$iv$iv3.add(new FilterOption(String.valueOf(item$iv$iv3), String.valueOf(item$iv$iv3)));
                    }
                    listPlus = CollectionsKt.plus(listListOf3, (List) destination$iv$iv3);
                    break;
                case 4:
                    Iterable $this$map$iv4 = AnimeLanguage.getEntries();
                    Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv4, 10));
                    for (Object item$iv$iv4 : $this$map$iv4) {
                        AnimeLanguage it4 = (AnimeLanguage) item$iv$iv4;
                        destination$iv$iv4.add(new FilterOption(it4.getCode(), it4.getDisplayName()));
                    }
                    listPlus = (List) destination$iv$iv4;
                    break;
                case 5:
                    Iterable $this$map$iv5 = GenreKt.getGeneros();
                    Collection destination$iv$iv5 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv5, 10));
                    for (Object item$iv$iv5 : $this$map$iv5) {
                        Genre it5 = (Genre) item$iv$iv5;
                        destination$iv$iv5.add(new FilterOption(it5.getSlug(), it5.getName()));
                    }
                    listPlus = (List) destination$iv$iv5;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            List<FilterOption> list = listPlus;
            $this$getOrPut$iv.put(kind, list);
            obj = list;
        } else {
            obj = value$iv;
        }
        return (List) obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static Set<String> selectedIds(FilterKind kind, FilterOptions filters) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(filters, "filters");
        switch (WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
            case 1:
                return SetsKt.setOfNotNull(filters.getType());
            case 2:
                Integer status = filters.getStatus();
                return SetsKt.setOfNotNull(status != null ? String.valueOf(status.intValue()) : null);
            case 3:
                return SetsKt.setOfNotNull(filters.getYear());
            case 4:
                return CollectionsKt.toSet(filters.getLanguages());
            case 5:
                return CollectionsKt.toSet(filters.getGenres());
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final boolean isActive(FilterKind kind, FilterOptions filters) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(filters, "filters");
        return !selectedIds(kind, filters).isEmpty();
    }

    public static boolean anyActive(FilterOptions filters) {
        Intrinsics.checkNotNullParameter(filters, "filters");
        return filters.getHasActiveFilters();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final FilterOptions toggle(FilterKind kind, FilterOptions filters, String optionId) throws NoWhenBranchMatchedException {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(filters, "filters");
        Intrinsics.checkNotNullParameter(optionId, "optionId");
        switch (WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
            case 1:
                String str3 = null;
                String str4 = optionId;
                if (str4.length() == 0) {
                    str3 = null;
                    str2 = null;
                } else {
                    str2 = str4;
                }
                return FilterOptions.copy$default$22fbc995(filters, str3, str2, null, null, null, null, 61);
            case 2:
                return FilterOptions.copy$default$22fbc995(filters, null, null, StringsKt.toIntOrNull(optionId), null, null, null, 59);
            case 3:
                String str5 = null;
                String str6 = null;
                Integer num = null;
                String str7 = optionId;
                if (str7.length() == 0) {
                    str5 = null;
                    str6 = null;
                    num = null;
                    str = null;
                } else {
                    str = str7;
                }
                return FilterOptions.copy$default$22fbc995(filters, str5, str6, num, str, null, null, 55);
            case 4:
                return FilterOptions.copy$default$22fbc995(filters, null, null, null, null, null, toggled(filters.getLanguages(), optionId), 31);
            case 5:
                return FilterOptions.copy$default$22fbc995(filters, null, null, null, null, toggled(filters.getGenres(), optionId), null, 47);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static FilterOptions clear(FilterKind kind, FilterOptions filters) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(filters, "filters");
        switch (WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
            case 1:
                return FilterOptions.copy$default$22fbc995(filters, null, null, null, null, null, null, 61);
            case 2:
                return FilterOptions.copy$default$22fbc995(filters, null, null, null, null, null, null, 59);
            case 3:
                return FilterOptions.copy$default$22fbc995(filters, null, null, null, null, null, null, 55);
            case 4:
                return FilterOptions.copy$default$22fbc995(filters, null, null, null, null, null, CollectionsKt.emptyList(), 31);
            case 5:
                return FilterOptions.copy$default$22fbc995(filters, null, null, null, null, CollectionsKt.emptyList(), null, 47);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:21:0x00a5  */
    public final String summary(FilterKind kind, FilterOptions filters) throws NoWhenBranchMatchedException {
        Object obj;
        String label;
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(filters, "filters");
        Set<String> setSelectedIds = selectedIds(kind, filters);
        if (setSelectedIds.isEmpty()) {
            return "Todos";
        }
        List<FilterOption> listOptions = options(kind);
        Set<String> $this$map$iv = setSelectedIds;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String id = (String) item$iv$iv;
            Iterator<T> it = listOptions.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                Object element$iv = it.next();
                if (Intrinsics.areEqual(((FilterOption) element$iv).getId(), id)) {
                    obj = element$iv;
                    break;
                }
            }
            FilterOption filterOption = (FilterOption) obj;
            if (filterOption != null) {
                label = filterOption.getLabel();
                if (label == null) {
                    label = id;
                }
            } else {
                label = id;
            }
            destination$iv$iv.add(label);
        }
        List labels = (List) destination$iv$iv;
        return labels.size() == 1 ? (String) CollectionsKt.first(labels) : labels.size() + " elegidos";
    }

    private static List<String> toggled(List<String> list, String id) {
        return list.contains(id) ? CollectionsKt.minus(list, id) : CollectionsKt.plus(list, id);
    }
}
