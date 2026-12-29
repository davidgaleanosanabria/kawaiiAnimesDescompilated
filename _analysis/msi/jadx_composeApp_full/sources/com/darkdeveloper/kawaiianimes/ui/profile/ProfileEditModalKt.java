package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.IntState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopScreenModalKt;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopShapes;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopTextFieldKt;
import com.darkdeveloper.kawaiianimes.utils.User32;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ProfileEditModal.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileEditModalKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000^\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u001aÔ\u0001\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\b2h\u0010\f\u001ad\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u000f\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0011\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00040\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00142\u0011\u0010\u0015\u001a\r\u0012\u0004\u0012\u00020\u00040\u0014¢\u0006\u0002\b\u0016H\u0001b\u0002\b\u0016b\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a¢\u0006\u0002\u0010\u0017\u001aa\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00062\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u00142\u0006\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020\u0006H\u0003b\u0002\b\u0016b\f\b&\u0012\b\b'\u0012\u0004\b\b((¢\u0006\u0004\b$\u0010%\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010)\u001a\u00020*X\u0082\u0004¢\u0006\u0004\n\u0002\u0010+\"\u000e\u0010,\u001a\u00020-X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010.\u001a\u00020-X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010/\u001a\u00020-X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u00100\u001a\u00020-X\u0082T¢\u0006\u0002\n\u0000¨\u00061²\u0006\n\u0010\u000f\u001a\u00020\bX\u008a\u008e\u0002²\u0006\n\u0010\u0010\u001a\u00020\bX\u008a\u008e\u0002²\u0006\n\u0010\u0011\u001a\u00020\bX\u008a\u008e\u0002²\u0006\n\u0010\u0012\u001a\u00020\bX\u008a\u008e\u0002²\u0006\n\u00102\u001a\u00020-X\u008a\u008e\u0002"}, d2 = {"Accent", "Landroidx/compose/ui/graphics/Color;", "J", "ProfileEditModal", "", "visible", "", "currentName", "", "currentEmail", "loading", "error", "onSave", "Lkotlin/Function4;", "Lkotlin/ParameterName;", "name", "email", "currentPassword", "password", "onDismiss", "Lkotlin/Function0;", "extra", "Landroidx/compose/runtime/Composable;", "(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]", "ModalAction", "label", "background", "enabled", "focused", "onClick", "modifier", "Landroidx/compose/ui/Modifier;", "busy", "ModalAction-oC9nPe0", "(Ljava/lang/String;JZZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "PANEL_WIDTH", "Landroidx/compose/ui/unit/Dp;", "F", "FIELD_COUNT", "", "CANCEL_INDEX", "SAVE_INDEX", "LAST_INDEX", "KawaiiAnimesKMP:composeApp", "index"})
@SourceDebugExtension({"SMAP\nProfileEditModal.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileEditModal.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileEditModalKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 8 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,207:1\n1047#2,6:208\n1047#2,6:216\n1047#2,6:273\n1047#2,6:279\n1047#2,6:285\n1047#2,6:291\n1047#2,6:297\n1047#2,6:303\n1047#2,6:309\n1047#2,6:315\n1047#2,6:321\n1047#2,6:329\n1047#2,6:368\n1047#2,6:374\n1047#2,6:380\n1047#2,6:386\n1047#2,6:424\n142#3:214\n142#3:215\n142#3:222\n142#3:223\n142#3:252\n142#3:327\n142#3:328\n142#3:335\n142#3:336\n142#3:392\n142#3:438\n99#4,6:224\n106#4:256\n99#4:393\n97#4,8:394\n106#4:433\n81#5,6:230\n88#5,6:245\n96#5:255\n81#5,6:346\n88#5,6:361\n81#5,6:402\n88#5,6:417\n96#5:432\n96#5:436\n402#6,9:236\n411#6:251\n412#6,2:253\n402#6,9:352\n411#6:367\n402#6,9:408\n411#6:423\n412#6,2:430\n412#6,2:434\n85#7:257\n117#7,2:258\n85#7:260\n117#7,2:261\n85#7:263\n117#7,2:264\n85#7:266\n117#7,2:267\n78#8:269\n111#8,2:270\n1#9:272\n87#10:337\n85#10,8:338\n94#10:437\n*S KotlinDebug\n*F\n+ 1 ProfileEditModal.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileEditModalKt\n*L\n75#1:208,6\n192#1:216,6\n76#1:273,6\n77#1:279,6\n78#1:285,6\n79#1:291,6\n83#1:297,6\n84#1:303,6\n85#1:309,6\n92#1:315,6\n160#1:321,6\n166#1:329,6\n171#1:368,6\n172#1:374,6\n173#1:380,6\n174#1:386,6\n179#1:424,6\n189#1:214\n191#1:215\n193#1:222\n194#1:223\n197#1:252\n162#1:327\n165#1:328\n167#1:335\n168#1:336\n177#1:392\n202#1:438\n187#1:224,6\n187#1:256\n177#1:393\n177#1:394,8\n177#1:433\n187#1:230,6\n187#1:245,6\n187#1:255\n156#1:346,6\n156#1:361,6\n177#1:402,6\n177#1:417,6\n177#1:432\n156#1:436\n187#1:236,9\n187#1:251\n187#1:253,2\n156#1:352,9\n156#1:367\n177#1:408,9\n177#1:423\n177#1:430,2\n156#1:434,2\n76#1:257\n76#1:258,2\n77#1:260\n77#1:261,2\n78#1:263\n78#1:264,2\n79#1:266\n79#1:267,2\n85#1:269\n85#1:270,2\n156#1:337\n156#1:338,8\n156#1:437\n*E\n"})
public final class ProfileEditModalKt {
    private static final long Accent = ColorKt.Color(4282557941L);
    private static final float PANEL_WIDTH = Dp.constructor-impl(440.0f);
    private static final int FIELD_COUNT = 4;
    private static final int CANCEL_INDEX = 4;
    private static final int SAVE_INDEX = 5;
    private static final int LAST_INDEX = 5;

    private static final Unit ProfileEditModal$lambda$2(boolean $visible, String $currentName, String $currentEmail, boolean $loading, String $error, Function4 $onSave, Function0 $onDismiss, Function2 $extra, int $$changed, Composer $composer, int $force) {
        ProfileEditModal($visible, $currentName, $currentEmail, $loading, $error, $onSave, $onDismiss, $extra, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit ModalAction_oC9nPe0$lambda$2(String $label, long $background, boolean $enabled, boolean $focused, Function0 $onClick, Modifier $modifier, boolean $busy, int $$changed, int $$default, Composer $composer, int $force) {
        m1662ModalActionoC9nPe0($label, $background, $enabled, $focused, $onClick, $modifier, $busy, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    @FunctionKeyMeta(key = -1952949189, startOffset = 2961, endOffset = 8937)
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    public static final void ProfileEditModal(boolean visible, String currentName, String currentEmail, boolean loading, String error, Function4<? super String, ? super String, ? super String, ? super String, Unit> function4, Function0<Unit> function0, Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter(currentName, "currentName");
        Intrinsics.checkNotNullParameter(currentEmail, "currentEmail");
        Intrinsics.checkNotNullParameter(function4, "onSave");
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        Intrinsics.checkNotNullParameter(function2, "extra");
        Composer $composer2 = $composer.startRestartGroup(-1952949189);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(visible) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(currentName) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(currentEmail) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(loading) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changed(error) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer2.changedInstance(function4) ? 131072 : 65536;
        }
        if (($changed & 1572864) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 1048576 : 524288;
        }
        if (($changed & User32.WS_CAPTION) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 8388608 : 4194304;
        }
        if (!$composer2.shouldExecute(($dirty & 4793491) != 4793490, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1952949189, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileEditModal (ProfileEditModal.kt:73)");
            }
            boolean z = visible;
            boolean invalid$iv = (($dirty & 7168) == 2048) | (($dirty & 3670016) == 1048576);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object it$iv2 = () -> {
                    return ProfileEditModal$lambda$0$0(r0, r1);
                };
                z = z;
                $composer2.updateRememberedValue(it$iv2);
                obj = it$iv2;
            } else {
                obj = it$iv;
            }
            DesktopScreenModalKt.ModalScrim(z, (Function0) obj, SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), ComposableLambdaKt.rememberComposableLambda(788639012, true, (v7, v8) -> {
                return ProfileEditModal$lambda$1(r5, r6, r7, r8, r9, r10, r11, v7, v8);
            }, $composer2, 54), $composer2, 3456 | (14 & $dirty), 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                return ProfileEditModal$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
            });
        }
    }

    private static final Unit ProfileEditModal$lambda$0$0(boolean $loading, Function0 $onDismiss) {
        if (!$loading) {
            $onDismiss.invoke();
        }
        return Unit.INSTANCE;
    }

    private static final String ProfileEditModal$lambda$1$1(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    /* JADX WARN: Code duplicated, block: B:37:0x013f  */
    /* JADX WARN: Code duplicated, block: B:46:0x017b  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 788639012, startOffset = 3374, endOffset = 8935)
    @Composable
    private static final Unit ProfileEditModal$lambda$1(String $currentEmail, String $currentName, boolean $loading, Function0 $onDismiss, Function4 $onSave, String $error, Function2 $extra, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        String str;
        String str2;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        Object obj11;
        Object obj12;
        Object obj13;
        Object obj14;
        Object obj15;
        Object obj16;
        Object obj17;
        Object obj18;
        Object obj19;
        Object obj20;
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(788639012, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileEditModal.<anonymous> (ProfileEditModal.kt:75)");
            }
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default($currentName, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            MutableState name$delegate = (MutableState) obj;
            Object it$iv2 = $composer.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default($currentEmail, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            MutableState email$delegate = (MutableState) obj2;
            Object it$iv3 = $composer.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv3;
            }
            MutableState currentPassword$delegate = (MutableState) obj3;
            Object it$iv4 = $composer.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer.updateRememberedValue(value$iv4);
                obj4 = value$iv4;
            } else {
                obj4 = it$iv4;
            }
            MutableState password$delegate = (MutableState) obj4;
            if (Intrinsics.areEqual(ProfileEditModal$lambda$1$4(email$delegate), $currentEmail)) {
                str = null;
            } else if (!StringsKt.isBlank(ProfileEditModal$lambda$1$4(email$delegate))) {
                ProfileForm profileForm = ProfileForm.INSTANCE;
                if (ProfileForm.emailValid(ProfileEditModal$lambda$1$4(email$delegate))) {
                    str = null;
                } else {
                    str = "Correo no válido";
                }
            } else {
                str = null;
            }
            String emailError = str;
            if (ProfileEditModal$lambda$1$10(password$delegate).length() > 0) {
                int length = ProfileEditModal$lambda$1$10(password$delegate).length();
                ProfileForm profileForm2 = ProfileForm.INSTANCE;
                if (length < ProfileForm.getMIN_PASSWORD()) {
                    ProfileForm profileForm3 = ProfileForm.INSTANCE;
                    str2 = "Mínimo " + ProfileForm.getMIN_PASSWORD() + " caracteres";
                } else {
                    str2 = null;
                }
            } else {
                str2 = null;
            }
            String passwordError = str2;
            boolean canSave = ProfileForm.INSTANCE.canSave(ProfileEditModal$lambda$1$1(name$delegate), ProfileEditModal$lambda$1$4(email$delegate), ProfileEditModal$lambda$1$7(currentPassword$delegate), ProfileEditModal$lambda$1$10(password$delegate), TuplesKt.to($currentName, $currentEmail), $loading);
            Object it$iv5 = $composer.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                ArrayList arrayList = new ArrayList(4);
                for (int i = 0; i < 4; i++) {
                    arrayList.add(new FocusRequester());
                }
                ArrayList value$iv5 = arrayList;
                $composer.updateRememberedValue(value$iv5);
                obj5 = value$iv5;
            } else {
                obj5 = it$iv5;
            }
            List fields = (List) obj5;
            Object objRememberedValue = $composer.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object value$iv6 = new FocusRequester();
                $composer.updateRememberedValue(value$iv6);
                obj6 = value$iv6;
            } else {
                obj6 = objRememberedValue;
            }
            FocusRequester panelFocus = (FocusRequester) obj6;
            Object it$iv6 = $composer.rememberedValue();
            if (it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv7 = SnapshotIntStateKt.mutableIntStateOf(0);
                $composer.updateRememberedValue(value$iv7);
                obj7 = value$iv7;
            } else {
                obj7 = it$iv6;
            }
            MutableIntState index$delegate = (MutableIntState) obj7;
            Unit unit = Unit.INSTANCE;
            boolean invalid$iv = $composer.changedInstance(fields);
            Object it$iv7 = $composer.rememberedValue();
            if (invalid$iv || it$iv7 == Composer.Companion.getEmpty()) {
                Object value$iv8 = (Function2) new ProfileEditModalKt$ProfileEditModal$2$1$1(index$delegate, fields, panelFocus, null);
                unit = unit;
                $composer.updateRememberedValue(value$iv8);
                obj8 = value$iv8;
            } else {
                obj8 = it$iv7;
            }
            EffectsKt.LaunchedEffect(unit, (Function2) obj8, $composer, 6);
            Modifier modifierFocusable$default = FocusableKt.focusable$default(FocusRequesterModifierKt.focusRequester(Modifier.Companion, panelFocus), false, (MutableInteractionSource) null, 3, (Object) null);
            boolean invalid$iv2 = $composer.changed($loading) | $composer.changed($onDismiss) | $composer.changedInstance(fields) | $composer.changed(canSave) | $composer.changed($onSave) | $composer.changed($currentName) | $composer.changed($currentEmail);
            Object it$iv8 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv8 == Composer.Companion.getEmpty()) {
                Object value$iv9 = (KFunction) new ProfileEditModalKt$ProfileEditModal$2$2$1($loading, $onDismiss, canSave, index$delegate, $onSave, name$delegate, $currentName, email$delegate, $currentEmail, currentPassword$delegate, password$delegate, fields, panelFocus);
                modifierFocusable$default = modifierFocusable$default;
                $composer.updateRememberedValue(value$iv9);
                obj9 = value$iv9;
            } else {
                obj9 = it$iv8;
            }
            Modifier modifier = SizeKt.width-3ABfNKs(KeyInputModifierKt.onPreviewKeyEvent(modifierFocusable$default, (KFunction) obj9), PANEL_WIDTH);
            float f = Dp.constructor-impl(36.0f);
            DesktopShapes desktopShapes = DesktopShapes.INSTANCE;
            Modifier modifier2 = ShadowKt.shadow-s4CzXII$default(modifier, f, DesktopShapes.getModal(), false, Color.Companion.getBlack-0d7_KjU(), Accent, 4, (Object) null);
            DesktopShapes desktopShapes2 = DesktopShapes.INSTANCE;
            Modifier modifierBackground$default = BackgroundKt.background$default(ClipKt.clip(modifier2, DesktopShapes.getModal()), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4280098087L)), Color.box-impl(ColorKt.Color(4279308568L))}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null);
            float f2 = Dp.constructor-impl(1.0f);
            long j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            DesktopShapes desktopShapes3 = DesktopShapes.INSTANCE;
            Modifier modifier3 = BorderKt.border-xT4_qwU(modifierBackground$default, f2, j, DesktopShapes.getModal());
            Object it$iv9 = $composer.rememberedValue();
            if (it$iv9 == Composer.Companion.getEmpty()) {
                Object value$iv10 = InteractionSourceKt.MutableInteractionSource();
                modifier3 = modifier3;
                $composer.updateRememberedValue(value$iv10);
                obj10 = value$iv10;
            } else {
                obj10 = it$iv9;
            }
            MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) obj10;
            Indication indication = null;
            boolean z = false;
            String str3 = null;
            Role role = null;
            Object it$iv10 = $composer.rememberedValue();
            if (it$iv10 == Composer.Companion.getEmpty()) {
                Modifier modifier4 = modifier3;
                Object value$iv11 = ProfileEditModalKt::ProfileEditModal$lambda$1$26$0;
                modifier3 = modifier4;
                mutableInteractionSource = mutableInteractionSource;
                indication = null;
                z = false;
                str3 = null;
                role = null;
                $composer.updateRememberedValue(value$iv11);
                obj11 = value$iv11;
            } else {
                obj11 = it$iv10;
            }
            Modifier modifier$iv = PaddingKt.padding-3ABfNKs(ClickableKt.clickable-O2vRcR0$default(modifier3, mutableInteractionSource, indication, z, str3, role, (Function0) obj11, 28, (Object) null), Dp.constructor-impl(28.0f));
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 6);
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk("Editar perfil", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(22), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 1597830, 0, 262058);
            String str4 = "Nombre de usuario";
            String strProfileEditModal$lambda$1$1 = ProfileEditModal$lambda$1$1(name$delegate);
            Object objRememberedValue2 = $composer.rememberedValue();
            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                Object value$iv12 = (v1) -> {
                    return ProfileEditModal$lambda$1$27$0$0(r0, v1);
                };
                str4 = "Nombre de usuario";
                strProfileEditModal$lambda$1$1 = strProfileEditModal$lambda$1$1;
                $composer.updateRememberedValue(value$iv12);
                obj12 = value$iv12;
            } else {
                obj12 = objRememberedValue2;
            }
            Function1 function1 = (Function1) obj12;
            Modifier modifier5 = null;
            boolean z2 = false;
            String str5 = null;
            boolean z3 = !$loading;
            FocusRequester focusRequester = (FocusRequester) fields.get(0);
            Function0 function0 = null;
            Object objRememberedValue3 = $composer.rememberedValue();
            if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                String str6 = str4;
                Object value$iv13 = (v1) -> {
                    return ProfileEditModal$lambda$1$27$1$0(r0, v1);
                };
                str4 = str6;
                strProfileEditModal$lambda$1$1 = strProfileEditModal$lambda$1$1;
                function1 = function1;
                modifier5 = null;
                z2 = false;
                str5 = null;
                z3 = z3;
                focusRequester = focusRequester;
                function0 = null;
                $composer.updateRememberedValue(value$iv13);
                obj13 = value$iv13;
            } else {
                obj13 = objRememberedValue3;
            }
            DesktopTextFieldKt.DesktopTextField(str4, strProfileEditModal$lambda$1$1, function1, modifier5, z2, str5, z3, focusRequester, function0, (Function1) obj13, $composer, 805306758, 312);
            String str7 = "Correo electrónico";
            String strProfileEditModal$lambda$1$4 = ProfileEditModal$lambda$1$4(email$delegate);
            Object objRememberedValue4 = $composer.rememberedValue();
            if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                Object value$iv14 = (v1) -> {
                    return ProfileEditModal$lambda$1$27$2$0(r0, v1);
                };
                str7 = "Correo electrónico";
                strProfileEditModal$lambda$1$4 = strProfileEditModal$lambda$1$4;
                $composer.updateRememberedValue(value$iv14);
                obj14 = value$iv14;
            } else {
                obj14 = objRememberedValue4;
            }
            Function1 function2 = (Function1) obj14;
            Modifier modifier6 = null;
            boolean z4 = false;
            String str8 = emailError;
            boolean z5 = !$loading;
            FocusRequester focusRequester2 = (FocusRequester) fields.get(1);
            Function0 function3 = null;
            Object objRememberedValue5 = $composer.rememberedValue();
            if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                String str9 = str7;
                Object value$iv15 = (v1) -> {
                    return ProfileEditModal$lambda$1$27$3$0(r0, v1);
                };
                str7 = str9;
                strProfileEditModal$lambda$1$4 = strProfileEditModal$lambda$1$4;
                function2 = function2;
                modifier6 = null;
                z4 = false;
                str8 = str8;
                z5 = z5;
                focusRequester2 = focusRequester2;
                function3 = null;
                $composer.updateRememberedValue(value$iv15);
                obj15 = value$iv15;
            } else {
                obj15 = objRememberedValue5;
            }
            DesktopTextFieldKt.DesktopTextField(str7, strProfileEditModal$lambda$1$4, function2, modifier6, z4, str8, z5, focusRequester2, function3, (Function1) obj15, $composer, 805306758, 280);
            String str10 = "Contraseña actual";
            String strProfileEditModal$lambda$1$7 = ProfileEditModal$lambda$1$7(currentPassword$delegate);
            Object objRememberedValue6 = $composer.rememberedValue();
            if (objRememberedValue6 == Composer.Companion.getEmpty()) {
                Object value$iv16 = (v1) -> {
                    return ProfileEditModal$lambda$1$27$4$0(r0, v1);
                };
                str10 = "Contraseña actual";
                strProfileEditModal$lambda$1$7 = strProfileEditModal$lambda$1$7;
                $composer.updateRememberedValue(value$iv16);
                obj16 = value$iv16;
            } else {
                obj16 = objRememberedValue6;
            }
            Function1 function4 = (Function1) obj16;
            Modifier modifier7 = null;
            boolean z6 = true;
            String str11 = null;
            boolean z7 = !$loading;
            FocusRequester focusRequester3 = (FocusRequester) fields.get(2);
            Function0 function5 = null;
            Object objRememberedValue7 = $composer.rememberedValue();
            if (objRememberedValue7 == Composer.Companion.getEmpty()) {
                String str12 = str10;
                Object value$iv17 = (v1) -> {
                    return ProfileEditModal$lambda$1$27$5$0(r0, v1);
                };
                str10 = str12;
                strProfileEditModal$lambda$1$7 = strProfileEditModal$lambda$1$7;
                function4 = function4;
                modifier7 = null;
                z6 = true;
                str11 = null;
                z7 = z7;
                focusRequester3 = focusRequester3;
                function5 = null;
                $composer.updateRememberedValue(value$iv17);
                obj17 = value$iv17;
            } else {
                obj17 = objRememberedValue7;
            }
            DesktopTextFieldKt.DesktopTextField(str10, strProfileEditModal$lambda$1$7, function4, modifier7, z6, str11, z7, focusRequester3, function5, (Function1) obj17, $composer, 805331334, 296);
            String str13 = "Contraseña nueva";
            String strProfileEditModal$lambda$1$10 = ProfileEditModal$lambda$1$10(password$delegate);
            Object objRememberedValue8 = $composer.rememberedValue();
            if (objRememberedValue8 == Composer.Companion.getEmpty()) {
                Object value$iv18 = (v1) -> {
                    return ProfileEditModal$lambda$1$27$6$0(r0, v1);
                };
                str13 = "Contraseña nueva";
                strProfileEditModal$lambda$1$10 = strProfileEditModal$lambda$1$10;
                $composer.updateRememberedValue(value$iv18);
                obj18 = value$iv18;
            } else {
                obj18 = objRememberedValue8;
            }
            Function1 function6 = (Function1) obj18;
            Modifier modifier8 = null;
            boolean z8 = true;
            String str14 = passwordError;
            boolean z9 = !$loading;
            FocusRequester focusRequester4 = (FocusRequester) fields.get(3);
            Function0 function7 = null;
            Object objRememberedValue9 = $composer.rememberedValue();
            if (objRememberedValue9 == Composer.Companion.getEmpty()) {
                String str15 = str13;
                Object value$iv19 = (v1) -> {
                    return ProfileEditModal$lambda$1$27$7$0(r0, v1);
                };
                str13 = str15;
                strProfileEditModal$lambda$1$10 = strProfileEditModal$lambda$1$10;
                function6 = function6;
                modifier8 = null;
                z8 = true;
                str14 = str14;
                z9 = z9;
                focusRequester4 = focusRequester4;
                function7 = null;
                $composer.updateRememberedValue(value$iv19);
                obj19 = value$iv19;
            } else {
                obj19 = objRememberedValue9;
            }
            DesktopTextFieldKt.DesktopTextField(str13, strProfileEditModal$lambda$1$10, function6, modifier8, z8, str14, z9, focusRequester4, function7, (Function1) obj19, $composer, 805331334, 264);
            if ($error == null) {
                $composer.startReplaceGroup(-342263062);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-342263061);
                TextKt.Text-Nvy7gAk($error, (Modifier) null, ColorKt.Color(4293874512L), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 24960, 0, 262122);
                Unit unit2 = Unit.INSTANCE;
                $composer.endReplaceGroup();
                Unit unit3 = Unit.INSTANCE;
            }
            $extra.invoke($composer, 0);
            Modifier modifier$iv2 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(6.0f), 0.0f, 0.0f, 13, (Object) null);
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, 6);
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv2);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            RowScope $this$ProfileEditModal_u24lambda_u241_u2427_u249 = RowScopeInstance.INSTANCE;
            m1662ModalActionoC9nPe0("Cancelar", Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), !$loading, ProfileEditModal$lambda$1$15(index$delegate) == 4, $onDismiss, RowScope.weight$default($this$ProfileEditModal_u24lambda_u241_u2427_u249, Modifier.Companion, 1.0f, false, 2, (Object) null), false, $composer, 54, 64);
            String str16 = $loading ? "Guardando…" : "Guardar";
            long j2 = Accent;
            boolean z10 = canSave;
            boolean z11 = ProfileEditModal$lambda$1$15(index$delegate) == 5;
            boolean invalid$iv3 = $composer.changed($onSave) | $composer.changed($currentName) | $composer.changed($currentEmail);
            Object it$iv11 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv11 == Composer.Companion.getEmpty()) {
                String str17 = str16;
                Object value$iv20 = (KFunction) new ProfileEditModalKt$ProfileEditModal$2$5$10$1$1($onSave, name$delegate, $currentName, email$delegate, $currentEmail, currentPassword$delegate, password$delegate);
                str16 = str17;
                j2 = j2;
                z10 = z10;
                z11 = z11;
                $composer.updateRememberedValue(value$iv20);
                obj20 = value$iv20;
            } else {
                obj20 = it$iv11;
            }
            m1662ModalActionoC9nPe0(str16, j2, z10, z11, (KFunction) obj20, RowScope.weight$default($this$ProfileEditModal_u24lambda_u241_u2427_u249, Modifier.Companion, 1.0f, false, 2, (Object) null), $loading, $composer, 48, 0);
            $composer.endNode();
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final String ProfileEditModal$lambda$1$4(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final String ProfileEditModal$lambda$1$7(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final String ProfileEditModal$lambda$1$10(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final int ProfileEditModal$lambda$1$15(MutableIntState $index$delegate) {
        return ((IntState) $index$delegate).getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProfileEditModal$lambda$1$focusAt(MutableIntState index$delegate, List<FocusRequester> list, FocusRequester panelFocus, int target) {
        index$delegate.setIntValue(RangesKt.coerceIn(target, 0, 5));
        if (ProfileEditModal$lambda$1$15(index$delegate) < 4) {
            try {
                Result.Companion companion = Result.Companion;
                Result.constructor-impl(Boolean.valueOf(FocusRequester.requestFocus-3ESFkO8$default(list.get(ProfileEditModal$lambda$1$15(index$delegate)), 0, 1, (Object) null)));
                return;
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
                return;
            }
        }
        try {
            Result.Companion companion3 = Result.Companion;
            Result.constructor-impl(Boolean.valueOf(FocusRequester.requestFocus-3ESFkO8$default(panelFocus, 0, 1, (Object) null)));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    /* JADX WARN: Code duplicated, block: B:23:0x005e  */
    public static final void ProfileEditModal$lambda$1$save(Function4<? super String, ? super String, ? super String, ? super String, Unit> function4, MutableState<String> mutableState, String $currentName, MutableState<String> mutableState2, String $currentEmail, MutableState<String> mutableState3, MutableState<String> mutableState4) {
        boolean z;
        boolean z2;
        String it = ProfileEditModal$lambda$1$1(mutableState);
        if (Intrinsics.areEqual(it, $currentName)) {
            z = false;
        } else {
            if (!StringsKt.isBlank(it)) {
                z = true;
            } else {
                z = false;
            }
        }
        String str = z ? it : null;
        String it2 = ProfileEditModal$lambda$1$4(mutableState2);
        String str2 = str;
        if (Intrinsics.areEqual(it2, $currentEmail)) {
            z2 = false;
        } else {
            if (!StringsKt.isBlank(it2)) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        String str3 = z2 ? it2 : null;
        String str4 = str3;
        String strProfileEditModal$lambda$1$7 = !StringsKt.isBlank(ProfileEditModal$lambda$1$10(mutableState4)) ? ProfileEditModal$lambda$1$7(mutableState3) : null;
        String it3 = ProfileEditModal$lambda$1$10(mutableState4);
        function4.invoke(str2, str4, strProfileEditModal$lambda$1$7, !StringsKt.isBlank(it3) ? it3 : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ProfileEditModal$lambda$1$handleKey(boolean $loading, Function0<Unit> function0, boolean canSave, MutableIntState index$delegate, Function4<? super String, ? super String, ? super String, ? super String, Unit> function4, MutableState<String> mutableState, String $currentName, MutableState<String> mutableState2, String $currentEmail, MutableState<String> mutableState3, MutableState<String> mutableState4, List<FocusRequester> list, FocusRequester panelFocus, Object event) {
        if (!KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(event), KeyEventType.Companion.getKeyDown-CS__XNY())) {
            return false;
        }
        long j = KeyEvent_desktopKt.getKey-ZmokQxo(event);
        if (Key.equals-impl0(j, Key.Companion.getEscape-EK5gGoQ())) {
            if (!$loading) {
                function0.invoke();
                return true;
            }
            return true;
        }
        if (Key.equals-impl0(j, Key.Companion.getDirectionDown-EK5gGoQ())) {
            ProfileEditModal$lambda$1$focusAt(index$delegate, list, panelFocus, ProfileEditModal$lambda$1$15(index$delegate) + 1);
            return true;
        }
        if (Key.equals-impl0(j, Key.Companion.getDirectionUp-EK5gGoQ())) {
            ProfileEditModal$lambda$1$focusAt(index$delegate, list, panelFocus, ProfileEditModal$lambda$1$15(index$delegate) - 1);
            return true;
        }
        if (Key.equals-impl0(j, Key.Companion.getTab-EK5gGoQ())) {
            ProfileEditModal$lambda$1$focusAt(index$delegate, list, panelFocus, KeyEvent_desktopKt.isShiftPressed-ZmokQxo(event) ? ProfileEditModal$lambda$1$15(index$delegate) - 1 : ProfileEditModal$lambda$1$15(index$delegate) + 1);
            return true;
        }
        if (Key.equals-impl0(j, Key.Companion.getDirectionLeft-EK5gGoQ())) {
            if (ProfileEditModal$lambda$1$15(index$delegate) >= 4) {
                ProfileEditModal$lambda$1$focusAt(index$delegate, list, panelFocus, 4);
                return true;
            }
            return false;
        }
        if (Key.equals-impl0(j, Key.Companion.getDirectionRight-EK5gGoQ())) {
            if (ProfileEditModal$lambda$1$15(index$delegate) >= 4) {
                ProfileEditModal$lambda$1$focusAt(index$delegate, list, panelFocus, 5);
                return true;
            }
            return false;
        }
        if (Key.equals-impl0(j, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getNumPadEnter-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getSpacebar-EK5gGoQ())) {
            if (ProfileEditModal$lambda$1$15(index$delegate) < 3 && !Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(event), Key.Companion.getSpacebar-EK5gGoQ())) {
                ProfileEditModal$lambda$1$focusAt(index$delegate, list, panelFocus, ProfileEditModal$lambda$1$15(index$delegate) + 1);
                return true;
            }
            if (ProfileEditModal$lambda$1$15(index$delegate) == 3 && !Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(event), Key.Companion.getSpacebar-EK5gGoQ())) {
                if (canSave) {
                    ProfileEditModal$lambda$1$save(function4, mutableState, $currentName, mutableState2, $currentEmail, mutableState3, mutableState4);
                    return true;
                }
                ProfileEditModal$lambda$1$focusAt(index$delegate, list, panelFocus, 4);
                return true;
            }
            if (ProfileEditModal$lambda$1$15(index$delegate) == 4) {
                if (!$loading) {
                    function0.invoke();
                    return true;
                }
                return true;
            }
            if (ProfileEditModal$lambda$1$15(index$delegate) == 5) {
                if (canSave) {
                    ProfileEditModal$lambda$1$save(function4, mutableState, $currentName, mutableState2, $currentEmail, mutableState3, mutableState4);
                    return true;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    private static final Unit ProfileEditModal$lambda$1$26$0() {
        return Unit.INSTANCE;
    }

    private static final Unit ProfileEditModal$lambda$1$27$1$0(MutableIntState $index$delegate, boolean it) {
        if (it) {
            $index$delegate.setIntValue(0);
        }
        return Unit.INSTANCE;
    }

    private static final Unit ProfileEditModal$lambda$1$27$3$0(MutableIntState $index$delegate, boolean it) {
        if (it) {
            $index$delegate.setIntValue(1);
        }
        return Unit.INSTANCE;
    }

    private static final Unit ProfileEditModal$lambda$1$27$5$0(MutableIntState $index$delegate, boolean it) {
        if (it) {
            $index$delegate.setIntValue(2);
        }
        return Unit.INSTANCE;
    }

    private static final Unit ProfileEditModal$lambda$1$27$7$0(MutableIntState $index$delegate, boolean it) {
        if (it) {
            $index$delegate.setIntValue(3);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0393 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x010e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0112  */
    /* JADX WARN: Code duplicated, block: B:60:0x011f  */
    /* JADX WARN: Code duplicated, block: B:62:0x0127  */
    /* JADX WARN: Code duplicated, block: B:65:0x0130  */
    /* JADX WARN: Code duplicated, block: B:68:0x014e  */
    /* JADX WARN: Code duplicated, block: B:69:0x0152  */
    /* JADX WARN: Code duplicated, block: B:72:0x016d  */
    /* JADX WARN: Code duplicated, block: B:73:0x0176  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:77:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:80:0x0248  */
    /* JADX WARN: Code duplicated, block: B:83:0x025c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0268  */
    /* JADX WARN: Code duplicated, block: B:87:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:88:0x0303  */
    /* JADX WARN: Code duplicated, block: B:91:0x031f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0323  */
    /* JADX WARN: Code duplicated, block: B:96:0x0366  */
    /* JADX WARN: Code duplicated, block: B:99:0x0378  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1669193479, startOffset = 8959, endOffset = 9969)
    @Composable
    /* JADX INFO: renamed from: ModalAction-oC9nPe0, reason: not valid java name */
    private static final void m1662ModalActionoC9nPe0(String label, long background, boolean enabled, boolean focused, Function0<Unit> function0, Modifier modifier, boolean busy, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        long j;
        long j2;
        Object objRememberedValue;
        Object obj;
        Function0 factory$iv$iv$iv;
        float f;
        Composer $composer2 = $composer.startRestartGroup(1669193479);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(label) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(background) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(enabled) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(focused) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer2.changed(modifier) ? 131072 : 65536;
        }
        if ((i & 64) == 0) {
            if (($changed & 1572864) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(busy) ? 1048576 : 524288;
            }
            if (($dirty & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 64) != 0) {
                    busy = false;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1669193479, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ModalAction (ProfileEditModal.kt:185)");
                }
                Modifier modifierClip = ClipKt.clip(modifier, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16.0f)));
                if (enabled) {
                    j = background;
                } else {
                    j = Color.copy-wmQWz5c$default(background, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                Modifier modifier2 = BackgroundKt.background-bw27NRU$default(modifierClip, j, (Shape) null, 2, (Object) null);
                float f2 = Dp.constructor-impl(2.0f);
                if (focused) {
                    j2 = Color.Companion.getWhite-0d7_KjU();
                } else {
                    j2 = Color.Companion.getTransparent-0d7_KjU();
                }
                Modifier modifier3 = BorderKt.border-xT4_qwU(modifier2, f2, j2, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16.0f)));
                objRememberedValue = $composer2.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    Object value$iv = InteractionSourceKt.MutableInteractionSource();
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = objRememberedValue;
                }
                Modifier modifier$iv = PaddingKt.padding-VpY3zN4$default(ClickableKt.clickable-O2vRcR0$default(modifier3, (MutableInteractionSource) obj, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null), 0.0f, Dp.constructor-impl(13.0f), 1, (Object) null);
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-D5KLDUw(Dp.constructor-impl(8.0f), Alignment.Companion.getCenterHorizontally());
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 54);
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope = RowScopeInstance.INSTANCE;
                if (busy) {
                    $composer2.startReplaceGroup(1792210574);
                    ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), Color.Companion.getWhite-0d7_KjU(), Dp.constructor-impl(2.0f), 0L, 0, 0.0f, $composer2, 438, 56);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-275951913);
                    $composer2.endReplaceGroup();
                }
                long j3 = Color.Companion.getWhite-0d7_KjU();
                if (enabled) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                TextKt.Text-Nvy7gAk(label, (Modifier) null, Color.copy-wmQWz5c$default(j3, f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597440 | (14 & $dirty), 0, 262058);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                boolean z2 = busy;
                scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                    return ModalAction_oC9nPe0$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                });
            }
        }
        i2 = $dirty;
        i3 = 1572864;
        $dirty = i2 | i3;
        if (($dirty & 599187) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 64) != 0) {
                busy = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1669193479, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ModalAction (ProfileEditModal.kt:185)");
            }
            Modifier modifierClip2 = ClipKt.clip(modifier, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16.0f)));
            if (enabled) {
                j = background;
            } else {
                j = Color.copy-wmQWz5c$default(background, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            }
            Modifier modifier4 = BackgroundKt.background-bw27NRU$default(modifierClip2, j, (Shape) null, 2, (Object) null);
            float f3 = Dp.constructor-impl(2.0f);
            if (focused) {
                j2 = Color.Companion.getWhite-0d7_KjU();
            } else {
                j2 = Color.Companion.getTransparent-0d7_KjU();
            }
            Modifier modifier5 = BorderKt.border-xT4_qwU(modifier4, f3, j2, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16.0f)));
            objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object value$iv2 = InteractionSourceKt.MutableInteractionSource();
                $composer2.updateRememberedValue(value$iv2);
                obj = value$iv2;
            } else {
                obj = objRememberedValue;
            }
            Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4$default(ClickableKt.clickable-O2vRcR0$default(modifier5, (MutableInteractionSource) obj, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null), 0.0f, Dp.constructor-impl(13.0f), 1, (Object) null);
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-D5KLDUw(Dp.constructor-impl(8.0f), Alignment.Companion.getCenterHorizontally());
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, 54);
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
            factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            if (busy) {
                $composer2.startReplaceGroup(1792210574);
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), Color.Companion.getWhite-0d7_KjU(), Dp.constructor-impl(2.0f), 0L, 0, 0.0f, $composer2, 438, 56);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-275951913);
                $composer2.endReplaceGroup();
            }
            long j4 = Color.Companion.getWhite-0d7_KjU();
            if (enabled) {
                f = 1.0f;
            } else {
                f = 0.5f;
            }
            TextKt.Text-Nvy7gAk(label, (Modifier) null, Color.copy-wmQWz5c$default(j4, f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597440 | (14 & $dirty), 0, 262058);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            boolean z3 = busy;
            scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                return ModalAction_oC9nPe0$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
            });
        }
    }

    private static final Unit ProfileEditModal$lambda$1$27$0$0(MutableState $name$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $name$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    private static final Unit ProfileEditModal$lambda$1$27$2$0(MutableState $email$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $email$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    private static final Unit ProfileEditModal$lambda$1$27$4$0(MutableState $currentPassword$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $currentPassword$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    private static final Unit ProfileEditModal$lambda$1$27$6$0(MutableState $password$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $password$delegate.setValue(it);
        return Unit.INSTANCE;
    }
}
