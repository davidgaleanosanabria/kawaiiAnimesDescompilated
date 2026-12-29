package com.darkdeveloper.kawaiianimes.ui.downloads;

import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DesktopDownloadsScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DesktopDownloadsScreenKt$DesktopDownloadsScreen$6$2$1$1$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class DesktopDownloadsScreenKt$DesktopDownloadsScreen$6$2$1$1$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    private /* synthetic */ DownloadsViewModel $viewModel;
    private /* synthetic */ State<DownloadsViewModel.DownloadsUiState> $state$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopDownloadsScreenKt$DesktopDownloadsScreen$6$2$1$1$1$1(DownloadsViewModel $viewModel, State<DownloadsViewModel.DownloadsUiState> state) {
        super(0, Intrinsics.Kotlin.class, "pauseAll", "DesktopDownloadsScreen$pauseAll(Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel;Landroidx/compose/runtime/State;)V", 0);
        this.$viewModel = $viewModel;
        this.$state$delegate = state;
    }

    private void invoke() {
        DesktopDownloadsScreenKt.DesktopDownloadsScreen$pauseAll(this.$viewModel, this.$state$delegate);
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m1078invoke() {
        DesktopDownloadsScreenKt.DesktopDownloadsScreen$pauseAll(this.$viewModel, this.$state$delegate);
        return Unit.INSTANCE;
    }
}
