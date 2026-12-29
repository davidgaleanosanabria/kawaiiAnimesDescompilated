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

/* JADX INFO: compiled from: SearchViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/SearchUiState.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\u000bHÆ\u0003JM\u0010\u001d\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015Ê\u0001\f\b%\u0012\b\b&\u0012\u0004\b\u0003\u0010\u0000¨\u0006$"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/search/SearchUiState;", "", "results", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "popular", "searchHistory", "Lcom/darkdeveloper/kawaiianimes/domain/model/SearchedAnime;", "activeFilters", "Lcom/darkdeveloper/kawaiianimes/domain/model/FilterOptions;", "loading", "", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/darkdeveloper/kawaiianimes/domain/model/FilterOptions;Z)V", "getResults", "()Ljava/util/List;", "getPopular", "getSearchHistory", "getActiveFilters", "()Lcom/darkdeveloper/kawaiianimes/domain/model/FilterOptions;", "getLoading", "()Z", "hasActiveFilters", "getHasActiveFilters", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class SearchUiState {
    private final List<Anime> results;
    private final List<Anime> popular;
    private final List<SearchedAnime> searchHistory;
    private final FilterOptions activeFilters;
    private final boolean loading;

    @JvmField
    public static final int $stable = FilterOptions.$stable;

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

    private static SearchUiState copy(List<Anime> results, List<Anime> popular, List<SearchedAnime> searchHistory, FilterOptions activeFilters, boolean loading) {
        Intrinsics.checkNotNullParameter(results, "results");
        Intrinsics.checkNotNullParameter(popular, "popular");
        Intrinsics.checkNotNullParameter(searchHistory, "searchHistory");
        Intrinsics.checkNotNullParameter(activeFilters, "activeFilters");
        return new SearchUiState(results, popular, searchHistory, activeFilters, loading);
    }

    public final String toString() {
        return "SearchUiState(results=" + this.results + ", popular=" + this.popular + ", searchHistory=" + this.searchHistory + ", activeFilters=" + this.activeFilters + ", loading=" + this.loading + ")";
    }

    public final int hashCode() {
        return (((((((this.results.hashCode() * 31) + this.popular.hashCode()) * 31) + this.searchHistory.hashCode()) * 31) + this.activeFilters.hashCode()) * 31) + Boolean.hashCode(this.loading);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchUiState)) {
            return false;
        }
        SearchUiState searchUiState = (SearchUiState) other;
        return Intrinsics.areEqual(this.results, searchUiState.results) && Intrinsics.areEqual(this.popular, searchUiState.popular) && Intrinsics.areEqual(this.searchHistory, searchUiState.searchHistory) && Intrinsics.areEqual(this.activeFilters, searchUiState.activeFilters) && this.loading == searchUiState.loading;
    }

    public SearchUiState() {
        this(null, null, null, null, false, 31);
    }

    public SearchUiState(List<Anime> list, List<Anime> list2, List<SearchedAnime> list3, FilterOptions activeFilters, boolean loading) {
        Intrinsics.checkNotNullParameter(list, "results");
        Intrinsics.checkNotNullParameter(list2, "popular");
        Intrinsics.checkNotNullParameter(list3, "searchHistory");
        Intrinsics.checkNotNullParameter(activeFilters, "activeFilters");
        this.results = list;
        this.popular = list2;
        this.searchHistory = list3;
        this.activeFilters = activeFilters;
        this.loading = loading;
    }

    public /* synthetic */ SearchUiState(List list, List list2, List list3, FilterOptions filterOptions, boolean z, int i) {
        this(CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList(), new FilterOptions(null, null, null, null, null, null, 63), false);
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

    private static /* synthetic */ SearchUiState copy$default$3922f0e8(SearchUiState searchUiState, List list, List list2, List list3, FilterOptions filterOptions, boolean z, int i) {
        if ((i & 1) != 0) {
            list = searchUiState.results;
        }
        if ((i & 2) != 0) {
            list2 = searchUiState.popular;
        }
        if ((i & 4) != 0) {
            list3 = searchUiState.searchHistory;
        }
        if ((i & 8) != 0) {
            filterOptions = searchUiState.activeFilters;
        }
        if ((i & 16) != 0) {
            z = searchUiState.loading;
        }
        List list4 = list;
        List list5 = list2;
        List list6 = list3;
        FilterOptions filterOptions2 = filterOptions;
        Intrinsics.checkNotNullParameter(list4, "results");
        Intrinsics.checkNotNullParameter(list5, "popular");
        Intrinsics.checkNotNullParameter(list6, "searchHistory");
        Intrinsics.checkNotNullParameter(filterOptions2, "activeFilters");
        return new SearchUiState(list4, list5, list6, filterOptions2, z);
    }
}
