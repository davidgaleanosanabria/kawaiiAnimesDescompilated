package com.darkdeveloper.kawaiianimes.ui.anime;

import androidx.compose.runtime.State;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.EpisodeSelection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnimeDetailScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailScreenKt$AnimeDetailScreen$9$1$6$6$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class AnimeDetailScreenKt$AnimeDetailScreen$9$1$6$6$1 extends FunctionReferenceImpl implements Function0<Unit> {
    private /* synthetic */ State<AnimeDetailUiState> $state$delegate;
    private /* synthetic */ EpisodeSelection $selection;
    private /* synthetic */ AnimeDetailViewModel $viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AnimeDetailScreenKt$AnimeDetailScreen$9$1$6$6$1(State<AnimeDetailUiState> state, EpisodeSelection $selection, AnimeDetailViewModel $viewModel) {
        super(0, Intrinsics.Kotlin.class, "markSelectedViewed", "AnimeDetailScreen$markSelectedViewed(Landroidx/compose/runtime/State;Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSelection;Lcom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel;)V", 0);
        this.$state$delegate = state;
        this.$selection = $selection;
        this.$viewModel = $viewModel;
    }

    private void invoke() {
        AnimeDetailScreenKt.AnimeDetailScreen$markSelectedViewed(this.$state$delegate, this.$selection, this.$viewModel);
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m749invoke() {
        AnimeDetailScreenKt.AnimeDetailScreen$markSelectedViewed(this.$state$delegate, this.$selection, this.$viewModel);
        return Unit.INSTANCE;
    }
}
