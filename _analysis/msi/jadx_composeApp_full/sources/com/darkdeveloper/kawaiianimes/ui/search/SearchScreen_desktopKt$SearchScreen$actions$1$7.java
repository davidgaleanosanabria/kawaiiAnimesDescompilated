package com.darkdeveloper.kawaiianimes.ui.search;

import androidx.lifecycle.ViewModelKt;
import com.darkdeveloper.kawaiianimes.ui.search.SearchViewModel.C04541;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: SearchScreen.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/SearchScreen_desktopKt$SearchScreen$actions$1$7.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class SearchScreen_desktopKt$SearchScreen$actions$1$7 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    SearchScreen_desktopKt$SearchScreen$actions$1$7(SearchViewModel searchViewModel) {
        super(1, searchViewModel, SearchViewModel.class, "removeFromSearchHistory", "removeFromSearchHistory(I)V", 0);
    }

    private void invoke(int p0) {
        SearchViewModel searchViewModel = (SearchViewModel) ((CallableReference) this).receiver;
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(searchViewModel), (CoroutineContext) null, (CoroutineStart) null, searchViewModel.new C04541(p0, null), 3, (Object) null);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        int iIntValue = ((Number) p1).intValue();
        SearchViewModel searchViewModel = (SearchViewModel) ((CallableReference) this).receiver;
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(searchViewModel), (CoroutineContext) null, (CoroutineStart) null, searchViewModel.new C04541(iIntValue, null), 3, (Object) null);
        return Unit.INSTANCE;
    }
}
