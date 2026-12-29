package com.darkdeveloper.kawaiianimes.ui.profile;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProfileScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileScreenKt$SharedProfileScreen$11$1$6$3$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class ProfileScreenKt$SharedProfileScreen$11$1$6$3$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    ProfileScreenKt$SharedProfileScreen$11$1$6$3$1(ProfileViewModel profileViewModel) {
        super(1, profileViewModel, ProfileViewModel.class, "revokePremiumDevice", "revokePremiumDevice(Ljava/lang/String;)V", 0);
    }

    private void invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((ProfileViewModel) ((CallableReference) this).receiver).revokePremiumDevice(p0);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        String str = (String) p1;
        Intrinsics.checkNotNullParameter(str, "p0");
        ((ProfileViewModel) ((CallableReference) this).receiver).revokePremiumDevice(str);
        return Unit.INSTANCE;
    }
}
