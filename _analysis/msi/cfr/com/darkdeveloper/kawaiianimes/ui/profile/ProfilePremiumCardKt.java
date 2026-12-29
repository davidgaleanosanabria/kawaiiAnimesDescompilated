/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.core.AnimateAsStateKt
 *  androidx.compose.animation.core.AnimationSpec
 *  androidx.compose.animation.core.AnimationSpecKt
 *  androidx.compose.animation.core.DurationBasedAnimationSpec
 *  androidx.compose.animation.core.Easing
 *  androidx.compose.animation.core.EasingKt
 *  androidx.compose.animation.core.InfiniteRepeatableSpec
 *  androidx.compose.animation.core.InfiniteTransition
 *  androidx.compose.animation.core.InfiniteTransitionKt
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.BorderKt
 *  androidx.compose.foundation.CanvasKt
 *  androidx.compose.foundation.ClickableKt
 *  androidx.compose.foundation.HoverableKt
 *  androidx.compose.foundation.ImageKt
 *  androidx.compose.foundation.interaction.HoverInteractionKt
 *  androidx.compose.foundation.interaction.InteractionSource
 *  androidx.compose.foundation.interaction.InteractionSourceKt
 *  androidx.compose.foundation.interaction.MutableInteractionSource
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.FlowLayoutKt
 *  androidx.compose.foundation.layout.FlowRowScope
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.shape.RoundedCornerShape
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material.icons.Icons$Rounded
 *  androidx.compose.material.icons.rounded.BlockKt
 *  androidx.compose.material.icons.rounded.ComputerKt
 *  androidx.compose.material.icons.rounded.DownloadKt
 *  androidx.compose.material.icons.rounded.ForumKt
 *  androidx.compose.material.icons.rounded.ScienceKt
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
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.Alignment$Vertical
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.draw.ShadowKt
 *  androidx.compose.ui.geometry.Offset
 *  androidx.compose.ui.graphics.Brush
 *  androidx.compose.ui.graphics.Brush$Companion
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.GraphicsLayerModifierKt
 *  androidx.compose.ui.graphics.GraphicsLayerScope
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.drawscope.DrawScope
 *  androidx.compose.ui.graphics.painter.Painter
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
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
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.compose.resources.DrawableResource
 *  org.jetbrains.compose.resources.ImageResourcesKt
 */
package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.DurationBasedAnimationSpec;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.HoverableKt;
import androidx.compose.foundation.ImageKt;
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
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.BlockKt;
import androidx.compose.material.icons.rounded.ComputerKt;
import androidx.compose.material.icons.rounded.DownloadKt;
import androidx.compose.material.icons.rounded.ForumKt;
import androidx.compose.material.icons.rounded.ScienceKt;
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
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopScreenModalKt;
import com.darkdeveloper.kawaiianimes.ui.profile.PremiumBenefit;
import java.util.Iterator;
import java.util.List;
import kawaiianimeskmp.composeapp.generated.resources.Drawable0_desktopMainKt;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.compose.resources.DrawableResource;
import org.jetbrains.compose.resources.ImageResourcesKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000F\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a;\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\f0\u0010H\u0001b\u0002\b\u0013b\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u00a2\u0006\u0002\u0010\u0012\u001aQ\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00112\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\f0\u00102\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u001cH\u0001b\u0002\b\u0013b\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u00a2\u0006\u0002\u0010\u001d\"\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u0010\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0007\"\u0010\u0010\b\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0007\"\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001e\u00b2\u0006\n\u0010\u001f\u001a\u00020\u000eX\u008a\u0084\u0002"}, d2={"PremiumBenefits", "", "Lcom/darkdeveloper/kawaiianimes/ui/profile/PremiumBenefit;", "getPremiumBenefits", "()Ljava/util/List;", "Bronze", "Landroidx/compose/ui/graphics/Color;", "J", "Gold", "CardShape", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "ProfilePremiumCard", "", "animationsEnabled", "", "onBenefit", "Lkotlin/Function1;", "", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "PremiumBenefitsModal", "visible", "selected", "onSelect", "onDismiss", "Lkotlin/Function0;", "(ZILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "hovered"})
@SourceDebugExtension(value={"SMAP\nProfilePremiumCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfilePremiumCard.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfilePremiumCardKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 10 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 11 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 12 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 13 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 14 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,146:1\n1047#2,6:147\n1047#2,6:154\n1047#2,6:162\n1047#2,6:200\n1047#2,6:387\n1047#2,6:470\n142#3:153\n142#3:160\n142#3:161\n142#3:206\n142#3:270\n142#3:306\n142#3:311\n142#3:340\n142#3:353\n142#3:368\n142#3:386\n142#3:393\n142#3:394\n142#3:423\n142#3:429\n142#3:430\n142#3:477\n70#4:168\n67#4,9:169\n77#4:352\n81#5,6:178\n88#5,6:193\n81#5,6:216\n88#5,6:231\n81#5,6:248\n88#5,6:263\n81#5,6:280\n88#5,6:295\n96#5:304\n96#5:309\n81#5,6:318\n88#5,6:333\n96#5:343\n96#5:347\n96#5:351\n81#5,6:401\n88#5,6:416\n96#5:426\n81#5,6:442\n88#5,6:457\n96#5:466\n402#6,9:184\n411#6:199\n402#6,9:222\n411#6:237\n402#6,9:254\n411#6:269\n402#6,9:286\n411#6,3:301\n412#6,2:307\n402#6,9:324\n411#6:339\n412#6,2:341\n412#6,2:345\n412#6,2:349\n402#6,9:407\n411#6:422\n412#6,2:424\n402#6,9:448\n411#6,3:463\n87#7:207\n85#7,8:208\n87#7:271\n85#7,8:272\n94#7:305\n94#7:348\n87#7:431\n83#7,10:432\n94#7:467\n99#8:238\n96#8,9:239\n106#8:310\n99#8,6:312\n106#8:344\n99#8,6:395\n106#8:427\n85#9:354\n57#10:355\n61#10:362\n57#10:369\n57#10:376\n61#10:379\n60#11:356\n53#11,3:359\n70#11:363\n53#11,3:365\n60#11:370\n53#11,3:373\n60#11:377\n70#11:380\n53#11,3:381\n23#12:357\n23#12:364\n23#12:371\n23#12:378\n30#13:358\n30#13:372\n2208#14,2:384\n2210#14:428\n2208#14,2:468\n2210#14:476\n*S KotlinDebug\n*F\n+ 1 ProfilePremiumCard.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfilePremiumCardKt\n*L\n75#1:147,6\n84#1:154,6\n90#1:162,6\n92#1:200,6\n116#1:387,6\n136#1:470,6\n83#1:153\n85#1:160\n88#1:161\n104#1:206\n106#1:270\n111#1:306\n113#1:311\n126#1:340\n134#1:353\n96#1:368\n115#1:386\n116#1:393\n117#1:394\n118#1:423\n137#1:429\n138#1:430\n70#1:477\n82#1:168\n82#1:169,9\n82#1:352\n82#1:178,6\n82#1:193,6\n104#1:216,6\n104#1:231,6\n105#1:248,6\n105#1:263,6\n106#1:280,6\n106#1:295,6\n106#1:304\n105#1:309\n123#1:318,6\n123#1:333,6\n123#1:343\n104#1:347\n82#1:351\n115#1:401,6\n115#1:416,6\n115#1:426\n138#1:442,6\n138#1:457,6\n138#1:466\n82#1:184,9\n82#1:199\n104#1:222,9\n104#1:237\n105#1:254,9\n105#1:269\n106#1:286,9\n106#1:301,3\n105#1:307,2\n123#1:324,9\n123#1:339\n123#1:341,2\n104#1:345,2\n82#1:349,2\n115#1:407,9\n115#1:422\n115#1:424,2\n138#1:448,9\n138#1:463,3\n104#1:207\n104#1:208,8\n106#1:271\n106#1:272,8\n106#1:305\n104#1:348\n138#1:431\n138#1:432,10\n138#1:467\n105#1:238\n105#1:239,9\n105#1:310\n123#1:312,6\n123#1:344\n115#1:395,6\n115#1:427\n76#1:354\n95#1:355\n96#1:362\n99#1:369\n101#1:376\n101#1:379\n95#1:356\n96#1:359,3\n96#1:363\n96#1:365,3\n99#1:370\n101#1:373,3\n101#1:377\n101#1:380\n101#1:381,3\n95#1:357\n96#1:364\n99#1:371\n101#1:378\n96#1:358\n101#1:372\n114#1:384,2\n114#1:428\n135#1:468,2\n135#1:476\n*E\n"})
public final class ProfilePremiumCardKt {
    private static final List<PremiumBenefit> PremiumBenefits;
    private static final long Bronze;
    private static final long Gold;
    private static final RoundedCornerShape CardShape;

    public static final List<PremiumBenefit> getPremiumBenefits() {
        return PremiumBenefits;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1548362908, startOffset=3886, endOffset=7901)
    public static final void ProfilePremiumCard(boolean animationsEnabled, Function1<? super Integer, Unit> onBenefit, Composer $composer, int $changed) {
        void var2_2;
        Intrinsics.checkNotNullParameter(onBenefit, (String)"onBenefit");
        $composer = $composer.startRestartGroup(1548362908);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(animationsEnabled) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changedInstance(onBenefit) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            void horizontalArrangement$iv;
            void $composer2;
            void $composer$iv;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            Arrangement.Horizontal verticalArrangement$iv;
            Modifier $composer3;
            RowScope measurePolicy$iv$iv2;
            void factory$iv$iv$iv;
            void verticalAlignment$iv;
            void $composer4;
            void measurePolicy$iv$iv3;
            void modifier$iv$iv2;
            void verticalArrangement$iv2;
            Object object;
            Function1 value$iv;
            Arrangement.Vertical $this$cache$iv;
            void $composer5;
            void measurePolicy$iv$iv4;
            void factory$iv$iv$iv2;
            void modifier$iv$iv3;
            void modifier$iv;
            Object object2;
            Object object3;
            Function1 value$iv2;
            Modifier modifier;
            Composer $this$cache$iv2;
            State state2;
            Object object4;
            Composer $this$cache$iv3;
            Object it$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1548362908, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.ProfilePremiumCard (ProfilePremiumCard.kt:73)");
            }
            if ((it$iv = ($this$cache$iv3 = $composer).rememberedValue()) == Composer.Companion.getEmpty()) {
                MutableInteractionSource value$iv3 = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv3.updateRememberedValue((Object)value$iv3);
                object4 = value$iv3;
            } else {
                object4 = it$iv;
            }
            $this$cache$iv3 = (MutableInteractionSource)object4;
            MutableInteractionSource interaction = $this$cache$iv3;
            $this$cache$iv3 = HoverInteractionKt.collectIsHoveredAsState((InteractionSource)((InteractionSource)$this$cache$iv3), (Composer)$composer, (int)6);
            State state3 = $this$cache$iv3;
            State state4 = $this$cache$iv3;
            State tilt = AnimateAsStateKt.animateFloatAsState((float)((Boolean)$this$cache$iv3.getValue() != false && animationsEnabled ? -3.0f : 0.0f), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)350, (int)0, null, (int)6, null)), (float)0.0f, (String)"goldCardTilt", null, (Composer)$composer, (int)3120, (int)20);
            if (animationsEnabled) {
                $composer.startReplaceGroup(-669009163);
                State state5 = InfiniteTransitionKt.animateFloat((InfiniteTransition)InfiniteTransitionKt.rememberInfiniteTransition((String)"goldFoil", (Composer)$composer, (int)6, (int)0), (float)-1.0f, (float)2.0f, (InfiniteRepeatableSpec)AnimationSpecKt.infiniteRepeatable-9IiC70o$default((DurationBasedAnimationSpec)((DurationBasedAnimationSpec)AnimationSpecKt.tween$default((int)6500, (int)0, (Easing)EasingKt.getLinearEasing(), (int)2, null)), null, (long)0L, (int)6, null), (String)"goldFoilSweep", (Composer)$composer, (int)(0x6180 | InfiniteTransition.$stable | InfiniteRepeatableSpec.$stable << 9), (int)0);
                $composer.endReplaceGroup();
                state2 = state5;
            } else {
                $composer.startReplaceGroup(-668832991);
                $composer.endReplaceGroup();
                state2 = null;
            }
            State sweep = state2;
            Modifier modifier2 = SizeKt.height-3ABfNKs((Modifier)SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)340.0f)), (float)Dp.constructor-impl((float)220.0f));
            it$iv = $composer;
            boolean invalid$iv22 = $composer.changed((Object)tilt);
            Object it$iv2 = $this$cache$iv2.rememberedValue();
            if (invalid$iv22 || it$iv2 == Composer.Companion.getEmpty()) {
                modifier2 = modifier = modifier2;
                value$iv2 = arg_0 -> ProfilePremiumCardKt.ProfilePremiumCard$lambda$2$0(tilt, arg_0);
                $this$cache$iv2.updateRememberedValue((Object)value$iv2);
                object3 = value$iv2;
            } else {
                object3 = it$iv2;
            }
            Object[] objectArray = (Object[])object3;
            Object[] invalid$iv22 = objectArray;
            Object[] objectArray2 = new Color[5];
            invalid$iv22 = objectArray2;
            objectArray2[0] = Color.box-impl((long)ColorKt.Color((long)4290215468L));
            invalid$iv22[1] = Color.box-impl((long)ColorKt.Color((long)4294567854L));
            invalid$iv22[2] = Color.box-impl((long)ColorKt.Color((long)4293379192L));
            invalid$iv22[3] = Color.box-impl((long)ColorKt.Color((long)4294962618L));
            invalid$iv22[4] = Color.box-impl((long)ColorKt.Color((long)4289623592L));
            Modifier modifier3 = HoverableKt.hoverable$default((Modifier)BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background$default((Modifier)ClipKt.clip((Modifier)ShadowKt.shadow-s4CzXII$default((Modifier)GraphicsLayerModifierKt.graphicsLayer((Modifier)modifier2, (Function1)objectArray), (float)Dp.constructor-impl((float)18.0f), (Shape)((Shape)CardShape), (boolean)false, (long)ColorKt.Color((long)4288309275L), (long)ColorKt.Color((long)4288309275L), (int)4, null), (Shape)((Shape)CardShape)), (Brush)Brush.Companion.linearGradient-mHitzGk$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])invalid$iv22), (long)0L, (long)0L, (int)0, (int)14, null), null, (float)0.0f, (int)6, null), (float)Dp.constructor-impl((float)1.0f), (long)ColorKt.Color((long)4294962112L), (Shape)((Shape)CardShape)), (MutableInteractionSource)interaction, (boolean)false, (int)2, null);
            MutableInteractionSource mutableInteractionSource = interaction;
            Object v8 = null;
            boolean bl = false;
            Object v10 = null;
            Object v11 = null;
            $this$cache$iv2 = $composer;
            boolean invalid$iv32 = ($dirty & 0x70) == 32;
            it$iv2 = $this$cache$iv2.rememberedValue();
            if (invalid$iv32 || it$iv2 == Composer.Companion.getEmpty()) {
                MutableInteractionSource mutableInteractionSource2 = mutableInteractionSource;
                modifier = modifier3;
                Function0 function0 = () -> ProfilePremiumCardKt.ProfilePremiumCard$lambda$3$0(onBenefit);
                modifier3 = modifier;
                mutableInteractionSource = mutableInteractionSource2;
                v8 = null;
                bl = false;
                v10 = null;
                v11 = null;
                value$iv2 = function0;
                $this$cache$iv2.updateRememberedValue((Object)value$iv2);
                object2 = value$iv2;
            } else {
                object2 = it$iv2;
            }
            Function0 invalid$iv32 = (Function0)object2;
            invalid$iv32 = ClickableKt.clickable-O2vRcR0$default((Modifier)modifier3, (MutableInteractionSource)mutableInteractionSource, v8, (boolean)bl, v10, v11, (Function0)invalid$iv32, (int)28, null);
            Composer $composer$iv2 = $composer;
            $this$cache$iv2 = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)$this$cache$iv2, (boolean)false);
            value$iv2 = modifier$iv;
            Composer $composer$iv$iv = $composer$iv2;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv3);
            it$iv2 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv = $composer$iv$iv;
            if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv.startReusableNode();
            if ($composer$iv$iv$iv.getInserting()) {
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv2);
            } else {
                $composer$iv$iv$iv.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv4, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv3 = $composer$iv$iv$iv;
            BoxScope $this$ProfilePremiumCard_u24lambda_u244 = (BoxScope)BoxScopeInstance.INSTANCE;
            Modifier modifier4 = $this$ProfilePremiumCard_u24lambda_u244.matchParentSize((Modifier)Modifier.Companion);
            void compositeKeyHash$iv$iv22 = $composer5;
            boolean invalid$iv = $composer5.changed((Object)sweep);
            it$iv2 = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                modifier4 = invalid$iv = modifier4;
                value$iv = arg_0 -> ProfilePremiumCardKt.ProfilePremiumCard$lambda$4$0$0(sweep, arg_0);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv2;
            }
            value$iv = (Function1)object;
            CanvasKt.Canvas((Modifier)modifier4, (Function1)value$iv, (Composer)$composer5, (int)0);
            value$iv = PaddingKt.padding-3ABfNKs((Modifier)$this$ProfilePremiumCard_u24lambda_u244.matchParentSize((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)20.0f));
            $this$cache$iv = (Arrangement.Vertical)Arrangement.INSTANCE.getSpaceBetween();
            $composer$iv3 = $composer5;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv2, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv3, (int)6);
            Composer $composer$iv$iv2 = $composer$iv3;
            int compositeKeyHash$iv$iv32 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            localMap$iv$iv = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv2);
            it$iv2 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv2 = $composer$iv$iv2;
            if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv2.startReusableNode();
            if ($composer$iv$iv$iv2.getInserting()) {
                $composer$iv$iv$iv2.createNode((Function0)factory$iv$iv$iv2);
            } else {
                $composer$iv$iv$iv2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv32, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv4 = $composer$iv$iv$iv2;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            materialized$iv$iv2 = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            Alignment.Vertical compositeKeyHash$iv$iv32 = Alignment.Companion.getCenterVertically();
            void $composer$iv5 = $composer4;
            $this$Layout_u24lambda_u240$iv$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)$this$Layout_u24lambda_u240$iv$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv5, (int)48);
            void $composer$iv$iv3 = $composer$iv5;
            int compositeKeyHash$iv$iv42 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv3.getCurrentCompositionLocalMap();
            materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv2);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv3 = $composer$iv$iv3;
            if (!($composer$iv$iv$iv3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv3.startReusableNode();
            if ($composer$iv$iv$iv3.getInserting()) {
                $composer$iv$iv$iv3.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv3);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv42, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv6 = $composer$iv$iv$iv3;
            measurePolicy$iv$iv2 = (RowScope)RowScopeInstance.INSTANCE;
            measurePolicy$iv$iv2 = RowScope.weight$default((RowScope)measurePolicy$iv$iv2, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null);
            Arrangement.Vertical compositeKeyHash$iv$iv42 = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)3.0f));
            void $composer$iv7 = $composer3;
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv2, (Composer)$composer$iv7, (int)6);
            Modifier modifier5 = modifier$iv2;
            MeasurePolicy measurePolicy = measurePolicy$iv4;
            void $composer$iv$iv4 = $composer$iv7;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv4, (int)0));
            CompositionLocalMap localMap$iv$iv3 = $composer$iv$iv4.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv4, (Modifier)modifier$iv$iv);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv4 = $composer$iv$iv4;
            if (!($composer$iv$iv$iv4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv4.startReusableNode();
            if ($composer$iv$iv$iv4.getInserting()) {
                void factory$iv$iv$iv3;
                $composer$iv$iv$iv4.createNode((Function0)factory$iv$iv$iv3);
            } else {
                $composer$iv$iv$iv4.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl((Composer)$composer$iv$iv$iv4);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)localMap$iv$iv3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)materialized$iv$iv3, (Function2)ComposeUiNode.Companion.getSetModifier());
            void var78_46 = $composer$iv = $composer$iv$iv$iv4;
            ColumnScope cfr_ignored_1 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk((String)"KAWAII ANIMES", null, (long)Color.copy-wmQWz5c$default((long)Bronze, (float)0.8f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)10), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)TextUnitKt.getSp((int)2), null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)0x6186186, (int)0, (int)261802);
            TextKt.Text-Nvy7gAk((String)"PREMIUM", null, (long)Bronze, null, (long)TextUnitKt.getSp((int)27), null, (FontWeight)FontWeight.Companion.getBlack(), null, (long)TextUnitKt.getSp((int)1), null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)0x6186186, (int)0, (int)261802);
            TextKt.Text-Nvy7gAk((String)"Tu pase a una experiencia especial", null, (long)Color.copy-wmQWz5c$default((long)Bronze, (float)0.8f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)10), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)24966, (int)0, (int)262122);
            $composer$iv$iv$iv4.endNode();
            ImageKt.Image((Painter)ImageResourcesKt.painterResource((DrawableResource)Drawable0_desktopMainKt.getPremium_medallion(Res.drawable.INSTANCE), (Composer)$composer3, (int)0), null, (Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)68.0f)), null, null, (float)0.0f, null, (Composer)$composer3, (int)(0x1B0 | Painter.$stable), (int)120);
            $composer$iv$iv$iv3.endNode();
            FlowLayoutKt.FlowRow(null, (Arrangement.Horizontal)((Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)6.0f))), (Arrangement.Vertical)((Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)6.0f))), null, (int)0, (int)0, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-1915597925, (boolean)true, (arg_0, arg_1, arg_2) -> ProfilePremiumCardKt.ProfilePremiumCard$lambda$4$1$1(onBenefit, arg_0, arg_1, arg_2), (Composer)$composer4, (int)54)), (Composer)$composer4, (int)1573296, (int)57);
            $composer3 = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            verticalArrangement$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical modifier$iv2 = Alignment.Companion.getCenterVertically();
            $composer$iv5 = $composer4;
            measurePolicy$iv3 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv5, (int)54);
            $composer$iv$iv3 = $composer$iv5;
            int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
            localMap$iv$iv2 = $composer$iv$iv3.getCurrentCompositionLocalMap();
            materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv2);
            $this$Layout_u24lambda_u240$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            $composer$iv$iv$iv3 = $composer$iv$iv3;
            if (!($composer$iv$iv$iv3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv3.startReusableNode();
            if ($composer$iv$iv$iv3.getInserting()) {
                $composer$iv$iv$iv3.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv3);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv5, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            $composer$iv6 = $composer$iv$iv$iv3;
            RowScope cfr_ignored_2 = (RowScope)RowScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk((String)"Explora tus beneficios  \u2192", null, (long)Bronze, null, (long)TextUnitKt.getSp((int)11), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer3, (int)0x186186, (int)0, (int)262058);
            long l = Bronze;
            long l2 = TextUnitKt.getSp((int)10);
            FontWeight fontWeight = FontWeight.Companion.getBold();
            modifier5 = PaddingKt.padding-VpY3zN4((Modifier)BorderKt.border-xT4_qwU((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)1.0f), (long)Color.copy-wmQWz5c$default((long)Bronze, (float)0.35f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)4.0f)))), (float)Dp.constructor-impl((float)5.0f), (float)Dp.constructor-impl((float)2.0f));
            TextKt.Text-Nvy7gAk((String)"B", (Modifier)modifier5, (long)l, null, (long)l2, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer3, (int)0x186186, (int)0, (int)262056);
            $composer$iv$iv$iv3.endNode();
            $composer$iv$iv$iv2.endNode();
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var2_2.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_3;
            void var1_1;
            boolean bl;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> ProfilePremiumCardKt.ProfilePremiumCard$lambda$5(bl, (Function1)var1_1, (int)var3_3, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-314737305, startOffset=7924, endOffset=8793)
    public static final void PremiumBenefitsModal(boolean visible, int selected, Function1<? super Integer, Unit> onSelect, Function0<Unit> onDismiss, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(onSelect, (String)"onSelect");
        Intrinsics.checkNotNullParameter(onDismiss, (String)"onDismiss");
        $composer = $composer.startRestartGroup(-314737305);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(visible) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(selected) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changedInstance(onSelect) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changedInstance(onDismiss) ? 2048 : 1024;
        }
        if ($composer.shouldExecute(($dirty & 0x493) != 1170, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-314737305, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.PremiumBenefitsModal (ProfilePremiumCard.kt:132)");
            }
            DesktopScreenModalKt.DesktopModal-PfoAEA0(visible, "Tus beneficios Premium", "\u2191 \u2193  Explorar beneficios \u00b7 Esc  Cerrar", onDismiss, null, Dp.constructor-impl((float)520.0f), (Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit>)((Function3)ComposableLambdaKt.rememberComposableLambda((int)350416723, (boolean)true, (arg_0, arg_1, arg_2) -> ProfilePremiumCardKt.PremiumBenefitsModal$lambda$0(selected, onSelect, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), $composer, 0x1B01B0 | 0xE & $dirty | 0x1C00 & $dirty, 16);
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
            boolean bl;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> ProfilePremiumCardKt.PremiumBenefitsModal$lambda$1(bl, (int)var1_1, (Function1)var2_2, (Function0)var3_3, $changed, arg_0, arg_1));
            return;
        }
    }

    private static final boolean ProfilePremiumCard$lambda$1(State<Boolean> $hovered$delegate) {
        State<Boolean> state2 = $hovered$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ProfilePremiumCard$lambda$2$0(State $tilt, GraphicsLayerScope $this$graphicsLayer) {
        void var1_1;
        State state2;
        Intrinsics.checkNotNullParameter((Object)$this$graphicsLayer, (String)"$this$graphicsLayer");
        $this$graphicsLayer.setRotationY(((Number)$tilt.getValue()).floatValue());
        $this$graphicsLayer.setRotationX(((Number)state2.getValue()).floatValue() * -0.35f);
        $this$graphicsLayer.setCameraDistance(14.0f * var1_1.getDensity());
        return Unit.INSTANCE;
    }

    private static final Unit ProfilePremiumCard$lambda$3$0(Function1 $onBenefit) {
        $onBenefit.invoke((Object)0);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ProfilePremiumCard$lambda$4$0$0(State $sweep, DrawScope $this$Canvas) {
        block1: {
            void var3_8;
            void val1$iv$iv;
            float y$iv;
            void var1_2;
            long l;
            void var2_4;
            long x$iv22;
            State state2;
            Intrinsics.checkNotNullParameter((Object)$this$Canvas, (String)"$this$Canvas");
            int n = 0;
            while (n < 9) {
                void val1$iv$iv2;
                void x$iv22;
                long l2;
                float start2;
                float f;
                long l3;
                int index4222 = n++;
                long l4 = l3 = $this$Canvas.getSize-NH-jbRc();
                int n2 = (int)(l3 >> 32);
                float index4222 = f = (start2 = Float.intBitsToFloat(n2) * (0.5f + (float)index4222 * 0.09f));
                long v1$iv$iv = Float.floatToRawIntBits(f);
                long v2$iv$iv = Float.floatToRawIntBits(0.0f);
                long l5 = Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL));
                l4 = start2 = $this$Canvas.getSize-NH-jbRc();
                int n3 = (int)start2;
                float f2 = start2 - Float.intBitsToFloat(n3);
                long l6 = l2 = $this$Canvas.getSize-NH-jbRc();
                int index4222 = (int)l2;
                float y$iv22 = Float.intBitsToFloat(index4222);
                void index4222 = x$iv22;
                float val2$iv$iv = y$iv22;
                v1$iv$iv = Float.floatToRawIntBits((float)val1$iv$iv2);
                v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
                DrawScope.drawLine-NGM6Ib0$default((DrawScope)$this$Canvas, (long)Color.copy-wmQWz5c$default((long)Bronze, (float)0.055f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (long)l5, (long)Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), (float)$this$Canvas.toPx-0680j_4(Dp.constructor-impl((float)1.0f)), (int)0, null, (float)0.0f, null, (int)0, (int)496, null);
            }
            State state3 = state2;
            if (state3 == null) break block1;
            State it = state3;
            long l7 = x$iv22 = $this$Canvas.getSize-NH-jbRc();
            int n4 = (int)(x$iv22 >> 32);
            float x = Float.intBitsToFloat(n4) * ((Number)var2_4.getValue()).floatValue();
            Object[] objectArray = new Color[3];
            Object[] y$iv22 = objectArray;
            objectArray[0] = Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU());
            y$iv22[1] = Color.box-impl((long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.35f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
            y$iv22[2] = Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU());
            float f = x;
            float y$iv22 = f;
            y$iv22 = f;
            long v1$iv$iv = Float.floatToRawIntBits(f);
            long v2$iv$iv = Float.floatToRawIntBits(0.0f);
            long l8 = Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL));
            l7 = x$iv22 = $this$Canvas.getSize-NH-jbRc();
            n4 = (int)(x$iv22 >> 32);
            y$iv22 = x + Float.intBitsToFloat(n4) * 0.35f;
            long l9 = l = var1_2.getSize-NH-jbRc();
            int x$iv22 = (int)l;
            float val2$iv$iv = y$iv = Float.intBitsToFloat(x$iv22);
            v1$iv$iv = Float.floatToRawIntBits((float)val1$iv$iv);
            v2$iv$iv = Float.floatToRawIntBits((float)var3_8);
            DrawScope.drawRect-AsUm42w$default((DrawScope)$this$Canvas, (Brush)Brush.Companion.linearGradient-mHitzGk$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])y$iv22), (long)l8, (long)Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), (int)0, (int)8, null), (long)0L, (long)0L, (float)0.0f, null, null, (int)0, (int)126, null);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ProfilePremiumCard$lambda$4$1$1$0$0$0(Function1 $onBenefit, int $index) {
        void var1_1;
        $onBenefit.invoke((Object)((int)var1_1));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1915597925, startOffset=6707, endOffset=7372)
    private static final Unit ProfilePremiumCard$lambda$4$1$1(Function1 $onBenefit, FlowRowScope $this$FlowRow, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$FlowRow, (String)"$this$FlowRow");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            Iterator iterator;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1915597925, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.ProfilePremiumCard.<anonymous>.<anonymous>.<anonymous> (ProfilePremiumCard.kt:113)");
            }
            Iterable $this$forEachIndexed$iv = PremiumBenefits;
            int index$iv = 0;
            iterator = iterator.iterator();
            while (iterator.hasNext()) {
                void $composer2;
                void benefit;
                void measurePolicy$iv$iv;
                void modifier$iv$iv;
                void verticalAlignment$iv;
                void horizontalArrangement$iv;
                Object object;
                Arrangement.Horizontal $this$cache$iv;
                int n;
                Object item$iv = iterator.next();
                if ((n = index$iv++) < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                item$iv = (PremiumBenefit)item$iv;
                int index2 = n;
                Modifier modifier = BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)((Modifier)Modifier.Companion), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)8.0f)))), (long)Color.copy-wmQWz5c$default((long)Bronze, (float)0.08f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null);
                boolean bl = false;
                Object v2 = null;
                Object v3 = null;
                Object v4 = null;
                Composer composer = $composer;
                boolean invalid$iv2 = $composer.changed((Object)$onBenefit) | $composer.changed(index2);
                Object it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                    Modifier invalid$iv2 = modifier;
                    Function0 index2 = () -> ProfilePremiumCardKt.ProfilePremiumCard$lambda$4$1$1$0$0$0($onBenefit, index2);
                    modifier = invalid$iv2;
                    bl = false;
                    v2 = null;
                    v3 = null;
                    v4 = null;
                    Function0 value$iv = index2;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object = value$iv;
                } else {
                    object = it$iv;
                }
                Function0 value$iv = (Function0)object;
                value$iv = PaddingKt.padding-VpY3zN4((Modifier)ClickableKt.clickable-oSLSa3U$default((Modifier)modifier, (boolean)bl, v2, v3, v4, (Function0)value$iv, (int)15, null), (float)Dp.constructor-impl((float)7.0f), (float)Dp.constructor-impl((float)5.0f));
                $this$cache$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)4.0f));
                Alignment.Vertical invalid$iv2 = Alignment.Companion.getCenterVertically();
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
                composer = benefit.getIcon();
                long l = Bronze;
                Modifier modifier2 = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)12.0f));
                IconKt.Icon-ww6aTOc((ImageVector)composer, null, (Modifier)modifier2, (long)l, (Composer)$composer2, (int)3504, (int)0);
                TextKt.Text-Nvy7gAk((String)benefit.getShortName(), null, (long)Bronze, null, (long)TextUnitKt.getSp((int)10), null, (FontWeight)FontWeight.Companion.getSemiBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)1597824, (int)0, (int)262058);
                $composer$iv$iv$iv.endNode();
            }
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var2_2;
            var2_2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ProfilePremiumCard$lambda$5(boolean $animationsEnabled, Function1 $onBenefit, int $$changed, Composer $composer, int $force) {
        void var2_2;
        void var3_3;
        void var1_1;
        ProfilePremiumCardKt.ProfilePremiumCard($animationsEnabled, (Function1<? super Integer, Unit>)var1_1, (Composer)var3_3, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PremiumBenefitsModal$lambda$0$0$0$0(Function1 $onSelect, int $index) {
        void var1_1;
        $onSelect.invoke((Object)((int)var1_1));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1875022741, startOffset=8344, endOffset=8775)
    private static final Unit PremiumBenefitsModal$lambda$0$0$1(PremiumBenefit $benefit, int $selected, int $index, RowScope $this$ModalRow, Composer $composer, int $changed2) {
        Intrinsics.checkNotNullParameter((Object)$this$ModalRow, (String)"$this$ModalRow");
        if ($composer.shouldExecute(($changed2 & 0x11) != 16, $changed2 & 1)) {
            void var2_2;
            void var1_1;
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalArrangement$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1875022741, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.PremiumBenefitsModal.<anonymous>.<anonymous>.<anonymous> (ProfilePremiumCard.kt:136)");
            }
            $this$ModalRow = $benefit.getIcon();
            long l = Gold;
            Modifier $changed2 = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)22.0f));
            IconKt.Icon-ww6aTOc((ImageVector)$this$ModalRow, null, (Modifier)$changed2, (long)l, (Composer)$composer, (int)3504, (int)0);
            Arrangement.Vertical vertical = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)5.0f));
            Composer $composer$iv = $composer;
            Modifier modifier$iv = (Modifier)Modifier.Companion;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)6);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            horizontalAlignment$iv = ComposeUiNode.Companion.getConstructor();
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
            TextKt.Text-Nvy7gAk((String)$benefit.getTitle(), null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)14), null, (FontWeight)FontWeight.Companion.getSemiBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)1597824, (int)0, (int)262058);
            if (var1_1 == var2_2) {
                PremiumBenefit premiumBenefit;
                $composer2.startReplaceGroup(-780657318);
                TextKt.Text-Nvy7gAk((String)premiumBenefit.getDetail(), null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.72f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)12), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)24960, (int)0, (int)262122);
                $composer2.endReplaceGroup();
            } else {
                void var3_3;
                $composer2.startReplaceGroup(1569502839);
                var3_3.endReplaceGroup();
            }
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

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=350416723, startOffset=8153, endOffset=8791)
    private static final Unit PremiumBenefitsModal$lambda$0(int $selected, Function1 $onSelect, ColumnScope $this$DesktopModal, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$DesktopModal, (String)"$this$DesktopModal");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            Iterator iterator;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)350416723, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.PremiumBenefitsModal.<anonymous> (ProfilePremiumCard.kt:134)");
            }
            Iterable $this$forEachIndexed$iv = PremiumBenefits;
            int index$iv = 0;
            iterator = iterator.iterator();
            while (iterator.hasNext()) {
                void benefit;
                Object object;
                void $this$cache$iv;
                int n;
                Object item$iv = iterator.next();
                if ((n = index$iv++) < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                item$iv = (PremiumBenefit)item$iv;
                int index = n;
                boolean bl = $selected == index;
                boolean bl2 = $selected == index;
                long l = Gold;
                Composer composer = $composer;
                boolean invalid$iv = $composer.changed((Object)$onSelect) | $composer.changed(index);
                Object it$iv2 = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                    long l2 = l;
                    invalid$iv = bl2;
                    boolean it$iv2 = bl;
                    Function0 function0 = () -> ProfilePremiumCardKt.PremiumBenefitsModal$lambda$0$0$0$0($onSelect, index);
                    bl = it$iv2;
                    bl2 = invalid$iv;
                    l = l2;
                    Function0 value$iv = function0;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object = value$iv;
                } else {
                    object = it$iv2;
                }
                composer = (Function0)object;
                DesktopScreenModalKt.ModalRow-FU0evQE(bl, bl2, l, (Function0<Unit>)composer, null, (Function3<? super RowScope, ? super Composer, ? super Integer, Unit>)((Function3)ComposableLambdaKt.rememberComposableLambda((int)1875022741, (boolean)true, (arg_0, arg_1, arg_2) -> ProfilePremiumCardKt.PremiumBenefitsModal$lambda$0$0$1((PremiumBenefit)benefit, $selected, index, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), $composer, 196992, 16);
            }
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var3_3;
            var3_3.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PremiumBenefitsModal$lambda$1(boolean $visible, int $selected, Function1 $onSelect, Function0 $onDismiss, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        ProfilePremiumCardKt.PremiumBenefitsModal($visible, (int)var1_1, (Function1<? super Integer, Unit>)var2_2, (Function0<Unit>)var3_3, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    static {
        Object[] objectArray = new PremiumBenefit[5];
        Object[] objectArray2 = objectArray;
        objectArray[0] = new PremiumBenefit("Offline", "Descargas para ver sin conexi\u00f3n", "Guarda cap\u00edtulos dentro de la app y m\u00edralos sin conexi\u00f3n a Internet.", DownloadKt.getDownload((Icons.Rounded)Icons.Rounded.INSTANCE));
        objectArray2[1] = new PremiumBenefit("Sin anuncios", "Reproducci\u00f3n sin anuncios", "Disfruta de tus cap\u00edtulos sin los anuncios de la app.", BlockKt.getBlock((Icons.Rounded)Icons.Rounded.INSTANCE));
        objectArray2[2] = new PremiumBenefit("Discord", "Rango Premium en Discord", "Tu membres\u00eda incluye un rango especial en el servidor de Discord de Kawaii Animes.", ForumKt.getForum((Icons.Rounded)Icons.Rounded.INSTANCE));
        objectArray2[3] = new PremiumBenefit("Betas", "Acceso anticipado a betas", "Prueba las nuevas versiones antes de su lanzamiento general.", ScienceKt.getScience((Icons.Rounded)Icons.Rounded.INSTANCE));
        objectArray2[4] = new PremiumBenefit("PC sin puntos", "App de PC sin gastar puntos", "Reproduce en la app de PC con tu membres\u00eda Premium, sin desbloquear cap\u00edtulos con puntos.", ComputerKt.getComputer((Icons.Rounded)Icons.Rounded.INSTANCE));
        PremiumBenefits = CollectionsKt.listOf((Object[])objectArray2);
        Bronze = ColorKt.Color((long)4282131976L);
        Gold = ColorKt.Color((long)4293709703L);
        CardShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)24.0f));
    }
}

