package com.darkdeveloper.kawaiianimes.ui.downloads;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: DownloadsScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadsScreenKt$SharedDownloadsScreen$6$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class DownloadsScreenKt$SharedDownloadsScreen$6$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    DownloadsScreenKt$SharedDownloadsScreen$6$1$1(DownloadsViewModel downloadsViewModel) {
        super(0, downloadsViewModel, DownloadsViewModel.class, "dismissDeleteSelectionConfirmation", "dismissDeleteSelectionConfirmation()V", 0);
    }

    private void invoke() {
        ((DownloadsViewModel) ((CallableReference) this).receiver).dismissDeleteSelectionConfirmation();
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m1136invoke() {
        ((DownloadsViewModel) ((CallableReference) this).receiver).dismissDeleteSelectionConfirmation();
        return Unit.INSTANCE;
    }
}
