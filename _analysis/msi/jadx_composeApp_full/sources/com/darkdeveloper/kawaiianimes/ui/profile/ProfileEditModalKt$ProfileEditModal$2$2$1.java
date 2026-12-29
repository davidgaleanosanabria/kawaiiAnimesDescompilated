package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.input.key.KeyEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProfileEditModal.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileEditModalKt$ProfileEditModal$2$2$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class ProfileEditModalKt$ProfileEditModal$2$2$1 extends FunctionReferenceImpl implements Function1<KeyEvent, Boolean> {
    private /* synthetic */ boolean $loading;
    private /* synthetic */ Function0<Unit> $onDismiss;
    private /* synthetic */ boolean $canSave;
    private /* synthetic */ MutableIntState $index$delegate;
    private /* synthetic */ Function4<String, String, String, String, Unit> $onSave;
    private /* synthetic */ MutableState<String> $name$delegate;
    private /* synthetic */ String $currentName;
    private /* synthetic */ MutableState<String> $email$delegate;
    private /* synthetic */ String $currentEmail;
    private /* synthetic */ MutableState<String> $currentPassword$delegate;
    private /* synthetic */ MutableState<String> $password$delegate;
    private /* synthetic */ List<FocusRequester> $fields;
    private /* synthetic */ FocusRequester $panelFocus;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ProfileEditModalKt$ProfileEditModal$2$2$1(boolean $loading, Function0<Unit> function0, boolean $canSave, MutableIntState $index$delegate, Function4<? super String, ? super String, ? super String, ? super String, Unit> function4, MutableState<String> mutableState, String $currentName, MutableState<String> mutableState2, String $currentEmail, MutableState<String> mutableState3, MutableState<String> mutableState4, List<FocusRequester> list, FocusRequester $panelFocus) {
        super(1, Intrinsics.Kotlin.class, "handleKey", "ProfileEditModal$lambda$1$handleKey(ZLkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/MutableIntState;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/MutableState;Ljava/lang/String;Landroidx/compose/runtime/MutableState;Ljava/lang/String;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Ljava/util/List;Landroidx/compose/ui/focus/FocusRequester;Ljava/lang/Object;)Z", 0);
        this.$loading = $loading;
        this.$onDismiss = function0;
        this.$canSave = $canSave;
        this.$index$delegate = $index$delegate;
        this.$onSave = function4;
        this.$name$delegate = mutableState;
        this.$currentName = $currentName;
        this.$email$delegate = mutableState2;
        this.$currentEmail = $currentEmail;
        this.$currentPassword$delegate = mutableState3;
        this.$password$delegate = mutableState4;
        this.$fields = list;
        this.$panelFocus = $panelFocus;
    }

    /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
    private Boolean m1664invokeZmokQxo(Object p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(ProfileEditModalKt.ProfileEditModal$lambda$1$handleKey(this.$loading, this.$onDismiss, this.$canSave, this.$index$delegate, this.$onSave, this.$name$delegate, this.$currentName, this.$email$delegate, this.$currentEmail, this.$currentPassword$delegate, this.$password$delegate, this.$fields, this.$panelFocus, p0));
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        Object obj = ((KeyEvent) p1).unbox-impl();
        Intrinsics.checkNotNullParameter(obj, "p0");
        return Boolean.valueOf(ProfileEditModalKt.ProfileEditModal$lambda$1$handleKey(this.$loading, this.$onDismiss, this.$canSave, this.$index$delegate, this.$onSave, this.$name$delegate, this.$currentName, this.$email$delegate, this.$currentEmail, this.$currentPassword$delegate, this.$password$delegate, this.$fields, this.$panelFocus, obj));
    }
}
