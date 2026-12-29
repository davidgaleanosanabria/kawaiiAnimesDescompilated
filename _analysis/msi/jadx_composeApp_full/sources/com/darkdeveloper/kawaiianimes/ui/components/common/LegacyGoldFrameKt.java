package com.darkdeveloper.kawaiianimes.ui.components.common;

import androidx.compose.foundation.CanvasKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RoundRectKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.Path_nonAndroidKt;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Stroke;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.random.RandomKt;

/* JADX INFO: compiled from: LegacyGoldFrame.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/common/LegacyGoldFrameKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000F\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\u001a5\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0001b\u0002\b\u0010b\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013¢\u0006\u0002\u0010\u000f\u001a;\u0010\u0014\u001a\u00020\t*\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001aC\u0010\u001e\u001a\u00020\t*\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b \u0010!\u001a;\u0010\"\u001a\u00020\t*\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b#\u0010\u001d\u001a#\u0010$\u001a\u00020\t*\u00020\u00152\u0006\u0010%\u001a\u00020\u00172\u0006\u0010&\u001a\u00020\u000eH\u0002¢\u0006\u0004\b'\u0010(\u001aQ\u0010)\u001a\u00020\t*\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u000e2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+2\u0006\u0010-\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020\u000eH\u0002¢\u0006\u0004\b/\u00100\u001a3\u00101\u001a\u00020\t*\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u00102\u001a\u00020\u000e2\u0006\u00103\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u000eH\u0002¢\u0006\u0004\b4\u00105\u001a \u00106\u001a\u00020\u000e2\u0006\u00107\u001a\u00020\u000e2\u0006\u00108\u001a\u00020\u000e2\u0006\u00109\u001a\u00020\u000eH\u0002\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0005\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0006\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0007\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002¨\u0006:"}, d2 = {"GoldLight", "Landroidx/compose/ui/graphics/Color;", "J", "GoldMid", "GoldDeep", "GoldDark", "DiamondCyan", "CyanDeep", "LegacyGoldFrame", "", "modifier", "Landroidx/compose/ui/Modifier;", "phase", "Landroidx/compose/runtime/State;", "", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/State;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "drawGlow", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "center", "Landroidx/compose/ui/geometry/Offset;", "ringRadius", "ringStroke", "w", "glowPulse", "drawGlow-EPk0efs", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JFFFF)V", "drawPremiumRing", "shimmerT", "drawPremiumRing-60JtlcE", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JFFFFF)V", "drawCrown", "drawCrown-EPk0efs", "drawGem", "pos", "s", "drawGem-d-4ec7I", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JF)V", "drawParticles", "particles", "", "Lcom/darkdeveloper/kawaiianimes/ui/components/common/PremiumParticle;", "orbitRot", "twinkleT", "drawParticles-waEh7B4", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JFFFLjava/util/List;FF)V", "drawTrail", "radius", "t", "drawTrail-YqVAtuI", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JFFF)V", "lerp", "start", "end", "fraction", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nLegacyGoldFrame.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LegacyGoldFrame.kt\ncom/darkdeveloper/kawaiianimes/ui/components/common/LegacyGoldFrameKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 8 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 9 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n+ 10 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 11 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,382:1\n1047#2,3:383\n1050#2,3:387\n1047#2,6:390\n1#3:386\n65#4:396\n69#4:399\n65#4:405\n69#4:408\n65#4:418\n69#4:421\n69#4:428\n69#4:435\n65#4:438\n65#4:441\n65#4:449\n65#4:452\n65#4:455\n65#4:458\n65#4:465\n65#4:486\n65#4:497\n65#4:512\n65#4:519\n65#4:526\n65#4:533\n69#4:536\n65#4:538\n69#4:541\n65#4:543\n69#4:546\n65#4:548\n69#4:551\n65#4:553\n69#4:556\n65#4:562\n69#4:565\n65#4:571\n69#4:574\n65#4:592\n69#4:595\n65#4:619\n69#4:622\n60#5:397\n70#5:400\n53#5,3:402\n60#5:406\n70#5:409\n53#5,3:411\n53#5,3:415\n60#5:419\n70#5:422\n53#5,3:425\n70#5:429\n53#5,3:432\n70#5:436\n60#5:439\n60#5:442\n53#5,3:446\n60#5:450\n60#5:453\n60#5:456\n60#5:459\n53#5,3:462\n60#5:466\n53#5,3:469\n60#5:487\n53#5,3:490\n53#5,3:494\n60#5:498\n53#5,3:501\n53#5,3:505\n60#5:513\n53#5,3:516\n60#5:520\n53#5,3:523\n60#5:527\n53#5,3:530\n60#5:534\n70#5:537\n60#5:539\n70#5:542\n60#5:544\n70#5:547\n60#5:549\n70#5:552\n60#5:554\n70#5:557\n53#5,3:559\n60#5:563\n70#5:566\n53#5,3:568\n60#5:572\n70#5:575\n53#5,3:577\n60#5:593\n70#5:596\n53#5,3:599\n53#5,3:603\n53#5,3:607\n53#5,3:611\n60#5:620\n70#5:623\n53#5,3:625\n53#5,3:629\n23#6:398\n23#6:407\n23#6:420\n23#6:423\n23#6:430\n23#6:437\n23#6:440\n23#6:443\n23#6:451\n23#6:454\n23#6:457\n23#6:460\n23#6:467\n23#6:488\n23#6:499\n23#6:514\n23#6:521\n23#6:528\n23#6:535\n23#6:540\n23#6:545\n23#6:550\n23#6:555\n23#6:564\n23#6:573\n23#6:594\n23#6:597\n23#6:621\n30#7:401\n30#7:410\n30#7:424\n30#7:431\n30#7:461\n30#7:468\n30#7:489\n30#7:493\n30#7:500\n30#7:515\n30#7:522\n30#7:529\n30#7:558\n30#7:567\n30#7:576\n30#7:598\n30#7:602\n30#7:606\n30#7:610\n30#7:624\n33#8:414\n33#8:504\n33#8:628\n34#9,2:444\n231#10,5:472\n260#10,9:477\n270#10,4:508\n145#10:580\n260#10,9:581\n270#10,4:615\n2208#11,2:590\n2210#11:614\n*S KotlinDebug\n*F\n+ 1 LegacyGoldFrame.kt\ncom/darkdeveloper/kawaiianimes/ui/components/common/LegacyGoldFrameKt\n*L\n36#1:383,3\n36#1:387,3\n41#1:390,6\n91#1:396\n91#1:399\n132#1:405\n132#1:408\n139#1:418\n142#1:421\n143#1:428\n165#1:435\n171#1:438\n173#1:441\n201#1:449\n202#1:452\n203#1:455\n219#1:458\n220#1:465\n233#1:486\n241#1:497\n250#1:512\n251#1:519\n252#1:526\n263#1:533\n263#1:536\n264#1:538\n264#1:541\n265#1:543\n265#1:546\n266#1:548\n266#1:551\n272#1:553\n272#1:556\n273#1:562\n273#1:565\n282#1:571\n282#1:574\n310#1:592\n311#1:595\n372#1:619\n372#1:622\n91#1:397\n91#1:400\n91#1:402,3\n132#1:406\n132#1:409\n132#1:411,3\n133#1:415,3\n139#1:419\n142#1:422\n142#1:425,3\n143#1:429\n143#1:432,3\n165#1:436\n171#1:439\n173#1:442\n177#1:446,3\n201#1:450\n202#1:453\n203#1:456\n219#1:459\n219#1:462,3\n220#1:466\n220#1:469,3\n233#1:487\n236#1:490,3\n237#1:494,3\n241#1:498\n241#1:501,3\n242#1:505,3\n250#1:513\n250#1:516,3\n251#1:520\n251#1:523,3\n252#1:527\n252#1:530,3\n263#1:534\n263#1:537\n264#1:539\n264#1:542\n265#1:544\n265#1:547\n266#1:549\n266#1:552\n272#1:554\n272#1:557\n272#1:559,3\n273#1:563\n273#1:566\n273#1:568,3\n282#1:572\n282#1:575\n282#1:577,3\n310#1:593\n311#1:596\n324#1:599,3\n330#1:603,3\n338#1:607,3\n343#1:611,3\n372#1:620\n372#1:623\n372#1:625,3\n373#1:629,3\n91#1:398\n132#1:407\n139#1:420\n142#1:423\n143#1:430\n165#1:437\n171#1:440\n173#1:443\n201#1:451\n202#1:454\n203#1:457\n219#1:460\n220#1:467\n233#1:488\n241#1:499\n250#1:514\n251#1:521\n252#1:528\n263#1:535\n264#1:540\n265#1:545\n266#1:550\n272#1:555\n273#1:564\n282#1:573\n310#1:594\n311#1:597\n372#1:621\n91#1:401\n132#1:410\n142#1:424\n143#1:431\n219#1:461\n220#1:468\n236#1:489\n237#1:493\n241#1:500\n250#1:515\n251#1:522\n252#1:529\n272#1:558\n273#1:567\n282#1:576\n324#1:598\n330#1:602\n338#1:606\n343#1:610\n372#1:624\n133#1:414\n242#1:504\n373#1:628\n177#1:444,2\n232#1:472,5\n232#1:477,9\n232#1:508,4\n306#1:580\n306#1:581,9\n306#1:615,4\n307#1:590,2\n307#1:614\n*E\n"})
public final class LegacyGoldFrameKt {
    private static final long GoldLight = ColorKt.Color(4294963640L);
    private static final long GoldMid = ColorKt.Color(4294953290L);
    private static final long GoldDeep = ColorKt.Color(4292911386L);
    private static final long GoldDark = ColorKt.Color(4282000396L);
    private static final long DiamondCyan = ColorKt.Color(4286573055L);
    private static final long CyanDeep = ColorKt.Color(4278234305L);

    private static final Unit LegacyGoldFrame$lambda$2(Modifier $modifier, State $phase, int $$changed, Composer $composer, int $force) {
        LegacyGoldFrame($modifier, $phase, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 248629813, startOffset = 1340, endOffset = 2411)
    @Composable
    public static final void LegacyGoldFrame(Modifier modifier, State<Float> state, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(state, "phase");
        Composer $composer2 = $composer.startRestartGroup(248629813);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(modifier) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(state) ? 32 : 16;
        }
        if ($composer2.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(248629813, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.LegacyGoldFrame (LegacyGoldFrame.kt:34)");
            }
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Random rnd = RandomKt.Random(1337);
                ArrayList arrayList = new ArrayList(12);
                for (int i = 0; i < 12; i++) {
                    arrayList.add(new PremiumParticle(rnd.nextFloat() * 360.0f, 1.0f + (rnd.nextFloat() * 0.6f), 0.75f + (rnd.nextFloat() * 1.1f), rnd.nextFloat()));
                }
                ArrayList value$iv = arrayList;
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            List particles = (List) obj;
            Modifier modifier2 = modifier;
            boolean invalid$iv = (($dirty & 112) == 32) | $composer2.changedInstance(particles);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = (v2) -> {
                    return LegacyGoldFrame$lambda$1$0(r0, r1, v2);
                };
                modifier2 = modifier2;
                $composer2.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            CanvasKt.Canvas(modifier2, (Function1) obj2, $composer2, 14 & $dirty);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                return LegacyGoldFrame$lambda$2(r1, r2, r3, v3, v4);
            });
        }
    }

    /* JADX INFO: renamed from: drawGlow-EPk0efs$2bfdcddb, reason: not valid java name */
    private static final void m1016drawGlowEPk0efs$2bfdcddb(DrawScope $this$drawGlow_u2dEPk0efs, long center, float ringRadius, float ringStroke, float glowPulse) {
        for (int i = 4; i >= 0; i--) {
            float extra = ringStroke * (0.4f + (i * 0.35f));
            float alpha = (0.04f + (glowPulse * 0.06f)) / (i + 1);
            DrawScope.drawCircle-VaOC9Bg$default($this$drawGlow_u2dEPk0efs, Color.copy-wmQWz5c$default(GoldMid, alpha, 0.0f, 0.0f, 0.0f, 14, (Object) null), ringRadius + extra, center, 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [androidx.compose.ui.geometry.Rect, float] */
    /* JADX WARN: Type inference failed for: r0v31, types: [androidx.compose.ui.graphics.Brush$Companion, long] */
    /* JADX WARN: Type inference failed for: r0v55, types: [float, long] */
    /* JADX INFO: renamed from: drawCrown-EPk0efs, reason: not valid java name */
    private static final void m1018drawCrownEPk0efs(DrawScope drawScope, long j, float ringRadius, float ringStroke, float w, float shimmerT) {
        float crownW = w * 0.34f;
        float crownH = w * 0.11f;
        float baseY = (Float.intBitsToFloat((int) j) - ringRadius) - (ringStroke * 0.2f);
        float bandH = crownH * 0.38f;
        float bandTop = baseY - bandH;
        ?? rect = new Rect(Float.intBitsToFloat((int) (j >> 32)) - (crownW * 0.5f), (float) rect, Float.intBitsToFloat((int) (j >> 32)) + (crownW * 0.5f), baseY);
        Path bandPath = Path_nonAndroidKt.Path();
        float x$iv = bandH * 0.34f;
        long v1$iv$iv = Float.floatToRawIntBits(x$iv);
        long v2$iv$iv = Float.floatToRawIntBits(x$iv);
        Path.addRoundRect$default(bandPath, RoundRectKt.RoundRect-sniSvfs((Rect) rect, CornerRadius.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L))), (Path.Direction) null, 2, (Object) null);
        float spikeBaseY = bandTop + (bandH * 0.06f);
        Path spikeL = drawCrown_EPk0efs$spike(spikeBaseY, j, Float.intBitsToFloat((int) (j >> 32)) - (crownW * 0.26f), bandTop - (crownH * 0.62f), crownW * 0.24f);
        Path spikeC = drawCrown_EPk0efs$spike(spikeBaseY, crownH, Float.intBitsToFloat((int) (j >> 32)), bandTop - (crownH * 0.92f), crownW * 0.3f);
        Path spikeR = drawCrown_EPk0efs$spike(spikeBaseY, crownH, Float.intBitsToFloat((int) (j >> 32)) + (crownW * 0.26f), bandTop - (crownH * 0.62f), crownW * 0.24f);
        Path $this$drawCrown_EPk0efs_u24lambda_u242 = Path_nonAndroidKt.Path();
        Path.addPath-Uv8p0NA$default($this$drawCrown_EPk0efs_u24lambda_u242, spikeL, 0L, 2, (Object) null);
        Path.addPath-Uv8p0NA$default($this$drawCrown_EPk0efs_u24lambda_u242, spikeC, 0L, 2, (Object) null);
        Path.addPath-Uv8p0NA$default($this$drawCrown_EPk0efs_u24lambda_u242, spikeR, 0L, 2, (Object) null);
        Path.addPath-Uv8p0NA$default($this$drawCrown_EPk0efs_u24lambda_u242, bandPath, 0L, 2, (Object) null);
        Path shadowPath = Path_nonAndroidKt.Path();
        Path.addPath-Uv8p0NA$default(shadowPath, $this$drawCrown_EPk0efs_u24lambda_u242, 0L, 2, (Object) null);
        DrawScope.drawPath-LG529CI$default(drawScope, shadowPath, Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.25f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
        ?? r0 = Brush.Companion;
        List listListOf = CollectionsKt.listOf(new Color[]{Color.box-impl(GoldLight), Color.box-impl(GoldMid), Color.box-impl(GoldDeep)});
        float y$iv = bandTop - crownH;
        long v1$iv$iv2 = Float.floatToRawIntBits(Float.intBitsToFloat((int) (r0 >> 32)) - crownW);
        long v2$iv$iv2 = Float.floatToRawIntBits(y$iv);
        long j2 = Offset.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L));
        long v1$iv$iv3 = Float.floatToRawIntBits(Float.intBitsToFloat((int) (r0 >> 32)) + crownW);
        long v2$iv$iv3 = Float.floatToRawIntBits(baseY);
        Brush fill = Brush.Companion.linearGradient-mHitzGk$default((Brush.Companion) r0, listListOf, j2, Offset.constructor-impl((v1$iv$iv3 << 32) | (v2$iv$iv3 & 4294967295L)), 0, 8, (Object) null);
        DrawScope.drawPath-GBMwjPU$default(drawScope, $this$drawCrown_EPk0efs_u24lambda_u242, fill, 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
        DrawScope.drawPath-LG529CI$default(drawScope, $this$drawCrown_EPk0efs_u24lambda_u242, Color.copy-wmQWz5c$default(GoldDark, 0.88f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, new Stroke(w * 0.0065f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
        int clipOp$iv = ClipOp.Companion.getIntersect-rtfAjoo();
        DrawContext $this$withTransform_u24lambda_u240$iv$iv = drawScope.getDrawContext();
        long previousSize$iv$iv = $this$withTransform_u24lambda_u240$iv$iv.getSize-NH-jbRc();
        $this$withTransform_u24lambda_u240$iv$iv.getCanvas().save();
        try {
            $this$withTransform_u24lambda_u240$iv$iv.getTransform().clipPath-mtrdD-E($this$drawCrown_EPk0efs_u24lambda_u242, clipOp$iv);
            ?? IntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - crownW;
            float sx = IntBitsToFloat + (((Float.intBitsToFloat((int) (IntBitsToFloat >> 32)) + crownW) - IntBitsToFloat) * shimmerT);
            Brush.Companion companion = Brush.Companion;
            List listListOf2 = CollectionsKt.listOf(new Color[]{Color.box-impl(Color.Companion.getTransparent-0d7_KjU()), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.34f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())});
            float y$iv2 = bandTop - crownH;
            long v1$iv$iv4 = Float.floatToRawIntBits(sx - (crownW * 0.45f));
            long v2$iv$iv4 = Float.floatToRawIntBits(y$iv2);
            long j3 = Offset.constructor-impl((v1$iv$iv4 << 32) | (v2$iv$iv4 & 4294967295L));
            long v1$iv$iv5 = Float.floatToRawIntBits(sx + (crownW * 0.45f));
            long v2$iv$iv5 = Float.floatToRawIntBits(baseY);
            Brush shimmer = Brush.Companion.linearGradient-mHitzGk$default(companion, listListOf2, j3, Offset.constructor-impl((v1$iv$iv5 << 32) | (v2$iv$iv5 & 4294967295L)), 0, 8, (Object) null);
            float y$iv3 = bandTop - crownH;
            long v1$iv$iv6 = Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawScope >> 32)) - crownW);
            long v2$iv$iv6 = Float.floatToRawIntBits(y$iv3);
            long j4 = Offset.constructor-impl((v1$iv$iv6 << 32) | (v2$iv$iv6 & 4294967295L));
            float width$iv = crownW * 2.0f;
            float height$iv = crownH * 2.0f;
            long v1$iv$iv7 = Float.floatToRawIntBits(width$iv);
            long v2$iv$iv7 = Float.floatToRawIntBits(height$iv);
            DrawScope.drawRect-AsUm42w$default(drawScope, shimmer, j4, Size.constructor-impl((v1$iv$iv7 << 32) | (v2$iv$iv7 & 4294967295L)), 0.0f, (DrawStyle) null, (ColorFilter) null, BlendMode.Companion.getScreen-0nO6VwU(), 56, (Object) null);
            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
            $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
            float gemSize = w * 0.02f;
            float gemY = bandTop + (bandH * 0.52f);
            long v1$iv$iv8 = Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawScope >> 32)));
            long v2$iv$iv8 = Float.floatToRawIntBits(gemY);
            m1019drawGemd4ec7I(drawScope, Offset.constructor-impl((v1$iv$iv8 << 32) | (v2$iv$iv8 & 4294967295L)), gemSize);
            long v1$iv$iv9 = Float.floatToRawIntBits(Float.intBitsToFloat((int) (j >> 32)) - (crownW * 0.28f));
            long v2$iv$iv9 = Float.floatToRawIntBits(gemY);
            m1019drawGemd4ec7I(j, Offset.constructor-impl((v1$iv$iv9 << 32) | (v2$iv$iv9 & 4294967295L)), gemSize * 0.88f);
            long v1$iv$iv10 = Float.floatToRawIntBits(Float.intBitsToFloat((int) (j >> 32)) + (crownW * 0.28f));
            long v2$iv$iv10 = Float.floatToRawIntBits(gemY);
            m1019drawGemd4ec7I(j, Offset.constructor-impl((v1$iv$iv10 << 32) | (v2$iv$iv10 & 4294967295L)), gemSize * 0.88f);
        } catch (Throwable th) {
            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
            $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
            throw th;
        }
    }

    private static final Path drawCrown_EPk0efs$spike(float spikeBaseY, float crownH, float x, float peakY, float baseWidth) {
        float half = baseWidth / 2.0f;
        Path $this$drawCrown_EPk0efs_u24spike_u24lambda_u241 = Path_nonAndroidKt.Path();
        $this$drawCrown_EPk0efs_u24spike_u24lambda_u241.moveTo(x - half, spikeBaseY);
        $this$drawCrown_EPk0efs_u24spike_u24lambda_u241.cubicTo(x - (half * 0.55f), spikeBaseY - (crownH * 0.2f), x - (half * 0.35f), peakY + (crownH * 0.12f), x, peakY);
        $this$drawCrown_EPk0efs_u24spike_u24lambda_u241.cubicTo(x + (half * 0.35f), peakY + (crownH * 0.12f), x + (half * 0.55f), spikeBaseY - (crownH * 0.2f), x + half, spikeBaseY);
        $this$drawCrown_EPk0efs_u24spike_u24lambda_u241.close();
        return $this$drawCrown_EPk0efs_u24spike_u24lambda_u241;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v49, types: [androidx.compose.ui.graphics.Brush$Companion, long] */
    /* JADX INFO: renamed from: drawGem-d-4ec7I, reason: not valid java name */
    private static final void m1019drawGemd4ec7I(DrawScope $this$drawGem_u2dd_u2d4ec7I, long j, float s) {
        DrawScope.drawCircle-VaOC9Bg$default($this$drawGem_u2dd_u2d4ec7I, Color.copy-wmQWz5c$default(GoldDark, 0.9f, 0.0f, 0.0f, 0.0f, 14, (Object) null), s * 1.35f, j, 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
        Path $this$drawGem_d_4ec7I_u24lambda_u240 = Path_nonAndroidKt.Path();
        j.moveTo(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) j) - s);
        $this$drawGem_d_4ec7I_u24lambda_u240.lineTo(Float.intBitsToFloat((int) (j >> 32)) + s, Float.intBitsToFloat((int) j));
        $this$drawGem_d_4ec7I_u24lambda_u240.lineTo(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) j) + s);
        $this$drawGem_d_4ec7I_u24lambda_u240.lineTo(Float.intBitsToFloat((int) (j >> 32)) - s, Float.intBitsToFloat((int) j));
        $this$drawGem_d_4ec7I_u24lambda_u240.close();
        ?? r2 = Brush.Companion;
        List listListOf = CollectionsKt.listOf(new Color[]{Color.box-impl(Color.Companion.getWhite-0d7_KjU()), Color.box-impl(DiamondCyan), Color.box-impl(CyanDeep)});
        float x$iv = Float.intBitsToFloat((int) (r2 >> 32)) - s;
        float y$iv = Float.intBitsToFloat((int) j) - s;
        long v1$iv$iv = Float.floatToRawIntBits(x$iv);
        long v2$iv$iv = Float.floatToRawIntBits(y$iv);
        long j2 = Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
        float x$iv2 = Float.intBitsToFloat((int) (r2 >> 32)) + s;
        float y$iv2 = Float.intBitsToFloat((int) j) + s;
        long v1$iv$iv2 = Float.floatToRawIntBits(x$iv2);
        long v2$iv$iv2 = Float.floatToRawIntBits(y$iv2);
        DrawScope.drawPath-GBMwjPU$default($this$drawGem_u2dd_u2d4ec7I, $this$drawGem_d_4ec7I_u24lambda_u240, Brush.Companion.linearGradient-mHitzGk$default((Brush.Companion) r2, listListOf, j2, Offset.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L)), 0, 8, (Object) null), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
        DrawScope.drawPath-LG529CI$default($this$drawGem_u2dd_u2d4ec7I, $this$drawGem_d_4ec7I_u24lambda_u240, Color.copy-wmQWz5c$default(GoldDark, 0.9f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, new Stroke(s * 0.18f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
        float x$iv3 = Float.intBitsToFloat((int) (j >> 32)) - (s * 0.22f);
        float y$iv3 = Float.intBitsToFloat((int) j) - (s * 0.22f);
        long v1$iv$iv3 = Float.floatToRawIntBits(x$iv3);
        long v2$iv$iv3 = Float.floatToRawIntBits(y$iv3);
        DrawScope.drawCircle-VaOC9Bg$default($this$drawGem_u2dd_u2d4ec7I, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.9f, 0.0f, 0.0f, 0.0f, 14, (Object) null), s * 0.22f, Offset.constructor-impl((v1$iv$iv3 << 32) | (v2$iv$iv3 & 4294967295L)), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
    }

    /* JADX INFO: renamed from: drawParticles-waEh7B4, reason: not valid java name */
    private static final void m1020drawParticleswaEh7B4(DrawScope $this$drawParticles_u2dwaEh7B4, long center, float ringRadius, float ringStroke, float w, List<PremiumParticle> list, float orbitRot, float twinkleT) {
        float baseR = ringRadius + (ringStroke * 1.45f);
        DrawContext $this$withTransform_u24lambda_u240$iv$iv = $this$drawParticles_u2dwaEh7B4.getDrawContext();
        long previousSize$iv$iv = $this$withTransform_u24lambda_u240$iv$iv.getSize-NH-jbRc();
        $this$withTransform_u24lambda_u240$iv$iv.getCanvas().save();
        try {
            $this$withTransform_u24lambda_u240$iv$iv.getTransform().rotate-Uv8p0NA(orbitRot, center);
            List<PremiumParticle> $this$forEachIndexed$iv = list;
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                int idx = index$iv;
                index$iv++;
                if (idx < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                PremiumParticle p = (PremiumParticle) item$iv;
                double a = ((double) p.getAngleDeg()) * 0.017453292519943295d;
                float r = baseR * p.getRadiusMul();
                float x = Float.intBitsToFloat((int) (center >> 32)) + (r * ((float) Math.cos(a)));
                float y = Float.intBitsToFloat((int) center) + (r * ((float) Math.sin(a)));
                float tw = 0.35f + (0.65f * (0.5f + (0.5f * ((float) Math.sin((float) (6.283185307179586d * ((double) (twinkleT + p.getPhase()))))))));
                float baseSize = w * 0.006f * p.getSizeMul();
                float haloSize = baseSize * 3.2f;
                long coreColor = idx % 3 == 0 ? DiamondCyan : Color.Companion.getWhite-0d7_KjU();
                long haloColor = idx % 3 == 0 ? DiamondCyan : GoldLight;
                long j = Color.copy-wmQWz5c$default(haloColor, 0.18f * tw, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                long v1$iv$iv = Float.floatToRawIntBits(x);
                long v2$iv$iv = Float.floatToRawIntBits(y);
                DrawScope.drawCircle-VaOC9Bg$default($this$drawParticles_u2dwaEh7B4, j, haloSize, Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L)), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                long j2 = Color.copy-wmQWz5c$default(coreColor, 0.8f * tw, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                long v1$iv$iv2 = Float.floatToRawIntBits(x);
                long v2$iv$iv2 = Float.floatToRawIntBits(y);
                DrawScope.drawCircle-VaOC9Bg$default($this$drawParticles_u2dwaEh7B4, j2, baseSize, Offset.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L)), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                if (idx % 5 == 0) {
                    float len = baseSize * 2.6f;
                    long j3 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.35f * tw, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    float x$iv = x - len;
                    long v1$iv$iv3 = Float.floatToRawIntBits(x$iv);
                    long v2$iv$iv3 = Float.floatToRawIntBits(y);
                    long j4 = Offset.constructor-impl((v1$iv$iv3 << 32) | (v2$iv$iv3 & 4294967295L));
                    float x$iv2 = x + len;
                    long v1$iv$iv4 = Float.floatToRawIntBits(x$iv2);
                    long v2$iv$iv4 = Float.floatToRawIntBits(y);
                    DrawScope.drawLine-NGM6Ib0$default($this$drawParticles_u2dwaEh7B4, j3, j4, Offset.constructor-impl((v1$iv$iv4 << 32) | (v2$iv$iv4 & 4294967295L)), baseSize * 0.35f, StrokeCap.Companion.getRound-KaPHkGw(), (PathEffect) null, 0.0f, (ColorFilter) null, 0, 480, (Object) null);
                    long j5 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.28f * tw, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    float y$iv = y - len;
                    long v1$iv$iv5 = Float.floatToRawIntBits(x);
                    long v2$iv$iv5 = Float.floatToRawIntBits(y$iv);
                    long j6 = Offset.constructor-impl((v1$iv$iv5 << 32) | (v2$iv$iv5 & 4294967295L));
                    float y$iv2 = y + len;
                    long v1$iv$iv6 = Float.floatToRawIntBits(x);
                    long v2$iv$iv6 = Float.floatToRawIntBits(y$iv2);
                    DrawScope.drawLine-NGM6Ib0$default($this$drawParticles_u2dwaEh7B4, j5, j6, Offset.constructor-impl((v1$iv$iv6 << 32) | (v2$iv$iv6 & 4294967295L)), baseSize * 0.35f, StrokeCap.Companion.getRound-KaPHkGw(), (PathEffect) null, 0.0f, (ColorFilter) null, 0, 480, (Object) null);
                }
            }
        } finally {
            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
            $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: drawTrail-YqVAtuI, reason: not valid java name */
    private static final void m1021drawTrailYqVAtuI(DrawScope drawScope, long center, float radius, float t, float w) {
        float startAngle = t * 360.0f;
        Brush brush = Brush.Companion.sweepGradient-Uv8p0NA(new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())), TuplesKt.to(Float.valueOf(0.5f), Color.box-impl(Color.copy-wmQWz5c$default(GoldLight, 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(1.0f), Color.box-impl(Color.Companion.getTransparent-0d7_KjU()))}, center);
        float x$iv = Float.intBitsToFloat((int) (center >> 32)) - radius;
        float y$iv = Float.intBitsToFloat((int) center) - radius;
        long v1$iv$iv = Float.floatToRawIntBits(x$iv);
        long v2$iv$iv = Float.floatToRawIntBits(y$iv);
        long j = Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
        float width$iv = radius * 2.0f;
        float height$iv = radius * 2.0f;
        long v1$iv$iv2 = Float.floatToRawIntBits(width$iv);
        long v2$iv$iv2 = Float.floatToRawIntBits(height$iv);
        DrawScope.drawArc-illE91I$default(drawScope, brush, startAngle, drawScope, false, j, Size.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L)), 0.0f, new Stroke(w * 0.008f, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), 0, (PathEffect) null, 26, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 832, (Object) null);
    }

    private static final float lerp(float start, float end, float fraction) {
        return start + ((end - start) * fraction);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: drawPremiumRing-60JtlcE$53bb85c5, reason: not valid java name */
    private static final void m1017drawPremiumRing60JtlcE$53bb85c5(DrawScope drawScope, long center, float ringRadius, float ringStroke, float w, float shimmerT) {
        float x$iv = Float.intBitsToFloat((int) (center >> 32));
        float y$iv = Float.intBitsToFloat((int) center) + (w * 0.01f);
        long v1$iv$iv = Float.floatToRawIntBits(x$iv);
        long v2$iv$iv = Float.floatToRawIntBits(y$iv);
        DrawScope.drawCircle-VaOC9Bg$default(drawScope, Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), ringRadius + (ringStroke * 0.6f), Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L)), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
        Brush metal = Brush.Companion.sweepGradient-Uv8p0NA(new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.box-impl(GoldDeep)), TuplesKt.to(Float.valueOf(0.12f), Color.box-impl(GoldLight)), TuplesKt.to(Float.valueOf(0.28f), Color.box-impl(GoldMid)), TuplesKt.to(Float.valueOf(0.45f), Color.box-impl(GoldDeep)), TuplesKt.to(Float.valueOf(0.6f), Color.box-impl(GoldLight)), TuplesKt.to(Float.valueOf(0.78f), Color.box-impl(GoldMid)), TuplesKt.to(Float.valueOf(0.92f), Color.box-impl(GoldDeep)), TuplesKt.to(Float.valueOf(1.0f), Color.box-impl(GoldDeep))}, center);
        DrawScope.drawCircle-V9BoPsw$default(drawScope, metal, ringRadius, 0L, 0.0f, new Stroke(ringStroke, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), 0, (PathEffect) null, 26, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 108, (Object) null);
        DrawScope.drawCircle-VaOC9Bg$default(drawScope, Color.copy-wmQWz5c$default(GoldDark, 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), ringRadius - (ringStroke * 0.55f), 0L, 0.0f, new Stroke(w * 0.0055f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 108, (Object) null);
        DrawScope.drawCircle-VaOC9Bg$default(drawScope, Color.copy-wmQWz5c$default(GoldDark, 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null), ringRadius + (ringStroke * 0.55f), 0L, 0.0f, new Stroke(w * 0.0055f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 108, (Object) null);
        Brush brush = Brush.Companion.linearGradient-mHitzGk$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(Color.Companion.getTransparent-0d7_KjU()), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.24f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())}), 0L, 0L, 0, 14, (Object) null);
        float x$iv2 = Float.intBitsToFloat((int) (center >> 32)) - ringRadius;
        float y$iv2 = Float.intBitsToFloat((int) center) - ringRadius;
        long v1$iv$iv2 = Float.floatToRawIntBits(x$iv2);
        long v2$iv$iv2 = Float.floatToRawIntBits(y$iv2);
        long j = Offset.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L));
        float width$iv = ringRadius * 2.0f;
        float height$iv = ringRadius * 2.0f;
        long v1$iv$iv3 = Float.floatToRawIntBits(width$iv);
        long v2$iv$iv3 = Float.floatToRawIntBits(height$iv);
        DrawScope.drawArc-illE91I$default(drawScope, brush, 305.0f, drawScope, false, j, Size.constructor-impl((v1$iv$iv3 << 32) | (v2$iv$iv3 & 4294967295L)), 0.0f, new Stroke(ringStroke * 0.55f, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), 0, (PathEffect) null, 26, (DefaultConstructorMarker) null), (ColorFilter) null, BlendMode.Companion.getScreen-0nO6VwU(), 320, (Object) null);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (center >> 32)) - ringRadius;
        float sx = fIntBitsToFloat + (((Float.intBitsToFloat((int) (drawScope >> 32)) + ringRadius) - fIntBitsToFloat) * shimmerT);
        Brush.Companion companion = Brush.Companion;
        List listListOf = CollectionsKt.listOf(new Color[]{Color.box-impl(Color.Companion.getTransparent-0d7_KjU()), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())});
        float x$iv3 = sx - (ringRadius * 0.9f);
        float y$iv3 = Float.intBitsToFloat((int) center) - ringRadius;
        long v1$iv$iv4 = Float.floatToRawIntBits(x$iv3);
        long v2$iv$iv4 = Float.floatToRawIntBits(y$iv3);
        long j2 = Offset.constructor-impl((v1$iv$iv4 << 32) | (v2$iv$iv4 & 4294967295L));
        float x$iv4 = sx + (ringRadius * 0.9f);
        float y$iv4 = Float.intBitsToFloat((int) center) + ringRadius;
        long v1$iv$iv5 = Float.floatToRawIntBits(x$iv4);
        long v2$iv$iv5 = Float.floatToRawIntBits(y$iv4);
        Brush shimmer = Brush.Companion.linearGradient-mHitzGk$default(companion, listListOf, j2, Offset.constructor-impl((v1$iv$iv5 << 32) | (v2$iv$iv5 & 4294967295L)), 0, 8, (Object) null);
        DrawScope.drawCircle-V9BoPsw$default(drawScope, shimmer, ringRadius, 0L, 0.0f, new Stroke(ringStroke * 0.95f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, BlendMode.Companion.getScreen-0nO6VwU(), 44, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v66, types: [androidx.compose.ui.graphics.Brush$Companion, long] */
    /* JADX WARN: Type inference failed for: r0v90, types: [float, long] */
    /* JADX WARN: Type inference failed for: r1v64, types: [androidx.compose.ui.geometry.Rect, androidx.compose.ui.graphics.drawscope.DrawScope, float, long] */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v48 androidx.compose.ui.geometry.Rect, still in use, count: 1, list:
          (r0v48 androidx.compose.ui.geometry.Rect) from 0x0583: INVOKE (r1v83 androidx.compose.ui.geometry.RoundRect) = (r0v48 androidx.compose.ui.geometry.Rect), (r2v87 long) STATIC call: androidx.compose.ui.geometry.RoundRectKt.RoundRect-sniSvfs(androidx.compose.ui.geometry.Rect, long):androidx.compose.ui.geometry.RoundRect (LINE:9177)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:59)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:463)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:97)
        */
    private static final kotlin.Unit LegacyGoldFrame$lambda$1$0(androidx.compose.runtime.State r20, java.util.List r21, androidx.compose.ui.graphics.drawscope.DrawScope r22) {
        /*
            Method dump skipped, instruction units count: 3829
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.ui.components.common.LegacyGoldFrameKt.LegacyGoldFrame$lambda$1$0(androidx.compose.runtime.State, java.util.List, androidx.compose.ui.graphics.drawscope.DrawScope):kotlin.Unit");
    }
}
