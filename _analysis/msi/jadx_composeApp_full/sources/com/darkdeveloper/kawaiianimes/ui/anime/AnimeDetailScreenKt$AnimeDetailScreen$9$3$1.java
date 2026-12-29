package com.darkdeveloper.kawaiianimes.ui.anime;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.DownloadSource;
import com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesViewModel;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnimeDetailScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailScreenKt$AnimeDetailScreen$9$3$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class AnimeDetailScreenKt$AnimeDetailScreen$9$3$1 extends FunctionReferenceImpl implements Function1<AnimeLanguage, Unit> {
    private /* synthetic */ EpisodesViewModel $episodesViewModel;
    private /* synthetic */ MutableState<DownloadSource> $downloadSource$delegate;
    private /* synthetic */ State<AnimeDetailUiState> $state$delegate;
    private /* synthetic */ State<EpisodesViewModel.EpisodesUiState> $episodesState$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AnimeDetailScreenKt$AnimeDetailScreen$9$3$1(EpisodesViewModel $episodesViewModel, MutableState<DownloadSource> mutableState, State<AnimeDetailUiState> state, State<EpisodesViewModel.EpisodesUiState> state2) {
        super(1, Intrinsics.Kotlin.class, "chooseDownloadLanguage", "AnimeDetailScreen$chooseDownloadLanguage(Lcom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/State;Landroidx/compose/runtime/State;Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;)V", 0);
        this.$episodesViewModel = $episodesViewModel;
        this.$downloadSource$delegate = mutableState;
        this.$state$delegate = state;
        this.$episodesState$delegate = state2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private void invoke(AnimeLanguage p0) throws NoWhenBranchMatchedException, IOException {
        Intrinsics.checkNotNullParameter(p0, "p0");
        AnimeDetailScreenKt.AnimeDetailScreen$chooseDownloadLanguage(this.$episodesViewModel, this.$downloadSource$delegate, this.$state$delegate, this.$episodesState$delegate, p0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final /* bridge */ /* synthetic */ Object invoke(Object p1) throws NoWhenBranchMatchedException, IOException {
        AnimeLanguage animeLanguage = (AnimeLanguage) p1;
        Intrinsics.checkNotNullParameter(animeLanguage, "p0");
        AnimeDetailScreenKt.AnimeDetailScreen$chooseDownloadLanguage(this.$episodesViewModel, this.$downloadSource$delegate, this.$state$delegate, this.$episodesState$delegate, animeLanguage);
        return Unit.INSTANCE;
    }
}
