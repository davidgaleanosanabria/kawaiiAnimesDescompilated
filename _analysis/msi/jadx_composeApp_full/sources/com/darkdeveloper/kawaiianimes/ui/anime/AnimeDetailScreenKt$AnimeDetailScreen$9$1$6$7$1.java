package com.darkdeveloper.kawaiianimes.ui.anime;

import androidx.compose.runtime.MutableState;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.DownloadSource;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.EpisodeSelection;
import com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnimeDetailScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailScreenKt$AnimeDetailScreen$9$1$6$7$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class AnimeDetailScreenKt$AnimeDetailScreen$9$1$6$7$1 extends FunctionReferenceImpl implements Function0<Unit> {
    private /* synthetic */ EpisodeSelection $selection;
    private /* synthetic */ EpisodesViewModel $episodesViewModel;
    private /* synthetic */ MutableState<DownloadSource> $downloadSource$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AnimeDetailScreenKt$AnimeDetailScreen$9$1$6$7$1(EpisodeSelection $selection, EpisodesViewModel $episodesViewModel, MutableState<DownloadSource> mutableState) {
        super(0, Intrinsics.Kotlin.class, "downloadSelectionOrAll", "AnimeDetailScreen$downloadSelectionOrAll(Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSelection;Lcom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel;Landroidx/compose/runtime/MutableState;)V", 0);
        this.$selection = $selection;
        this.$episodesViewModel = $episodesViewModel;
        this.$downloadSource$delegate = mutableState;
    }

    private void invoke() {
        AnimeDetailScreenKt.AnimeDetailScreen$downloadSelectionOrAll(this.$selection, this.$episodesViewModel, this.$downloadSource$delegate);
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m750invoke() {
        AnimeDetailScreenKt.AnimeDetailScreen$downloadSelectionOrAll(this.$selection, this.$episodesViewModel, this.$downloadSource$delegate);
        return Unit.INSTANCE;
    }
}
