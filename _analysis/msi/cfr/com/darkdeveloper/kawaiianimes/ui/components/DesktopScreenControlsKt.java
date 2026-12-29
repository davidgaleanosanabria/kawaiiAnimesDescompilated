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
 *  androidx.compose.foundation.HoverableKt
 *  androidx.compose.foundation.interaction.HoverInteractionKt
 *  androidx.compose.foundation.interaction.InteractionSource
 *  androidx.compose.foundation.interaction.InteractionSourceKt
 *  androidx.compose.foundation.interaction.MutableInteractionSource
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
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
 *  androidx.compose.ui.Alignment$Vertical
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.GraphicsLayerModifierKt
 *  androidx.compose.ui.graphics.GraphicsLayerScope
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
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
package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.HoverableKt;
import androidx.compose.foundation.interaction.HoverInteractionKt;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.ui.components.KeyCapKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000F\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\u001aq\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0001b\u0002\b\u0013b\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u00a2\u0006\u0004\b\u0011\u0010\u0012\u001am\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0001b\u0002\b\u0013b\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u00a2\u0006\u0004\b\u001a\u0010\u001b\u00a8\u0006\u001c\u00b2\u0006\n\u0010\u001d\u001a\u00020\u000eX\u008a\u0084\u0002\u00b2\u0006\n\u0010\u001e\u001a\u00020\u0010X\u008a\u0084\u0002\u00b2\u0006\n\u0010\u001f\u001a\u00020 X\u008a\u0084\u0002\u00b2\u0006\n\u0010\u001d\u001a\u00020\u000eX\u008a\u0084\u0002\u00b2\u0006\n\u0010\u001e\u001a\u00020\u0010X\u008a\u0084\u0002"}, d2={"ControlIconButton", "", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "contentDescription", "", "onClick", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "size", "Landroidx/compose/ui/unit/Dp;", "iconSize", "enabled", "", "accent", "Landroidx/compose/ui/graphics/Color;", "ControlIconButton-0DZN8_U", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;FFZJLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "ControlChip", "label", "hint", "ControlChip-RFMEUTM", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;ZJLandroidx/compose/runtime/Composer;II)V", "KawaiiAnimesKMP:composeApp", "hovered", "background", "scale", ""})
@SourceDebugExtension(value={"SMAP\nDesktopScreenControls.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopScreenControls.kt\ncom/darkdeveloper/kawaiianimes/ui/components/DesktopScreenControlsKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,123:1\n142#2:124\n142#2:125\n142#2:176\n142#2:177\n142#2:206\n1047#3,6:126\n1047#3,6:132\n1047#3,6:170\n99#4,6:138\n106#4:169\n99#4,6:178\n106#4:210\n81#5,6:144\n88#5,6:159\n96#5:168\n81#5,6:184\n88#5,6:199\n96#5:209\n402#6,9:150\n411#6,3:165\n402#6,9:190\n411#6:205\n412#6,2:207\n85#7:211\n85#7:212\n85#7:213\n85#7:214\n85#7:215\n*S KotlinDebug\n*F\n+ 1 DesktopScreenControls.kt\ncom/darkdeveloper/kawaiianimes/ui/components/DesktopScreenControlsKt\n*L\n41#1:124\n42#1:125\n105#1:176\n106#1:177\n110#1:206\n46#1:126,6\n61#1:132,6\n91#1:170,6\n58#1:138,6\n58#1:169\n99#1:178,6\n99#1:210\n58#1:144,6\n58#1:159,6\n58#1:168\n99#1:184,6\n99#1:199,6\n99#1:209\n58#1:150,9\n58#1:165,3\n99#1:190,9\n99#1:205\n99#1:207,2\n47#1:211\n48#1:212\n53#1:213\n92#1:214\n93#1:215\n*E\n"})
public final class DesktopScreenControlsKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=886897347, startOffset=1560, endOffset=3115)
    public static final void ControlIconButton-0DZN8_U(ImageVector icon, String contentDescription, Function0<Unit> onClick, Modifier modifier, float size, float iconSize, boolean enabled, long accent, Composer $composer, int $changed, int n) {
        int $dirty;
        block54: {
            int n2;
            int n3;
            block53: {
                block52: {
                    block51: {
                        int n4;
                        int n5;
                        block50: {
                            block49: {
                                block48: {
                                    int n6;
                                    int n7;
                                    block47: {
                                        block46: {
                                            block45: {
                                                int n8;
                                                int n9;
                                                block44: {
                                                    block43: {
                                                        block42: {
                                                            int n10;
                                                            int n11;
                                                            block41: {
                                                                block40: {
                                                                    Intrinsics.checkNotNullParameter((Object)icon, (String)"icon");
                                                                    Intrinsics.checkNotNullParameter((Object)contentDescription, (String)"contentDescription");
                                                                    Intrinsics.checkNotNullParameter(onClick, (String)"onClick");
                                                                    $composer = $composer.startRestartGroup(886897347);
                                                                    $dirty = $changed;
                                                                    if (($changed & 6) == 0) {
                                                                        $dirty |= $composer.changed((Object)icon) ? 4 : 2;
                                                                    }
                                                                    if (($changed & 0x30) == 0) {
                                                                        $dirty |= $composer.changed((Object)contentDescription) ? 32 : 16;
                                                                    }
                                                                    if (($changed & 0x180) == 0) {
                                                                        $dirty |= $composer.changedInstance(onClick) ? 256 : 128;
                                                                    }
                                                                    if ((n & 8) == 0) break block40;
                                                                    n11 = $dirty;
                                                                    n10 = 3072;
                                                                    break block41;
                                                                }
                                                                if (($changed & 0xC00) != 0) break block42;
                                                                n11 = $dirty;
                                                                n10 = $composer.changed((Object)modifier) ? 2048 : 1024;
                                                            }
                                                            $dirty = n11 | n10;
                                                        }
                                                        if ((n & 0x10) == 0) break block43;
                                                        n9 = $dirty;
                                                        n8 = 24576;
                                                        break block44;
                                                    }
                                                    if (($changed & 0x6000) != 0) break block45;
                                                    n9 = $dirty;
                                                    n8 = $composer.changed(size) ? 16384 : 8192;
                                                }
                                                $dirty = n9 | n8;
                                            }
                                            if ((n & 0x20) == 0) break block46;
                                            n7 = $dirty;
                                            n6 = 196608;
                                            break block47;
                                        }
                                        if (($changed & 0x30000) != 0) break block48;
                                        n7 = $dirty;
                                        n6 = $composer.changed(iconSize) ? 131072 : 65536;
                                    }
                                    $dirty = n7 | n6;
                                }
                                if ((n & 0x40) == 0) break block49;
                                n5 = $dirty;
                                n4 = 0x180000;
                                break block50;
                            }
                            if (($changed & 0x180000) != 0) break block51;
                            n5 = $dirty;
                            n4 = $composer.changed(enabled) ? 0x100000 : 524288;
                        }
                        $dirty = n5 | n4;
                    }
                    if ((n & 0x80) == 0) break block52;
                    n3 = $dirty;
                    n2 = 0xC00000;
                    break block53;
                }
                if (($changed & 0xC00000) != 0) break block54;
                n3 = $dirty;
                n2 = $composer.changed(accent) ? 0x800000 : 0x400000;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x492493) != 0x492492, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            Object object;
            Function1 value$iv;
            Arrangement.Horizontal $this$cache$iv;
            MutableInteractionSource mutableInteractionSource;
            Object object2;
            Composer $this$cache$iv2;
            Object it$iv;
            if ((n & 8) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if ((n & 0x10) != 0) {
                size = Dp.constructor-impl((float)44.0f);
            }
            if ((n & 0x20) != 0) {
                iconSize = Dp.constructor-impl((float)24.0f);
            }
            if ((n & 0x40) != 0) {
                enabled = true;
            }
            if ((n & 0x80) != 0) {
                accent = Color.Companion.getWhite-0d7_KjU();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)886897347, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.ControlIconButton (DesktopScreenControls.kt:44)");
            }
            if ((it$iv = ($this$cache$iv2 = $composer).rememberedValue()) == Composer.Companion.getEmpty()) {
                MutableInteractionSource value$iv2 = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv2.updateRememberedValue((Object)value$iv2);
                object2 = value$iv2;
            } else {
                object2 = it$iv;
            }
            MutableInteractionSource source = mutableInteractionSource = (MutableInteractionSource)object2;
            State hovered$delegate = HoverInteractionKt.collectIsHoveredAsState((InteractionSource)((InteractionSource)mutableInteractionSource), (Composer)$composer, (int)6);
            State background$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)(DesktopScreenControlsKt.ControlIconButton_0DZN8_U$lambda$1((State<Boolean>)hovered$delegate) && enabled ? Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.16f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null) : Color.Companion.getTransparent-0d7_KjU()), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), (String)"controlBackground", null, (Composer)$composer, (int)432, (int)8);
            State scale$delegate = AnimateAsStateKt.animateFloatAsState((float)(DesktopScreenControlsKt.ControlIconButton_0DZN8_U$lambda$1((State<Boolean>)hovered$delegate) && enabled ? 1.08f : 1.0f), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, (Easing)EasingKt.getFastOutSlowInEasing(), (int)2, null)), (float)0.0f, (String)"controlScale", null, (Composer)$composer, (int)3072, (int)20);
            Modifier modifier2 = SizeKt.size-3ABfNKs((Modifier)modifier, (float)size);
            it$iv = $composer;
            boolean invalid$iv22 = $composer.changed((Object)scale$delegate);
            Object it$iv2 = $this$cache$iv.rememberedValue();
            if (invalid$iv22 || it$iv2 == Composer.Companion.getEmpty()) {
                modifier2 = invalid$iv22 = modifier2;
                value$iv = arg_0 -> DesktopScreenControlsKt.ControlIconButton_0DZN8_U$lambda$4$0(scale$delegate, arg_0);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv2;
            }
            Function1 function1 = (Function1)object;
            value$iv = function1;
            State state2 = background$delegate;
            value$iv = state2;
            value$iv = state2;
            value$iv = ClickableKt.clickable-O2vRcR0$default((Modifier)HoverableKt.hoverable$default((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)GraphicsLayerModifierKt.graphicsLayer((Modifier)modifier2, (Function1)function1), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape())), (long)((Color)state2.getValue()).unbox-impl(), null, (int)2, null), (MutableInteractionSource)source, (boolean)false, (int)2, null), (MutableInteractionSource)source, null, (boolean)enabled, null, null, onClick, (int)24, null);
            $this$cache$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.getCenter();
            Alignment.Vertical invalid$iv22 = Alignment.Companion.getCenterVertically();
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)54);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            it$iv2 = ComposeUiNode.Companion.getConstructor();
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
            long l = enabled ? accent : Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.3f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            Modifier modifier3 = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)iconSize);
            IconKt.Icon-ww6aTOc((ImageVector)icon, (String)contentDescription, (Modifier)modifier3, (long)l, (Composer)$composer2, (int)(0xE & $dirty | 0x70 & $dirty), (int)0);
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
            ImageVector imageVector;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopScreenControlsKt.ControlIconButton_0DZN8_U$lambda$6(imageVector, (String)var1_1, (Function0)var2_2, (Modifier)var3_3, size, iconSize, enabled, accent, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1817760939, startOffset=3138, endOffset=4666)
    public static final void ControlChip-RFMEUTM(String label, Function0<Unit> onClick, Modifier modifier, ImageVector icon, String hint, boolean enabled, long accent, Composer $composer, int $changed, int n) {
        int $dirty;
        block55: {
            int n2;
            int n3;
            block54: {
                block53: {
                    block52: {
                        int n4;
                        int n5;
                        block51: {
                            block50: {
                                block49: {
                                    int n6;
                                    int n7;
                                    block48: {
                                        block47: {
                                            block46: {
                                                int n8;
                                                int n9;
                                                block45: {
                                                    block44: {
                                                        block43: {
                                                            int n10;
                                                            int n11;
                                                            block42: {
                                                                block41: {
                                                                    Intrinsics.checkNotNullParameter((Object)label, (String)"label");
                                                                    Intrinsics.checkNotNullParameter(onClick, (String)"onClick");
                                                                    $composer = $composer.startRestartGroup(1817760939);
                                                                    $dirty = $changed;
                                                                    if (($changed & 6) == 0) {
                                                                        $dirty |= $composer.changed((Object)label) ? 4 : 2;
                                                                    }
                                                                    if (($changed & 0x30) == 0) {
                                                                        $dirty |= $composer.changedInstance(onClick) ? 32 : 16;
                                                                    }
                                                                    if ((n & 4) == 0) break block41;
                                                                    n11 = $dirty;
                                                                    n10 = 384;
                                                                    break block42;
                                                                }
                                                                if (($changed & 0x180) != 0) break block43;
                                                                n11 = $dirty;
                                                                n10 = $composer.changed((Object)modifier) ? 256 : 128;
                                                            }
                                                            $dirty = n11 | n10;
                                                        }
                                                        if ((n & 8) == 0) break block44;
                                                        n9 = $dirty;
                                                        n8 = 3072;
                                                        break block45;
                                                    }
                                                    if (($changed & 0xC00) != 0) break block46;
                                                    n9 = $dirty;
                                                    n8 = $composer.changed((Object)icon) ? 2048 : 1024;
                                                }
                                                $dirty = n9 | n8;
                                            }
                                            if ((n & 0x10) == 0) break block47;
                                            n7 = $dirty;
                                            n6 = 24576;
                                            break block48;
                                        }
                                        if (($changed & 0x6000) != 0) break block49;
                                        n7 = $dirty;
                                        n6 = $composer.changed((Object)hint) ? 16384 : 8192;
                                    }
                                    $dirty = n7 | n6;
                                }
                                if ((n & 0x20) == 0) break block50;
                                n5 = $dirty;
                                n4 = 196608;
                                break block51;
                            }
                            if (($changed & 0x30000) != 0) break block52;
                            n5 = $dirty;
                            n4 = $composer.changed(enabled) ? 131072 : 65536;
                        }
                        $dirty = n5 | n4;
                    }
                    if ((n & 0x40) == 0) break block53;
                    n3 = $dirty;
                    n2 = 0x180000;
                    break block54;
                }
                if (($changed & 0x180000) != 0) break block55;
                n3 = $dirty;
                n2 = $composer.changed(accent) ? 0x100000 : 524288;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x92493) != 599186, $dirty & 1)) {
            ImageVector imageVector;
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            Object object;
            Composer $this$cache$iv;
            Object it$iv;
            if ((n & 4) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if ((n & 8) != 0) {
                icon = null;
            }
            if ((n & 0x10) != 0) {
                hint = null;
            }
            if ((n & 0x20) != 0) {
                enabled = true;
            }
            if ((n & 0x40) != 0) {
                accent = Color.Companion.getWhite-0d7_KjU();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1817760939, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.ControlChip (DesktopScreenControls.kt:89)");
            }
            if ((it$iv = ($this$cache$iv = $composer).rememberedValue()) == Composer.Companion.getEmpty()) {
                MutableInteractionSource value$iv22 = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv.updateRememberedValue((Object)value$iv22);
                object = value$iv22;
            } else {
                object = it$iv;
            }
            $this$cache$iv = (MutableInteractionSource)object;
            MutableInteractionSource source = $this$cache$iv;
            State state2 = HoverInteractionKt.collectIsHoveredAsState((InteractionSource)((InteractionSource)$this$cache$iv), (Composer)$composer, (int)6);
            $this$cache$iv = state2;
            $this$cache$iv = state2;
            $this$cache$iv = state2;
            State background$delegate322 = SingleValueAnimationKt.animateColorAsState-euL9pac((long)((Boolean)state2.getValue() != false && enabled ? Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.22f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null) : Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.1f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), (String)"chipBackground", null, (Composer)$composer, (int)432, (int)8);
            long tint = enabled ? accent : Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.3f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            State state3 = background$delegate322;
            background$delegate322 = state3;
            background$delegate322 = state3;
            source = ClickableKt.clickable-O2vRcR0$default((Modifier)HoverableKt.hoverable$default((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)modifier, (Shape)((Shape)RoundedCornerShapeKt.getCircleShape())), (long)((Color)state3.getValue()).unbox-impl(), null, (int)2, null), (MutableInteractionSource)source, (boolean)false, (int)2, null), (MutableInteractionSource)source, null, (boolean)enabled, null, null, onClick, (int)24, null);
            float background$delegate322 = Dp.constructor-impl((float)14.0f);
            float value$iv22 = hint != null ? Dp.constructor-impl((float)8.0f) : Dp.constructor-impl((float)14.0f);
            float f = Dp.constructor-impl((float)8.0f);
            float f2 = Dp.constructor-impl((float)8.0f);
            source = PaddingKt.padding-qDBjuR0((Modifier)source, (float)background$delegate322, (float)f, (float)value$iv22, (float)f2);
            Arrangement.Horizontal background$delegate322 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
            Alignment.Vertical value$iv22 = Alignment.Companion.getCenterVertically();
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
            if (icon != null) {
                $composer2.startReplaceGroup(1250777256);
                imageVector = icon;
                Modifier modifier2 = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)18.0f));
                IconKt.Icon-ww6aTOc((ImageVector)imageVector, null, (Modifier)modifier2, (long)tint, (Composer)$composer2, (int)(0x1B0 | 0xE & $dirty >> 9), (int)0);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1250866939);
                $composer2.endReplaceGroup();
            }
            long l = TextUnitKt.getSp((int)13);
            imageVector = FontWeight.Companion.getSemiBold();
            TextKt.Text-Nvy7gAk((String)label, null, (long)tint, null, (long)l, null, (FontWeight)imageVector, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)1, (int)0, null, null, (Composer)$composer2, (int)(0x186000 | 0xE & $dirty), (int)27648, (int)237482);
            if (hint != null) {
                $composer2.startReplaceGroup(733094755);
                KeyCapKt.KeyCap(hint, null, 11.0f, (Composer)$composer2, 0x180 | 0xE & $dirty >> 12, 2);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1251127835);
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
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopScreenControlsKt.ControlChip_RFMEUTM$lambda$4(string2, (Function0)var1_1, (Modifier)var2_2, (ImageVector)var3_3, hint, enabled, accent, $changed, n, arg_0, arg_1));
            return;
        }
    }

    private static final boolean ControlIconButton_0DZN8_U$lambda$1(State<Boolean> $hovered$delegate) {
        State<Boolean> state2 = $hovered$delegate;
        return (Boolean)state2.getValue();
    }

    private static final long ControlIconButton_0DZN8_U$lambda$2(State<Color> $background$delegate) {
        State<Color> state2 = $background$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    private static final float ControlIconButton_0DZN8_U$lambda$3(State<Float> $scale$delegate) {
        State<Float> state2 = $scale$delegate;
        return ((Number)state2.getValue()).floatValue();
    }

    private static final boolean ControlChip_RFMEUTM$lambda$1(State<Boolean> $hovered$delegate) {
        State<Boolean> state2 = $hovered$delegate;
        return (Boolean)state2.getValue();
    }

    private static final long ControlChip_RFMEUTM$lambda$2(State<Color> $background$delegate) {
        State<Color> state2 = $background$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ControlIconButton_0DZN8_U$lambda$4$0(State $scale$delegate, GraphicsLayerScope $this$graphicsLayer) {
        State state2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$graphicsLayer, (String)"$this$graphicsLayer");
        $this$graphicsLayer.setScaleX(DesktopScreenControlsKt.ControlIconButton_0DZN8_U$lambda$3((State<Float>)$scale$delegate));
        var1_1.setScaleY(DesktopScreenControlsKt.ControlIconButton_0DZN8_U$lambda$3((State<Float>)state2));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ControlIconButton_0DZN8_U$lambda$6(ImageVector $icon, String $contentDescription, Function0 $onClick, Modifier $modifier, float $size, float $iconSize, boolean $enabled, long $accent, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopScreenControlsKt.ControlIconButton-0DZN8_U($icon, (String)var1_1, (Function0<Unit>)var2_2, (Modifier)var3_3, $size, $iconSize, $enabled, $accent, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ControlChip_RFMEUTM$lambda$4(String $label, Function0 $onClick, Modifier $modifier, ImageVector $icon, String $hint, boolean $enabled, long $accent, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopScreenControlsKt.ControlChip-RFMEUTM($label, (Function0<Unit>)var1_1, (Modifier)var2_2, (ImageVector)var3_3, $hint, $enabled, $accent, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }
}

