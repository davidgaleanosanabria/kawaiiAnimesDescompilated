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
import com.darkdeveloper.kawaiianimes.domain.model.FilterOptions;
import com.darkdeveloper.kawaiianimes.ui.search.FilterKind;
import com.darkdeveloper.kawaiianimes.ui.search.SearchFilters;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\n\u001a\u00020\u0005\u00ca\u0001\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\r"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/search/FilterCursor;", "", "<init>", "()V", "count", "", "filters", "Lcom/darkdeveloper/kawaiianimes/domain/model/FilterOptions;", "isClear", "", "index", "kind", "Lcom/darkdeveloper/kawaiianimes/ui/search/FilterKind;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class FilterCursor {
    public static final FilterCursor INSTANCE = new FilterCursor();
    @JvmField
    private static int $stable;

    private FilterCursor() {
    }

    public static int count(FilterOptions filters) {
        FilterOptions filterOptions;
        Intrinsics.checkNotNullParameter((Object)filters, (String)"filters");
        return FilterKind.getEntries().size() + (SearchFilters.anyActive(filterOptions) ? 1 : 0);
    }

    public static boolean isClear(int index) {
        return index >= FilterKind.getEntries().size();
    }

    public static FilterKind kind(int index) {
        int n;
        return (FilterKind)((Object)CollectionsKt.getOrNull((List)((List)FilterKind.getEntries()), (int)n));
    }
}

