/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.CanvasKt
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.geometry.CornerRadius
 *  androidx.compose.ui.geometry.Offset
 *  androidx.compose.ui.geometry.Rect
 *  androidx.compose.ui.geometry.RoundRect
 *  androidx.compose.ui.geometry.RoundRectKt
 *  androidx.compose.ui.geometry.Size
 *  androidx.compose.ui.graphics.BlendMode
 *  androidx.compose.ui.graphics.Brush
 *  androidx.compose.ui.graphics.Brush$Companion
 *  androidx.compose.ui.graphics.ClipOp
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.Path
 *  androidx.compose.ui.graphics.Path_nonAndroidKt
 *  androidx.compose.ui.graphics.StrokeCap
 *  androidx.compose.ui.graphics.drawscope.DrawContext
 *  androidx.compose.ui.graphics.drawscope.DrawScope
 *  androidx.compose.ui.graphics.drawscope.DrawStyle
 *  androidx.compose.ui.graphics.drawscope.DrawTransform
 *  androidx.compose.ui.graphics.drawscope.Stroke
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.random.Random
 *  kotlin.random.RandomKt
 */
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
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.geometry.RoundRectKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.Path_nonAndroidKt;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.DrawTransform;
import androidx.compose.ui.graphics.drawscope.Stroke;
import com.darkdeveloper.kawaiianimes.ui.components.common.PremiumParticle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.random.RandomKt;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000F\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\u001a5\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0001b\u0002\b\u0010b\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u00a2\u0006\u0002\u0010\u000f\u001a;\u0010\u0014\u001a\u00020\t*\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\b\u001c\u0010\u001d\u001aC\u0010\u001e\u001a\u00020\t*\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\b \u0010!\u001a;\u0010\"\u001a\u00020\t*\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\b#\u0010\u001d\u001a#\u0010$\u001a\u00020\t*\u00020\u00152\u0006\u0010%\u001a\u00020\u00172\u0006\u0010&\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\b'\u0010(\u001aQ\u0010)\u001a\u00020\t*\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u000e2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+2\u0006\u0010-\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\b/\u00100\u001a3\u00101\u001a\u00020\t*\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u00102\u001a\u00020\u000e2\u0006\u00103\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\b4\u00105\u001a \u00106\u001a\u00020\u000e2\u0006\u00107\u001a\u00020\u000e2\u0006\u00108\u001a\u00020\u000e2\u0006\u00109\u001a\u00020\u000eH\u0002\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0004\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0005\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0006\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0007\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\u00a8\u0006:"}, d2={"GoldLight", "Landroidx/compose/ui/graphics/Color;", "J", "GoldMid", "GoldDeep", "GoldDark", "DiamondCyan", "CyanDeep", "LegacyGoldFrame", "", "modifier", "Landroidx/compose/ui/Modifier;", "phase", "Landroidx/compose/runtime/State;", "", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/State;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "drawGlow", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "center", "Landroidx/compose/ui/geometry/Offset;", "ringRadius", "ringStroke", "w", "glowPulse", "drawGlow-EPk0efs", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JFFFF)V", "drawPremiumRing", "shimmerT", "drawPremiumRing-60JtlcE", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JFFFFF)V", "drawCrown", "drawCrown-EPk0efs", "drawGem", "pos", "s", "drawGem-d-4ec7I", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JF)V", "drawParticles", "particles", "", "Lcom/darkdeveloper/kawaiianimes/ui/components/common/PremiumParticle;", "orbitRot", "twinkleT", "drawParticles-waEh7B4", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JFFFLjava/util/List;FF)V", "drawTrail", "radius", "t", "drawTrail-YqVAtuI", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JFFF)V", "lerp", "start", "end", "fraction", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nLegacyGoldFrame.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LegacyGoldFrame.kt\ncom/darkdeveloper/kawaiianimes/ui/components/common/LegacyGoldFrameKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 8 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 9 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n+ 10 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 11 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,382:1\n1047#2,3:383\n1050#2,3:387\n1047#2,6:390\n1#3:386\n65#4:396\n69#4:399\n65#4:405\n69#4:408\n65#4:418\n69#4:421\n69#4:428\n69#4:435\n65#4:438\n65#4:441\n65#4:449\n65#4:452\n65#4:455\n65#4:458\n65#4:465\n65#4:486\n65#4:497\n65#4:512\n65#4:519\n65#4:526\n65#4:533\n69#4:536\n65#4:538\n69#4:541\n65#4:543\n69#4:546\n65#4:548\n69#4:551\n65#4:553\n69#4:556\n65#4:562\n69#4:565\n65#4:571\n69#4:574\n65#4:592\n69#4:595\n65#4:619\n69#4:622\n60#5:397\n70#5:400\n53#5,3:402\n60#5:406\n70#5:409\n53#5,3:411\n53#5,3:415\n60#5:419\n70#5:422\n53#5,3:425\n70#5:429\n53#5,3:432\n70#5:436\n60#5:439\n60#5:442\n53#5,3:446\n60#5:450\n60#5:453\n60#5:456\n60#5:459\n53#5,3:462\n60#5:466\n53#5,3:469\n60#5:487\n53#5,3:490\n53#5,3:494\n60#5:498\n53#5,3:501\n53#5,3:505\n60#5:513\n53#5,3:516\n60#5:520\n53#5,3:523\n60#5:527\n53#5,3:530\n60#5:534\n70#5:537\n60#5:539\n70#5:542\n60#5:544\n70#5:547\n60#5:549\n70#5:552\n60#5:554\n70#5:557\n53#5,3:559\n60#5:563\n70#5:566\n53#5,3:568\n60#5:572\n70#5:575\n53#5,3:577\n60#5:593\n70#5:596\n53#5,3:599\n53#5,3:603\n53#5,3:607\n53#5,3:611\n60#5:620\n70#5:623\n53#5,3:625\n53#5,3:629\n23#6:398\n23#6:407\n23#6:420\n23#6:423\n23#6:430\n23#6:437\n23#6:440\n23#6:443\n23#6:451\n23#6:454\n23#6:457\n23#6:460\n23#6:467\n23#6:488\n23#6:499\n23#6:514\n23#6:521\n23#6:528\n23#6:535\n23#6:540\n23#6:545\n23#6:550\n23#6:555\n23#6:564\n23#6:573\n23#6:594\n23#6:597\n23#6:621\n30#7:401\n30#7:410\n30#7:424\n30#7:431\n30#7:461\n30#7:468\n30#7:489\n30#7:493\n30#7:500\n30#7:515\n30#7:522\n30#7:529\n30#7:558\n30#7:567\n30#7:576\n30#7:598\n30#7:602\n30#7:606\n30#7:610\n30#7:624\n33#8:414\n33#8:504\n33#8:628\n34#9,2:444\n231#10,5:472\n260#10,9:477\n270#10,4:508\n145#10:580\n260#10,9:581\n270#10,4:615\n2208#11,2:590\n2210#11:614\n*S KotlinDebug\n*F\n+ 1 LegacyGoldFrame.kt\ncom/darkdeveloper/kawaiianimes/ui/components/common/LegacyGoldFrameKt\n*L\n36#1:383,3\n36#1:387,3\n41#1:390,6\n91#1:396\n91#1:399\n132#1:405\n132#1:408\n139#1:418\n142#1:421\n143#1:428\n165#1:435\n171#1:438\n173#1:441\n201#1:449\n202#1:452\n203#1:455\n219#1:458\n220#1:465\n233#1:486\n241#1:497\n250#1:512\n251#1:519\n252#1:526\n263#1:533\n263#1:536\n264#1:538\n264#1:541\n265#1:543\n265#1:546\n266#1:548\n266#1:551\n272#1:553\n272#1:556\n273#1:562\n273#1:565\n282#1:571\n282#1:574\n310#1:592\n311#1:595\n372#1:619\n372#1:622\n91#1:397\n91#1:400\n91#1:402,3\n132#1:406\n132#1:409\n132#1:411,3\n133#1:415,3\n139#1:419\n142#1:422\n142#1:425,3\n143#1:429\n143#1:432,3\n165#1:436\n171#1:439\n173#1:442\n177#1:446,3\n201#1:450\n202#1:453\n203#1:456\n219#1:459\n219#1:462,3\n220#1:466\n220#1:469,3\n233#1:487\n236#1:490,3\n237#1:494,3\n241#1:498\n241#1:501,3\n242#1:505,3\n250#1:513\n250#1:516,3\n251#1:520\n251#1:523,3\n252#1:527\n252#1:530,3\n263#1:534\n263#1:537\n264#1:539\n264#1:542\n265#1:544\n265#1:547\n266#1:549\n266#1:552\n272#1:554\n272#1:557\n272#1:559,3\n273#1:563\n273#1:566\n273#1:568,3\n282#1:572\n282#1:575\n282#1:577,3\n310#1:593\n311#1:596\n324#1:599,3\n330#1:603,3\n338#1:607,3\n343#1:611,3\n372#1:620\n372#1:623\n372#1:625,3\n373#1:629,3\n91#1:398\n132#1:407\n139#1:420\n142#1:423\n143#1:430\n165#1:437\n171#1:440\n173#1:443\n201#1:451\n202#1:454\n203#1:457\n219#1:460\n220#1:467\n233#1:488\n241#1:499\n250#1:514\n251#1:521\n252#1:528\n263#1:535\n264#1:540\n265#1:545\n266#1:550\n272#1:555\n273#1:564\n282#1:573\n310#1:594\n311#1:597\n372#1:621\n91#1:401\n132#1:410\n142#1:424\n143#1:431\n219#1:461\n220#1:468\n236#1:489\n237#1:493\n241#1:500\n250#1:515\n251#1:522\n252#1:529\n272#1:558\n273#1:567\n282#1:576\n324#1:598\n330#1:602\n338#1:606\n343#1:610\n372#1:624\n133#1:414\n242#1:504\n373#1:628\n177#1:444,2\n232#1:472,5\n232#1:477,9\n232#1:508,4\n306#1:580\n306#1:581,9\n306#1:615,4\n307#1:590,2\n307#1:614\n*E\n"})
public final class LegacyGoldFrameKt {
    private static final long GoldLight = ColorKt.Color((long)4294963640L);
    private static final long GoldMid = ColorKt.Color((long)4294953290L);
    private static final long GoldDeep = ColorKt.Color((long)4292911386L);
    private static final long GoldDark = ColorKt.Color((long)4282000396L);
    private static final long DiamondCyan = ColorKt.Color((long)4286573055L);
    private static final long CyanDeep = ColorKt.Color((long)4278234305L);

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=248629813, startOffset=1340, endOffset=2411)
    public static final void LegacyGoldFrame(Modifier modifier, State<Float> phase, Composer $composer, int $changed) {
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)modifier, (String)"modifier");
        Intrinsics.checkNotNullParameter(phase, (String)"phase");
        $composer = $composer.startRestartGroup(248629813);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)modifier) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(phase) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            Object object;
            Object object2;
            List value$iv;
            Composer $this$cache$iv;
            Object it$iv2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)248629813, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.common.LegacyGoldFrame (LegacyGoldFrame.kt:34)");
            }
            if ((it$iv2 = ($this$cache$iv = $composer).rememberedValue()) == Composer.Companion.getEmpty()) {
                Random rnd = RandomKt.Random((int)1337);
                ArrayList<PremiumParticle> arrayList = new ArrayList<PremiumParticle>(12);
                for (int it$iv2 = 0; it$iv2 < 12; ++it$iv2) {
                    ArrayList<PremiumParticle> arrayList2 = arrayList;
                    arrayList2.add(new PremiumParticle(rnd.nextFloat() * 360.0f, 1.0f + rnd.nextFloat() * 0.6f, 0.75f + rnd.nextFloat() * 1.1f, rnd.nextFloat()));
                }
                value$iv = arrayList;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv2;
            }
            List particles = value$iv = (List)object2;
            Modifier modifier2 = modifier;
            $this$cache$iv = $composer;
            boolean invalid$iv = ($dirty & 0x70) == 32 | $composer.changedInstance((Object)particles);
            Object it$iv3 = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv3 == Composer.Companion.getEmpty()) {
                Modifier modifier3;
                modifier2 = modifier3 = modifier2;
                value$iv = arg_0 -> LegacyGoldFrameKt.LegacyGoldFrame$lambda$1$0(phase, particles, arg_0);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv3;
            }
            Function1 function1 = (Function1)object;
            CanvasKt.Canvas((Modifier)modifier2, (Function1)function1, (Composer)$composer, (int)(0xE & $dirty));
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
            Modifier modifier4;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> LegacyGoldFrameKt.LegacyGoldFrame$lambda$2(modifier4, (State)var1_1, (int)var3_3, arg_0, arg_1));
            return;
        }
    }

    private static final void drawGlow-EPk0efs$2bfdcddb(DrawScope $this$drawGlow_u2dEPk0efs, long center, float ringRadius, float ringStroke, float glowPulse) {
        for (int i = 4; i >= 0; --i) {
            float extra = ringStroke * (0.4f + (float)i * 0.35f);
            float alpha = (0.04f + glowPulse * 0.06f) / (float)(i + 1);
            DrawScope.drawCircle-VaOC9Bg$default((DrawScope)$this$drawGlow_u2dEPk0efs, (long)Color.copy-wmQWz5c$default((long)GoldMid, (float)alpha, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)(ringRadius + extra), (long)center, (float)0.0f, null, null, (int)0, (int)120, null);
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final void drawPremiumRing-60JtlcE$53bb85c5(DrawScope $this$drawPremiumRing_u2d60JtlcE, long center, float ringRadius, float ringStroke, float w, float shimmerT) {
        void var3_2;
        DrawScope drawScope;
        void var1_1;
        float val1$iv$iv;
        float x$iv;
        void width$iv;
        void val1$iv$iv2;
        float x$iv2;
        long l;
        void val1$iv$iv322;
        void x$iv3;
        long l2;
        long l3;
        long l4 = l3 = center;
        int n = (int)(l3 >> 32);
        float f = Float.intBitsToFloat(n);
        long l5 = l2 = center;
        int n2 = (int)l2;
        float y$iv322 = Float.intBitsToFloat(n2) + w * 0.01f;
        void var10_11 = x$iv3;
        float val2$iv$iv322 = y$iv322;
        long v1$iv$iv22 = Float.floatToRawIntBits((float)val1$iv$iv322);
        long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv322);
        DrawScope.drawCircle-VaOC9Bg$default((DrawScope)$this$drawPremiumRing_u2d60JtlcE, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.2f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)(ringRadius + ringStroke * 0.6f), (long)Offset.constructor-impl((long)(v1$iv$iv22 << 32 | v2$iv$iv & 0xFFFFFFFFL)), (float)0.0f, null, null, (int)0, (int)120, null);
        Object[] objectArray = new Pair[8];
        Object[] y$iv322 = objectArray;
        objectArray[0] = TuplesKt.to((Object)Float.valueOf(0.0f), (Object)Color.box-impl((long)GoldDeep));
        y$iv322[1] = TuplesKt.to((Object)Float.valueOf(0.12f), (Object)Color.box-impl((long)GoldLight));
        y$iv322[2] = TuplesKt.to((Object)Float.valueOf(0.28f), (Object)Color.box-impl((long)GoldMid));
        y$iv322[3] = TuplesKt.to((Object)Float.valueOf(0.45f), (Object)Color.box-impl((long)GoldDeep));
        y$iv322[4] = TuplesKt.to((Object)Float.valueOf(0.6f), (Object)Color.box-impl((long)GoldLight));
        y$iv322[5] = TuplesKt.to((Object)Float.valueOf(0.78f), (Object)Color.box-impl((long)GoldMid));
        y$iv322[6] = TuplesKt.to((Object)Float.valueOf(0.92f), (Object)Color.box-impl((long)GoldDeep));
        y$iv322[7] = TuplesKt.to((Object)Float.valueOf(1.0f), (Object)Color.box-impl((long)GoldDeep));
        Brush metal = Brush.Companion.sweepGradient-Uv8p0NA((Pair[])y$iv322, center);
        DrawScope.drawCircle-V9BoPsw$default((DrawScope)$this$drawPremiumRing_u2d60JtlcE, (Brush)metal, (float)ringRadius, (long)0L, (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(ringStroke, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), 0, null, 26, null)), null, (int)0, (int)108, null);
        DrawScope.drawCircle-VaOC9Bg$default((DrawScope)$this$drawPremiumRing_u2d60JtlcE, (long)Color.copy-wmQWz5c$default((long)GoldDark, (float)0.5f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)(ringRadius - ringStroke * 0.55f), (long)0L, (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(w * 0.0055f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)108, null);
        DrawScope.drawCircle-VaOC9Bg$default((DrawScope)$this$drawPremiumRing_u2d60JtlcE, (long)Color.copy-wmQWz5c$default((long)GoldDark, (float)0.55f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)(ringRadius + ringStroke * 0.55f), (long)0L, (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(w * 0.0055f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)108, null);
        Color[] colorArray = new Color[3];
        y$iv322 = colorArray;
        colorArray[0] = Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU());
        y$iv322[1] = Color.box-impl((long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.24f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
        y$iv322[2] = Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU());
        long val2$iv$iv322 = y$iv322 = center;
        n2 = (int)(y$iv322 >> 32);
        float y$iv322 = Float.intBitsToFloat(n2) - ringRadius;
        long l6 = l = center;
        int n3 = (int)l;
        float y$iv = Float.intBitsToFloat(n3) - ringRadius;
        void val2$iv$iv322 = x$iv2;
        float val2$iv$iv = y$iv;
        long v1$iv$iv = Float.floatToRawIntBits((float)val1$iv$iv2);
        long v2$iv$iv2 = Float.floatToRawIntBits(val2$iv$iv);
        long l7 = Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv2 & 0xFFFFFFFFL));
        x$iv2 = ringRadius * 2.0f;
        float height$iv = ringRadius * 2.0f;
        val1$iv$iv2 = width$iv;
        val2$iv$iv = height$iv;
        v1$iv$iv = Float.floatToRawIntBits((float)val1$iv$iv2);
        v2$iv$iv2 = Float.floatToRawIntBits(val2$iv$iv);
        DrawScope.drawArc-illE91I$default((DrawScope)$this$drawPremiumRing_u2d60JtlcE, (Brush)Brush.Companion.linearGradient-mHitzGk$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])y$iv322), (long)0L, (long)0L, (int)0, (int)14, null), (float)305.0f, (float)65.0f, (boolean)false, (long)l7, (long)Size.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv2 & 0xFFFFFFFFL)), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(ringStroke * 0.55f, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), 0, null, 26, null)), null, (int)BlendMode.Companion.getScreen-0nO6VwU(), (int)320, null);
        long l8 = height$iv = center;
        n3 = (int)(height$iv >> 32);
        float f2 = Float.intBitsToFloat(n3) - ringRadius;
        l8 = height$iv = center;
        n3 = (int)(height$iv >> 32);
        float f3 = shimmerT;
        float f4 = Float.intBitsToFloat(n3) + ringRadius;
        float f5 = f2;
        float sx = f2 + (f4 - f5) * f3;
        Object[] objectArray2 = new Color[3];
        Object[] val1$iv$iv322 = objectArray2;
        objectArray2[0] = Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU());
        val1$iv$iv322[1] = Color.box-impl((long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.16f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
        val1$iv$iv322[2] = Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU());
        float val1$iv$iv322 = sx - ringRadius * 0.9f;
        v1$iv$iv = val1$iv$iv = center;
        int n4 = (int)val1$iv$iv;
        float y$iv2 = Float.intBitsToFloat(n4) - ringRadius;
        void v1$iv$iv22 = x$iv;
        float val2$iv$iv22 = y$iv2;
        long v1$iv$iv3 = Float.floatToRawIntBits(val1$iv$iv);
        long v2$iv$iv3 = Float.floatToRawIntBits(val2$iv$iv22);
        long l9 = Offset.constructor-impl((long)(v1$iv$iv3 << 32 | v2$iv$iv3 & 0xFFFFFFFFL));
        x$iv = sx + ringRadius * 0.9f;
        void val2$iv$iv22 = y$iv2 = var1_1;
        n4 = (int)y$iv2;
        y$iv = Float.intBitsToFloat(n4) + ringRadius;
        val1$iv$iv = x$iv;
        float val2$iv$iv4 = y$iv;
        v1$iv$iv3 = Float.floatToRawIntBits(val1$iv$iv);
        v2$iv$iv3 = Float.floatToRawIntBits(val2$iv$iv4);
        Brush shimmer = Brush.Companion.linearGradient-mHitzGk$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])val1$iv$iv322), (long)l9, (long)Offset.constructor-impl((long)(v1$iv$iv3 << 32 | v2$iv$iv3 & 0xFFFFFFFFL)), (int)0, (int)8, null);
        DrawScope.drawCircle-V9BoPsw$default((DrawScope)drawScope, (Brush)shimmer, (float)var3_2, (long)0L, (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(ringStroke * 0.95f, 0.0f, 0, 0, null, 30, null)), null, (int)BlendMode.Companion.getScreen-0nO6VwU(), (int)44, null);
    }

    /*
     * WARNING - void declaration
     */
    private static final void drawCrown-EPk0efs(DrawScope $this$drawCrown_u2dEPk0efs, long center, float ringRadius, float ringStroke, float w, float shimmerT) {
        DrawScope drawScope;
        void var1_1;
        void x$iv42;
        void val1$iv$iv522;
        void x$iv32;
        void $this$clipPath_u2dKD09W0M_u24default$iv;
        void val1$iv$iv422;
        void x$iv22;
        Path path;
        void val1$iv$iv22;
        float x$iv;
        Path path2;
        long l;
        float crownW = w * 0.34f;
        float crownH = w * 0.11f;
        long l2 = l = center;
        int n = (int)l;
        float baseY = Float.intBitsToFloat(n) - ringRadius - ringStroke * 0.2f;
        float bandH = crownH * 0.38f;
        float bandTop = baseY - bandH;
        long l3 = l2 = center;
        int n2 = (int)(l2 >> 32);
        int n3 = n2;
        l3 = l2 = center;
        n3 = (int)(l2 >> 32);
        Rect bandRect = new Rect(Float.intBitsToFloat(n2) - crownW * 0.5f, bandTop, Float.intBitsToFloat(n3) + crownW * 0.5f, baseY);
        Path path3 = path2 = Path_nonAndroidKt.Path();
        float y$iv = x$iv = bandH * 0.34f;
        float f = x$iv;
        float val2$iv$iv4222 = y$iv;
        long v1$iv$iv22 = Float.floatToRawIntBits((float)val1$iv$iv22);
        long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv4222);
        Path.addRoundRect$default((Path)path2, (RoundRect)RoundRectKt.RoundRect-sniSvfs((Rect)bandRect, (long)CornerRadius.constructor-impl((long)(v1$iv$iv22 << 32 | v2$iv$iv & 0xFFFFFFFFL))), null, (int)2, null);
        Path bandPath = path2;
        float spikeBaseY = bandTop + bandH * 0.06f;
        long l4 = l3 = center;
        int n4 = (int)(l3 >> 32);
        Path spikeL222 = LegacyGoldFrameKt.drawCrown_EPk0efs$spike(spikeBaseY, crownH, Float.intBitsToFloat(n4) - crownW * 0.26f, bandTop - crownH * 0.62f, crownW * 0.24f);
        long val1$iv$iv22 = x$iv = center;
        int v1$iv$iv22 = (int)(x$iv >> 32);
        Path spikeC = LegacyGoldFrameKt.drawCrown_EPk0efs$spike(spikeBaseY, crownH, Float.intBitsToFloat(v1$iv$iv22), bandTop - crownH * 0.92f, crownW * 0.3f);
        long val2$iv$iv4222 = y$iv = center;
        int n5 = (int)(y$iv >> 32);
        Path spikeR = LegacyGoldFrameKt.drawCrown_EPk0efs$spike(spikeBaseY, crownH, Float.intBitsToFloat(n5) + crownW * 0.26f, bandTop - crownH * 0.62f, crownW * 0.24f);
        Path $this$drawCrown_EPk0efs_u24lambda_u242 = path = Path_nonAndroidKt.Path();
        Path.addPath-Uv8p0NA$default((Path)path, (Path)spikeL222, (long)0L, (int)2, null);
        Path.addPath-Uv8p0NA$default((Path)$this$drawCrown_EPk0efs_u24lambda_u242, (Path)spikeC, (long)0L, (int)2, null);
        Path.addPath-Uv8p0NA$default((Path)$this$drawCrown_EPk0efs_u24lambda_u242, (Path)spikeR, (long)0L, (int)2, null);
        Path.addPath-Uv8p0NA$default((Path)$this$drawCrown_EPk0efs_u24lambda_u242, (Path)bandPath, (long)0L, (int)2, null);
        Path crownPath = path;
        $this$drawCrown_EPk0efs_u24lambda_u242 = Path_nonAndroidKt.Path();
        Object[] val2$iv$iv4222 = $this$drawCrown_EPk0efs_u24lambda_u242;
        Path.addPath-Uv8p0NA$default((Path)$this$drawCrown_EPk0efs_u24lambda_u242, (Path)crownPath, (long)0L, (int)2, null);
        Path shadowPath = $this$drawCrown_EPk0efs_u24lambda_u242;
        DrawScope.drawPath-LG529CI$default((DrawScope)$this$drawCrown_u2dEPk0efs, (Path)shadowPath, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.25f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)0.0f, null, null, (int)0, (int)60, null);
        Object[] objectArray = new Color[3];
        val2$iv$iv4222 = objectArray;
        objectArray[0] = Color.box-impl((long)GoldLight);
        val2$iv$iv4222[1] = Color.box-impl((long)GoldMid);
        val2$iv$iv4222[2] = Color.box-impl((long)GoldDeep);
        long l5 = val2$iv$iv4222 = center;
        int n6 = (int)(val2$iv$iv4222 >> 32);
        float val2$iv$iv4222 = Float.intBitsToFloat(n6) - crownW;
        float y$iv2 = bandTop - crownH;
        void var24_62 = x$iv22;
        float val2$iv$iv = y$iv2;
        long v1$iv$iv32 = Float.floatToRawIntBits((float)val1$iv$iv422);
        long v2$iv$iv2 = Float.floatToRawIntBits(val2$iv$iv);
        long l6 = Offset.constructor-impl((long)(v1$iv$iv32 << 32 | v2$iv$iv2 & 0xFFFFFFFFL));
        long val1$iv$iv422 = x$iv22 = center;
        int v1$iv$iv32 = (int)(x$iv22 >> 32);
        float x$iv22 = Float.intBitsToFloat(v1$iv$iv32) + crownW;
        y$iv2 = baseY;
        float val1$iv$iv422 = x$iv22;
        val2$iv$iv = y$iv2;
        long v1$iv$iv = Float.floatToRawIntBits(val1$iv$iv422);
        v2$iv$iv2 = Float.floatToRawIntBits(val2$iv$iv);
        Brush fill = Brush.Companion.linearGradient-mHitzGk$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])val2$iv$iv4222), (long)l6, (long)Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv2 & 0xFFFFFFFFL)), (int)0, (int)8, null);
        DrawScope.drawPath-GBMwjPU$default((DrawScope)$this$drawCrown_u2dEPk0efs, (Path)crownPath, (Brush)fill, (float)0.0f, null, null, (int)0, (int)60, null);
        DrawScope.drawPath-LG529CI$default((DrawScope)$this$drawCrown_u2dEPk0efs, (Path)crownPath, (long)Color.copy-wmQWz5c$default((long)GoldDark, (float)0.88f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(w * 0.0065f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)52, null);
        DrawScope x$iv5 = $this$drawCrown_u2dEPk0efs;
        Path path$iv = crownPath;
        int clipOp$iv22 = ClipOp.Companion.getIntersect-rtfAjoo();
        void $this$withTransform$iv$iv = $this$clipPath_u2dKD09W0M_u24default$iv;
        DrawContext $this$withTransform_u24lambda_u240$iv$iv = $this$withTransform$iv$iv.getDrawContext();
        long previousSize$iv$iv22 = $this$withTransform_u24lambda_u240$iv$iv.getSize-NH-jbRc();
        $this$withTransform_u24lambda_u240$iv$iv.getCanvas().save();
        try {
            void var3_3;
            float height$iv;
            long l7;
            float val1$iv$iv;
            float y$iv3;
            long l8;
            DrawTransform drawTransform = $this$withTransform_u24lambda_u240$iv$iv.getTransform();
            drawTransform.clipPath-mtrdD-E(path$iv, clipOp$iv22);
            void $this$drawCrown_EPk0efs_u24lambda_u244 = $this$withTransform$iv$iv;
            long l9 = l8 = center;
            int spikeL222 = (int)(l8 >> 32);
            float f2 = Float.intBitsToFloat(spikeL222) - crownW;
            l9 = l8 = center;
            spikeL222 = (int)(l8 >> 32);
            float f3 = shimmerT;
            float spikeL222 = Float.intBitsToFloat(spikeL222) + crownW;
            shimmerT = f2;
            float sx = f2 + (spikeL222 - shimmerT) * f3;
            Object[] objectArray2 = new Color[3];
            Object[] objectArray3 = objectArray2;
            objectArray2[0] = Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU());
            objectArray3[1] = Color.box-impl((long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.34f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
            objectArray3[2] = Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU());
            float f4 = sx - crownW * 0.45f;
            float val2$iv$iv2 = y$iv3 = bandTop - crownH;
            long v1$iv$iv4 = Float.floatToRawIntBits(val1$iv$iv);
            long v2$iv$iv3 = Float.floatToRawIntBits(val2$iv$iv2);
            long l10 = Offset.constructor-impl((long)(v1$iv$iv4 << 32 | v2$iv$iv3 & 0xFFFFFFFFL));
            val1$iv$iv = sx + crownW * 0.45f;
            val2$iv$iv2 = y$iv3 = baseY;
            v1$iv$iv4 = Float.floatToRawIntBits(val1$iv$iv);
            v2$iv$iv3 = Float.floatToRawIntBits(val2$iv$iv2);
            Brush shimmer = Brush.Companion.linearGradient-mHitzGk$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])objectArray3), (long)l10, (long)Offset.constructor-impl((long)(v1$iv$iv4 << 32 | v2$iv$iv3 & 0xFFFFFFFFL)), (int)0, (int)8, null);
            long l11 = l7 = center;
            int n7 = (int)(l7 >> 32);
            val1$iv$iv = Float.intBitsToFloat(n7) - crownW;
            val2$iv$iv2 = y$iv3 = bandTop - crownH;
            v1$iv$iv4 = Float.floatToRawIntBits(val1$iv$iv);
            v2$iv$iv3 = Float.floatToRawIntBits(val2$iv$iv2);
            long l12 = Offset.constructor-impl((long)(v1$iv$iv4 << 32 | v2$iv$iv3 & 0xFFFFFFFFL));
            val1$iv$iv = crownW * 2.0f;
            val2$iv$iv2 = height$iv = crownH * 2.0f;
            v1$iv$iv4 = Float.floatToRawIntBits(val1$iv$iv);
            v2$iv$iv3 = Float.floatToRawIntBits(val2$iv$iv2);
            DrawScope.drawRect-AsUm42w$default((DrawScope)$this$drawCrown_EPk0efs_u24lambda_u244, (Brush)var3_3, (long)l12, (long)Size.constructor-impl((long)(v1$iv$iv4 << 32 | v2$iv$iv3 & 0xFFFFFFFFL)), (float)0.0f, null, null, (int)BlendMode.Companion.getScreen-0nO6VwU(), (int)56, null);
        }
        finally {
            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
            $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv22);
        }
        float gemSize = w * 0.02f;
        float gemY = bandTop + bandH * 0.52f;
        long l13 = clipOp$iv22 = center;
        int previousSize$iv$iv22 = (int)(clipOp$iv22 >> 32);
        float clipOp$iv22 = Float.intBitsToFloat(previousSize$iv$iv22);
        float y$iv4 = gemY;
        void var26_91 = x$iv32;
        float val2$iv$iv3 = y$iv4;
        long v1$iv$iv42 = Float.floatToRawIntBits((float)val1$iv$iv522);
        long v2$iv$iv4 = Float.floatToRawIntBits(val2$iv$iv3);
        LegacyGoldFrameKt.drawGem-d-4ec7I($this$drawCrown_u2dEPk0efs, Offset.constructor-impl((long)(v1$iv$iv42 << 32 | v2$iv$iv4 & 0xFFFFFFFFL)), gemSize);
        long val1$iv$iv522 = x$iv32 = center;
        int v1$iv$iv42 = (int)(x$iv32 >> 32);
        float x$iv32 = Float.intBitsToFloat(v1$iv$iv42) - crownW * 0.28f;
        y$iv4 = gemY;
        float val1$iv$iv522 = x$iv32;
        val2$iv$iv3 = y$iv4;
        long v1$iv$iv52 = Float.floatToRawIntBits(val1$iv$iv522);
        v2$iv$iv4 = Float.floatToRawIntBits(val2$iv$iv3);
        LegacyGoldFrameKt.drawGem-d-4ec7I($this$drawCrown_u2dEPk0efs, Offset.constructor-impl((long)(v1$iv$iv52 << 32 | v2$iv$iv4 & 0xFFFFFFFFL)), gemSize * 0.88f);
        void val1$iv$iv32 = x$iv42 = var1_1;
        int v1$iv$iv52 = (int)(x$iv42 >> 32);
        float x$iv42 = Float.intBitsToFloat(v1$iv$iv52) + crownW * 0.28f;
        y$iv4 = gemY;
        float val1$iv$iv32 = x$iv42;
        val2$iv$iv3 = y$iv4;
        long v1$iv$iv6 = Float.floatToRawIntBits(val1$iv$iv32);
        v2$iv$iv4 = Float.floatToRawIntBits(val2$iv$iv3);
        LegacyGoldFrameKt.drawGem-d-4ec7I(drawScope, Offset.constructor-impl((long)(v1$iv$iv6 << 32 | v2$iv$iv4 & 0xFFFFFFFFL)), gemSize * 0.88f);
    }

    /*
     * WARNING - void declaration
     */
    private static final void drawGem-d-4ec7I(DrawScope $this$drawGem_u2dd_u2d4ec7I, long pos, float s) {
        DrawScope drawScope;
        void var3_2;
        void var1_1;
        long x$iv32;
        void val1$iv$iv322;
        void x$iv22;
        long l;
        long l2;
        Object[] objectArray;
        DrawScope.drawCircle-VaOC9Bg$default((DrawScope)$this$drawGem_u2dd_u2d4ec7I, (long)Color.copy-wmQWz5c$default((long)GoldDark, (float)0.9f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)(s * 1.35f), (long)pos, (float)0.0f, null, null, (int)0, (int)120, null);
        Object[] $this$drawGem_d_4ec7I_u24lambda_u240 = objectArray = Path_nonAndroidKt.Path();
        long l3 = l2 = pos;
        int n = (int)(l2 >> 32);
        int n2 = n;
        l3 = l2 = pos;
        n2 = (int)l2;
        objectArray.moveTo(Float.intBitsToFloat(n), Float.intBitsToFloat(n2) - s);
        l3 = l2 = pos;
        int n3 = (int)(l2 >> 32);
        n2 = n3;
        l3 = l2 = pos;
        n2 = (int)l2;
        $this$drawGem_d_4ec7I_u24lambda_u240.lineTo(Float.intBitsToFloat(n3) + s, Float.intBitsToFloat(n2));
        l3 = l2 = pos;
        int n4 = (int)(l2 >> 32);
        n2 = n4;
        l3 = l2 = pos;
        n2 = (int)l2;
        $this$drawGem_d_4ec7I_u24lambda_u240.lineTo(Float.intBitsToFloat(n4), Float.intBitsToFloat(n2) + s);
        l3 = l2 = pos;
        int n5 = (int)(l2 >> 32);
        n2 = n5;
        l3 = l2 = pos;
        n2 = (int)l2;
        $this$drawGem_d_4ec7I_u24lambda_u240.lineTo(Float.intBitsToFloat(n5) - s, Float.intBitsToFloat(n2));
        $this$drawGem_d_4ec7I_u24lambda_u240.close();
        Object[] d = objectArray;
        Object[] objectArray2 = new Color[3];
        objectArray = objectArray2;
        objectArray2[0] = Color.box-impl((long)Color.Companion.getWhite-0d7_KjU());
        objectArray[1] = Color.box-impl((long)DiamondCyan);
        objectArray[2] = Color.box-impl((long)CyanDeep);
        l2 = l = pos;
        int n6 = (int)(l >> 32);
        float f = Float.intBitsToFloat(n6) - s;
        long l4 = $this$drawGem_d_4ec7I_u24lambda_u240 = pos;
        int n7 = (int)$this$drawGem_d_4ec7I_u24lambda_u240;
        float y$iv = Float.intBitsToFloat(n7) - s;
        void var8_18 = x$iv22;
        float val2$iv$iv22 = y$iv;
        long v1$iv$iv22 = Float.floatToRawIntBits((float)val1$iv$iv322);
        long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv22);
        long l5 = Offset.constructor-impl((long)(v1$iv$iv22 << 32 | v2$iv$iv & 0xFFFFFFFFL));
        long val1$iv$iv322 = x$iv22 = pos;
        int v1$iv$iv22 = (int)(x$iv22 >> 32);
        float x$iv22 = Float.intBitsToFloat(v1$iv$iv22) + s;
        long val2$iv$iv22 = y$iv = pos;
        n7 = (int)y$iv;
        y$iv = Float.intBitsToFloat(n7) + s;
        float val1$iv$iv322 = x$iv22;
        float val2$iv$iv32 = y$iv;
        long v1$iv$iv32 = Float.floatToRawIntBits(val1$iv$iv322);
        v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv32);
        DrawScope.drawPath-GBMwjPU$default((DrawScope)$this$drawGem_u2dd_u2d4ec7I, (Path)d, (Brush)Brush.Companion.linearGradient-mHitzGk$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])objectArray), (long)l5, (long)Offset.constructor-impl((long)(v1$iv$iv32 << 32 | v2$iv$iv & 0xFFFFFFFFL)), (int)0, (int)8, null), (float)0.0f, null, null, (int)0, (int)60, null);
        DrawScope.drawPath-LG529CI$default((DrawScope)$this$drawGem_u2dd_u2d4ec7I, (Path)d, (long)Color.copy-wmQWz5c$default((long)GoldDark, (float)0.9f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(s * 0.18f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)52, null);
        long val1$iv$iv22 = x$iv32 = pos;
        int v1$iv$iv32 = (int)(x$iv32 >> 32);
        float x$iv32 = Float.intBitsToFloat(v1$iv$iv32) - s * 0.22f;
        void val2$iv$iv32 = y$iv = var1_1;
        n7 = (int)y$iv;
        y$iv = Float.intBitsToFloat(n7) - var3_2 * 0.22f;
        float val1$iv$iv22 = x$iv32;
        float val2$iv$iv = y$iv;
        long v1$iv$iv = Float.floatToRawIntBits(val1$iv$iv22);
        v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
        DrawScope.drawCircle-VaOC9Bg$default((DrawScope)drawScope, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.9f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)(s * 0.22f), (long)Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), (float)0.0f, null, null, (int)0, (int)120, null);
    }

    /*
     * WARNING - void declaration
     */
    private static final void drawParticles-waEh7B4(DrawScope $this$drawParticles_u2dwaEh7B4, long center, float ringRadius, float ringStroke, float w, List<PremiumParticle> particles, float orbitRot, float twinkleT) {
        DrawScope $this$rotate_u2dRg1IO4c$iv;
        float baseR = ringRadius + ringStroke * 1.45f;
        ringStroke = orbitRot;
        long pivot$iv2 = center;
        DrawScope $this$withTransform$iv$iv = $this$rotate_u2dRg1IO4c$iv;
        DrawContext $this$withTransform_u24lambda_u240$iv$iv = $this$withTransform$iv$iv.getDrawContext();
        long previousSize$iv$iv = $this$withTransform_u24lambda_u240$iv$iv.getSize-NH-jbRc();
        $this$withTransform_u24lambda_u240$iv$iv.getCanvas().save();
        try {
            void degrees$iv;
            DrawTransform drawTransform = $this$withTransform_u24lambda_u240$iv$iv.getTransform();
            drawTransform.rotate-Uv8p0NA((float)degrees$iv, pivot$iv2);
            Iterable $this$forEachIndexed$iv = particles;
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                float val1$iv$iv;
                float y$iv;
                DrawScope $this$drawParticles_waEh7B4_u24lambda_u240;
                float val1$iv$iv2;
                float y$iv2;
                long l;
                long l2;
                void p;
                int n;
                if ((n = index$iv++) < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                item$iv = (PremiumParticle)item$iv;
                int idx = n;
                double a = (double)p.getAngleDeg() * (Math.PI / 180);
                float r = baseR * p.getRadiusMul();
                long l3 = l2 = center;
                int pivot$iv2 = (int)(l2 >> 32);
                float x = Float.intBitsToFloat(pivot$iv2) + r * (float)Math.cos(a);
                long l4 = l = center;
                pivot$iv2 = (int)l;
                float y = Float.intBitsToFloat(pivot$iv2) + r * (float)Math.sin(a);
                float tw = 0.35f + 0.65f * (0.5f + 0.5f * (float)Math.sin((float)(Math.PI * 2 * (double)(twinkleT + p.getPhase()))));
                float baseSize = w * 0.006f * p.getSizeMul();
                float haloSize = baseSize * 3.2f;
                long coreColor = idx % 3 == 0 ? DiamondCyan : Color.Companion.getWhite-0d7_KjU();
                long haloColor = idx % 3 == 0 ? DiamondCyan : GoldLight;
                float f = haloSize;
                haloSize = x;
                float val2$iv$iv = y$iv2 = y;
                long v1$iv$iv = Float.floatToRawIntBits(val1$iv$iv2);
                long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
                DrawScope.drawCircle-VaOC9Bg$default((DrawScope)$this$drawParticles_waEh7B4_u24lambda_u240, (long)Color.copy-wmQWz5c$default((long)haloColor, (float)(0.18f * tw), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)f, (long)Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), (float)0.0f, null, null, (int)0, (int)120, null);
                val1$iv$iv2 = x;
                val2$iv$iv = y$iv2 = y;
                v1$iv$iv = Float.floatToRawIntBits(val1$iv$iv2);
                v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
                DrawScope.drawCircle-VaOC9Bg$default((DrawScope)$this$drawParticles_waEh7B4_u24lambda_u240, (long)Color.copy-wmQWz5c$default((long)coreColor, (float)(0.8f * tw), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)baseSize, (long)Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), (float)0.0f, null, null, (int)0, (int)120, null);
                if (idx % 5 != 0) continue;
                float len = baseSize * 2.6f;
                val2$iv$iv = x - len;
                float val2$iv$iv2 = y$iv = y;
                long v1$iv$iv2 = Float.floatToRawIntBits(val1$iv$iv);
                long v2$iv$iv2 = Float.floatToRawIntBits(val2$iv$iv2);
                long l5 = Offset.constructor-impl((long)(v1$iv$iv2 << 32 | v2$iv$iv2 & 0xFFFFFFFFL));
                val1$iv$iv = x + len;
                val2$iv$iv2 = y$iv = y;
                v1$iv$iv2 = Float.floatToRawIntBits(val1$iv$iv);
                v2$iv$iv2 = Float.floatToRawIntBits(val2$iv$iv2);
                DrawScope.drawLine-NGM6Ib0$default((DrawScope)$this$drawParticles_waEh7B4_u24lambda_u240, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)(0.35f * tw), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (long)l5, (long)Offset.constructor-impl((long)(v1$iv$iv2 << 32 | v2$iv$iv2 & 0xFFFFFFFFL)), (float)(baseSize * 0.35f), (int)StrokeCap.Companion.getRound-KaPHkGw(), null, (float)0.0f, null, (int)0, (int)480, null);
                val1$iv$iv = x;
                val2$iv$iv2 = y$iv = y - len;
                v1$iv$iv2 = Float.floatToRawIntBits(val1$iv$iv);
                v2$iv$iv2 = Float.floatToRawIntBits(val2$iv$iv2);
                long l6 = Offset.constructor-impl((long)(v1$iv$iv2 << 32 | v2$iv$iv2 & 0xFFFFFFFFL));
                val1$iv$iv = x;
                val2$iv$iv2 = y$iv = y + len;
                v1$iv$iv2 = Float.floatToRawIntBits(val1$iv$iv);
                v2$iv$iv2 = Float.floatToRawIntBits(val2$iv$iv2);
                DrawScope.drawLine-NGM6Ib0$default((DrawScope)$this$drawParticles_waEh7B4_u24lambda_u240, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)(0.28f * tw), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (long)l6, (long)Offset.constructor-impl((long)(v1$iv$iv2 << 32 | v2$iv$iv2 & 0xFFFFFFFFL)), (float)(baseSize * 0.35f), (int)StrokeCap.Companion.getRound-KaPHkGw(), null, (float)0.0f, null, (int)0, (int)480, null);
            }
            return;
        }
        finally {
            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
            $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final void drawTrail-YqVAtuI(DrawScope $this$drawTrail_u2dYqVAtuI, long center, float radius, float t, float w) {
        DrawScope drawScope;
        void width$iv;
        void var3_2;
        void val1$iv$iv;
        float x$iv;
        void var1_1;
        void var8_12;
        long l;
        float startAngle = t * 360.0f;
        Pair[] pairArray = new Pair[3];
        Pair[] pairArray2 = pairArray;
        pairArray[0] = TuplesKt.to((Object)Float.valueOf(0.0f), (Object)Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU()));
        pairArray2[1] = TuplesKt.to((Object)Float.valueOf(0.5f), (Object)Color.box-impl((long)Color.copy-wmQWz5c$default((long)GoldLight, (float)0.1f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)));
        pairArray2[2] = TuplesKt.to((Object)Float.valueOf(1.0f), (Object)Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU()));
        long l2 = l = center;
        int n = (int)(l >> 32);
        float f = Float.intBitsToFloat(n) - radius;
        void var11_14 = var8_12 = var1_1;
        int n2 = (int)var8_12;
        float y$iv = Float.intBitsToFloat(n2) - radius;
        void var10_9 = x$iv;
        float val2$iv$iv = y$iv;
        long v1$iv$iv = Float.floatToRawIntBits((float)val1$iv$iv);
        long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
        long l3 = Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL));
        x$iv = radius * 2.0f;
        void height$iv = var3_2 * 2.0f;
        val1$iv$iv = width$iv;
        val2$iv$iv = height$iv;
        v1$iv$iv = Float.floatToRawIntBits((float)val1$iv$iv);
        v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
        DrawScope.drawArc-illE91I$default((DrawScope)drawScope, (Brush)Brush.Companion.sweepGradient-Uv8p0NA(pairArray2, center), (float)startAngle, (float)50.0f, (boolean)false, (long)l3, (long)Size.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(w * 0.008f, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), 0, null, 26, null)), null, (int)0, (int)832, null);
    }

    /*
     * WARNING - void declaration
     */
    private static final float lerp(float start2, float end, float fraction) {
        void var2_2;
        float f;
        void var1_1;
        return start2 + (var1_1 - f) * var2_2;
    }

    /*
     * WARNING - void declaration
     */
    private static final Path drawCrown_EPk0efs$spike(float spikeBaseY, float crownH, float x, float peakY, float baseWidth) {
        float f;
        void var2_2;
        void var1_1;
        void var3_3;
        Path path;
        float half = baseWidth / 2.0f;
        Path $this$drawCrown_EPk0efs_u24spike_u24lambda_u241 = path = Path_nonAndroidKt.Path();
        path.moveTo(x - half, spikeBaseY);
        $this$drawCrown_EPk0efs_u24spike_u24lambda_u241.cubicTo(x - half * 0.55f, spikeBaseY - crownH * 0.2f, x - half * 0.35f, peakY + crownH * 0.12f, x, peakY);
        $this$drawCrown_EPk0efs_u24spike_u24lambda_u241.cubicTo(x + half * 0.35f, (float)(var3_3 + crownH * 0.12f), x + half * 0.55f, spikeBaseY - var1_1 * 0.2f, (float)(var2_2 + half), f);
        $this$drawCrown_EPk0efs_u24spike_u24lambda_u241.close();
        return path;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit LegacyGoldFrame$lambda$1$0(State $phase, List $particles, DrawScope $this$Canvas) {
        long l;
        long l2;
        void var0_1;
        void var3_5;
        void var2_4;
        void var1_2;
        long l3;
        long l4;
        long l5;
        long l6;
        long l7;
        long l8;
        long l9;
        Path path;
        long l10;
        long l11;
        float f;
        Path path2;
        long l12;
        long l13;
        long l14;
        long l15;
        long l16;
        long l17;
        long l18;
        long l19;
        Intrinsics.checkNotNullParameter((Object)$this$Canvas, (String)"$this$Canvas");
        float t = ((Number)$phase.getValue()).floatValue();
        float w = Size.getMinDimension-impl((long)$this$Canvas.getSize-NH-jbRc());
        float stroke = w * 0.048f;
        float radius = w * 0.275f + stroke / 2.0f - w * 0.002f;
        float pulse = 0.365f + (float)Math.sin((double)(t * 8.0f) * Math.PI) * 0.185f;
        DrawScope drawScope = $this$Canvas;
        float f2 = pulse;
        float f3 = stroke;
        float f4 = radius;
        long l20 = drawScope.getCenter-F1C5BW0();
        DrawScope drawScope2 = drawScope;
        for (int i = 4; i >= 0; --i) {
            float f5 = f3 * (0.4f + (float)i * 0.35f);
            float f6 = (0.04f + f2 * 0.06f) / (float)(i + 1);
            DrawScope.drawCircle-VaOC9Bg$default((DrawScope)drawScope2, (long)Color.copy-wmQWz5c$default((long)GoldMid, (float)f6, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)(f4 + f5), (long)l20, (float)0.0f, null, null, (int)0, (int)120, null);
        }
        DrawScope drawScope3 = $this$Canvas;
        float f7 = t * 12000.0f / 2200.0f % 1.0f;
        f2 = w;
        f3 = stroke;
        f4 = radius;
        l20 = drawScope3.getCenter-F1C5BW0();
        drawScope2 = drawScope3;
        long l21 = l19 = l20;
        int n = (int)(l19 >> 32);
        float f8 = Float.intBitsToFloat(n);
        long l22 = l18 = l20;
        int n2 = (int)l18;
        float f9 = Float.intBitsToFloat(n2) + f2 * 0.01f;
        float f10 = f8;
        float f11 = f9;
        long l23 = Float.floatToRawIntBits(f10);
        long l24 = Float.floatToRawIntBits(f11);
        DrawScope.drawCircle-VaOC9Bg$default((DrawScope)drawScope3, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.2f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)(f4 + f3 * 0.6f), (long)Offset.constructor-impl((long)(l23 << 32 | l24 & 0xFFFFFFFFL)), (float)0.0f, null, null, (int)0, (int)120, null);
        Object[] objectArray = new Pair[8];
        Object[] objectArray2 = objectArray;
        objectArray[0] = TuplesKt.to((Object)Float.valueOf(0.0f), (Object)Color.box-impl((long)GoldDeep));
        objectArray2[1] = TuplesKt.to((Object)Float.valueOf(0.12f), (Object)Color.box-impl((long)GoldLight));
        objectArray2[2] = TuplesKt.to((Object)Float.valueOf(0.28f), (Object)Color.box-impl((long)GoldMid));
        objectArray2[3] = TuplesKt.to((Object)Float.valueOf(0.45f), (Object)Color.box-impl((long)GoldDeep));
        objectArray2[4] = TuplesKt.to((Object)Float.valueOf(0.6f), (Object)Color.box-impl((long)GoldLight));
        objectArray2[5] = TuplesKt.to((Object)Float.valueOf(0.78f), (Object)Color.box-impl((long)GoldMid));
        objectArray2[6] = TuplesKt.to((Object)Float.valueOf(0.92f), (Object)Color.box-impl((long)GoldDeep));
        objectArray2[7] = TuplesKt.to((Object)Float.valueOf(1.0f), (Object)Color.box-impl((long)GoldDeep));
        Brush brush = Brush.Companion.sweepGradient-Uv8p0NA((Pair[])objectArray2, l20);
        DrawScope.drawCircle-V9BoPsw$default((DrawScope)drawScope2, (Brush)brush, (float)f4, (long)0L, (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(f3, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), 0, null, 26, null)), null, (int)0, (int)108, null);
        DrawScope.drawCircle-VaOC9Bg$default((DrawScope)drawScope2, (long)Color.copy-wmQWz5c$default((long)GoldDark, (float)0.5f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)(f4 - f3 * 0.55f), (long)0L, (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(f2 * 0.0055f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)108, null);
        DrawScope.drawCircle-VaOC9Bg$default((DrawScope)drawScope2, (long)Color.copy-wmQWz5c$default((long)GoldDark, (float)0.55f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)(f4 + f3 * 0.55f), (long)0L, (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(f2 * 0.0055f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)108, null);
        Color[] colorArray = new Color[3];
        objectArray2 = colorArray;
        colorArray[0] = Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU());
        objectArray2[1] = Color.box-impl((long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.24f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
        objectArray2[2] = Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU());
        long l25 = l17 = l20;
        n2 = (int)(l17 >> 32);
        float f12 = Float.intBitsToFloat(n2) - f4;
        long l26 = l16 = l20;
        int n3 = (int)l16;
        float f13 = Float.intBitsToFloat(n3) - f4;
        float f14 = f12;
        float f15 = f13;
        long l27 = Float.floatToRawIntBits(f14);
        long l28 = Float.floatToRawIntBits(f15);
        long l29 = Offset.constructor-impl((long)(l27 << 32 | l28 & 0xFFFFFFFFL));
        f12 = f4 * 2.0f;
        f13 = f4 * 2.0f;
        f14 = f12;
        f15 = f13;
        l27 = Float.floatToRawIntBits(f14);
        l28 = Float.floatToRawIntBits(f15);
        DrawScope.drawArc-illE91I$default((DrawScope)drawScope2, (Brush)Brush.Companion.linearGradient-mHitzGk$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])objectArray2), (long)0L, (long)0L, (int)0, (int)14, null), (float)305.0f, (float)65.0f, (boolean)false, (long)l29, (long)Size.constructor-impl((long)(l27 << 32 | l28 & 0xFFFFFFFFL)), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(f3 * 0.55f, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), 0, null, 26, null)), null, (int)BlendMode.Companion.getScreen-0nO6VwU(), (int)320, null);
        long l30 = l15 = l20;
        n3 = (int)(l15 >> 32);
        float f16 = Float.intBitsToFloat(n3) - f4;
        l30 = l15 = l20;
        n3 = (int)(l15 >> 32);
        float f17 = f7;
        float f18 = Float.intBitsToFloat(n3) + f4;
        float f19 = f16;
        f12 = f16 + (f18 - f19) * f17;
        Object[] objectArray3 = new Color[3];
        Object[] objectArray4 = objectArray3;
        objectArray3[0] = Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU());
        objectArray4[1] = Color.box-impl((long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.16f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
        objectArray4[2] = Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU());
        float f20 = f12 - f4 * 0.9f;
        l27 = l14 = l20;
        int n4 = (int)l14;
        float f21 = Float.intBitsToFloat(n4) - f4;
        float f22 = f20;
        float f23 = f21;
        l28 = Float.floatToRawIntBits(f22);
        long l31 = Float.floatToRawIntBits(f23);
        long l32 = Offset.constructor-impl((long)(l28 << 32 | l31 & 0xFFFFFFFFL));
        f20 = f12 + f4 * 0.9f;
        long l33 = l13 = l20;
        n4 = (int)l13;
        float f24 = Float.intBitsToFloat(n4) + f4;
        f22 = f20;
        float f25 = f24;
        l28 = Float.floatToRawIntBits(f22);
        l31 = Float.floatToRawIntBits(f25);
        Brush brush2 = Brush.Companion.linearGradient-mHitzGk$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])objectArray4), (long)l32, (long)Offset.constructor-impl((long)(l28 << 32 | l31 & 0xFFFFFFFFL)), (int)0, (int)8, null);
        DrawScope.drawCircle-V9BoPsw$default((DrawScope)drawScope2, (Brush)brush2, (float)f4, (long)0L, (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(f3 * 0.95f, 0.0f, 0, 0, null, 30, null)), null, (int)BlendMode.Companion.getScreen-0nO6VwU(), (int)44, null);
        DrawScope drawScope4 = $this$Canvas;
        f7 = t * 5.0f % 1.0f;
        f2 = w;
        f3 = stroke;
        f4 = radius;
        l20 = drawScope4.getCenter-F1C5BW0();
        drawScope2 = drawScope4;
        float f26 = f2 * 0.34f;
        float f27 = f2 * 0.11f;
        l30 = l12 = l20;
        n3 = (int)l12;
        f12 = Float.intBitsToFloat(n3) - f4 - f3 * 0.2f;
        float f28 = f27 * 0.38f;
        f20 = f12 - f28;
        long l34 = l30 = l20;
        int n5 = (int)(l30 >> 32);
        int n6 = n5;
        l34 = l30 = l20;
        n6 = (int)(l30 >> 32);
        Rect rect = new Rect(Float.intBitsToFloat(n5) - f26 * 0.5f, f20, Float.intBitsToFloat(n6) + f26 * 0.5f, f12);
        Path path3 = path2 = Path_nonAndroidKt.Path();
        float f29 = f = f28 * 0.34f;
        float f30 = f;
        float f31 = f29;
        long l35 = Float.floatToRawIntBits(f30);
        long l36 = Float.floatToRawIntBits(f31);
        Path.addRoundRect$default((Path)path2, (RoundRect)RoundRectKt.RoundRect-sniSvfs((Rect)rect, (long)CornerRadius.constructor-impl((long)(l35 << 32 | l36 & 0xFFFFFFFFL))), null, (int)2, null);
        Path path4 = path2;
        float f32 = f20 + f28 * 0.06f;
        long l37 = l34 = l20;
        int n7 = (int)(l34 >> 32);
        path3 = LegacyGoldFrameKt.drawCrown_EPk0efs$spike(f32, f27, Float.intBitsToFloat(n7) - f26 * 0.26f, f20 - f27 * 0.62f, f26 * 0.24f);
        long l38 = l11 = l20;
        int n8 = (int)(l11 >> 32);
        Path path5 = LegacyGoldFrameKt.drawCrown_EPk0efs$spike(f32, f27, Float.intBitsToFloat(n8), f20 - f27 * 0.92f, f26 * 0.3f);
        long l39 = l10 = l20;
        int n9 = (int)(l10 >> 32);
        Path path6 = LegacyGoldFrameKt.drawCrown_EPk0efs$spike(f32, f27, Float.intBitsToFloat(n9) + f26 * 0.26f, f20 - f27 * 0.62f, f26 * 0.24f);
        Path path7 = path = Path_nonAndroidKt.Path();
        Path.addPath-Uv8p0NA$default((Path)path, (Path)path3, (long)0L, (int)2, null);
        Path.addPath-Uv8p0NA$default((Path)path7, (Path)path5, (long)0L, (int)2, null);
        Path.addPath-Uv8p0NA$default((Path)path7, (Path)path6, (long)0L, (int)2, null);
        Path.addPath-Uv8p0NA$default((Path)path7, (Path)path4, (long)0L, (int)2, null);
        Path path8 = path;
        path7 = Path_nonAndroidKt.Path();
        Object[] objectArray5 = path7;
        Path.addPath-Uv8p0NA$default((Path)path7, (Path)path8, (long)0L, (int)2, null);
        path = path7;
        DrawScope.drawPath-LG529CI$default((DrawScope)drawScope2, (Path)path, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.25f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)0.0f, null, null, (int)0, (int)60, null);
        Object[] objectArray6 = new Color[3];
        objectArray5 = objectArray6;
        objectArray6[0] = Color.box-impl((long)GoldLight);
        objectArray5[1] = Color.box-impl((long)GoldMid);
        objectArray5[2] = Color.box-impl((long)GoldDeep);
        long l40 = l9 = l20;
        int n10 = (int)(l9 >> 32);
        float f33 = Float.intBitsToFloat(n10) - f26;
        float f34 = f20 - f27;
        float f35 = f33;
        float f36 = f34;
        long l41 = Float.floatToRawIntBits(f35);
        long l42 = Float.floatToRawIntBits(f36);
        long l43 = Offset.constructor-impl((long)(l41 << 32 | l42 & 0xFFFFFFFFL));
        long l44 = l8 = l20;
        int n11 = (int)(l8 >> 32);
        float f37 = Float.intBitsToFloat(n11) + f26;
        f34 = f12;
        float f38 = f37;
        f36 = f34;
        long l45 = Float.floatToRawIntBits(f38);
        l42 = Float.floatToRawIntBits(f36);
        path7 = Brush.Companion.linearGradient-mHitzGk$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])objectArray5), (long)l43, (long)Offset.constructor-impl((long)(l45 << 32 | l42 & 0xFFFFFFFFL)), (int)0, (int)8, null);
        DrawScope.drawPath-GBMwjPU$default((DrawScope)drawScope2, (Path)path8, (Brush)path7, (float)0.0f, null, null, (int)0, (int)60, null);
        DrawScope.drawPath-LG529CI$default((DrawScope)drawScope2, (Path)path8, (long)Color.copy-wmQWz5c$default((long)GoldDark, (float)0.88f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(f2 * 0.0065f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)52, null);
        DrawScope drawScope5 = drawScope2;
        Path path9 = path8;
        n8 = ClipOp.Companion.getIntersect-rtfAjoo();
        Object object = drawScope5;
        DrawContext drawContext = object.getDrawContext();
        l42 = drawContext.getSize-NH-jbRc();
        drawContext.getCanvas().save();
        try {
            long l46;
            long l47;
            DrawTransform drawTransform = drawContext.getTransform();
            drawTransform.clipPath-mtrdD-E(path9, n8);
            DrawScope drawScope6 = object;
            long l48 = l47 = l20;
            int n12 = (int)(l47 >> 32);
            float f39 = Float.intBitsToFloat(n12) - f26;
            l48 = l47 = l20;
            n12 = (int)(l47 >> 32);
            f17 = f7;
            f18 = Float.intBitsToFloat(n12) + f26;
            f19 = f39;
            f3 = f39 + (f18 - f19) * f17;
            Object[] objectArray7 = new Color[3];
            Object[] objectArray8 = objectArray7;
            objectArray7[0] = Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU());
            objectArray8[1] = Color.box-impl((long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.34f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
            objectArray8[2] = Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU());
            float f40 = f3 - f26 * 0.45f;
            float f41 = f20 - f27;
            float f42 = f40;
            float f43 = f41;
            long l49 = Float.floatToRawIntBits(f42);
            l7 = Float.floatToRawIntBits(f43);
            long l50 = Offset.constructor-impl((long)(l49 << 32 | l7 & 0xFFFFFFFFL));
            f40 = f3 + f26 * 0.45f;
            f41 = f12;
            f42 = f40;
            f43 = f41;
            l49 = Float.floatToRawIntBits(f42);
            l7 = Float.floatToRawIntBits(f43);
            Brush brush3 = Brush.Companion.linearGradient-mHitzGk$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])objectArray8), (long)l50, (long)Offset.constructor-impl((long)(l49 << 32 | l7 & 0xFFFFFFFFL)), (int)0, (int)8, null);
            l6 = l46 = l20;
            int n13 = (int)(l46 >> 32);
            f40 = Float.intBitsToFloat(n13) - f26;
            f41 = f20 - f27;
            f42 = f40;
            f43 = f41;
            l49 = Float.floatToRawIntBits(f42);
            l7 = Float.floatToRawIntBits(f43);
            long l51 = Offset.constructor-impl((long)(l49 << 32 | l7 & 0xFFFFFFFFL));
            f40 = f26 * 2.0f;
            f41 = f27 * 2.0f;
            f42 = f40;
            f43 = f41;
            l49 = Float.floatToRawIntBits(f42);
            l7 = Float.floatToRawIntBits(f43);
            DrawScope.drawRect-AsUm42w$default((DrawScope)drawScope6, (Brush)brush3, (long)l51, (long)Size.constructor-impl((long)(l49 << 32 | l7 & 0xFFFFFFFFL)), (float)0.0f, null, null, (int)BlendMode.Companion.getScreen-0nO6VwU(), (int)56, null);
        }
        finally {
            drawContext.getCanvas().restore();
            drawContext.setSize-uvyYCjk(l42);
        }
        float f44 = f2 * 0.02f;
        float f45 = f20 + f28 * 0.52f;
        long l52 = l5 = l20;
        int n14 = (int)(l5 >> 32);
        float f46 = Float.intBitsToFloat(n14);
        f38 = f45;
        float f47 = f46;
        float f48 = f38;
        long l53 = Float.floatToRawIntBits(f47);
        long l54 = Float.floatToRawIntBits(f48);
        LegacyGoldFrameKt.drawGem-d-4ec7I(drawScope2, Offset.constructor-impl((long)(l53 << 32 | l54 & 0xFFFFFFFFL)), f44);
        long l55 = l4 = l20;
        int n15 = (int)(l4 >> 32);
        float f49 = Float.intBitsToFloat(n15) - f26 * 0.28f;
        f38 = f45;
        float f50 = f49;
        f48 = f38;
        long l56 = Float.floatToRawIntBits(f50);
        l54 = Float.floatToRawIntBits(f48);
        LegacyGoldFrameKt.drawGem-d-4ec7I(drawScope2, Offset.constructor-impl((long)(l56 << 32 | l54 & 0xFFFFFFFFL)), f44 * 0.88f);
        long l57 = l3 = l20;
        int n16 = (int)(l3 >> 32);
        float f51 = Float.intBitsToFloat(n16) + f26 * 0.28f;
        f38 = f45;
        float f52 = f51;
        f48 = f38;
        long l58 = Float.floatToRawIntBits(f52);
        l54 = Float.floatToRawIntBits(f48);
        LegacyGoldFrameKt.drawGem-d-4ec7I(drawScope2, Offset.constructor-impl((long)(l58 << 32 | l54 & 0xFFFFFFFFL)), f44 * 0.88f);
        DrawScope drawScope7 = $this$Canvas;
        f27 = t * 12000.0f / 1800.0f % 1.0f;
        f26 = t * 360.0f;
        void var12_47 = var1_2;
        f2 = w;
        float f53 = stroke;
        float f54 = radius;
        l20 = drawScope7.getCenter-F1C5BW0();
        drawScope2 = drawScope7;
        f12 = f54 + f53 * 1.45f;
        DrawScope drawScope8 = drawScope2;
        f20 = f26;
        long l59 = l20;
        path3 = drawScope8;
        path6 = path3.getDrawContext();
        long l60 = path6.getSize-NH-jbRc();
        path6.getCanvas().save();
        try {
            DrawTransform drawTransform = path6.getTransform();
            drawTransform.rotate-Uv8p0NA(f20, l59);
            Path path10 = path3;
            object = (Iterable)var12_47;
            int n17 = 0;
            Iterator iterator = object.iterator();
            while (iterator.hasNext()) {
                long l61;
                long l62;
                int n18;
                Object t2 = iterator.next();
                if ((n18 = n17++) < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                PremiumParticle premiumParticle = (PremiumParticle)t2;
                int n19 = n18;
                double d = (double)premiumParticle.getAngleDeg() * (Math.PI / 180);
                float f55 = f12 * premiumParticle.getRadiusMul();
                long l63 = l62 = l20;
                int n20 = (int)(l62 >> 32);
                float f56 = Float.intBitsToFloat(n20) + f55 * (float)Math.cos(d);
                l7 = l61 = l20;
                int n21 = (int)l61;
                float f57 = Float.intBitsToFloat(n21) + f55 * (float)Math.sin(d);
                float f58 = 0.35f + 0.65f * (0.5f + 0.5f * (float)Math.sin((float)(Math.PI * 2 * (double)(f27 + premiumParticle.getPhase()))));
                float f59 = f2 * 0.006f * premiumParticle.getSizeMul();
                float f60 = f59 * 3.2f;
                l7 = n19 % 3 == 0 ? DiamondCyan : Color.Companion.getWhite-0d7_KjU();
                l6 = n19 % 3 == 0 ? DiamondCyan : GoldLight;
                f53 = f56;
                float f61 = f57;
                float f62 = f53;
                float f63 = f61;
                long l64 = Float.floatToRawIntBits(f62);
                long l65 = Float.floatToRawIntBits(f63);
                DrawScope.drawCircle-VaOC9Bg$default((DrawScope)path10, (long)Color.copy-wmQWz5c$default((long)l6, (float)(0.18f * f58), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)f60, (long)Offset.constructor-impl((long)(l64 << 32 | l65 & 0xFFFFFFFFL)), (float)0.0f, null, null, (int)0, (int)120, null);
                f53 = f56;
                f61 = f57;
                f62 = f53;
                f63 = f61;
                l64 = Float.floatToRawIntBits(f62);
                l65 = Float.floatToRawIntBits(f63);
                DrawScope.drawCircle-VaOC9Bg$default((DrawScope)path10, (long)Color.copy-wmQWz5c$default((long)l7, (float)(0.8f * f58), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)f59, (long)Offset.constructor-impl((long)(l64 << 32 | l65 & 0xFFFFFFFFL)), (float)0.0f, null, null, (int)0, (int)120, null);
                if (n19 % 5 != 0) continue;
                f53 = f59 * 2.6f;
                f61 = f56 - f53;
                float f64 = f57;
                f63 = f61;
                float f65 = f64;
                long l66 = Float.floatToRawIntBits(f63);
                long l67 = Float.floatToRawIntBits(f65);
                long l68 = Offset.constructor-impl((long)(l66 << 32 | l67 & 0xFFFFFFFFL));
                f61 = f56 + f53;
                f64 = f57;
                f63 = f61;
                f65 = f64;
                l66 = Float.floatToRawIntBits(f63);
                l67 = Float.floatToRawIntBits(f65);
                DrawScope.drawLine-NGM6Ib0$default((DrawScope)path10, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)(0.35f * f58), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (long)l68, (long)Offset.constructor-impl((long)(l66 << 32 | l67 & 0xFFFFFFFFL)), (float)(f59 * 0.35f), (int)StrokeCap.Companion.getRound-KaPHkGw(), null, (float)0.0f, null, (int)0, (int)480, null);
                f61 = f56;
                f64 = f57 - f53;
                f63 = f61;
                f65 = f64;
                l66 = Float.floatToRawIntBits(f63);
                l67 = Float.floatToRawIntBits(f65);
                long l69 = Offset.constructor-impl((long)(l66 << 32 | l67 & 0xFFFFFFFFL));
                f61 = f56;
                f64 = f57 + f53;
                f63 = f61;
                f65 = f64;
                l66 = Float.floatToRawIntBits(f63);
                l67 = Float.floatToRawIntBits(f65);
                DrawScope.drawLine-NGM6Ib0$default((DrawScope)path10, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)(0.28f * f58), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (long)l69, (long)Offset.constructor-impl((long)(l66 << 32 | l67 & 0xFFFFFFFFL)), (float)(f59 * 0.35f), (int)StrokeCap.Companion.getRound-KaPHkGw(), null, (float)0.0f, null, (int)0, (int)480, null);
            }
        }
        finally {
            path6.getCanvas().restore();
            path6.setSize-uvyYCjk(l60);
        }
        void v19 = var2_4;
        f2 = var3_5;
        f53 = var0_1 * 12000.0f / 2800.0f % 1.0f;
        f54 = radius + stroke * 0.85f;
        l20 = v19.getCenter-F1C5BW0();
        drawScope2 = v19;
        f26 = f53 * 360.0f;
        Pair[] pairArray = new Pair[3];
        Pair[] pairArray2 = pairArray;
        pairArray[0] = TuplesKt.to((Object)Float.valueOf(0.0f), (Object)Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU()));
        pairArray2[1] = TuplesKt.to((Object)Float.valueOf(0.5f), (Object)Color.box-impl((long)Color.copy-wmQWz5c$default((long)GoldLight, (float)0.1f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)));
        pairArray2[2] = TuplesKt.to((Object)Float.valueOf(1.0f), (Object)Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU()));
        long l70 = l2 = l20;
        int n22 = (int)(l2 >> 32);
        float f66 = Float.intBitsToFloat(n22) - f54;
        l59 = l = l20;
        int n23 = (int)l;
        float f67 = Float.intBitsToFloat(n23) - f54;
        float f68 = f66;
        float f69 = f67;
        long l71 = Float.floatToRawIntBits(f68);
        long l72 = Float.floatToRawIntBits(f69);
        long l73 = Offset.constructor-impl((long)(l71 << 32 | l72 & 0xFFFFFFFFL));
        f66 = f54 * 2.0f;
        f67 = f54 * 2.0f;
        f68 = f66;
        f69 = f67;
        l71 = Float.floatToRawIntBits(f68);
        l72 = Float.floatToRawIntBits(f69);
        DrawScope.drawArc-illE91I$default((DrawScope)drawScope2, (Brush)Brush.Companion.sweepGradient-Uv8p0NA(pairArray2, l20), (float)f26, (float)50.0f, (boolean)false, (long)l73, (long)Size.constructor-impl((long)(l71 << 32 | l72 & 0xFFFFFFFFL)), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(f2 * 0.008f, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), 0, null, 26, null)), null, (int)0, (int)832, null);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit LegacyGoldFrame$lambda$2(Modifier $modifier, State $phase, int $$changed, Composer $composer, int $force) {
        void var2_2;
        void var3_3;
        void var1_1;
        LegacyGoldFrameKt.LegacyGoldFrame($modifier, (State<Float>)var1_1, (Composer)var3_3, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)));
        return Unit.INSTANCE;
    }
}

