/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.ui.geometry.Offset
 *  androidx.compose.ui.geometry.Size
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.Path
 *  androidx.compose.ui.graphics.StrokeCap
 *  androidx.compose.ui.graphics.StrokeJoin
 *  androidx.compose.ui.graphics.drawscope.DrawContext
 *  androidx.compose.ui.graphics.drawscope.DrawScope
 *  androidx.compose.ui.graphics.drawscope.DrawStyle
 *  androidx.compose.ui.graphics.drawscope.DrawTransform
 *  androidx.compose.ui.graphics.drawscope.Stroke
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.components.common;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.StrokeJoin;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.DrawTransform;
import androidx.compose.ui.graphics.drawscope.Stroke;
import com.darkdeveloper.kawaiianimes.ui.components.common.NativeFrameEffect;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000@\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0010\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0002\u001a\u0010\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0002\u001a*\u0010\u0005\u001a\u00020\u0006*\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\rH\u0000\u001aC\u0010\u000e\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\rH\u0002\u00a2\u0006\u0004\b\u0016\u0010\u0017\u001aC\u0010\u0018\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\rH\u0002\u00a2\u0006\u0004\b\u0019\u0010\u0017\u001aC\u0010\u001a\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\rH\u0002\u00a2\u0006\u0004\b\u001e\u0010\u001f\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006 "}, d2={"TURN", "", "cycle", "value", "fade", "drawNewPremiumEffects", "", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "effects", "", "Lcom/darkdeveloper/kawaiianimes/ui/components/common/NativeFrameEffect;", "phase", "path", "Landroidx/compose/ui/graphics/Path;", "drawFrameStreams", "kind", "", "t", "r", "color", "Landroidx/compose/ui/graphics/Color;", "bright", "drawFrameStreams-ulV41r8", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Ljava/lang/String;FFJJLandroidx/compose/ui/graphics/Path;)V", "drawFrameParticles", "drawFrameParticles-ulV41r8", "drawFrameStar", "point", "Landroidx/compose/ui/geometry/Offset;", "alpha", "drawFrameStar-z1G9F38", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JFFJJLandroidx/compose/ui/graphics/Path;)V", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nNewPremiumFrameMotion.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NewPremiumFrameMotion.kt\ncom/darkdeveloper/kawaiianimes/ui/components/common/NewPremiumFrameMotionKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 8 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,182:1\n1#2:183\n124#3,3:184\n145#3:187\n260#3,9:188\n270#3,4:240\n128#3,3:244\n145#3:260\n260#3,9:261\n270#3,4:309\n30#4:197\n30#4:205\n30#4:247\n30#4:251\n30#4:256\n30#4:301\n30#4:305\n30#4:313\n53#5,3:198\n53#5,3:202\n53#5,3:206\n60#5:210\n70#5:213\n60#5:215\n70#5:218\n60#5:220\n70#5:222\n60#5:224\n70#5:226\n60#5:228\n70#5:231\n60#5:233\n70#5:235\n60#5:237\n70#5:239\n53#5,3:248\n53#5,3:252\n53#5,3:257\n60#5:271\n70#5:274\n60#5:276\n70#5:279\n60#5:281\n70#5:283\n60#5:285\n70#5:287\n60#5:289\n70#5:292\n60#5:294\n70#5:296\n60#5:298\n70#5:300\n53#5,3:302\n53#5,3:306\n53#5,3:314\n60#5:318\n70#5:321\n60#5,11:322\n33#6:201\n33#6:255\n65#7:209\n69#7:212\n65#7:214\n69#7:217\n65#7:219\n69#7:221\n65#7:223\n69#7:225\n65#7:227\n69#7:230\n65#7:232\n69#7:234\n65#7:236\n69#7:238\n65#7:270\n69#7:273\n65#7:275\n69#7:278\n65#7:280\n69#7:282\n65#7:284\n69#7:286\n65#7:288\n69#7:291\n65#7:293\n69#7:295\n65#7:297\n69#7:299\n65#7:317\n69#7:320\n23#8:211\n23#8:216\n23#8:229\n23#8:272\n23#8:277\n23#8:290\n23#8:319\n*S KotlinDebug\n*F\n+ 1 NewPremiumFrameMotion.kt\ncom/darkdeveloper/kawaiianimes/ui/components/common/NewPremiumFrameMotionKt\n*L\n42#1:184,3\n43#1:187\n43#1:188,9\n43#1:240,4\n42#1:244,3\n156#1:260\n156#1:261,9\n156#1:309,4\n59#1:197\n73#1:205\n149#1:247\n154#1:251\n155#1:256\n164#1:301\n165#1:305\n176#1:313\n59#1:198,3\n60#1:202,3\n73#1:206,3\n76#1:210\n76#1:213\n77#1:215\n77#1:218\n77#1:220\n77#1:222\n77#1:224\n77#1:226\n78#1:228\n78#1:231\n78#1:233\n78#1:235\n78#1:237\n78#1:239\n149#1:248,3\n154#1:252,3\n155#1:257,3\n159#1:271\n159#1:274\n160#1:276\n160#1:279\n160#1:281\n160#1:283\n160#1:285\n160#1:287\n161#1:289\n161#1:292\n161#1:294\n161#1:296\n161#1:298\n161#1:300\n164#1:302,3\n165#1:306,3\n176#1:314,3\n177#1:318\n177#1:321\n177#1:322,11\n60#1:201\n154#1:255\n76#1:209\n76#1:212\n77#1:214\n77#1:217\n77#1:219\n77#1:221\n77#1:223\n77#1:225\n78#1:227\n78#1:230\n78#1:232\n78#1:234\n78#1:236\n78#1:238\n159#1:270\n159#1:273\n160#1:275\n160#1:278\n160#1:280\n160#1:282\n160#1:284\n160#1:286\n161#1:288\n161#1:291\n161#1:293\n161#1:295\n161#1:297\n161#1:299\n177#1:317\n177#1:320\n76#1:211\n77#1:216\n78#1:229\n159#1:272\n160#1:277\n161#1:290\n177#1:319\n*E\n"})
public final class NewPremiumFrameMotionKt {
    private static final float TURN = (float)Math.PI * 2;

    private static final float cycle(float value) {
        return value % 1.0f;
    }

    private static final float fade(float value) {
        float f;
        float it = (float)Math.sin((double)value * Math.PI);
        return it * f;
    }

    /*
     * Unable to fully structure code
     */
    public static final void drawNewPremiumEffects(DrawScope $this$drawNewPremiumEffects, List<NativeFrameEffect> effects, float phase, Path path) {
        Intrinsics.checkNotNullParameter((Object)$this$drawNewPremiumEffects, (String)"<this>");
        Intrinsics.checkNotNullParameter(effects, (String)"effects");
        Intrinsics.checkNotNullParameter((Object)path, (String)"path");
        var1_3 = var1_3.iterator();
lbl5:
        // 8 sources

        while (var1_3.hasNext()) {
            effect = (NativeFrameEffect)var1_3.next();
            var115_87 = phase + effect.getPhase();
            t = var115_87 % 1.0f;
            r = effect.getRadius();
            color = effect.getColor-0d7_KjU();
            bright = ColorKt.lerp-jxsXWHM((long)color, (long)Color.Companion.getWhite-0d7_KjU(), (float)0.48f);
            var7_13 = $this$drawNewPremiumEffects;
            var12_18 = effect.getX();
            top$iv = effect.getY();
            $this$translate$iv.getDrawContext().getTransform().translate((float)left$iv, top$iv);
            try {
                var14_20 = $this$translate$iv;
                var15_21 = effect.getAngle();
                pivot$iv = Offset.Companion.getZero-F1C5BW0();
                $this$withTransform$iv$iv = $this$rotate_u2dRg1IO4c$iv;
                $this$withTransform_u24lambda_u240$iv$iv = $this$withTransform$iv$iv.getDrawContext();
                previousSize$iv$iv = $this$withTransform_u24lambda_u240$iv$iv.getSize-NH-jbRc();
                $this$withTransform_u24lambda_u240$iv$iv.getCanvas().save();
                try {
                    var17_26 = $this$withTransform_u24lambda_u240$iv$iv.getTransform();
                    var17_26.rotate-Uv8p0NA((float)degrees$iv, pivot$iv);
                    $this$drawNewPremiumEffects_u24lambda_u240_u240 = $this$withTransform$iv$iv;
                    var15_22 = effect.getKind();
                    tmp = -1;
                    switch (var15_22.hashCode()) {
                        case -849452419: {
                            if (var15_22.equals("firefly")) {
                                tmp = 1;
                            }
                            break;
                        }
                        case 96620263: {
                            if (var15_22.equals("ember")) {
                                tmp = 1;
                            }
                            break;
                        }
                        case 1047561014: {
                            if (var15_22.equals("crystal")) {
                                tmp = 1;
                            }
                            break;
                        }
                        case 104422: {
                            if (var15_22.equals("ink")) {
                                tmp = 1;
                            }
                            break;
                        }
                        case 3317598: {
                            if (var15_22.equals("leaf")) {
                                tmp = 1;
                            }
                            break;
                        }
                        case -991674327: {
                            if (var15_22.equals("petals")) {
                                tmp = 1;
                            }
                            break;
                        }
                        case 3642105: {
                            if (var15_22.equals("wave")) {
                                tmp = 2;
                            }
                            break;
                        }
                        case 3005795: {
                            if (var15_22.equals("aura")) {
                                tmp = 2;
                            }
                            break;
                        }
                        case 99151942: {
                            if (var15_22.equals("heart")) {
                                tmp = 3;
                            }
                            break;
                        }
                        case 98444522: {
                            if (var15_22.equals("glint")) {
                                tmp = 4;
                            }
                            break;
                        }
                        case 109638365: {
                            if (var15_22.equals("spark")) {
                                tmp = 2;
                            }
                            break;
                        }
                        case 107027353: {
                            if (var15_22.equals("pulse")) {
                                tmp = 5;
                            }
                            break;
                        }
                        case 109760848: {
                            if (var15_22.equals("steam")) {
                                tmp = 2;
                            }
                            break;
                        }
                        case 106004554: {
                            if (var15_22.equals("orbit")) {
                                tmp = 5;
                            }
                            break;
                        }
                        case 3075986: {
                            if (var15_22.equals("dash")) {
                                tmp = 2;
                            }
                            break;
                        }
                        case 2061464833: {
                            if (var15_22.equals("shimmer")) {
                                tmp = 5;
                            }
                            break;
                        }
                    }
                    switch (tmp) {
                        case 2: {
                            var67_48 = path;
                            var65_47 = bright;
                            var63_46 = color;
                            color = r;
                            r = t;
                            t = effect.getKind();
                            effect = $this$drawNewPremiumEffects_u24lambda_u240_u240;
                            var68_49 = Intrinsics.areEqual((Object)t, (Object)"spark") != false || Intrinsics.areEqual((Object)t, (Object)"dash") != false ? 3.0f : 2.0f;
                            for (var70_51 = 0; var70_51 < 3; ++var70_51) {
                                var71_52 = var70_51;
                                var115_87 = r * var68_49 + (float)var71_52 / 3.0f;
                                var73_54 = var115_87 % 1.0f;
                                var74_55 = NewPremiumFrameMotionKt.fade(var73_54);
                                var75_56 = (float)(var71_52 - 1) * color * 0.28f + (float)Math.sin(var73_54 * 6.2831855f) * color * 0.14f;
                                var76_57 = (var73_54 - 0.5f) * color * 1.2f;
                                var67_48.reset();
                                var77_58 = t;
                                switch (var77_58.hashCode()) {
                                    case 109638365: {
                                        if (!var77_58.equals("spark")) {
                                            ** break;
                                        }
                                        ** GOTO lbl150
                                    }
                                    case 109760848: {
                                        if (var77_58.equals("steam")) break;
                                        ** break;
                                    }
                                    case 3642105: {
                                        if (!var77_58.equals("wave")) ** break;
                                        var67_48.moveTo(var76_57 - color * 1.1f, var75_56 + color * 0.23f);
                                        var67_48.cubicTo(var76_57 - color * 0.66f, var75_56 - color * 0.65f, var76_57 - color * 0.2f, var75_56 - color * 0.38f, var76_57, var75_56);
                                        var67_48.cubicTo(var76_57 + color * 0.28f, var75_56 + color * 0.42f, var76_57 + color * 0.69f, var75_56 + color * 0.38f, var76_57 + color * 1.09f, var75_56 - color * 0.34f);
                                        ** GOTO lbl159
                                    }
                                }
                                var78_62 = var73_54 * color * 1.8f;
                                var67_48.moveTo(var76_57 * 0.9f, color * 0.7f - var78_62);
                                var67_48.cubicTo(var76_57 - color * 0.68f, color * 0.2f - var78_62, var76_57 + color * 0.56f, -color * 0.12f - var78_62, var76_57, -color * 0.55f - var78_62);
                                ** GOTO lbl159
lbl150:
                                // 1 sources

                                var67_48.moveTo(var76_57 - color, var75_56 + color * 0.2f);
                                var67_48.lineTo(var76_57 - color * 0.35f, var75_56 - color * 0.27f);
                                var67_48.lineTo(var76_57 - color * 0.08f, var75_56 + color * 0.17f);
                                var67_48.lineTo(var76_57 + color * 0.36f, var75_56 - color * 0.35f);
                                var67_48.lineTo(var76_57 + color * 0.97f, var75_56 - color * 0.12f);
                                ** GOTO lbl159
lbl156:
                                // 4 sources

                                var78_62 = Intrinsics.areEqual((Object)t, (Object)"dash") != false ? 0.22f : 0.72f;
                                var67_48.moveTo(var76_57 - color * 1.12f, var75_56 + color * 0.24f);
                                var67_48.cubicTo(var76_57 - color * 0.41f, var75_56 + color * var78_62, var76_57 + color * 0.3f, var75_56 - color * var78_62, var76_57 + color * 1.03f, var75_56 - color * 0.34f);
lbl159:
                                // 4 sources

                                var77_59 = color * (Intrinsics.areEqual((Object)t, (Object)"aura") != false || Intrinsics.areEqual((Object)t, (Object)"wave") != false ? 0.155f : 0.105f);
                                DrawScope.drawPath-LG529CI$default((DrawScope)effect, (Path)var67_48, (long)Color.copy-wmQWz5c$default((long)var63_46, (float)(var74_55 * 0.26f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(var77_59 * 3.2f, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), StrokeJoin.Companion.getRound-LxFBmk8(), null, 18, null)), null, (int)0, (int)52, null);
                                DrawScope.drawPath-LG529CI$default((DrawScope)effect, (Path)var67_48, (long)Color.copy-wmQWz5c$default((long)var63_46, (float)(var74_55 * 0.69f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(var77_59 * 1.8f, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), StrokeJoin.Companion.getRound-LxFBmk8(), null, 18, null)), null, (int)0, (int)52, null);
                                DrawScope.drawPath-LG529CI$default((DrawScope)effect, (Path)var67_48, (long)Color.copy-wmQWz5c$default((long)var65_47, (float)(var74_55 * 0.93f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(var77_59, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), StrokeJoin.Companion.getRound-LxFBmk8(), null, 18, null)), null, (int)0, (int)52, null);
                            }
                            ** break;
                        }
                        case 1: {
                            var67_48 = path;
                            var65_47 = bright;
                            var63_46 = color;
                            color = r;
                            r = t;
                            t = effect.getKind();
                            effect = $this$drawNewPremiumEffects_u24lambda_u240_u240;
                            block50: for (var69_50 = 0; var69_50 < 7; ++var69_50) {
                                var70_51 = var69_50;
                                var115_87 = r + (float)var70_51 / 7.0f;
                                var72_53 = var115_87 % 1.0f;
                                var73_54 = NewPremiumFrameMotionKt.fade(var72_53);
                                var74_55 = (float)Math.sin(var72_53 * 6.2831855f + (float)var70_51 * 2.1f);
                                var75_56 = Intrinsics.areEqual((Object)t, (Object)"ember") != false || Intrinsics.areEqual((Object)t, (Object)"firefly") != false ? -1.0f : 1.0f;
                                var76_57 = var74_55 * color * 0.9f;
                                var77_60 = var75_56 * (var72_53 - 0.46f) * color * 2.9f;
                                var79_63 = var76_57;
                                var80_64 = var77_60;
                                var82_66 = Float.floatToRawIntBits(var79_63);
                                var84_67 = Float.floatToRawIntBits(var80_64);
                                var86_68 = Offset.constructor-impl((long)(var82_66 << 32 | var84_67 & 0xFFFFFFFFL));
                                var76_57 = color * (0.1f + (float)(var70_51 % 3) * 0.055f);
                                tmp = -1;
                                switch (t.hashCode()) {
                                    case -849452419: {
                                        if (t.equals("firefly")) {
                                            tmp = 1;
                                        }
                                        break;
                                    }
                                    case 1047561014: {
                                        if (t.equals("crystal")) {
                                            tmp = 1;
                                        }
                                        break;
                                    }
                                    case 104422: {
                                        if (t.equals("ink")) {
                                            tmp = 2;
                                        }
                                        break;
                                    }
                                }
                                switch (tmp) {
                                    case 1: {
                                        NewPremiumFrameMotionKt.drawFrameStar-z1G9F38((DrawScope)effect, var86_68, var76_57, var73_54, var63_46, var65_47, var67_48);
                                        continue block50;
                                    }
                                    case 2: {
                                        var77_60 = var76_57;
                                        var78_62 = var76_57 * 0.64f;
                                        var80_64 = var77_60;
                                        var81_65 = var78_62;
                                        var89_70 = Float.floatToRawIntBits(var80_64);
                                        var91_71 = Float.floatToRawIntBits(var81_65);
                                        v0 = Offset.minus-MK-Hz9U((long)var86_68, (long)Offset.constructor-impl((long)(var89_70 << 32 | var91_71 & 0xFFFFFFFFL)));
                                        var77_60 = var76_57 * 2.0f;
                                        var78_62 = var76_57 * 1.28f;
                                        var80_64 = var77_60;
                                        var81_65 = var78_62;
                                        var89_70 = Float.floatToRawIntBits(var80_64);
                                        var91_71 = Float.floatToRawIntBits(var81_65);
                                        DrawScope.drawOval-n-J9OG0$default((DrawScope)effect, (long)Color.copy-wmQWz5c$default((long)var63_46, (float)(var73_54 * 0.75f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (long)v0, (long)Size.constructor-impl((long)(var89_70 << 32 | var91_71 & 0xFFFFFFFFL)), (float)0.0f, null, null, (int)0, (int)120, null);
                                        var77_60 = var76_57;
                                        var78_62 = -var76_57;
                                        var80_64 = var77_60;
                                        var81_65 = var78_62;
                                        var89_70 = Float.floatToRawIntBits(var80_64);
                                        var91_71 = Float.floatToRawIntBits(var81_65);
                                        DrawScope.drawCircle-VaOC9Bg$default((DrawScope)effect, (long)Color.copy-wmQWz5c$default((long)var65_47, (float)(var73_54 * 0.75f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)(var76_57 * 0.22f), (long)Offset.plus-MK-Hz9U((long)var86_68, (long)Offset.constructor-impl((long)(var89_70 << 32 | var91_71 & 0xFFFFFFFFL))), (float)0.0f, null, null, (int)0, (int)120, null);
                                        continue block50;
                                    }
                                    default: {
                                        var77_61 = effect;
                                        var78_62 = var72_53 * 300.0f + (float)var70_51 * 35.0f;
                                        var93_72 = var86_68;
                                        var88_69 = var77_61;
                                        var95_73 = var88_69.getDrawContext();
                                        var96_74 = var95_73.getSize-NH-jbRc();
                                        var95_73.getCanvas().save();
                                        try {
                                            var98_75 = var95_73.getTransform();
                                            var98_75.rotate-Uv8p0NA(var78_62, var93_72);
                                            var99_76 = var88_69;
                                            var100_77 = var76_57 * (Intrinsics.areEqual((Object)t, (Object)"leaf") != false ? 0.46f : 0.68f);
                                            var67_48.reset();
                                            var103_79 = var101_78 = var86_68;
                                            v1 = (int)(var101_78 >> 32);
                                            var105_80 = v1;
                                            var103_79 = var101_78 = var86_68;
                                            var105_80 = (int)var101_78;
                                            var67_48.moveTo(Float.intBitsToFloat(v1), Float.intBitsToFloat(var105_80) - var76_57);
                                            var103_79 = var101_78 = var86_68;
                                            v2 = (int)(var101_78 >> 32);
                                            var105_80 = v2;
                                            var103_79 = var101_78 = var86_68;
                                            v3 = (int)var101_78;
                                            var105_80 = v3;
                                            var103_79 = var101_78 = var86_68;
                                            v4 = (int)(var101_78 >> 32);
                                            var105_80 = v4;
                                            var103_79 = var101_78 = var86_68;
                                            v5 = (int)var101_78;
                                            var105_80 = v5;
                                            var103_79 = var101_78 = var86_68;
                                            v6 = (int)(var101_78 >> 32);
                                            var105_80 = v6;
                                            var103_79 = var101_78 = var86_68;
                                            var105_80 = (int)var101_78;
                                            var67_48.cubicTo(Float.intBitsToFloat(v2) + var100_77 * 1.8f, Float.intBitsToFloat(v3) - var76_57 * 0.4f, Float.intBitsToFloat(v4) + var100_77, Float.intBitsToFloat(v5) + var76_57 * 0.45f, Float.intBitsToFloat(v6), Float.intBitsToFloat(var105_80) + var76_57);
                                            var103_79 = var101_78 = var86_68;
                                            v7 = (int)(var101_78 >> 32);
                                            var105_80 = v7;
                                            var103_79 = var101_78 = var86_68;
                                            v8 = (int)var101_78;
                                            var105_80 = v8;
                                            var103_79 = var101_78 = var86_68;
                                            v9 = (int)(var101_78 >> 32);
                                            var105_80 = v9;
                                            var103_79 = var101_78 = var86_68;
                                            v10 = (int)var101_78;
                                            var105_80 = v10;
                                            var103_79 = var101_78 = var86_68;
                                            v11 = (int)(var101_78 >> 32);
                                            var105_80 = v11;
                                            var103_79 = var101_78 = var86_68;
                                            var105_80 = (int)var101_78;
                                            var67_48.cubicTo(Float.intBitsToFloat(v7) - var100_77, Float.intBitsToFloat(v8) + var76_57 * 0.65f, Float.intBitsToFloat(v9) - var100_77 * 1.7f, Float.intBitsToFloat(v10) - var76_57 * 0.45f, Float.intBitsToFloat(v11), Float.intBitsToFloat(var105_80) - var76_57);
                                            var67_48.close();
                                            DrawScope.drawPath-LG529CI$default((DrawScope)var99_76, (Path)var67_48, (long)Color.copy-wmQWz5c$default((long)var63_46, (float)(var73_54 * 0.95f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)0.0f, null, null, (int)0, (int)60, null);
                                            var109_84 = var107_82 = -var76_57 * 0.65f;
                                            var110_85 = Float.floatToRawIntBits(0.0f);
                                            var112_86 = Float.floatToRawIntBits(var109_84);
                                            v12 = Offset.plus-MK-Hz9U((long)var86_68, (long)Offset.constructor-impl((long)(var110_85 << 32 | var112_86 & 0xFFFFFFFFL)));
                                            var106_81 = var100_77 * 0.24f;
                                            var107_82 = var76_57 * 0.35f;
                                            var108_83 = var106_81;
                                            var109_84 = var107_82;
                                            var110_85 = Float.floatToRawIntBits(var108_83);
                                            var112_86 = Float.floatToRawIntBits(var109_84);
                                            DrawScope.drawLine-NGM6Ib0$default((DrawScope)var99_76, (long)Color.copy-wmQWz5c$default((long)var65_47, (float)(var73_54 * 0.8f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (long)v12, (long)Offset.plus-MK-Hz9U((long)var86_68, (long)Offset.constructor-impl((long)(var110_85 << 32 | var112_86 & 0xFFFFFFFFL))), (float)(var76_57 * 0.21f), (int)StrokeCap.Companion.getRound-KaPHkGw(), null, (float)0.0f, null, (int)0, (int)480, null);
                                            continue block50;
                                        }
                                        finally {
                                            var95_73.getCanvas().restore();
                                            var95_73.setSize-uvyYCjk(var96_74);
                                        }
                                    }
                                }
                            }
                            ** break;
                        }
                        case 5: {
                            for (var15_23 = 0; var15_23 < 3; ++var15_23) {
                                i = var15_23;
                                var115_87 = t * 2.0f + (float)i / 3.0f;
                                p = var115_87 % 1.0f;
                                alpha = NewPremiumFrameMotionKt.fade(p);
                                range = r * (0.3f + p * 0.88f);
                                var21_35 = effect.getKind();
                                sweep = Intrinsics.areEqual((Object)var21_35, (Object)"pulse") != false ? 320.0f : (Intrinsics.areEqual((Object)var21_35, (Object)"orbit") != false ? 232.0f - p * 100.0f : 115.0f);
                                width = r * 0.095f;
                                var25_38 = -range;
                                val2$iv$iv = y$iv = -range * 0.62f;
                                v1$iv$iv = Float.floatToRawIntBits((float)val1$iv$iv);
                                v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
                                point = Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL));
                                val2$iv$iv = range * 2.0f;
                                val2$iv$iv = height$iv = range * 1.24f;
                                v1$iv$iv = Float.floatToRawIntBits((float)val1$iv$iv);
                                v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
                                oval = Size.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL));
                                angle = t * 360.0f + (float)i * 116.0f;
                                DrawScope.drawArc-yD3GUKo$default((DrawScope)$this$drawNewPremiumEffects_u24lambda_u240_u240, (long)Color.copy-wmQWz5c$default((long)color, (float)(alpha * 0.38f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)angle, (float)sweep, (boolean)false, (long)point, (long)oval, (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(width * 2.6f, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), 0, null, 26, null)), null, (int)0, (int)832, null);
                                DrawScope.drawArc-yD3GUKo$default((DrawScope)$this$drawNewPremiumEffects_u24lambda_u240_u240, (long)Color.copy-wmQWz5c$default((long)bright, (float)(alpha * 0.9f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)angle, (float)sweep, (boolean)false, (long)point, (long)oval, (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(width, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), 0, null, 26, null)), null, (int)0, (int)832, null);
                            }
                            ** break;
                        }
                        case 4: {
                            var115_87 = t * 2.0f;
                            strength = NewPremiumFrameMotionKt.fade(var115_87 % 1.0f);
                            NewPremiumFrameMotionKt.drawFrameStar-z1G9F38((DrawScope)$this$drawNewPremiumEffects_u24lambda_u240_u240, Offset.Companion.getZero-F1C5BW0(), r * (0.35f + 0.55f * strength), strength, color, bright, path);
                            ** break;
                        }
                        case 3: {
                            var15_24 = 0;
                            while (var15_24 < 3) {
                                i = var15_24++;
                                var115_87 = t + (float)i / 3.0f;
                                p = var115_87 % 1.0f;
                                alpha = (float)Math.sin(p * 6.2831855f + (float)i) * r * 0.55f;
                                y$iv = r * (0.6f - p * 1.6f);
                                sweep = x$iv;
                                val2$iv$iv = y$iv;
                                v1$iv$iv = Float.floatToRawIntBits((float)val1$iv$iv);
                                v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
                                heart = Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL));
                                k = r * (0.23f + p * 0.2f);
                                path.reset();
                                var45_41 = var43_40 = heart;
                                v13 = (int)(var43_40 >> 32);
                                var4_8 = v13;
                                var45_41 = var43_40 = heart;
                                var4_8 = (int)var43_40;
                                path.moveTo(Float.intBitsToFloat(v13), Float.intBitsToFloat(var4_8) + k);
                                var45_41 = var43_40 = heart;
                                v14 = (int)(var43_40 >> 32);
                                var4_8 = v14;
                                var45_41 = var43_40 = heart;
                                v15 = (int)var43_40;
                                var4_8 = v15;
                                var45_41 = var43_40 = heart;
                                v16 = (int)(var43_40 >> 32);
                                var4_8 = v16;
                                var45_41 = var43_40 = heart;
                                v17 = (int)var43_40;
                                var4_8 = v17;
                                var45_41 = var43_40 = heart;
                                v18 = (int)(var43_40 >> 32);
                                var4_8 = v18;
                                var45_41 = var43_40 = heart;
                                var4_8 = (int)var43_40;
                                path.cubicTo(Float.intBitsToFloat(v14) - k * 2.0f, Float.intBitsToFloat(v15) - k * 0.55f, Float.intBitsToFloat(v16) - k, Float.intBitsToFloat(v17) - k * 1.45f, Float.intBitsToFloat(v18), Float.intBitsToFloat(var4_8) - k * 0.5f);
                                var45_41 = var43_40 = heart;
                                v19 = (int)(var43_40 >> 32);
                                var4_8 = v19;
                                var45_41 = var43_40 = heart;
                                v20 = (int)var43_40;
                                var4_8 = v20;
                                var45_41 = var43_40 = heart;
                                v21 = (int)(var43_40 >> 32);
                                var4_8 = v21;
                                var45_41 = var43_40 = heart;
                                v22 = (int)var43_40;
                                var4_8 = v22;
                                var45_41 = var43_40 = heart;
                                v23 = (int)(var43_40 >> 32);
                                var4_8 = v23;
                                var45_41 = var43_40 = heart;
                                var4_8 = (int)var43_40;
                                path.cubicTo(Float.intBitsToFloat(v19) + k, Float.intBitsToFloat(v20) - k * 1.45f, Float.intBitsToFloat(v21) + k * 2.0f, Float.intBitsToFloat(v22) - k * 0.55f, Float.intBitsToFloat(v23), Float.intBitsToFloat(var4_8) + k);
                                path.close();
                                DrawScope.drawPath-LG529CI$default((DrawScope)$this$drawNewPremiumEffects_u24lambda_u240_u240, (Path)path, (long)Color.copy-wmQWz5c$default((long)color, (float)(NewPremiumFrameMotionKt.fade(p) * 0.9f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)0.0f, null, null, (int)0, (int)60, null);
                                DrawScope.drawPath-LG529CI$default((DrawScope)$this$drawNewPremiumEffects_u24lambda_u240_u240, (Path)path, (long)Color.copy-wmQWz5c$default((long)bright, (float)(NewPremiumFrameMotionKt.fade(p) * 0.95f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(k * 0.17f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)52, null);
                            }
                            ** break;
                        }
                        default: {
                            throw new IllegalStateException(("Unknown Premium frame effect: " + var4_6.getKind()).toString());
                        }
                    }
                }
                finally {
                    $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
                    $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
                }
            }
            finally {
                $this$translate$iv.getDrawContext().getTransform().translate((float)(-left$iv), -top$iv);
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    private static final void drawFrameStreams-ulV41r8(DrawScope $this$drawFrameStreams_u2dulV41r8, String kind, float t, float r, long color, long bright, Path path) {
        speed = Intrinsics.areEqual((Object)kind, (Object)"spark") != false || Intrinsics.areEqual((Object)kind, (Object)"dash") != false ? 3.0f : 2.0f;
        for (var10_8 = 0; var10_8 < 3; ++var10_8) {
            block8: {
                block7: {
                    i = var10_8;
                    var12_11 = t * speed + (float)i / 3.0f;
                    p = var12_11 % 1.0f;
                    alpha = NewPremiumFrameMotionKt.fade(p);
                    y = (float)(i - 1) * r * 0.28f + (float)Math.sin(p * 6.2831855f) * r * 0.14f;
                    x = (p - 0.5f) * r * 1.2f;
                    path.reset();
                    var15_15 = kind;
                    switch (var15_15.hashCode()) {
                        case 109638365: {
                            if (!var15_15.equals("spark")) {
                                ** break;
                            }
                            break block7;
                        }
                        case 109760848: {
                            if (var15_15.equals("steam")) break;
                            ** break;
                        }
                        case 3642105: {
                            if (!var15_15.equals("wave")) ** break;
                            path.moveTo(x - r * 1.1f, y + r * 0.23f);
                            path.cubicTo(x - r * 0.66f, y - r * 0.65f, x - r * 0.2f, y - r * 0.38f, x, y);
                            path.cubicTo(x + r * 0.28f, y + r * 0.42f, x + r * 0.69f, y + r * 0.38f, x + r * 1.09f, y - r * 0.34f);
                            break block8;
                        }
                    }
                    lift = p * r * 1.8f;
                    path.moveTo(x * 0.9f, r * 0.7f - lift);
                    path.cubicTo(x - r * 0.68f, r * 0.2f - lift, x + r * 0.56f, -r * 0.12f - lift, x, -r * 0.55f - lift);
                    break block8;
                }
                path.moveTo(x - r, y + r * 0.2f);
                path.lineTo(x - r * 0.35f, y - r * 0.27f);
                path.lineTo(x - r * 0.08f, y + r * 0.17f);
                path.lineTo(x + r * 0.36f, y - r * 0.35f);
                path.lineTo(x + r * 0.97f, y - r * 0.12f);
                break block8;
lbl36:
                // 4 sources

                bend = Intrinsics.areEqual((Object)kind, (Object)"dash") != false ? 0.22f : 0.72f;
                path.moveTo(x - r * 1.12f, y + r * 0.24f);
                path.cubicTo(x - r * 0.41f, y + r * bend, x + r * 0.3f, y - r * bend, x + r * 1.03f, y - r * 0.34f);
            }
            width = r * (Intrinsics.areEqual((Object)kind, (Object)"aura") != false || Intrinsics.areEqual((Object)kind, (Object)"wave") != false ? 0.155f : 0.105f);
            DrawScope.drawPath-LG529CI$default((DrawScope)$this$drawFrameStreams_u2dulV41r8, (Path)path, (long)Color.copy-wmQWz5c$default((long)color, (float)(alpha * 0.26f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(width * 3.2f, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), StrokeJoin.Companion.getRound-LxFBmk8(), null, 18, null)), null, (int)0, (int)52, null);
            DrawScope.drawPath-LG529CI$default((DrawScope)$this$drawFrameStreams_u2dulV41r8, (Path)path, (long)Color.copy-wmQWz5c$default((long)color, (float)(alpha * 0.69f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(width * 1.8f, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), StrokeJoin.Companion.getRound-LxFBmk8(), null, 18, null)), null, (int)0, (int)52, null);
            DrawScope.drawPath-LG529CI$default((DrawScope)$this$drawFrameStreams_u2dulV41r8, (Path)path, (long)Color.copy-wmQWz5c$default((long)bright, (float)(alpha * 0.93f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(width, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), StrokeJoin.Companion.getRound-LxFBmk8(), null, 18, null)), null, (int)0, (int)52, null);
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final void drawFrameParticles-ulV41r8(DrawScope $this$drawFrameParticles_u2dulV41r8, String kind, float t, float r, long color, long bright, Path path) {
        block12: for (int i = 0; i < 7; ++i) {
            void val1$iv$iv;
            float y$iv;
            int i2 = i;
            float f = t + (float)i2 / 7.0f;
            float p = f % 1.0f;
            float alpha = NewPremiumFrameMotionKt.fade(p);
            float wave = (float)Math.sin(p * ((float)Math.PI * 2) + (float)i2 * 2.1f);
            float direction = Intrinsics.areEqual((Object)kind, (Object)"ember") || Intrinsics.areEqual((Object)kind, (Object)"firefly") ? -1.0f : 1.0f;
            wave = wave * r * 0.9f;
            float val2$iv$iv = y$iv = direction * (p - 0.46f) * r * 2.9f;
            long v1$iv$iv = Float.floatToRawIntBits((float)val1$iv$iv);
            long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
            long point = Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL));
            float length = r * (0.1f + (float)(i2 % 3) * 0.055f);
            int n = -1;
            switch (kind.hashCode()) {
                case -849452419: {
                    if (kind.equals("firefly")) {
                        n = 1;
                    }
                    break;
                }
                case 1047561014: {
                    if (kind.equals("crystal")) {
                        n = 1;
                    }
                    break;
                }
                case 104422: {
                    if (kind.equals("ink")) {
                        n = 2;
                    }
                    break;
                }
            }
            switch (n) {
                case 1: {
                    NewPremiumFrameMotionKt.drawFrameStar-z1G9F38($this$drawFrameParticles_u2dulV41r8, point, length, alpha, color, bright, path);
                    continue block12;
                }
                case 2: {
                    float height$iv;
                    float val1$iv$iv2;
                    float y$iv2;
                    val2$iv$iv = length;
                    float val2$iv$iv2 = y$iv2 = length * 0.64f;
                    long v1$iv$iv2 = Float.floatToRawIntBits(val1$iv$iv2);
                    long v2$iv$iv2 = Float.floatToRawIntBits(val2$iv$iv2);
                    long l = Offset.minus-MK-Hz9U((long)point, (long)Offset.constructor-impl((long)(v1$iv$iv2 << 32 | v2$iv$iv2 & 0xFFFFFFFFL)));
                    val1$iv$iv2 = length * 2.0f;
                    val2$iv$iv2 = height$iv = length * 1.28f;
                    v1$iv$iv2 = Float.floatToRawIntBits(val1$iv$iv2);
                    v2$iv$iv2 = Float.floatToRawIntBits(val2$iv$iv2);
                    DrawScope.drawOval-n-J9OG0$default((DrawScope)$this$drawFrameParticles_u2dulV41r8, (long)Color.copy-wmQWz5c$default((long)color, (float)(alpha * 0.75f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (long)l, (long)Size.constructor-impl((long)(v1$iv$iv2 << 32 | v2$iv$iv2 & 0xFFFFFFFFL)), (float)0.0f, null, null, (int)0, (int)120, null);
                    val1$iv$iv2 = length;
                    val2$iv$iv2 = y$iv2 = -length;
                    v1$iv$iv2 = Float.floatToRawIntBits(val1$iv$iv2);
                    v2$iv$iv2 = Float.floatToRawIntBits(val2$iv$iv2);
                    DrawScope.drawCircle-VaOC9Bg$default((DrawScope)$this$drawFrameParticles_u2dulV41r8, (long)Color.copy-wmQWz5c$default((long)bright, (float)(alpha * 0.75f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)(length * 0.22f), (long)Offset.plus-MK-Hz9U((long)point, (long)Offset.constructor-impl((long)(v1$iv$iv2 << 32 | v2$iv$iv2 & 0xFFFFFFFFL))), (float)0.0f, null, null, (int)0, (int)120, null);
                    continue block12;
                }
                default: {
                    void $this$rotate_u2dRg1IO4c$iv;
                    void val2$iv$iv22;
                    DrawScope val1$iv$iv3 = $this$drawFrameParticles_u2dulV41r8;
                    float val2$iv$iv22 = p * 300.0f + (float)val2$iv$iv22 * 35.0f;
                    long pivot$iv = point;
                    void $this$withTransform$iv$iv = $this$rotate_u2dRg1IO4c$iv;
                    DrawContext $this$withTransform_u24lambda_u240$iv$iv = $this$withTransform$iv$iv.getDrawContext();
                    long previousSize$iv$iv = $this$withTransform_u24lambda_u240$iv$iv.getSize-NH-jbRc();
                    $this$withTransform_u24lambda_u240$iv$iv.getCanvas().save();
                    try {
                        void val1$iv$iv4;
                        float y$iv3;
                        long l;
                        void degrees$iv;
                        DrawTransform drawTransform = $this$withTransform_u24lambda_u240$iv$iv.getTransform();
                        drawTransform.rotate-Uv8p0NA((float)degrees$iv, pivot$iv);
                        void $this$drawFrameParticles_ulV41r8_u24lambda_u240_u2412 = $this$withTransform$iv$iv;
                        float wide = length * (Intrinsics.areEqual((Object)kind, (Object)"leaf") ? 0.46f : 0.68f);
                        path.reset();
                        long l2 = l = point;
                        int n2 = (int)(l >> 32);
                        int n3 = n2;
                        l2 = l = point;
                        n3 = (int)l;
                        path.moveTo(Float.intBitsToFloat(n2), Float.intBitsToFloat(n3) - length);
                        l2 = l = point;
                        int n4 = (int)(l >> 32);
                        n3 = n4;
                        l2 = l = point;
                        int n5 = (int)l;
                        n3 = n5;
                        l2 = l = point;
                        int n6 = (int)(l >> 32);
                        n3 = n6;
                        l2 = l = point;
                        int n7 = (int)l;
                        n3 = n7;
                        l2 = l = point;
                        int n8 = (int)(l >> 32);
                        n3 = n8;
                        l2 = l = point;
                        n3 = (int)l;
                        path.cubicTo(Float.intBitsToFloat(n4) + wide * 1.8f, Float.intBitsToFloat(n5) - length * 0.4f, Float.intBitsToFloat(n6) + wide, Float.intBitsToFloat(n7) + length * 0.45f, Float.intBitsToFloat(n8), Float.intBitsToFloat(n3) + length);
                        l2 = l = point;
                        int n9 = (int)(l >> 32);
                        n3 = n9;
                        l2 = l = point;
                        int n10 = (int)l;
                        n3 = n10;
                        l2 = l = point;
                        int n11 = (int)(l >> 32);
                        n3 = n11;
                        l2 = l = point;
                        int n12 = (int)l;
                        n3 = n12;
                        l2 = l = point;
                        int n13 = (int)(l >> 32);
                        n3 = n13;
                        l2 = l = point;
                        n3 = (int)l;
                        path.cubicTo(Float.intBitsToFloat(n9) - wide, Float.intBitsToFloat(n10) + length * 0.65f, Float.intBitsToFloat(n11) - wide * 1.7f, Float.intBitsToFloat(n12) - length * 0.45f, Float.intBitsToFloat(n13), Float.intBitsToFloat(n3) - length);
                        path.close();
                        DrawScope.drawPath-LG529CI$default((DrawScope)$this$drawFrameParticles_ulV41r8_u24lambda_u240_u2412, (Path)path, (long)Color.copy-wmQWz5c$default((long)color, (float)(alpha * 0.95f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)0.0f, null, null, (int)0, (int)60, null);
                        long l3 = Color.copy-wmQWz5c$default((long)bright, (float)(alpha * 0.8f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
                        float val2$iv$iv3 = alpha = -length * 0.65f;
                        long v1$iv$iv3 = Float.floatToRawIntBits(0.0f);
                        long v2$iv$iv3 = Float.floatToRawIntBits(val2$iv$iv3);
                        long l4 = Offset.plus-MK-Hz9U((long)point, (long)Offset.constructor-impl((long)(v1$iv$iv3 << 32 | v2$iv$iv3 & 0xFFFFFFFFL)));
                        float $this$drawFrameParticles_ulV41r8_u24lambda_u240_u2412 = wide * 0.24f;
                        val2$iv$iv3 = y$iv3 = length * 0.35f;
                        v1$iv$iv3 = Float.floatToRawIntBits((float)val1$iv$iv4);
                        v2$iv$iv3 = Float.floatToRawIntBits(val2$iv$iv3);
                        DrawScope.drawLine-NGM6Ib0$default((DrawScope)$this$drawFrameParticles_ulV41r8_u24lambda_u240_u2412, (long)l3, (long)l4, (long)Offset.plus-MK-Hz9U((long)point, (long)Offset.constructor-impl((long)(v1$iv$iv3 << 32 | v2$iv$iv3 & 0xFFFFFFFFL))), (float)(length * 0.21f), (int)StrokeCap.Companion.getRound-KaPHkGw(), null, (float)0.0f, null, (int)0, (int)480, null);
                        continue block12;
                    }
                    finally {
                        $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
                        $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
                    }
                }
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final void drawFrameStar-z1G9F38(DrawScope $this$drawFrameStar_u2dz1G9F38, long point, float r, float alpha, long color, long bright, Path path) {
        DrawScope drawScope;
        DrawScope.drawCircle-VaOC9Bg$default((DrawScope)$this$drawFrameStar_u2dz1G9F38, (long)Color.copy-wmQWz5c$default((long)color, (float)(alpha * 0.22f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)(r * 0.95f), (long)point, (float)0.0f, null, null, (int)0, (int)120, null);
        path.reset();
        for (int i = 0; i < 8; ++i) {
            int n;
            long l;
            long l2;
            void val1$iv$iv;
            float y$iv;
            int i2 = i;
            float angle = (float)i2 * ((float)Math.PI * 2) / 8.0f;
            float length = i2 % 2 == 0 ? r : r * 0.24f;
            float f = (float)Math.cos(angle);
            float val2$iv$iv = y$iv = (float)Math.sin(angle);
            long v1$iv$iv = Float.floatToRawIntBits((float)val1$iv$iv);
            long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
            long node = Offset.plus-MK-Hz9U((long)point, (long)Offset.times-tuRUvjQ((long)Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), (float)length));
            if (i2 == 0) {
                l = l2 = node;
                int n2 = (int)(l2 >> 32);
                n = n2;
                l = l2 = node;
                n = (int)l2;
                path.moveTo(Float.intBitsToFloat(n2), Float.intBitsToFloat(n));
                continue;
            }
            l = l2 = node;
            int n3 = (int)(l2 >> 32);
            n = n3;
            l = l2 = node;
            n = (int)l2;
            path.lineTo(Float.intBitsToFloat(n3), Float.intBitsToFloat(n));
        }
        path.close();
        DrawScope.drawPath-LG529CI$default((DrawScope)drawScope, (Path)path, (long)Color.copy-wmQWz5c$default((long)bright, (float)(alpha * 0.9f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)0.0f, null, null, (int)0, (int)60, null);
    }
}

