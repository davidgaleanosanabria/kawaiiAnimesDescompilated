package com.darkdeveloper.kawaiianimes.ui.episodes;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EpisodesScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/EpisodesScreenKt$EpisodesScreenContent$3$1$2$1$4$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class EpisodesScreenKt$EpisodesScreenContent$3$1$2$1$4$1$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    EpisodesScreenKt$EpisodesScreenContent$3$1$2$1$4$1$1(EpisodesViewModel episodesViewModel) {
        super(1, episodesViewModel, EpisodesViewModel.class, "updateEpisodeSearch", "updateEpisodeSearch(Ljava/lang/String;)V", 0);
    }

    private void invoke(String p0) throws IOException {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((EpisodesViewModel) ((CallableReference) this).receiver).updateEpisodeSearch(p0);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) throws IOException {
        String str = (String) p1;
        Intrinsics.checkNotNullParameter(str, "p0");
        ((EpisodesViewModel) ((CallableReference) this).receiver).updateEpisodeSearch(str);
        return Unit.INSTANCE;
    }
}
