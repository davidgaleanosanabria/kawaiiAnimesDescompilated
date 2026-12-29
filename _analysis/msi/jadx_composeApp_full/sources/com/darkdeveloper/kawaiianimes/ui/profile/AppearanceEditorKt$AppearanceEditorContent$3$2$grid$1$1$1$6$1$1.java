package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.MutableState;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAppearance;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: AppearanceEditor.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/AppearanceEditorKt$AppearanceEditorContent$3$2$grid$1$1$1$6$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final class AppearanceEditorKt$AppearanceEditorContent$3$2$grid$1$1$1$6$1$1 implements Function0<Unit> {
    private /* synthetic */ ProfileFrameOption $option;
    private /* synthetic */ MutableState<ProfileAppearance> $draft$delegate;

    AppearanceEditorKt$AppearanceEditorContent$3$2$grid$1$1$1$6$1$1(ProfileFrameOption $option, MutableState<ProfileAppearance> mutableState) {
        this.$option = $option;
        this.$draft$delegate = mutableState;
    }

    private void invoke() {
        this.$draft$delegate.setValue(ProfileAppearance.copy$default$42ed7c4f(AppearanceEditorKt.AppearanceEditorContent$lambda$3(this.$draft$delegate), this.$option.getId(), null, null, null, false, 30));
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m1595invoke() {
        this.$draft$delegate.setValue(ProfileAppearance.copy$default$42ed7c4f(AppearanceEditorKt.AppearanceEditorContent$lambda$3(this.$draft$delegate), this.$option.getId(), null, null, null, false, 30));
        return Unit.INSTANCE;
    }
}
