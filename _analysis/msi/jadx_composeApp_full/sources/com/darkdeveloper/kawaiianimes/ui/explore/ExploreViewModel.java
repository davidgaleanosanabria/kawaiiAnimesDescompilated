package com.darkdeveloper.kawaiianimes.ui.explore;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeWithCount;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.GetCastellanoAnimesUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.GetLatinoAnimesUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.GetMostViewedUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.GetMoviesUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.GetNewAnimesUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.GetPopularAnimesUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.GetRecentAnimesUseCase;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: ExploreViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/explore/ExploreViewModel.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010\u001f\u001a\u00020 H\u0014J\u000e\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020#R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000Ê\u0001\f\b%\u0012\b\b&\u0012\u0004\b\u0003\u0010\u0000¨\u0006$"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreViewModel;", "Landroidx/lifecycle/ViewModel;", "initialCategory", "", "getNew", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetNewAnimesUseCase;", "getMostViewed", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetMostViewedUseCase;", "getPopular", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetPopularAnimesUseCase;", "getMovies", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetMoviesUseCase;", "getLatino", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetLatinoAnimesUseCase;", "getCastellano", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetCastellanoAnimesUseCase;", "getRecent", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetRecentAnimesUseCase;", "<init>", "(Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetNewAnimesUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetMostViewedUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetPopularAnimesUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetMoviesUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetLatinoAnimesUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetCastellanoAnimesUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetRecentAnimesUseCase;)V", "log", "Lco/touchlab/kermit/Logger;", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "loadJob", "Lkotlinx/coroutines/Job;", "onCleared", "", "selectCategory", "category", "Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreCategory;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nExploreViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExploreViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/explore/ExploreViewModel\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,129:1\n102#2,2:130\n104#2:141\n102#2,2:142\n104#2:153\n31#3,9:132\n31#3,9:144\n230#4,5:154\n*S KotlinDebug\n*F\n+ 1 ExploreViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/explore/ExploreViewModel\n*L\n77#1:130,2\n77#1:141\n83#1:142,2\n83#1:153\n77#1:132,9\n83#1:144,9\n90#1:154,5\n*E\n"})
public final class ExploreViewModel extends ViewModel {
    private final GetNewAnimesUseCase getNew;
    private final GetMostViewedUseCase getMostViewed;
    private final GetPopularAnimesUseCase getPopular;
    private final GetMoviesUseCase getMovies;
    private final GetLatinoAnimesUseCase getLatino;
    private final GetCastellanoAnimesUseCase getCastellano;
    private final GetRecentAnimesUseCase getRecent;
    private final Logger log;
    private final MutableStateFlow<ExploreUiState> _uiState;
    private final StateFlow<ExploreUiState> uiState;
    private Job loadJob;

    @JvmField
    public static final int $stable = 8;

    public ExploreViewModel(String initialCategory, GetNewAnimesUseCase getNew, GetMostViewedUseCase getMostViewed, GetPopularAnimesUseCase getPopular, GetMoviesUseCase getMovies, GetLatinoAnimesUseCase getLatino, GetCastellanoAnimesUseCase getCastellano, GetRecentAnimesUseCase getRecent) {
        Intrinsics.checkNotNullParameter(initialCategory, "initialCategory");
        Intrinsics.checkNotNullParameter(getNew, "getNew");
        Intrinsics.checkNotNullParameter(getMostViewed, "getMostViewed");
        Intrinsics.checkNotNullParameter(getPopular, "getPopular");
        Intrinsics.checkNotNullParameter(getMovies, "getMovies");
        Intrinsics.checkNotNullParameter(getLatino, "getLatino");
        Intrinsics.checkNotNullParameter(getCastellano, "getCastellano");
        Intrinsics.checkNotNullParameter(getRecent, "getRecent");
        this.getNew = getNew;
        this.getMostViewed = getMostViewed;
        this.getPopular = getPopular;
        this.getMovies = getMovies;
        this.getLatino = getLatino;
        this.getCastellano = getCastellano;
        this.getRecent = getRecent;
        this.log = Logger.Companion.withTag("ExploreVM");
        this._uiState = StateFlowKt.MutableStateFlow(new ExploreUiState(null, null, null, false, 15));
        this.uiState = FlowKt.asStateFlow(this._uiState);
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
            String str = "✅ CREATED — category=" + initialCategory;
        }
        ExploreCategory.Companion companion = ExploreCategory.INSTANCE;
        selectCategory(ExploreCategory.Companion.fromId(initialCategory));
    }

    public final StateFlow<ExploreUiState> getUiState() {
        return this.uiState;
    }

    protected final void onCleared() {
        super.onCleared();
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info);
    }

    public final void selectCategory(ExploreCategory category) {
        Object prevValue$iv;
        Object nextValue$iv;
        Intrinsics.checkNotNullParameter(category, "category");
        if (category != ((ExploreUiState) this._uiState.getValue()).getSelectedCategory() || ((ExploreUiState) this._uiState.getValue()).isLoading()) {
            MutableStateFlow<ExploreUiState> mutableStateFlow = this._uiState;
            do {
                prevValue$iv = mutableStateFlow.getValue();
                nextValue$iv = ExploreUiState.copy$default$22968b98((ExploreUiState) prevValue$iv, category, null, null, true, 6);
            } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
            Job job = this.loadJob;
            if (job != null) {
                Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.loadJob = BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(category, this, null), 3, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.explore.ExploreViewModel$selectCategory$2, reason: invalid class name */
    /* JADX INFO: compiled from: ExploreViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/explore/ExploreViewModel$selectCategory$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "ExploreViewModel.kt", l = {95, 98, 110}, nl = {98, 102, 115}, i = {2}, s = {"L$0"}, n = {"flow"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.explore.ExploreViewModel$selectCategory$2", v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private Object L$0;
        private int label;
        private /* synthetic */ ExploreCategory $category;
        private /* synthetic */ ExploreViewModel this$0;

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.explore.ExploreViewModel$selectCategory$2$WhenMappings */
        /* JADX INFO: compiled from: ExploreViewModel.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/explore/ExploreViewModel$selectCategory$2$WhenMappings.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ExploreCategory.values().length];
                try {
                    iArr[ExploreCategory.EN_EMISION.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ExploreCategory.ANIMES.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ExploreCategory.MOST_VIEWED.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ExploreCategory.POPULARS.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[ExploreCategory.MOVIES.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[ExploreCategory.LATINOS.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[ExploreCategory.CASTELLANOS.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ExploreCategory $category, ExploreViewModel $receiver, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$category = $category;
            this.this$0 = $receiver;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return new AnonymousClass2(this.$category, this.this$0, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object $result) throws NoWhenBranchMatchedException {
            Flow<List<Anime>> flowInvoke;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    switch (WhenMappings.$EnumSwitchMapping$0[this.$category.ordinal()]) {
                        case 6:
                            this.label = 1;
                            if (FlowKt.collectLatest(this.this$0.getLatino.invoke(Integer.MAX_VALUE), new AnonymousClass1(this.this$0, null), (Continuation) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            break;
                        case 7:
                            this.label = 2;
                            if (FlowKt.collectLatest(this.this$0.getCastellano.invoke(Integer.MAX_VALUE), new C00272(this.this$0, null), (Continuation) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            break;
                        default:
                            switch (WhenMappings.$EnumSwitchMapping$0[this.$category.ordinal()]) {
                                case 1:
                                    flowInvoke = this.this$0.getNew.invoke(Integer.MAX_VALUE);
                                    break;
                                case 2:
                                    flowInvoke = this.this$0.getRecent.invoke(Integer.MAX_VALUE);
                                    break;
                                case 3:
                                    flowInvoke = this.this$0.getMostViewed.invoke(Integer.MAX_VALUE);
                                    break;
                                case 4:
                                    flowInvoke = this.this$0.getPopular.invoke(Integer.MAX_VALUE);
                                    break;
                                case 5:
                                    flowInvoke = this.this$0.getMovies.invoke(Integer.MAX_VALUE);
                                    break;
                                case 6:
                                case 7:
                                    flowInvoke = this.this$0.getNew.invoke(Integer.MAX_VALUE);
                                    break;
                                default:
                                    throw new NoWhenBranchMatchedException();
                            }
                            this.L$0 = SpillingKt.nullOutSpilledVariable(flowInvoke);
                            this.label = 3;
                            if (FlowKt.collectLatest(flowInvoke, new AnonymousClass3(this.this$0, null), (Continuation) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            break;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                case 2:
                    ResultKt.throwOnFailure($result);
                    break;
                case 3:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.explore.ExploreViewModel$selectCategory$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: ExploreViewModel.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/explore/ExploreViewModel$selectCategory$2$1.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "items", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeWithCount;"})
        @DebugMetadata(f = "ExploreViewModel.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.explore.ExploreViewModel$selectCategory$2$1", v = 2)
        @SourceDebugExtension({"SMAP\nExploreViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExploreViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/explore/ExploreViewModel$selectCategory$2$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,129:1\n230#2,5:130\n*S KotlinDebug\n*F\n+ 1 ExploreViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/explore/ExploreViewModel$selectCategory$2$1\n*L\n96#1:130,5\n*E\n"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<List<? extends AnimeWithCount>, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ ExploreViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(ExploreViewModel $receiver, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = $receiver;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                Continuation<Unit> anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = value;
                return anonymousClass1;
            }

            private Object invoke(List<AnimeWithCount> list, Continuation<? super Unit> continuation) {
                return create(list, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                Object prevValue$iv;
                Object nextValue$iv;
                List items = (List) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                ResultKt.throwOnFailure($result);
                MutableStateFlow $this$update$iv = this.this$0._uiState;
                do {
                    prevValue$iv = $this$update$iv.getValue();
                    ExploreUiState it = (ExploreUiState) prevValue$iv;
                    nextValue$iv = ExploreUiState.copy$default$22968b98(it, null, CollectionsKt.emptyList(), items, false, 1);
                } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                return Unit.INSTANCE;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                return create((List) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.explore.ExploreViewModel$selectCategory$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: ExploreViewModel.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/explore/ExploreViewModel$selectCategory$2$2.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "items", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeWithCount;"})
        @DebugMetadata(f = "ExploreViewModel.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.explore.ExploreViewModel$selectCategory$2$2", v = 2)
        @SourceDebugExtension({"SMAP\nExploreViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExploreViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/explore/ExploreViewModel$selectCategory$2$2\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,129:1\n230#2,5:130\n*S KotlinDebug\n*F\n+ 1 ExploreViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/explore/ExploreViewModel$selectCategory$2$2\n*L\n99#1:130,5\n*E\n"})
        static final class C00272 extends SuspendLambda implements Function2<List<? extends AnimeWithCount>, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ ExploreViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00272(ExploreViewModel $receiver, Continuation<? super C00272> continuation) {
                super(2, continuation);
                this.this$0 = $receiver;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                Continuation<Unit> c00272 = new C00272(this.this$0, continuation);
                c00272.L$0 = value;
                return c00272;
            }

            private Object invoke(List<AnimeWithCount> list, Continuation<? super Unit> continuation) {
                return create(list, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                Object prevValue$iv;
                Object nextValue$iv;
                List items = (List) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                ResultKt.throwOnFailure($result);
                MutableStateFlow $this$update$iv = this.this$0._uiState;
                do {
                    prevValue$iv = $this$update$iv.getValue();
                    ExploreUiState it = (ExploreUiState) prevValue$iv;
                    nextValue$iv = ExploreUiState.copy$default$22968b98(it, null, CollectionsKt.emptyList(), items, false, 1);
                } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                return Unit.INSTANCE;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                return create((List) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.explore.ExploreViewModel$selectCategory$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: ExploreViewModel.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/explore/ExploreViewModel$selectCategory$2$3.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "animes", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;"})
        @DebugMetadata(f = "ExploreViewModel.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.explore.ExploreViewModel$selectCategory$2$3", v = 2)
        @SourceDebugExtension({"SMAP\nExploreViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExploreViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/explore/ExploreViewModel$selectCategory$2$3\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,129:1\n230#2,5:130\n*S KotlinDebug\n*F\n+ 1 ExploreViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/explore/ExploreViewModel$selectCategory$2$3\n*L\n111#1:130,5\n*E\n"})
        static final class AnonymousClass3 extends SuspendLambda implements Function2<List<? extends Anime>, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ ExploreViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(ExploreViewModel $receiver, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.this$0 = $receiver;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                Continuation<Unit> anonymousClass3 = new AnonymousClass3(this.this$0, continuation);
                anonymousClass3.L$0 = value;
                return anonymousClass3;
            }

            private Object invoke(List<Anime> list, Continuation<? super Unit> continuation) {
                return create(list, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                Object prevValue$iv;
                Object nextValue$iv;
                List animes = (List) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                ResultKt.throwOnFailure($result);
                MutableStateFlow $this$update$iv = this.this$0._uiState;
                do {
                    prevValue$iv = $this$update$iv.getValue();
                    nextValue$iv = ExploreUiState.copy$default$22968b98((ExploreUiState) prevValue$iv, null, animes, CollectionsKt.emptyList(), false, 1);
                } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                return Unit.INSTANCE;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                return create((List) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }
}
