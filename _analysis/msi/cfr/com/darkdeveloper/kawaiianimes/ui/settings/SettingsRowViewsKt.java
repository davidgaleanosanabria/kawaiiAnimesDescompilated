/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.SingleValueAnimationKt
 *  androidx.compose.animation.core.AnimationSpec
 *  androidx.compose.animation.core.AnimationSpecKt
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.BorderKt
 *  androidx.compose.foundation.ClickableKt
 *  androidx.compose.foundation.interaction.InteractionSourceKt
 *  androidx.compose.foundation.interaction.MutableInteractionSource
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material.icons.Icons$Rounded
 *  androidx.compose.material.icons.rounded.ChevronLeftKt
 *  androidx.compose.material.icons.rounded.ChevronRightKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.Alignment$Vertical
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.draw.AlphaKt
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.settings;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.ChevronLeftKt;
import androidx.compose.material.icons.rounded.ChevronRightKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopColors;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopShapes;
import com.darkdeveloper.kawaiianimes.ui.settings.SettingRow;
import com.darkdeveloper.kawaiianimes.ui.settings.SettingsGroup;
import java.lang.runtime.SwitchBootstraps;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001b\u0002\b\u0005b\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u00a2\u0006\u0002\u0010\u0004\u001a=\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u000fH\u0001b\u0002\b\u0005b\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u00a2\u0006\u0002\u0010\u0010\u001a'\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\rH\u0003b\u0002\b\u0005b\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u00a2\u0006\u0002\u0010\u0013\u001a/\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\rH\u0003b\u0002\b\u0005b\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u00a2\u0006\u0002\u0010\u0017\u001a'\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0016H\u0003b\u0002\b\u0005b\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u00a2\u0006\u0002\u0010\u0019\u00a8\u0006\u001a\u00b2\u0006\n\u0010\u001b\u001a\u00020\u001cX\u008a\u0084\u0002\u00b2\u0006\n\u0010\u001d\u001a\u00020\u001cX\u008a\u0084\u0002\u00b2\u0006\n\u0010\u001e\u001a\u00020\u001cX\u008a\u0084\u0002"}, d2={"SettingsGroupHeader", "", "group", "Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingsGroup;", "(Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingsGroup;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "SettingsRowView", "row", "Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingRow;", "focused", "", "onClick", "Lkotlin/Function0;", "(Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingRow;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ToggleSwitch", "checked", "(ZLandroidx/compose/runtime/Composer;I)V", "ChoiceValue", "label", "", "(Ljava/lang/String;ZLandroidx/compose/runtime/Composer;I)V", "ActionPill", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "ring", "Landroidx/compose/ui/graphics/Color;", "background", "track"})
@SourceDebugExtension(value={"SMAP\nSettingsRowViews.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SettingsRowViews.kt\ncom/darkdeveloper/kawaiianimes/ui/settings/SettingsRowViewsKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,117:1\n142#2:118\n142#2:119\n142#2:148\n142#2:153\n142#2:154\n142#2:161\n142#2:162\n142#2:191\n142#2:231\n142#2:264\n142#2:269\n142#2:270\n142#2:299\n142#2:300\n142#2:305\n99#3,6:120\n106#3:152\n99#3,6:163\n106#3:230\n99#3,6:271\n106#3:304\n81#4,6:126\n88#4,6:141\n96#4:151\n81#4,6:169\n88#4,6:184\n81#4,6:201\n88#4,6:216\n96#4:225\n96#4:229\n81#4,6:242\n88#4,6:257\n96#4:267\n81#4,6:277\n88#4,6:292\n96#4:303\n402#5,9:132\n411#5:147\n412#5,2:149\n402#5,9:175\n411#5:190\n402#5,9:207\n411#5,3:222\n412#5,2:227\n402#5,9:248\n411#5:263\n412#5,2:265\n402#5,9:283\n411#5:298\n412#5,2:301\n1047#6,6:155\n87#7:192\n85#7,8:193\n94#7:226\n70#8:232\n67#8,9:233\n77#8:268\n85#9:306\n85#9:307\n85#9:308\n*S KotlinDebug\n*F\n+ 1 SettingsRowViews.kt\ncom/darkdeveloper/kawaiianimes/ui/settings/SettingsRowViewsKt\n*L\n42#1:118\n43#1:119\n46#1:148\n58#1:153\n62#1:154\n64#1:161\n65#1:162\n68#1:191\n83#1:231\n86#1:264\n97#1:269\n98#1:270\n101#1:299\n103#1:300\n114#1:305\n41#1:120,6\n41#1:152\n55#1:163,6\n55#1:230\n96#1:271,6\n96#1:304\n41#1:126,6\n41#1:141,6\n41#1:151\n55#1:169,6\n55#1:184,6\n68#1:201,6\n68#1:216,6\n68#1:225\n55#1:229\n83#1:242,6\n83#1:257,6\n83#1:267\n96#1:277,6\n96#1:292,6\n96#1:303\n41#1:132,9\n41#1:147\n41#1:149,2\n55#1:175,9\n55#1:190\n68#1:207,9\n68#1:222,3\n55#1:227,2\n83#1:248,9\n83#1:263\n83#1:265,2\n96#1:283,9\n96#1:298\n96#1:301,2\n63#1:155,6\n68#1:192\n68#1:193,8\n68#1:226\n83#1:232\n83#1:233,9\n83#1:268\n53#1:306\n54#1:307\n82#1:308\n*E\n"})
public final class SettingsRowViewsKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-41382377, startOffset=1759, endOffset=2248)
    public static final void SettingsGroupHeader(SettingsGroup group, Composer $composer, int $changed) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)group, (String)"group");
        $composer = $composer.startRestartGroup(-41382377);
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= (($changed & 8) == 0 ? $composer.changed((Object)group) : $composer.changedInstance((Object)group)) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty2 & 3) != 2, $dirty2 & 1)) {
            void var3_4;
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-41382377, (int)$dirty2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.settings.SettingsGroupHeader (SettingsRowViews.kt:39)");
            }
            Modifier $dirty2 = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            float f = Dp.constructor-impl((float)44.0f);
            float f2 = Dp.constructor-impl((float)40.0f);
            float f3 = Dp.constructor-impl((float)22.0f);
            float f4 = Dp.constructor-impl((float)4.0f);
            $dirty2 = PaddingKt.padding-qDBjuR0((Modifier)$dirty2, (float)f, (float)f3, (float)f2, (float)f4);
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
            RowScope cfr_ignored_0 = (RowScope)RowScopeInstance.INSTANCE;
            horizontal = group.getIcon();
            long l = DesktopColors.INSTANCE.getBrand-0d7_KjU();
            Modifier modifier = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)22.0f));
            IconKt.Icon-ww6aTOc((ImageVector)horizontal, null, (Modifier)modifier, (long)l, (Composer)$composer2, (int)432, (int)0);
            TextKt.Text-Nvy7gAk((String)group.getTitle(), null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)20), null, (FontWeight)FontWeight.Companion.getExtraBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)var3_4, (int)1597824, (int)0, (int)262058);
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
            SettingsGroup settingsGroup;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> SettingsRowViewsKt.SettingsGroupHeader$lambda$1(settingsGroup, (int)var2_2, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-994447654, startOffset=2271, endOffset=3805)
    public static final void SettingsRowView(SettingRow row, boolean focused, Function0<Unit> onClick, Composer $composer, int $changed) {
        void var3_3;
        Intrinsics.checkNotNullParameter((Object)row, (String)"row");
        Intrinsics.checkNotNullParameter(onClick, (String)"onClick");
        $composer = $composer.startRestartGroup(-994447654);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)row) : $composer.changedInstance((Object)row)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(focused) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changedInstance(onClick) ? 256 : 128;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalArrangement$iv;
            void $composer3;
            void measurePolicy$iv$iv2;
            void modifier$iv$iv2;
            MeasurePolicy modifier$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            Object object;
            MutableInteractionSource value$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-994447654, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.settings.SettingsRowView (SettingsRowViews.kt:51)");
            }
            State ring$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)(focused ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getTransparent-0d7_KjU()), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), (String)"settingRing", null, (Composer)$composer, (int)432, (int)8);
            State background$delegate322 = SingleValueAnimationKt.animateColorAsState-euL9pac((long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)(focused ? 0.12f : 0.06f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), (String)"settingBackground", null, (Composer)$composer, (int)432, (int)8);
            State state2 = background$delegate322;
            background$delegate322 = state2;
            background$delegate322 = state2;
            State state3 = ring$delegate;
            background$delegate322 = state3;
            background$delegate322 = state3;
            ring$delegate = BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)AlphaKt.alpha((Modifier)PaddingKt.padding-VpY3zN4((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)40.0f), (float)Dp.constructor-impl((float)4.0f)), (float)(row.getEnabled() ? 1.0f : 0.4f)), (Shape)((Shape)DesktopShapes.INSTANCE.getRow())), (long)((Color)state2.getValue()).unbox-impl(), null, (int)2, null), (float)Dp.constructor-impl((float)2.0f), (long)((Color)state3.getValue()).unbox-impl(), (Shape)((Shape)DesktopShapes.INSTANCE.getRow()));
            boolean background$delegate322 = row.getEnabled();
            Composer $this$cache$iv = $composer;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                value$iv = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            value$iv = (MutableInteractionSource)object;
            $this$cache$iv = value$iv;
            ring$delegate = PaddingKt.padding-VpY3zN4((Modifier)ClickableKt.clickable-O2vRcR0$default((Modifier)ring$delegate, (MutableInteractionSource)$this$cache$iv, null, (boolean)background$delegate322, null, null, onClick, (int)24, null), (float)Dp.constructor-impl((float)22.0f), (float)Dp.constructor-impl((float)16.0f));
            Arrangement.Horizontal background$delegate322 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)20.0f));
            $this$cache$iv = Alignment.Companion.getCenterVertically();
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)54);
            it$iv = modifier$iv;
            modifier$iv = measurePolicy$iv;
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv2);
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            RowScope compositeKeyHash$iv$iv22 = (RowScope)RowScopeInstance.INSTANCE;
            compositeKeyHash$iv$iv22 = RowScope.weight$default((RowScope)compositeKeyHash$iv$iv22, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null);
            localMap$iv$iv = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)3.0f));
            void $composer$iv3 = $composer3;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv3, (int)6);
            void $composer$iv$iv2 = $composer$iv3;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv2 = $composer$iv$iv2;
            if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv2.startReusableNode();
            if ($composer$iv$iv$iv2.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv2.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv4 = $composer$iv$iv$iv2;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk((String)row.getTitle(), null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)15), null, (FontWeight)FontWeight.Companion.getSemiBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)1597824, (int)0, (int)262058);
            TextKt.Text-Nvy7gAk((String)row.getSubtitle(), null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.55f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)12), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)24960, (int)0, (int)262122);
            $composer$iv$iv$iv2.endNode();
            switch (SwitchBootstraps.typeSwitch("typeSwitch", new Object[]{SettingRow.Toggle.class, SettingRow.Choice.class, SettingRow.Action.class}, (Object)row, 0)) {
                case 0: {
                    $composer3.startReplaceGroup(904817335);
                    SettingsRowViewsKt.ToggleSwitch(((SettingRow.Toggle)row).getChecked(), (Composer)$composer3, 0);
                    $composer3.endReplaceGroup();
                    break;
                }
                case 1: {
                    $composer3.startReplaceGroup(904819330);
                    SettingsRowViewsKt.ChoiceValue(((SettingRow.Choice)row).getValueLabel(), focused, (Composer)$composer3, 0x70 & $dirty);
                    $composer3.endReplaceGroup();
                    break;
                }
                case 2: {
                    $composer3.startReplaceGroup(904821651);
                    SettingsRowViewsKt.ActionPill(((SettingRow.Action)row).getLabel(), (Composer)$composer3, 0);
                    $composer3.endReplaceGroup();
                    break;
                }
                default: {
                    $composer3.startReplaceGroup(904815957);
                    $composer3.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
            }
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
            SettingRow settingRow;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> SettingsRowViewsKt.SettingsRowView$lambda$4(settingRow, (boolean)var1_1, (Function0)var2_2, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=540319024, startOffset=3827, endOffset=4380)
    private static final void ToggleSwitch(boolean checked, Composer $composer, int $changed) {
        void var1_1;
        $composer = $composer.startRestartGroup(540319024);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(checked) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            void var3_4;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)540319024, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.settings.ToggleSwitch (SettingsRowViews.kt:80)");
            }
            State track$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)(checked ? DesktopColors.INSTANCE.getBrand-0d7_KjU() : Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.18f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), (String)"switchTrack", null, (Composer)$composer, (int)432, (int)8);
            track$delegate = PaddingKt.padding-3ABfNKs((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.size-VpY3zN4((Modifier)SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)46.0f)), (float)Dp.constructor-impl((float)46.0f), (float)Dp.constructor-impl((float)26.0f)), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)50))), (long)SettingsRowViewsKt.ToggleSwitch$lambda$0((State<Color>)track$delegate), null, (int)2, null), (float)Dp.constructor-impl((float)3.0f));
            Composer $composer$iv = $composer;
            Alignment alignment = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)alignment, (boolean)false);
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
            alignment = (BoxScope)BoxScopeInstance.INSTANCE;
            BoxKt.Box((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)alignment.align(SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)20.0f)), checked ? Alignment.Companion.getCenterEnd() : Alignment.Companion.getCenterStart()), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape())), (long)Color.Companion.getWhite-0d7_KjU(), null, (int)2, null), (Composer)var3_4, (int)0);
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
            boolean bl;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> SettingsRowViewsKt.ToggleSwitch$lambda$2(bl, (int)var2_2, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=409573363, startOffset=4402, endOffset=5139)
    private static final void ChoiceValue(String label, boolean focused, Composer $composer, int $changed) {
        void var2_2;
        $composer = $composer.startRestartGroup(409573363);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)label) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(focused) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)409573363, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.settings.ChoiceValue (SettingsRowViews.kt:94)");
            }
            Modifier modifier = PaddingKt.padding-VpY3zN4((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)((Modifier)Modifier.Companion), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)50))), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.1f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null), (float)Dp.constructor-impl((float)10.0f), (float)Dp.constructor-impl((float)6.0f));
            Arrangement.Horizontal horizontal = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)6.0f));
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
            RowScope cfr_ignored_0 = (RowScope)RowScopeInstance.INSTANCE;
            horizontal = ChevronLeftKt.getChevronLeft((Icons.Rounded)Icons.Rounded.INSTANCE);
            long l = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)(focused ? 1.0f : 0.4f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            Modifier modifier2 = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)18.0f));
            IconKt.Icon-ww6aTOc((ImageVector)horizontal, null, (Modifier)modifier2, (long)l, (Composer)$composer2, (int)432, (int)0);
            long l2 = Color.Companion.getWhite-0d7_KjU();
            long l3 = TextUnitKt.getSp((int)13);
            horizontal = FontWeight.Companion.getBold();
            TextKt.Text-Nvy7gAk((String)label, null, (long)l2, null, (long)l3, null, (FontWeight)horizontal, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)1, (int)0, null, null, (Composer)$composer2, (int)(0x186180 | 0xE & $dirty), (int)27648, (int)237482);
            horizontal = ChevronRightKt.getChevronRight((Icons.Rounded)Icons.Rounded.INSTANCE);
            l = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)(focused ? 1.0f : 0.4f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            modifier2 = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)18.0f));
            IconKt.Icon-ww6aTOc((ImageVector)horizontal, null, (Modifier)modifier2, (long)l, (Composer)$composer2, (int)432, (int)0);
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var2_2.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_3;
            void var1_1;
            String string2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> SettingsRowViewsKt.ChoiceValue$lambda$1(string2, (boolean)var1_1, (int)var3_3, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-596963542, startOffset=5161, endOffset=5473)
    private static final void ActionPill(String label, Composer $composer, int $changed) {
        void var1_1;
        $composer = $composer.startRestartGroup(-596963542);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)label) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            void var3_3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-596963542, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.settings.ActionPill (SettingsRowViews.kt:107)");
            }
            long l = Color.Companion.getWhite-0d7_KjU();
            long l2 = TextUnitKt.getSp((int)13);
            FontWeight fontWeight = FontWeight.Companion.getBold();
            Modifier modifier = PaddingKt.padding-VpY3zN4((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)((Modifier)Modifier.Companion), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)50))), (long)Color.copy-wmQWz5c$default((long)DesktopColors.INSTANCE.getBrand-0d7_KjU(), (float)0.85f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null), (float)Dp.constructor-impl((float)18.0f), (float)Dp.constructor-impl((float)8.0f));
            TextKt.Text-Nvy7gAk((String)label, (Modifier)modifier, (long)l, null, (long)l2, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)(0x186180 | 0xE & var3_3), (int)0, (int)262056);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var1_1.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            String string2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> SettingsRowViewsKt.ActionPill$lambda$0(string2, (int)var2_2, arg_0, arg_1));
            return;
        }
    }

    private static final long SettingsRowView$lambda$0(State<Color> $ring$delegate) {
        State<Color> state2 = $ring$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    private static final long SettingsRowView$lambda$1(State<Color> $background$delegate) {
        State<Color> state2 = $background$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    private static final long ToggleSwitch$lambda$0(State<Color> $track$delegate) {
        State<Color> state2 = $track$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SettingsGroupHeader$lambda$1(SettingsGroup $group, int $$changed, Composer $composer, int $force) {
        void var1_1;
        void var2_2;
        SettingsRowViewsKt.SettingsGroupHeader($group, (Composer)var2_2, RecomposeScopeImplKt.updateChangedFlags((int)(var1_1 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SettingsRowView$lambda$4(SettingRow $row, boolean $focused, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        SettingsRowViewsKt.SettingsRowView($row, (boolean)var1_1, (Function0<Unit>)var2_2, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var3_3 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ToggleSwitch$lambda$2(boolean $checked, int $$changed, Composer $composer, int $force) {
        void var1_1;
        void var2_2;
        SettingsRowViewsKt.ToggleSwitch($checked, (Composer)var2_2, RecomposeScopeImplKt.updateChangedFlags((int)(var1_1 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ChoiceValue$lambda$1(String $label, boolean $focused, int $$changed, Composer $composer, int $force) {
        void var2_2;
        void var3_3;
        void var1_1;
        SettingsRowViewsKt.ChoiceValue($label, (boolean)var1_1, (Composer)var3_3, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ActionPill$lambda$0(String $label, int $$changed, Composer $composer, int $force) {
        void var1_1;
        void var2_2;
        SettingsRowViewsKt.ActionPill($label, (Composer)var2_2, RecomposeScopeImplKt.updateChangedFlags((int)(var1_1 | 1)));
        return Unit.INSTANCE;
    }
}

