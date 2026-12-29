/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.search;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.FilterOptions;
import com.darkdeveloper.kawaiianimes.domain.model.SearchedAnime;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\tH\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u000bH\u00c6\u0003JM\u0010\u001d\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u00c6\u0001J\u0014\u0010\u001e\u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010 \u001a\u00020!H\u00d6\u0081\u0004J\n\u0010\"\u001a\u00020#H\u00d6\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u000b8F\u00a2\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015\u00ca\u0001\f\b%\u0012\b\b&\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006$"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/search/SearchUiState;", "", "results", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "popular", "searchHistory", "Lcom/darkdeveloper/kawaiianimes/domain/model/SearchedAnime;", "activeFilters", "Lcom/darkdeveloper/kawaiianimes/domain/model/FilterOptions;", "loading", "", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/darkdeveloper/kawaiianimes/domain/model/FilterOptions;Z)V", "getResults", "()Ljava/util/List;", "getPopular", "getSearchHistory", "getActiveFilters", "()Lcom/darkdeveloper/kawaiianimes/domain/model/FilterOptions;", "getLoading", "()Z", "hasActiveFilters", "getHasActiveFilters", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class SearchUiState {
    private final List<Anime> results;
    private final List<Anime> popular;
    private final List<SearchedAnime> searchHistory;
    private final FilterOptions activeFilters;
    private final boolean loading;
    @JvmField
    public static final int $stable = FilterOptions.$stable;

    /*
     * WARNING - void declaration
     */
    public SearchUiState(List<Anime> results, List<Anime> popular, List<SearchedAnime> searchHistory, FilterOptions activeFilters, boolean loading) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(results, (String)"results");
        Intrinsics.checkNotNullParameter(popular, (String)"popular");
        Intrinsics.checkNotNullParameter(searchHistory, (String)"searchHistory");
        Intrinsics.checkNotNullParameter((Object)activeFilters, (String)"activeFilters");
        this.results = var1_1;
        this.popular = var2_2;
        this.searchHistory = var3_3;
        this.activeFilters = activeFilters;
        this.loading = loading;
    }

    public /* synthetic */ SearchUiState(List list, List list2, List list3, FilterOptions filterOptions, boolean bl, int n) {
        list = CollectionsKt.emptyList();
        list2 = CollectionsKt.emptyList();
        list3 = CollectionsKt.emptyList();
        filterOptions = new FilterOptions(null, null, null, null, null, null, 63);
        this(list, list2, list3, filterOptions, false);
    }

    public final List<Anime> getResults() {
        return this.results;
    }

    public final List<Anime> getPopular() {
        return this.popular;
    }

    public final List<SearchedAnime> getSearchHistory() {
        return this.searchHistory;
    }

    public final FilterOptions getActiveFilters() {
        return this.activeFilters;
    }

    public final boolean getLoading() {
        return this.loading;
    }

    public final boolean getHasActiveFilters() {
        return this.activeFilters.getHasActiveFilters();
    }

    private List<Anime> component1() {
        return this.results;
    }

    private List<Anime> component2() {
        return this.popular;
    }

    private List<SearchedAnime> component3() {
        return this.searchHistory;
    }

    private FilterOptions component4() {
        return this.activeFilters;
    }

    private boolean component5() {
        return this.loading;
    }

    /*
     * WARNING - void declaration
     */
    private static SearchUiState copy(List<Anime> results, List<Anime> popular, List<SearchedAnime> searchHistory, FilterOptions activeFilters, boolean loading) {
        void var3_3;
        void var2_2;
        void var1_1;
        List<Anime> list;
        Intrinsics.checkNotNullParameter(results, (String)"results");
        Intrinsics.checkNotNullParameter(popular, (String)"popular");
        Intrinsics.checkNotNullParameter(searchHistory, (String)"searchHistory");
        Intrinsics.checkNotNullParameter((Object)activeFilters, (String)"activeFilters");
        return new SearchUiState(list, (List<Anime>)var1_1, (List<SearchedAnime>)var2_2, (FilterOptions)var3_3, loading);
    }

    private static /* synthetic */ SearchUiState copy$default$3922f0e8(SearchUiState object, List list, List list2, List object2, FilterOptions filterOptions, boolean bl, int n) {
        if ((n & 1) != 0) {
            list = ((SearchUiState)object).results;
        }
        if ((n & 2) != 0) {
            list2 = ((SearchUiState)object).popular;
        }
        if ((n & 4) != 0) {
            object2 = ((SearchUiState)object).searchHistory;
        }
        if ((n & 8) != 0) {
            filterOptions = ((SearchUiState)object).activeFilters;
        }
        if ((n & 0x10) != 0) {
            bl = ((SearchUiState)object).loading;
        }
        List<Anime> list3 = list;
        List<Anime> list4 = list2;
        List<SearchedAnime> list5 = object2;
        boolean bl2 = bl;
        object2 = filterOptions;
        list2 = list5;
        list = list4;
        object = list3;
        Intrinsics.checkNotNullParameter(list3, (String)"results");
        Intrinsics.checkNotNullParameter(list, (String)"popular");
        Intrinsics.checkNotNullParameter(list2, (String)"searchHistory");
        Intrinsics.checkNotNullParameter((Object)object2, (String)"activeFilters");
        return new SearchUiState((List<Anime>)object, list, list2, (FilterOptions)object2, bl2);
    }

    public final String toString() {
        return "SearchUiState(results=" + this.results + ", popular=" + this.popular + ", searchHistory=" + this.searchHistory + ", activeFilters=" + this.activeFilters + ", loading=" + this.loading + ")";
    }

    public final int hashCode() {
        int n = ((Object)this.results).hashCode();
        n = n * 31 + ((Object)this.popular).hashCode();
        n = n * 31 + ((Object)this.searchHistory).hashCode();
        n = n * 31 + this.activeFilters.hashCode();
        n = n * 31 + Boolean.hashCode(this.loading);
        return n;
    }

    public final boolean equals(Object other) {
        SearchUiState searchUiState;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchUiState)) {
            return false;
        }
        searchUiState = searchUiState;
        if (!Intrinsics.areEqual(this.results, searchUiState.results)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.popular, searchUiState.popular)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.searchHistory, searchUiState.searchHistory)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.activeFilters, (Object)searchUiState.activeFilters)) {
            return false;
        }
        return this.loading == searchUiState.loading;
    }

    public SearchUiState() {
        this(null, null, null, null, false, 31);
    }
}

