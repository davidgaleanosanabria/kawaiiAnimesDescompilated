package com.darkdeveloper.kawaiianimes.ui.anime;

import com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: AnimeDetailScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailScreenKt$AnimeDetailScreen$9$5$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class AnimeDetailScreenKt$AnimeDetailScreen$9$5$1 extends FunctionReferenceImpl implements Function0<Unit> {
    AnimeDetailScreenKt$AnimeDetailScreen$9$5$1(EpisodesViewModel episodesViewModel) {
        super(0, episodesViewModel, EpisodesViewModel.class, "closeBulkDownload", "closeBulkDownload()V", 0);
    }

    private void invoke() {
        ((EpisodesViewModel) ((CallableReference) this).receiver).closeBulkDownload();
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m755invoke() {
        ((EpisodesViewModel) ((CallableReference) this).receiver).closeBulkDownload();
        return Unit.INSTANCE;
    }
}
