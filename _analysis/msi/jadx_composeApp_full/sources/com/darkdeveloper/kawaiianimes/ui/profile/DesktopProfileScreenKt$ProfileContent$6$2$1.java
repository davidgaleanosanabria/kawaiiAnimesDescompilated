package com.darkdeveloper.kawaiianimes.ui.profile;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: DesktopProfileScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/DesktopProfileScreenKt$ProfileContent$6$2$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class DesktopProfileScreenKt$ProfileContent$6$2$1 extends FunctionReferenceImpl implements Function4<String, String, String, String, Unit> {
    DesktopProfileScreenKt$ProfileContent$6$2$1(ProfileViewModel profileViewModel) {
        super(4, profileViewModel, ProfileViewModel.class, "updateProfile", "updateProfile(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", 0);
    }

    private void invoke(String p0, String p1, String p2, String p3) {
        ((ProfileViewModel) ((CallableReference) this).receiver).updateProfile(p0, p1, p2, p3);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
        ((ProfileViewModel) ((CallableReference) this).receiver).updateProfile((String) p1, (String) p2, (String) p3, (String) p4);
        return Unit.INSTANCE;
    }
}
