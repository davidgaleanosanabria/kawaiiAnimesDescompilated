/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.AnimatedVisibilityKt
 *  androidx.compose.animation.AnimatedVisibilityScope
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.BorderKt
 *  androidx.compose.foundation.gestures.TapGestureDetectorKt
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.shape.RoundedCornerShape
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.EffectsKt
 *  androidx.compose.runtime.IntState
 *  androidx.compose.runtime.MutableIntState
 *  androidx.compose.runtime.MutableState
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.SnapshotIntStateKt
 *  androidx.compose.runtime.SnapshotStateKt
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.focus.FocusRequester
 *  androidx.compose.ui.geometry.Offset
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.input.key.Key
 *  androidx.compose.ui.input.key.KeyEvent
 *  androidx.compose.ui.input.key.KeyEventType
 *  androidx.compose.ui.input.key.KeyEvent_desktopKt
 *  androidx.compose.ui.input.key.KeyInputModifierKt
 *  androidx.compose.ui.input.pointer.PointerInputEventHandler
 *  androidx.compose.ui.input.pointer.PointerInputScope
 *  androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.AnnotatedString
 *  androidx.compose.ui.text.AnnotatedString$Builder
 *  androidx.compose.ui.text.SpanStyle
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Intrinsics$Kotlin
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.reflect.KFunction
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.CoroutineScope
 */
package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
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
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.ui.auth.DesktopEmailFieldKt;
import com.darkdeveloper.kawaiianimes.ui.auth.EmailSuggestions;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopTextFieldKt;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000P\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0006\u001a\u009b\u0001\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00132\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\tH\u0001b\u0002\b\u0016b\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u00a2\u0006\u0002\u0010\u0015\u001aQ\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u001c2\u0006\u0010\u001d\u001a\u00020\u00012\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\tH\u0003b\u0002\b\u0016b\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u00a2\u0006\u0002\u0010\u001f\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006 \u00b2\u0006\n\u0010!\u001a\u00020\u000fX\u008a\u008e\u0002\u00b2\u0006\n\u0010\"\u001a\u00020\u000fX\u008a\u008e\u0002\u00b2\u0006\n\u0010\u001d\u001a\u00020\u0001X\u008a\u008e\u0002"}, d2={"NONE", "", "ListShape", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "DesktopEmailField", "", "value", "", "onValueChange", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "label", "error", "enabled", "", "focusRequester", "Landroidx/compose/ui/focus/FocusRequester;", "onSubmit", "Lkotlin/Function0;", "onFocusChange", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;ZLandroidx/compose/ui/focus/FocusRequester;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "SuggestionList", "suggestions", "", "picked", "onAccept", "(Ljava/lang/String;Ljava/util/List;ILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "focused", "dismissed"})
@SourceDebugExtension(value={"SMAP\nDesktopEmailField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopEmailField.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/DesktopEmailFieldKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 8 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 10 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,155:1\n1047#2,6:156\n1047#2,6:162\n1047#2,6:168\n1047#2,6:174\n1047#2,6:180\n1047#2,6:186\n1047#2,6:224\n1047#2,6:283\n1047#2,6:305\n142#3:192\n142#3:234\n142#3:235\n142#3:289\n142#3:311\n87#4:193\n85#4,8:194\n94#4:233\n87#4:236\n84#4,9:237\n94#4:294\n81#5,6:202\n88#5,6:217\n96#5:232\n81#5,6:246\n88#5,6:261\n96#5:293\n402#6,9:208\n411#6:223\n412#6,2:230\n402#6,9:252\n411#6:267\n412#6,2:291\n2208#7,2:268\n2210#7:290\n1706#8:270\n1524#8,6:271\n1524#8,6:277\n85#9:295\n117#9,2:296\n85#9:298\n117#9,2:299\n78#10:301\n111#10,2:302\n1#11:304\n*S KotlinDebug\n*F\n+ 1 DesktopEmailField.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/DesktopEmailFieldKt\n*L\n54#1:156,6\n55#1:162,6\n56#1:168,6\n57#1:174,6\n58#1:180,6\n73#1:186,6\n115#1:224,6\n149#1:283,6\n121#1:305,6\n105#1:192\n134#1:234\n135#1:235\n150#1:289\n40#1:311\n70#1:193\n70#1:194,8\n70#1:233\n129#1:236\n129#1:237,9\n129#1:294\n70#1:202,6\n70#1:217,6\n70#1:232\n129#1:246,6\n129#1:261,6\n129#1:293\n70#1:208,9\n70#1:223\n70#1:230,2\n129#1:252,9\n129#1:267\n129#1:291,2\n137#1:268,2\n137#1:290\n140#1:270\n141#1:271,6\n142#1:277,6\n54#1:295\n54#1:296,2\n55#1:298\n55#1:299,2\n56#1:301\n56#1:302,2\n*E\n"})
public final class DesktopEmailFieldKt {
    private static final int NONE = -1;
    private static final RoundedCornerShape ListShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)14.0f));

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-548856832, startOffset=1791, endOffset=4570)
    public static final void DesktopEmailField(String value, Function1<? super String, Unit> onValueChange, Modifier modifier, String label, String error, boolean enabled, FocusRequester focusRequester, Function0<Unit> onSubmit, Function1<? super Boolean, Unit> onFocusChange, Composer $composer, int $changed, int n) {
        int $dirty;
        block79: {
            int n2;
            int n3;
            block78: {
                block77: {
                    block76: {
                        int n4;
                        int n5;
                        block75: {
                            block74: {
                                block73: {
                                    int n6;
                                    int n7;
                                    block72: {
                                        block71: {
                                            block70: {
                                                int n8;
                                                int n9;
                                                block69: {
                                                    block68: {
                                                        block67: {
                                                            int n10;
                                                            int n11;
                                                            block66: {
                                                                block65: {
                                                                    block64: {
                                                                        int n12;
                                                                        int n13;
                                                                        block63: {
                                                                            block62: {
                                                                                block61: {
                                                                                    int n14;
                                                                                    int n15;
                                                                                    block60: {
                                                                                        block59: {
                                                                                            Intrinsics.checkNotNullParameter((Object)value, (String)"value");
                                                                                            Intrinsics.checkNotNullParameter(onValueChange, (String)"onValueChange");
                                                                                            $composer = $composer.startRestartGroup(-548856832);
                                                                                            $dirty = $changed;
                                                                                            if (($changed & 6) == 0) {
                                                                                                $dirty |= $composer.changed((Object)value) ? 4 : 2;
                                                                                            }
                                                                                            if (($changed & 0x30) == 0) {
                                                                                                $dirty |= $composer.changedInstance(onValueChange) ? 32 : 16;
                                                                                            }
                                                                                            if ((n & 4) == 0) break block59;
                                                                                            int n14 = $dirty;
                                                                                            n14 = 384;
                                                                                            break block60;
                                                                                        }
                                                                                        if (($changed & 0x180) != 0) break block61;
                                                                                        int n14 = $dirty;
                                                                                        n14 = $composer.changed((Object)modifier) ? 256 : 128;
                                                                                    }
                                                                                    $dirty = n15 | n14;
                                                                                }
                                                                                if ((n & 8) == 0) break block62;
                                                                                int n12 = $dirty;
                                                                                n12 = 3072;
                                                                                break block63;
                                                                            }
                                                                            if (($changed & 0xC00) != 0) break block64;
                                                                            int n12 = $dirty;
                                                                            n12 = $composer.changed((Object)label) ? 2048 : 1024;
                                                                        }
                                                                        $dirty = n13 | n12;
                                                                    }
                                                                    if ((n & 0x10) == 0) break block65;
                                                                    int n10 = $dirty;
                                                                    n10 = 24576;
                                                                    break block66;
                                                                }
                                                                if (($changed & 0x6000) != 0) break block67;
                                                                int n10 = $dirty;
                                                                n10 = $composer.changed((Object)error) ? 16384 : 8192;
                                                            }
                                                            $dirty = n11 | n10;
                                                        }
                                                        if ((n & 0x20) == 0) break block68;
                                                        int n8 = $dirty;
                                                        n8 = 196608;
                                                        break block69;
                                                    }
                                                    if (($changed & 0x30000) != 0) break block70;
                                                    int n8 = $dirty;
                                                    n8 = $composer.changed(enabled) ? 131072 : 65536;
                                                }
                                                $dirty = n9 | n8;
                                            }
                                            if ((n & 0x40) == 0) break block71;
                                            int n6 = $dirty;
                                            n6 = 0x180000;
                                            break block72;
                                        }
                                        if (($changed & 0x180000) != 0) break block73;
                                        int n6 = $dirty;
                                        n6 = $composer.changed((Object)focusRequester) ? 0x100000 : 524288;
                                    }
                                    $dirty = n7 | n6;
                                }
                                if ((n & 0x80) == 0) break block74;
                                int n4 = $dirty;
                                n4 = 0xC00000;
                                break block75;
                            }
                            if (($changed & 0xC00000) != 0) break block76;
                            int n4 = $dirty;
                            n4 = $composer.changedInstance(onSubmit) ? 0x800000 : 0x400000;
                        }
                        $dirty = n5 | n4;
                    }
                    if ((n & 0x100) == 0) break block77;
                    int n2 = $dirty;
                    n2 = 0x6000000;
                    break block78;
                }
                if (($changed & 0x6000000) != 0) break block79;
                int n2 = $dirty;
                n2 = $composer.changedInstance(onFocusChange) ? 0x4000000 : 0x2000000;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x2492493) != 0x2492492, $dirty & 1)) {
            Object object;
            void $this$cache$iv;
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            MeasurePolicy modifier$iv;
            void verticalArrangement$iv;
            Object object2;
            Function1 value$iv;
            Arrangement.Vertical $this$cache$iv2;
            MutableState mutableState;
            State state2;
            MutableState mutableState2;
            State state3;
            Object object3;
            List list;
            List<String> list2;
            Composer $this$cache$iv3;
            Object object4;
            MutableIntState value$iv2;
            Object object5;
            MutableState mutableState3;
            Object object6;
            Composer $this$cache$iv4;
            Object it$iv;
            if ((n & 4) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if ((n & 8) != 0) {
                label = "Correo electr\u00f3nico";
            }
            if ((n & 0x10) != 0) {
                error = null;
            }
            if ((n & 0x20) != 0) {
                enabled = true;
            }
            if ((n & 0x40) != 0) {
                focusRequester = null;
            }
            if ((n & 0x80) != 0) {
                onSubmit = null;
            }
            if ((n & 0x100) != 0) {
                onFocusChange = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-548856832, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.DesktopEmailField (DesktopEmailField.kt:52)");
            }
            if ((it$iv = ($this$cache$iv4 = $composer).rememberedValue()) == Composer.Companion.getEmpty()) {
                MutableState value$iv3 = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv4.updateRememberedValue((Object)value$iv3);
                object6 = value$iv3;
            } else {
                object6 = it$iv;
            }
            MutableState focused$delegate = mutableState3 = (MutableState)object6;
            Composer $this$cache$iv5 = $composer;
            Object it$iv2 = $this$cache$iv5.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                MutableState value$iv4 = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv5.updateRememberedValue((Object)value$iv4);
                object5 = value$iv4;
            } else {
                object5 = it$iv2;
            }
            $this$cache$iv4 = (MutableState)object5;
            MutableState dismissed$delegate = $this$cache$iv4;
            Composer composer = $composer;
            Object it$iv3 = composer.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                value$iv2 = SnapshotIntStateKt.mutableIntStateOf((int)-1);
                composer.updateRememberedValue((Object)value$iv2);
                object4 = value$iv2;
            } else {
                object4 = it$iv3;
            }
            $this$cache$iv5 = (MutableIntState)object4;
            MutableIntState picked$delegate = $this$cache$iv5;
            value$iv2 = $composer;
            boolean invalid$iv = ($dirty & 0xE) == 4;
            Object it$iv4 = $this$cache$iv3.rememberedValue();
            if (invalid$iv || it$iv4 == Composer.Companion.getEmpty()) {
                List<String> value$iv5 = EmailSuggestions.forInput(value);
                $this$cache$iv3.updateRememberedValue(value$iv5);
                list2 = value$iv5;
            } else {
                list2 = it$iv4;
            }
            List suggestions = list = (List)list2;
            Object object7 = value;
            $this$cache$iv3 = $composer;
            it$iv4 = $this$cache$iv3.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                object7 = it$iv3 = object7;
                Function2 value$iv6 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(picked$delegate, (MutableState<Boolean>)dismissed$delegate, null){
                    private int label;
                    private /* synthetic */ MutableIntState $picked$delegate;
                    private /* synthetic */ MutableState<Boolean> $dismissed$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$picked$delegate = var1_1;
                        this.$dismissed$delegate = var2_2;
                        super(2, (Continuation)var3_3);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        DesktopEmailFieldKt.access$DesktopEmailField$lambda$8(this.$picked$delegate, -1);
                        DesktopEmailFieldKt.access$DesktopEmailField$lambda$5(this.$dismissed$delegate, false);
                        return Unit.INSTANCE;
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
                $this$cache$iv3.updateRememberedValue((Object)value$iv6);
                object3 = value$iv6;
            } else {
                object3 = it$iv4;
            }
            Function2 function2 = (Function2)object3;
            EffectsKt.LaunchedEffect((Object)object7, (Function2)function2, (Composer)$composer, (int)(0xE & $dirty));
            boolean bl = enabled && (Boolean)(state3 = (State)(mutableState2 = focused$delegate)).getValue() != false && (Boolean)(state2 = (State)(mutableState = dismissed$delegate)).getValue() == false && !((Collection)suggestions).isEmpty();
            Modifier modifier2 = SizeKt.fillMaxWidth$default((Modifier)modifier, (float)0.0f, (int)1, null);
            Composer value$iv6 = $composer;
            boolean invalid$iv2 = $composer.changed(bl) | $composer.changedInstance((Object)suggestions) | ($dirty & 0x70) == 32 | ($dirty & 0x380000) == 0x100000;
            it$iv = $this$cache$iv2.rememberedValue();
            if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                modifier2 = invalid$iv2 = modifier2;
                value$iv = (Function1)new Function1<KeyEvent, Boolean>(bl, (List<String>)suggestions, picked$delegate, onValueChange, focusRequester, (MutableState<Boolean>)dismissed$delegate){
                    private /* synthetic */ boolean $visible;
                    private /* synthetic */ List<String> $suggestions;
                    private /* synthetic */ MutableIntState $picked$delegate;
                    private /* synthetic */ Function1<String, Unit> $onValueChange;
                    private /* synthetic */ FocusRequester $focusRequester;
                    private /* synthetic */ MutableState<Boolean> $dismissed$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$visible = var1_1;
                        this.$suggestions = var2_2;
                        this.$picked$delegate = var3_3;
                        this.$onValueChange = $onValueChange;
                        this.$focusRequester = $focusRequester;
                        this.$dismissed$delegate = $dismissed$delegate;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Boolean invoke-ZmokQxo(Object event) {
                        boolean bl;
                        Intrinsics.checkNotNullParameter((Object)event, (String)"event");
                        if (!this.$visible || !KeyEventType.equals-impl0((int)KeyEvent_desktopKt.getType-ZmokQxo((Object)event), (int)KeyEventType.Companion.getKeyDown-CS__XNY())) {
                            return Boolean.FALSE;
                        }
                        long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)event);
                        if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ())) {
                            DesktopEmailFieldKt.access$DesktopEmailField$lambda$8(this.$picked$delegate, (DesktopEmailFieldKt.access$DesktopEmailField$lambda$7(this.$picked$delegate) + 1) % this.$suggestions.size());
                            bl = true;
                        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ())) {
                            if (DesktopEmailFieldKt.access$DesktopEmailField$lambda$7(this.$picked$delegate) >= 0) {
                                DesktopEmailFieldKt.access$DesktopEmailField$lambda$8(this.$picked$delegate, DesktopEmailFieldKt.access$DesktopEmailField$lambda$7(this.$picked$delegate) == 0 ? -1 : DesktopEmailFieldKt.access$DesktopEmailField$lambda$7(this.$picked$delegate) - 1);
                                bl = true;
                            } else {
                                bl = false;
                            }
                        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ())) {
                            if (DesktopEmailFieldKt.access$DesktopEmailField$lambda$7(this.$picked$delegate) >= 0) {
                                DesktopEmailFieldKt.access$DesktopEmailField$accept(this.$suggestions, this.$onValueChange, this.$focusRequester, this.$picked$delegate, DesktopEmailFieldKt.access$DesktopEmailField$lambda$7(this.$picked$delegate));
                                bl = true;
                            } else {
                                bl = false;
                            }
                        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getTab-EK5gGoQ())) {
                            void var1_1;
                            if (!KeyEvent_desktopKt.isShiftPressed-ZmokQxo((Object)var1_1)) {
                                DesktopEmailFieldKt.access$DesktopEmailField$accept(this.$suggestions, this.$onValueChange, this.$focusRequester, this.$picked$delegate, RangesKt.coerceAtLeast((int)DesktopEmailFieldKt.access$DesktopEmailField$lambda$7(this.$picked$delegate), (int)0));
                                bl = true;
                            } else {
                                bl = false;
                            }
                        } else if (Key.equals-impl0((long)l, (long)Key.Companion.getEscape-EK5gGoQ())) {
                            DesktopEmailFieldKt.access$DesktopEmailField$lambda$5(this.$dismissed$delegate, true);
                            bl = true;
                        } else {
                            bl = false;
                        }
                        return bl;
                    }
                };
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv;
            }
            it$iv = (Function1)object2;
            it$iv = KeyInputModifierKt.onPreviewKeyEvent((Modifier)modifier2, (Function1)it$iv);
            $this$cache$iv2 = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)6.0f));
            Composer $composer$iv = $composer;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)6);
            value$iv = modifier$iv;
            modifier$iv = measurePolicy$iv;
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
            ColumnScope $this$DesktopEmailField_u24lambda_u2413 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            String string3 = label;
            string3 = value;
            Function1<? super String, Unit> function1 = onValueChange;
            Modifier modifier3 = null;
            boolean bl2 = false;
            String string4 = error;
            boolean bl3 = enabled;
            Object object8 = focusRequester;
            Function0<Unit> function02 = onSubmit;
            void compositeKeyHash$iv$iv22 = $composer2;
            boolean invalid$iv3 = ($dirty & 0xE000000) == 0x4000000;
            Object it$iv5 = $this$cache$iv.rememberedValue();
            if (invalid$iv3 || it$iv5 == Composer.Companion.getEmpty()) {
                Function0<Unit> function03 = function02;
                it$iv5 = object8;
                boolean bl4 = bl3;
                String string5 = string4;
                Function1<? super String, Unit> function12 = function1;
                String string6 = string3;
                String string7 = string2;
                focused$delegate = arg_0 -> DesktopEmailFieldKt.DesktopEmailField$lambda$13$0$0(onFocusChange, focused$delegate, arg_0);
                String string3 = string7;
                string3 = string6;
                function1 = function12;
                modifier3 = null;
                bl2 = false;
                string4 = string5;
                bl3 = bl4;
                object8 = it$iv5;
                function02 = function03;
                MutableState value$iv7 = focused$delegate;
                $this$cache$iv.updateRememberedValue((Object)value$iv7);
                object = value$iv7;
            } else {
                object = it$iv5;
            }
            Function1 function13 = (Function1)object;
            DesktopTextFieldKt.DesktopTextField(string2, string3, function1, modifier3, bl2, string4, bl3, object8, function02, (Function1<? super Boolean, Unit>)function13, (Composer)$composer2, 0xE & $dirty >> 9 | 0x70 & $dirty << 3 | 0x380 & $dirty << 3 | 0x70000 & $dirty << 3 | 0x380000 & $dirty << 3 | 0x1C00000 & $dirty << 3 | 0xE000000 & $dirty << 3, 24);
            AnimatedVisibilityKt.AnimatedVisibility((ColumnScope)$this$DesktopEmailField_u24lambda_u2413, (boolean)bl, null, null, null, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-981666446, (boolean)true, (arg_0, arg_1, arg_2) -> DesktopEmailFieldKt.DesktopEmailField$lambda$13$1(value, suggestions, onValueChange, focusRequester, picked$delegate, arg_0, arg_1, arg_2), (Composer)$composer2, (int)54)), (Composer)$composer2, (int)1572870, (int)30);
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
            String string8;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopEmailFieldKt.DesktopEmailField$lambda$14(string8, (Function1)var1_1, (Modifier)var2_2, (String)var3_3, error, enabled, focusRequester, onSubmit, onFocusChange, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1128890739, startOffset=4592, endOffset=5941)
    private static final void SuggestionList(String value, List<String> suggestions, int picked, Function1<? super Integer, Unit> onAccept, Composer $composer, int $changed) {
        $composer = $composer.startRestartGroup(-1128890739);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)value) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= (($changed & 0x40) == 0 ? $composer.changed(suggestions) : $composer.changedInstance(suggestions)) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changed(picked) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changedInstance(onAccept) ? 2048 : 1024;
        }
        if ($composer.shouldExecute(($dirty & 0x493) != 1170, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1128890739, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.SuggestionList (DesktopEmailField.kt:126)");
            }
            int typedDomain = StringsKt.substringAfter$default((String)value, (char)'@', null, (int)2, null).length();
            Modifier modifier = PaddingKt.padding-VpY3zN4$default((Modifier)BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Shape)((Shape)ListShape)), (long)ColorKt.Color((long)4279966500L), null, (int)2, null), (float)Dp.constructor-impl((float)1.0f), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.12f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (Shape)((Shape)ListShape)), (float)0.0f, (float)Dp.constructor-impl((float)6.0f), (int)1, null);
            Composer $composer$iv = $composer;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)0);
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
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            $composer2.startReplaceGroup(485481827);
            Iterable $this$forEachIndexed$iv = suggestions;
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                Object object;
                void $this$cache$iv;
                AnnotatedString.Builder $this$withStyle$iv;
                AnnotatedString.Builder builder;
                void suggestion;
                if (($this$Layout_u24lambda_u240$iv$iv = index$iv++) < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                item$iv = (String)item$iv;
                int index = $this$Layout_u24lambda_u240$iv$iv;
                int typedEnd = suggestion.length() - (StringsKt.substringAfter$default((String)suggestion, (char)'@', null, (int)2, null).length() - typedDomain);
                AnnotatedString.Builder $this$SuggestionList_u24lambda_u240_u240_u240 = builder = new AnnotatedString.Builder(0, 1, null);
                AnnotatedString.Builder builder2 = builder;
                SpanStyle style$iv = new SpanStyle(Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.55f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65534, null);
                int index$iv2 = $this$withStyle$iv.pushStyle(style$iv);
                try {
                    style$iv = $this$withStyle$iv;
                    String string2 = suggestion.substring(0, typedEnd);
                    Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"substring(...)");
                    style$iv.append(string2);
                }
                finally {
                    $this$withStyle$iv.pop(index$iv2);
                }
                $this$withStyle$iv = $this$SuggestionList_u24lambda_u240_u240_u240;
                style$iv = new SpanStyle(Color.Companion.getWhite-0d7_KjU(), 0L, FontWeight.Companion.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65530, null);
                index$iv2 = $this$withStyle$iv.pushStyle(style$iv);
                try {
                    style$iv = $this$withStyle$iv;
                    String string3 = suggestion.substring(typedEnd);
                    Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"substring(...)");
                    style$iv.append(string3);
                }
                finally {
                    $this$withStyle$iv.pop(index$iv2);
                }
                AnnotatedString annotatedString = builder.toAnnotatedString();
                long l = TextUnitKt.getSp((int)14);
                Modifier modifier2 = BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (long)(index == picked ? Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.14f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null) : Color.Companion.getTransparent-0d7_KjU()), null, (int)2, null);
                void v3 = suggestion;
                $this$withStyle$iv = $composer2;
                boolean invalid$iv = ($dirty & 0x1C00) == 2048 | $composer.changed(index);
                Object it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    suggestion = v3;
                    builder = modifier2;
                    PointerInputEventHandler pointerInputEventHandler = new PointerInputEventHandler(onAccept, index){
                        private /* synthetic */ Function1<Integer, Unit> $onAccept;
                        private /* synthetic */ int $index;
                        {
                            void var2_2;
                            void var1_1;
                            this.$onAccept = var1_1;
                            this.$index = var2_2;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> $completion) {
                            void var2_2;
                            Object object = TapGestureDetectorKt.detectTapGestures$default((PointerInputScope)$this$invoke, null, null, null, arg_0 -> SuggestionList.1.1.2.1.invoke$lambda$0(this.$onAccept, this.$index, arg_0), (Continuation)var2_2, (int)7, null);
                            if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                return object;
                            }
                            return Unit.INSTANCE;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        private static final Unit invoke$lambda$0(Function1 $onAccept, int $index, Offset it) {
                            void var1_1;
                            $onAccept.invoke((Object)((int)var1_1));
                            return Unit.INSTANCE;
                        }
                    };
                    modifier2 = builder;
                    v3 = suggestion;
                    PointerInputEventHandler value$iv = pointerInputEventHandler;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object = value$iv;
                } else {
                    object = it$iv;
                }
                PointerInputEventHandler pointerInputEventHandler = (PointerInputEventHandler)object;
                Modifier modifier3 = PaddingKt.padding-VpY3zN4((Modifier)SuspendingPointerInputFilterKt.pointerInput((Modifier)modifier2, (Object)v3, (PointerInputEventHandler)pointerInputEventHandler), (float)Dp.constructor-impl((float)16.0f), (float)Dp.constructor-impl((float)9.0f));
                TextKt.Text-Z58ophY((AnnotatedString)annotatedString, (Modifier)modifier3, (long)0L, null, (long)l, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)1, (int)0, null, null, null, (Composer)$composer2, (int)24576, (int)24576, (int)507884);
            }
            $composer2.endReplaceGroup();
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
            String string4;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopEmailFieldKt.SuggestionList$lambda$1(string4, (List)var1_1, (int)var2_2, (Function1)var3_3, $changed, arg_0, arg_1));
            return;
        }
    }

    private static final boolean DesktopEmailField$lambda$1(MutableState<Boolean> $focused$delegate) {
        State state2 = (State)$focused$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopEmailField$lambda$2(MutableState<Boolean> $focused$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final boolean DesktopEmailField$lambda$4(MutableState<Boolean> $dismissed$delegate) {
        State state2 = (State)$dismissed$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopEmailField$lambda$5(MutableState<Boolean> $dismissed$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final int DesktopEmailField$lambda$7(MutableIntState $picked$delegate) {
        MutableIntState mutableIntState = (IntState)$picked$delegate;
        return mutableIntState.getIntValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopEmailField$lambda$8(MutableIntState $picked$delegate, int n) {
        void var1_1;
        MutableIntState mutableIntState;
        mutableIntState.setIntValue((int)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopEmailField$accept(List<String> suggestions, Function1<? super String, Unit> $onValueChange, FocusRequester $focusRequester, MutableIntState picked$delegate, int index) {
        void var2_3;
        void var3_4;
        String string2 = (String)CollectionsKt.getOrNull(suggestions, (int)index);
        if (string2 != null) {
            void var1_2;
            var1_2.invoke((Object)string2);
        }
        DesktopEmailFieldKt.DesktopEmailField$lambda$8((MutableIntState)var3_4, -1);
        void v1 = var2_3;
        if (v1 != null) {
            void var0;
            void it = v1;
            try {
                var0 = Result.constructor-impl((Object)FocusRequester.requestFocus-3ESFkO8$default(var0, (int)0, (int)1, null));
            }
            catch (Throwable throwable) {
                var0 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
            }
            Result.box-impl((Object)var0);
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopEmailField$lambda$13$0$0(Function1 $onFocusChange, MutableState $focused$delegate, boolean it) {
        block0: {
            void var2_2;
            Function1 function1;
            boolean bl = it;
            MutableState mutableState = $focused$delegate;
            Boolean bl2 = bl;
            mutableState.setValue((Object)bl2);
            Function1 function12 = function1;
            if (function12 == null) break block0;
            function12.invoke((Object)((boolean)var2_2));
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-981666446, startOffset=4486, endOffset=4562)
    private static final Unit DesktopEmailField$lambda$13$1(String $value, List $suggestions, Function1 $onValueChange, FocusRequester $focusRequester, MutableIntState $picked$delegate, AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$AnimatedVisibility, (String)"$this$AnimatedVisibility");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            Object object;
            String string2;
            String $this$cache$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-981666446, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.auth.DesktopEmailField.<anonymous>.<anonymous> (DesktopEmailField.kt:120)");
            }
            String string3 = $value;
            Object object2 = $suggestions;
            int n = DesktopEmailFieldKt.DesktopEmailField$lambda$7($picked$delegate);
            $value = $composer;
            boolean invalid$iv = $composer.changedInstance((Object)$suggestions) | $composer.changed((Object)$onValueChange) | $composer.changed((Object)$focusRequester);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                void var1_1;
                void value$iv;
                void var3_3;
                void var2_2;
                int n2 = n;
                it$iv = object2;
                String string4 = string3;
                $suggestions = (KFunction)new Function1<Integer, Unit>((List<String>)$suggestions, (Function1<? super String, Unit>)var2_2, (FocusRequester)var3_3, $picked$delegate){
                    private /* synthetic */ List<String> $suggestions;
                    private /* synthetic */ Function1<String, Unit> $onValueChange;
                    private /* synthetic */ FocusRequester $focusRequester;
                    private /* synthetic */ MutableIntState $picked$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$suggestions = var1_1;
                        this.$onValueChange = var2_2;
                        this.$focusRequester = var3_3;
                        this.$picked$delegate = $picked$delegate;
                        super(1, Intrinsics.Kotlin.class, "accept", "DesktopEmailField$accept(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/focus/FocusRequester;Landroidx/compose/runtime/MutableIntState;I)V", 0);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private void invoke(int p0) {
                        void var1_1;
                        DesktopEmailFieldKt.access$DesktopEmailField$accept(this.$suggestions, this.$onValueChange, this.$focusRequester, this.$picked$delegate, (int)var1_1);
                    }
                };
                string3 = string4;
                object2 = it$iv;
                n = n2;
                string2.updateRememberedValue((Object)value$iv);
                object = var1_1;
            } else {
                object = it$iv;
            }
            string2 = (KFunction)object;
            DesktopEmailFieldKt.SuggestionList(string3, (List<String>)object2, n, (Function1<? super Integer, Unit>)((Function1)string2), $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopEmailField$lambda$14(String $value, Function1 $onValueChange, Modifier $modifier, String $label, String $error, boolean $enabled, FocusRequester $focusRequester, Function0 $onSubmit, Function1 $onFocusChange, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopEmailFieldKt.DesktopEmailField($value, (Function1<? super String, Unit>)var1_1, (Modifier)var2_2, (String)var3_3, $error, $enabled, $focusRequester, (Function0<Unit>)$onSubmit, (Function1<? super Boolean, Unit>)$onFocusChange, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SuggestionList$lambda$1(String $value, List $suggestions, int $picked, Function1 $onAccept, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopEmailFieldKt.SuggestionList($value, (List<String>)var1_1, (int)var2_2, (Function1<? super Integer, Unit>)var3_3, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$DesktopEmailField$lambda$8(MutableIntState $picked$delegate, int n) {
        void var1_1;
        DesktopEmailFieldKt.DesktopEmailField$lambda$8($picked$delegate, (int)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$DesktopEmailField$lambda$5(MutableState $dismissed$delegate, boolean bl) {
        void var1_1;
        MutableState mutableState = $dismissed$delegate;
        Boolean bl2 = (boolean)var1_1;
        mutableState.setValue((Object)bl2);
    }

    public static final /* synthetic */ int access$DesktopEmailField$lambda$7(MutableIntState $picked$delegate) {
        return DesktopEmailFieldKt.DesktopEmailField$lambda$7($picked$delegate);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$DesktopEmailField$accept(List suggestions, Function1 $onValueChange, FocusRequester $focusRequester, MutableIntState picked$delegate, int index) {
        void var2_3;
        void var3_4;
        int n = index;
        Object object = suggestions;
        String string2 = (String)CollectionsKt.getOrNull((List)object, (int)n);
        if (string2 != null) {
            void var1_2;
            var1_2.invoke((Object)string2);
        }
        DesktopEmailFieldKt.DesktopEmailField$lambda$8((MutableIntState)var3_4, -1);
        void v1 = var2_3;
        if (v1 != null) {
            object = v1;
            try {
                object = Result.constructor-impl((Object)FocusRequester.requestFocus-3ESFkO8$default((FocusRequester)object, (int)0, (int)1, null));
            }
            catch (Throwable throwable) {
                object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
            }
            Result.box-impl((Object)object);
            return;
        }
    }
}

