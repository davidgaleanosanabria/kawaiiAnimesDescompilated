package com.darkdeveloper.kawaiianimes.ui.anime;

import androidx.compose.runtime.State;
import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import com.darkdeveloper.kawaiianimes.ui.episodes.EpisodeResumeAction;
import com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnimeDetailScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailScreenKt$AnimeDetailScreen$9$1$2$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class AnimeDetailScreenKt$AnimeDetailScreen$9$1$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    private /* synthetic */ EpisodeResumeAction $resume;
    private /* synthetic */ Episode $firstEpisode;
    private /* synthetic */ State<AnimeDetailUiState> $state$delegate;
    private /* synthetic */ AppNavigator $navigator;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AnimeDetailScreenKt$AnimeDetailScreen$9$1$2$1(EpisodeResumeAction $resume, Episode $firstEpisode, State<AnimeDetailUiState> state, AppNavigator $navigator) {
        super(0, Intrinsics.Kotlin.class, "playPrimary", "AnimeDetailScreen$playPrimary(Lcom/darkdeveloper/kawaiianimes/ui/episodes/EpisodeResumeAction;Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;Landroidx/compose/runtime/State;Lcom/darkdeveloper/kawaiianimes/ui/navigation/AppNavigator;)V", 0);
        this.$resume = $resume;
        this.$firstEpisode = $firstEpisode;
        this.$state$delegate = state;
        this.$navigator = $navigator;
    }

    private void invoke() {
        AnimeDetailScreenKt.AnimeDetailScreen$playPrimary(this.$resume, this.$firstEpisode, this.$state$delegate, this.$navigator);
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m744invoke() {
        AnimeDetailScreenKt.AnimeDetailScreen$playPrimary(this.$resume, this.$firstEpisode, this.$state$delegate, this.$navigator);
        return Unit.INSTANCE;
    }
}
