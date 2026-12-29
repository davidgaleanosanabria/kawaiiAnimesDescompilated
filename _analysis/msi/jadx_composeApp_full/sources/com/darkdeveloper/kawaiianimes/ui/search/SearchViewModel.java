package com.darkdeveloper.kawaiianimes.ui.search;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.FilterOptions;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.GetPopularAnimesUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.SearchWithFiltersUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.AddToSearchHistoryUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.ClearSearchHistoryUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.ObserveSearchHistoryUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.user.RemoveFromSearchHistoryUseCase;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: SearchViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/SearchViewModel.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010$\u001a\u00020%H\u0014J\u000e\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u001cJ\u0006\u0010(\u001a\u00020%J\u000e\u0010)\u001a\u00020%2\u0006\u0010*\u001a\u00020+J\u0006\u0010,\u001a\u00020%J\u000e\u0010-\u001a\u00020%2\u0006\u0010.\u001a\u00020/J\u000e\u00100\u001a\u00020%2\u0006\u0010.\u001a\u00020/J\u0006\u00101\u001a\u00020%R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u001b\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u0013¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#Ê\u0001\f\b3\u0012\b\b4\u0012\u0004\b\u0003\u0010\u0000¨\u00062"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/search/SearchViewModel;", "Landroidx/lifecycle/ViewModel;", "searchWithFilters", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/SearchWithFiltersUseCase;", "getPopular", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetPopularAnimesUseCase;", "observeSearchHistory", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ObserveSearchHistoryUseCase;", "addToHistory", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/AddToSearchHistoryUseCase;", "removeFromHistory", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/RemoveFromSearchHistoryUseCase;", "clearHistory", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ClearSearchHistoryUseCase;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/SearchWithFiltersUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetPopularAnimesUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ObserveSearchHistoryUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/AddToSearchHistoryUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/RemoveFromSearchHistoryUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/user/ClearSearchHistoryUseCase;)V", "log", "Lco/touchlab/kermit/Logger;", "populars", "Lkotlinx/coroutines/flow/StateFlow;", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "_loading", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "_searchRequests", "Lcom/darkdeveloper/kawaiianimes/ui/search/SearchRequest;", "currentQuery", "", "getCurrentQuery", "()Ljava/lang/String;", "_results", "searchState", "Lcom/darkdeveloper/kawaiianimes/ui/search/SearchUiState;", "getSearchState", "()Lkotlinx/coroutines/flow/StateFlow;", "onCleared", "", "onQueryChange", "newQuery", "clearQuery", "updateFilters", "newFilters", "Lcom/darkdeveloper/kawaiianimes/domain/model/FilterOptions;", "clearFilters", "saveToHistory", "animeId", "", "removeFromSearchHistory", "clearSearchHistory", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nSearchViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/search/SearchViewModel\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 Logger.kt\nco/touchlab/kermit/Logger\n+ 6 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 7 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,190:1\n49#2:191\n51#2:195\n45#3:192\n49#3:194\n105#4:193\n102#5,2:196\n104#5:207\n102#5,2:208\n104#5:219\n31#6,9:198\n31#6,9:210\n230#7,5:220\n230#7,5:225\n230#7,5:230\n*S KotlinDebug\n*F\n+ 1 SearchViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/search/SearchViewModel\n*L\n71#1:191\n71#1:195\n71#1:192\n71#1:194\n71#1:193\n116#1:196,2\n116#1:207\n121#1:208,2\n121#1:219\n116#1:198,9\n121#1:210,9\n128#1:220,5\n135#1:225,5\n142#1:230,5\n*E\n"})
public final class SearchViewModel extends ViewModel {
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

    public SearchViewModel(SearchWithFiltersUseCase searchWithFilters, GetPopularAnimesUseCase getPopular, ObserveSearchHistoryUseCase observeSearchHistory, AddToSearchHistoryUseCase addToHistory, RemoveFromSearchHistoryUseCase removeFromHistory, ClearSearchHistoryUseCase clearHistory) {
        Intrinsics.checkNotNullParameter(searchWithFilters, "searchWithFilters");
        Intrinsics.checkNotNullParameter(getPopular, "getPopular");
        Intrinsics.checkNotNullParameter(observeSearchHistory, "observeSearchHistory");
        Intrinsics.checkNotNullParameter(addToHistory, "addToHistory");
        Intrinsics.checkNotNullParameter(removeFromHistory, "removeFromHistory");
        Intrinsics.checkNotNullParameter(clearHistory, "clearHistory");
        this.searchWithFilters = searchWithFilters;
        this.getPopular = getPopular;
        this.addToHistory = addToHistory;
        this.removeFromHistory = removeFromHistory;
        this.clearHistory = clearHistory;
        this.log = Logger.Companion.withTag("SearchVM");
        this.populars = FlowKt.stateIn(this.getPopular.invoke(20), ViewModelKt.getViewModelScope(this), SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 0L, 3, (Object) null), CollectionsKt.emptyList());
        this._loading = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this._searchRequests = StateFlowKt.MutableStateFlow(new SearchRequest(new FilterOptions(null, null, null, null, null, null, 63), 0L));
        Flow $this$unsafeTransform$iv$iv = FlowKt.debounce(this._searchRequests, SearchViewModel::_results$lambda$0);
        this._results = FlowKt.stateIn(FlowKt.mapLatest(FlowKt.distinctUntilChanged(new SearchViewModel$special$$inlined$map$1($this$unsafeTransform$iv$iv)), new SearchViewModel$_results$3(this, null)), ViewModelKt.getViewModelScope(this), SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 5000L, 0L, 2, (Object) null), CollectionsKt.emptyList());
        this.searchState = FlowKt.stateIn(FlowKt.combine(this._results, this._loading, this.populars, observeSearchHistory.repository.observeSearchHistory(30), this._searchRequests, new SearchViewModel$searchState$1(null)), ViewModelKt.getViewModelScope(this), SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 5000L, 0L, 2, (Object) null), new SearchUiState(null, null, null, null, false, 31));
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info);
    }

    private String getCurrentQuery() {
        return ((SearchRequest) this._searchRequests.getValue()).getFilters().getQuery();
    }

    private static final long _results$lambda$0(SearchRequest it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getDebounceMillis();
    }

    public final StateFlow<SearchUiState> getSearchState() {
        return this.searchState;
    }

    protected final void onCleared() {
        super.onCleared();
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info);
    }

    public final void onQueryChange(String newQuery) {
        Object prevValue$iv;
        Object nextValue$iv;
        Intrinsics.checkNotNullParameter(newQuery, "newQuery");
        MutableStateFlow<SearchRequest> mutableStateFlow = this._searchRequests;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            SearchRequest current = (SearchRequest) prevValue$iv;
            nextValue$iv = new SearchRequest(FilterOptions.copy$default$22fbc995(current.getFilters(), newQuery, null, null, null, null, null, 62), 300L);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    public final void clearQuery() {
        Object prevValue$iv;
        Object nextValue$iv;
        MutableStateFlow<SearchRequest> mutableStateFlow = this._searchRequests;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            SearchRequest current = (SearchRequest) prevValue$iv;
            nextValue$iv = new SearchRequest(FilterOptions.copy$default$22fbc995(current.getFilters(), "", null, null, null, null, null, 62), 0L);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    public final void updateFilters(FilterOptions newFilters) {
        Object prevValue$iv;
        Object nextValue$iv;
        Intrinsics.checkNotNullParameter(newFilters, "newFilters");
        MutableStateFlow<SearchRequest> mutableStateFlow = this._searchRequests;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            SearchRequest current = (SearchRequest) prevValue$iv;
            nextValue$iv = new SearchRequest(FilterOptions.copy$default$22fbc995(newFilters, current.getFilters().getQuery(), null, null, null, null, null, 62), 0L);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    public final void clearFilters() {
        updateFilters(new FilterOptions(null, null, null, null, null, null, 63));
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.search.SearchViewModel$saveToHistory$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SearchViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/SearchViewModel$saveToHistory$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "SearchViewModel.kt", l = {154}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.search.SearchViewModel$saveToHistory$1", v = 2)
    static final class C04551 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ int $animeId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04551(int $animeId, Continuation<? super C04551> continuation) {
            super(2, continuation);
            this.$animeId = $animeId;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return SearchViewModel.this.new C04551(this.$animeId, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (SearchViewModel.this.addToHistory.invoke(this.$animeId, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void saveToHistory(int animeId) {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04551(animeId, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.search.SearchViewModel$removeFromSearchHistory$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SearchViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/SearchViewModel$removeFromSearchHistory$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "SearchViewModel.kt", l = {159}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.search.SearchViewModel$removeFromSearchHistory$1", v = 2)
    static final class C04541 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ int $animeId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04541(int $animeId, Continuation<? super C04541> continuation) {
            super(2, continuation);
            this.$animeId = $animeId;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return SearchViewModel.this.new C04541(this.$animeId, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (SearchViewModel.this.removeFromHistory.invoke(this.$animeId, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void removeFromSearchHistory(int animeId) {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04541(animeId, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.search.SearchViewModel$clearSearchHistory$1, reason: invalid class name */
    /* JADX INFO: compiled from: SearchViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/SearchViewModel$clearSearchHistory$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "SearchViewModel.kt", l = {164}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.search.SearchViewModel$clearSearchHistory$1", v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return SearchViewModel.this.new AnonymousClass1(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (SearchViewModel.this.clearHistory.invoke((Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void clearSearchHistory() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }
}
