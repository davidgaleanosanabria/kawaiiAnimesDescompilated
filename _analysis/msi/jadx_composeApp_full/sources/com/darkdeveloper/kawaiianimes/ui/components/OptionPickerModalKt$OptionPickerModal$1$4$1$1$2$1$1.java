package com.darkdeveloper.kawaiianimes.ui.components;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: OptionPickerModal.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/OptionPickerModalKt$OptionPickerModal$1$4$1$1$2$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final class OptionPickerModalKt$OptionPickerModal$1$4$1$1$2$1$1 implements Function0<Unit> {
    private /* synthetic */ Function1<Integer, Unit> $onPick;
    private /* synthetic */ int $index;

    /* JADX WARN: Multi-variable type inference failed */
    OptionPickerModalKt$OptionPickerModal$1$4$1$1$2$1$1(Function1<? super Integer, Unit> function1, int $index) {
        this.$onPick = function1;
        this.$index = $index;
    }

    private void invoke() {
        this.$onPick.invoke(Integer.valueOf(this.$index));
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m987invoke() {
        this.$onPick.invoke(Integer.valueOf(this.$index));
        return Unit.INSTANCE;
    }
}
