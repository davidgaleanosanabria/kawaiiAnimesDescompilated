/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.SingleValueAnimationKt
 *  androidx.compose.animation.core.AnimateAsStateKt
 *  androidx.compose.animation.core.AnimationSpec
 *  androidx.compose.animation.core.AnimationSpecKt
 *  androidx.compose.animation.core.Easing
 *  androidx.compose.animation.core.EasingKt
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.ClickableKt
 *  androidx.compose.foundation.interaction.InteractionSourceKt
 *  androidx.compose.foundation.interaction.MutableInteractionSource
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material.icons.Icons$AutoMirrored$Rounded
 *  androidx.compose.material.icons.automirrored.rounded.ArrowBackKt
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
 *  androidx.compose.ui.graphics.Brush
 *  androidx.compose.ui.graphics.Brush$Companion
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.DpKt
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
package com.darkdeveloper.kawaiianimes.ui.explore;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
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
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.rounded.ArrowBackKt;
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
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpKt;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopScreenControlsKt;
import com.darkdeveloper.kawaiianimes.ui.components.KeyCapKt;
import com.darkdeveloper.kawaiianimes.ui.explore.ExploreCategories;
import com.darkdeveloper.kawaiianimes.ui.explore.ExploreCategory;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000L\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\u001au\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u000b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0001b\u0002\b\u0011b\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u00a2\u0006\u0002\u0010\u0010\u001a=\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00072\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\rH\u0003b\u0002\b\u0011b\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u00a2\u0006\u0002\u0010\u001a\u001a \u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002\u00a8\u0006\u001c\u00b2\u0006\n\u0010\u001d\u001a\u00020\u001eX\u008a\u0084\u0002\u00b2\u0006\n\u0010\u001f\u001a\u00020 X\u008a\u0084\u0002"}, d2={"ExploreHero", "", "category", "Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreCategory;", "visibleCount", "", "loading", "", "collapsed", "showTabs", "onSelect", "Lkotlin/Function1;", "onBack", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreCategory;IZZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "CategoryTab", "label", "", "selected", "onClick", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "subtitle", "KawaiiAnimesKMP:composeApp", "progress", "", "background", "Landroidx/compose/ui/graphics/Color;"})
@SourceDebugExtension(value={"SMAP\nExploreHero.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExploreHero.kt\ncom/darkdeveloper/kawaiianimes/ui/explore/ExploreHeroKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,110:1\n142#2:111\n142#2:112\n142#2:144\n142#2:178\n142#2:210\n142#2:219\n142#2:275\n87#3:113\n85#3,8:114\n87#3:179\n85#3,8:180\n94#3:214\n94#3:268\n81#4,6:122\n88#4,6:137\n81#4,6:156\n88#4,6:171\n81#4,6:188\n88#4,6:203\n96#4:213\n96#4:217\n81#4,6:231\n88#4,6:246\n96#4:263\n96#4:267\n402#5,9:128\n411#5:143\n402#5,9:162\n411#5:177\n402#5,9:194\n411#5:209\n412#5,2:211\n412#5,2:215\n402#5,9:237\n411#5:252\n412#5,2:261\n412#5,2:265\n99#6:145\n95#6,10:146\n106#6:218\n99#6:220\n95#6,10:221\n106#6:264\n2199#7:253\n2200#7:260\n1047#8,6:254\n1047#8,6:269\n85#9:276\n85#9:277\n*S KotlinDebug\n*F\n+ 1 ExploreHero.kt\ncom/darkdeveloper/kawaiianimes/ui/explore/ExploreHeroKt\n*L\n52#1:111\n53#1:112\n55#1:144\n57#1:178\n61#1:210\n77#1:219\n104#1:275\n48#1:113\n48#1:114,8\n57#1:179\n57#1:180,8\n57#1:214\n48#1:268\n48#1:122,6\n48#1:137,6\n55#1:156,6\n55#1:171,6\n57#1:188,6\n57#1:203,6\n57#1:213\n55#1:217\n77#1:231,6\n77#1:246,6\n77#1:263\n48#1:267\n48#1:128,9\n48#1:143\n55#1:162,9\n55#1:177\n57#1:194,9\n57#1:209\n57#1:211,2\n55#1:215,2\n77#1:237,9\n77#1:252\n77#1:261,2\n48#1:265,2\n55#1:145\n55#1:146,10\n55#1:218\n77#1:220\n77#1:221,10\n77#1:264\n78#1:253\n78#1:260\n79#1:254,6\n103#1:269,6\n47#1:276\n88#1:277\n*E\n"})
public final class ExploreHeroKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-34235969, startOffset=1622, endOffset=3771)
    public static final void ExploreHero(ExploreCategory category, int visibleCount, boolean loading, boolean collapsed, boolean showTabs, Function1<? super ExploreCategory, Unit> onSelect, Function0<Unit> onBack, Modifier modifier, Composer $composer, int $changed, int n) {
        int $dirty;
        block42: {
            int n2;
            int n3;
            block41: {
                block40: {
                    Intrinsics.checkNotNullParameter((Object)((Object)category), (String)"category");
                    Intrinsics.checkNotNullParameter(onSelect, (String)"onSelect");
                    $composer = $composer.startRestartGroup(-34235969);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changed(((Enum)category).ordinal()) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= $composer.changed(visibleCount) ? 32 : 16;
                    }
                    if (($changed & 0x180) == 0) {
                        $dirty |= $composer.changed(loading) ? 256 : 128;
                    }
                    if (($changed & 0xC00) == 0) {
                        $dirty |= $composer.changed(collapsed) ? 2048 : 1024;
                    }
                    if (($changed & 0x6000) == 0) {
                        $dirty |= $composer.changed(showTabs) ? 16384 : 8192;
                    }
                    if (($changed & 0x30000) == 0) {
                        $dirty |= $composer.changedInstance(onSelect) ? 131072 : 65536;
                    }
                    if (($changed & 0x180000) == 0) {
                        $dirty |= $composer.changedInstance(onBack) ? 0x100000 : 524288;
                    }
                    if ((n & 0x80) == 0) break block40;
                    n3 = $dirty;
                    n2 = 0xC00000;
                    break block41;
                }
                if (($changed & 0xC00000) != 0) break block42;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 0x800000 : 0x400000;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x492493) != 0x492492, $dirty & 1)) {
            Object object;
            void $composer2;
            void $composer$iv;
            void measurePolicy$iv$iv;
            Function0 modifier$iv$iv;
            MeasurePolicy modifier$iv;
            void verticalArrangement$iv;
            void $composer3;
            void modifier$iv$iv2;
            MeasurePolicy verticalAlignment$iv;
            void horizontalArrangement$iv;
            MeasurePolicy measurePolicy$iv;
            void $composer4;
            Alignment.Vertical measurePolicy$iv$iv2;
            void modifier$iv$iv3;
            void verticalArrangement$iv2;
            if ((n & 0x80) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-34235969, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.explore.ExploreHero (ExploreHero.kt:45)");
            }
            State progress$delegate = AnimateAsStateKt.animateFloatAsState((float)(collapsed ? 0.0f : 1.0f), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)220, (int)0, (Easing)EasingKt.getFastOutSlowInEasing(), (int)2, null)), (float)0.0f, (String)"exploreHero", null, (Composer)$composer, (int)3072, (int)20);
            Modifier modifier2 = new Color[2];
            Modifier modifier3 = modifier2;
            modifier2[0] = Color.box-impl((long)ColorKt.Color((long)4281015615L));
            modifier3[1] = Color.box-impl((long)ColorKt.Color((long)4278782220L));
            modifier3 = PaddingKt.padding-VpY3zN4((Modifier)BackgroundKt.background$default((Modifier)SizeKt.fillMaxWidth$default((Modifier)modifier, (float)0.0f, (int)1, null), (Brush)Brush.Companion.verticalGradient-8A-3gB4$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])modifier3), (float)0.0f, (float)0.0f, (int)0, (int)14, null), null, (float)0.0f, (int)6, null), (float)Dp.constructor-impl((float)36.0f), (float)DpKt.lerp-Md-fbLM((float)Dp.constructor-impl((float)10.0f), (float)Dp.constructor-impl((float)24.0f), (float)ExploreHeroKt.ExploreHero$lambda$0((State<Float>)progress$delegate)));
            Arrangement.Vertical vertical = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(DpKt.lerp-Md-fbLM((float)Dp.constructor-impl((float)8.0f), (float)Dp.constructor-impl((float)16.0f), (float)ExploreHeroKt.ExploreHero$lambda$0((State<Float>)progress$delegate)));
            Composer $composer$iv2 = $composer;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv2, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv2, (int)0);
            Composer $composer$iv$iv = $composer$iv2;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv3);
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv3 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            measurePolicy$iv$iv2 = Alignment.Companion.getCenterVertically();
            localMap$iv$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)14.0f));
            void $composer$iv4 = $composer4;
            Modifier modifier$iv2 = (Modifier)Modifier.Companion;
            verticalAlignment$iv = measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv4, (int)54);
            void $composer$iv$iv2 = $composer$iv4;
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            Arrangement.Vertical localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv2);
            measurePolicy$iv = ComposeUiNode.Companion.getConstructor();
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv2, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv5 = $composer$iv$iv$iv2;
            RowScope $this$ExploreHero_u24lambda_u241_u240 = (RowScope)RowScopeInstance.INSTANCE;
            if (onBack != null) {
                $composer3.startReplaceGroup(-955365409);
                $this$Layout_u24lambda_u240$iv$iv2 = ArrowBackKt.getArrowBack((Icons.AutoMirrored.Rounded)Icons.AutoMirrored.Rounded.INSTANCE);
                localMap$iv$iv2 = onBack;
                DesktopScreenControlsKt.ControlChip-RFMEUTM("Volver", (Function0<Unit>)localMap$iv$iv2, null, (ImageVector)$this$Layout_u24lambda_u240$iv$iv2, "Esc", false, 0L, (Composer)$composer3, 0x6006 | 0x70 & $dirty >> 15, 100);
                $composer3.endReplaceGroup();
            } else {
                $composer3.startReplaceGroup(-955263543);
                $composer3.endReplaceGroup();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = RowScope.weight$default((RowScope)$this$ExploreHero_u24lambda_u241_u240, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null);
            localMap$iv$iv2 = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)2.0f));
            void $composer$iv22 = $composer3;
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv2, (Composer)$composer$iv22, (int)6);
            verticalArrangement$iv = modifier$iv;
            void $composer$iv$iv3 = $composer$iv22;
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
            CompositionLocalMap localMap$iv$iv3 = $composer$iv$iv3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv3 = $composer$iv$iv3;
            if (!($composer$iv$iv$iv3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv3.startReusableNode();
            if ($composer$iv$iv$iv3.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv3.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl((Composer)$composer$iv$iv$iv3);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)localMap$iv$iv3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)compositeKeyHash$iv$iv3, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)materialized$iv$iv3, (Function2)ComposeUiNode.Companion.getSetModifier());
            void var72_38 = $composer$iv = $composer$iv$iv$iv3;
            ColumnScope cfr_ignored_1 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk((String)(showTabs ? "Explorar" : category.getDisplayName()), null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((float)DpKt.lerp-Md-fbLM((float)Dp.constructor-impl((float)24.0f), (float)Dp.constructor-impl((float)40.0f), (float)ExploreHeroKt.ExploreHero$lambda$0((State<Float>)progress$delegate))), null, (FontWeight)FontWeight.Companion.getBlack(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)0x180180, (int)0, (int)262058);
            boolean bl = loading;
            int n4 = visibleCount;
            ExploreCategory exploreCategory = category;
            if (bl) {
                object = ExploreCategories.subtitle(exploreCategory);
            } else {
                int n5 = n4;
                object = ExploreCategories.subtitle(exploreCategory) + " \u00b7 " + n5 + " " + (n5 == 1 ? "anime" : "animes");
            }
            String string2 = object;
            long l = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.65f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            long l2 = TextUnitKt.getSp((int)14);
            Modifier modifier4 = AlphaKt.alpha((Modifier)((Modifier)Modifier.Companion), (float)ExploreHeroKt.ExploreHero$lambda$0((State<Float>)progress$delegate));
            TextKt.Text-Nvy7gAk((String)string2, (Modifier)modifier4, (long)l, null, (long)l2, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)24960, (int)0, (int)262120);
            $composer$iv$iv$iv3.endNode();
            if (showTabs) {
                $composer3.startReplaceGroup(-954586968);
                KeyCapKt.KeyCap("Tab", null, 11.0f, (Composer)$composer3, 390, 2);
                TextKt.Text-Nvy7gAk((String)"cambiar categor\u00eda", null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.5f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)12), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer3, (int)24966, (int)0, (int)262122);
                $composer3.endReplaceGroup();
            } else {
                $composer3.startReplaceGroup(-954432247);
                $composer3.endReplaceGroup();
            }
            $composer$iv$iv$iv2.endNode();
            if (showTabs) {
                void $composer5;
                void measurePolicy$iv$iv3;
                void modifier$iv$iv4;
                void horizontalArrangement$iv2;
                MeasurePolicy measurePolicy$iv4;
                $composer4.startReplaceGroup(1224159891);
                Arrangement.Horizontal horizontal = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
                void $composer$iv6 = $composer4;
                Modifier modifier$iv3 = (Modifier)Modifier.Companion;
                Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getTop();
                modifier$iv = measurePolicy$iv4 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv2, (Alignment.Vertical)verticalAlignment$iv2, (Composer)$composer$iv6, (int)6);
                void $composer$iv$iv4 = $composer$iv6;
                int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv4, (int)0));
                localMap$iv$iv = $composer$iv$iv4.getCurrentCompositionLocalMap();
                Object materialized$iv$iv4 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv4, (Modifier)modifier$iv$iv4);
                modifier$iv$iv = ComposeUiNode.Companion.getConstructor();
                void $composer$iv$iv$iv4 = $composer$iv$iv4;
                if (!($composer$iv$iv$iv4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv$iv$iv4.startReusableNode();
                if ($composer$iv$iv$iv4.getInserting()) {
                    Object factory$iv$iv$iv;
                    $composer$iv$iv$iv4.createNode((Function0)factory$iv$iv$iv);
                } else {
                    $composer$iv$iv$iv4.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl((Composer)$composer$iv$iv$iv4);
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)measurePolicy$iv$iv3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)compositeKeyHash$iv$iv4, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)materialized$iv$iv4, (Function2)ComposeUiNode.Companion.getSetModifier());
                void $composer$iv7 = $composer$iv$iv$iv4;
                RowScope cfr_ignored_2 = (RowScope)RowScopeInstance.INSTANCE;
                $composer5.startReplaceGroup(520370345);
                materialized$iv$iv4 = ExploreCategory.Companion.getTabs();
                for (Object factory$iv$iv$iv : materialized$iv$iv4) {
                    Object object2;
                    void $this$cache$iv;
                    ExploreCategory entry = (ExploreCategory)((Object)factory$iv$iv$iv);
                    String string3 = entry.getDisplayName();
                    boolean bl2 = entry == category.getTabCategory();
                    $this$Layout_u24lambda_u240$iv$iv4 = $composer5;
                    boolean invalid$iv = ($dirty & 0x70000) == 131072 | $composer.changed(((Enum)entry).ordinal());
                    Object it$iv = $this$cache$iv.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        boolean bl3 = bl2;
                        String string4 = string3;
                        Function0 function03 = () -> ExploreHeroKt.ExploreHero$lambda$1$1$0$0$0(onSelect, entry);
                        string3 = string4;
                        bl2 = bl3;
                        Function0 value$iv = function03;
                        $this$cache$iv.updateRememberedValue((Object)value$iv);
                        object2 = value$iv;
                    } else {
                        object2 = it$iv;
                    }
                    Function0 function04 = (Function0)object2;
                    ExploreHeroKt.CategoryTab(string3, bl2, (Function0<Unit>)function04, (Composer)$composer5, 0);
                }
                $composer5.endReplaceGroup();
                $composer$iv$iv$iv4.endNode();
                $composer4.endReplaceGroup();
            } else {
                $composer4.startReplaceGroup(1224430893);
                $composer4.endReplaceGroup();
            }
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
            ExploreCategory exploreCategory;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> ExploreHeroKt.ExploreHero$lambda$2(exploreCategory, (int)var1_1, (boolean)var2_2, (boolean)var3_3, showTabs, onSelect, onBack, modifier, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1111374, startOffset=3793, endOffset=4649)
    private static final void CategoryTab(String label, boolean selected, Function0<Unit> onClick, Composer $composer, int $changed) {
        void var3_3;
        $composer = $composer.startRestartGroup(-1111374);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)label) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(selected) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changedInstance(onClick) ? 256 : 128;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            MutableInteractionSource mutableInteractionSource;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1111374, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.explore.CategoryTab (ExploreHero.kt:86)");
            }
            State background$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)(selected ? ColorKt.Color((long)4293212469L) : Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.08f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), (String)"tabBackground", null, (Composer)$composer, (int)432, (int)8);
            long l = selected ? Color.Companion.getWhite-0d7_KjU() : Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.7f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            long l2 = TextUnitKt.getSp((int)14);
            FontWeight fontWeight = selected ? FontWeight.Companion.getBold() : FontWeight.Companion.getMedium();
            Object object = BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)((Modifier)Modifier.Companion), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)50))), (long)ExploreHeroKt.CategoryTab$lambda$0((State<Color>)background$delegate), null, (int)2, null);
            Composer $this$cache$iv = $composer;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                it$iv = object;
                object = it$iv;
                MutableInteractionSource value$iv = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                mutableInteractionSource = value$iv;
            } else {
                void var12_10;
                mutableInteractionSource = var12_10;
            }
            MutableInteractionSource mutableInteractionSource2 = mutableInteractionSource;
            mutableInteractionSource2 = PaddingKt.padding-VpY3zN4((Modifier)ClickableKt.clickable-O2vRcR0$default((Modifier)object, (MutableInteractionSource)mutableInteractionSource2, null, (boolean)false, null, null, onClick, (int)28, null), (float)Dp.constructor-impl((float)18.0f), (float)Dp.constructor-impl((float)9.0f));
            TextKt.Text-Nvy7gAk((String)label, (Modifier)mutableInteractionSource2, (long)l, null, (long)l2, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)1, (int)0, null, null, (Composer)$composer, (int)(0x6000 | 0xE & $dirty), (int)27648, (int)237480);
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
            scopeUpdateScope.updateScope((arg_0, arg_1) -> ExploreHeroKt.CategoryTab$lambda$2(string2, (boolean)var1_1, (Function0)var2_2, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final String subtitle(ExploreCategory category, int visibleCount, boolean loading) {
        ExploreCategory exploreCategory;
        void var1_1;
        if (loading) {
            return ExploreCategories.subtitle(category);
        }
        void v0 = var1_1;
        return ExploreCategories.subtitle(exploreCategory) + " \u00b7 " + (int)v0 + " " + (v0 == true ? "anime" : "animes");
    }

    private static final float ExploreHero$lambda$0(State<Float> $progress$delegate) {
        State<Float> state2 = $progress$delegate;
        return ((Number)state2.getValue()).floatValue();
    }

    private static final long CategoryTab$lambda$0(State<Color> $background$delegate) {
        State<Color> state2 = $background$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ExploreHero$lambda$1$1$0$0$0(Function1 $onSelect, ExploreCategory $entry) {
        void var1_1;
        $onSelect.invoke((Object)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ExploreHero$lambda$2(ExploreCategory $category, int $visibleCount, boolean $loading, boolean $collapsed, boolean $showTabs, Function1 $onSelect, Function0 $onBack, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        ExploreHeroKt.ExploreHero($category, (int)var1_1, (boolean)var2_2, (boolean)var3_3, $showTabs, (Function1<? super ExploreCategory, Unit>)$onSelect, (Function0<Unit>)$onBack, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit CategoryTab$lambda$2(String $label, boolean $selected, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        ExploreHeroKt.CategoryTab($label, (boolean)var1_1, (Function0<Unit>)var2_2, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var3_3 | 1)));
        return Unit.INSTANCE;
    }
}

