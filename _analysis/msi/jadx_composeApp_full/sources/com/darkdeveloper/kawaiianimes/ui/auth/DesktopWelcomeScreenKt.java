package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.HoverableKt;
import androidx.compose.foundation.Indication;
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
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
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
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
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
import com.darkdeveloper.kawaiianimes.ui.components.DesktopColors;
import com.darkdeveloper.kawaiianimes.ui.components.KeyboardFocusGuardKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DesktopWelcomeScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/DesktopWelcomeScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000H\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u001a;\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0001b\u0002\b\u0012b\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015¢\u0006\u0002\u0010\u0011\u001a[\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0003b\u0002\b\u0012b\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015¢\u0006\u0002\u0010\u001f\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006 ²\u0006\n\u0010\u001c\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010!\u001a\u00020\u001bX\u008a\u0084\u0002²\u0006\n\u0010\"\u001a\u00020\u0001X\u008a\u0084\u0002"}, d2 = {"PanelBase", "Landroidx/compose/ui/graphics/Color;", "J", "ButtonGlow", "ButtonShape", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "ENTRANCE_MS", "", "ENTRANCE_RISE_PX", "", "LOGIN_INDEX", "REGISTER_INDEX", "DesktopWelcomeScreen", "", "onLogin", "Lkotlin/Function0;", "onRegister", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "WelcomeButton", "label", "", "caption", "primary", "", "focused", "onFocus", "onClick", "(Ljava/lang/String;Ljava/lang/String;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "hovered", "ring"})
@SourceDebugExtension({"SMAP\nDesktopWelcomeScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopWelcomeScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/DesktopWelcomeScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 11 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 12 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 13 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 14 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,179:1\n1047#2,6:180\n1047#2,6:186\n1047#2,6:192\n1047#2,6:198\n1047#2,6:236\n1047#2,6:274\n1047#2,6:313\n1047#2,6:320\n1047#2,6:338\n1047#2,6:344\n1047#2,6:352\n99#3:204\n96#3,9:205\n106#3:337\n81#4,6:214\n88#4,6:229\n81#4,6:251\n88#4,6:266\n81#4,6:290\n88#4,6:305\n96#4:328\n96#4:332\n96#4:336\n81#4,6:369\n88#4,6:384\n96#4:393\n402#5,9:220\n411#5:235\n402#5,9:257\n411#5:272\n402#5,9:296\n411#5:311\n412#5,2:326\n412#5,2:330\n412#5,2:334\n402#5,9:375\n411#5,3:390\n70#6:242\n68#6,8:243\n77#6:333\n142#7:273\n142#7:280\n142#7:312\n142#7:319\n142#7:350\n142#7:351\n142#7:358\n142#7:359\n142#7:407\n142#7:408\n87#8:281\n85#8,8:282\n94#8:329\n87#8:360\n85#8,8:361\n94#8:394\n78#9:395\n111#9,2:396\n85#10:398\n85#10:399\n30#11:400\n53#12,3:401\n70#12:405\n61#13:404\n23#14:406\n*S KotlinDebug\n*F\n+ 1 DesktopWelcomeScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/auth/DesktopWelcomeScreenKt\n*L\n63#1:180,6\n64#1:186,6\n65#1:192,6\n71#1:198,6\n108#1:236,6\n114#1:274,6\n132#1:313,6\n141#1:320,6\n151#1:338,6\n153#1:344,6\n171#1:352,6\n67#1:204\n67#1:205,9\n67#1:337\n67#1:214,6\n67#1:229,6\n104#1:251,6\n104#1:266,6\n111#1:290,6\n111#1:305,6\n111#1:328\n104#1:332\n67#1:336\n165#1:369,6\n165#1:384,6\n165#1:393\n67#1:220,9\n67#1:235\n104#1:257,9\n104#1:272\n111#1:296,9\n111#1:311\n111#1:326,2\n104#1:330,2\n67#1:334,2\n165#1:375,9\n165#1:390,3\n104#1:242\n104#1:243,8\n104#1:333\n113#1:273\n118#1:280\n126#1:312\n135#1:319\n157#1:350\n169#1:351\n172#1:358\n173#1:359\n108#1:407\n55#1:408\n111#1:281\n111#1:282,8\n111#1:329\n165#1:360\n165#1:361,8\n165#1:394\n63#1:395\n63#1:396,2\n152#1:398\n154#1:399\n108#1:400\n108#1:401,3\n108#1:405\n108#1:404\n108#1:406\n*E\n"})
public final class DesktopWelcomeScreenKt {
    private static final long PanelBase = ColorKt.Color(4279111187L);
    private static final long ButtonGlow = ColorKt.Color(4294930272L);
    private static final RoundedCornerShape ButtonShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(18.0f));
    private static final int ENTRANCE_MS = 480;
    private static final float ENTRANCE_RISE_PX = 24.0f;
    private static final int LOGIN_INDEX = 0;
    private static final int REGISTER_INDEX = 1;

    private static final Unit DesktopWelcomeScreen$lambda$7(Function0 $onLogin, Function0 $onRegister, int $$changed, Composer $composer, int $force) {
        DesktopWelcomeScreen($onLogin, $onRegister, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit WelcomeButton$lambda$6(String $label, String $caption, boolean $primary, boolean $focused, Function0 $onFocus, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        WelcomeButton($label, $caption, $primary, $focused, $onFocus, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1679095638, startOffset = 2715, endOffset = 6151)
    @Composable
    public static final void DesktopWelcomeScreen(final Function0<Unit> function0, final Function0<Unit> function1, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Intrinsics.checkNotNullParameter(function0, "onLogin");
        Intrinsics.checkNotNullParameter(function1, "onRegister");
        Composer $composer2 = $composer.startRestartGroup(-1679095638);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        if (!$composer2.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1679095638, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.DesktopWelcomeScreen (DesktopWelcomeScreen.kt:61)");
            }
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotIntStateKt.mutableIntStateOf(0);
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            final MutableIntState focused$delegate = (MutableIntState) obj;
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            Animatable entrance = (Animatable) obj2;
            Unit unit = Unit.INSTANCE;
            boolean invalid$iv = $composer2.changedInstance(entrance);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = (Function2) new DesktopWelcomeScreenKt$DesktopWelcomeScreen$1$1(entrance, null);
                unit = unit;
                $composer2.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv3;
            }
            EffectsKt.LaunchedEffect(unit, (Function2) obj3, $composer2, 6);
            Modifier modifier = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), PanelBase, (Shape) null, 2, (Object) null);
            boolean invalid$iv2 = (($dirty & 14) == 4) | (($dirty & 112) == 32);
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.darkdeveloper.kawaiianimes.ui.auth.DesktopWelcomeScreenKt$DesktopWelcomeScreen$2$1
                    /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                    private Boolean m876invokeZmokQxo(Object event) {
                        boolean z;
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (!KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(event), KeyEventType.Companion.getKeyDown-CS__XNY())) {
                            return Boolean.FALSE;
                        }
                        long j = KeyEvent_desktopKt.getKey-ZmokQxo(event);
                        if (!Key.equals-impl0(j, Key.Companion.getDirectionUp-EK5gGoQ())) {
                            if (!Key.equals-impl0(j, Key.Companion.getDirectionDown-EK5gGoQ())) {
                                if (!Key.equals-impl0(j, Key.Companion.getTab-EK5gGoQ())) {
                                    if (Key.equals-impl0(j, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getNumPadEnter-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getSpacebar-EK5gGoQ())) {
                                        if (DesktopWelcomeScreenKt.DesktopWelcomeScreen$lambda$1(focused$delegate) == 0) {
                                            function0.invoke();
                                        } else {
                                            function1.invoke();
                                        }
                                        z = true;
                                    } else if (Key.equals-impl0(j, Key.Companion.getL-EK5gGoQ())) {
                                        function0.invoke();
                                        z = true;
                                    } else if (Key.equals-impl0(j, Key.Companion.getC-EK5gGoQ())) {
                                        function1.invoke();
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                } else {
                                    focused$delegate.setIntValue(DesktopWelcomeScreenKt.DesktopWelcomeScreen$lambda$1(focused$delegate) == 0 ? 1 : 0);
                                    z = true;
                                }
                            } else {
                                focused$delegate.setIntValue(1);
                                z = true;
                            }
                        } else {
                            focused$delegate.setIntValue(0);
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    }

                    /* JADX WARN: Code duplicated, block: B:34:0x0108  */
                    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        boolean z;
                        Object obj9 = ((KeyEvent) p1).unbox-impl();
                        Intrinsics.checkNotNullParameter(obj9, "event");
                        if (KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(obj9), KeyEventType.Companion.getKeyDown-CS__XNY())) {
                            long j = KeyEvent_desktopKt.getKey-ZmokQxo(obj9);
                            if (Key.equals-impl0(j, Key.Companion.getDirectionUp-EK5gGoQ())) {
                                focused$delegate.setIntValue(0);
                                z = true;
                            } else if (Key.equals-impl0(j, Key.Companion.getDirectionDown-EK5gGoQ())) {
                                focused$delegate.setIntValue(1);
                                z = true;
                            } else if (Key.equals-impl0(j, Key.Companion.getTab-EK5gGoQ())) {
                                focused$delegate.setIntValue(DesktopWelcomeScreenKt.DesktopWelcomeScreen$lambda$1(focused$delegate) == 0 ? 1 : 0);
                                z = true;
                            } else if (Key.equals-impl0(j, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getNumPadEnter-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getSpacebar-EK5gGoQ())) {
                                if (DesktopWelcomeScreenKt.DesktopWelcomeScreen$lambda$1(focused$delegate) == 0) {
                                    function0.invoke();
                                } else {
                                    function1.invoke();
                                }
                                z = true;
                            } else if (Key.equals-impl0(j, Key.Companion.getL-EK5gGoQ())) {
                                function0.invoke();
                                z = true;
                            } else if (Key.equals-impl0(j, Key.Companion.getC-EK5gGoQ())) {
                                function1.invoke();
                                z = true;
                            } else {
                                z = false;
                            }
                        } else {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    }
                };
                modifier = modifier;
                $composer2.updateRememberedValue(value$iv4);
                obj4 = value$iv4;
            } else {
                obj4 = it$iv4;
            }
            Modifier modifier$iv = KeyboardFocusGuardKt.keyboardFocusGuard(KeyInputModifierKt.onKeyEvent(modifier, (Function1) obj4), null, false, $composer2, 0, 3);
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 0);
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
            RowScope $this$DesktopWelcomeScreen_u24lambda_u246 = RowScopeInstance.INSTANCE;
            AuthBrandPanelKt.AuthBrandPanel(SizeKt.fillMaxHeight$default(RowScope.weight$default($this$DesktopWelcomeScreen_u24lambda_u246, Modifier.Companion, 1.1f, false, 2, (Object) null), 0.0f, 1, (Object) null), $composer2, 0, 0);
            Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(RowScope.weight$default($this$DesktopWelcomeScreen_u24lambda_u246, Modifier.Companion, 0.9f, false, 2, (Object) null), 0.0f, 1, (Object) null);
            Object objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object value$iv5 = DesktopWelcomeScreenKt::DesktopWelcomeScreen$lambda$6$0$0;
                modifierFillMaxHeight$default = modifierFillMaxHeight$default;
                $composer2.updateRememberedValue(value$iv5);
                obj5 = value$iv5;
            } else {
                obj5 = objRememberedValue;
            }
            Modifier modifier$iv2 = DrawModifierKt.drawBehind(modifierFillMaxHeight$default, (Function1) obj5);
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv2);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            Modifier modifier2 = SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(400.0f));
            boolean invalid$iv3 = $composer2.changedInstance(entrance);
            Object it$iv5 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv6 = (v1) -> {
                    return DesktopWelcomeScreen$lambda$6$1$0$0(r0, v1);
                };
                modifier2 = modifier2;
                $composer2.updateRememberedValue(value$iv6);
                obj6 = value$iv6;
            } else {
                obj6 = it$iv5;
            }
            Modifier modifier$iv3 = GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj6);
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 6);
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
            Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv3);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, Integer.valueOf(compositeKeyHash$iv$iv3), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk("Empecemos", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(34), (FontStyle) null, FontWeight.Companion.getBlack(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597830, 0, 262058);
            TextKt.Text-Nvy7gAk("Entra o crea tu cuenta para guardar favoritos, retomar donde lo dejaste y sincronizar tus listas.", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.58f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24966, 0, 262122);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), $composer2, 6);
            String str = "Iniciar sesión";
            String str2 = "Ya tengo una cuenta";
            boolean z = true;
            boolean z2 = DesktopWelcomeScreen$lambda$1(focused$delegate) == 0;
            Object it$iv6 = $composer2.rememberedValue();
            if (it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv7 = () -> {
                    return DesktopWelcomeScreen$lambda$6$1$1$0$0(r0);
                };
                str = "Iniciar sesión";
                str2 = "Ya tengo una cuenta";
                z = true;
                z2 = z2;
                $composer2.updateRememberedValue(value$iv7);
                obj7 = value$iv7;
            } else {
                obj7 = it$iv6;
            }
            WelcomeButton(str, str2, z, z2, (Function0) obj7, function0, $composer2, 25014 | (458752 & ($dirty << 15)));
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer2, 6);
            String str3 = "Crear cuenta";
            String str4 = "Es gratis y toma un minuto";
            boolean z3 = false;
            boolean z4 = DesktopWelcomeScreen$lambda$1(focused$delegate) == 1;
            Object it$iv7 = $composer2.rememberedValue();
            if (it$iv7 == Composer.Companion.getEmpty()) {
                Object value$iv8 = () -> {
                    return DesktopWelcomeScreen$lambda$6$1$1$1$0(r0);
                };
                str3 = "Crear cuenta";
                str4 = "Es gratis y toma un minuto";
                z3 = false;
                z4 = z4;
                $composer2.updateRememberedValue(value$iv8);
                obj8 = value$iv8;
            } else {
                obj8 = it$iv7;
            }
            WelcomeButton(str3, str4, z3, z4, (Function0) obj8, function1, $composer2, 25014 | (458752 & ($dirty << 12)));
            $composer2.endNode();
            $composer2.endNode();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                return DesktopWelcomeScreen$lambda$7(r1, r2, r3, v3, v4);
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int DesktopWelcomeScreen$lambda$1(MutableIntState $focused$delegate) {
        return ((IntState) $focused$delegate).getIntValue();
    }

    private static final Unit DesktopWelcomeScreen$lambda$6$0$0(DrawScope $this$drawBehind) {
        Intrinsics.checkNotNullParameter($this$drawBehind, "$this$drawBehind");
        long j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.06f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
        long v1$iv$iv = Float.floatToRawIntBits(0.0f);
        long v2$iv$iv = Float.floatToRawIntBits(0.0f);
        long j2 = Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
        float val2$iv$iv = Float.intBitsToFloat((int) $this$drawBehind.getSize-NH-jbRc());
        long v1$iv$iv2 = Float.floatToRawIntBits(0.0f);
        long v2$iv$iv2 = Float.floatToRawIntBits(val2$iv$iv);
        DrawScope.drawLine-NGM6Ib0$default($this$drawBehind, j, j2, Offset.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L)), $this$drawBehind.toPx-0680j_4(Dp.constructor-impl(1.0f)), 0, (PathEffect) null, 0.0f, (ColorFilter) null, 0, 496, (Object) null);
        return Unit.INSTANCE;
    }

    private static final Unit DesktopWelcomeScreen$lambda$6$1$0$0(Animatable $entrance, GraphicsLayerScope $this$graphicsLayer) {
        Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
        $this$graphicsLayer.setAlpha(((Number) $entrance.getValue()).floatValue());
        $this$graphicsLayer.setTranslationY((1.0f - ((Number) $entrance.getValue()).floatValue()) * ENTRANCE_RISE_PX);
        return Unit.INSTANCE;
    }

    private static final Unit DesktopWelcomeScreen$lambda$6$1$1$0$0(MutableIntState $focused$delegate) {
        $focused$delegate.setIntValue(0);
        return Unit.INSTANCE;
    }

    private static final Unit DesktopWelcomeScreen$lambda$6$1$1$1$0(MutableIntState $focused$delegate) {
        $focused$delegate.setIntValue(1);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -2081645076, startOffset = 6173, endOffset = 7685)
    @Composable
    private static final void WelcomeButton(String label, String caption, boolean primary, boolean focused, Function0<Unit> function0, Function0<Unit> function1, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Modifier modifierBackground$default;
        Object obj3;
        Composer $composer2 = $composer.startRestartGroup(-2081645076);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(label) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(caption) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(primary) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(focused) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 131072 : 65536;
        }
        if (!$composer2.shouldExecute(($dirty & 74899) != 74898, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2081645076, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.auth.WelcomeButton (DesktopWelcomeScreen.kt:149)");
            }
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = InteractionSourceKt.MutableInteractionSource();
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            InteractionSource interactionSource = (MutableInteractionSource) obj;
            State hovered$delegate = HoverInteractionKt.collectIsHoveredAsState(interactionSource, $composer2, 6);
            Boolean boolValueOf = Boolean.valueOf(WelcomeButton$lambda$1(hovered$delegate));
            boolean invalid$iv = $composer2.changed(hovered$delegate) | (($dirty & 57344) == 16384);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = (Function2) new DesktopWelcomeScreenKt$WelcomeButton$1$1(function0, hovered$delegate, null);
                boolValueOf = boolValueOf;
                $composer2.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            EffectsKt.LaunchedEffect(boolValueOf, (Function2) obj2, $composer2, 0);
            State ring$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(focused ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getTransparent-0d7_KjU(), AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "welcomeRing", (Function1) null, $composer2, 432, 8);
            if (primary) {
                Modifier modifier = Modifier.Companion;
                float f = focused ? Dp.constructor-impl(26.0f) : Dp.constructor-impl(14.0f);
                Shape shape = ButtonShape;
                DesktopColors desktopColors = DesktopColors.INSTANCE;
                long jM960getBrand0d7_KjU = DesktopColors.m960getBrand0d7_KjU();
                DesktopColors desktopColors2 = DesktopColors.INSTANCE;
                Modifier modifierClip = ClipKt.clip(ShadowKt.shadow-s4CzXII$default(modifier, f, shape, false, jM960getBrand0d7_KjU, DesktopColors.m960getBrand0d7_KjU(), 4, (Object) null), ButtonShape);
                Brush.Companion companion = Brush.Companion;
                DesktopColors desktopColors3 = DesktopColors.INSTANCE;
                modifierBackground$default = BackgroundKt.background$default(modifierClip, Brush.Companion.horizontalGradient-8A-3gB4$default(companion, CollectionsKt.listOf(new Color[]{Color.box-impl(DesktopColors.m960getBrand0d7_KjU()), Color.box-impl(ButtonGlow)}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null);
            } else {
                modifierBackground$default = BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, ButtonShape), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), focused ? 0.12f : 0.07f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
            }
            Modifier background = modifierBackground$default;
            Modifier modifierHoverable$default = HoverableKt.hoverable$default(BorderKt.border-xT4_qwU(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null).then(background), Dp.constructor-impl(2.0f), WelcomeButton$lambda$3(ring$delegate), ButtonShape), interactionSource, false, 2, (Object) null);
            Object objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object value$iv3 = InteractionSourceKt.MutableInteractionSource();
                modifierHoverable$default = modifierHoverable$default;
                $composer2.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = objRememberedValue;
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-O2vRcR0$default(modifierHoverable$default, (MutableInteractionSource) obj3, (Indication) null, false, (String) null, (Role) null, function1, 28, (Object) null), Dp.constructor-impl(ENTRANCE_RISE_PX), Dp.constructor-impl(16.0f));
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(2.0f));
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 6);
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
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk(label, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(17), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597824 | (14 & $dirty), 0, 262058);
            TextKt.Text-Nvy7gAk(caption, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), primary ? 0.82f : 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24576 | (14 & ($dirty >> 3)), 0, 262122);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                return WelcomeButton$lambda$6(r1, r2, r3, r4, r5, r6, r7, v7, v8);
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean WelcomeButton$lambda$1(State<Boolean> state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    private static final long WelcomeButton$lambda$3(State<Color> state) {
        return ((Color) state.getValue()).unbox-impl();
    }
}
