package com.darkdeveloper.kawaiianimes.ui.episodes;

import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EpisodesScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/EpisodesScreenKt$EpisodesScreenContent$4$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class EpisodesScreenKt$EpisodesScreenContent$4$1 extends FunctionReferenceImpl implements Function1<AnimeLanguage, Unit> {
    EpisodesScreenKt$EpisodesScreenContent$4$1(EpisodesViewModel episodesViewModel) {
        super(1, episodesViewModel, EpisodesViewModel.class, "selectDownloadLanguage", "selectDownloadLanguage(Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;)V", 0);
    }

    private void invoke(AnimeLanguage p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((EpisodesViewModel) ((CallableReference) this).receiver).selectDownloadLanguage(p0);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        AnimeLanguage animeLanguage = (AnimeLanguage) p1;
        Intrinsics.checkNotNullParameter(animeLanguage, "p0");
        ((EpisodesViewModel) ((CallableReference) this).receiver).selectDownloadLanguage(animeLanguage);
        return Unit.INSTANCE;
    }
}
