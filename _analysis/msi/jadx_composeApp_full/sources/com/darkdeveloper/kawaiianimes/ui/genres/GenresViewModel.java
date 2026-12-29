package com.darkdeveloper.kawaiianimes.ui.genres;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.Genre;
import com.darkdeveloper.kawaiianimes.domain.model.GenreKt;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.GetAnimesByGenreUseCase;
import com.darkdeveloper.kawaiianimes.ui.navigation.GenreResultsKey;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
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
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: GenresViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/genres/GenresViewModel.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014Ê\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0015"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/genres/GenresViewModel;", "Landroidx/lifecycle/ViewModel;", "route", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/GenreResultsKey;", "getAnimesByGenre", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetAnimesByGenreUseCase;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/navigation/GenreResultsKey;Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetAnimesByGenreUseCase;)V", "genreSlug", "", "getGenreSlug", "()Ljava/lang/String;", "genreName", "getGenreName", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/darkdeveloper/kawaiianimes/ui/genres/GenresUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nGenresViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenresViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/GenresViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,49:1\n296#2,2:50\n*S KotlinDebug\n*F\n+ 1 GenresViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/GenresViewModel\n*L\n28#1:50,2\n*E\n"})
public final class GenresViewModel extends ViewModel {
    private final GetAnimesByGenreUseCase getAnimesByGenre;
    private final String genreSlug;
    private final String genreName;
    private final MutableStateFlow<GenresUiState> _uiState;
    private final StateFlow<GenresUiState> uiState;

    @JvmField
    public static final int $stable = 8;

    /* JADX WARN: Code duplicated, block: B:14:0x0068  */
    public GenresViewModel(GenreResultsKey route, GetAnimesByGenreUseCase getAnimesByGenre) {
        Object obj;
        String name;
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(getAnimesByGenre, "getAnimesByGenre");
        this.getAnimesByGenre = getAnimesByGenre;
        this.genreSlug = route.getGenreSlug();
        Iterable $this$firstOrNull$iv = GenreKt.getGeneros();
        Iterator it = $this$firstOrNull$iv.iterator();
        while (true) {
            if (it.hasNext()) {
                Object element$iv = it.next();
                if (Intrinsics.areEqual(((Genre) element$iv).getSlug(), this.genreSlug)) {
                    obj = element$iv;
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        Genre genre = (Genre) obj;
        if (genre != null) {
            name = genre.getName();
            name = name == null ? "Género" : name;
        }
        this.genreName = name;
        this._uiState = StateFlowKt.MutableStateFlow(new GenresUiState(null, false, 3));
        this.uiState = FlowKt.asStateFlow(this._uiState);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    public final String getGenreSlug() {
        return this.genreSlug;
    }

    public final String getGenreName() {
        return this.genreName;
    }

    public final StateFlow<GenresUiState> getUiState() {
        return this.uiState;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.genres.GenresViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: GenresViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/genres/GenresViewModel$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "GenresViewModel.kt", l = {36}, nl = {41}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.genres.GenresViewModel$1", v = 2)
    @SourceDebugExtension({"SMAP\nGenresViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenresViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/GenresViewModel$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,49:1\n230#2,5:50\n*S KotlinDebug\n*F\n+ 1 GenresViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/GenresViewModel$1\n*L\n35#1:50,5\n*E\n"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return GenresViewModel.this.new AnonymousClass1(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object prevValue$iv;
            Object nextValue$iv;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    MutableStateFlow $this$update$iv = GenresViewModel.this._uiState;
                    do {
                        prevValue$iv = $this$update$iv.getValue();
                        nextValue$iv = GenresUiState.copy(((GenresUiState) prevValue$iv).animes, true);
                    } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                    this.label = 1;
                    if (FlowKt.collectLatest(GenresViewModel.this.getAnimesByGenre.invoke(GenresViewModel.this.getGenreSlug()), new AnonymousClass2(GenresViewModel.this, null), (Continuation) this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.genres.GenresViewModel$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: GenresViewModel.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/genres/GenresViewModel$1$2.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "animes", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;"})
        @DebugMetadata(f = "GenresViewModel.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.genres.GenresViewModel$1$2", v = 2)
        @SourceDebugExtension({"SMAP\nGenresViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenresViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/GenresViewModel$1$2\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,49:1\n230#2,5:50\n*S KotlinDebug\n*F\n+ 1 GenresViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/GenresViewModel$1$2\n*L\n37#1:50,5\n*E\n"})
        static final class AnonymousClass2 extends SuspendLambda implements Function2<List<? extends Anime>, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ GenresViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(GenresViewModel $receiver, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = $receiver;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                Continuation<Unit> anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
                anonymousClass2.L$0 = value;
                return anonymousClass2;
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
                    nextValue$iv = GenresUiState.copy(animes, false);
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
