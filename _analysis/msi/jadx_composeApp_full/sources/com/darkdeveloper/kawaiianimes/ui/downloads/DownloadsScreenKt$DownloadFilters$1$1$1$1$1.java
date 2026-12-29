package com.darkdeveloper.kawaiianimes.ui.downloads;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: DownloadsScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadsScreenKt$DownloadFilters$1$1$1$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final class DownloadsScreenKt$DownloadFilters$1$1$1$1$1 implements Function0<Unit> {
    private /* synthetic */ Function1<DownloadsViewModel.DownloadFilter, Unit> $onSelected;
    private /* synthetic */ DownloadsViewModel.DownloadFilter $filter;

    /* JADX WARN: Multi-variable type inference failed */
    DownloadsScreenKt$DownloadFilters$1$1$1$1$1(Function1<? super DownloadsViewModel.DownloadFilter, Unit> function1, DownloadsViewModel.DownloadFilter $filter) {
        this.$onSelected = function1;
        this.$filter = $filter;
    }

    private void invoke() {
        this.$onSelected.invoke(this.$filter);
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m1118invoke() {
        this.$onSelected.invoke(this.$filter);
        return Unit.INSTANCE;
    }
}
