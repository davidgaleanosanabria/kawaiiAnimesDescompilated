package com.darkdeveloper.kawaiianimes.ui.downloads;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DesktopDownloadsScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DesktopDownloadsScreenKt$DesktopDownloadsScreen$3$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "DesktopDownloadsScreen.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.downloads.DesktopDownloadsScreenKt$DesktopDownloadsScreen$3$1", v = 2)
final class DesktopDownloadsScreenKt$DesktopDownloadsScreen$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ SpeedTracker $tracker;
    private /* synthetic */ State<DownloadsViewModel.DownloadsUiState> $state$delegate;
    private /* synthetic */ MutableState<SpeedSnapshot> $speed$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopDownloadsScreenKt$DesktopDownloadsScreen$3$1(SpeedTracker $tracker, State<DownloadsViewModel.DownloadsUiState> state, MutableState<SpeedSnapshot> mutableState, Continuation<? super DesktopDownloadsScreenKt$DesktopDownloadsScreen$3$1> continuation) {
        super(2, continuation);
        this.$tracker = $tracker;
        this.$state$delegate = state;
        this.$speed$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new DesktopDownloadsScreenKt$DesktopDownloadsScreen$3$1(this.$tracker, this.$state$delegate, this.$speed$delegate, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        this.$speed$delegate.setValue(this.$tracker.update(DesktopDownloadsScreenKt.DesktopDownloadsScreen$lambda$0(this.$state$delegate).getDownloads()));
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
