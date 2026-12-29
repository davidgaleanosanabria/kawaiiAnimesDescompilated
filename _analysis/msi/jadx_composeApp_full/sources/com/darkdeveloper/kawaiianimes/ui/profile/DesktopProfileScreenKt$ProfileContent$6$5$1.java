package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DesktopProfileScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/DesktopProfileScreenKt$ProfileContent$6$5$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class DesktopProfileScreenKt$ProfileContent$6$5$1 extends FunctionReferenceImpl implements Function0<Unit> {
    private /* synthetic */ MutableState<DevicesCursor> $devicesCursor$delegate;
    private /* synthetic */ ProfileViewModel $viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopProfileScreenKt$ProfileContent$6$5$1(MutableState<DevicesCursor> mutableState, ProfileViewModel $viewModel) {
        super(0, Intrinsics.Kotlin.class, "revokeConfirming", "ProfileContent$revokeConfirming(Landroidx/compose/runtime/MutableState;Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileViewModel;)V", 0);
        this.$devicesCursor$delegate = mutableState;
        this.$viewModel = $viewModel;
    }

    private void invoke() {
        DesktopProfileScreenKt.ProfileContent$revokeConfirming(this.$devicesCursor$delegate, this.$viewModel);
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m1636invoke() {
        DesktopProfileScreenKt.ProfileContent$revokeConfirming(this.$devicesCursor$delegate, this.$viewModel);
        return Unit.INSTANCE;
    }
}
