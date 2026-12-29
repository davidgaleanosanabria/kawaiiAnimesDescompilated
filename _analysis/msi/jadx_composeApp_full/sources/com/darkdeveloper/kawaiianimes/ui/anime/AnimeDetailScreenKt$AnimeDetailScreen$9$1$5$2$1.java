package com.darkdeveloper.kawaiianimes.ui.anime;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: AnimeDetailScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailScreenKt$AnimeDetailScreen$9$1$5$2$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class AnimeDetailScreenKt$AnimeDetailScreen$9$1$5$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    AnimeDetailScreenKt$AnimeDetailScreen$9$1$5$2$1(AnimeDetailViewModel animeDetailViewModel) {
        super(0, animeDetailViewModel, AnimeDetailViewModel.class, "toggleWatching", "toggleWatching()V", 0);
    }

    private void invoke() {
        ((AnimeDetailViewModel) ((CallableReference) this).receiver).toggleWatching();
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m746invoke() {
        ((AnimeDetailViewModel) ((CallableReference) this).receiver).toggleWatching();
        return Unit.INSTANCE;
    }
}
