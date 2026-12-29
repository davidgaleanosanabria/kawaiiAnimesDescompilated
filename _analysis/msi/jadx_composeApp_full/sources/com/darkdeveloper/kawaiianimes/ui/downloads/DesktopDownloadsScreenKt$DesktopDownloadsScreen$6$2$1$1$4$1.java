package com.darkdeveloper.kawaiianimes.ui.downloads;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DesktopDownloadsScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DesktopDownloadsScreenKt$DesktopDownloadsScreen$6$2$1$1$4$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class DesktopDownloadsScreenKt$DesktopDownloadsScreen$6$2$1$1$4$1 extends FunctionReferenceImpl implements Function0<Unit> {
    private /* synthetic */ State<DownloadsViewModel.DownloadsUiState> $state$delegate;
    private /* synthetic */ MutableState<DeleteRequest> $deleteRequest$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopDownloadsScreenKt$DesktopDownloadsScreen$6$2$1$1$4$1(State<DownloadsViewModel.DownloadsUiState> state, MutableState<DeleteRequest> mutableState) {
        super(0, Intrinsics.Kotlin.class, "requestDeleteWatched", "DesktopDownloadsScreen$requestDeleteWatched(Landroidx/compose/runtime/State;Landroidx/compose/runtime/MutableState;)V", 0);
        this.$state$delegate = state;
        this.$deleteRequest$delegate = mutableState;
    }

    private void invoke() {
        DesktopDownloadsScreenKt.DesktopDownloadsScreen$requestDeleteWatched(this.$state$delegate, this.$deleteRequest$delegate);
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m1081invoke() {
        DesktopDownloadsScreenKt.DesktopDownloadsScreen$requestDeleteWatched(this.$state$delegate, this.$deleteRequest$delegate);
        return Unit.INSTANCE;
    }
}
