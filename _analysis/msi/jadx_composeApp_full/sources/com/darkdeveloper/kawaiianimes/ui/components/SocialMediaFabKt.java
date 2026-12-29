package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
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
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.AddKt;
import androidx.compose.material3.FloatingActionButtonElevation;
import androidx.compose.material3.FloatingActionButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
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
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.RotateKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.UriHandler;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SocialMediaFab.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/SocialMediaFabKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u00004\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\u001a3\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010\u0006\u001a=\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0010H\u0003b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010\u0011¨\u0006\u0012²\u0006\n\u0010\u0013\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010\u0014\u001a\u00020\u0015X\u008a\u0084\u0002"}, d2 = {"SocialMediaFab", "", "modifier", "Landroidx/compose/ui/Modifier;", "compact", "", "(Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "SocialMediaItem", "emoji", "", "title", "onClick", "Lkotlin/Function0;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "expanded", "rotation", ""})
@SourceDebugExtension({"SMAP\nSocialMediaFab.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SocialMediaFab.kt\ncom/darkdeveloper/kawaiianimes/ui/components/SocialMediaFabKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 8 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 10 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 12 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,186:1\n1047#2,6:187\n1047#2,6:194\n1047#2,6:232\n1047#2,6:238\n1047#2,3:253\n1050#2,3:263\n1047#2,6:288\n1047#2,6:297\n1047#2,6:377\n75#3:193\n87#4:200\n84#4,9:201\n94#4:306\n87#4,6:348\n94#4:387\n81#5,6:210\n88#5,6:225\n96#5:305\n81#5,6:316\n88#5,6:331\n96#5:340\n81#5,6:354\n88#5,6:369\n96#5:386\n81#5,6:399\n88#5,6:414\n96#5:425\n402#6,9:216\n411#6:231\n412#6,2:303\n402#6,9:322\n411#6,3:337\n402#6,9:360\n411#6:375\n412#6,2:384\n402#6,9:405\n411#6:420\n412#6,2:423\n2222#7:244\n2217#7:245\n2109#7,7:246\n2116#7,3:266\n2111#7,19:269\n625#8,7:256\n142#9:294\n142#9:295\n142#9:296\n142#9:307\n142#9:308\n142#9:309\n142#9:346\n142#9:347\n142#9:388\n142#9:421\n142#9:422\n99#10,6:310\n106#10:341\n99#10:389\n96#10,9:390\n106#10:426\n85#11:342\n85#11:343\n117#11,2:344\n2199#12:376\n2200#12:383\n*S KotlinDebug\n*F\n+ 1 SocialMediaFab.kt\ncom/darkdeveloper/kawaiianimes/ui/components/SocialMediaFabKt\n*L\n56#1:187,6\n59#1:194,6\n74#1:232,6\n75#1:238,6\n97#1:253,3\n97#1:263,3\n103#1:288,6\n131#1:297,6\n86#1:377,6\n57#1:193\n67#1:200\n67#1:201,9\n67#1:306\n77#1:348,6\n77#1:387\n67#1:210,6\n67#1:225,6\n67#1:305\n158#1:316,6\n158#1:331,6\n158#1:340\n77#1:354,6\n77#1:369,6\n77#1:386\n110#1:399,6\n110#1:414,6\n110#1:425\n67#1:216,9\n67#1:231\n67#1:303,2\n158#1:322,9\n158#1:337,3\n77#1:360,9\n77#1:375\n77#1:384,2\n110#1:405,9\n110#1:420\n110#1:423,2\n97#1:244\n97#1:245\n97#1:246,7\n97#1:266,3\n97#1:269,19\n97#1:256,7\n104#1:294\n105#1:295\n108#1:296\n160#1:307\n161#1:308\n164#1:309\n78#1:346\n79#1:347\n111#1:388\n118#1:421\n121#1:422\n158#1:310,6\n158#1:341\n110#1:389\n110#1:390,9\n110#1:426\n97#1:342\n56#1:343\n56#1:344,2\n82#1:376\n82#1:383\n*E\n"})
public final class SocialMediaFabKt {
    private static final Unit SocialMediaFab$lambda$5(Modifier $modifier, boolean $compact, int $$changed, int $$default, Composer $composer, int $force) {
        SocialMediaFab($modifier, $compact, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit SocialMediaItem$lambda$1(String $emoji, String $title, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        SocialMediaItem($emoji, $title, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x051c  */
    /* JADX WARN: Code duplicated, block: B:106:0x052a  */
    /* JADX WARN: Code duplicated, block: B:107:0x052f  */
    /* JADX WARN: Code duplicated, block: B:110:0x0552  */
    /* JADX WARN: Code duplicated, block: B:111:0x0556  */
    /* JADX WARN: Code duplicated, block: B:114:0x0567  */
    /* JADX WARN: Code duplicated, block: B:116:0x0572  */
    /* JADX WARN: Code duplicated, block: B:120:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:122:0x05f1  */
    /* JADX WARN: Code duplicated, block: B:123:0x0608  */
    /* JADX WARN: Code duplicated, block: B:125:0x066f  */
    /* JADX WARN: Code duplicated, block: B:127:0x06b8  */
    /* JADX WARN: Code duplicated, block: B:128:0x06db  */
    /* JADX WARN: Code duplicated, block: B:133:0x070d  */
    /* JADX WARN: Code duplicated, block: B:136:0x071d  */
    /* JADX WARN: Code duplicated, block: B:139:0x072e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x003c  */
    /* JADX WARN: Code duplicated, block: B:15:0x0043  */
    /* JADX WARN: Code duplicated, block: B:17:0x004a  */
    /* JADX WARN: Code duplicated, block: B:19:0x0056  */
    /* JADX WARN: Code duplicated, block: B:20:0x005b  */
    /* JADX WARN: Code duplicated, block: B:24:0x006b  */
    /* JADX WARN: Code duplicated, block: B:25:0x006f  */
    /* JADX WARN: Code duplicated, block: B:28:0x007c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0083  */
    /* JADX WARN: Code duplicated, block: B:33:0x0091  */
    /* JADX WARN: Code duplicated, block: B:36:0x0099  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:43:0x010b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0158  */
    /* JADX WARN: Code duplicated, block: B:47:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:50:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:51:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:54:0x028e  */
    /* JADX WARN: Code duplicated, block: B:55:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:58:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:59:0x031e  */
    /* JADX WARN: Code duplicated, block: B:62:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:64:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:65:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:68:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:70:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:72:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:73:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:83:0x044e  */
    /* JADX WARN: Code duplicated, block: B:86:0x0481  */
    /* JADX WARN: Code duplicated, block: B:89:0x048f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0494  */
    /* JADX WARN: Code duplicated, block: B:93:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:94:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:97:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:99:0x04d5  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1821368445, startOffset = 2184, endOffset = 5656)
    @Composable
    public static final void SocialMediaFab(Modifier modifier, boolean compact, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Object it$iv;
        Object obj;
        MutableState expanded$delegate;
        Object it$iv2;
        Object obj2;
        Function0 factory$iv$iv$iv;
        ColumnScope columnScope;
        boolean zSocialMediaFab$lambda$1;
        Modifier modifier2;
        EnterTransition enterTransitionFadeIn$default;
        FiniteAnimationSpec finiteAnimationSpec;
        Object objRememberedValue;
        Object obj3;
        EnterTransition enterTransitionPlus;
        ExitTransition exitTransitionFadeOut$default;
        FiniteAnimationSpec finiteAnimationSpec2;
        Object objRememberedValue2;
        Object obj4;
        final Transition $this$animateFloat$iv;
        Object currentState;
        boolean it;
        float f;
        boolean z2;
        boolean invalid$iv$iv$iv;
        Object obj5;
        boolean it2;
        float f2;
        Function3 function3;
        boolean z3;
        boolean invalid$iv$iv$iv2;
        Object obj6;
        State rotation$delegate;
        Function2<Composer, Integer, Unit> function2;
        Function2 function2RememberComposableLambda;
        Object it$iv3;
        Object obj7;
        Object it$iv4;
        Object obj8;
        boolean z4;
        boolean invalid$iv$iv$iv3;
        Snapshot.Companion this_$iv$iv$iv;
        Snapshot previousSnapshot$iv$iv$iv;
        Function1 readObserver;
        Function1 observer$iv$iv$iv;
        Snapshot newSnapshot$iv$iv$iv;
        Object obj9;
        Composer $composer2 = $composer.startRestartGroup(1821368445);
        int $dirty = $changed;
        if ((i & 1) == 0) {
            if (($changed & 6) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 4 : 2;
            }
            if ((i & 2) != 0) {
                if (($changed & 48) == 0) {
                    i4 = $dirty;
                    if ($composer2.changed(compact)) {
                        i5 = 32;
                    } else {
                        i5 = 16;
                    }
                }
                if (($dirty & 19) != 18) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 1) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 2) != 0) {
                        compact = false;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1821368445, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.SocialMediaFab (SocialMediaFab.kt:54)");
                    }
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv);
                        obj = value$iv;
                    } else {
                        obj = it$iv;
                    }
                    expanded$delegate = (MutableState) obj;
                    CompositionLocal this_$iv = CompositionLocalsKt.getLocalUriHandler();
                    UriHandler uriHandler = (UriHandler) $composer2.consume(this_$iv);
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv2 = CollectionsKt.listOf(new SocialItem[]{new SocialItem("🎮", "Discord", "https://discord.gg/kawaiianimes"), new SocialItem("▶️", "YouTube", "https://www.youtube.com/@EFAnimeReviews"), new SocialItem("🎵", "TikTok", "https://www.tiktok.com/@kawaii.animess")});
                        $composer2.updateRememberedValue(value$iv2);
                        obj2 = value$iv2;
                    } else {
                        obj2 = it$iv2;
                    }
                    List items = (List) obj2;
                    Modifier modifier$iv = modifier;
                    Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getEnd();
                    int $changed$iv = 384 | (14 & $dirty);
                    MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), horizontalAlignment$iv, $composer2, (14 & ($changed$iv >> 3)) | (112 & ($changed$iv >> 3)));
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
                    int $changed2 = 6 | (112 & ($changed$iv >> 6));
                    columnScope = ColumnScopeInstance.INSTANCE;
                    zSocialMediaFab$lambda$1 = SocialMediaFab$lambda$1(expanded$delegate);
                    modifier2 = null;
                    enterTransitionFadeIn$default = EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null);
                    finiteAnimationSpec = null;
                    objRememberedValue = $composer2.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        Object it$iv5 = (v0) -> {
                            return SocialMediaFab$lambda$4$0$0(v0);
                        };
                        columnScope = columnScope;
                        zSocialMediaFab$lambda$1 = zSocialMediaFab$lambda$1;
                        modifier2 = null;
                        enterTransitionFadeIn$default = enterTransitionFadeIn$default;
                        finiteAnimationSpec = null;
                        $composer2.updateRememberedValue(it$iv5);
                        obj3 = it$iv5;
                    } else {
                        obj3 = objRememberedValue;
                    }
                    enterTransitionPlus = enterTransitionFadeIn$default.plus(EnterExitTransitionKt.slideInVertically$default(finiteAnimationSpec, (Function1) obj3, 1, (Object) null)).plus(EnterExitTransitionKt.expandVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null));
                    exitTransitionFadeOut$default = EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null);
                    finiteAnimationSpec2 = null;
                    objRememberedValue2 = $composer2.rememberedValue();
                    if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                        ColumnScope columnScope2 = columnScope;
                        Object value$iv3 = (v0) -> {
                            return SocialMediaFab$lambda$4$1$0(v0);
                        };
                        columnScope = columnScope2;
                        zSocialMediaFab$lambda$1 = zSocialMediaFab$lambda$1;
                        modifier2 = null;
                        enterTransitionPlus = enterTransitionPlus;
                        exitTransitionFadeOut$default = exitTransitionFadeOut$default;
                        finiteAnimationSpec2 = null;
                        $composer2.updateRememberedValue(value$iv3);
                        obj4 = value$iv3;
                    } else {
                        obj4 = objRememberedValue2;
                    }
                    AnimatedVisibilityKt.AnimatedVisibility(columnScope, zSocialMediaFab$lambda$1, modifier2, enterTransitionPlus, exitTransitionFadeOut$default.plus(EnterExitTransitionKt.slideOutVertically$default(finiteAnimationSpec2, (Function1) obj4, 1, (Object) null)).plus(EnterExitTransitionKt.shrinkVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-589824401, true, (v3, v4, v5) -> {
                        return SocialMediaFab$lambda$4$2(r8, r9, r10, v3, v4, v5);
                    }, $composer2, 54), $composer2, 1600512 | (14 & $changed2), 18);
                    $this$animateFloat$iv = TransitionKt.updateTransition(Boolean.valueOf(SocialMediaFab$lambda$1(expanded$delegate)), "fab_transition", $composer2, 48, 0);
                    Function3 transitionSpec$iv = new Function3<Transition.Segment<Boolean>, Composer, Integer, SpringSpec<Float>>() { // from class: com.darkdeveloper.kawaiianimes.ui.components.SocialMediaFabKt$SocialMediaFab$lambda$4$$inlined$animateFloat$1
                        @FunctionKeyMeta(key = -985243360, startOffset = 95565, endOffset = 95589)
                        @Composable
                        private static SpringSpec<Float> invoke$302a0901(Composer $composer3, int $changed3) {
                            $composer3.startReplaceGroup(-985243360);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-985243360, $changed3, -1, "androidx.compose.animation.core.animateFloat.<anonymous> (Transition.kt:2217)");
                            }
                            SpringSpec<Float> springSpecSpring$default = AnimationSpecKt.spring$default(0.0f, 0.0f, (Object) null, 7, (Object) null);
                            $composer3.endReplaceGroup();
                            return springSpecSpring$default;
                        }

                        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                            Composer composer = (Composer) p2;
                            int iIntValue = ((Number) p3).intValue();
                            composer.startReplaceGroup(-985243360);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-985243360, iIntValue, -1, "androidx.compose.animation.core.animateFloat.<anonymous> (Transition.kt:2217)");
                            }
                            SpringSpec springSpecSpring$default = AnimationSpecKt.spring$default(0.0f, 0.0f, (Object) null, 7, (Object) null);
                            composer.endReplaceGroup();
                            return springSpecSpring$default;
                        }
                    };
                    TwoWayConverter typeConverter$iv$iv = VectorConvertersKt.getVectorConverter(FloatCompanionObject.INSTANCE);
                    if ($this$animateFloat$iv.isSeeking()) {
                        $composer2.startReplaceGroup(1666827533);
                        $composer2.endReplaceGroup();
                        currentState = $this$animateFloat$iv.getCurrentState();
                    } else {
                        $composer2.startReplaceGroup(1666573488);
                        if ($composer2.changed($this$animateFloat$iv)) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        invalid$iv$iv$iv3 = z4;
                        Object it$iv$iv$iv = $composer2.rememberedValue();
                        if (!invalid$iv$iv$iv3 || it$iv$iv$iv == Composer.Companion.getEmpty()) {
                            this_$iv$iv$iv = Snapshot.Companion;
                            previousSnapshot$iv$iv$iv = this_$iv$iv$iv.getCurrentThreadSnapshot();
                            if (previousSnapshot$iv$iv$iv != null) {
                                readObserver = previousSnapshot$iv$iv$iv.getReadObserver();
                            } else {
                                readObserver = null;
                            }
                            observer$iv$iv$iv = readObserver;
                            newSnapshot$iv$iv$iv = this_$iv$iv$iv.makeCurrentNonObservable(previousSnapshot$iv$iv$iv);
                            try {
                                Object value$iv$iv$iv = $this$animateFloat$iv.getCurrentState();
                                this_$iv$iv$iv.restoreNonObservable(previousSnapshot$iv$iv$iv, newSnapshot$iv$iv$iv, observer$iv$iv$iv);
                                $composer2.updateRememberedValue(value$iv$iv$iv);
                                obj9 = value$iv$iv$iv;
                            } catch (Throwable th) {
                                this_$iv$iv$iv.restoreNonObservable(previousSnapshot$iv$iv$iv, newSnapshot$iv$iv$iv, observer$iv$iv$iv);
                                throw th;
                            }
                        } else {
                            obj9 = it$iv$iv$iv;
                        }
                        $composer2.endReplaceGroup();
                        currentState = obj9;
                    }
                    it = ((Boolean) currentState).booleanValue();
                    $composer2.startReplaceGroup(991277247);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(991277247, 0, -1, "com.darkdeveloper.kawaiianimes.ui.components.SocialMediaFab.<anonymous>.<anonymous> (SocialMediaFab.kt:97)");
                    }
                    if (it) {
                        f = 135.0f;
                    } else {
                        f = 0.0f;
                    }
                    $composer2.endReplaceGroup();
                    Object initialValue$iv$iv = Float.valueOf(f);
                    if ($composer2.changed($this$animateFloat$iv)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    invalid$iv$iv$iv = z2;
                    Object it$iv$iv$iv2 = $composer2.rememberedValue();
                    if (!invalid$iv$iv$iv || it$iv$iv$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv$iv$iv2 = SnapshotStateKt.derivedStateOf(new Function0<Boolean>() { // from class: com.darkdeveloper.kawaiianimes.ui.components.SocialMediaFabKt$SocialMediaFab$lambda$4$$inlined$animateFloat$2
                            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Boolean, java.lang.Object] */
                            public final Boolean invoke() {
                                return $this$animateFloat$iv.getTargetState();
                            }
                        });
                        $composer2.updateRememberedValue(value$iv$iv$iv2);
                        obj5 = value$iv$iv$iv2;
                    } else {
                        obj5 = it$iv$iv$iv2;
                    }
                    it2 = ((Boolean) ((State) obj5).getValue()).booleanValue();
                    $composer2.startReplaceGroup(991277247);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(991277247, 0, -1, "com.darkdeveloper.kawaiianimes.ui.components.SocialMediaFab.<anonymous>.<anonymous> (SocialMediaFab.kt:97)");
                    }
                    if (it2) {
                        f2 = 135.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    $composer2.endReplaceGroup();
                    Object targetValue$iv$iv = Float.valueOf(f2);
                    function3 = transitionSpec$iv;
                    if ($composer2.changed($this$animateFloat$iv)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    invalid$iv$iv$iv2 = z3;
                    Object it$iv$iv$iv3 = $composer2.rememberedValue();
                    if (!invalid$iv$iv$iv2 || it$iv$iv$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv$iv$iv3 = SnapshotStateKt.derivedStateOf(new Function0<Transition.Segment<Boolean>>() { // from class: com.darkdeveloper.kawaiianimes.ui.components.SocialMediaFabKt$SocialMediaFab$lambda$4$$inlined$animateFloat$3
                            private Transition.Segment<Boolean> invoke() {
                                return $this$animateFloat$iv.getSegment();
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final /* bridge */ /* synthetic */ Object m990invoke() {
                                return $this$animateFloat$iv.getSegment();
                            }
                        });
                        function3 = function3;
                        $composer2.updateRememberedValue(value$iv$iv$iv3);
                        obj6 = value$iv$iv$iv3;
                    } else {
                        obj6 = it$iv$iv$iv3;
                    }
                    FiniteAnimationSpec animationSpec$iv$iv = (FiniteAnimationSpec) function3.invoke(((State) obj6).getValue(), $composer2, 0);
                    rotation$delegate = TransitionKt.createTransitionAnimation($this$animateFloat$iv, initialValue$iv$iv, targetValue$iv$iv, animationSpec$iv$iv, typeConverter$iv$iv, "rotation", $composer2, 196608);
                    if (compact) {
                        $composer2.startReplaceGroup(-1859023886);
                        it$iv4 = $composer2.rememberedValue();
                        if (it$iv4 == Composer.Companion.getEmpty()) {
                            Object value$iv4 = () -> {
                                return SocialMediaFab$lambda$4$5$0(r0);
                            };
                            $composer2.updateRememberedValue(value$iv4);
                            obj8 = value$iv4;
                        } else {
                            obj8 = it$iv4;
                        }
                        SurfaceKt.Surface-o_FOJdg((Function0) obj8, SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48.0f)), false, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16.0f)), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0.0f, Dp.constructor-impl(6.0f), (BorderStroke) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(840368801, true, (v1, v2) -> {
                            return SocialMediaFab$lambda$4$6(r12, v1, v2);
                        }, $composer2, 54), $composer2, 12779574, 6, 836);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(-1857932035);
                        long j = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU();
                        ComposableSingletons$SocialMediaFabKt composableSingletons$SocialMediaFabKt = ComposableSingletons$SocialMediaFabKt.INSTANCE;
                        function2 = ComposableSingletons$SocialMediaFabKt.lambda$968949007;
                        function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1615367442, true, (v1, v2) -> {
                            return SocialMediaFab$lambda$4$7(r3, v1, v2);
                        }, $composer2, 54);
                        it$iv3 = $composer2.rememberedValue();
                        if (it$iv3 == Composer.Companion.getEmpty()) {
                            Object it$iv6 = () -> {
                                return SocialMediaFab$lambda$4$8$0(r0);
                            };
                            function2 = function2;
                            function2RememberComposableLambda = function2RememberComposableLambda;
                            $composer2.updateRememberedValue(it$iv6);
                            obj7 = it$iv6;
                        } else {
                            obj7 = it$iv3;
                        }
                        FloatingActionButtonKt.ExtendedFloatingActionButton-ElI5-7k(function2, function2RememberComposableLambda, (Function0) obj7, (Modifier) null, false, (Shape) null, j, 0L, (FloatingActionButtonElevation) null, (MutableInteractionSource) null, $composer2, 438, 952);
                        $composer2.endReplaceGroup();
                    }
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier3 = modifier;
                    boolean z5 = compact;
                    scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                        return SocialMediaFab$lambda$5(r1, r2, r3, r4, v4, v5);
                    });
                }
            }
            i4 = $dirty;
            i5 = 48;
            $dirty = i4 | i5;
            if (($dirty & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 1) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 2) != 0) {
                    compact = false;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1821368445, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.SocialMediaFab (SocialMediaFab.kt:54)");
                }
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv5 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv5);
                    obj = value$iv5;
                } else {
                    obj = it$iv;
                }
                expanded$delegate = (MutableState) obj;
                CompositionLocal this_$iv2 = CompositionLocalsKt.getLocalUriHandler();
                UriHandler uriHandler2 = (UriHandler) $composer2.consume(this_$iv2);
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv6 = CollectionsKt.listOf(new SocialItem[]{new SocialItem("🎮", "Discord", "https://discord.gg/kawaiianimes"), new SocialItem("▶️", "YouTube", "https://www.youtube.com/@EFAnimeReviews"), new SocialItem("🎵", "TikTok", "https://www.tiktok.com/@kawaii.animess")});
                    $composer2.updateRememberedValue(value$iv6);
                    obj2 = value$iv6;
                } else {
                    obj2 = it$iv2;
                }
                List items2 = (List) obj2;
                Modifier modifier$iv2 = modifier;
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getEnd();
                int $changed$iv2 = 384 | (14 & $dirty);
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), horizontalAlignment$iv2, $composer2, (14 & ($changed$iv2 >> 3)) | (112 & ($changed$iv2 >> 3)));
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
                int $changed3 = 6 | (112 & ($changed$iv2 >> 6));
                columnScope = ColumnScopeInstance.INSTANCE;
                zSocialMediaFab$lambda$1 = SocialMediaFab$lambda$1(expanded$delegate);
                modifier2 = null;
                enterTransitionFadeIn$default = EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null);
                finiteAnimationSpec = null;
                objRememberedValue = $composer2.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    Object it$iv7 = (v0) -> {
                        return SocialMediaFab$lambda$4$0$0(v0);
                    };
                    columnScope = columnScope;
                    zSocialMediaFab$lambda$1 = zSocialMediaFab$lambda$1;
                    modifier2 = null;
                    enterTransitionFadeIn$default = enterTransitionFadeIn$default;
                    finiteAnimationSpec = null;
                    $composer2.updateRememberedValue(it$iv7);
                    obj3 = it$iv7;
                } else {
                    obj3 = objRememberedValue;
                }
                enterTransitionPlus = enterTransitionFadeIn$default.plus(EnterExitTransitionKt.slideInVertically$default(finiteAnimationSpec, (Function1) obj3, 1, (Object) null)).plus(EnterExitTransitionKt.expandVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null));
                exitTransitionFadeOut$default = EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null);
                finiteAnimationSpec2 = null;
                objRememberedValue2 = $composer2.rememberedValue();
                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                    ColumnScope columnScope3 = columnScope;
                    Object value$iv7 = (v0) -> {
                        return SocialMediaFab$lambda$4$1$0(v0);
                    };
                    columnScope = columnScope3;
                    zSocialMediaFab$lambda$1 = zSocialMediaFab$lambda$1;
                    modifier2 = null;
                    enterTransitionPlus = enterTransitionPlus;
                    exitTransitionFadeOut$default = exitTransitionFadeOut$default;
                    finiteAnimationSpec2 = null;
                    $composer2.updateRememberedValue(value$iv7);
                    obj4 = value$iv7;
                } else {
                    obj4 = objRememberedValue2;
                }
                AnimatedVisibilityKt.AnimatedVisibility(columnScope, zSocialMediaFab$lambda$1, modifier2, enterTransitionPlus, exitTransitionFadeOut$default.plus(EnterExitTransitionKt.slideOutVertically$default(finiteAnimationSpec2, (Function1) obj4, 1, (Object) null)).plus(EnterExitTransitionKt.shrinkVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-589824401, true, (v3, v4, v5) -> {
                    return SocialMediaFab$lambda$4$2(r8, r9, r10, v3, v4, v5);
                }, $composer2, 54), $composer2, 1600512 | (14 & $changed3), 18);
                $this$animateFloat$iv = TransitionKt.updateTransition(Boolean.valueOf(SocialMediaFab$lambda$1(expanded$delegate)), "fab_transition", $composer2, 48, 0);
                Function3 transitionSpec$iv2 = new Function3<Transition.Segment<Boolean>, Composer, Integer, SpringSpec<Float>>() { // from class: com.darkdeveloper.kawaiianimes.ui.components.SocialMediaFabKt$SocialMediaFab$lambda$4$$inlined$animateFloat$1
                    @FunctionKeyMeta(key = -985243360, startOffset = 95565, endOffset = 95589)
                    @Composable
                    private static SpringSpec<Float> invoke$302a0901(Composer $composer3, int $changed4) {
                        $composer3.startReplaceGroup(-985243360);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-985243360, $changed4, -1, "androidx.compose.animation.core.animateFloat.<anonymous> (Transition.kt:2217)");
                        }
                        SpringSpec<Float> springSpecSpring$default = AnimationSpecKt.spring$default(0.0f, 0.0f, (Object) null, 7, (Object) null);
                        $composer3.endReplaceGroup();
                        return springSpecSpring$default;
                    }

                    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        Composer composer = (Composer) p2;
                        int iIntValue = ((Number) p3).intValue();
                        composer.startReplaceGroup(-985243360);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-985243360, iIntValue, -1, "androidx.compose.animation.core.animateFloat.<anonymous> (Transition.kt:2217)");
                        }
                        SpringSpec springSpecSpring$default = AnimationSpecKt.spring$default(0.0f, 0.0f, (Object) null, 7, (Object) null);
                        composer.endReplaceGroup();
                        return springSpecSpring$default;
                    }
                };
                TwoWayConverter typeConverter$iv$iv2 = VectorConvertersKt.getVectorConverter(FloatCompanionObject.INSTANCE);
                if ($this$animateFloat$iv.isSeeking()) {
                    $composer2.startReplaceGroup(1666573488);
                    if ($composer2.changed($this$animateFloat$iv)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    invalid$iv$iv$iv3 = z4;
                    Object it$iv$iv$iv4 = $composer2.rememberedValue();
                    if (invalid$iv$iv$iv3) {
                        this_$iv$iv$iv = Snapshot.Companion;
                        previousSnapshot$iv$iv$iv = this_$iv$iv$iv.getCurrentThreadSnapshot();
                        if (previousSnapshot$iv$iv$iv != null) {
                            readObserver = previousSnapshot$iv$iv$iv.getReadObserver();
                        } else {
                            readObserver = null;
                        }
                        observer$iv$iv$iv = readObserver;
                        newSnapshot$iv$iv$iv = this_$iv$iv$iv.makeCurrentNonObservable(previousSnapshot$iv$iv$iv);
                        Object value$iv$iv$iv4 = $this$animateFloat$iv.getCurrentState();
                        this_$iv$iv$iv.restoreNonObservable(previousSnapshot$iv$iv$iv, newSnapshot$iv$iv$iv, observer$iv$iv$iv);
                        $composer2.updateRememberedValue(value$iv$iv$iv4);
                        obj9 = value$iv$iv$iv4;
                    } else {
                        this_$iv$iv$iv = Snapshot.Companion;
                        previousSnapshot$iv$iv$iv = this_$iv$iv$iv.getCurrentThreadSnapshot();
                        if (previousSnapshot$iv$iv$iv != null) {
                            readObserver = previousSnapshot$iv$iv$iv.getReadObserver();
                        } else {
                            readObserver = null;
                        }
                        observer$iv$iv$iv = readObserver;
                        newSnapshot$iv$iv$iv = this_$iv$iv$iv.makeCurrentNonObservable(previousSnapshot$iv$iv$iv);
                        Object value$iv$iv$iv5 = $this$animateFloat$iv.getCurrentState();
                        this_$iv$iv$iv.restoreNonObservable(previousSnapshot$iv$iv$iv, newSnapshot$iv$iv$iv, observer$iv$iv$iv);
                        $composer2.updateRememberedValue(value$iv$iv$iv5);
                        obj9 = value$iv$iv$iv5;
                    }
                    $composer2.endReplaceGroup();
                    currentState = obj9;
                } else {
                    $composer2.startReplaceGroup(1666827533);
                    $composer2.endReplaceGroup();
                    currentState = $this$animateFloat$iv.getCurrentState();
                }
                it = ((Boolean) currentState).booleanValue();
                $composer2.startReplaceGroup(991277247);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(991277247, 0, -1, "com.darkdeveloper.kawaiianimes.ui.components.SocialMediaFab.<anonymous>.<anonymous> (SocialMediaFab.kt:97)");
                }
                if (it) {
                    f = 135.0f;
                } else {
                    f = 0.0f;
                }
                $composer2.endReplaceGroup();
                Object initialValue$iv$iv2 = Float.valueOf(f);
                if ($composer2.changed($this$animateFloat$iv)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                invalid$iv$iv$iv = z2;
                Object it$iv$iv$iv5 = $composer2.rememberedValue();
                if (invalid$iv$iv$iv) {
                    Object value$iv$iv$iv6 = SnapshotStateKt.derivedStateOf(new Function0<Boolean>() { // from class: com.darkdeveloper.kawaiianimes.ui.components.SocialMediaFabKt$SocialMediaFab$lambda$4$$inlined$animateFloat$2
                        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Boolean, java.lang.Object] */
                        public final Boolean invoke() {
                            return $this$animateFloat$iv.getTargetState();
                        }
                    });
                    $composer2.updateRememberedValue(value$iv$iv$iv6);
                    obj5 = value$iv$iv$iv6;
                } else {
                    Object value$iv$iv$iv7 = SnapshotStateKt.derivedStateOf(new Function0<Boolean>() { // from class: com.darkdeveloper.kawaiianimes.ui.components.SocialMediaFabKt$SocialMediaFab$lambda$4$$inlined$animateFloat$2
                        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Boolean, java.lang.Object] */
                        public final Boolean invoke() {
                            return $this$animateFloat$iv.getTargetState();
                        }
                    });
                    $composer2.updateRememberedValue(value$iv$iv$iv7);
                    obj5 = value$iv$iv$iv7;
                }
                it2 = ((Boolean) ((State) obj5).getValue()).booleanValue();
                $composer2.startReplaceGroup(991277247);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(991277247, 0, -1, "com.darkdeveloper.kawaiianimes.ui.components.SocialMediaFab.<anonymous>.<anonymous> (SocialMediaFab.kt:97)");
                }
                if (it2) {
                    f2 = 135.0f;
                } else {
                    f2 = 0.0f;
                }
                $composer2.endReplaceGroup();
                Object targetValue$iv$iv2 = Float.valueOf(f2);
                function3 = transitionSpec$iv2;
                if ($composer2.changed($this$animateFloat$iv)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                invalid$iv$iv$iv2 = z3;
                Object it$iv$iv$iv6 = $composer2.rememberedValue();
                if (invalid$iv$iv$iv2) {
                    Object value$iv$iv$iv8 = SnapshotStateKt.derivedStateOf(new Function0<Transition.Segment<Boolean>>() { // from class: com.darkdeveloper.kawaiianimes.ui.components.SocialMediaFabKt$SocialMediaFab$lambda$4$$inlined$animateFloat$3
                        private Transition.Segment<Boolean> invoke() {
                            return $this$animateFloat$iv.getSegment();
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final /* bridge */ /* synthetic */ Object m990invoke() {
                            return $this$animateFloat$iv.getSegment();
                        }
                    });
                    function3 = function3;
                    $composer2.updateRememberedValue(value$iv$iv$iv8);
                    obj6 = value$iv$iv$iv8;
                } else {
                    Object value$iv$iv$iv9 = SnapshotStateKt.derivedStateOf(new Function0<Transition.Segment<Boolean>>() { // from class: com.darkdeveloper.kawaiianimes.ui.components.SocialMediaFabKt$SocialMediaFab$lambda$4$$inlined$animateFloat$3
                        private Transition.Segment<Boolean> invoke() {
                            return $this$animateFloat$iv.getSegment();
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final /* bridge */ /* synthetic */ Object m990invoke() {
                            return $this$animateFloat$iv.getSegment();
                        }
                    });
                    function3 = function3;
                    $composer2.updateRememberedValue(value$iv$iv$iv9);
                    obj6 = value$iv$iv$iv9;
                }
                FiniteAnimationSpec animationSpec$iv$iv2 = (FiniteAnimationSpec) function3.invoke(((State) obj6).getValue(), $composer2, 0);
                rotation$delegate = TransitionKt.createTransitionAnimation($this$animateFloat$iv, initialValue$iv$iv2, targetValue$iv$iv2, animationSpec$iv$iv2, typeConverter$iv$iv2, "rotation", $composer2, 196608);
                if (compact) {
                    $composer2.startReplaceGroup(-1859023886);
                    it$iv4 = $composer2.rememberedValue();
                    if (it$iv4 == Composer.Companion.getEmpty()) {
                        Object value$iv8 = () -> {
                            return SocialMediaFab$lambda$4$5$0(r0);
                        };
                        $composer2.updateRememberedValue(value$iv8);
                        obj8 = value$iv8;
                    } else {
                        obj8 = it$iv4;
                    }
                    SurfaceKt.Surface-o_FOJdg((Function0) obj8, SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48.0f)), false, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16.0f)), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0.0f, Dp.constructor-impl(6.0f), (BorderStroke) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(840368801, true, (v1, v2) -> {
                        return SocialMediaFab$lambda$4$6(r12, v1, v2);
                    }, $composer2, 54), $composer2, 12779574, 6, 836);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-1857932035);
                    long j2 = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU();
                    ComposableSingletons$SocialMediaFabKt composableSingletons$SocialMediaFabKt2 = ComposableSingletons$SocialMediaFabKt.INSTANCE;
                    function2 = ComposableSingletons$SocialMediaFabKt.lambda$968949007;
                    function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1615367442, true, (v1, v2) -> {
                        return SocialMediaFab$lambda$4$7(r3, v1, v2);
                    }, $composer2, 54);
                    it$iv3 = $composer2.rememberedValue();
                    if (it$iv3 == Composer.Companion.getEmpty()) {
                        Object it$iv8 = () -> {
                            return SocialMediaFab$lambda$4$8$0(r0);
                        };
                        function2 = function2;
                        function2RememberComposableLambda = function2RememberComposableLambda;
                        $composer2.updateRememberedValue(it$iv8);
                        obj7 = it$iv8;
                    } else {
                        obj7 = it$iv3;
                    }
                    FloatingActionButtonKt.ExtendedFloatingActionButton-ElI5-7k(function2, function2RememberComposableLambda, (Function0) obj7, (Modifier) null, false, (Shape) null, j2, 0L, (FloatingActionButtonElevation) null, (MutableInteractionSource) null, $composer2, 438, 952);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier4 = modifier;
                boolean z6 = compact;
                scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                    return SocialMediaFab$lambda$5(r1, r2, r3, r4, v4, v5);
                });
            }
        }
        i2 = $dirty;
        i3 = 6;
        $dirty = i2 | i3;
        if ((i & 2) != 0) {
            if (($changed & 48) == 0) {
                i4 = $dirty;
                if ($composer2.changed(compact)) {
                    i5 = 32;
                } else {
                    i5 = 16;
                }
            }
            if (($dirty & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 1) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 2) != 0) {
                    compact = false;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1821368445, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.SocialMediaFab (SocialMediaFab.kt:54)");
                }
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv9 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv9);
                    obj = value$iv9;
                } else {
                    obj = it$iv;
                }
                expanded$delegate = (MutableState) obj;
                CompositionLocal this_$iv3 = CompositionLocalsKt.getLocalUriHandler();
                UriHandler uriHandler3 = (UriHandler) $composer2.consume(this_$iv3);
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv10 = CollectionsKt.listOf(new SocialItem[]{new SocialItem("🎮", "Discord", "https://discord.gg/kawaiianimes"), new SocialItem("▶️", "YouTube", "https://www.youtube.com/@EFAnimeReviews"), new SocialItem("🎵", "TikTok", "https://www.tiktok.com/@kawaii.animess")});
                    $composer2.updateRememberedValue(value$iv10);
                    obj2 = value$iv10;
                } else {
                    obj2 = it$iv2;
                }
                List items3 = (List) obj2;
                Modifier modifier$iv3 = modifier;
                Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getEnd();
                int $changed$iv3 = 384 | (14 & $dirty);
                MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), horizontalAlignment$iv3, $composer2, (14 & ($changed$iv3 >> 3)) | (112 & ($changed$iv3 >> 3)));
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
                int $changed4 = 6 | (112 & ($changed$iv3 >> 6));
                columnScope = ColumnScopeInstance.INSTANCE;
                zSocialMediaFab$lambda$1 = SocialMediaFab$lambda$1(expanded$delegate);
                modifier2 = null;
                enterTransitionFadeIn$default = EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null);
                finiteAnimationSpec = null;
                objRememberedValue = $composer2.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    Object it$iv9 = (v0) -> {
                        return SocialMediaFab$lambda$4$0$0(v0);
                    };
                    columnScope = columnScope;
                    zSocialMediaFab$lambda$1 = zSocialMediaFab$lambda$1;
                    modifier2 = null;
                    enterTransitionFadeIn$default = enterTransitionFadeIn$default;
                    finiteAnimationSpec = null;
                    $composer2.updateRememberedValue(it$iv9);
                    obj3 = it$iv9;
                } else {
                    obj3 = objRememberedValue;
                }
                enterTransitionPlus = enterTransitionFadeIn$default.plus(EnterExitTransitionKt.slideInVertically$default(finiteAnimationSpec, (Function1) obj3, 1, (Object) null)).plus(EnterExitTransitionKt.expandVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null));
                exitTransitionFadeOut$default = EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null);
                finiteAnimationSpec2 = null;
                objRememberedValue2 = $composer2.rememberedValue();
                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                    ColumnScope columnScope4 = columnScope;
                    Object value$iv11 = (v0) -> {
                        return SocialMediaFab$lambda$4$1$0(v0);
                    };
                    columnScope = columnScope4;
                    zSocialMediaFab$lambda$1 = zSocialMediaFab$lambda$1;
                    modifier2 = null;
                    enterTransitionPlus = enterTransitionPlus;
                    exitTransitionFadeOut$default = exitTransitionFadeOut$default;
                    finiteAnimationSpec2 = null;
                    $composer2.updateRememberedValue(value$iv11);
                    obj4 = value$iv11;
                } else {
                    obj4 = objRememberedValue2;
                }
                AnimatedVisibilityKt.AnimatedVisibility(columnScope, zSocialMediaFab$lambda$1, modifier2, enterTransitionPlus, exitTransitionFadeOut$default.plus(EnterExitTransitionKt.slideOutVertically$default(finiteAnimationSpec2, (Function1) obj4, 1, (Object) null)).plus(EnterExitTransitionKt.shrinkVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-589824401, true, (v3, v4, v5) -> {
                    return SocialMediaFab$lambda$4$2(r8, r9, r10, v3, v4, v5);
                }, $composer2, 54), $composer2, 1600512 | (14 & $changed4), 18);
                $this$animateFloat$iv = TransitionKt.updateTransition(Boolean.valueOf(SocialMediaFab$lambda$1(expanded$delegate)), "fab_transition", $composer2, 48, 0);
                Function3 transitionSpec$iv3 = new Function3<Transition.Segment<Boolean>, Composer, Integer, SpringSpec<Float>>() { // from class: com.darkdeveloper.kawaiianimes.ui.components.SocialMediaFabKt$SocialMediaFab$lambda$4$$inlined$animateFloat$1
                    @FunctionKeyMeta(key = -985243360, startOffset = 95565, endOffset = 95589)
                    @Composable
                    private static SpringSpec<Float> invoke$302a0901(Composer $composer3, int $changed5) {
                        $composer3.startReplaceGroup(-985243360);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-985243360, $changed5, -1, "androidx.compose.animation.core.animateFloat.<anonymous> (Transition.kt:2217)");
                        }
                        SpringSpec<Float> springSpecSpring$default = AnimationSpecKt.spring$default(0.0f, 0.0f, (Object) null, 7, (Object) null);
                        $composer3.endReplaceGroup();
                        return springSpecSpring$default;
                    }

                    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        Composer composer = (Composer) p2;
                        int iIntValue = ((Number) p3).intValue();
                        composer.startReplaceGroup(-985243360);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-985243360, iIntValue, -1, "androidx.compose.animation.core.animateFloat.<anonymous> (Transition.kt:2217)");
                        }
                        SpringSpec springSpecSpring$default = AnimationSpecKt.spring$default(0.0f, 0.0f, (Object) null, 7, (Object) null);
                        composer.endReplaceGroup();
                        return springSpecSpring$default;
                    }
                };
                TwoWayConverter typeConverter$iv$iv3 = VectorConvertersKt.getVectorConverter(FloatCompanionObject.INSTANCE);
                if ($this$animateFloat$iv.isSeeking()) {
                    $composer2.startReplaceGroup(1666573488);
                    if ($composer2.changed($this$animateFloat$iv)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    invalid$iv$iv$iv3 = z4;
                    Object it$iv$iv$iv7 = $composer2.rememberedValue();
                    if (invalid$iv$iv$iv3) {
                        this_$iv$iv$iv = Snapshot.Companion;
                        previousSnapshot$iv$iv$iv = this_$iv$iv$iv.getCurrentThreadSnapshot();
                        if (previousSnapshot$iv$iv$iv != null) {
                            readObserver = previousSnapshot$iv$iv$iv.getReadObserver();
                        } else {
                            readObserver = null;
                        }
                        observer$iv$iv$iv = readObserver;
                        newSnapshot$iv$iv$iv = this_$iv$iv$iv.makeCurrentNonObservable(previousSnapshot$iv$iv$iv);
                        Object value$iv$iv$iv10 = $this$animateFloat$iv.getCurrentState();
                        this_$iv$iv$iv.restoreNonObservable(previousSnapshot$iv$iv$iv, newSnapshot$iv$iv$iv, observer$iv$iv$iv);
                        $composer2.updateRememberedValue(value$iv$iv$iv10);
                        obj9 = value$iv$iv$iv10;
                    } else {
                        this_$iv$iv$iv = Snapshot.Companion;
                        previousSnapshot$iv$iv$iv = this_$iv$iv$iv.getCurrentThreadSnapshot();
                        if (previousSnapshot$iv$iv$iv != null) {
                            readObserver = previousSnapshot$iv$iv$iv.getReadObserver();
                        } else {
                            readObserver = null;
                        }
                        observer$iv$iv$iv = readObserver;
                        newSnapshot$iv$iv$iv = this_$iv$iv$iv.makeCurrentNonObservable(previousSnapshot$iv$iv$iv);
                        Object value$iv$iv$iv11 = $this$animateFloat$iv.getCurrentState();
                        this_$iv$iv$iv.restoreNonObservable(previousSnapshot$iv$iv$iv, newSnapshot$iv$iv$iv, observer$iv$iv$iv);
                        $composer2.updateRememberedValue(value$iv$iv$iv11);
                        obj9 = value$iv$iv$iv11;
                    }
                    $composer2.endReplaceGroup();
                    currentState = obj9;
                } else {
                    $composer2.startReplaceGroup(1666827533);
                    $composer2.endReplaceGroup();
                    currentState = $this$animateFloat$iv.getCurrentState();
                }
                it = ((Boolean) currentState).booleanValue();
                $composer2.startReplaceGroup(991277247);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(991277247, 0, -1, "com.darkdeveloper.kawaiianimes.ui.components.SocialMediaFab.<anonymous>.<anonymous> (SocialMediaFab.kt:97)");
                }
                if (it) {
                    f = 135.0f;
                } else {
                    f = 0.0f;
                }
                $composer2.endReplaceGroup();
                Object initialValue$iv$iv3 = Float.valueOf(f);
                if ($composer2.changed($this$animateFloat$iv)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                invalid$iv$iv$iv = z2;
                Object it$iv$iv$iv8 = $composer2.rememberedValue();
                if (invalid$iv$iv$iv) {
                    Object value$iv$iv$iv12 = SnapshotStateKt.derivedStateOf(new Function0<Boolean>() { // from class: com.darkdeveloper.kawaiianimes.ui.components.SocialMediaFabKt$SocialMediaFab$lambda$4$$inlined$animateFloat$2
                        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Boolean, java.lang.Object] */
                        public final Boolean invoke() {
                            return $this$animateFloat$iv.getTargetState();
                        }
                    });
                    $composer2.updateRememberedValue(value$iv$iv$iv12);
                    obj5 = value$iv$iv$iv12;
                } else {
                    Object value$iv$iv$iv13 = SnapshotStateKt.derivedStateOf(new Function0<Boolean>() { // from class: com.darkdeveloper.kawaiianimes.ui.components.SocialMediaFabKt$SocialMediaFab$lambda$4$$inlined$animateFloat$2
                        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Boolean, java.lang.Object] */
                        public final Boolean invoke() {
                            return $this$animateFloat$iv.getTargetState();
                        }
                    });
                    $composer2.updateRememberedValue(value$iv$iv$iv13);
                    obj5 = value$iv$iv$iv13;
                }
                it2 = ((Boolean) ((State) obj5).getValue()).booleanValue();
                $composer2.startReplaceGroup(991277247);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(991277247, 0, -1, "com.darkdeveloper.kawaiianimes.ui.components.SocialMediaFab.<anonymous>.<anonymous> (SocialMediaFab.kt:97)");
                }
                if (it2) {
                    f2 = 135.0f;
                } else {
                    f2 = 0.0f;
                }
                $composer2.endReplaceGroup();
                Object targetValue$iv$iv3 = Float.valueOf(f2);
                function3 = transitionSpec$iv3;
                if ($composer2.changed($this$animateFloat$iv)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                invalid$iv$iv$iv2 = z3;
                Object it$iv$iv$iv9 = $composer2.rememberedValue();
                if (invalid$iv$iv$iv2) {
                    Object value$iv$iv$iv14 = SnapshotStateKt.derivedStateOf(new Function0<Transition.Segment<Boolean>>() { // from class: com.darkdeveloper.kawaiianimes.ui.components.SocialMediaFabKt$SocialMediaFab$lambda$4$$inlined$animateFloat$3
                        private Transition.Segment<Boolean> invoke() {
                            return $this$animateFloat$iv.getSegment();
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final /* bridge */ /* synthetic */ Object m990invoke() {
                            return $this$animateFloat$iv.getSegment();
                        }
                    });
                    function3 = function3;
                    $composer2.updateRememberedValue(value$iv$iv$iv14);
                    obj6 = value$iv$iv$iv14;
                } else {
                    Object value$iv$iv$iv15 = SnapshotStateKt.derivedStateOf(new Function0<Transition.Segment<Boolean>>() { // from class: com.darkdeveloper.kawaiianimes.ui.components.SocialMediaFabKt$SocialMediaFab$lambda$4$$inlined$animateFloat$3
                        private Transition.Segment<Boolean> invoke() {
                            return $this$animateFloat$iv.getSegment();
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final /* bridge */ /* synthetic */ Object m990invoke() {
                            return $this$animateFloat$iv.getSegment();
                        }
                    });
                    function3 = function3;
                    $composer2.updateRememberedValue(value$iv$iv$iv15);
                    obj6 = value$iv$iv$iv15;
                }
                FiniteAnimationSpec animationSpec$iv$iv3 = (FiniteAnimationSpec) function3.invoke(((State) obj6).getValue(), $composer2, 0);
                rotation$delegate = TransitionKt.createTransitionAnimation($this$animateFloat$iv, initialValue$iv$iv3, targetValue$iv$iv3, animationSpec$iv$iv3, typeConverter$iv$iv3, "rotation", $composer2, 196608);
                if (compact) {
                    $composer2.startReplaceGroup(-1859023886);
                    it$iv4 = $composer2.rememberedValue();
                    if (it$iv4 == Composer.Companion.getEmpty()) {
                        Object value$iv12 = () -> {
                            return SocialMediaFab$lambda$4$5$0(r0);
                        };
                        $composer2.updateRememberedValue(value$iv12);
                        obj8 = value$iv12;
                    } else {
                        obj8 = it$iv4;
                    }
                    SurfaceKt.Surface-o_FOJdg((Function0) obj8, SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48.0f)), false, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16.0f)), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0.0f, Dp.constructor-impl(6.0f), (BorderStroke) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(840368801, true, (v1, v2) -> {
                        return SocialMediaFab$lambda$4$6(r12, v1, v2);
                    }, $composer2, 54), $composer2, 12779574, 6, 836);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-1857932035);
                    long j3 = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU();
                    ComposableSingletons$SocialMediaFabKt composableSingletons$SocialMediaFabKt3 = ComposableSingletons$SocialMediaFabKt.INSTANCE;
                    function2 = ComposableSingletons$SocialMediaFabKt.lambda$968949007;
                    function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1615367442, true, (v1, v2) -> {
                        return SocialMediaFab$lambda$4$7(r3, v1, v2);
                    }, $composer2, 54);
                    it$iv3 = $composer2.rememberedValue();
                    if (it$iv3 == Composer.Companion.getEmpty()) {
                        Object it$iv10 = () -> {
                            return SocialMediaFab$lambda$4$8$0(r0);
                        };
                        function2 = function2;
                        function2RememberComposableLambda = function2RememberComposableLambda;
                        $composer2.updateRememberedValue(it$iv10);
                        obj7 = it$iv10;
                    } else {
                        obj7 = it$iv3;
                    }
                    FloatingActionButtonKt.ExtendedFloatingActionButton-ElI5-7k(function2, function2RememberComposableLambda, (Function0) obj7, (Modifier) null, false, (Shape) null, j3, 0L, (FloatingActionButtonElevation) null, (MutableInteractionSource) null, $composer2, 438, 952);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier5 = modifier;
                boolean z7 = compact;
                scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                    return SocialMediaFab$lambda$5(r1, r2, r3, r4, v4, v5);
                });
            }
        }
        i4 = $dirty;
        i5 = 48;
        $dirty = i4 | i5;
        if (($dirty & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 1) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if ((i & 2) != 0) {
                compact = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1821368445, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.SocialMediaFab (SocialMediaFab.kt:54)");
            }
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv13 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv13);
                obj = value$iv13;
            } else {
                obj = it$iv;
            }
            expanded$delegate = (MutableState) obj;
            CompositionLocal this_$iv4 = CompositionLocalsKt.getLocalUriHandler();
            UriHandler uriHandler4 = (UriHandler) $composer2.consume(this_$iv4);
            it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv14 = CollectionsKt.listOf(new SocialItem[]{new SocialItem("🎮", "Discord", "https://discord.gg/kawaiianimes"), new SocialItem("▶️", "YouTube", "https://www.youtube.com/@EFAnimeReviews"), new SocialItem("🎵", "TikTok", "https://www.tiktok.com/@kawaii.animess")});
                $composer2.updateRememberedValue(value$iv14);
                obj2 = value$iv14;
            } else {
                obj2 = it$iv2;
            }
            List items4 = (List) obj2;
            Modifier modifier$iv4 = modifier;
            Alignment.Horizontal horizontalAlignment$iv4 = Alignment.Companion.getEnd();
            int $changed$iv4 = 384 | (14 & $dirty);
            MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), horizontalAlignment$iv4, $composer2, (14 & ($changed$iv4 >> 3)) | (112 & ($changed$iv4 >> 3)));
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
            int $changed5 = 6 | (112 & ($changed$iv4 >> 6));
            columnScope = ColumnScopeInstance.INSTANCE;
            zSocialMediaFab$lambda$1 = SocialMediaFab$lambda$1(expanded$delegate);
            modifier2 = null;
            enterTransitionFadeIn$default = EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null);
            finiteAnimationSpec = null;
            objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object it$iv11 = (v0) -> {
                    return SocialMediaFab$lambda$4$0$0(v0);
                };
                columnScope = columnScope;
                zSocialMediaFab$lambda$1 = zSocialMediaFab$lambda$1;
                modifier2 = null;
                enterTransitionFadeIn$default = enterTransitionFadeIn$default;
                finiteAnimationSpec = null;
                $composer2.updateRememberedValue(it$iv11);
                obj3 = it$iv11;
            } else {
                obj3 = objRememberedValue;
            }
            enterTransitionPlus = enterTransitionFadeIn$default.plus(EnterExitTransitionKt.slideInVertically$default(finiteAnimationSpec, (Function1) obj3, 1, (Object) null)).plus(EnterExitTransitionKt.expandVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null));
            exitTransitionFadeOut$default = EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null);
            finiteAnimationSpec2 = null;
            objRememberedValue2 = $composer2.rememberedValue();
            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                ColumnScope columnScope5 = columnScope;
                Object value$iv15 = (v0) -> {
                    return SocialMediaFab$lambda$4$1$0(v0);
                };
                columnScope = columnScope5;
                zSocialMediaFab$lambda$1 = zSocialMediaFab$lambda$1;
                modifier2 = null;
                enterTransitionPlus = enterTransitionPlus;
                exitTransitionFadeOut$default = exitTransitionFadeOut$default;
                finiteAnimationSpec2 = null;
                $composer2.updateRememberedValue(value$iv15);
                obj4 = value$iv15;
            } else {
                obj4 = objRememberedValue2;
            }
            AnimatedVisibilityKt.AnimatedVisibility(columnScope, zSocialMediaFab$lambda$1, modifier2, enterTransitionPlus, exitTransitionFadeOut$default.plus(EnterExitTransitionKt.slideOutVertically$default(finiteAnimationSpec2, (Function1) obj4, 1, (Object) null)).plus(EnterExitTransitionKt.shrinkVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-589824401, true, (v3, v4, v5) -> {
                return SocialMediaFab$lambda$4$2(r8, r9, r10, v3, v4, v5);
            }, $composer2, 54), $composer2, 1600512 | (14 & $changed5), 18);
            $this$animateFloat$iv = TransitionKt.updateTransition(Boolean.valueOf(SocialMediaFab$lambda$1(expanded$delegate)), "fab_transition", $composer2, 48, 0);
            Function3 transitionSpec$iv4 = new Function3<Transition.Segment<Boolean>, Composer, Integer, SpringSpec<Float>>() { // from class: com.darkdeveloper.kawaiianimes.ui.components.SocialMediaFabKt$SocialMediaFab$lambda$4$$inlined$animateFloat$1
                @FunctionKeyMeta(key = -985243360, startOffset = 95565, endOffset = 95589)
                @Composable
                private static SpringSpec<Float> invoke$302a0901(Composer $composer3, int $changed6) {
                    $composer3.startReplaceGroup(-985243360);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-985243360, $changed6, -1, "androidx.compose.animation.core.animateFloat.<anonymous> (Transition.kt:2217)");
                    }
                    SpringSpec<Float> springSpecSpring$default = AnimationSpecKt.spring$default(0.0f, 0.0f, (Object) null, 7, (Object) null);
                    $composer3.endReplaceGroup();
                    return springSpecSpring$default;
                }

                public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    Composer composer = (Composer) p2;
                    int iIntValue = ((Number) p3).intValue();
                    composer.startReplaceGroup(-985243360);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-985243360, iIntValue, -1, "androidx.compose.animation.core.animateFloat.<anonymous> (Transition.kt:2217)");
                    }
                    SpringSpec springSpecSpring$default = AnimationSpecKt.spring$default(0.0f, 0.0f, (Object) null, 7, (Object) null);
                    composer.endReplaceGroup();
                    return springSpecSpring$default;
                }
            };
            TwoWayConverter typeConverter$iv$iv4 = VectorConvertersKt.getVectorConverter(FloatCompanionObject.INSTANCE);
            if ($this$animateFloat$iv.isSeeking()) {
                $composer2.startReplaceGroup(1666573488);
                if ($composer2.changed($this$animateFloat$iv)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                invalid$iv$iv$iv3 = z4;
                Object it$iv$iv$iv10 = $composer2.rememberedValue();
                if (invalid$iv$iv$iv3) {
                    this_$iv$iv$iv = Snapshot.Companion;
                    previousSnapshot$iv$iv$iv = this_$iv$iv$iv.getCurrentThreadSnapshot();
                    if (previousSnapshot$iv$iv$iv != null) {
                        readObserver = previousSnapshot$iv$iv$iv.getReadObserver();
                    } else {
                        readObserver = null;
                    }
                    observer$iv$iv$iv = readObserver;
                    newSnapshot$iv$iv$iv = this_$iv$iv$iv.makeCurrentNonObservable(previousSnapshot$iv$iv$iv);
                    Object value$iv$iv$iv16 = $this$animateFloat$iv.getCurrentState();
                    this_$iv$iv$iv.restoreNonObservable(previousSnapshot$iv$iv$iv, newSnapshot$iv$iv$iv, observer$iv$iv$iv);
                    $composer2.updateRememberedValue(value$iv$iv$iv16);
                    obj9 = value$iv$iv$iv16;
                } else {
                    this_$iv$iv$iv = Snapshot.Companion;
                    previousSnapshot$iv$iv$iv = this_$iv$iv$iv.getCurrentThreadSnapshot();
                    if (previousSnapshot$iv$iv$iv != null) {
                        readObserver = previousSnapshot$iv$iv$iv.getReadObserver();
                    } else {
                        readObserver = null;
                    }
                    observer$iv$iv$iv = readObserver;
                    newSnapshot$iv$iv$iv = this_$iv$iv$iv.makeCurrentNonObservable(previousSnapshot$iv$iv$iv);
                    Object value$iv$iv$iv17 = $this$animateFloat$iv.getCurrentState();
                    this_$iv$iv$iv.restoreNonObservable(previousSnapshot$iv$iv$iv, newSnapshot$iv$iv$iv, observer$iv$iv$iv);
                    $composer2.updateRememberedValue(value$iv$iv$iv17);
                    obj9 = value$iv$iv$iv17;
                }
                $composer2.endReplaceGroup();
                currentState = obj9;
            } else {
                $composer2.startReplaceGroup(1666827533);
                $composer2.endReplaceGroup();
                currentState = $this$animateFloat$iv.getCurrentState();
            }
            it = ((Boolean) currentState).booleanValue();
            $composer2.startReplaceGroup(991277247);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(991277247, 0, -1, "com.darkdeveloper.kawaiianimes.ui.components.SocialMediaFab.<anonymous>.<anonymous> (SocialMediaFab.kt:97)");
            }
            if (it) {
                f = 135.0f;
            } else {
                f = 0.0f;
            }
            $composer2.endReplaceGroup();
            Object initialValue$iv$iv4 = Float.valueOf(f);
            if ($composer2.changed($this$animateFloat$iv)) {
                z2 = true;
            } else {
                z2 = false;
            }
            invalid$iv$iv$iv = z2;
            Object it$iv$iv$iv11 = $composer2.rememberedValue();
            if (invalid$iv$iv$iv) {
                Object value$iv$iv$iv18 = SnapshotStateKt.derivedStateOf(new Function0<Boolean>() { // from class: com.darkdeveloper.kawaiianimes.ui.components.SocialMediaFabKt$SocialMediaFab$lambda$4$$inlined$animateFloat$2
                    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Boolean, java.lang.Object] */
                    public final Boolean invoke() {
                        return $this$animateFloat$iv.getTargetState();
                    }
                });
                $composer2.updateRememberedValue(value$iv$iv$iv18);
                obj5 = value$iv$iv$iv18;
            } else {
                Object value$iv$iv$iv19 = SnapshotStateKt.derivedStateOf(new Function0<Boolean>() { // from class: com.darkdeveloper.kawaiianimes.ui.components.SocialMediaFabKt$SocialMediaFab$lambda$4$$inlined$animateFloat$2
                    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Boolean, java.lang.Object] */
                    public final Boolean invoke() {
                        return $this$animateFloat$iv.getTargetState();
                    }
                });
                $composer2.updateRememberedValue(value$iv$iv$iv19);
                obj5 = value$iv$iv$iv19;
            }
            it2 = ((Boolean) ((State) obj5).getValue()).booleanValue();
            $composer2.startReplaceGroup(991277247);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(991277247, 0, -1, "com.darkdeveloper.kawaiianimes.ui.components.SocialMediaFab.<anonymous>.<anonymous> (SocialMediaFab.kt:97)");
            }
            if (it2) {
                f2 = 135.0f;
            } else {
                f2 = 0.0f;
            }
            $composer2.endReplaceGroup();
            Object targetValue$iv$iv4 = Float.valueOf(f2);
            function3 = transitionSpec$iv4;
            if ($composer2.changed($this$animateFloat$iv)) {
                z3 = true;
            } else {
                z3 = false;
            }
            invalid$iv$iv$iv2 = z3;
            Object it$iv$iv$iv12 = $composer2.rememberedValue();
            if (invalid$iv$iv$iv2) {
                Object value$iv$iv$iv110 = SnapshotStateKt.derivedStateOf(new Function0<Transition.Segment<Boolean>>() { // from class: com.darkdeveloper.kawaiianimes.ui.components.SocialMediaFabKt$SocialMediaFab$lambda$4$$inlined$animateFloat$3
                    private Transition.Segment<Boolean> invoke() {
                        return $this$animateFloat$iv.getSegment();
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final /* bridge */ /* synthetic */ Object m990invoke() {
                        return $this$animateFloat$iv.getSegment();
                    }
                });
                function3 = function3;
                $composer2.updateRememberedValue(value$iv$iv$iv110);
                obj6 = value$iv$iv$iv110;
            } else {
                Object value$iv$iv$iv111 = SnapshotStateKt.derivedStateOf(new Function0<Transition.Segment<Boolean>>() { // from class: com.darkdeveloper.kawaiianimes.ui.components.SocialMediaFabKt$SocialMediaFab$lambda$4$$inlined$animateFloat$3
                    private Transition.Segment<Boolean> invoke() {
                        return $this$animateFloat$iv.getSegment();
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final /* bridge */ /* synthetic */ Object m990invoke() {
                        return $this$animateFloat$iv.getSegment();
                    }
                });
                function3 = function3;
                $composer2.updateRememberedValue(value$iv$iv$iv111);
                obj6 = value$iv$iv$iv111;
            }
            FiniteAnimationSpec animationSpec$iv$iv4 = (FiniteAnimationSpec) function3.invoke(((State) obj6).getValue(), $composer2, 0);
            rotation$delegate = TransitionKt.createTransitionAnimation($this$animateFloat$iv, initialValue$iv$iv4, targetValue$iv$iv4, animationSpec$iv$iv4, typeConverter$iv$iv4, "rotation", $composer2, 196608);
            if (compact) {
                $composer2.startReplaceGroup(-1859023886);
                it$iv4 = $composer2.rememberedValue();
                if (it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv16 = () -> {
                        return SocialMediaFab$lambda$4$5$0(r0);
                    };
                    $composer2.updateRememberedValue(value$iv16);
                    obj8 = value$iv16;
                } else {
                    obj8 = it$iv4;
                }
                SurfaceKt.Surface-o_FOJdg((Function0) obj8, SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48.0f)), false, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16.0f)), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0.0f, Dp.constructor-impl(6.0f), (BorderStroke) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(840368801, true, (v1, v2) -> {
                    return SocialMediaFab$lambda$4$6(r12, v1, v2);
                }, $composer2, 54), $composer2, 12779574, 6, 836);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1857932035);
                long j4 = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU();
                ComposableSingletons$SocialMediaFabKt composableSingletons$SocialMediaFabKt4 = ComposableSingletons$SocialMediaFabKt.INSTANCE;
                function2 = ComposableSingletons$SocialMediaFabKt.lambda$968949007;
                function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1615367442, true, (v1, v2) -> {
                    return SocialMediaFab$lambda$4$7(r3, v1, v2);
                }, $composer2, 54);
                it$iv3 = $composer2.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    Object it$iv12 = () -> {
                        return SocialMediaFab$lambda$4$8$0(r0);
                    };
                    function2 = function2;
                    function2RememberComposableLambda = function2RememberComposableLambda;
                    $composer2.updateRememberedValue(it$iv12);
                    obj7 = it$iv12;
                } else {
                    obj7 = it$iv3;
                }
                FloatingActionButtonKt.ExtendedFloatingActionButton-ElI5-7k(function2, function2RememberComposableLambda, (Function0) obj7, (Modifier) null, false, (Shape) null, j4, 0L, (FloatingActionButtonElevation) null, (MutableInteractionSource) null, $composer2, 438, 952);
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier6 = modifier;
            boolean z8 = compact;
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return SocialMediaFab$lambda$5(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    private static final boolean SocialMediaFab$lambda$1(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void SocialMediaFab$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final int SocialMediaFab$lambda$4$0$0(int it) {
        return it;
    }

    private static final int SocialMediaFab$lambda$4$1$0(int it) {
        return it;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -589824401, startOffset = 3052, endOffset = 3662)
    @Composable
    private static final Unit SocialMediaFab$lambda$4$2(List $items, UriHandler $uriHandler, MutableState $expanded$delegate, AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$AnimatedVisibility, "$this$AnimatedVisibility");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-589824401, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.components.SocialMediaFab.<anonymous>.<anonymous> (SocialMediaFab.kt:76)");
            }
            Modifier modifier$iv = PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, Dp.constructor-impl(8.0f), 7, (Object) null);
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getEnd();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 54);
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            $composer.startReplaceGroup(468609620);
            Iterator it = $items.iterator();
            while (it.hasNext()) {
                SocialItem item = (SocialItem) it.next();
                String emoji = item.getEmoji();
                String title = item.getTitle();
                boolean invalid$iv = $composer.changedInstance($uriHandler) | $composer.changed(item);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = () -> {
                        return SocialMediaFab$lambda$4$2$0$0$0$0(r0, r1, r2);
                    };
                    emoji = emoji;
                    title = title;
                    $composer.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                SocialMediaItem(emoji, title, (Function0) obj, $composer, 0);
            }
            $composer.endReplaceGroup();
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit SocialMediaFab$lambda$4$2$0$0$0$0(UriHandler $uriHandler, SocialItem $item, MutableState $expanded$delegate) {
        $uriHandler.openUri($item.getUrl());
        SocialMediaFab$lambda$2($expanded$delegate, false);
        return Unit.INSTANCE;
    }

    private static final float SocialMediaFab$lambda$4$4(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    private static final Unit SocialMediaFab$lambda$4$5$0(MutableState $expanded$delegate) {
        SocialMediaFab$lambda$2($expanded$delegate, !SocialMediaFab$lambda$1($expanded$delegate));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 840368801, startOffset = 4279, endOffset = 5034)
    @Composable
    private static final Unit SocialMediaFab$lambda$4$6(State $rotation$delegate, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(840368801, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.components.SocialMediaFab.<anonymous>.<anonymous> (SocialMediaFab.kt:109)");
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(10.0f), 0.0f, 2, (Object) null);
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv, $composer, 48);
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            RowScope rowScope = RowScopeInstance.INSTANCE;
            IconKt.Icon-ww6aTOc(AddKt.getAdd(Icons.Filled.INSTANCE), (String) null, RotateKt.rotate(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), SocialMediaFab$lambda$4$4($rotation$delegate)), 0L, $composer, 48, 8);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer, 6);
            TextKt.Text-Nvy7gAk("Redes Sociales", (Modifier) null, 0L, (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 1597446, 0, 262062);
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit SocialMediaFab$lambda$4$8$0(MutableState $expanded$delegate) {
        SocialMediaFab$lambda$2($expanded$delegate, !SocialMediaFab$lambda$1($expanded$delegate));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1615367442, startOffset = 5235, endOffset = 5515)
    @Composable
    private static final Unit SocialMediaFab$lambda$4$7(State $rotation$delegate, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1615367442, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.components.SocialMediaFab.<anonymous>.<anonymous> (SocialMediaFab.kt:133)");
            }
            IconKt.Icon-ww6aTOc(AddKt.getAdd(Icons.Filled.INSTANCE), (String) null, RotateKt.rotate(Modifier.Companion, SocialMediaFab$lambda$4$4($rotation$delegate)), Color.Companion.getWhite-0d7_KjU(), $composer, 3120, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 461266862, startOffset = 5737, endOffset = 6484)
    @Composable
    private static final void SocialMediaItem(String emoji, String title, Function0<Unit> function0, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(461266862);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(emoji) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(title) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if (!$composer2.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(461266862, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.SocialMediaItem (SocialMediaFab.kt:156)");
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(140.0f)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f))), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), (Shape) null, 2, (Object) null), false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null), Dp.constructor-impl(10.0f), Dp.constructor-impl(8.0f));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getSpaceBetween();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 54);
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
            RowScope rowScope = RowScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk(title, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnSurface-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597440 | (14 & ($dirty >> 3)), 0, 262058);
            TextKt.Text-Nvy7gAk(emoji, (Modifier) null, 0L, (TextAutoSize) null, TextUnitKt.getSp(24), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24576 | (14 & $dirty), 0, 262126);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return SocialMediaItem$lambda$1(r1, r2, r3, r4, v4, v5);
            });
        }
    }
}
