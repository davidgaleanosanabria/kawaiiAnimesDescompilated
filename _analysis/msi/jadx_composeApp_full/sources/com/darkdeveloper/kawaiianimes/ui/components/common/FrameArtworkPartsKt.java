package com.darkdeveloper.kawaiianimes.ui.components.common;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FrameArtworkParts.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/common/FrameArtworkPartsKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¨\u0006\t"}, d2 = {"frameMotionDuration", "", "frame", "", "thematicArtworkParts", "", "Lcom/darkdeveloper/kawaiianimes/ui/components/common/FrameArtworkPart;", "frameArtworkPlacement", "Lcom/darkdeveloper/kawaiianimes/ui/components/common/FrameArtworkPlacement;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nFrameArtworkParts.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FrameArtworkParts.kt\ncom/darkdeveloper/kawaiianimes/ui/components/common/FrameArtworkPartsKt\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,135:1\n30#2:136\n30#2:140\n30#2:144\n30#2:148\n30#2:152\n30#2:156\n30#2:160\n30#2:164\n30#2:168\n30#2:172\n30#2:176\n30#2:180\n30#2:184\n30#2:188\n30#2:192\n30#2:196\n30#2:200\n30#2:204\n30#2:208\n30#2:212\n30#2:216\n30#2:220\n30#2:224\n30#2:228\n30#2:232\n30#2:244\n30#2:253\n30#2:257\n30#2:262\n53#3,3:137\n53#3,3:141\n53#3,3:145\n53#3,3:149\n53#3,3:153\n53#3,3:157\n53#3,3:161\n53#3,3:165\n53#3,3:169\n53#3,3:173\n53#3,3:177\n53#3,3:181\n53#3,3:185\n53#3,3:189\n53#3,3:193\n53#3,3:197\n53#3,3:201\n53#3,3:205\n53#3,3:209\n53#3,3:213\n53#3,3:217\n53#3,3:221\n53#3,3:225\n53#3,3:229\n53#3,3:233\n60#3:240\n70#3:243\n53#3,3:245\n60#3:250\n53#3,3:254\n53#3,3:258\n53#3,3:263\n1745#4:236\n1820#4,2:237\n1822#4:248\n65#5:239\n69#5:242\n65#5:249\n23#6:241\n23#6:251\n62#7:252\n1#8:261\n*S KotlinDebug\n*F\n+ 1 FrameArtworkParts.kt\ncom/darkdeveloper/kawaiianimes/ui/components/common/FrameArtworkPartsKt\n*L\n39#1:136\n40#1:140\n46#1:144\n47#1:148\n51#1:152\n52#1:156\n56#1:160\n57#1:164\n66#1:168\n67#1:172\n68#1:176\n71#1:180\n72#1:184\n77#1:188\n79#1:192\n86#1:196\n87#1:200\n91#1:204\n92#1:208\n99#1:212\n100#1:216\n101#1:220\n104#1:224\n105#1:228\n106#1:232\n114#1:244\n28#1:253\n31#1:257\n33#1:262\n39#1:137,3\n40#1:141,3\n46#1:145,3\n47#1:149,3\n51#1:153,3\n52#1:157,3\n56#1:161,3\n57#1:165,3\n66#1:169,3\n67#1:173,3\n68#1:177,3\n71#1:181,3\n72#1:185,3\n77#1:189,3\n79#1:193,3\n86#1:197,3\n87#1:201,3\n91#1:205,3\n92#1:209,3\n99#1:213,3\n100#1:217,3\n101#1:221,3\n104#1:225,3\n105#1:229,3\n106#1:233,3\n114#1:240\n114#1:243\n114#1:245,3\n28#1:250\n28#1:254,3\n31#1:258,3\n33#1:263,3\n111#1:236\n111#1:237,2\n111#1:248\n114#1:239\n114#1:242\n28#1:249\n114#1:241\n28#1:251\n28#1:252\n*E\n"})
public final class FrameArtworkPartsKt {
    public static final int frameMotionDuration(String frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        switch (frame) {
            case "attack_on_titan":
                return 7600;
            case "archangel":
                return 7600;
            case "dragon_ball":
                return 4200;
            case "bleach":
                return 5600;
            case "kimetsu_no_yaiba":
                return 5600;
            case "solo_leveling":
                return 4200;
            case "naruto":
                return 4200;
            case "tonikawa":
                return 7600;
            case "wistoria":
                return 5600;
            case "sakura":
                return 7600;
            case "phoenix":
                return 4200;
            case "mushoku_tensei":
                return 5600;
            case "gojo":
                return 5600;
            case "black_clover":
                return 4200;
            case "one_piece":
                return 4800;
            default:
                return 6800;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FrameArtworkPart thematicArtworkParts$ornament(Rect rect, float angle, float lift) {
        float x$iv = Float.intBitsToFloat((int) (rect.getCenter-F1C5BW0() >> 32));
        float y$iv = rect.getTop() + ((rect.getBottom() - rect.getTop()) * 0.2f);
        long v1$iv$iv = Float.floatToRawIntBits(x$iv);
        long v2$iv$iv = Float.floatToRawIntBits(y$iv);
        return new FrameArtworkPart(rect, Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L)), angle, lift, 0L, 16);
    }

    private static final FrameArtworkPart thematicArtworkParts$light(Rect rect, long color) {
        return new FrameArtworkPart(rect, 0L, 0.0f, 0.0f, ColorKt.Color(4294955599L), 14);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<FrameArtworkPart> thematicArtworkParts$sides(float angle, float lift, Long color) {
        long jColor;
        long jColor2;
        FrameArtworkPart[] frameArtworkPartArr = new FrameArtworkPart[2];
        char c = 0;
        Rect rect = new Rect(0.0f, 38.0f, 65.0f, 231.0f);
        long v1$iv$iv = Float.floatToRawIntBits(61.0f);
        long v2$iv$iv = Float.floatToRawIntBits(76.0f);
        long j = Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
        float f = angle;
        float f2 = lift;
        if (color != null) {
            long p0 = color.longValue();
            frameArtworkPartArr = frameArtworkPartArr;
            c = 0;
            rect = rect;
            j = j;
            f = f;
            f2 = f2;
            jColor = ColorKt.Color(p0);
        } else {
            jColor = Color.Companion.getTransparent-0d7_KjU();
        }
        long j2 = j;
        Rect rect2 = rect;
        frameArtworkPartArr[c] = new FrameArtworkPart(rect2, j2, f, f2, jColor, (byte) 0);
        FrameArtworkPart[] frameArtworkPartArr2 = frameArtworkPartArr;
        char c2 = 1;
        Rect rect3 = new Rect(191.0f, 38.0f, 256.0f, 231.0f);
        long v1$iv$iv2 = Float.floatToRawIntBits(195.0f);
        long v2$iv$iv2 = Float.floatToRawIntBits(76.0f);
        long j3 = Offset.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L));
        float f3 = -angle;
        float f4 = -lift;
        if (color != null) {
            long p1 = color.longValue();
            frameArtworkPartArr2 = frameArtworkPartArr2;
            c2 = 1;
            rect3 = rect3;
            j3 = j3;
            f3 = f3;
            f4 = f4;
            jColor2 = ColorKt.Color(p1);
        } else {
            jColor2 = Color.Companion.getTransparent-0d7_KjU();
        }
        long j4 = j3;
        Rect rect4 = rect3;
        frameArtworkPartArr2[c2] = new FrameArtworkPart(rect4, j4, f3, f4, jColor2, (byte) 0);
        return CollectionsKt.listOf(frameArtworkPartArr);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final FrameArtworkPlacement frameArtworkPlacement(String frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        switch (frame.hashCode()) {
            case -2061876541:
                if (frame.equals("attack_on_titan")) {
                    return new FrameArtworkPlacement(0.8604466f, 17.760765f, 26.130781f);
                }
                break;
            case -1669147477:
                if (frame.equals("dragon_ball")) {
                    return new FrameArtworkPlacement(0.9322169f, 8.370016f, 11.22807f);
                }
                break;
            case -1386464949:
                if (frame.equals("bleach")) {
                    return new FrameArtworkPlacement(0.8835726f, 14.494418f, 20.00638f);
                }
                break;
            case -1378877151:
                if (frame.equals("kimetsu_no_yaiba")) {
                    return new FrameArtworkPlacement(0.8500797f, 18.7815f, 32.051037f);
                }
                break;
            case -1114806978:
                if (frame.equals("solo_leveling")) {
                    return new FrameArtworkPlacement(0.9800638f, 2.6539075f, 5.920255f);
                }
                break;
            case -848643380:
                if (frame.equals("sailor_moon")) {
                    return new FrameArtworkPlacement(0.93141943f, 8.77831f, 13.881978f);
                }
                break;
            case -580880877:
                if (frame.equals("eminence_in_shadow")) {
                    return new FrameArtworkPlacement(0.94896334f, 6.124402f, 11.432217f);
                }
                break;
            case 1941616597:
                if (frame.equals("one_piece")) {
                    return new FrameArtworkPlacement(0.9449761f, 7.1451354f, 12.657097f);
                }
                break;
        }
        return new FrameArtworkPlacement(0.0f, 0.0f, 0.0f, 7);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:84:0x0b7c  */
    public static final List<FrameArtworkPart> thematicArtworkParts(String frame) {
        Iterable iterableEmptyList;
        Intrinsics.checkNotNullParameter(frame, "frame");
        FrameArtworkPart pendant = thematicArtworkParts$ornament(new Rect(108.0f, 205.0f, 148.0f, 256.0f), 3.0f, 0.0f);
        switch (frame) {
            case "attack_on_titan":
                iterableEmptyList = CollectionsKt.plus(thematicArtworkParts$sides(2.8f, 1.5f, null), thematicArtworkParts$ornament(new Rect(81.0f, 196.0f, 178.0f, 255.0f), 2.0f, 0.0f));
                break;
            case "archangel":
                iterableEmptyList = CollectionsKt.plus(thematicArtworkParts$sides(3.8f, 0.8f, null), pendant);
                break;
            case "dragon_ball":
                iterableEmptyList = CollectionsKt.plus(thematicArtworkParts$sides(1.4f, 1.7f, 4294959985L), new FrameArtworkPart(new Rect(73.0f, 0.0f, 181.0f, 69.0f), 0L, 0.0f, 0.0f, ColorKt.Color(4294955599L), 14));
                break;
            case "bleach":
                Rect rect = new Rect(23.0f, 73.0f, 79.0f, 214.0f);
                long v1$iv$iv = Float.floatToRawIntBits(61.0f);
                long v2$iv$iv = Float.floatToRawIntBits(88.0f);
                Rect rect2 = new Rect(177.0f, 81.0f, 237.0f, 221.0f);
                long v1$iv$iv2 = Float.floatToRawIntBits(203.0f);
                long v2$iv$iv2 = Float.floatToRawIntBits(106.0f);
                iterableEmptyList = CollectionsKt.listOf(new FrameArtworkPart[]{new FrameArtworkPart(rect, Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L)), 1.4f, 0.5f, ColorKt.Color(4294919522L), (byte) 0), new FrameArtworkPart(rect2, Offset.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L)), -1.3f, -0.4f, ColorKt.Color(4294919522L), (byte) 0), new FrameArtworkPart(new Rect(104.0f, 23.0f, 153.0f, 63.0f), 0L, 0.0f, 0.0f, ColorKt.Color(4294963424L), 14)});
                break;
            case "kimetsu_no_yaiba":
                iterableEmptyList = CollectionsKt.plus(thematicArtworkParts$sides(2.0f, 1.2f, 4289003498L), thematicArtworkParts$ornament(new Rect(0.0f, 0.0f, 103.0f, 91.0f), 2.0f, 0.0f));
                break;
            case "dragon":
                iterableEmptyList = CollectionsKt.listOf(new FrameArtworkPart[]{thematicArtworkParts$ornament(new Rect(0.0f, 8.0f, 117.0f, 118.0f), 1.8f, 0.0f), thematicArtworkParts$ornament(new Rect(0.0f, 138.0f, 100.0f, 233.0f), -1.8f, 0.0f), pendant});
                break;
            case "solo_leveling":
                Rect rect3 = new Rect(0.0f, 38.0f, 65.0f, 231.0f);
                long v1$iv$iv3 = Float.floatToRawIntBits(61.0f);
                long v2$iv$iv3 = Float.floatToRawIntBits(76.0f);
                Rect rect4 = new Rect(191.0f, 38.0f, 256.0f, 231.0f);
                long v1$iv$iv4 = Float.floatToRawIntBits(195.0f);
                long v2$iv$iv4 = Float.floatToRawIntBits(76.0f);
                Rect rect5 = new Rect(140.0f, 0.0f, 251.0f, 112.0f);
                long v1$iv$iv5 = Float.floatToRawIntBits(147.0f);
                long v2$iv$iv5 = Float.floatToRawIntBits(24.0f);
                iterableEmptyList = CollectionsKt.listOf(new FrameArtworkPart[]{new FrameArtworkPart(rect3, Offset.constructor-impl((v1$iv$iv3 << 32) | (v2$iv$iv3 & 4294967295L)), 1.4f, 0.8f, ColorKt.Color(4284652543L), (byte) 0), new FrameArtworkPart(rect4, Offset.constructor-impl((v1$iv$iv4 << 32) | (v2$iv$iv4 & 4294967295L)), -1.4f, -0.8f, ColorKt.Color(4284652543L), (byte) 0), new FrameArtworkPart(rect5, Offset.constructor-impl((v1$iv$iv5 << 32) | (v2$iv$iv5 & 4294967295L)), 1.5f, 0.3f, 0L, 16)});
                break;
            case "naruto":
                iterableEmptyList = CollectionsKt.plus(thematicArtworkParts$sides(2.2f, 2.0f, 4294947913L), pendant);
                break;
            case "tonikawa":
                Rect rect6 = new Rect(28.0f, 39.0f, 110.0f, 115.0f);
                long v1$iv$iv6 = Float.floatToRawIntBits(80.0f);
                long v2$iv$iv6 = Float.floatToRawIntBits(62.0f);
                Rect rect7 = new Rect(157.0f, 133.0f, 237.0f, 235.0f);
                long v1$iv$iv7 = Float.floatToRawIntBits(193.0f);
                long v2$iv$iv7 = Float.floatToRawIntBits(153.0f);
                Rect rect8 = new Rect(113.0f, 206.0f, 143.0f, 235.0f);
                long v1$iv$iv8 = Float.floatToRawIntBits(128.0f);
                long v2$iv$iv8 = Float.floatToRawIntBits(208.0f);
                iterableEmptyList = CollectionsKt.listOf(new FrameArtworkPart[]{new FrameArtworkPart(rect6, Offset.constructor-impl((v1$iv$iv6 << 32) | (v2$iv$iv6 & 4294967295L)), 1.4f, 0.3f, 0L, 16), new FrameArtworkPart(rect7, Offset.constructor-impl((v1$iv$iv7 << 32) | (v2$iv$iv7 & 4294967295L)), -1.3f, -0.3f, 0L, 16), new FrameArtworkPart(rect8, Offset.constructor-impl((v1$iv$iv8 << 32) | (v2$iv$iv8 & 4294967295L)), 1.7f, 0.0f, 0L, 16)});
                break;
            case "wistoria":
                Rect rect9 = new Rect(22.0f, 132.0f, 110.0f, 235.0f);
                long v1$iv$iv9 = Float.floatToRawIntBits(58.0f);
                long v2$iv$iv9 = Float.floatToRawIntBits(148.0f);
                Rect rect10 = new Rect(108.0f, 204.0f, 148.0f, 242.0f);
                long v1$iv$iv10 = Float.floatToRawIntBits(128.0f);
                long v2$iv$iv10 = Float.floatToRawIntBits(208.0f);
                iterableEmptyList = CollectionsKt.listOf(new FrameArtworkPart[]{new FrameArtworkPart(rect9, Offset.constructor-impl((v1$iv$iv9 << 32) | (v2$iv$iv9 & 4294967295L)), 1.8f, 0.35f, 0L, 16), new FrameArtworkPart(rect10, Offset.constructor-impl((v1$iv$iv10 << 32) | (v2$iv$iv10 & 4294967295L)), 1.8f, 0.0f, 0L, 16), new FrameArtworkPart(new Rect(81.0f, 31.0f, 177.0f, 69.0f), 0L, 0.0f, 0.0f, ColorKt.Color(4294958748L), 14)});
                break;
            case "sakura":
                iterableEmptyList = CollectionsKt.listOf(new FrameArtworkPart[]{thematicArtworkParts$ornament(new Rect(12.0f, 4.0f, 97.0f, 100.0f), 2.6f, 0.0f), thematicArtworkParts$ornament(new Rect(159.0f, 150.0f, 252.0f, 247.0f), -2.2f, 0.0f), pendant});
                break;
            case "sailor_moon":
                Rect rect11 = new Rect(5.0f, 134.0f, 82.0f, 253.0f);
                long v1$iv$iv11 = Float.floatToRawIntBits(59.0f);
                long v2$iv$iv11 = Float.floatToRawIntBits(166.0f);
                Rect rect12 = new Rect(174.0f, 134.0f, 251.0f, 253.0f);
                long v1$iv$iv12 = Float.floatToRawIntBits(197.0f);
                long v2$iv$iv12 = Float.floatToRawIntBits(166.0f);
                Rect rect13 = new Rect(110.0f, 216.0f, 147.0f, 256.0f);
                long v1$iv$iv13 = Float.floatToRawIntBits(128.0f);
                long v2$iv$iv13 = Float.floatToRawIntBits(221.0f);
                iterableEmptyList = CollectionsKt.listOf(new FrameArtworkPart[]{new FrameArtworkPart(rect11, Offset.constructor-impl((v1$iv$iv11 << 32) | (v2$iv$iv11 & 4294967295L)), 1.8f, 0.5f, 0L, 16), new FrameArtworkPart(rect12, Offset.constructor-impl((v1$iv$iv12 << 32) | (v2$iv$iv12 & 4294967295L)), -1.8f, -0.5f, 0L, 16), new FrameArtworkPart(rect13, Offset.constructor-impl((v1$iv$iv13 << 32) | (v2$iv$iv13 & 4294967295L)), 1.7f, 0.0f, 0L, 16)});
                break;
            case "phoenix":
                iterableEmptyList = CollectionsKt.plus(thematicArtworkParts$sides(3.2f, 1.5f, 4294941494L), thematicArtworkParts$ornament(new Rect(16.0f, 0.0f, 131.0f, 81.0f), 1.5f, 0.0f));
                break;
            case "eminence_in_shadow":
                iterableEmptyList = CollectionsKt.plus(thematicArtworkParts$sides(2.0f, 1.5f, 4291131135L), pendant);
                break;
            case "mushoku_tensei":
                Rect rect14 = new Rect(13.0f, 119.0f, 108.0f, 220.0f);
                long v1$iv$iv14 = Float.floatToRawIntBits(55.0f);
                long v2$iv$iv14 = Float.floatToRawIntBits(139.0f);
                Rect rect15 = new Rect(201.0f, 91.0f, 243.0f, 215.0f);
                long v1$iv$iv15 = Float.floatToRawIntBits(214.0f);
                long v2$iv$iv15 = Float.floatToRawIntBits(110.0f);
                iterableEmptyList = CollectionsKt.listOf(new FrameArtworkPart[]{new FrameArtworkPart(rect14, Offset.constructor-impl((v1$iv$iv14 << 32) | (v2$iv$iv14 & 4294967295L)), 1.2f, 0.4f, 0L, 16), new FrameArtworkPart(rect15, Offset.constructor-impl((v1$iv$iv15 << 32) | (v2$iv$iv15 & 4294967295L)), -0.9f, -0.4f, ColorKt.Color(4286176511L), (byte) 0), new FrameArtworkPart(new Rect(181.0f, 30.0f, 237.0f, 99.0f), 0L, 0.0f, 0.0f, ColorKt.Color(4287621119L), 14)});
                break;
            case "shield_hero":
                Rect rect16 = new Rect(14.0f, 58.0f, 78.0f, 233.0f);
                long v1$iv$iv16 = Float.floatToRawIntBits(62.0f);
                long v2$iv$iv16 = Float.floatToRawIntBits(74.0f);
                Rect rect17 = new Rect(178.0f, 58.0f, 243.0f, 233.0f);
                long v1$iv$iv17 = Float.floatToRawIntBits(194.0f);
                long v2$iv$iv17 = Float.floatToRawIntBits(74.0f);
                iterableEmptyList = CollectionsKt.listOf(new FrameArtworkPart[]{new FrameArtworkPart(rect16, Offset.constructor-impl((v1$iv$iv16 << 32) | (v2$iv$iv16 & 4294967295L)), 1.2f, 0.5f, ColorKt.Color(4287621286L), (byte) 0), new FrameArtworkPart(rect17, Offset.constructor-impl((v1$iv$iv17 << 32) | (v2$iv$iv17 & 4294967295L)), -1.2f, -0.5f, ColorKt.Color(4287621286L), (byte) 0), new FrameArtworkPart(new Rect(99.0f, 14.0f, 161.0f, 64.0f), 0L, 0.0f, 0.0f, ColorKt.Color(4290314192L), 14)});
                break;
            case "gojo":
                Rect rect18 = new Rect(24.0f, 63.0f, 94.0f, 134.0f);
                long v1$iv$iv18 = Float.floatToRawIntBits(61.0f);
                long v2$iv$iv18 = Float.floatToRawIntBits(84.0f);
                Rect rect19 = new Rect(164.0f, 63.0f, 235.0f, 134.0f);
                long v1$iv$iv19 = Float.floatToRawIntBits(195.0f);
                long v2$iv$iv19 = Float.floatToRawIntBits(84.0f);
                iterableEmptyList = CollectionsKt.listOf(new FrameArtworkPart[]{new FrameArtworkPart(rect18, Offset.constructor-impl((v1$iv$iv18 << 32) | (v2$iv$iv18 & 4294967295L)), 1.0f, 0.4f, ColorKt.Color(4285052927L), (byte) 0), new FrameArtworkPart(rect19, Offset.constructor-impl((v1$iv$iv19 << 32) | (v2$iv$iv19 & 4294967295L)), -1.0f, -0.4f, ColorKt.Color(4294930823L), (byte) 0), new FrameArtworkPart(new Rect(91.0f, 183.0f, 166.0f, 241.0f), 0L, 0.0f, 0.0f, ColorKt.Color(4291539711L), 14)});
                break;
            case "slime":
                Rect rect20 = new Rect(16.0f, 90.0f, 75.0f, 237.0f);
                long v1$iv$iv20 = Float.floatToRawIntBits(59.0f);
                long v2$iv$iv20 = Float.floatToRawIntBits(144.0f);
                Rect rect21 = new Rect(181.0f, 95.0f, 242.0f, 237.0f);
                long v1$iv$iv21 = Float.floatToRawIntBits(198.0f);
                long v2$iv$iv21 = Float.floatToRawIntBits(148.0f);
                iterableEmptyList = CollectionsKt.listOf(new FrameArtworkPart[]{new FrameArtworkPart(rect20, Offset.constructor-impl((v1$iv$iv20 << 32) | (v2$iv$iv20 & 4294967295L)), 1.2f, 0.6f, ColorKt.Color(4288474111L), (byte) 0), new FrameArtworkPart(rect21, Offset.constructor-impl((v1$iv$iv21 << 32) | (v2$iv$iv21 & 4294967295L)), -1.2f, -0.6f, ColorKt.Color(4288474111L), (byte) 0), new FrameArtworkPart(new Rect(87.0f, 177.0f, 169.0f, 228.0f), 0L, 0.0f, 0.0f, ColorKt.Color(4289327103L), 14)});
                break;
            case "black_clover":
                Rect rect22 = new Rect(0.0f, 38.0f, 65.0f, 231.0f);
                long v1$iv$iv22 = Float.floatToRawIntBits(61.0f);
                long v2$iv$iv22 = Float.floatToRawIntBits(76.0f);
                Rect rect23 = new Rect(191.0f, 38.0f, 256.0f, 231.0f);
                long v1$iv$iv23 = Float.floatToRawIntBits(195.0f);
                long v2$iv$iv23 = Float.floatToRawIntBits(76.0f);
                iterableEmptyList = CollectionsKt.listOf(new FrameArtworkPart[]{new FrameArtworkPart(rect22, Offset.constructor-impl((v1$iv$iv22 << 32) | (v2$iv$iv22 & 4294967295L)), 1.2f, 0.6f, ColorKt.Color(4294915150L), (byte) 0), new FrameArtworkPart(rect23, Offset.constructor-impl((v1$iv$iv23 << 32) | (v2$iv$iv23 & 4294967295L)), -1.2f, -0.6f, ColorKt.Color(4294915150L), (byte) 0), new FrameArtworkPart(new Rect(88.0f, 24.0f, 169.0f, 69.0f), 0L, 0.0f, 0.0f, ColorKt.Color(4293730879L), 14)});
                break;
            case "one_piece":
                Rect rect24 = new Rect(145.0f, 2.0f, 255.0f, 95.0f);
                long v1$iv$iv24 = Float.floatToRawIntBits(171.0f);
                long v2$iv$iv24 = Float.floatToRawIntBits(28.0f);
                Rect rect25 = new Rect(96.0f, 173.0f, 156.0f, 242.0f);
                long v1$iv$iv25 = Float.floatToRawIntBits(128.0f);
                long v2$iv$iv25 = Float.floatToRawIntBits(184.0f);
                iterableEmptyList = CollectionsKt.listOf(new FrameArtworkPart[]{new FrameArtworkPart(rect24, Offset.constructor-impl((v1$iv$iv24 << 32) | (v2$iv$iv24 & 4294967295L)), 7.0f, 1.5f, 0L, 16), thematicArtworkParts$ornament(new Rect(5.0f, 101.0f, 77.0f, 240.0f), -4.5f, 1.5f), new FrameArtworkPart(rect25, Offset.constructor-impl((v1$iv$iv25 << 32) | (v2$iv$iv25 & 4294967295L)), 5.0f, 0.0f, 0L, 24)});
                break;
            default:
                iterableEmptyList = CollectionsKt.emptyList();
                break;
        }
        Iterable parts = iterableEmptyList;
        FrameArtworkPlacement placement = frameArtworkPlacement(frame);
        Iterable $this$map$iv = parts;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            FrameArtworkPart part = (FrameArtworkPart) item$iv$iv;
            Rect rect26 = new Rect(placement.x(part.getBounds().getLeft()), placement.y(part.getBounds().getTop()), placement.x(part.getBounds().getRight()), placement.y(part.getBounds().getBottom()));
            float x$iv = placement.x(Float.intBitsToFloat((int) (part.m994getPivotF1C5BW0() >> 32)));
            float y$iv = placement.y(Float.intBitsToFloat((int) part.m994getPivotF1C5BW0()));
            long v1$iv$iv26 = Float.floatToRawIntBits(x$iv);
            long v2$iv$iv26 = Float.floatToRawIntBits(y$iv);
            destination$iv$iv.add(FrameArtworkPart.m999copyiZkvYq4$default$540e28a6(part, rect26, Offset.constructor-impl((v1$iv$iv26 << 32) | (v2$iv$iv26 & 4294967295L)), 0.0f, part.getLift() * placement.getScale(), 0L, 20));
        }
        return (List) destination$iv$iv;
    }
}
