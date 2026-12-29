package com.darkdeveloper.kawaiianimes.ui.episodes;

import androidx.lifecycle.ViewModelKt;
import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesViewModel.C03881;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: EpisodesScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/EpisodesScreenKt$EpisodesScreenContent$3$1$2$1$9$2$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final class EpisodesScreenKt$EpisodesScreenContent$3$1$2$1$9$2$1 implements Function0<Unit> {
    private /* synthetic */ EpisodesViewModel $viewModel;
    private /* synthetic */ Episode $episode;

    EpisodesScreenKt$EpisodesScreenContent$3$1$2$1$9$2$1(EpisodesViewModel $viewModel, Episode $episode) {
        this.$viewModel = $viewModel;
        this.$episode = $episode;
    }

    private void invoke() {
        EpisodesViewModel episodesViewModel = this.$viewModel;
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(episodesViewModel), (CoroutineContext) null, (CoroutineStart) null, episodesViewModel.new C03881(this.$episode.getId(), null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m1182invoke() {
        EpisodesViewModel episodesViewModel = this.$viewModel;
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(episodesViewModel), (CoroutineContext) null, (CoroutineStart) null, episodesViewModel.new C03881(this.$episode.getId(), null), 3, (Object) null);
        return Unit.INSTANCE;
    }
}
