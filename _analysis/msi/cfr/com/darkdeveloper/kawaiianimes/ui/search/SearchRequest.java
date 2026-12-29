/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.search;

import com.darkdeveloper.kawaiianimes.domain.model.FilterOptions;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013H\u00d6\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0016"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/search/SearchRequest;", "", "filters", "Lcom/darkdeveloper/kawaiianimes/domain/model/FilterOptions;", "debounceMillis", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/model/FilterOptions;J)V", "getFilters", "()Lcom/darkdeveloper/kawaiianimes/domain/model/FilterOptions;", "getDebounceMillis", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp"})
final class SearchRequest {
    private final FilterOptions filters;
    private final long debounceMillis;

    /*
     * WARNING - void declaration
     */
    public SearchRequest(FilterOptions filters, long debounceMillis) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)filters, (String)"filters");
        this.filters = var1_1;
        this.debounceMillis = var2_2;
    }

    public final FilterOptions getFilters() {
        return this.filters;
    }

    public final long getDebounceMillis() {
        return this.debounceMillis;
    }

    private FilterOptions component1() {
        return this.filters;
    }

    private long component2() {
        return this.debounceMillis;
    }

    /*
     * WARNING - void declaration
     */
    private static SearchRequest copy(FilterOptions filters, long debounceMillis) {
        void var1_1;
        FilterOptions filterOptions;
        Intrinsics.checkNotNullParameter((Object)filters, (String)"filters");
        return new SearchRequest(filterOptions, (long)var1_1);
    }

    private static /* synthetic */ SearchRequest copy$default$7042539f(SearchRequest object, FilterOptions filterOptions, long l, int n) {
        if ((n & 1) != 0) {
            filterOptions = ((SearchRequest)object).filters;
        }
        if ((n & 2) != 0) {
            l = ((SearchRequest)object).debounceMillis;
        }
        long l2 = l;
        object = filterOptions;
        Intrinsics.checkNotNullParameter((Object)object, (String)"filters");
        return new SearchRequest((FilterOptions)object, l2);
    }

    public final String toString() {
        return "SearchRequest(filters=" + this.filters + ", debounceMillis=" + this.debounceMillis + ")";
    }

    public final int hashCode() {
        int n = this.filters.hashCode();
        n = n * 31 + Long.hashCode(this.debounceMillis);
        return n;
    }

    public final boolean equals(Object other) {
        SearchRequest searchRequest;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchRequest)) {
            return false;
        }
        searchRequest = searchRequest;
        if (!Intrinsics.areEqual((Object)this.filters, (Object)searchRequest.filters)) {
            return false;
        }
        return this.debounceMillis == searchRequest.debounceMillis;
    }
}

