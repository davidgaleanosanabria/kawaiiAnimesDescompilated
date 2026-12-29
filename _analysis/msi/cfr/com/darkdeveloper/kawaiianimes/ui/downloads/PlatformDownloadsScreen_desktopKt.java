/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.downloads;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadedEpisode;
import com.darkdeveloper.kawaiianimes.ui.downloads.DesktopDownloadsScreenKt;
import com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aM\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0007b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u00a2\u0006\u0002\u0010\t\u00a8\u0006\u000e"}, d2={"DownloadsScreen", "", "onNavigateBack", "Lkotlin/Function0;", "onPlayEpisode", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel;", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
public final class PlatformDownloadsScreen_desktopKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1356402846, startOffset=185, endOffset=392)
    public static final void DownloadsScreen(Function0<Unit> onNavigateBack, Function1<? super DownloadedEpisode, Unit> onPlayEpisode, DownloadsViewModel viewModel, Composer $composer, int $changed, int n) {
        void var3_3;
        int $dirty;
        block14: {
            int n2;
            int n3;
            block13: {
                block12: {
                    Intrinsics.checkNotNullParameter(onNavigateBack, (String)"onNavigateBack");
                    Intrinsics.checkNotNullParameter((Object)((Object)viewModel), (String)"viewModel");
                    $composer = $composer.startRestartGroup(1356402846);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changedInstance(onNavigateBack) ? 4 : 2;
                    }
                    if ((n & 2) == 0) break block12;
                    n3 = $dirty;
                    n2 = 48;
                    break block13;
                }
                if (($changed & 0x30) != 0) break block14;
                n3 = $dirty;
                n2 = $composer.changedInstance(onPlayEpisode) ? 32 : 16;
            }
            $dirty = n3 | n2;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= (($changed & 0x200) == 0 ? $composer.changed((Object)viewModel) : $composer.changedInstance((Object)viewModel)) ? 256 : 128;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            if ((n & 2) != 0) {
                onPlayEpisode = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1356402846, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsScreen (PlatformDownloadsScreen.desktop.kt:10)");
            }
            DesktopDownloadsScreenKt.DesktopDownloadsScreen(onNavigateBack, onPlayEpisode, viewModel, $composer, 0xE & $dirty | 0x70 & $dirty | DownloadsViewModel.$stable << 6 | 0x380 & $dirty);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var3_3.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            void var1_1;
            Function0<Unit> function0;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> PlatformDownloadsScreen_desktopKt.DownloadsScreen$lambda$0(function0, (Function1)var1_1, (DownloadsViewModel)var2_2, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DownloadsScreen$lambda$0(Function0 $onNavigateBack, Function1 $onPlayEpisode, DownloadsViewModel $viewModel, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        PlatformDownloadsScreen_desktopKt.DownloadsScreen((Function0<Unit>)$onNavigateBack, (Function1<? super DownloadedEpisode, Unit>)var1_1, (DownloadsViewModel)var2_2, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var3_3 | 1)), $$default);
        return Unit.INSTANCE;
    }
}

