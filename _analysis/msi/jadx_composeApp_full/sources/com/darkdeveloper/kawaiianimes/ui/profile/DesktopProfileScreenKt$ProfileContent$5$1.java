package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.input.key.KeyEvent;
import com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceCallbacks;
import com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceEditorState;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DesktopProfileScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/DesktopProfileScreenKt$ProfileContent$5$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class DesktopProfileScreenKt$ProfileContent$5$1 extends FunctionReferenceImpl implements Function1<KeyEvent, Boolean> {
    private /* synthetic */ AppearanceEditorState $editor;
    private /* synthetic */ AppearanceCallbacks $appearanceCallbacks;
    private /* synthetic */ boolean $premium;
    private /* synthetic */ MutableState<Boolean> $benefitsOpen$delegate;
    private /* synthetic */ MutableIntState $selectedBenefit$delegate;
    private /* synthetic */ MutableState<Boolean> $confirmLogout$delegate;
    private /* synthetic */ ProfileViewModel $viewModel;
    private /* synthetic */ MutableState<Boolean> $logoutConfirmFocused$delegate;
    private /* synthetic */ MutableState<Boolean> $devicesOpen$delegate;
    private /* synthetic */ State<PremiumSessionUiState> $premiumSession$delegate;
    private /* synthetic */ MutableState<DevicesCursor> $devicesCursor$delegate;
    private /* synthetic */ State<AppearanceEditState> $appearanceState$delegate;
    private /* synthetic */ State<EditState> $editState$delegate;
    private /* synthetic */ ProfileCursor $safeCursor;
    private /* synthetic */ Function0<Unit> $leaveToRail;
    private /* synthetic */ List<Integer> $sizes;
    private /* synthetic */ MutableState<ProfileCursor> $cursor$delegate;
    private /* synthetic */ List<ProfileAction> $actions;
    private /* synthetic */ ProfileNavigation $navigation;
    private /* synthetic */ List<ProfileShelf> $shelves;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    DesktopProfileScreenKt$ProfileContent$5$1(AppearanceEditorState $editor, AppearanceCallbacks $appearanceCallbacks, boolean $premium, MutableState<Boolean> mutableState, MutableIntState $selectedBenefit$delegate, MutableState<Boolean> mutableState2, ProfileViewModel $viewModel, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4, State<PremiumSessionUiState> state, MutableState<DevicesCursor> mutableState5, State<AppearanceEditState> state2, State<EditState> state3, ProfileCursor $safeCursor, Function0<Unit> function0, List<Integer> list, MutableState<ProfileCursor> mutableState6, List<? extends ProfileAction> list2, ProfileNavigation $navigation, List<ProfileShelf> list3) {
        super(1, Intrinsics.Kotlin.class, "handleKey", "ProfileContent$handleKey(Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceEditorState;Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceCallbacks;ZLandroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableIntState;Landroidx/compose/runtime/MutableState;Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileViewModel;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/State;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/State;Landroidx/compose/runtime/State;Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileCursor;Lkotlin/jvm/functions/Function0;Ljava/util/List;Landroidx/compose/runtime/MutableState;Ljava/util/List;Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileNavigation;Ljava/util/List;Ljava/lang/Object;)Z", 0);
        this.$editor = $editor;
        this.$appearanceCallbacks = $appearanceCallbacks;
        this.$premium = $premium;
        this.$benefitsOpen$delegate = mutableState;
        this.$selectedBenefit$delegate = $selectedBenefit$delegate;
        this.$confirmLogout$delegate = mutableState2;
        this.$viewModel = $viewModel;
        this.$logoutConfirmFocused$delegate = mutableState3;
        this.$devicesOpen$delegate = mutableState4;
        this.$premiumSession$delegate = state;
        this.$devicesCursor$delegate = mutableState5;
        this.$appearanceState$delegate = state2;
        this.$editState$delegate = state3;
        this.$safeCursor = $safeCursor;
        this.$leaveToRail = function0;
        this.$sizes = list;
        this.$cursor$delegate = mutableState6;
        this.$actions = list2;
        this.$navigation = $navigation;
        this.$shelves = list3;
    }

    /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
    private Boolean m1633invokeZmokQxo(Object p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(DesktopProfileScreenKt.access$ProfileContent$handleKey(this.$editor, this.$appearanceCallbacks, this.$premium, this.$benefitsOpen$delegate, this.$selectedBenefit$delegate, this.$confirmLogout$delegate, this.$viewModel, this.$logoutConfirmFocused$delegate, this.$devicesOpen$delegate, this.$premiumSession$delegate, this.$devicesCursor$delegate, this.$appearanceState$delegate, this.$editState$delegate, this.$safeCursor, this.$leaveToRail, this.$sizes, this.$cursor$delegate, this.$actions, this.$navigation, this.$shelves, p0));
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        Object obj = ((KeyEvent) p1).unbox-impl();
        Intrinsics.checkNotNullParameter(obj, "p0");
        return Boolean.valueOf(DesktopProfileScreenKt.access$ProfileContent$handleKey(this.$editor, this.$appearanceCallbacks, this.$premium, this.$benefitsOpen$delegate, this.$selectedBenefit$delegate, this.$confirmLogout$delegate, this.$viewModel, this.$logoutConfirmFocused$delegate, this.$devicesOpen$delegate, this.$premiumSession$delegate, this.$devicesCursor$delegate, this.$appearanceState$delegate, this.$editState$delegate, this.$safeCursor, this.$leaveToRail, this.$sizes, this.$cursor$delegate, this.$actions, this.$navigation, this.$shelves, obj));
    }
}
