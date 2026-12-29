package com.darkdeveloper.kawaiianimes.ui.settings;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.input.key.KeyEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DesktopSettingsScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/settings/DesktopSettingsScreenKt$DesktopSettingsScreen$4$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class DesktopSettingsScreenKt$DesktopSettingsScreen$4$1 extends FunctionReferenceImpl implements Function1<KeyEvent, Boolean> {
    private /* synthetic */ List<SettingsGroup> $groups;
    private /* synthetic */ String $activeId;
    private /* synthetic */ Function0<Unit> $leaveToRail;
    private /* synthetic */ Function0<Unit> $onBack;
    private /* synthetic */ MutableState<Boolean> $clearTarget$delegate;
    private /* synthetic */ MutableState<Boolean> $confirmFocused$delegate;
    private /* synthetic */ SettingsViewModel $viewModel;
    private /* synthetic */ MutableState<String> $focusedId$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopSettingsScreenKt$DesktopSettingsScreen$4$1(List<SettingsGroup> list, String $activeId, Function0<Unit> function0, Function0<Unit> function1, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, SettingsViewModel $viewModel, MutableState<String> mutableState3) {
        super(1, Intrinsics.Kotlin.class, "handleKey", "DesktopSettingsScreen$handleKey(Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingsViewModel;Landroidx/compose/runtime/MutableState;Ljava/lang/Object;)Z", 0);
        this.$groups = list;
        this.$activeId = $activeId;
        this.$leaveToRail = function0;
        this.$onBack = function1;
        this.$clearTarget$delegate = mutableState;
        this.$confirmFocused$delegate = mutableState2;
        this.$viewModel = $viewModel;
        this.$focusedId$delegate = mutableState3;
    }

    /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
    private Boolean m1812invokeZmokQxo(Object p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(DesktopSettingsScreenKt.access$DesktopSettingsScreen$handleKey(this.$groups, this.$activeId, this.$leaveToRail, this.$onBack, this.$clearTarget$delegate, this.$confirmFocused$delegate, this.$viewModel, this.$focusedId$delegate, p0));
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        Object obj = ((KeyEvent) p1).unbox-impl();
        Intrinsics.checkNotNullParameter(obj, "p0");
        return Boolean.valueOf(DesktopSettingsScreenKt.access$DesktopSettingsScreen$handleKey(this.$groups, this.$activeId, this.$leaveToRail, this.$onBack, this.$clearTarget$delegate, this.$confirmFocused$delegate, this.$viewModel, this.$focusedId$delegate, obj));
    }
}
