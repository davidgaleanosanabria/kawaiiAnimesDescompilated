package com.darkdeveloper.kawaiianimes.ui.search;

import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.SearchedAnime;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function6;

/* JADX INFO: compiled from: SearchViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/SearchViewModel$searchState$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\u0006\u0010\n\u001a\u00020\u000bH\n"}, d2 = {"<anonymous>", "Lcom/darkdeveloper/kawaiianimes/ui/search/SearchUiState;", "results", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "loading", "", "popular", "history", "Lcom/darkdeveloper/kawaiianimes/domain/model/SearchedAnime;", "request", "Lcom/darkdeveloper/kawaiianimes/ui/search/SearchRequest;"})
@DebugMetadata(f = "SearchViewModel.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.search.SearchViewModel$searchState$1", v = 2)
final class SearchViewModel$searchState$1 extends SuspendLambda implements Function6<List<? extends Anime>, Boolean, List<? extends Anime>, List<? extends SearchedAnime>, SearchRequest, Continuation<? super SearchUiState>, Object> {
    private int label;
    private /* synthetic */ Object L$0;
    private /* synthetic */ boolean Z$0;
    private /* synthetic */ Object L$1;
    private /* synthetic */ Object L$2;
    private /* synthetic */ SearchRequest L$3$5f790d9c;

    SearchViewModel$searchState$1(Continuation<? super SearchViewModel$searchState$1> continuation) {
        super(6, continuation);
    }

    private static Object invoke(List<Anime> list, boolean p2, List<Anime> list2, List<SearchedAnime> list3, SearchRequest p5, Continuation<? super SearchUiState> continuation) {
        SearchViewModel$searchState$1 searchViewModel$searchState$1 = new SearchViewModel$searchState$1(continuation);
        searchViewModel$searchState$1.L$0 = list;
        searchViewModel$searchState$1.Z$0 = p2;
        searchViewModel$searchState$1.L$1 = list2;
        searchViewModel$searchState$1.L$2 = list3;
        searchViewModel$searchState$1.L$3$5f790d9c = p5;
        return searchViewModel$searchState$1.invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        List results = (List) this.L$0;
        boolean loading = this.Z$0;
        List popular = (List) this.L$1;
        List history = (List) this.L$2;
        SearchRequest request = this.L$3$5f790d9c;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        return new SearchUiState(results, popular, history, request.getFilters(), loading);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4, Object p5, Object p6) {
        boolean zBooleanValue = ((Boolean) p2).booleanValue();
        SearchViewModel$searchState$1 searchViewModel$searchState$1 = new SearchViewModel$searchState$1((Continuation) p6);
        searchViewModel$searchState$1.L$0 = (List) p1;
        searchViewModel$searchState$1.Z$0 = zBooleanValue;
        searchViewModel$searchState$1.L$1 = (List) p3;
        searchViewModel$searchState$1.L$2 = (List) p4;
        searchViewModel$searchState$1.L$3$5f790d9c = (SearchRequest) p5;
        return searchViewModel$searchState$1.invokeSuspend(Unit.INSTANCE);
    }
}
