package com.darkdeveloper.kawaiianimes.ui.episodes;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: EpisodesScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/EpisodesScreenKt$EpisodesScreenContent$8$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class EpisodesScreenKt$EpisodesScreenContent$8$1 extends FunctionReferenceImpl implements Function0<Unit> {
    EpisodesScreenKt$EpisodesScreenContent$8$1(EpisodesViewModel episodesViewModel) {
        super(0, episodesViewModel, EpisodesViewModel.class, "queueSelectedRange", "queueSelectedRange()V", 0);
    }

    private void invoke() {
        ((EpisodesViewModel) ((CallableReference) this).receiver).queueSelectedRange();
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m1184invoke() {
        ((EpisodesViewModel) ((CallableReference) this).receiver).queueSelectedRange();
        return Unit.INSTANCE;
    }
}
