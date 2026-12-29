package com.darkdeveloper.kawaiianimes.ui.search;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: SearchScreen.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/SearchScreen_desktopKt$SearchScreen$actions$1$2.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class SearchScreen_desktopKt$SearchScreen$actions$1$2 extends FunctionReferenceImpl implements Function0<Unit> {
    SearchScreen_desktopKt$SearchScreen$actions$1$2(SearchViewModel searchViewModel) {
        super(0, searchViewModel, SearchViewModel.class, "clearQuery", "clearQuery()V", 0);
    }

    private void invoke() {
        ((SearchViewModel) ((CallableReference) this).receiver).clearQuery();
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m1773invoke() {
        ((SearchViewModel) ((CallableReference) this).receiver).clearQuery();
        return Unit.INSTANCE;
    }
}
