package com.darkdeveloper.kawaiianimes.ui.downloads;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadedEpisode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlatformDownloadsScreen.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/PlatformDownloadsScreen_desktopKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aM\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0007b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0002\u0010\t¨\u0006\u000e"}, d2 = {"DownloadsScreen", "", "onNavigateBack", "Lkotlin/Function0;", "onPlayEpisode", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel;", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
public final class PlatformDownloadsScreen_desktopKt {
    private static final Unit DownloadsScreen$lambda$0(Function0 $onNavigateBack, Function1 $onPlayEpisode, DownloadsViewModel $viewModel, int $$changed, int $$default, Composer $composer, int $force) {
        DownloadsScreen($onNavigateBack, $onPlayEpisode, $viewModel, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x006a  */
    /* JADX WARN: Code duplicated, block: B:23:0x0075  */
    /* JADX WARN: Code duplicated, block: B:24:0x007f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0089  */
    /* JADX WARN: Code duplicated, block: B:27:0x008f  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:47:0x0105  */
    /* JADX WARN: Code duplicated, block: B:50:0x0118 A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1356402846, startOffset = 185, endOffset = 392)
    @Composable
    public static final void DownloadsScreen(Function0<Unit> function0, Function1<? super DownloadedEpisode, Unit> function1, DownloadsViewModel viewModel, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        boolean zChangedInstance;
        int i4;
        Intrinsics.checkNotNullParameter(function0, "onNavigateBack");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer $composer2 = $composer.startRestartGroup(1356402846);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 4 : 2;
        }
        if ((i & 2) == 0) {
            if (($changed & 48) == 0) {
                i2 = $dirty;
                i3 = $composer2.changedInstance(function1) ? 32 : 16;
            }
            if (($changed & 384) == 0) {
                int i5 = $dirty;
                if (($changed & 512) == 0) {
                    zChangedInstance = $composer2.changed(viewModel);
                } else {
                    zChangedInstance = $composer2.changedInstance(viewModel);
                }
                if (zChangedInstance) {
                    i4 = 256;
                } else {
                    i4 = 128;
                }
                $dirty = i5 | i4;
            }
            if (($dirty & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 2) != 0) {
                    function1 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1356402846, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsScreen (PlatformDownloadsScreen.desktop.kt:10)");
                }
                DesktopDownloadsScreenKt.DesktopDownloadsScreen(function0, function1, viewModel, $composer2, (14 & $dirty) | (112 & $dirty) | (DownloadsViewModel.$stable << 6) | (896 & $dirty));
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Function1<? super DownloadedEpisode, Unit> function2 = function1;
                scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                    return DownloadsScreen$lambda$0(r1, r2, r3, r4, r5, v5, v6);
                });
            }
        }
        i2 = $dirty;
        i3 = 48;
        $dirty = i2 | i3;
        if (($changed & 384) == 0) {
            int i6 = $dirty;
            if (($changed & 512) == 0) {
                zChangedInstance = $composer2.changed(viewModel);
            } else {
                zChangedInstance = $composer2.changedInstance(viewModel);
            }
            if (zChangedInstance) {
                i4 = 256;
            } else {
                i4 = 128;
            }
            $dirty = i6 | i4;
        }
        if (($dirty & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 2) != 0) {
                function1 = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1356402846, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsScreen (PlatformDownloadsScreen.desktop.kt:10)");
            }
            DesktopDownloadsScreenKt.DesktopDownloadsScreen(function0, function1, viewModel, $composer2, (14 & $dirty) | (112 & $dirty) | (DownloadsViewModel.$stable << 6) | (896 & $dirty));
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Function1<? super DownloadedEpisode, Unit> function3 = function1;
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return DownloadsScreen$lambda$0(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }
}
