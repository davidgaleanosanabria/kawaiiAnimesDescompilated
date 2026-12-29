package com.darkdeveloper.kawaiianimes.ui.search;

import com.darkdeveloper.kawaiianimes.domain.model.FilterOptions;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SearchViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/SearchRequest.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/search/SearchRequest;", "", "filters", "Lcom/darkdeveloper/kawaiianimes/domain/model/FilterOptions;", "debounceMillis", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/model/FilterOptions;J)V", "getFilters", "()Lcom/darkdeveloper/kawaiianimes/domain/model/FilterOptions;", "getDebounceMillis", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp"})
final /* data */ class SearchRequest {
    private final FilterOptions filters;
    private final long debounceMillis;

    private FilterOptions component1() {
        return this.filters;
    }

    private long component2() {
        return this.debounceMillis;
    }

    private static SearchRequest copy(FilterOptions filters, long debounceMillis) {
        Intrinsics.checkNotNullParameter(filters, "filters");
        return new SearchRequest(filters, debounceMillis);
    }

    public final String toString() {
        return "SearchRequest(filters=" + this.filters + ", debounceMillis=" + this.debounceMillis + ")";
    }

    public final int hashCode() {
        return (this.filters.hashCode() * 31) + Long.hashCode(this.debounceMillis);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchRequest)) {
            return false;
        }
        SearchRequest searchRequest = (SearchRequest) other;
        return Intrinsics.areEqual(this.filters, searchRequest.filters) && this.debounceMillis == searchRequest.debounceMillis;
    }

    public SearchRequest(FilterOptions filters, long debounceMillis) {
        Intrinsics.checkNotNullParameter(filters, "filters");
        this.filters = filters;
        this.debounceMillis = debounceMillis;
    }

    public final FilterOptions getFilters() {
        return this.filters;
    }

    public final long getDebounceMillis() {
        return this.debounceMillis;
    }

    private static /* synthetic */ SearchRequest copy$default$7042539f(SearchRequest searchRequest, FilterOptions filterOptions, long j, int i) {
        if ((i & 1) != 0) {
            filterOptions = searchRequest.filters;
        }
        if ((i & 2) != 0) {
            j = searchRequest.debounceMillis;
        }
        FilterOptions filterOptions2 = filterOptions;
        Intrinsics.checkNotNullParameter(filterOptions2, "filters");
        return new SearchRequest(filterOptions2, j);
    }
}
