package com.darkdeveloper.kawaiianimes.ui.profile;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: DesktopProfileScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/DesktopProfileScreenKt$ProfileContent$appearanceCallbacks$3$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class DesktopProfileScreenKt$ProfileContent$appearanceCallbacks$3$1 extends FunctionReferenceImpl implements Function0<Unit> {
    private /* synthetic */ CoroutineScope $scope;
    private /* synthetic */ ProfileViewModel $viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopProfileScreenKt$ProfileContent$appearanceCallbacks$3$1(CoroutineScope $scope, ProfileViewModel $viewModel) {
        super(0, Intrinsics.Kotlin.class, "chooseAvatar", "ProfileContent$chooseAvatar(Lkotlinx/coroutines/CoroutineScope;Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileViewModel;)V", 0);
        this.$scope = $scope;
        this.$viewModel = $viewModel;
    }

    private void invoke() {
        BuildersKt.launch$default(this.$scope, (CoroutineContext) null, (CoroutineStart) null, new DesktopProfileScreenKt$ProfileContent$chooseAvatar$1(this.$viewModel, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m1638invoke() {
        BuildersKt.launch$default(this.$scope, (CoroutineContext) null, (CoroutineStart) null, new DesktopProfileScreenKt$ProfileContent$chooseAvatar$1(this.$viewModel, null), 3, (Object) null);
        return Unit.INSTANCE;
    }
}
