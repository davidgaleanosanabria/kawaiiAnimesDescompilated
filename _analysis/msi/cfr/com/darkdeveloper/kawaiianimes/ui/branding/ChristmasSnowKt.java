/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.layout.SpacerKt
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocal
 *  androidx.compose.runtime.EffectsKt
 *  androidx.compose.runtime.MonotonicFrameClockKt
 *  androidx.compose.runtime.MutableFloatState
 *  androidx.compose.runtime.PrimitiveSnapshotStateKt
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.MotionDurationScale
 *  androidx.compose.ui.draw.CacheDrawScope
 *  androidx.compose.ui.draw.DrawModifierKt
 *  androidx.compose.ui.draw.DrawResult
 *  androidx.compose.ui.geometry.Offset
 *  androidx.compose.ui.geometry.Rect
 *  androidx.compose.ui.geometry.RectKt
 *  androidx.compose.ui.geometry.Size
 *  androidx.compose.ui.graphics.Canvas
 *  androidx.compose.ui.graphics.CanvasKt
 *  androidx.compose.ui.graphics.ClipOp
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.GraphicsLayerModifierKt
 *  androidx.compose.ui.graphics.ImageBitmap
 *  androidx.compose.ui.graphics.ImageBitmapKt
 *  androidx.compose.ui.graphics.Paint
 *  androidx.compose.ui.graphics.Paint_nonAndroidKt
 *  androidx.compose.ui.graphics.PaintingStyle
 *  androidx.compose.ui.graphics.Path
 *  androidx.compose.ui.graphics.Path_nonAndroidKt
 *  androidx.compose.ui.graphics.StrokeCap
 *  androidx.compose.ui.graphics.drawscope.ContentDrawScope
 *  androidx.compose.ui.graphics.drawscope.DrawContext
 *  androidx.compose.ui.graphics.drawscope.DrawScope
 *  androidx.compose.ui.graphics.drawscope.DrawTransform
 *  androidx.compose.ui.unit.Dp
 *  androidx.lifecycle.Lifecycle
 *  androidx.lifecycle.Lifecycle$State
 *  androidx.lifecycle.LifecycleOwner
 *  androidx.lifecycle.compose.LifecycleExtKt
 *  androidx.lifecycle.compose.LocalLifecycleOwnerKt
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.CoroutineContext$Key
 *  kotlin.coroutines.EmptyCoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Ref$BooleanRef
 *  kotlin.jvm.internal.Ref$LongRef
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.random.Random
 *  kotlin.random.RandomKt
 *  kotlin.ranges.RangesKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  kotlinx.coroutines.DelayKt
 */
package com.darkdeveloper.kawaiianimes.ui.branding;

import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MonotonicFrameClockKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.MotionDurationScale;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.CanvasKt;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.ImageBitmapKt;
import androidx.compose.ui.graphics.Paint;
import androidx.compose.ui.graphics.Paint_nonAndroidKt;
import androidx.compose.ui.graphics.PaintingStyle;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.Path_nonAndroidKt;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawTransform;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LifecycleExtKt;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasEffects;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasEffectsKt;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasSnowKt;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasSnowStyle;
import com.darkdeveloper.kawaiianimes.ui.branding.FlakeShape;
import com.darkdeveloper.kawaiianimes.ui.branding.SnowParticle;
import com.darkdeveloper.kawaiianimes.ui.theme.AdaptivePlatform;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens_desktopKt;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.random.RandomKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\\\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u001a9\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0007b\u0002\b\rb\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u00a2\u0006\u0002\u0010\f\u001aA\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\u000bH\u0001b\u0002\b\rb\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u00a2\u0006\u0002\u0010\u0016\u001a%\u0010\u0017\u001a\u00020\b*\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u000bH\u0003b\u0002\b\r\u00a2\u0006\u0002\u0010\u0018\u001a/\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\b!\u0010\"\u001a\u0010\u0010#\u001a\u00020$2\u0006\u0010 \u001a\u00020\u000bH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0003X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006%\u00b2\u0006\n\u0010&\u001a\u00020'X\u008a\u0084\u0002"}, d2={"STATIC_SNOW_SECONDS", "", "FRAME_WAKE_MARGIN_MS", "", "FRAME_TOLERANCE_NANOS", "ChristmasHomeSnow", "", "modifier", "Landroidx/compose/ui/Modifier;", "isAnimationPaused", "Lkotlin/Function0;", "", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "ChristmasSnowLayer", "style", "Lcom/darkdeveloper/kawaiianimes/ui/branding/ChristmasSnowStyle;", "enabled", "animated", "(Lcom/darkdeveloper/kawaiianimes/ui/branding/ChristmasSnowStyle;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/runtime/Composer;II)V", "christmasSnow", "(Landroidx/compose/ui/Modifier;Lcom/darkdeveloper/kawaiianimes/ui/branding/ChristmasSnowStyle;ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;", "snowflakeTexture", "Landroidx/compose/ui/graphics/ImageBitmap;", "side", "", "radius", "color", "Landroidx/compose/ui/graphics/Color;", "outerBranches", "snowflakeTexture-9LQNqLg", "(IFJZ)Landroidx/compose/ui/graphics/ImageBitmap;", "snowflakePath", "Landroidx/compose/ui/graphics/Path;", "KawaiiAnimesKMP:composeApp", "lifecycleState", "Landroidx/lifecycle/Lifecycle$State;"})
@SourceDebugExtension(value={"SMAP\nChristmasSnow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChristmasSnow.kt\ncom/darkdeveloper/kawaiianimes/ui/branding/ChristmasSnowKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 9 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 10 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 11 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 13 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 14 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,287:1\n1047#2,6:288\n1047#2,3:303\n1050#2,3:307\n1047#2,6:310\n1047#2,6:316\n1047#2,6:322\n75#3:294\n75#3:295\n869#4:296\n866#4,6:297\n867#5:306\n30#6:328\n30#6:337\n30#6:386\n30#6:443\n30#6:453\n53#7,3:329\n70#7:333\n60#7:336\n53#7,3:338\n60#7:342\n70#7:345\n60#7:347\n70#7:350\n60#7:352\n70#7:355\n60#7:357\n70#7:360\n60#7:366\n70#7:370\n60#7:384\n53#7,3:387\n60#7:391\n70#7:394\n60#7:431\n70#7:434\n70#7:440\n53#7,3:444\n60#7:449\n70#7:452\n53#7,3:454\n69#8:332\n65#8:335\n65#8:341\n69#8:344\n65#8:346\n69#8:349\n65#8:351\n69#8:354\n65#8:356\n69#8:359\n23#9:334\n23#9:343\n23#9:348\n23#9:353\n23#9:358\n23#9:367\n23#9:385\n23#9:392\n23#9:395\n23#9:432\n23#9:441\n23#9:450\n212#10,4:361\n216#10:368\n217#10,3:371\n260#10,9:374\n260#10,14:396\n270#10,4:410\n235#10:415\n260#10,14:416\n57#11:365\n61#11:369\n57#11:383\n57#11:390\n61#11:393\n57#11:430\n61#11:433\n61#11:439\n57#11:448\n61#11:451\n85#12:414\n154#13:435\n154#13:436\n154#13:437\n142#13:438\n142#13:442\n1#14:447\n*S KotlinDebug\n*F\n+ 1 ChristmasSnow.kt\ncom/darkdeveloper/kawaiianimes/ui/branding/ChristmasSnowKt\n*L\n62#1:288,6\n87#1:303,3\n87#1:307,3\n88#1:310,6\n97#1:316,6\n127#1:322,6\n63#1:294\n86#1:295\n87#1:296\n87#1:297,6\n87#1:306\n273#1:328\n274#1:337\n195#1:386\n181#1:443\n186#1:453\n273#1:329,3\n274#1:333\n274#1:336\n274#1:338,3\n276#1:342\n276#1:345\n281#1:347\n281#1:350\n282#1:352\n282#1:355\n283#1:357\n283#1:360\n189#1:366\n189#1:370\n192#1:384\n195#1:387,3\n198#1:391\n199#1:394\n130#1:431\n130#1:434\n177#1:440\n181#1:444,3\n186#1:449\n186#1:452\n186#1:454,3\n274#1:332\n274#1:335\n276#1:341\n276#1:344\n281#1:346\n281#1:349\n282#1:351\n282#1:354\n283#1:356\n283#1:359\n274#1:334\n276#1:343\n281#1:348\n282#1:353\n283#1:358\n189#1:367\n192#1:385\n198#1:392\n199#1:395\n130#1:432\n177#1:441\n186#1:450\n189#1:361,4\n189#1:368\n189#1:371,3\n189#1:374,9\n210#1:396,14\n189#1:410,4\n223#1:415\n223#1:416,14\n189#1:365\n189#1:369\n192#1:383\n198#1:390\n199#1:393\n130#1:430\n130#1:433\n177#1:439\n186#1:448\n186#1:451\n86#1:414\n163#1:435\n164#1:436\n165#1:437\n176#1:438\n179#1:442\n*E\n"})
public final class ChristmasSnowKt {
    private static final float STATIC_SNOW_SECONDS = 7.5f;
    private static final long FRAME_WAKE_MARGIN_MS = 6L;
    private static final long FRAME_TOLERANCE_NANOS = 500000L;

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-2040468807, startOffset=2437, endOffset=2791)
    public static final void ChristmasHomeSnow(Modifier modifier, Function0<Boolean> isAnimationPaused, Composer $composer, int $changed, int n) {
        void var2_2;
        Function0 function0;
        int $dirty;
        block22: {
            int n2;
            int n3;
            block21: {
                block20: {
                    block19: {
                        int n4;
                        int n5;
                        block18: {
                            block17: {
                                $composer = $composer.startRestartGroup(-2040468807);
                                $dirty = $changed;
                                if ((n & 1) == 0) break block17;
                                n5 = $dirty;
                                n4 = 6;
                                break block18;
                            }
                            if (($changed & 6) != 0) break block19;
                            n5 = $dirty;
                            n4 = $composer.changed((Object)modifier) ? 4 : 2;
                        }
                        $dirty = n5 | n4;
                    }
                    if ((n & 2) == 0) break block20;
                    n3 = $dirty;
                    n2 = 48;
                    break block21;
                }
                if (($changed & 0x30) != 0) break block22;
                n3 = $dirty;
                n2 = $composer.changedInstance(isAnimationPaused) ? 32 : 16;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            Object this_$iv;
            Composer $this$cache$iv;
            if ((n & 1) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if ((n & 2) != 0) {
                Function0 function02;
                $this$cache$iv = $composer;
                Object it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Function0 value$iv = ChristmasSnowKt::ChristmasHomeSnow$lambda$0$0;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    function02 = function0;
                } else {
                    function02 = function0;
                }
                $this$cache$iv = function02;
                function0 = $this$cache$iv;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-2040468807, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.branding.ChristmasHomeSnow (ChristmasSnow.kt:61)");
            }
            $this$cache$iv = (CompositionLocal)ChristmasEffectsKt.getLocalChristmasEffects();
            Composer composer = $composer;
            this_$iv = composer.consume((CompositionLocal)this_$iv);
            ChristmasEffects effects = (ChristmasEffects)this_$iv;
            ChristmasSnowKt.ChristmasSnowLayer(ChristmasSnowStyle.Home, modifier, effects.getDecorations(), effects.getAnimatedSnow() && (Boolean)function0.invoke() == false, $composer, 6 | 0x70 & $dirty << 3, 0);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var2_2.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_3;
            Modifier modifier2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> ChristmasSnowKt.ChristmasHomeSnow$lambda$1(modifier2, function0, (int)var3_3, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=992662565, startOffset=2814, endOffset=3134)
    public static final void ChristmasSnowLayer(ChristmasSnowStyle style, Modifier modifier, boolean enabled, boolean animated, Composer $composer, int $changed, int n) {
        int $dirty;
        block17: {
            int n2;
            int n3;
            block16: {
                block15: {
                    Intrinsics.checkNotNullParameter((Object)((Object)style), (String)"style");
                    Intrinsics.checkNotNullParameter((Object)modifier, (String)"modifier");
                    $composer = $composer.startRestartGroup(992662565);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changed(((Enum)style).ordinal()) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= $composer.changed((Object)modifier) ? 32 : 16;
                    }
                    if (($changed & 0x180) == 0) {
                        $dirty |= $composer.changed(enabled) ? 256 : 128;
                    }
                    if ((n & 8) == 0) break block15;
                    n3 = $dirty;
                    n2 = 3072;
                    break block16;
                }
                if (($changed & 0xC00) != 0) break block17;
                n3 = $dirty;
                n2 = $composer.changed(animated) ? 2048 : 1024;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x493) != 1170, $dirty & 1)) {
            if ((n & 8) != 0) {
                animated = true;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)992662565, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.branding.ChristmasSnowLayer (ChristmasSnow.kt:77)");
            }
            if (!enabled) {
                ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
                if (scopeUpdateScope != null) {
                    scopeUpdateScope.updateScope((arg_0, arg_1) -> ChristmasSnowKt.ChristmasSnowLayer$lambda$0(style, modifier, enabled, animated, $changed, n, arg_0, arg_1));
                    return;
                }
                return;
            }
            SpacerKt.Spacer((Modifier)ChristmasSnowKt.christmasSnow(GraphicsLayerModifierKt.graphicsLayer-56HxDYs$default((Modifier)modifier, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (long)0L, null, (boolean)false, null, (long)0L, (long)0L, (int)0, (int)0, null, null, (int)1048575, null), style, animated, $composer, 0x70 & $dirty << 3 | 0x380 & $dirty >> 3), (Composer)$composer, (int)0);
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
            ChristmasSnowStyle christmasSnowStyle;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> ChristmasSnowKt.ChristmasSnowLayer$lambda$1(christmasSnowStyle, (Modifier)var1_1, (boolean)var2_2, (boolean)var3_3, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Composable
    @FunctionKeyMeta(key=-2063955515, startOffset=3156, endOffset=10441)
    private static final Modifier christmasSnow(Modifier $this$christmasSnow, ChristmasSnowStyle style, boolean animated, Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-2063955515, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.branding.christmasSnow (ChristmasSnow.kt:84)");
        }
        var6_7 = (CompositionLocal)LocalLifecycleOwnerKt.getLocalLifecycleOwner();
        var7_8 = $composer;
        var10_9 = var7_8.consume((CompositionLocal)this_$iv);
        lifecycleState$delegate = LifecycleExtKt.currentStateAsState((Lifecycle)((LifecycleOwner)var10_9).getLifecycle(), (Composer)$composer, (int)0);
        composer$iv = $composer$iv = $composer;
        $this$cache$iv$iv = $composer$iv;
        it$iv$iv = $this$cache$iv$iv.rememberedValue();
        if (it$iv$iv == Composer.Companion.getEmpty()) {
            value$iv$iv = EffectsKt.createCompositionCoroutineScope((CoroutineContext)((CoroutineContext)EmptyCoroutineContext.INSTANCE), (Composer)composer$iv);
            $this$cache$iv$iv.updateRememberedValue((Object)value$iv$iv);
            v0 = value$iv$iv;
        } else {
            v0 = it$iv$iv;
        }
        v1 = (CoroutineScope)v0;
        value$iv$iv = v1;
        value$iv$iv = v1;
        motionScale = (MotionDurationScale)v1.getCoroutineContext().get((CoroutineContext.Key)MotionDurationScale.Key);
        var9_17 = $composer;
        invalid$iv = ($changed & 112 ^ 48) > 32 && $composer.changed(((Enum)style).ordinal()) != false || ($changed & 48) == 32;
        it$iv = $this$cache$iv.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            value$iv = PrimitiveSnapshotStateKt.mutableFloatStateOf((float)7.5f);
            $this$cache$iv.updateRememberedValue((Object)value$iv);
            v2 = value$iv;
        } else {
            v2 = it$iv;
        }
        $composer$iv = (MutableFloatState)v2;
        seconds = $composer$iv;
        platform = Dimens_desktopKt.currentAdaptivePlatform($composer, 0);
        v3 = style == ChristmasSnowStyle.Profile ? 50000000L : (frameIntervalNanos = style == ChristmasSnowStyle.Home && platform == AdaptivePlatform.DESKTOP ? 50000000L : 33333333L);
        if (!animated || !ChristmasSnowKt.christmasSnow$lambda$0((State<? extends Lifecycle.State>)lifecycleState$delegate).isAtLeast(Lifecycle.State.STARTED)) ** GOTO lbl-1000
        v4 = motionScale;
        v5 = v4 != null ? v4.getScaleFactor() : 1.0f;
        if (v5 > 0.0f) {
            $composer.startReplaceGroup(-546177366);
            v6 = style;
            v7 = motionScale;
            v8 = frameIntervalNanos;
            it$iv = $composer;
            invalid$iv = $composer.changed(frameIntervalNanos) | $composer.changed((Object)motionScale) | $composer.changed((Object)seconds);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                it$iv = v8;
                invalid$iv = v7;
                var5_13 /* !! */  = v6;
                motionScale = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(frameIntervalNanos, motionScale, seconds, null){
                    private Ref.LongRef L$1$5f790d9c;
                    private Ref.LongRef L$2$5f790d9c;
                    private Ref.BooleanRef L$3$5f790d9c;
                    private long J$0;
                    private int label;
                    private /* synthetic */ Object L$0;
                    private /* synthetic */ long $frameIntervalNanos;
                    private /* synthetic */ MotionDurationScale $motionScale;
                    private /* synthetic */ MutableFloatState $seconds;
                    {
                        void var3_2;
                        void var1_1;
                        this.$frameIntervalNanos = var1_1;
                        this.$motionScale = var3_2;
                        this.$seconds = $seconds;
                        super(2, $completion);
                    }

                    /*
                     * Unable to fully structure code
                     */
                    public final Object invokeSuspend(Object $result) {
                        var2_2 = (CoroutineScope)this.L$0;
                        var8_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)$result);
                                sleepMillis = RangesKt.coerceAtLeast((long)(this.$frameIntervalNanos / 1000000L - 6L), (long)1L);
                                var6_6 = lastDraw = new Ref.LongRef();
                                this.L$0 = $this$LaunchedEffect;
                                this.L$1$5f790d9c = lastDraw;
                                this.L$2$5f790d9c = var6_6;
                                this.J$0 = sleepMillis;
                                this.label = 1;
                                v0 = MonotonicFrameClockKt.withFrameNanos((Function1)(Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, invokeSuspend$lambda$0(long ), (Ljava/lang/Long;)Ljava/lang/Long;)(), (Continuation)((Continuation)this));
                                if (v0 == var8_3) {
                                    return var8_3;
                                }
                                ** GOTO lbl23
                            }
                            case 1: {
                                sleepMillis = this.J$0;
                                var6_6 = this.L$2$5f790d9c;
                                lastDraw = this.L$1$5f790d9c;
                                ResultKt.throwOnFailure((Object)$result);
                                v0 = $result;
lbl23:
                                // 2 sources

                                var6_6.element = ((Number)v0).longValue();
                                nextDraw = new Ref.LongRef();
                                new Ref.LongRef().element = lastDraw.element + this.$frameIntervalNanos;
lbl26:
                                // 2 sources

                                while (CoroutineScopeKt.isActive((CoroutineScope)$this$LaunchedEffect)) {
                                    this.L$0 = $this$LaunchedEffect;
                                    this.L$1$5f790d9c = lastDraw;
                                    this.L$2$5f790d9c = nextDraw;
                                    this.L$3$5f790d9c = null;
                                    this.J$0 = sleepMillis;
                                    this.label = 2;
                                    if (DelayKt.delay((long)sleepMillis, (Continuation)((Continuation)this)) == var8_3) {
                                        return var8_3;
                                    }
                                    ** GOTO lbl42
                                }
                                break;
                            }
                            case 2: {
                                sleepMillis = this.J$0;
                                nextDraw = this.L$2$5f790d9c;
                                lastDraw = this.L$1$5f790d9c;
                                ResultKt.throwOnFailure((Object)$result);
lbl42:
                                // 2 sources

                                drew = new Ref.BooleanRef();
lbl43:
                                // 3 sources

                                while (!drew.element && CoroutineScopeKt.isActive((CoroutineScope)$this$LaunchedEffect)) {
                                    this.L$0 = $this$LaunchedEffect;
                                    this.L$1$5f790d9c = lastDraw;
                                    this.L$2$5f790d9c = nextDraw;
                                    this.L$3$5f790d9c = drew;
                                    this.J$0 = sleepMillis;
                                    this.label = 3;
                                    if (MonotonicFrameClockKt.withFrameNanos((Function1)(Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, invokeSuspend$lambda$1(kotlin.jvm.internal.Ref$LongRef kotlin.jvm.internal.Ref$LongRef long androidx.compose.ui.MotionDurationScale androidx.compose.runtime.MutableFloatState kotlin.jvm.internal.Ref$BooleanRef long ), (Ljava/lang/Long;)Lkotlin/Unit;)((Ref.LongRef)nextDraw, (Ref.LongRef)lastDraw, (long)this.$frameIntervalNanos, (MotionDurationScale)this.$motionScale, (MutableFloatState)this.$seconds, (Ref.BooleanRef)drew), (Continuation)((Continuation)this)) != var8_3) continue;
                                    return var8_3;
                                }
                                ** GOTO lbl26
                            }
                            case 3: {
                                sleepMillis = this.J$0;
                                drew = this.L$3$5f790d9c;
                                nextDraw = this.L$2$5f790d9c;
                                lastDraw = this.L$1$5f790d9c;
                                ResultKt.throwOnFailure((Object)var1_1);
                                ** GOTO lbl43
                            }
                        }
                        return Unit.INSTANCE;
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var1_1;
                        christmasSnow.1.1 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.L$0 = var1_1;
                        return (Continuation)var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }

                    private static final long invokeSuspend$lambda$0(long it) {
                        return it;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private static final Unit invokeSuspend$lambda$1(Ref.LongRef $nextDraw, Ref.LongRef $lastDraw, long $frameIntervalNanos, MotionDurationScale $motionScale, MutableFloatState $seconds, Ref.BooleanRef $drew, long now) {
                        if (now + 500000L >= $nextDraw.element) {
                            float scale;
                            void var2_3;
                            long elapsed = now - $lastDraw.element;
                            long periods = (now + 500000L - $nextDraw.element) / $frameIntervalNanos + 1L;
                            $nextDraw.element += periods * var2_3;
                            var1_2.element = now;
                            MotionDurationScale motionDurationScale = $motionScale;
                            float f = scale = motionDurationScale != null ? motionDurationScale.getScaleFactor() : 1.0f;
                            if (f > 0.0f) {
                                void var0_1;
                                MutableFloatState mutableFloatState = $seconds;
                                mutableFloatState.setFloatValue(mutableFloatState.getFloatValue() + RangesKt.coerceAtMost((float)((float)elapsed / 1.0E9f), (float)0.1f) / var0_1);
                            }
                            $drew.element = true;
                        }
                        return Unit.INSTANCE;
                    }
                };
                v6 = var5_13 /* !! */ ;
                v7 = invalid$iv;
                v8 = it$iv;
                value$iv = motionScale;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                v9 = value$iv;
            } else {
                v9 = it$iv;
            }
            value$iv = (Function2)v9;
            EffectsKt.LaunchedEffect((Object)v6, (Object)v7, (Object)v8, (Function2)value$iv, (Composer)$composer, (int)(14 & $changed >> 3));
            $composer.endReplaceGroup();
        } else lbl-1000:
        // 2 sources

        {
            $composer.startReplaceGroup(-544683011);
            $composer.endReplaceGroup();
        }
        v10 = $this$christmasSnow;
        invalid$iv = $composer;
        invalid$iv = (($changed & 112 ^ 48) > 32 && $composer.changed(((Enum)style).ordinal()) != false || ($changed & 48) == 32) | $composer.changed(((Enum)platform).ordinal()) | var3_5.changed((Object)seconds);
        it$iv /* !! */  = $this$cache$iv.rememberedValue();
        if (invalid$iv || it$iv /* !! */  == Composer.Companion.getEmpty()) {
            v10 = var5_13 /* !! */  = v10;
            value$iv = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, christmasSnow$lambda$3$0(com.darkdeveloper.kawaiianimes.ui.branding.ChristmasSnowStyle com.darkdeveloper.kawaiianimes.ui.theme.AdaptivePlatform androidx.compose.runtime.MutableFloatState androidx.compose.ui.draw.CacheDrawScope ), (Landroidx/compose/ui/draw/CacheDrawScope;)Landroidx/compose/ui/draw/DrawResult;)((ChristmasSnowStyle)var1_1, (AdaptivePlatform)platform, (MutableFloatState)seconds);
            var2_4.updateRememberedValue((Object)value$iv);
            v11 /* !! */  = value$iv;
        } else {
            v11 /* !! */  = var0 /* !! */ ;
        }
        var11_15 = (Function1)v11 /* !! */ ;
        var6_7 = DrawModifierKt.drawWithCache((Modifier)v10, (Function1)var11_15);
        return var6_7;
    }

    /*
     * WARNING - void declaration
     */
    private static final ImageBitmap snowflakeTexture-9LQNqLg(int side, float radius, long color, boolean outerBranches) {
        void var2_5;
        List list;
        Object[] objectArray;
        Path path;
        void var1_2;
        int n;
        int n2 = side;
        ImageBitmap image = ImageBitmapKt.ImageBitmap-x__-hDU$default((int)n2, (int)n2, (int)0, (boolean)false, null, (int)28, null);
        Object object = Paint_nonAndroidKt.Paint();
        Paint $this$snowflakeTexture_9LQNqLg_u24lambda_u240 = object;
        object.setColor-8_81llA(color);
        $this$snowflakeTexture_9LQNqLg_u24lambda_u240.setStyle-k9PVt8s(PaintingStyle.Companion.getStroke-TiuSbCo());
        $this$snowflakeTexture_9LQNqLg_u24lambda_u240.setStrokeWidth(0.14f);
        $this$snowflakeTexture_9LQNqLg_u24lambda_u240.setStrokeCap-BeK7IIE(StrokeCap.Companion.getRound-KaPHkGw());
        $this$snowflakeTexture_9LQNqLg_u24lambda_u240.setAntiAlias(true);
        Paint paint = object;
        object = CanvasKt.Canvas((ImageBitmap)image);
        Canvas $this$snowflakeTexture_9LQNqLg_u24lambda_u241 = object;
        object.translate((float)side / 2.0f, (float)n / 2.0f);
        void v1 = var1_2;
        $this$snowflakeTexture_9LQNqLg_u24lambda_u241.scale((float)v1, (float)v1);
        n = outerBranches ? 1 : 0;
        Path path2 = path = Path_nonAndroidKt.Path();
        if (n != 0) {
            Float[] floatArray = new Float[2];
            objectArray = floatArray;
            floatArray[0] = Float.valueOf(0.42f);
            objectArray[1] = Float.valueOf(0.69f);
            list = CollectionsKt.listOf((Object[])objectArray);
        } else {
            list = CollectionsKt.listOf((Object)Float.valueOf(0.55f));
        }
        objectArray = list;
        for (int i = 0; i < 6; ++i) {
            long l;
            long l2;
            int n3 = i;
            float f = (float)(Math.PI * (double)n3 / 3.0);
            float f2 = (float)Math.cos(f);
            f = (float)Math.sin(f);
            long l3 = Float.floatToRawIntBits(f2);
            long l4 = Float.floatToRawIntBits(f);
            long l5 = l2 = Offset.constructor-impl((long)(l3 << 32 | l4 & 0xFFFFFFFFL));
            long l6 = l2;
            int n4 = (int)l2;
            float f3 = -Float.intBitsToFloat(n4);
            l3 = l = l2;
            int n5 = (int)(l >> 32);
            float f4 = Float.intBitsToFloat(n5);
            l4 = Float.floatToRawIntBits(f3);
            long l7 = Float.floatToRawIntBits(f4);
            long l8 = Offset.constructor-impl((long)(l4 << 32 | l7 & 0xFFFFFFFFL));
            path2.moveTo(0.0f, 0.0f);
            l6 = l5 = l2;
            int n6 = (int)(l5 >> 32);
            int n7 = n6;
            l6 = l5 = l2;
            n7 = (int)l5;
            path2.lineTo(Float.intBitsToFloat(n6), Float.intBitsToFloat(n7));
            object = objectArray.iterator();
            while (object.hasNext()) {
                float f5 = ((Number)object.next()).floatValue();
                long l9 = Offset.times-tuRUvjQ((long)l2, (float)f5);
                l3 = Offset.times-tuRUvjQ((long)l2, (float)(f5 + 0.22f));
                l4 = Offset.times-tuRUvjQ((long)l8, (float)0.24f);
                long l10 = l7 = l3;
                int n8 = (int)(l7 >> 32);
                int n9 = n8;
                l10 = l7 = l4;
                int n10 = (int)(l7 >> 32);
                n9 = n10;
                l10 = l7 = l3;
                int n11 = (int)l7;
                n9 = n11;
                l10 = l7 = l4;
                n9 = (int)l7;
                path2.moveTo(Float.intBitsToFloat(n8) + Float.intBitsToFloat(n10), Float.intBitsToFloat(n11) + Float.intBitsToFloat(n9));
                l10 = l7 = l9;
                int n12 = (int)(l7 >> 32);
                n9 = n12;
                l10 = l7 = l9;
                n9 = (int)l7;
                path2.lineTo(Float.intBitsToFloat(n12), Float.intBitsToFloat(n9));
                l10 = l7 = l3;
                int n13 = (int)(l7 >> 32);
                n9 = n13;
                l10 = l7 = l4;
                int n14 = (int)(l7 >> 32);
                n9 = n14;
                l10 = l7 = l3;
                int n15 = (int)l7;
                n9 = n15;
                l10 = l7 = l4;
                n9 = (int)l7;
                path2.lineTo(Float.intBitsToFloat(n13) - Float.intBitsToFloat(n14), Float.intBitsToFloat(n15) - Float.intBitsToFloat(n9));
            }
        }
        $this$snowflakeTexture_9LQNqLg_u24lambda_u241.drawPath(path, (Paint)var2_5);
        return image;
    }

    /*
     * WARNING - void declaration
     */
    private static final Path snowflakePath(boolean outerBranches2) {
        List list;
        Path path;
        Path $this$snowflakePath_u24lambda_u240 = path = Path_nonAndroidKt.Path();
        if (outerBranches2) {
            Object[] objectArray = new Float[2];
            Object[] outerBranches2 = objectArray;
            objectArray[0] = Float.valueOf(0.42f);
            outerBranches2[1] = Float.valueOf(0.69f);
            list = CollectionsKt.listOf((Object[])outerBranches2);
        } else {
            list = CollectionsKt.listOf((Object)Float.valueOf(0.55f));
        }
        List joints = list;
        for (int i = 0; i < 6; ++i) {
            void val1$iv$iv;
            float y$iv;
            long l;
            long axis;
            void val1$iv$iv22;
            float y$iv2;
            int arm = i;
            float angle = (float)(Math.PI * (double)arm / 3.0);
            float f = (float)Math.cos(angle);
            float val2$iv$iv322 = y$iv2 = (float)Math.sin(angle);
            long v1$iv$iv = Float.floatToRawIntBits((float)val1$iv$iv22);
            long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv322);
            long l2 = axis = Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL));
            long l3 = axis;
            int val2$iv$iv322 = (int)axis;
            float val2$iv$iv322 = -Float.intBitsToFloat(val2$iv$iv322);
            v1$iv$iv = l = axis;
            int val1$iv$iv22 = (int)(l >> 32);
            float val2$iv$iv = y$iv = Float.intBitsToFloat(val1$iv$iv22);
            long v1$iv$iv2 = Float.floatToRawIntBits((float)val1$iv$iv);
            long v2$iv$iv2 = Float.floatToRawIntBits(val2$iv$iv);
            long perpendicular = Offset.constructor-impl((long)(v1$iv$iv2 << 32 | v2$iv$iv2 & 0xFFFFFFFFL));
            $this$snowflakePath_u24lambda_u240.moveTo(0.0f, 0.0f);
            l3 = l2 = axis;
            int n = (int)(l2 >> 32);
            int n2 = n;
            l3 = l2 = axis;
            n2 = (int)l2;
            $this$snowflakePath_u24lambda_u240.lineTo(Float.intBitsToFloat(n), Float.intBitsToFloat(n2));
            Iterator iterator = joints.iterator();
            while (iterator.hasNext()) {
                long l4;
                float joint = ((Number)iterator.next()).floatValue();
                long anchor = Offset.times-tuRUvjQ((long)axis, (float)joint);
                long branchTip = Offset.times-tuRUvjQ((long)axis, (float)(joint + 0.22f));
                long spread = Offset.times-tuRUvjQ((long)perpendicular, (float)0.24f);
                long l5 = l4 = branchTip;
                int n3 = (int)(l4 >> 32);
                int n4 = n3;
                l5 = l4 = spread;
                int n5 = (int)(l4 >> 32);
                n4 = n5;
                l5 = l4 = branchTip;
                int n6 = (int)l4;
                n4 = n6;
                l5 = l4 = spread;
                n4 = (int)l4;
                $this$snowflakePath_u24lambda_u240.moveTo(Float.intBitsToFloat(n3) + Float.intBitsToFloat(n5), Float.intBitsToFloat(n6) + Float.intBitsToFloat(n4));
                l5 = l4 = anchor;
                int n7 = (int)(l4 >> 32);
                n4 = n7;
                l5 = l4 = anchor;
                n4 = (int)l4;
                $this$snowflakePath_u24lambda_u240.lineTo(Float.intBitsToFloat(n7), Float.intBitsToFloat(n4));
                l5 = l4 = branchTip;
                int n8 = (int)(l4 >> 32);
                n4 = n8;
                l5 = l4 = spread;
                int n9 = (int)(l4 >> 32);
                n4 = n9;
                l5 = l4 = branchTip;
                int n10 = (int)l4;
                n4 = n10;
                l5 = l4 = spread;
                n4 = (int)l4;
                $this$snowflakePath_u24lambda_u240.lineTo(Float.intBitsToFloat(n8) - Float.intBitsToFloat(n9), Float.intBitsToFloat(n10) - Float.intBitsToFloat(n4));
            }
        }
        return path;
    }

    /*
     * WARNING - void declaration
     */
    private static final void christmasSnow$lambda$3$0$drawSnow(DrawScope $this$christmasSnow_u24lambda_u243_u240_u24drawSnow, MutableFloatState seconds, List<SnowParticle> particles, float heightWithMargins, float margin, boolean splash2, long color, ImageBitmap doubleBranch, ImageBitmap singleBranch, float crystalRadius, long textureOrigin) {
        long l;
        DrawScope $this$clipRect_u2drOu3jXo_u24default$iv = $this$christmasSnow_u24lambda_u243_u240_u24drawSnow;
        long l2 = l = $this$clipRect_u2drOu3jXo_u24default$iv.getSize-NH-jbRc();
        int n = (int)(l >> 32);
        float right$iv = Float.intBitsToFloat(n);
        l2 = l = $this$clipRect_u2drOu3jXo_u24default$iv.getSize-NH-jbRc();
        n = (int)l;
        float bottom$iv = Float.intBitsToFloat(n);
        int clipOp$iv2 = ClipOp.Companion.getIntersect-rtfAjoo();
        DrawScope $this$withTransform$iv$iv = $this$clipRect_u2drOu3jXo_u24default$iv;
        DrawContext $this$withTransform_u24lambda_u240$iv$iv = $this$withTransform$iv$iv.getDrawContext();
        long previousSize$iv$iv = $this$withTransform_u24lambda_u240$iv$iv.getSize-NH-jbRc();
        $this$withTransform_u24lambda_u240$iv$iv.getCanvas().save();
        try {
            Iterator iterator;
            $this$clipRect_u2drOu3jXo_u24default$iv = $this$withTransform_u24lambda_u240$iv$iv.getTransform();
            $this$clipRect_u2drOu3jXo_u24default$iv.clipRect-N_I0leg(0.0f, 0.0f, right$iv, bottom$iv, clipOp$iv2);
            DrawScope $this$christmasSnow_u24lambda_u243_u240_u24drawSnow_u242 = $this$withTransform$iv$iv;
            float time = seconds.getFloatValue();
            iterator = iterator.iterator();
            while (iterator.hasNext()) {
                float opacity;
                void val1$iv$iv;
                void x$iv;
                long l3;
                SnowParticle particle = (SnowParticle)iterator.next();
                long l4 = l3 = $this$christmasSnow_u24lambda_u243_u240_u24drawSnow_u242.getSize-NH-jbRc();
                clipOp$iv2 = (int)(l3 >> 32);
                float x = particle.getX() * Float.intBitsToFloat(clipOp$iv2) + (float)Math.sin(time * 0.8f + particle.getPhase()) * particle.getDrift();
                float y = (particle.getY() * heightWithMargins + time * particle.getSpeed()) % heightWithMargins - margin;
                float f = x;
                float y$iv = y;
                void clipOp$iv2 = x$iv;
                float val2$iv$iv2 = y$iv;
                long v1$iv$iv = Float.floatToRawIntBits((float)val1$iv$iv);
                long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv2);
                long center = Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL));
                if (splash2) {
                    long l5;
                    long l6;
                    long l7 = l6 = $this$christmasSnow_u24lambda_u243_u240_u24drawSnow_u242.getSize-NH-jbRc();
                    int val2$iv$iv2 = (int)(l6 >> 32);
                    float centerX = RangesKt.coerceIn((float)(1.0f - Math.abs(x / Float.intBitsToFloat(val2$iv$iv2) - 0.5f) / 0.3f), (float)0.0f, (float)1.0f);
                    long l8 = l5 = $this$christmasSnow_u24lambda_u243_u240_u24drawSnow_u242.getSize-NH-jbRc();
                    int n2 = (int)l5;
                    float centerY = RangesKt.coerceIn((float)(1.0f - Math.abs(y / Float.intBitsToFloat(n2) - 0.38f) / 0.29f), (float)0.0f, (float)1.0f);
                    v0 = particle.getAlpha() * (1.0f - 0.75f * centerX * centerY);
                } else {
                    v0 = opacity = particle.getAlpha();
                }
                if (particle.getShape() == FlakeShape.Grain) {
                    DrawScope.drawCircle-VaOC9Bg$default((DrawScope)$this$christmasSnow_u24lambda_u243_u240_u24drawSnow_u242, (long)color, (float)particle.getRadius(), (long)center, (float)opacity, null, null, (int)0, (int)112, null);
                    continue;
                }
                ImageBitmap texture = particle.getShape() == FlakeShape.DoubleBranch ? doubleBranch : singleBranch;
                float crystalScale = particle.getRadius() / crystalRadius;
                DrawScope $this$withTransform$iv = $this$christmasSnow_u24lambda_u243_u240_u24drawSnow_u242;
                DrawContext $this$withTransform_u24lambda_u240$iv = $this$withTransform$iv.getDrawContext();
                long previousSize$iv = $this$withTransform_u24lambda_u240$iv.getSize-NH-jbRc();
                $this$withTransform_u24lambda_u240$iv.getCanvas().save();
                try {
                    DrawTransform $this$christmasSnow_u24lambda_u243_u240_u24drawSnow_u242_u240 = $this$withTransform_u24lambda_u240$iv.getTransform();
                    $this$christmasSnow_u24lambda_u243_u240_u24drawSnow_u242_u240.translate(x, y);
                    $this$christmasSnow_u24lambda_u243_u240_u24drawSnow_u242_u240.rotate-Uv8p0NA(particle.getPhase() * 57.29578f + time * particle.getSpin(), Offset.Companion.getZero-F1C5BW0());
                    float f2 = crystalScale;
                    $this$christmasSnow_u24lambda_u243_u240_u24drawSnow_u242_u240.scale-0AR0LA0(f2, f2, Offset.Companion.getZero-F1C5BW0());
                    DrawScope drawScope = $this$withTransform$iv;
                    DrawScope.drawImage-gbVJVH8$default((DrawScope)drawScope, (ImageBitmap)texture, (long)textureOrigin, (float)opacity, null, null, (int)0, (int)56, null);
                }
                finally {
                    $this$withTransform_u24lambda_u240$iv.getCanvas().restore();
                    $this$withTransform_u24lambda_u240$iv.setSize-uvyYCjk(previousSize$iv);
                }
            }
            return;
        }
        finally {
            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
            $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
        }
    }

    private static final Lifecycle.State christmasSnow$lambda$0(State<? extends Lifecycle.State> $lifecycleState$delegate) {
        State<? extends Lifecycle.State> state2 = $lifecycleState$delegate;
        return (Lifecycle.State)state2.getValue();
    }

    private static final boolean ChristmasHomeSnow$lambda$0$0() {
        return false;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ChristmasHomeSnow$lambda$1(Modifier $modifier, Function0 $isAnimationPaused, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        ChristmasSnowKt.ChristmasHomeSnow($modifier, (Function0<Boolean>)var1_1, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)), (int)var3_3);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ChristmasSnowLayer$lambda$0(ChristmasSnowStyle $style, Modifier $modifier, boolean $enabled, boolean $animated, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        ChristmasSnowKt.ChristmasSnowLayer($style, (Modifier)var1_1, (boolean)var2_2, (boolean)var3_3, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ChristmasSnowLayer$lambda$1(ChristmasSnowStyle $style, Modifier $modifier, boolean $enabled, boolean $animated, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        ChristmasSnowKt.ChristmasSnowLayer($style, (Modifier)var1_1, (boolean)var2_2, (boolean)var3_3, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit christmasSnow$lambda$3$0$3(Path $profilePhoto, MutableFloatState $seconds, List $particles, float $heightWithMargins, float $margin, boolean $splash, long $color, ImageBitmap $doubleBranch, ImageBitmap $singleBranch, float $crystalRadius, long $textureOrigin, ContentDrawScope $this$onDrawWithContent) {
        Intrinsics.checkNotNullParameter((Object)$this$onDrawWithContent, (String)"$this$onDrawWithContent");
        $this$onDrawWithContent.drawContent();
        if ($profilePhoto != null) {
            void $this$clipPath_u2dKD09W0M$iv;
            $this$onDrawWithContent = (DrawScope)$this$onDrawWithContent;
            int clipOp$iv = ClipOp.Companion.getDifference-rtfAjoo();
            void $this$withTransform$iv$iv = $this$clipPath_u2dKD09W0M$iv;
            DrawContext $this$withTransform_u24lambda_u240$iv$iv = $this$withTransform$iv$iv.getDrawContext();
            long previousSize$iv$iv = $this$withTransform_u24lambda_u240$iv$iv.getSize-NH-jbRc();
            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().save();
            try {
                Path path;
                DrawTransform drawTransform = $this$withTransform_u24lambda_u240$iv$iv.getTransform();
                drawTransform.clipPath-mtrdD-E(path, clipOp$iv);
                path = $this$withTransform$iv$iv;
                ChristmasSnowKt.christmasSnow$lambda$3$0$drawSnow((DrawScope)path, $seconds, $particles, $heightWithMargins, $margin, $splash, $color, $doubleBranch, $singleBranch, $crystalRadius, $textureOrigin);
            }
            finally {
                $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
                $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
            }
        } else {
            void var3_3;
            void var2_2;
            void var1_1;
            void var13_11;
            ChristmasSnowKt.christmasSnow$lambda$3$0$drawSnow((DrawScope)var13_11, (MutableFloatState)var1_1, (List<SnowParticle>)var2_2, (float)var3_3, $margin, $splash, $color, $doubleBranch, $singleBranch, $crystalRadius, $textureOrigin);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final DrawResult christmasSnow$lambda$3$0(ChristmasSnowStyle $style, AdaptivePlatform $platform, MutableFloatState $seconds, CacheDrawScope $this$drawWithCache) {
        void var1_4;
        void var2_5;
        void var3_6;
        Path path;
        void val1$iv$iv;
        void x$iv;
        long l;
        float radius;
        long l2;
        Intrinsics.checkNotNullParameter((Object)$this$drawWithCache, (String)"$this$drawWithCache");
        boolean splash2 = $style == ChristmasSnowStyle.Splash;
        int profile2 = $style == ChristmasSnowStyle.Profile ? 1 : 0;
        long l3 = l2 = $this$drawWithCache.getSize-NH-jbRc();
        int n = (int)(l2 >> 32);
        int n2 = n;
        l3 = l2 = $this$drawWithCache.getSize-NH-jbRc();
        n2 = (int)l2;
        float areaDp22 = Float.intBitsToFloat(n) / $this$drawWithCache.getDensity() * (Float.intBitsToFloat(n2) / $this$drawWithCache.getDensity());
        int count = profile2 != 0 ? RangesKt.coerceIn((int)((int)(areaDp22 / 1800.0f)), (int)12, (int)24) : (splash2 ? RangesKt.coerceIn((int)((int)(areaDp22 / 3800.0f)), (int)54, (int)132) : ($platform == AdaptivePlatform.TELEVISION ? RangesKt.coerceIn((int)((int)(areaDp22 / 9000.0f)), (int)36, (int)60) : RangesKt.coerceIn((int)((int)(areaDp22 / 5500.0f)), (int)48, (int)88)));
        float particleScale = profile2 != 0 ? 0.4f : 1.0f;
        float travelScale = profile2 != 0 ? 0.6f : 1.0f;
        Random random = RandomKt.Random((int)24);
        ArrayList<SnowParticle> areaDp22 = new ArrayList<SnowParticle>(count);
        for (n2 = 0; n2 < count; ++n2) {
            void index;
            int n3;
            int n4 = n3 = n2;
            ArrayList<SnowParticle> arrayList = areaDp22;
            float depth = random.nextFloat();
            float x = random.nextFloat();
            boolean nearEdge = !splash2 && index % 5 == false;
            float edgeX22 = 0.009f + x * 0.014f;
            FlakeShape shape = index % 6 == false ? FlakeShape.DoubleBranch : (index % 3 != 2 ? FlakeShape.SingleBranch : FlakeShape.Grain);
            radius = switch (WhenMappings.$EnumSwitchMapping$0[shape.ordinal()]) {
                case 1 -> {
                    if (splash2) {
                        yield 6.6f + depth * 2.5f;
                    }
                    yield 5.3f + depth * 2.1f;
                }
                case 2 -> 3.5f + depth * 2.0f;
                case 3 -> 0.75f + depth * 1.35f;
                default -> throw new NoWhenBranchMatchedException();
            };
            float f = $this$drawWithCache.toPx-0680j_4(Dp.constructor-impl((float)(radius + 0.0f))) * particleScale;
            radius = splash2 ? 17.0f + depth * 32.0f : 10.0f + depth * 19.0f;
            float f2 = $this$drawWithCache.toPx-0680j_4(Dp.constructor-impl((float)(radius + 0.0f))) * travelScale;
            radius = nearEdge ? 2.5f : 3.0f + depth * 10.0f;
            arrayList.add(new SnowParticle(!nearEdge ? x : (index % 2 == false ? edgeX22 : 1.0f - edgeX22), random.nextFloat(), f, f2, $this$drawWithCache.toPx-0680j_4(Dp.constructor-impl((float)(radius + 0.0f))) * travelScale, splash2 ? 0.28f + depth * 0.51f : (shape == FlakeShape.Grain ? 0.18f + depth * 0.26f : 0.36f + depth * 0.32f), random.nextFloat() * ((float)Math.PI * 2), (depth - 0.5f) * 16.0f, shape));
        }
        List particles = areaDp22;
        float margin = $this$drawWithCache.toPx-0680j_4(Dp.constructor-impl((float)10.0f)) * particleScale;
        long depth = l = $this$drawWithCache.getSize-NH-jbRc();
        int edgeX22 = (int)l;
        float heightWithMargins = Float.intBitsToFloat(edgeX22) + margin * 2.0f;
        long color = ColorKt.Color((long)0xFFF0F7FFL);
        float crystalRadius = $this$drawWithCache.toPx-0680j_4(Dp.constructor-impl((float)10.0f)) * particleScale;
        int textureSize = RangesKt.coerceAtLeast((int)((int)Math.ceil(crystalRadius * 2.3f)), (int)1);
        float edgeX22 = (float)(-textureSize) / 2.0f;
        float y$iv = (float)(-textureSize) / 2.0f;
        radius = x$iv;
        float val2$iv$iv22 = y$iv;
        long v1$iv$iv = Float.floatToRawIntBits((float)val1$iv$iv);
        long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv22);
        long textureOrigin = Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL));
        ImageBitmap singleBranch = ChristmasSnowKt.snowflakeTexture-9LQNqLg(textureSize, crystalRadius, color, false);
        ImageBitmap doubleBranch = ChristmasSnowKt.snowflakeTexture-9LQNqLg(textureSize, crystalRadius, color, true);
        if (profile2 != 0) {
            void var0_2;
            void x$iv2;
            long l4;
            long l5;
            Path val2$iv$iv22 = val1$iv$iv = Path_nonAndroidKt.Path();
            long l6 = l5 = $this$drawWithCache.getSize-NH-jbRc();
            profile2 = (int)(l5 >> 32);
            val2$iv$iv22 = Float.intBitsToFloat(profile2) / 2.0f;
            long l7 = l4 = $this$drawWithCache.getSize-NH-jbRc();
            profile2 = (int)l4;
            float y$iv2 = Float.intBitsToFloat(profile2) / 2.0f;
            void profile2 = x$iv2;
            val2$iv$iv22 = y$iv2;
            long v1$iv$iv2 = Float.floatToRawIntBits((float)var0_2);
            long v2$iv$iv2 = Float.floatToRawIntBits(val2$iv$iv22);
            Path.addOval$default((Path)val1$iv$iv, (Rect)RectKt.Rect-3MmeM6k((long)Offset.constructor-impl((long)(v1$iv$iv2 << 32 | v2$iv$iv2 & 0xFFFFFFFFL)), (float)(Size.getMinDimension-impl((long)$this$drawWithCache.getSize-NH-jbRc()) * 0.275f)), null, (int)2, null);
            path = val1$iv$iv;
        } else {
            path = null;
        }
        Path profilePhoto = path;
        return var3_6.onDrawWithContent(arg_0 -> ChristmasSnowKt.christmasSnow$lambda$3$0$3(profilePhoto, (MutableFloatState)var2_5, particles, heightWithMargins, margin, splash2, color, doubleBranch, singleBranch, (float)var1_4, textureOrigin, arg_0));
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[FlakeShape.values().length];
            try {
                nArray[FlakeShape.DoubleBranch.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[FlakeShape.SingleBranch.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[FlakeShape.Grain.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

