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
 *  androidx.compose.foundation.BorderKt
 *  androidx.compose.foundation.ClickableKt
 *  androidx.compose.foundation.interaction.InteractionSourceKt
 *  androidx.compose.foundation.interaction.MutableInteractionSource
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.foundation.text.BasicTextFieldKt
 *  androidx.compose.material.icons.Icons$Rounded
 *  androidx.compose.material.icons.rounded.CloseKt
 *  androidx.compose.material.icons.rounded.SearchKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocal
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Vertical
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.focus.FocusChangedModifierKt
 *  androidx.compose.ui.focus.FocusManager
 *  androidx.compose.ui.focus.FocusRequester
 *  androidx.compose.ui.focus.FocusRequesterModifierKt
 *  androidx.compose.ui.focus.FocusState
 *  androidx.compose.ui.graphics.Brush
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.GraphicsLayerModifierKt
 *  androidx.compose.ui.graphics.GraphicsLayerScope
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.SolidColor
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.input.key.Key
 *  androidx.compose.ui.input.key.KeyEvent
 *  androidx.compose.ui.input.key.KeyEventType
 *  androidx.compose.ui.input.key.KeyEvent_desktopKt
 *  androidx.compose.ui.input.key.KeyInputModifierKt
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.platform.CompositionLocalsKt
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.browse;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.CloseKt;
import androidx.compose.material.icons.rounded.SearchKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.focus.FocusChangedModifierKt;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.ui.browse.AnimeFilters;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000V\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\u001a\u00a3\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\r2\b\b\u0002\u0010\u0013\u001a\u00020\u000fH\u0001b\u0002\b\u0015b\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u00a2\u0006\u0002\u0010\u0014\u001aw\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\r2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010\r2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00010\u00112\b\b\u0002\u0010\u001f\u001a\u00020 H\u0003b\u0002\b\u0015b\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u00a2\u0006\u0002\u0010!\u001aY\u0010\"\u001a\u00020\u00012\u0006\u0010#\u001a\u00020\t2\b\u0010$\u001a\u0004\u0018\u00010\t2\u0006\u0010%\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u000f2\b\b\u0002\u0010'\u001a\u00020\u000f2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00010\u0011H\u0003b\u0002\b\u0015b\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u00a2\u0006\u0002\u0010)\u00a8\u0006*\u00b2\u0006\n\u0010+\u001a\u00020,X\u008a\u0084\u0002\u00b2\u0006\n\u0010+\u001a\u00020,X\u008a\u0084\u0002\u00b2\u0006\n\u0010-\u001a\u00020,X\u008a\u0084\u0002\u00b2\u0006\n\u0010.\u001a\u00020/X\u008a\u0084\u0002"}, d2={"ResultsToolbar", "", "filters", "Lcom/darkdeveloper/kawaiianimes/ui/browse/AnimeFilters;", "focusedControl", "", "searchFocus", "Landroidx/compose/ui/focus/FocusRequester;", "typeLabel", "", "statusLabel", "yearLabel", "onQuery", "Lkotlin/Function1;", "onSearchFocus", "", "onLeaveSearch", "Lkotlin/Function0;", "onClickControl", "showAdvancedFilters", "(Lcom/darkdeveloper/kawaiianimes/ui/browse/AnimeFilters;ILandroidx/compose/ui/focus/FocusRequester;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/Composer;III)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "SearchBox", "query", "focusedByKeys", "focus", "onFocus", "onLeave", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/lang/String;ZLandroidx/compose/ui/focus/FocusRequester;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "ToolbarChip", "label", "value", "active", "focused", "icon", "onClick", "(Ljava/lang/String;Ljava/lang/String;ZZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "KawaiiAnimesKMP:composeApp", "ring", "Landroidx/compose/ui/graphics/Color;", "background", "scale", ""})
@SourceDebugExtension(value={"SMAP\nResultsToolbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResultsToolbar.kt\ncom/darkdeveloper/kawaiianimes/ui/browse/ResultsToolbarKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,192:1\n142#2:193\n142#2:194\n142#2:223\n142#2:259\n142#2:260\n142#2:261\n142#2:290\n142#2:350\n142#2:357\n142#2:358\n142#2:387\n99#3,6:195\n106#3:257\n99#3,6:262\n106#3:343\n99#3,6:359\n106#3:391\n81#4,6:201\n88#4,6:216\n96#4:256\n81#4,6:268\n88#4,6:283\n81#4,6:301\n88#4,6:316\n96#4:338\n96#4:342\n81#4,6:365\n88#4,6:380\n96#4:390\n402#5,9:207\n411#5:222\n412#5,2:254\n402#5,9:274\n411#5:289\n402#5,9:307\n411#5:322\n412#5,2:336\n412#5,2:340\n402#5,9:371\n411#5:386\n412#5,2:388\n1047#6,6:224\n1047#6,6:230\n1047#6,6:236\n1047#6,6:242\n1047#6,6:248\n1047#6,6:324\n1047#6,6:330\n1047#6,6:344\n1047#6,6:351\n75#7:258\n75#7:323\n70#8:291\n67#8,9:292\n77#8:339\n85#9:392\n85#9:393\n85#9:394\n85#9:395\n*S KotlinDebug\n*F\n+ 1 ResultsToolbar.kt\ncom/darkdeveloper/kawaiianimes/ui/browse/ResultsToolbarKt\n*L\n65#1:193\n66#1:194\n76#1:223\n110#1:259\n111#1:260\n113#1:261\n115#1:290\n179#1:350\n181#1:357\n182#1:358\n185#1:387\n64#1:195,6\n64#1:257\n106#1:262,6\n106#1:343\n171#1:359,6\n171#1:391\n64#1:201,6\n64#1:216,6\n64#1:256\n106#1:268,6\n106#1:283,6\n116#1:301,6\n116#1:316,6\n116#1:338\n106#1:342\n171#1:365,6\n171#1:380,6\n171#1:390\n64#1:207,9\n64#1:222\n64#1:254,2\n106#1:274,9\n106#1:289\n116#1:307,9\n116#1:322\n116#1:336,2\n106#1:340,2\n171#1:371,9\n171#1:386\n171#1:388,2\n78#1:224,6\n80#1:230,6\n81#1:236,6\n82#1:242,6\n85#1:248,6\n127#1:324,6\n128#1:330,6\n173#1:344,6\n180#1:351,6\n100#1:258\n122#1:323\n116#1:291\n116#1:292,9\n116#1:339\n101#1:392\n152#1:393\n157#1:394\n166#1:395\n*E\n"})
public final class ResultsToolbarKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-480597450, startOffset=2261, endOffset=3910)
    public static final void ResultsToolbar(AnimeFilters filters, int focusedControl, FocusRequester searchFocus, String typeLabel, String statusLabel, String yearLabel, Function1<? super String, Unit> onQuery, Function1<? super Boolean, Unit> onSearchFocus, Function0<Unit> onLeaveSearch, Function1<? super Integer, Unit> onClickControl, boolean showAdvancedFilters, Composer $composer, int $changed, int $changed1, int n) {
        int $dirty12;
        int $dirty;
        block39: {
            int n2;
            int n3;
            block38: {
                block37: {
                    Intrinsics.checkNotNullParameter((Object)filters, (String)"filters");
                    Intrinsics.checkNotNullParameter((Object)searchFocus, (String)"searchFocus");
                    Intrinsics.checkNotNullParameter((Object)typeLabel, (String)"typeLabel");
                    Intrinsics.checkNotNullParameter((Object)statusLabel, (String)"statusLabel");
                    Intrinsics.checkNotNullParameter((Object)yearLabel, (String)"yearLabel");
                    Intrinsics.checkNotNullParameter(onQuery, (String)"onQuery");
                    Intrinsics.checkNotNullParameter(onSearchFocus, (String)"onSearchFocus");
                    Intrinsics.checkNotNullParameter(onLeaveSearch, (String)"onLeaveSearch");
                    Intrinsics.checkNotNullParameter(onClickControl, (String)"onClickControl");
                    $composer = $composer.startRestartGroup(-480597450);
                    $dirty = $changed;
                    $dirty12 = $changed1;
                    if (($changed & 6) == 0) {
                        $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)filters) : $composer.changedInstance((Object)filters)) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= $composer.changed(focusedControl) ? 32 : 16;
                    }
                    if (($changed & 0x180) == 0) {
                        $dirty |= $composer.changed((Object)searchFocus) ? 256 : 128;
                    }
                    if (($changed & 0xC00) == 0) {
                        $dirty |= $composer.changed((Object)typeLabel) ? 2048 : 1024;
                    }
                    if (($changed & 0x6000) == 0) {
                        $dirty |= $composer.changed((Object)statusLabel) ? 16384 : 8192;
                    }
                    if (($changed & 0x30000) == 0) {
                        $dirty |= $composer.changed((Object)yearLabel) ? 131072 : 65536;
                    }
                    if (($changed & 0x180000) == 0) {
                        $dirty |= $composer.changedInstance(onQuery) ? 0x100000 : 524288;
                    }
                    if (($changed & 0xC00000) == 0) {
                        $dirty |= $composer.changedInstance(onSearchFocus) ? 0x800000 : 0x400000;
                    }
                    if (($changed & 0x6000000) == 0) {
                        $dirty |= $composer.changedInstance(onLeaveSearch) ? 0x4000000 : 0x2000000;
                    }
                    if (($changed & 0x30000000) == 0) {
                        $dirty |= $composer.changedInstance(onClickControl) ? 0x20000000 : 0x10000000;
                    }
                    if ((n & 0x400) == 0) break block37;
                    n3 = $dirty12;
                    n2 = 6;
                    break block38;
                }
                if (($changed1 & 6) != 0) break block39;
                n3 = $dirty12;
                n2 = $composer.changed(showAdvancedFilters) ? 4 : 2;
            }
            $dirty12 = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x12492493) != 306783378 || ($dirty12 & 3) != 2, $dirty & 1)) {
            Object object;
            Function0 function0;
            String string2;
            Function0 $this$cache$iv;
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            if ((n & 0x400) != 0) {
                showAdvancedFilters = true;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-480597450, (int)$dirty, (int)$dirty12, (String)"com.darkdeveloper.kawaiianimes.ui.browse.ResultsToolbar (ResultsToolbar.kt:62)");
            }
            Modifier $dirty12 = PaddingKt.padding-VpY3zN4((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)36.0f), (float)Dp.constructor-impl((float)14.0f));
            Arrangement.Horizontal horizontal = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)10.0f));
            Alignment.Vertical vertical = Alignment.Companion.getCenterVertically();
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)54);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            Object object2 = ComposeUiNode.Companion.getConstructor();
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
            RowScope $this$ResultsToolbar_u24lambda_u240 = (RowScope)RowScopeInstance.INSTANCE;
            ResultsToolbarKt.SearchBox(filters.getQuery(), focusedControl == 0, searchFocus, onQuery, onSearchFocus, onLeaveSearch, showAdvancedFilters ? SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)300.0f)) : RowScope.weight$default((RowScope)$this$ResultsToolbar_u24lambda_u240, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (Composer)$composer2, 0x380 & $dirty | 0x1C00 & $dirty >> 9 | 0xE000 & $dirty >> 9 | 0x70000 & $dirty >> 9, 0);
            String string3 = "Orden";
            String string4 = filters.getSort().getLabel();
            boolean bl = false;
            boolean bl2 = focusedControl == 1;
            boolean bl3 = false;
            $this$ResultsToolbar_u24lambda_u240 = $composer2;
            boolean invalid$iv = ($dirty & 0x70000000) == 0x20000000;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                invalid$iv = bl2;
                object2 = string4;
                string2 = string3;
                function0 = () -> ResultsToolbarKt.ResultsToolbar$lambda$0$0$0(onClickControl);
                string3 = string2;
                string4 = object2;
                bl = false;
                bl2 = invalid$iv;
                bl3 = false;
                Function0 value$iv = function0;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            $this$cache$iv = (Function0)object;
            ResultsToolbarKt.ToolbarChip(string3, string4, bl, bl2, bl3, (Function0<Unit>)$this$cache$iv, (Composer)$composer2, 390, 16);
            if (showAdvancedFilters) {
                Object object3;
                Object object4;
                Object object5;
                $composer2.startReplaceGroup(-1163947293);
                String string5 = "Tipo";
                String string6 = typeLabel;
                boolean bl4 = filters.getType() != null;
                boolean bl5 = focusedControl == 2;
                boolean bl6 = false;
                $this$cache$iv = $composer2;
                invalid$iv = ($dirty & 0x70000000) == 0x20000000;
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    invalid$iv = bl5;
                    boolean it$iv2 = bl4;
                    object2 = string6;
                    string2 = string5;
                    function0 = () -> ResultsToolbarKt.ResultsToolbar$lambda$0$1$0(onClickControl);
                    string5 = string2;
                    string6 = object2;
                    bl4 = it$iv2;
                    bl5 = invalid$iv;
                    bl6 = false;
                    Function0 value$iv = function0;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object5 = value$iv;
                } else {
                    object5 = it$iv;
                }
                $this$cache$iv = (Function0)object5;
                ResultsToolbarKt.ToolbarChip(string5, string6, bl4, bl5, bl6, (Function0<Unit>)$this$cache$iv, (Composer)$composer2, 6 | 0x70 & $dirty >> 6, 16);
                String string7 = "Estado";
                String string8 = statusLabel;
                boolean bl7 = filters.getStatus() != null;
                boolean bl8 = focusedControl == 3;
                boolean bl9 = false;
                $this$cache$iv = $composer2;
                invalid$iv = ($dirty & 0x70000000) == 0x20000000;
                Object it$iv32 = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv32 == Composer.Companion.getEmpty()) {
                    invalid$iv = bl8;
                    boolean it$iv32 = bl7;
                    object2 = string8;
                    string2 = string7;
                    function0 = () -> ResultsToolbarKt.ResultsToolbar$lambda$0$2$0(onClickControl);
                    string7 = string2;
                    string8 = object2;
                    bl7 = it$iv32;
                    bl8 = invalid$iv;
                    bl9 = false;
                    Function0 value$iv = function0;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object4 = value$iv;
                } else {
                    object4 = it$iv32;
                }
                $this$cache$iv = (Function0)object4;
                ResultsToolbarKt.ToolbarChip(string7, string8, bl7, bl8, bl9, (Function0<Unit>)$this$cache$iv, (Composer)$composer2, 6 | 0x70 & $dirty >> 9, 16);
                String string9 = "A\u00f1o";
                String string10 = yearLabel;
                boolean bl10 = filters.getYear() != null;
                boolean bl11 = focusedControl == 4;
                boolean bl12 = false;
                $this$cache$iv = $composer2;
                invalid$iv = ($dirty & 0x70000000) == 0x20000000;
                Object it$iv42 = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv42 == Composer.Companion.getEmpty()) {
                    invalid$iv = bl11;
                    boolean it$iv42 = bl10;
                    object2 = string10;
                    string2 = string9;
                    function0 = () -> ResultsToolbarKt.ResultsToolbar$lambda$0$3$0(onClickControl);
                    string9 = string2;
                    string10 = object2;
                    bl10 = it$iv42;
                    bl11 = invalid$iv;
                    bl12 = false;
                    Function0 value$iv = function0;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object3 = value$iv;
                } else {
                    object3 = it$iv42;
                }
                $this$cache$iv = (Function0)object3;
                ResultsToolbarKt.ToolbarChip(string9, string10, bl10, bl11, bl12, (Function0<Unit>)$this$cache$iv, (Composer)$composer2, 6 | 0x70 & $dirty >> 12, 16);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1163565776);
                $composer2.endReplaceGroup();
            }
            if (filters.isActive()) {
                Object object6;
                $composer2.startReplaceGroup(-1163530870);
                String string11 = "Limpiar";
                String string12 = null;
                boolean bl13 = false;
                boolean bl14 = focusedControl == 5;
                boolean bl15 = true;
                $this$cache$iv = $composer2;
                invalid$iv = ($dirty & 0x70000000) == 0x20000000;
                Object it$iv5 = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv5 == Composer.Companion.getEmpty()) {
                    invalid$iv = bl14;
                    string2 = string11;
                    function0 = () -> ResultsToolbarKt.ResultsToolbar$lambda$0$4$0(onClickControl);
                    string11 = string2;
                    string12 = null;
                    bl13 = false;
                    bl14 = invalid$iv;
                    bl15 = true;
                    Function0 value$iv = function0;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object6 = value$iv;
                } else {
                    object6 = it$iv5;
                }
                horizontal = (Function0)object6;
                ResultsToolbarKt.ToolbarChip(string11, string12, bl13, bl14, bl15, (Function0<Unit>)horizontal, (Composer)$composer2, 25014, 0);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1163402096);
                $composer2.endReplaceGroup();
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
            AnimeFilters animeFilters;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> ResultsToolbarKt.ResultsToolbar$lambda$1(animeFilters, (int)var1_1, (FocusRequester)var2_2, (String)var3_3, statusLabel, yearLabel, onQuery, onSearchFocus, onLeaveSearch, onClickControl, showAdvancedFilters, $changed, $changed1, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=944929700, startOffset=3932, endOffset=6438)
    private static final void SearchBox(String query, boolean focusedByKeys, FocusRequester focus, Function1<? super String, Unit> onQuery, Function1<? super Boolean, Unit> onFocus, Function0<Unit> onLeave, Modifier modifier, Composer $composer, int $changed, int n) {
        int $dirty;
        block30: {
            int n2;
            int n3;
            block29: {
                block28: {
                    $composer = $composer.startRestartGroup(944929700);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changed((Object)query) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= $composer.changed(focusedByKeys) ? 32 : 16;
                    }
                    if (($changed & 0x180) == 0) {
                        $dirty |= $composer.changed((Object)focus) ? 256 : 128;
                    }
                    if (($changed & 0xC00) == 0) {
                        $dirty |= $composer.changedInstance(onQuery) ? 2048 : 1024;
                    }
                    if (($changed & 0x6000) == 0) {
                        $dirty |= $composer.changedInstance(onFocus) ? 16384 : 8192;
                    }
                    if (($changed & 0x30000) == 0) {
                        $dirty |= $composer.changedInstance(onLeave) ? 131072 : 65536;
                    }
                    if ((n & 0x40) == 0) break block28;
                    n3 = $dirty;
                    n2 = 0x180000;
                    break block29;
                }
                if (($changed & 0x180000) != 0) break block30;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 0x100000 : 524288;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x92493) != 599186, $dirty & 1)) {
            Object object;
            Object object2;
            Function1 $this$cache$iv;
            void this_$iv;
            void modifier$iv;
            Alignment $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            void this_$iv2;
            if ((n & 0x40) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)944929700, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.browse.SearchBox (ResultsToolbar.kt:98)");
            }
            CompositionLocal compositionLocal = (CompositionLocal)CompositionLocalsKt.getLocalFocusManager();
            Object object3 = $composer;
            object3 = object3.consume((CompositionLocal)this_$iv2);
            FocusManager focusManager = (FocusManager)object3;
            State ring$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)(focusedByKeys ? Color.Companion.getWhite-0d7_KjU() : Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.14f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), (String)"searchRing", null, (Composer)$composer, (int)432, (int)8);
            object3 = PaddingKt.padding-VpY3zN4((Modifier)BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)modifier, (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)50))), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)(focusedByKeys ? 0.14f : 0.08f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null), (float)(focusedByKeys ? Dp.constructor-impl((float)2.0f) : Dp.constructor-impl((float)1.0f)), (long)ResultsToolbarKt.SearchBox$lambda$0((State<Color>)ring$delegate), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)50))), (float)Dp.constructor-impl((float)16.0f), (float)Dp.constructor-impl((float)11.0f));
            ring$delegate = Alignment.Companion.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)10.0f));
            horizontalOrVertical = (Arrangement.Horizontal)horizontalOrVertical;
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)54);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            RowScope $this$SearchBox_u24lambda_u241 = (RowScope)RowScopeInstance.INSTANCE;
            ImageVector compositeKeyHash$iv$iv22 = SearchKt.getSearch((Icons.Rounded)Icons.Rounded.INSTANCE);
            long l = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.7f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            localMap$iv$iv = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)20.0f));
            IconKt.Icon-ww6aTOc((ImageVector)compositeKeyHash$iv$iv22, null, (Modifier)localMap$iv$iv, (long)l, (Composer)$composer2, (int)3504, (int)0);
            compositeKeyHash$iv$iv22 = RowScope.weight$default((RowScope)$this$SearchBox_u24lambda_u241, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null);
            void $composer$iv3 = $composer2;
            $composer2 = Alignment.Companion.getTopStart();
            measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)$composer2, (boolean)false);
            $this$SearchBox_u24lambda_u241 = modifier$iv;
            void $composer$iv$iv2 = $composer$iv3;
            int compositeKeyHash$iv$iv32 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            Object localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv32, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            $composer$iv2 = $composer$iv$iv$iv2;
            BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
            if (((CharSequence)query).length() == 0) {
                $composer2.startReplaceGroup(758971716);
                TextKt.Text-Nvy7gAk((String)"Escribe para buscar", null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.45f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)14), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)24966, (int)0, (int)262122);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(2053369364);
                $composer2.endReplaceGroup();
            }
            materialized$iv$iv = (CompositionLocal)TextKt.getLocalTextStyle();
            Alignment compositeKeyHash$iv$iv32 = $composer2;
            localMap$iv$iv2 = compositeKeyHash$iv$iv32.consume((CompositionLocal)this_$iv);
            function02 = ((TextStyle)localMap$iv$iv2).merge(new TextStyle(Color.Companion.getWhite-0d7_KjU(), TextUnitKt.getSp((int)14), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFC, null));
            object3 = new SolidColor(Color.Companion.getWhite-0d7_KjU(), null);
            Modifier modifier2 = FocusRequesterModifierKt.focusRequester((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (FocusRequester)focus);
            compositeKeyHash$iv$iv32 = $composer2;
            boolean invalid$iv = ($dirty & 0xE000) == 16384;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                modifier2 = invalid$iv = modifier2;
                Function1 value$iv = arg_0 -> ResultsToolbarKt.SearchBox$lambda$1$0$0$0(onFocus, arg_0);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv;
            }
            $this$cache$iv = (Function1)object2;
            Modifier modifier3 = FocusChangedModifierKt.onFocusChanged((Modifier)modifier2, (Function1)$this$cache$iv);
            $this$cache$iv = $composer2;
            invalid$iv = ($dirty & 0x1C00) == 2048 | $composer.changedInstance((Object)focusManager) | ($dirty & 0x70000) == 131072;
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                modifier3 = invalid$iv = modifier3;
                Function1 value$iv = (Function1)new Function1<KeyEvent, Boolean>(onQuery, focusManager, onLeave){
                    private /* synthetic */ Function1<String, Unit> $onQuery;
                    private /* synthetic */ FocusManager $focusManager;
                    private /* synthetic */ Function0<Unit> $onLeave;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$onQuery = var1_1;
                        this.$focusManager = var2_2;
                        this.$onLeave = var3_3;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Boolean invoke-ZmokQxo(Object event) {
                        boolean bl;
                        void var1_1;
                        Intrinsics.checkNotNullParameter((Object)event, (String)"event");
                        if (!KeyEventType.equals-impl0((int)KeyEvent_desktopKt.getType-ZmokQxo((Object)event), (int)KeyEventType.Companion.getKeyDown-CS__XNY())) {
                            return Boolean.FALSE;
                        }
                        long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)var1_1);
                        if (Key.equals-impl0((long)l, (long)Key.Companion.getEscape-EK5gGoQ())) {
                            this.$onQuery.invoke((Object)"");
                            FocusManager.clearFocus$default((FocusManager)this.$focusManager, (boolean)false, (int)1, null);
                            this.$onLeave.invoke();
                            bl = true;
                        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ())) {
                            FocusManager.clearFocus$default((FocusManager)this.$focusManager, (boolean)false, (int)1, null);
                            this.$onLeave.invoke();
                            bl = true;
                        } else {
                            bl = false;
                        }
                        return bl;
                    }
                };
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            Function1 function1 = (Function1)object;
            function1 = KeyInputModifierKt.onPreviewKeyEvent((Modifier)modifier3, (Function1)function1);
            BasicTextFieldKt.BasicTextField((String)query, onQuery, (Modifier)function1, (boolean)false, (boolean)false, (TextStyle)function02, null, null, (boolean)true, (int)0, (int)0, null, null, null, (Brush)((Brush)object3), null, (Composer)$composer2, (int)(0x6000000 | 0xE & $dirty | 0x70 & $dirty >> 6), (int)24576, (int)48856);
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
            String string2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> ResultsToolbarKt.SearchBox$lambda$2(string2, (boolean)var1_1, (FocusRequester)var2_2, (Function1)var3_3, onFocus, onLeave, modifier, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1047323988, startOffset=6460, endOffset=8351)
    private static final void ToolbarChip(String label, String value, boolean active, boolean focused, boolean icon, Function0<Unit> onClick, Composer $composer, int $changed, int n) {
        int $dirty;
        block28: {
            int n2;
            int n3;
            block27: {
                block26: {
                    $composer = $composer.startRestartGroup(1047323988);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changed((Object)label) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= $composer.changed((Object)value) ? 32 : 16;
                    }
                    if (($changed & 0x180) == 0) {
                        $dirty |= $composer.changed(active) ? 256 : 128;
                    }
                    if (($changed & 0xC00) == 0) {
                        $dirty |= $composer.changed(focused) ? 2048 : 1024;
                    }
                    if ((n & 0x10) == 0) break block26;
                    n3 = $dirty;
                    n2 = 24576;
                    break block27;
                }
                if (($changed & 0x6000) != 0) break block28;
                n3 = $dirty;
                n2 = $composer.changed(icon) ? 16384 : 8192;
            }
            $dirty = n3 | n2;
        }
        if (($changed & 0x30000) == 0) {
            $dirty |= $composer.changedInstance(onClick) ? 131072 : 65536;
        }
        if ($composer.shouldExecute(($dirty & 0x12493) != 74898, $dirty & 1)) {
            long l;
            Object object;
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            Object object2;
            Object object3;
            Function1 value$iv;
            Composer $this$cache$iv;
            if ((n & 0x10) != 0) {
                icon = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1047323988, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.browse.ToolbarChip (ResultsToolbar.kt:150)");
            }
            State ring$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)(focused ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getTransparent-0d7_KjU()), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), (String)"chipRing", null, (Composer)$composer, (int)432, (int)8);
            State background$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)(active ? Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.22f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null) : (focused ? Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.16f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null) : Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.08f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null))), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), (String)"chipBackground", null, (Composer)$composer, (int)432, (int)8);
            State scale$delegate = AnimateAsStateKt.animateFloatAsState((float)(focused ? 1.05f : 1.0f), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, (Easing)EasingKt.getFastOutSlowInEasing(), (int)2, null)), (float)0.0f, (String)"chipScale", null, (Composer)$composer, (int)3072, (int)20);
            Modifier modifier = (Modifier)Modifier.Companion;
            Composer composer = $composer;
            boolean invalid$iv22 = $composer.changed((Object)scale$delegate);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv22 || it$iv == Composer.Companion.getEmpty()) {
                modifier = invalid$iv22 = modifier;
                value$iv = arg_0 -> ResultsToolbarKt.ToolbarChip$lambda$3$0(scale$delegate, arg_0);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object3 = value$iv;
            } else {
                object3 = it$iv;
            }
            value$iv = (Function1)object3;
            Modifier modifier2 = BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)GraphicsLayerModifierKt.graphicsLayer((Modifier)modifier, (Function1)value$iv), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)50))), (long)ResultsToolbarKt.ToolbarChip$lambda$1((State<Color>)background$delegate), null, (int)2, null), (float)Dp.constructor-impl((float)2.0f), (long)ResultsToolbarKt.ToolbarChip$lambda$0((State<Color>)ring$delegate), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)50)));
            $this$cache$iv = $composer;
            it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                modifier2 = invalid$iv22 = modifier2;
                MutableInteractionSource value$iv2 = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv.updateRememberedValue((Object)value$iv2);
                object2 = value$iv2;
            } else {
                object2 = it$iv;
            }
            value$iv = (MutableInteractionSource)object2;
            value$iv = PaddingKt.padding-VpY3zN4((Modifier)ClickableKt.clickable-O2vRcR0$default((Modifier)modifier2, (MutableInteractionSource)value$iv, null, (boolean)false, null, null, onClick, (int)28, null), (float)Dp.constructor-impl((float)16.0f), (float)Dp.constructor-impl((float)10.0f));
            $this$cache$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
            Alignment.Vertical invalid$iv22 = Alignment.Companion.getCenterVertically();
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)54);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            it$iv = ComposeUiNode.Companion.getConstructor();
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
            if (icon) {
                $composer2.startReplaceGroup(1920150473);
                object = CloseKt.getClose((Icons.Rounded)Icons.Rounded.INSTANCE);
                l = Color.Companion.getWhite-0d7_KjU();
                Modifier modifier3 = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)16.0f));
                IconKt.Icon-ww6aTOc((ImageVector)object, null, (Modifier)modifier3, (long)l, (Composer)$composer2, (int)3504, (int)0);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1920251378);
                $composer2.endReplaceGroup();
            }
            long l2 = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.6f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            long l3 = TextUnitKt.getSp((int)13);
            object = FontWeight.Companion.getMedium();
            TextKt.Text-Nvy7gAk((String)label, null, (long)l2, null, (long)l3, null, (FontWeight)object, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)1, (int)0, null, null, (Composer)$composer2, (int)(0x186180 | 0xE & $dirty), (int)27648, (int)237482);
            if (value != null) {
                $composer2.startReplaceGroup(1920437378);
                object = value;
                l = Color.Companion.getWhite-0d7_KjU();
                long l4 = TextUnitKt.getSp((int)13);
                FontWeight fontWeight = FontWeight.Companion.getBold();
                TextKt.Text-Nvy7gAk((String)object, null, (long)l, null, (long)l4, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)1, (int)0, null, null, (Composer)$composer2, (int)(0x186180 | 0xE & $dirty >> 3), (int)27648, (int)237482);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1920554930);
                $composer2.endReplaceGroup();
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
            String string2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> ResultsToolbarKt.ToolbarChip$lambda$6(string2, (String)var1_1, (boolean)var2_2, (boolean)var3_3, icon, onClick, $changed, n, arg_0, arg_1));
            return;
        }
    }

    private static final long SearchBox$lambda$0(State<Color> $ring$delegate) {
        State<Color> state2 = $ring$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    private static final long ToolbarChip$lambda$0(State<Color> $ring$delegate) {
        State<Color> state2 = $ring$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    private static final long ToolbarChip$lambda$1(State<Color> $background$delegate) {
        State<Color> state2 = $background$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    private static final float ToolbarChip$lambda$2(State<Float> $scale$delegate) {
        State<Float> state2 = $scale$delegate;
        return ((Number)state2.getValue()).floatValue();
    }

    private static final Unit ResultsToolbar$lambda$0$0$0(Function1 $onClickControl) {
        $onClickControl.invoke((Object)1);
        return Unit.INSTANCE;
    }

    private static final Unit ResultsToolbar$lambda$0$1$0(Function1 $onClickControl) {
        $onClickControl.invoke((Object)2);
        return Unit.INSTANCE;
    }

    private static final Unit ResultsToolbar$lambda$0$2$0(Function1 $onClickControl) {
        $onClickControl.invoke((Object)3);
        return Unit.INSTANCE;
    }

    private static final Unit ResultsToolbar$lambda$0$3$0(Function1 $onClickControl) {
        $onClickControl.invoke((Object)4);
        return Unit.INSTANCE;
    }

    private static final Unit ResultsToolbar$lambda$0$4$0(Function1 $onClickControl) {
        $onClickControl.invoke((Object)5);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ResultsToolbar$lambda$1(AnimeFilters $filters, int $focusedControl, FocusRequester $searchFocus, String $typeLabel, String $statusLabel, String $yearLabel, Function1 $onQuery, Function1 $onSearchFocus, Function0 $onLeaveSearch, Function1 $onClickControl, boolean $showAdvancedFilters, int $$changed, int $$changed1, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        ResultsToolbarKt.ResultsToolbar($filters, (int)var1_1, (FocusRequester)var2_2, (String)var3_3, $statusLabel, $yearLabel, (Function1<? super String, Unit>)$onQuery, (Function1<? super Boolean, Unit>)$onSearchFocus, (Function0<Unit>)$onLeaveSearch, (Function1<? super Integer, Unit>)$onClickControl, $showAdvancedFilters, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), RecomposeScopeImplKt.updateChangedFlags((int)$$changed1), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SearchBox$lambda$1$0$0$0(Function1 $onFocus, FocusState it) {
        void var1_1;
        Function1 function1;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        function1.invoke((Object)var1_1.isFocused());
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SearchBox$lambda$2(String $query, boolean $focusedByKeys, FocusRequester $focus, Function1 $onQuery, Function1 $onFocus, Function0 $onLeave, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        ResultsToolbarKt.SearchBox($query, (boolean)var1_1, (FocusRequester)var2_2, (Function1<? super String, Unit>)var3_3, (Function1<? super Boolean, Unit>)$onFocus, (Function0<Unit>)$onLeave, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ToolbarChip$lambda$3$0(State $scale$delegate, GraphicsLayerScope $this$graphicsLayer) {
        State state2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$graphicsLayer, (String)"$this$graphicsLayer");
        $this$graphicsLayer.setScaleX(ResultsToolbarKt.ToolbarChip$lambda$2((State<Float>)$scale$delegate));
        var1_1.setScaleY(ResultsToolbarKt.ToolbarChip$lambda$2((State<Float>)state2));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ToolbarChip$lambda$6(String $label, String $value, boolean $active, boolean $focused, boolean $icon, Function0 $onClick, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        ResultsToolbarKt.ToolbarChip($label, (String)var1_1, (boolean)var2_2, (boolean)var3_3, $icon, (Function0<Unit>)$onClick, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }
}

