/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.core.Animatable
 *  androidx.compose.animation.core.AnimatableKt
 *  androidx.compose.animation.core.AnimationSpec
 *  androidx.compose.animation.core.AnimationSpecKt
 *  androidx.compose.animation.core.AnimationVector1D
 *  androidx.compose.animation.core.DurationBasedAnimationSpec
 *  androidx.compose.animation.core.Easing
 *  androidx.compose.animation.core.EasingKt
 *  androidx.compose.animation.core.InfiniteRepeatableSpec
 *  androidx.compose.animation.core.InfiniteTransition
 *  androidx.compose.animation.core.InfiniteTransitionKt
 *  androidx.compose.animation.core.KeyframeBaseEntity
 *  androidx.compose.animation.core.KeyframesSpec$KeyframesSpecConfig
 *  androidx.compose.animation.core.RepeatMode
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.ImageKt
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.AspectRatioKt
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.BoxWithConstraintsKt
 *  androidx.compose.foundation.layout.BoxWithConstraintsScope
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.layout.WindowInsets
 *  androidx.compose.foundation.layout.WindowInsets$Companion
 *  androidx.compose.foundation.layout.WindowInsetsPaddingKt
 *  androidx.compose.foundation.layout.WindowInsets_notMobileKt
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocal
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.EffectsKt
 *  androidx.compose.runtime.MutableState
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.SnapshotStateKt
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.draw.DrawModifierKt
 *  androidx.compose.ui.graphics.Brush
 *  androidx.compose.ui.graphics.Brush$Companion
 *  androidx.compose.ui.graphics.ClipOp
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorFilter
 *  androidx.compose.ui.graphics.ColorFilter$Companion
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.CompositingStrategy
 *  androidx.compose.ui.graphics.GraphicsLayerModifierKt
 *  androidx.compose.ui.graphics.GraphicsLayerScope
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.TransformOriginKt
 *  androidx.compose.ui.graphics.drawscope.ContentDrawScope
 *  androidx.compose.ui.graphics.drawscope.DrawContext
 *  androidx.compose.ui.graphics.drawscope.DrawScope
 *  androidx.compose.ui.graphics.drawscope.DrawTransform
 *  androidx.compose.ui.graphics.painter.Painter
 *  androidx.compose.ui.layout.ContentScale
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.platform.CompositionLocalsKt
 *  androidx.compose.ui.semantics.SemanticsModifierKt
 *  androidx.compose.ui.semantics.SemanticsPropertiesKt
 *  androidx.compose.ui.semantics.SemanticsPropertyReceiver
 *  androidx.compose.ui.unit.Density
 *  androidx.compose.ui.unit.Dp
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.ArraysKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.comparisons.ComparisonsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  kotlinx.coroutines.Job
 *  org.jetbrains.compose.resources.DrawableResource
 *  org.jetbrains.compose.resources.ImageResourcesKt
 *  org.jetbrains.compose.resources.StringResource
 *  org.jetbrains.compose.resources.StringResourcesKt
 */
package com.darkdeveloper.kawaiianimes.ui.splash;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.DurationBasedAnimationSpec;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
import androidx.compose.animation.core.KeyframeBaseEntity;
import androidx.compose.animation.core.KeyframesSpec;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.AspectRatioKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.WindowInsets_notMobileKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.CompositingStrategy;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.TransformOriginKt;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawTransform;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasSnowKt;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasSnowStyle;
import com.darkdeveloper.kawaiianimes.ui.splash.SplashLayerPainterKt;
import com.darkdeveloper.kawaiianimes.ui.splash.SplashScreenKt;
import java.util.List;
import kawaiianimeskmp.composeapp.generated.resources.Drawable0_commonMainKt;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String0_commonMainKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import org.jetbrains.compose.resources.DrawableResource;
import org.jetbrains.compose.resources.ImageResourcesKt;
import org.jetbrains.compose.resources.StringResource;
import org.jetbrains.compose.resources.StringResourcesKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u00006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0005\u001a_\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\tH\u0007b\u0002\b\u000fb\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u00a2\u0006\u0002\u0010\u000e\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013\u00b2\u0006\n\u0010\u0014\u001a\u00020\tX\u008a\u008e\u0002\u00b2\u0006\n\u0010\u0015\u001a\u00020\tX\u008a\u008e\u0002\u00b2\u0006\n\u0010\u0016\u001a\u00020\u0017X\u008a\u0084\u0002\u00b2\u0006\n\u0010\u0018\u001a\u00020\u0017X\u008a\u0084\u0002\u00b2\u0006\n\u0010\u0019\u001a\u00020\u0017X\u008a\u0084\u0002\u00b2\u0006\n\u0010\u001a\u001a\u00020\u0017X\u008a\u0084\u0002\u00b2\u0006\n\u0010\u001b\u001a\u00020\tX\u008a\u0084\u0002\u00b2\u0006\n\u0010\u001c\u001a\u00020\tX\u008a\u0084\u0002"}, d2={"ArtworkIntroDurationMillis", "", "WordmarkLetterStops", "", "SplashScreen", "", "onSplashFinished", "Lkotlin/Function0;", "isAppReady", "", "isChristmasSeason", "startAnimation", "snowEnabled", "animatedSnow", "(Lkotlin/jvm/functions/Function0;ZZZZZLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp", "introFinished", "navigationRequested", "idlePhase", "", "glowPhase", "robotOrbitAngle", "robotMotionBlend", "wordmarkSettled", "showShine"})
@SourceDebugExtension(value={"SMAP\nSplashScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SplashScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/splash/SplashScreenKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 10 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 11 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 12 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 13 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 14 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 15 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,581:1\n75#2:582\n1#3:583\n142#4:584\n142#4:585\n142#4:682\n142#4:683\n142#4:684\n142#4:856\n142#4:858\n142#4:860\n142#4:862\n142#4:864\n142#4:903\n1047#5,6:586\n1047#5,6:592\n1047#5,6:598\n1047#5,6:604\n1047#5,6:610\n1047#5,6:616\n1047#5,6:622\n1047#5,6:628\n1047#5,6:634\n1047#5,6:640\n1047#5,6:646\n1047#5,6:652\n1047#5,6:658\n1047#5,6:664\n1047#5,6:670\n1047#5,6:676\n1047#5,6:685\n1047#5,6:691\n1047#5,6:697\n1047#5,6:735\n1047#5,6:897\n1047#5,6:936\n1047#5,6:974\n1047#5,6:980\n1047#5,6:986\n1047#5,6:996\n1047#5,6:1033\n1047#5,6:1039\n1047#5,6:1045\n70#6:703\n67#6,9:704\n77#6:744\n70#6:865\n68#6,8:866\n70#6:942\n67#6,9:943\n77#6:995\n70#6:1002\n68#6,8:1003\n77#6:1054\n77#6:1062\n81#7,6:713\n88#7,6:728\n96#7:743\n81#7,6:874\n88#7,6:889\n81#7,6:914\n88#7,6:929\n81#7,6:952\n88#7,6:967\n96#7:994\n81#7,6:1011\n88#7,6:1026\n96#7:1053\n96#7:1057\n96#7:1061\n402#8,9:719\n411#8:734\n412#8,2:741\n402#8,9:880\n411#8:895\n402#8,9:920\n411#8:935\n402#8,9:958\n411#8:973\n412#8,2:992\n402#8,9:1017\n411#8:1032\n412#8,2:1051\n412#8,2:1055\n412#8,2:1059\n85#9:745\n117#9,2:746\n85#9:748\n117#9,2:749\n85#9:751\n85#9:752\n85#9:753\n85#9:754\n85#9:755\n85#9:756\n57#10:757\n61#10:760\n61#10:763\n57#10:766\n57#10:769\n61#10:777\n57#10:797\n57#10:800\n61#10:808\n57#10:823\n61#10:831\n60#11:758\n70#11:761\n70#11:764\n60#11:767\n60#11:770\n70#11:778\n60#11:798\n60#11:801\n70#11:809\n60#11:824\n70#11:832\n23#12:759\n23#12:762\n23#12:765\n23#12:768\n23#12:771\n23#12:779\n23#12:799\n23#12:802\n23#12:810\n23#12:825\n23#12:833\n212#13,5:772\n217#13,3:780\n260#13,14:783\n212#13,5:803\n217#13,3:811\n260#13,9:814\n212#13,5:826\n217#13,3:834\n260#13,14:837\n270#13,4:851\n82#14:855\n82#14:857\n82#14:859\n82#14:861\n82#14:863\n82#14:896\n87#15:904\n84#15,9:905\n94#15:1058\n*S KotlinDebug\n*F\n+ 1 SplashScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/splash/SplashScreenKt\n*L\n111#1:582\n112#1:584\n113#1:585\n294#1:682\n295#1:683\n296#1:684\n320#1:856\n322#1:858\n325#1:860\n327#1:862\n333#1:864\n363#1:903\n118#1:586,6\n119#1:592,6\n120#1:598,6\n121#1:604,6\n122#1:610,6\n123#1:616,6\n124#1:622,6\n125#1:628,6\n126#1:634,6\n127#1:640,6\n128#1:646,6\n129#1:652,6\n130#1:658,6\n135#1:664,6\n248#1:670,6\n260#1:676,6\n299#1:685,6\n305#1:691,6\n306#1:697,6\n314#1:735,6\n344#1:897,6\n369#1:936,6\n400#1:974,6\n431#1:980,6\n455#1:986,6\n490#1:996,6\n513#1:1033,6\n531#1:1039,6\n553#1:1045,6\n308#1:703\n308#1:704,9\n308#1:744\n336#1:865\n336#1:866,8\n365#1:942\n365#1:943,9\n365#1:995\n485#1:1002\n485#1:1003,8\n485#1:1054\n336#1:1062\n308#1:713,6\n308#1:728,6\n308#1:743\n336#1:874,6\n336#1:889,6\n361#1:914,6\n361#1:929,6\n365#1:952,6\n365#1:967,6\n365#1:994\n485#1:1011,6\n485#1:1026,6\n485#1:1053\n361#1:1057\n336#1:1061\n308#1:719,9\n308#1:734\n308#1:741,2\n336#1:880,9\n336#1:895\n361#1:920,9\n361#1:935\n365#1:958,9\n365#1:973\n365#1:992,2\n485#1:1017,9\n485#1:1032\n485#1:1051,2\n361#1:1055,2\n336#1:1059,2\n129#1:745\n129#1:746,2\n130#1:748\n130#1:749,2\n267#1:751\n276#1:752\n285#1:753\n299#1:754\n305#1:755\n306#1:756\n471#1:757\n473#1:760\n525#1:763\n533#1:766\n534#1:769\n532#1:777\n554#1:797\n555#1:800\n556#1:808\n561#1:823\n560#1:831\n471#1:758\n473#1:761\n525#1:764\n533#1:767\n534#1:770\n532#1:778\n554#1:798\n555#1:801\n556#1:809\n561#1:824\n560#1:832\n471#1:759\n473#1:762\n525#1:765\n533#1:768\n534#1:771\n532#1:779\n554#1:799\n555#1:802\n556#1:810\n561#1:825\n560#1:833\n532#1:772,5\n532#1:780,3\n532#1:783,14\n556#1:803,5\n556#1:811,3\n556#1:814,9\n560#1:826,5\n560#1:834,3\n560#1:837,14\n556#1:851,4\n320#1:855\n322#1:857\n325#1:859\n327#1:861\n329#1:863\n343#1:896\n361#1:904\n361#1:905,9\n361#1:1058\n*E\n"})
public final class SplashScreenKt {
    private static final int ArtworkIntroDurationMillis = 1050;
    private static final float[] WordmarkLetterStops;

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1107752759, startOffset=4388, endOffset=27675)
    public static final void SplashScreen(Function0<Unit> onSplashFinished, boolean isAppReady, boolean isChristmasSeason, boolean startAnimation, boolean snowEnabled, boolean animatedSnow, Composer $composer, int $changed, int n) {
        int $dirty;
        block80: {
            int n2;
            int n3;
            block79: {
                block78: {
                    block77: {
                        int n4;
                        int n5;
                        block76: {
                            block75: {
                                block74: {
                                    int n6;
                                    int n7;
                                    block73: {
                                        block72: {
                                            Intrinsics.checkNotNullParameter(onSplashFinished, (String)"onSplashFinished");
                                            $composer = $composer.startRestartGroup(-1107752759);
                                            $dirty = $changed;
                                            if (($changed & 6) == 0) {
                                                $dirty |= $composer.changedInstance(onSplashFinished) ? 4 : 2;
                                            }
                                            if ((n & 2) == 0) break block72;
                                            n7 = $dirty;
                                            n6 = 48;
                                            break block73;
                                        }
                                        if (($changed & 0x30) != 0) break block74;
                                        n7 = $dirty;
                                        n6 = $composer.changed(isAppReady) ? 32 : 16;
                                    }
                                    $dirty = n7 | n6;
                                }
                                if ((n & 4) == 0) break block75;
                                n5 = $dirty;
                                n4 = 384;
                                break block76;
                            }
                            if (($changed & 0x180) != 0) break block77;
                            n5 = $dirty;
                            n4 = $composer.changed(isChristmasSeason) ? 256 : 128;
                        }
                        $dirty = n5 | n4;
                    }
                    if ((n & 8) == 0) break block78;
                    n3 = $dirty;
                    n2 = 3072;
                    break block79;
                }
                if (($changed & 0xC00) != 0) break block80;
                n3 = $dirty;
                n2 = $composer.changed(startAnimation) ? 2048 : 1024;
            }
            $dirty = n3 | n2;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= (n & 0x10) == 0 && $composer.changed(snowEnabled) ? 16384 : 8192;
        }
        if (($changed & 0x30000) == 0) {
            $dirty |= (n & 0x20) == 0 && $composer.changed(animatedSnow) ? 131072 : 65536;
        }
        if ($composer.shouldExecute(($dirty & 0x12493) != 74898, $dirty & 1)) {
            Object object;
            void $this$cache$iv;
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            Object object2;
            State value$iv;
            Object object3;
            Density density;
            Object object4;
            Object object5;
            Object object6;
            Boolean bl;
            Object object7;
            MutableState value$iv2;
            Object object8;
            Object object9;
            Object object10;
            Object object11;
            Object object12;
            Object object13;
            Animatable value$iv3;
            Object object14;
            Animatable value$iv4;
            Object object15;
            Animatable value$iv5;
            Object object16;
            Object object17;
            Animatable value$iv6;
            Object object18;
            Animatable animatable;
            Object object19;
            void this_$iv;
            $composer.startDefaults();
            if (($changed & 1) == 0 || $composer.getDefaultsInvalid()) {
                if ((n & 2) != 0) {
                    isAppReady = true;
                }
                if ((n & 4) != 0) {
                    isChristmasSeason = false;
                }
                if ((n & 8) != 0) {
                    startAnimation = true;
                }
                if ((n & 0x10) != 0) {
                    snowEnabled = isChristmasSeason;
                    $dirty &= 0xFFFF1FFF;
                }
                if ((n & 0x20) != 0) {
                    animatedSnow = snowEnabled;
                    $dirty &= 0xFFF8FFFF;
                }
            } else {
                $composer.skipToGroupEnd();
                if ((n & 0x10) != 0) {
                    $dirty &= 0xFFFF1FFF;
                }
                if ((n & 0x20) != 0) {
                    $dirty &= 0xFFF8FFFF;
                }
            }
            $composer.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1107752759, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.splash.SplashScreen (SplashScreen.kt:108)");
            }
            String appName = StringResourcesKt.stringResource((StringResource)String0_commonMainKt.getCd_app_logo(Res.string.INSTANCE), (Composer)$composer, (int)0);
            CompositionLocal compositionLocal = (CompositionLocal)CompositionLocalsKt.getLocalDensity();
            Composer composer = $composer;
            Object object20 = composer.consume((CompositionLocal)this_$iv);
            Density density2 = (Density)object20;
            composer = density2;
            float initialOffsetPx = density2.toPx-0680j_4(Dp.constructor-impl((float)52.0f));
            Density density3 = density2;
            float overshootOffsetPx = density3.toPx-0680j_4(Dp.constructor-impl((float)-7.0f));
            Composer $this$cache$iv2 = $composer;
            Object it$iv = $this$cache$iv2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Animatable value$iv7 = AnimatableKt.Animatable$default((float)0.1f, (float)0.0f, (int)2, null);
                $this$cache$iv2.updateRememberedValue((Object)value$iv7);
                object19 = value$iv7;
            } else {
                object19 = it$iv;
            }
            Animatable artworkAlpha = animatable = (Animatable)object19;
            Composer $this$cache$iv3 = $composer;
            Object it$iv2 = $this$cache$iv3.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Animatable value$iv8 = AnimatableKt.Animatable$default((float)0.72f, (float)0.0f, (int)2, null);
                $this$cache$iv3.updateRememberedValue((Object)value$iv8);
                object18 = value$iv8;
            } else {
                object18 = it$iv2;
            }
            $this$cache$iv2 = (Animatable)object18;
            Animatable artworkScale = $this$cache$iv2;
            Composer $this$cache$iv4 = $composer;
            Object it$iv3 = $this$cache$iv4.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                value$iv6 = AnimatableKt.Animatable$default((float)initialOffsetPx, (float)0.0f, (int)2, null);
                $this$cache$iv4.updateRememberedValue((Object)value$iv6);
                object17 = value$iv6;
            } else {
                object17 = it$iv3;
            }
            $this$cache$iv3 = (Animatable)object17;
            Animatable artworkOffset = $this$cache$iv3;
            Composer $this$cache$iv5 = $composer;
            Object it$iv4 = $this$cache$iv5.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                value$iv6 = AnimatableKt.Animatable$default((float)-2.5f, (float)0.0f, (int)2, null);
                $this$cache$iv5.updateRememberedValue((Object)value$iv6);
                object16 = value$iv6;
            } else {
                object16 = it$iv4;
            }
            $this$cache$iv4 = (Animatable)object16;
            Animatable artworkRotation = $this$cache$iv4;
            Composer $this$cache$iv6 = $composer;
            Object it$iv5 = $this$cache$iv6.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                value$iv5 = AnimatableKt.Animatable$default((float)0.64f, (float)0.0f, (int)2, null);
                $this$cache$iv6.updateRememberedValue((Object)value$iv5);
                object15 = value$iv5;
            } else {
                object15 = it$iv5;
            }
            $this$cache$iv5 = (Animatable)object15;
            Animatable haloScale = $this$cache$iv5;
            Composer $this$cache$iv7 = $composer;
            Object it$iv6 = $this$cache$iv7.rememberedValue();
            if (it$iv6 == Composer.Companion.getEmpty()) {
                value$iv4 = AnimatableKt.Animatable$default((float)0.08f, (float)0.0f, (int)2, null);
                $this$cache$iv7.updateRememberedValue((Object)value$iv4);
                object14 = value$iv4;
            } else {
                object14 = it$iv6;
            }
            $this$cache$iv6 = (Animatable)object14;
            Animatable robotReveal = $this$cache$iv6;
            Composer $this$cache$iv8 = $composer;
            Object it$iv7 = $this$cache$iv8.rememberedValue();
            if (it$iv7 == Composer.Companion.getEmpty()) {
                value$iv3 = AnimatableKt.Animatable$default((float)0.0f, (float)0.0f, (int)2, null);
                $this$cache$iv8.updateRememberedValue((Object)value$iv3);
                object13 = value$iv3;
            } else {
                object13 = it$iv7;
            }
            $this$cache$iv7 = (Animatable)object13;
            Animatable robotFlightProgress = $this$cache$iv7;
            Composer $this$cache$iv9 = $composer;
            Object it$iv8 = $this$cache$iv9.rememberedValue();
            if (it$iv8 == Composer.Companion.getEmpty()) {
                Animatable value$iv9 = AnimatableKt.Animatable$default((float)0.05f, (float)0.0f, (int)2, null);
                $this$cache$iv9.updateRememberedValue((Object)value$iv9);
                object12 = value$iv9;
            } else {
                object12 = it$iv8;
            }
            $this$cache$iv8 = (Animatable)object12;
            Animatable hologramReveal = $this$cache$iv8;
            Composer $this$cache$iv10 = $composer;
            Object it$iv9 = $this$cache$iv10.rememberedValue();
            if (it$iv9 == Composer.Companion.getEmpty()) {
                Animatable value$iv10 = AnimatableKt.Animatable$default((float)0.0f, (float)0.0f, (int)2, null);
                $this$cache$iv10.updateRememberedValue((Object)value$iv10);
                object11 = value$iv10;
            } else {
                object11 = it$iv9;
            }
            $this$cache$iv9 = (Animatable)object11;
            Animatable wordmarkProgress = $this$cache$iv9;
            Composer $this$cache$iv11 = $composer;
            Object it$iv10 = $this$cache$iv11.rememberedValue();
            if (it$iv10 == Composer.Companion.getEmpty()) {
                value$iv4 = AnimatableKt.Animatable$default((float)-0.25f, (float)0.0f, (int)2, null);
                $this$cache$iv11.updateRememberedValue((Object)value$iv4);
                object10 = value$iv4;
            } else {
                object10 = it$iv10;
            }
            $this$cache$iv10 = (Animatable)object10;
            Animatable shinePosition = $this$cache$iv10;
            Composer $this$cache$iv12 = $composer;
            Object it$iv11 = $this$cache$iv12.rememberedValue();
            if (it$iv11 == Composer.Companion.getEmpty()) {
                value$iv3 = AnimatableKt.Animatable$default((float)0.0f, (float)0.0f, (int)2, null);
                $this$cache$iv12.updateRememberedValue((Object)value$iv3);
                object9 = value$iv3;
            } else {
                object9 = it$iv11;
            }
            $this$cache$iv11 = (Animatable)object9;
            Animatable idleBlend = $this$cache$iv11;
            Composer $this$cache$iv13 = $composer;
            it$iv8 = $this$cache$iv13.rememberedValue();
            if (it$iv8 == Composer.Companion.getEmpty()) {
                value$iv5 = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv13.updateRememberedValue((Object)value$iv5);
                object8 = value$iv5;
            } else {
                object8 = it$iv8;
            }
            it$iv8 = (MutableState)object8;
            MutableState introFinished$delegate = it$iv8;
            Composer $this$cache$iv14 = $composer;
            it$iv9 = $this$cache$iv14.rememberedValue();
            if (it$iv9 == Composer.Companion.getEmpty()) {
                value$iv2 = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv14.updateRememberedValue((Object)value$iv2);
                object7 = value$iv2;
            } else {
                object7 = it$iv9;
            }
            it$iv9 = (MutableState)object7;
            MutableState navigationRequested$delegate = it$iv9;
            Boolean bl2 = startAnimation;
            $this$cache$iv14 = $composer;
            boolean invalid$iv = ($dirty & 0x1C00) == 2048 | $composer.changedInstance((Object)artworkAlpha) | $composer.changedInstance((Object)artworkScale) | $composer.changedInstance((Object)artworkOffset) | $composer.changed(initialOffsetPx) | $composer.changed(overshootOffsetPx) | $composer.changedInstance((Object)artworkRotation) | $composer.changedInstance((Object)haloScale) | $composer.changedInstance((Object)robotReveal) | $composer.changedInstance((Object)robotFlightProgress) | $composer.changedInstance((Object)hologramReveal) | $composer.changedInstance((Object)wordmarkProgress) | $composer.changedInstance((Object)shinePosition);
            it$iv9 = $this$cache$iv14.rememberedValue();
            if (invalid$iv || it$iv9 == Composer.Companion.getEmpty()) {
                bl2 = bl = bl2;
                Function2 value$iv11 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(startAnimation, (MutableState<Boolean>)introFinished$delegate, (Animatable<Float, AnimationVector1D>)artworkAlpha, (Animatable<Float, AnimationVector1D>)artworkScale, (Animatable<Float, AnimationVector1D>)artworkOffset, initialOffsetPx, overshootOffsetPx, (Animatable<Float, AnimationVector1D>)artworkRotation, (Animatable<Float, AnimationVector1D>)haloScale, (Animatable<Float, AnimationVector1D>)robotReveal, (Animatable<Float, AnimationVector1D>)robotFlightProgress, (Animatable<Float, AnimationVector1D>)hologramReveal, (Animatable<Float, AnimationVector1D>)wordmarkProgress, (Animatable<Float, AnimationVector1D>)shinePosition, null){
                    private int label;
                    private /* synthetic */ boolean $startAnimation;
                    private /* synthetic */ MutableState<Boolean> $introFinished$delegate;
                    private /* synthetic */ Animatable<Float, AnimationVector1D> $artworkAlpha;
                    private /* synthetic */ Animatable<Float, AnimationVector1D> $artworkScale;
                    private /* synthetic */ Animatable<Float, AnimationVector1D> $artworkOffset;
                    private /* synthetic */ float $initialOffsetPx;
                    private /* synthetic */ float $overshootOffsetPx;
                    private /* synthetic */ Animatable<Float, AnimationVector1D> $artworkRotation;
                    private /* synthetic */ Animatable<Float, AnimationVector1D> $haloScale;
                    private /* synthetic */ Animatable<Float, AnimationVector1D> $robotReveal;
                    private /* synthetic */ Animatable<Float, AnimationVector1D> $robotFlightProgress;
                    private /* synthetic */ Animatable<Float, AnimationVector1D> $hologramReveal;
                    private /* synthetic */ Animatable<Float, AnimationVector1D> $wordmarkProgress;
                    private /* synthetic */ Animatable<Float, AnimationVector1D> $shinePosition;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$startAnimation = var1_1;
                        this.$introFinished$delegate = var2_2;
                        this.$artworkAlpha = var3_3;
                        this.$artworkScale = $artworkScale;
                        this.$artworkOffset = $artworkOffset;
                        this.$initialOffsetPx = $initialOffsetPx;
                        this.$overshootOffsetPx = $overshootOffsetPx;
                        this.$artworkRotation = $artworkRotation;
                        this.$haloScale = $haloScale;
                        this.$robotReveal = $robotReveal;
                        this.$robotFlightProgress = $robotFlightProgress;
                        this.$hologramReveal = $hologramReveal;
                        this.$wordmarkProgress = $wordmarkProgress;
                        this.$shinePosition = $shinePosition;
                        super(2, $completion);
                    }

                    /*
                     * Unable to fully structure code
                     */
                    public final Object invokeSuspend(Object $result) {
                        var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)$result);
                                if (!this.$startAnimation || SplashScreenKt.access$SplashScreen$lambda$14(this.$introFinished$delegate)) {
                                    return Unit.INSTANCE;
                                }
                                this.label = 1;
                                if (CoroutineScopeKt.coroutineScope((Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Job>, Object>(this.$artworkAlpha, this.$artworkScale, this.$artworkOffset, this.$initialOffsetPx, this.$overshootOffsetPx, this.$artworkRotation, this.$haloScale, this.$robotReveal, this.$robotFlightProgress, this.$hologramReveal, this.$wordmarkProgress, this.$shinePosition, null){
                                    private int label;
                                    private /* synthetic */ Object L$0;
                                    private /* synthetic */ Animatable<Float, AnimationVector1D> $artworkAlpha;
                                    private /* synthetic */ Animatable<Float, AnimationVector1D> $artworkScale;
                                    private /* synthetic */ Animatable<Float, AnimationVector1D> $artworkOffset;
                                    private /* synthetic */ float $initialOffsetPx;
                                    private /* synthetic */ float $overshootOffsetPx;
                                    private /* synthetic */ Animatable<Float, AnimationVector1D> $artworkRotation;
                                    private /* synthetic */ Animatable<Float, AnimationVector1D> $haloScale;
                                    private /* synthetic */ Animatable<Float, AnimationVector1D> $robotReveal;
                                    private /* synthetic */ Animatable<Float, AnimationVector1D> $robotFlightProgress;
                                    private /* synthetic */ Animatable<Float, AnimationVector1D> $hologramReveal;
                                    private /* synthetic */ Animatable<Float, AnimationVector1D> $wordmarkProgress;
                                    private /* synthetic */ Animatable<Float, AnimationVector1D> $shinePosition;
                                    {
                                        void var3_3;
                                        void var2_2;
                                        void var1_1;
                                        this.$artworkAlpha = var1_1;
                                        this.$artworkScale = var2_2;
                                        this.$artworkOffset = var3_3;
                                        this.$initialOffsetPx = $initialOffsetPx;
                                        this.$overshootOffsetPx = $overshootOffsetPx;
                                        this.$artworkRotation = $artworkRotation;
                                        this.$haloScale = $haloScale;
                                        this.$robotReveal = $robotReveal;
                                        this.$robotFlightProgress = $robotFlightProgress;
                                        this.$hologramReveal = $hologramReveal;
                                        this.$wordmarkProgress = $wordmarkProgress;
                                        this.$shinePosition = $shinePosition;
                                        super(2, $completion);
                                    }

                                    /*
                                     * WARNING - void declaration
                                     */
                                    public final Object invokeSuspend(Object $result) {
                                        void $this$coroutineScope;
                                        void var1_1;
                                        CoroutineScope coroutineScope = (CoroutineScope)this.L$0;
                                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        ResultKt.throwOnFailure((Object)var1_1);
                                        BuildersKt.launch$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$artworkAlpha, null){
                                            private int label;
                                            private /* synthetic */ Animatable<Float, AnimationVector1D> $artworkAlpha;
                                            {
                                                void var2_2;
                                                void var1_1;
                                                this.$artworkAlpha = var1_1;
                                                super(2, (Continuation)var2_2);
                                            }

                                            /*
                                             * WARNING - void declaration
                                             * Enabled force condition propagation
                                             * Lifted jumps to return sites
                                             */
                                            public final Object invokeSuspend(Object $result) {
                                                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                switch (this.label) {
                                                    case 0: {
                                                        ResultKt.throwOnFailure((Object)$result);
                                                        this.label = 1;
                                                        if (Animatable.animateTo$default(this.$artworkAlpha, (Object)Boxing.boxFloat((float)1.0f), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)300, (int)0, (Easing)EasingKt.getFastOutSlowInEasing(), (int)2, null)), null, null, (Continuation)((Continuation)this), (int)12, null) != object) return Unit.INSTANCE;
                                                        return object;
                                                    }
                                                    case 1: {
                                                        void var1_1;
                                                        ResultKt.throwOnFailure((Object)var1_1);
                                                        return Unit.INSTANCE;
                                                    }
                                                }
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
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
                                        }), (int)3, null);
                                        BuildersKt.launch$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$artworkScale, null){
                                            private int label;
                                            private /* synthetic */ Animatable<Float, AnimationVector1D> $artworkScale;
                                            {
                                                void var2_2;
                                                void var1_1;
                                                this.$artworkScale = var1_1;
                                                super(2, (Continuation)var2_2);
                                            }

                                            /*
                                             * WARNING - void declaration
                                             * Enabled force condition propagation
                                             * Lifted jumps to return sites
                                             */
                                            public final Object invokeSuspend(Object $result) {
                                                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                switch (this.label) {
                                                    case 0: {
                                                        ResultKt.throwOnFailure((Object)$result);
                                                        this.label = 1;
                                                        if (Animatable.animateTo$default(this.$artworkScale, (Object)Boxing.boxFloat((float)1.0f), (AnimationSpec)((AnimationSpec)AnimationSpecKt.keyframes(SplashScreen.1.2::invokeSuspend$lambda$0)), null, null, (Continuation)((Continuation)this), (int)12, null) != object) return Unit.INSTANCE;
                                                        return object;
                                                    }
                                                    case 1: {
                                                        void var1_1;
                                                        ResultKt.throwOnFailure((Object)var1_1);
                                                        return Unit.INSTANCE;
                                                    }
                                                }
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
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

                                            private static final Unit invokeSuspend$lambda$0(KeyframesSpec.KeyframesSpecConfig $this$keyframes) {
                                                KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig;
                                                $this$keyframes.setDurationMillis(1050);
                                                $this$keyframes.at((Object)Float.valueOf(0.72f), 0);
                                                KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig2 = $this$keyframes;
                                                keyframesSpecConfig2.using((KeyframeBaseEntity)keyframesSpecConfig2.at((Object)Float.valueOf(1.04f), 720), EasingKt.getFastOutSlowInEasing());
                                                keyframesSpecConfig.at((Object)Float.valueOf(1.0f), 1050);
                                                return Unit.INSTANCE;
                                            }
                                        }), (int)3, null);
                                        BuildersKt.launch$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$artworkOffset, this.$initialOffsetPx, this.$overshootOffsetPx, null){
                                            private int label;
                                            private /* synthetic */ Animatable<Float, AnimationVector1D> $artworkOffset;
                                            private /* synthetic */ float $initialOffsetPx;
                                            private /* synthetic */ float $overshootOffsetPx;
                                            {
                                                void var3_3;
                                                void var2_2;
                                                void var1_1;
                                                this.$artworkOffset = var1_1;
                                                this.$initialOffsetPx = var2_2;
                                                this.$overshootOffsetPx = var3_3;
                                                super(2, $completion);
                                            }

                                            /*
                                             * WARNING - void declaration
                                             * Enabled force condition propagation
                                             * Lifted jumps to return sites
                                             */
                                            public final Object invokeSuspend(Object $result) {
                                                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                switch (this.label) {
                                                    case 0: {
                                                        ResultKt.throwOnFailure((Object)$result);
                                                        this.label = 1;
                                                        if (Animatable.animateTo$default(this.$artworkOffset, (Object)Boxing.boxFloat((float)0.0f), (AnimationSpec)((AnimationSpec)AnimationSpecKt.keyframes(arg_0 -> SplashScreen.1.3.invokeSuspend$lambda$0(this.$initialOffsetPx, this.$overshootOffsetPx, arg_0))), null, null, (Continuation)((Continuation)this), (int)12, null) != object) return Unit.INSTANCE;
                                                        return object;
                                                    }
                                                    case 1: {
                                                        void var1_1;
                                                        ResultKt.throwOnFailure((Object)var1_1);
                                                        return Unit.INSTANCE;
                                                    }
                                                }
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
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

                                            /*
                                             * WARNING - void declaration
                                             */
                                            private static final Unit invokeSuspend$lambda$0(float $initialOffsetPx, float $overshootOffsetPx, KeyframesSpec.KeyframesSpecConfig $this$keyframes) {
                                                void var2_2;
                                                void var1_1;
                                                float f;
                                                $this$keyframes.setDurationMillis(1050);
                                                $this$keyframes.at((Object)Float.valueOf(f), 0);
                                                KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig = $this$keyframes;
                                                keyframesSpecConfig.using((KeyframeBaseEntity)keyframesSpecConfig.at((Object)Float.valueOf((float)var1_1), 720), EasingKt.getFastOutSlowInEasing());
                                                var2_2.at((Object)Float.valueOf(0.0f), 1050);
                                                return Unit.INSTANCE;
                                            }
                                        }), (int)3, null);
                                        BuildersKt.launch$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$artworkRotation, null){
                                            private int label;
                                            private /* synthetic */ Animatable<Float, AnimationVector1D> $artworkRotation;
                                            {
                                                void var2_2;
                                                void var1_1;
                                                this.$artworkRotation = var1_1;
                                                super(2, (Continuation)var2_2);
                                            }

                                            /*
                                             * WARNING - void declaration
                                             * Enabled force condition propagation
                                             * Lifted jumps to return sites
                                             */
                                            public final Object invokeSuspend(Object $result) {
                                                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                switch (this.label) {
                                                    case 0: {
                                                        ResultKt.throwOnFailure((Object)$result);
                                                        this.label = 1;
                                                        if (Animatable.animateTo$default(this.$artworkRotation, (Object)Boxing.boxFloat((float)0.0f), (AnimationSpec)((AnimationSpec)AnimationSpecKt.keyframes(SplashScreen.1.4::invokeSuspend$lambda$0)), null, null, (Continuation)((Continuation)this), (int)12, null) != object) return Unit.INSTANCE;
                                                        return object;
                                                    }
                                                    case 1: {
                                                        void var1_1;
                                                        ResultKt.throwOnFailure((Object)var1_1);
                                                        return Unit.INSTANCE;
                                                    }
                                                }
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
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

                                            private static final Unit invokeSuspend$lambda$0(KeyframesSpec.KeyframesSpecConfig $this$keyframes) {
                                                KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig;
                                                $this$keyframes.setDurationMillis(1050);
                                                $this$keyframes.at((Object)Float.valueOf(-2.5f), 0);
                                                KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig2 = $this$keyframes;
                                                keyframesSpecConfig2.using((KeyframeBaseEntity)keyframesSpecConfig2.at((Object)Float.valueOf(0.7f), 720), EasingKt.getFastOutSlowInEasing());
                                                keyframesSpecConfig.at((Object)Float.valueOf(0.0f), 1050);
                                                return Unit.INSTANCE;
                                            }
                                        }), (int)3, null);
                                        BuildersKt.launch$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$haloScale, null){
                                            private int label;
                                            private /* synthetic */ Animatable<Float, AnimationVector1D> $haloScale;
                                            {
                                                void var2_2;
                                                void var1_1;
                                                this.$haloScale = var1_1;
                                                super(2, (Continuation)var2_2);
                                            }

                                            /*
                                             * WARNING - void declaration
                                             * Enabled force condition propagation
                                             * Lifted jumps to return sites
                                             */
                                            public final Object invokeSuspend(Object $result) {
                                                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                switch (this.label) {
                                                    case 0: {
                                                        ResultKt.throwOnFailure((Object)$result);
                                                        this.label = 1;
                                                        if (Animatable.animateTo$default(this.$haloScale, (Object)Boxing.boxFloat((float)1.0f), (AnimationSpec)((AnimationSpec)AnimationSpecKt.keyframes(SplashScreen.1.5::invokeSuspend$lambda$0)), null, null, (Continuation)((Continuation)this), (int)12, null) != object) return Unit.INSTANCE;
                                                        return object;
                                                    }
                                                    case 1: {
                                                        void var1_1;
                                                        ResultKt.throwOnFailure((Object)var1_1);
                                                        return Unit.INSTANCE;
                                                    }
                                                }
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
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

                                            private static final Unit invokeSuspend$lambda$0(KeyframesSpec.KeyframesSpecConfig $this$keyframes) {
                                                KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig;
                                                $this$keyframes.setDurationMillis(1100);
                                                $this$keyframes.at((Object)Float.valueOf(0.64f), 0);
                                                KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig2 = $this$keyframes;
                                                keyframesSpecConfig2.using((KeyframeBaseEntity)keyframesSpecConfig2.at((Object)Float.valueOf(1.14f), 700), EasingKt.getFastOutSlowInEasing());
                                                keyframesSpecConfig.at((Object)Float.valueOf(1.0f), 1100);
                                                return Unit.INSTANCE;
                                            }
                                        }), (int)3, null);
                                        BuildersKt.launch$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$robotReveal, null){
                                            private int label;
                                            private /* synthetic */ Animatable<Float, AnimationVector1D> $robotReveal;
                                            {
                                                void var2_2;
                                                void var1_1;
                                                this.$robotReveal = var1_1;
                                                super(2, (Continuation)var2_2);
                                            }

                                            /*
                                             * WARNING - void declaration
                                             * Enabled force condition propagation
                                             * Lifted jumps to return sites
                                             */
                                            public final Object invokeSuspend(Object $result) {
                                                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                switch (this.label) {
                                                    case 0: {
                                                        ResultKt.throwOnFailure((Object)$result);
                                                        this.label = 1;
                                                        if (Animatable.animateTo$default(this.$robotReveal, (Object)Boxing.boxFloat((float)1.0f), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween((int)620, (int)120, (Easing)EasingKt.getFastOutSlowInEasing())), null, null, (Continuation)((Continuation)this), (int)12, null) != object) return Unit.INSTANCE;
                                                        return object;
                                                    }
                                                    case 1: {
                                                        void var1_1;
                                                        ResultKt.throwOnFailure((Object)var1_1);
                                                        return Unit.INSTANCE;
                                                    }
                                                }
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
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
                                        }), (int)3, null);
                                        BuildersKt.launch$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$robotFlightProgress, null){
                                            private int label;
                                            private /* synthetic */ Animatable<Float, AnimationVector1D> $robotFlightProgress;
                                            {
                                                void var2_2;
                                                void var1_1;
                                                this.$robotFlightProgress = var1_1;
                                                super(2, (Continuation)var2_2);
                                            }

                                            /*
                                             * WARNING - void declaration
                                             * Enabled force condition propagation
                                             * Lifted jumps to return sites
                                             */
                                            public final Object invokeSuspend(Object $result) {
                                                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                switch (this.label) {
                                                    case 0: {
                                                        ResultKt.throwOnFailure((Object)$result);
                                                        this.label = 1;
                                                        if (Animatable.animateTo$default(this.$robotFlightProgress, (Object)Boxing.boxFloat((float)1.0f), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween((int)950, (int)80, (Easing)EasingKt.getFastOutSlowInEasing())), null, null, (Continuation)((Continuation)this), (int)12, null) != object) return Unit.INSTANCE;
                                                        return object;
                                                    }
                                                    case 1: {
                                                        void var1_1;
                                                        ResultKt.throwOnFailure((Object)var1_1);
                                                        return Unit.INSTANCE;
                                                    }
                                                }
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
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
                                        }), (int)3, null);
                                        BuildersKt.launch$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$hologramReveal, null){
                                            private int label;
                                            private /* synthetic */ Animatable<Float, AnimationVector1D> $hologramReveal;
                                            {
                                                void var2_2;
                                                void var1_1;
                                                this.$hologramReveal = var1_1;
                                                super(2, (Continuation)var2_2);
                                            }

                                            /*
                                             * WARNING - void declaration
                                             * Enabled force condition propagation
                                             * Lifted jumps to return sites
                                             */
                                            public final Object invokeSuspend(Object $result) {
                                                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                switch (this.label) {
                                                    case 0: {
                                                        ResultKt.throwOnFailure((Object)$result);
                                                        this.label = 1;
                                                        if (Animatable.animateTo$default(this.$hologramReveal, (Object)Boxing.boxFloat((float)1.0f), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween((int)560, (int)250, (Easing)EasingKt.getFastOutSlowInEasing())), null, null, (Continuation)((Continuation)this), (int)12, null) != object) return Unit.INSTANCE;
                                                        return object;
                                                    }
                                                    case 1: {
                                                        void var1_1;
                                                        ResultKt.throwOnFailure((Object)var1_1);
                                                        return Unit.INSTANCE;
                                                    }
                                                }
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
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
                                        }), (int)3, null);
                                        BuildersKt.launch$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$wordmarkProgress, null){
                                            private int label;
                                            private /* synthetic */ Animatable<Float, AnimationVector1D> $wordmarkProgress;
                                            {
                                                void var2_2;
                                                void var1_1;
                                                this.$wordmarkProgress = var1_1;
                                                super(2, (Continuation)var2_2);
                                            }

                                            /*
                                             * WARNING - void declaration
                                             * Enabled force condition propagation
                                             * Lifted jumps to return sites
                                             */
                                            public final Object invokeSuspend(Object $result) {
                                                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                switch (this.label) {
                                                    case 0: {
                                                        ResultKt.throwOnFailure((Object)$result);
                                                        this.label = 1;
                                                        if (Animatable.animateTo$default(this.$wordmarkProgress, (Object)Boxing.boxFloat((float)1.0f), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween((int)1050, (int)330, (Easing)EasingKt.getFastOutSlowInEasing())), null, null, (Continuation)((Continuation)this), (int)12, null) != object) return Unit.INSTANCE;
                                                        return object;
                                                    }
                                                    case 1: {
                                                        void var1_1;
                                                        ResultKt.throwOnFailure((Object)var1_1);
                                                        return Unit.INSTANCE;
                                                    }
                                                }
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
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
                                        }), (int)3, null);
                                        return BuildersKt.launch$default((CoroutineScope)coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$shinePosition, null){
                                            private int label;
                                            private /* synthetic */ Animatable<Float, AnimationVector1D> $shinePosition;
                                            {
                                                void var2_2;
                                                void var1_1;
                                                this.$shinePosition = var1_1;
                                                super(2, (Continuation)var2_2);
                                            }

                                            /*
                                             * WARNING - void declaration
                                             * Enabled force condition propagation
                                             * Lifted jumps to return sites
                                             */
                                            public final Object invokeSuspend(Object $result) {
                                                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                switch (this.label) {
                                                    case 0: {
                                                        ResultKt.throwOnFailure((Object)$result);
                                                        this.label = 1;
                                                        if (Animatable.animateTo$default(this.$shinePosition, (Object)Boxing.boxFloat((float)1.25f), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween((int)380, (int)1380, (Easing)EasingKt.getFastOutSlowInEasing())), null, null, (Continuation)((Continuation)this), (int)12, null) != object) return Unit.INSTANCE;
                                                        return object;
                                                    }
                                                    case 1: {
                                                        void var1_1;
                                                        ResultKt.throwOnFailure((Object)var1_1);
                                                        return Unit.INSTANCE;
                                                    }
                                                }
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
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
                                        }), (int)3, null);
                                    }

                                    /*
                                     * WARNING - void declaration
                                     */
                                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                        void var1_1;
                                        SplashScreen.1.1 var2_2;
                                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                                        v0.L$0 = var1_1;
                                        return (Continuation)var2_2;
                                    }

                                    /*
                                     * WARNING - void declaration
                                     */
                                    private Object invoke(CoroutineScope p1, Continuation<? super Job> p2) {
                                        void var2_2;
                                        void var1_1;
                                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                                    }
                                }), (Continuation)((Continuation)this)) == var2_2) {
                                    return var2_2;
                                }
                                ** GOTO lbl13
                            }
                            case 1: {
                                ResultKt.throwOnFailure((Object)var1_1);
lbl13:
                                // 2 sources

                                SplashScreenKt.access$SplashScreen$lambda$15(this.$introFinished$delegate, true);
                                return Unit.INSTANCE;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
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
                $this$cache$iv14.updateRememberedValue((Object)value$iv11);
                object6 = value$iv11;
            } else {
                object6 = it$iv9;
            }
            it$iv9 = (Function2)object6;
            EffectsKt.LaunchedEffect((Object)bl2, (Function2)it$iv9, (Composer)$composer, (int)(0xE & $dirty >> 9));
            Boolean bl3 = SplashScreenKt.SplashScreen$lambda$14((MutableState<Boolean>)introFinished$delegate);
            $this$cache$iv14 = $composer;
            invalid$iv = $composer.changedInstance((Object)idleBlend);
            it$iv9 = $this$cache$iv14.rememberedValue();
            if (invalid$iv || it$iv9 == Composer.Companion.getEmpty()) {
                bl3 = bl = bl3;
                Function2 value$iv12 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Animatable<Float, AnimationVector1D>)idleBlend, (MutableState<Boolean>)introFinished$delegate, null){
                    private int label;
                    private /* synthetic */ Animatable<Float, AnimationVector1D> $idleBlend;
                    private /* synthetic */ MutableState<Boolean> $introFinished$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$idleBlend = var1_1;
                        this.$introFinished$delegate = var2_2;
                        super(2, (Continuation)var3_3);
                    }

                    /*
                     * WARNING - void declaration
                     * Enabled force condition propagation
                     * Lifted jumps to return sites
                     */
                    public final Object invokeSuspend(Object $result) {
                        Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)$result);
                                if (!SplashScreenKt.access$SplashScreen$lambda$14(this.$introFinished$delegate)) return Unit.INSTANCE;
                                this.label = 1;
                                if (Animatable.animateTo$default(this.$idleBlend, (Object)Boxing.boxFloat((float)1.0f), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)280, (int)0, (Easing)EasingKt.getFastOutSlowInEasing(), (int)2, null)), null, null, (Continuation)((Continuation)this), (int)12, null) != object) return Unit.INSTANCE;
                                return object;
                            }
                            case 1: {
                                void var1_1;
                                ResultKt.throwOnFailure((Object)var1_1);
                                return Unit.INSTANCE;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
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
                $this$cache$iv14.updateRememberedValue((Object)value$iv12);
                object5 = value$iv12;
            } else {
                object5 = it$iv9;
            }
            it$iv9 = (Function2)object5;
            EffectsKt.LaunchedEffect((Object)bl3, (Function2)it$iv9, (Composer)$composer, (int)0);
            Boolean bl4 = SplashScreenKt.SplashScreen$lambda$14((MutableState<Boolean>)introFinished$delegate);
            Boolean bl5 = isAppReady;
            $this$cache$iv14 = $composer;
            invalid$iv = ($dirty & 0x70) == 32 | ($dirty & 0xE) == 4;
            it$iv9 = $this$cache$iv14.rememberedValue();
            if (invalid$iv || it$iv9 == Composer.Companion.getEmpty()) {
                Boolean bl6 = bl5;
                bl = bl4;
                Function2 function2 = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(isAppReady, onSplashFinished, (MutableState<Boolean>)introFinished$delegate, (MutableState<Boolean>)navigationRequested$delegate, null){
                    private int label;
                    private /* synthetic */ boolean $isAppReady;
                    private /* synthetic */ Function0<Unit> $onSplashFinished;
                    private /* synthetic */ MutableState<Boolean> $introFinished$delegate;
                    private /* synthetic */ MutableState<Boolean> $navigationRequested$delegate;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$isAppReady = var1_1;
                        this.$onSplashFinished = var2_2;
                        this.$introFinished$delegate = var3_3;
                        this.$navigationRequested$delegate = $navigationRequested$delegate;
                        super(2, $completion);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        if (!SplashScreenKt.access$SplashScreen$lambda$14(this.$introFinished$delegate) || !this.$isAppReady || SplashScreenKt.access$SplashScreen$lambda$17(this.$navigationRequested$delegate)) {
                            return Unit.INSTANCE;
                        }
                        SplashScreenKt.access$SplashScreen$lambda$18(this.$navigationRequested$delegate, true);
                        this.$onSplashFinished.invoke();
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
                bl4 = bl;
                bl5 = bl6;
                Function2 value$iv13 = function2;
                $this$cache$iv14.updateRememberedValue((Object)value$iv13);
                object4 = value$iv13;
            } else {
                object4 = it$iv9;
            }
            it$iv9 = (Function2)object4;
            EffectsKt.LaunchedEffect((Object)bl4, (Object)bl5, (Function2)it$iv9, (Composer)$composer, (int)(0x70 & $dirty));
            InfiniteTransition idleTransition = InfiniteTransitionKt.rememberInfiniteTransition((String)"splash-idle", (Composer)$composer, (int)6, (int)0);
            State idlePhase$delegate = InfiniteTransitionKt.animateFloat((InfiniteTransition)idleTransition, (float)-1.0f, (float)1.0f, (InfiniteRepeatableSpec)AnimationSpecKt.infiniteRepeatable-9IiC70o$default((DurationBasedAnimationSpec)((DurationBasedAnimationSpec)AnimationSpecKt.tween$default((int)1450, (int)0, (Easing)EasingKt.getFastOutSlowInEasing(), (int)2, null)), (RepeatMode)RepeatMode.Reverse, (long)0L, (int)4, null), (String)"mascot-float", (Composer)$composer, (int)(0x6180 | InfiniteTransition.$stable | InfiniteRepeatableSpec.$stable << 9), (int)0);
            State glowPhase$delegate = InfiniteTransitionKt.animateFloat((InfiniteTransition)idleTransition, (float)0.82f, (float)1.0f, (InfiniteRepeatableSpec)AnimationSpecKt.infiniteRepeatable-9IiC70o$default((DurationBasedAnimationSpec)((DurationBasedAnimationSpec)AnimationSpecKt.tween$default((int)1100, (int)0, (Easing)EasingKt.getFastOutSlowInEasing(), (int)2, null)), (RepeatMode)RepeatMode.Reverse, (long)0L, (int)4, null), (String)"brand-glow", (Composer)$composer, (int)(0x61B0 | InfiniteTransition.$stable | InfiniteRepeatableSpec.$stable << 9), (int)0);
            State robotOrbitAngle$delegate = InfiniteTransitionKt.animateFloat((InfiniteTransition)idleTransition, (float)0.0f, (float)((float)Math.PI * 2), (InfiniteRepeatableSpec)AnimationSpecKt.infiniteRepeatable-9IiC70o$default((DurationBasedAnimationSpec)((DurationBasedAnimationSpec)AnimationSpecKt.tween$default((int)2800, (int)0, (Easing)EasingKt.getLinearEasing(), (int)2, null)), (RepeatMode)RepeatMode.Restart, (long)0L, (int)4, null), (String)"robot-orbit", (Composer)$composer, (int)(0x6030 | InfiniteTransition.$stable | InfiniteRepeatableSpec.$stable << 9), (int)0);
            introFinished$delegate = density2;
            float idleAmplitudePx = introFinished$delegate.toPx-0680j_4(Dp.constructor-impl((float)4.0f));
            value$iv2 = density2;
            float robotAmplitudeX = value$iv2.toPx-0680j_4(Dp.constructor-impl((float)5.0f));
            Density value$iv13 = density2;
            float robotAmplitudeY = value$iv13.toPx-0680j_4(Dp.constructor-impl((float)7.0f));
            Composer $this$cache$iv15 = $composer;
            Object it$iv12 = $this$cache$iv15.rememberedValue();
            if (it$iv12 == Composer.Companion.getEmpty()) {
                value$iv13 = SnapshotStateKt.derivedStateOf(() -> SplashScreenKt.SplashScreen$lambda$28$0(robotFlightProgress, idleBlend));
                $this$cache$iv15.updateRememberedValue((Object)value$iv13);
                density = value$iv13;
            } else {
                density = value$iv13;
            }
            State robotMotionBlend$delegate = overshootOffsetPx = (State)density;
            Composer $this$cache$iv16 = $composer;
            Object it$iv13 = $this$cache$iv16.rememberedValue();
            if (it$iv13 == Composer.Companion.getEmpty()) {
                State value$iv14 = SnapshotStateKt.derivedStateOf(() -> SplashScreenKt.SplashScreen$lambda$30$0(wordmarkProgress));
                $this$cache$iv16.updateRememberedValue((Object)value$iv14);
                object3 = value$iv14;
            } else {
                object3 = it$iv13;
            }
            $this$cache$iv15 = (State)object3;
            State wordmarkSettled$delegate = $this$cache$iv15;
            Composer $this$cache$iv17 = $composer;
            Object it$iv14 = $this$cache$iv17.rememberedValue();
            if (it$iv14 == Composer.Companion.getEmpty()) {
                value$iv = SnapshotStateKt.derivedStateOf(() -> SplashScreenKt.SplashScreen$lambda$32$0(shinePosition));
                $this$cache$iv17.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv14;
            }
            State showShine$delegate = value$iv = (State)object2;
            value$iv = BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (long)Color.Companion.getBlack-0d7_KjU(), null, (int)2, null);
            Composer $composer$iv = $composer;
            $this$cache$iv17 = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)$this$cache$iv17, (boolean)false);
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
            BoxScope $this$SplashScreen_u24lambda_u2434 = (BoxScope)BoxScopeInstance.INSTANCE;
            Alignment alignment = Alignment.Companion.getCenter();
            Modifier modifier = WindowInsetsPaddingKt.windowInsetsPadding((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (WindowInsets)WindowInsets_notMobileKt.getSafeDrawing((WindowInsets.Companion)WindowInsets.Companion, (Composer)$composer2, (int)6));
            boolean bl7 = true;
            localMap$iv$iv = $composer2;
            boolean invalid$iv2 = $composer2.changed((Object)appName);
            Object it$iv15 = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv15 == Composer.Companion.getEmpty()) {
                Modifier modifier2 = modifier;
                appName = arg_0 -> SplashScreenKt.SplashScreen$lambda$34$0$0(appName, arg_0);
                modifier = modifier2;
                bl7 = true;
                String value$iv15 = appName;
                $this$cache$iv.updateRememberedValue((Object)value$iv15);
                object = value$iv15;
            } else {
                object = it$iv15;
            }
            Function1 function1 = (Function1)object;
            BoxWithConstraintsKt.BoxWithConstraints((Modifier)SemanticsModifierKt.semantics((Modifier)modifier, (boolean)bl7, (Function1)function1), (Alignment)alignment, (boolean)false, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-1022703963, (boolean)true, (arg_0, arg_1, arg_2) -> SplashScreenKt.SplashScreen$lambda$34$1(density2, glowPhase$delegate, artworkAlpha, haloScale, artworkScale, artworkOffset, idleAmplitudePx, idlePhase$delegate, idleBlend, artworkRotation, isChristmasSeason, hologramReveal, robotAmplitudeY, robotOrbitAngle$delegate, robotReveal, robotAmplitudeX, robotFlightProgress, robotMotionBlend$delegate, shinePosition, wordmarkProgress, wordmarkSettled$delegate, showShine$delegate, arg_0, arg_1, arg_2), (Composer)$composer2, (int)54)), (Composer)$composer2, (int)3120, (int)4);
            ChristmasSnowKt.ChristmasSnowLayer(ChristmasSnowStyle.Splash, $this$SplashScreen_u24lambda_u2434.matchParentSize((Modifier)Modifier.Companion), isChristmasSeason && snowEnabled && startAnimation, animatedSnow, (Composer)$composer2, 6 | 0x1C00 & $dirty >> 6, 0);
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
            Function0<Unit> function0;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> SplashScreenKt.SplashScreen$lambda$35(function0, (boolean)var1_1, (boolean)var2_2, (boolean)var3_3, snowEnabled, animatedSnow, $changed, n, arg_0, arg_1));
            return;
        }
    }

    private static final boolean SplashScreen$lambda$14(MutableState<Boolean> $introFinished$delegate) {
        State state2 = (State)$introFinished$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void SplashScreen$lambda$15(MutableState<Boolean> $introFinished$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final boolean SplashScreen$lambda$17(MutableState<Boolean> $navigationRequested$delegate) {
        State state2 = (State)$navigationRequested$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void SplashScreen$lambda$18(MutableState<Boolean> $navigationRequested$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final float SplashScreen$lambda$22(State<Float> $idlePhase$delegate) {
        State<Float> state2 = $idlePhase$delegate;
        return ((Number)state2.getValue()).floatValue();
    }

    private static final float SplashScreen$lambda$23(State<Float> $glowPhase$delegate) {
        State<Float> state2 = $glowPhase$delegate;
        return ((Number)state2.getValue()).floatValue();
    }

    private static final float SplashScreen$lambda$24(State<Float> $robotOrbitAngle$delegate) {
        State<Float> state2 = $robotOrbitAngle$delegate;
        return ((Number)state2.getValue()).floatValue();
    }

    private static final float SplashScreen$lambda$29(State<Float> $robotMotionBlend$delegate) {
        State<Float> state2 = $robotMotionBlend$delegate;
        return ((Number)state2.getValue()).floatValue();
    }

    private static final boolean SplashScreen$lambda$31(State<Boolean> $wordmarkSettled$delegate) {
        State<Boolean> state2 = $wordmarkSettled$delegate;
        return (Boolean)state2.getValue();
    }

    private static final boolean SplashScreen$lambda$33(State<Boolean> $showShine$delegate) {
        State<Boolean> state2 = $showShine$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final float SplashScreen$lambda$28$0(Animatable $robotFlightProgress, Animatable $idleBlend) {
        void var0_1;
        void var1_2;
        float endOfFlight = RangesKt.coerceIn((float)((((Number)$robotFlightProgress.getValue()).floatValue() - 0.88f) / 0.12f), (float)0.0f, (float)1.0f);
        return Math.max(((Number)var1_2.getValue()).floatValue(), (float)var0_1);
    }

    private static final boolean SplashScreen$lambda$30$0(Animatable $wordmarkProgress) {
        return ((Number)$wordmarkProgress.getValue()).floatValue() >= 1.0f;
    }

    private static final boolean SplashScreen$lambda$32$0(Animatable $shinePosition) {
        float f = ((Number)$shinePosition.getValue()).floatValue();
        if (-0.06f <= f) {
            return f <= 1.06f;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SplashScreen$lambda$34$0$0(String $appName, SemanticsPropertyReceiver $this$semantics) {
        String string2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$semantics, (String)"$this$semantics");
        SemanticsPropertiesKt.setContentDescription((SemanticsPropertyReceiver)var1_1, (String)string2);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SplashScreen$lambda$34$1$1$0$0(Animatable $artworkAlpha, Animatable $haloScale, State $glowPhase$delegate, GraphicsLayerScope $this$graphicsLayer) {
        void var1_1;
        void var3_3;
        Animatable animatable;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)$this$graphicsLayer, (String)"$this$graphicsLayer");
        $this$graphicsLayer.setAlpha((0.26f + SplashScreenKt.SplashScreen$lambda$23((State<Float>)var2_2) * 0.2f) * ((Number)animatable.getValue()).floatValue());
        $this$graphicsLayer.setScaleX(((Number)$haloScale.getValue()).floatValue());
        var3_3.setScaleY(((Number)var1_1.getValue()).floatValue());
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SplashScreen$lambda$34$1$1$1$0$0(Animatable $artworkAlpha, Animatable $artworkScale, Animatable $artworkOffset, float $idleAmplitudePx, Animatable $idleBlend, Animatable $artworkRotation, State $idlePhase$delegate, GraphicsLayerScope $this$graphicsLayer) {
        void var3_3;
        void var2_2;
        void var1_1;
        Animatable animatable;
        Intrinsics.checkNotNullParameter((Object)$this$graphicsLayer, (String)"$this$graphicsLayer");
        $this$graphicsLayer.setAlpha(((Number)animatable.getValue()).floatValue());
        $this$graphicsLayer.setScaleX(((Number)$artworkScale.getValue()).floatValue());
        $this$graphicsLayer.setScaleY(((Number)var1_1.getValue()).floatValue());
        $this$graphicsLayer.setTranslationY(((Number)var2_2.getValue()).floatValue() + var3_3 * SplashScreenKt.SplashScreen$lambda$22((State<Float>)$idlePhase$delegate) * ((Number)$idleBlend.getValue()).floatValue());
        $this$graphicsLayer.setRotationZ(((Number)$artworkRotation.getValue()).floatValue() + SplashScreenKt.SplashScreen$lambda$22((State<Float>)$idlePhase$delegate) * 0.35f * ((Number)$idleBlend.getValue()).floatValue());
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SplashScreen$lambda$34$1$1$1$1$0$0(Animatable $hologramReveal, float $robotAmplitudeY, Animatable $idleBlend, State $glowPhase$delegate, State $robotOrbitAngle$delegate, State $robotMotionBlend$delegate, State $idlePhase$delegate, GraphicsLayerScope $this$graphicsLayer) {
        void var2_3;
        void var1_2;
        void var3_5;
        void var0_1;
        Intrinsics.checkNotNullParameter((Object)$this$graphicsLayer, (String)"$this$graphicsLayer");
        $this$graphicsLayer.setCompositingStrategy-aDBOjCE(CompositingStrategy.Companion.getModulateAlpha--NrFUSI());
        $this$graphicsLayer.setAlpha(((Number)$hologramReveal.getValue()).floatValue() * (0.9f + SplashScreenKt.SplashScreen$lambda$23((State<Float>)$glowPhase$delegate) * 0.1f));
        float revealScale = 0.84f + ((Number)$hologramReveal.getValue()).floatValue() * 0.16f;
        float pulseScale = 1.0f + (SplashScreenKt.SplashScreen$lambda$23((State<Float>)$glowPhase$delegate) - 0.82f) * 0.045f;
        $this$graphicsLayer.setScaleX((float)(var0_1 * var3_5));
        GraphicsLayerScope graphicsLayerScope = $this$graphicsLayer;
        graphicsLayerScope.setScaleY(graphicsLayerScope.getScaleX());
        $this$graphicsLayer.setTranslationY((float)(var1_2 * (float)Math.sin(SplashScreenKt.SplashScreen$lambda$24((State<Float>)$robotOrbitAngle$delegate)) * SplashScreenKt.SplashScreen$lambda$29((State<Float>)$robotMotionBlend$delegate) * 0.16f));
        $this$graphicsLayer.setRotationZ(SplashScreenKt.SplashScreen$lambda$22((State<Float>)$idlePhase$delegate) * 0.35f * ((Number)var2_3.getValue()).floatValue());
        $this$graphicsLayer.setTransformOrigin-__ExYCQ(TransformOriginKt.TransformOrigin((float)0.63f, (float)0.43f));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SplashScreen$lambda$34$1$1$1$1$1$0(Animatable $robotReveal, float $robotAmplitudeX, float $robotAmplitudeY, State $glowPhase$delegate, State $robotOrbitAngle$delegate, State $robotMotionBlend$delegate, GraphicsLayerScope $this$graphicsLayer) {
        void var3_3;
        void var2_2;
        void var1_1;
        Animatable animatable;
        Intrinsics.checkNotNullParameter((Object)$this$graphicsLayer, (String)"$this$graphicsLayer");
        $this$graphicsLayer.setCompositingStrategy-aDBOjCE(CompositingStrategy.Companion.getModulateAlpha--NrFUSI());
        $this$graphicsLayer.setAlpha(((Number)animatable.getValue()).floatValue() * (0.92f + SplashScreenKt.SplashScreen$lambda$23((State<Float>)$glowPhase$delegate) * 0.08f));
        $this$graphicsLayer.setTranslationX((float)(var1_1 * (float)Math.cos(SplashScreenKt.SplashScreen$lambda$24((State<Float>)$robotOrbitAngle$delegate)) * SplashScreenKt.SplashScreen$lambda$29((State<Float>)$robotMotionBlend$delegate) * 0.72f));
        $this$graphicsLayer.setTranslationY((float)(var2_2 * (float)Math.sin(SplashScreenKt.SplashScreen$lambda$24((State<Float>)$robotOrbitAngle$delegate)) * SplashScreenKt.SplashScreen$lambda$29((State<Float>)$robotMotionBlend$delegate) * 0.72f));
        $this$graphicsLayer.setScaleX(1.0f + (SplashScreenKt.SplashScreen$lambda$23((State<Float>)var3_3) - 0.82f) * 0.035f);
        GraphicsLayerScope graphicsLayerScope = $this$graphicsLayer;
        graphicsLayerScope.setScaleY(graphicsLayerScope.getScaleX());
        $this$graphicsLayer.setTransformOrigin-__ExYCQ(TransformOriginKt.TransformOrigin((float)0.82f, (float)0.72f));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SplashScreen$lambda$34$1$1$1$1$2$0(Animatable $robotReveal, Animatable $robotFlightProgress, float $robotAmplitudeX, float $robotAmplitudeY, State $robotOrbitAngle$delegate, State $robotMotionBlend$delegate, State $glowPhase$delegate, GraphicsLayerScope $this$graphicsLayer) {
        Animatable animatable;
        void var1_2;
        void var3_5;
        void var2_3;
        long l;
        Intrinsics.checkNotNullParameter((Object)$this$graphicsLayer, (String)"$this$graphicsLayer");
        $this$graphicsLayer.setCompositingStrategy-aDBOjCE(CompositingStrategy.Companion.getModulateAlpha--NrFUSI());
        $this$graphicsLayer.setAlpha(((Number)$robotReveal.getValue()).floatValue());
        float flightProgress = ((Number)$robotFlightProgress.getValue()).floatValue();
        float remainingFlight = 1.0f - flightProgress;
        float flightArcY = remainingFlight * 0.14f + (float)Math.sin((float)Math.PI * flightProgress) * 0.12f;
        long l2 = l = $this$graphicsLayer.getSize-NH-jbRc();
        int n = (int)(l >> 32);
        $this$graphicsLayer.setTranslationX((float)(var2_3 * (float)Math.cos(SplashScreenKt.SplashScreen$lambda$24((State<Float>)$robotOrbitAngle$delegate)) * SplashScreenKt.SplashScreen$lambda$29((State<Float>)$robotMotionBlend$delegate) - Float.intBitsToFloat(n) * 0.7f * remainingFlight));
        l2 = l = $this$graphicsLayer.getSize-NH-jbRc();
        n = (int)l;
        $this$graphicsLayer.setTranslationY((float)(var3_5 * (float)Math.sin(SplashScreenKt.SplashScreen$lambda$24((State<Float>)$robotOrbitAngle$delegate)) * SplashScreenKt.SplashScreen$lambda$29((State<Float>)$robotMotionBlend$delegate) + Float.intBitsToFloat(n) * var1_2));
        float revealScale = 0.9f + ((Number)animatable.getValue()).floatValue() * 0.1f;
        float pulseScale = 1.0f + (SplashScreenKt.SplashScreen$lambda$23((State<Float>)$glowPhase$delegate) - 0.82f) * 0.025f;
        $this$graphicsLayer.setScaleX(revealScale * pulseScale);
        GraphicsLayerScope graphicsLayerScope = $this$graphicsLayer;
        graphicsLayerScope.setScaleY(graphicsLayerScope.getScaleX());
        $this$graphicsLayer.setRotationZ(-7.0f * remainingFlight + (float)Math.sin(SplashScreenKt.SplashScreen$lambda$24((State<Float>)$robotOrbitAngle$delegate)) * 1.25f * SplashScreenKt.SplashScreen$lambda$29((State<Float>)$robotMotionBlend$delegate));
        $this$graphicsLayer.setTransformOrigin-__ExYCQ(TransformOriginKt.TransformOrigin((float)0.82f, (float)0.66f));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SplashScreen$lambda$34$1$1$1$2$0(float $wordmarkLiftPx, float $idleAmplitudePx, Animatable $idleBlend, State $idlePhase$delegate, GraphicsLayerScope $this$graphicsLayer) {
        void var2_2;
        void var3_3;
        void var1_1;
        float f;
        Intrinsics.checkNotNullParameter((Object)$this$graphicsLayer, (String)"$this$graphicsLayer");
        $this$graphicsLayer.setTranslationY(f - var1_1 * SplashScreenKt.SplashScreen$lambda$22((State<Float>)var3_3) * 0.3f * ((Number)var2_2.getValue()).floatValue());
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SplashScreen$lambda$34$1$1$1$3$0$0$0(Animatable $wordmarkProgress, int $index, float $startFraction, float $endFraction, GraphicsLayerScope $this$graphicsLayer) {
        void var3_6;
        void var2_5;
        void var0_1;
        long l;
        void var1_3;
        float f;
        Intrinsics.checkNotNullParameter((Object)$this$graphicsLayer, (String)"$this$graphicsLayer");
        float progress = RangesKt.coerceIn((float)((((Number)$wordmarkProgress.getValue()).floatValue() - (float)$index * 0.063f) / 0.27f), (float)0.0f, (float)1.0f);
        float eased = EasingKt.getFastOutSlowInEasing().transform(progress);
        float letterScale = f < 0.78f ? 0.72f + eased / 0.78f * 0.36f : 1.08f - (eased - 0.78f) / 0.22f * 0.08f;
        $this$graphicsLayer.setCompositingStrategy-aDBOjCE(CompositingStrategy.Companion.getModulateAlpha--NrFUSI());
        $this$graphicsLayer.setAlpha(eased);
        $this$graphicsLayer.setScaleX(letterScale);
        $this$graphicsLayer.setScaleY((float)var1_3);
        GraphicsLayerScope graphicsLayerScope = $this$graphicsLayer;
        long l2 = l = graphicsLayerScope.getSize-NH-jbRc();
        int n = (int)l;
        graphicsLayerScope.setTranslationY(Float.intBitsToFloat(n) * 0.1f * (1.0f - var0_1));
        $this$graphicsLayer.setTransformOrigin-__ExYCQ(TransformOriginKt.TransformOrigin((float)((var2_5 + var3_6) / 2.0f), (float)0.58f));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SplashScreen$lambda$34$1$1$1$3$0$1$0(float $startFraction, float $endFraction, ContentDrawScope $this$drawWithContent) {
        void $this$clipRect_u2drOu3jXo_u24default$iv;
        long l;
        float f;
        long l2;
        Intrinsics.checkNotNullParameter((Object)$this$drawWithContent, (String)"$this$drawWithContent");
        DrawScope drawScope = (DrawScope)$this$drawWithContent;
        long l3 = l2 = $this$drawWithContent.getSize-NH-jbRc();
        int n = (int)(l2 >> 32);
        float f2 = Float.intBitsToFloat(n) * f;
        long l4 = l = $this$drawWithContent.getSize-NH-jbRc();
        int n2 = (int)(l >> 32);
        float right$iv = Float.intBitsToFloat(n2) * $endFraction;
        long l5 = l4 = $this$clipRect_u2drOu3jXo_u24default$iv.getSize-NH-jbRc();
        int n3 = (int)l4;
        float bottom$iv = Float.intBitsToFloat(n3);
        int clipOp$iv = ClipOp.Companion.getIntersect-rtfAjoo();
        DrawScope drawScope2 = drawScope;
        DrawContext $this$withTransform_u24lambda_u240$iv$iv = drawScope2.getDrawContext();
        long previousSize$iv$iv = $this$withTransform_u24lambda_u240$iv$iv.getSize-NH-jbRc();
        $this$withTransform_u24lambda_u240$iv$iv.getCanvas().save();
        try {
            void var2_6;
            void left$iv;
            drawScope2 = $this$withTransform_u24lambda_u240$iv$iv.getTransform();
            drawScope2.clipRect-N_I0leg((float)left$iv, 0.0f, right$iv, bottom$iv, clipOp$iv);
            var2_6.drawContent();
        }
        catch (Throwable throwable) {
            void var1_5;
            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
            var1_5.setSize-uvyYCjk(previousSize$iv$iv);
            throw throwable;
        }
        $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
        $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SplashScreen$lambda$34$1$1$1$3$1$0(Animatable $shinePosition22, Animatable $wordmarkProgress, ContentDrawScope $this$drawWithContent) {
        void $this$clipRect_u2drOu3jXo_u24default$iv;
        long l;
        long l2;
        long l3;
        Intrinsics.checkNotNullParameter((Object)$this$drawWithContent, (String)"$this$drawWithContent");
        long l4 = l3 = $this$drawWithContent.getSize-NH-jbRc();
        int n = (int)(l3 >> 32);
        float bandWidth = Float.intBitsToFloat(n) * 0.12f;
        long l5 = l2 = $this$drawWithContent.getSize-NH-jbRc();
        int n2 = (int)(l2 >> 32);
        float center = Float.intBitsToFloat(n2) * ((Number)$shinePosition22.getValue()).floatValue();
        DrawScope drawScope = (DrawScope)$this$drawWithContent;
        float f = center - bandWidth;
        float right$iv = center + bandWidth;
        long l6 = l = $this$clipRect_u2drOu3jXo_u24default$iv.getSize-NH-jbRc();
        int $shinePosition22 = (int)l;
        float bottom$iv = Float.intBitsToFloat($shinePosition22);
        int clipOp$iv2 = ClipOp.Companion.getIntersect-rtfAjoo();
        void $this$withTransform$iv$iv = $this$clipRect_u2drOu3jXo_u24default$iv;
        DrawContext $this$withTransform_u24lambda_u240$iv$iv = $this$withTransform$iv$iv.getDrawContext();
        long previousSize$iv$iv = $this$withTransform_u24lambda_u240$iv$iv.getSize-NH-jbRc();
        $this$withTransform_u24lambda_u240$iv$iv.getCanvas().save();
        try {
            DrawTransform drawTransform;
            void $this$clipRect_u2drOu3jXo_u24default$iv2;
            long l7;
            void $this$SplashScreen_u24lambda_u2434_u241_u241_u241_u243_u241_u240_u2412;
            void left$iv;
            DrawTransform $shinePosition22 = $this$withTransform_u24lambda_u240$iv$iv.getTransform();
            $shinePosition22.clipRect-N_I0leg((float)left$iv, 0.0f, right$iv, bottom$iv, clipOp$iv2);
            void clipOp$iv2 = $this$SplashScreen_u24lambda_u2434_u241_u241_u241_u243_u241_u240_u2412 = $this$withTransform$iv$iv;
            long l8 = l7 = $this$SplashScreen_u24lambda_u2434_u241_u241_u241_u243_u241_u240_u2412.getSize-NH-jbRc();
            int $this$SplashScreen_u24lambda_u2434_u241_u241_u241_u243_u241_u240_u2412 = (int)(l7 >> 32);
            float right$iv2 = Float.intBitsToFloat($this$SplashScreen_u24lambda_u2434_u241_u241_u241_u243_u241_u240_u2412) * ((Number)$wordmarkProgress.getValue()).floatValue();
            long l9 = l8 = $this$clipRect_u2drOu3jXo_u24default$iv2.getSize-NH-jbRc();
            $this$SplashScreen_u24lambda_u2434_u241_u241_u241_u243_u241_u240_u2412 = (int)l8;
            float bottom$iv2 = Float.intBitsToFloat($this$SplashScreen_u24lambda_u2434_u241_u241_u241_u243_u241_u240_u2412);
            int clipOp$iv3 = ClipOp.Companion.getIntersect-rtfAjoo();
            DrawContext $this$withTransform_u24lambda_u240$iv$iv2 = drawTransform.getDrawContext();
            long previousSize$iv$iv2 = $this$withTransform_u24lambda_u240$iv$iv2.getSize-NH-jbRc();
            $this$withTransform_u24lambda_u240$iv$iv2.getCanvas().save();
            try {
                void var2_8;
                void var0_3;
                void var1_7;
                drawTransform = $this$withTransform_u24lambda_u240$iv$iv2.getTransform();
                drawTransform.clipRect-N_I0leg(0.0f, 0.0f, (float)var1_7, bottom$iv2, (int)var0_3);
                var2_8.drawContent();
            }
            finally {
                $this$withTransform_u24lambda_u240$iv$iv2.getCanvas().restore();
                $this$withTransform_u24lambda_u240$iv$iv2.setSize-uvyYCjk(previousSize$iv$iv2);
            }
        }
        finally {
            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
            $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1022703963, startOffset=12977, endOffset=27420)
    private static final Unit SplashScreen$lambda$34$1(Density $density, State $glowPhase$delegate, Animatable $artworkAlpha, Animatable $haloScale, Animatable $artworkScale, Animatable $artworkOffset, float $idleAmplitudePx, State $idlePhase$delegate, Animatable $idleBlend, Animatable $artworkRotation, boolean $isChristmasSeason, Animatable $hologramReveal, float $robotAmplitudeY, State $robotOrbitAngle$delegate, Animatable $robotReveal, float $robotAmplitudeX, Animatable $robotFlightProgress, State $robotMotionBlend$delegate, Animatable $shinePosition, Animatable $wordmarkProgress, State $wordmarkSettled$delegate, State $showShine$delegate, BoxWithConstraintsScope $this$BoxWithConstraints22, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$BoxWithConstraints22, (String)"$this$BoxWithConstraints");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)$this$BoxWithConstraints22) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            State state2;
            void $composer2;
            void $composer$iv;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void modifier$iv;
            void contentAlignment$iv;
            Object object;
            Function1 value$iv;
            Function1 $this$cache$iv;
            Object object2;
            Object object3;
            Object object4;
            Function1 value$iv2;
            Modifier modifier;
            void $this$cache$iv2;
            void $composer3;
            void $composer$iv2;
            void measurePolicy$iv$iv2;
            void modifier$iv$iv2;
            void modifier$iv2;
            Object object5;
            Function1 value$iv3;
            Modifier modifier2;
            void $this$cache$iv3;
            void $composer4;
            void $composer$iv3;
            Density density;
            void var3_3;
            void modifier$iv3;
            void horizontalAlignment$iv;
            Object object6;
            Alignment.Horizontal $this$cache$iv4;
            Density $composer5;
            Density measurePolicy$iv$iv3;
            void factory$iv$iv$iv;
            void modifier$iv$iv3;
            Density contentAlignment$iv2;
            float f;
            float artworkHeight;
            boolean isPortrait22;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1022703963, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.splash.SplashScreen.<anonymous>.<anonymous> (SplashScreen.kt:317)");
            }
            if (isPortrait22 = Dp.compareTo-0680j_4((float)$this$BoxWithConstraints22.getMaxHeight-D9Ej5fM(), (float)$this$BoxWithConstraints22.getMaxWidth-D9Ej5fM()) >= 0) {
                var26_31 = $this$BoxWithConstraints22.getMaxHeight-D9Ej5fM();
                v0 = ((Dp)ComparisonsKt.minOf((Comparable)Dp.box-impl((float)Dp.constructor-impl((float)(var26_31 * 0.66f + 0.0f))), (Comparable)Dp.box-impl((float)Dp.constructor-impl((float)660.0f)))).unbox-impl();
            } else {
                var26_31 = $this$BoxWithConstraints22.getMaxHeight-D9Ej5fM();
                v0 = artworkHeight = ((Dp)ComparisonsKt.minOf((Comparable)Dp.box-impl((float)Dp.constructor-impl((float)(var26_31 * 0.68f + 0.0f))), (Comparable)Dp.box-impl((float)Dp.constructor-impl((float)500.0f)))).unbox-impl();
            }
            if (isPortrait22) {
                float f2 = $this$BoxWithConstraints22.getMaxWidth-D9Ej5fM();
                $this$BoxWithConstraints22 = f2;
                $this$BoxWithConstraints22 = artworkHeight;
                f = ((Dp)ComparisonsKt.minOf((Comparable)Dp.box-impl((float)Dp.constructor-impl((float)(f2 * 0.9f + 0.0f))), (Comparable)Dp.box-impl((float)Dp.constructor-impl((float)($this$BoxWithConstraints22 * 0.78f + 0.0f))), (Comparable)Dp.box-impl((float)Dp.constructor-impl((float)520.0f)))).unbox-impl();
            } else {
                BoxWithConstraintsScope $this$BoxWithConstraints22;
                float f3 = $this$BoxWithConstraints22.getMaxWidth-D9Ej5fM();
                $this$BoxWithConstraints22 = f3;
                $this$BoxWithConstraints22 = artworkHeight;
                f = ((Dp)ComparisonsKt.minOf((Comparable)Dp.box-impl((float)Dp.constructor-impl((float)(f3 * 0.72f + 0.0f))), (Comparable)Dp.box-impl((float)Dp.constructor-impl((float)($this$BoxWithConstraints22 * 0.82f + 0.0f))), (Comparable)Dp.box-impl((float)Dp.constructor-impl((float)620.0f)))).unbox-impl();
            }
            float wordmarkWidth = f;
            float f4 = f;
            float wordmarkHeight = Dp.constructor-impl((float)(f * 0.180131f + 0.0f));
            float wordmarkLiftPx = $density.toPx-0680j_4(isPortrait22 ? Dp.constructor-impl((float)-6.0f) : Dp.constructor-impl((float)-4.0f));
            $density = Alignment.Companion.getCenter();
            Modifier isPortrait22 = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            Composer $composer$iv4 = $composer;
            Density measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv2, (boolean)false);
            Composer $composer$iv$iv = $composer$iv4;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv322 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv3);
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
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv322, (Function2)ComposeUiNode.Companion.getSetModifier());
            Density $composer$iv5 = $composer$iv$iv$iv;
            BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
            float materialized$iv$iv322 = artworkHeight;
            Modifier modifier3 = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)(materialized$iv$iv322 * 0.76f + 0.0f)));
            Density materialized$iv$iv322 = $composer5;
            boolean invalid$iv22 = $composer5.changed((Object)$glowPhase$delegate) | $composer5.changedInstance((Object)$artworkAlpha) | $composer5.changedInstance((Object)$haloScale);
            Object it$iv = $this$cache$iv4.rememberedValue();
            if (invalid$iv22 || it$iv == Composer.Companion.getEmpty()) {
                modifier3 = invalid$iv22 = modifier3;
                Function1 value$iv4 = arg_0 -> SplashScreenKt.SplashScreen$lambda$34$1$1$0$0($artworkAlpha, $haloScale, $glowPhase$delegate, arg_0);
                $this$cache$iv4.updateRememberedValue((Object)value$iv4);
                object6 = value$iv4;
            } else {
                object6 = it$iv;
            }
            Alignment.Horizontal horizontal = (Alignment.Horizontal)object6;
            $this$cache$iv4 = horizontal;
            Alignment.Horizontal horizontal2 = new Color[3];
            $this$cache$iv4 = horizontal2;
            horizontal2[0] = Color.box-impl((long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4294258245L), (float)0.52f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
            $this$cache$iv4[1] = Color.box-impl((long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4289799897L), (float)0.18f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
            $this$cache$iv4[2] = Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU());
            BoxKt.Box((Modifier)BackgroundKt.background$default((Modifier)GraphicsLayerModifierKt.graphicsLayer((Modifier)modifier3, (Function1)horizontal), (Brush)Brush.Companion.radialGradient-P_Vx-Ks$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])$this$cache$iv4), (long)0L, (float)0.0f, (int)0, (int)14, null), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape()), (float)0.0f, (int)4, null), (Composer)$composer5, (int)0);
            $this$cache$iv4 = Alignment.Companion.getCenterHorizontally();
            Modifier invalid$iv22 = PaddingKt.padding-VpY3zN4$default((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)18.0f), (float)0.0f, (int)2, null);
            it$iv = $this$cache$iv4;
            Density $composer$iv6 = $composer5;
            $composer5 = Arrangement.INSTANCE.getTop();
            measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)$composer5, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv6, (int)48);
            $this$cache$iv4 = modifier$iv3;
            Density $composer$iv$iv2 = $composer$iv6;
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            localMap$iv$iv = $composer$iv$iv2.getCurrentCompositionLocalMap();
            materialized$iv$iv322 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            $this$Layout_u24lambda_u240$iv$iv = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv2 = var3_3;
            if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv2.startReusableNode();
            if ($composer$iv$iv$iv2.getInserting()) {
                $composer$iv$iv$iv2.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)density, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv322, (Function2)ComposeUiNode.Companion.getSetModifier());
            void var67_42 = $composer$iv3 = $composer$iv$iv$iv2;
            ColumnScope cfr_ignored_1 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            Modifier modifier4 = AspectRatioKt.aspectRatio$default((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)artworkHeight), (float)0.6769231f, (boolean)false, (int)2, null);
            void var68_43 = $composer4;
            boolean invalid$iv = $composer4.changedInstance((Object)$artworkAlpha) | $composer4.changedInstance((Object)$artworkScale) | $composer4.changedInstance((Object)$artworkOffset) | $composer4.changed($idleAmplitudePx) | $composer4.changed((Object)$idlePhase$delegate) | $composer4.changedInstance((Object)$idleBlend) | $composer4.changedInstance((Object)$artworkRotation);
            Object it$iv2 = $this$cache$iv3.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                void var2_2;
                modifier4 = modifier2 = modifier4;
                value$iv3 = arg_0 -> SplashScreenKt.SplashScreen$lambda$34$1$1$1$0$0((Animatable)var2_2, $artworkScale, $artworkOffset, $idleAmplitudePx, $idleBlend, $artworkRotation, $idlePhase$delegate, arg_0);
                $this$cache$iv3.updateRememberedValue((Object)value$iv3);
                object5 = value$iv3;
            } else {
                object5 = it$iv2;
            }
            Function1 function1 = (Function1)object5;
            function1 = GraphicsLayerModifierKt.graphicsLayer((Modifier)modifier4, (Function1)function1);
            void $composer$iv7 = $composer4;
            Alignment contentAlignment$iv3 = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv3, (boolean)false);
            value$iv3 = modifier$iv2;
            MeasurePolicy measurePolicy = measurePolicy$iv2;
            void $composer$iv$iv3 = $composer$iv7;
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv2);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv3 = $composer$iv$iv3;
            if (!($composer$iv$iv$iv3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv3.startReusableNode();
            if ($composer$iv$iv$iv3.getInserting()) {
                void factory$iv$iv$iv2;
                $composer$iv$iv$iv3.createNode((Function0)factory$iv$iv$iv2);
            } else {
                $composer$iv$iv$iv3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl((Composer)$composer$iv$iv$iv3);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)compositeKeyHash$iv$iv2, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            void var92_63 = $composer$iv2 = $composer$iv$iv$iv3;
            BoxScope cfr_ignored_2 = (BoxScope)BoxScopeInstance.INSTANCE;
            Painter painter = ImageResourcesKt.painterResource((DrawableResource)($isChristmasSeason ? Drawable0_commonMainKt.getSplash_navidad(Res.drawable.INSTANCE) : Drawable0_commonMainKt.getSplash(Res.drawable.INSTANCE)), (Composer)$composer3, (int)0);
            ContentScale contentScale = ContentScale.Companion.getFit();
            Modifier modifier5 = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            ImageKt.Image((Painter)painter, null, (Modifier)modifier5, null, (ContentScale)contentScale, (float)0.0f, null, (Composer)$composer3, (int)(0x61B0 | Painter.$stable), (int)104);
            painter = SplashLayerPainterKt.rememberSplashLayerPainter-aW-9-wM(Drawable0_commonMainKt.getSplash_hologram(Res.drawable.INSTANCE), SplashLayerPainterKt.getSplashHologramOffset(), (Composer)$composer3, 0);
            contentScale = ContentScale.Companion.getFit();
            Modifier modifier6 = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            ContentScale contentScale2 = $composer3;
            boolean invalid$iv3 = $composer3.changedInstance((Object)$hologramReveal) | $composer3.changed((Object)$glowPhase$delegate) | $composer3.changed($robotAmplitudeY) | $composer3.changed((Object)$robotOrbitAngle$delegate) | $composer3.changed((Object)$idlePhase$delegate) | $composer3.changedInstance((Object)$idleBlend);
            Object it$iv3 = $this$cache$iv2.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                modifier6 = modifier = modifier6;
                value$iv2 = arg_0 -> SplashScreenKt.SplashScreen$lambda$34$1$1$1$1$0$0($hologramReveal, $robotAmplitudeY, $idleBlend, $glowPhase$delegate, $robotOrbitAngle$delegate, $robotMotionBlend$delegate, $idlePhase$delegate, arg_0);
                $this$cache$iv2.updateRememberedValue((Object)value$iv2);
                object4 = value$iv2;
            } else {
                object4 = it$iv3;
            }
            Function1 function12 = (Function1)object4;
            modifier5 = GraphicsLayerModifierKt.graphicsLayer((Modifier)modifier6, (Function1)function12);
            ImageKt.Image((Painter)painter, null, (Modifier)modifier5, null, (ContentScale)contentScale, (float)0.0f, null, (Composer)$composer3, (int)(0x6030 | Painter.$stable), (int)104);
            painter = SplashLayerPainterKt.rememberSplashLayerPainter-aW-9-wM($isChristmasSeason ? Drawable0_commonMainKt.getSplash_robot_trail_navidad(Res.drawable.INSTANCE) : Drawable0_commonMainKt.getSplash_robot_trail(Res.drawable.INSTANCE), SplashLayerPainterKt.getSplashTrailOffset(), (Composer)$composer3, 0);
            contentScale = ContentScale.Companion.getFit();
            Modifier modifier7 = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            $this$cache$iv2 = $composer3;
            invalid$iv3 = $composer3.changedInstance((Object)$robotReveal) | $composer3.changed((Object)$glowPhase$delegate) | $composer3.changed($robotAmplitudeX) | $composer3.changed((Object)$robotOrbitAngle$delegate) | $composer3.changed($robotAmplitudeY);
            it$iv3 = $this$cache$iv2.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                modifier7 = modifier = modifier7;
                value$iv2 = arg_0 -> SplashScreenKt.SplashScreen$lambda$34$1$1$1$1$1$0($robotReveal, $robotAmplitudeX, $robotAmplitudeY, $glowPhase$delegate, $robotOrbitAngle$delegate, $robotMotionBlend$delegate, arg_0);
                $this$cache$iv2.updateRememberedValue((Object)value$iv2);
                object3 = value$iv2;
            } else {
                object3 = it$iv3;
            }
            function12 = (Function1)object3;
            modifier5 = GraphicsLayerModifierKt.graphicsLayer((Modifier)modifier7, (Function1)function12);
            ImageKt.Image((Painter)painter, null, (Modifier)modifier5, null, (ContentScale)contentScale, (float)0.0f, null, (Composer)$composer3, (int)(0x6030 | Painter.$stable), (int)104);
            painter = SplashLayerPainterKt.rememberSplashLayerPainter-aW-9-wM($isChristmasSeason ? Drawable0_commonMainKt.getSplash_robot_navidad(Res.drawable.INSTANCE) : Drawable0_commonMainKt.getSplash_robot(Res.drawable.INSTANCE), SplashLayerPainterKt.getSplashRobotOffset(), (Composer)$composer3, 0);
            contentScale = ContentScale.Companion.getFit();
            Modifier modifier8 = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            $this$cache$iv2 = $composer3;
            invalid$iv3 = $composer3.changedInstance((Object)$robotReveal) | $composer3.changedInstance((Object)$robotFlightProgress) | $composer3.changed($robotAmplitudeX) | $composer3.changed((Object)$robotOrbitAngle$delegate) | $composer3.changed($robotAmplitudeY) | $composer3.changed((Object)$glowPhase$delegate);
            it$iv3 = $this$cache$iv2.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                void var1_1;
                modifier8 = modifier = modifier8;
                value$iv2 = arg_0 -> SplashScreenKt.SplashScreen$lambda$34$1$1$1$1$2$0($robotReveal, $robotFlightProgress, $robotAmplitudeX, $robotAmplitudeY, $robotOrbitAngle$delegate, $robotMotionBlend$delegate, (State)var1_1, arg_0);
                $this$cache$iv2.updateRememberedValue((Object)value$iv2);
                object2 = value$iv2;
            } else {
                object2 = it$iv3;
            }
            function12 = (Function1)object2;
            modifier5 = GraphicsLayerModifierKt.graphicsLayer((Modifier)modifier8, (Function1)function12);
            ImageKt.Image((Painter)painter, null, (Modifier)modifier5, null, (ContentScale)contentScale, (float)0.0f, null, (Composer)$composer3, (int)(0x6030 | Painter.$stable), (int)104);
            $composer$iv$iv$iv3.endNode();
            function1 = Alignment.Companion.getCenter();
            Modifier modifier9 = SizeKt.height-3ABfNKs((Modifier)SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)wordmarkWidth), (float)wordmarkHeight);
            $composer$iv7 = $composer4;
            boolean invalid$iv4 = $composer4.changed(wordmarkLiftPx) | $composer4.changed($idleAmplitudePx) | $composer4.changed((Object)$idlePhase$delegate) | $composer4.changedInstance((Object)$idleBlend);
            Object it$iv4 = $this$cache$iv.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                modifier9 = modifier2 = modifier9;
                value$iv = arg_0 -> SplashScreenKt.SplashScreen$lambda$34$1$1$1$2$0(wordmarkLiftPx, $idleAmplitudePx, $idleBlend, $idlePhase$delegate, arg_0);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv4;
            }
            Function1 propagateMinConstraints$iv = (Function1)object;
            propagateMinConstraints$iv = GraphicsLayerModifierKt.graphicsLayer((Modifier)modifier9, (Function1)propagateMinConstraints$iv);
            $this$cache$iv = function1;
            void $composer$iv8 = $composer4;
            MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
            value$iv = modifier$iv;
            MeasurePolicy measurePolicy2 = measurePolicy$iv3;
            void $composer$iv$iv4 = $composer$iv8;
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv4, (int)0));
            CompositionLocalMap localMap$iv$iv3 = $composer$iv$iv4.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv4, (Modifier)modifier$iv$iv);
            Function0 function03 = ComposeUiNode.Companion.getConstructor();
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
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl((Composer)$composer$iv$iv$iv4);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)localMap$iv$iv3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)compositeKeyHash$iv$iv3, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            void var93_87 = $composer$iv = $composer$iv$iv$iv4;
            BoxScope cfr_ignored_3 = (BoxScope)BoxScopeInstance.INSTANCE;
            Painter wordmark = ImageResourcesKt.painterResource((DrawableResource)Drawable0_commonMainKt.getSplash_wordmark(Res.drawable.INSTANCE), (Composer)$composer2, (int)0);
            State state3 = state2 = $wordmarkSettled$delegate;
            if (((Boolean)state2.getValue()).booleanValue()) {
                $composer2.startReplaceGroup(-387134355);
                contentScale2 = ContentScale.Companion.getFit();
                Modifier modifier10 = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
                ImageKt.Image((Painter)wordmark, null, (Modifier)modifier10, null, (ContentScale)contentScale2, (float)0.0f, null, (Composer)$composer2, (int)(0x61B0 | Painter.$stable), (int)104);
            } else {
                $composer2.startReplaceGroup(-386756403);
                int n = ArraysKt.getLastIndex((float[])WordmarkLetterStops);
                for (int i = 0; i < n; ++i) {
                    Object object7;
                    Object object8;
                    Function1 value$iv5;
                    Modifier modifier11;
                    void $this$cache$iv5;
                    int index = i;
                    float startFraction = WordmarkLetterStops[index];
                    float endFraction = WordmarkLetterStops[index + 1];
                    ContentScale contentScale3 = ContentScale.Companion.getFit();
                    Modifier modifier12 = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
                    value$iv2 = $composer2;
                    boolean invalid$iv5 = $composer2.changedInstance((Object)$wordmarkProgress) | $composer2.changed(index) | $composer2.changed(startFraction) | $composer2.changed(endFraction);
                    Object it$iv5 = $this$cache$iv5.rememberedValue();
                    if (invalid$iv5 || it$iv5 == Composer.Companion.getEmpty()) {
                        modifier12 = modifier11 = modifier12;
                        value$iv5 = arg_0 -> SplashScreenKt.SplashScreen$lambda$34$1$1$1$3$0$0$0($wordmarkProgress, index, startFraction, endFraction, arg_0);
                        $this$cache$iv5.updateRememberedValue((Object)value$iv5);
                        object8 = value$iv5;
                    } else {
                        object8 = it$iv5;
                    }
                    Function1 function13 = (Function1)object8;
                    Modifier modifier13 = GraphicsLayerModifierKt.graphicsLayer((Modifier)modifier12, (Function1)function13);
                    $this$cache$iv5 = $composer2;
                    invalid$iv5 = $composer2.changed(startFraction) | $composer2.changed(endFraction);
                    it$iv5 = $this$cache$iv5.rememberedValue();
                    if (invalid$iv5 || it$iv5 == Composer.Companion.getEmpty()) {
                        modifier13 = modifier11 = modifier13;
                        value$iv5 = arg_0 -> SplashScreenKt.SplashScreen$lambda$34$1$1$1$3$0$1$0(startFraction, endFraction, arg_0);
                        $this$cache$iv5.updateRememberedValue((Object)value$iv5);
                        object7 = value$iv5;
                    } else {
                        object7 = it$iv5;
                    }
                    function13 = (Function1)object7;
                    Modifier modifier14 = DrawModifierKt.drawWithContent((Modifier)modifier13, (Function1)function13);
                    ImageKt.Image((Painter)wordmark, null, (Modifier)modifier14, null, (ContentScale)contentScale3, (float)0.0f, null, (Composer)$composer2, (int)(0x6030 | Painter.$stable), (int)104);
                }
            }
            $composer2.endReplaceGroup();
            state3 = state2 = $showShine$delegate;
            if (((Boolean)state2.getValue()).booleanValue()) {
                Object object9;
                void $this$cache$iv6;
                $composer2.startReplaceGroup(-384041330);
                ContentScale contentScale4 = ContentScale.Companion.getFit();
                ColorFilter colorFilter = ColorFilter.Companion.tint-xETnrds$default((ColorFilter.Companion)ColorFilter.Companion, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.46f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (int)0, (int)2, null);
                Modifier modifier15 = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
                void startFraction = $composer2;
                boolean invalid$iv6 = $composer2.changedInstance((Object)$shinePosition) | $composer2.changedInstance((Object)$wordmarkProgress);
                Object it$iv6 = $this$cache$iv6.rememberedValue();
                if (invalid$iv6 || it$iv6 == Composer.Companion.getEmpty()) {
                    Modifier modifier16;
                    modifier15 = modifier16 = modifier15;
                    Function1 value$iv6 = arg_0 -> SplashScreenKt.SplashScreen$lambda$34$1$1$1$3$1$0($shinePosition, $wordmarkProgress, arg_0);
                    $this$cache$iv6.updateRememberedValue((Object)value$iv6);
                    object9 = value$iv6;
                } else {
                    object9 = it$iv6;
                }
                Function1 function14 = (Function1)object9;
                Modifier modifier17 = DrawModifierKt.drawWithContent((Modifier)modifier15, (Function1)function14);
                ImageKt.Image((Painter)wordmark, null, (Modifier)modifier17, null, (ContentScale)contentScale4, (float)0.0f, (ColorFilter)colorFilter, (Composer)$composer2, (int)(0x186030 | Painter.$stable), (int)40);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-382795068);
                $composer2.endReplaceGroup();
            }
            $composer$iv$iv$iv4.endNode();
            $composer$iv$iv$iv2.endNode();
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var23_24;
            var23_24.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SplashScreen$lambda$35(Function0 $onSplashFinished, boolean $isAppReady, boolean $isChristmasSeason, boolean $startAnimation, boolean $snowEnabled, boolean $animatedSnow, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        SplashScreenKt.SplashScreen((Function0<Unit>)$onSplashFinished, (boolean)var1_1, (boolean)var2_2, (boolean)var3_3, $snowEnabled, $animatedSnow, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ boolean access$SplashScreen$lambda$14(MutableState $introFinished$delegate) {
        return SplashScreenKt.SplashScreen$lambda$14((MutableState<Boolean>)$introFinished$delegate);
    }

    public static final /* synthetic */ void access$SplashScreen$lambda$15(MutableState $introFinished$delegate, boolean bl) {
        boolean bl2 = true;
        MutableState mutableState = $introFinished$delegate;
        Boolean bl3 = bl2;
        mutableState.setValue((Object)bl3);
    }

    public static final /* synthetic */ boolean access$SplashScreen$lambda$17(MutableState $navigationRequested$delegate) {
        MutableState mutableState = $navigationRequested$delegate;
        mutableState = (State)mutableState;
        return (Boolean)mutableState.getValue();
    }

    public static final /* synthetic */ void access$SplashScreen$lambda$18(MutableState $navigationRequested$delegate, boolean bl) {
        boolean bl2 = true;
        MutableState mutableState = $navigationRequested$delegate;
        Boolean bl3 = bl2;
        mutableState.setValue((Object)bl3);
    }

    static {
        float[] fArray = new float[13];
        float[] fArray2 = fArray;
        fArray[0] = 0.0f;
        fArray2[1] = 0.129f;
        fArray2[2] = 0.229f;
        fArray2[3] = 0.338f;
        fArray2[4] = 0.431f;
        fArray2[5] = 0.472f;
        fArray2[6] = 0.506f;
        fArray2[7] = 0.616f;
        fArray2[8] = 0.71f;
        fArray2[9] = 0.749f;
        fArray2[10] = 0.854f;
        fArray2[11] = 0.936f;
        fArray2[12] = 1.0f;
        WordmarkLetterStops = fArray2;
    }
}

