/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.core.AnimateAsStateKt
 *  androidx.compose.animation.core.AnimationSpec
 *  androidx.compose.animation.core.AnimationSpecKt
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.gestures.DragGestureDetectorKt
 *  androidx.compose.foundation.gestures.TapGestureDetectorKt
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.OffsetKt
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocal
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.DisposableEffectResult
 *  androidx.compose.runtime.DisposableEffectScope
 *  androidx.compose.runtime.EffectsKt
 *  androidx.compose.runtime.FloatState
 *  androidx.compose.runtime.MutableFloatState
 *  androidx.compose.runtime.MutableState
 *  androidx.compose.runtime.PrimitiveSnapshotStateKt
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.SnapshotStateKt
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.Alignment$Vertical
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.geometry.Offset
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.input.pointer.AwaitPointerEventScope
 *  androidx.compose.ui.input.pointer.PointerEvent
 *  androidx.compose.ui.input.pointer.PointerEventType
 *  androidx.compose.ui.input.pointer.PointerInputChange
 *  androidx.compose.ui.input.pointer.PointerInputEventHandler
 *  androidx.compose.ui.input.pointer.PointerInputScope
 *  androidx.compose.ui.input.pointer.PointerType
 *  androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt
 *  androidx.compose.ui.layout.LayoutCoordinates
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.layout.OnGloballyPositionedModifierKt
 *  androidx.compose.ui.layout.OnRemeasuredModifierKt
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.platform.CompositionLocalsKt
 *  androidx.compose.ui.unit.Density
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.IntOffset
 *  androidx.compose.ui.unit.IntSize
 *  androidx.compose.ui.unit.TextUnit
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.math.MathKt
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.FloatState;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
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
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventType;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.PointerType;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000P\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u001a\u0087\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\t2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0007b\u0002\b\u0012b\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u00a2\u0006\u0002\u0010\u0011\u001aE\u0010\u0016\u001a\u00020\u0001*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00102\b\b\u0002\u0010\u001a\u001a\u00020\u0007H\u0007b\u0002\b\u0012b\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u00a2\u0006\u0002\u0010\u001b\u001a\u0010\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0003H\u0000\u00a8\u0006\u001e\u00b2\u0006\n\u0010\u001f\u001a\u00020\rX\u008a\u008e\u0002\u00b2\u0006\n\u0010 \u001a\u00020\u0010X\u008a\u008e\u0002\u00b2\u0006\f\u0010!\u001a\u0004\u0018\u00010\u0010X\u008a\u008e\u0002\u00b2\u0006\u0016\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\tX\u008a\u0084\u0002\u00b2\u0006\u0016\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\tX\u008a\u0084\u0002\u00b2\u0006\n\u0010$\u001a\u00020%X\u008a\u0084\u0002\u00b2\u0006\n\u0010&\u001a\u00020%X\u008a\u0084\u0002\u00b2\u0006\n\u0010\u0019\u001a\u00020\u0010X\u008a\u008e\u0002\u00b2\u0006\n\u0010'\u001a\u00020(X\u008a\u008e\u0002"}, d2={"CommonSeekbar", "", "positionMs", "", "durationMs", "bufferedPositionMs", "selectedLanguage", "", "onSeekTo", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "showPointerTime", "", "onScrubbingChanged", "controlScale", "", "(JJJLjava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function1;FLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "SeekTargetTime", "Landroidx/compose/foundation/layout/BoxScope;", "targetMs", "barWidthPx", "label", "(Landroidx/compose/foundation/layout/BoxScope;JJFLjava/lang/String;Landroidx/compose/runtime/Composer;II)V", "formatDuration", "ms", "KawaiiAnimesKMP:composeApp", "isDragging", "dragValue", "hoveredFraction", "seek", "notifyScrubbing", "trackHeight", "Landroidx/compose/ui/unit/Dp;", "thumbSize", "labelSize", "Landroidx/compose/ui/unit/IntSize;"})
@SourceDebugExtension(value={"SMAP\nCommonSeekbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonSeekbar.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 10 TextUnit.kt\nandroidx/compose/ui/unit/TextUnit\n+ 11 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 13 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 14 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n+ 15 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 16 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 17 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,271:1\n1047#2,6:272\n1047#2,6:278\n1047#2,6:284\n1047#2,6:290\n1047#2,6:296\n1047#2,6:308\n1047#2,6:349\n1047#2,6:355\n1047#2,6:361\n1047#2,6:367\n1047#2,6:492\n1047#2,6:498\n1047#2,6:504\n82#3:302\n82#3:303\n61#3:305\n61#3:307\n85#3:346\n61#3:348\n75#3:404\n75#3:442\n64#3:443\n64#3:445\n142#4:304\n142#4:306\n142#4:347\n142#4:444\n142#4:452\n142#4:510\n142#4:511\n142#4:544\n87#5:314\n84#5,9:315\n94#5:491\n81#6,6:324\n88#6,6:339\n81#6,6:382\n88#6,6:397\n81#6,6:415\n88#6,6:430\n96#6:439\n96#6:448\n81#6,6:462\n88#6,6:477\n96#6:486\n96#6:490\n402#7,9:330\n411#7:345\n402#7,9:388\n411#7:403\n402#7,9:421\n411#7,3:436\n412#7,2:446\n402#7,9:468\n411#7,3:483\n412#7,2:488\n70#8:373\n68#8,8:374\n70#8:405\n67#8,9:406\n77#8:440\n77#8:449\n75#9:441\n152#10,2:450\n99#11:453\n97#11,8:454\n106#11:487\n85#12:512\n117#12,2:513\n85#12:518\n117#12,2:519\n85#12:521\n85#12:522\n85#12:523\n85#12:524\n85#12:528\n117#12,2:529\n80#13:515\n113#13,2:516\n80#13:525\n113#13,2:526\n237#14,5:531\n55#15:536\n55#15:538\n55#15:540\n60#15:542\n85#16:537\n85#16:539\n85#16:541\n90#16:543\n80#16:546\n32#17:545\n*S KotlinDebug\n*F\n+ 1 CommonSeekbar.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt\n*L\n69#1:272,6\n74#1:278,6\n75#1:284,6\n76#1:290,6\n79#1:296,6\n106#1:308,6\n113#1:349,6\n117#1:355,6\n134#1:361,6\n143#1:367,6\n238#1:492,6\n245#1:498,6\n246#1:504,6\n97#1:302\n98#1:303\n100#1:305\n101#1:307\n112#1:346\n112#1:348\n177#1:404\n207#1:442\n207#1:443\n208#1:445\n100#1:304\n101#1:306\n112#1:347\n208#1:444\n219#1:452\n251#1:510\n252#1:511\n249#1:544\n108#1:314\n108#1:315,9\n108#1:491\n108#1:324,6\n108#1:339,6\n109#1:382,6\n109#1:397,6\n173#1:415,6\n173#1:430,6\n173#1:439\n109#1:448\n218#1:462,6\n218#1:477,6\n218#1:486\n108#1:490\n108#1:330,9\n108#1:345\n109#1:388,9\n109#1:403\n173#1:421,9\n173#1:436,3\n109#1:446,2\n218#1:468,9\n218#1:483,3\n108#1:488,2\n109#1:373\n109#1:374,8\n173#1:405\n173#1:406,9\n173#1:440\n109#1:449\n206#1:441\n217#1:450,2\n218#1:453\n218#1:454,8\n218#1:487\n74#1:512\n74#1:513,2\n76#1:518\n76#1:519,2\n77#1:521\n78#1:522\n100#1:523\n101#1:524\n238#1:528\n238#1:529,2\n75#1:515\n75#1:516,2\n106#1:525\n106#1:526,2\n80#1:531,5\n114#1:536\n247#1:538\n248#1:540\n249#1:542\n114#1:537\n247#1:539\n248#1:541\n249#1:543\n249#1:546\n249#1:545\n*E\n"})
public final class CommonSeekbarKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1660489287, startOffset=2655, endOffset=9570)
    public static final void CommonSeekbar(long positionMs, long durationMs, long bufferedPositionMs, String selectedLanguage, Function1<? super Long, Unit> onSeekTo, Modifier modifier, boolean showPointerTime, Function1<? super Boolean, Unit> onScrubbingChanged, float controlScale, Composer $composer, int $changed, int n) {
        ScopeUpdateScope scopeUpdateScope;
        int $dirty;
        block84: {
            int n2;
            int n3;
            block83: {
                block82: {
                    block81: {
                        int n4;
                        int n5;
                        block80: {
                            block79: {
                                block78: {
                                    int n6;
                                    int n7;
                                    block77: {
                                        block76: {
                                            block75: {
                                                int n8;
                                                int n9;
                                                block74: {
                                                    block73: {
                                                        Intrinsics.checkNotNullParameter((Object)selectedLanguage, (String)"selectedLanguage");
                                                        Intrinsics.checkNotNullParameter(onSeekTo, (String)"onSeekTo");
                                                        $composer = $composer.startRestartGroup(-1660489287);
                                                        $dirty = $changed;
                                                        if (($changed & 6) == 0) {
                                                            $dirty |= $composer.changed(positionMs) ? 4 : 2;
                                                        }
                                                        if (($changed & 0x30) == 0) {
                                                            $dirty |= $composer.changed(durationMs) ? 32 : 16;
                                                        }
                                                        if (($changed & 0x180) == 0) {
                                                            $dirty |= $composer.changed(bufferedPositionMs) ? 256 : 128;
                                                        }
                                                        if (($changed & 0xC00) == 0) {
                                                            $dirty |= $composer.changed((Object)selectedLanguage) ? 2048 : 1024;
                                                        }
                                                        if (($changed & 0x6000) == 0) {
                                                            $dirty |= $composer.changedInstance(onSeekTo) ? 16384 : 8192;
                                                        }
                                                        if ((n & 0x20) == 0) break block73;
                                                        n9 = $dirty;
                                                        n8 = 196608;
                                                        break block74;
                                                    }
                                                    if (($changed & 0x30000) != 0) break block75;
                                                    n9 = $dirty;
                                                    n8 = $composer.changed((Object)modifier) ? 131072 : 65536;
                                                }
                                                $dirty = n9 | n8;
                                            }
                                            if ((n & 0x40) == 0) break block76;
                                            n7 = $dirty;
                                            n6 = 0x180000;
                                            break block77;
                                        }
                                        if (($changed & 0x180000) != 0) break block78;
                                        n7 = $dirty;
                                        n6 = $composer.changed(showPointerTime) ? 0x100000 : 524288;
                                    }
                                    $dirty = n7 | n6;
                                }
                                if ((n & 0x80) == 0) break block79;
                                n5 = $dirty;
                                n4 = 0xC00000;
                                break block80;
                            }
                            if (($changed & 0xC00000) != 0) break block81;
                            n5 = $dirty;
                            n4 = $composer.changedInstance(onScrubbingChanged) ? 0x800000 : 0x400000;
                        }
                        $dirty = n5 | n4;
                    }
                    if ((n & 0x100) == 0) break block82;
                    n3 = $dirty;
                    n2 = 0x6000000;
                    break block83;
                }
                if (($changed & 0x6000000) != 0) break block84;
                n3 = $dirty;
                n2 = $composer.changed(controlScale) ? 0x4000000 : 0x2000000;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x2492493) != 0x2492492, $dirty & 1)) {
            void $composer2;
            void $composer$iv;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void modifier$iv;
            void horizontalArrangement$iv;
            void arg0$iv;
            void $composer3;
            void $composer$iv2;
            void measurePolicy$iv$iv2;
            void modifier$iv$iv2;
            CompositionLocal modifier$iv2;
            void $composer4;
            void $composer$iv3;
            void measurePolicy$iv$iv3;
            Modifier modifier$iv$iv3;
            void contentAlignment$iv;
            Object object;
            Object object2;
            Modifier modifier2;
            PointerInputEventHandler value$iv;
            Unit unit;
            Object it$iv;
            Object object3;
            void $composer5;
            void measurePolicy$iv$iv4;
            void modifier$iv$iv4;
            void $composer$iv4;
            Object object4;
            void arg0$iv2;
            void arg0$iv3;
            void arg0$iv4;
            void arg0$iv5;
            Object object5;
            void $this$cache$iv;
            Object object6;
            Object object7;
            MutableState mutableState;
            Object object8;
            Composer $this$cache$iv2;
            Object it$iv2;
            AnimeLanguage lang;
            Object $this$cache$iv3;
            if ((n & 0x20) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if ((n & 0x40) != 0) {
                showPointerTime = false;
            }
            if ((n & 0x80) != 0) {
                Object object9;
                $this$cache$iv3 = $composer;
                Object it$iv3 = $this$cache$iv3.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    Function1 value$iv2 = CommonSeekbarKt::CommonSeekbar$lambda$0$0;
                    $this$cache$iv3.updateRememberedValue((Object)value$iv2);
                    object9 = value$iv2;
                } else {
                    object9 = it$iv3;
                }
                scopeUpdateScope = (Function1)object9;
                onScrubbingChanged = scopeUpdateScope;
            }
            if ((n & 0x100) != 0) {
                controlScale = 1.0f;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1660489287, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbar (CommonSeekbar.kt:70)");
            }
            $this$cache$iv3 = AnimeLanguage.Companion.fromCode(selectedLanguage);
            AnimeLanguage animeLanguage = $this$cache$iv3;
            if ($this$cache$iv3 == null) {
                animeLanguage = lang = AnimeLanguage.SUBTITULADO;
            }
            if ((it$iv2 = ($this$cache$iv2 = $composer).rememberedValue()) == Composer.Companion.getEmpty()) {
                MutableState value$iv3 = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv2.updateRememberedValue((Object)value$iv3);
                object8 = value$iv3;
            } else {
                object8 = it$iv2;
            }
            MutableState isDragging$delegate = mutableState = (MutableState)object8;
            Composer $this$cache$iv4 = $composer;
            Object it$iv4 = $this$cache$iv4.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                MutableFloatState value$iv4 = PrimitiveSnapshotStateKt.mutableFloatStateOf((float)0.0f);
                $this$cache$iv4.updateRememberedValue((Object)value$iv4);
                object7 = value$iv4;
            } else {
                object7 = it$iv4;
            }
            $this$cache$iv2 = (MutableFloatState)object7;
            MutableFloatState dragValue$delegate = $this$cache$iv2;
            Composer $this$cache$iv5 = $composer;
            Object it$iv5 = $this$cache$iv5.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                MutableState value$iv5 = SnapshotStateKt.mutableStateOf$default(null, null, (int)2, null);
                $this$cache$iv5.updateRememberedValue((Object)value$iv5);
                object6 = value$iv5;
            } else {
                object6 = it$iv5;
            }
            $this$cache$iv4 = (MutableState)object6;
            MutableState hoveredFraction$delegate = $this$cache$iv4;
            State seek$delegate = SnapshotStateKt.rememberUpdatedState(onSeekTo, (Composer)$composer, (int)(0xE & $dirty >> 12));
            State notifyScrubbing$delegate = SnapshotStateKt.rememberUpdatedState((Object)onScrubbingChanged, (Composer)$composer, (int)(0xE & $dirty >> 21));
            Unit unit2 = Unit.INSTANCE;
            it$iv4 = $composer;
            boolean invalid$iv = $composer.changed((Object)notifyScrubbing$delegate);
            Object it$iv6 = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv6 == Composer.Companion.getEmpty()) {
                Unit unit3 = unit2;
                Function1 function1 = arg_0 -> CommonSeekbarKt.CommonSeekbar$lambda$12$0(isDragging$delegate, notifyScrubbing$delegate, arg_0);
                unit2 = unit3;
                Function1 value$iv6 = function1;
                $this$cache$iv.updateRememberedValue((Object)value$iv6);
                object5 = value$iv6;
            } else {
                object5 = it$iv6;
            }
            it$iv2 = (Function1)object5;
            EffectsKt.DisposableEffect((Object)unit2, (Function1)it$iv2, (Composer)$composer, (int)6);
            float progressFraction = CommonSeekbarKt.CommonSeekbar$lambda$2((MutableState<Boolean>)isDragging$delegate) ? CommonSeekbarKt.CommonSeekbar$lambda$5(dragValue$delegate) : (durationMs > 0L ? RangesKt.coerceIn((float)((float)positionMs / (float)durationMs), (float)0.0f, (float)1.0f) : 0.0f);
            float bufferedFraction = durationMs > 0L ? RangesKt.coerceIn((float)((float)bufferedPositionMs / (float)durationMs), (float)0.0f, (float)1.0f) : 0.0f;
            float value$iv4 = Dimens.INSTANCE.seekbarTrackHeight-chRvn1I($composer, 6);
            float other$iv = controlScale;
            float baseTrackHeight = Dp.constructor-impl((float)(arg0$iv5 * other$iv + 0.0f));
            other$iv = Dimens.INSTANCE.seekbarThumbSize-chRvn1I($composer, 6);
            float other$iv2 = controlScale;
            float baseThumbSize = Dp.constructor-impl((float)(arg0$iv4 * other$iv2 + 0.0f));
            boolean active22 = durationMs > 0L && (CommonSeekbarKt.CommonSeekbar$lambda$8((MutableState<Float>)hoveredFraction$delegate) != null || CommonSeekbarKt.CommonSeekbar$lambda$2((MutableState<Boolean>)isDragging$delegate));
            float other$iv3 = active22 ? Dp.constructor-impl((float)2.0f) : Dp.constructor-impl((float)0.0f);
            State trackHeight$delegate = AnimateAsStateKt.animateDpAsState-AjpBEmI((float)Dp.constructor-impl((float)(arg0$iv3 + other$iv3 + 0.0f)), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), null, null, (Composer)$composer, (int)48, (int)12);
            other$iv3 = baseThumbSize;
            float other$iv4 = active22 ? Dp.constructor-impl((float)4.0f) : Dp.constructor-impl((float)0.0f);
            State thumbSize$delegate = AnimateAsStateKt.animateDpAsState-AjpBEmI((float)Dp.constructor-impl((float)(arg0$iv2 + other$iv4 + 0.0f)), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), null, null, (Composer)$composer, (int)48, (int)12);
            long accentColor = lang.getPrimaryColor-0d7_KjU();
            long bufferColor = Color.copy-wmQWz5c$default((long)accentColor, (float)0.35f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            long trackColor = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.2f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            Composer $this$cache$iv6 = $composer;
            Object it$iv7 = $this$cache$iv6.rememberedValue();
            if (it$iv7 == Composer.Companion.getEmpty()) {
                MutableFloatState value$iv7 = PrimitiveSnapshotStateKt.mutableFloatStateOf((float)0.0f);
                $this$cache$iv6.updateRememberedValue((Object)value$iv7);
                object4 = value$iv7;
            } else {
                object4 = it$iv7;
            }
            MutableFloatState barWidthPx$delegate = active22 = (MutableFloatState)object4;
            MutableFloatState active22 = modifier;
            Composer composer = $composer;
            int $changed$iv = 0xE & $dirty >> 15;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv4, (int)(0xE & $changed$iv >> 3 | 0x70 & $changed$iv >> 3));
            verticalArrangement$iv = measurePolicy$iv;
            void $composer$iv$iv = $composer$iv4;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv4);
            Object object10 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv = $composer$iv$iv;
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv4, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv5 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            baseThumbSize = Dp.constructor-impl((float)(baseThumbSize * 2.0f + 0.0f));
            float other$iv5 = Dp.constructor-impl((float)8.0f);
            Object object11 = SizeKt.height-3ABfNKs((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)(arg0$iv5 + other$iv5 + 0.0f)));
            Alignment $this$cache$iv22 = $composer5;
            Object it$iv8 = $this$cache$iv22.rememberedValue();
            if (it$iv8 == Composer.Companion.getEmpty()) {
                it$iv8 = object11;
                object11 = it$iv8;
                Function1 value$iv8 = arg_0 -> CommonSeekbarKt.CommonSeekbar$lambda$18$0$0(barWidthPx$delegate, arg_0);
                $this$cache$iv22.updateRememberedValue((Object)value$iv8);
                object3 = value$iv8;
            } else {
                object3 = it$iv8;
            }
            Function1 value$iv8 = (Function1)object3;
            Object object12 = OnGloballyPositionedModifierKt.onGloballyPositioned((Modifier)object11, (Function1)value$iv8);
            if (showPointerTime) {
                Object object13;
                $composer5.startReplaceGroup(-655912055);
                Modifier modifier3 = (Modifier)Modifier.Companion;
                Unit unit4 = Unit.INSTANCE;
                Modifier $this$cache$iv7 = $composer5;
                it$iv = $this$cache$iv7.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    unit = unit4;
                    object10 = modifier3;
                    it$iv8 = object12;
                    PointerInputEventHandler pointerInputEventHandler = new PointerInputEventHandler((MutableState<Float>)hoveredFraction$delegate){
                        private /* synthetic */ MutableState<Float> $hoveredFraction$delegate;
                        {
                            void var1_1;
                            this.$hoveredFraction$delegate = var1_1;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> $completion) {
                            void var2_2;
                            Object object = $this$invoke.awaitPointerEventScope((Function2)new Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object>(this.$hoveredFraction$delegate, null){
                                private int label;
                                private /* synthetic */ Object L$0;
                                private /* synthetic */ MutableState<Float> $hoveredFraction$delegate;
                                {
                                    void var2_2;
                                    void var1_1;
                                    this.$hoveredFraction$delegate = var1_1;
                                    super(2, (Continuation)var2_2);
                                }

                                /*
                                 * Unable to fully structure code
                                 */
                                public final Object invokeSuspend(Object $result) {
                                    var2_3 = (AwaitPointerEventScope)this.L$0;
                                    var5_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    switch (this.label) {
                                        case 0: {
                                            ResultKt.throwOnFailure((Object)$result);
lbl6:
                                            // 5 sources

                                            while (true) {
                                                this.L$0 = $this$awaitPointerEventScope;
                                                this.label = 1;
                                                v0 = AwaitPointerEventScope.awaitPointerEvent$default((AwaitPointerEventScope)$this$awaitPointerEventScope, null, (Continuation)((Continuation)this), (int)1, null);
                                                if (v0 == var5_4) {
                                                    return var5_4;
                                                }
                                                ** GOTO lbl16
                                                break;
                                            }
                                        }
                                        case 1: {
                                            ResultKt.throwOnFailure((Object)$result);
                                            v0 = $result;
lbl16:
                                            // 2 sources

                                            event = (PointerEvent)v0;
                                            var4_7 = event.getChanges();
                                            for (T element$iv : var4_7) {
                                                var9_10 = (PointerInputChange)element$iv;
                                                if (!PointerType.equals-impl0((int)var9_10.getType-T8wyACA(), (int)PointerType.Companion.getMouse-T8wyACA())) continue;
                                                v1 = element$iv;
                                                ** GOTO lbl24
                                            }
                                            v1 = null;
lbl24:
                                            // 2 sources

                                            pointer = v1;
                                            var4_6 = var1_1.getType-7fucELk();
                                            if (!PointerEventType.equals-impl0((int)var4_6, (int)PointerEventType.Companion.getExit-7fucELk())) ** GOTO lbl29
                                            CommonSeekbarKt.access$CommonSeekbar$lambda$9(this.$hoveredFraction$delegate, null);
                                            ** GOTO lbl6
lbl29:
                                            // 1 sources

                                            if (!PointerEventType.equals-impl0((int)var4_6, (int)PointerEventType.Companion.getEnter-7fucELk()) && !PointerEventType.equals-impl0((int)var4_6, (int)PointerEventType.Companion.getMove-7fucELk()) || pointer == null) ** GOTO lbl6
                                            var9_11 = var6_8 = $this$awaitPointerEventScope.getSize-YbymL2g();
                                            if ((int)(var6_8 >> 32) <= 0) ** GOTO lbl6
                                            var9_11 = var6_8 = var3_5.getPosition-F1C5BW0();
                                            var1_2 = (int)(var6_8 >> 32);
                                            var9_11 = var6_8 = $this$awaitPointerEventScope.getSize-YbymL2g();
                                            CommonSeekbarKt.access$CommonSeekbar$lambda$9(this.$hoveredFraction$delegate, Boxing.boxFloat((float)RangesKt.coerceIn((float)(Float.intBitsToFloat(var1_2) / (float)((int)(var6_8 >> 32))), (float)0.0f, (float)1.0f)));
                                            ** continue;
                                        }
                                    }
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }

                                /*
                                 * WARNING - void declaration
                                 */
                                public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                    void var1_1;
                                    CommonSeekbar.3.2.1 var2_2;
                                    var2_2 = new /* invalid duplicate definition of identical inner class */;
                                    v0.L$0 = var1_1;
                                    return (Continuation)var2_2;
                                }

                                /*
                                 * WARNING - void declaration
                                 */
                                private Object invoke(AwaitPointerEventScope p1, Continuation<? super Unit> p2) {
                                    void var2_2;
                                    void var1_1;
                                    return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                                }
                            }, (Continuation)var2_2);
                            if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                return object;
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    object12 = it$iv8;
                    modifier3 = object10;
                    unit4 = unit;
                    value$iv = pointerInputEventHandler;
                    $this$cache$iv7.updateRememberedValue((Object)value$iv);
                    object13 = value$iv;
                } else {
                    object13 = it$iv;
                }
                it$iv = (PointerInputEventHandler)object13;
                $this$cache$iv7 = SuspendingPointerInputFilterKt.pointerInput((Modifier)modifier3, (Object)unit4, (PointerInputEventHandler)it$iv);
                $composer5.endReplaceGroup();
                modifier2 = $this$cache$iv7;
            } else {
                $composer5.startReplaceGroup(-655884265);
                $composer5.endReplaceGroup();
                modifier2 = (Modifier)Modifier.Companion;
            }
            Object object14 = object12.then(modifier2);
            Long l = durationMs;
            it$iv = $composer5;
            boolean invalid$iv2 = ($dirty & 0x70) == 32 | $composer.changed((Object)seek$delegate);
            it$iv8 = $this$cache$iv22.rememberedValue();
            if (invalid$iv2 || it$iv8 == Composer.Companion.getEmpty()) {
                object10 = l;
                it$iv8 = object14;
                unit = new PointerInputEventHandler(durationMs, (State<? extends Function1<? super Long, Unit>>)seek$delegate){
                    private /* synthetic */ long $durationMs;
                    private /* synthetic */ State<Function1<Long, Unit>> $seek$delegate;
                    {
                        void var3_2;
                        void var1_1;
                        this.$durationMs = var1_1;
                        this.$seek$delegate = var3_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> $completion) {
                        void var2_2;
                        void var1_1;
                        if (this.$durationMs <= 0L) {
                            return Unit.INSTANCE;
                        }
                        Object object = TapGestureDetectorKt.detectTapGestures$default((PointerInputScope)$this$invoke, null, null, null, arg_0 -> CommonSeekbar.3.3.1.invoke$lambda$0((PointerInputScope)var1_1, this.$durationMs, this.$seek$delegate, arg_0), (Continuation)var2_2, (int)7, null);
                        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return object;
                        }
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, long $durationMs, State $seek$delegate, Offset offset) {
                        void var1_2;
                        void var0_1;
                        void var3_3;
                        long l;
                        long l2 = l = offset.unbox-impl();
                        int n = (int)(l >> 32);
                        l2 = l = $this_pointerInput.getSize-YbymL2g();
                        float fraction = RangesKt.coerceIn((float)(Float.intBitsToFloat(n) / (float)((int)(l >> 32))), (float)0.0f, (float)1.0f);
                        CommonSeekbarKt.access$CommonSeekbar$lambda$10((State)var3_3).invoke((Object)((long)(var0_1 * (float)var1_2)));
                        return Unit.INSTANCE;
                    }
                };
                object14 = it$iv8;
                l = object10;
                Unit value$iv9 = unit;
                $this$cache$iv22.updateRememberedValue((Object)value$iv9);
                object2 = value$iv9;
            } else {
                object2 = it$iv8;
            }
            PointerInputEventHandler value$iv9 = (PointerInputEventHandler)object2;
            Object object15 = SuspendingPointerInputFilterKt.pointerInput((Modifier)object14, (Object)l, (PointerInputEventHandler)value$iv9);
            Long l2 = durationMs;
            $this$cache$iv22 = $composer5;
            invalid$iv = ($dirty & 0x70) == 32 | $composer.changed((Object)notifyScrubbing$delegate) | $composer.changed((Object)seek$delegate);
            it$iv8 = $this$cache$iv22.rememberedValue();
            if (invalid$iv || it$iv8 == Composer.Companion.getEmpty()) {
                object10 = l2;
                it$iv8 = object15;
                unit = new PointerInputEventHandler(durationMs, (MutableState<Boolean>)isDragging$delegate, dragValue$delegate, (State<? extends Function1<? super Boolean, Unit>>)notifyScrubbing$delegate, (State<? extends Function1<? super Long, Unit>>)seek$delegate){
                    private /* synthetic */ long $durationMs;
                    private /* synthetic */ MutableState<Boolean> $isDragging$delegate;
                    private /* synthetic */ MutableFloatState $dragValue$delegate;
                    private /* synthetic */ State<Function1<Boolean, Unit>> $notifyScrubbing$delegate;
                    private /* synthetic */ State<Function1<Long, Unit>> $seek$delegate;
                    {
                        void var3_2;
                        void var1_1;
                        this.$durationMs = var1_1;
                        this.$isDragging$delegate = var3_2;
                        this.$dragValue$delegate = $dragValue$delegate;
                        this.$notifyScrubbing$delegate = $notifyScrubbing$delegate;
                        this.$seek$delegate = $seek$delegate;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> $completion) {
                        void var2_2;
                        void var1_1;
                        if (this.$durationMs <= 0L) {
                            return Unit.INSTANCE;
                        }
                        PointerInputScope pointerInputScope = $this$invoke;
                        Object object = DragGestureDetectorKt.detectHorizontalDragGestures((PointerInputScope)pointerInputScope, arg_0 -> CommonSeekbar.3.4.1.invoke$lambda$0(pointerInputScope, this.$isDragging$delegate, this.$dragValue$delegate, this.$notifyScrubbing$delegate, arg_0), () -> CommonSeekbar.3.4.1.invoke$lambda$1(this.$durationMs, this.$isDragging$delegate, this.$seek$delegate, this.$dragValue$delegate, this.$notifyScrubbing$delegate), () -> CommonSeekbar.3.4.1.invoke$lambda$2(this.$isDragging$delegate, this.$notifyScrubbing$delegate), (arg_0, arg_1) -> CommonSeekbar.3.4.1.invoke$lambda$3((PointerInputScope)var1_1, this.$dragValue$delegate, arg_0, arg_1), (Continuation)var2_2);
                        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return object;
                        }
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, MutableState $isDragging$delegate, MutableFloatState $dragValue$delegate, State $notifyScrubbing$delegate, Offset offset) {
                        void var3_4;
                        void var2_3;
                        PointerInputScope pointerInputScope;
                        long l;
                        CommonSeekbarKt.access$CommonSeekbar$lambda$3($isDragging$delegate, true);
                        long l2 = l = offset.unbox-impl();
                        int n = (int)(l >> 32);
                        l2 = l = pointerInputScope.getSize-YbymL2g();
                        CommonSeekbarKt.access$CommonSeekbar$lambda$6((MutableFloatState)var2_3, RangesKt.coerceIn((float)(Float.intBitsToFloat(n) / (float)((int)(l >> 32))), (float)0.0f, (float)1.0f));
                        CommonSeekbarKt.access$CommonSeekbar$lambda$11((State)var3_4).invoke((Object)Boolean.TRUE);
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private static final Unit invoke$lambda$1(long $durationMs, MutableState $isDragging$delegate, State $seek$delegate, MutableFloatState $dragValue$delegate, State $notifyScrubbing$delegate) {
                        long l;
                        void var3_2;
                        CommonSeekbarKt.access$CommonSeekbar$lambda$3($isDragging$delegate, false);
                        CommonSeekbarKt.access$CommonSeekbar$lambda$10((State)var3_2).invoke((Object)((long)(CommonSeekbarKt.access$CommonSeekbar$lambda$5($dragValue$delegate) * (float)l)));
                        CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke((Object)Boolean.FALSE);
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private static final Unit invoke$lambda$2(MutableState $isDragging$delegate, State $notifyScrubbing$delegate) {
                        void var1_1;
                        CommonSeekbarKt.access$CommonSeekbar$lambda$3($isDragging$delegate, false);
                        CommonSeekbarKt.access$CommonSeekbar$lambda$11((State)var1_1).invoke((Object)Boolean.FALSE);
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private static final Unit invoke$lambda$3(PointerInputScope $this_pointerInput, MutableFloatState $dragValue$delegate, PointerInputChange change, float f) {
                        void var1_1;
                        PointerInputScope pointerInputScope;
                        void var2_3;
                        long l;
                        Intrinsics.checkNotNullParameter((Object)change, (String)"change");
                        long l2 = l = var2_3.getPosition-F1C5BW0();
                        int n = (int)(l >> 32);
                        l2 = l = pointerInputScope.getSize-YbymL2g();
                        CommonSeekbarKt.access$CommonSeekbar$lambda$6((MutableFloatState)var1_1, RangesKt.coerceIn((float)(Float.intBitsToFloat(n) / (float)((int)(l >> 32))), (float)0.0f, (float)1.0f));
                        return Unit.INSTANCE;
                    }
                };
                object15 = it$iv8;
                l2 = object10;
                Unit value$iv10 = unit;
                $this$cache$iv22.updateRememberedValue((Object)value$iv10);
                object = value$iv10;
            } else {
                object = it$iv8;
            }
            PointerInputEventHandler value$iv10 = (PointerInputEventHandler)object;
            value$iv10 = SuspendingPointerInputFilterKt.pointerInput((Modifier)object15, (Object)l2, (PointerInputEventHandler)value$iv10);
            $this$cache$iv22 = Alignment.Companion.getCenter();
            Arrangement.Horizontal $composer$iv6 = $composer5;
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
            value$iv = measurePolicy$iv2;
            void $composer$iv$iv2 = $composer$iv6;
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv3);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv2, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            void var80_75 = $composer$iv3 = $composer$iv$iv$iv2;
            BoxScope $this$CommonSeekbar_u24lambda_u2418_u244 = (BoxScope)BoxScopeInstance.INSTANCE;
            Float previewFraction = CommonSeekbarKt.CommonSeekbar$lambda$2((MutableState<Boolean>)isDragging$delegate) ? Float.valueOf(CommonSeekbarKt.CommonSeekbar$lambda$5(dragValue$delegate)) : CommonSeekbarKt.CommonSeekbar$lambda$8((MutableState<Float>)hoveredFraction$delegate);
            if (previewFraction != null && durationMs > 0L) {
                $composer4.startReplaceGroup(-1281055138);
                CommonSeekbarKt.SeekTargetTime($this$CommonSeekbar_u24lambda_u2418_u244, (long)(previewFraction.floatValue() * (float)durationMs), durationMs, CommonSeekbarKt.CommonSeekbar$lambda$16(barWidthPx$delegate), null, (Composer)$composer4, 6 | 0x380 & $dirty << 3, 8);
                $composer4.endReplaceGroup();
            } else {
                $composer4.startReplaceGroup(-1280948467);
                $composer4.endReplaceGroup();
            }
            float arg0$iv222 = CommonSeekbarKt.CommonSeekbar$lambda$13((State<Dp>)trackHeight$delegate);
            Modifier arg0$iv222 = BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.height-3ABfNKs((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)CommonSeekbarKt.CommonSeekbar$lambda$13((State<Dp>)trackHeight$delegate)), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)(arg0$iv222 / 2.0f + 0.0f))))), (long)trackColor, null, (int)2, null);
            void $composer$iv7 = $composer4;
            Alignment contentAlignment$iv2 = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv2, (boolean)false);
            void var90_84 = modifier$iv2;
            MeasurePolicy measurePolicy = measurePolicy$iv3;
            void $composer$iv$iv3 = $composer$iv7;
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
            CompositionLocalMap localMap$iv$iv3 = $composer$iv$iv3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv2);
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)localMap$iv$iv3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)compositeKeyHash$iv$iv3, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)materialized$iv$iv3, (Function2)ComposeUiNode.Companion.getSetModifier());
            void var100_95 = $composer$iv2 = $composer$iv$iv$iv3;
            BoxScope cfr_ignored_1 = (BoxScope)BoxScopeInstance.INSTANCE;
            if (bufferedFraction > 0.0f) {
                $composer3.startReplaceGroup(7600922);
                BoxKt.Box((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.fillMaxHeight$default((Modifier)SizeKt.fillMaxWidth((Modifier)((Modifier)Modifier.Companion), (float)bufferedFraction), (float)0.0f, (int)1, null), (long)bufferColor, null, (int)2, null), (Composer)$composer3, (int)0);
                $composer3.endReplaceGroup();
            } else {
                $composer3.startReplaceGroup(0x77ECE7);
                $composer3.endReplaceGroup();
            }
            if (progressFraction > 0.0f) {
                $composer3.startReplaceGroup(7939194);
                BoxKt.Box((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.fillMaxHeight$default((Modifier)SizeKt.fillMaxWidth((Modifier)((Modifier)Modifier.Companion), (float)progressFraction), (float)0.0f, (int)1, null), (long)accentColor, null, (int)2, null), (Composer)$composer3, (int)0);
                $composer3.endReplaceGroup();
            } else {
                $composer3.startReplaceGroup(8197703);
                $composer3.endReplaceGroup();
            }
            $composer$iv$iv$iv3.endNode();
            if (progressFraction > 0.0f || CommonSeekbarKt.CommonSeekbar$lambda$2((MutableState<Boolean>)isDragging$delegate)) {
                void arg0$iv6;
                void $this$CommonSeekbar_u24lambda_u2418_u244_u241;
                void this_$iv;
                $composer4.startReplaceGroup(-1279874937);
                modifier$iv2 = (CompositionLocal)CompositionLocalsKt.getLocalDensity();
                Density $composer$iv8 = $composer4;
                Object object16 = $composer$iv8.consume((CompositionLocal)this_$iv);
                $composer$iv8 = (Density)object16;
                Modifier modifier4 = $this$CommonSeekbar_u24lambda_u2418_u244.align((Modifier)Modifier.Companion, Alignment.Companion.getCenterStart());
                float $i$f$getCurrent = $this$CommonSeekbar_u24lambda_u2418_u244_u241.toDp-u2uoSUM(CommonSeekbarKt.CommonSeekbar$lambda$16(barWidthPx$delegate) * progressFraction);
                float arg0$iv7 = CommonSeekbarKt.CommonSeekbar$lambda$14((State<Dp>)thumbSize$delegate);
                float other$iv6 = Dp.constructor-impl((float)(arg0$iv7 / 2.0f + 0.0f));
                float centered = Dp.constructor-impl((float)(arg0$iv6 - other$iv6 + 0.0f));
                float $this$dp$iv = $this$CommonSeekbar_u24lambda_u2418_u244_u241.toDp-u2uoSUM(CommonSeekbarKt.CommonSeekbar$lambda$16(barWidthPx$delegate));
                float other$iv7 = CommonSeekbarKt.CommonSeekbar$lambda$14((State<Dp>)thumbSize$delegate);
                BoxKt.Box((Modifier)BackgroundKt.background-bw27NRU((Modifier)SizeKt.size-3ABfNKs((Modifier)OffsetKt.offset-VpY3zN4$default((Modifier)modifier4, (float)Dp.box-impl((float)((Dp)RangesKt.coerceIn((Comparable)Dp.box-impl((float)centered), (Comparable)Dp.box-impl((float)Dp.constructor-impl((float)0.0f)), (Comparable)RangesKt.coerceAtLeast((Comparable)Dp.box-impl((float)Dp.constructor-impl((float)(arg0$iv7 - other$iv7 + 0.0f))), (Comparable)Dp.box-impl((float)Dp.constructor-impl((float)0.0f))))).unbox-impl()).unbox-impl(), (float)0.0f, (int)2, null), (float)CommonSeekbarKt.CommonSeekbar$lambda$14((State<Dp>)thumbSize$delegate)), (long)accentColor, (Shape)((Shape)RoundedCornerShapeKt.getCircleShape())), (Composer)$composer4, (int)0);
                $composer4.endReplaceGroup();
            } else {
                $composer4.startReplaceGroup(-1279284883);
                $composer4.endReplaceGroup();
            }
            $composer$iv$iv$iv2.endNode();
            long l3 = Dimens.INSTANCE.playerTimeSize-5XXgJZs((Composer)$composer5, 6);
            float other$iv8 = controlScale;
            TextUnitKt.checkArithmetic--R2X_6o((long)arg0$iv);
            long timeSize = TextUnitKt.pack((long)TextUnit.getRawType-impl((long)arg0$iv), (float)(TextUnit.getValue-impl((long)arg0$iv) * other$iv8));
            modifier$iv$iv3 = PaddingKt.padding-VpY3zN4$default((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)4.0f), (float)0.0f, (int)2, null);
            $composer$iv6 = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceBetween();
            void $composer$iv9 = $composer5;
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv9, (int)6);
            $composer$iv$iv2 = modifier$iv;
            MeasurePolicy measurePolicy2 = measurePolicy$iv4;
            void $composer$iv$iv4 = $composer$iv9;
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv4, (int)0));
            CompositionLocalMap localMap$iv$iv4 = $composer$iv$iv4.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv4, (Modifier)modifier$iv$iv);
            Function0 function03 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv4 = $composer$iv$iv4;
            if (!($composer$iv$iv$iv4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv4.startReusableNode();
            if ($composer$iv$iv$iv4.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv4.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv4.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl((Composer)$composer$iv$iv$iv4);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)localMap$iv$iv4, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)compositeKeyHash$iv$iv4, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)materialized$iv$iv4, (Function2)ComposeUiNode.Companion.getSetModifier());
            void var82_108 = $composer$iv = $composer$iv$iv$iv4;
            RowScope cfr_ignored_2 = (RowScope)RowScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk((String)CommonSeekbarKt.formatDuration(positionMs), null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)timeSize, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)384, (int)0, (int)262122);
            TextKt.Text-Nvy7gAk((String)CommonSeekbarKt.formatDuration(durationMs), null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.7f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)timeSize, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)384, (int)0, (int)262122);
            $composer$iv$iv$iv4.endNode();
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        if ((scopeUpdateScope = $composer.endRestartGroup()) != null) {
            void var2_1;
            long l;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> CommonSeekbarKt.CommonSeekbar$lambda$19(l, (long)var2_1, bufferedPositionMs, selectedLanguage, onSeekTo, modifier, showPointerTime, onScrubbingChanged, controlScale, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1967127727, startOffset=9661, endOffset=10635)
    private static void SeekTargetTime(BoxScope $this$SeekTargetTime, long targetMs, long durationMs, float barWidthPx, String label, Composer $composer, int $changed, int n) {
        Intrinsics.checkNotNullParameter((Object)$this$SeekTargetTime, (String)"<this>");
        $composer = $composer.startRestartGroup(-1967127727);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)$this$SeekTargetTime) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(targetMs) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changed(durationMs) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changed(barWidthPx) ? 2048 : 1024;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= (n & 8) == 0 && $composer.changed((Object)label) ? 16384 : 8192;
        }
        if ($composer.shouldExecute(($dirty & 0x2493) != 9362, $dirty & 1)) {
            Object object;
            Object object2;
            MutableState mutableState;
            Object object3;
            $composer.startDefaults();
            if (($changed & 1) == 0 || $composer.getDefaultsInvalid()) {
                if ((n & 8) != 0) {
                    label = CommonSeekbarKt.formatDuration(targetMs);
                    $dirty &= 0xFFFF1FFF;
                }
            } else {
                $composer.skipToGroupEnd();
                if ((n & 8) != 0) {
                    $dirty &= 0xFFFF1FFF;
                }
            }
            $composer.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1967127727, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.SeekTargetTime (CommonSeekbar.kt:234)");
            }
            if (durationMs <= 0L || barWidthPx <= 0.0f) {
                ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
                if (scopeUpdateScope != null) {
                    scopeUpdateScope.updateScope((arg_0, arg_1) -> CommonSeekbarKt.SeekTargetTime$lambda$0($this$SeekTargetTime, targetMs, durationMs, barWidthPx, label, $changed, n, arg_0, arg_1));
                    return;
                }
                return;
            }
            float fraction = (float)RangesKt.coerceIn((long)targetMs, (long)0L, (long)durationMs) / (float)durationMs;
            Composer $this$cache$iv = $composer;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                MutableState value$iv = SnapshotStateKt.mutableStateOf$default((Object)IntSize.box-impl((long)IntSize.Companion.getZero-YbymL2g()), null, (int)2, null);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object3 = value$iv;
            } else {
                object3 = it$iv;
            }
            MutableState labelSize$delegate = mutableState = (MutableState)object3;
            long l = Color.Companion.getWhite-0d7_KjU();
            long l2 = TextUnitKt.getSp((int)12);
            Modifier modifier = $this$SeekTargetTime.align((Modifier)Modifier.Companion, Alignment.Companion.getTopStart());
            Composer $this$cache$iv2 = $composer;
            Object it$iv2 = $this$cache$iv2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Modifier modifier2;
                modifier = modifier2 = modifier;
                Function1 value$iv = arg_0 -> CommonSeekbarKt.SeekTargetTime$lambda$4$0(labelSize$delegate, arg_0);
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv2;
            }
            $this$cache$iv2 = (Function1)object2;
            Modifier modifier3 = OnRemeasuredModifierKt.onSizeChanged((Modifier)modifier, (Function1)$this$cache$iv2);
            $this$cache$iv2 = $composer;
            boolean invalid$iv = ($dirty & 0x1C00) == 2048 | $composer.changed(fraction);
            it$iv2 = $this$cache$iv2.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                modifier3 = invalid$iv = modifier3;
                Function1 value$iv = arg_0 -> CommonSeekbarKt.SeekTargetTime$lambda$5$0(barWidthPx, fraction, labelSize$delegate, arg_0);
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv2;
            }
            Function1 function1 = (Function1)object;
            Modifier modifier4 = PaddingKt.padding-VpY3zN4((Modifier)BackgroundKt.background-bw27NRU((Modifier)OffsetKt.offset((Modifier)modifier3, (Function1)function1), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.86f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)5.0f)))), (float)Dp.constructor-impl((float)7.0f), (float)Dp.constructor-impl((float)3.0f));
            TextKt.Text-Nvy7gAk((String)label, (Modifier)modifier4, (long)l, null, (long)l2, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)(0x6180 | 0xE & $dirty >> 12), (int)0, (int)262120);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_2;
            void var1_1;
            BoxScope boxScope;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> CommonSeekbarKt.SeekTargetTime$lambda$6(boxScope, (long)var1_1, (long)var3_2, barWidthPx, label, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static String formatDuration(long ms) {
        void var0_1;
        void var2_2;
        if (ms <= 0L) {
            return "0:00";
        }
        long totalSeconds = ms / 1000L;
        long hours = totalSeconds / 3600L;
        long minutes = totalSeconds % 3600L / 60L;
        void var8_5 = var2_2 % 60L;
        String sec = StringsKt.padStart((String)String.valueOf((long)var8_5), (int)2, (char)'0');
        String min = StringsKt.padStart((String)String.valueOf(minutes), (int)2, (char)'0');
        if (hours > 0L) {
            void var1_6;
            return hours + ":" + (String)var1_6 + ":" + sec;
        }
        return minutes + ":" + (String)var0_1;
    }

    private static final boolean CommonSeekbar$lambda$2(MutableState<Boolean> $isDragging$delegate) {
        State state2 = (State)$isDragging$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void CommonSeekbar$lambda$3(MutableState<Boolean> $isDragging$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final float CommonSeekbar$lambda$5(MutableFloatState $dragValue$delegate) {
        MutableFloatState mutableFloatState = (FloatState)$dragValue$delegate;
        return mutableFloatState.getFloatValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void CommonSeekbar$lambda$6(MutableFloatState $dragValue$delegate, float f) {
        void var1_1;
        MutableFloatState mutableFloatState;
        mutableFloatState.setFloatValue((float)var1_1);
    }

    private static final Float CommonSeekbar$lambda$8(MutableState<Float> $hoveredFraction$delegate) {
        State state2 = (State)$hoveredFraction$delegate;
        return (Float)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void CommonSeekbar$lambda$9(MutableState<Float> $hoveredFraction$delegate, Float f) {
        void var1_1;
        MutableState<Float> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final Function1<Long, Unit> CommonSeekbar$lambda$10(State<? extends Function1<? super Long, Unit>> $seek$delegate) {
        State<? extends Function1<? super Long, Unit>> state2 = $seek$delegate;
        return (Function1)state2.getValue();
    }

    private static final Function1<Boolean, Unit> CommonSeekbar$lambda$11(State<? extends Function1<? super Boolean, Unit>> $notifyScrubbing$delegate) {
        State<? extends Function1<? super Boolean, Unit>> state2 = $notifyScrubbing$delegate;
        return (Function1)state2.getValue();
    }

    private static final float CommonSeekbar$lambda$13(State<Dp> $trackHeight$delegate) {
        State<Dp> state2 = $trackHeight$delegate;
        return ((Dp)state2.getValue()).unbox-impl();
    }

    private static final float CommonSeekbar$lambda$14(State<Dp> $thumbSize$delegate) {
        State<Dp> state2 = $thumbSize$delegate;
        return ((Dp)state2.getValue()).unbox-impl();
    }

    private static final float CommonSeekbar$lambda$16(MutableFloatState $barWidthPx$delegate) {
        MutableFloatState mutableFloatState = (FloatState)$barWidthPx$delegate;
        return mutableFloatState.getFloatValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void CommonSeekbar$lambda$17(MutableFloatState $barWidthPx$delegate, float f) {
        void var1_1;
        MutableFloatState mutableFloatState;
        mutableFloatState.setFloatValue((float)var1_1);
    }

    private static final long SeekTargetTime$lambda$2(MutableState<IntSize> $labelSize$delegate) {
        State state2 = (State)$labelSize$delegate;
        return ((IntSize)state2.getValue()).unbox-impl();
    }

    /*
     * WARNING - void declaration
     */
    private static final void SeekTargetTime$lambda$3(MutableState<IntSize> $labelSize$delegate, long l) {
        void var1_2;
        MutableState<IntSize> mutableState;
        IntSize value$iv = IntSize.box-impl((long)l);
        mutableState.setValue((Object)var1_2);
    }

    private static final Unit CommonSeekbar$lambda$0$0(boolean it) {
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final DisposableEffectResult CommonSeekbar$lambda$12$0(MutableState $isDragging$delegate, State $notifyScrubbing$delegate, DisposableEffectScope $this$DisposableEffect) {
        void var1_1;
        MutableState mutableState;
        Intrinsics.checkNotNullParameter((Object)$this$DisposableEffect, (String)"$this$DisposableEffect");
        return new DisposableEffectResult(mutableState, (State)var1_1){
            private /* synthetic */ MutableState $isDragging$delegate$inlined;
            private /* synthetic */ State $notifyScrubbing$delegate$inlined;
            {
                this.$isDragging$delegate$inlined = mutableState;
                this.$notifyScrubbing$delegate$inlined = state2;
            }

            public final void dispose() {
                if (CommonSeekbarKt.access$CommonSeekbar$lambda$2(this.$isDragging$delegate$inlined)) {
                    CommonSeekbarKt.access$CommonSeekbar$lambda$11(this.$notifyScrubbing$delegate$inlined).invoke((Object)Boolean.FALSE);
                }
            }
        };
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit CommonSeekbar$lambda$18$0$0(MutableFloatState $barWidthPx$delegate, LayoutCoordinates coordinates) {
        MutableFloatState mutableFloatState;
        void var1_1;
        long l;
        Intrinsics.checkNotNullParameter((Object)coordinates, (String)"coordinates");
        long l2 = l = var1_1.getSize-YbymL2g();
        float f = (int)(l >> 32);
        mutableFloatState.setFloatValue(f);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit CommonSeekbar$lambda$19(long $positionMs, long $durationMs, long $bufferedPositionMs, String $selectedLanguage, Function1 $onSeekTo, Modifier $modifier, boolean $showPointerTime, Function1 $onScrubbingChanged, float $controlScale, int $$changed, int $$default, Composer $composer, int $force) {
        void var2_1;
        CommonSeekbarKt.CommonSeekbar($positionMs, (long)var2_1, $bufferedPositionMs, $selectedLanguage, (Function1<? super Long, Unit>)$onSeekTo, $modifier, $showPointerTime, (Function1<? super Boolean, Unit>)$onScrubbingChanged, $controlScale, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SeekTargetTime$lambda$0(BoxScope $this_SeekTargetTime, long $targetMs, long $durationMs, float $barWidthPx, String $label, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_2;
        void var1_1;
        CommonSeekbarKt.SeekTargetTime($this_SeekTargetTime, (long)var1_1, (long)var3_2, $barWidthPx, $label, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit SeekTargetTime$lambda$4$0(MutableState $labelSize$delegate, IntSize it) {
        IntSize intSize;
        long l = intSize.unbox-impl();
        MutableState mutableState = $labelSize$delegate;
        intSize = IntSize.box-impl((long)l);
        mutableState.setValue((Object)intSize);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final IntOffset SeekTargetTime$lambda$5$0(float $barWidthPx, float $fraction, MutableState $labelSize$delegate, Density $this$offset) {
        void val1$iv$iv;
        void x$iv;
        void var3_3;
        void var2_2;
        long l;
        void var1_1;
        float f;
        int n;
        long l2;
        long l3;
        Intrinsics.checkNotNullParameter((Object)$this$offset, (String)"$this$offset");
        long l4 = l3 = CommonSeekbarKt.SeekTargetTime$lambda$2((MutableState<IntSize>)$labelSize$delegate);
        int maxX = RangesKt.coerceAtLeast((int)(MathKt.roundToInt((float)$barWidthPx) - (int)(l3 >> 32)), (int)0);
        long l5 = l2 = CommonSeekbarKt.SeekTargetTime$lambda$2((MutableState<IntSize>)$labelSize$delegate);
        int n2 = n = RangesKt.coerceIn((int)MathKt.roundToInt((float)(f * var1_1 - (float)((int)(l2 >> 32)) / 2.0f)), (int)0, (int)maxX);
        long l6 = l = CommonSeekbarKt.SeekTargetTime$lambda$2((MutableState<IntSize>)var2_2);
        int y$iv = -((int)l) - var3_3.roundToPx-0680j_4(Dp.constructor-impl((float)4.0f));
        void var9_11 = x$iv;
        int val2$iv$iv = y$iv;
        return IntOffset.box-impl((long)IntOffset.constructor-impl((long)((long)val1$iv$iv << 32 | (long)val2$iv$iv & 0xFFFFFFFFL)));
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SeekTargetTime$lambda$6(BoxScope $this_SeekTargetTime, long $targetMs, long $durationMs, float $barWidthPx, String $label, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_2;
        void var1_1;
        CommonSeekbarKt.SeekTargetTime($this_SeekTargetTime, (long)var1_1, (long)var3_2, $barWidthPx, $label, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$CommonSeekbar$lambda$9(MutableState $hoveredFraction$delegate, Float f) {
        void var1_1;
        MutableState mutableState = $hoveredFraction$delegate;
        mutableState.setValue((Object)var1_1);
    }

    public static final /* synthetic */ Function1 access$CommonSeekbar$lambda$10(State $seek$delegate) {
        State state2 = $seek$delegate;
        State state3 = state2;
        state3 = state2;
        return (Function1)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$CommonSeekbar$lambda$3(MutableState $isDragging$delegate, boolean bl) {
        void var1_1;
        MutableState mutableState = $isDragging$delegate;
        Boolean bl2 = (boolean)var1_1;
        mutableState.setValue((Object)bl2);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$CommonSeekbar$lambda$6(MutableFloatState $dragValue$delegate, float f) {
        void var1_1;
        MutableFloatState mutableFloatState = $dragValue$delegate;
        mutableFloatState.setFloatValue((float)var1_1);
    }

    public static final /* synthetic */ Function1 access$CommonSeekbar$lambda$11(State $notifyScrubbing$delegate) {
        State state2 = $notifyScrubbing$delegate;
        State state3 = state2;
        state3 = state2;
        return (Function1)state2.getValue();
    }

    public static final /* synthetic */ float access$CommonSeekbar$lambda$5(MutableFloatState $dragValue$delegate) {
        return CommonSeekbarKt.CommonSeekbar$lambda$5($dragValue$delegate);
    }

    public static final /* synthetic */ boolean access$CommonSeekbar$lambda$2(MutableState $isDragging$delegate) {
        return CommonSeekbarKt.CommonSeekbar$lambda$2((MutableState<Boolean>)$isDragging$delegate);
    }
}

