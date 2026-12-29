package com.darkdeveloper.kawaiianimes.ui.anime;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.input.key.KeyEvent;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.DetailLayout;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.DetailZone;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.DownloadSource;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.EpisodeBrowserState;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.EpisodeSelection;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.JumpBuffer;
import com.darkdeveloper.kawaiianimes.ui.episodes.EpisodeResumeAction;
import com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesViewModel;
import com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnimeDetailScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailScreenKt$AnimeDetailScreen$8$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class AnimeDetailScreenKt$AnimeDetailScreen$8$1 extends FunctionReferenceImpl implements Function1<KeyEvent, Boolean> {
    private /* synthetic */ EpisodesViewModel $episodesViewModel;
    private /* synthetic */ List<AnimeLanguage> $downloadLanguages;
    private /* synthetic */ DetailLayout $layout;
    private /* synthetic */ List<Episode> $page;
    private /* synthetic */ EpisodeSelection $selection;
    private /* synthetic */ EpisodeBrowserState $browser;
    private /* synthetic */ JumpBuffer $jump;
    private /* synthetic */ AppNavigator $navigator;
    private /* synthetic */ List<Integer> $allNumbers;
    private /* synthetic */ EpisodeResumeAction $resume;
    private /* synthetic */ List<Episode> $ordered;
    private /* synthetic */ State<EpisodesViewModel.EpisodesUiState> $episodesState$delegate;
    private /* synthetic */ MutableState<DownloadSource> $downloadSource$delegate;
    private /* synthetic */ State<AnimeDetailUiState> $state$delegate;
    private /* synthetic */ MutableState<DetailZone> $zone$delegate;
    private /* synthetic */ AnimeDetailViewModel $viewModel;
    private /* synthetic */ List<List<Anime>> $sections;
    private /* synthetic */ Episode $firstEpisode;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    AnimeDetailScreenKt$AnimeDetailScreen$8$1(EpisodesViewModel $episodesViewModel, List<? extends AnimeLanguage> list, DetailLayout $layout, List<Episode> list2, EpisodeSelection $selection, EpisodeBrowserState $browser, JumpBuffer $jump, AppNavigator $navigator, List<Integer> list3, EpisodeResumeAction $resume, List<Episode> list4, State<EpisodesViewModel.EpisodesUiState> state, MutableState<DownloadSource> mutableState, State<AnimeDetailUiState> state2, MutableState<DetailZone> mutableState2, AnimeDetailViewModel $viewModel, List<? extends List<Anime>> list5, Episode $firstEpisode) {
        super(1, Intrinsics.Kotlin.class, "handleKey", "AnimeDetailScreen$handleKey(Lcom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel;Ljava/util/List;Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailLayout;Ljava/util/List;Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSelection;Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeBrowserState;Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/JumpBuffer;Lcom/darkdeveloper/kawaiianimes/ui/navigation/AppNavigator;Ljava/util/List;Lcom/darkdeveloper/kawaiianimes/ui/episodes/EpisodeResumeAction;Ljava/util/List;Landroidx/compose/runtime/State;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/State;Landroidx/compose/runtime/MutableState;Lcom/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailViewModel;Ljava/util/List;Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;Ljava/lang/Object;)Z", 0);
        this.$episodesViewModel = $episodesViewModel;
        this.$downloadLanguages = list;
        this.$layout = $layout;
        this.$page = list2;
        this.$selection = $selection;
        this.$browser = $browser;
        this.$jump = $jump;
        this.$navigator = $navigator;
        this.$allNumbers = list3;
        this.$resume = $resume;
        this.$ordered = list4;
        this.$episodesState$delegate = state;
        this.$downloadSource$delegate = mutableState;
        this.$state$delegate = state2;
        this.$zone$delegate = mutableState2;
        this.$viewModel = $viewModel;
        this.$sections = list5;
        this.$firstEpisode = $firstEpisode;
    }

    /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
    private Boolean m743invokeZmokQxo(Object p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(AnimeDetailScreenKt.access$AnimeDetailScreen$handleKey(this.$episodesViewModel, this.$downloadLanguages, this.$layout, this.$page, this.$selection, this.$browser, this.$jump, this.$navigator, this.$allNumbers, this.$resume, this.$ordered, this.$episodesState$delegate, this.$downloadSource$delegate, this.$state$delegate, this.$zone$delegate, this.$viewModel, this.$sections, this.$firstEpisode, p0));
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        Object obj = ((KeyEvent) p1).unbox-impl();
        Intrinsics.checkNotNullParameter(obj, "p0");
        return Boolean.valueOf(AnimeDetailScreenKt.access$AnimeDetailScreen$handleKey(this.$episodesViewModel, this.$downloadLanguages, this.$layout, this.$page, this.$selection, this.$browser, this.$jump, this.$navigator, this.$allNumbers, this.$resume, this.$ordered, this.$episodesState$delegate, this.$downloadSource$delegate, this.$state$delegate, this.$zone$delegate, this.$viewModel, this.$sections, this.$firstEpisode, obj));
    }
}
