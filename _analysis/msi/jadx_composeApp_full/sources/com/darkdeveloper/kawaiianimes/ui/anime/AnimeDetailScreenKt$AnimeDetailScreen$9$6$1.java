package com.darkdeveloper.kawaiianimes.ui.anime;

import com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: AnimeDetailScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailScreenKt$AnimeDetailScreen$9$6$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class AnimeDetailScreenKt$AnimeDetailScreen$9$6$1 extends FunctionReferenceImpl implements Function0<Unit> {
    AnimeDetailScreenKt$AnimeDetailScreen$9$6$1(EpisodesViewModel episodesViewModel) {
        super(0, episodesViewModel, EpisodesViewModel.class, "dismissDownloadMessage", "dismissDownloadMessage()V", 0);
    }

    private void invoke() {
        ((EpisodesViewModel) ((CallableReference) this).receiver).dismissDownloadMessage();
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m756invoke() {
        ((EpisodesViewModel) ((CallableReference) this).receiver).dismissDownloadMessage();
        return Unit.INSTANCE;
    }
}
