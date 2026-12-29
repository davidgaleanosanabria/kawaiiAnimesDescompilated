package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material3.AlertDialog_skikoKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.window.DialogProperties;
import com.darkdeveloper.kawaiianimes.domain.model.PremiumDevice;
import com.darkdeveloper.kawaiianimes.domain.model.PremiumSessionStatus;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PremiumSessionCard.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/PremiumSessionCardKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000<\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u001ac\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\nH\u0007b\u0002\b\rb\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010¢\u0006\u0002\u0010\f¨\u0006\u0011²\u0006\n\u0010\u0012\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\f\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u008a\u008e\u0002"}, d2 = {"PremiumSessionCard", "", "state", "Lcom/darkdeveloper/kawaiianimes/ui/profile/PremiumSessionUiState;", "onRefresh", "Lkotlin/Function0;", "onActivate", "modifier", "Landroidx/compose/ui/Modifier;", "onRevoke", "Lkotlin/Function1;", "", "(Lcom/darkdeveloper/kawaiianimes/ui/profile/PremiumSessionUiState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp", "open", "", "selected", "Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumDevice;"})
@SourceDebugExtension({"SMAP\nPremiumSessionCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PremiumSessionCard.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/PremiumSessionCardKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,61:1\n1047#2,6:62\n1047#2,6:68\n1047#2,6:74\n1047#2,6:80\n1047#2,6:86\n1047#2,6:98\n1047#2,6:104\n1047#2,6:144\n85#3:92\n117#3,2:93\n85#3:95\n117#3,2:96\n142#4:110\n87#5:111\n85#5,8:112\n94#5:154\n81#6,6:120\n88#6,6:135\n96#6:153\n402#7,9:126\n411#7:141\n412#7,2:151\n2199#8:142\n2200#8:150\n1#9:143\n*S KotlinDebug\n*F\n+ 1 PremiumSessionCard.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/PremiumSessionCardKt\n*L\n22#1:62,6\n24#1:68,6\n25#1:74,6\n26#1:80,6\n31#1:86,6\n52#1:98,6\n58#1:104,6\n43#1:144,6\n24#1:92\n24#1:93,2\n25#1:95\n25#1:96,2\n34#1:110\n34#1:111\n34#1:112,8\n34#1:154\n34#1:120,6\n34#1:135,6\n34#1:153\n34#1:126,9\n34#1:141\n34#1:151,2\n40#1:142\n40#1:150\n*E\n"})
public final class PremiumSessionCardKt {
    private static final Unit PremiumSessionCard$lambda$13(PremiumSessionUiState $state, Function0 $onRefresh, Function0 $onActivate, Modifier $modifier, Function1 $onRevoke, int $$changed, int $$default, Composer $composer, int $force) {
        PremiumSessionCard($state, $onRefresh, $onActivate, $modifier, $onRevoke, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0370  */
    /* JADX WARN: Code duplicated, block: B:103:0x0386 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:34:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:37:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:50:0x010b  */
    /* JADX WARN: Code duplicated, block: B:52:0x0121  */
    /* JADX WARN: Code duplicated, block: B:53:0x0136  */
    /* JADX WARN: Code duplicated, block: B:57:0x0146  */
    /* JADX WARN: Code duplicated, block: B:60:0x0166  */
    /* JADX WARN: Code duplicated, block: B:61:0x017f  */
    /* JADX WARN: Code duplicated, block: B:64:0x019f  */
    /* JADX WARN: Code duplicated, block: B:65:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:68:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:69:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:72:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:74:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:78:0x0264  */
    /* JADX WARN: Code duplicated, block: B:80:0x027a  */
    /* JADX WARN: Code duplicated, block: B:84:0x028d  */
    /* JADX WARN: Code duplicated, block: B:88:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:90:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:93:0x0345  */
    /* JADX WARN: Code duplicated, block: B:97:0x035e  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1370466487, startOffset = 648, endOffset = 3180)
    @Composable
    public static final void PremiumSessionCard(PremiumSessionUiState state, Function0<Unit> function0, Function0<Unit> function1, Modifier modifier, Function1<? super String, Unit> function2, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Object objRememberedValue;
        Object obj;
        State state2;
        Object it$iv;
        Object obj2;
        MutableState selected$delegate;
        boolean z2;
        boolean invalid$iv;
        Object obj3;
        boolean z3;
        boolean invalid$iv2;
        Object obj4;
        Object it$iv2;
        Object obj5;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(function0, "onRefresh");
        Intrinsics.checkNotNullParameter(function1, "onActivate");
        Composer $composer2 = $composer.startRestartGroup(1370466487);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(state) : $composer2.changedInstance(state) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 8) == 0) {
            if (($changed & 3072) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 2048 : 1024;
            }
            if ((i & 16) != 0) {
                if (($changed & 24576) == 0) {
                    i4 = $dirty;
                    if ($composer2.changedInstance(function2)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                }
                if (($dirty & 9235) != 9234) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 16) != 0) {
                        it$iv2 = $composer2.rememberedValue();
                        if (it$iv2 == Composer.Companion.getEmpty()) {
                            Object value$iv = PremiumSessionCardKt::PremiumSessionCard$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv);
                            obj5 = value$iv;
                        } else {
                            obj5 = it$iv2;
                        }
                        function2 = (Function1) obj5;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1370466487, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.PremiumSessionCard (PremiumSessionCard.kt:22)");
                    }
                    objRememberedValue = $composer2.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        Object value$iv2 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv2);
                        obj = value$iv2;
                    } else {
                        obj = objRememberedValue;
                    }
                    state2 = (MutableState) obj;
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv3 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv3);
                        obj2 = value$iv3;
                    } else {
                        obj2 = it$iv;
                    }
                    selected$delegate = (MutableState) obj2;
                    if (($dirty & 112) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    invalid$iv = z2;
                    Object it$iv3 = $composer2.rememberedValue();
                    if (!invalid$iv || it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv4 = () -> {
                            return PremiumSessionCard$lambda$7$0(r0, r1, r2);
                        };
                        $composer2.updateRememberedValue(value$iv4);
                        obj3 = value$iv4;
                    } else {
                        obj3 = it$iv3;
                    }
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null);
                    ButtonColors buttonColors = ButtonDefaults.INSTANCE.outlinedButtonColors-ro_MJ88(0L, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnSurface-0d7_KjU(), 0L, 0L, $composer2, 24576, 13);
                    ComposableSingletons$PremiumSessionCardKt composableSingletons$PremiumSessionCardKt = ComposableSingletons$PremiumSessionCardKt.INSTANCE;
                    ButtonKt.OutlinedButton((Function0) obj3, modifierFillMaxWidth$default, false, (Shape) null, buttonColors, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$PremiumSessionCardKt.f86lambda$119202263, $composer2, 805306368, 492);
                    if (((Boolean) state2.getValue()).booleanValue()) {
                        $composer2.startReplaceGroup(-1536643681);
                        if (($dirty & 14) != 4 || (($dirty & 8) != 0 && $composer2.changedInstance(state))) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        invalid$iv2 = z3;
                        Object it$iv4 = $composer2.rememberedValue();
                        if (!invalid$iv2 || it$iv4 == Composer.Companion.getEmpty()) {
                            Object value$iv5 = () -> {
                                return PremiumSessionCard$lambda$8$0(r0, r1, r2);
                            };
                            $composer2.updateRememberedValue(value$iv5);
                            obj4 = value$iv5;
                        } else {
                            obj4 = it$iv4;
                        }
                        Function1<? super String, Unit> function3 = function2;
                        AlertDialog_skikoKt.AlertDialog-Oix01E0((Function0) obj4, ComposableLambdaKt.rememberComposableLambda(1240392522, true, (v4, v5) -> {
                            return PremiumSessionCard$lambda$9(r3, r4, r5, r6, v4, v5);
                        }, $composer2, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(767156872, true, (v3, v4) -> {
                            return PremiumSessionCard$lambda$10(r5, r6, r7, v3, v4);
                        }, $composer2, 54), (Function2) null, ComposableLambdaKt.rememberComposableLambda(293921222, true, (v1, v2) -> {
                            return PremiumSessionCard$lambda$11(r7, v1, v2);
                        }, $composer2, 54), ComposableLambdaKt.rememberComposableLambda(57303397, true, (v2, v3) -> {
                            return PremiumSessionCard$lambda$12(r8, r9, v2, v3);
                        }, $composer2, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 1772592, 0, 16276);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(-389491797);
                        $composer2.endReplaceGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier2 = modifier;
                    Function1<? super String, Unit> function4 = function2;
                    scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                        return PremiumSessionCard$lambda$13(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                    });
                }
            }
            i4 = $dirty;
            i5 = 24576;
            $dirty = i4 | i5;
            if (($dirty & 9235) != 9234) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 8) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 16) != 0) {
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv6 = PremiumSessionCardKt::PremiumSessionCard$lambda$0$0;
                        $composer2.updateRememberedValue(value$iv6);
                        obj5 = value$iv6;
                    } else {
                        obj5 = it$iv2;
                    }
                    function2 = (Function1) obj5;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1370466487, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.PremiumSessionCard (PremiumSessionCard.kt:22)");
                }
                objRememberedValue = $composer2.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    Object value$iv7 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv7);
                    obj = value$iv7;
                } else {
                    obj = objRememberedValue;
                }
                state2 = (MutableState) obj;
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv8 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv8);
                    obj2 = value$iv8;
                } else {
                    obj2 = it$iv;
                }
                selected$delegate = (MutableState) obj2;
                if (($dirty & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                invalid$iv = z2;
                Object it$iv5 = $composer2.rememberedValue();
                if (invalid$iv) {
                    Object value$iv9 = () -> {
                        return PremiumSessionCard$lambda$7$0(r0, r1, r2);
                    };
                    $composer2.updateRememberedValue(value$iv9);
                    obj3 = value$iv9;
                } else {
                    Object value$iv10 = () -> {
                        return PremiumSessionCard$lambda$7$0(r0, r1, r2);
                    };
                    $composer2.updateRememberedValue(value$iv10);
                    obj3 = value$iv10;
                }
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null);
                ButtonColors buttonColors2 = ButtonDefaults.INSTANCE.outlinedButtonColors-ro_MJ88(0L, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnSurface-0d7_KjU(), 0L, 0L, $composer2, 24576, 13);
                ComposableSingletons$PremiumSessionCardKt composableSingletons$PremiumSessionCardKt2 = ComposableSingletons$PremiumSessionCardKt.INSTANCE;
                ButtonKt.OutlinedButton((Function0) obj3, modifierFillMaxWidth$default2, false, (Shape) null, buttonColors2, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$PremiumSessionCardKt.f86lambda$119202263, $composer2, 805306368, 492);
                if (((Boolean) state2.getValue()).booleanValue()) {
                    $composer2.startReplaceGroup(-1536643681);
                    if (($dirty & 14) != 4) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    invalid$iv2 = z3;
                    Object it$iv6 = $composer2.rememberedValue();
                    if (invalid$iv2) {
                        Object value$iv11 = () -> {
                            return PremiumSessionCard$lambda$8$0(r0, r1, r2);
                        };
                        $composer2.updateRememberedValue(value$iv11);
                        obj4 = value$iv11;
                    } else {
                        Object value$iv12 = () -> {
                            return PremiumSessionCard$lambda$8$0(r0, r1, r2);
                        };
                        $composer2.updateRememberedValue(value$iv12);
                        obj4 = value$iv12;
                    }
                    Function1<? super String, Unit> function5 = function2;
                    AlertDialog_skikoKt.AlertDialog-Oix01E0((Function0) obj4, ComposableLambdaKt.rememberComposableLambda(1240392522, true, (v4, v5) -> {
                        return PremiumSessionCard$lambda$9(r3, r4, r5, r6, v4, v5);
                    }, $composer2, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(767156872, true, (v3, v4) -> {
                        return PremiumSessionCard$lambda$10(r5, r6, r7, v3, v4);
                    }, $composer2, 54), (Function2) null, ComposableLambdaKt.rememberComposableLambda(293921222, true, (v1, v2) -> {
                        return PremiumSessionCard$lambda$11(r7, v1, v2);
                    }, $composer2, 54), ComposableLambdaKt.rememberComposableLambda(57303397, true, (v2, v3) -> {
                        return PremiumSessionCard$lambda$12(r8, r9, v2, v3);
                    }, $composer2, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 1772592, 0, 16276);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-389491797);
                    $composer2.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier3 = modifier;
                Function1<? super String, Unit> function6 = function2;
                scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                    return PremiumSessionCard$lambda$13(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                });
            }
        }
        i2 = $dirty;
        i3 = 3072;
        $dirty = i2 | i3;
        if ((i & 16) != 0) {
            if (($changed & 24576) == 0) {
                i4 = $dirty;
                if ($composer2.changedInstance(function2)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
            }
            if (($dirty & 9235) != 9234) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 8) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 16) != 0) {
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv13 = PremiumSessionCardKt::PremiumSessionCard$lambda$0$0;
                        $composer2.updateRememberedValue(value$iv13);
                        obj5 = value$iv13;
                    } else {
                        obj5 = it$iv2;
                    }
                    function2 = (Function1) obj5;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1370466487, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.PremiumSessionCard (PremiumSessionCard.kt:22)");
                }
                objRememberedValue = $composer2.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    Object value$iv14 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv14);
                    obj = value$iv14;
                } else {
                    obj = objRememberedValue;
                }
                state2 = (MutableState) obj;
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv15 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv15);
                    obj2 = value$iv15;
                } else {
                    obj2 = it$iv;
                }
                selected$delegate = (MutableState) obj2;
                if (($dirty & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                invalid$iv = z2;
                Object it$iv7 = $composer2.rememberedValue();
                if (invalid$iv) {
                    Object value$iv16 = () -> {
                        return PremiumSessionCard$lambda$7$0(r0, r1, r2);
                    };
                    $composer2.updateRememberedValue(value$iv16);
                    obj3 = value$iv16;
                } else {
                    Object value$iv17 = () -> {
                        return PremiumSessionCard$lambda$7$0(r0, r1, r2);
                    };
                    $composer2.updateRememberedValue(value$iv17);
                    obj3 = value$iv17;
                }
                Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null);
                ButtonColors buttonColors3 = ButtonDefaults.INSTANCE.outlinedButtonColors-ro_MJ88(0L, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnSurface-0d7_KjU(), 0L, 0L, $composer2, 24576, 13);
                ComposableSingletons$PremiumSessionCardKt composableSingletons$PremiumSessionCardKt3 = ComposableSingletons$PremiumSessionCardKt.INSTANCE;
                ButtonKt.OutlinedButton((Function0) obj3, modifierFillMaxWidth$default3, false, (Shape) null, buttonColors3, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$PremiumSessionCardKt.f86lambda$119202263, $composer2, 805306368, 492);
                if (((Boolean) state2.getValue()).booleanValue()) {
                    $composer2.startReplaceGroup(-1536643681);
                    if (($dirty & 14) != 4) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    invalid$iv2 = z3;
                    Object it$iv8 = $composer2.rememberedValue();
                    if (invalid$iv2) {
                        Object value$iv18 = () -> {
                            return PremiumSessionCard$lambda$8$0(r0, r1, r2);
                        };
                        $composer2.updateRememberedValue(value$iv18);
                        obj4 = value$iv18;
                    } else {
                        Object value$iv19 = () -> {
                            return PremiumSessionCard$lambda$8$0(r0, r1, r2);
                        };
                        $composer2.updateRememberedValue(value$iv19);
                        obj4 = value$iv19;
                    }
                    Function1<? super String, Unit> function7 = function2;
                    AlertDialog_skikoKt.AlertDialog-Oix01E0((Function0) obj4, ComposableLambdaKt.rememberComposableLambda(1240392522, true, (v4, v5) -> {
                        return PremiumSessionCard$lambda$9(r3, r4, r5, r6, v4, v5);
                    }, $composer2, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(767156872, true, (v3, v4) -> {
                        return PremiumSessionCard$lambda$10(r5, r6, r7, v3, v4);
                    }, $composer2, 54), (Function2) null, ComposableLambdaKt.rememberComposableLambda(293921222, true, (v1, v2) -> {
                        return PremiumSessionCard$lambda$11(r7, v1, v2);
                    }, $composer2, 54), ComposableLambdaKt.rememberComposableLambda(57303397, true, (v2, v3) -> {
                        return PremiumSessionCard$lambda$12(r8, r9, v2, v3);
                    }, $composer2, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 1772592, 0, 16276);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-389491797);
                    $composer2.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier4 = modifier;
                Function1<? super String, Unit> function8 = function2;
                scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                    return PremiumSessionCard$lambda$13(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                });
            }
        }
        i4 = $dirty;
        i5 = 24576;
        $dirty = i4 | i5;
        if (($dirty & 9235) != 9234) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 8) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if ((i & 16) != 0) {
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv110 = PremiumSessionCardKt::PremiumSessionCard$lambda$0$0;
                    $composer2.updateRememberedValue(value$iv110);
                    obj5 = value$iv110;
                } else {
                    obj5 = it$iv2;
                }
                function2 = (Function1) obj5;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1370466487, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.PremiumSessionCard (PremiumSessionCard.kt:22)");
            }
            objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object value$iv111 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv111);
                obj = value$iv111;
            } else {
                obj = objRememberedValue;
            }
            state2 = (MutableState) obj;
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv112 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv112);
                obj2 = value$iv112;
            } else {
                obj2 = it$iv;
            }
            selected$delegate = (MutableState) obj2;
            if (($dirty & 112) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            invalid$iv = z2;
            Object it$iv9 = $composer2.rememberedValue();
            if (invalid$iv) {
                Object value$iv113 = () -> {
                    return PremiumSessionCard$lambda$7$0(r0, r1, r2);
                };
                $composer2.updateRememberedValue(value$iv113);
                obj3 = value$iv113;
            } else {
                Object value$iv114 = () -> {
                    return PremiumSessionCard$lambda$7$0(r0, r1, r2);
                };
                $composer2.updateRememberedValue(value$iv114);
                obj3 = value$iv114;
            }
            Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null);
            ButtonColors buttonColors4 = ButtonDefaults.INSTANCE.outlinedButtonColors-ro_MJ88(0L, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnSurface-0d7_KjU(), 0L, 0L, $composer2, 24576, 13);
            ComposableSingletons$PremiumSessionCardKt composableSingletons$PremiumSessionCardKt4 = ComposableSingletons$PremiumSessionCardKt.INSTANCE;
            ButtonKt.OutlinedButton((Function0) obj3, modifierFillMaxWidth$default4, false, (Shape) null, buttonColors4, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$PremiumSessionCardKt.f86lambda$119202263, $composer2, 805306368, 492);
            if (((Boolean) state2.getValue()).booleanValue()) {
                $composer2.startReplaceGroup(-1536643681);
                if (($dirty & 14) != 4) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                invalid$iv2 = z3;
                Object it$iv10 = $composer2.rememberedValue();
                if (invalid$iv2) {
                    Object value$iv115 = () -> {
                        return PremiumSessionCard$lambda$8$0(r0, r1, r2);
                    };
                    $composer2.updateRememberedValue(value$iv115);
                    obj4 = value$iv115;
                } else {
                    Object value$iv116 = () -> {
                        return PremiumSessionCard$lambda$8$0(r0, r1, r2);
                    };
                    $composer2.updateRememberedValue(value$iv116);
                    obj4 = value$iv116;
                }
                Function1<? super String, Unit> function9 = function2;
                AlertDialog_skikoKt.AlertDialog-Oix01E0((Function0) obj4, ComposableLambdaKt.rememberComposableLambda(1240392522, true, (v4, v5) -> {
                    return PremiumSessionCard$lambda$9(r3, r4, r5, r6, v4, v5);
                }, $composer2, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(767156872, true, (v3, v4) -> {
                    return PremiumSessionCard$lambda$10(r5, r6, r7, v3, v4);
                }, $composer2, 54), (Function2) null, ComposableLambdaKt.rememberComposableLambda(293921222, true, (v1, v2) -> {
                    return PremiumSessionCard$lambda$11(r7, v1, v2);
                }, $composer2, 54), ComposableLambdaKt.rememberComposableLambda(57303397, true, (v2, v3) -> {
                    return PremiumSessionCard$lambda$12(r8, r9, v2, v3);
                }, $composer2, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 1772592, 0, 16276);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-389491797);
                $composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier5 = modifier;
            Function1<? super String, Unit> function10 = function2;
            scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                return PremiumSessionCard$lambda$13(r1, r2, r3, r4, r5, r6, r7, v7, v8);
            });
        }
    }

    private static final Unit PremiumSessionCard$lambda$0$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    private static final void PremiumSessionCard$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final PremiumDevice PremiumSessionCard$lambda$5(MutableState<PremiumDevice> mutableState) {
        return (PremiumDevice) ((State) mutableState).getValue();
    }

    private static final Unit PremiumSessionCard$lambda$7$0(Function0 $onRefresh, MutableState $open$delegate, MutableState $selected$delegate) {
        PremiumSessionCard$lambda$3($open$delegate, true);
        $selected$delegate.setValue(null);
        $onRefresh.invoke();
        return Unit.INSTANCE;
    }

    private static final Unit PremiumSessionCard$lambda$8$0(PremiumSessionUiState $state, MutableState $open$delegate, MutableState $selected$delegate) {
        if (!$state.getLoading()) {
            PremiumSessionCard$lambda$3($open$delegate, false);
            $selected$delegate.setValue(null);
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 293921222, startOffset = 1397, endOffset = 1483)
    @Composable
    private static final Unit PremiumSessionCard$lambda$11(MutableState $selected$delegate, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(293921222, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.PremiumSessionCard.<anonymous> (PremiumSessionCard.kt:31)");
            }
            TextKt.Text-Nvy7gAk(PremiumSessionCard$lambda$5($selected$delegate) != null ? "¿Cerrar esta sesión?" : "Tus dispositivos Premium", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 57303397, startOffset = 1500, endOffset = 2641)
    @Composable
    private static final Unit PremiumSessionCard$lambda$12(PremiumSessionUiState $state, MutableState $selected$delegate, Composer $composer, int $changed) {
        Object obj;
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(57303397, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.PremiumSessionCard.<anonymous> (PremiumSessionCard.kt:33)");
            }
            Modifier modifier$iv = ScrollKt.verticalScroll$default(Modifier.Companion, ScrollKt.rememberScrollState(0, $composer, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null);
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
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
            if (PremiumSessionCard$lambda$5($selected$delegate) == null) {
                $composer.startReplaceGroup(-1063610665);
                TextKt.Text-Nvy7gAk("Hasta 2 dispositivos en la misma conexión. Si inicias sesión desde otra red, se cierran las sesiones anteriores.", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
                if ($state.getLoading()) {
                    $composer.startReplaceGroup(519884436);
                    TextKt.Text-Nvy7gAk("Consultando tus dispositivos…", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262142);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-1063416109);
                    $composer.endReplaceGroup();
                }
                PremiumSessionStatus status = $state.getStatus();
                List<PremiumDevice> devices = status != null ? status.getDevices() : null;
                List<PremiumDevice> list = devices;
                if (devices == null) {
                    $composer.startReplaceGroup(-1063358481);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-1063358480);
                    for (PremiumDevice device : list) {
                        TextKt.Text-Nvy7gAk(device.getDescription() + (device.getCurrent() ? " · Este dispositivo" : ""), (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
                        String lastActiveAt = device.getLastActiveAt();
                        if (lastActiveAt == null) {
                            $composer.startReplaceGroup(731194631);
                            $composer.endReplaceGroup();
                        } else {
                            $composer.startReplaceGroup(731194632);
                            TextKt.Text-Nvy7gAk("Última actividad: " + StringsKt.replace$default(StringsKt.take(lastActiveAt, 19), 'T', ' ', false, 4, (Object) null) + " UTC", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
                            $composer.endReplaceGroup();
                        }
                        if (device.getCurrent()) {
                            $composer.startReplaceGroup(731453358);
                            $composer.endReplaceGroup();
                        } else {
                            $composer.startReplaceGroup(731312091);
                            boolean z = !$state.getLoading();
                            boolean invalid$iv = $composer.changedInstance(device);
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv = () -> {
                                    return PremiumSessionCard$lambda$12$0$0$1$0(r0, r1);
                                };
                                $composer.updateRememberedValue(value$iv);
                                obj = value$iv;
                            } else {
                                obj = it$iv;
                            }
                            ComposableSingletons$PremiumSessionCardKt composableSingletons$PremiumSessionCardKt = ComposableSingletons$PremiumSessionCardKt.INSTANCE;
                            ButtonKt.TextButton((Function0) obj, (Modifier) null, z, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$PremiumSessionCardKt.lambda$728862428, $composer, 805306368, 506);
                            $composer.endReplaceGroup();
                        }
                    }
                    $composer.endReplaceGroup();
                    Unit unit = Unit.INSTANCE;
                }
            } else {
                $composer.startReplaceGroup(-1063766161);
                PremiumDevice premiumDevicePremiumSessionCard$lambda$5 = PremiumSessionCard$lambda$5($selected$delegate);
                Intrinsics.checkNotNull(premiumDevicePremiumSessionCard$lambda$5);
                TextKt.Text-Nvy7gAk(premiumDevicePremiumSessionCard$lambda$5.getDescription() + "\nSu sesión se cerrará. Tus listas y progreso se conservan.", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
            }
            $composer.endReplaceGroup();
            String error = $state.getError();
            if (error == null) {
                $composer.startReplaceGroup(-1062875687);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-1062875686);
                TextKt.Text-Nvy7gAk(error, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262138);
                $composer.endReplaceGroup();
            }
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit PremiumSessionCard$lambda$12$0$0$1$0(PremiumDevice $device, MutableState $selected$delegate) {
        $selected$delegate.setValue($device);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1240392522, startOffset = 2667, endOffset = 2967)
    @Composable
    private static final Unit PremiumSessionCard$lambda$9(PremiumSessionUiState $state, Function1 $onRevoke, Function0 $onRefresh, MutableState $selected$delegate, Composer $composer, int $changed) {
        Object obj;
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1240392522, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.PremiumSessionCard.<anonymous> (PremiumSessionCard.kt:51)");
            }
            if (PremiumSessionCard$lambda$5($selected$delegate) == null) {
                $composer.startReplaceGroup(-1983687846);
                boolean z = !$state.getLoading();
                ComposableSingletons$PremiumSessionCardKt composableSingletons$PremiumSessionCardKt = ComposableSingletons$PremiumSessionCardKt.INSTANCE;
                ButtonKt.TextButton($onRefresh, (Modifier) null, z, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$PremiumSessionCardKt.f87lambda$1198590263, $composer, 805306368, 506);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-1364951332);
                boolean z2 = !$state.getLoading();
                boolean invalid$iv = $composer.changed($onRevoke);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = () -> {
                        return PremiumSessionCard$lambda$9$0$0(r0, r1);
                    };
                    $composer.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                ComposableSingletons$PremiumSessionCardKt composableSingletons$PremiumSessionCardKt2 = ComposableSingletons$PremiumSessionCardKt.INSTANCE;
                ButtonKt.TextButton((Function0) obj, (Modifier) null, z2, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$PremiumSessionCardKt.lambda$1944310514, $composer, 805306368, 506);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit PremiumSessionCard$lambda$9$0$0(Function1 $onRevoke, MutableState $selected$delegate) {
        PremiumDevice premiumDevicePremiumSessionCard$lambda$5 = PremiumSessionCard$lambda$5($selected$delegate);
        Intrinsics.checkNotNull(premiumDevicePremiumSessionCard$lambda$5);
        $onRevoke.invoke(premiumDevicePremiumSessionCard$lambda$5.getDeviceId());
        $selected$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 767156872, startOffset = 2993, endOffset = 3171)
    @Composable
    private static final Unit PremiumSessionCard$lambda$10(PremiumSessionUiState $state, MutableState $selected$delegate, MutableState $open$delegate, Composer $composer, int $changed) {
        Object obj;
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(767156872, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.PremiumSessionCard.<anonymous> (PremiumSessionCard.kt:56)");
            }
            boolean z = !$state.getLoading();
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = () -> {
                    return PremiumSessionCard$lambda$10$0$0(r0, r1);
                };
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            ButtonKt.TextButton((Function0) obj, (Modifier) null, z, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1050050517, true, (v1, v2, v3) -> {
                return PremiumSessionCard$lambda$10$1(r11, v1, v2, v3);
            }, $composer, 54), $composer, 805306374, 506);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit PremiumSessionCard$lambda$10$0$0(MutableState $selected$delegate, MutableState $open$delegate) {
        if (PremiumSessionCard$lambda$5($selected$delegate) != null) {
            $selected$delegate.setValue(null);
        } else {
            PremiumSessionCard$lambda$3($open$delegate, false);
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1050050517, startOffset = 3115, endOffset = 3169)
    @Composable
    private static final Unit PremiumSessionCard$lambda$10$1(MutableState $selected$delegate, RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1050050517, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.PremiumSessionCard.<anonymous>.<anonymous> (PremiumSessionCard.kt:57)");
            }
            TextKt.Text-Nvy7gAk(PremiumSessionCard$lambda$5($selected$delegate) != null ? "Volver" : "Cerrar", (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
