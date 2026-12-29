package com.darkdeveloper.kawaiianimes.ui.episodes;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: EpisodesScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/EpisodesScreenKt$EpisodesScreenContent$5$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class EpisodesScreenKt$EpisodesScreenContent$5$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    EpisodesScreenKt$EpisodesScreenContent$5$1(EpisodesViewModel episodesViewModel) {
        super(1, episodesViewModel, EpisodesViewModel.class, "selectDownloadRange", "selectDownloadRange(I)V", 0);
    }

    private void invoke(int p0) {
        ((EpisodesViewModel) ((CallableReference) this).receiver).selectDownloadRange(p0);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        ((EpisodesViewModel) ((CallableReference) this).receiver).selectDownloadRange(((Number) p1).intValue());
        return Unit.INSTANCE;
    }
}
