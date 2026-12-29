package com.darkdeveloper.kawaiianimes.ui.search;

import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.FilterOptions;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SearchViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/SearchViewModel$_results$3.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "filters", "Lcom/darkdeveloper/kawaiianimes/domain/model/FilterOptions;"})
@DebugMetadata(f = "SearchViewModel.kt", l = {81}, nl = {85}, i = {0}, s = {"L$0"}, n = {"filters"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.search.SearchViewModel$_results$3", v = 2)
final class SearchViewModel$_results$3 extends SuspendLambda implements Function2<FilterOptions, Continuation<? super List<? extends Anime>>, Object> {
    private int label;
    private /* synthetic */ Object L$0;
    private /* synthetic */ SearchViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SearchViewModel$_results$3(SearchViewModel $receiver, Continuation<? super SearchViewModel$_results$3> continuation) {
        super(2, continuation);
        this.this$0 = $receiver;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        Continuation<Unit> searchViewModel$_results$3 = new SearchViewModel$_results$3(this.this$0, continuation);
        searchViewModel$_results$3.L$0 = value;
        return searchViewModel$_results$3;
    }

    private Object invoke(FilterOptions p1, Continuation<? super List<Anime>> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        List listEmptyList;
        Object objInvoke;
        FilterOptions filters = (FilterOptions) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (!StringsKt.isBlank(filters.getQuery()) || filters.getHasActiveFilters()) {
                        this.this$0._loading.setValue(Boxing.boxBoolean(true));
                        this.L$0 = SpillingKt.nullOutSpilledVariable(filters);
                        this.label = 1;
                        objInvoke = this.this$0.searchWithFilters.invoke(filters, (Continuation) this);
                        if (objInvoke == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        this.this$0._loading.setValue(Boxing.boxBoolean(false));
                        return CollectionsKt.emptyList();
                    }
                case 1:
                    ResultKt.throwOnFailure($result);
                    objInvoke = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            listEmptyList = (List) objInvoke;
            this.this$0._loading.setValue(Boxing.boxBoolean(false));
        } catch (Exception unused) {
            listEmptyList = CollectionsKt.emptyList();
        } finally {
            this.this$0._loading.setValue(Boxing.boxBoolean(false));
        }
        return listEmptyList;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((FilterOptions) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
