package com.darkdeveloper.kawaiianimes.ui.episodes;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: LanguageSelectionScreen.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionScreen_desktopKt$LanguageSelectionScreen$4$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class LanguageSelectionScreen_desktopKt$LanguageSelectionScreen$4$1 extends FunctionReferenceImpl implements Function0<Unit> {
    LanguageSelectionScreen_desktopKt$LanguageSelectionScreen$4$1(LanguageSelectionViewModel languageSelectionViewModel) {
        super(0, languageSelectionViewModel, LanguageSelectionViewModel.class, "dismissDownloadMessage", "dismissDownloadMessage()V", 0);
    }

    private void invoke() {
        ((LanguageSelectionViewModel) ((CallableReference) this).receiver).dismissDownloadMessage();
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m1192invoke() {
        ((LanguageSelectionViewModel) ((CallableReference) this).receiver).dismissDownloadMessage();
        return Unit.INSTANCE;
    }
}
