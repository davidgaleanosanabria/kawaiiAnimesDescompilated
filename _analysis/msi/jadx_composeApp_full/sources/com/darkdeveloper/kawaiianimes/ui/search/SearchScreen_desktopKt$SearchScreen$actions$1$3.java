package com.darkdeveloper.kawaiianimes.ui.search;

import com.darkdeveloper.kawaiianimes.domain.model.FilterOptions;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SearchScreen.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/SearchScreen_desktopKt$SearchScreen$actions$1$3.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class SearchScreen_desktopKt$SearchScreen$actions$1$3 extends FunctionReferenceImpl implements Function1<FilterOptions, Unit> {
    SearchScreen_desktopKt$SearchScreen$actions$1$3(SearchViewModel searchViewModel) {
        super(1, searchViewModel, SearchViewModel.class, "updateFilters", "updateFilters(Lcom/darkdeveloper/kawaiianimes/domain/model/FilterOptions;)V", 0);
    }

    private void invoke(FilterOptions p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((SearchViewModel) ((CallableReference) this).receiver).updateFilters(p0);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        FilterOptions filterOptions = (FilterOptions) p1;
        Intrinsics.checkNotNullParameter(filterOptions, "p0");
        ((SearchViewModel) ((CallableReference) this).receiver).updateFilters(filterOptions);
        return Unit.INSTANCE;
    }
}
