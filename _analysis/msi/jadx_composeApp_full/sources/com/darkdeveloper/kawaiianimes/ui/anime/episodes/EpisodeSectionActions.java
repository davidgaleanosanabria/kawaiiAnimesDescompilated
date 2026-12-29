package com.darkdeveloper.kawaiianimes.ui.anime.episodes;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DesktopEpisodeSection.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSectionActions.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B§\u0001\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\n¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017Ê\u0001\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001d"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSectionActions;", "", "onOpen", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "", "onToggleViewed", "", "onFocusIndex", "onOpenBulkDownload", "Lkotlin/Function0;", "onToggleSelected", "onMarkSelectedViewed", "onDownloadSelection", "onClearSelection", "onOpenDownloads", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getOnOpen", "()Lkotlin/jvm/functions/Function1;", "getOnToggleViewed", "getOnFocusIndex", "getOnOpenBulkDownload", "()Lkotlin/jvm/functions/Function0;", "getOnToggleSelected", "getOnMarkSelectedViewed", "getOnDownloadSelection", "getOnClearSelection", "getOnOpenDownloads", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class EpisodeSectionActions {
    private final Function1<Episode, Unit> onOpen;
    private final Function1<Integer, Unit> onToggleViewed;
    private final Function1<Integer, Unit> onFocusIndex;
    private final Function0<Unit> onOpenBulkDownload;
    private final Function1<Integer, Unit> onToggleSelected;
    private final Function0<Unit> onMarkSelectedViewed;
    private final Function0<Unit> onDownloadSelection;
    private final Function0<Unit> onClearSelection;
    private final Function0<Unit> onOpenDownloads;

    @JvmField
    public static final int $stable = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public EpisodeSectionActions(Function1<? super Episode, Unit> function1, Function1<? super Integer, Unit> function2, Function1<? super Integer, Unit> function3, Function0<Unit> function0, Function1<? super Integer, Unit> function4, Function0<Unit> function5, Function0<Unit> function6, Function0<Unit> function7, Function0<Unit> function8) {
        Intrinsics.checkNotNullParameter(function1, "onOpen");
        Intrinsics.checkNotNullParameter(function2, "onToggleViewed");
        Intrinsics.checkNotNullParameter(function3, "onFocusIndex");
        Intrinsics.checkNotNullParameter(function0, "onOpenBulkDownload");
        Intrinsics.checkNotNullParameter(function4, "onToggleSelected");
        Intrinsics.checkNotNullParameter(function5, "onMarkSelectedViewed");
        Intrinsics.checkNotNullParameter(function6, "onDownloadSelection");
        Intrinsics.checkNotNullParameter(function7, "onClearSelection");
        Intrinsics.checkNotNullParameter(function8, "onOpenDownloads");
        this.onOpen = function1;
        this.onToggleViewed = function2;
        this.onFocusIndex = function3;
        this.onOpenBulkDownload = function0;
        this.onToggleSelected = function4;
        this.onMarkSelectedViewed = function5;
        this.onDownloadSelection = function6;
        this.onClearSelection = function7;
        this.onOpenDownloads = function8;
    }

    private /* synthetic */ EpisodeSectionActions(Function1 function1, Function1 function2, Function1 function3, Function0 function0, Function1 function4, Function0 function5, Function0 function6, Function0 function7, Function0 function8, int i) {
        this(function1, function2, function3, function0, (i & 16) != 0 ? (v0) -> {
            return _init_$lambda$0(v0);
        } : function4, (i & 32) != 0 ? EpisodeSectionActions::_init_$lambda$1 : function5, (i & 64) != 0 ? EpisodeSectionActions::_init_$lambda$2 : function6, (i & 128) != 0 ? EpisodeSectionActions::_init_$lambda$3 : function7, (i & 256) != 0 ? EpisodeSectionActions::_init_$lambda$4 : function8);
    }

    public final Function1<Episode, Unit> getOnOpen() {
        return this.onOpen;
    }

    public final Function1<Integer, Unit> getOnToggleViewed() {
        return this.onToggleViewed;
    }

    public final Function1<Integer, Unit> getOnFocusIndex() {
        return this.onFocusIndex;
    }

    public final Function0<Unit> getOnOpenBulkDownload() {
        return this.onOpenBulkDownload;
    }

    private Function1<Integer, Unit> getOnToggleSelected() {
        return this.onToggleSelected;
    }

    private static final Unit _init_$lambda$0(int it) {
        return Unit.INSTANCE;
    }

    public final Function0<Unit> getOnMarkSelectedViewed() {
        return this.onMarkSelectedViewed;
    }

    private static final Unit _init_$lambda$1() {
        return Unit.INSTANCE;
    }

    public final Function0<Unit> getOnDownloadSelection() {
        return this.onDownloadSelection;
    }

    private static final Unit _init_$lambda$2() {
        return Unit.INSTANCE;
    }

    public final Function0<Unit> getOnClearSelection() {
        return this.onClearSelection;
    }

    private static final Unit _init_$lambda$3() {
        return Unit.INSTANCE;
    }

    public final Function0<Unit> getOnOpenDownloads() {
        return this.onOpenDownloads;
    }

    private static final Unit _init_$lambda$4() {
        return Unit.INSTANCE;
    }
}
