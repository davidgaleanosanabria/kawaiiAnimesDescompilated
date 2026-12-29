package com.darkdeveloper.kawaiianimes.ui.profile;

import com.darkdeveloper.kawaiianimes.domain.model.ProfileAppearance;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DesktopProfileScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/DesktopProfileScreenKt$ProfileContent$appearanceCallbacks$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class DesktopProfileScreenKt$ProfileContent$appearanceCallbacks$1$1 extends FunctionReferenceImpl implements Function1<ProfileAppearance, Unit> {
    DesktopProfileScreenKt$ProfileContent$appearanceCallbacks$1$1(ProfileViewModel profileViewModel) {
        super(1, profileViewModel, ProfileViewModel.class, "saveAppearance", "saveAppearance(Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;)V", 0);
    }

    private void invoke(ProfileAppearance p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((ProfileViewModel) ((CallableReference) this).receiver).saveAppearance(p0);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        ProfileAppearance profileAppearance = (ProfileAppearance) p1;
        Intrinsics.checkNotNullParameter(profileAppearance, "p0");
        ((ProfileViewModel) ((CallableReference) this).receiver).saveAppearance(profileAppearance);
        return Unit.INSTANCE;
    }
}
