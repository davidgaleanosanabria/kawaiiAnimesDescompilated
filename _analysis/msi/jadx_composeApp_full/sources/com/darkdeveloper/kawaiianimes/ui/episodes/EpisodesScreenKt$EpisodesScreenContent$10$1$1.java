package com.darkdeveloper.kawaiianimes.ui.episodes;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: EpisodesScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/EpisodesScreenKt$EpisodesScreenContent$10$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class EpisodesScreenKt$EpisodesScreenContent$10$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    EpisodesScreenKt$EpisodesScreenContent$10$1$1(EpisodesViewModel episodesViewModel) {
        super(0, episodesViewModel, EpisodesViewModel.class, "dismissDownloadMessage", "dismissDownloadMessage()V", 0);
    }

    private void invoke() {
        ((EpisodesViewModel) ((CallableReference) this).receiver).dismissDownloadMessage();
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m1179invoke() {
        ((EpisodesViewModel) ((CallableReference) this).receiver).dismissDownloadMessage();
        return Unit.INSTANCE;
    }
}
