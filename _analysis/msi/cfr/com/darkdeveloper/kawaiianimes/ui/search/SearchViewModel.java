/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  androidx.lifecycle.ViewModel
 *  androidx.lifecycle.ViewModelKt
 *  co.touchlab.kermit.BaseLogger
 *  co.touchlab.kermit.Logger
 *  co.touchlab.kermit.Severity
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function6
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowCollector
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.flow.MutableStateFlow
 *  kotlinx.coroutines.flow.SharingStarted
 *  kotlinx.coroutines.flow.SharingStarted$Companion
 *  kotlinx.coroutines.flow.StateFlow
 *  kotlinx.coroutines.flow.StateFlowKt
 */
package com.darkdeveloper.kawaiianimes.ui.search;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.FilterOptions;
import com.darkdeveloper.kawaiianimes.domain.model.SearchedAnime;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.GetPopularAnimesUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.SearchWithFiltersUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.AddToSearchHistoryUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.ClearSearchHistoryUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.ObserveSearchHistoryUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.RemoveFromSearchHistoryUseCase;
import com.darkdeveloper.kawaiianimes.ui.search.SearchRequest;
import com.darkdeveloper.kawaiianimes.ui.search.SearchUiState;
import com.darkdeveloper.kawaiianimes.ui.search.SearchViewModel;
import com.darkdeveloper.kawaiianimes.ui.search.SearchViewModel$special$;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u00a2\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010$\u001a\u00020%H\u0014J\u000e\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u001cJ\u0006\u0010(\u001a\u00020%J\u000e\u0010)\u001a\u00020%2\u0006\u0010*\u001a\u00020+J\u0006\u0010,\u001a\u00020%J\u000e\u0010-\u001a\u00020%2\u0006\u0010.\u001a\u00020/J\u000e\u00100\u001a\u00020%2\u0006\u0010.\u001a\u00020/J\u0006\u00101\u001a\u00020%R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u001b\u001a\u00020\u001c8F\u00a2\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010#\u00ca\u0001\f\b3\u0012\b\b4\u0012\u0004\b\u0003\u0010\u0000\u00a8\u00062"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/search/SearchViewModel;", "Landroidx/lifecycle/ViewModel;", "searchWithFilters", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/SearchWithFiltersUseCase;", "getPopular", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetPopularAnimesUseCase;", "observeSearchHistory", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ObserveSearchHistoryUseCase;", "addToHistory", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/AddToSearchHistoryUseCase;", "removeFromHistory", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/RemoveFromSearchHistoryUseCase;", "clearHistory", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ClearSearchHistoryUseCase;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/SearchWithFiltersUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetPopularAnimesUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ObserveSearchHistoryUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/AddToSearchHistoryUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/RemoveFromSearchHistoryUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ClearSearchHistoryUseCase;)V", "log", "Lco/touchlab/kermit/Logger;", "populars", "Lkotlinx/coroutines/flow/StateFlow;", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "_loading", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "_searchRequests", "Lcom/darkdeveloper/kawaiianimes/ui/search/SearchRequest;", "currentQuery", "", "getCurrentQuery", "()Ljava/lang/String;", "_results", "searchState", "Lcom/darkdeveloper/kawaiianimes/ui/search/SearchUiState;", "getSearchState", "()Lkotlinx/coroutines/flow/StateFlow;", "onCleared", "", "onQueryChange", "newQuery", "clearQuery", "updateFilters", "newFilters", "Lcom/darkdeveloper/kawaiianimes/domain/model/FilterOptions;", "clearFilters", "saveToHistory", "animeId", "", "removeFromSearchHistory", "clearSearchHistory", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nSearchViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/search/SearchViewModel\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 Logger.kt\nco/touchlab/kermit/Logger\n+ 6 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 7 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,190:1\n49#2:191\n51#2:195\n45#3:192\n49#3:194\n105#4:193\n102#5,2:196\n104#5:207\n102#5,2:208\n104#5:219\n31#6,9:198\n31#6,9:210\n230#7,5:220\n230#7,5:225\n230#7,5:230\n*S KotlinDebug\n*F\n+ 1 SearchViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/search/SearchViewModel\n*L\n71#1:191\n71#1:195\n71#1:192\n71#1:194\n71#1:193\n116#1:196,2\n116#1:207\n121#1:208,2\n121#1:219\n116#1:198,9\n121#1:210,9\n128#1:220,5\n135#1:225,5\n142#1:230,5\n*E\n"})
public final class SearchViewModel
extends ViewModel {
    private final SearchWithFiltersUseCase searchWithFilters;
    private final GetPopularAnimesUseCase getPopular;
    private final AddToSearchHistoryUseCase addToHistory;
    private final RemoveFromSearchHistoryUseCase removeFromHistory;
    private final ClearSearchHistoryUseCase clearHistory;
    private final Logger log;
    private final StateFlow<List<Anime>> populars;
    private final MutableStateFlow<Boolean> _loading;
    private final MutableStateFlow<SearchRequest> _searchRequests;
    private final StateFlow<List<Anime>> _results;
    private final StateFlow<SearchUiState> searchState;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public SearchViewModel(SearchWithFiltersUseCase searchWithFilters2, GetPopularAnimesUseCase getPopular, ObserveSearchHistoryUseCase observeSearchHistory, AddToSearchHistoryUseCase addToHistory, RemoveFromSearchHistoryUseCase removeFromHistory, ClearSearchHistoryUseCase clearHistory) {
        void var2_2;
        void var1_1;
        void var3_3;
        Intrinsics.checkNotNullParameter((Object)searchWithFilters2, (String)"searchWithFilters");
        Intrinsics.checkNotNullParameter((Object)getPopular, (String)"getPopular");
        Intrinsics.checkNotNullParameter((Object)observeSearchHistory, (String)"observeSearchHistory");
        Intrinsics.checkNotNullParameter((Object)addToHistory, (String)"addToHistory");
        Intrinsics.checkNotNullParameter((Object)removeFromHistory, (String)"removeFromHistory");
        Intrinsics.checkNotNullParameter((Object)clearHistory, (String)"clearHistory");
        this.searchWithFilters = searchWithFilters2;
        this.getPopular = getPopular;
        this.addToHistory = addToHistory;
        this.removeFromHistory = removeFromHistory;
        this.clearHistory = clearHistory;
        this.log = Logger.Companion.withTag("SearchVM");
        this.populars = FlowKt.stateIn(this.getPopular.invoke(20), (CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), (SharingStarted)SharingStarted.Companion.WhileSubscribed$default((SharingStarted.Companion)SharingStarted.Companion, (long)0L, (long)0L, (int)3, null), (Object)CollectionsKt.emptyList());
        this._loading = StateFlowKt.MutableStateFlow((Object)Boolean.FALSE);
        this._searchRequests = StateFlowKt.MutableStateFlow((Object)new SearchRequest(new FilterOptions(null, null, null, null, null, null, 63), 0L));
        Flow $this$unsafeTransform$iv$iv = FlowKt.debounce((Flow)((Flow)this._searchRequests), SearchViewModel::_results$lambda$0);
        this._results = FlowKt.stateIn((Flow)FlowKt.mapLatest((Flow)FlowKt.distinctUntilChanged((Flow)((Flow)new Flow<FilterOptions>($this$unsafeTransform$iv$iv){
            private /* synthetic */ Flow $this_unsafeTransform$inlined;
            {
                this.$this_unsafeTransform$inlined = flow;
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object collect(FlowCollector collector, Continuation $completion) {
                if (!($completion instanceof special$$inlined$map$1$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        private /* synthetic */ special$$inlined$map$1 this$0;
                        Object L$0;
                        Object L$1;
                        Object L$2;
                        {
                            void var2_2;
                            void var1_1;
                            this.this$0 = var1_1;
                            super((Continuation)var2_2);
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Object invokeSuspend(Object $result) {
                            void var1_1;
                            this.result = var1_1;
                            this.label |= Integer.MIN_VALUE;
                            return this.this$0.collect(null, (Continuation)this);
                        }
                    };
                }
                $result /* !! */  = $continuation.result;
                var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch ($continuation.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result /* !! */ );
                        $result /* !! */  = $continuation;
                        $this$unsafeTransform_u24lambda_u240 = collector;
                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)$this$unsafeTransform_u24lambda_u240);
                        $continuation.label = 1;
                        if (this.$this_unsafeTransform$inlined.collect(new FlowCollector($this$unsafeTransform_u24lambda_u240){
                            private /* synthetic */ FlowCollector $this_unsafeFlow;
                            {
                                void var1_1;
                                this.$this_unsafeFlow = var1_1;
                            }

                            /*
                             * Unable to fully structure code
                             * Could not resolve type clashes
                             */
                            public final Object emit(Object value, Continuation $completion) {
                                if (!($completion instanceof special$$inlined$map$1$2$1)) ** GOTO lbl-1000
                                var3_3 = $completion;
                                if ((var3_3.label & -2147483648) != 0) {
                                    var3_3.label -= -2147483648;
                                } else lbl-1000:
                                // 2 sources

                                {
                                    $continuation = new ContinuationImpl(this, $completion){
                                        Object L$0;
                                        /* synthetic */ Object result;
                                        int label;
                                        Object L$1;
                                        Object L$2;
                                        Object L$3;
                                        private Object L$4;
                                        private int I$0;
                                        private /* synthetic */ special$$inlined$map$1$2 this$0;
                                        {
                                            void var2_2;
                                            void var1_1;
                                            this.this$0 = var1_1;
                                            super((Continuation)var2_2);
                                        }

                                        /*
                                         * WARNING - void declaration
                                         */
                                        public final Object invokeSuspend(Object $result) {
                                            void var1_1;
                                            this.result = var1_1;
                                            this.label |= Integer.MIN_VALUE;
                                            return this.this$0.emit(null, (Continuation)this);
                                        }
                                    };
                                }
                                $result /* !! */  = $continuation.result;
                                var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch ($continuation.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)$result /* !! */ );
                                        $result /* !! */  = $continuation;
                                        var5_5 = value;
                                        var7_7 = $this$map_u24lambda_u240 = this.$this_unsafeFlow;
                                        (Continuation)$continuation;
                                        var8_8 = (SearchRequest)value;
                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                        $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u240);
                                        $continuation.label = 1;
                                        if (var7_7.emit((Object)var8_8.getFilters(), (Continuation)$continuation) == var4_4) {
                                            return var4_4;
                                        }
                                        ** GOTO lbl36
                                    }
                                    case 1: {
                                        (FlowCollector)$continuation.L$3;
                                        $continuation.L$2;
                                        $continuation.L$1;
                                        var3_3.L$0;
                                        ResultKt.throwOnFailure((Object)var2_2);
lbl36:
                                        // 2 sources

                                        return Unit.INSTANCE;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        }, (Continuation)$continuation) == var4_4) {
                            return var4_4;
                        }
                        ** GOTO lbl29
                    }
                    case 1: {
                        (FlowCollector)$continuation.L$2;
                        $continuation.L$1;
                        (FlowCollector)var3_3.L$0;
                        ResultKt.throwOnFailure((Object)var2_2);
lbl29:
                        // 2 sources

                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        })), (Function2)((Function2)new Function2<FilterOptions, Continuation<? super List<? extends Anime>>, Object>(this, null){
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ SearchViewModel this$0;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                super(2, (Continuation)var2_2);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var2_3 = (FilterOptions)this.L$0;
                var3_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        if (StringsKt.isBlank((CharSequence)filters.getQuery()) && !filters.getHasActiveFilters()) {
                            SearchViewModel.access$get_loading$p(this.this$0).setValue((Object)Boxing.boxBoolean((boolean)false));
                            return CollectionsKt.emptyList();
                        }
                        SearchViewModel.access$get_loading$p(this.this$0).setValue((Object)Boxing.boxBoolean((boolean)true));
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)var2_3);
                        this.label = 1;
                        v0 = SearchViewModel.access$getSearchWithFilters$p(this.this$0).invoke((FilterOptions)filters, (Continuation<? super List<Anime>>)((Continuation)this));
                        ** if (v0 != var3_4) goto lbl16
lbl15:
                        // 1 sources

                        return var3_4;
lbl16:
                        // 1 sources

                        ** GOTO lbl21
                    }
                    case 1: {
                        try {
                            ResultKt.throwOnFailure((Object)$result);
                            v0 = var1_1;
lbl21:
                            // 2 sources

                            var1_1 = (List)v0;
                        }
                        catch (Exception v1) {
                            var1_1 = CollectionsKt.emptyList();
                            ** GOTO lbl33
                        }
                        SearchViewModel.access$get_loading$p(this.this$0).setValue((Object)Boxing.boxBoolean((boolean)false));
                        ** GOTO lbl33
                    }
                    {
                        finally {
                            SearchViewModel.access$get_loading$p(this.this$0).setValue((Object)Boxing.boxBoolean((boolean)false));
                        }
                    }
lbl33:
                    // 2 sources

                    return var1_1;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var1_1;
                _results.3 var2_2;
                var2_2 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0 = var1_1;
                return (Continuation)var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(FilterOptions p1, Continuation<? super List<Anime>> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        })), (CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), (SharingStarted)SharingStarted.Companion.WhileSubscribed$default((SharingStarted.Companion)SharingStarted.Companion, (long)5000L, (long)0L, (int)2, null), (Object)CollectionsKt.emptyList());
        this.searchState = FlowKt.stateIn((Flow)FlowKt.combine((Flow)((Flow)this._results), (Flow)((Flow)this._loading), (Flow)((Flow)this.populars), (Flow)ObserveSearchHistoryUseCase.invoke$default$417347ef((ObserveSearchHistoryUseCase)var3_3, 0, 1), (Flow)((Flow)this._searchRequests), (Function6)((Function6)new Function6<List<? extends Anime>, Boolean, List<? extends Anime>, List<? extends SearchedAnime>, SearchRequest, Continuation<? super SearchUiState>, Object>(null){
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ boolean Z$0;
            private /* synthetic */ Object L$1;
            private /* synthetic */ Object L$2;
            private /* synthetic */ SearchRequest L$3$5f790d9c;
            {
                void var1_1;
            }

            /*
             * WARNING - void declaration
             */
            public final Object invokeSuspend(Object $result) {
                void request2;
                void history;
                void popular;
                void var1_1;
                List list = (List)this.L$0;
                boolean bl = this.Z$0;
                List list2 = (List)this.L$1;
                List list3 = (List)this.L$2;
                SearchRequest searchRequest = this.L$3$5f790d9c;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)var1_1);
                return new SearchUiState(list, (List<Anime>)popular, (List<SearchedAnime>)history, request2.getFilters(), bl);
            }

            /*
             * WARNING - void declaration
             */
            private static Object invoke(List<Anime> p1, boolean p2, List<Anime> p3, List<SearchedAnime> p4, SearchRequest p5, Continuation<? super SearchUiState> p6) {
                void var3_3;
                void var2_2;
                void var1_1;
                List<Anime> list;
                var var5_5 = new /* invalid duplicate definition of identical inner class */;
                new /* invalid duplicate definition of identical inner class */.L$0 = list;
                var5_5.Z$0 = var1_1;
                var5_5.L$1 = var2_2;
                var5_5.L$2 = var3_3;
                var5_5.L$3$5f790d9c = p5;
                return var5_5.invokeSuspend(Unit.INSTANCE);
            }
        })), (CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), (SharingStarted)SharingStarted.Companion.WhileSubscribed$default((SharingStarted.Companion)SharingStarted.Companion, (long)5000L, (long)0L, (int)2, null), (Object)new SearchUiState(null, null, null, null, false, 31));
        Logger $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Info;
        var1_1.getConfig().getMinSeverity().compareTo((Enum)var2_2);
    }

    private String getCurrentQuery() {
        return ((SearchRequest)this._searchRequests.getValue()).getFilters().getQuery();
    }

    public final StateFlow<SearchUiState> getSearchState() {
        return this.searchState;
    }

    /*
     * WARNING - void declaration
     */
    protected final void onCleared() {
        void var2_2;
        void var1_1;
        super.onCleared();
        Logger $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Info;
        var1_1.getConfig().getMinSeverity().compareTo((Enum)var2_2);
    }

    /*
     * WARNING - void declaration
     */
    public final void onQueryChange(String newQuery) {
        Object prevValue$iv;
        SearchRequest current;
        SearchRequest nextValue$iv;
        void var3_3;
        Intrinsics.checkNotNullParameter((Object)newQuery, (String)"newQuery");
        MutableStateFlow<SearchRequest> $this$update$iv = this._searchRequests;
        while (!$this$update$iv.compareAndSet((Object)var3_3, (Object)(nextValue$iv = new SearchRequest(FilterOptions.copy$default$22fbc995((current = (SearchRequest)(prevValue$iv = $this$update$iv.getValue())).getFilters(), newQuery, null, null, null, null, null, 62), 300L)))) {
        }
    }

    /*
     * WARNING - void declaration
     */
    public final void clearQuery() {
        void var3_3;
        void var2_2;
        MutableStateFlow<SearchRequest> $this$update$iv = this._searchRequests;
        do {
            Object prevValue$iv = $this$update$iv.getValue();
            SearchRequest current = (SearchRequest)prevValue$iv;
            SearchRequest nextValue$iv = new SearchRequest(FilterOptions.copy$default$22fbc995(current.getFilters(), "", null, null, null, null, null, 62), 0L);
        } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)var3_3));
    }

    /*
     * WARNING - void declaration
     */
    public final void updateFilters(FilterOptions newFilters) {
        Object prevValue$iv;
        SearchRequest current;
        SearchRequest nextValue$iv;
        void var3_3;
        Intrinsics.checkNotNullParameter((Object)newFilters, (String)"newFilters");
        MutableStateFlow<SearchRequest> $this$update$iv = this._searchRequests;
        while (!$this$update$iv.compareAndSet((Object)var3_3, (Object)(nextValue$iv = new SearchRequest(FilterOptions.copy$default$22fbc995(newFilters, (current = (SearchRequest)(prevValue$iv = $this$update$iv.getValue())).getFilters().getQuery(), null, null, null, null, null, 62), 0L)))) {
        }
    }

    public final void clearFilters() {
        this.updateFilters(new FilterOptions(null, null, null, null, null, null, 63));
    }

    /*
     * WARNING - void declaration
     */
    public final void saveToHistory(int animeId) {
        void var1_1;
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (int)var1_1, null){
            private int label;
            private /* synthetic */ SearchViewModel this$0;
            private /* synthetic */ int $animeId;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$animeId = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        if (SearchViewModel.access$getAddToHistory$p(this.this$0).invoke(this.$animeId, (Continuation<? super Unit>)((Continuation)this)) != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        ResultKt.throwOnFailure((Object)var1_1);
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    /*
     * WARNING - void declaration
     */
    public final void removeFromSearchHistory(int animeId) {
        void var1_1;
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (int)var1_1, null){
            private int label;
            private /* synthetic */ SearchViewModel this$0;
            private /* synthetic */ int $animeId;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$animeId = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        if (SearchViewModel.access$getRemoveFromHistory$p(this.this$0).invoke(this.$animeId, (Continuation<? super Unit>)((Continuation)this)) != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        ResultKt.throwOnFailure((Object)var1_1);
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    public final void clearSearchHistory() {
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            private int label;
            private /* synthetic */ SearchViewModel this$0;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                super(2, (Continuation)var2_2);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        if (SearchViewModel.access$getClearHistory$p(this.this$0).invoke((Continuation<? super Unit>)((Continuation)this)) != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        ResultKt.throwOnFailure((Object)var1_1);
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    private static final long _results$lambda$0(SearchRequest it) {
        SearchRequest searchRequest;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return searchRequest.getDebounceMillis();
    }

    public static final /* synthetic */ AddToSearchHistoryUseCase access$getAddToHistory$p(SearchViewModel $this) {
        return $this.addToHistory;
    }

    public static final /* synthetic */ RemoveFromSearchHistoryUseCase access$getRemoveFromHistory$p(SearchViewModel $this) {
        return $this.removeFromHistory;
    }

    public static final /* synthetic */ ClearSearchHistoryUseCase access$getClearHistory$p(SearchViewModel $this) {
        return $this.clearHistory;
    }

    public static final /* synthetic */ MutableStateFlow access$get_loading$p(SearchViewModel $this) {
        return $this._loading;
    }

    public static final /* synthetic */ SearchWithFiltersUseCase access$getSearchWithFilters$p(SearchViewModel $this) {
        return $this.searchWithFilters;
    }
}

