package com.darkdeveloper.kawaiianimes.ui.anime;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: AnimeDetailScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailScreenKt$AnimeDetailScreen$9$1$6$2$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class AnimeDetailScreenKt$AnimeDetailScreen$9$1$6$2$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    AnimeDetailScreenKt$AnimeDetailScreen$9$1$6$2$1(AnimeDetailViewModel animeDetailViewModel) {
        super(1, animeDetailViewModel, AnimeDetailViewModel.class, "toggleViewed", "toggleViewed(I)V", 0);
    }

    private void invoke(int p0) {
        ((AnimeDetailViewModel) ((CallableReference) this).receiver).toggleViewed(p0);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        ((AnimeDetailViewModel) ((CallableReference) this).receiver).toggleViewed(((Number) p1).intValue());
        return Unit.INSTANCE;
    }
}
