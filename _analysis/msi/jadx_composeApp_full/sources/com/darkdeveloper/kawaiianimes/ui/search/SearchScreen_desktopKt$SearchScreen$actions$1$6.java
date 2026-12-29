package com.darkdeveloper.kawaiianimes.ui.search;

import androidx.lifecycle.ViewModelKt;
import com.darkdeveloper.kawaiianimes.ui.search.SearchViewModel.AnonymousClass1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: SearchScreen.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/SearchScreen_desktopKt$SearchScreen$actions$1$6.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class SearchScreen_desktopKt$SearchScreen$actions$1$6 extends FunctionReferenceImpl implements Function0<Unit> {
    SearchScreen_desktopKt$SearchScreen$actions$1$6(SearchViewModel searchViewModel) {
        super(0, searchViewModel, SearchViewModel.class, "clearSearchHistory", "clearSearchHistory()V", 0);
    }

    private void invoke() {
        SearchViewModel searchViewModel = (SearchViewModel) ((CallableReference) this).receiver;
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(searchViewModel), (CoroutineContext) null, (CoroutineStart) null, searchViewModel.new AnonymousClass1(null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m1775invoke() {
        SearchViewModel searchViewModel = (SearchViewModel) ((CallableReference) this).receiver;
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(searchViewModel), (CoroutineContext) null, (CoroutineStart) null, searchViewModel.new AnonymousClass1(null), 3, (Object) null);
        return Unit.INSTANCE;
    }
}
