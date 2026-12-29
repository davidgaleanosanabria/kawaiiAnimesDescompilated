package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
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
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.focus.FocusChangedModifierKt;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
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
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotKt;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotPose;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopColors;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AuthControls.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/AuthControlsKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u001aE\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u000bH\u0001b\u0002\b\rb\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010¢\u0006\u0002\u0010\f\u001a=\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u000bH\u0001b\u0002\b\rb\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010¢\u0006\u0002\u0010\u0014\u001a)\u0010\u0015\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0006H\u0001b\u0002\b\rb\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010¢\u0006\u0002\u0010\u0017\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002¨\u0006\u0018²\u0006\n\u0010\u0019\u001a\u00020\bX\u008a\u008e\u0002²\u0006\n\u0010\u0019\u001a\u00020\bX\u008a\u008e\u0002"}, d2 = {"ButtonGlow", "Landroidx/compose/ui/graphics/Color;", "J", "AuthPrimaryButton", "", "label", "", "loading", "", "enabled", "onClick", "Lkotlin/Function0;", "(Ljava/lang/String;ZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "AuthLink", "prefix", "action", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "AuthError", "message", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "focused"})
@SourceDebugExtension({"SMAP\nAuthControls.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AuthControls.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/AuthControlsKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,100:1\n142#2:101\n142#2:108\n142#2:109\n142#2:122\n142#2:123\n142#2:152\n142#2:163\n142#2:197\n148#2:198\n142#2:199\n142#2:212\n142#2:217\n142#2:218\n142#2:219\n142#2:248\n1047#3,6:102\n1047#3,6:110\n1047#3,6:116\n1047#3,6:157\n1047#3,6:200\n1047#3,6:206\n99#4,6:124\n106#4:156\n99#4:164\n95#4,10:165\n106#4:216\n99#4,6:220\n106#4:252\n81#5,6:130\n88#5,6:145\n96#5:155\n81#5,6:175\n88#5,6:190\n96#5:215\n81#5,6:226\n88#5,6:241\n96#5:251\n402#6,9:136\n411#6:151\n412#6,2:153\n402#6,9:181\n411#6:196\n412#6,2:213\n402#6,9:232\n411#6:247\n412#6,2:249\n85#7:253\n117#7,2:254\n85#7:256\n117#7,2:257\n*S KotlinDebug\n*F\n+ 1 AuthControls.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/AuthControlsKt\n*L\n40#1:101\n48#1:108\n51#1:109\n54#1:122\n55#1:123\n58#1:152\n66#1:163\n75#1:197\n76#1:198\n76#1:199\n79#1:212\n90#1:217\n92#1:218\n93#1:219\n96#1:248\n41#1:102,6\n52#1:110,6\n53#1:116,6\n65#1:157,6\n77#1:200,6\n78#1:206,6\n45#1:124,6\n45#1:156\n66#1:164\n66#1:165,10\n66#1:216\n87#1:220,6\n87#1:252\n45#1:130,6\n45#1:145,6\n45#1:155\n66#1:175,6\n66#1:190,6\n66#1:215\n87#1:226,6\n87#1:241,6\n87#1:251\n45#1:136,9\n45#1:151\n45#1:153,2\n66#1:181,9\n66#1:196\n66#1:213,2\n87#1:232,9\n87#1:247\n87#1:249,2\n41#1:253\n41#1:254,2\n65#1:256\n65#1:257,2\n*E\n"})
public final class AuthControlsKt {
    private static final long ButtonGlow = ColorKt.Color(4294930272L);

    private static final Unit AuthPrimaryButton$lambda$6(String $label, boolean $loading, boolean $enabled, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        AuthPrimaryButton($label, $loading, $enabled, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit AuthLink$lambda$4(String $prefix, String $action, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        AuthLink($prefix, $action, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit AuthError$lambda$0(String $message, int $$changed, Composer $composer, int $force) {
        AuthError($message, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit AuthError$lambda$2(String $message, int $$changed, Composer $composer, int $force) {
        AuthError($message, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final void AuthPrimaryButton$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1462832390, startOffset = 3028, endOffset = 4000)
    @Composable
    public static final void AuthLink(String prefix, String action, Function0<Unit> function0, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Composer $composer2 = $composer.startRestartGroup(-1462832390);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(prefix) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(action) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if (!$composer2.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1462832390, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthLink (AuthControls.kt:63)");
            }
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            MutableState focused$delegate = (MutableState) obj;
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
            Modifier modifier$iv = Modifier.Companion;
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 6);
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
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
            if (prefix.length() > 0) {
                $composer2.startReplaceGroup(2002016389);
                TextKt.Text-Nvy7gAk(prefix, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960 | (14 & $dirty), 0, 262122);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1933034148);
                $composer2.endReplaceGroup();
            }
            long j = Color.Companion.getWhite-0d7_KjU();
            long sp = TextUnitKt.getSp(13);
            FontWeight bold = FontWeight.Companion.getBold();
            TextDecoration underline = AuthLink$lambda$1(focused$delegate) ? TextDecoration.Companion.getUnderline() : TextDecoration.Companion.getNone();
            Modifier modifier = BorderKt.border-xT4_qwU(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(6.0f))), Dp.constructor-impl(1.5f), AuthLink$lambda$1(focused$delegate) ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getTransparent-0d7_KjU(), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(6.0f)));
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = (v1) -> {
                    return AuthLink$lambda$3$0$0(r0, v1);
                };
                modifier = modifier;
                $composer2.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifier, (Function1) obj2);
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = InteractionSourceKt.MutableInteractionSource();
                modifierOnFocusChanged = modifierOnFocusChanged;
                $composer2.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv3;
            }
            TextKt.Text-Nvy7gAk(action, PaddingKt.padding-VpY3zN4(ClickableKt.clickable-O2vRcR0$default(modifierOnFocusChanged, (MutableInteractionSource) obj3, (Indication) null, false, (String) null, (Role) null, function0, 28, (Object) null), Dp.constructor-impl(4.0f), Dp.constructor-impl(2.0f)), j, (TextAutoSize) null, sp, (FontStyle) null, bold, (FontFamily) null, 0L, underline, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597824 | (14 & ($dirty >> 3)), 0, 261544);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return AuthLink$lambda$4(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    private static final boolean AuthLink$lambda$1(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void AuthLink$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -953038733, startOffset = 4023, endOffset = 4579)
    @Composable
    public static final void AuthError(String message, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-953038733);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(message) ? 4 : 2;
        }
        if (!$composer2.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-953038733, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthError (AuthControls.kt:84)");
            }
            if (message != null) {
                Modifier modifier$iv = PaddingKt.padding-3ABfNKs(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f))), Color.copy-wmQWz5c$default(ColorKt.Color(4293874512L), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(12.0f));
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10.0f));
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 54);
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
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
                RowScope $this$AuthError_u24lambda_u241 = RowScopeInstance.INSTANCE;
                StateMascotKt.m928StateMascot6a0pyJM(StateMascotPose.Error, null, Dp.constructor-impl(36.0f), $composer2, 390, 2);
                TextKt.Text-Nvy7gAk(message, RowScope.weight$default($this$AuthError_u24lambda_u241, Modifier.Companion, 1.0f, false, 2, (Object) null), ColorKt.Color(4293874512L), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960 | (14 & $dirty), 0, 262120);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope((v2, v3) -> {
                        return AuthError$lambda$0(r1, r2, v2, v3);
                    });
                    return;
                }
                return;
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope((v2, v3) -> {
                return AuthError$lambda$2(r1, r2, v2, v3);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 461942075, startOffset = 1589, endOffset = 3005)
    @Composable
    public static final void AuthPrimaryButton(String label, boolean loading, boolean enabled, Function0<Unit> function0, Composer $composer, int $changed) {
        Object obj;
        List listListOf;
        Modifier modifier;
        Object obj2;
        Object obj3;
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Composer $composer2 = $composer.startRestartGroup(461942075);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(label) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(loading) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(enabled) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        if ($composer2.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(461942075, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.AuthPrimaryButton (AuthControls.kt:37)");
            }
            boolean active = enabled && !loading;
            Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16.0f));
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            State state = (MutableState) obj;
            Brush.Companion companion = Brush.Companion;
            if (active) {
                DesktopColors desktopColors = DesktopColors.INSTANCE;
                listListOf = CollectionsKt.listOf(new Color[]{Color.box-impl(DesktopColors.m960getBrand0d7_KjU()), Color.box-impl(ButtonGlow)});
            } else {
                DesktopColors desktopColors2 = DesktopColors.INSTANCE;
                listListOf = CollectionsKt.listOf(new Color[]{Color.box-impl(Color.copy-wmQWz5c$default(DesktopColors.m960getBrand0d7_KjU(), 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), Color.box-impl(Color.copy-wmQWz5c$default(ButtonGlow, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null))});
            }
            Brush brush = Brush.Companion.horizontalGradient-8A-3gB4$default(companion, listListOf, 0.0f, 0.0f, 0, 14, (Object) null);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            if (active) {
                DesktopColors desktopColors3 = DesktopColors.INSTANCE;
                long jM960getBrand0d7_KjU = DesktopColors.m960getBrand0d7_KjU();
                DesktopColors desktopColors4 = DesktopColors.INSTANCE;
                modifier = ShadowKt.shadow-s4CzXII$default(Modifier.Companion, Dp.constructor-impl(20.0f), shape, false, jM960getBrand0d7_KjU, DesktopColors.m960getBrand0d7_KjU(), 4, (Object) null);
            } else {
                modifier = Modifier.Companion;
            }
            Modifier modifier2 = BorderKt.border-xT4_qwU(BackgroundKt.background$default(ClipKt.clip(modifierFillMaxWidth$default.then(modifier), shape), brush, (Shape) null, 0.0f, 6, (Object) null), Dp.constructor-impl(2.0f), ((Boolean) state.getValue()).booleanValue() ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getTransparent-0d7_KjU(), shape);
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = (v1) -> {
                    return AuthPrimaryButton$lambda$3$0(r0, v1);
                };
                modifier2 = modifier2;
                $composer2.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifier2, (Function1) obj2);
            Object objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object value$iv3 = InteractionSourceKt.MutableInteractionSource();
                $composer2.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = objRememberedValue;
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4$default(ClickableKt.clickable-O2vRcR0$default(modifierOnFocusChanged, (MutableInteractionSource) obj3, (Indication) null, active, (String) null, (Role) null, function0, 24, (Object) null), 0.0f, Dp.constructor-impl(14.0f), 1, (Object) null);
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-D5KLDUw(Dp.constructor-impl(10.0f), Alignment.Companion.getCenterHorizontally());
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 54);
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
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
            if (loading) {
                $composer2.startReplaceGroup(-1567165406);
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), Color.Companion.getWhite-0d7_KjU(), Dp.constructor-impl(2.0f), 0L, 0, 0.0f, $composer2, 438, 56);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1337392189);
                $composer2.endReplaceGroup();
            }
            TextKt.Text-Nvy7gAk(label, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), active ? 1.0f : 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(15), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597440 | (14 & $dirty), 0, 262058);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return AuthPrimaryButton$lambda$6(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }

    private static final Unit AuthPrimaryButton$lambda$3$0(MutableState $focused$delegate, FocusState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $focused$delegate.setValue(Boolean.valueOf(it.isFocused()));
        return Unit.INSTANCE;
    }

    private static final Unit AuthLink$lambda$3$0$0(MutableState $focused$delegate, FocusState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $focused$delegate.setValue(Boolean.valueOf(it.isFocused()));
        return Unit.INSTANCE;
    }
}
