package com.darkdeveloper.kawaiianimes.ui.downloads;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DownloadsScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadsScreenKt$SharedDownloadsScreen$1$1$2$4$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class DownloadsScreenKt$SharedDownloadsScreen$1$1$2$4$1 extends FunctionReferenceImpl implements Function1<DownloadsViewModel.DownloadFilter, Unit> {
    DownloadsScreenKt$SharedDownloadsScreen$1$1$2$4$1(DownloadsViewModel downloadsViewModel) {
        super(1, downloadsViewModel, DownloadsViewModel.class, "selectFilter", "selectFilter(Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadFilter;)V", 0);
    }

    private void invoke(DownloadsViewModel.DownloadFilter p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((DownloadsViewModel) ((CallableReference) this).receiver).selectFilter(p0);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        DownloadsViewModel.DownloadFilter downloadFilter = (DownloadsViewModel.DownloadFilter) p1;
        Intrinsics.checkNotNullParameter(downloadFilter, "p0");
        ((DownloadsViewModel) ((CallableReference) this).receiver).selectFilter(downloadFilter);
        return Unit.INSTANCE;
    }
}
