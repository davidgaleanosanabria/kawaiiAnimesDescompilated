/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.SingleValueAnimationKt
 *  androidx.compose.animation.core.AnimationSpec
 *  androidx.compose.animation.core.AnimationSpecKt
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.BorderKt
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.shape.RoundedCornerShape
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.foundation.text.BasicTextFieldKt
 *  androidx.compose.foundation.text.KeyboardOptions
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocal
 *  androidx.compose.runtime.CompositionLocalMap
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
 *  androidx.compose.ui.focus.FocusChangedModifierKt
 *  androidx.compose.ui.focus.FocusDirection
 *  androidx.compose.ui.focus.FocusManager
 *  androidx.compose.ui.focus.FocusRequester
 *  androidx.compose.ui.focus.FocusRequesterModifierKt
 *  androidx.compose.ui.focus.FocusState
 *  androidx.compose.ui.graphics.Brush
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.SolidColor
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
 *  androidx.compose.ui.text.input.PasswordVisualTransformation
 *  androidx.compose.ui.text.input.VisualTransformation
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
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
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
import androidx.compose.ui.focus.FocusChangedModifierKt;
import androidx.compose.ui.focus.FocusDirection;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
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
import androidx.compose.ui.text.input.PasswordVisualTransformation;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000F\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u00a3\u0001\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000f\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00132\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0004\u0018\u00010\tH\u0001b\u0002\b\u0016b\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u00a2\u0006\u0002\u0010\u0015\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\u00a8\u0006\u001a\u00b2\u0006\n\u0010\u001b\u001a\u00020\rX\u008a\u008e\u0002\u00b2\u0006\n\u0010\u001c\u001a\u00020\u0001X\u008a\u0084\u0002"}, d2={"ErrorColor", "Landroidx/compose/ui/graphics/Color;", "J", "DesktopTextField", "", "label", "", "value", "onValueChange", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "secret", "", "error", "enabled", "focusRequester", "Landroidx/compose/ui/focus/FocusRequester;", "onSubmit", "Lkotlin/Function0;", "onFocusChange", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLjava/lang/String;ZLandroidx/compose/ui/focus/FocusRequester;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp", "focused", "ring"})
@SourceDebugExtension(value={"SMAP\nDesktopTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopTextField.kt\ncom/darkdeveloper/kawaiianimes/ui/components/DesktopTextFieldKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,119:1\n1047#2,6:120\n1047#2,6:195\n1047#2,6:201\n75#3:126\n75#3:194\n142#4:127\n142#4:128\n142#4:160\n142#4:161\n142#4:212\n87#5:129\n85#5,8:130\n94#5:216\n81#6,6:138\n88#6,6:153\n81#6,6:172\n88#6,6:187\n96#6:209\n96#6:215\n402#7,9:144\n411#7:159\n402#7,9:178\n411#7:193\n412#7,2:207\n412#7,2:213\n70#8:162\n67#8,9:163\n77#8:210\n1#9:211\n85#10:217\n117#10,2:218\n85#10:220\n*S KotlinDebug\n*F\n+ 1 DesktopTextField.kt\ncom/darkdeveloper/kawaiianimes/ui/components/DesktopTextFieldKt\n*L\n58#1:120,6\n92#1:195,6\n96#1:201,6\n59#1:126\n85#1:194\n60#1:127\n70#1:128\n77#1:160\n78#1:161\n116#1:212\n70#1:129\n70#1:130,8\n70#1:216\n70#1:138,6\n70#1:153,6\n72#1:172,6\n72#1:187,6\n72#1:209\n70#1:215\n70#1:144,9\n70#1:159\n72#1:178,9\n72#1:193\n72#1:207,2\n70#1:213,2\n72#1:162\n72#1:163,9\n72#1:210\n58#1:217\n58#1:218,2\n61#1:220\n*E\n"})
public final class DesktopTextFieldKt {
    private static final long ErrorColor = ColorKt.Color((long)4293874512L);

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1792279302, startOffset=1956, endOffset=5143)
    public static final void DesktopTextField(String label, String value, Function1<? super String, Unit> onValueChange, Modifier modifier, boolean secret, String error, boolean enabled, FocusRequester focusRequester, Function0<Unit> onSubmit, Function1<? super Boolean, Unit> onFocusChange, Composer $composer, int $changed, int n) {
        int $dirty;
        block77: {
            int n2;
            int n3;
            block76: {
                block75: {
                    block74: {
                        int n4;
                        int n5;
                        block73: {
                            block72: {
                                block71: {
                                    int n6;
                                    int n7;
                                    block70: {
                                        block69: {
                                            block68: {
                                                int n8;
                                                int n9;
                                                block67: {
                                                    block66: {
                                                        block65: {
                                                            int n10;
                                                            int n11;
                                                            block64: {
                                                                block63: {
                                                                    block62: {
                                                                        int n12;
                                                                        int n13;
                                                                        block61: {
                                                                            block60: {
                                                                                block59: {
                                                                                    int n14;
                                                                                    int n15;
                                                                                    block58: {
                                                                                        block57: {
                                                                                            Intrinsics.checkNotNullParameter((Object)label, (String)"label");
                                                                                            Intrinsics.checkNotNullParameter((Object)value, (String)"value");
                                                                                            Intrinsics.checkNotNullParameter(onValueChange, (String)"onValueChange");
                                                                                            $composer = $composer.startRestartGroup(-1792279302);
                                                                                            $dirty = $changed;
                                                                                            if (($changed & 6) == 0) {
                                                                                                $dirty |= $composer.changed((Object)label) ? 4 : 2;
                                                                                            }
                                                                                            if (($changed & 0x30) == 0) {
                                                                                                $dirty |= $composer.changed((Object)value) ? 32 : 16;
                                                                                            }
                                                                                            if (($changed & 0x180) == 0) {
                                                                                                $dirty |= $composer.changedInstance(onValueChange) ? 256 : 128;
                                                                                            }
                                                                                            if ((n & 8) == 0) break block57;
                                                                                            n15 = $dirty;
                                                                                            n14 = 3072;
                                                                                            break block58;
                                                                                        }
                                                                                        if (($changed & 0xC00) != 0) break block59;
                                                                                        n15 = $dirty;
                                                                                        n14 = $composer.changed((Object)modifier) ? 2048 : 1024;
                                                                                    }
                                                                                    $dirty = n15 | n14;
                                                                                }
                                                                                if ((n & 0x10) == 0) break block60;
                                                                                n13 = $dirty;
                                                                                n12 = 24576;
                                                                                break block61;
                                                                            }
                                                                            if (($changed & 0x6000) != 0) break block62;
                                                                            n13 = $dirty;
                                                                            n12 = $composer.changed(secret) ? 16384 : 8192;
                                                                        }
                                                                        $dirty = n13 | n12;
                                                                    }
                                                                    if ((n & 0x20) == 0) break block63;
                                                                    n11 = $dirty;
                                                                    n10 = 196608;
                                                                    break block64;
                                                                }
                                                                if (($changed & 0x30000) != 0) break block65;
                                                                n11 = $dirty;
                                                                n10 = $composer.changed((Object)error) ? 131072 : 65536;
                                                            }
                                                            $dirty = n11 | n10;
                                                        }
                                                        if ((n & 0x40) == 0) break block66;
                                                        n9 = $dirty;
                                                        n8 = 0x180000;
                                                        break block67;
                                                    }
                                                    if (($changed & 0x180000) != 0) break block68;
                                                    n9 = $dirty;
                                                    n8 = $composer.changed(enabled) ? 0x100000 : 524288;
                                                }
                                                $dirty = n9 | n8;
                                            }
                                            if ((n & 0x80) == 0) break block69;
                                            n7 = $dirty;
                                            n6 = 0xC00000;
                                            break block70;
                                        }
                                        if (($changed & 0xC00000) != 0) break block71;
                                        n7 = $dirty;
                                        n6 = $composer.changed((Object)focusRequester) ? 0x800000 : 0x400000;
                                    }
                                    $dirty = n7 | n6;
                                }
                                if ((n & 0x100) == 0) break block72;
                                n5 = $dirty;
                                n4 = 0x6000000;
                                break block73;
                            }
                            if (($changed & 0x6000000) != 0) break block74;
                            n5 = $dirty;
                            n4 = $composer.changedInstance(onSubmit) ? 0x4000000 : 0x2000000;
                        }
                        $dirty = n5 | n4;
                    }
                    if ((n & 0x200) == 0) break block75;
                    n3 = $dirty;
                    n2 = 0x30000000;
                    break block76;
                }
                if (($changed & 0x30000000) != 0) break block77;
                n3 = $dirty;
                n2 = $composer.changedInstance(onFocusChange) ? 0x20000000 : 0x10000000;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x12492493) != 306783378, $dirty & 1)) {
            Object object;
            Object object2;
            Function1 value$iv;
            Function1 $this$cache$iv;
            SolidColor this_$iv;
            void $composer2;
            CompositionLocal measurePolicy$iv$iv;
            void modifier$iv$iv;
            State state2;
            void $composer3;
            void measurePolicy$iv$iv2;
            void factory$iv$iv$iv;
            void modifier$iv$iv2;
            void verticalArrangement$iv;
            void this_$iv2;
            MutableState mutableState;
            Object object3;
            Composer $this$cache$iv2;
            Object it$iv;
            if ((n & 8) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if ((n & 0x10) != 0) {
                secret = false;
            }
            if ((n & 0x20) != 0) {
                error = null;
            }
            if ((n & 0x40) != 0) {
                enabled = true;
            }
            if ((n & 0x80) != 0) {
                focusRequester = null;
            }
            if ((n & 0x100) != 0) {
                onSubmit = null;
            }
            if ((n & 0x200) != 0) {
                onFocusChange = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1792279302, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.DesktopTextField (DesktopTextField.kt:56)");
            }
            if ((it$iv = ($this$cache$iv2 = $composer).rememberedValue()) == Composer.Companion.getEmpty()) {
                MutableState value$iv2 = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv2.updateRememberedValue((Object)value$iv2);
                object3 = value$iv2;
            } else {
                object3 = it$iv;
            }
            MutableState focused$delegate = mutableState = (MutableState)object3;
            $this$cache$iv2 = (CompositionLocal)CompositionLocalsKt.getLocalFocusManager();
            Composer composer = $composer;
            Object object4 = composer.consume((CompositionLocal)this_$iv2);
            FocusManager focusManager = (FocusManager)object4;
            RoundedCornerShape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)14.0f));
            State ring$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)(error != null ? ErrorColor : (DesktopTextFieldKt.DesktopTextField$lambda$1((MutableState<Boolean>)focused$delegate) ? Color.Companion.getWhite-0d7_KjU() : Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.14f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null))), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), (String)"fieldRing", null, (Composer)$composer, (int)432, (int)8);
            Modifier modifier2 = SizeKt.fillMaxWidth$default((Modifier)modifier, (float)0.0f, (int)1, null);
            it$iv = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)6.0f));
            Composer $composer$iv = $composer;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)6);
            Composer $composer$iv$iv = $composer$iv;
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
            Object $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk((String)label, null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.65f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)12), null, (FontWeight)FontWeight.Companion.getSemiBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer3, (int)(0x186180 | 0xE & $dirty), (int)0, (int)262058);
            State state3 = state2 = ring$delegate;
            shape = PaddingKt.padding-VpY3zN4((Modifier)BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Shape)((Shape)shape)), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)(DesktopTextFieldKt.DesktopTextField$lambda$1((MutableState<Boolean>)focused$delegate) ? 0.12f : 0.07f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null), (float)(DesktopTextFieldKt.DesktopTextField$lambda$1((MutableState<Boolean>)focused$delegate) ? Dp.constructor-impl((float)2.0f) : Dp.constructor-impl((float)1.0f)), (long)((Color)state2.getValue()).unbox-impl(), (Shape)((Shape)shape)), (float)Dp.constructor-impl((float)16.0f), (float)Dp.constructor-impl((float)13.0f));
            void $composer$iv3 = $composer3;
            ring$delegate = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)ring$delegate, (boolean)false);
            void $composer$iv$iv2 = $composer$iv3;
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            localMap$iv$iv = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv4 = $composer$iv$iv$iv2;
            BoxScope cfr_ignored_1 = (BoxScope)BoxScopeInstance.INSTANCE;
            measurePolicy$iv$iv = (CompositionLocal)TextKt.getLocalTextStyle();
            VisualTransformation visualTransformation = $composer2;
            $this$Layout_u24lambda_u240$iv$iv = visualTransformation.consume((CompositionLocal)this_$iv);
            TextStyle textStyle = ((TextStyle)$this$Layout_u24lambda_u240$iv$iv).merge(new TextStyle(Color.Companion.getWhite-0d7_KjU(), TextUnitKt.getSp((int)15), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFC, null));
            this_$iv = new SolidColor(Color.Companion.getWhite-0d7_KjU(), null);
            visualTransformation = secret ? (VisualTransformation)new PasswordVisualTransformation('\u0000', 1, null) : VisualTransformation.Companion.getNone();
            KeyboardOptions keyboardOptions = KeyboardOptions.Companion.getDefault();
            Modifier modifier3 = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null).then(focusRequester != null ? FocusRequesterModifierKt.focusRequester((Modifier)((Modifier)Modifier.Companion), (FocusRequester)focusRequester) : (Modifier)Modifier.Companion);
            $this$Layout_u24lambda_u240$iv$iv = $composer2;
            boolean invalid$iv = ($dirty & 0x70000000) == 0x20000000;
            Object it$iv2 = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                modifier3 = invalid$iv = modifier3;
                value$iv = arg_0 -> DesktopTextFieldKt.DesktopTextField$lambda$4$0$0$0(onFocusChange, focused$delegate, arg_0);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv2;
            }
            $this$cache$iv = (Function1)object2;
            Modifier modifier4 = FocusChangedModifierKt.onFocusChanged((Modifier)modifier3, (Function1)$this$cache$iv);
            $this$cache$iv = $composer2;
            invalid$iv = ($dirty & 0xE000000) == 0x4000000 | $composer.changedInstance((Object)focusManager);
            it$iv2 = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                Modifier modifier5;
                modifier4 = modifier5 = modifier4;
                value$iv = (Function1)new Function1<KeyEvent, Boolean>(onSubmit, focusManager){
                    private /* synthetic */ Function0<Unit> $onSubmit;
                    private /* synthetic */ FocusManager $focusManager;
                    {
                        void var2_2;
                        void var1_1;
                        this.$onSubmit = var1_1;
                        this.$focusManager = var2_2;
                    }

                    /*
                     * Enabled aggressive block sorting
                     */
                    private Boolean invoke-ZmokQxo(Object event) {
                        boolean bl;
                        Function0<Unit> function0;
                        Intrinsics.checkNotNullParameter((Object)event, (String)"event");
                        if (!KeyEventType.equals-impl0((int)KeyEvent_desktopKt.getType-ZmokQxo((Object)event), (int)KeyEventType.Companion.getKeyDown-CS__XNY())) {
                            return Boolean.FALSE;
                        }
                        long l = KeyEvent_desktopKt.getKey-ZmokQxo((Object)function0);
                        if (Key.equals-impl0((long)l, (long)Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0((long)l, (long)Key.Companion.getNumPadEnter-EK5gGoQ())) {
                            Function0<Unit> function02 = this.$onSubmit;
                            if (function02 != null) {
                                function0 = function02;
                                function02.invoke();
                                bl = true;
                                return bl;
                            }
                        } else {
                            if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionDown-EK5gGoQ())) {
                                this.$focusManager.moveFocus-3ESFkO8(FocusDirection.Companion.getDown-dhqQ-8s());
                                bl = true;
                                return bl;
                            }
                            if (Key.equals-impl0((long)l, (long)Key.Companion.getDirectionUp-EK5gGoQ())) {
                                this.$focusManager.moveFocus-3ESFkO8(FocusDirection.Companion.getUp-dhqQ-8s());
                                bl = true;
                                return bl;
                            }
                        }
                        bl = false;
                        return bl;
                    }
                };
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv2;
            }
            function0 = (Function1)object;
            Modifier modifier6 = KeyInputModifierKt.onPreviewKeyEvent((Modifier)modifier4, (Function1)function0);
            BasicTextFieldKt.BasicTextField((String)value, onValueChange, (Modifier)modifier6, (boolean)enabled, (boolean)false, (TextStyle)textStyle, (KeyboardOptions)keyboardOptions, null, (boolean)true, (int)0, (int)0, (VisualTransformation)visualTransformation, null, null, (Brush)((Brush)this_$iv), null, (Composer)$composer2, (int)(0x6180000 | 0xE & $dirty >> 3 | 0x70 & $dirty >> 3 | 0x1C00 & $dirty >> 9), (int)24576, (int)46736);
            $composer$iv$iv$iv2.endNode();
            if (error == null) {
                $composer3.startReplaceGroup(-1362943652);
                $composer3.endReplaceGroup();
            } else {
                $composer3.startReplaceGroup(-1362943651);
                String it = error;
                long l = ErrorColor;
                long l2 = TextUnitKt.getSp((int)12);
                TextKt.Text-Nvy7gAk((String)it, (Modifier)PaddingKt.padding-qDBjuR0$default((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)4.0f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (long)l, null, (long)l2, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer3, (int)25008, (int)0, (int)262120);
                $composer3.endReplaceGroup();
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
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopTextFieldKt.DesktopTextField$lambda$5(string2, (String)var1_1, (Function1)var2_2, (Modifier)var3_3, secret, error, enabled, focusRequester, onSubmit, onFocusChange, $changed, n, arg_0, arg_1));
            return;
        }
    }

    private static final boolean DesktopTextField$lambda$1(MutableState<Boolean> $focused$delegate) {
        State state2 = (State)$focused$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopTextField$lambda$2(MutableState<Boolean> $focused$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final long DesktopTextField$lambda$3(State<Color> $ring$delegate) {
        State<Color> state2 = $ring$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopTextField$lambda$4$0$0$0(Function1 $onFocusChange, MutableState $focused$delegate, FocusState it) {
        block0: {
            void var2_2;
            Function1 function1;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)it, (String)"it");
            boolean bl = it.isFocused();
            Boolean bl2 = bl;
            var1_1.setValue((Object)bl2);
            Function1 function12 = function1;
            if (function12 == null) break block0;
            function12.invoke((Object)var2_2.isFocused());
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopTextField$lambda$5(String $label, String $value, Function1 $onValueChange, Modifier $modifier, boolean $secret, String $error, boolean $enabled, FocusRequester $focusRequester, Function0 $onSubmit, Function1 $onFocusChange, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopTextFieldKt.DesktopTextField($label, (String)var1_1, (Function1<? super String, Unit>)var2_2, (Modifier)var3_3, $secret, $error, $enabled, $focusRequester, (Function0<Unit>)$onSubmit, (Function1<? super Boolean, Unit>)$onFocusChange, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }
}

