package com.darkdeveloper.kawaiianimes.ui.search;

import com.darkdeveloper.kawaiianimes.domain.model.FilterOptions;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: SearchScreen.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/SearchScreen_desktopKt$SearchScreen$actions$1$4.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class SearchScreen_desktopKt$SearchScreen$actions$1$4 extends FunctionReferenceImpl implements Function0<Unit> {
    SearchScreen_desktopKt$SearchScreen$actions$1$4(SearchViewModel searchViewModel) {
        super(0, searchViewModel, SearchViewModel.class, "clearFilters", "clearFilters()V", 0);
    }

    private void invoke() {
        ((SearchViewModel) ((CallableReference) this).receiver).updateFilters(new FilterOptions(null, null, null, null, null, null, 63));
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m1774invoke() {
        ((SearchViewModel) ((CallableReference) this).receiver).updateFilters(new FilterOptions(null, null, null, null, null, null, 63));
        return Unit.INSTANCE;
    }
}
