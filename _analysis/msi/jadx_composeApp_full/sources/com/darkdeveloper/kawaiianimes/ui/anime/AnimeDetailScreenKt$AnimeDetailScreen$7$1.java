package com.darkdeveloper.kawaiianimes.ui.anime;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.DownloadPlan;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.DownloadRangeText;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.DownloadSource;
import com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesViewModel;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AnimeDetailScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailScreenKt$AnimeDetailScreen$7$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "AnimeDetailScreen.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.anime.AnimeDetailScreenKt$AnimeDetailScreen$7$1", v = 2)
final class AnimeDetailScreenKt$AnimeDetailScreen$7$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ EpisodesViewModel $episodesViewModel;
    private /* synthetic */ MutableState<DownloadSource> $downloadSource$delegate;
    private /* synthetic */ State<EpisodesViewModel.EpisodesUiState> $episodesState$delegate;
    private /* synthetic */ State<AnimeDetailUiState> $state$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AnimeDetailScreenKt$AnimeDetailScreen$7$1(EpisodesViewModel $episodesViewModel, MutableState<DownloadSource> mutableState, State<EpisodesViewModel.EpisodesUiState> state, State<AnimeDetailUiState> state2, Continuation<? super AnimeDetailScreenKt$AnimeDetailScreen$7$1> continuation) {
        super(2, continuation);
        this.$episodesViewModel = $episodesViewModel;
        this.$downloadSource$delegate = mutableState;
        this.$episodesState$delegate = state;
        this.$state$delegate = state2;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new AnimeDetailScreenKt$AnimeDetailScreen$7$1(this.$episodesViewModel, this.$downloadSource$delegate, this.$episodesState$delegate, this.$state$delegate, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object $result) throws NoWhenBranchMatchedException, IOException {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        DownloadSource source = AnimeDetailScreenKt.AnimeDetailScreen$lambda$10(this.$downloadSource$delegate);
        AnimeLanguage language = AnimeDetailScreenKt.AnimeDetailScreen$lambda$2(this.$episodesState$delegate).getSelectedDownloadLanguage();
        if (AnimeDetailScreenKt.AnimeDetailScreen$lambda$2(this.$episodesState$delegate).getShowBulkDownload() && source != null && language != null && !AnimeDetailScreenKt.AnimeDetailScreen$lambda$2(this.$episodesState$delegate).isCustomDownloadRange()) {
            DownloadPlan downloadPlan = DownloadPlan.INSTANCE;
            this.$episodesViewModel.updateCustomDownloadRange(DownloadRangeText.INSTANCE.from(DownloadPlan.numbersFor(source, language, AnimeDetailScreenKt.AnimeDetailScreen$lambda$0(this.$state$delegate).getEpisodes(), AnimeDetailScreenKt.AnimeDetailScreen$lambda$2(this.$episodesState$delegate).getEpisodeLanguages())));
        }
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
