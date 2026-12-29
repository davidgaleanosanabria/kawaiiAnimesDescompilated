package com.darkdeveloper.kawaiianimes.ui.branding;

import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.EffectsKt;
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
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.CanvasKt;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.ImageBitmapKt;
import androidx.compose.ui.graphics.LayerOutsets;
import androidx.compose.ui.graphics.Paint;
import androidx.compose.ui.graphics.Paint_nonAndroidKt;
import androidx.compose.ui.graphics.PaintingStyle;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.Path_nonAndroidKt;
import androidx.compose.ui.graphics.RenderEffect;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.colorspace.ColorSpace;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.DrawTransform;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LifecycleExtKt;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import com.darkdeveloper.kawaiianimes.ui.theme.AdaptivePlatform;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens_desktopKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.random.RandomKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChristmasSnow.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/branding/ChristmasSnowKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\\\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u001a9\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0007b\u0002\b\rb\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010¢\u0006\u0002\u0010\f\u001aA\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\u000bH\u0001b\u0002\b\rb\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010¢\u0006\u0002\u0010\u0016\u001a%\u0010\u0017\u001a\u00020\b*\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u000bH\u0003b\u0002\b\r¢\u0006\u0002\u0010\u0018\u001a/\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u000bH\u0002¢\u0006\u0004\b!\u0010\"\u001a\u0010\u0010#\u001a\u00020$2\u0006\u0010 \u001a\u00020\u000bH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000¨\u0006%²\u0006\n\u0010&\u001a\u00020'X\u008a\u0084\u0002"}, d2 = {"STATIC_SNOW_SECONDS", "", "FRAME_WAKE_MARGIN_MS", "", "FRAME_TOLERANCE_NANOS", "ChristmasHomeSnow", "", "modifier", "Landroidx/compose/ui/Modifier;", "isAnimationPaused", "Lkotlin/Function0;", "", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "ChristmasSnowLayer", "style", "Lcom/darkdeveloper/kawaiianimes/ui/branding/ChristmasSnowStyle;", "enabled", "animated", "(Lcom/darkdeveloper/kawaiianimes/ui/branding/ChristmasSnowStyle;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/runtime/Composer;II)V", "christmasSnow", "(Landroidx/compose/ui/Modifier;Lcom/darkdeveloper/kawaiianimes/ui/branding/ChristmasSnowStyle;ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;", "snowflakeTexture", "Landroidx/compose/ui/graphics/ImageBitmap;", "side", "", "radius", "color", "Landroidx/compose/ui/graphics/Color;", "outerBranches", "snowflakeTexture-9LQNqLg", "(IFJZ)Landroidx/compose/ui/graphics/ImageBitmap;", "snowflakePath", "Landroidx/compose/ui/graphics/Path;", "KawaiiAnimesKMP:composeApp", "lifecycleState", "Landroidx/lifecycle/Lifecycle$State;"})
@SourceDebugExtension({"SMAP\nChristmasSnow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChristmasSnow.kt\ncom/darkdeveloper/kawaiianimes/ui/branding/ChristmasSnowKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 9 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 10 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 11 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 13 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 14 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,287:1\n1047#2,6:288\n1047#2,3:303\n1050#2,3:307\n1047#2,6:310\n1047#2,6:316\n1047#2,6:322\n75#3:294\n75#3:295\n869#4:296\n866#4,6:297\n867#5:306\n30#6:328\n30#6:337\n30#6:386\n30#6:443\n30#6:453\n53#7,3:329\n70#7:333\n60#7:336\n53#7,3:338\n60#7:342\n70#7:345\n60#7:347\n70#7:350\n60#7:352\n70#7:355\n60#7:357\n70#7:360\n60#7:366\n70#7:370\n60#7:384\n53#7,3:387\n60#7:391\n70#7:394\n60#7:431\n70#7:434\n70#7:440\n53#7,3:444\n60#7:449\n70#7:452\n53#7,3:454\n69#8:332\n65#8:335\n65#8:341\n69#8:344\n65#8:346\n69#8:349\n65#8:351\n69#8:354\n65#8:356\n69#8:359\n23#9:334\n23#9:343\n23#9:348\n23#9:353\n23#9:358\n23#9:367\n23#9:385\n23#9:392\n23#9:395\n23#9:432\n23#9:441\n23#9:450\n212#10,4:361\n216#10:368\n217#10,3:371\n260#10,9:374\n260#10,14:396\n270#10,4:410\n235#10:415\n260#10,14:416\n57#11:365\n61#11:369\n57#11:383\n57#11:390\n61#11:393\n57#11:430\n61#11:433\n61#11:439\n57#11:448\n61#11:451\n85#12:414\n154#13:435\n154#13:436\n154#13:437\n142#13:438\n142#13:442\n1#14:447\n*S KotlinDebug\n*F\n+ 1 ChristmasSnow.kt\ncom/darkdeveloper/kawaiianimes/ui/branding/ChristmasSnowKt\n*L\n62#1:288,6\n87#1:303,3\n87#1:307,3\n88#1:310,6\n97#1:316,6\n127#1:322,6\n63#1:294\n86#1:295\n87#1:296\n87#1:297,6\n87#1:306\n273#1:328\n274#1:337\n195#1:386\n181#1:443\n186#1:453\n273#1:329,3\n274#1:333\n274#1:336\n274#1:338,3\n276#1:342\n276#1:345\n281#1:347\n281#1:350\n282#1:352\n282#1:355\n283#1:357\n283#1:360\n189#1:366\n189#1:370\n192#1:384\n195#1:387,3\n198#1:391\n199#1:394\n130#1:431\n130#1:434\n177#1:440\n181#1:444,3\n186#1:449\n186#1:452\n186#1:454,3\n274#1:332\n274#1:335\n276#1:341\n276#1:344\n281#1:346\n281#1:349\n282#1:351\n282#1:354\n283#1:356\n283#1:359\n274#1:334\n276#1:343\n281#1:348\n282#1:353\n283#1:358\n189#1:367\n192#1:385\n198#1:392\n199#1:395\n130#1:432\n177#1:441\n186#1:450\n189#1:361,4\n189#1:368\n189#1:371,3\n189#1:374,9\n210#1:396,14\n189#1:410,4\n223#1:415\n223#1:416,14\n189#1:365\n189#1:369\n192#1:383\n198#1:390\n199#1:393\n130#1:430\n130#1:433\n177#1:439\n186#1:448\n186#1:451\n86#1:414\n163#1:435\n164#1:436\n165#1:437\n176#1:438\n179#1:442\n*E\n"})
public final class ChristmasSnowKt {
    private static final float STATIC_SNOW_SECONDS = 7.5f;
    private static final long FRAME_WAKE_MARGIN_MS = 6;
    private static final long FRAME_TOLERANCE_NANOS = 500000;

    /* JADX INFO: compiled from: ChristmasSnow.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/branding/ChristmasSnowKt$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FlakeShape.values().length];
            try {
                iArr[FlakeShape.DoubleBranch.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FlakeShape.SingleBranch.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FlakeShape.Grain.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final Unit ChristmasHomeSnow$lambda$1(Modifier $modifier, Function0 $isAnimationPaused, int $$changed, int $$default, Composer $composer, int $force) {
        ChristmasHomeSnow($modifier, $isAnimationPaused, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit ChristmasSnowLayer$lambda$0(ChristmasSnowStyle $style, Modifier $modifier, boolean $enabled, boolean $animated, int $$changed, int $$default, Composer $composer, int $force) {
        ChristmasSnowLayer($style, $modifier, $enabled, $animated, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit ChristmasSnowLayer$lambda$1(ChristmasSnowStyle $style, Modifier $modifier, boolean $enabled, boolean $animated, int $$changed, int $$default, Composer $composer, int $force) {
        ChristmasSnowLayer($style, $modifier, $enabled, $animated, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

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
    /* JADX WARN: Code duplicated, block: B:35:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:46:0x010e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0127  */
    /* JADX WARN: Code duplicated, block: B:53:0x0137  */
    /* JADX WARN: Code duplicated, block: B:56:0x0148 A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -2040468807, startOffset = 2437, endOffset = 2791)
    @Composable
    public static final void ChristmasHomeSnow(Modifier modifier, Function0<Boolean> function0, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        ChristmasEffects effects;
        boolean z2;
        Object objRememberedValue;
        Object obj;
        Composer $composer2 = $composer.startRestartGroup(-2040468807);
        int $dirty = $changed;
        if ((i & 1) == 0) {
            if (($changed & 6) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 4 : 2;
            }
            if ((i & 2) != 0) {
                if (($changed & 48) == 0) {
                    i4 = $dirty;
                    if ($composer2.changedInstance(function0)) {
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
                        objRememberedValue = $composer2.rememberedValue();
                        if (objRememberedValue == Composer.Companion.getEmpty()) {
                            Object value$iv = ChristmasSnowKt::ChristmasHomeSnow$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv);
                            obj = value$iv;
                        } else {
                            obj = objRememberedValue;
                        }
                        function0 = (Function0) obj;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2040468807, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.branding.ChristmasHomeSnow (ChristmasSnow.kt:61)");
                    }
                    CompositionLocal this_$iv = ChristmasEffectsKt.getLocalChristmasEffects();
                    effects = (ChristmasEffects) $composer2.consume(this_$iv);
                    ChristmasSnowStyle christmasSnowStyle = ChristmasSnowStyle.Home;
                    Modifier modifier2 = modifier;
                    boolean decorations = effects.getDecorations();
                    if (effects.getAnimatedSnow() || ((Boolean) function0.invoke()).booleanValue()) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    ChristmasSnowLayer(christmasSnowStyle, modifier2, decorations, z2, $composer2, 6 | (112 & ($dirty << 3)), 0);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier3 = modifier;
                    Function0<Boolean> function1 = function0;
                    scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                        return ChristmasHomeSnow$lambda$1(r1, r2, r3, r4, v4, v5);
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
                    objRememberedValue = $composer2.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        Object value$iv2 = ChristmasSnowKt::ChristmasHomeSnow$lambda$0$0;
                        $composer2.updateRememberedValue(value$iv2);
                        obj = value$iv2;
                    } else {
                        obj = objRememberedValue;
                    }
                    function0 = (Function0) obj;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-2040468807, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.branding.ChristmasHomeSnow (ChristmasSnow.kt:61)");
                }
                CompositionLocal this_$iv2 = ChristmasEffectsKt.getLocalChristmasEffects();
                effects = (ChristmasEffects) $composer2.consume(this_$iv2);
                ChristmasSnowStyle christmasSnowStyle2 = ChristmasSnowStyle.Home;
                Modifier modifier4 = modifier;
                boolean decorations2 = effects.getDecorations();
                if (effects.getAnimatedSnow()) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                ChristmasSnowLayer(christmasSnowStyle2, modifier4, decorations2, z2, $composer2, 6 | (112 & ($dirty << 3)), 0);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier5 = modifier;
                Function0<Boolean> function2 = function0;
                scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                    return ChristmasHomeSnow$lambda$1(r1, r2, r3, r4, v4, v5);
                });
            }
        }
        i2 = $dirty;
        i3 = 6;
        $dirty = i2 | i3;
        if ((i & 2) != 0) {
            if (($changed & 48) == 0) {
                i4 = $dirty;
                if ($composer2.changedInstance(function0)) {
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
                    objRememberedValue = $composer2.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        Object value$iv3 = ChristmasSnowKt::ChristmasHomeSnow$lambda$0$0;
                        $composer2.updateRememberedValue(value$iv3);
                        obj = value$iv3;
                    } else {
                        obj = objRememberedValue;
                    }
                    function0 = (Function0) obj;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-2040468807, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.branding.ChristmasHomeSnow (ChristmasSnow.kt:61)");
                }
                CompositionLocal this_$iv3 = ChristmasEffectsKt.getLocalChristmasEffects();
                effects = (ChristmasEffects) $composer2.consume(this_$iv3);
                ChristmasSnowStyle christmasSnowStyle3 = ChristmasSnowStyle.Home;
                Modifier modifier6 = modifier;
                boolean decorations3 = effects.getDecorations();
                if (effects.getAnimatedSnow()) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                ChristmasSnowLayer(christmasSnowStyle3, modifier6, decorations3, z2, $composer2, 6 | (112 & ($dirty << 3)), 0);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier7 = modifier;
                Function0<Boolean> function3 = function0;
                scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                    return ChristmasHomeSnow$lambda$1(r1, r2, r3, r4, v4, v5);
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
                objRememberedValue = $composer2.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    Object value$iv4 = ChristmasSnowKt::ChristmasHomeSnow$lambda$0$0;
                    $composer2.updateRememberedValue(value$iv4);
                    obj = value$iv4;
                } else {
                    obj = objRememberedValue;
                }
                function0 = (Function0) obj;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2040468807, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.branding.ChristmasHomeSnow (ChristmasSnow.kt:61)");
            }
            CompositionLocal this_$iv4 = ChristmasEffectsKt.getLocalChristmasEffects();
            effects = (ChristmasEffects) $composer2.consume(this_$iv4);
            ChristmasSnowStyle christmasSnowStyle4 = ChristmasSnowStyle.Home;
            Modifier modifier8 = modifier;
            boolean decorations4 = effects.getDecorations();
            if (effects.getAnimatedSnow()) {
                z2 = false;
            } else {
                z2 = false;
            }
            ChristmasSnowLayer(christmasSnowStyle4, modifier8, decorations4, z2, $composer2, 6 | (112 & ($dirty << 3)), 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier9 = modifier;
            Function0<Boolean> function4 = function0;
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return ChristmasHomeSnow$lambda$1(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    private static final boolean ChristmasHomeSnow$lambda$0$0() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:52:0x010d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x010e  */
    /* JADX WARN: Code duplicated, block: B:56:0x014f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0161  */
    /* JADX WARN: Code duplicated, block: B:62:0x0175 A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 992662565, startOffset = 2814, endOffset = 3134)
    @Composable
    public static final void ChristmasSnowLayer(ChristmasSnowStyle style, Modifier modifier, boolean enabled, boolean animated, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2;
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Composer $composer2 = $composer.startRestartGroup(992662565);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(style.ordinal()) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(modifier) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(enabled) ? 256 : 128;
        }
        if ((i & 8) == 0) {
            if (($changed & 3072) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(animated) ? 2048 : 1024;
            }
            if (($dirty & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 8) != 0) {
                    animated = true;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(992662565, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.branding.ChristmasSnowLayer (ChristmasSnow.kt:77)");
                }
                if (!enabled) {
                    SpacerKt.Spacer(christmasSnow(GraphicsLayerModifierKt.graphicsLayer-56HxDYs$default(modifier, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, (Shape) null, false, (RenderEffect) null, 0L, 0L, 0, 0, (ColorFilter) null, (LayerOutsets) null, 1048575, (Object) null), style, animated, $composer2, (112 & ($dirty << 3)) | (896 & ($dirty >> 3))), $composer2, 0);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup2 != null) {
                        boolean z2 = animated;
                        scopeUpdateScopeEndRestartGroup2.updateScope((v6, v7) -> {
                            return ChristmasSnowLayer$lambda$0(r1, r2, r3, r4, r5, r6, v6, v7);
                        });
                        return;
                    }
                    return;
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                boolean z3 = animated;
                scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                    return ChristmasSnowLayer$lambda$1(r1, r2, r3, r4, r5, r6, v6, v7);
                });
            }
        }
        i2 = $dirty;
        i3 = 3072;
        $dirty = i2 | i3;
        if (($dirty & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 8) != 0) {
                animated = true;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(992662565, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.branding.ChristmasSnowLayer (ChristmasSnow.kt:77)");
            }
            if (!enabled) {
                SpacerKt.Spacer(christmasSnow(GraphicsLayerModifierKt.graphicsLayer-56HxDYs$default(modifier, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, (Shape) null, false, (RenderEffect) null, 0L, 0L, 0, 0, (ColorFilter) null, (LayerOutsets) null, 1048575, (Object) null), style, animated, $composer2, (112 & ($dirty << 3)) | (896 & ($dirty >> 3))), $composer2, 0);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup2 != null) {
                    boolean z4 = animated;
                    scopeUpdateScopeEndRestartGroup2.updateScope((v6, v7) -> {
                        return ChristmasSnowLayer$lambda$0(r1, r2, r3, r4, r5, r6, v6, v7);
                    });
                    return;
                }
                return;
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            boolean z5 = animated;
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return ChristmasSnowLayer$lambda$1(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x01db  */
    @FunctionKeyMeta(key = -2063955515, startOffset = 3156, endOffset = 10441)
    @Composable
    private static final Modifier christmasSnow(Modifier $this$christmasSnow, ChristmasSnowStyle style, boolean animated, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        long j;
        Object obj3;
        Object obj4;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2063955515, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.branding.christmasSnow (ChristmasSnow.kt:84)");
        }
        CompositionLocal this_$iv = LocalLifecycleOwnerKt.getLocalLifecycleOwner();
        State lifecycleState$delegate = LifecycleExtKt.currentStateAsState(((LifecycleOwner) $composer.consume(this_$iv)).getLifecycle(), $composer, 0);
        Object it$iv$iv = $composer.rememberedValue();
        if (it$iv$iv == Composer.Companion.getEmpty()) {
            Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer);
            $composer.updateRememberedValue(value$iv$iv);
            obj = value$iv$iv;
        } else {
            obj = it$iv$iv;
        }
        MotionDurationScale motionScale = ((CoroutineScope) obj).getCoroutineContext().get(MotionDurationScale.Key);
        boolean invalid$iv = ((($changed & 112) ^ 48) > 32 && $composer.changed(style.ordinal())) || ($changed & 48) == 32;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = PrimitiveSnapshotStateKt.mutableFloatStateOf(STATIC_SNOW_SECONDS);
            $composer.updateRememberedValue(value$iv);
            obj2 = value$iv;
        } else {
            obj2 = it$iv;
        }
        MutableFloatState seconds = (MutableFloatState) obj2;
        AdaptivePlatform platform = Dimens_desktopKt.currentAdaptivePlatform($composer, 0);
        if (style == ChristmasSnowStyle.Profile) {
            j = 50000000;
        } else {
            j = (style == ChristmasSnowStyle.Home && platform == AdaptivePlatform.DESKTOP) ? 50000000L : 33333333L;
        }
        long frameIntervalNanos = j;
        if (animated && christmasSnow$lambda$0(lifecycleState$delegate).isAtLeast(Lifecycle.State.STARTED)) {
            if ((motionScale != null ? motionScale.getScaleFactor() : 1.0f) > 0.0f) {
                $composer.startReplaceGroup(-546177366);
                ChristmasSnowStyle christmasSnowStyle = style;
                MotionDurationScale motionDurationScale = motionScale;
                Object it$iv2 = Long.valueOf(frameIntervalNanos);
                boolean invalid$iv2 = $composer.changed(frameIntervalNanos) | $composer.changed(motionScale) | $composer.changed(seconds);
                Object it$iv3 = $composer.rememberedValue();
                if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = (Function2) new ChristmasSnowKt$christmasSnow$1$1(frameIntervalNanos, motionScale, seconds, null);
                    christmasSnowStyle = christmasSnowStyle;
                    motionDurationScale = motionDurationScale;
                    it$iv2 = it$iv2;
                    $composer.updateRememberedValue(value$iv2);
                    obj4 = value$iv2;
                } else {
                    obj4 = it$iv3;
                }
                EffectsKt.LaunchedEffect(christmasSnowStyle, motionDurationScale, it$iv2, (Function2) obj4, $composer, 14 & ($changed >> 3));
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-544683011);
                $composer.endReplaceGroup();
            }
        } else {
            $composer.startReplaceGroup(-544683011);
            $composer.endReplaceGroup();
        }
        Modifier modifier = $this$christmasSnow;
        boolean invalid$iv3 = (((($changed & 112) ^ 48) > 32 && $composer.changed(style.ordinal())) || ($changed & 48) == 32) | $composer.changed(platform.ordinal()) | $composer.changed(seconds);
        Object it$iv4 = $composer.rememberedValue();
        if (invalid$iv3 || it$iv4 == Composer.Companion.getEmpty()) {
            Object value$iv3 = (v3) -> {
                return christmasSnow$lambda$3$0(r0, r1, r2, v3);
            };
            modifier = modifier;
            $composer.updateRememberedValue(value$iv3);
            obj3 = value$iv3;
        } else {
            obj3 = it$iv4;
        }
        return DrawModifierKt.drawWithCache(modifier, (Function1) obj3);
    }

    private static final Lifecycle.State christmasSnow$lambda$0(State<? extends Lifecycle.State> state) {
        return (Lifecycle.State) state.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Type inference failed for: r0v14, types: [float, long] */
    private static final DrawResult christmasSnow$lambda$3$0(ChristmasSnowStyle $style, AdaptivePlatform $platform, MutableFloatState $seconds, CacheDrawScope $this$drawWithCache) throws NoWhenBranchMatchedException {
        int iCoerceIn;
        Path path;
        float f;
        float f2;
        float f3;
        Intrinsics.checkNotNullParameter($this$drawWithCache, "$this$drawWithCache");
        boolean splash = $style == ChristmasSnowStyle.Splash;
        boolean profile = $style == ChristmasSnowStyle.Profile;
        ?? IntBitsToFloat = Float.intBitsToFloat((int) ($this$drawWithCache.getSize-NH-jbRc() >> 32)) / $this$drawWithCache.getDensity();
        $this$drawWithCache.getSize-NH-jbRc();
        float areaDp = IntBitsToFloat * (Float.intBitsToFloat((int) IntBitsToFloat) / $this$drawWithCache.getDensity());
        if (profile) {
            iCoerceIn = RangesKt.coerceIn((int) (areaDp / 1800.0f), 12, 24);
        } else if (splash) {
            iCoerceIn = RangesKt.coerceIn((int) (areaDp / 3800.0f), 54, 132);
        } else {
            iCoerceIn = $platform == AdaptivePlatform.TELEVISION ? RangesKt.coerceIn((int) (areaDp / 9000.0f), 36, 60) : RangesKt.coerceIn((int) (areaDp / 5500.0f), 48, 88);
        }
        int count = iCoerceIn;
        float particleScale = profile ? 0.4f : 1.0f;
        float travelScale = profile ? 0.6f : 1.0f;
        Random random = RandomKt.Random(24);
        ArrayList arrayList = new ArrayList(count);
        for (int i = 0; i < count; i++) {
            int index = i;
            float depth = random.nextFloat();
            float x = random.nextFloat();
            boolean nearEdge = !splash && index % 5 == 0;
            float edgeX = 0.009f + (x * 0.014f);
            FlakeShape flakeShape = index % 6 == 0 ? FlakeShape.DoubleBranch : index % 3 != 2 ? FlakeShape.SingleBranch : FlakeShape.Grain;
            FlakeShape shape = flakeShape;
            switch (WhenMappings.$EnumSwitchMapping$0[flakeShape.ordinal()]) {
                case 1:
                    f = splash ? 6.6f + (depth * 2.5f) : 5.3f + (depth * 2.1f);
                    break;
                case 2:
                    f = 3.5f + (depth * 2.0f);
                    break;
                case 3:
                    f = 0.75f + (depth * 1.35f);
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            float radius = f;
            float f4 = nearEdge ? index % 2 == 0 ? edgeX : 1.0f - edgeX : x;
            float fNextFloat = random.nextFloat();
            float f5 = $this$drawWithCache.toPx-0680j_4(Dp.constructor-impl(radius + 0.0f)) * particleScale;
            float f6 = $this$drawWithCache.toPx-0680j_4(Dp.constructor-impl((splash ? 17.0f + (depth * 32.0f) : 10.0f + (depth * 19.0f)) + 0.0f)) * travelScale;
            float f7 = $this$drawWithCache.toPx-0680j_4(Dp.constructor-impl((nearEdge ? 2.5f : 3.0f + (depth * 10.0f)) + 0.0f)) * travelScale;
            if (splash) {
                f2 = 0.28f;
                f3 = 0.51f;
            } else if (shape == FlakeShape.Grain) {
                f2 = 0.18f;
                f3 = 0.26f;
            } else {
                f2 = 0.36f;
                f3 = 0.32f;
            }
            arrayList.add(new SnowParticle(f4, fNextFloat, f5, f6, f7, f2 + (depth * f3), random.nextFloat() * 6.2831855f, (depth - 0.5f) * 16.0f, shape));
        }
        ArrayList particles = arrayList;
        float margin = $this$drawWithCache.toPx-0680j_4(Dp.constructor-impl(10.0f)) * particleScale;
        float heightWithMargins = Float.intBitsToFloat((int) $this$drawWithCache.getSize-NH-jbRc()) + (margin * 2.0f);
        long color = ColorKt.Color(4293982207L);
        float crystalRadius = $this$drawWithCache.toPx-0680j_4(Dp.constructor-impl(10.0f)) * particleScale;
        int textureSize = RangesKt.coerceAtLeast((int) Math.ceil(crystalRadius * 2.3f), 1);
        float x$iv = (-textureSize) / 2.0f;
        float y$iv = (-textureSize) / 2.0f;
        long v1$iv$iv = Float.floatToRawIntBits(x$iv);
        long v2$iv$iv = Float.floatToRawIntBits(y$iv);
        long textureOrigin = Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
        ImageBitmap singleBranch = m915snowflakeTexture9LQNqLg(textureSize, crystalRadius, color, false);
        ImageBitmap doubleBranch = m915snowflakeTexture9LQNqLg(textureSize, crystalRadius, color, true);
        if (profile) {
            Path Path = Path_nonAndroidKt.Path();
            float x$iv2 = Float.intBitsToFloat((int) ($this$drawWithCache.getSize-NH-jbRc() >> 32)) / 2.0f;
            float y$iv2 = Float.intBitsToFloat((int) $this$drawWithCache.getSize-NH-jbRc()) / 2.0f;
            long v1$iv$iv2 = Float.floatToRawIntBits(x$iv2);
            long v2$iv$iv2 = Float.floatToRawIntBits(y$iv2);
            Path.addOval$default(Path, RectKt.Rect-3MmeM6k(Offset.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L)), Size.getMinDimension-impl($this$drawWithCache.getSize-NH-jbRc()) * 0.275f), (Path.Direction) null, 2, (Object) null);
            path = Path;
        } else {
            path = null;
        }
        Path profilePhoto = path;
        return $this$drawWithCache.onDrawWithContent((v11) -> {
            return christmasSnow$lambda$3$0$3(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11);
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [long] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v8, types: [float] */
    private static final void christmasSnow$lambda$3$0$drawSnow(DrawScope drawScope, MutableFloatState mutableFloatState, List<SnowParticle> list, float f, float f2, boolean z, long j, ImageBitmap imageBitmap, ImageBitmap imageBitmap2, float f3, long j2) {
        float alpha;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (drawScope.getSize-NH-jbRc() >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) drawScope.getSize-NH-jbRc());
        int i = ClipOp.Companion.getIntersect-rtfAjoo();
        DrawContext drawContext = drawScope.getDrawContext();
        long j3 = drawContext.getSize-NH-jbRc();
        drawContext.getCanvas().save();
        try {
            ?? r3 = fIntBitsToFloat;
            drawContext.getTransform().clipRect-N_I0leg(0.0f, 0.0f, r3 == true ? 1.0f : 0.0f, fIntBitsToFloat2, i);
            float floatValue = mutableFloatState.getFloatValue();
            for (SnowParticle snowParticle : list) {
                float x = (snowParticle.getX() * Float.intBitsToFloat((int) (drawScope.getSize-NH-jbRc() >> 32))) + (((float) Math.sin((floatValue * 0.8f) + snowParticle.getPhase())) * snowParticle.getDrift());
                float y = (((snowParticle.getY() * f) + (floatValue * snowParticle.getSpeed())) % f) - f2;
                long j4 = Offset.constructor-impl((((long) Float.floatToRawIntBits(x)) << 32) | (((long) Float.floatToRawIntBits(y)) & 4294967295L));
                if (!z) {
                    alpha = snowParticle.getAlpha();
                } else {
                    long j5 = drawScope.getSize-NH-jbRc();
                    alpha = snowParticle.getAlpha() * (1.0f - ((0.75f * RangesKt.coerceIn(1.0f - (Math.abs((j5 / Float.intBitsToFloat((int) (j5 >> 32))) - 0.5f) / 0.3f), 0.0f, 1.0f)) * RangesKt.coerceIn(1.0f - (Math.abs((y / Float.intBitsToFloat((int) drawScope.getSize-NH-jbRc())) - 0.38f) / 0.29f), 0.0f, 1.0f)));
                }
                float f4 = alpha;
                if (snowParticle.getShape() == FlakeShape.Grain) {
                    r3 = j4;
                    DrawScope.drawCircle-VaOC9Bg$default(drawScope, j, snowParticle.getRadius(), (long) r3, f4, (DrawStyle) null, (ColorFilter) null, 0, 112, (Object) null);
                } else {
                    ImageBitmap imageBitmap3 = snowParticle.getShape() == FlakeShape.DoubleBranch ? imageBitmap : imageBitmap2;
                    float radius = snowParticle.getRadius() / f3;
                    DrawContext drawContext2 = drawScope.getDrawContext();
                    long j6 = drawContext2.getSize-NH-jbRc();
                    drawContext2.getCanvas().save();
                    try {
                        DrawTransform transform = drawContext2.getTransform();
                        transform.translate(x, y);
                        transform.rotate-Uv8p0NA((snowParticle.getPhase() * 57.29578f) + (floatValue * snowParticle.getSpin()), Offset.Companion.getZero-F1C5BW0());
                        transform.scale-0AR0LA0(radius, radius, Offset.Companion.getZero-F1C5BW0());
                        r3 = f4;
                        DrawScope.drawImage-gbVJVH8$default(drawScope, imageBitmap3, j2, (float) r3, (DrawStyle) null, (ColorFilter) null, 0, 56, (Object) null);
                        drawContext2.getCanvas().restore();
                        drawContext2.setSize-uvyYCjk(j6);
                    } catch (Throwable th) {
                        drawContext2.getCanvas().restore();
                        drawContext2.setSize-uvyYCjk(j6);
                        throw th;
                    }
                }
            }
            drawContext.getCanvas().restore();
            drawContext.setSize-uvyYCjk(j3);
        } catch (Throwable th2) {
            drawContext.getCanvas().restore();
            drawContext.setSize-uvyYCjk(j3);
            throw th2;
        }
    }

    private static final Unit christmasSnow$lambda$3$0$3(Path $profilePhoto, MutableFloatState $seconds, List $particles, float $heightWithMargins, float $margin, boolean $splash, long $color, ImageBitmap $doubleBranch, ImageBitmap $singleBranch, float $crystalRadius, long $textureOrigin, ContentDrawScope $this$onDrawWithContent) {
        Intrinsics.checkNotNullParameter($this$onDrawWithContent, "$this$onDrawWithContent");
        $this$onDrawWithContent.drawContent();
        if ($profilePhoto == null) {
            christmasSnow$lambda$3$0$drawSnow((DrawScope) $this$onDrawWithContent, $seconds, $particles, $heightWithMargins, $margin, $splash, $color, $doubleBranch, $singleBranch, $crystalRadius, $textureOrigin);
        } else {
            DrawScope $this$clipPath_u2dKD09W0M$iv = (DrawScope) $this$onDrawWithContent;
            int clipOp$iv = ClipOp.Companion.getDifference-rtfAjoo();
            DrawContext $this$withTransform_u24lambda_u240$iv$iv = $this$clipPath_u2dKD09W0M$iv.getDrawContext();
            long previousSize$iv$iv = $this$withTransform_u24lambda_u240$iv$iv.getSize-NH-jbRc();
            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().save();
            try {
                $this$withTransform_u24lambda_u240$iv$iv.getTransform().clipPath-mtrdD-E($profilePhoto, clipOp$iv);
                christmasSnow$lambda$3$0$drawSnow($this$clipPath_u2dKD09W0M$iv, $seconds, $particles, $heightWithMargins, $margin, $splash, $color, $doubleBranch, $singleBranch, $crystalRadius, $textureOrigin);
            } finally {
                $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
                $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: snowflakeTexture-9LQNqLg, reason: not valid java name */
    private static final ImageBitmap m915snowflakeTexture9LQNqLg(int side, float radius, long color, boolean outerBranches) {
        ImageBitmap image = ImageBitmapKt.ImageBitmap-x__-hDU$default(side, side, 0, false, (ColorSpace) null, 28, (Object) null);
        Paint $this$snowflakeTexture_9LQNqLg_u24lambda_u240 = Paint_nonAndroidKt.Paint();
        $this$snowflakeTexture_9LQNqLg_u24lambda_u240.setColor-8_81llA(color);
        $this$snowflakeTexture_9LQNqLg_u24lambda_u240.setStyle-k9PVt8s(PaintingStyle.Companion.getStroke-TiuSbCo());
        $this$snowflakeTexture_9LQNqLg_u24lambda_u240.setStrokeWidth(0.14f);
        $this$snowflakeTexture_9LQNqLg_u24lambda_u240.setStrokeCap-BeK7IIE(StrokeCap.Companion.getRound-KaPHkGw());
        $this$snowflakeTexture_9LQNqLg_u24lambda_u240.setAntiAlias(true);
        Canvas $this$snowflakeTexture_9LQNqLg_u24lambda_u241 = CanvasKt.Canvas(image);
        $this$snowflakeTexture_9LQNqLg_u24lambda_u241.translate(side / 2.0f, side / 2.0f);
        $this$snowflakeTexture_9LQNqLg_u24lambda_u241.scale(radius, radius);
        Path Path = Path_nonAndroidKt.Path();
        List listListOf = outerBranches ? CollectionsKt.listOf(new Float[]{Float.valueOf(0.42f), Float.valueOf(0.69f)}) : CollectionsKt.listOf(Float.valueOf(0.55f));
        for (int i = 0; i < 6; i++) {
            float f = (float) ((3.141592653589793d * ((double) i)) / 3.0d);
            long j = Offset.constructor-impl((((long) Float.floatToRawIntBits(-Float.intBitsToFloat((int) Offset.constructor-impl((((long) Float.floatToRawIntBits((float) Math.cos(f))) << 32) | (((long) Float.floatToRawIntBits((float) Math.sin(f))) & 4294967295L))))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (4294967295L >> 32)))) & 4294967295L));
            Path.moveTo(0.0f, 0.0f);
            Path.lineTo(Float.intBitsToFloat((int) (4294967295L >> 32)), Float.intBitsToFloat((int) 4294967295L));
            Iterator it = listListOf.iterator();
            while (it.hasNext()) {
                float fFloatValue = ((Number) it.next()).floatValue();
                long j2 = Offset.times-tuRUvjQ(4294967295L, fFloatValue);
                long j3 = Offset.times-tuRUvjQ(4294967295L, fFloatValue + 0.22f);
                long j4 = Offset.times-tuRUvjQ(j, 0.24f);
                Path.moveTo(Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat((int) (j4 >> 32)), Float.intBitsToFloat((int) j3) + Float.intBitsToFloat((int) j4));
                Path.lineTo(Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) j2));
                Path.lineTo(Float.intBitsToFloat((int) (j3 >> 32)) - Float.intBitsToFloat((int) (j4 >> 32)), Float.intBitsToFloat((int) j3) - Float.intBitsToFloat((int) j4));
            }
        }
        $this$snowflakeTexture_9LQNqLg_u24lambda_u241.drawPath(Path, $this$snowflakeTexture_9LQNqLg_u24lambda_u240);
        return image;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.compose.ui.graphics.Path, float, long] */
    private static final Path snowflakePath(boolean outerBranches) {
        ?? Path = Path_nonAndroidKt.Path();
        List joints = outerBranches ? CollectionsKt.listOf(new Float[]{Float.valueOf(0.42f), Float.valueOf(0.69f)}) : CollectionsKt.listOf(Float.valueOf(0.55f));
        for (int i = 0; i < 6; i++) {
            int arm = i;
            float angle = (float) ((3.141592653589793d * ((double) arm)) / 3.0d);
            float x$iv = (float) Math.cos(angle);
            float y$iv = (float) Math.sin(angle);
            long v1$iv$iv = Float.floatToRawIntBits(x$iv);
            long v2$iv$iv = Float.floatToRawIntBits(y$iv);
            long axis = Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
            float x$iv2 = -Float.intBitsToFloat((int) axis);
            float y$iv2 = Float.intBitsToFloat((int) (axis >> 32));
            long v1$iv$iv2 = Float.floatToRawIntBits(x$iv2);
            long v2$iv$iv2 = Float.floatToRawIntBits(y$iv2);
            long perpendicular = Offset.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L));
            Path.moveTo(0.0f, 0.0f);
            Path.lineTo(Float.intBitsToFloat((int) (axis >> 32)), Float.intBitsToFloat((int) Path));
            Iterator it = joints.iterator();
            while (it.hasNext()) {
                float joint = ((Number) it.next()).floatValue();
                long anchor = Offset.times-tuRUvjQ(axis, joint);
                long branchTip = Offset.times-tuRUvjQ(axis, joint + 0.22f);
                long spread = Offset.times-tuRUvjQ(perpendicular, 0.24f);
                float fIntBitsToFloat = Float.intBitsToFloat((int) (Path >> 32)) + Float.intBitsToFloat((int) (Path >> 32));
                Float.intBitsToFloat((int) Path);
                Path.moveTo(fIntBitsToFloat, Path + Float.intBitsToFloat((int) spread));
                Path.lineTo(Float.intBitsToFloat((int) (anchor >> 32)), Float.intBitsToFloat((int) Path));
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (branchTip >> 32)) - Float.intBitsToFloat((int) (Path >> 32));
                Float.intBitsToFloat((int) Path);
                Path.lineTo(fIntBitsToFloat2, Path - Float.intBitsToFloat((int) spread));
            }
        }
        return Path;
    }
}
