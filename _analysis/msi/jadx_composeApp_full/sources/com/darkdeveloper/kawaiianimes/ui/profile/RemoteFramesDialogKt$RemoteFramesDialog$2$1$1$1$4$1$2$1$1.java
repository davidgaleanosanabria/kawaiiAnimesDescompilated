package com.darkdeveloper.kawaiianimes.ui.profile;

import com.darkdeveloper.kawaiianimes.data.repository.RemoteFrameOption;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: RemoteFramesDialog.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/RemoteFramesDialogKt$RemoteFramesDialog$2$1$1$1$4$1$2$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final class RemoteFramesDialogKt$RemoteFramesDialog$2$1$1$1$4$1$2$1$1 implements Function0<Unit> {
    private /* synthetic */ Function1<String, Unit> $onSelect;
    private /* synthetic */ RemoteFrameOption $frame;

    /* JADX WARN: Multi-variable type inference failed */
    RemoteFramesDialogKt$RemoteFramesDialog$2$1$1$1$4$1$2$1$1(Function1<? super String, Unit> function1, RemoteFrameOption $frame) {
        this.$onSelect = function1;
        this.$frame = $frame;
    }

    private void invoke() {
        this.$onSelect.invoke(this.$frame.getId());
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m1708invoke() {
        this.$onSelect.invoke(this.$frame.getId());
        return Unit.INSTANCE;
    }
}
