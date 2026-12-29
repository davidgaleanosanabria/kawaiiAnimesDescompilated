/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.search;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.FilterOptions;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\u0003\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u0003\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u001d\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013\u00ca\u0001\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u001b"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/search/SearchActions;", "", "onQuery", "Lkotlin/Function1;", "", "", "onClearQuery", "Lkotlin/Function0;", "onFilters", "Lcom/darkdeveloper/kawaiianimes/domain/model/FilterOptions;", "onClearFilters", "onAnimeClick", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "onClearHistory", "onRemoveFromHistory", "", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "getOnQuery", "()Lkotlin/jvm/functions/Function1;", "getOnClearQuery", "()Lkotlin/jvm/functions/Function0;", "getOnFilters", "getOnClearFilters", "getOnAnimeClick", "getOnClearHistory", "getOnRemoveFromHistory", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class SearchActions {
    private final Function1<String, Unit> onQuery;
    private final Function0<Unit> onClearQuery;
    private final Function1<FilterOptions, Unit> onFilters;
    private final Function0<Unit> onClearFilters;
    private final Function1<Anime, Unit> onAnimeClick;
    private final Function0<Unit> onClearHistory;
    private final Function1<Integer, Unit> onRemoveFromHistory;
    @JvmField
    public static final int $stable;

    /*
     * WARNING - void declaration
     */
    public SearchActions(Function1<? super String, Unit> onQuery, Function0<Unit> onClearQuery, Function1<? super FilterOptions, Unit> onFilters, Function0<Unit> onClearFilters, Function1<? super Anime, Unit> onAnimeClick, Function0<Unit> onClearHistory, Function1<? super Integer, Unit> onRemoveFromHistory) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(onQuery, (String)"onQuery");
        Intrinsics.checkNotNullParameter(onClearQuery, (String)"onClearQuery");
        Intrinsics.checkNotNullParameter(onFilters, (String)"onFilters");
        Intrinsics.checkNotNullParameter(onClearFilters, (String)"onClearFilters");
        Intrinsics.checkNotNullParameter(onAnimeClick, (String)"onAnimeClick");
        Intrinsics.checkNotNullParameter(onClearHistory, (String)"onClearHistory");
        Intrinsics.checkNotNullParameter(onRemoveFromHistory, (String)"onRemoveFromHistory");
        this.onQuery = var1_1;
        this.onClearQuery = var2_2;
        this.onFilters = var3_3;
        this.onClearFilters = onClearFilters;
        this.onAnimeClick = onAnimeClick;
        this.onClearHistory = onClearHistory;
        this.onRemoveFromHistory = onRemoveFromHistory;
    }

    public final Function1<String, Unit> getOnQuery() {
        return this.onQuery;
    }

    public final Function0<Unit> getOnClearQuery() {
        return this.onClearQuery;
    }

    public final Function1<FilterOptions, Unit> getOnFilters() {
        return this.onFilters;
    }

    public final Function0<Unit> getOnClearFilters() {
        return this.onClearFilters;
    }

    public final Function1<Anime, Unit> getOnAnimeClick() {
        return this.onAnimeClick;
    }

    public final Function0<Unit> getOnClearHistory() {
        return this.onClearHistory;
    }

    public final Function1<Integer, Unit> getOnRemoveFromHistory() {
        return this.onRemoveFromHistory;
    }
}

