package com.darkdeveloper.kawaiianimes.ui.downloads;

import com.darkdeveloper.kawaiianimes.domain.model.DownloadedEpisode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: DownloadsScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadsScreenKt$DownloadsListContent$1$1$1$4$2$3$3$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final class DownloadsScreenKt$DownloadsListContent$1$1$1$4$2$3$3$1 implements Function0<Unit> {
    private /* synthetic */ Function1<String, Unit> $onResume;
    private /* synthetic */ DownloadedEpisode $download;

    /* JADX WARN: Multi-variable type inference failed */
    DownloadsScreenKt$DownloadsListContent$1$1$1$4$2$3$3$1(Function1<? super String, Unit> function1, DownloadedEpisode $download) {
        this.$onResume = function1;
        this.$download = $download;
    }

    private void invoke() {
        this.$onResume.invoke(this.$download.getId());
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m1122invoke() {
        this.$onResume.invoke(this.$download.getId());
        return Unit.INSTANCE;
    }
}
