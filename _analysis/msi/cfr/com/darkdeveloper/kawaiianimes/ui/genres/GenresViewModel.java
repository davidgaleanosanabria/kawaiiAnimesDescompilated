/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  androidx.lifecycle.ViewModel
 *  androidx.lifecycle.ViewModelKt
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.flow.MutableStateFlow
 *  kotlinx.coroutines.flow.StateFlow
 *  kotlinx.coroutines.flow.StateFlowKt
 */
package com.darkdeveloper.kawaiianimes.ui.genres;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.Genre;
import com.darkdeveloper.kawaiianimes.domain.model.GenreKt;
import com.darkdeveloper.kawaiianimes.domain.usecase.anime.GetAnimesByGenreUseCase;
import com.darkdeveloper.kawaiianimes.ui.genres.GenresUiState;
import com.darkdeveloper.kawaiianimes.ui.navigation.GenreResultsKey;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014\u00ca\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u0015"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/genres/GenresViewModel;", "Landroidx/lifecycle/ViewModel;", "route", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/GenreResultsKey;", "getAnimesByGenre", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetAnimesByGenreUseCase;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/navigation/GenreResultsKey;Lcom/darkdeveloper/kawaiianimes/domain/usecase/anime/GetAnimesByGenreUseCase;)V", "genreSlug", "", "getGenreSlug", "()Ljava/lang/String;", "genreName", "getGenreName", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/darkdeveloper/kawaiianimes/ui/genres/GenresUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nGenresViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenresViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/GenresViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,49:1\n296#2,2:50\n*S KotlinDebug\n*F\n+ 1 GenresViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/GenresViewModel\n*L\n28#1:50,2\n*E\n"})
public final class GenresViewModel
extends ViewModel {
    private final GetAnimesByGenreUseCase getAnimesByGenre;
    private final String genreSlug;
    private final String genreName;
    private final MutableStateFlow<GenresUiState> _uiState;
    private final StateFlow<GenresUiState> uiState;
    @JvmField
    public static final int $stable = 8;

    /*
     * WARNING - void declaration
     */
    public GenresViewModel(GenreResultsKey route, GetAnimesByGenreUseCase getAnimesByGenre) {
        Object object;
        Object v0;
        block2: {
            Iterator iterator;
            Intrinsics.checkNotNullParameter((Object)route, (String)"route");
            Intrinsics.checkNotNullParameter((Object)getAnimesByGenre, (String)"getAnimesByGenre");
            this.getAnimesByGenre = getAnimesByGenre;
            this.genreSlug = ((GenreResultsKey)route).getGenreSlug();
            route = GenreKt.getGeneros();
            GenresViewModel genresViewModel = this;
            iterator = iterator.iterator();
            while (iterator.hasNext()) {
                void var2_2;
                Object element$iv = iterator.next();
                Genre genre = (Genre)element$iv;
                if (!Intrinsics.areEqual((Object)genre.getSlug(), (Object)this.genreSlug)) continue;
                v0 = var2_2;
                break block2;
            }
            v0 = null;
        }
        if ((object = (Genre)v0) == null || (object = ((Genre)object).getName()) == null) {
            object = "G\u00e9nero";
        }
        genresViewModel.genreName = object;
        this._uiState = StateFlowKt.MutableStateFlow((Object)new GenresUiState(null, false, 3));
        this.uiState = FlowKt.asStateFlow(this._uiState);
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            private int label;
            private /* synthetic */ GenresViewModel this$0;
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
                        GenresUiState genresUiState;
                        void var2_3;
                        ResultKt.throwOnFailure((Object)$result);
                        MutableStateFlow $this$update$iv = this.this$0._uiState;
                        do {
                            Object prevValue$iv = $this$update$iv.getValue();
                            genresUiState = (GenresUiState)prevValue$iv;
                            GenresUiState nextValue$iv = GenresUiState.copy$default$29de24e5(genresUiState, null, true, 1);
                        } while (!$this$update$iv.compareAndSet((Object)var2_3, (Object)genresUiState));
                        this.label = 1;
                        if (FlowKt.collectLatest(this.this$0.getAnimesByGenre.invoke(this.this$0.getGenreSlug()), (Function2)((Function2)new Function2<List<? extends Anime>, Continuation<? super Unit>, Object>(this.this$0, null){
                            private int label;
                            private /* synthetic */ Object L$0;
                            private /* synthetic */ GenresViewModel this$0;
                            {
                                void var2_2;
                                void var1_1;
                                this.this$0 = var1_1;
                                super(2, (Continuation)var2_2);
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Object invokeSuspend(Object $result) {
                                void animes;
                                GenresUiState nextValue$iv;
                                void var3_3;
                                List list = (List)this.L$0;
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                ResultKt.throwOnFailure((Object)$result);
                                MutableStateFlow $this$update$iv = this.this$0._uiState;
                                do {
                                    Object prevValue$iv = $this$update$iv.getValue();
                                    GenresUiState cfr_ignored_0 = (GenresUiState)prevValue$iv;
                                } while (!$this$update$iv.compareAndSet((Object)var3_3, (Object)(nextValue$iv = GenresUiState.copy((List<Anime>)animes, false))));
                                return Unit.INSTANCE;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                void var1_1;
                                2 var2_2;
                                var2_2 = new /* invalid duplicate definition of identical inner class */;
                                v0.L$0 = var1_1;
                                return (Continuation)var2_2;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private Object invoke(List<Anime> p1, Continuation<? super Unit> p2) {
                                void var2_2;
                                void var1_1;
                                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (Continuation)((Continuation)this)) != object) return Unit.INSTANCE;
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

    public final String getGenreSlug() {
        return this.genreSlug;
    }

    public final String getGenreName() {
        return this.genreName;
    }

    public final StateFlow<GenresUiState> getUiState() {
        return this.uiState;
    }
}

