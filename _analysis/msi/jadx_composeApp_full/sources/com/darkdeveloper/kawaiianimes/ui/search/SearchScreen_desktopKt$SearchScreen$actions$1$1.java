package com.darkdeveloper.kawaiianimes.ui.search;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SearchScreen.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/SearchScreen_desktopKt$SearchScreen$actions$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class SearchScreen_desktopKt$SearchScreen$actions$1$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    SearchScreen_desktopKt$SearchScreen$actions$1$1(SearchViewModel searchViewModel) {
        super(1, searchViewModel, SearchViewModel.class, "onQueryChange", "onQueryChange(Ljava/lang/String;)V", 0);
    }

    private void invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((SearchViewModel) ((CallableReference) this).receiver).onQueryChange(p0);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        String str = (String) p1;
        Intrinsics.checkNotNullParameter(str, "p0");
        ((SearchViewModel) ((CallableReference) this).receiver).onQueryChange(str);
        return Unit.INSTANCE;
    }
}
