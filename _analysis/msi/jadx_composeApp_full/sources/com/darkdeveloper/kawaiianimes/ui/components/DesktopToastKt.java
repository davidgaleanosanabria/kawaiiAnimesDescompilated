package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.Indication;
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
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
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
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DesktopToast.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/DesktopToastKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000H\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\u001ag\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H\u0007b\u0002\b\u000fb\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012¢\u0006\u0002\u0010\u000e\u001aG\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H\u0003b\u0002\b\u000fb\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012¢\u0006\u0002\u0010\u0016\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0017\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0018\u001a\u00020\u0019X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001a\u001a\u00020\u0019X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001b²\u0006\n\u0010\u001c\u001a\u00020\u001dX\u008a\u008e\u0002²\u0006\f\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u008a\u008e\u0002"}, d2 = {"CardShape", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "DesktopToast", "", "message", "", "onDismiss", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "durationMs", "", "actionLabel", "onAction", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;JLjava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "ToastCard", "content", "Lcom/darkdeveloper/kawaiianimes/ui/components/DesktopToastContent;", "(Lcom/darkdeveloper/kawaiianimes/ui/components/DesktopToastContent;JLjava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "DEFAULT_DURATION_MS", "ENTER_MS", "", "EXIT_MS", "KawaiiAnimesKMP:composeApp", "visible", ""})
@SourceDebugExtension({"SMAP\nDesktopToast.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopToast.kt\ncom/darkdeveloper/kawaiianimes/ui/components/DesktopToastKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,173:1\n1047#2,6:174\n1047#2,6:180\n1047#2,6:186\n1047#2,6:192\n1047#2,6:229\n1047#2,6:235\n1047#2,6:245\n1047#2,6:251\n1047#2,6:257\n1047#2,6:263\n1047#2,6:336\n1047#2,6:414\n1047#2,6:473\n70#3:198\n68#3,8:199\n77#3:244\n70#3:273\n67#3,9:274\n70#3:342\n68#3,8:343\n77#3:377\n70#3:426\n67#3,9:427\n77#3:461\n77#3:465\n81#4,6:207\n88#4,6:222\n96#4:243\n81#4,6:283\n88#4,6:298\n81#4,6:313\n88#4,6:328\n81#4,6:351\n88#4,6:366\n96#4:376\n81#4,6:388\n88#4,6:403\n96#4:412\n96#4:423\n81#4,6:436\n88#4,6:451\n96#4:460\n96#4:464\n402#5,9:213\n411#5:228\n412#5,2:241\n402#5,9:289\n411#5:304\n402#5,9:319\n411#5:334\n402#5,9:357\n411#5:372\n412#5,2:374\n402#5,9:394\n411#5,3:409\n412#5,2:421\n402#5,9:442\n411#5,3:457\n412#5,2:462\n142#6:269\n142#6:270\n142#6:271\n142#6:272\n142#6:305\n142#6:306\n142#6:335\n142#6:373\n142#6:378\n142#6:420\n142#6:425\n142#6:479\n99#7,6:307\n106#7:424\n87#8:379\n85#8,8:380\n94#8:413\n85#9:466\n117#9,2:467\n85#9:469\n117#9,2:470\n1#10:472\n*S KotlinDebug\n*F\n+ 1 DesktopToast.kt\ncom/darkdeveloper/kawaiianimes/ui/components/DesktopToastKt\n*L\n61#1:174,6\n63#1:180,6\n64#1:186,6\n66#1:192,6\n83#1:229,6\n86#1:235,6\n102#1:245,6\n103#1:251,6\n104#1:257,6\n107#1:263,6\n128#1:336,6\n153#1:414,6\n90#1:473,6\n79#1:198\n79#1:199,8\n79#1:244\n111#1:273\n111#1:274,9\n125#1:342\n125#1:343,8\n125#1:377\n158#1:426\n158#1:427,9\n158#1:461\n111#1:465\n79#1:207,6\n79#1:222,6\n79#1:243\n111#1:283,6\n111#1:298,6\n120#1:313,6\n120#1:328,6\n125#1:351,6\n125#1:366,6\n125#1:376\n138#1:388,6\n138#1:403,6\n138#1:412\n120#1:423\n158#1:436,6\n158#1:451,6\n158#1:460\n111#1:464\n79#1:213,9\n79#1:228\n79#1:241,2\n111#1:289,9\n111#1:304\n120#1:319,9\n120#1:334\n125#1:357,9\n125#1:372\n125#1:374,2\n138#1:394,9\n138#1:409,3\n120#1:421,2\n158#1:442,9\n158#1:457,3\n111#1:462,2\n113#1:269\n114#1:270\n115#1:271\n118#1:272\n121#1:305\n122#1:306\n127#1:335\n136#1:373\n138#1:378\n154#1:420\n162#1:425\n52#1:479\n120#1:307,6\n120#1:424\n138#1:379\n138#1:380,8\n138#1:413\n63#1:466\n63#1:467,2\n64#1:469\n64#1:470,2\n*E\n"})
public final class DesktopToastKt {
    private static final RoundedCornerShape CardShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(18.0f));
    private static final long DEFAULT_DURATION_MS = 2800;
    private static final int ENTER_MS = 260;
    private static final int EXIT_MS = 220;

    private static final Unit DesktopToast$lambda$9(String $message, Function0 $onDismiss, Modifier $modifier, long $durationMs, String $actionLabel, Function0 $onAction, int $$changed, int $$default, Composer $composer, int $force) {
        DesktopToast($message, $onDismiss, $modifier, $durationMs, $actionLabel, $onAction, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit ToastCard$lambda$5(DesktopToastContent $content, long $durationMs, String $actionLabel, Function0 $onAction, int $$changed, Composer $composer, int $force) {
        ToastCard($content, $durationMs, $actionLabel, $onAction, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0248  */
    /* JADX WARN: Code duplicated, block: B:103:0x025a  */
    /* JADX WARN: Code duplicated, block: B:105:0x0265  */
    /* JADX WARN: Code duplicated, block: B:109:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:112:0x030f  */
    /* JADX WARN: Code duplicated, block: B:113:0x031b  */
    /* JADX WARN: Code duplicated, block: B:116:0x0392  */
    /* JADX WARN: Code duplicated, block: B:119:0x039e  */
    /* JADX WARN: Code duplicated, block: B:122:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:123:0x0400  */
    /* JADX WARN: Code duplicated, block: B:126:0x045e  */
    /* JADX WARN: Code duplicated, block: B:127:0x0489  */
    /* JADX WARN: Code duplicated, block: B:131:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:134:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:137:0x050f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x008a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0092  */
    /* JADX WARN: Code duplicated, block: B:31:0x009b  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:38:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:43:0x00db  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:51:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:53:0x010c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0111  */
    /* JADX WARN: Code duplicated, block: B:58:0x0122  */
    /* JADX WARN: Code duplicated, block: B:59:0x0126  */
    /* JADX WARN: Code duplicated, block: B:62:0x0133  */
    /* JADX WARN: Code duplicated, block: B:64:0x013a  */
    /* JADX WARN: Code duplicated, block: B:67:0x0149  */
    /* JADX WARN: Code duplicated, block: B:70:0x0155  */
    /* JADX WARN: Code duplicated, block: B:73:0x0160  */
    /* JADX WARN: Code duplicated, block: B:75:0x0176  */
    /* JADX WARN: Code duplicated, block: B:76:0x018b  */
    /* JADX WARN: Code duplicated, block: B:80:0x019b  */
    /* JADX WARN: Code duplicated, block: B:83:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:84:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:87:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:88:0x020b  */
    /* JADX WARN: Code duplicated, block: B:91:0x0223  */
    /* JADX WARN: Code duplicated, block: B:92:0x0227  */
    /* JADX WARN: Code duplicated, block: B:95:0x0234  */
    /* JADX WARN: Code duplicated, block: B:96:0x0238  */
    /* JADX WARN: Code duplicated, block: B:99:0x0244  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1636371527, startOffset = 2345, endOffset = 3857)
    @Composable
    public static final void DesktopToast(String message, Function0<Unit> function0, Modifier modifier, long durationMs, String actionLabel, Function0<Unit> function1, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Object it$iv;
        Object obj;
        State state;
        Object it$iv2;
        Object obj2;
        MutableState content$delegate;
        String str;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean invalid$iv;
        Object obj3;
        Function0 factory$iv$iv$iv;
        boolean z5;
        Modifier modifier2;
        EnterTransition enterTransitionFadeIn$default;
        FiniteAnimationSpec finiteAnimationSpecTween$default;
        Object objRememberedValue;
        Object obj4;
        EnterTransition enterTransitionPlus;
        ExitTransition exitTransitionFadeOut$default;
        FiniteAnimationSpec finiteAnimationSpecTween$default2;
        Object objRememberedValue2;
        Object obj5;
        Object it$iv3;
        Object obj6;
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        Composer $composer2 = $composer.startRestartGroup(1636371527);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(message) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 4) == 0) {
            if (($changed & 384) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 256 : 128;
            }
            if ((i & 8) != 0) {
                if (($changed & 3072) == 0) {
                    i4 = $dirty;
                    if ($composer2.changed(durationMs)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                }
                if ((i & 16) != 0) {
                    if (($changed & 24576) == 0) {
                        i6 = $dirty;
                        if ($composer2.changed(actionLabel)) {
                            i7 = 16384;
                        } else {
                            i7 = 8192;
                        }
                    }
                    if ((i & 32) != 0) {
                        if (($changed & 196608) == 0) {
                            i8 = $dirty;
                            if ($composer2.changedInstance(function1)) {
                                i9 = 131072;
                            } else {
                                i9 = 65536;
                            }
                        }
                        if (($dirty & 74899) != 74898) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 4) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 8) != 0) {
                                durationMs = 2800;
                            }
                            if ((i & 16) != 0) {
                                actionLabel = null;
                            }
                            if ((i & 32) != 0) {
                                it$iv3 = $composer2.rememberedValue();
                                if (it$iv3 == Composer.Companion.getEmpty()) {
                                    Object value$iv = DesktopToastKt::DesktopToast$lambda$0$0;
                                    $composer2.updateRememberedValue(value$iv);
                                    obj6 = value$iv;
                                } else {
                                    obj6 = it$iv3;
                                }
                                function1 = (Function0) obj6;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1636371527, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.DesktopToast (DesktopToast.kt:61)");
                            }
                            it$iv = $composer2.rememberedValue();
                            if (it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv2 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                                $composer2.updateRememberedValue(value$iv2);
                                obj = value$iv2;
                            } else {
                                obj = it$iv;
                            }
                            state = (MutableState) obj;
                            it$iv2 = $composer2.rememberedValue();
                            if (it$iv2 == Composer.Companion.getEmpty()) {
                                Object value$iv3 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                                $composer2.updateRememberedValue(value$iv3);
                                obj2 = value$iv3;
                            } else {
                                obj2 = it$iv2;
                            }
                            content$delegate = (MutableState) obj2;
                            str = message;
                            if (($dirty & 14) == 4) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (($dirty & 7168) == 2048) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            boolean z6 = z2 | z3;
                            if (($dirty & 112) == 32) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            invalid$iv = z6 | z4;
                            Object it$iv4 = $composer2.rememberedValue();
                            if (!invalid$iv || it$iv4 == Composer.Companion.getEmpty()) {
                                Object value$iv4 = (Function2) new DesktopToastKt$DesktopToast$2$1(message, durationMs, function0, state, content$delegate, null);
                                str = str;
                                $composer2.updateRememberedValue(value$iv4);
                                obj3 = value$iv4;
                            } else {
                                obj3 = it$iv4;
                            }
                            EffectsKt.LaunchedEffect(str, (Function2) obj3, $composer2, 14 & $dirty);
                            Modifier modifier$iv = SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null);
                            Alignment contentAlignment$iv = Alignment.Companion.getBottomCenter();
                            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                            factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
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
                            BoxScope boxScope = BoxScopeInstance.INSTANCE;
                            if (((Boolean) state.getValue()).booleanValue() || DesktopToast$lambda$5(content$delegate) == null) {
                                z5 = false;
                            } else {
                                z5 = true;
                            }
                            modifier2 = null;
                            enterTransitionFadeIn$default = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(ENTER_MS, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null);
                            finiteAnimationSpecTween$default = AnimationSpecKt.tween$default(ENTER_MS, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null);
                            objRememberedValue = $composer2.rememberedValue();
                            if (objRememberedValue == Composer.Companion.getEmpty()) {
                                boolean z7 = z5;
                                Object value$iv5 = (v0) -> {
                                    return DesktopToast$lambda$8$0$0(v0);
                                };
                                z5 = z7;
                                modifier2 = null;
                                enterTransitionFadeIn$default = enterTransitionFadeIn$default;
                                finiteAnimationSpecTween$default = finiteAnimationSpecTween$default;
                                $composer2.updateRememberedValue(value$iv5);
                                obj4 = value$iv5;
                            } else {
                                obj4 = objRememberedValue;
                            }
                            enterTransitionPlus = enterTransitionFadeIn$default.plus(EnterExitTransitionKt.slideInVertically(finiteAnimationSpecTween$default, (Function1) obj4)).plus(EnterExitTransitionKt.scaleIn-L8ZKh-E$default(AnimationSpecKt.spring$default(0.7f, 400.0f, (Object) null, 4, (Object) null), 0.92f, 0L, 4, (Object) null));
                            exitTransitionFadeOut$default = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null);
                            finiteAnimationSpecTween$default2 = AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null);
                            objRememberedValue2 = $composer2.rememberedValue();
                            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                                boolean z8 = z5;
                                Object value$iv6 = (v0) -> {
                                    return DesktopToast$lambda$8$1$0(v0);
                                };
                                z5 = z8;
                                modifier2 = null;
                                enterTransitionPlus = enterTransitionPlus;
                                exitTransitionFadeOut$default = exitTransitionFadeOut$default;
                                finiteAnimationSpecTween$default2 = finiteAnimationSpecTween$default2;
                                $composer2.updateRememberedValue(value$iv6);
                                obj5 = value$iv6;
                            } else {
                                obj5 = objRememberedValue2;
                            }
                            long j = durationMs;
                            String str2 = actionLabel;
                            Function0<Unit> function2 = function1;
                            AnimatedVisibilityKt.AnimatedVisibility(z5, modifier2, enterTransitionPlus, exitTransitionFadeOut$default.plus(EnterExitTransitionKt.slideOutVertically(finiteAnimationSpecTween$default2, (Function1) obj5)).plus(EnterExitTransitionKt.scaleOut-L8ZKh-E$default(AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null), 0.96f, 0L, 4, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-623265627, true, (v5, v6, v7) -> {
                                return DesktopToast$lambda$8$2(r7, r8, r9, r10, r11, v5, v6, v7);
                            }, $composer2, 54), $composer2, 199680, 18);
                            $composer2.endNode();
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Modifier modifier3 = modifier;
                            long j2 = durationMs;
                            String str3 = actionLabel;
                            Function0<Unit> function3 = function1;
                            scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                                return DesktopToast$lambda$9(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                            });
                        }
                    }
                    i8 = $dirty;
                    i9 = 196608;
                    $dirty = i8 | i9;
                    if (($dirty & 74899) != 74898) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 4) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 8) != 0) {
                            durationMs = 2800;
                        }
                        if ((i & 16) != 0) {
                            actionLabel = null;
                        }
                        if ((i & 32) != 0) {
                            it$iv3 = $composer2.rememberedValue();
                            if (it$iv3 == Composer.Companion.getEmpty()) {
                                Object value$iv7 = DesktopToastKt::DesktopToast$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv7);
                                obj6 = value$iv7;
                            } else {
                                obj6 = it$iv3;
                            }
                            function1 = (Function0) obj6;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1636371527, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.DesktopToast (DesktopToast.kt:61)");
                        }
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv8 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                            $composer2.updateRememberedValue(value$iv8);
                            obj = value$iv8;
                        } else {
                            obj = it$iv;
                        }
                        state = (MutableState) obj;
                        it$iv2 = $composer2.rememberedValue();
                        if (it$iv2 == Composer.Companion.getEmpty()) {
                            Object value$iv9 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                            $composer2.updateRememberedValue(value$iv9);
                            obj2 = value$iv9;
                        } else {
                            obj2 = it$iv2;
                        }
                        content$delegate = (MutableState) obj2;
                        str = message;
                        if (($dirty & 14) == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (($dirty & 7168) == 2048) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        boolean z9 = z2 | z3;
                        if (($dirty & 112) == 32) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        invalid$iv = z9 | z4;
                        Object it$iv5 = $composer2.rememberedValue();
                        if (invalid$iv) {
                            Object value$iv10 = (Function2) new DesktopToastKt$DesktopToast$2$1(message, durationMs, function0, state, content$delegate, null);
                            str = str;
                            $composer2.updateRememberedValue(value$iv10);
                            obj3 = value$iv10;
                        } else {
                            Object value$iv11 = (Function2) new DesktopToastKt$DesktopToast$2$1(message, durationMs, function0, state, content$delegate, null);
                            str = str;
                            $composer2.updateRememberedValue(value$iv11);
                            obj3 = value$iv11;
                        }
                        EffectsKt.LaunchedEffect(str, (Function2) obj3, $composer2, 14 & $dirty);
                        Modifier modifier$iv2 = SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null);
                        Alignment contentAlignment$iv2 = Alignment.Companion.getBottomCenter();
                        MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                        int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                        factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            $composer2.createNode(factory$iv$iv$iv);
                        } else {
                            $composer2.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                        BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                        if (((Boolean) state.getValue()).booleanValue()) {
                            z5 = false;
                        } else {
                            z5 = false;
                        }
                        modifier2 = null;
                        enterTransitionFadeIn$default = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(ENTER_MS, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null);
                        finiteAnimationSpecTween$default = AnimationSpecKt.tween$default(ENTER_MS, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null);
                        objRememberedValue = $composer2.rememberedValue();
                        if (objRememberedValue == Composer.Companion.getEmpty()) {
                            boolean z10 = z5;
                            Object value$iv12 = (v0) -> {
                                return DesktopToast$lambda$8$0$0(v0);
                            };
                            z5 = z10;
                            modifier2 = null;
                            enterTransitionFadeIn$default = enterTransitionFadeIn$default;
                            finiteAnimationSpecTween$default = finiteAnimationSpecTween$default;
                            $composer2.updateRememberedValue(value$iv12);
                            obj4 = value$iv12;
                        } else {
                            obj4 = objRememberedValue;
                        }
                        enterTransitionPlus = enterTransitionFadeIn$default.plus(EnterExitTransitionKt.slideInVertically(finiteAnimationSpecTween$default, (Function1) obj4)).plus(EnterExitTransitionKt.scaleIn-L8ZKh-E$default(AnimationSpecKt.spring$default(0.7f, 400.0f, (Object) null, 4, (Object) null), 0.92f, 0L, 4, (Object) null));
                        exitTransitionFadeOut$default = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null);
                        finiteAnimationSpecTween$default2 = AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null);
                        objRememberedValue2 = $composer2.rememberedValue();
                        if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                            boolean z11 = z5;
                            Object value$iv13 = (v0) -> {
                                return DesktopToast$lambda$8$1$0(v0);
                            };
                            z5 = z11;
                            modifier2 = null;
                            enterTransitionPlus = enterTransitionPlus;
                            exitTransitionFadeOut$default = exitTransitionFadeOut$default;
                            finiteAnimationSpecTween$default2 = finiteAnimationSpecTween$default2;
                            $composer2.updateRememberedValue(value$iv13);
                            obj5 = value$iv13;
                        } else {
                            obj5 = objRememberedValue2;
                        }
                        long j3 = durationMs;
                        String str4 = actionLabel;
                        Function0<Unit> function4 = function1;
                        AnimatedVisibilityKt.AnimatedVisibility(z5, modifier2, enterTransitionPlus, exitTransitionFadeOut$default.plus(EnterExitTransitionKt.slideOutVertically(finiteAnimationSpecTween$default2, (Function1) obj5)).plus(EnterExitTransitionKt.scaleOut-L8ZKh-E$default(AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null), 0.96f, 0L, 4, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-623265627, true, (v5, v6, v7) -> {
                            return DesktopToast$lambda$8$2(r7, r8, r9, r10, r11, v5, v6, v7);
                        }, $composer2, 54), $composer2, 199680, 18);
                        $composer2.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier4 = modifier;
                        long j4 = durationMs;
                        String str5 = actionLabel;
                        Function0<Unit> function5 = function1;
                        scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                            return DesktopToast$lambda$9(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                        });
                    }
                }
                i6 = $dirty;
                i7 = 24576;
                $dirty = i6 | i7;
                if ((i & 32) != 0) {
                    if (($changed & 196608) == 0) {
                        i8 = $dirty;
                        if ($composer2.changedInstance(function1)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                    }
                    if (($dirty & 74899) != 74898) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 4) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 8) != 0) {
                            durationMs = 2800;
                        }
                        if ((i & 16) != 0) {
                            actionLabel = null;
                        }
                        if ((i & 32) != 0) {
                            it$iv3 = $composer2.rememberedValue();
                            if (it$iv3 == Composer.Companion.getEmpty()) {
                                Object value$iv14 = DesktopToastKt::DesktopToast$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv14);
                                obj6 = value$iv14;
                            } else {
                                obj6 = it$iv3;
                            }
                            function1 = (Function0) obj6;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1636371527, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.DesktopToast (DesktopToast.kt:61)");
                        }
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv15 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                            $composer2.updateRememberedValue(value$iv15);
                            obj = value$iv15;
                        } else {
                            obj = it$iv;
                        }
                        state = (MutableState) obj;
                        it$iv2 = $composer2.rememberedValue();
                        if (it$iv2 == Composer.Companion.getEmpty()) {
                            Object value$iv16 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                            $composer2.updateRememberedValue(value$iv16);
                            obj2 = value$iv16;
                        } else {
                            obj2 = it$iv2;
                        }
                        content$delegate = (MutableState) obj2;
                        str = message;
                        if (($dirty & 14) == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (($dirty & 7168) == 2048) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        boolean z12 = z2 | z3;
                        if (($dirty & 112) == 32) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        invalid$iv = z12 | z4;
                        Object it$iv6 = $composer2.rememberedValue();
                        if (invalid$iv) {
                            Object value$iv17 = (Function2) new DesktopToastKt$DesktopToast$2$1(message, durationMs, function0, state, content$delegate, null);
                            str = str;
                            $composer2.updateRememberedValue(value$iv17);
                            obj3 = value$iv17;
                        } else {
                            Object value$iv18 = (Function2) new DesktopToastKt$DesktopToast$2$1(message, durationMs, function0, state, content$delegate, null);
                            str = str;
                            $composer2.updateRememberedValue(value$iv18);
                            obj3 = value$iv18;
                        }
                        EffectsKt.LaunchedEffect(str, (Function2) obj3, $composer2, 14 & $dirty);
                        Modifier modifier$iv3 = SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null);
                        Alignment contentAlignment$iv3 = Alignment.Companion.getBottomCenter();
                        MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
                        int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                        factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            $composer2.createNode(factory$iv$iv$iv);
                        } else {
                            $composer2.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, Integer.valueOf(compositeKeyHash$iv$iv3), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                        BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
                        if (((Boolean) state.getValue()).booleanValue()) {
                            z5 = false;
                        } else {
                            z5 = false;
                        }
                        modifier2 = null;
                        enterTransitionFadeIn$default = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(ENTER_MS, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null);
                        finiteAnimationSpecTween$default = AnimationSpecKt.tween$default(ENTER_MS, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null);
                        objRememberedValue = $composer2.rememberedValue();
                        if (objRememberedValue == Composer.Companion.getEmpty()) {
                            boolean z13 = z5;
                            Object value$iv19 = (v0) -> {
                                return DesktopToast$lambda$8$0$0(v0);
                            };
                            z5 = z13;
                            modifier2 = null;
                            enterTransitionFadeIn$default = enterTransitionFadeIn$default;
                            finiteAnimationSpecTween$default = finiteAnimationSpecTween$default;
                            $composer2.updateRememberedValue(value$iv19);
                            obj4 = value$iv19;
                        } else {
                            obj4 = objRememberedValue;
                        }
                        enterTransitionPlus = enterTransitionFadeIn$default.plus(EnterExitTransitionKt.slideInVertically(finiteAnimationSpecTween$default, (Function1) obj4)).plus(EnterExitTransitionKt.scaleIn-L8ZKh-E$default(AnimationSpecKt.spring$default(0.7f, 400.0f, (Object) null, 4, (Object) null), 0.92f, 0L, 4, (Object) null));
                        exitTransitionFadeOut$default = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null);
                        finiteAnimationSpecTween$default2 = AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null);
                        objRememberedValue2 = $composer2.rememberedValue();
                        if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                            boolean z14 = z5;
                            Object value$iv110 = (v0) -> {
                                return DesktopToast$lambda$8$1$0(v0);
                            };
                            z5 = z14;
                            modifier2 = null;
                            enterTransitionPlus = enterTransitionPlus;
                            exitTransitionFadeOut$default = exitTransitionFadeOut$default;
                            finiteAnimationSpecTween$default2 = finiteAnimationSpecTween$default2;
                            $composer2.updateRememberedValue(value$iv110);
                            obj5 = value$iv110;
                        } else {
                            obj5 = objRememberedValue2;
                        }
                        long j5 = durationMs;
                        String str6 = actionLabel;
                        Function0<Unit> function6 = function1;
                        AnimatedVisibilityKt.AnimatedVisibility(z5, modifier2, enterTransitionPlus, exitTransitionFadeOut$default.plus(EnterExitTransitionKt.slideOutVertically(finiteAnimationSpecTween$default2, (Function1) obj5)).plus(EnterExitTransitionKt.scaleOut-L8ZKh-E$default(AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null), 0.96f, 0L, 4, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-623265627, true, (v5, v6, v7) -> {
                            return DesktopToast$lambda$8$2(r7, r8, r9, r10, r11, v5, v6, v7);
                        }, $composer2, 54), $composer2, 199680, 18);
                        $composer2.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier5 = modifier;
                        long j6 = durationMs;
                        String str7 = actionLabel;
                        Function0<Unit> function7 = function1;
                        scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                            return DesktopToast$lambda$9(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                        });
                    }
                }
                i8 = $dirty;
                i9 = 196608;
                $dirty = i8 | i9;
                if (($dirty & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 4) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 8) != 0) {
                        durationMs = 2800;
                    }
                    if ((i & 16) != 0) {
                        actionLabel = null;
                    }
                    if ((i & 32) != 0) {
                        it$iv3 = $composer2.rememberedValue();
                        if (it$iv3 == Composer.Companion.getEmpty()) {
                            Object value$iv111 = DesktopToastKt::DesktopToast$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv111);
                            obj6 = value$iv111;
                        } else {
                            obj6 = it$iv3;
                        }
                        function1 = (Function0) obj6;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1636371527, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.DesktopToast (DesktopToast.kt:61)");
                    }
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv112 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv112);
                        obj = value$iv112;
                    } else {
                        obj = it$iv;
                    }
                    state = (MutableState) obj;
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv113 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv113);
                        obj2 = value$iv113;
                    } else {
                        obj2 = it$iv2;
                    }
                    content$delegate = (MutableState) obj2;
                    str = message;
                    if (($dirty & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (($dirty & 7168) == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean z15 = z2 | z3;
                    if (($dirty & 112) == 32) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    invalid$iv = z15 | z4;
                    Object it$iv7 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        Object value$iv114 = (Function2) new DesktopToastKt$DesktopToast$2$1(message, durationMs, function0, state, content$delegate, null);
                        str = str;
                        $composer2.updateRememberedValue(value$iv114);
                        obj3 = value$iv114;
                    } else {
                        Object value$iv115 = (Function2) new DesktopToastKt$DesktopToast$2$1(message, durationMs, function0, state, content$delegate, null);
                        str = str;
                        $composer2.updateRememberedValue(value$iv115);
                        obj3 = value$iv115;
                    }
                    EffectsKt.LaunchedEffect(str, (Function2) obj3, $composer2, 14 & $dirty);
                    Modifier modifier$iv4 = SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null);
                    Alignment contentAlignment$iv4 = Alignment.Companion.getBottomCenter();
                    MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
                    int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
                    factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, Integer.valueOf(compositeKeyHash$iv$iv4), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                    BoxScope boxScope4 = BoxScopeInstance.INSTANCE;
                    if (((Boolean) state.getValue()).booleanValue()) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    modifier2 = null;
                    enterTransitionFadeIn$default = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(ENTER_MS, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null);
                    finiteAnimationSpecTween$default = AnimationSpecKt.tween$default(ENTER_MS, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null);
                    objRememberedValue = $composer2.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        boolean z16 = z5;
                        Object value$iv116 = (v0) -> {
                            return DesktopToast$lambda$8$0$0(v0);
                        };
                        z5 = z16;
                        modifier2 = null;
                        enterTransitionFadeIn$default = enterTransitionFadeIn$default;
                        finiteAnimationSpecTween$default = finiteAnimationSpecTween$default;
                        $composer2.updateRememberedValue(value$iv116);
                        obj4 = value$iv116;
                    } else {
                        obj4 = objRememberedValue;
                    }
                    enterTransitionPlus = enterTransitionFadeIn$default.plus(EnterExitTransitionKt.slideInVertically(finiteAnimationSpecTween$default, (Function1) obj4)).plus(EnterExitTransitionKt.scaleIn-L8ZKh-E$default(AnimationSpecKt.spring$default(0.7f, 400.0f, (Object) null, 4, (Object) null), 0.92f, 0L, 4, (Object) null));
                    exitTransitionFadeOut$default = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null);
                    finiteAnimationSpecTween$default2 = AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null);
                    objRememberedValue2 = $composer2.rememberedValue();
                    if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                        boolean z17 = z5;
                        Object value$iv117 = (v0) -> {
                            return DesktopToast$lambda$8$1$0(v0);
                        };
                        z5 = z17;
                        modifier2 = null;
                        enterTransitionPlus = enterTransitionPlus;
                        exitTransitionFadeOut$default = exitTransitionFadeOut$default;
                        finiteAnimationSpecTween$default2 = finiteAnimationSpecTween$default2;
                        $composer2.updateRememberedValue(value$iv117);
                        obj5 = value$iv117;
                    } else {
                        obj5 = objRememberedValue2;
                    }
                    long j7 = durationMs;
                    String str8 = actionLabel;
                    Function0<Unit> function8 = function1;
                    AnimatedVisibilityKt.AnimatedVisibility(z5, modifier2, enterTransitionPlus, exitTransitionFadeOut$default.plus(EnterExitTransitionKt.slideOutVertically(finiteAnimationSpecTween$default2, (Function1) obj5)).plus(EnterExitTransitionKt.scaleOut-L8ZKh-E$default(AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null), 0.96f, 0L, 4, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-623265627, true, (v5, v6, v7) -> {
                        return DesktopToast$lambda$8$2(r7, r8, r9, r10, r11, v5, v6, v7);
                    }, $composer2, 54), $composer2, 199680, 18);
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier6 = modifier;
                    long j8 = durationMs;
                    String str9 = actionLabel;
                    Function0<Unit> function9 = function1;
                    scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                        return DesktopToast$lambda$9(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                    });
                }
            }
            i4 = $dirty;
            i5 = 3072;
            $dirty = i4 | i5;
            if ((i & 16) != 0) {
                if (($changed & 24576) == 0) {
                    i6 = $dirty;
                    if ($composer2.changed(actionLabel)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                }
                if ((i & 32) != 0) {
                    if (($changed & 196608) == 0) {
                        i8 = $dirty;
                        if ($composer2.changedInstance(function1)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                    }
                    if (($dirty & 74899) != 74898) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 4) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 8) != 0) {
                            durationMs = 2800;
                        }
                        if ((i & 16) != 0) {
                            actionLabel = null;
                        }
                        if ((i & 32) != 0) {
                            it$iv3 = $composer2.rememberedValue();
                            if (it$iv3 == Composer.Companion.getEmpty()) {
                                Object value$iv118 = DesktopToastKt::DesktopToast$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv118);
                                obj6 = value$iv118;
                            } else {
                                obj6 = it$iv3;
                            }
                            function1 = (Function0) obj6;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1636371527, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.DesktopToast (DesktopToast.kt:61)");
                        }
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv119 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                            $composer2.updateRememberedValue(value$iv119);
                            obj = value$iv119;
                        } else {
                            obj = it$iv;
                        }
                        state = (MutableState) obj;
                        it$iv2 = $composer2.rememberedValue();
                        if (it$iv2 == Composer.Companion.getEmpty()) {
                            Object value$iv1110 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                            $composer2.updateRememberedValue(value$iv1110);
                            obj2 = value$iv1110;
                        } else {
                            obj2 = it$iv2;
                        }
                        content$delegate = (MutableState) obj2;
                        str = message;
                        if (($dirty & 14) == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (($dirty & 7168) == 2048) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        boolean z18 = z2 | z3;
                        if (($dirty & 112) == 32) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        invalid$iv = z18 | z4;
                        Object it$iv8 = $composer2.rememberedValue();
                        if (invalid$iv) {
                            Object value$iv1111 = (Function2) new DesktopToastKt$DesktopToast$2$1(message, durationMs, function0, state, content$delegate, null);
                            str = str;
                            $composer2.updateRememberedValue(value$iv1111);
                            obj3 = value$iv1111;
                        } else {
                            Object value$iv1112 = (Function2) new DesktopToastKt$DesktopToast$2$1(message, durationMs, function0, state, content$delegate, null);
                            str = str;
                            $composer2.updateRememberedValue(value$iv1112);
                            obj3 = value$iv1112;
                        }
                        EffectsKt.LaunchedEffect(str, (Function2) obj3, $composer2, 14 & $dirty);
                        Modifier modifier$iv5 = SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null);
                        Alignment contentAlignment$iv5 = Alignment.Companion.getBottomCenter();
                        MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv5, false);
                        int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv5);
                        factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            $composer2.createNode(factory$iv$iv$iv);
                        } else {
                            $composer2.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, Integer.valueOf(compositeKeyHash$iv$iv5), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv5, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                        BoxScope boxScope5 = BoxScopeInstance.INSTANCE;
                        if (((Boolean) state.getValue()).booleanValue()) {
                            z5 = false;
                        } else {
                            z5 = false;
                        }
                        modifier2 = null;
                        enterTransitionFadeIn$default = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(ENTER_MS, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null);
                        finiteAnimationSpecTween$default = AnimationSpecKt.tween$default(ENTER_MS, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null);
                        objRememberedValue = $composer2.rememberedValue();
                        if (objRememberedValue == Composer.Companion.getEmpty()) {
                            boolean z19 = z5;
                            Object value$iv1113 = (v0) -> {
                                return DesktopToast$lambda$8$0$0(v0);
                            };
                            z5 = z19;
                            modifier2 = null;
                            enterTransitionFadeIn$default = enterTransitionFadeIn$default;
                            finiteAnimationSpecTween$default = finiteAnimationSpecTween$default;
                            $composer2.updateRememberedValue(value$iv1113);
                            obj4 = value$iv1113;
                        } else {
                            obj4 = objRememberedValue;
                        }
                        enterTransitionPlus = enterTransitionFadeIn$default.plus(EnterExitTransitionKt.slideInVertically(finiteAnimationSpecTween$default, (Function1) obj4)).plus(EnterExitTransitionKt.scaleIn-L8ZKh-E$default(AnimationSpecKt.spring$default(0.7f, 400.0f, (Object) null, 4, (Object) null), 0.92f, 0L, 4, (Object) null));
                        exitTransitionFadeOut$default = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null);
                        finiteAnimationSpecTween$default2 = AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null);
                        objRememberedValue2 = $composer2.rememberedValue();
                        if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                            boolean z110 = z5;
                            Object value$iv1114 = (v0) -> {
                                return DesktopToast$lambda$8$1$0(v0);
                            };
                            z5 = z110;
                            modifier2 = null;
                            enterTransitionPlus = enterTransitionPlus;
                            exitTransitionFadeOut$default = exitTransitionFadeOut$default;
                            finiteAnimationSpecTween$default2 = finiteAnimationSpecTween$default2;
                            $composer2.updateRememberedValue(value$iv1114);
                            obj5 = value$iv1114;
                        } else {
                            obj5 = objRememberedValue2;
                        }
                        long j9 = durationMs;
                        String str10 = actionLabel;
                        Function0<Unit> function10 = function1;
                        AnimatedVisibilityKt.AnimatedVisibility(z5, modifier2, enterTransitionPlus, exitTransitionFadeOut$default.plus(EnterExitTransitionKt.slideOutVertically(finiteAnimationSpecTween$default2, (Function1) obj5)).plus(EnterExitTransitionKt.scaleOut-L8ZKh-E$default(AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null), 0.96f, 0L, 4, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-623265627, true, (v5, v6, v7) -> {
                            return DesktopToast$lambda$8$2(r7, r8, r9, r10, r11, v5, v6, v7);
                        }, $composer2, 54), $composer2, 199680, 18);
                        $composer2.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier7 = modifier;
                        long j10 = durationMs;
                        String str11 = actionLabel;
                        Function0<Unit> function11 = function1;
                        scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                            return DesktopToast$lambda$9(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                        });
                    }
                }
                i8 = $dirty;
                i9 = 196608;
                $dirty = i8 | i9;
                if (($dirty & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 4) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 8) != 0) {
                        durationMs = 2800;
                    }
                    if ((i & 16) != 0) {
                        actionLabel = null;
                    }
                    if ((i & 32) != 0) {
                        it$iv3 = $composer2.rememberedValue();
                        if (it$iv3 == Composer.Companion.getEmpty()) {
                            Object value$iv1115 = DesktopToastKt::DesktopToast$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv1115);
                            obj6 = value$iv1115;
                        } else {
                            obj6 = it$iv3;
                        }
                        function1 = (Function0) obj6;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1636371527, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.DesktopToast (DesktopToast.kt:61)");
                    }
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv1116 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv1116);
                        obj = value$iv1116;
                    } else {
                        obj = it$iv;
                    }
                    state = (MutableState) obj;
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv1117 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv1117);
                        obj2 = value$iv1117;
                    } else {
                        obj2 = it$iv2;
                    }
                    content$delegate = (MutableState) obj2;
                    str = message;
                    if (($dirty & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (($dirty & 7168) == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean z111 = z2 | z3;
                    if (($dirty & 112) == 32) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    invalid$iv = z111 | z4;
                    Object it$iv9 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        Object value$iv1118 = (Function2) new DesktopToastKt$DesktopToast$2$1(message, durationMs, function0, state, content$delegate, null);
                        str = str;
                        $composer2.updateRememberedValue(value$iv1118);
                        obj3 = value$iv1118;
                    } else {
                        Object value$iv1119 = (Function2) new DesktopToastKt$DesktopToast$2$1(message, durationMs, function0, state, content$delegate, null);
                        str = str;
                        $composer2.updateRememberedValue(value$iv1119);
                        obj3 = value$iv1119;
                    }
                    EffectsKt.LaunchedEffect(str, (Function2) obj3, $composer2, 14 & $dirty);
                    Modifier modifier$iv6 = SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null);
                    Alignment contentAlignment$iv6 = Alignment.Companion.getBottomCenter();
                    MeasurePolicy measurePolicy$iv6 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv6, false);
                    int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifier$iv6);
                    factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, Integer.valueOf(compositeKeyHash$iv$iv6), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv6, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                    BoxScope boxScope6 = BoxScopeInstance.INSTANCE;
                    if (((Boolean) state.getValue()).booleanValue()) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    modifier2 = null;
                    enterTransitionFadeIn$default = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(ENTER_MS, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null);
                    finiteAnimationSpecTween$default = AnimationSpecKt.tween$default(ENTER_MS, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null);
                    objRememberedValue = $composer2.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        boolean z112 = z5;
                        Object value$iv11110 = (v0) -> {
                            return DesktopToast$lambda$8$0$0(v0);
                        };
                        z5 = z112;
                        modifier2 = null;
                        enterTransitionFadeIn$default = enterTransitionFadeIn$default;
                        finiteAnimationSpecTween$default = finiteAnimationSpecTween$default;
                        $composer2.updateRememberedValue(value$iv11110);
                        obj4 = value$iv11110;
                    } else {
                        obj4 = objRememberedValue;
                    }
                    enterTransitionPlus = enterTransitionFadeIn$default.plus(EnterExitTransitionKt.slideInVertically(finiteAnimationSpecTween$default, (Function1) obj4)).plus(EnterExitTransitionKt.scaleIn-L8ZKh-E$default(AnimationSpecKt.spring$default(0.7f, 400.0f, (Object) null, 4, (Object) null), 0.92f, 0L, 4, (Object) null));
                    exitTransitionFadeOut$default = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null);
                    finiteAnimationSpecTween$default2 = AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null);
                    objRememberedValue2 = $composer2.rememberedValue();
                    if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                        boolean z113 = z5;
                        Object value$iv11111 = (v0) -> {
                            return DesktopToast$lambda$8$1$0(v0);
                        };
                        z5 = z113;
                        modifier2 = null;
                        enterTransitionPlus = enterTransitionPlus;
                        exitTransitionFadeOut$default = exitTransitionFadeOut$default;
                        finiteAnimationSpecTween$default2 = finiteAnimationSpecTween$default2;
                        $composer2.updateRememberedValue(value$iv11111);
                        obj5 = value$iv11111;
                    } else {
                        obj5 = objRememberedValue2;
                    }
                    long j11 = durationMs;
                    String str12 = actionLabel;
                    Function0<Unit> function12 = function1;
                    AnimatedVisibilityKt.AnimatedVisibility(z5, modifier2, enterTransitionPlus, exitTransitionFadeOut$default.plus(EnterExitTransitionKt.slideOutVertically(finiteAnimationSpecTween$default2, (Function1) obj5)).plus(EnterExitTransitionKt.scaleOut-L8ZKh-E$default(AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null), 0.96f, 0L, 4, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-623265627, true, (v5, v6, v7) -> {
                        return DesktopToast$lambda$8$2(r7, r8, r9, r10, r11, v5, v6, v7);
                    }, $composer2, 54), $composer2, 199680, 18);
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier8 = modifier;
                    long j12 = durationMs;
                    String str13 = actionLabel;
                    Function0<Unit> function13 = function1;
                    scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                        return DesktopToast$lambda$9(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                    });
                }
            }
            i6 = $dirty;
            i7 = 24576;
            $dirty = i6 | i7;
            if ((i & 32) != 0) {
                if (($changed & 196608) == 0) {
                    i8 = $dirty;
                    if ($composer2.changedInstance(function1)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                }
                if (($dirty & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 4) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 8) != 0) {
                        durationMs = 2800;
                    }
                    if ((i & 16) != 0) {
                        actionLabel = null;
                    }
                    if ((i & 32) != 0) {
                        it$iv3 = $composer2.rememberedValue();
                        if (it$iv3 == Composer.Companion.getEmpty()) {
                            Object value$iv11112 = DesktopToastKt::DesktopToast$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv11112);
                            obj6 = value$iv11112;
                        } else {
                            obj6 = it$iv3;
                        }
                        function1 = (Function0) obj6;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1636371527, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.DesktopToast (DesktopToast.kt:61)");
                    }
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv11113 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv11113);
                        obj = value$iv11113;
                    } else {
                        obj = it$iv;
                    }
                    state = (MutableState) obj;
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv11114 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv11114);
                        obj2 = value$iv11114;
                    } else {
                        obj2 = it$iv2;
                    }
                    content$delegate = (MutableState) obj2;
                    str = message;
                    if (($dirty & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (($dirty & 7168) == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean z114 = z2 | z3;
                    if (($dirty & 112) == 32) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    invalid$iv = z114 | z4;
                    Object it$iv10 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        Object value$iv11115 = (Function2) new DesktopToastKt$DesktopToast$2$1(message, durationMs, function0, state, content$delegate, null);
                        str = str;
                        $composer2.updateRememberedValue(value$iv11115);
                        obj3 = value$iv11115;
                    } else {
                        Object value$iv11116 = (Function2) new DesktopToastKt$DesktopToast$2$1(message, durationMs, function0, state, content$delegate, null);
                        str = str;
                        $composer2.updateRememberedValue(value$iv11116);
                        obj3 = value$iv11116;
                    }
                    EffectsKt.LaunchedEffect(str, (Function2) obj3, $composer2, 14 & $dirty);
                    Modifier modifier$iv7 = SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null);
                    Alignment contentAlignment$iv7 = Alignment.Companion.getBottomCenter();
                    MeasurePolicy measurePolicy$iv7 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv7, false);
                    int compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer2, modifier$iv7);
                    factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv7 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, Integer.valueOf(compositeKeyHash$iv$iv7), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv7, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
                    BoxScope boxScope7 = BoxScopeInstance.INSTANCE;
                    if (((Boolean) state.getValue()).booleanValue()) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    modifier2 = null;
                    enterTransitionFadeIn$default = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(ENTER_MS, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null);
                    finiteAnimationSpecTween$default = AnimationSpecKt.tween$default(ENTER_MS, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null);
                    objRememberedValue = $composer2.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        boolean z115 = z5;
                        Object value$iv11117 = (v0) -> {
                            return DesktopToast$lambda$8$0$0(v0);
                        };
                        z5 = z115;
                        modifier2 = null;
                        enterTransitionFadeIn$default = enterTransitionFadeIn$default;
                        finiteAnimationSpecTween$default = finiteAnimationSpecTween$default;
                        $composer2.updateRememberedValue(value$iv11117);
                        obj4 = value$iv11117;
                    } else {
                        obj4 = objRememberedValue;
                    }
                    enterTransitionPlus = enterTransitionFadeIn$default.plus(EnterExitTransitionKt.slideInVertically(finiteAnimationSpecTween$default, (Function1) obj4)).plus(EnterExitTransitionKt.scaleIn-L8ZKh-E$default(AnimationSpecKt.spring$default(0.7f, 400.0f, (Object) null, 4, (Object) null), 0.92f, 0L, 4, (Object) null));
                    exitTransitionFadeOut$default = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null);
                    finiteAnimationSpecTween$default2 = AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null);
                    objRememberedValue2 = $composer2.rememberedValue();
                    if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                        boolean z116 = z5;
                        Object value$iv11118 = (v0) -> {
                            return DesktopToast$lambda$8$1$0(v0);
                        };
                        z5 = z116;
                        modifier2 = null;
                        enterTransitionPlus = enterTransitionPlus;
                        exitTransitionFadeOut$default = exitTransitionFadeOut$default;
                        finiteAnimationSpecTween$default2 = finiteAnimationSpecTween$default2;
                        $composer2.updateRememberedValue(value$iv11118);
                        obj5 = value$iv11118;
                    } else {
                        obj5 = objRememberedValue2;
                    }
                    long j13 = durationMs;
                    String str14 = actionLabel;
                    Function0<Unit> function14 = function1;
                    AnimatedVisibilityKt.AnimatedVisibility(z5, modifier2, enterTransitionPlus, exitTransitionFadeOut$default.plus(EnterExitTransitionKt.slideOutVertically(finiteAnimationSpecTween$default2, (Function1) obj5)).plus(EnterExitTransitionKt.scaleOut-L8ZKh-E$default(AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null), 0.96f, 0L, 4, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-623265627, true, (v5, v6, v7) -> {
                        return DesktopToast$lambda$8$2(r7, r8, r9, r10, r11, v5, v6, v7);
                    }, $composer2, 54), $composer2, 199680, 18);
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier9 = modifier;
                    long j14 = durationMs;
                    String str15 = actionLabel;
                    Function0<Unit> function15 = function1;
                    scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                        return DesktopToast$lambda$9(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                    });
                }
            }
            i8 = $dirty;
            i9 = 196608;
            $dirty = i8 | i9;
            if (($dirty & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 4) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 8) != 0) {
                    durationMs = 2800;
                }
                if ((i & 16) != 0) {
                    actionLabel = null;
                }
                if ((i & 32) != 0) {
                    it$iv3 = $composer2.rememberedValue();
                    if (it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv11119 = DesktopToastKt::DesktopToast$lambda$0$0;
                        $composer2.updateRememberedValue(value$iv11119);
                        obj6 = value$iv11119;
                    } else {
                        obj6 = it$iv3;
                    }
                    function1 = (Function0) obj6;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1636371527, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.DesktopToast (DesktopToast.kt:61)");
                }
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv111110 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv111110);
                    obj = value$iv111110;
                } else {
                    obj = it$iv;
                }
                state = (MutableState) obj;
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv111111 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv111111);
                    obj2 = value$iv111111;
                } else {
                    obj2 = it$iv2;
                }
                content$delegate = (MutableState) obj2;
                str = message;
                if (($dirty & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (($dirty & 7168) == 2048) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z117 = z2 | z3;
                if (($dirty & 112) == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                invalid$iv = z117 | z4;
                Object it$iv11 = $composer2.rememberedValue();
                if (invalid$iv) {
                    Object value$iv111112 = (Function2) new DesktopToastKt$DesktopToast$2$1(message, durationMs, function0, state, content$delegate, null);
                    str = str;
                    $composer2.updateRememberedValue(value$iv111112);
                    obj3 = value$iv111112;
                } else {
                    Object value$iv111113 = (Function2) new DesktopToastKt$DesktopToast$2$1(message, durationMs, function0, state, content$delegate, null);
                    str = str;
                    $composer2.updateRememberedValue(value$iv111113);
                    obj3 = value$iv111113;
                }
                EffectsKt.LaunchedEffect(str, (Function2) obj3, $composer2, 14 & $dirty);
                Modifier modifier$iv8 = SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null);
                Alignment contentAlignment$iv8 = Alignment.Companion.getBottomCenter();
                MeasurePolicy measurePolicy$iv8 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv8, false);
                int compositeKeyHash$iv$iv8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv8 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer2, modifier$iv8);
                factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv8 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, Integer.valueOf(compositeKeyHash$iv$iv8), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv8, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
                BoxScope boxScope8 = BoxScopeInstance.INSTANCE;
                if (((Boolean) state.getValue()).booleanValue()) {
                    z5 = false;
                } else {
                    z5 = false;
                }
                modifier2 = null;
                enterTransitionFadeIn$default = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(ENTER_MS, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null);
                finiteAnimationSpecTween$default = AnimationSpecKt.tween$default(ENTER_MS, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null);
                objRememberedValue = $composer2.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    boolean z118 = z5;
                    Object value$iv111114 = (v0) -> {
                        return DesktopToast$lambda$8$0$0(v0);
                    };
                    z5 = z118;
                    modifier2 = null;
                    enterTransitionFadeIn$default = enterTransitionFadeIn$default;
                    finiteAnimationSpecTween$default = finiteAnimationSpecTween$default;
                    $composer2.updateRememberedValue(value$iv111114);
                    obj4 = value$iv111114;
                } else {
                    obj4 = objRememberedValue;
                }
                enterTransitionPlus = enterTransitionFadeIn$default.plus(EnterExitTransitionKt.slideInVertically(finiteAnimationSpecTween$default, (Function1) obj4)).plus(EnterExitTransitionKt.scaleIn-L8ZKh-E$default(AnimationSpecKt.spring$default(0.7f, 400.0f, (Object) null, 4, (Object) null), 0.92f, 0L, 4, (Object) null));
                exitTransitionFadeOut$default = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null);
                finiteAnimationSpecTween$default2 = AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null);
                objRememberedValue2 = $composer2.rememberedValue();
                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                    boolean z119 = z5;
                    Object value$iv111115 = (v0) -> {
                        return DesktopToast$lambda$8$1$0(v0);
                    };
                    z5 = z119;
                    modifier2 = null;
                    enterTransitionPlus = enterTransitionPlus;
                    exitTransitionFadeOut$default = exitTransitionFadeOut$default;
                    finiteAnimationSpecTween$default2 = finiteAnimationSpecTween$default2;
                    $composer2.updateRememberedValue(value$iv111115);
                    obj5 = value$iv111115;
                } else {
                    obj5 = objRememberedValue2;
                }
                long j15 = durationMs;
                String str16 = actionLabel;
                Function0<Unit> function16 = function1;
                AnimatedVisibilityKt.AnimatedVisibility(z5, modifier2, enterTransitionPlus, exitTransitionFadeOut$default.plus(EnterExitTransitionKt.slideOutVertically(finiteAnimationSpecTween$default2, (Function1) obj5)).plus(EnterExitTransitionKt.scaleOut-L8ZKh-E$default(AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null), 0.96f, 0L, 4, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-623265627, true, (v5, v6, v7) -> {
                    return DesktopToast$lambda$8$2(r7, r8, r9, r10, r11, v5, v6, v7);
                }, $composer2, 54), $composer2, 199680, 18);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier10 = modifier;
                long j16 = durationMs;
                String str17 = actionLabel;
                Function0<Unit> function17 = function1;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return DesktopToast$lambda$9(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i2 = $dirty;
        i3 = 384;
        $dirty = i2 | i3;
        if ((i & 8) != 0) {
            if (($changed & 3072) == 0) {
                i4 = $dirty;
                if ($composer2.changed(durationMs)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
            }
            if ((i & 16) != 0) {
                if (($changed & 24576) == 0) {
                    i6 = $dirty;
                    if ($composer2.changed(actionLabel)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                }
                if ((i & 32) != 0) {
                    if (($changed & 196608) == 0) {
                        i8 = $dirty;
                        if ($composer2.changedInstance(function1)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                    }
                    if (($dirty & 74899) != 74898) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 4) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 8) != 0) {
                            durationMs = 2800;
                        }
                        if ((i & 16) != 0) {
                            actionLabel = null;
                        }
                        if ((i & 32) != 0) {
                            it$iv3 = $composer2.rememberedValue();
                            if (it$iv3 == Composer.Companion.getEmpty()) {
                                Object value$iv111116 = DesktopToastKt::DesktopToast$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv111116);
                                obj6 = value$iv111116;
                            } else {
                                obj6 = it$iv3;
                            }
                            function1 = (Function0) obj6;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1636371527, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.DesktopToast (DesktopToast.kt:61)");
                        }
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv111117 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                            $composer2.updateRememberedValue(value$iv111117);
                            obj = value$iv111117;
                        } else {
                            obj = it$iv;
                        }
                        state = (MutableState) obj;
                        it$iv2 = $composer2.rememberedValue();
                        if (it$iv2 == Composer.Companion.getEmpty()) {
                            Object value$iv111118 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                            $composer2.updateRememberedValue(value$iv111118);
                            obj2 = value$iv111118;
                        } else {
                            obj2 = it$iv2;
                        }
                        content$delegate = (MutableState) obj2;
                        str = message;
                        if (($dirty & 14) == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (($dirty & 7168) == 2048) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        boolean z1110 = z2 | z3;
                        if (($dirty & 112) == 32) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        invalid$iv = z1110 | z4;
                        Object it$iv12 = $composer2.rememberedValue();
                        if (invalid$iv) {
                            Object value$iv111119 = (Function2) new DesktopToastKt$DesktopToast$2$1(message, durationMs, function0, state, content$delegate, null);
                            str = str;
                            $composer2.updateRememberedValue(value$iv111119);
                            obj3 = value$iv111119;
                        } else {
                            Object value$iv1111110 = (Function2) new DesktopToastKt$DesktopToast$2$1(message, durationMs, function0, state, content$delegate, null);
                            str = str;
                            $composer2.updateRememberedValue(value$iv1111110);
                            obj3 = value$iv1111110;
                        }
                        EffectsKt.LaunchedEffect(str, (Function2) obj3, $composer2, 14 & $dirty);
                        Modifier modifier$iv9 = SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null);
                        Alignment contentAlignment$iv9 = Alignment.Companion.getBottomCenter();
                        MeasurePolicy measurePolicy$iv9 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv9, false);
                        int compositeKeyHash$iv$iv9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv9 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer2, modifier$iv9);
                        factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            $composer2.createNode(factory$iv$iv$iv);
                        } else {
                            $composer2.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv9 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, measurePolicy$iv9, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, localMap$iv$iv9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, Integer.valueOf(compositeKeyHash$iv$iv9), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv9, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, materialized$iv$iv9, ComposeUiNode.Companion.getSetModifier());
                        BoxScope boxScope9 = BoxScopeInstance.INSTANCE;
                        if (((Boolean) state.getValue()).booleanValue()) {
                            z5 = false;
                        } else {
                            z5 = false;
                        }
                        modifier2 = null;
                        enterTransitionFadeIn$default = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(ENTER_MS, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null);
                        finiteAnimationSpecTween$default = AnimationSpecKt.tween$default(ENTER_MS, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null);
                        objRememberedValue = $composer2.rememberedValue();
                        if (objRememberedValue == Composer.Companion.getEmpty()) {
                            boolean z1111 = z5;
                            Object value$iv1111111 = (v0) -> {
                                return DesktopToast$lambda$8$0$0(v0);
                            };
                            z5 = z1111;
                            modifier2 = null;
                            enterTransitionFadeIn$default = enterTransitionFadeIn$default;
                            finiteAnimationSpecTween$default = finiteAnimationSpecTween$default;
                            $composer2.updateRememberedValue(value$iv1111111);
                            obj4 = value$iv1111111;
                        } else {
                            obj4 = objRememberedValue;
                        }
                        enterTransitionPlus = enterTransitionFadeIn$default.plus(EnterExitTransitionKt.slideInVertically(finiteAnimationSpecTween$default, (Function1) obj4)).plus(EnterExitTransitionKt.scaleIn-L8ZKh-E$default(AnimationSpecKt.spring$default(0.7f, 400.0f, (Object) null, 4, (Object) null), 0.92f, 0L, 4, (Object) null));
                        exitTransitionFadeOut$default = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null);
                        finiteAnimationSpecTween$default2 = AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null);
                        objRememberedValue2 = $composer2.rememberedValue();
                        if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                            boolean z1112 = z5;
                            Object value$iv1111112 = (v0) -> {
                                return DesktopToast$lambda$8$1$0(v0);
                            };
                            z5 = z1112;
                            modifier2 = null;
                            enterTransitionPlus = enterTransitionPlus;
                            exitTransitionFadeOut$default = exitTransitionFadeOut$default;
                            finiteAnimationSpecTween$default2 = finiteAnimationSpecTween$default2;
                            $composer2.updateRememberedValue(value$iv1111112);
                            obj5 = value$iv1111112;
                        } else {
                            obj5 = objRememberedValue2;
                        }
                        long j17 = durationMs;
                        String str18 = actionLabel;
                        Function0<Unit> function18 = function1;
                        AnimatedVisibilityKt.AnimatedVisibility(z5, modifier2, enterTransitionPlus, exitTransitionFadeOut$default.plus(EnterExitTransitionKt.slideOutVertically(finiteAnimationSpecTween$default2, (Function1) obj5)).plus(EnterExitTransitionKt.scaleOut-L8ZKh-E$default(AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null), 0.96f, 0L, 4, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-623265627, true, (v5, v6, v7) -> {
                            return DesktopToast$lambda$8$2(r7, r8, r9, r10, r11, v5, v6, v7);
                        }, $composer2, 54), $composer2, 199680, 18);
                        $composer2.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier11 = modifier;
                        long j18 = durationMs;
                        String str19 = actionLabel;
                        Function0<Unit> function19 = function1;
                        scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                            return DesktopToast$lambda$9(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                        });
                    }
                }
                i8 = $dirty;
                i9 = 196608;
                $dirty = i8 | i9;
                if (($dirty & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 4) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 8) != 0) {
                        durationMs = 2800;
                    }
                    if ((i & 16) != 0) {
                        actionLabel = null;
                    }
                    if ((i & 32) != 0) {
                        it$iv3 = $composer2.rememberedValue();
                        if (it$iv3 == Composer.Companion.getEmpty()) {
                            Object value$iv1111113 = DesktopToastKt::DesktopToast$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv1111113);
                            obj6 = value$iv1111113;
                        } else {
                            obj6 = it$iv3;
                        }
                        function1 = (Function0) obj6;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1636371527, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.DesktopToast (DesktopToast.kt:61)");
                    }
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv1111114 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv1111114);
                        obj = value$iv1111114;
                    } else {
                        obj = it$iv;
                    }
                    state = (MutableState) obj;
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv1111115 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv1111115);
                        obj2 = value$iv1111115;
                    } else {
                        obj2 = it$iv2;
                    }
                    content$delegate = (MutableState) obj2;
                    str = message;
                    if (($dirty & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (($dirty & 7168) == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean z1113 = z2 | z3;
                    if (($dirty & 112) == 32) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    invalid$iv = z1113 | z4;
                    Object it$iv13 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        Object value$iv1111116 = (Function2) new DesktopToastKt$DesktopToast$2$1(message, durationMs, function0, state, content$delegate, null);
                        str = str;
                        $composer2.updateRememberedValue(value$iv1111116);
                        obj3 = value$iv1111116;
                    } else {
                        Object value$iv1111117 = (Function2) new DesktopToastKt$DesktopToast$2$1(message, durationMs, function0, state, content$delegate, null);
                        str = str;
                        $composer2.updateRememberedValue(value$iv1111117);
                        obj3 = value$iv1111117;
                    }
                    EffectsKt.LaunchedEffect(str, (Function2) obj3, $composer2, 14 & $dirty);
                    Modifier modifier$iv10 = SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null);
                    Alignment contentAlignment$iv10 = Alignment.Companion.getBottomCenter();
                    MeasurePolicy measurePolicy$iv10 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv10, false);
                    int compositeKeyHash$iv$iv10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv10 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer2, modifier$iv10);
                    factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv10 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, measurePolicy$iv10, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, localMap$iv$iv10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, Integer.valueOf(compositeKeyHash$iv$iv10), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv10, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv10, ComposeUiNode.Companion.getSetModifier());
                    BoxScope boxScope10 = BoxScopeInstance.INSTANCE;
                    if (((Boolean) state.getValue()).booleanValue()) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    modifier2 = null;
                    enterTransitionFadeIn$default = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(ENTER_MS, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null);
                    finiteAnimationSpecTween$default = AnimationSpecKt.tween$default(ENTER_MS, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null);
                    objRememberedValue = $composer2.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        boolean z1114 = z5;
                        Object value$iv1111118 = (v0) -> {
                            return DesktopToast$lambda$8$0$0(v0);
                        };
                        z5 = z1114;
                        modifier2 = null;
                        enterTransitionFadeIn$default = enterTransitionFadeIn$default;
                        finiteAnimationSpecTween$default = finiteAnimationSpecTween$default;
                        $composer2.updateRememberedValue(value$iv1111118);
                        obj4 = value$iv1111118;
                    } else {
                        obj4 = objRememberedValue;
                    }
                    enterTransitionPlus = enterTransitionFadeIn$default.plus(EnterExitTransitionKt.slideInVertically(finiteAnimationSpecTween$default, (Function1) obj4)).plus(EnterExitTransitionKt.scaleIn-L8ZKh-E$default(AnimationSpecKt.spring$default(0.7f, 400.0f, (Object) null, 4, (Object) null), 0.92f, 0L, 4, (Object) null));
                    exitTransitionFadeOut$default = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null);
                    finiteAnimationSpecTween$default2 = AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null);
                    objRememberedValue2 = $composer2.rememberedValue();
                    if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                        boolean z1115 = z5;
                        Object value$iv1111119 = (v0) -> {
                            return DesktopToast$lambda$8$1$0(v0);
                        };
                        z5 = z1115;
                        modifier2 = null;
                        enterTransitionPlus = enterTransitionPlus;
                        exitTransitionFadeOut$default = exitTransitionFadeOut$default;
                        finiteAnimationSpecTween$default2 = finiteAnimationSpecTween$default2;
                        $composer2.updateRememberedValue(value$iv1111119);
                        obj5 = value$iv1111119;
                    } else {
                        obj5 = objRememberedValue2;
                    }
                    long j19 = durationMs;
                    String str110 = actionLabel;
                    Function0<Unit> function110 = function1;
                    AnimatedVisibilityKt.AnimatedVisibility(z5, modifier2, enterTransitionPlus, exitTransitionFadeOut$default.plus(EnterExitTransitionKt.slideOutVertically(finiteAnimationSpecTween$default2, (Function1) obj5)).plus(EnterExitTransitionKt.scaleOut-L8ZKh-E$default(AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null), 0.96f, 0L, 4, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-623265627, true, (v5, v6, v7) -> {
                        return DesktopToast$lambda$8$2(r7, r8, r9, r10, r11, v5, v6, v7);
                    }, $composer2, 54), $composer2, 199680, 18);
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier12 = modifier;
                    long j110 = durationMs;
                    String str111 = actionLabel;
                    Function0<Unit> function111 = function1;
                    scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                        return DesktopToast$lambda$9(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                    });
                }
            }
            i6 = $dirty;
            i7 = 24576;
            $dirty = i6 | i7;
            if ((i & 32) != 0) {
                if (($changed & 196608) == 0) {
                    i8 = $dirty;
                    if ($composer2.changedInstance(function1)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                }
                if (($dirty & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 4) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 8) != 0) {
                        durationMs = 2800;
                    }
                    if ((i & 16) != 0) {
                        actionLabel = null;
                    }
                    if ((i & 32) != 0) {
                        it$iv3 = $composer2.rememberedValue();
                        if (it$iv3 == Composer.Companion.getEmpty()) {
                            Object value$iv11111110 = DesktopToastKt::DesktopToast$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv11111110);
                            obj6 = value$iv11111110;
                        } else {
                            obj6 = it$iv3;
                        }
                        function1 = (Function0) obj6;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1636371527, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.DesktopToast (DesktopToast.kt:61)");
                    }
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv11111111 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv11111111);
                        obj = value$iv11111111;
                    } else {
                        obj = it$iv;
                    }
                    state = (MutableState) obj;
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv11111112 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv11111112);
                        obj2 = value$iv11111112;
                    } else {
                        obj2 = it$iv2;
                    }
                    content$delegate = (MutableState) obj2;
                    str = message;
                    if (($dirty & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (($dirty & 7168) == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean z1116 = z2 | z3;
                    if (($dirty & 112) == 32) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    invalid$iv = z1116 | z4;
                    Object it$iv14 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        Object value$iv11111113 = (Function2) new DesktopToastKt$DesktopToast$2$1(message, durationMs, function0, state, content$delegate, null);
                        str = str;
                        $composer2.updateRememberedValue(value$iv11111113);
                        obj3 = value$iv11111113;
                    } else {
                        Object value$iv11111114 = (Function2) new DesktopToastKt$DesktopToast$2$1(message, durationMs, function0, state, content$delegate, null);
                        str = str;
                        $composer2.updateRememberedValue(value$iv11111114);
                        obj3 = value$iv11111114;
                    }
                    EffectsKt.LaunchedEffect(str, (Function2) obj3, $composer2, 14 & $dirty);
                    Modifier modifier$iv11 = SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null);
                    Alignment contentAlignment$iv11 = Alignment.Companion.getBottomCenter();
                    MeasurePolicy measurePolicy$iv11 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv11, false);
                    int compositeKeyHash$iv$iv11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv11 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11);
                    factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv11 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, measurePolicy$iv11, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, localMap$iv$iv11, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, Integer.valueOf(compositeKeyHash$iv$iv11), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, materialized$iv$iv11, ComposeUiNode.Companion.getSetModifier());
                    BoxScope boxScope11 = BoxScopeInstance.INSTANCE;
                    if (((Boolean) state.getValue()).booleanValue()) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    modifier2 = null;
                    enterTransitionFadeIn$default = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(ENTER_MS, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null);
                    finiteAnimationSpecTween$default = AnimationSpecKt.tween$default(ENTER_MS, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null);
                    objRememberedValue = $composer2.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        boolean z1117 = z5;
                        Object value$iv11111115 = (v0) -> {
                            return DesktopToast$lambda$8$0$0(v0);
                        };
                        z5 = z1117;
                        modifier2 = null;
                        enterTransitionFadeIn$default = enterTransitionFadeIn$default;
                        finiteAnimationSpecTween$default = finiteAnimationSpecTween$default;
                        $composer2.updateRememberedValue(value$iv11111115);
                        obj4 = value$iv11111115;
                    } else {
                        obj4 = objRememberedValue;
                    }
                    enterTransitionPlus = enterTransitionFadeIn$default.plus(EnterExitTransitionKt.slideInVertically(finiteAnimationSpecTween$default, (Function1) obj4)).plus(EnterExitTransitionKt.scaleIn-L8ZKh-E$default(AnimationSpecKt.spring$default(0.7f, 400.0f, (Object) null, 4, (Object) null), 0.92f, 0L, 4, (Object) null));
                    exitTransitionFadeOut$default = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null);
                    finiteAnimationSpecTween$default2 = AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null);
                    objRememberedValue2 = $composer2.rememberedValue();
                    if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                        boolean z1118 = z5;
                        Object value$iv11111116 = (v0) -> {
                            return DesktopToast$lambda$8$1$0(v0);
                        };
                        z5 = z1118;
                        modifier2 = null;
                        enterTransitionPlus = enterTransitionPlus;
                        exitTransitionFadeOut$default = exitTransitionFadeOut$default;
                        finiteAnimationSpecTween$default2 = finiteAnimationSpecTween$default2;
                        $composer2.updateRememberedValue(value$iv11111116);
                        obj5 = value$iv11111116;
                    } else {
                        obj5 = objRememberedValue2;
                    }
                    long j111 = durationMs;
                    String str112 = actionLabel;
                    Function0<Unit> function112 = function1;
                    AnimatedVisibilityKt.AnimatedVisibility(z5, modifier2, enterTransitionPlus, exitTransitionFadeOut$default.plus(EnterExitTransitionKt.slideOutVertically(finiteAnimationSpecTween$default2, (Function1) obj5)).plus(EnterExitTransitionKt.scaleOut-L8ZKh-E$default(AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null), 0.96f, 0L, 4, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-623265627, true, (v5, v6, v7) -> {
                        return DesktopToast$lambda$8$2(r7, r8, r9, r10, r11, v5, v6, v7);
                    }, $composer2, 54), $composer2, 199680, 18);
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier13 = modifier;
                    long j112 = durationMs;
                    String str113 = actionLabel;
                    Function0<Unit> function113 = function1;
                    scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                        return DesktopToast$lambda$9(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                    });
                }
            }
            i8 = $dirty;
            i9 = 196608;
            $dirty = i8 | i9;
            if (($dirty & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 4) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 8) != 0) {
                    durationMs = 2800;
                }
                if ((i & 16) != 0) {
                    actionLabel = null;
                }
                if ((i & 32) != 0) {
                    it$iv3 = $composer2.rememberedValue();
                    if (it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv11111117 = DesktopToastKt::DesktopToast$lambda$0$0;
                        $composer2.updateRememberedValue(value$iv11111117);
                        obj6 = value$iv11111117;
                    } else {
                        obj6 = it$iv3;
                    }
                    function1 = (Function0) obj6;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1636371527, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.DesktopToast (DesktopToast.kt:61)");
                }
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv11111118 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv11111118);
                    obj = value$iv11111118;
                } else {
                    obj = it$iv;
                }
                state = (MutableState) obj;
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv11111119 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv11111119);
                    obj2 = value$iv11111119;
                } else {
                    obj2 = it$iv2;
                }
                content$delegate = (MutableState) obj2;
                str = message;
                if (($dirty & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (($dirty & 7168) == 2048) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z1119 = z2 | z3;
                if (($dirty & 112) == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                invalid$iv = z1119 | z4;
                Object it$iv15 = $composer2.rememberedValue();
                if (invalid$iv) {
                    Object value$iv111111110 = (Function2) new DesktopToastKt$DesktopToast$2$1(message, durationMs, function0, state, content$delegate, null);
                    str = str;
                    $composer2.updateRememberedValue(value$iv111111110);
                    obj3 = value$iv111111110;
                } else {
                    Object value$iv111111111 = (Function2) new DesktopToastKt$DesktopToast$2$1(message, durationMs, function0, state, content$delegate, null);
                    str = str;
                    $composer2.updateRememberedValue(value$iv111111111);
                    obj3 = value$iv111111111;
                }
                EffectsKt.LaunchedEffect(str, (Function2) obj3, $composer2, 14 & $dirty);
                Modifier modifier$iv12 = SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null);
                Alignment contentAlignment$iv12 = Alignment.Companion.getBottomCenter();
                MeasurePolicy measurePolicy$iv12 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv12, false);
                int compositeKeyHash$iv$iv12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv12 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer2, modifier$iv12);
                factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv12 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, measurePolicy$iv12, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, localMap$iv$iv12, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, Integer.valueOf(compositeKeyHash$iv$iv12), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv12, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, materialized$iv$iv12, ComposeUiNode.Companion.getSetModifier());
                BoxScope boxScope12 = BoxScopeInstance.INSTANCE;
                if (((Boolean) state.getValue()).booleanValue()) {
                    z5 = false;
                } else {
                    z5 = false;
                }
                modifier2 = null;
                enterTransitionFadeIn$default = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(ENTER_MS, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null);
                finiteAnimationSpecTween$default = AnimationSpecKt.tween$default(ENTER_MS, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null);
                objRememberedValue = $composer2.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    boolean z11110 = z5;
                    Object value$iv111111112 = (v0) -> {
                        return DesktopToast$lambda$8$0$0(v0);
                    };
                    z5 = z11110;
                    modifier2 = null;
                    enterTransitionFadeIn$default = enterTransitionFadeIn$default;
                    finiteAnimationSpecTween$default = finiteAnimationSpecTween$default;
                    $composer2.updateRememberedValue(value$iv111111112);
                    obj4 = value$iv111111112;
                } else {
                    obj4 = objRememberedValue;
                }
                enterTransitionPlus = enterTransitionFadeIn$default.plus(EnterExitTransitionKt.slideInVertically(finiteAnimationSpecTween$default, (Function1) obj4)).plus(EnterExitTransitionKt.scaleIn-L8ZKh-E$default(AnimationSpecKt.spring$default(0.7f, 400.0f, (Object) null, 4, (Object) null), 0.92f, 0L, 4, (Object) null));
                exitTransitionFadeOut$default = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null);
                finiteAnimationSpecTween$default2 = AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null);
                objRememberedValue2 = $composer2.rememberedValue();
                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                    boolean z11111 = z5;
                    Object value$iv111111113 = (v0) -> {
                        return DesktopToast$lambda$8$1$0(v0);
                    };
                    z5 = z11111;
                    modifier2 = null;
                    enterTransitionPlus = enterTransitionPlus;
                    exitTransitionFadeOut$default = exitTransitionFadeOut$default;
                    finiteAnimationSpecTween$default2 = finiteAnimationSpecTween$default2;
                    $composer2.updateRememberedValue(value$iv111111113);
                    obj5 = value$iv111111113;
                } else {
                    obj5 = objRememberedValue2;
                }
                long j113 = durationMs;
                String str114 = actionLabel;
                Function0<Unit> function114 = function1;
                AnimatedVisibilityKt.AnimatedVisibility(z5, modifier2, enterTransitionPlus, exitTransitionFadeOut$default.plus(EnterExitTransitionKt.slideOutVertically(finiteAnimationSpecTween$default2, (Function1) obj5)).plus(EnterExitTransitionKt.scaleOut-L8ZKh-E$default(AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null), 0.96f, 0L, 4, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-623265627, true, (v5, v6, v7) -> {
                    return DesktopToast$lambda$8$2(r7, r8, r9, r10, r11, v5, v6, v7);
                }, $composer2, 54), $composer2, 199680, 18);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier14 = modifier;
                long j114 = durationMs;
                String str115 = actionLabel;
                Function0<Unit> function115 = function1;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return DesktopToast$lambda$9(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i4 = $dirty;
        i5 = 3072;
        $dirty = i4 | i5;
        if ((i & 16) != 0) {
            if (($changed & 24576) == 0) {
                i6 = $dirty;
                if ($composer2.changed(actionLabel)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
            }
            if ((i & 32) != 0) {
                if (($changed & 196608) == 0) {
                    i8 = $dirty;
                    if ($composer2.changedInstance(function1)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                }
                if (($dirty & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 4) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 8) != 0) {
                        durationMs = 2800;
                    }
                    if ((i & 16) != 0) {
                        actionLabel = null;
                    }
                    if ((i & 32) != 0) {
                        it$iv3 = $composer2.rememberedValue();
                        if (it$iv3 == Composer.Companion.getEmpty()) {
                            Object value$iv111111114 = DesktopToastKt::DesktopToast$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv111111114);
                            obj6 = value$iv111111114;
                        } else {
                            obj6 = it$iv3;
                        }
                        function1 = (Function0) obj6;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1636371527, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.DesktopToast (DesktopToast.kt:61)");
                    }
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv111111115 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv111111115);
                        obj = value$iv111111115;
                    } else {
                        obj = it$iv;
                    }
                    state = (MutableState) obj;
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv111111116 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv111111116);
                        obj2 = value$iv111111116;
                    } else {
                        obj2 = it$iv2;
                    }
                    content$delegate = (MutableState) obj2;
                    str = message;
                    if (($dirty & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (($dirty & 7168) == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean z11112 = z2 | z3;
                    if (($dirty & 112) == 32) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    invalid$iv = z11112 | z4;
                    Object it$iv16 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        Object value$iv111111117 = (Function2) new DesktopToastKt$DesktopToast$2$1(message, durationMs, function0, state, content$delegate, null);
                        str = str;
                        $composer2.updateRememberedValue(value$iv111111117);
                        obj3 = value$iv111111117;
                    } else {
                        Object value$iv111111118 = (Function2) new DesktopToastKt$DesktopToast$2$1(message, durationMs, function0, state, content$delegate, null);
                        str = str;
                        $composer2.updateRememberedValue(value$iv111111118);
                        obj3 = value$iv111111118;
                    }
                    EffectsKt.LaunchedEffect(str, (Function2) obj3, $composer2, 14 & $dirty);
                    Modifier modifier$iv13 = SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null);
                    Alignment contentAlignment$iv13 = Alignment.Companion.getBottomCenter();
                    MeasurePolicy measurePolicy$iv13 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv13, false);
                    int compositeKeyHash$iv$iv13 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv13 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv13 = ComposedModifierKt.materializeModifier($composer2, modifier$iv13);
                    factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv13 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv13, measurePolicy$iv13, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv13, localMap$iv$iv13, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv13, Integer.valueOf(compositeKeyHash$iv$iv13), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv13, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv13, materialized$iv$iv13, ComposeUiNode.Companion.getSetModifier());
                    BoxScope boxScope13 = BoxScopeInstance.INSTANCE;
                    if (((Boolean) state.getValue()).booleanValue()) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    modifier2 = null;
                    enterTransitionFadeIn$default = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(ENTER_MS, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null);
                    finiteAnimationSpecTween$default = AnimationSpecKt.tween$default(ENTER_MS, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null);
                    objRememberedValue = $composer2.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        boolean z11113 = z5;
                        Object value$iv111111119 = (v0) -> {
                            return DesktopToast$lambda$8$0$0(v0);
                        };
                        z5 = z11113;
                        modifier2 = null;
                        enterTransitionFadeIn$default = enterTransitionFadeIn$default;
                        finiteAnimationSpecTween$default = finiteAnimationSpecTween$default;
                        $composer2.updateRememberedValue(value$iv111111119);
                        obj4 = value$iv111111119;
                    } else {
                        obj4 = objRememberedValue;
                    }
                    enterTransitionPlus = enterTransitionFadeIn$default.plus(EnterExitTransitionKt.slideInVertically(finiteAnimationSpecTween$default, (Function1) obj4)).plus(EnterExitTransitionKt.scaleIn-L8ZKh-E$default(AnimationSpecKt.spring$default(0.7f, 400.0f, (Object) null, 4, (Object) null), 0.92f, 0L, 4, (Object) null));
                    exitTransitionFadeOut$default = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null);
                    finiteAnimationSpecTween$default2 = AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null);
                    objRememberedValue2 = $composer2.rememberedValue();
                    if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                        boolean z11114 = z5;
                        Object value$iv1111111110 = (v0) -> {
                            return DesktopToast$lambda$8$1$0(v0);
                        };
                        z5 = z11114;
                        modifier2 = null;
                        enterTransitionPlus = enterTransitionPlus;
                        exitTransitionFadeOut$default = exitTransitionFadeOut$default;
                        finiteAnimationSpecTween$default2 = finiteAnimationSpecTween$default2;
                        $composer2.updateRememberedValue(value$iv1111111110);
                        obj5 = value$iv1111111110;
                    } else {
                        obj5 = objRememberedValue2;
                    }
                    long j115 = durationMs;
                    String str116 = actionLabel;
                    Function0<Unit> function116 = function1;
                    AnimatedVisibilityKt.AnimatedVisibility(z5, modifier2, enterTransitionPlus, exitTransitionFadeOut$default.plus(EnterExitTransitionKt.slideOutVertically(finiteAnimationSpecTween$default2, (Function1) obj5)).plus(EnterExitTransitionKt.scaleOut-L8ZKh-E$default(AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null), 0.96f, 0L, 4, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-623265627, true, (v5, v6, v7) -> {
                        return DesktopToast$lambda$8$2(r7, r8, r9, r10, r11, v5, v6, v7);
                    }, $composer2, 54), $composer2, 199680, 18);
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier15 = modifier;
                    long j116 = durationMs;
                    String str117 = actionLabel;
                    Function0<Unit> function117 = function1;
                    scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                        return DesktopToast$lambda$9(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                    });
                }
            }
            i8 = $dirty;
            i9 = 196608;
            $dirty = i8 | i9;
            if (($dirty & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 4) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 8) != 0) {
                    durationMs = 2800;
                }
                if ((i & 16) != 0) {
                    actionLabel = null;
                }
                if ((i & 32) != 0) {
                    it$iv3 = $composer2.rememberedValue();
                    if (it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv1111111111 = DesktopToastKt::DesktopToast$lambda$0$0;
                        $composer2.updateRememberedValue(value$iv1111111111);
                        obj6 = value$iv1111111111;
                    } else {
                        obj6 = it$iv3;
                    }
                    function1 = (Function0) obj6;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1636371527, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.DesktopToast (DesktopToast.kt:61)");
                }
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv1111111112 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv1111111112);
                    obj = value$iv1111111112;
                } else {
                    obj = it$iv;
                }
                state = (MutableState) obj;
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv1111111113 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv1111111113);
                    obj2 = value$iv1111111113;
                } else {
                    obj2 = it$iv2;
                }
                content$delegate = (MutableState) obj2;
                str = message;
                if (($dirty & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (($dirty & 7168) == 2048) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z11115 = z2 | z3;
                if (($dirty & 112) == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                invalid$iv = z11115 | z4;
                Object it$iv17 = $composer2.rememberedValue();
                if (invalid$iv) {
                    Object value$iv1111111114 = (Function2) new DesktopToastKt$DesktopToast$2$1(message, durationMs, function0, state, content$delegate, null);
                    str = str;
                    $composer2.updateRememberedValue(value$iv1111111114);
                    obj3 = value$iv1111111114;
                } else {
                    Object value$iv1111111115 = (Function2) new DesktopToastKt$DesktopToast$2$1(message, durationMs, function0, state, content$delegate, null);
                    str = str;
                    $composer2.updateRememberedValue(value$iv1111111115);
                    obj3 = value$iv1111111115;
                }
                EffectsKt.LaunchedEffect(str, (Function2) obj3, $composer2, 14 & $dirty);
                Modifier modifier$iv14 = SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null);
                Alignment contentAlignment$iv14 = Alignment.Companion.getBottomCenter();
                MeasurePolicy measurePolicy$iv14 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv14, false);
                int compositeKeyHash$iv$iv14 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv14 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv14 = ComposedModifierKt.materializeModifier($composer2, modifier$iv14);
                factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv14 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, measurePolicy$iv14, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, localMap$iv$iv14, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, Integer.valueOf(compositeKeyHash$iv$iv14), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv14, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, materialized$iv$iv14, ComposeUiNode.Companion.getSetModifier());
                BoxScope boxScope14 = BoxScopeInstance.INSTANCE;
                if (((Boolean) state.getValue()).booleanValue()) {
                    z5 = false;
                } else {
                    z5 = false;
                }
                modifier2 = null;
                enterTransitionFadeIn$default = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(ENTER_MS, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null);
                finiteAnimationSpecTween$default = AnimationSpecKt.tween$default(ENTER_MS, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null);
                objRememberedValue = $composer2.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    boolean z11116 = z5;
                    Object value$iv1111111116 = (v0) -> {
                        return DesktopToast$lambda$8$0$0(v0);
                    };
                    z5 = z11116;
                    modifier2 = null;
                    enterTransitionFadeIn$default = enterTransitionFadeIn$default;
                    finiteAnimationSpecTween$default = finiteAnimationSpecTween$default;
                    $composer2.updateRememberedValue(value$iv1111111116);
                    obj4 = value$iv1111111116;
                } else {
                    obj4 = objRememberedValue;
                }
                enterTransitionPlus = enterTransitionFadeIn$default.plus(EnterExitTransitionKt.slideInVertically(finiteAnimationSpecTween$default, (Function1) obj4)).plus(EnterExitTransitionKt.scaleIn-L8ZKh-E$default(AnimationSpecKt.spring$default(0.7f, 400.0f, (Object) null, 4, (Object) null), 0.92f, 0L, 4, (Object) null));
                exitTransitionFadeOut$default = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null);
                finiteAnimationSpecTween$default2 = AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null);
                objRememberedValue2 = $composer2.rememberedValue();
                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                    boolean z11117 = z5;
                    Object value$iv1111111117 = (v0) -> {
                        return DesktopToast$lambda$8$1$0(v0);
                    };
                    z5 = z11117;
                    modifier2 = null;
                    enterTransitionPlus = enterTransitionPlus;
                    exitTransitionFadeOut$default = exitTransitionFadeOut$default;
                    finiteAnimationSpecTween$default2 = finiteAnimationSpecTween$default2;
                    $composer2.updateRememberedValue(value$iv1111111117);
                    obj5 = value$iv1111111117;
                } else {
                    obj5 = objRememberedValue2;
                }
                long j117 = durationMs;
                String str118 = actionLabel;
                Function0<Unit> function118 = function1;
                AnimatedVisibilityKt.AnimatedVisibility(z5, modifier2, enterTransitionPlus, exitTransitionFadeOut$default.plus(EnterExitTransitionKt.slideOutVertically(finiteAnimationSpecTween$default2, (Function1) obj5)).plus(EnterExitTransitionKt.scaleOut-L8ZKh-E$default(AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null), 0.96f, 0L, 4, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-623265627, true, (v5, v6, v7) -> {
                    return DesktopToast$lambda$8$2(r7, r8, r9, r10, r11, v5, v6, v7);
                }, $composer2, 54), $composer2, 199680, 18);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier16 = modifier;
                long j118 = durationMs;
                String str119 = actionLabel;
                Function0<Unit> function119 = function1;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return DesktopToast$lambda$9(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i6 = $dirty;
        i7 = 24576;
        $dirty = i6 | i7;
        if ((i & 32) != 0) {
            if (($changed & 196608) == 0) {
                i8 = $dirty;
                if ($composer2.changedInstance(function1)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
            }
            if (($dirty & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 4) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 8) != 0) {
                    durationMs = 2800;
                }
                if ((i & 16) != 0) {
                    actionLabel = null;
                }
                if ((i & 32) != 0) {
                    it$iv3 = $composer2.rememberedValue();
                    if (it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv1111111118 = DesktopToastKt::DesktopToast$lambda$0$0;
                        $composer2.updateRememberedValue(value$iv1111111118);
                        obj6 = value$iv1111111118;
                    } else {
                        obj6 = it$iv3;
                    }
                    function1 = (Function0) obj6;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1636371527, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.DesktopToast (DesktopToast.kt:61)");
                }
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv1111111119 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv1111111119);
                    obj = value$iv1111111119;
                } else {
                    obj = it$iv;
                }
                state = (MutableState) obj;
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv11111111110 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv11111111110);
                    obj2 = value$iv11111111110;
                } else {
                    obj2 = it$iv2;
                }
                content$delegate = (MutableState) obj2;
                str = message;
                if (($dirty & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (($dirty & 7168) == 2048) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z11118 = z2 | z3;
                if (($dirty & 112) == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                invalid$iv = z11118 | z4;
                Object it$iv18 = $composer2.rememberedValue();
                if (invalid$iv) {
                    Object value$iv11111111111 = (Function2) new DesktopToastKt$DesktopToast$2$1(message, durationMs, function0, state, content$delegate, null);
                    str = str;
                    $composer2.updateRememberedValue(value$iv11111111111);
                    obj3 = value$iv11111111111;
                } else {
                    Object value$iv11111111112 = (Function2) new DesktopToastKt$DesktopToast$2$1(message, durationMs, function0, state, content$delegate, null);
                    str = str;
                    $composer2.updateRememberedValue(value$iv11111111112);
                    obj3 = value$iv11111111112;
                }
                EffectsKt.LaunchedEffect(str, (Function2) obj3, $composer2, 14 & $dirty);
                Modifier modifier$iv15 = SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null);
                Alignment contentAlignment$iv15 = Alignment.Companion.getBottomCenter();
                MeasurePolicy measurePolicy$iv15 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv15, false);
                int compositeKeyHash$iv$iv15 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv15 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv15 = ComposedModifierKt.materializeModifier($composer2, modifier$iv15);
                factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv15 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, measurePolicy$iv15, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, localMap$iv$iv15, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, Integer.valueOf(compositeKeyHash$iv$iv15), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv15, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, materialized$iv$iv15, ComposeUiNode.Companion.getSetModifier());
                BoxScope boxScope15 = BoxScopeInstance.INSTANCE;
                if (((Boolean) state.getValue()).booleanValue()) {
                    z5 = false;
                } else {
                    z5 = false;
                }
                modifier2 = null;
                enterTransitionFadeIn$default = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(ENTER_MS, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null);
                finiteAnimationSpecTween$default = AnimationSpecKt.tween$default(ENTER_MS, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null);
                objRememberedValue = $composer2.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    boolean z11119 = z5;
                    Object value$iv11111111113 = (v0) -> {
                        return DesktopToast$lambda$8$0$0(v0);
                    };
                    z5 = z11119;
                    modifier2 = null;
                    enterTransitionFadeIn$default = enterTransitionFadeIn$default;
                    finiteAnimationSpecTween$default = finiteAnimationSpecTween$default;
                    $composer2.updateRememberedValue(value$iv11111111113);
                    obj4 = value$iv11111111113;
                } else {
                    obj4 = objRememberedValue;
                }
                enterTransitionPlus = enterTransitionFadeIn$default.plus(EnterExitTransitionKt.slideInVertically(finiteAnimationSpecTween$default, (Function1) obj4)).plus(EnterExitTransitionKt.scaleIn-L8ZKh-E$default(AnimationSpecKt.spring$default(0.7f, 400.0f, (Object) null, 4, (Object) null), 0.92f, 0L, 4, (Object) null));
                exitTransitionFadeOut$default = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null);
                finiteAnimationSpecTween$default2 = AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null);
                objRememberedValue2 = $composer2.rememberedValue();
                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                    boolean z111110 = z5;
                    Object value$iv11111111114 = (v0) -> {
                        return DesktopToast$lambda$8$1$0(v0);
                    };
                    z5 = z111110;
                    modifier2 = null;
                    enterTransitionPlus = enterTransitionPlus;
                    exitTransitionFadeOut$default = exitTransitionFadeOut$default;
                    finiteAnimationSpecTween$default2 = finiteAnimationSpecTween$default2;
                    $composer2.updateRememberedValue(value$iv11111111114);
                    obj5 = value$iv11111111114;
                } else {
                    obj5 = objRememberedValue2;
                }
                long j119 = durationMs;
                String str1110 = actionLabel;
                Function0<Unit> function1110 = function1;
                AnimatedVisibilityKt.AnimatedVisibility(z5, modifier2, enterTransitionPlus, exitTransitionFadeOut$default.plus(EnterExitTransitionKt.slideOutVertically(finiteAnimationSpecTween$default2, (Function1) obj5)).plus(EnterExitTransitionKt.scaleOut-L8ZKh-E$default(AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null), 0.96f, 0L, 4, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-623265627, true, (v5, v6, v7) -> {
                    return DesktopToast$lambda$8$2(r7, r8, r9, r10, r11, v5, v6, v7);
                }, $composer2, 54), $composer2, 199680, 18);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier17 = modifier;
                long j1110 = durationMs;
                String str1111 = actionLabel;
                Function0<Unit> function1111 = function1;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return DesktopToast$lambda$9(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i8 = $dirty;
        i9 = 196608;
        $dirty = i8 | i9;
        if (($dirty & 74899) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 4) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if ((i & 8) != 0) {
                durationMs = 2800;
            }
            if ((i & 16) != 0) {
                actionLabel = null;
            }
            if ((i & 32) != 0) {
                it$iv3 = $composer2.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv11111111115 = DesktopToastKt::DesktopToast$lambda$0$0;
                    $composer2.updateRememberedValue(value$iv11111111115);
                    obj6 = value$iv11111111115;
                } else {
                    obj6 = it$iv3;
                }
                function1 = (Function0) obj6;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1636371527, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.DesktopToast (DesktopToast.kt:61)");
            }
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv11111111116 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv11111111116);
                obj = value$iv11111111116;
            } else {
                obj = it$iv;
            }
            state = (MutableState) obj;
            it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv11111111117 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv11111111117);
                obj2 = value$iv11111111117;
            } else {
                obj2 = it$iv2;
            }
            content$delegate = (MutableState) obj2;
            str = message;
            if (($dirty & 14) == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (($dirty & 7168) == 2048) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z111111 = z2 | z3;
            if (($dirty & 112) == 32) {
                z4 = true;
            } else {
                z4 = false;
            }
            invalid$iv = z111111 | z4;
            Object it$iv19 = $composer2.rememberedValue();
            if (invalid$iv) {
                Object value$iv11111111118 = (Function2) new DesktopToastKt$DesktopToast$2$1(message, durationMs, function0, state, content$delegate, null);
                str = str;
                $composer2.updateRememberedValue(value$iv11111111118);
                obj3 = value$iv11111111118;
            } else {
                Object value$iv11111111119 = (Function2) new DesktopToastKt$DesktopToast$2$1(message, durationMs, function0, state, content$delegate, null);
                str = str;
                $composer2.updateRememberedValue(value$iv11111111119);
                obj3 = value$iv11111111119;
            }
            EffectsKt.LaunchedEffect(str, (Function2) obj3, $composer2, 14 & $dirty);
            Modifier modifier$iv16 = SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null);
            Alignment contentAlignment$iv16 = Alignment.Companion.getBottomCenter();
            MeasurePolicy measurePolicy$iv16 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv16, false);
            int compositeKeyHash$iv$iv16 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv16 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv16 = ComposedModifierKt.materializeModifier($composer2, modifier$iv16);
            factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv16 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, measurePolicy$iv16, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, localMap$iv$iv16, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, Integer.valueOf(compositeKeyHash$iv$iv16), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv16, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, materialized$iv$iv16, ComposeUiNode.Companion.getSetModifier());
            BoxScope boxScope16 = BoxScopeInstance.INSTANCE;
            if (((Boolean) state.getValue()).booleanValue()) {
                z5 = false;
            } else {
                z5 = false;
            }
            modifier2 = null;
            enterTransitionFadeIn$default = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(ENTER_MS, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null);
            finiteAnimationSpecTween$default = AnimationSpecKt.tween$default(ENTER_MS, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null);
            objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                boolean z111112 = z5;
                Object value$iv111111111110 = (v0) -> {
                    return DesktopToast$lambda$8$0$0(v0);
                };
                z5 = z111112;
                modifier2 = null;
                enterTransitionFadeIn$default = enterTransitionFadeIn$default;
                finiteAnimationSpecTween$default = finiteAnimationSpecTween$default;
                $composer2.updateRememberedValue(value$iv111111111110);
                obj4 = value$iv111111111110;
            } else {
                obj4 = objRememberedValue;
            }
            enterTransitionPlus = enterTransitionFadeIn$default.plus(EnterExitTransitionKt.slideInVertically(finiteAnimationSpecTween$default, (Function1) obj4)).plus(EnterExitTransitionKt.scaleIn-L8ZKh-E$default(AnimationSpecKt.spring$default(0.7f, 400.0f, (Object) null, 4, (Object) null), 0.92f, 0L, 4, (Object) null));
            exitTransitionFadeOut$default = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null);
            finiteAnimationSpecTween$default2 = AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null);
            objRememberedValue2 = $composer2.rememberedValue();
            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                boolean z111113 = z5;
                Object value$iv111111111111 = (v0) -> {
                    return DesktopToast$lambda$8$1$0(v0);
                };
                z5 = z111113;
                modifier2 = null;
                enterTransitionPlus = enterTransitionPlus;
                exitTransitionFadeOut$default = exitTransitionFadeOut$default;
                finiteAnimationSpecTween$default2 = finiteAnimationSpecTween$default2;
                $composer2.updateRememberedValue(value$iv111111111111);
                obj5 = value$iv111111111111;
            } else {
                obj5 = objRememberedValue2;
            }
            long j1111 = durationMs;
            String str1112 = actionLabel;
            Function0<Unit> function1112 = function1;
            AnimatedVisibilityKt.AnimatedVisibility(z5, modifier2, enterTransitionPlus, exitTransitionFadeOut$default.plus(EnterExitTransitionKt.slideOutVertically(finiteAnimationSpecTween$default2, (Function1) obj5)).plus(EnterExitTransitionKt.scaleOut-L8ZKh-E$default(AnimationSpecKt.tween$default(EXIT_MS, 0, (Easing) null, 6, (Object) null), 0.96f, 0L, 4, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-623265627, true, (v5, v6, v7) -> {
                return DesktopToast$lambda$8$2(r7, r8, r9, r10, r11, v5, v6, v7);
            }, $composer2, 54), $composer2, 199680, 18);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier18 = modifier;
            long j1112 = durationMs;
            String str1113 = actionLabel;
            Function0<Unit> function1113 = function1;
            scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                return DesktopToast$lambda$9(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
            });
        }
    }

    private static final Unit DesktopToast$lambda$0$0() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DesktopToast$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final DesktopToastContent DesktopToast$lambda$5(MutableState<DesktopToastContent> mutableState) {
        return (DesktopToastContent) ((State) mutableState).getValue();
    }

    private static final int DesktopToast$lambda$8$0$0(int it) {
        return it / 2;
    }

    private static final int DesktopToast$lambda$8$1$0(int it) {
        return it / 3;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -623265627, startOffset = 3609, endOffset = 3849)
    @Composable
    private static final Unit DesktopToast$lambda$8$2(MutableState $content$delegate, long $durationMs, String $actionLabel, Function0 $onAction, MutableState $visible$delegate, AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$AnimatedVisibility, "$this$AnimatedVisibility");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-623265627, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.components.DesktopToast.<anonymous>.<anonymous> (DesktopToast.kt:88)");
            }
            DesktopToastContent it = DesktopToast$lambda$5($content$delegate);
            if (it == null) {
                $composer.startReplaceGroup(-562644115);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-562644114);
                boolean z = it.getKind() == ToastKind.Download;
                DesktopToastContent desktopToastContent = it;
                long j = $durationMs;
                String str = z ? $actionLabel : null;
                boolean invalid$iv = $composer.changed($onAction);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = () -> {
                        return DesktopToast$lambda$8$2$0$1$0(r0, r1);
                    };
                    desktopToastContent = desktopToastContent;
                    j = j;
                    str = str;
                    $composer.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                ToastCard(desktopToastContent, j, str, (Function0) obj, $composer, DesktopToastContent.$stable);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit DesktopToast$lambda$8$2$0$1$0(Function0 $onAction, MutableState $visible$delegate) {
        DesktopToast$lambda$3($visible$delegate, false);
        $onAction.invoke();
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1057899151, startOffset = 3879, endOffset = 6876)
    @Composable
    private static final void ToastCard(DesktopToastContent content, long durationMs, String actionLabel, Function0<Unit> function0, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Composer $composer2 = $composer.startRestartGroup(1057899151);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(content) : $composer2.changedInstance(content) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(durationMs) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(actionLabel) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        if ($composer2.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1057899151, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ToastCard (DesktopToast.kt:99)");
            }
            ToastKind kind = content.getKind();
            boolean invalid$iv = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changed(content));
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = AnimatableKt.Animatable$default(1.0f, 0.0f, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            Animatable remaining = (Animatable) obj;
            boolean invalid$iv2 = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changed(content));
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = AnimatableKt.Animatable$default(0.4f, 0.0f, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            Animatable pop = (Animatable) obj2;
            DesktopToastContent desktopToastContent = content;
            boolean invalid$iv3 = $composer2.changedInstance(pop);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = (Function2) new DesktopToastKt$ToastCard$1$1(pop, null);
                desktopToastContent = desktopToastContent;
                $composer2.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv3;
            }
            EffectsKt.LaunchedEffect(desktopToastContent, (Function2) obj3, $composer2, DesktopToastContent.$stable | (14 & $dirty));
            DesktopToastContent desktopToastContent2 = content;
            boolean invalid$iv4 = $composer2.changedInstance(remaining) | (($dirty & 112) == 32);
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = (Function2) new DesktopToastKt$ToastCard$2$1(remaining, durationMs, null);
                desktopToastContent2 = desktopToastContent2;
                $composer2.updateRememberedValue(value$iv4);
                obj4 = value$iv4;
            } else {
                obj4 = it$iv4;
            }
            EffectsKt.LaunchedEffect(desktopToastContent2, (Function2) obj4, $composer2, DesktopToastContent.$stable | (14 & $dirty));
            Modifier modifier$iv = BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(ShadowKt.shadow-s4CzXII$default(SizeKt.widthIn-VpY3zN4(PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, Dp.constructor-impl(36.0f), 7, (Object) null), Dp.constructor-impl(320.0f), Dp.constructor-impl(460.0f)), Dp.constructor-impl(28.0f), CardShape, false, kind.m992getColor0d7_KjU(), kind.m992getColor0d7_KjU(), 4, (Object) null), CardShape), ColorKt.Color(4061599520L), (Shape) null, 2, (Object) null), Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null), CardShape);
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
            BoxScope $this$ToastCard_u24lambda_u244 = BoxScopeInstance.INSTANCE;
            Modifier modifier$iv2 = PaddingKt.padding-qDBjuR0(Modifier.Companion, Dp.constructor-impl(16.0f), Dp.constructor-impl(14.0f), Dp.constructor-impl(22.0f), Dp.constructor-impl(18.0f));
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 54);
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
            RowScope $this$ToastCard_u24lambda_u244_u240 = RowScopeInstance.INSTANCE;
            Modifier modifier = SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(42.0f));
            boolean invalid$iv5 = $composer2.changedInstance(pop);
            Object it$iv5 = $composer2.rememberedValue();
            if (invalid$iv5 || it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv5 = (v1) -> {
                    return ToastCard$lambda$4$0$0$0(r0, v1);
                };
                modifier = modifier;
                $composer2.updateRememberedValue(value$iv5);
                obj5 = value$iv5;
            } else {
                obj5 = it$iv5;
            }
            Modifier modifier$iv3 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier, (Function1) obj5), RoundedCornerShapeKt.getCircleShape()), Color.copy-wmQWz5c$default(kind.m992getColor0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            IconKt.Icon-ww6aTOc(kind.getIcon(), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(22.0f)), kind.m992getColor0d7_KjU(), $composer2, 432, 0);
            $composer2.endNode();
            Modifier modifier$iv4 = $this$ToastCard_u24lambda_u244_u240.weight(Modifier.Companion, 1.0f, false);
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(2.0f));
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 6);
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv4);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, Integer.valueOf(compositeKeyHash$iv$iv4), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk(content.getTitle(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(15), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597824, 0, 262058);
            String subtitle = content.getSubtitle();
            if (subtitle == null) {
                $composer2.startReplaceGroup(1426129316);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1426129317);
                TextKt.Text-Nvy7gAk(subtitle, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960, 0, 262122);
                Unit unit = Unit.INSTANCE;
                $composer2.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            }
            $composer2.endNode();
            if (actionLabel != null) {
                $composer2.startReplaceGroup(-933535192);
                String str = actionLabel + "  ↵";
                long j = Color.Companion.getWhite-0d7_KjU();
                long sp = TextUnitKt.getSp(13);
                FontWeight bold = FontWeight.Companion.getBold();
                Modifier modifier2 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape(50)), Color.copy-wmQWz5c$default(kind.m992getColor0d7_KjU(), 0.9f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
                Object it$iv6 = $composer2.rememberedValue();
                if (it$iv6 == Composer.Companion.getEmpty()) {
                    Object value$iv6 = InteractionSourceKt.MutableInteractionSource();
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv6);
                    obj6 = value$iv6;
                } else {
                    obj6 = it$iv6;
                }
                TextKt.Text-Nvy7gAk(str, PaddingKt.padding-VpY3zN4(ClickableKt.clickable-O2vRcR0$default(modifier2, (MutableInteractionSource) obj6, (Indication) null, false, (String) null, (Role) null, function0, 28, (Object) null), Dp.constructor-impl(16.0f), Dp.constructor-impl(9.0f)), j, (TextAutoSize) null, sp, (FontStyle) null, bold, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597824, 0, 262056);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-932978339);
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            Modifier modifier$iv5 = BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default($this$ToastCard_u24lambda_u244.align(Modifier.Companion, Alignment.Companion.getBottomStart()), 0.0f, 1, (Object) null), Dp.constructor-impl(3.0f)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
            MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv5);
            Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv5);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, Integer.valueOf(compositeKeyHash$iv$iv5), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv5, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxWidth(SizeKt.fillMaxHeight$default(Modifier.Companion, 0.0f, 1, (Object) null), ((Number) remaining.getValue()).floatValue()), kind.m992getColor0d7_KjU(), (Shape) null, 2, (Object) null), $composer2, 0);
            $composer2.endNode();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return ToastCard$lambda$5(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }

    private static final Unit ToastCard$lambda$4$0$0$0(Animatable $pop, GraphicsLayerScope $this$graphicsLayer) {
        Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
        $this$graphicsLayer.setScaleX(((Number) $pop.getValue()).floatValue());
        $this$graphicsLayer.setScaleY(((Number) $pop.getValue()).floatValue());
        return Unit.INSTANCE;
    }
}
