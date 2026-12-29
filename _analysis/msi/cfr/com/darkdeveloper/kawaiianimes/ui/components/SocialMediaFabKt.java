/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.AnimatedVisibilityKt
 *  androidx.compose.animation.AnimatedVisibilityScope
 *  androidx.compose.animation.EnterExitTransitionKt
 *  androidx.compose.animation.EnterTransition
 *  androidx.compose.animation.ExitTransition
 *  androidx.compose.animation.core.FiniteAnimationSpec
 *  androidx.compose.animation.core.Transition
 *  androidx.compose.animation.core.Transition$Segment
 *  androidx.compose.animation.core.TransitionKt
 *  androidx.compose.animation.core.TwoWayConverter
 *  androidx.compose.animation.core.VectorConvertersKt
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.ClickableKt
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.layout.SpacerKt
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material.icons.Icons$Filled
 *  androidx.compose.material.icons.filled.AddKt
 *  androidx.compose.material3.FloatingActionButtonKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.SurfaceKt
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
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.runtime.snapshots.Snapshot
 *  androidx.compose.runtime.snapshots.Snapshot$Companion
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.Alignment$Vertical
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.draw.RotateKt
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.platform.CompositionLocalsKt
 *  androidx.compose.ui.platform.UriHandler
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.FloatCompanionObject
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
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
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.AddKt;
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
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.UriHandler;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.ui.components.ComposableSingletons$SocialMediaFabKt;
import com.darkdeveloper.kawaiianimes.ui.components.SocialItem;
import com.darkdeveloper.kawaiianimes.ui.components.SocialMediaFabKt$SocialMediaFab$lambda$4$;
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

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u00004\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\u001a3\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u00a2\u0006\u0002\u0010\u0006\u001a=\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0010H\u0003b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u00a2\u0006\u0002\u0010\u0011\u00a8\u0006\u0012\u00b2\u0006\n\u0010\u0013\u001a\u00020\u0005X\u008a\u008e\u0002\u00b2\u0006\n\u0010\u0014\u001a\u00020\u0015X\u008a\u0084\u0002"}, d2={"SocialMediaFab", "", "modifier", "Landroidx/compose/ui/Modifier;", "compact", "", "(Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "SocialMediaItem", "emoji", "", "title", "onClick", "Lkotlin/Function0;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "expanded", "rotation", ""})
@SourceDebugExtension(value={"SMAP\nSocialMediaFab.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SocialMediaFab.kt\ncom/darkdeveloper/kawaiianimes/ui/components/SocialMediaFabKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 8 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 10 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 12 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,186:1\n1047#2,6:187\n1047#2,6:194\n1047#2,6:232\n1047#2,6:238\n1047#2,3:253\n1050#2,3:263\n1047#2,6:288\n1047#2,6:297\n1047#2,6:377\n75#3:193\n87#4:200\n84#4,9:201\n94#4:306\n87#4,6:348\n94#4:387\n81#5,6:210\n88#5,6:225\n96#5:305\n81#5,6:316\n88#5,6:331\n96#5:340\n81#5,6:354\n88#5,6:369\n96#5:386\n81#5,6:399\n88#5,6:414\n96#5:425\n402#6,9:216\n411#6:231\n412#6,2:303\n402#6,9:322\n411#6,3:337\n402#6,9:360\n411#6:375\n412#6,2:384\n402#6,9:405\n411#6:420\n412#6,2:423\n2222#7:244\n2217#7:245\n2109#7,7:246\n2116#7,3:266\n2111#7,19:269\n625#8,7:256\n142#9:294\n142#9:295\n142#9:296\n142#9:307\n142#9:308\n142#9:309\n142#9:346\n142#9:347\n142#9:388\n142#9:421\n142#9:422\n99#10,6:310\n106#10:341\n99#10:389\n96#10,9:390\n106#10:426\n85#11:342\n85#11:343\n117#11,2:344\n2199#12:376\n2200#12:383\n*S KotlinDebug\n*F\n+ 1 SocialMediaFab.kt\ncom/darkdeveloper/kawaiianimes/ui/components/SocialMediaFabKt\n*L\n56#1:187,6\n59#1:194,6\n74#1:232,6\n75#1:238,6\n97#1:253,3\n97#1:263,3\n103#1:288,6\n131#1:297,6\n86#1:377,6\n57#1:193\n67#1:200\n67#1:201,9\n67#1:306\n77#1:348,6\n77#1:387\n67#1:210,6\n67#1:225,6\n67#1:305\n158#1:316,6\n158#1:331,6\n158#1:340\n77#1:354,6\n77#1:369,6\n77#1:386\n110#1:399,6\n110#1:414,6\n110#1:425\n67#1:216,9\n67#1:231\n67#1:303,2\n158#1:322,9\n158#1:337,3\n77#1:360,9\n77#1:375\n77#1:384,2\n110#1:405,9\n110#1:420\n110#1:423,2\n97#1:244\n97#1:245\n97#1:246,7\n97#1:266,3\n97#1:269,19\n97#1:256,7\n104#1:294\n105#1:295\n108#1:296\n160#1:307\n161#1:308\n164#1:309\n78#1:346\n79#1:347\n111#1:388\n118#1:421\n121#1:422\n158#1:310,6\n158#1:341\n110#1:389\n110#1:390,9\n110#1:426\n97#1:342\n56#1:343\n56#1:344,2\n82#1:376\n82#1:383\n*E\n"})
public final class SocialMediaFabKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1821368445, startOffset=2184, endOffset=5656)
    public static final void SocialMediaFab(Modifier modifier, boolean compact, Composer $composer, int $changed, int n) {
        void var2_3;
        int $dirty2;
        block53: {
            int n2;
            int n3;
            block52: {
                block51: {
                    block50: {
                        int n4;
                        int n5;
                        block49: {
                            block48: {
                                $composer = $composer.startRestartGroup(1821368445);
                                $dirty2 = $changed;
                                if ((n & 1) == 0) break block48;
                                n5 = $dirty2;
                                n4 = 6;
                                break block49;
                            }
                            if (($changed & 6) != 0) break block50;
                            n5 = $dirty2;
                            n4 = $composer.changed((Object)modifier) ? 4 : 2;
                        }
                        $dirty2 = n5 | n4;
                    }
                    if ((n & 2) == 0) break block51;
                    n3 = $dirty2;
                    n2 = 48;
                    break block52;
                }
                if (($changed & 0x30) != 0) break block53;
                n3 = $dirty2;
                n2 = $composer.changed(compact) ? 32 : 16;
            }
            $dirty2 = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty2 & 0x13) != 18, $dirty2 & 1)) {
            void label$iv$iv;
            void typeConverter$iv$iv;
            Object object;
            void transitionSpec$iv$iv;
            Object object2;
            void $this$cache$iv$iv$iv;
            void $composer2;
            Object object3;
            Object it$iv$iv$iv;
            Object $this$cache$iv$iv$iv2;
            Function0 $this$animateValue$iv$iv;
            void label$iv;
            void $changed22;
            Object object4;
            Object object5;
            Object value$iv;
            ColumnScope columnScope;
            void $composer3;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void $composer$iv;
            void horizontalAlignment$iv;
            MeasurePolicy measurePolicy$iv;
            Object object6;
            Object value$iv2;
            void this_$iv;
            MutableState mutableState;
            Object object7;
            Arrangement.Vertical $this$cache$iv;
            Object it$iv;
            if ((n & 1) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if ((n & 2) != 0) {
                compact = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1821368445, (int)$dirty2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.SocialMediaFab (SocialMediaFab.kt:54)");
            }
            if ((it$iv = ($this$cache$iv = $composer).rememberedValue()) == Composer.Companion.getEmpty()) {
                MutableState value$iv3 = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv.updateRememberedValue((Object)value$iv3);
                object7 = value$iv3;
            } else {
                object7 = it$iv;
            }
            MutableState expanded$delegate = mutableState = (MutableState)object7;
            $this$cache$iv = (CompositionLocal)CompositionLocalsKt.getLocalUriHandler();
            Modifier modifier2 = $composer;
            Arrangement.Vertical vertical = modifier2.consume((CompositionLocal)this_$iv);
            UriHandler uriHandler = (UriHandler)vertical;
            Arrangement.Vertical $this$cache$iv2 = $composer;
            Object it$iv2 = $this$cache$iv2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Arrangement.Vertical vertical2 = new SocialItem[3];
                modifier2 = vertical2;
                vertical2[0] = new SocialItem("\ud83c\udfae", "Discord", "https://discord.gg/kawaiianimes");
                modifier2[1] = new SocialItem("\u25b6\ufe0f", "YouTube", "https://www.youtube.com/@EFAnimeReviews");
                modifier2[2] = new SocialItem("\ud83c\udfb5", "TikTok", "https://www.tiktok.com/@kawaii.animess");
                value$iv2 = CollectionsKt.listOf((Object[])modifier2);
                $this$cache$iv2.updateRememberedValue(value$iv2);
                object6 = value$iv2;
            } else {
                object6 = it$iv2;
            }
            modifier2 = (List)object6;
            List items2 = modifier2;
            modifier2 = modifier;
            value$iv2 = Alignment.Companion.getEnd();
            vertical = $composer;
            int $changed$iv2 = 0x180 | 0xE & $dirty2;
            $this$cache$iv2 = Arrangement.INSTANCE.getTop();
            MeasurePolicy $dirty2 = measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)$this$cache$iv2, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)(0xE & $changed$iv2 >> 3 | 0x70 & $changed$iv2 >> 3));
            void $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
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
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv22 = $composer$iv$iv$iv;
            int $composer$iv22 = 6 | 0x70 & $changed$iv2 >> 6;
            materialized$iv$iv = $composer$iv22;
            ColumnScope columnScope2 = compositeKeyHash$iv$iv = (ColumnScope)ColumnScopeInstance.INSTANCE;
            boolean bl = SocialMediaFabKt.SocialMediaFab$lambda$1((MutableState<Boolean>)expanded$delegate);
            Modifier modifier3 = null;
            EnterTransition enterTransition = EnterExitTransitionKt.fadeIn$default(null, (float)0.0f, (int)3, null);
            Object v11 = null;
            Function1 $this$cache$iv3 = $composer3;
            Object it$iv3 = $this$cache$iv3.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                EnterTransition $changed$iv2 = enterTransition;
                boolean $this$Layout_u24lambda_u240$iv$iv2 = bl;
                columnScope = columnScope2;
                it$iv3 = SocialMediaFabKt::SocialMediaFab$lambda$4$0$0;
                columnScope2 = columnScope;
                bl = $this$Layout_u24lambda_u240$iv$iv2;
                modifier3 = null;
                enterTransition = $changed$iv2;
                v11 = null;
                value$iv = it$iv3;
                $this$cache$iv3.updateRememberedValue(value$iv);
                object5 = value$iv;
            } else {
                object5 = value$iv;
            }
            $this$cache$iv3 = (Function1)object5;
            EnterTransition enterTransition2 = enterTransition.plus(EnterExitTransitionKt.slideInVertically$default(v11, (Function1)$this$cache$iv3, (int)1, null)).plus(EnterExitTransitionKt.expandVertically$default(null, null, (boolean)false, null, (int)15, null));
            Object object8 = EnterExitTransitionKt.fadeOut$default(null, (float)0.0f, (int)3, null);
            Object v15 = null;
            $this$cache$iv3 = $composer3;
            it$iv3 = $this$cache$iv3.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                it$iv3 = object8;
                EnterTransition $changed$iv2 = enterTransition2;
                boolean $this$Layout_u24lambda_u240$iv$iv2 = bl;
                columnScope = columnScope2;
                Function1 function1 = SocialMediaFabKt::SocialMediaFab$lambda$4$1$0;
                columnScope2 = columnScope;
                bl = $this$Layout_u24lambda_u240$iv$iv2;
                modifier3 = null;
                enterTransition2 = $changed$iv2;
                object8 = it$iv3;
                v15 = null;
                value$iv = function1;
                $this$cache$iv3.updateRememberedValue(value$iv);
                object4 = value$iv;
            } else {
                object4 = value$iv;
            }
            $this$cache$iv3 = (Function1)object4;
            AnimatedVisibilityKt.AnimatedVisibility((ColumnScope)columnScope2, (boolean)bl, modifier3, (EnterTransition)enterTransition2, (ExitTransition)object8.plus(EnterExitTransitionKt.slideOutVertically$default(v15, (Function1)$this$cache$iv3, (int)1, null)).plus(EnterExitTransitionKt.shrinkVertically$default(null, null, (boolean)false, null, (int)15, null)), null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-589824401, (boolean)true, (arg_0, arg_1, arg_2) -> SocialMediaFabKt.SocialMediaFab$lambda$4$2(items2, uriHandler, expanded$delegate, arg_0, arg_1, arg_2), (Composer)$composer3, (int)54)), (Composer)$composer3, (int)(0x186C00 | 0xE & $changed22), (int)18);
            $this$cache$iv3 = TransitionKt.updateTransition((Object)SocialMediaFabKt.SocialMediaFab$lambda$1((MutableState<Boolean>)expanded$delegate), (String)"fab_transition", (Composer)$composer3, (int)48, (int)0);
            Transition $changed22 = $this$cache$iv3;
            value$iv = "rotation";
            void $composer$iv3 = $composer3;
            Function3 transitionSpec$iv = SocialMediaFab$lambda$4$$inlined$animateFloat$1.INSTANCE;
            TwoWayConverter $changed$iv2 = VectorConvertersKt.getVectorConverter((FloatCompanionObject)FloatCompanionObject.INSTANCE);
            $this$cache$iv3 = label$iv;
            void $composer$iv$iv2 = $composer$iv3;
            if (!$this$animateValue$iv$iv.isSeeking()) {
                Object object9;
                Snapshot newSnapshot$iv$iv$iv;
                Function1 observer$iv$iv$iv;
                $composer$iv$iv2.startReplaceGroup(1666573488);
                label$iv = $composer$iv$iv2;
                boolean invalid$iv$iv$iv = $composer$iv$iv2.changed((Object)$this$animateValue$iv$iv);
                it$iv$iv$iv = $this$cache$iv$iv$iv2.rememberedValue();
                if (invalid$iv$iv$iv || it$iv$iv$iv == Composer.Companion.getEmpty()) {
                    Object object10;
                    Snapshot.Companion this_$iv$iv$iv = Snapshot.Companion;
                    previousSnapshot$iv$iv$iv = this_$iv$iv$iv.getCurrentThreadSnapshot();
                    observer$iv$iv$iv = previousSnapshot$iv$iv$iv != null ? previousSnapshot$iv$iv$iv.getReadObserver() : null;
                    newSnapshot$iv$iv$iv = this_$iv$iv$iv.makeCurrentNonObservable(previousSnapshot$iv$iv$iv);
                    try {
                        object10 = $this$animateValue$iv$iv.getCurrentState();
                    }
                    finally {
                        this_$iv$iv$iv.restoreNonObservable(previousSnapshot$iv$iv$iv, newSnapshot$iv$iv$iv, observer$iv$iv$iv);
                    }
                    Object value$iv$iv$iv = object10;
                    $this$cache$iv$iv$iv2.updateRememberedValue(value$iv$iv$iv);
                    object9 = value$iv$iv$iv;
                } else {
                    object9 = previousSnapshot$iv$iv$iv;
                }
                observer$iv$iv$iv = object9;
                newSnapshot$iv$iv$iv = object9;
                $composer$iv$iv2.endReplaceGroup();
                object3 = newSnapshot$iv$iv$iv;
            } else {
                $composer$iv$iv2.startReplaceGroup(1666827533);
                $composer$iv$iv2.endReplaceGroup();
                object3 = $this$animateValue$iv$iv.getCurrentState();
            }
            $this$cache$iv$iv$iv2 = object3;
            void var64_40 = $composer$iv$iv2;
            boolean it = (Boolean)object3;
            $composer2.startReplaceGroup(991277247);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)991277247, (int)0, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.SocialMediaFab.<anonymous>.<anonymous> (SocialMediaFab.kt:97)");
            }
            float f = it ? 135.0f : 0.0f;
            $composer2.endReplaceGroup();
            Float initialValue$iv$iv = Float.valueOf(f);
            void value$iv$iv$iv = $composer$iv$iv2;
            boolean invalid$iv$iv$iv = $composer$iv$iv2.changed((Object)$this$animateValue$iv$iv);
            it$iv$iv$iv = $this$cache$iv$iv$iv.rememberedValue();
            if (invalid$iv$iv$iv || it$iv$iv$iv == Composer.Companion.getEmpty()) {
                State value$iv$iv$iv2 = SnapshotStateKt.derivedStateOf((Function0)((Function0)new Function0<Boolean>((Transition)$this$animateValue$iv$iv){
                    private /* synthetic */ Transition $this_animateValue;
                    {
                        void var1_1;
                        this.$this_animateValue = var1_1;
                    }

                    public final Boolean invoke() {
                        return this.$this_animateValue.getTargetState();
                    }
                }));
                $this$cache$iv$iv$iv.updateRememberedValue((Object)value$iv$iv$iv2);
                object2 = value$iv$iv$iv2;
            } else {
                object2 = it$iv$iv$iv;
            }
            State value$iv$iv$iv2 = (State)object2;
            $composer2 = $composer$iv$iv2;
            it = (Boolean)value$iv$iv$iv2.getValue();
            $composer2.startReplaceGroup(991277247);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)991277247, (int)0, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.SocialMediaFab.<anonymous>.<anonymous> (SocialMediaFab.kt:97)");
            }
            f = it ? 135.0f : 0.0f;
            $composer2.endReplaceGroup();
            Float targetValue$iv$iv = Float.valueOf(f);
            void v20 = transitionSpec$iv$iv;
            value$iv$iv$iv2 = $composer$iv$iv2;
            boolean invalid$iv$iv$iv2 = $composer$iv$iv2.changed((Object)$this$animateValue$iv$iv);
            Object it$iv$iv$iv2 = $this$cache$iv$iv$iv.rememberedValue();
            if (invalid$iv$iv$iv2 || it$iv$iv$iv2 == Composer.Companion.getEmpty()) {
                void var65_42;
                v20 = var65_42 = v20;
                State value$iv$iv$iv3 = SnapshotStateKt.derivedStateOf((Function0)((Function0)new Function0<Transition.Segment<Boolean>>((Transition)$this$animateValue$iv$iv){
                    private /* synthetic */ Transition $this_animateValue;
                    {
                        void var1_1;
                        this.$this_animateValue = var1_1;
                    }

                    private Transition.Segment<Boolean> invoke() {
                        return this.$this_animateValue.getSegment();
                    }
                }));
                $this$cache$iv$iv$iv.updateRememberedValue((Object)value$iv$iv$iv3);
                object = value$iv$iv$iv3;
            } else {
                object = it$iv$iv$iv2;
            }
            State state2 = (State)object;
            FiniteAnimationSpec animationSpec$iv$iv = (FiniteAnimationSpec)v20.invoke(state2.getValue(), (Object)$composer$iv$iv2, (Object)0);
            State state3 = state2 = TransitionKt.createTransitionAnimation((Transition)$this$animateValue$iv$iv, (Object)initialValue$iv$iv, (Object)targetValue$iv$iv, (FiniteAnimationSpec)animationSpec$iv$iv, (TwoWayConverter)typeConverter$iv$iv, (String)label$iv$iv, (Composer)$composer$iv$iv2, (int)196608);
            State rotation$delegate = state2;
            if (compact) {
                Object object11;
                $composer3.startReplaceGroup(-1859023886);
                void $this$cache$iv4 = $composer3;
                it$iv = $this$cache$iv4.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Function0 value$iv4 = () -> SocialMediaFabKt.SocialMediaFab$lambda$4$5$0(expanded$delegate);
                    $this$cache$iv4.updateRememberedValue((Object)value$iv4);
                    object11 = value$iv4;
                } else {
                    object11 = it$iv;
                }
                $this$animateValue$iv$iv = (Function0)object11;
                SurfaceKt.Surface-o_FOJdg((Function0)$this$animateValue$iv$iv, (Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)48.0f)), (boolean)false, (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)16.0f))), (long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer3, 6).getError-0d7_KjU(), (long)Color.Companion.getWhite-0d7_KjU(), (float)0.0f, (float)Dp.constructor-impl((float)6.0f), null, null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)840368801, (boolean)true, (arg_0, arg_1) -> SocialMediaFabKt.SocialMediaFab$lambda$4$6(rotation$delegate, arg_0, arg_1), (Composer)$composer3, (int)54)), (Composer)$composer3, (int)12779574, (int)6, (int)836);
                $composer3.endReplaceGroup();
            } else {
                Object object12;
                $composer3.startReplaceGroup(-1857932035);
                long l = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer3, 6).getError-0d7_KjU();
                Function2<Composer, Integer, Unit> function2 = ComposableSingletons$SocialMediaFabKt.INSTANCE.getLambda$968949007$KawaiiAnimesKMP_composeApp();
                Function2 function22 = (Function2)ComposableLambdaKt.rememberComposableLambda((int)-1615367442, (boolean)true, (arg_0, arg_1) -> SocialMediaFabKt.SocialMediaFab$lambda$4$7(rotation$delegate, arg_0, arg_1), (Composer)$composer3, (int)54);
                $this$cache$iv = $composer3;
                Object it$iv4 = $this$cache$iv.rememberedValue();
                if (it$iv4 == Composer.Companion.getEmpty()) {
                    state2 = function22;
                    Function2<Composer, Integer, Unit> function23 = function2;
                    it$iv4 = () -> SocialMediaFabKt.SocialMediaFab$lambda$4$8$0(expanded$delegate);
                    function2 = function23;
                    function22 = state2;
                    value$iv = it$iv4;
                    $this$cache$iv.updateRememberedValue(value$iv);
                    object12 = value$iv;
                } else {
                    object12 = it$iv4;
                }
                Function0 function02 = (Function0)object12;
                FloatingActionButtonKt.ExtendedFloatingActionButton-ElI5-7k(function2, (Function2)function22, (Function0)function02, null, (boolean)false, null, (long)l, (long)0L, null, null, (Composer)$composer3, (int)438, (int)952);
                $composer3.endReplaceGroup();
            }
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var2_3.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_4;
            void var1_2;
            Modifier modifier4;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> SocialMediaFabKt.SocialMediaFab$lambda$5(modifier4, (boolean)var1_2, (int)var3_4, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=461266862, startOffset=5737, endOffset=6484)
    private static final void SocialMediaItem(String emoji, String title, Function0<Unit> onClick, Composer $composer, int $changed) {
        void var3_3;
        $composer = $composer.startRestartGroup(461266862);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)emoji) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed((Object)title) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changedInstance(onClick) ? 256 : 128;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)461266862, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.SocialMediaItem (SocialMediaFab.kt:156)");
            }
            Modifier modifier = PaddingKt.padding-VpY3zN4((Modifier)ClickableKt.clickable-oSLSa3U$default((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)140.0f)), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)12.0f)))), (long)MaterialTheme.INSTANCE.getColorScheme($composer, 6).getSurface-0d7_KjU(), null, (int)2, null), (boolean)false, null, null, null, onClick, (int)15, null), (float)Dp.constructor-impl((float)10.0f), (float)Dp.constructor-impl((float)8.0f));
            Alignment.Vertical vertical = Alignment.Companion.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVertical = Arrangement.INSTANCE.getSpaceBetween();
            horizontalOrVertical = (Arrangement.Horizontal)horizontalOrVertical;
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
            TextKt.Text-Nvy7gAk((String)title, null, (long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer2, 6).getOnSurface-0d7_KjU(), null, (long)TextUnitKt.getSp((int)14), null, (FontWeight)FontWeight.Companion.getMedium(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)(0x186000 | 0xE & $dirty >> 3), (int)0, (int)262058);
            TextKt.Text-Nvy7gAk((String)emoji, null, (long)0L, null, (long)TextUnitKt.getSp((int)24), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)(0x6000 | 0xE & $dirty), (int)0, (int)262126);
            $composer$iv$iv$iv.endNode();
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
            scopeUpdateScope.updateScope((arg_0, arg_1) -> SocialMediaFabKt.SocialMediaItem$lambda$1(string2, (String)var1_1, (Function0)var2_2, $changed, arg_0, arg_1));
            return;
        }
    }

    private static final float SocialMediaFab$lambda$4$4(State<Float> $rotation$delegate) {
        State<Float> state2 = $rotation$delegate;
        return ((Number)state2.getValue()).floatValue();
    }

    private static final boolean SocialMediaFab$lambda$1(MutableState<Boolean> $expanded$delegate) {
        State state2 = (State)$expanded$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void SocialMediaFab$lambda$2(MutableState<Boolean> $expanded$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final int SocialMediaFab$lambda$4$0$0(int it) {
        return it;
    }

    private static final int SocialMediaFab$lambda$4$1$0(int it) {
        return it;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SocialMediaFab$lambda$4$2$0$0$0$0(UriHandler $uriHandler, SocialItem $item, MutableState $expanded$delegate) {
        void var2_2;
        void var1_1;
        $uriHandler.openUri(var1_1.getUrl());
        SocialMediaFabKt.SocialMediaFab$lambda$2((MutableState<Boolean>)var2_2, false);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-589824401, startOffset=3052, endOffset=3662)
    private static final Unit SocialMediaFab$lambda$4$2(List $items, UriHandler $uriHandler, MutableState $expanded$delegate, AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer, int $changed2) {
        Intrinsics.checkNotNullParameter((Object)$this$AnimatedVisibility, (String)"$this$AnimatedVisibility");
        if ($composer.shouldExecute(($changed2 & 0x11) != 16, $changed2 & 1)) {
            void var3_3;
            Object object;
            void $composer2;
            Object measurePolicy$iv$iv;
            void modifier$iv$iv;
            void horizontalAlignment$iv;
            void verticalArrangement$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-589824401, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.SocialMediaFab.<anonymous>.<anonymous> (SocialMediaFab.kt:76)");
            }
            $this$AnimatedVisibility = PaddingKt.padding-qDBjuR0$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (float)0.0f, (float)0.0f, (float)Dp.constructor-impl((float)8.0f), (int)7, null);
            Arrangement.Vertical $changed2 = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)6.0f));
            Alignment.Horizontal horizontal = Alignment.Companion.getEnd();
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)54);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv2, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            $composer2.startReplaceGroup(468609620);
            object = (Iterable)object;
            object = object.iterator();
            while (object.hasNext()) {
                Object object2;
                void $this$cache$iv;
                measurePolicy$iv$iv = object.next();
                SocialItem item = (SocialItem)measurePolicy$iv$iv;
                Object object3 = item.getEmoji();
                String string2 = item.getTitle();
                void compositeKeyHash$iv$iv2 = $composer2;
                boolean invalid$iv = $composer2.changedInstance((Object)$uriHandler) | $composer2.changed((Object)item);
                Object it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    String string3 = string2;
                    it$iv = object3;
                    item = () -> SocialMediaFabKt.SocialMediaFab$lambda$4$2$0$0$0$0($uriHandler, item, $expanded$delegate);
                    object3 = it$iv;
                    string2 = string3;
                    SocialItem value$iv = item;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object2 = value$iv;
                } else {
                    object2 = it$iv;
                }
                Function0 function02 = (Function0)object2;
                SocialMediaFabKt.SocialMediaItem((String)object3, string2, (Function0<Unit>)function02, (Composer)$composer2, 0);
            }
            var3_3.endReplaceGroup();
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var4_4;
            var4_4.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit SocialMediaFab$lambda$4$5$0(MutableState $expanded$delegate) {
        MutableState mutableState = $expanded$delegate;
        SocialMediaFabKt.SocialMediaFab$lambda$2((MutableState<Boolean>)mutableState, !SocialMediaFabKt.SocialMediaFab$lambda$1((MutableState<Boolean>)mutableState));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=840368801, startOffset=4279, endOffset=5034)
    private static final Unit SocialMediaFab$lambda$4$6(State $rotation$delegate, Composer $composer, int $changed2) {
        if ($composer.shouldExecute(($changed2 & 3) != 2, $changed2 & 1)) {
            State state2;
            void var2_3;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)840368801, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.SocialMediaFab.<anonymous>.<anonymous> (SocialMediaFab.kt:109)");
            }
            Modifier $changed2 = PaddingKt.padding-VpY3zN4$default((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)10.0f), (float)0.0f, (int)2, null);
            Alignment.Vertical vertical = Alignment.Companion.getCenterVertically();
            Composer $composer$iv = $composer;
            $composer = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)$composer, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)48);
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)var2_3, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            RowScope cfr_ignored_0 = (RowScope)RowScopeInstance.INSTANCE;
            IconKt.Icon-ww6aTOc((ImageVector)AddKt.getAdd((Icons.Filled)Icons.Filled.INSTANCE), null, (Modifier)RotateKt.rotate((Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)20.0f)), (float)SocialMediaFabKt.SocialMediaFab$lambda$4$4((State<Float>)state2)), (long)0L, (Composer)$composer, (int)48, (int)8);
            SpacerKt.Spacer((Modifier)SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)8.0f)), (Composer)$composer, (int)6);
            TextKt.Text-Nvy7gAk((String)"Redes Sociales", null, (long)0L, null, (long)TextUnitKt.getSp((int)14), null, (FontWeight)FontWeight.Companion.getSemiBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)var1_1, (int)1597446, (int)0, (int)262062);
            vertical.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            var1_1.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1615367442, startOffset=5235, endOffset=5515)
    private static final Unit SocialMediaFab$lambda$4$7(State $rotation$delegate, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            State state2;
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)-1615367442, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.SocialMediaFab.<anonymous>.<anonymous> (SocialMediaFab.kt:133)");
            }
            IconKt.Icon-ww6aTOc((ImageVector)AddKt.getAdd((Icons.Filled)Icons.Filled.INSTANCE), null, (Modifier)RotateKt.rotate((Modifier)((Modifier)Modifier.Companion), (float)SocialMediaFabKt.SocialMediaFab$lambda$4$4((State<Float>)state2)), (long)Color.Companion.getWhite-0d7_KjU(), (Composer)$composer, (int)3120, (int)0);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var1_1;
            var1_1.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit SocialMediaFab$lambda$4$8$0(MutableState $expanded$delegate) {
        MutableState mutableState = $expanded$delegate;
        SocialMediaFabKt.SocialMediaFab$lambda$2((MutableState<Boolean>)mutableState, !SocialMediaFabKt.SocialMediaFab$lambda$1((MutableState<Boolean>)mutableState));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SocialMediaFab$lambda$5(Modifier $modifier, boolean $compact, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        SocialMediaFabKt.SocialMediaFab($modifier, (boolean)var1_1, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)), (int)var3_3);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SocialMediaItem$lambda$1(String $emoji, String $title, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        SocialMediaFabKt.SocialMediaItem($emoji, (String)var1_1, (Function0<Unit>)var2_2, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var3_3 | 1)));
        return Unit.INSTANCE;
    }
}

