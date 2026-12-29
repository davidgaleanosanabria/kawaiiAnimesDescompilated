package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProfileEditModal.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileEditModalKt$ProfileEditModal$2$5$10$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class ProfileEditModalKt$ProfileEditModal$2$5$10$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    private /* synthetic */ Function4<String, String, String, String, Unit> $onSave;
    private /* synthetic */ MutableState<String> $name$delegate;
    private /* synthetic */ String $currentName;
    private /* synthetic */ MutableState<String> $email$delegate;
    private /* synthetic */ String $currentEmail;
    private /* synthetic */ MutableState<String> $currentPassword$delegate;
    private /* synthetic */ MutableState<String> $password$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ProfileEditModalKt$ProfileEditModal$2$5$10$1$1(Function4<? super String, ? super String, ? super String, ? super String, Unit> function4, MutableState<String> mutableState, String $currentName, MutableState<String> mutableState2, String $currentEmail, MutableState<String> mutableState3, MutableState<String> mutableState4) {
        super(0, Intrinsics.Kotlin.class, "save", "ProfileEditModal$lambda$1$save(Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/MutableState;Ljava/lang/String;Landroidx/compose/runtime/MutableState;Ljava/lang/String;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;)V", 0);
        this.$onSave = function4;
        this.$name$delegate = mutableState;
        this.$currentName = $currentName;
        this.$email$delegate = mutableState2;
        this.$currentEmail = $currentEmail;
        this.$currentPassword$delegate = mutableState3;
        this.$password$delegate = mutableState4;
    }

    private void invoke() {
        ProfileEditModalKt.ProfileEditModal$lambda$1$save(this.$onSave, this.$name$delegate, this.$currentName, this.$email$delegate, this.$currentEmail, this.$currentPassword$delegate, this.$password$delegate);
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ Object m1665invoke() {
        ProfileEditModalKt.ProfileEditModal$lambda$1$save(this.$onSave, this.$name$delegate, this.$currentName, this.$email$delegate, this.$currentEmail, this.$currentPassword$delegate, this.$password$delegate);
        return Unit.INSTANCE;
    }
}
