package com.darkdeveloper.kawaiianimes.ui.components.common;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.StrokeJoin;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Stroke;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: NewPremiumFrameMotion.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/common/NewPremiumFrameMotionKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000@\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0010\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0002\u001a\u0010\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0002\u001a*\u0010\u0005\u001a\u00020\u0006*\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\rH\u0000\u001aC\u0010\u000e\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001aC\u0010\u0018\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u0017\u001aC\u0010\u001a\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\u001f\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"TURN", "", "cycle", "value", "fade", "drawNewPremiumEffects", "", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "effects", "", "Lcom/darkdeveloper/kawaiianimes/ui/components/common/NativeFrameEffect;", "phase", "path", "Landroidx/compose/ui/graphics/Path;", "drawFrameStreams", "kind", "", "t", "r", "color", "Landroidx/compose/ui/graphics/Color;", "bright", "drawFrameStreams-ulV41r8", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Ljava/lang/String;FFJJLandroidx/compose/ui/graphics/Path;)V", "drawFrameParticles", "drawFrameParticles-ulV41r8", "drawFrameStar", "point", "Landroidx/compose/ui/geometry/Offset;", "alpha", "drawFrameStar-z1G9F38", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JFFJJLandroidx/compose/ui/graphics/Path;)V", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nNewPremiumFrameMotion.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NewPremiumFrameMotion.kt\ncom/darkdeveloper/kawaiianimes/ui/components/common/NewPremiumFrameMotionKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 8 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,182:1\n1#2:183\n124#3,3:184\n145#3:187\n260#3,9:188\n270#3,4:240\n128#3,3:244\n145#3:260\n260#3,9:261\n270#3,4:309\n30#4:197\n30#4:205\n30#4:247\n30#4:251\n30#4:256\n30#4:301\n30#4:305\n30#4:313\n53#5,3:198\n53#5,3:202\n53#5,3:206\n60#5:210\n70#5:213\n60#5:215\n70#5:218\n60#5:220\n70#5:222\n60#5:224\n70#5:226\n60#5:228\n70#5:231\n60#5:233\n70#5:235\n60#5:237\n70#5:239\n53#5,3:248\n53#5,3:252\n53#5,3:257\n60#5:271\n70#5:274\n60#5:276\n70#5:279\n60#5:281\n70#5:283\n60#5:285\n70#5:287\n60#5:289\n70#5:292\n60#5:294\n70#5:296\n60#5:298\n70#5:300\n53#5,3:302\n53#5,3:306\n53#5,3:314\n60#5:318\n70#5:321\n60#5,11:322\n33#6:201\n33#6:255\n65#7:209\n69#7:212\n65#7:214\n69#7:217\n65#7:219\n69#7:221\n65#7:223\n69#7:225\n65#7:227\n69#7:230\n65#7:232\n69#7:234\n65#7:236\n69#7:238\n65#7:270\n69#7:273\n65#7:275\n69#7:278\n65#7:280\n69#7:282\n65#7:284\n69#7:286\n65#7:288\n69#7:291\n65#7:293\n69#7:295\n65#7:297\n69#7:299\n65#7:317\n69#7:320\n23#8:211\n23#8:216\n23#8:229\n23#8:272\n23#8:277\n23#8:290\n23#8:319\n*S KotlinDebug\n*F\n+ 1 NewPremiumFrameMotion.kt\ncom/darkdeveloper/kawaiianimes/ui/components/common/NewPremiumFrameMotionKt\n*L\n42#1:184,3\n43#1:187\n43#1:188,9\n43#1:240,4\n42#1:244,3\n156#1:260\n156#1:261,9\n156#1:309,4\n59#1:197\n73#1:205\n149#1:247\n154#1:251\n155#1:256\n164#1:301\n165#1:305\n176#1:313\n59#1:198,3\n60#1:202,3\n73#1:206,3\n76#1:210\n76#1:213\n77#1:215\n77#1:218\n77#1:220\n77#1:222\n77#1:224\n77#1:226\n78#1:228\n78#1:231\n78#1:233\n78#1:235\n78#1:237\n78#1:239\n149#1:248,3\n154#1:252,3\n155#1:257,3\n159#1:271\n159#1:274\n160#1:276\n160#1:279\n160#1:281\n160#1:283\n160#1:285\n160#1:287\n161#1:289\n161#1:292\n161#1:294\n161#1:296\n161#1:298\n161#1:300\n164#1:302,3\n165#1:306,3\n176#1:314,3\n177#1:318\n177#1:321\n177#1:322,11\n60#1:201\n154#1:255\n76#1:209\n76#1:212\n77#1:214\n77#1:217\n77#1:219\n77#1:221\n77#1:223\n77#1:225\n78#1:227\n78#1:230\n78#1:232\n78#1:234\n78#1:236\n78#1:238\n159#1:270\n159#1:273\n160#1:275\n160#1:278\n160#1:280\n160#1:282\n160#1:284\n160#1:286\n161#1:288\n161#1:291\n161#1:293\n161#1:295\n161#1:297\n161#1:299\n177#1:317\n177#1:320\n76#1:211\n77#1:216\n78#1:229\n159#1:272\n160#1:277\n161#1:290\n177#1:319\n*E\n"})
public final class NewPremiumFrameMotionKt {
    private static final float TURN = 6.2831855f;

    private static final float cycle(float value) {
        return value % 1.0f;
    }

    private static final float fade(float value) {
        float it = (float) Math.sin(((double) value) * 3.141592653589793d);
        return it * it;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: drawFrameStar-z1G9F38, reason: not valid java name */
    private static final void m1030drawFrameStarz1G9F38(DrawScope $this$drawFrameStar_u2dz1G9F38, long point, float r, float alpha, long color, long bright, Path path) {
        DrawScope.drawCircle-VaOC9Bg$default($this$drawFrameStar_u2dz1G9F38, Color.copy-wmQWz5c$default(color, alpha * 0.22f, 0.0f, 0.0f, 0.0f, 14, (Object) null), r * 0.95f, point, 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
        path.reset();
        for (int i = 0; i < 8; i++) {
            int i2 = i;
            float angle = (i2 * TURN) / 8.0f;
            float length = i2 % 2 == 0 ? r : r * 0.24f;
            float x$iv = (float) Math.cos(angle);
            float y$iv = (float) Math.sin(angle);
            long v1$iv$iv = Float.floatToRawIntBits(x$iv);
            long v2$iv$iv = Float.floatToRawIntBits(y$iv);
            long node = Offset.plus-MK-Hz9U(point, Offset.times-tuRUvjQ(Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L)), length));
            if (i2 == 0) {
                path.moveTo(Float.intBitsToFloat((int) (path >> 32)), Float.intBitsToFloat((int) path));
            } else {
                path.lineTo(Float.intBitsToFloat((int) (node >> 32)), Float.intBitsToFloat((int) path));
            }
        }
        path.close();
        DrawScope.drawPath-LG529CI$default($this$drawFrameStar_u2dz1G9F38, path, Color.copy-wmQWz5c$default(bright, alpha * 0.9f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:103:0x0680 A[Catch: all -> 0x0e02, all -> 0x0e34, TryCatch #1 {all -> 0x0e02, blocks: (B:7:0x00b3, B:8:0x00d5, B:9:0x0160, B:92:0x0595, B:95:0x05bd, B:97:0x05f4, B:101:0x0604, B:102:0x065e, B:103:0x0680, B:112:0x06a7, B:124:0x0a1b, B:106:0x068d, B:109:0x069a, B:113:0x06bb, B:114:0x079b, B:115:0x07d1, B:119:0x07fb, B:120:0x09eb, B:122:0x0a03, B:123:0x0a1a, B:125:0x0a21, B:12:0x016d, B:15:0x017a, B:18:0x0187, B:21:0x0194, B:24:0x01a1, B:27:0x01ae, B:57:0x0230, B:59:0x0258, B:66:0x0273, B:67:0x02ca, B:68:0x02ec, B:78:0x03e0, B:84:0x04b4, B:86:0x04c0, B:90:0x04d1, B:71:0x02f9, B:77:0x038c, B:74:0x0306, B:76:0x0310, B:79:0x0453, B:83:0x0464, B:91:0x058e, B:30:0x01bb, B:33:0x01c8, B:142:0x0bce, B:143:0x0dce, B:36:0x01d5, B:138:0x0b93, B:39:0x01e2, B:42:0x01ef, B:129:0x0a31, B:136:0x0a86, B:132:0x0a6f, B:134:0x0a79, B:137:0x0b8c, B:45:0x01fc, B:48:0x0209, B:51:0x0216, B:54:0x0223, B:144:0x0dd5, B:145:0x0de9), top: B:159:0x00b3, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x068a  */
    /* JADX WARN: Code duplicated, block: B:106:0x068d A[Catch: all -> 0x0e02, all -> 0x0e34, TryCatch #1 {all -> 0x0e02, blocks: (B:7:0x00b3, B:8:0x00d5, B:9:0x0160, B:92:0x0595, B:95:0x05bd, B:97:0x05f4, B:101:0x0604, B:102:0x065e, B:103:0x0680, B:112:0x06a7, B:124:0x0a1b, B:106:0x068d, B:109:0x069a, B:113:0x06bb, B:114:0x079b, B:115:0x07d1, B:119:0x07fb, B:120:0x09eb, B:122:0x0a03, B:123:0x0a1a, B:125:0x0a21, B:12:0x016d, B:15:0x017a, B:18:0x0187, B:21:0x0194, B:24:0x01a1, B:27:0x01ae, B:57:0x0230, B:59:0x0258, B:66:0x0273, B:67:0x02ca, B:68:0x02ec, B:78:0x03e0, B:84:0x04b4, B:86:0x04c0, B:90:0x04d1, B:71:0x02f9, B:77:0x038c, B:74:0x0306, B:76:0x0310, B:79:0x0453, B:83:0x0464, B:91:0x058e, B:30:0x01bb, B:33:0x01c8, B:142:0x0bce, B:143:0x0dce, B:36:0x01d5, B:138:0x0b93, B:39:0x01e2, B:42:0x01ef, B:129:0x0a31, B:136:0x0a86, B:132:0x0a6f, B:134:0x0a79, B:137:0x0b8c, B:45:0x01fc, B:48:0x0209, B:51:0x0216, B:54:0x0223, B:144:0x0dd5, B:145:0x0de9), top: B:159:0x00b3, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0697  */
    /* JADX WARN: Code duplicated, block: B:109:0x069a A[Catch: all -> 0x0e02, all -> 0x0e34, TryCatch #1 {all -> 0x0e02, blocks: (B:7:0x00b3, B:8:0x00d5, B:9:0x0160, B:92:0x0595, B:95:0x05bd, B:97:0x05f4, B:101:0x0604, B:102:0x065e, B:103:0x0680, B:112:0x06a7, B:124:0x0a1b, B:106:0x068d, B:109:0x069a, B:113:0x06bb, B:114:0x079b, B:115:0x07d1, B:119:0x07fb, B:120:0x09eb, B:122:0x0a03, B:123:0x0a1a, B:125:0x0a21, B:12:0x016d, B:15:0x017a, B:18:0x0187, B:21:0x0194, B:24:0x01a1, B:27:0x01ae, B:57:0x0230, B:59:0x0258, B:66:0x0273, B:67:0x02ca, B:68:0x02ec, B:78:0x03e0, B:84:0x04b4, B:86:0x04c0, B:90:0x04d1, B:71:0x02f9, B:77:0x038c, B:74:0x0306, B:76:0x0310, B:79:0x0453, B:83:0x0464, B:91:0x058e, B:30:0x01bb, B:33:0x01c8, B:142:0x0bce, B:143:0x0dce, B:36:0x01d5, B:138:0x0b93, B:39:0x01e2, B:42:0x01ef, B:129:0x0a31, B:136:0x0a86, B:132:0x0a6f, B:134:0x0a79, B:137:0x0b8c, B:45:0x01fc, B:48:0x0209, B:51:0x0216, B:54:0x0223, B:144:0x0dd5, B:145:0x0de9), top: B:159:0x00b3, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x06a4  */
    /* JADX WARN: Code duplicated, block: B:112:0x06a7 A[Catch: all -> 0x0e02, all -> 0x0e34, TryCatch #1 {all -> 0x0e02, blocks: (B:7:0x00b3, B:8:0x00d5, B:9:0x0160, B:92:0x0595, B:95:0x05bd, B:97:0x05f4, B:101:0x0604, B:102:0x065e, B:103:0x0680, B:112:0x06a7, B:124:0x0a1b, B:106:0x068d, B:109:0x069a, B:113:0x06bb, B:114:0x079b, B:115:0x07d1, B:119:0x07fb, B:120:0x09eb, B:122:0x0a03, B:123:0x0a1a, B:125:0x0a21, B:12:0x016d, B:15:0x017a, B:18:0x0187, B:21:0x0194, B:24:0x01a1, B:27:0x01ae, B:57:0x0230, B:59:0x0258, B:66:0x0273, B:67:0x02ca, B:68:0x02ec, B:78:0x03e0, B:84:0x04b4, B:86:0x04c0, B:90:0x04d1, B:71:0x02f9, B:77:0x038c, B:74:0x0306, B:76:0x0310, B:79:0x0453, B:83:0x0464, B:91:0x058e, B:30:0x01bb, B:33:0x01c8, B:142:0x0bce, B:143:0x0dce, B:36:0x01d5, B:138:0x0b93, B:39:0x01e2, B:42:0x01ef, B:129:0x0a31, B:136:0x0a86, B:132:0x0a6f, B:134:0x0a79, B:137:0x0b8c, B:45:0x01fc, B:48:0x0209, B:51:0x0216, B:54:0x0223, B:144:0x0dd5, B:145:0x0de9), top: B:159:0x00b3, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x06bb A[Catch: all -> 0x0e02, all -> 0x0e34, TryCatch #1 {all -> 0x0e02, blocks: (B:7:0x00b3, B:8:0x00d5, B:9:0x0160, B:92:0x0595, B:95:0x05bd, B:97:0x05f4, B:101:0x0604, B:102:0x065e, B:103:0x0680, B:112:0x06a7, B:124:0x0a1b, B:106:0x068d, B:109:0x069a, B:113:0x06bb, B:114:0x079b, B:115:0x07d1, B:119:0x07fb, B:120:0x09eb, B:122:0x0a03, B:123:0x0a1a, B:125:0x0a21, B:12:0x016d, B:15:0x017a, B:18:0x0187, B:21:0x0194, B:24:0x01a1, B:27:0x01ae, B:57:0x0230, B:59:0x0258, B:66:0x0273, B:67:0x02ca, B:68:0x02ec, B:78:0x03e0, B:84:0x04b4, B:86:0x04c0, B:90:0x04d1, B:71:0x02f9, B:77:0x038c, B:74:0x0306, B:76:0x0310, B:79:0x0453, B:83:0x0464, B:91:0x058e, B:30:0x01bb, B:33:0x01c8, B:142:0x0bce, B:143:0x0dce, B:36:0x01d5, B:138:0x0b93, B:39:0x01e2, B:42:0x01ef, B:129:0x0a31, B:136:0x0a86, B:132:0x0a6f, B:134:0x0a79, B:137:0x0b8c, B:45:0x01fc, B:48:0x0209, B:51:0x0216, B:54:0x0223, B:144:0x0dd5, B:145:0x0de9), top: B:159:0x00b3, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x079b A[Catch: all -> 0x0e02, all -> 0x0e34, TryCatch #1 {all -> 0x0e02, blocks: (B:7:0x00b3, B:8:0x00d5, B:9:0x0160, B:92:0x0595, B:95:0x05bd, B:97:0x05f4, B:101:0x0604, B:102:0x065e, B:103:0x0680, B:112:0x06a7, B:124:0x0a1b, B:106:0x068d, B:109:0x069a, B:113:0x06bb, B:114:0x079b, B:115:0x07d1, B:119:0x07fb, B:120:0x09eb, B:122:0x0a03, B:123:0x0a1a, B:125:0x0a21, B:12:0x016d, B:15:0x017a, B:18:0x0187, B:21:0x0194, B:24:0x01a1, B:27:0x01ae, B:57:0x0230, B:59:0x0258, B:66:0x0273, B:67:0x02ca, B:68:0x02ec, B:78:0x03e0, B:84:0x04b4, B:86:0x04c0, B:90:0x04d1, B:71:0x02f9, B:77:0x038c, B:74:0x0306, B:76:0x0310, B:79:0x0453, B:83:0x0464, B:91:0x058e, B:30:0x01bb, B:33:0x01c8, B:142:0x0bce, B:143:0x0dce, B:36:0x01d5, B:138:0x0b93, B:39:0x01e2, B:42:0x01ef, B:129:0x0a31, B:136:0x0a86, B:132:0x0a6f, B:134:0x0a79, B:137:0x0b8c, B:45:0x01fc, B:48:0x0209, B:51:0x0216, B:54:0x0223, B:144:0x0dd5, B:145:0x0de9), top: B:159:0x00b3, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x07f4  */
    /* JADX WARN: Code duplicated, block: B:118:0x07f9  */
    /* JADX WARN: Code duplicated, block: B:129:0x0a31 A[Catch: all -> 0x0e02, all -> 0x0e34, TryCatch #1 {all -> 0x0e02, blocks: (B:7:0x00b3, B:8:0x00d5, B:9:0x0160, B:92:0x0595, B:95:0x05bd, B:97:0x05f4, B:101:0x0604, B:102:0x065e, B:103:0x0680, B:112:0x06a7, B:124:0x0a1b, B:106:0x068d, B:109:0x069a, B:113:0x06bb, B:114:0x079b, B:115:0x07d1, B:119:0x07fb, B:120:0x09eb, B:122:0x0a03, B:123:0x0a1a, B:125:0x0a21, B:12:0x016d, B:15:0x017a, B:18:0x0187, B:21:0x0194, B:24:0x01a1, B:27:0x01ae, B:57:0x0230, B:59:0x0258, B:66:0x0273, B:67:0x02ca, B:68:0x02ec, B:78:0x03e0, B:84:0x04b4, B:86:0x04c0, B:90:0x04d1, B:71:0x02f9, B:77:0x038c, B:74:0x0306, B:76:0x0310, B:79:0x0453, B:83:0x0464, B:91:0x058e, B:30:0x01bb, B:33:0x01c8, B:142:0x0bce, B:143:0x0dce, B:36:0x01d5, B:138:0x0b93, B:39:0x01e2, B:42:0x01ef, B:129:0x0a31, B:136:0x0a86, B:132:0x0a6f, B:134:0x0a79, B:137:0x0b8c, B:45:0x01fc, B:48:0x0209, B:51:0x0216, B:54:0x0223, B:144:0x0dd5, B:145:0x0de9), top: B:159:0x00b3, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:131:0x0a6a  */
    /* JADX WARN: Code duplicated, block: B:132:0x0a6f A[Catch: all -> 0x0e02, all -> 0x0e34, TryCatch #1 {all -> 0x0e02, blocks: (B:7:0x00b3, B:8:0x00d5, B:9:0x0160, B:92:0x0595, B:95:0x05bd, B:97:0x05f4, B:101:0x0604, B:102:0x065e, B:103:0x0680, B:112:0x06a7, B:124:0x0a1b, B:106:0x068d, B:109:0x069a, B:113:0x06bb, B:114:0x079b, B:115:0x07d1, B:119:0x07fb, B:120:0x09eb, B:122:0x0a03, B:123:0x0a1a, B:125:0x0a21, B:12:0x016d, B:15:0x017a, B:18:0x0187, B:21:0x0194, B:24:0x01a1, B:27:0x01ae, B:57:0x0230, B:59:0x0258, B:66:0x0273, B:67:0x02ca, B:68:0x02ec, B:78:0x03e0, B:84:0x04b4, B:86:0x04c0, B:90:0x04d1, B:71:0x02f9, B:77:0x038c, B:74:0x0306, B:76:0x0310, B:79:0x0453, B:83:0x0464, B:91:0x058e, B:30:0x01bb, B:33:0x01c8, B:142:0x0bce, B:143:0x0dce, B:36:0x01d5, B:138:0x0b93, B:39:0x01e2, B:42:0x01ef, B:129:0x0a31, B:136:0x0a86, B:132:0x0a6f, B:134:0x0a79, B:137:0x0b8c, B:45:0x01fc, B:48:0x0209, B:51:0x0216, B:54:0x0223, B:144:0x0dd5, B:145:0x0de9), top: B:159:0x00b3, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x0a79 A[Catch: all -> 0x0e02, all -> 0x0e34, TryCatch #1 {all -> 0x0e02, blocks: (B:7:0x00b3, B:8:0x00d5, B:9:0x0160, B:92:0x0595, B:95:0x05bd, B:97:0x05f4, B:101:0x0604, B:102:0x065e, B:103:0x0680, B:112:0x06a7, B:124:0x0a1b, B:106:0x068d, B:109:0x069a, B:113:0x06bb, B:114:0x079b, B:115:0x07d1, B:119:0x07fb, B:120:0x09eb, B:122:0x0a03, B:123:0x0a1a, B:125:0x0a21, B:12:0x016d, B:15:0x017a, B:18:0x0187, B:21:0x0194, B:24:0x01a1, B:27:0x01ae, B:57:0x0230, B:59:0x0258, B:66:0x0273, B:67:0x02ca, B:68:0x02ec, B:78:0x03e0, B:84:0x04b4, B:86:0x04c0, B:90:0x04d1, B:71:0x02f9, B:77:0x038c, B:74:0x0306, B:76:0x0310, B:79:0x0453, B:83:0x0464, B:91:0x058e, B:30:0x01bb, B:33:0x01c8, B:142:0x0bce, B:143:0x0dce, B:36:0x01d5, B:138:0x0b93, B:39:0x01e2, B:42:0x01ef, B:129:0x0a31, B:136:0x0a86, B:132:0x0a6f, B:134:0x0a79, B:137:0x0b8c, B:45:0x01fc, B:48:0x0209, B:51:0x0216, B:54:0x0223, B:144:0x0dd5, B:145:0x0de9), top: B:159:0x00b3, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:135:0x0a84  */
    /* JADX WARN: Code duplicated, block: B:59:0x0258 A[Catch: all -> 0x0e02, all -> 0x0e34, TryCatch #1 {all -> 0x0e02, blocks: (B:7:0x00b3, B:8:0x00d5, B:9:0x0160, B:92:0x0595, B:95:0x05bd, B:97:0x05f4, B:101:0x0604, B:102:0x065e, B:103:0x0680, B:112:0x06a7, B:124:0x0a1b, B:106:0x068d, B:109:0x069a, B:113:0x06bb, B:114:0x079b, B:115:0x07d1, B:119:0x07fb, B:120:0x09eb, B:122:0x0a03, B:123:0x0a1a, B:125:0x0a21, B:12:0x016d, B:15:0x017a, B:18:0x0187, B:21:0x0194, B:24:0x01a1, B:27:0x01ae, B:57:0x0230, B:59:0x0258, B:66:0x0273, B:67:0x02ca, B:68:0x02ec, B:78:0x03e0, B:84:0x04b4, B:86:0x04c0, B:90:0x04d1, B:71:0x02f9, B:77:0x038c, B:74:0x0306, B:76:0x0310, B:79:0x0453, B:83:0x0464, B:91:0x058e, B:30:0x01bb, B:33:0x01c8, B:142:0x0bce, B:143:0x0dce, B:36:0x01d5, B:138:0x0b93, B:39:0x01e2, B:42:0x01ef, B:129:0x0a31, B:136:0x0a86, B:132:0x0a6f, B:134:0x0a79, B:137:0x0b8c, B:45:0x01fc, B:48:0x0209, B:51:0x0216, B:54:0x0223, B:144:0x0dd5, B:145:0x0de9), top: B:159:0x00b3, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0262  */
    /* JADX WARN: Code duplicated, block: B:66:0x0273 A[Catch: all -> 0x0e02, all -> 0x0e34, TryCatch #1 {all -> 0x0e02, blocks: (B:7:0x00b3, B:8:0x00d5, B:9:0x0160, B:92:0x0595, B:95:0x05bd, B:97:0x05f4, B:101:0x0604, B:102:0x065e, B:103:0x0680, B:112:0x06a7, B:124:0x0a1b, B:106:0x068d, B:109:0x069a, B:113:0x06bb, B:114:0x079b, B:115:0x07d1, B:119:0x07fb, B:120:0x09eb, B:122:0x0a03, B:123:0x0a1a, B:125:0x0a21, B:12:0x016d, B:15:0x017a, B:18:0x0187, B:21:0x0194, B:24:0x01a1, B:27:0x01ae, B:57:0x0230, B:59:0x0258, B:66:0x0273, B:67:0x02ca, B:68:0x02ec, B:78:0x03e0, B:84:0x04b4, B:86:0x04c0, B:90:0x04d1, B:71:0x02f9, B:77:0x038c, B:74:0x0306, B:76:0x0310, B:79:0x0453, B:83:0x0464, B:91:0x058e, B:30:0x01bb, B:33:0x01c8, B:142:0x0bce, B:143:0x0dce, B:36:0x01d5, B:138:0x0b93, B:39:0x01e2, B:42:0x01ef, B:129:0x0a31, B:136:0x0a86, B:132:0x0a6f, B:134:0x0a79, B:137:0x0b8c, B:45:0x01fc, B:48:0x0209, B:51:0x0216, B:54:0x0223, B:144:0x0dd5, B:145:0x0de9), top: B:159:0x00b3, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x02ec A[Catch: all -> 0x0e02, all -> 0x0e34, TryCatch #1 {all -> 0x0e02, blocks: (B:7:0x00b3, B:8:0x00d5, B:9:0x0160, B:92:0x0595, B:95:0x05bd, B:97:0x05f4, B:101:0x0604, B:102:0x065e, B:103:0x0680, B:112:0x06a7, B:124:0x0a1b, B:106:0x068d, B:109:0x069a, B:113:0x06bb, B:114:0x079b, B:115:0x07d1, B:119:0x07fb, B:120:0x09eb, B:122:0x0a03, B:123:0x0a1a, B:125:0x0a21, B:12:0x016d, B:15:0x017a, B:18:0x0187, B:21:0x0194, B:24:0x01a1, B:27:0x01ae, B:57:0x0230, B:59:0x0258, B:66:0x0273, B:67:0x02ca, B:68:0x02ec, B:78:0x03e0, B:84:0x04b4, B:86:0x04c0, B:90:0x04d1, B:71:0x02f9, B:77:0x038c, B:74:0x0306, B:76:0x0310, B:79:0x0453, B:83:0x0464, B:91:0x058e, B:30:0x01bb, B:33:0x01c8, B:142:0x0bce, B:143:0x0dce, B:36:0x01d5, B:138:0x0b93, B:39:0x01e2, B:42:0x01ef, B:129:0x0a31, B:136:0x0a86, B:132:0x0a6f, B:134:0x0a79, B:137:0x0b8c, B:45:0x01fc, B:48:0x0209, B:51:0x0216, B:54:0x0223, B:144:0x0dd5, B:145:0x0de9), top: B:159:0x00b3, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:71:0x02f9 A[Catch: all -> 0x0e02, all -> 0x0e34, TryCatch #1 {all -> 0x0e02, blocks: (B:7:0x00b3, B:8:0x00d5, B:9:0x0160, B:92:0x0595, B:95:0x05bd, B:97:0x05f4, B:101:0x0604, B:102:0x065e, B:103:0x0680, B:112:0x06a7, B:124:0x0a1b, B:106:0x068d, B:109:0x069a, B:113:0x06bb, B:114:0x079b, B:115:0x07d1, B:119:0x07fb, B:120:0x09eb, B:122:0x0a03, B:123:0x0a1a, B:125:0x0a21, B:12:0x016d, B:15:0x017a, B:18:0x0187, B:21:0x0194, B:24:0x01a1, B:27:0x01ae, B:57:0x0230, B:59:0x0258, B:66:0x0273, B:67:0x02ca, B:68:0x02ec, B:78:0x03e0, B:84:0x04b4, B:86:0x04c0, B:90:0x04d1, B:71:0x02f9, B:77:0x038c, B:74:0x0306, B:76:0x0310, B:79:0x0453, B:83:0x0464, B:91:0x058e, B:30:0x01bb, B:33:0x01c8, B:142:0x0bce, B:143:0x0dce, B:36:0x01d5, B:138:0x0b93, B:39:0x01e2, B:42:0x01ef, B:129:0x0a31, B:136:0x0a86, B:132:0x0a6f, B:134:0x0a79, B:137:0x0b8c, B:45:0x01fc, B:48:0x0209, B:51:0x0216, B:54:0x0223, B:144:0x0dd5, B:145:0x0de9), top: B:159:0x00b3, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0303  */
    /* JADX WARN: Code duplicated, block: B:74:0x0306 A[Catch: all -> 0x0e02, all -> 0x0e34, TryCatch #1 {all -> 0x0e02, blocks: (B:7:0x00b3, B:8:0x00d5, B:9:0x0160, B:92:0x0595, B:95:0x05bd, B:97:0x05f4, B:101:0x0604, B:102:0x065e, B:103:0x0680, B:112:0x06a7, B:124:0x0a1b, B:106:0x068d, B:109:0x069a, B:113:0x06bb, B:114:0x079b, B:115:0x07d1, B:119:0x07fb, B:120:0x09eb, B:122:0x0a03, B:123:0x0a1a, B:125:0x0a21, B:12:0x016d, B:15:0x017a, B:18:0x0187, B:21:0x0194, B:24:0x01a1, B:27:0x01ae, B:57:0x0230, B:59:0x0258, B:66:0x0273, B:67:0x02ca, B:68:0x02ec, B:78:0x03e0, B:84:0x04b4, B:86:0x04c0, B:90:0x04d1, B:71:0x02f9, B:77:0x038c, B:74:0x0306, B:76:0x0310, B:79:0x0453, B:83:0x0464, B:91:0x058e, B:30:0x01bb, B:33:0x01c8, B:142:0x0bce, B:143:0x0dce, B:36:0x01d5, B:138:0x0b93, B:39:0x01e2, B:42:0x01ef, B:129:0x0a31, B:136:0x0a86, B:132:0x0a6f, B:134:0x0a79, B:137:0x0b8c, B:45:0x01fc, B:48:0x0209, B:51:0x0216, B:54:0x0223, B:144:0x0dd5, B:145:0x0de9), top: B:159:0x00b3, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0310 A[Catch: all -> 0x0e02, all -> 0x0e34, TryCatch #1 {all -> 0x0e02, blocks: (B:7:0x00b3, B:8:0x00d5, B:9:0x0160, B:92:0x0595, B:95:0x05bd, B:97:0x05f4, B:101:0x0604, B:102:0x065e, B:103:0x0680, B:112:0x06a7, B:124:0x0a1b, B:106:0x068d, B:109:0x069a, B:113:0x06bb, B:114:0x079b, B:115:0x07d1, B:119:0x07fb, B:120:0x09eb, B:122:0x0a03, B:123:0x0a1a, B:125:0x0a21, B:12:0x016d, B:15:0x017a, B:18:0x0187, B:21:0x0194, B:24:0x01a1, B:27:0x01ae, B:57:0x0230, B:59:0x0258, B:66:0x0273, B:67:0x02ca, B:68:0x02ec, B:78:0x03e0, B:84:0x04b4, B:86:0x04c0, B:90:0x04d1, B:71:0x02f9, B:77:0x038c, B:74:0x0306, B:76:0x0310, B:79:0x0453, B:83:0x0464, B:91:0x058e, B:30:0x01bb, B:33:0x01c8, B:142:0x0bce, B:143:0x0dce, B:36:0x01d5, B:138:0x0b93, B:39:0x01e2, B:42:0x01ef, B:129:0x0a31, B:136:0x0a86, B:132:0x0a6f, B:134:0x0a79, B:137:0x0b8c, B:45:0x01fc, B:48:0x0209, B:51:0x0216, B:54:0x0223, B:144:0x0dd5, B:145:0x0de9), top: B:159:0x00b3, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x038c A[Catch: all -> 0x0e02, all -> 0x0e34, TryCatch #1 {all -> 0x0e02, blocks: (B:7:0x00b3, B:8:0x00d5, B:9:0x0160, B:92:0x0595, B:95:0x05bd, B:97:0x05f4, B:101:0x0604, B:102:0x065e, B:103:0x0680, B:112:0x06a7, B:124:0x0a1b, B:106:0x068d, B:109:0x069a, B:113:0x06bb, B:114:0x079b, B:115:0x07d1, B:119:0x07fb, B:120:0x09eb, B:122:0x0a03, B:123:0x0a1a, B:125:0x0a21, B:12:0x016d, B:15:0x017a, B:18:0x0187, B:21:0x0194, B:24:0x01a1, B:27:0x01ae, B:57:0x0230, B:59:0x0258, B:66:0x0273, B:67:0x02ca, B:68:0x02ec, B:78:0x03e0, B:84:0x04b4, B:86:0x04c0, B:90:0x04d1, B:71:0x02f9, B:77:0x038c, B:74:0x0306, B:76:0x0310, B:79:0x0453, B:83:0x0464, B:91:0x058e, B:30:0x01bb, B:33:0x01c8, B:142:0x0bce, B:143:0x0dce, B:36:0x01d5, B:138:0x0b93, B:39:0x01e2, B:42:0x01ef, B:129:0x0a31, B:136:0x0a86, B:132:0x0a6f, B:134:0x0a79, B:137:0x0b8c, B:45:0x01fc, B:48:0x0209, B:51:0x0216, B:54:0x0223, B:144:0x0dd5, B:145:0x0de9), top: B:159:0x00b3, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x03e0 A[Catch: all -> 0x0e02, all -> 0x0e34, TryCatch #1 {all -> 0x0e02, blocks: (B:7:0x00b3, B:8:0x00d5, B:9:0x0160, B:92:0x0595, B:95:0x05bd, B:97:0x05f4, B:101:0x0604, B:102:0x065e, B:103:0x0680, B:112:0x06a7, B:124:0x0a1b, B:106:0x068d, B:109:0x069a, B:113:0x06bb, B:114:0x079b, B:115:0x07d1, B:119:0x07fb, B:120:0x09eb, B:122:0x0a03, B:123:0x0a1a, B:125:0x0a21, B:12:0x016d, B:15:0x017a, B:18:0x0187, B:21:0x0194, B:24:0x01a1, B:27:0x01ae, B:57:0x0230, B:59:0x0258, B:66:0x0273, B:67:0x02ca, B:68:0x02ec, B:78:0x03e0, B:84:0x04b4, B:86:0x04c0, B:90:0x04d1, B:71:0x02f9, B:77:0x038c, B:74:0x0306, B:76:0x0310, B:79:0x0453, B:83:0x0464, B:91:0x058e, B:30:0x01bb, B:33:0x01c8, B:142:0x0bce, B:143:0x0dce, B:36:0x01d5, B:138:0x0b93, B:39:0x01e2, B:42:0x01ef, B:129:0x0a31, B:136:0x0a86, B:132:0x0a6f, B:134:0x0a79, B:137:0x0b8c, B:45:0x01fc, B:48:0x0209, B:51:0x0216, B:54:0x0223, B:144:0x0dd5, B:145:0x0de9), top: B:159:0x00b3, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0453 A[Catch: all -> 0x0e02, all -> 0x0e34, TryCatch #1 {all -> 0x0e02, blocks: (B:7:0x00b3, B:8:0x00d5, B:9:0x0160, B:92:0x0595, B:95:0x05bd, B:97:0x05f4, B:101:0x0604, B:102:0x065e, B:103:0x0680, B:112:0x06a7, B:124:0x0a1b, B:106:0x068d, B:109:0x069a, B:113:0x06bb, B:114:0x079b, B:115:0x07d1, B:119:0x07fb, B:120:0x09eb, B:122:0x0a03, B:123:0x0a1a, B:125:0x0a21, B:12:0x016d, B:15:0x017a, B:18:0x0187, B:21:0x0194, B:24:0x01a1, B:27:0x01ae, B:57:0x0230, B:59:0x0258, B:66:0x0273, B:67:0x02ca, B:68:0x02ec, B:78:0x03e0, B:84:0x04b4, B:86:0x04c0, B:90:0x04d1, B:71:0x02f9, B:77:0x038c, B:74:0x0306, B:76:0x0310, B:79:0x0453, B:83:0x0464, B:91:0x058e, B:30:0x01bb, B:33:0x01c8, B:142:0x0bce, B:143:0x0dce, B:36:0x01d5, B:138:0x0b93, B:39:0x01e2, B:42:0x01ef, B:129:0x0a31, B:136:0x0a86, B:132:0x0a6f, B:134:0x0a79, B:137:0x0b8c, B:45:0x01fc, B:48:0x0209, B:51:0x0216, B:54:0x0223, B:144:0x0dd5, B:145:0x0de9), top: B:159:0x00b3, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x045d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0462  */
    /* JADX WARN: Code duplicated, block: B:86:0x04c0 A[Catch: all -> 0x0e02, all -> 0x0e34, TryCatch #1 {all -> 0x0e02, blocks: (B:7:0x00b3, B:8:0x00d5, B:9:0x0160, B:92:0x0595, B:95:0x05bd, B:97:0x05f4, B:101:0x0604, B:102:0x065e, B:103:0x0680, B:112:0x06a7, B:124:0x0a1b, B:106:0x068d, B:109:0x069a, B:113:0x06bb, B:114:0x079b, B:115:0x07d1, B:119:0x07fb, B:120:0x09eb, B:122:0x0a03, B:123:0x0a1a, B:125:0x0a21, B:12:0x016d, B:15:0x017a, B:18:0x0187, B:21:0x0194, B:24:0x01a1, B:27:0x01ae, B:57:0x0230, B:59:0x0258, B:66:0x0273, B:67:0x02ca, B:68:0x02ec, B:78:0x03e0, B:84:0x04b4, B:86:0x04c0, B:90:0x04d1, B:71:0x02f9, B:77:0x038c, B:74:0x0306, B:76:0x0310, B:79:0x0453, B:83:0x0464, B:91:0x058e, B:30:0x01bb, B:33:0x01c8, B:142:0x0bce, B:143:0x0dce, B:36:0x01d5, B:138:0x0b93, B:39:0x01e2, B:42:0x01ef, B:129:0x0a31, B:136:0x0a86, B:132:0x0a6f, B:134:0x0a79, B:137:0x0b8c, B:45:0x01fc, B:48:0x0209, B:51:0x0216, B:54:0x0223, B:144:0x0dd5, B:145:0x0de9), top: B:159:0x00b3, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:95:0x05bd A[Catch: all -> 0x0e02, all -> 0x0e34, TryCatch #1 {all -> 0x0e02, blocks: (B:7:0x00b3, B:8:0x00d5, B:9:0x0160, B:92:0x0595, B:95:0x05bd, B:97:0x05f4, B:101:0x0604, B:102:0x065e, B:103:0x0680, B:112:0x06a7, B:124:0x0a1b, B:106:0x068d, B:109:0x069a, B:113:0x06bb, B:114:0x079b, B:115:0x07d1, B:119:0x07fb, B:120:0x09eb, B:122:0x0a03, B:123:0x0a1a, B:125:0x0a21, B:12:0x016d, B:15:0x017a, B:18:0x0187, B:21:0x0194, B:24:0x01a1, B:27:0x01ae, B:57:0x0230, B:59:0x0258, B:66:0x0273, B:67:0x02ca, B:68:0x02ec, B:78:0x03e0, B:84:0x04b4, B:86:0x04c0, B:90:0x04d1, B:71:0x02f9, B:77:0x038c, B:74:0x0306, B:76:0x0310, B:79:0x0453, B:83:0x0464, B:91:0x058e, B:30:0x01bb, B:33:0x01c8, B:142:0x0bce, B:143:0x0dce, B:36:0x01d5, B:138:0x0b93, B:39:0x01e2, B:42:0x01ef, B:129:0x0a31, B:136:0x0a86, B:132:0x0a6f, B:134:0x0a79, B:137:0x0b8c, B:45:0x01fc, B:48:0x0209, B:51:0x0216, B:54:0x0223, B:144:0x0dd5, B:145:0x0de9), top: B:159:0x00b3, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x05f4 A[Catch: all -> 0x0e02, all -> 0x0e34, TryCatch #1 {all -> 0x0e02, blocks: (B:7:0x00b3, B:8:0x00d5, B:9:0x0160, B:92:0x0595, B:95:0x05bd, B:97:0x05f4, B:101:0x0604, B:102:0x065e, B:103:0x0680, B:112:0x06a7, B:124:0x0a1b, B:106:0x068d, B:109:0x069a, B:113:0x06bb, B:114:0x079b, B:115:0x07d1, B:119:0x07fb, B:120:0x09eb, B:122:0x0a03, B:123:0x0a1a, B:125:0x0a21, B:12:0x016d, B:15:0x017a, B:18:0x0187, B:21:0x0194, B:24:0x01a1, B:27:0x01ae, B:57:0x0230, B:59:0x0258, B:66:0x0273, B:67:0x02ca, B:68:0x02ec, B:78:0x03e0, B:84:0x04b4, B:86:0x04c0, B:90:0x04d1, B:71:0x02f9, B:77:0x038c, B:74:0x0306, B:76:0x0310, B:79:0x0453, B:83:0x0464, B:91:0x058e, B:30:0x01bb, B:33:0x01c8, B:142:0x0bce, B:143:0x0dce, B:36:0x01d5, B:138:0x0b93, B:39:0x01e2, B:42:0x01ef, B:129:0x0a31, B:136:0x0a86, B:132:0x0a6f, B:134:0x0a79, B:137:0x0b8c, B:45:0x01fc, B:48:0x0209, B:51:0x0216, B:54:0x0223, B:144:0x0dd5, B:145:0x0de9), top: B:159:0x00b3, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x05fe  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v49, types: [float, long] */
    /* JADX WARN: Type inference failed for: r3v132, types: [float, long] */
    /* JADX WARN: Type inference failed for: r3v40, types: [float, long] */
    public static final void drawNewPremiumEffects(DrawScope $this$drawNewPremiumEffects, List<NativeFrameEffect> list, float phase, Path path) {
        int i;
        float p;
        String kind;
        float f;
        String kind2;
        float f2;
        float f3;
        int i2;
        float f4;
        float fSin;
        float f5;
        float f6;
        float f7;
        String kind3;
        int i3;
        int i4;
        float f8;
        float fFade;
        float f9;
        long j;
        float f10;
        DrawContext drawContext;
        long j2;
        float f11;
        Intrinsics.checkNotNullParameter($this$drawNewPremiumEffects, "<this>");
        Intrinsics.checkNotNullParameter(list, "effects");
        Intrinsics.checkNotNullParameter(path, "path");
        for (NativeFrameEffect effect : list) {
            float t = (phase + effect.getPhase()) % 1.0f;
            float r = effect.getRadius();
            long color = effect.m1023getColor0d7_KjU();
            long bright = ColorKt.lerp-jxsXWHM(color, Color.Companion.getWhite-0d7_KjU(), 0.48f);
            float left$iv = effect.getX();
            float top$iv = effect.getY();
            $this$drawNewPremiumEffects.getDrawContext().getTransform().translate(left$iv, top$iv);
            try {
                float degrees$iv = effect.getAngle();
                long pivot$iv = Offset.Companion.getZero-F1C5BW0();
                DrawContext $this$withTransform_u24lambda_u240$iv$iv = $this$drawNewPremiumEffects.getDrawContext();
                long previousSize$iv$iv = $this$withTransform_u24lambda_u240$iv$iv.getSize-NH-jbRc();
                $this$withTransform_u24lambda_u240$iv$iv.getCanvas().save();
                try {
                    $this$withTransform_u24lambda_u240$iv$iv.getTransform().rotate-Uv8p0NA(degrees$iv, pivot$iv);
                    String kind4 = effect.getKind();
                    switch (kind4.hashCode()) {
                        case -991674327:
                            if (!kind4.equals("petals")) {
                                throw new IllegalStateException(("Unknown Premium frame effect: " + effect.getKind()).toString());
                            }
                            kind3 = effect.getKind();
                            i3 = 0;
                            while (i3 < 7) {
                                i4 = i3;
                                f8 = (t + (i4 / 7.0f)) % 1.0f;
                                fFade = fade(f8);
                                float fSin2 = (float) Math.sin((f8 * TURN) + (i4 * 2.1f));
                                if (!Intrinsics.areEqual(kind3, "ember") || Intrinsics.areEqual(kind3, "firefly")) {
                                    f9 = -1.0f;
                                } else {
                                    f9 = 1.0f;
                                }
                                float f12 = f9;
                                j = Offset.constructor-impl((((long) Float.floatToRawIntBits((fSin2 * r) * 0.9f)) << 32) | (((long) Float.floatToRawIntBits(f12 * (f8 - 0.46f) * r * 2.9f)) & 4294967295L));
                                f10 = r * (0.1f + ((i4 % 3) * 0.055f));
                                switch (kind3) {
                                    case "firefly":
                                        m1030drawFrameStarz1G9F38($this$drawNewPremiumEffects, j, f10, fFade, color, bright, path);
                                    case "ink":
                                        DrawScope.drawOval-n-J9OG0$default($this$drawNewPremiumEffects, Color.copy-wmQWz5c$default(color, fFade * 0.75f, 0.0f, 0.0f, 0.0f, 14, (Object) null), Offset.minus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f10 * 0.64f)) & 4294967295L))), Size.constructor-impl((((long) Float.floatToRawIntBits(f10 * 2.0f)) << 32) | (((long) Float.floatToRawIntBits(f10 * 1.28f)) & 4294967295L)), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                                        DrawScope.drawCircle-VaOC9Bg$default($this$drawNewPremiumEffects, Color.copy-wmQWz5c$default(bright, fFade * 0.75f, 0.0f, 0.0f, 0.0f, 14, (Object) null), f10 * 0.22f, Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(-f10)) & 4294967295L))), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                                    case "crystal":
                                        m1030drawFrameStarz1G9F38($this$drawNewPremiumEffects, j, f10, fFade, color, bright, path);
                                    default:
                                        float f13 = (f8 * 300.0f) + (i4 * 35.0f);
                                        drawContext = $this$drawNewPremiumEffects.getDrawContext();
                                        j2 = drawContext.getSize-NH-jbRc();
                                        drawContext.getCanvas().save();
                                        try {
                                            drawContext.getTransform().rotate-Uv8p0NA(f13, j);
                                            if (Intrinsics.areEqual(kind3, "leaf")) {
                                                f11 = 0.46f;
                                            } else {
                                                f11 = 0.68f;
                                            }
                                            float f14 = f10 * f11;
                                            path.reset();
                                            path.moveTo(Float.intBitsToFloat((int) (path >> 32)), Float.intBitsToFloat((int) path) - f10);
                                            path.cubicTo(Float.intBitsToFloat((int) (j >> 32)) + (f14 * 1.8f), Float.intBitsToFloat((int) path) - (f10 * 0.4f), Float.intBitsToFloat((int) (path >> 32)) + f14, Float.intBitsToFloat((int) path) + (f10 * 0.45f), Float.intBitsToFloat((int) (path >> 32)), Float.intBitsToFloat((int) path) + f10);
                                            float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - f14;
                                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) j) + (f10 * 0.65f);
                                            ?? IntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - (f14 * 1.7f);
                                            path.cubicTo(fIntBitsToFloat, fIntBitsToFloat2, (float) IntBitsToFloat, Float.intBitsToFloat((int) IntBitsToFloat) - (f10 * 0.45f), Float.intBitsToFloat((int) (IntBitsToFloat >> 32)), Float.intBitsToFloat((int) IntBitsToFloat) - f10);
                                            path.close();
                                            DrawScope.drawPath-LG529CI$default($this$drawNewPremiumEffects, path, Color.copy-wmQWz5c$default(color, fFade * 0.95f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
                                            DrawScope.drawLine-NGM6Ib0$default($this$drawNewPremiumEffects, Color.copy-wmQWz5c$default(bright, fFade * 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits((-f10) * 0.65f)) & 4294967295L))), Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(f14 * 0.24f)) << 32) | (((long) Float.floatToRawIntBits(f10 * 0.35f)) & 4294967295L))), f10 * 0.21f, StrokeCap.Companion.getRound-KaPHkGw(), (PathEffect) null, 0.0f, (ColorFilter) null, 0, 480, (Object) null);
                                            drawContext.getCanvas().restore();
                                            drawContext.setSize-uvyYCjk(j2);
                                        } catch (Throwable th) {
                                            drawContext.getCanvas().restore();
                                            drawContext.setSize-uvyYCjk(j2);
                                            throw th;
                                        }
                                }
                            }
                            Unit unit = Unit.INSTANCE;
                            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
                            $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
                            $this$drawNewPremiumEffects.getDrawContext().getTransform().translate(-left$iv, -top$iv);
                            break;
                        case -849452419:
                            if (!kind4.equals("firefly")) {
                                throw new IllegalStateException(("Unknown Premium frame effect: " + effect.getKind()).toString());
                            }
                            kind3 = effect.getKind();
                            i3 = 0;
                            while (i3 < 7) {
                                i4 = i3;
                                f8 = (t + (i4 / 7.0f)) % 1.0f;
                                fFade = fade(f8);
                                float fSin3 = (float) Math.sin((f8 * TURN) + (i4 * 2.1f));
                                if (Intrinsics.areEqual(kind3, "ember")) {
                                    f9 = -1.0f;
                                } else {
                                    f9 = -1.0f;
                                }
                                float f15 = f9;
                                j = Offset.constructor-impl((((long) Float.floatToRawIntBits((fSin3 * r) * 0.9f)) << 32) | (((long) Float.floatToRawIntBits(f15 * (f8 - 0.46f) * r * 2.9f)) & 4294967295L));
                                f10 = r * (0.1f + ((i4 % 3) * 0.055f));
                                switch (kind3) {
                                    case -849452419:
                                        if (kind3.equals("firefly")) {
                                            float f16 = (f8 * 300.0f) + (i4 * 35.0f);
                                            drawContext = $this$drawNewPremiumEffects.getDrawContext();
                                            j2 = drawContext.getSize-NH-jbRc();
                                            drawContext.getCanvas().save();
                                            drawContext.getTransform().rotate-Uv8p0NA(f16, j);
                                            if (Intrinsics.areEqual(kind3, "leaf")) {
                                                f11 = 0.46f;
                                            } else {
                                                f11 = 0.68f;
                                            }
                                            float f17 = f10 * f11;
                                            path.reset();
                                            path.moveTo(Float.intBitsToFloat((int) (path >> 32)), Float.intBitsToFloat((int) path) - f10);
                                            path.cubicTo(Float.intBitsToFloat((int) (j >> 32)) + (f17 * 1.8f), Float.intBitsToFloat((int) path) - (f10 * 0.4f), Float.intBitsToFloat((int) (path >> 32)) + f17, Float.intBitsToFloat((int) path) + (f10 * 0.45f), Float.intBitsToFloat((int) (path >> 32)), Float.intBitsToFloat((int) path) + f10);
                                            float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j >> 32)) - f17;
                                            float fIntBitsToFloat4 = Float.intBitsToFloat((int) j) + (f10 * 0.65f);
                                            ?? IntBitsToFloat2 = Float.intBitsToFloat((int) (j >> 32)) - (f17 * 1.7f);
                                            path.cubicTo(fIntBitsToFloat3, fIntBitsToFloat4, (float) IntBitsToFloat2, Float.intBitsToFloat((int) IntBitsToFloat2) - (f10 * 0.45f), Float.intBitsToFloat((int) (IntBitsToFloat2 >> 32)), Float.intBitsToFloat((int) IntBitsToFloat2) - f10);
                                            path.close();
                                            DrawScope.drawPath-LG529CI$default($this$drawNewPremiumEffects, path, Color.copy-wmQWz5c$default(color, fFade * 0.95f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
                                            DrawScope.drawLine-NGM6Ib0$default($this$drawNewPremiumEffects, Color.copy-wmQWz5c$default(bright, fFade * 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits((-f10) * 0.65f)) & 4294967295L))), Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(f17 * 0.24f)) << 32) | (((long) Float.floatToRawIntBits(f10 * 0.35f)) & 4294967295L))), f10 * 0.21f, StrokeCap.Companion.getRound-KaPHkGw(), (PathEffect) null, 0.0f, (ColorFilter) null, 0, 480, (Object) null);
                                            drawContext.getCanvas().restore();
                                            drawContext.setSize-uvyYCjk(j2);
                                        } else {
                                            m1030drawFrameStarz1G9F38($this$drawNewPremiumEffects, j, f10, fFade, color, bright, path);
                                        }
                                        break;
                                    case 104422:
                                        if (kind3.equals("ink")) {
                                            float f18 = (f8 * 300.0f) + (i4 * 35.0f);
                                            drawContext = $this$drawNewPremiumEffects.getDrawContext();
                                            j2 = drawContext.getSize-NH-jbRc();
                                            drawContext.getCanvas().save();
                                            drawContext.getTransform().rotate-Uv8p0NA(f18, j);
                                            if (Intrinsics.areEqual(kind3, "leaf")) {
                                                f11 = 0.46f;
                                            } else {
                                                f11 = 0.68f;
                                            }
                                            float f19 = f10 * f11;
                                            path.reset();
                                            path.moveTo(Float.intBitsToFloat((int) (path >> 32)), Float.intBitsToFloat((int) path) - f10);
                                            path.cubicTo(Float.intBitsToFloat((int) (j >> 32)) + (f19 * 1.8f), Float.intBitsToFloat((int) path) - (f10 * 0.4f), Float.intBitsToFloat((int) (path >> 32)) + f19, Float.intBitsToFloat((int) path) + (f10 * 0.45f), Float.intBitsToFloat((int) (path >> 32)), Float.intBitsToFloat((int) path) + f10);
                                            float fIntBitsToFloat5 = Float.intBitsToFloat((int) (j >> 32)) - f19;
                                            float fIntBitsToFloat6 = Float.intBitsToFloat((int) j) + (f10 * 0.65f);
                                            ?? IntBitsToFloat3 = Float.intBitsToFloat((int) (j >> 32)) - (f19 * 1.7f);
                                            path.cubicTo(fIntBitsToFloat5, fIntBitsToFloat6, (float) IntBitsToFloat3, Float.intBitsToFloat((int) IntBitsToFloat3) - (f10 * 0.45f), Float.intBitsToFloat((int) (IntBitsToFloat3 >> 32)), Float.intBitsToFloat((int) IntBitsToFloat3) - f10);
                                            path.close();
                                            DrawScope.drawPath-LG529CI$default($this$drawNewPremiumEffects, path, Color.copy-wmQWz5c$default(color, fFade * 0.95f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
                                            DrawScope.drawLine-NGM6Ib0$default($this$drawNewPremiumEffects, Color.copy-wmQWz5c$default(bright, fFade * 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits((-f10) * 0.65f)) & 4294967295L))), Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(f19 * 0.24f)) << 32) | (((long) Float.floatToRawIntBits(f10 * 0.35f)) & 4294967295L))), f10 * 0.21f, StrokeCap.Companion.getRound-KaPHkGw(), (PathEffect) null, 0.0f, (ColorFilter) null, 0, 480, (Object) null);
                                            drawContext.getCanvas().restore();
                                            drawContext.setSize-uvyYCjk(j2);
                                        } else {
                                            DrawScope.drawOval-n-J9OG0$default($this$drawNewPremiumEffects, Color.copy-wmQWz5c$default(color, fFade * 0.75f, 0.0f, 0.0f, 0.0f, 14, (Object) null), Offset.minus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f10 * 0.64f)) & 4294967295L))), Size.constructor-impl((((long) Float.floatToRawIntBits(f10 * 2.0f)) << 32) | (((long) Float.floatToRawIntBits(f10 * 1.28f)) & 4294967295L)), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                                            DrawScope.drawCircle-VaOC9Bg$default($this$drawNewPremiumEffects, Color.copy-wmQWz5c$default(bright, fFade * 0.75f, 0.0f, 0.0f, 0.0f, 14, (Object) null), f10 * 0.22f, Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(-f10)) & 4294967295L))), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                                        }
                                        break;
                                    case 1047561014:
                                        if (kind3.equals("crystal")) {
                                            float f110 = (f8 * 300.0f) + (i4 * 35.0f);
                                            drawContext = $this$drawNewPremiumEffects.getDrawContext();
                                            j2 = drawContext.getSize-NH-jbRc();
                                            drawContext.getCanvas().save();
                                            drawContext.getTransform().rotate-Uv8p0NA(f110, j);
                                            if (Intrinsics.areEqual(kind3, "leaf")) {
                                                f11 = 0.46f;
                                            } else {
                                                f11 = 0.68f;
                                            }
                                            float f111 = f10 * f11;
                                            path.reset();
                                            path.moveTo(Float.intBitsToFloat((int) (path >> 32)), Float.intBitsToFloat((int) path) - f10);
                                            path.cubicTo(Float.intBitsToFloat((int) (j >> 32)) + (f111 * 1.8f), Float.intBitsToFloat((int) path) - (f10 * 0.4f), Float.intBitsToFloat((int) (path >> 32)) + f111, Float.intBitsToFloat((int) path) + (f10 * 0.45f), Float.intBitsToFloat((int) (path >> 32)), Float.intBitsToFloat((int) path) + f10);
                                            float fIntBitsToFloat7 = Float.intBitsToFloat((int) (j >> 32)) - f111;
                                            float fIntBitsToFloat8 = Float.intBitsToFloat((int) j) + (f10 * 0.65f);
                                            ?? IntBitsToFloat4 = Float.intBitsToFloat((int) (j >> 32)) - (f111 * 1.7f);
                                            path.cubicTo(fIntBitsToFloat7, fIntBitsToFloat8, (float) IntBitsToFloat4, Float.intBitsToFloat((int) IntBitsToFloat4) - (f10 * 0.45f), Float.intBitsToFloat((int) (IntBitsToFloat4 >> 32)), Float.intBitsToFloat((int) IntBitsToFloat4) - f10);
                                            path.close();
                                            DrawScope.drawPath-LG529CI$default($this$drawNewPremiumEffects, path, Color.copy-wmQWz5c$default(color, fFade * 0.95f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
                                            DrawScope.drawLine-NGM6Ib0$default($this$drawNewPremiumEffects, Color.copy-wmQWz5c$default(bright, fFade * 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits((-f10) * 0.65f)) & 4294967295L))), Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(f111 * 0.24f)) << 32) | (((long) Float.floatToRawIntBits(f10 * 0.35f)) & 4294967295L))), f10 * 0.21f, StrokeCap.Companion.getRound-KaPHkGw(), (PathEffect) null, 0.0f, (ColorFilter) null, 0, 480, (Object) null);
                                            drawContext.getCanvas().restore();
                                            drawContext.setSize-uvyYCjk(j2);
                                        } else {
                                            m1030drawFrameStarz1G9F38($this$drawNewPremiumEffects, j, f10, fFade, color, bright, path);
                                        }
                                        break;
                                    default:
                                        float f112 = (f8 * 300.0f) + (i4 * 35.0f);
                                        drawContext = $this$drawNewPremiumEffects.getDrawContext();
                                        j2 = drawContext.getSize-NH-jbRc();
                                        drawContext.getCanvas().save();
                                        drawContext.getTransform().rotate-Uv8p0NA(f112, j);
                                        if (Intrinsics.areEqual(kind3, "leaf")) {
                                            f11 = 0.46f;
                                        } else {
                                            f11 = 0.68f;
                                        }
                                        float f113 = f10 * f11;
                                        path.reset();
                                        path.moveTo(Float.intBitsToFloat((int) (path >> 32)), Float.intBitsToFloat((int) path) - f10);
                                        path.cubicTo(Float.intBitsToFloat((int) (j >> 32)) + (f113 * 1.8f), Float.intBitsToFloat((int) path) - (f10 * 0.4f), Float.intBitsToFloat((int) (path >> 32)) + f113, Float.intBitsToFloat((int) path) + (f10 * 0.45f), Float.intBitsToFloat((int) (path >> 32)), Float.intBitsToFloat((int) path) + f10);
                                        float fIntBitsToFloat9 = Float.intBitsToFloat((int) (j >> 32)) - f113;
                                        float fIntBitsToFloat10 = Float.intBitsToFloat((int) j) + (f10 * 0.65f);
                                        ?? IntBitsToFloat5 = Float.intBitsToFloat((int) (j >> 32)) - (f113 * 1.7f);
                                        path.cubicTo(fIntBitsToFloat9, fIntBitsToFloat10, (float) IntBitsToFloat5, Float.intBitsToFloat((int) IntBitsToFloat5) - (f10 * 0.45f), Float.intBitsToFloat((int) (IntBitsToFloat5 >> 32)), Float.intBitsToFloat((int) IntBitsToFloat5) - f10);
                                        path.close();
                                        DrawScope.drawPath-LG529CI$default($this$drawNewPremiumEffects, path, Color.copy-wmQWz5c$default(color, fFade * 0.95f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
                                        DrawScope.drawLine-NGM6Ib0$default($this$drawNewPremiumEffects, Color.copy-wmQWz5c$default(bright, fFade * 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits((-f10) * 0.65f)) & 4294967295L))), Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(f113 * 0.24f)) << 32) | (((long) Float.floatToRawIntBits(f10 * 0.35f)) & 4294967295L))), f10 * 0.21f, StrokeCap.Companion.getRound-KaPHkGw(), (PathEffect) null, 0.0f, (ColorFilter) null, 0, 480, (Object) null);
                                        drawContext.getCanvas().restore();
                                        drawContext.setSize-uvyYCjk(j2);
                                        break;
                                }
                            }
                            Unit unit2 = Unit.INSTANCE;
                            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
                            $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
                            $this$drawNewPremiumEffects.getDrawContext().getTransform().translate(-left$iv, -top$iv);
                            break;
                        case 104422:
                            if (!kind4.equals("ink")) {
                                throw new IllegalStateException(("Unknown Premium frame effect: " + effect.getKind()).toString());
                            }
                            kind3 = effect.getKind();
                            i3 = 0;
                            while (i3 < 7) {
                                i4 = i3;
                                f8 = (t + (i4 / 7.0f)) % 1.0f;
                                fFade = fade(f8);
                                float fSin4 = (float) Math.sin((f8 * TURN) + (i4 * 2.1f));
                                if (Intrinsics.areEqual(kind3, "ember")) {
                                    f9 = -1.0f;
                                } else {
                                    f9 = -1.0f;
                                }
                                float f114 = f9;
                                j = Offset.constructor-impl((((long) Float.floatToRawIntBits((fSin4 * r) * 0.9f)) << 32) | (((long) Float.floatToRawIntBits(f114 * (f8 - 0.46f) * r * 2.9f)) & 4294967295L));
                                f10 = r * (0.1f + ((i4 % 3) * 0.055f));
                                switch (kind3) {
                                    case -849452419:
                                        if (kind3.equals("firefly")) {
                                            float f115 = (f8 * 300.0f) + (i4 * 35.0f);
                                            drawContext = $this$drawNewPremiumEffects.getDrawContext();
                                            j2 = drawContext.getSize-NH-jbRc();
                                            drawContext.getCanvas().save();
                                            drawContext.getTransform().rotate-Uv8p0NA(f115, j);
                                            if (Intrinsics.areEqual(kind3, "leaf")) {
                                                f11 = 0.46f;
                                            } else {
                                                f11 = 0.68f;
                                            }
                                            float f116 = f10 * f11;
                                            path.reset();
                                            path.moveTo(Float.intBitsToFloat((int) (path >> 32)), Float.intBitsToFloat((int) path) - f10);
                                            path.cubicTo(Float.intBitsToFloat((int) (j >> 32)) + (f116 * 1.8f), Float.intBitsToFloat((int) path) - (f10 * 0.4f), Float.intBitsToFloat((int) (path >> 32)) + f116, Float.intBitsToFloat((int) path) + (f10 * 0.45f), Float.intBitsToFloat((int) (path >> 32)), Float.intBitsToFloat((int) path) + f10);
                                            float fIntBitsToFloat11 = Float.intBitsToFloat((int) (j >> 32)) - f116;
                                            float fIntBitsToFloat12 = Float.intBitsToFloat((int) j) + (f10 * 0.65f);
                                            ?? IntBitsToFloat6 = Float.intBitsToFloat((int) (j >> 32)) - (f116 * 1.7f);
                                            path.cubicTo(fIntBitsToFloat11, fIntBitsToFloat12, (float) IntBitsToFloat6, Float.intBitsToFloat((int) IntBitsToFloat6) - (f10 * 0.45f), Float.intBitsToFloat((int) (IntBitsToFloat6 >> 32)), Float.intBitsToFloat((int) IntBitsToFloat6) - f10);
                                            path.close();
                                            DrawScope.drawPath-LG529CI$default($this$drawNewPremiumEffects, path, Color.copy-wmQWz5c$default(color, fFade * 0.95f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
                                            DrawScope.drawLine-NGM6Ib0$default($this$drawNewPremiumEffects, Color.copy-wmQWz5c$default(bright, fFade * 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits((-f10) * 0.65f)) & 4294967295L))), Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(f116 * 0.24f)) << 32) | (((long) Float.floatToRawIntBits(f10 * 0.35f)) & 4294967295L))), f10 * 0.21f, StrokeCap.Companion.getRound-KaPHkGw(), (PathEffect) null, 0.0f, (ColorFilter) null, 0, 480, (Object) null);
                                            drawContext.getCanvas().restore();
                                            drawContext.setSize-uvyYCjk(j2);
                                        } else {
                                            m1030drawFrameStarz1G9F38($this$drawNewPremiumEffects, j, f10, fFade, color, bright, path);
                                        }
                                        break;
                                    case 104422:
                                        if (kind3.equals("ink")) {
                                            float f117 = (f8 * 300.0f) + (i4 * 35.0f);
                                            drawContext = $this$drawNewPremiumEffects.getDrawContext();
                                            j2 = drawContext.getSize-NH-jbRc();
                                            drawContext.getCanvas().save();
                                            drawContext.getTransform().rotate-Uv8p0NA(f117, j);
                                            if (Intrinsics.areEqual(kind3, "leaf")) {
                                                f11 = 0.46f;
                                            } else {
                                                f11 = 0.68f;
                                            }
                                            float f118 = f10 * f11;
                                            path.reset();
                                            path.moveTo(Float.intBitsToFloat((int) (path >> 32)), Float.intBitsToFloat((int) path) - f10);
                                            path.cubicTo(Float.intBitsToFloat((int) (j >> 32)) + (f118 * 1.8f), Float.intBitsToFloat((int) path) - (f10 * 0.4f), Float.intBitsToFloat((int) (path >> 32)) + f118, Float.intBitsToFloat((int) path) + (f10 * 0.45f), Float.intBitsToFloat((int) (path >> 32)), Float.intBitsToFloat((int) path) + f10);
                                            float fIntBitsToFloat13 = Float.intBitsToFloat((int) (j >> 32)) - f118;
                                            float fIntBitsToFloat14 = Float.intBitsToFloat((int) j) + (f10 * 0.65f);
                                            ?? IntBitsToFloat7 = Float.intBitsToFloat((int) (j >> 32)) - (f118 * 1.7f);
                                            path.cubicTo(fIntBitsToFloat13, fIntBitsToFloat14, (float) IntBitsToFloat7, Float.intBitsToFloat((int) IntBitsToFloat7) - (f10 * 0.45f), Float.intBitsToFloat((int) (IntBitsToFloat7 >> 32)), Float.intBitsToFloat((int) IntBitsToFloat7) - f10);
                                            path.close();
                                            DrawScope.drawPath-LG529CI$default($this$drawNewPremiumEffects, path, Color.copy-wmQWz5c$default(color, fFade * 0.95f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
                                            DrawScope.drawLine-NGM6Ib0$default($this$drawNewPremiumEffects, Color.copy-wmQWz5c$default(bright, fFade * 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits((-f10) * 0.65f)) & 4294967295L))), Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(f118 * 0.24f)) << 32) | (((long) Float.floatToRawIntBits(f10 * 0.35f)) & 4294967295L))), f10 * 0.21f, StrokeCap.Companion.getRound-KaPHkGw(), (PathEffect) null, 0.0f, (ColorFilter) null, 0, 480, (Object) null);
                                            drawContext.getCanvas().restore();
                                            drawContext.setSize-uvyYCjk(j2);
                                        } else {
                                            DrawScope.drawOval-n-J9OG0$default($this$drawNewPremiumEffects, Color.copy-wmQWz5c$default(color, fFade * 0.75f, 0.0f, 0.0f, 0.0f, 14, (Object) null), Offset.minus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f10 * 0.64f)) & 4294967295L))), Size.constructor-impl((((long) Float.floatToRawIntBits(f10 * 2.0f)) << 32) | (((long) Float.floatToRawIntBits(f10 * 1.28f)) & 4294967295L)), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                                            DrawScope.drawCircle-VaOC9Bg$default($this$drawNewPremiumEffects, Color.copy-wmQWz5c$default(bright, fFade * 0.75f, 0.0f, 0.0f, 0.0f, 14, (Object) null), f10 * 0.22f, Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(-f10)) & 4294967295L))), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                                        }
                                        break;
                                    case 1047561014:
                                        if (kind3.equals("crystal")) {
                                            float f119 = (f8 * 300.0f) + (i4 * 35.0f);
                                            drawContext = $this$drawNewPremiumEffects.getDrawContext();
                                            j2 = drawContext.getSize-NH-jbRc();
                                            drawContext.getCanvas().save();
                                            drawContext.getTransform().rotate-Uv8p0NA(f119, j);
                                            if (Intrinsics.areEqual(kind3, "leaf")) {
                                                f11 = 0.46f;
                                            } else {
                                                f11 = 0.68f;
                                            }
                                            float f1110 = f10 * f11;
                                            path.reset();
                                            path.moveTo(Float.intBitsToFloat((int) (path >> 32)), Float.intBitsToFloat((int) path) - f10);
                                            path.cubicTo(Float.intBitsToFloat((int) (j >> 32)) + (f1110 * 1.8f), Float.intBitsToFloat((int) path) - (f10 * 0.4f), Float.intBitsToFloat((int) (path >> 32)) + f1110, Float.intBitsToFloat((int) path) + (f10 * 0.45f), Float.intBitsToFloat((int) (path >> 32)), Float.intBitsToFloat((int) path) + f10);
                                            float fIntBitsToFloat15 = Float.intBitsToFloat((int) (j >> 32)) - f1110;
                                            float fIntBitsToFloat16 = Float.intBitsToFloat((int) j) + (f10 * 0.65f);
                                            ?? IntBitsToFloat8 = Float.intBitsToFloat((int) (j >> 32)) - (f1110 * 1.7f);
                                            path.cubicTo(fIntBitsToFloat15, fIntBitsToFloat16, (float) IntBitsToFloat8, Float.intBitsToFloat((int) IntBitsToFloat8) - (f10 * 0.45f), Float.intBitsToFloat((int) (IntBitsToFloat8 >> 32)), Float.intBitsToFloat((int) IntBitsToFloat8) - f10);
                                            path.close();
                                            DrawScope.drawPath-LG529CI$default($this$drawNewPremiumEffects, path, Color.copy-wmQWz5c$default(color, fFade * 0.95f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
                                            DrawScope.drawLine-NGM6Ib0$default($this$drawNewPremiumEffects, Color.copy-wmQWz5c$default(bright, fFade * 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits((-f10) * 0.65f)) & 4294967295L))), Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(f1110 * 0.24f)) << 32) | (((long) Float.floatToRawIntBits(f10 * 0.35f)) & 4294967295L))), f10 * 0.21f, StrokeCap.Companion.getRound-KaPHkGw(), (PathEffect) null, 0.0f, (ColorFilter) null, 0, 480, (Object) null);
                                            drawContext.getCanvas().restore();
                                            drawContext.setSize-uvyYCjk(j2);
                                        } else {
                                            m1030drawFrameStarz1G9F38($this$drawNewPremiumEffects, j, f10, fFade, color, bright, path);
                                        }
                                        break;
                                    default:
                                        float f1111 = (f8 * 300.0f) + (i4 * 35.0f);
                                        drawContext = $this$drawNewPremiumEffects.getDrawContext();
                                        j2 = drawContext.getSize-NH-jbRc();
                                        drawContext.getCanvas().save();
                                        drawContext.getTransform().rotate-Uv8p0NA(f1111, j);
                                        if (Intrinsics.areEqual(kind3, "leaf")) {
                                            f11 = 0.46f;
                                        } else {
                                            f11 = 0.68f;
                                        }
                                        float f1112 = f10 * f11;
                                        path.reset();
                                        path.moveTo(Float.intBitsToFloat((int) (path >> 32)), Float.intBitsToFloat((int) path) - f10);
                                        path.cubicTo(Float.intBitsToFloat((int) (j >> 32)) + (f1112 * 1.8f), Float.intBitsToFloat((int) path) - (f10 * 0.4f), Float.intBitsToFloat((int) (path >> 32)) + f1112, Float.intBitsToFloat((int) path) + (f10 * 0.45f), Float.intBitsToFloat((int) (path >> 32)), Float.intBitsToFloat((int) path) + f10);
                                        float fIntBitsToFloat17 = Float.intBitsToFloat((int) (j >> 32)) - f1112;
                                        float fIntBitsToFloat18 = Float.intBitsToFloat((int) j) + (f10 * 0.65f);
                                        ?? IntBitsToFloat9 = Float.intBitsToFloat((int) (j >> 32)) - (f1112 * 1.7f);
                                        path.cubicTo(fIntBitsToFloat17, fIntBitsToFloat18, (float) IntBitsToFloat9, Float.intBitsToFloat((int) IntBitsToFloat9) - (f10 * 0.45f), Float.intBitsToFloat((int) (IntBitsToFloat9 >> 32)), Float.intBitsToFloat((int) IntBitsToFloat9) - f10);
                                        path.close();
                                        DrawScope.drawPath-LG529CI$default($this$drawNewPremiumEffects, path, Color.copy-wmQWz5c$default(color, fFade * 0.95f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
                                        DrawScope.drawLine-NGM6Ib0$default($this$drawNewPremiumEffects, Color.copy-wmQWz5c$default(bright, fFade * 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits((-f10) * 0.65f)) & 4294967295L))), Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(f1112 * 0.24f)) << 32) | (((long) Float.floatToRawIntBits(f10 * 0.35f)) & 4294967295L))), f10 * 0.21f, StrokeCap.Companion.getRound-KaPHkGw(), (PathEffect) null, 0.0f, (ColorFilter) null, 0, 480, (Object) null);
                                        drawContext.getCanvas().restore();
                                        drawContext.setSize-uvyYCjk(j2);
                                        break;
                                }
                            }
                            Unit unit3 = Unit.INSTANCE;
                            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
                            $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
                            $this$drawNewPremiumEffects.getDrawContext().getTransform().translate(-left$iv, -top$iv);
                            break;
                        case 3005795:
                            if (!kind4.equals("aura")) {
                                throw new IllegalStateException(("Unknown Premium frame effect: " + effect.getKind()).toString());
                            }
                            kind2 = effect.getKind();
                            if (!Intrinsics.areEqual(kind2, "spark") || Intrinsics.areEqual(kind2, "dash")) {
                                f2 = 3.0f;
                            } else {
                                f2 = 2.0f;
                            }
                            f3 = f2;
                            for (i2 = 0; i2 < 3; i2++) {
                                int i5 = i2;
                                f4 = ((t * f3) + (i5 / 3.0f)) % 1.0f;
                                float fFade2 = fade(f4);
                                fSin = ((i5 - 1) * r * 0.28f) + (((float) Math.sin(f4 * TURN)) * r * 0.14f);
                                f5 = (f4 - 0.5f) * r * 1.2f;
                                path.reset();
                                switch (kind2.hashCode()) {
                                    case 3642105:
                                        if (kind2.equals("wave")) {
                                            path.moveTo(f5 - (r * 1.1f), fSin + (r * 0.23f));
                                            path.cubicTo(f5 - (r * 0.66f), fSin - (r * 0.65f), f5 - (r * 0.2f), fSin - (r * 0.38f), f5, fSin);
                                            path.cubicTo(f5 + (r * 0.28f), fSin + (r * 0.42f), f5 + (r * 0.69f), fSin + (r * 0.38f), f5 + (r * 1.09f), fSin - (r * 0.34f));
                                        } else {
                                            if (Intrinsics.areEqual(kind2, "dash")) {
                                                f6 = 0.22f;
                                            } else {
                                                f6 = 0.72f;
                                            }
                                            float f20 = f6;
                                            path.moveTo(f5 - (r * 1.12f), fSin + (r * 0.24f));
                                            path.cubicTo(f5 - (r * 0.41f), fSin + (r * f20), f5 + (r * 0.3f), fSin - (r * f20), f5 + (r * 1.03f), fSin - (r * 0.34f));
                                        }
                                        break;
                                    case 109638365:
                                        if (kind2.equals("spark")) {
                                            path.moveTo(f5 - r, fSin + (r * 0.2f));
                                            path.lineTo(f5 - (r * 0.35f), fSin - (r * 0.27f));
                                            path.lineTo(f5 - (r * 0.08f), fSin + (r * 0.17f));
                                            path.lineTo(f5 + (r * 0.36f), fSin - (r * 0.35f));
                                            path.lineTo(f5 + (r * 0.97f), fSin - (r * 0.12f));
                                        } else {
                                            if (Intrinsics.areEqual(kind2, "dash")) {
                                                f6 = 0.22f;
                                            } else {
                                                f6 = 0.72f;
                                            }
                                            float f21 = f6;
                                            path.moveTo(f5 - (r * 1.12f), fSin + (r * 0.24f));
                                            path.cubicTo(f5 - (r * 0.41f), fSin + (r * f21), f5 + (r * 0.3f), fSin - (r * f21), f5 + (r * 1.03f), fSin - (r * 0.34f));
                                        }
                                        break;
                                    case 109760848:
                                        if (kind2.equals("steam")) {
                                            float f22 = f4 * r * 1.8f;
                                            path.moveTo(f5 * 0.9f, (r * 0.7f) - f22);
                                            path.cubicTo(f5 - (r * 0.68f), (r * 0.2f) - f22, f5 + (r * 0.56f), ((-r) * 0.12f) - f22, f5, ((-r) * 0.55f) - f22);
                                        } else {
                                            if (Intrinsics.areEqual(kind2, "dash")) {
                                                f6 = 0.22f;
                                            } else {
                                                f6 = 0.72f;
                                            }
                                            float f23 = f6;
                                            path.moveTo(f5 - (r * 1.12f), fSin + (r * 0.24f));
                                            path.cubicTo(f5 - (r * 0.41f), fSin + (r * f23), f5 + (r * 0.3f), fSin - (r * f23), f5 + (r * 1.03f), fSin - (r * 0.34f));
                                        }
                                        break;
                                    default:
                                        if (Intrinsics.areEqual(kind2, "dash")) {
                                            f6 = 0.22f;
                                        } else {
                                            f6 = 0.72f;
                                        }
                                        float f24 = f6;
                                        path.moveTo(f5 - (r * 1.12f), fSin + (r * 0.24f));
                                        path.cubicTo(f5 - (r * 0.41f), fSin + (r * f24), f5 + (r * 0.3f), fSin - (r * f24), f5 + (r * 1.03f), fSin - (r * 0.34f));
                                        break;
                                }
                                if (!Intrinsics.areEqual(kind2, "aura") || Intrinsics.areEqual(kind2, "wave")) {
                                    f7 = 0.155f;
                                } else {
                                    f7 = 0.105f;
                                }
                                float f25 = r * f7;
                                DrawScope.drawPath-LG529CI$default($this$drawNewPremiumEffects, path, Color.copy-wmQWz5c$default(color, fFade2 * 0.26f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, new Stroke(f25 * 3.2f, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), StrokeJoin.Companion.getRound-LxFBmk8(), (PathEffect) null, 18, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
                                DrawScope.drawPath-LG529CI$default($this$drawNewPremiumEffects, path, Color.copy-wmQWz5c$default(color, fFade2 * 0.69f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, new Stroke(f25 * 1.8f, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), StrokeJoin.Companion.getRound-LxFBmk8(), (PathEffect) null, 18, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
                                DrawScope.drawPath-LG529CI$default($this$drawNewPremiumEffects, path, Color.copy-wmQWz5c$default(bright, fFade2 * 0.93f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, new Stroke(f25, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), StrokeJoin.Companion.getRound-LxFBmk8(), (PathEffect) null, 18, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
                            }
                            Unit unit4 = Unit.INSTANCE;
                            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
                            $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
                            $this$drawNewPremiumEffects.getDrawContext().getTransform().translate(-left$iv, -top$iv);
                            break;
                        case 3075986:
                            if (!kind4.equals("dash")) {
                                throw new IllegalStateException(("Unknown Premium frame effect: " + effect.getKind()).toString());
                            }
                            kind2 = effect.getKind();
                            if (Intrinsics.areEqual(kind2, "spark")) {
                                f2 = 3.0f;
                            } else {
                                f2 = 3.0f;
                            }
                            f3 = f2;
                            while (i2 < 3) {
                                int i6 = i2;
                                f4 = ((t * f3) + (i6 / 3.0f)) % 1.0f;
                                float fFade3 = fade(f4);
                                fSin = ((i6 - 1) * r * 0.28f) + (((float) Math.sin(f4 * TURN)) * r * 0.14f);
                                f5 = (f4 - 0.5f) * r * 1.2f;
                                path.reset();
                                switch (kind2.hashCode()) {
                                    case 3642105:
                                        if (kind2.equals("wave")) {
                                            path.moveTo(f5 - (r * 1.1f), fSin + (r * 0.23f));
                                            path.cubicTo(f5 - (r * 0.66f), fSin - (r * 0.65f), f5 - (r * 0.2f), fSin - (r * 0.38f), f5, fSin);
                                            path.cubicTo(f5 + (r * 0.28f), fSin + (r * 0.42f), f5 + (r * 0.69f), fSin + (r * 0.38f), f5 + (r * 1.09f), fSin - (r * 0.34f));
                                        } else {
                                            if (Intrinsics.areEqual(kind2, "dash")) {
                                                f6 = 0.22f;
                                            } else {
                                                f6 = 0.72f;
                                            }
                                            float f26 = f6;
                                            path.moveTo(f5 - (r * 1.12f), fSin + (r * 0.24f));
                                            path.cubicTo(f5 - (r * 0.41f), fSin + (r * f26), f5 + (r * 0.3f), fSin - (r * f26), f5 + (r * 1.03f), fSin - (r * 0.34f));
                                        }
                                        break;
                                    case 109638365:
                                        if (kind2.equals("spark")) {
                                            if (Intrinsics.areEqual(kind2, "dash")) {
                                                f6 = 0.22f;
                                            } else {
                                                f6 = 0.72f;
                                            }
                                            float f27 = f6;
                                            path.moveTo(f5 - (r * 1.12f), fSin + (r * 0.24f));
                                            path.cubicTo(f5 - (r * 0.41f), fSin + (r * f27), f5 + (r * 0.3f), fSin - (r * f27), f5 + (r * 1.03f), fSin - (r * 0.34f));
                                        } else {
                                            path.moveTo(f5 - r, fSin + (r * 0.2f));
                                            path.lineTo(f5 - (r * 0.35f), fSin - (r * 0.27f));
                                            path.lineTo(f5 - (r * 0.08f), fSin + (r * 0.17f));
                                            path.lineTo(f5 + (r * 0.36f), fSin - (r * 0.35f));
                                            path.lineTo(f5 + (r * 0.97f), fSin - (r * 0.12f));
                                        }
                                        break;
                                    case 109760848:
                                        if (kind2.equals("steam")) {
                                            if (Intrinsics.areEqual(kind2, "dash")) {
                                                f6 = 0.22f;
                                            } else {
                                                f6 = 0.72f;
                                            }
                                            float f28 = f6;
                                            path.moveTo(f5 - (r * 1.12f), fSin + (r * 0.24f));
                                            path.cubicTo(f5 - (r * 0.41f), fSin + (r * f28), f5 + (r * 0.3f), fSin - (r * f28), f5 + (r * 1.03f), fSin - (r * 0.34f));
                                        } else {
                                            float f29 = f4 * r * 1.8f;
                                            path.moveTo(f5 * 0.9f, (r * 0.7f) - f29);
                                            path.cubicTo(f5 - (r * 0.68f), (r * 0.2f) - f29, f5 + (r * 0.56f), ((-r) * 0.12f) - f29, f5, ((-r) * 0.55f) - f29);
                                        }
                                        break;
                                    default:
                                        if (Intrinsics.areEqual(kind2, "dash")) {
                                            f6 = 0.22f;
                                        } else {
                                            f6 = 0.72f;
                                        }
                                        float f210 = f6;
                                        path.moveTo(f5 - (r * 1.12f), fSin + (r * 0.24f));
                                        path.cubicTo(f5 - (r * 0.41f), fSin + (r * f210), f5 + (r * 0.3f), fSin - (r * f210), f5 + (r * 1.03f), fSin - (r * 0.34f));
                                        break;
                                }
                                if (Intrinsics.areEqual(kind2, "aura")) {
                                    f7 = 0.155f;
                                } else {
                                    f7 = 0.155f;
                                }
                                float f211 = r * f7;
                                DrawScope.drawPath-LG529CI$default($this$drawNewPremiumEffects, path, Color.copy-wmQWz5c$default(color, fFade3 * 0.26f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, new Stroke(f211 * 3.2f, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), StrokeJoin.Companion.getRound-LxFBmk8(), (PathEffect) null, 18, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
                                DrawScope.drawPath-LG529CI$default($this$drawNewPremiumEffects, path, Color.copy-wmQWz5c$default(color, fFade3 * 0.69f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, new Stroke(f211 * 1.8f, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), StrokeJoin.Companion.getRound-LxFBmk8(), (PathEffect) null, 18, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
                                DrawScope.drawPath-LG529CI$default($this$drawNewPremiumEffects, path, Color.copy-wmQWz5c$default(bright, fFade3 * 0.93f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, new Stroke(f211, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), StrokeJoin.Companion.getRound-LxFBmk8(), (PathEffect) null, 18, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
                            }
                            Unit unit5 = Unit.INSTANCE;
                            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
                            $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
                            $this$drawNewPremiumEffects.getDrawContext().getTransform().translate(-left$iv, -top$iv);
                            break;
                        case 3317598:
                            if (!kind4.equals("leaf")) {
                                throw new IllegalStateException(("Unknown Premium frame effect: " + effect.getKind()).toString());
                            }
                            kind3 = effect.getKind();
                            i3 = 0;
                            while (i3 < 7) {
                                i4 = i3;
                                f8 = (t + (i4 / 7.0f)) % 1.0f;
                                fFade = fade(f8);
                                float fSin5 = (float) Math.sin((f8 * TURN) + (i4 * 2.1f));
                                if (Intrinsics.areEqual(kind3, "ember")) {
                                    f9 = -1.0f;
                                } else {
                                    f9 = -1.0f;
                                }
                                float f1113 = f9;
                                j = Offset.constructor-impl((((long) Float.floatToRawIntBits((fSin5 * r) * 0.9f)) << 32) | (((long) Float.floatToRawIntBits(f1113 * (f8 - 0.46f) * r * 2.9f)) & 4294967295L));
                                f10 = r * (0.1f + ((i4 % 3) * 0.055f));
                                switch (kind3) {
                                    case -849452419:
                                        if (kind3.equals("firefly")) {
                                            float f1114 = (f8 * 300.0f) + (i4 * 35.0f);
                                            drawContext = $this$drawNewPremiumEffects.getDrawContext();
                                            j2 = drawContext.getSize-NH-jbRc();
                                            drawContext.getCanvas().save();
                                            drawContext.getTransform().rotate-Uv8p0NA(f1114, j);
                                            if (Intrinsics.areEqual(kind3, "leaf")) {
                                                f11 = 0.46f;
                                            } else {
                                                f11 = 0.68f;
                                            }
                                            float f1115 = f10 * f11;
                                            path.reset();
                                            path.moveTo(Float.intBitsToFloat((int) (path >> 32)), Float.intBitsToFloat((int) path) - f10);
                                            path.cubicTo(Float.intBitsToFloat((int) (j >> 32)) + (f1115 * 1.8f), Float.intBitsToFloat((int) path) - (f10 * 0.4f), Float.intBitsToFloat((int) (path >> 32)) + f1115, Float.intBitsToFloat((int) path) + (f10 * 0.45f), Float.intBitsToFloat((int) (path >> 32)), Float.intBitsToFloat((int) path) + f10);
                                            float fIntBitsToFloat19 = Float.intBitsToFloat((int) (j >> 32)) - f1115;
                                            float fIntBitsToFloat110 = Float.intBitsToFloat((int) j) + (f10 * 0.65f);
                                            ?? IntBitsToFloat10 = Float.intBitsToFloat((int) (j >> 32)) - (f1115 * 1.7f);
                                            path.cubicTo(fIntBitsToFloat19, fIntBitsToFloat110, (float) IntBitsToFloat10, Float.intBitsToFloat((int) IntBitsToFloat10) - (f10 * 0.45f), Float.intBitsToFloat((int) (IntBitsToFloat10 >> 32)), Float.intBitsToFloat((int) IntBitsToFloat10) - f10);
                                            path.close();
                                            DrawScope.drawPath-LG529CI$default($this$drawNewPremiumEffects, path, Color.copy-wmQWz5c$default(color, fFade * 0.95f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
                                            DrawScope.drawLine-NGM6Ib0$default($this$drawNewPremiumEffects, Color.copy-wmQWz5c$default(bright, fFade * 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits((-f10) * 0.65f)) & 4294967295L))), Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(f1115 * 0.24f)) << 32) | (((long) Float.floatToRawIntBits(f10 * 0.35f)) & 4294967295L))), f10 * 0.21f, StrokeCap.Companion.getRound-KaPHkGw(), (PathEffect) null, 0.0f, (ColorFilter) null, 0, 480, (Object) null);
                                            drawContext.getCanvas().restore();
                                            drawContext.setSize-uvyYCjk(j2);
                                        } else {
                                            m1030drawFrameStarz1G9F38($this$drawNewPremiumEffects, j, f10, fFade, color, bright, path);
                                        }
                                        break;
                                    case 104422:
                                        if (kind3.equals("ink")) {
                                            float f1116 = (f8 * 300.0f) + (i4 * 35.0f);
                                            drawContext = $this$drawNewPremiumEffects.getDrawContext();
                                            j2 = drawContext.getSize-NH-jbRc();
                                            drawContext.getCanvas().save();
                                            drawContext.getTransform().rotate-Uv8p0NA(f1116, j);
                                            if (Intrinsics.areEqual(kind3, "leaf")) {
                                                f11 = 0.46f;
                                            } else {
                                                f11 = 0.68f;
                                            }
                                            float f1117 = f10 * f11;
                                            path.reset();
                                            path.moveTo(Float.intBitsToFloat((int) (path >> 32)), Float.intBitsToFloat((int) path) - f10);
                                            path.cubicTo(Float.intBitsToFloat((int) (j >> 32)) + (f1117 * 1.8f), Float.intBitsToFloat((int) path) - (f10 * 0.4f), Float.intBitsToFloat((int) (path >> 32)) + f1117, Float.intBitsToFloat((int) path) + (f10 * 0.45f), Float.intBitsToFloat((int) (path >> 32)), Float.intBitsToFloat((int) path) + f10);
                                            float fIntBitsToFloat111 = Float.intBitsToFloat((int) (j >> 32)) - f1117;
                                            float fIntBitsToFloat112 = Float.intBitsToFloat((int) j) + (f10 * 0.65f);
                                            ?? IntBitsToFloat11 = Float.intBitsToFloat((int) (j >> 32)) - (f1117 * 1.7f);
                                            path.cubicTo(fIntBitsToFloat111, fIntBitsToFloat112, (float) IntBitsToFloat11, Float.intBitsToFloat((int) IntBitsToFloat11) - (f10 * 0.45f), Float.intBitsToFloat((int) (IntBitsToFloat11 >> 32)), Float.intBitsToFloat((int) IntBitsToFloat11) - f10);
                                            path.close();
                                            DrawScope.drawPath-LG529CI$default($this$drawNewPremiumEffects, path, Color.copy-wmQWz5c$default(color, fFade * 0.95f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
                                            DrawScope.drawLine-NGM6Ib0$default($this$drawNewPremiumEffects, Color.copy-wmQWz5c$default(bright, fFade * 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits((-f10) * 0.65f)) & 4294967295L))), Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(f1117 * 0.24f)) << 32) | (((long) Float.floatToRawIntBits(f10 * 0.35f)) & 4294967295L))), f10 * 0.21f, StrokeCap.Companion.getRound-KaPHkGw(), (PathEffect) null, 0.0f, (ColorFilter) null, 0, 480, (Object) null);
                                            drawContext.getCanvas().restore();
                                            drawContext.setSize-uvyYCjk(j2);
                                        } else {
                                            DrawScope.drawOval-n-J9OG0$default($this$drawNewPremiumEffects, Color.copy-wmQWz5c$default(color, fFade * 0.75f, 0.0f, 0.0f, 0.0f, 14, (Object) null), Offset.minus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f10 * 0.64f)) & 4294967295L))), Size.constructor-impl((((long) Float.floatToRawIntBits(f10 * 2.0f)) << 32) | (((long) Float.floatToRawIntBits(f10 * 1.28f)) & 4294967295L)), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                                            DrawScope.drawCircle-VaOC9Bg$default($this$drawNewPremiumEffects, Color.copy-wmQWz5c$default(bright, fFade * 0.75f, 0.0f, 0.0f, 0.0f, 14, (Object) null), f10 * 0.22f, Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(-f10)) & 4294967295L))), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                                        }
                                        break;
                                    case 1047561014:
                                        if (kind3.equals("crystal")) {
                                            float f1118 = (f8 * 300.0f) + (i4 * 35.0f);
                                            drawContext = $this$drawNewPremiumEffects.getDrawContext();
                                            j2 = drawContext.getSize-NH-jbRc();
                                            drawContext.getCanvas().save();
                                            drawContext.getTransform().rotate-Uv8p0NA(f1118, j);
                                            if (Intrinsics.areEqual(kind3, "leaf")) {
                                                f11 = 0.46f;
                                            } else {
                                                f11 = 0.68f;
                                            }
                                            float f1119 = f10 * f11;
                                            path.reset();
                                            path.moveTo(Float.intBitsToFloat((int) (path >> 32)), Float.intBitsToFloat((int) path) - f10);
                                            path.cubicTo(Float.intBitsToFloat((int) (j >> 32)) + (f1119 * 1.8f), Float.intBitsToFloat((int) path) - (f10 * 0.4f), Float.intBitsToFloat((int) (path >> 32)) + f1119, Float.intBitsToFloat((int) path) + (f10 * 0.45f), Float.intBitsToFloat((int) (path >> 32)), Float.intBitsToFloat((int) path) + f10);
                                            float fIntBitsToFloat113 = Float.intBitsToFloat((int) (j >> 32)) - f1119;
                                            float fIntBitsToFloat114 = Float.intBitsToFloat((int) j) + (f10 * 0.65f);
                                            ?? IntBitsToFloat12 = Float.intBitsToFloat((int) (j >> 32)) - (f1119 * 1.7f);
                                            path.cubicTo(fIntBitsToFloat113, fIntBitsToFloat114, (float) IntBitsToFloat12, Float.intBitsToFloat((int) IntBitsToFloat12) - (f10 * 0.45f), Float.intBitsToFloat((int) (IntBitsToFloat12 >> 32)), Float.intBitsToFloat((int) IntBitsToFloat12) - f10);
                                            path.close();
                                            DrawScope.drawPath-LG529CI$default($this$drawNewPremiumEffects, path, Color.copy-wmQWz5c$default(color, fFade * 0.95f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
                                            DrawScope.drawLine-NGM6Ib0$default($this$drawNewPremiumEffects, Color.copy-wmQWz5c$default(bright, fFade * 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits((-f10) * 0.65f)) & 4294967295L))), Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(f1119 * 0.24f)) << 32) | (((long) Float.floatToRawIntBits(f10 * 0.35f)) & 4294967295L))), f10 * 0.21f, StrokeCap.Companion.getRound-KaPHkGw(), (PathEffect) null, 0.0f, (ColorFilter) null, 0, 480, (Object) null);
                                            drawContext.getCanvas().restore();
                                            drawContext.setSize-uvyYCjk(j2);
                                        } else {
                                            m1030drawFrameStarz1G9F38($this$drawNewPremiumEffects, j, f10, fFade, color, bright, path);
                                        }
                                        break;
                                    default:
                                        float f11110 = (f8 * 300.0f) + (i4 * 35.0f);
                                        drawContext = $this$drawNewPremiumEffects.getDrawContext();
                                        j2 = drawContext.getSize-NH-jbRc();
                                        drawContext.getCanvas().save();
                                        drawContext.getTransform().rotate-Uv8p0NA(f11110, j);
                                        if (Intrinsics.areEqual(kind3, "leaf")) {
                                            f11 = 0.46f;
                                        } else {
                                            f11 = 0.68f;
                                        }
                                        float f11111 = f10 * f11;
                                        path.reset();
                                        path.moveTo(Float.intBitsToFloat((int) (path >> 32)), Float.intBitsToFloat((int) path) - f10);
                                        path.cubicTo(Float.intBitsToFloat((int) (j >> 32)) + (f11111 * 1.8f), Float.intBitsToFloat((int) path) - (f10 * 0.4f), Float.intBitsToFloat((int) (path >> 32)) + f11111, Float.intBitsToFloat((int) path) + (f10 * 0.45f), Float.intBitsToFloat((int) (path >> 32)), Float.intBitsToFloat((int) path) + f10);
                                        float fIntBitsToFloat115 = Float.intBitsToFloat((int) (j >> 32)) - f11111;
                                        float fIntBitsToFloat116 = Float.intBitsToFloat((int) j) + (f10 * 0.65f);
                                        ?? IntBitsToFloat13 = Float.intBitsToFloat((int) (j >> 32)) - (f11111 * 1.7f);
                                        path.cubicTo(fIntBitsToFloat115, fIntBitsToFloat116, (float) IntBitsToFloat13, Float.intBitsToFloat((int) IntBitsToFloat13) - (f10 * 0.45f), Float.intBitsToFloat((int) (IntBitsToFloat13 >> 32)), Float.intBitsToFloat((int) IntBitsToFloat13) - f10);
                                        path.close();
                                        DrawScope.drawPath-LG529CI$default($this$drawNewPremiumEffects, path, Color.copy-wmQWz5c$default(color, fFade * 0.95f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
                                        DrawScope.drawLine-NGM6Ib0$default($this$drawNewPremiumEffects, Color.copy-wmQWz5c$default(bright, fFade * 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits((-f10) * 0.65f)) & 4294967295L))), Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(f11111 * 0.24f)) << 32) | (((long) Float.floatToRawIntBits(f10 * 0.35f)) & 4294967295L))), f10 * 0.21f, StrokeCap.Companion.getRound-KaPHkGw(), (PathEffect) null, 0.0f, (ColorFilter) null, 0, 480, (Object) null);
                                        drawContext.getCanvas().restore();
                                        drawContext.setSize-uvyYCjk(j2);
                                        break;
                                }
                            }
                            Unit unit6 = Unit.INSTANCE;
                            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
                            $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
                            $this$drawNewPremiumEffects.getDrawContext().getTransform().translate(-left$iv, -top$iv);
                            break;
                        case 3642105:
                            if (!kind4.equals("wave")) {
                                throw new IllegalStateException(("Unknown Premium frame effect: " + effect.getKind()).toString());
                            }
                            kind2 = effect.getKind();
                            if (Intrinsics.areEqual(kind2, "spark")) {
                                f2 = 3.0f;
                            } else {
                                f2 = 3.0f;
                            }
                            f3 = f2;
                            while (i2 < 3) {
                                int i7 = i2;
                                f4 = ((t * f3) + (i7 / 3.0f)) % 1.0f;
                                float fFade4 = fade(f4);
                                fSin = ((i7 - 1) * r * 0.28f) + (((float) Math.sin(f4 * TURN)) * r * 0.14f);
                                f5 = (f4 - 0.5f) * r * 1.2f;
                                path.reset();
                                switch (kind2.hashCode()) {
                                    case 3642105:
                                        if (kind2.equals("wave")) {
                                            path.moveTo(f5 - (r * 1.1f), fSin + (r * 0.23f));
                                            path.cubicTo(f5 - (r * 0.66f), fSin - (r * 0.65f), f5 - (r * 0.2f), fSin - (r * 0.38f), f5, fSin);
                                            path.cubicTo(f5 + (r * 0.28f), fSin + (r * 0.42f), f5 + (r * 0.69f), fSin + (r * 0.38f), f5 + (r * 1.09f), fSin - (r * 0.34f));
                                        } else {
                                            if (Intrinsics.areEqual(kind2, "dash")) {
                                                f6 = 0.22f;
                                            } else {
                                                f6 = 0.72f;
                                            }
                                            float f212 = f6;
                                            path.moveTo(f5 - (r * 1.12f), fSin + (r * 0.24f));
                                            path.cubicTo(f5 - (r * 0.41f), fSin + (r * f212), f5 + (r * 0.3f), fSin - (r * f212), f5 + (r * 1.03f), fSin - (r * 0.34f));
                                        }
                                        break;
                                    case 109638365:
                                        if (kind2.equals("spark")) {
                                            if (Intrinsics.areEqual(kind2, "dash")) {
                                                f6 = 0.22f;
                                            } else {
                                                f6 = 0.72f;
                                            }
                                            float f213 = f6;
                                            path.moveTo(f5 - (r * 1.12f), fSin + (r * 0.24f));
                                            path.cubicTo(f5 - (r * 0.41f), fSin + (r * f213), f5 + (r * 0.3f), fSin - (r * f213), f5 + (r * 1.03f), fSin - (r * 0.34f));
                                        } else {
                                            path.moveTo(f5 - r, fSin + (r * 0.2f));
                                            path.lineTo(f5 - (r * 0.35f), fSin - (r * 0.27f));
                                            path.lineTo(f5 - (r * 0.08f), fSin + (r * 0.17f));
                                            path.lineTo(f5 + (r * 0.36f), fSin - (r * 0.35f));
                                            path.lineTo(f5 + (r * 0.97f), fSin - (r * 0.12f));
                                        }
                                        break;
                                    case 109760848:
                                        if (kind2.equals("steam")) {
                                            if (Intrinsics.areEqual(kind2, "dash")) {
                                                f6 = 0.22f;
                                            } else {
                                                f6 = 0.72f;
                                            }
                                            float f214 = f6;
                                            path.moveTo(f5 - (r * 1.12f), fSin + (r * 0.24f));
                                            path.cubicTo(f5 - (r * 0.41f), fSin + (r * f214), f5 + (r * 0.3f), fSin - (r * f214), f5 + (r * 1.03f), fSin - (r * 0.34f));
                                        } else {
                                            float f215 = f4 * r * 1.8f;
                                            path.moveTo(f5 * 0.9f, (r * 0.7f) - f215);
                                            path.cubicTo(f5 - (r * 0.68f), (r * 0.2f) - f215, f5 + (r * 0.56f), ((-r) * 0.12f) - f215, f5, ((-r) * 0.55f) - f215);
                                        }
                                        break;
                                    default:
                                        if (Intrinsics.areEqual(kind2, "dash")) {
                                            f6 = 0.22f;
                                        } else {
                                            f6 = 0.72f;
                                        }
                                        float f216 = f6;
                                        path.moveTo(f5 - (r * 1.12f), fSin + (r * 0.24f));
                                        path.cubicTo(f5 - (r * 0.41f), fSin + (r * f216), f5 + (r * 0.3f), fSin - (r * f216), f5 + (r * 1.03f), fSin - (r * 0.34f));
                                        break;
                                }
                                if (Intrinsics.areEqual(kind2, "aura")) {
                                    f7 = 0.155f;
                                } else {
                                    f7 = 0.155f;
                                }
                                float f217 = r * f7;
                                DrawScope.drawPath-LG529CI$default($this$drawNewPremiumEffects, path, Color.copy-wmQWz5c$default(color, fFade4 * 0.26f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, new Stroke(f217 * 3.2f, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), StrokeJoin.Companion.getRound-LxFBmk8(), (PathEffect) null, 18, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
                                DrawScope.drawPath-LG529CI$default($this$drawNewPremiumEffects, path, Color.copy-wmQWz5c$default(color, fFade4 * 0.69f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, new Stroke(f217 * 1.8f, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), StrokeJoin.Companion.getRound-LxFBmk8(), (PathEffect) null, 18, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
                                DrawScope.drawPath-LG529CI$default($this$drawNewPremiumEffects, path, Color.copy-wmQWz5c$default(bright, fFade4 * 0.93f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, new Stroke(f217, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), StrokeJoin.Companion.getRound-LxFBmk8(), (PathEffect) null, 18, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
                            }
                            Unit unit7 = Unit.INSTANCE;
                            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
                            $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
                            $this$drawNewPremiumEffects.getDrawContext().getTransform().translate(-left$iv, -top$iv);
                            break;
                        case 96620263:
                            if (!kind4.equals("ember")) {
                                throw new IllegalStateException(("Unknown Premium frame effect: " + effect.getKind()).toString());
                            }
                            kind3 = effect.getKind();
                            i3 = 0;
                            while (i3 < 7) {
                                i4 = i3;
                                f8 = (t + (i4 / 7.0f)) % 1.0f;
                                fFade = fade(f8);
                                float fSin6 = (float) Math.sin((f8 * TURN) + (i4 * 2.1f));
                                if (Intrinsics.areEqual(kind3, "ember")) {
                                    f9 = -1.0f;
                                } else {
                                    f9 = -1.0f;
                                }
                                float f11112 = f9;
                                j = Offset.constructor-impl((((long) Float.floatToRawIntBits((fSin6 * r) * 0.9f)) << 32) | (((long) Float.floatToRawIntBits(f11112 * (f8 - 0.46f) * r * 2.9f)) & 4294967295L));
                                f10 = r * (0.1f + ((i4 % 3) * 0.055f));
                                switch (kind3) {
                                    case -849452419:
                                        if (kind3.equals("firefly")) {
                                            float f11113 = (f8 * 300.0f) + (i4 * 35.0f);
                                            drawContext = $this$drawNewPremiumEffects.getDrawContext();
                                            j2 = drawContext.getSize-NH-jbRc();
                                            drawContext.getCanvas().save();
                                            drawContext.getTransform().rotate-Uv8p0NA(f11113, j);
                                            if (Intrinsics.areEqual(kind3, "leaf")) {
                                                f11 = 0.46f;
                                            } else {
                                                f11 = 0.68f;
                                            }
                                            float f11114 = f10 * f11;
                                            path.reset();
                                            path.moveTo(Float.intBitsToFloat((int) (path >> 32)), Float.intBitsToFloat((int) path) - f10);
                                            path.cubicTo(Float.intBitsToFloat((int) (j >> 32)) + (f11114 * 1.8f), Float.intBitsToFloat((int) path) - (f10 * 0.4f), Float.intBitsToFloat((int) (path >> 32)) + f11114, Float.intBitsToFloat((int) path) + (f10 * 0.45f), Float.intBitsToFloat((int) (path >> 32)), Float.intBitsToFloat((int) path) + f10);
                                            float fIntBitsToFloat117 = Float.intBitsToFloat((int) (j >> 32)) - f11114;
                                            float fIntBitsToFloat118 = Float.intBitsToFloat((int) j) + (f10 * 0.65f);
                                            ?? IntBitsToFloat14 = Float.intBitsToFloat((int) (j >> 32)) - (f11114 * 1.7f);
                                            path.cubicTo(fIntBitsToFloat117, fIntBitsToFloat118, (float) IntBitsToFloat14, Float.intBitsToFloat((int) IntBitsToFloat14) - (f10 * 0.45f), Float.intBitsToFloat((int) (IntBitsToFloat14 >> 32)), Float.intBitsToFloat((int) IntBitsToFloat14) - f10);
                                            path.close();
                                            DrawScope.drawPath-LG529CI$default($this$drawNewPremiumEffects, path, Color.copy-wmQWz5c$default(color, fFade * 0.95f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
                                            DrawScope.drawLine-NGM6Ib0$default($this$drawNewPremiumEffects, Color.copy-wmQWz5c$default(bright, fFade * 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits((-f10) * 0.65f)) & 4294967295L))), Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(f11114 * 0.24f)) << 32) | (((long) Float.floatToRawIntBits(f10 * 0.35f)) & 4294967295L))), f10 * 0.21f, StrokeCap.Companion.getRound-KaPHkGw(), (PathEffect) null, 0.0f, (ColorFilter) null, 0, 480, (Object) null);
                                            drawContext.getCanvas().restore();
                                            drawContext.setSize-uvyYCjk(j2);
                                        } else {
                                            m1030drawFrameStarz1G9F38($this$drawNewPremiumEffects, j, f10, fFade, color, bright, path);
                                        }
                                        break;
                                    case 104422:
                                        if (kind3.equals("ink")) {
                                            float f11115 = (f8 * 300.0f) + (i4 * 35.0f);
                                            drawContext = $this$drawNewPremiumEffects.getDrawContext();
                                            j2 = drawContext.getSize-NH-jbRc();
                                            drawContext.getCanvas().save();
                                            drawContext.getTransform().rotate-Uv8p0NA(f11115, j);
                                            if (Intrinsics.areEqual(kind3, "leaf")) {
                                                f11 = 0.46f;
                                            } else {
                                                f11 = 0.68f;
                                            }
                                            float f11116 = f10 * f11;
                                            path.reset();
                                            path.moveTo(Float.intBitsToFloat((int) (path >> 32)), Float.intBitsToFloat((int) path) - f10);
                                            path.cubicTo(Float.intBitsToFloat((int) (j >> 32)) + (f11116 * 1.8f), Float.intBitsToFloat((int) path) - (f10 * 0.4f), Float.intBitsToFloat((int) (path >> 32)) + f11116, Float.intBitsToFloat((int) path) + (f10 * 0.45f), Float.intBitsToFloat((int) (path >> 32)), Float.intBitsToFloat((int) path) + f10);
                                            float fIntBitsToFloat119 = Float.intBitsToFloat((int) (j >> 32)) - f11116;
                                            float fIntBitsToFloat1110 = Float.intBitsToFloat((int) j) + (f10 * 0.65f);
                                            ?? IntBitsToFloat15 = Float.intBitsToFloat((int) (j >> 32)) - (f11116 * 1.7f);
                                            path.cubicTo(fIntBitsToFloat119, fIntBitsToFloat1110, (float) IntBitsToFloat15, Float.intBitsToFloat((int) IntBitsToFloat15) - (f10 * 0.45f), Float.intBitsToFloat((int) (IntBitsToFloat15 >> 32)), Float.intBitsToFloat((int) IntBitsToFloat15) - f10);
                                            path.close();
                                            DrawScope.drawPath-LG529CI$default($this$drawNewPremiumEffects, path, Color.copy-wmQWz5c$default(color, fFade * 0.95f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
                                            DrawScope.drawLine-NGM6Ib0$default($this$drawNewPremiumEffects, Color.copy-wmQWz5c$default(bright, fFade * 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits((-f10) * 0.65f)) & 4294967295L))), Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(f11116 * 0.24f)) << 32) | (((long) Float.floatToRawIntBits(f10 * 0.35f)) & 4294967295L))), f10 * 0.21f, StrokeCap.Companion.getRound-KaPHkGw(), (PathEffect) null, 0.0f, (ColorFilter) null, 0, 480, (Object) null);
                                            drawContext.getCanvas().restore();
                                            drawContext.setSize-uvyYCjk(j2);
                                        } else {
                                            DrawScope.drawOval-n-J9OG0$default($this$drawNewPremiumEffects, Color.copy-wmQWz5c$default(color, fFade * 0.75f, 0.0f, 0.0f, 0.0f, 14, (Object) null), Offset.minus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f10 * 0.64f)) & 4294967295L))), Size.constructor-impl((((long) Float.floatToRawIntBits(f10 * 2.0f)) << 32) | (((long) Float.floatToRawIntBits(f10 * 1.28f)) & 4294967295L)), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                                            DrawScope.drawCircle-VaOC9Bg$default($this$drawNewPremiumEffects, Color.copy-wmQWz5c$default(bright, fFade * 0.75f, 0.0f, 0.0f, 0.0f, 14, (Object) null), f10 * 0.22f, Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(-f10)) & 4294967295L))), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                                        }
                                        break;
                                    case 1047561014:
                                        if (kind3.equals("crystal")) {
                                            float f11117 = (f8 * 300.0f) + (i4 * 35.0f);
                                            drawContext = $this$drawNewPremiumEffects.getDrawContext();
                                            j2 = drawContext.getSize-NH-jbRc();
                                            drawContext.getCanvas().save();
                                            drawContext.getTransform().rotate-Uv8p0NA(f11117, j);
                                            if (Intrinsics.areEqual(kind3, "leaf")) {
                                                f11 = 0.46f;
                                            } else {
                                                f11 = 0.68f;
                                            }
                                            float f11118 = f10 * f11;
                                            path.reset();
                                            path.moveTo(Float.intBitsToFloat((int) (path >> 32)), Float.intBitsToFloat((int) path) - f10);
                                            path.cubicTo(Float.intBitsToFloat((int) (j >> 32)) + (f11118 * 1.8f), Float.intBitsToFloat((int) path) - (f10 * 0.4f), Float.intBitsToFloat((int) (path >> 32)) + f11118, Float.intBitsToFloat((int) path) + (f10 * 0.45f), Float.intBitsToFloat((int) (path >> 32)), Float.intBitsToFloat((int) path) + f10);
                                            float fIntBitsToFloat1111 = Float.intBitsToFloat((int) (j >> 32)) - f11118;
                                            float fIntBitsToFloat1112 = Float.intBitsToFloat((int) j) + (f10 * 0.65f);
                                            ?? IntBitsToFloat16 = Float.intBitsToFloat((int) (j >> 32)) - (f11118 * 1.7f);
                                            path.cubicTo(fIntBitsToFloat1111, fIntBitsToFloat1112, (float) IntBitsToFloat16, Float.intBitsToFloat((int) IntBitsToFloat16) - (f10 * 0.45f), Float.intBitsToFloat((int) (IntBitsToFloat16 >> 32)), Float.intBitsToFloat((int) IntBitsToFloat16) - f10);
                                            path.close();
                                            DrawScope.drawPath-LG529CI$default($this$drawNewPremiumEffects, path, Color.copy-wmQWz5c$default(color, fFade * 0.95f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
                                            DrawScope.drawLine-NGM6Ib0$default($this$drawNewPremiumEffects, Color.copy-wmQWz5c$default(bright, fFade * 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits((-f10) * 0.65f)) & 4294967295L))), Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(f11118 * 0.24f)) << 32) | (((long) Float.floatToRawIntBits(f10 * 0.35f)) & 4294967295L))), f10 * 0.21f, StrokeCap.Companion.getRound-KaPHkGw(), (PathEffect) null, 0.0f, (ColorFilter) null, 0, 480, (Object) null);
                                            drawContext.getCanvas().restore();
                                            drawContext.setSize-uvyYCjk(j2);
                                        } else {
                                            m1030drawFrameStarz1G9F38($this$drawNewPremiumEffects, j, f10, fFade, color, bright, path);
                                        }
                                        break;
                                    default:
                                        float f11119 = (f8 * 300.0f) + (i4 * 35.0f);
                                        drawContext = $this$drawNewPremiumEffects.getDrawContext();
                                        j2 = drawContext.getSize-NH-jbRc();
                                        drawContext.getCanvas().save();
                                        drawContext.getTransform().rotate-Uv8p0NA(f11119, j);
                                        if (Intrinsics.areEqual(kind3, "leaf")) {
                                            f11 = 0.46f;
                                        } else {
                                            f11 = 0.68f;
                                        }
                                        float f111110 = f10 * f11;
                                        path.reset();
                                        path.moveTo(Float.intBitsToFloat((int) (path >> 32)), Float.intBitsToFloat((int) path) - f10);
                                        path.cubicTo(Float.intBitsToFloat((int) (j >> 32)) + (f111110 * 1.8f), Float.intBitsToFloat((int) path) - (f10 * 0.4f), Float.intBitsToFloat((int) (path >> 32)) + f111110, Float.intBitsToFloat((int) path) + (f10 * 0.45f), Float.intBitsToFloat((int) (path >> 32)), Float.intBitsToFloat((int) path) + f10);
                                        float fIntBitsToFloat1113 = Float.intBitsToFloat((int) (j >> 32)) - f111110;
                                        float fIntBitsToFloat1114 = Float.intBitsToFloat((int) j) + (f10 * 0.65f);
                                        ?? IntBitsToFloat17 = Float.intBitsToFloat((int) (j >> 32)) - (f111110 * 1.7f);
                                        path.cubicTo(fIntBitsToFloat1113, fIntBitsToFloat1114, (float) IntBitsToFloat17, Float.intBitsToFloat((int) IntBitsToFloat17) - (f10 * 0.45f), Float.intBitsToFloat((int) (IntBitsToFloat17 >> 32)), Float.intBitsToFloat((int) IntBitsToFloat17) - f10);
                                        path.close();
                                        DrawScope.drawPath-LG529CI$default($this$drawNewPremiumEffects, path, Color.copy-wmQWz5c$default(color, fFade * 0.95f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
                                        DrawScope.drawLine-NGM6Ib0$default($this$drawNewPremiumEffects, Color.copy-wmQWz5c$default(bright, fFade * 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits((-f10) * 0.65f)) & 4294967295L))), Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(f111110 * 0.24f)) << 32) | (((long) Float.floatToRawIntBits(f10 * 0.35f)) & 4294967295L))), f10 * 0.21f, StrokeCap.Companion.getRound-KaPHkGw(), (PathEffect) null, 0.0f, (ColorFilter) null, 0, 480, (Object) null);
                                        drawContext.getCanvas().restore();
                                        drawContext.setSize-uvyYCjk(j2);
                                        break;
                                }
                            }
                            Unit unit8 = Unit.INSTANCE;
                            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
                            $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
                            $this$drawNewPremiumEffects.getDrawContext().getTransform().translate(-left$iv, -top$iv);
                            break;
                        case 98444522:
                            if (!kind4.equals("glint")) {
                                throw new IllegalStateException(("Unknown Premium frame effect: " + effect.getKind()).toString());
                            }
                            float strength = fade((t * 2.0f) % 1.0f);
                            m1030drawFrameStarz1G9F38($this$drawNewPremiumEffects, Offset.Companion.getZero-F1C5BW0(), r * (0.35f + (0.55f * strength)), strength, color, bright, path);
                            Unit unit9 = Unit.INSTANCE;
                            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
                            $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
                            $this$drawNewPremiumEffects.getDrawContext().getTransform().translate(-left$iv, -top$iv);
                            break;
                            break;
                        case 99151942:
                            if (!kind4.equals("heart")) {
                                throw new IllegalStateException(("Unknown Premium frame effect: " + effect.getKind()).toString());
                            }
                            for (int i8 = 0; i8 < 3; i8++) {
                                int i9 = i8;
                                float p2 = (t + (i9 / 3.0f)) % 1.0f;
                                float x$iv = ((float) Math.sin((p2 * TURN) + i9)) * r * 0.55f;
                                float y$iv = r * (0.6f - (p2 * 1.6f));
                                long v1$iv$iv = Float.floatToRawIntBits(x$iv);
                                long v2$iv$iv = Float.floatToRawIntBits(y$iv);
                                long heart = Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
                                float k = r * (0.23f + (p2 * 0.2f));
                                path.reset();
                                path.moveTo(Float.intBitsToFloat((int) (heart >> 32)), Float.intBitsToFloat((int) heart) + k);
                                float fIntBitsToFloat20 = Float.intBitsToFloat((int) (heart >> 32)) - (k * 2.0f);
                                ?? IntBitsToFloat18 = Float.intBitsToFloat((int) heart) - (k * 0.55f);
                                path.cubicTo(fIntBitsToFloat20, (float) IntBitsToFloat18, Float.intBitsToFloat((int) (IntBitsToFloat18 >> 32)) - k, Float.intBitsToFloat((int) IntBitsToFloat18) - (k * 1.45f), Float.intBitsToFloat((int) (IntBitsToFloat18 >> 32)), Float.intBitsToFloat((int) IntBitsToFloat18) - (k * 0.5f));
                                float fIntBitsToFloat21 = Float.intBitsToFloat((int) (heart >> 32)) + k;
                                float fIntBitsToFloat22 = Float.intBitsToFloat((int) heart) - (k * 1.45f);
                                ?? IntBitsToFloat19 = Float.intBitsToFloat((int) (heart >> 32)) + (k * 2.0f);
                                path.cubicTo(fIntBitsToFloat21, fIntBitsToFloat22, (float) IntBitsToFloat19, Float.intBitsToFloat((int) IntBitsToFloat19) - (k * 0.55f), Float.intBitsToFloat((int) (IntBitsToFloat19 >> 32)), Float.intBitsToFloat((int) IntBitsToFloat19) + k);
                                path.close();
                                DrawScope.drawPath-LG529CI$default($this$drawNewPremiumEffects, path, Color.copy-wmQWz5c$default(color, fade(p2) * 0.9f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
                                DrawScope.drawPath-LG529CI$default($this$drawNewPremiumEffects, path, Color.copy-wmQWz5c$default(bright, fade(p2) * 0.95f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, new Stroke(k * 0.17f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
                            }
                            Unit unit10 = Unit.INSTANCE;
                            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
                            $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
                            $this$drawNewPremiumEffects.getDrawContext().getTransform().translate(-left$iv, -top$iv);
                            break;
                            break;
                        case 106004554:
                            if (!kind4.equals("orbit")) {
                                throw new IllegalStateException(("Unknown Premium frame effect: " + effect.getKind()).toString());
                            }
                            for (i = 0; i < 3; i++) {
                                int i10 = i;
                                p = ((t * 2.0f) + (i10 / 3.0f)) % 1.0f;
                                float alpha = fade(p);
                                float range = r * (0.3f + (p * 0.88f));
                                kind = effect.getKind();
                                if (Intrinsics.areEqual(kind, "pulse")) {
                                    f = 320.0f;
                                } else if (Intrinsics.areEqual(kind, "orbit")) {
                                    f = 232.0f - (p * 100.0f);
                                } else {
                                    f = 115.0f;
                                }
                                float sweep = f;
                                float width = r * 0.095f;
                                float x$iv2 = -range;
                                float y$iv2 = (-range) * 0.62f;
                                long v1$iv$iv2 = Float.floatToRawIntBits(x$iv2);
                                long v2$iv$iv2 = Float.floatToRawIntBits(y$iv2);
                                long point = Offset.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L));
                                float width$iv = range * 2.0f;
                                float height$iv = range * 1.24f;
                                long v1$iv$iv3 = Float.floatToRawIntBits(width$iv);
                                long v2$iv$iv3 = Float.floatToRawIntBits(height$iv);
                                long oval = Size.constructor-impl((v1$iv$iv3 << 32) | (v2$iv$iv3 & 4294967295L));
                                float angle = (t * 360.0f) + (i10 * 116.0f);
                                DrawScope.drawArc-yD3GUKo$default($this$drawNewPremiumEffects, Color.copy-wmQWz5c$default(color, alpha * 0.38f, 0.0f, 0.0f, 0.0f, 14, (Object) null), angle, sweep, false, point, oval, 0.0f, new Stroke(width * 2.6f, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), 0, (PathEffect) null, 26, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 832, (Object) null);
                                DrawScope.drawArc-yD3GUKo$default($this$drawNewPremiumEffects, Color.copy-wmQWz5c$default(bright, alpha * 0.9f, 0.0f, 0.0f, 0.0f, 14, (Object) null), angle, sweep, false, point, oval, 0.0f, new Stroke(width, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), 0, (PathEffect) null, 26, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 832, (Object) null);
                            }
                            Unit unit11 = Unit.INSTANCE;
                            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
                            $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
                            $this$drawNewPremiumEffects.getDrawContext().getTransform().translate(-left$iv, -top$iv);
                            break;
                        case 107027353:
                            if (!kind4.equals("pulse")) {
                                throw new IllegalStateException(("Unknown Premium frame effect: " + effect.getKind()).toString());
                            }
                            while (i < 3) {
                                int i11 = i;
                                p = ((t * 2.0f) + (i11 / 3.0f)) % 1.0f;
                                float alpha2 = fade(p);
                                float range2 = r * (0.3f + (p * 0.88f));
                                kind = effect.getKind();
                                if (Intrinsics.areEqual(kind, "pulse")) {
                                    f = 320.0f;
                                } else if (Intrinsics.areEqual(kind, "orbit")) {
                                    f = 232.0f - (p * 100.0f);
                                } else {
                                    f = 115.0f;
                                }
                                float sweep2 = f;
                                float width2 = r * 0.095f;
                                float x$iv3 = -range2;
                                float y$iv3 = (-range2) * 0.62f;
                                long v1$iv$iv4 = Float.floatToRawIntBits(x$iv3);
                                long v2$iv$iv4 = Float.floatToRawIntBits(y$iv3);
                                long point2 = Offset.constructor-impl((v1$iv$iv4 << 32) | (v2$iv$iv4 & 4294967295L));
                                float width$iv2 = range2 * 2.0f;
                                float height$iv2 = range2 * 1.24f;
                                long v1$iv$iv5 = Float.floatToRawIntBits(width$iv2);
                                long v2$iv$iv5 = Float.floatToRawIntBits(height$iv2);
                                long oval2 = Size.constructor-impl((v1$iv$iv5 << 32) | (v2$iv$iv5 & 4294967295L));
                                float angle2 = (t * 360.0f) + (i11 * 116.0f);
                                DrawScope.drawArc-yD3GUKo$default($this$drawNewPremiumEffects, Color.copy-wmQWz5c$default(color, alpha2 * 0.38f, 0.0f, 0.0f, 0.0f, 14, (Object) null), angle2, sweep2, false, point2, oval2, 0.0f, new Stroke(width2 * 2.6f, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), 0, (PathEffect) null, 26, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 832, (Object) null);
                                DrawScope.drawArc-yD3GUKo$default($this$drawNewPremiumEffects, Color.copy-wmQWz5c$default(bright, alpha2 * 0.9f, 0.0f, 0.0f, 0.0f, 14, (Object) null), angle2, sweep2, false, point2, oval2, 0.0f, new Stroke(width2, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), 0, (PathEffect) null, 26, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 832, (Object) null);
                            }
                            Unit unit12 = Unit.INSTANCE;
                            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
                            $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
                            $this$drawNewPremiumEffects.getDrawContext().getTransform().translate(-left$iv, -top$iv);
                            break;
                        case 109638365:
                            if (!kind4.equals("spark")) {
                                throw new IllegalStateException(("Unknown Premium frame effect: " + effect.getKind()).toString());
                            }
                            kind2 = effect.getKind();
                            if (Intrinsics.areEqual(kind2, "spark")) {
                                f2 = 3.0f;
                            } else {
                                f2 = 3.0f;
                            }
                            f3 = f2;
                            while (i2 < 3) {
                                int i12 = i2;
                                f4 = ((t * f3) + (i12 / 3.0f)) % 1.0f;
                                float fFade5 = fade(f4);
                                fSin = ((i12 - 1) * r * 0.28f) + (((float) Math.sin(f4 * TURN)) * r * 0.14f);
                                f5 = (f4 - 0.5f) * r * 1.2f;
                                path.reset();
                                switch (kind2.hashCode()) {
                                    case 3642105:
                                        if (kind2.equals("wave")) {
                                            path.moveTo(f5 - (r * 1.1f), fSin + (r * 0.23f));
                                            path.cubicTo(f5 - (r * 0.66f), fSin - (r * 0.65f), f5 - (r * 0.2f), fSin - (r * 0.38f), f5, fSin);
                                            path.cubicTo(f5 + (r * 0.28f), fSin + (r * 0.42f), f5 + (r * 0.69f), fSin + (r * 0.38f), f5 + (r * 1.09f), fSin - (r * 0.34f));
                                        } else {
                                            if (Intrinsics.areEqual(kind2, "dash")) {
                                                f6 = 0.22f;
                                            } else {
                                                f6 = 0.72f;
                                            }
                                            float f218 = f6;
                                            path.moveTo(f5 - (r * 1.12f), fSin + (r * 0.24f));
                                            path.cubicTo(f5 - (r * 0.41f), fSin + (r * f218), f5 + (r * 0.3f), fSin - (r * f218), f5 + (r * 1.03f), fSin - (r * 0.34f));
                                        }
                                        break;
                                    case 109638365:
                                        if (kind2.equals("spark")) {
                                            if (Intrinsics.areEqual(kind2, "dash")) {
                                                f6 = 0.22f;
                                            } else {
                                                f6 = 0.72f;
                                            }
                                            float f219 = f6;
                                            path.moveTo(f5 - (r * 1.12f), fSin + (r * 0.24f));
                                            path.cubicTo(f5 - (r * 0.41f), fSin + (r * f219), f5 + (r * 0.3f), fSin - (r * f219), f5 + (r * 1.03f), fSin - (r * 0.34f));
                                        } else {
                                            path.moveTo(f5 - r, fSin + (r * 0.2f));
                                            path.lineTo(f5 - (r * 0.35f), fSin - (r * 0.27f));
                                            path.lineTo(f5 - (r * 0.08f), fSin + (r * 0.17f));
                                            path.lineTo(f5 + (r * 0.36f), fSin - (r * 0.35f));
                                            path.lineTo(f5 + (r * 0.97f), fSin - (r * 0.12f));
                                        }
                                        break;
                                    case 109760848:
                                        if (kind2.equals("steam")) {
                                            if (Intrinsics.areEqual(kind2, "dash")) {
                                                f6 = 0.22f;
                                            } else {
                                                f6 = 0.72f;
                                            }
                                            float f2110 = f6;
                                            path.moveTo(f5 - (r * 1.12f), fSin + (r * 0.24f));
                                            path.cubicTo(f5 - (r * 0.41f), fSin + (r * f2110), f5 + (r * 0.3f), fSin - (r * f2110), f5 + (r * 1.03f), fSin - (r * 0.34f));
                                        } else {
                                            float f2111 = f4 * r * 1.8f;
                                            path.moveTo(f5 * 0.9f, (r * 0.7f) - f2111);
                                            path.cubicTo(f5 - (r * 0.68f), (r * 0.2f) - f2111, f5 + (r * 0.56f), ((-r) * 0.12f) - f2111, f5, ((-r) * 0.55f) - f2111);
                                        }
                                        break;
                                    default:
                                        if (Intrinsics.areEqual(kind2, "dash")) {
                                            f6 = 0.22f;
                                        } else {
                                            f6 = 0.72f;
                                        }
                                        float f2112 = f6;
                                        path.moveTo(f5 - (r * 1.12f), fSin + (r * 0.24f));
                                        path.cubicTo(f5 - (r * 0.41f), fSin + (r * f2112), f5 + (r * 0.3f), fSin - (r * f2112), f5 + (r * 1.03f), fSin - (r * 0.34f));
                                        break;
                                }
                                if (Intrinsics.areEqual(kind2, "aura")) {
                                    f7 = 0.155f;
                                } else {
                                    f7 = 0.155f;
                                }
                                float f2113 = r * f7;
                                DrawScope.drawPath-LG529CI$default($this$drawNewPremiumEffects, path, Color.copy-wmQWz5c$default(color, fFade5 * 0.26f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, new Stroke(f2113 * 3.2f, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), StrokeJoin.Companion.getRound-LxFBmk8(), (PathEffect) null, 18, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
                                DrawScope.drawPath-LG529CI$default($this$drawNewPremiumEffects, path, Color.copy-wmQWz5c$default(color, fFade5 * 0.69f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, new Stroke(f2113 * 1.8f, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), StrokeJoin.Companion.getRound-LxFBmk8(), (PathEffect) null, 18, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
                                DrawScope.drawPath-LG529CI$default($this$drawNewPremiumEffects, path, Color.copy-wmQWz5c$default(bright, fFade5 * 0.93f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, new Stroke(f2113, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), StrokeJoin.Companion.getRound-LxFBmk8(), (PathEffect) null, 18, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
                            }
                            Unit unit13 = Unit.INSTANCE;
                            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
                            $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
                            $this$drawNewPremiumEffects.getDrawContext().getTransform().translate(-left$iv, -top$iv);
                            break;
                        case 109760848:
                            if (!kind4.equals("steam")) {
                                throw new IllegalStateException(("Unknown Premium frame effect: " + effect.getKind()).toString());
                            }
                            kind2 = effect.getKind();
                            if (Intrinsics.areEqual(kind2, "spark")) {
                                f2 = 3.0f;
                            } else {
                                f2 = 3.0f;
                            }
                            f3 = f2;
                            while (i2 < 3) {
                                int i13 = i2;
                                f4 = ((t * f3) + (i13 / 3.0f)) % 1.0f;
                                float fFade6 = fade(f4);
                                fSin = ((i13 - 1) * r * 0.28f) + (((float) Math.sin(f4 * TURN)) * r * 0.14f);
                                f5 = (f4 - 0.5f) * r * 1.2f;
                                path.reset();
                                switch (kind2.hashCode()) {
                                    case 3642105:
                                        if (kind2.equals("wave")) {
                                            path.moveTo(f5 - (r * 1.1f), fSin + (r * 0.23f));
                                            path.cubicTo(f5 - (r * 0.66f), fSin - (r * 0.65f), f5 - (r * 0.2f), fSin - (r * 0.38f), f5, fSin);
                                            path.cubicTo(f5 + (r * 0.28f), fSin + (r * 0.42f), f5 + (r * 0.69f), fSin + (r * 0.38f), f5 + (r * 1.09f), fSin - (r * 0.34f));
                                        } else {
                                            if (Intrinsics.areEqual(kind2, "dash")) {
                                                f6 = 0.22f;
                                            } else {
                                                f6 = 0.72f;
                                            }
                                            float f2114 = f6;
                                            path.moveTo(f5 - (r * 1.12f), fSin + (r * 0.24f));
                                            path.cubicTo(f5 - (r * 0.41f), fSin + (r * f2114), f5 + (r * 0.3f), fSin - (r * f2114), f5 + (r * 1.03f), fSin - (r * 0.34f));
                                        }
                                        break;
                                    case 109638365:
                                        if (kind2.equals("spark")) {
                                            if (Intrinsics.areEqual(kind2, "dash")) {
                                                f6 = 0.22f;
                                            } else {
                                                f6 = 0.72f;
                                            }
                                            float f2115 = f6;
                                            path.moveTo(f5 - (r * 1.12f), fSin + (r * 0.24f));
                                            path.cubicTo(f5 - (r * 0.41f), fSin + (r * f2115), f5 + (r * 0.3f), fSin - (r * f2115), f5 + (r * 1.03f), fSin - (r * 0.34f));
                                        } else {
                                            path.moveTo(f5 - r, fSin + (r * 0.2f));
                                            path.lineTo(f5 - (r * 0.35f), fSin - (r * 0.27f));
                                            path.lineTo(f5 - (r * 0.08f), fSin + (r * 0.17f));
                                            path.lineTo(f5 + (r * 0.36f), fSin - (r * 0.35f));
                                            path.lineTo(f5 + (r * 0.97f), fSin - (r * 0.12f));
                                        }
                                        break;
                                    case 109760848:
                                        if (kind2.equals("steam")) {
                                            if (Intrinsics.areEqual(kind2, "dash")) {
                                                f6 = 0.22f;
                                            } else {
                                                f6 = 0.72f;
                                            }
                                            float f2116 = f6;
                                            path.moveTo(f5 - (r * 1.12f), fSin + (r * 0.24f));
                                            path.cubicTo(f5 - (r * 0.41f), fSin + (r * f2116), f5 + (r * 0.3f), fSin - (r * f2116), f5 + (r * 1.03f), fSin - (r * 0.34f));
                                        } else {
                                            float f2117 = f4 * r * 1.8f;
                                            path.moveTo(f5 * 0.9f, (r * 0.7f) - f2117);
                                            path.cubicTo(f5 - (r * 0.68f), (r * 0.2f) - f2117, f5 + (r * 0.56f), ((-r) * 0.12f) - f2117, f5, ((-r) * 0.55f) - f2117);
                                        }
                                        break;
                                    default:
                                        if (Intrinsics.areEqual(kind2, "dash")) {
                                            f6 = 0.22f;
                                        } else {
                                            f6 = 0.72f;
                                        }
                                        float f2118 = f6;
                                        path.moveTo(f5 - (r * 1.12f), fSin + (r * 0.24f));
                                        path.cubicTo(f5 - (r * 0.41f), fSin + (r * f2118), f5 + (r * 0.3f), fSin - (r * f2118), f5 + (r * 1.03f), fSin - (r * 0.34f));
                                        break;
                                }
                                if (Intrinsics.areEqual(kind2, "aura")) {
                                    f7 = 0.155f;
                                } else {
                                    f7 = 0.155f;
                                }
                                float f2119 = r * f7;
                                DrawScope.drawPath-LG529CI$default($this$drawNewPremiumEffects, path, Color.copy-wmQWz5c$default(color, fFade6 * 0.26f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, new Stroke(f2119 * 3.2f, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), StrokeJoin.Companion.getRound-LxFBmk8(), (PathEffect) null, 18, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
                                DrawScope.drawPath-LG529CI$default($this$drawNewPremiumEffects, path, Color.copy-wmQWz5c$default(color, fFade6 * 0.69f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, new Stroke(f2119 * 1.8f, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), StrokeJoin.Companion.getRound-LxFBmk8(), (PathEffect) null, 18, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
                                DrawScope.drawPath-LG529CI$default($this$drawNewPremiumEffects, path, Color.copy-wmQWz5c$default(bright, fFade6 * 0.93f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, new Stroke(f2119, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), StrokeJoin.Companion.getRound-LxFBmk8(), (PathEffect) null, 18, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
                            }
                            Unit unit14 = Unit.INSTANCE;
                            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
                            $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
                            $this$drawNewPremiumEffects.getDrawContext().getTransform().translate(-left$iv, -top$iv);
                            break;
                        case 1047561014:
                            if (!kind4.equals("crystal")) {
                                throw new IllegalStateException(("Unknown Premium frame effect: " + effect.getKind()).toString());
                            }
                            kind3 = effect.getKind();
                            i3 = 0;
                            while (i3 < 7) {
                                i4 = i3;
                                f8 = (t + (i4 / 7.0f)) % 1.0f;
                                fFade = fade(f8);
                                float fSin7 = (float) Math.sin((f8 * TURN) + (i4 * 2.1f));
                                if (Intrinsics.areEqual(kind3, "ember")) {
                                    f9 = -1.0f;
                                } else {
                                    f9 = -1.0f;
                                }
                                float f111111 = f9;
                                j = Offset.constructor-impl((((long) Float.floatToRawIntBits((fSin7 * r) * 0.9f)) << 32) | (((long) Float.floatToRawIntBits(f111111 * (f8 - 0.46f) * r * 2.9f)) & 4294967295L));
                                f10 = r * (0.1f + ((i4 % 3) * 0.055f));
                                switch (kind3) {
                                    case -849452419:
                                        if (kind3.equals("firefly")) {
                                            float f111112 = (f8 * 300.0f) + (i4 * 35.0f);
                                            drawContext = $this$drawNewPremiumEffects.getDrawContext();
                                            j2 = drawContext.getSize-NH-jbRc();
                                            drawContext.getCanvas().save();
                                            drawContext.getTransform().rotate-Uv8p0NA(f111112, j);
                                            if (Intrinsics.areEqual(kind3, "leaf")) {
                                                f11 = 0.46f;
                                            } else {
                                                f11 = 0.68f;
                                            }
                                            float f111113 = f10 * f11;
                                            path.reset();
                                            path.moveTo(Float.intBitsToFloat((int) (path >> 32)), Float.intBitsToFloat((int) path) - f10);
                                            path.cubicTo(Float.intBitsToFloat((int) (j >> 32)) + (f111113 * 1.8f), Float.intBitsToFloat((int) path) - (f10 * 0.4f), Float.intBitsToFloat((int) (path >> 32)) + f111113, Float.intBitsToFloat((int) path) + (f10 * 0.45f), Float.intBitsToFloat((int) (path >> 32)), Float.intBitsToFloat((int) path) + f10);
                                            float fIntBitsToFloat1115 = Float.intBitsToFloat((int) (j >> 32)) - f111113;
                                            float fIntBitsToFloat1116 = Float.intBitsToFloat((int) j) + (f10 * 0.65f);
                                            ?? IntBitsToFloat110 = Float.intBitsToFloat((int) (j >> 32)) - (f111113 * 1.7f);
                                            path.cubicTo(fIntBitsToFloat1115, fIntBitsToFloat1116, (float) IntBitsToFloat110, Float.intBitsToFloat((int) IntBitsToFloat110) - (f10 * 0.45f), Float.intBitsToFloat((int) (IntBitsToFloat110 >> 32)), Float.intBitsToFloat((int) IntBitsToFloat110) - f10);
                                            path.close();
                                            DrawScope.drawPath-LG529CI$default($this$drawNewPremiumEffects, path, Color.copy-wmQWz5c$default(color, fFade * 0.95f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
                                            DrawScope.drawLine-NGM6Ib0$default($this$drawNewPremiumEffects, Color.copy-wmQWz5c$default(bright, fFade * 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits((-f10) * 0.65f)) & 4294967295L))), Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(f111113 * 0.24f)) << 32) | (((long) Float.floatToRawIntBits(f10 * 0.35f)) & 4294967295L))), f10 * 0.21f, StrokeCap.Companion.getRound-KaPHkGw(), (PathEffect) null, 0.0f, (ColorFilter) null, 0, 480, (Object) null);
                                            drawContext.getCanvas().restore();
                                            drawContext.setSize-uvyYCjk(j2);
                                        } else {
                                            m1030drawFrameStarz1G9F38($this$drawNewPremiumEffects, j, f10, fFade, color, bright, path);
                                        }
                                        break;
                                    case 104422:
                                        if (kind3.equals("ink")) {
                                            float f111114 = (f8 * 300.0f) + (i4 * 35.0f);
                                            drawContext = $this$drawNewPremiumEffects.getDrawContext();
                                            j2 = drawContext.getSize-NH-jbRc();
                                            drawContext.getCanvas().save();
                                            drawContext.getTransform().rotate-Uv8p0NA(f111114, j);
                                            if (Intrinsics.areEqual(kind3, "leaf")) {
                                                f11 = 0.46f;
                                            } else {
                                                f11 = 0.68f;
                                            }
                                            float f111115 = f10 * f11;
                                            path.reset();
                                            path.moveTo(Float.intBitsToFloat((int) (path >> 32)), Float.intBitsToFloat((int) path) - f10);
                                            path.cubicTo(Float.intBitsToFloat((int) (j >> 32)) + (f111115 * 1.8f), Float.intBitsToFloat((int) path) - (f10 * 0.4f), Float.intBitsToFloat((int) (path >> 32)) + f111115, Float.intBitsToFloat((int) path) + (f10 * 0.45f), Float.intBitsToFloat((int) (path >> 32)), Float.intBitsToFloat((int) path) + f10);
                                            float fIntBitsToFloat1117 = Float.intBitsToFloat((int) (j >> 32)) - f111115;
                                            float fIntBitsToFloat1118 = Float.intBitsToFloat((int) j) + (f10 * 0.65f);
                                            ?? IntBitsToFloat111 = Float.intBitsToFloat((int) (j >> 32)) - (f111115 * 1.7f);
                                            path.cubicTo(fIntBitsToFloat1117, fIntBitsToFloat1118, (float) IntBitsToFloat111, Float.intBitsToFloat((int) IntBitsToFloat111) - (f10 * 0.45f), Float.intBitsToFloat((int) (IntBitsToFloat111 >> 32)), Float.intBitsToFloat((int) IntBitsToFloat111) - f10);
                                            path.close();
                                            DrawScope.drawPath-LG529CI$default($this$drawNewPremiumEffects, path, Color.copy-wmQWz5c$default(color, fFade * 0.95f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
                                            DrawScope.drawLine-NGM6Ib0$default($this$drawNewPremiumEffects, Color.copy-wmQWz5c$default(bright, fFade * 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits((-f10) * 0.65f)) & 4294967295L))), Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(f111115 * 0.24f)) << 32) | (((long) Float.floatToRawIntBits(f10 * 0.35f)) & 4294967295L))), f10 * 0.21f, StrokeCap.Companion.getRound-KaPHkGw(), (PathEffect) null, 0.0f, (ColorFilter) null, 0, 480, (Object) null);
                                            drawContext.getCanvas().restore();
                                            drawContext.setSize-uvyYCjk(j2);
                                        } else {
                                            DrawScope.drawOval-n-J9OG0$default($this$drawNewPremiumEffects, Color.copy-wmQWz5c$default(color, fFade * 0.75f, 0.0f, 0.0f, 0.0f, 14, (Object) null), Offset.minus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f10 * 0.64f)) & 4294967295L))), Size.constructor-impl((((long) Float.floatToRawIntBits(f10 * 2.0f)) << 32) | (((long) Float.floatToRawIntBits(f10 * 1.28f)) & 4294967295L)), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                                            DrawScope.drawCircle-VaOC9Bg$default($this$drawNewPremiumEffects, Color.copy-wmQWz5c$default(bright, fFade * 0.75f, 0.0f, 0.0f, 0.0f, 14, (Object) null), f10 * 0.22f, Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(-f10)) & 4294967295L))), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                                        }
                                        break;
                                    case 1047561014:
                                        if (kind3.equals("crystal")) {
                                            float f111116 = (f8 * 300.0f) + (i4 * 35.0f);
                                            drawContext = $this$drawNewPremiumEffects.getDrawContext();
                                            j2 = drawContext.getSize-NH-jbRc();
                                            drawContext.getCanvas().save();
                                            drawContext.getTransform().rotate-Uv8p0NA(f111116, j);
                                            if (Intrinsics.areEqual(kind3, "leaf")) {
                                                f11 = 0.46f;
                                            } else {
                                                f11 = 0.68f;
                                            }
                                            float f111117 = f10 * f11;
                                            path.reset();
                                            path.moveTo(Float.intBitsToFloat((int) (path >> 32)), Float.intBitsToFloat((int) path) - f10);
                                            path.cubicTo(Float.intBitsToFloat((int) (j >> 32)) + (f111117 * 1.8f), Float.intBitsToFloat((int) path) - (f10 * 0.4f), Float.intBitsToFloat((int) (path >> 32)) + f111117, Float.intBitsToFloat((int) path) + (f10 * 0.45f), Float.intBitsToFloat((int) (path >> 32)), Float.intBitsToFloat((int) path) + f10);
                                            float fIntBitsToFloat1119 = Float.intBitsToFloat((int) (j >> 32)) - f111117;
                                            float fIntBitsToFloat11110 = Float.intBitsToFloat((int) j) + (f10 * 0.65f);
                                            ?? IntBitsToFloat112 = Float.intBitsToFloat((int) (j >> 32)) - (f111117 * 1.7f);
                                            path.cubicTo(fIntBitsToFloat1119, fIntBitsToFloat11110, (float) IntBitsToFloat112, Float.intBitsToFloat((int) IntBitsToFloat112) - (f10 * 0.45f), Float.intBitsToFloat((int) (IntBitsToFloat112 >> 32)), Float.intBitsToFloat((int) IntBitsToFloat112) - f10);
                                            path.close();
                                            DrawScope.drawPath-LG529CI$default($this$drawNewPremiumEffects, path, Color.copy-wmQWz5c$default(color, fFade * 0.95f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
                                            DrawScope.drawLine-NGM6Ib0$default($this$drawNewPremiumEffects, Color.copy-wmQWz5c$default(bright, fFade * 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits((-f10) * 0.65f)) & 4294967295L))), Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(f111117 * 0.24f)) << 32) | (((long) Float.floatToRawIntBits(f10 * 0.35f)) & 4294967295L))), f10 * 0.21f, StrokeCap.Companion.getRound-KaPHkGw(), (PathEffect) null, 0.0f, (ColorFilter) null, 0, 480, (Object) null);
                                            drawContext.getCanvas().restore();
                                            drawContext.setSize-uvyYCjk(j2);
                                        } else {
                                            m1030drawFrameStarz1G9F38($this$drawNewPremiumEffects, j, f10, fFade, color, bright, path);
                                        }
                                        break;
                                    default:
                                        float f111118 = (f8 * 300.0f) + (i4 * 35.0f);
                                        drawContext = $this$drawNewPremiumEffects.getDrawContext();
                                        j2 = drawContext.getSize-NH-jbRc();
                                        drawContext.getCanvas().save();
                                        drawContext.getTransform().rotate-Uv8p0NA(f111118, j);
                                        if (Intrinsics.areEqual(kind3, "leaf")) {
                                            f11 = 0.46f;
                                        } else {
                                            f11 = 0.68f;
                                        }
                                        float f111119 = f10 * f11;
                                        path.reset();
                                        path.moveTo(Float.intBitsToFloat((int) (path >> 32)), Float.intBitsToFloat((int) path) - f10);
                                        path.cubicTo(Float.intBitsToFloat((int) (j >> 32)) + (f111119 * 1.8f), Float.intBitsToFloat((int) path) - (f10 * 0.4f), Float.intBitsToFloat((int) (path >> 32)) + f111119, Float.intBitsToFloat((int) path) + (f10 * 0.45f), Float.intBitsToFloat((int) (path >> 32)), Float.intBitsToFloat((int) path) + f10);
                                        float fIntBitsToFloat11111 = Float.intBitsToFloat((int) (j >> 32)) - f111119;
                                        float fIntBitsToFloat11112 = Float.intBitsToFloat((int) j) + (f10 * 0.65f);
                                        ?? IntBitsToFloat113 = Float.intBitsToFloat((int) (j >> 32)) - (f111119 * 1.7f);
                                        path.cubicTo(fIntBitsToFloat11111, fIntBitsToFloat11112, (float) IntBitsToFloat113, Float.intBitsToFloat((int) IntBitsToFloat113) - (f10 * 0.45f), Float.intBitsToFloat((int) (IntBitsToFloat113 >> 32)), Float.intBitsToFloat((int) IntBitsToFloat113) - f10);
                                        path.close();
                                        DrawScope.drawPath-LG529CI$default($this$drawNewPremiumEffects, path, Color.copy-wmQWz5c$default(color, fFade * 0.95f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
                                        DrawScope.drawLine-NGM6Ib0$default($this$drawNewPremiumEffects, Color.copy-wmQWz5c$default(bright, fFade * 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits((-f10) * 0.65f)) & 4294967295L))), Offset.plus-MK-Hz9U(j, Offset.constructor-impl((((long) Float.floatToRawIntBits(f111119 * 0.24f)) << 32) | (((long) Float.floatToRawIntBits(f10 * 0.35f)) & 4294967295L))), f10 * 0.21f, StrokeCap.Companion.getRound-KaPHkGw(), (PathEffect) null, 0.0f, (ColorFilter) null, 0, 480, (Object) null);
                                        drawContext.getCanvas().restore();
                                        drawContext.setSize-uvyYCjk(j2);
                                        break;
                                }
                            }
                            Unit unit15 = Unit.INSTANCE;
                            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
                            $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
                            $this$drawNewPremiumEffects.getDrawContext().getTransform().translate(-left$iv, -top$iv);
                            break;
                        case 2061464833:
                            if (!kind4.equals("shimmer")) {
                                throw new IllegalStateException(("Unknown Premium frame effect: " + effect.getKind()).toString());
                            }
                            while (i < 3) {
                                int i14 = i;
                                p = ((t * 2.0f) + (i14 / 3.0f)) % 1.0f;
                                float alpha3 = fade(p);
                                float range3 = r * (0.3f + (p * 0.88f));
                                kind = effect.getKind();
                                if (Intrinsics.areEqual(kind, "pulse")) {
                                    f = 320.0f;
                                } else if (Intrinsics.areEqual(kind, "orbit")) {
                                    f = 232.0f - (p * 100.0f);
                                } else {
                                    f = 115.0f;
                                }
                                float sweep3 = f;
                                float width3 = r * 0.095f;
                                float x$iv4 = -range3;
                                float y$iv4 = (-range3) * 0.62f;
                                long v1$iv$iv6 = Float.floatToRawIntBits(x$iv4);
                                long v2$iv$iv6 = Float.floatToRawIntBits(y$iv4);
                                long point3 = Offset.constructor-impl((v1$iv$iv6 << 32) | (v2$iv$iv6 & 4294967295L));
                                float width$iv3 = range3 * 2.0f;
                                float height$iv3 = range3 * 1.24f;
                                long v1$iv$iv7 = Float.floatToRawIntBits(width$iv3);
                                long v2$iv$iv7 = Float.floatToRawIntBits(height$iv3);
                                long oval3 = Size.constructor-impl((v1$iv$iv7 << 32) | (v2$iv$iv7 & 4294967295L));
                                float angle3 = (t * 360.0f) + (i14 * 116.0f);
                                DrawScope.drawArc-yD3GUKo$default($this$drawNewPremiumEffects, Color.copy-wmQWz5c$default(color, alpha3 * 0.38f, 0.0f, 0.0f, 0.0f, 14, (Object) null), angle3, sweep3, false, point3, oval3, 0.0f, new Stroke(width3 * 2.6f, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), 0, (PathEffect) null, 26, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 832, (Object) null);
                                DrawScope.drawArc-yD3GUKo$default($this$drawNewPremiumEffects, Color.copy-wmQWz5c$default(bright, alpha3 * 0.9f, 0.0f, 0.0f, 0.0f, 14, (Object) null), angle3, sweep3, false, point3, oval3, 0.0f, new Stroke(width3, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), 0, (PathEffect) null, 26, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 832, (Object) null);
                            }
                            Unit unit16 = Unit.INSTANCE;
                            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
                            $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
                            $this$drawNewPremiumEffects.getDrawContext().getTransform().translate(-left$iv, -top$iv);
                            break;
                        default:
                            throw new IllegalStateException(("Unknown Premium frame effect: " + effect.getKind()).toString());
                    }
                } catch (Throwable th2) {
                    $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
                    $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
                    throw th2;
                }
            } catch (Throwable th3) {
                $this$drawNewPremiumEffects.getDrawContext().getTransform().translate(-left$iv, -top$iv);
                throw th3;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:24:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:26:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:27:0x01f0  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: drawFrameStreams-ulV41r8, reason: not valid java name */
    private static final void m1028drawFrameStreamsulV41r8(DrawScope $this$drawFrameStreams_u2dulV41r8, String kind, float t, float r, long color, long bright, Path path) {
        float f;
        float speed = (Intrinsics.areEqual(kind, "spark") || Intrinsics.areEqual(kind, "dash")) ? 3.0f : 2.0f;
        for (int i = 0; i < 3; i++) {
            int i2 = i;
            float p = ((t * speed) + (i2 / 3.0f)) % 1.0f;
            float alpha = fade(p);
            float y = ((i2 - 1) * r * 0.28f) + (((float) Math.sin(p * TURN)) * r * 0.14f);
            float x = (p - 0.5f) * r * 1.2f;
            path.reset();
            switch (kind.hashCode()) {
                case 3642105:
                    if (kind.equals("wave")) {
                        path.moveTo(x - (r * 1.1f), y + (r * 0.23f));
                        path.cubicTo(x - (r * 0.66f), y - (r * 0.65f), x - (r * 0.2f), y - (r * 0.38f), x, y);
                        path.cubicTo(x + (r * 0.28f), y + (r * 0.42f), x + (r * 0.69f), y + (r * 0.38f), x + (r * 1.09f), y - (r * 0.34f));
                    } else {
                        if (Intrinsics.areEqual(kind, "dash")) {
                            f = 0.22f;
                        } else {
                            f = 0.72f;
                        }
                        float bend = f;
                        path.moveTo(x - (r * 1.12f), y + (r * 0.24f));
                        path.cubicTo(x - (r * 0.41f), y + (r * bend), x + (r * 0.3f), y - (r * bend), x + (r * 1.03f), y - (r * 0.34f));
                    }
                    break;
                case 109638365:
                    if (kind.equals("spark")) {
                        path.moveTo(x - r, y + (r * 0.2f));
                        path.lineTo(x - (r * 0.35f), y - (r * 0.27f));
                        path.lineTo(x - (r * 0.08f), y + (r * 0.17f));
                        path.lineTo(x + (r * 0.36f), y - (r * 0.35f));
                        path.lineTo(x + (r * 0.97f), y - (r * 0.12f));
                    } else {
                        if (Intrinsics.areEqual(kind, "dash")) {
                            f = 0.22f;
                        } else {
                            f = 0.72f;
                        }
                        float bend2 = f;
                        path.moveTo(x - (r * 1.12f), y + (r * 0.24f));
                        path.cubicTo(x - (r * 0.41f), y + (r * bend2), x + (r * 0.3f), y - (r * bend2), x + (r * 1.03f), y - (r * 0.34f));
                    }
                    break;
                case 109760848:
                    if (kind.equals("steam")) {
                        float lift = p * r * 1.8f;
                        path.moveTo(x * 0.9f, (r * 0.7f) - lift);
                        path.cubicTo(x - (r * 0.68f), (r * 0.2f) - lift, x + (r * 0.56f), ((-r) * 0.12f) - lift, x, ((-r) * 0.55f) - lift);
                    } else {
                        if (Intrinsics.areEqual(kind, "dash")) {
                            f = 0.22f;
                        } else {
                            f = 0.72f;
                        }
                        float bend3 = f;
                        path.moveTo(x - (r * 1.12f), y + (r * 0.24f));
                        path.cubicTo(x - (r * 0.41f), y + (r * bend3), x + (r * 0.3f), y - (r * bend3), x + (r * 1.03f), y - (r * 0.34f));
                    }
                    break;
                default:
                    if (Intrinsics.areEqual(kind, "dash")) {
                        f = 0.22f;
                    } else {
                        f = 0.72f;
                    }
                    float bend4 = f;
                    path.moveTo(x - (r * 1.12f), y + (r * 0.24f));
                    path.cubicTo(x - (r * 0.41f), y + (r * bend4), x + (r * 0.3f), y - (r * bend4), x + (r * 1.03f), y - (r * 0.34f));
                    break;
            }
            float width = r * ((Intrinsics.areEqual(kind, "aura") || Intrinsics.areEqual(kind, "wave")) ? 0.155f : 0.105f);
            DrawScope.drawPath-LG529CI$default($this$drawFrameStreams_u2dulV41r8, path, Color.copy-wmQWz5c$default(color, alpha * 0.26f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, new Stroke(width * 3.2f, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), StrokeJoin.Companion.getRound-LxFBmk8(), (PathEffect) null, 18, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
            DrawScope.drawPath-LG529CI$default($this$drawFrameStreams_u2dulV41r8, path, Color.copy-wmQWz5c$default(color, alpha * 0.69f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, new Stroke(width * 1.8f, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), StrokeJoin.Companion.getRound-LxFBmk8(), (PathEffect) null, 18, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
            DrawScope.drawPath-LG529CI$default($this$drawFrameStreams_u2dulV41r8, path, Color.copy-wmQWz5c$default(bright, alpha * 0.93f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, new Stroke(width, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), StrokeJoin.Companion.getRound-LxFBmk8(), (PathEffect) null, 18, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:22:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:24:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:27:0x0234  */
    /* JADX WARN: Code duplicated, block: B:28:0x0239  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v30, types: [float, long] */
    /* JADX INFO: renamed from: drawFrameParticles-ulV41r8, reason: not valid java name */
    private static final void m1029drawFrameParticlesulV41r8(DrawScope $this$drawFrameParticles_u2dulV41r8, String kind, float t, float r, long color, long bright, Path path) {
        float f;
        int i = 0;
        while (i < 7) {
            int i2 = i;
            float p = (t + (i2 / 7.0f)) % 1.0f;
            float alpha = fade(p);
            float wave = (float) Math.sin((p * TURN) + (i2 * 2.1f));
            float direction = (Intrinsics.areEqual(kind, "ember") || Intrinsics.areEqual(kind, "firefly")) ? -1.0f : 1.0f;
            float x$iv = wave * r * 0.9f;
            float y$iv = direction * (p - 0.46f) * r * 2.9f;
            long v1$iv$iv = Float.floatToRawIntBits(x$iv);
            long v2$iv$iv = Float.floatToRawIntBits(y$iv);
            long point = Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
            float length = r * (0.1f + ((i2 % 3) * 0.055f));
            switch (kind) {
                case "firefly":
                    m1030drawFrameStarz1G9F38($this$drawFrameParticles_u2dulV41r8, point, length, alpha, color, bright, path);
                case "ink":
                    long j = Color.copy-wmQWz5c$default(color, alpha * 0.75f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    float y$iv2 = length * 0.64f;
                    long v1$iv$iv2 = Float.floatToRawIntBits(length);
                    long v2$iv$iv2 = Float.floatToRawIntBits(y$iv2);
                    long j2 = Offset.minus-MK-Hz9U(point, Offset.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L)));
                    float width$iv = length * 2.0f;
                    float height$iv = length * 1.28f;
                    long v1$iv$iv3 = Float.floatToRawIntBits(width$iv);
                    long v2$iv$iv3 = Float.floatToRawIntBits(height$iv);
                    DrawScope.drawOval-n-J9OG0$default($this$drawFrameParticles_u2dulV41r8, j, j2, Size.constructor-impl((v1$iv$iv3 << 32) | (v2$iv$iv3 & 4294967295L)), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                    float y$iv3 = -length;
                    long v1$iv$iv4 = Float.floatToRawIntBits(length);
                    long v2$iv$iv4 = Float.floatToRawIntBits(y$iv3);
                    DrawScope.drawCircle-VaOC9Bg$default($this$drawFrameParticles_u2dulV41r8, Color.copy-wmQWz5c$default(bright, alpha * 0.75f, 0.0f, 0.0f, 0.0f, 14, (Object) null), length * 0.22f, Offset.plus-MK-Hz9U(point, Offset.constructor-impl((v1$iv$iv4 << 32) | (v2$iv$iv4 & 4294967295L))), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                case "crystal":
                    m1030drawFrameStarz1G9F38($this$drawFrameParticles_u2dulV41r8, point, length, alpha, color, bright, path);
                default:
                    float degrees$iv = (p * 300.0f) + (i2 * 35.0f);
                    DrawContext $this$withTransform_u24lambda_u240$iv$iv = $this$drawFrameParticles_u2dulV41r8.getDrawContext();
                    long previousSize$iv$iv = $this$withTransform_u24lambda_u240$iv$iv.getSize-NH-jbRc();
                    $this$withTransform_u24lambda_u240$iv$iv.getCanvas().save();
                    try {
                        $this$withTransform_u24lambda_u240$iv$iv.getTransform().rotate-Uv8p0NA(degrees$iv, point);
                        if (Intrinsics.areEqual(kind, "leaf")) {
                            f = 0.46f;
                        } else {
                            f = 0.68f;
                        }
                        float wide = length * f;
                        path.reset();
                        path.moveTo(Float.intBitsToFloat((int) (path >> 32)), Float.intBitsToFloat((int) path) - length);
                        path.cubicTo(Float.intBitsToFloat((int) (point >> 32)) + (wide * 1.8f), Float.intBitsToFloat((int) path) - (length * 0.4f), Float.intBitsToFloat((int) (path >> 32)) + wide, Float.intBitsToFloat((int) path) + (length * 0.45f), Float.intBitsToFloat((int) (path >> 32)), Float.intBitsToFloat((int) path) + length);
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (point >> 32)) - wide;
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) point) + (length * 0.65f);
                        ?? IntBitsToFloat = Float.intBitsToFloat((int) (point >> 32)) - (wide * 1.7f);
                        path.cubicTo(fIntBitsToFloat, fIntBitsToFloat2, (float) IntBitsToFloat, Float.intBitsToFloat((int) IntBitsToFloat) - (length * 0.45f), Float.intBitsToFloat((int) (IntBitsToFloat >> 32)), Float.intBitsToFloat((int) IntBitsToFloat) - length);
                        path.close();
                        DrawScope.drawPath-LG529CI$default($this$drawFrameParticles_u2dulV41r8, path, Color.copy-wmQWz5c$default(color, alpha * 0.95f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
                        long j3 = Color.copy-wmQWz5c$default(bright, alpha * 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        float val2$iv$iv = (-length) * 0.65f;
                        long v1$iv$iv5 = Float.floatToRawIntBits(0.0f);
                        long v2$iv$iv5 = Float.floatToRawIntBits(val2$iv$iv);
                        long j4 = Offset.plus-MK-Hz9U(point, Offset.constructor-impl((v1$iv$iv5 << 32) | (v2$iv$iv5 & 4294967295L)));
                        float x$iv2 = wide * 0.24f;
                        float y$iv4 = length * 0.35f;
                        long v1$iv$iv6 = Float.floatToRawIntBits(x$iv2);
                        long v2$iv$iv6 = Float.floatToRawIntBits(y$iv4);
                        DrawScope.drawLine-NGM6Ib0$default($this$drawFrameParticles_u2dulV41r8, j3, j4, Offset.plus-MK-Hz9U(point, Offset.constructor-impl((v1$iv$iv6 << 32) | (v2$iv$iv6 & 4294967295L))), length * 0.21f, StrokeCap.Companion.getRound-KaPHkGw(), (PathEffect) null, 0.0f, (ColorFilter) null, 0, 480, (Object) null);
                        $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
                        $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
                    } catch (Throwable th) {
                        $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
                        $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
                        throw th;
                    }
            }
        }
    }
}
