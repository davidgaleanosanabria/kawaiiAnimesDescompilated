/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.BorderKt
 *  androidx.compose.foundation.ClickableKt
 *  androidx.compose.foundation.interaction.InteractionSourceKt
 *  androidx.compose.foundation.interaction.MutableInteractionSource
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.shape.RoundedCornerShape
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material3.ProgressIndicatorKt
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.MutableState
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.SnapshotStateKt
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Vertical
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.draw.ShadowKt
 *  androidx.compose.ui.focus.FocusChangedModifierKt
 *  androidx.compose.ui.focus.FocusState
 *  androidx.compose.ui.graphics.Brush
 *  androidx.compose.ui.graphics.Brush$Companion
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.text.style.TextDecoration
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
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
import androidx.compose.ui.text.font.FontWeight;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u001aE\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u000bH\u0001b\u0002\b\rb\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u00a2\u0006\u0002\u0010\f\u001a=\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u000bH\u0001b\u0002\b\rb\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u00a2\u0006\u0002\u0010\u0014\u001a)\u0010\u0015\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0006H\u0001b\u0002\b\rb\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u00a2\u0006\u0002\u0010\u0017\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\u00a8\u0006\u0018\u00b2\u0006\n\u0010\u0019\u001a\u00020\bX\u008a\u008e\u0002\u00b2\u0006\n\u0010\u0019\u001a\u00020\bX\u008a\u008e\u0002"}, d2={"ButtonGlow", "Landroidx/compose/ui/graphics/Color;", "J", "AuthPrimaryButton", "", "label", "", "loading", "", "enabled", "onClick", "Lkotlin/Function0;", "(Ljava/lang/String;ZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "AuthLink", "prefix", "action", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "AuthError", "message", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "focused"})
@SourceDebugExtension(value={"SMAP\nAuthControls.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AuthControls.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/AuthControlsKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,100:1\n142#2:101\n142#2:108\n142#2:109\n142#2:122\n142#2:123\n142#2:152\n142#2:163\n142#2:197\n148#2:198\n142#2:199\n142#2:212\n142#2:217\n142#2:218\n142#2:219\n142#2:248\n1047#3,6:102\n1047#3,6:110\n1047#3,6:116\n1047#3,6:157\n1047#3,6:200\n1047#3,6:206\n99#4,6:124\n106#4:156\n99#4:164\n95#4,10:165\n106#4:216\n99#4,6:220\n106#4:252\n81#5,6:130\n88#5,6:145\n96#5:155\n81#5,6:175\n88#5,6:190\n96#5:215\n81#5,6:226\n88#5,6:241\n96#5:251\n402#6,9:136\n411#6:151\n412#6,2:153\n402#6,9:181\n411#6:196\n412#6,2:213\n402#6,9:232\n411#6:247\n412#6,2:249\n85#7:253\n117#7,2:254\n85#7:256\n117#7,2:257\n*S KotlinDebug\n*F\n+ 1 AuthControls.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/AuthControlsKt\n*L\n40#1:101\n48#1:108\n51#1:109\n54#1:122\n55#1:123\n58#1:152\n66#1:163\n75#1:197\n76#1:198\n76#1:199\n79#1:212\n90#1:217\n92#1:218\n93#1:219\n96#1:248\n41#1:102,6\n52#1:110,6\n53#1:116,6\n65#1:157,6\n77#1:200,6\n78#1:206,6\n45#1:124,6\n45#1:156\n66#1:164\n66#1:165,10\n66#1:216\n87#1:220,6\n87#1:252\n45#1:130,6\n45#1:145,6\n45#1:155\n66#1:175,6\n66#1:190,6\n66#1:215\n87#1:226,6\n87#1:241,6\n87#1:251\n45#1:136,9\n45#1:151\n45#1:153,2\n66#1:181,9\n66#1:196\n66#1:213,2\n87#1:232,9\n87#1:247\n87#1:249,2\n41#1:253\n41#1:254,2\n65#1:256\n65#1:257,2\n*E\n"})
public final class AuthControlsKt {
    private static final long ButtonGlow = ColorKt.Color((long)0xFFFF6F60L);

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=461942075, startOffset=1589, endOffset=3005)
    public static final void AuthPrimaryButton(String label, boolean loading, boolean enabled, Function0<Unit> onClick, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)label, (String)"label");
        Intrinsics.checkNotNullParameter(onClick, (String)"onClick");
        $composer = $composer.startRestartGroup(461942075);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)label) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(loading) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changed(enabled) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changedInstance(onClick) ? 2048 : 1024;
        }
        if ($composer.shouldExecute(($dirty & 0x493) != 1170, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            Function1 function1;
            Object object;
            Function1 value$iv;
            List list;
            Object object2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)461942075, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.AuthPrimaryButton (AuthControls.kt:37)");
            }
            boolean active = enabled && !loading;
            RoundedCornerShape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)16.0f));
            MutableInteractionSource $this$cache$iv = $composer;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                MutableState value$iv2 = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv.updateRememberedValue((Object)value$iv2);
                object2 = value$iv2;
            } else {
                object2 = it$iv;
            }
            $this$cache$iv = (MutableState)object2;
            MutableState focused$delegate = $this$cache$iv;
            if (active) {
                MutableInteractionSource mutableInteractionSource = new Color[2];
                $this$cache$iv = mutableInteractionSource;
                mutableInteractionSource[0] = Color.box-impl((long)DesktopColors.INSTANCE.getBrand-0d7_KjU());
                $this$cache$iv[1] = Color.box-impl((long)ButtonGlow);
                list = CollectionsKt.listOf((Object[])$this$cache$iv);
            } else {
                Color[] colorArray = new Color[2];
                $this$cache$iv = colorArray;
                colorArray[0] = Color.box-impl((long)Color.copy-wmQWz5c$default((long)DesktopColors.INSTANCE.getBrand-0d7_KjU(), (float)0.35f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
                $this$cache$iv[1] = Color.box-impl((long)Color.copy-wmQWz5c$default((long)ButtonGlow, (float)0.35f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
                list = CollectionsKt.listOf((Object[])$this$cache$iv);
            }
            Brush brush = Brush.Companion.horizontalGradient-8A-3gB4$default((Brush.Companion)Brush.Companion, (List)list, (float)0.0f, (float)0.0f, (int)0, (int)14, null);
            Modifier modifier = BackgroundKt.background$default((Modifier)ClipKt.clip((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null).then(active ? ShadowKt.shadow-s4CzXII$default((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)20.0f), (Shape)((Shape)shape), (boolean)false, (long)DesktopColors.INSTANCE.getBrand-0d7_KjU(), (long)DesktopColors.INSTANCE.getBrand-0d7_KjU(), (int)4, null) : (Modifier)Modifier.Companion), (Shape)((Shape)shape)), (Brush)brush, null, (float)0.0f, (int)6, null);
            brush = focused$delegate;
            brush = (State)brush;
            Modifier modifier2 = BorderKt.border-xT4_qwU((Modifier)modifier, (float)Dp.constructor-impl((float)2.0f), (long)((Boolean)brush.getValue() != false ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getTransparent-0d7_KjU()), (Shape)((Shape)shape));
            MutableInteractionSource $this$cache$iv2 = $composer;
            Object it$iv2 = $this$cache$iv2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                shape = modifier2;
                modifier2 = shape;
                value$iv = arg_0 -> AuthControlsKt.AuthPrimaryButton$lambda$3$0(focused$delegate, arg_0);
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv2;
            }
            value$iv = (Function1)object;
            brush = FocusChangedModifierKt.onFocusChanged((Modifier)modifier2, (Function1)value$iv);
            MutableInteractionSource $this$cache$iv3 = $composer;
            Object it$iv3 = $this$cache$iv3.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                value$iv = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv3.updateRememberedValue((Object)value$iv);
                function1 = value$iv;
            } else {
                function1 = value$iv;
            }
            $this$cache$iv2 = (MutableInteractionSource)function1;
            value$iv = $this$cache$iv2;
            brush = PaddingKt.padding-VpY3zN4$default((Modifier)ClickableKt.clickable-O2vRcR0$default((Modifier)brush, (MutableInteractionSource)value$iv, null, (boolean)active, null, null, onClick, (int)24, null), (float)0.0f, (float)Dp.constructor-impl((float)14.0f), (int)1, null);
            value$iv = Arrangement.INSTANCE.spacedBy-D5KLDUw(Dp.constructor-impl((float)10.0f), Alignment.Companion.getCenterHorizontally());
            $this$cache$iv2 = Alignment.Companion.getCenterVertically();
            MutableInteractionSource $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)54);
            MutableInteractionSource $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            MutableInteractionSource $composer$iv$iv$iv = $composer$iv$iv;
            if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv.startReusableNode();
            if ($composer$iv$iv$iv.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            MutableInteractionSource $composer$iv2 = $composer$iv$iv$iv;
            RowScope cfr_ignored_0 = (RowScope)RowScopeInstance.INSTANCE;
            if (loading) {
                $composer2.startReplaceGroup(-1567165406);
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8((Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)18.0f)), (long)Color.Companion.getWhite-0d7_KjU(), (float)Dp.constructor-impl((float)2.0f), (long)0L, (int)0, (float)0.0f, (Composer)$composer2, (int)438, (int)56);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1337392189);
                $composer2.endReplaceGroup();
            }
            TextKt.Text-Nvy7gAk((String)label, null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)(active ? 1.0f : 0.6f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)15), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)(0x186000 | 0xE & $dirty), (int)0, (int)262058);
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_3;
            void var2_2;
            void var1_1;
            String string2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> AuthControlsKt.AuthPrimaryButton$lambda$6(string2, (boolean)var1_1, (boolean)var2_2, (Function0)var3_3, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1462832390, startOffset=3028, endOffset=4000)
    public static final void AuthLink(String prefix, String action, Function0<Unit> onClick, Composer $composer, int $changed) {
        void var3_3;
        Intrinsics.checkNotNullParameter((Object)prefix, (String)"prefix");
        Intrinsics.checkNotNullParameter((Object)action, (String)"action");
        Intrinsics.checkNotNullParameter(onClick, (String)"onClick");
        $composer = $composer.startRestartGroup(-1462832390);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)prefix) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed((Object)action) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changedInstance(onClick) ? 256 : 128;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            Object object;
            Object object2;
            Function1 value$iv;
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            MeasurePolicy horizontalArrangement$iv;
            MeasurePolicy measurePolicy$iv;
            MutableState mutableState;
            Object object3;
            Composer $this$cache$iv;
            Object it$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1462832390, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.AuthLink (AuthControls.kt:63)");
            }
            if ((it$iv = ($this$cache$iv = $composer).rememberedValue()) == Composer.Companion.getEmpty()) {
                MutableState value$iv2 = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv.updateRememberedValue((Object)value$iv2);
                object3 = value$iv2;
            } else {
                object3 = it$iv;
            }
            MutableState focused$delegate = mutableState = (MutableState)object3;
            $this$cache$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)6.0f));
            Composer $composer$iv = $composer;
            Modifier modifier$iv = (Modifier)Modifier.Companion;
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            horizontalArrangement$iv = measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)6);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv = $composer$iv$iv;
            if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv.startReusableNode();
            if ($composer$iv$iv$iv.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            RowScope cfr_ignored_0 = (RowScope)RowScopeInstance.INSTANCE;
            if (((CharSequence)prefix).length() > 0) {
                $composer2.startReplaceGroup(2002016389);
                TextKt.Text-Nvy7gAk((String)prefix, null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.55f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)13), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)(0x6180 | 0xE & $dirty), (int)0, (int)262122);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1933034148);
                $composer2.endReplaceGroup();
            }
            long l = Color.Companion.getWhite-0d7_KjU();
            long l2 = TextUnitKt.getSp((int)13);
            FontWeight fontWeight = FontWeight.Companion.getBold();
            TextDecoration textDecoration = AuthControlsKt.AuthLink$lambda$1((MutableState<Boolean>)focused$delegate) ? TextDecoration.Companion.getUnderline() : TextDecoration.Companion.getNone();
            Object object4 = BorderKt.border-xT4_qwU((Modifier)ClipKt.clip((Modifier)((Modifier)Modifier.Companion), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)6.0f)))), (float)Dp.constructor-impl((float)1.5f), (long)(AuthControlsKt.AuthLink$lambda$1((MutableState<Boolean>)focused$delegate) ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getTransparent-0d7_KjU()), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)6.0f))));
            void $this$cache$iv2 = $composer2;
            Object it$iv2 = $this$cache$iv2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                it$iv2 = object4;
                object4 = it$iv2;
                value$iv = arg_0 -> AuthControlsKt.AuthLink$lambda$3$0$0(focused$delegate, arg_0);
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv2;
            }
            value$iv = (Function1)object2;
            Object object5 = FocusChangedModifierKt.onFocusChanged((Modifier)object4, (Function1)value$iv);
            $this$cache$iv2 = $composer2;
            it$iv2 = $this$cache$iv2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                it$iv2 = object5;
                object5 = it$iv2;
                value$iv = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv2;
            }
            MutableInteractionSource mutableInteractionSource = (MutableInteractionSource)object;
            mutableInteractionSource = PaddingKt.padding-VpY3zN4((Modifier)ClickableKt.clickable-O2vRcR0$default((Modifier)object5, (MutableInteractionSource)mutableInteractionSource, null, (boolean)false, null, null, onClick, (int)28, null), (float)Dp.constructor-impl((float)4.0f), (float)Dp.constructor-impl((float)2.0f));
            TextKt.Text-Nvy7gAk((String)action, (Modifier)mutableInteractionSource, (long)l, null, (long)l2, null, (FontWeight)fontWeight, null, (long)0L, (TextDecoration)textDecoration, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)(0x186180 | 0xE & $dirty >> 3), (int)0, (int)261544);
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var3_3.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            void var1_1;
            String string2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> AuthControlsKt.AuthLink$lambda$4(string2, (String)var1_1, (Function0)var2_2, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-953038733, startOffset=4023, endOffset=4579)
    public static final void AuthError(String message, Composer $composer, int $changed) {
        void var1_1;
        $composer = $composer.startRestartGroup(-953038733);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)message) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            void var3_3;
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-953038733, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.AuthError (AuthControls.kt:84)");
            }
            if (message == null) {
                ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
                if (scopeUpdateScope != null) {
                    scopeUpdateScope.updateScope((arg_0, arg_1) -> AuthControlsKt.AuthError$lambda$0(message, $changed, arg_0, arg_1));
                    return;
                }
                return;
            }
            Modifier modifier = PaddingKt.padding-3ABfNKs((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)12.0f)))), (long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4293874512L), (float)0.12f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null), (float)Dp.constructor-impl((float)12.0f));
            Arrangement.Horizontal horizontal = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)10.0f));
            Alignment.Vertical vertical = Alignment.Companion.getCenterVertically();
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)54);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv = $composer$iv$iv;
            if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv.startReusableNode();
            if ($composer$iv$iv$iv.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            RowScope $this$AuthError_u24lambda_u241 = (RowScope)RowScopeInstance.INSTANCE;
            StateMascotKt.StateMascot-6a0pyJM(StateMascotPose.Error, null, Dp.constructor-impl((float)36.0f), (Composer)$composer2, 390, 2);
            String string2 = message;
            long l = ColorKt.Color((long)4293874512L);
            long l2 = TextUnitKt.getSp((int)13);
            TextKt.Text-Nvy7gAk((String)string2, (Modifier)RowScope.weight$default((RowScope)$this$AuthError_u24lambda_u241, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (long)l, null, (long)l2, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)(0x6180 | 0xE & var3_3), (int)0, (int)262120);
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var1_1.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            String string3;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> AuthControlsKt.AuthError$lambda$2(string3, (int)var2_2, arg_0, arg_1));
            return;
        }
    }

    private static final boolean AuthPrimaryButton$lambda$1(MutableState<Boolean> $focused$delegate) {
        State state2 = (State)$focused$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void AuthPrimaryButton$lambda$2(MutableState<Boolean> $focused$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final boolean AuthLink$lambda$1(MutableState<Boolean> $focused$delegate) {
        State state2 = (State)$focused$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void AuthLink$lambda$2(MutableState<Boolean> $focused$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit AuthPrimaryButton$lambda$3$0(MutableState $focused$delegate, FocusState it) {
        MutableState mutableState;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        boolean bl = var1_1.isFocused();
        Boolean bl2 = bl;
        mutableState.setValue((Object)bl2);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit AuthPrimaryButton$lambda$6(String $label, boolean $loading, boolean $enabled, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        AuthControlsKt.AuthPrimaryButton($label, (boolean)var1_1, (boolean)var2_2, (Function0<Unit>)var3_3, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit AuthLink$lambda$3$0$0(MutableState $focused$delegate, FocusState it) {
        MutableState mutableState;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        boolean bl = var1_1.isFocused();
        Boolean bl2 = bl;
        mutableState.setValue((Object)bl2);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit AuthLink$lambda$4(String $prefix, String $action, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        AuthControlsKt.AuthLink($prefix, (String)var1_1, (Function0<Unit>)var2_2, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var3_3 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit AuthError$lambda$0(String $message, int $$changed, Composer $composer, int $force) {
        void var1_1;
        void var2_2;
        AuthControlsKt.AuthError($message, (Composer)var2_2, RecomposeScopeImplKt.updateChangedFlags((int)(var1_1 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit AuthError$lambda$2(String $message, int $$changed, Composer $composer, int $force) {
        void var1_1;
        void var2_2;
        AuthControlsKt.AuthError($message, (Composer)var2_2, RecomposeScopeImplKt.updateChangedFlags((int)(var1_1 | 1)));
        return Unit.INSTANCE;
    }
}

