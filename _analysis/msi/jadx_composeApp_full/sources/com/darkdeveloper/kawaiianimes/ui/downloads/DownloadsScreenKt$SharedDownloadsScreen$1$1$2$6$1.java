package com.darkdeveloper.kawaiianimes.ui.downloads;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: DownloadsScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadsScreenKt$SharedDownloadsScreen$1$1$2$6$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class DownloadsScreenKt$SharedDownloadsScreen$1$1$2$6$1 extends FunctionReferenceImpl implements Function2<Integer, Integer, Unit> {
    DownloadsScreenKt$SharedDownloadsScreen$1$1$2$6$1(DownloadsViewModel downloadsViewModel) {
        super(2, downloadsViewModel, DownloadsViewModel.class, "toggleLanguageGroup", "toggleLanguageGroup(II)V", 0);
    }

    private void invoke(int p0, int p1) {
        ((DownloadsViewModel) ((CallableReference) this).receiver).toggleLanguageGroup(p0, p1);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        ((DownloadsViewModel) ((CallableReference) this).receiver).toggleLanguageGroup(((Number) p1).intValue(), ((Number) p2).intValue());
        return Unit.INSTANCE;
    }
}
