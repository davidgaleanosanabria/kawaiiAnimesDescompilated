/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.anime.episodes;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u00a7\u0001\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u00a2\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017\u00ca\u0001\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u001d"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeSectionActions;", "", "onOpen", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "", "onToggleViewed", "", "onFocusIndex", "onOpenBulkDownload", "Lkotlin/Function0;", "onToggleSelected", "onMarkSelectedViewed", "onDownloadSelection", "onClearSelection", "onOpenDownloads", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getOnOpen", "()Lkotlin/jvm/functions/Function1;", "getOnToggleViewed", "getOnFocusIndex", "getOnOpenBulkDownload", "()Lkotlin/jvm/functions/Function0;", "getOnToggleSelected", "getOnMarkSelectedViewed", "getOnDownloadSelection", "getOnClearSelection", "getOnOpenDownloads", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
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
    public static final int $stable;

    /*
     * WARNING - void declaration
     */
    public EpisodeSectionActions(Function1<? super Episode, Unit> onOpen, Function1<? super Integer, Unit> onToggleViewed, Function1<? super Integer, Unit> onFocusIndex, Function0<Unit> onOpenBulkDownload, Function1<? super Integer, Unit> onToggleSelected, Function0<Unit> onMarkSelectedViewed, Function0<Unit> onDownloadSelection, Function0<Unit> onClearSelection, Function0<Unit> onOpenDownloads) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(onOpen, (String)"onOpen");
        Intrinsics.checkNotNullParameter(onToggleViewed, (String)"onToggleViewed");
        Intrinsics.checkNotNullParameter(onFocusIndex, (String)"onFocusIndex");
        Intrinsics.checkNotNullParameter(onOpenBulkDownload, (String)"onOpenBulkDownload");
        Intrinsics.checkNotNullParameter(onToggleSelected, (String)"onToggleSelected");
        Intrinsics.checkNotNullParameter(onMarkSelectedViewed, (String)"onMarkSelectedViewed");
        Intrinsics.checkNotNullParameter(onDownloadSelection, (String)"onDownloadSelection");
        Intrinsics.checkNotNullParameter(onClearSelection, (String)"onClearSelection");
        Intrinsics.checkNotNullParameter(onOpenDownloads, (String)"onOpenDownloads");
        this.onOpen = var1_1;
        this.onToggleViewed = var2_2;
        this.onFocusIndex = var3_3;
        this.onOpenBulkDownload = onOpenBulkDownload;
        this.onToggleSelected = onToggleSelected;
        this.onMarkSelectedViewed = onMarkSelectedViewed;
        this.onDownloadSelection = onDownloadSelection;
        this.onClearSelection = onClearSelection;
        this.onOpenDownloads = onOpenDownloads;
    }

    private /* synthetic */ EpisodeSectionActions(Function1 function1, Function1 function12, Function1 function13, Function0 function0, Function1 function14, Function0 function02, Function0 function03, Function0 function04, Function0 function05, int n) {
        if ((n & 0x10) != 0) {
            function14 = EpisodeSectionActions::_init_$lambda$0;
        }
        if ((n & 0x20) != 0) {
            function02 = EpisodeSectionActions::_init_$lambda$1;
        }
        if ((n & 0x40) != 0) {
            function03 = EpisodeSectionActions::_init_$lambda$2;
        }
        if ((n & 0x80) != 0) {
            function04 = EpisodeSectionActions::_init_$lambda$3;
        }
        if ((n & 0x100) != 0) {
            function05 = EpisodeSectionActions::_init_$lambda$4;
        }
        this((Function1<? super Episode, Unit>)function1, (Function1<? super Integer, Unit>)function12, (Function1<? super Integer, Unit>)function13, (Function0<Unit>)function0, (Function1<? super Integer, Unit>)function14, (Function0<Unit>)function02, (Function0<Unit>)function03, (Function0<Unit>)function04, (Function0<Unit>)function05);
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

    public final Function0<Unit> getOnMarkSelectedViewed() {
        return this.onMarkSelectedViewed;
    }

    public final Function0<Unit> getOnDownloadSelection() {
        return this.onDownloadSelection;
    }

    public final Function0<Unit> getOnClearSelection() {
        return this.onClearSelection;
    }

    public final Function0<Unit> getOnOpenDownloads() {
        return this.onOpenDownloads;
    }

    private static final Unit _init_$lambda$0(int it) {
        return Unit.INSTANCE;
    }

    private static final Unit _init_$lambda$1() {
        return Unit.INSTANCE;
    }

    private static final Unit _init_$lambda$2() {
        return Unit.INSTANCE;
    }

    private static final Unit _init_$lambda$3() {
        return Unit.INSTANCE;
    }

    private static final Unit _init_$lambda$4() {
        return Unit.INSTANCE;
    }
}

