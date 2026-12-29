package com.darkdeveloper.kawaiianimes.ui.anime;

import com.darkdeveloper.kawaiianimes.ui.anime.episodes.EpisodeSelection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: AnimeDetailScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailScreenKt$AnimeDetailScreen$9$1$6$5$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class AnimeDetailScreenKt$AnimeDetailScreen$9$1$6$5$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    AnimeDetailScreenKt$AnimeDetailScreen$9$1$6$5$1(EpisodeSelection episodeSelection) {
        super(1, episodeSelection, EpisodeSelection.class, "toggle", "toggle(I)V", 0);
    }

    private void invoke(int p0) {
        ((EpisodeSelection) ((CallableReference) this).receiver).toggle(p0);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        ((EpisodeSelection) ((CallableReference) this).receiver).toggle(((Number) p1).intValue());
        return Unit.INSTANCE;
    }
}
