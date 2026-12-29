package com.darkdeveloper.kawaiianimes.ui.anime;

import com.darkdeveloper.kawaiianimes.ui.episodes.EpisodesViewModel;
import com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnimeDetailScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/AnimeDetailScreenKt$AnimeDetailScreen$9$1$6$9$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class AnimeDetailScreenKt$AnimeDetailScreen$9$1$6$9$1 extends FunctionReferenceImpl implements Function0<Unit> {
    private /* synthetic */ EpisodesViewModel $episodesViewModel;
    private /* synthetic */ AppNavigator $navigator;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AnimeDetailScreenKt$AnimeDetailScreen$9$1$6$9$1(EpisodesViewModel $episodesViewModel, AppNavigator $navigator) {
        super(0, Intrinsics.Kotlin.class, "openDownloads", "AnimeDetailScreen$openDownloads(Lcom/darkdeveloper/kawaiianimes/ui/episodes/EpisodesViewModel;Lcom/darkdeveloper/kawaiianimes/ui/navigation/AppNavigator;)V", 0);
        this.$episodesViewModel = $episodesViewModel;
        this.$navigator = $navigator;
    }

    private void invoke() {
        AnimeDetailScreenKt.AnimeDetailScreen$openDownloads(this.$episodesViewModel, this.$navigator);
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m752invoke() {
        AnimeDetailScreenKt.AnimeDetailScreen$openDownloads(this.$episodesViewModel, this.$navigator);
        return Unit.INSTANCE;
    }
}
