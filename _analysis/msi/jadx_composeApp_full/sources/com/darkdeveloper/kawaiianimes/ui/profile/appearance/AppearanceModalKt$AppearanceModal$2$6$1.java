package com.darkdeveloper.kawaiianimes.ui.profile.appearance;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: AppearanceModal.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceModalKt$AppearanceModal$2$6$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class AppearanceModalKt$AppearanceModal$2$6$1 extends FunctionReferenceImpl implements Function0<Unit> {
    AppearanceModalKt$AppearanceModal$2$6$1(AppearanceEditorState appearanceEditorState) {
        super(0, appearanceEditorState, AppearanceEditorState.class, "closePicker", "closePicker()V", 0);
    }

    private void invoke() {
        ((AppearanceEditorState) ((CallableReference) this).receiver).closePicker();
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m1719invoke() {
        ((AppearanceEditorState) ((CallableReference) this).receiver).closePicker();
        return Unit.INSTANCE;
    }
}
