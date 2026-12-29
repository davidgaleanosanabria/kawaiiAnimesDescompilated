package com.darkdeveloper.kawaiianimes.ui.profile;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: ProfileScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileScreenKt$SharedProfileScreen$11$1$6$2$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class ProfileScreenKt$SharedProfileScreen$11$1$6$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    ProfileScreenKt$SharedProfileScreen$11$1$6$2$1(ProfileViewModel profileViewModel) {
        super(0, profileViewModel, ProfileViewModel.class, "activatePremiumHere", "activatePremiumHere()V", 0);
    }

    private void invoke() {
        ((ProfileViewModel) ((CallableReference) this).receiver).activatePremiumHere();
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m1702invoke() {
        ((ProfileViewModel) ((CallableReference) this).receiver).activatePremiumHere();
        return Unit.INSTANCE;
    }
}
