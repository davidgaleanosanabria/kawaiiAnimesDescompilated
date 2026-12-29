/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.SingleValueAnimationKt
 *  androidx.compose.animation.core.Animatable
 *  androidx.compose.animation.core.AnimatableKt
 *  androidx.compose.animation.core.AnimateAsStateKt
 *  androidx.compose.animation.core.AnimationSpec
 *  androidx.compose.animation.core.AnimationSpecKt
 *  androidx.compose.animation.core.AnimationVector1D
 *  androidx.compose.animation.core.Easing
 *  androidx.compose.animation.core.EasingKt
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.BorderKt
 *  androidx.compose.foundation.HoverableKt
 *  androidx.compose.foundation.ScrollKt
 *  androidx.compose.foundation.ScrollState
 *  androidx.compose.foundation.interaction.HoverInteractionKt
 *  androidx.compose.foundation.interaction.InteractionSource
 *  androidx.compose.foundation.interaction.InteractionSourceKt
 *  androidx.compose.foundation.interaction.MutableInteractionSource
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.layout.SpacerKt
 *  androidx.compose.foundation.relocation.BringIntoViewRequester
 *  androidx.compose.foundation.relocation.BringIntoViewRequesterKt
 *  androidx.compose.foundation.selection.SelectableKt
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableInferredTarget
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocal
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.EffectsKt
 *  androidx.compose.runtime.MutableState
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.SnapshotStateKt
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.graphics.Brush
 *  androidx.compose.ui.graphics.Brush$Companion
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.GraphicsLayerModifierKt
 *  androidx.compose.ui.graphics.GraphicsLayerScope
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.layout.OnRemeasuredModifierKt
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.semantics.Role
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.IntSize
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlinx.coroutines.CoroutineScope
 */
package com.darkdeveloper.kawaiianimes.ui.navigation;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.HoverableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.interaction.HoverInteractionKt;
import androidx.compose.foundation.interaction.InteractionSource;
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
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.relocation.BringIntoViewRequester;
import androidx.compose.foundation.relocation.BringIntoViewRequesterKt;
import androidx.compose.foundation.selection.SelectableKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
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
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasEffects;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasEffectsKt;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasNavPalette;
import com.darkdeveloper.kawaiianimes.ui.navigation.ComposableSingletons$DesktopRailKt;
import com.darkdeveloper.kawaiianimes.ui.navigation.RailBadge;
import com.darkdeveloper.kawaiianimes.ui.navigation.RailItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000z\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a\u007f\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t2\u001e\b\u0002\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00040\u000b\u00a2\u0006\u0002\b\u0011\u00a2\u0006\u0002\b\u0012H\u0001b\u0002\b\u0011b\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u00a2\u0006\u0002\u0010\u0013\u001aE\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u001dH\u0003b\u0002\b\u0011b\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!\u00a2\u0006\u0002\u0010\u001e\u001a1\u0010\"\u001a\u00020\u00042\u0006\u0010#\u001a\u00020$2\b\b\u0002\u0010\f\u001a\u00020\rH\u0003b\u0002\b\u0011b\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!\u00a2\u0006\u0002\u0010%\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\u00a8\u0006&\u00b2\u0006\n\u0010'\u001a\u00020(X\u008a\u008e\u0002\u00b2\u0006\n\u0010)\u001a\u00020\u001aX\u008a\u0084\u0002\u00b2\u0006\n\u0010*\u001a\u00020+X\u008a\u0084\u0002\u00b2\u0006\n\u0010,\u001a\u00020\u0001X\u008a\u0084\u0002\u00b2\u0006\n\u0010-\u001a\u00020.X\u008a\u0084\u0002\u00b2\u0006\n\u0010/\u001a\u00020\u0001X\u008a\u0084\u0002\u00b2\u0006\n\u00100\u001a\u00020.X\u008a\u0084\u0002"}, d2={"RailWidth", "Landroidx/compose/ui/unit/Dp;", "F", "DesktopRail", "", "items", "", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/RailItem;", "selectedId", "", "onSelect", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "focusedId", "footer", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]", "RailEntry", "item", "selected", "", "keyboardFocused", "onClick", "Lkotlin/Function0;", "(Lcom/darkdeveloper/kawaiianimes/ui/navigation/RailItem;ZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "RailBadgeView", "badge", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/RailBadge;", "(Lcom/darkdeveloper/kawaiianimes/ui/navigation/RailBadge;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "KawaiiAnimesKMP:composeApp", "measuredSize", "Landroidx/compose/ui/unit/IntSize;", "hovered", "tint", "Landroidx/compose/ui/graphics/Color;", "pillWidth", "pillAlpha", "", "barHeight", "lift"})
@SourceDebugExtension(value={"SMAP\nDesktopRail.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopRail.kt\ncom/darkdeveloper/kawaiianimes/ui/navigation/DesktopRailKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,234:1\n75#2:235\n75#2:329\n142#3:236\n142#3:237\n142#3:266\n142#3:336\n142#3:337\n142#3:338\n142#3:339\n142#3:340\n142#3:378\n142#3:379\n142#3:413\n142#3:445\n142#3:446\n142#3:447\n142#3:448\n142#3:460\n142#3:461\n142#3:462\n142#3:499\n142#3:526\n142#3:536\n87#4,6:238\n87#4,6:267\n94#4:306\n94#4:310\n87#4:380\n83#4,10:381\n94#4:503\n81#5,6:244\n88#5,6:259\n81#5,6:273\n88#5,6:288\n96#5:305\n96#5:309\n81#5,6:356\n88#5,6:371\n81#5,6:391\n88#5,6:406\n81#5,6:423\n88#5,6:438\n96#5:458\n81#5,6:473\n88#5,6:488\n96#5:497\n96#5:502\n96#5:506\n402#6,9:250\n411#6:265\n402#6,9:279\n411#6:294\n412#6,2:303\n412#6,2:307\n402#6,9:362\n411#6:377\n402#6,9:397\n411#6:412\n402#6,9:429\n411#6:444\n412#6,2:456\n402#6,9:479\n411#6,3:494\n412#6,2:500\n412#6,2:504\n2199#7:295\n2200#7:302\n1047#8,6:296\n1047#8,6:311\n1047#8,6:317\n1047#8,6:323\n1047#8,6:330\n1047#8,6:341\n1047#8,6:449\n1047#8,6:508\n1047#8,6:514\n1047#8,6:520\n70#9:347\n68#9,8:348\n70#9:414\n68#9,8:415\n77#9:459\n70#9:463\n67#9,9:464\n77#9:498\n77#9:507\n1#10:455\n85#11:527\n117#11,2:528\n85#11:530\n85#11:531\n85#11:532\n85#11:533\n85#11:534\n85#11:535\n*S KotlinDebug\n*F\n+ 1 DesktopRail.kt\ncom/darkdeveloper/kawaiianimes/ui/navigation/DesktopRailKt\n*L\n69#1:235\n109#1:329\n80#1:236\n82#1:237\n87#1:266\n127#1:336\n128#1:337\n129#1:338\n140#1:339\n153#1:340\n163#1:378\n165#1:379\n169#1:413\n173#1:445\n174#1:446\n176#1:447\n182#1:448\n186#1:460\n191#1:461\n192#1:462\n198#1:499\n231#1:526\n58#1:536\n75#1:238,6\n84#1:267,6\n84#1:306\n75#1:310\n168#1:380\n168#1:381,10\n168#1:503\n75#1:244,6\n75#1:259,6\n84#1:273,6\n84#1:288,6\n84#1:305\n75#1:309\n150#1:356,6\n150#1:371,6\n168#1:391,6\n168#1:406,6\n169#1:423,6\n169#1:438,6\n169#1:458\n189#1:473,6\n189#1:488,6\n189#1:497\n168#1:502\n150#1:506\n75#1:250,9\n75#1:265\n84#1:279,9\n84#1:294\n84#1:303,2\n75#1:307,2\n150#1:362,9\n150#1:377\n168#1:397,9\n168#1:412\n169#1:429,9\n169#1:444\n169#1:456,2\n189#1:479,9\n189#1:494,3\n168#1:500,2\n150#1:504,2\n89#1:295\n89#1:302\n94#1:296,6\n104#1:311,6\n105#1:317,6\n106#1:323,6\n111#1:330,6\n155#1:341,6\n182#1:449,6\n214#1:508,6\n215#1:514,6\n225#1:520,6\n150#1:347\n150#1:348,8\n169#1:414\n169#1:415,8\n169#1:459\n189#1:463\n189#1:464,9\n189#1:498\n150#1:507\n105#1:527\n105#1:528,2\n112#1:530\n115#1:531\n125#1:532\n134#1:533\n139#1:534\n144#1:535\n*E\n"})
public final class DesktopRailKt {
    private static final float RailWidth = Dp.constructor-impl((float)92.0f);

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableInferredTarget(scheme="[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @FunctionKeyMeta(key=1292679762, startOffset=2800, endOffset=4179)
    public static final void DesktopRail(List<RailItem> items2, String selectedId, Function1<? super String, Unit> onSelect, Modifier modifier, String focusedId, Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> footer, Composer $composer, int $changed, int n) {
        int $dirty;
        block42: {
            int n2;
            int n3;
            block41: {
                block40: {
                    block39: {
                        int n4;
                        int n5;
                        block38: {
                            block37: {
                                block36: {
                                    int n6;
                                    int n7;
                                    block35: {
                                        block34: {
                                            Intrinsics.checkNotNullParameter(items2, (String)"items");
                                            Intrinsics.checkNotNullParameter((Object)selectedId, (String)"selectedId");
                                            Intrinsics.checkNotNullParameter(onSelect, (String)"onSelect");
                                            $composer = $composer.startRestartGroup(1292679762);
                                            $dirty = $changed;
                                            if (($changed & 6) == 0) {
                                                $dirty |= (($changed & 8) == 0 ? $composer.changed(items2) : $composer.changedInstance(items2)) ? 4 : 2;
                                            }
                                            if (($changed & 0x30) == 0) {
                                                $dirty |= $composer.changed((Object)selectedId) ? 32 : 16;
                                            }
                                            if (($changed & 0x180) == 0) {
                                                $dirty |= $composer.changedInstance(onSelect) ? 256 : 128;
                                            }
                                            if ((n & 8) == 0) break block34;
                                            n7 = $dirty;
                                            n6 = 3072;
                                            break block35;
                                        }
                                        if (($changed & 0xC00) != 0) break block36;
                                        n7 = $dirty;
                                        n6 = $composer.changed((Object)modifier) ? 2048 : 1024;
                                    }
                                    $dirty = n7 | n6;
                                }
                                if ((n & 0x10) == 0) break block37;
                                n5 = $dirty;
                                n4 = 24576;
                                break block38;
                            }
                            if (($changed & 0x6000) != 0) break block39;
                            n5 = $dirty;
                            n4 = $composer.changed((Object)focusedId) ? 16384 : 8192;
                        }
                        $dirty = n5 | n4;
                    }
                    if ((n & 0x20) == 0) break block40;
                    n3 = $dirty;
                    n2 = 196608;
                    break block41;
                }
                if (($changed & 0x30000) != 0) break block42;
                n3 = $dirty;
                n2 = $composer.changedInstance(footer) ? 131072 : 65536;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x12493) != 74898, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void horizontalAlignment$iv;
            void verticalArrangement$iv;
            void $composer3;
            void measurePolicy$iv$iv2;
            void modifier$iv$iv2;
            void horizontalAlignment$iv2;
            void verticalArrangement$iv2;
            List list;
            void this_$iv22;
            if ((n & 8) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if ((n & 0x10) != 0) {
                focusedId = null;
            }
            if ((n & 0x20) != 0) {
                footer = ComposableSingletons$DesktopRailKt.INSTANCE.getLambda$1900807275$KawaiiAnimesKMP_composeApp();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1292679762, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.navigation.DesktopRail (DesktopRail.kt:67)");
            }
            CompositionLocal compositionLocal = (CompositionLocal)ChristmasEffectsKt.getLocalChristmasEffects();
            Modifier modifier2 = $composer;
            boolean this_$iv22 = ((ChristmasEffects)(modifier2 = modifier2.consume((CompositionLocal)this_$iv22))).getDecorations();
            if (this_$iv22) {
                Modifier modifier3 = new Color[2];
                modifier2 = modifier3;
                modifier3[0] = Color.box-impl((long)ChristmasNavPalette.INSTANCE.getBarGradientTop-0d7_KjU());
                modifier2[1] = Color.box-impl((long)ChristmasNavPalette.INSTANCE.getBarGradientBottom-0d7_KjU());
                list = CollectionsKt.listOf((Object[])modifier2);
            } else {
                Color[] colorArray = new Color[2];
                modifier2 = colorArray;
                colorArray[0] = Color.box-impl((long)ColorKt.Color((long)4278979602L));
                modifier2[1] = Color.box-impl((long)ColorKt.Color((long)4278519047L));
                list = CollectionsKt.listOf((Object[])modifier2);
            }
            List railGradient = list;
            modifier2 = PaddingKt.padding-qDBjuR0$default((Modifier)BackgroundKt.background$default((Modifier)SizeKt.fillMaxHeight$default((Modifier)SizeKt.width-3ABfNKs((Modifier)modifier, (float)RailWidth), (float)0.0f, (int)1, null), (Brush)Brush.Companion.verticalGradient-8A-3gB4$default((Brush.Companion)Brush.Companion, (List)railGradient, (float)0.0f, (float)0.0f, (int)0, (int)14, null), null, (float)0.0f, (int)6, null), (float)0.0f, (float)Dp.constructor-impl((float)20.0f), (float)0.0f, (float)Dp.constructor-impl((float)12.0f), (int)5, null);
            railGradient = Alignment.Companion.getCenterHorizontally();
            Arrangement.HorizontalOrVertical horizontalOrVertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)6.0f));
            horizontalOrVertical = (Arrangement.Vertical)horizontalOrVertical;
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv2, (Alignment.Horizontal)horizontalAlignment$iv2, (Composer)$composer$iv, (int)54);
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
            ColumnScope $this$DesktopRail_u24lambda_u240 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            Modifier compositeKeyHash$iv$iv22 = ScrollKt.verticalScroll$default((Modifier)SizeKt.fillMaxWidth$default((Modifier)ColumnScope.weight$default((ColumnScope)$this$DesktopRail_u24lambda_u240, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (float)0.0f, (int)1, null), (ScrollState)ScrollKt.rememberScrollState((int)0, (Composer)$composer3, (int)0, (int)1), (boolean)false, null, (boolean)false, (int)14, null);
            localMap$iv$iv = Alignment.Companion.getCenterHorizontally();
            $this$Layout_u24lambda_u240$iv$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)6.0f));
            $this$Layout_u24lambda_u240$iv$iv = (Arrangement.Vertical)$this$Layout_u24lambda_u240$iv$iv;
            void $composer$iv3 = $composer3;
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv3, (int)54);
            void $composer$iv$iv2 = $composer$iv3;
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv3, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv22 = $composer$iv$iv$iv2;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            $composer2.startReplaceGroup(1957644982);
            Object object = items2;
            object = object.iterator();
            while (object.hasNext()) {
                Object object2;
                void $this$cache$iv;
                RailItem item;
                Object compositeKeyHash$iv$iv3 = object.next();
                RailItem railItem = (RailItem)compositeKeyHash$iv$iv3;
                boolean bl = Intrinsics.areEqual((Object)selectedId, (Object)item.getId());
                boolean bl2 = Intrinsics.areEqual((Object)focusedId, (Object)item.getId());
                localMap$iv$iv2 = $composer2;
                boolean invalid$iv = ($dirty & 0x380) == 256 | $composer.changedInstance((Object)item);
                Object it$iv2 = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                    boolean bl3 = bl2;
                    boolean it$iv2 = bl;
                    RailItem railItem2 = railItem;
                    item = () -> DesktopRailKt.DesktopRail$lambda$0$0$0$0$0(onSelect, item);
                    railItem = railItem2;
                    bl = it$iv2;
                    bl2 = bl3;
                    RailItem value$iv = item;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object2 = value$iv;
                } else {
                    object2 = it$iv2;
                }
                Function0 function03 = (Function0)object2;
                DesktopRailKt.RailEntry(railItem, bl, bl2, (Function0<Unit>)function03, (Composer)$composer2, RailItem.$stable);
            }
            $composer2.endReplaceGroup();
            $composer$iv$iv$iv2.endNode();
            footer.invoke((Object)$this$DesktopRail_u24lambda_u240, (Object)$composer3, (Object)(6 | 0x70 & $dirty >> 12));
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
            List<RailItem> list;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopRailKt.DesktopRail$lambda$1(list, (String)var1_1, (Function1)var2_2, (Modifier)var3_3, focusedId, footer, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-469229, startOffset=4201, endOffset=8815)
    private static final void RailEntry(RailItem item, boolean selected, boolean keyboardFocused, Function0<Unit> onClick, Composer $composer, int $changed) {
        $composer = $composer.startRestartGroup(-469229);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)item) : $composer.changedInstance((Object)item)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(selected) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changed(keyboardFocused) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changedInstance(onClick) ? 2048 : 1024;
        }
        if ($composer.shouldExecute(($dirty & 0x493) != 1170, $dirty & 1)) {
            Object object;
            void $this$cache$iv;
            void $composer2;
            void $composer$iv;
            void measurePolicy$iv$iv;
            Alignment modifier$iv$iv;
            void contentAlignment$iv;
            MeasurePolicy measurePolicy$iv;
            void horizontalAlignment$iv;
            void $composer3;
            BoxScope measurePolicy$iv$iv2;
            void factory$iv$iv$iv;
            void modifier$iv$iv2;
            void contentAlignment$iv2;
            Function1 function1;
            Function1 value$iv;
            Object object2;
            long l;
            void this_$iv;
            Object object3;
            Boolean bl;
            Object object4;
            MutableState value$iv2;
            BringIntoViewRequester bringIntoViewRequester;
            Object object5;
            Object value$iv3;
            Composer $this$cache$iv2;
            Object it$iv3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-469229, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.navigation.RailEntry (DesktopRail.kt:102)");
            }
            if ((it$iv3 = ($this$cache$iv2 = $composer).rememberedValue()) == Composer.Companion.getEmpty()) {
                value$iv3 = BringIntoViewRequesterKt.BringIntoViewRequester();
                $this$cache$iv2.updateRememberedValue(value$iv3);
                object5 = value$iv3;
            } else {
                object5 = it$iv3;
            }
            BringIntoViewRequester reveal = bringIntoViewRequester = (BringIntoViewRequester)object5;
            Composer $this$cache$iv3 = $composer;
            Object it$iv2 = $this$cache$iv3.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                value$iv2 = SnapshotStateKt.mutableStateOf$default((Object)IntSize.box-impl((long)IntSize.Companion.getZero-YbymL2g()), null, (int)2, null);
                $this$cache$iv3.updateRememberedValue((Object)value$iv2);
                object4 = value$iv2;
            } else {
                object4 = it$iv2;
            }
            MutableState measuredSize$delegate = value$iv2 = (MutableState)object4;
            Boolean bl2 = selected;
            Boolean bl3 = keyboardFocused;
            IntSize intSize = IntSize.box-impl((long)DesktopRailKt.RailEntry$lambda$2((MutableState<IntSize>)measuredSize$delegate));
            $this$cache$iv3 = $composer;
            boolean invalid$iv = ($dirty & 0x70) == 32 | ($dirty & 0x380) == 256 | $composer.changedInstance((Object)reveal);
            it$iv2 = $this$cache$iv3.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                IntSize intSize2 = intSize;
                Boolean bl4 = bl3;
                bl = bl2;
                Function2 function2 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(selected, keyboardFocused, reveal, (MutableState<IntSize>)measuredSize$delegate, null){
                    private int label;
                    private /* synthetic */ boolean $selected;
                    private /* synthetic */ boolean $keyboardFocused;
                    private /* synthetic */ BringIntoViewRequester $reveal;
                    private /* synthetic */ MutableState<IntSize> $measuredSize$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$selected = var1_1;
                        this.$keyboardFocused = var2_2;
                        this.$reveal = var3_3;
                        this.$measuredSize$delegate = $measuredSize$delegate;
                        super(2, $completion);
                    }

                    /*
                     * WARNING - void declaration
                     * Enabled force condition propagation
                     * Lifted jumps to return sites
                     */
                    public final Object invokeSuspend(Object $result) {
                        Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)$result);
                                if (IntSize.equals-impl0((long)DesktopRailKt.access$RailEntry$lambda$2(this.$measuredSize$delegate), (long)IntSize.Companion.getZero-YbymL2g()) || !this.$selected && !this.$keyboardFocused) return Unit.INSTANCE;
                                this.label = 1;
                                if (BringIntoViewRequester.bringIntoView$default((BringIntoViewRequester)this.$reveal, null, (Continuation)((Continuation)this), (int)1, null) != object) return Unit.INSTANCE;
                                return object;
                            }
                            case 1: {
                                void var1_1;
                                ResultKt.throwOnFailure((Object)var1_1);
                                return Unit.INSTANCE;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var2_2;
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                };
                bl2 = bl;
                bl3 = bl4;
                intSize = intSize2;
                Function2 value$iv4 = function2;
                $this$cache$iv3.updateRememberedValue((Object)value$iv4);
                object3 = value$iv4;
            } else {
                object3 = it$iv2;
            }
            value$iv2 = (Function2)object3;
            EffectsKt.LaunchedEffect((Object)bl2, (Object)bl3, (Object)intSize, (Function2)value$iv2, (Composer)$composer, (int)(0xE & $dirty >> 3 | 0x70 & $dirty >> 3));
            $this$cache$iv3 = (CompositionLocal)ChristmasEffectsKt.getLocalChristmasEffects();
            Composer composer = $composer;
            value$iv3 = composer.consume((CompositionLocal)this_$iv);
            boolean christmasNav = ((ChristmasEffects)value$iv3).getDecorations();
            if (christmasNav) {
                $composer.startReplaceGroup(-450912894);
                $composer.endReplaceGroup();
                l = ChristmasNavPalette.INSTANCE.getSelectedContent-0d7_KjU();
            } else {
                $composer.startReplaceGroup(-450911398);
                long it$iv3 = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getPrimary-0d7_KjU();
                $composer.endReplaceGroup();
                l = it$iv3;
            }
            long accent = l;
            Composer $this$cache$iv4 = $composer;
            Object it$iv4 = $this$cache$iv4.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                MutableInteractionSource value$iv5 = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv4.updateRememberedValue((Object)value$iv5);
                object2 = value$iv5;
            } else {
                object2 = it$iv4;
            }
            it$iv2 = (MutableInteractionSource)object2;
            MutableInteractionSource source = it$iv2;
            State hovered$delegate = HoverInteractionKt.collectIsHoveredAsState((InteractionSource)((InteractionSource)it$iv2), (Composer)$composer, (int)6);
            String label = item.getLabel();
            State tint$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)(selected ? (christmasNav ? ChristmasNavPalette.INSTANCE.getSelectedContent-0d7_KjU() : Color.Companion.getWhite-0d7_KjU()) : (keyboardFocused ? Color.Companion.getWhite-0d7_KjU() : (DesktopRailKt.RailEntry$lambda$6((State<Boolean>)hovered$delegate) ? Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.85f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null) : (christmasNav ? ChristmasNavPalette.INSTANCE.getUnselectedContent-0d7_KjU() : Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.5f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null))))), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), (String)"railTint", null, (Composer)$composer, (int)432, (int)8);
            State pillWidth$delegate = AnimateAsStateKt.animateDpAsState-AjpBEmI((float)(selected || keyboardFocused ? Dp.constructor-impl((float)60.0f) : (DesktopRailKt.RailEntry$lambda$6((State<Boolean>)hovered$delegate) ? Dp.constructor-impl((float)44.0f) : Dp.constructor-impl((float)0.0f))), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, (Easing)EasingKt.getFastOutSlowInEasing(), (int)2, null)), (String)"railPill", null, (Composer)$composer, (int)384, (int)8);
            State pillAlpha$delegate = AnimateAsStateKt.animateFloatAsState((float)(selected ? 0.22f : (keyboardFocused ? 0.3f : (DesktopRailKt.RailEntry$lambda$6((State<Boolean>)hovered$delegate) ? 0.08f : 0.0f))), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), (float)0.0f, (String)"railPillAlpha", null, (Composer)$composer, (int)3120, (int)20);
            State barHeight$delegate = AnimateAsStateKt.animateDpAsState-AjpBEmI((float)(selected ? Dp.constructor-impl((float)30.0f) : Dp.constructor-impl((float)0.0f)), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, (Easing)EasingKt.getFastOutSlowInEasing(), (int)2, null)), (String)"railBar", null, (Composer)$composer, (int)384, (int)8);
            State lift$delegate = AnimateAsStateKt.animateFloatAsState((float)(selected ? -1.5f : 0.0f), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, (Easing)EasingKt.getFastOutSlowInEasing(), (int)2, null)), (float)0.0f, (String)"railLift", null, (Composer)$composer, (int)3072, (int)20);
            Object object6 = BringIntoViewRequesterKt.bringIntoViewRequester((Modifier)SizeKt.height-3ABfNKs((Modifier)SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)RailWidth), (float)Dp.constructor-impl((float)66.0f)), (BringIntoViewRequester)reveal);
            Composer $this$cache$iv5 = $composer;
            Object it$iv5 = $this$cache$iv5.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                bl = object6;
                object6 = bl;
                value$iv = arg_0 -> DesktopRailKt.RailEntry$lambda$12$0(measuredSize$delegate, arg_0);
                $this$cache$iv5.updateRememberedValue((Object)value$iv);
                function1 = value$iv;
            } else {
                function1 = value$iv;
            }
            value$iv = function1;
            value$iv = SelectableKt.selectable-O2vRcR0$default((Modifier)HoverableKt.hoverable$default((Modifier)OnRemeasuredModifierKt.onSizeChanged((Modifier)object6, (Function1)value$iv), (MutableInteractionSource)source, (boolean)false, (int)2, null), (boolean)selected, (MutableInteractionSource)source, null, (boolean)false, (Role)Role.box-impl((int)Role.Companion.getTab-o7Vup1c()), onClick, (int)8, null);
            $this$cache$iv5 = Alignment.Companion.getCenter();
            Composer $composer$iv2 = $composer;
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv2, (boolean)false);
            Composer $composer$iv$iv = $composer$iv2;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv2);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv = $composer$iv$iv;
            if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv.startReusableNode();
            if ($composer$iv$iv$iv.getInserting()) {
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv3 = $composer$iv$iv$iv;
            measurePolicy$iv$iv2 = (BoxScope)BoxScopeInstance.INSTANCE;
            BoxKt.Box((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.height-3ABfNKs((Modifier)SizeKt.width-3ABfNKs((Modifier)measurePolicy$iv$iv2.align((Modifier)Modifier.Companion, Alignment.Companion.getCenterStart()), (float)Dp.constructor-impl((float)3.0f)), (float)DesktopRailKt.RailEntry$lambda$10((State<Dp>)barHeight$delegate)), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-a9UjIt4$default((float)0.0f, (float)Dp.constructor-impl((float)3.0f), (float)Dp.constructor-impl((float)3.0f), (float)0.0f, (int)9, null))), (long)accent, null, (int)2, null), (Composer)$composer3, (int)0);
            barHeight$delegate = Alignment.Companion.getCenterHorizontally();
            void $composer$iv4 = $composer3;
            Modifier modifier$iv = (Modifier)Modifier.Companion;
            measurePolicy$iv$iv2 = Arrangement.INSTANCE.getTop();
            measurePolicy$iv2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)measurePolicy$iv$iv2, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv4, (int)48);
            void $composer$iv$iv2 = $composer$iv4;
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            localMap$iv$iv = $composer$iv$iv2.getCurrentCompositionLocalMap();
            materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv2);
            $this$Layout_u24lambda_u240$iv$iv = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv2 = $composer$iv$iv2;
            if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv2.startReusableNode();
            if ($composer$iv$iv$iv2.getInserting()) {
                $composer$iv$iv$iv2.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv2, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            $composer$iv3 = $composer$iv$iv$iv2;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            measurePolicy$iv$iv2 = Alignment.Companion.getCenter();
            Modifier compositeKeyHash$iv$iv2 = SizeKt.width-3ABfNKs((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)32.0f)), (float)Dp.constructor-impl((float)60.0f));
            void $composer$iv5 = $composer3;
            MeasurePolicy measurePolicy = measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
            void $composer$iv$iv3 = $composer$iv5;
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv3 = $composer$iv$iv3;
            if (!($composer$iv$iv$iv3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv3.startReusableNode();
            if ($composer$iv$iv$iv3.getInserting()) {
                void factory$iv$iv$iv2;
                $composer$iv$iv$iv3.createNode((Function0)factory$iv$iv$iv2);
            } else {
                $composer$iv$iv$iv3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv3);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv3, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            void var74_44 = $composer$iv = $composer$iv$iv$iv3;
            BoxScope $this$RailEntry_u24lambda_u2413_u240_u240 = (BoxScope)BoxScopeInstance.INSTANCE;
            BoxKt.Box((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.height-3ABfNKs((Modifier)SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)DesktopRailKt.RailEntry$lambda$8((State<Dp>)pillWidth$delegate)), (float)Dp.constructor-impl((float)32.0f)), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)16.0f)))), (long)Color.copy-wmQWz5c$default((long)accent, (float)DesktopRailKt.RailEntry$lambda$9((State<Float>)pillAlpha$delegate), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null).then(keyboardFocused ? BorderKt.border-xT4_qwU((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)2.0f), (long)Color.Companion.getWhite-0d7_KjU(), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)16.0f)))) : (Modifier)Modifier.Companion), (Composer)$composer2, (int)0);
            Object object7 = item.getIcon();
            long l2 = DesktopRailKt.RailEntry$lambda$7((State<Color>)tint$delegate);
            Modifier modifier = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)24.0f));
            void var80_48 = $composer2;
            boolean invalid$iv2 = $composer2.changed((Object)lift$delegate);
            Object it$iv6 = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv6 == Composer.Companion.getEmpty()) {
                Modifier modifier2;
                modifier = modifier2 = modifier;
                Function1 value$iv6 = arg_0 -> DesktopRailKt.RailEntry$lambda$13$0$0$0$0(lift$delegate, arg_0);
                $this$cache$iv.updateRememberedValue((Object)value$iv6);
                object = value$iv6;
            } else {
                object = it$iv6;
            }
            Function1 function12 = (Function1)object;
            Modifier modifier3 = GraphicsLayerModifierKt.graphicsLayer((Modifier)modifier, (Function1)function12);
            IconKt.Icon-ww6aTOc((ImageVector)object7, null, (Modifier)modifier3, (long)l2, (Composer)$composer2, (int)48, (int)0);
            object7 = item.getBadge();
            if (object7 == null) {
                $composer2.startReplaceGroup(718890890);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(718890891);
                Object it = object7;
                DesktopRailKt.RailBadgeView((RailBadge)it, $this$RailEntry_u24lambda_u2413_u240_u240.align((Modifier)Modifier.Companion, Alignment.Companion.getTopEnd()), (Composer)$composer2, RailBadge.$stable, 0);
                $composer2.endReplaceGroup();
            }
            $composer$iv$iv$iv3.endNode();
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)4.0f)), (Composer)$composer3, (int)6);
            RailBadge railBadge = item.getBadge();
            Float progress = railBadge != null ? railBadge.getProgress() : null;
            if (progress != null) {
                void $composer4;
                void $composer$iv6;
                void measurePolicy$iv$iv3;
                void modifier$iv$iv3;
                void modifier$iv2;
                $composer3.startReplaceGroup(2059047091);
                Modifier modifier4 = BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.height-3ABfNKs((Modifier)SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)32.0f)), (float)Dp.constructor-impl((float)3.0f)), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)50))), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.15f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null);
                void $composer$iv7 = $composer3;
                modifier$iv$iv = Alignment.Companion.getTopStart();
                MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)modifier$iv$iv, (boolean)false);
                measurePolicy$iv = modifier$iv2;
                modifier$iv$iv = measurePolicy$iv3;
                void $composer$iv$iv4 = $composer$iv7;
                int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv4, (int)0));
                CompositionLocalMap localMap$iv$iv3 = $composer$iv$iv4.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv4, (Modifier)modifier$iv$iv3);
                materialized$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                void $composer$iv$iv$iv4 = $composer$iv$iv4;
                if (!($composer$iv$iv$iv4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv$iv$iv4.startReusableNode();
                if ($composer$iv$iv$iv4.getInserting()) {
                    void factory$iv$iv$iv3;
                    $composer$iv$iv$iv4.createNode((Function0)factory$iv$iv$iv3);
                } else {
                    $composer$iv$iv$iv4.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl((Composer)$composer$iv$iv$iv4);
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)measurePolicy$iv$iv3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)localMap$iv$iv3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)compositeKeyHash$iv$iv4, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)materialized$iv$iv3, (Function2)ComposeUiNode.Companion.getSetModifier());
                void var73_59 = $composer$iv6 = $composer$iv$iv$iv4;
                BoxScope cfr_ignored_1 = (BoxScope)BoxScopeInstance.INSTANCE;
                BoxKt.Box((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.fillMaxWidth((Modifier)SizeKt.fillMaxHeight$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)RangesKt.coerceIn((float)progress.floatValue(), (float)0.05f, (float)1.0f)), (long)accent, null, (int)2, null), (Composer)$composer4, (int)0);
                $composer$iv$iv$iv4.endNode();
                SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)3.0f)), (Composer)$composer3, (int)6);
                $composer3.endReplaceGroup();
            } else {
                $composer3.startReplaceGroup(2059500683);
                $composer3.endReplaceGroup();
            }
            TextKt.Text-Nvy7gAk((String)label, null, (long)DesktopRailKt.RailEntry$lambda$7((State<Color>)tint$delegate), null, (long)TextUnitKt.getSp((int)11), null, (FontWeight)(selected ? FontWeight.Companion.getBold() : FontWeight.Companion.getMedium()), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)1, (int)0, null, null, (Composer)$composer3, (int)24576, (int)24576, (int)245674);
            $composer$iv$iv$iv2.endNode();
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
            RailItem railItem;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopRailKt.RailEntry$lambda$14(railItem, (boolean)var1_1, (boolean)var2_2, (Function0)var3_3, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-395829914, startOffset=8837, endOffset=9581)
    private static final void RailBadgeView(RailBadge badge, Modifier modifier, Composer $composer, int $changed, int n) {
        void var2_2;
        int $dirty;
        block19: {
            int n2;
            int n3;
            block18: {
                block17: {
                    $composer = $composer.startRestartGroup(-395829914);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)badge) : $composer.changedInstance((Object)badge)) ? 4 : 2;
                    }
                    if ((n & 2) == 0) break block17;
                    n3 = $dirty;
                    n2 = 48;
                    break block18;
                }
                if (($changed & 0x30) != 0) break block19;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 32 : 16;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            Object object;
            void $this$cache$iv;
            Object object2;
            Function2 value$iv;
            Object object3;
            Object object4;
            if ((n & 2) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-395829914, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.navigation.RailBadgeView (DesktopRail.kt:211)");
            }
            long accent = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getPrimary-0d7_KjU();
            Composer $this$cache$iv2 = $composer;
            Object it$iv = $this$cache$iv2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Animatable value$iv2 = AnimatableKt.Animatable$default((float)0.4f, (float)0.0f, (int)2, null);
                $this$cache$iv2.updateRememberedValue((Object)value$iv2);
                object4 = value$iv2;
            } else {
                object4 = it$iv;
            }
            Animatable pop = object3 = (Animatable)object4;
            Integer n4 = badge.getCount();
            $this$cache$iv2 = $composer;
            boolean invalid$iv = $composer.changedInstance((Object)pop);
            it$iv = $this$cache$iv2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Integer n5;
                n4 = n5 = n4;
                value$iv = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Animatable<Float, AnimationVector1D>)pop, null){
                    private int label;
                    private /* synthetic */ Animatable<Float, AnimationVector1D> $pop;
                    {
                        void var2_2;
                        void var1_1;
                        this.$pop = var1_1;
                        super(2, (Continuation)var2_2);
                    }

                    /*
                     * Unable to fully structure code
                     */
                    public final Object invokeSuspend(Object $result) {
                        var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)$result);
                                this.label = 1;
                                if (this.$pop.snapTo((Object)Boxing.boxFloat((float)0.6f), (Continuation)this) == var2_2) {
                                    return var2_2;
                                }
                                ** GOTO lbl11
                            }
                            case 1: {
                                ResultKt.throwOnFailure((Object)$result);
lbl11:
                                // 2 sources

                                this.label = 2;
                                if (Animatable.animateTo$default(this.$pop, (Object)Boxing.boxFloat((float)1.0f), (AnimationSpec)((AnimationSpec)AnimationSpecKt.spring$default((float)0.45f, (float)1500.0f, null, (int)4, null)), null, null, (Continuation)((Continuation)this), (int)12, null) == var2_2) {
                                    return var2_2;
                                }
                                ** GOTO lbl17
                            }
                            case 2: {
                                ResultKt.throwOnFailure((Object)var1_1);
lbl17:
                                // 2 sources

                                return Unit.INSTANCE;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var2_2;
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                };
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv;
            }
            object3 = (Function2)object2;
            EffectsKt.LaunchedEffect((Object)n4, (Function2)object3, (Composer)$composer, (int)0);
            object3 = String.valueOf(badge.getCount());
            long l = Color.Companion.getWhite-0d7_KjU();
            long l2 = TextUnitKt.getSp((int)10);
            FontWeight fontWeight = FontWeight.Companion.getBlack();
            Modifier modifier2 = modifier;
            value$iv = $composer;
            boolean invalid$iv2 = $composer.changedInstance((Object)pop);
            Object it$iv2 = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Modifier modifier3;
                modifier2 = modifier3 = modifier2;
                Function1 value$iv3 = arg_0 -> DesktopRailKt.RailBadgeView$lambda$2$0(pop, arg_0);
                $this$cache$iv.updateRememberedValue((Object)value$iv3);
                object = value$iv3;
            } else {
                object = it$iv2;
            }
            Function1 function1 = (Function1)object;
            Modifier modifier4 = PaddingKt.padding-VpY3zN4((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)GraphicsLayerModifierKt.graphicsLayer((Modifier)modifier2, (Function1)function1), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)50))), (long)accent, null, (int)2, null), (float)Dp.constructor-impl((float)6.0f), (float)Dp.constructor-impl((float)2.0f));
            TextKt.Text-Nvy7gAk((String)object3, (Modifier)modifier4, (long)l, null, (long)l2, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)1597824, (int)0, (int)262056);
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
            RailBadge railBadge;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopRailKt.RailBadgeView$lambda$3(railBadge, (Modifier)var1_1, (int)var3_3, n, arg_0, arg_1));
            return;
        }
    }

    private static final long RailEntry$lambda$2(MutableState<IntSize> $measuredSize$delegate) {
        State state2 = (State)$measuredSize$delegate;
        return ((IntSize)state2.getValue()).unbox-impl();
    }

    /*
     * WARNING - void declaration
     */
    private static final void RailEntry$lambda$3(MutableState<IntSize> $measuredSize$delegate, long l) {
        void var1_2;
        MutableState<IntSize> mutableState;
        IntSize value$iv = IntSize.box-impl((long)l);
        mutableState.setValue((Object)var1_2);
    }

    private static final boolean RailEntry$lambda$6(State<Boolean> $hovered$delegate) {
        State<Boolean> state2 = $hovered$delegate;
        return (Boolean)state2.getValue();
    }

    private static final long RailEntry$lambda$7(State<Color> $tint$delegate) {
        State<Color> state2 = $tint$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    private static final float RailEntry$lambda$8(State<Dp> $pillWidth$delegate) {
        State<Dp> state2 = $pillWidth$delegate;
        return ((Dp)state2.getValue()).unbox-impl();
    }

    private static final float RailEntry$lambda$9(State<Float> $pillAlpha$delegate) {
        State<Float> state2 = $pillAlpha$delegate;
        return ((Number)state2.getValue()).floatValue();
    }

    private static final float RailEntry$lambda$10(State<Dp> $barHeight$delegate) {
        State<Dp> state2 = $barHeight$delegate;
        return ((Dp)state2.getValue()).unbox-impl();
    }

    private static final float RailEntry$lambda$11(State<Float> $lift$delegate) {
        State<Float> state2 = $lift$delegate;
        return ((Number)state2.getValue()).floatValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopRail$lambda$0$0$0$0$0(Function1 $onSelect, RailItem $item) {
        void var1_1;
        $onSelect.invoke((Object)var1_1.getId());
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopRail$lambda$1(List $items, String $selectedId, Function1 $onSelect, Modifier $modifier, String $focusedId, Function3 $footer, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopRailKt.DesktopRail($items, (String)var1_1, (Function1<? super String, Unit>)var2_2, (Modifier)var3_3, $focusedId, (Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit>)$footer, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit RailEntry$lambda$12$0(MutableState $measuredSize$delegate, IntSize it) {
        IntSize intSize;
        long l = intSize.unbox-impl();
        MutableState mutableState = $measuredSize$delegate;
        intSize = IntSize.box-impl((long)l);
        mutableState.setValue((Object)intSize);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit RailEntry$lambda$13$0$0$0$0(State $lift$delegate, GraphicsLayerScope $this$graphicsLayer) {
        void var1_1;
        State state2;
        Intrinsics.checkNotNullParameter((Object)$this$graphicsLayer, (String)"$this$graphicsLayer");
        State state3 = state2;
        state2 = state3;
        state2 = state3;
        var1_1.setTranslationY(((Number)state3.getValue()).floatValue());
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit RailEntry$lambda$14(RailItem $item, boolean $selected, boolean $keyboardFocused, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopRailKt.RailEntry($item, (boolean)var1_1, (boolean)var2_2, (Function0<Unit>)var3_3, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit RailBadgeView$lambda$2$0(Animatable $pop, GraphicsLayerScope $this$graphicsLayer) {
        Animatable animatable;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$graphicsLayer, (String)"$this$graphicsLayer");
        $this$graphicsLayer.setScaleX(((Number)$pop.getValue()).floatValue());
        var1_1.setScaleY(((Number)animatable.getValue()).floatValue());
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit RailBadgeView$lambda$3(RailBadge $badge, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopRailKt.RailBadgeView($badge, (Modifier)var1_1, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)), (int)var3_3);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ long access$RailEntry$lambda$2(MutableState $measuredSize$delegate) {
        return DesktopRailKt.RailEntry$lambda$2((MutableState<IntSize>)$measuredSize$delegate);
    }
}

