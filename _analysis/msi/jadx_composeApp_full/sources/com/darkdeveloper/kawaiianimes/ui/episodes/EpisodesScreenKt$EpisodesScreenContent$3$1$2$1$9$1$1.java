package com.darkdeveloper.kawaiianimes.ui.episodes;

import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: EpisodesScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/EpisodesScreenKt$EpisodesScreenContent$3$1$2$1$9$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final class EpisodesScreenKt$EpisodesScreenContent$3$1$2$1$9$1$1 implements Function0<Unit> {
    private /* synthetic */ Function1<Episode, Unit> $onEpisodeClick;
    private /* synthetic */ Episode $episode;

    /* JADX WARN: Multi-variable type inference failed */
    EpisodesScreenKt$EpisodesScreenContent$3$1$2$1$9$1$1(Function1<? super Episode, Unit> function1, Episode $episode) {
        this.$onEpisodeClick = function1;
        this.$episode = $episode;
    }

    private void invoke() {
        this.$onEpisodeClick.invoke(this.$episode);
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m1181invoke() {
        this.$onEpisodeClick.invoke(this.$episode);
        return Unit.INSTANCE;
    }
}
