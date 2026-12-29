/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.ui.geometry.Offset
 *  androidx.compose.ui.geometry.Rect
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.components.common;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import com.darkdeveloper.kawaiianimes.ui.components.common.FrameArtworkPart;
import com.darkdeveloper.kawaiianimes.ui.components.common.FrameArtworkPlacement;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u001e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u00a8\u0006\t"}, d2={"frameMotionDuration", "", "frame", "", "thematicArtworkParts", "", "Lcom/darkdeveloper/kawaiianimes/ui/components/common/FrameArtworkPart;", "frameArtworkPlacement", "Lcom/darkdeveloper/kawaiianimes/ui/components/common/FrameArtworkPlacement;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nFrameArtworkParts.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FrameArtworkParts.kt\ncom/darkdeveloper/kawaiianimes/ui/components/common/FrameArtworkPartsKt\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,135:1\n30#2:136\n30#2:140\n30#2:144\n30#2:148\n30#2:152\n30#2:156\n30#2:160\n30#2:164\n30#2:168\n30#2:172\n30#2:176\n30#2:180\n30#2:184\n30#2:188\n30#2:192\n30#2:196\n30#2:200\n30#2:204\n30#2:208\n30#2:212\n30#2:216\n30#2:220\n30#2:224\n30#2:228\n30#2:232\n30#2:244\n30#2:253\n30#2:257\n30#2:262\n53#3,3:137\n53#3,3:141\n53#3,3:145\n53#3,3:149\n53#3,3:153\n53#3,3:157\n53#3,3:161\n53#3,3:165\n53#3,3:169\n53#3,3:173\n53#3,3:177\n53#3,3:181\n53#3,3:185\n53#3,3:189\n53#3,3:193\n53#3,3:197\n53#3,3:201\n53#3,3:205\n53#3,3:209\n53#3,3:213\n53#3,3:217\n53#3,3:221\n53#3,3:225\n53#3,3:229\n53#3,3:233\n60#3:240\n70#3:243\n53#3,3:245\n60#3:250\n53#3,3:254\n53#3,3:258\n53#3,3:263\n1745#4:236\n1820#4,2:237\n1822#4:248\n65#5:239\n69#5:242\n65#5:249\n23#6:241\n23#6:251\n62#7:252\n1#8:261\n*S KotlinDebug\n*F\n+ 1 FrameArtworkParts.kt\ncom/darkdeveloper/kawaiianimes/ui/components/common/FrameArtworkPartsKt\n*L\n39#1:136\n40#1:140\n46#1:144\n47#1:148\n51#1:152\n52#1:156\n56#1:160\n57#1:164\n66#1:168\n67#1:172\n68#1:176\n71#1:180\n72#1:184\n77#1:188\n79#1:192\n86#1:196\n87#1:200\n91#1:204\n92#1:208\n99#1:212\n100#1:216\n101#1:220\n104#1:224\n105#1:228\n106#1:232\n114#1:244\n28#1:253\n31#1:257\n33#1:262\n39#1:137,3\n40#1:141,3\n46#1:145,3\n47#1:149,3\n51#1:153,3\n52#1:157,3\n56#1:161,3\n57#1:165,3\n66#1:169,3\n67#1:173,3\n68#1:177,3\n71#1:181,3\n72#1:185,3\n77#1:189,3\n79#1:193,3\n86#1:197,3\n87#1:201,3\n91#1:205,3\n92#1:209,3\n99#1:213,3\n100#1:217,3\n101#1:221,3\n104#1:225,3\n105#1:229,3\n106#1:233,3\n114#1:240\n114#1:243\n114#1:245,3\n28#1:250\n28#1:254,3\n31#1:258,3\n33#1:263,3\n111#1:236\n111#1:237,2\n111#1:248\n114#1:239\n114#1:242\n28#1:249\n114#1:241\n28#1:251\n28#1:252\n*E\n"})
public final class FrameArtworkPartsKt {
    public static final int frameMotionDuration(String frame) {
        String string2;
        Intrinsics.checkNotNullParameter((Object)frame, (String)"frame");
        int n = -1;
        switch (string2.hashCode()) {
            case -957461138: {
                if (string2.equals("wistoria")) {
                    n = 1;
                }
                break;
            }
            case -909729689: {
                if (string2.equals("sakura")) {
                    n = 2;
                }
                break;
            }
            case -1669147477: {
                if (string2.equals("dragon_ball")) {
                    n = 3;
                }
                break;
            }
            case 1941616597: {
                if (string2.equals("one_piece")) {
                    n = 4;
                }
                break;
            }
            case -1052666831: {
                if (string2.equals("naruto")) {
                    n = 3;
                }
                break;
            }
            case -1378877151: {
                if (string2.equals("kimetsu_no_yaiba")) {
                    n = 1;
                }
                break;
            }
            case -595742321: {
                if (string2.equals("phoenix")) {
                    n = 3;
                }
                break;
            }
            case -1114806978: {
                if (string2.equals("solo_leveling")) {
                    n = 3;
                }
                break;
            }
            case -1673564821: {
                if (string2.equals("archangel")) {
                    n = 2;
                }
                break;
            }
            case 1684745469: {
                if (string2.equals("black_clover")) {
                    n = 3;
                }
                break;
            }
            case -1386464949: {
                if (string2.equals("bleach")) {
                    n = 1;
                }
                break;
            }
            case -2061876541: {
                if (string2.equals("attack_on_titan")) {
                    n = 2;
                }
                break;
            }
            case -360196675: {
                if (string2.equals("mushoku_tensei")) {
                    n = 1;
                }
                break;
            }
            case -1014309610: {
                if (string2.equals("tonikawa")) {
                    n = 2;
                }
                break;
            }
            case 3178541: {
                if (string2.equals("gojo")) {
                    n = 1;
                }
                break;
            }
        }
        switch (n) {
            case 3: {
                return 4200;
            }
            case 4: {
                return 4800;
            }
            case 1: {
                return 5600;
            }
            case 2: {
                return 7600;
            }
        }
        return 6800;
    }

    /*
     * WARNING - void declaration
     */
    public static final List<FrameArtworkPart> thematicArtworkParts(String frame) {
        void var1_33;
        Iterator iterator;
        Intrinsics.checkNotNullParameter((Object)frame, (String)"frame");
        int n = 4;
        float f = 0.0f;
        float f2 = 3.0f;
        Object object = new Rect(108.0f, 205.0f, 148.0f, 256.0f);
        FrameArtworkPart pendant = FrameArtworkPartsKt.thematicArtworkParts$ornament((Rect)object, f2, 0.0f);
        List parts = switch (frame) {
            case "slime" -> {
                FrameArtworkPart[] v0 = new FrameArtworkPart[3];
                Object[] var3_34 = v0;
                long v1$iv$iv = Float.floatToRawIntBits(59.0f);
                long v2$iv$iv = Float.floatToRawIntBits(144.0f);
                v0[0] = new FrameArtworkPart(new Rect(16.0f, 90.0f, 75.0f, 237.0f), Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), 1.2f, 0.6f, ColorKt.Color((long)4288474111L), 0);
                v1$iv$iv = Float.floatToRawIntBits(198.0f);
                v2$iv$iv = Float.floatToRawIntBits(148.0f);
                var3_34[1] = new FrameArtworkPart(new Rect(181.0f, 95.0f, 242.0f, 237.0f), Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), -1.2f, -0.6f, ColorKt.Color((long)4288474111L), 0);
                var3_34[2] = new FrameArtworkPart(new Rect(87.0f, 177.0f, 169.0f, 228.0f), 0L, 0.0f, 0.0f, ColorKt.Color((long)4289327103L), 14);
                yield CollectionsKt.listOf((Object[])var3_34);
            }
            case "sakura" -> {
                FrameArtworkPart[] v2 = new FrameArtworkPart[3];
                Object[] var3_34 = v2;
                int var2_4 = 4;
                float var2_5 = 0.0f;
                f2 = 2.6f;
                Rect var2_6 = new Rect(12.0f, 4.0f, 97.0f, 100.0f);
                v2[0] = FrameArtworkPartsKt.thematicArtworkParts$ornament(var2_6, f2, 0.0f);
                int var2_7 = 4;
                float var2_8 = 0.0f;
                f2 = -2.2f;
                Rect var2_9 = new Rect(159.0f, 150.0f, 252.0f, 247.0f);
                var3_34[1] = FrameArtworkPartsKt.thematicArtworkParts$ornament(var2_9, f2, 0.0f);
                var3_34[2] = pendant;
                yield CollectionsKt.listOf((Object[])var3_34);
            }
            case "wistoria" -> {
                Object[] v3 = new FrameArtworkPart[3];
                Object[] var3_34 = v3;
                long v1$iv$iv = Float.floatToRawIntBits(58.0f);
                long v2$iv$iv = Float.floatToRawIntBits(148.0f);
                v3[0] = new FrameArtworkPart(new Rect(22.0f, 132.0f, 110.0f, 235.0f), Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), 1.8f, 0.35f, 0L, 16);
                v1$iv$iv = Float.floatToRawIntBits(128.0f);
                v2$iv$iv = Float.floatToRawIntBits(208.0f);
                var3_34[1] = new FrameArtworkPart(new Rect(108.0f, 204.0f, 148.0f, 242.0f), Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), 1.8f, 0.0f, 0L, 16);
                var3_34[2] = new FrameArtworkPart(new Rect(81.0f, 31.0f, 177.0f, 69.0f), 0L, 0.0f, 0.0f, ColorKt.Color((long)4294958748L), 14);
                yield CollectionsKt.listOf((Object[])var3_34);
            }
            case "black_clover" -> {
                FrameArtworkPart[] v4 = new FrameArtworkPart[3];
                Object[] var3_34 = v4;
                long v1$iv$iv = Float.floatToRawIntBits(61.0f);
                long v2$iv$iv = Float.floatToRawIntBits(76.0f);
                v4[0] = new FrameArtworkPart(new Rect(0.0f, 38.0f, 65.0f, 231.0f), Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), 1.2f, 0.6f, ColorKt.Color((long)4294915150L), 0);
                v1$iv$iv = Float.floatToRawIntBits(195.0f);
                v2$iv$iv = Float.floatToRawIntBits(76.0f);
                var3_34[1] = new FrameArtworkPart(new Rect(191.0f, 38.0f, 256.0f, 231.0f), Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), -1.2f, -0.6f, ColorKt.Color((long)4294915150L), 0);
                var3_34[2] = new FrameArtworkPart(new Rect(88.0f, 24.0f, 169.0f, 69.0f), 0L, 0.0f, 0.0f, ColorKt.Color((long)4293730879L), 14);
                yield CollectionsKt.listOf((Object[])var3_34);
            }
            case "shield_hero" -> {
                FrameArtworkPart[] v5 = new FrameArtworkPart[3];
                Object[] var3_34 = v5;
                long v1$iv$iv = Float.floatToRawIntBits(62.0f);
                long v2$iv$iv = Float.floatToRawIntBits(74.0f);
                v5[0] = new FrameArtworkPart(new Rect(14.0f, 58.0f, 78.0f, 233.0f), Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), 1.2f, 0.5f, ColorKt.Color((long)4287621286L), 0);
                v1$iv$iv = Float.floatToRawIntBits(194.0f);
                v2$iv$iv = Float.floatToRawIntBits(74.0f);
                var3_34[1] = new FrameArtworkPart(new Rect(178.0f, 58.0f, 243.0f, 233.0f), Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), -1.2f, -0.5f, ColorKt.Color((long)4287621286L), 0);
                var3_34[2] = new FrameArtworkPart(new Rect(99.0f, 14.0f, 161.0f, 64.0f), 0L, 0.0f, 0.0f, ColorKt.Color((long)4290314192L), 14);
                yield CollectionsKt.listOf((Object[])var3_34);
            }
            case "dragon" -> {
                FrameArtworkPart[] v6 = new FrameArtworkPart[3];
                Object[] var3_34 = v6;
                int var2_10 = 4;
                float var2_11 = 0.0f;
                f2 = 1.8f;
                Rect var2_12 = new Rect(0.0f, 8.0f, 117.0f, 118.0f);
                v6[0] = FrameArtworkPartsKt.thematicArtworkParts$ornament(var2_12, f2, 0.0f);
                int var2_13 = 4;
                float var2_14 = 0.0f;
                f2 = -1.8f;
                Rect var2_15 = new Rect(0.0f, 138.0f, 100.0f, 233.0f);
                var3_34[1] = FrameArtworkPartsKt.thematicArtworkParts$ornament(var2_15, f2, 0.0f);
                var3_34[2] = pendant;
                yield CollectionsKt.listOf((Object[])var3_34);
            }
            case "phoenix" -> {
                int var2_16 = 4;
                float var2_17 = 0.0f;
                f2 = 1.5f;
                Rect var2_18 = new Rect(16.0f, 0.0f, 131.0f, 81.0f);
                yield CollectionsKt.plus((Collection)FrameArtworkPartsKt.thematicArtworkParts$sides(3.2f, 1.5f, 4294941494L), (Object)FrameArtworkPartsKt.thematicArtworkParts$ornament(var2_18, f2, 0.0f));
            }
            case "archangel" -> {
                int var2_19 = 4;
                Object var2_20 = null;
                f2 = 0.8f;
                float var2_21 = 3.8f;
                yield CollectionsKt.plus((Collection)FrameArtworkPartsKt.thematicArtworkParts$sides(3.8f, f2, null), (Object)pendant);
            }
            case "tonikawa" -> {
                FrameArtworkPart[] v7 = new FrameArtworkPart[3];
                Object[] var3_34 = v7;
                long v1$iv$iv = Float.floatToRawIntBits(80.0f);
                long v2$iv$iv = Float.floatToRawIntBits(62.0f);
                v7[0] = new FrameArtworkPart(new Rect(28.0f, 39.0f, 110.0f, 115.0f), Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), 1.4f, 0.3f, 0L, 16);
                v1$iv$iv = Float.floatToRawIntBits(193.0f);
                v2$iv$iv = Float.floatToRawIntBits(153.0f);
                var3_34[1] = new FrameArtworkPart(new Rect(157.0f, 133.0f, 237.0f, 235.0f), Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), -1.3f, -0.3f, 0L, 16);
                v1$iv$iv = Float.floatToRawIntBits(128.0f);
                v2$iv$iv = Float.floatToRawIntBits(208.0f);
                var3_34[2] = new FrameArtworkPart(new Rect(113.0f, 206.0f, 143.0f, 235.0f), Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), 1.7f, 0.0f, 0L, 16);
                yield CollectionsKt.listOf((Object[])var3_34);
            }
            case "mushoku_tensei" -> {
                FrameArtworkPart[] v8 = new FrameArtworkPart[3];
                Object[] var3_34 = v8;
                long v1$iv$iv = Float.floatToRawIntBits(55.0f);
                long v2$iv$iv = Float.floatToRawIntBits(139.0f);
                v8[0] = new FrameArtworkPart(new Rect(13.0f, 119.0f, 108.0f, 220.0f), Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), 1.2f, 0.4f, 0L, 16);
                v1$iv$iv = Float.floatToRawIntBits(214.0f);
                v2$iv$iv = Float.floatToRawIntBits(110.0f);
                var3_34[1] = new FrameArtworkPart(new Rect(201.0f, 91.0f, 243.0f, 215.0f), Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), -0.9f, -0.4f, ColorKt.Color((long)4286176511L), 0);
                var3_34[2] = new FrameArtworkPart(new Rect(181.0f, 30.0f, 237.0f, 99.0f), 0L, 0.0f, 0.0f, ColorKt.Color((long)4287621119L), 14);
                yield CollectionsKt.listOf((Object[])var3_34);
            }
            case "naruto" -> CollectionsKt.plus((Collection)FrameArtworkPartsKt.thematicArtworkParts$sides(2.2f, 2.0f, 4294947913L), (Object)pendant);
            case "one_piece" -> {
                FrameArtworkPart[] v9 = new FrameArtworkPart[3];
                Object[] var3_34 = v9;
                long v1$iv$iv = Float.floatToRawIntBits(171.0f);
                long v2$iv$iv = Float.floatToRawIntBits(28.0f);
                v9[0] = new FrameArtworkPart(new Rect(145.0f, 2.0f, 255.0f, 95.0f), Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), 7.0f, 1.5f, 0L, 16);
                var3_34[1] = FrameArtworkPartsKt.thematicArtworkParts$ornament(new Rect(5.0f, 101.0f, 77.0f, 240.0f), -4.5f, 1.5f);
                v1$iv$iv = Float.floatToRawIntBits(128.0f);
                v2$iv$iv = Float.floatToRawIntBits(184.0f);
                var3_34[2] = new FrameArtworkPart(new Rect(96.0f, 173.0f, 156.0f, 242.0f), Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), 5.0f, 0.0f, 0L, 24);
                yield CollectionsKt.listOf((Object[])var3_34);
            }
            case "dragon_ball" -> {
                long var31_40 = 4294955599L;
                pendant = new Rect(73.0f, 0.0f, 181.0f, 69.0f);
                yield CollectionsKt.plus((Collection)FrameArtworkPartsKt.thematicArtworkParts$sides(1.4f, 1.7f, 4294959985L), (Object)new FrameArtworkPart((Rect)pendant, 0L, 0.0f, 0.0f, ColorKt.Color((long)4294955599L), 14));
            }
            case "kimetsu_no_yaiba" -> {
                int var2_22 = 4;
                float var2_23 = 0.0f;
                f2 = 2.0f;
                Rect var2_24 = new Rect(0.0f, 0.0f, 103.0f, 91.0f);
                yield CollectionsKt.plus((Collection)FrameArtworkPartsKt.thematicArtworkParts$sides(2.0f, 1.2f, 4289003498L), (Object)FrameArtworkPartsKt.thematicArtworkParts$ornament(var2_24, f2, 0.0f));
            }
            case "gojo" -> {
                FrameArtworkPart[] v10 = new FrameArtworkPart[3];
                Object[] var3_34 = v10;
                long v1$iv$iv = Float.floatToRawIntBits(61.0f);
                long v2$iv$iv = Float.floatToRawIntBits(84.0f);
                v10[0] = new FrameArtworkPart(new Rect(24.0f, 63.0f, 94.0f, 134.0f), Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), 1.0f, 0.4f, ColorKt.Color((long)4285052927L), 0);
                v1$iv$iv = Float.floatToRawIntBits(195.0f);
                v2$iv$iv = Float.floatToRawIntBits(84.0f);
                var3_34[1] = new FrameArtworkPart(new Rect(164.0f, 63.0f, 235.0f, 134.0f), Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), -1.0f, -0.4f, ColorKt.Color((long)4294930823L), 0);
                var3_34[2] = new FrameArtworkPart(new Rect(91.0f, 183.0f, 166.0f, 241.0f), 0L, 0.0f, 0.0f, ColorKt.Color((long)4291539711L), 14);
                yield CollectionsKt.listOf((Object[])var3_34);
            }
            case "bleach" -> {
                FrameArtworkPart[] v11 = new FrameArtworkPart[3];
                Object[] var3_34 = v11;
                long v1$iv$iv = Float.floatToRawIntBits(61.0f);
                long v2$iv$iv = Float.floatToRawIntBits(88.0f);
                v11[0] = new FrameArtworkPart(new Rect(23.0f, 73.0f, 79.0f, 214.0f), Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), 1.4f, 0.5f, ColorKt.Color((long)4294919522L), 0);
                v1$iv$iv = Float.floatToRawIntBits(203.0f);
                v2$iv$iv = Float.floatToRawIntBits(106.0f);
                var3_34[1] = new FrameArtworkPart(new Rect(177.0f, 81.0f, 237.0f, 221.0f), Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), -1.3f, -0.4f, ColorKt.Color((long)4294919522L), 0);
                var3_34[2] = new FrameArtworkPart(new Rect(104.0f, 23.0f, 153.0f, 63.0f), 0L, 0.0f, 0.0f, ColorKt.Color((long)0xFFFFF0E0L), 14);
                yield CollectionsKt.listOf((Object[])var3_34);
            }
            case "eminence_in_shadow" -> CollectionsKt.plus((Collection)FrameArtworkPartsKt.thematicArtworkParts$sides(2.0f, 1.5f, 4291131135L), (Object)pendant);
            case "attack_on_titan" -> {
                int var2_25 = 4;
                Object var2_26 = null;
                f2 = 1.5f;
                float var2_27 = 2.8f;
                Collection v12 = FrameArtworkPartsKt.thematicArtworkParts$sides(2.8f, f2, null);
                int var2_28 = 4;
                float var2_29 = 0.0f;
                f2 = 2.0f;
                Rect var2_30 = new Rect(81.0f, 196.0f, 178.0f, 255.0f);
                yield CollectionsKt.plus((Collection)v12, (Object)FrameArtworkPartsKt.thematicArtworkParts$ornament(var2_30, f2, 0.0f));
            }
            case "solo_leveling" -> {
                FrameArtworkPart[] v13 = new FrameArtworkPart[3];
                Object[] var3_34 = v13;
                long v1$iv$iv = Float.floatToRawIntBits(61.0f);
                long v2$iv$iv = Float.floatToRawIntBits(76.0f);
                v13[0] = new FrameArtworkPart(new Rect(0.0f, 38.0f, 65.0f, 231.0f), Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), 1.4f, 0.8f, ColorKt.Color((long)4284652543L), 0);
                v1$iv$iv = Float.floatToRawIntBits(195.0f);
                v2$iv$iv = Float.floatToRawIntBits(76.0f);
                var3_34[1] = new FrameArtworkPart(new Rect(191.0f, 38.0f, 256.0f, 231.0f), Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), -1.4f, -0.8f, ColorKt.Color((long)4284652543L), 0);
                v1$iv$iv = Float.floatToRawIntBits(147.0f);
                v2$iv$iv = Float.floatToRawIntBits(24.0f);
                var3_34[2] = new FrameArtworkPart(new Rect(140.0f, 0.0f, 251.0f, 112.0f), Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), 1.5f, 0.3f, 0L, 16);
                yield CollectionsKt.listOf((Object[])var3_34);
            }
            case "sailor_moon" -> {
                FrameArtworkPart[] v14 = new FrameArtworkPart[3];
                Object[] var3_34 = v14;
                long v1$iv$iv = Float.floatToRawIntBits(59.0f);
                long v2$iv$iv = Float.floatToRawIntBits(166.0f);
                v14[0] = new FrameArtworkPart(new Rect(5.0f, 134.0f, 82.0f, 253.0f), Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), 1.8f, 0.5f, 0L, 16);
                v1$iv$iv = Float.floatToRawIntBits(197.0f);
                v2$iv$iv = Float.floatToRawIntBits(166.0f);
                var3_34[1] = new FrameArtworkPart(new Rect(174.0f, 134.0f, 251.0f, 253.0f), Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), -1.8f, -0.5f, 0L, 16);
                v1$iv$iv = Float.floatToRawIntBits(128.0f);
                v2$iv$iv = Float.floatToRawIntBits(221.0f);
                var3_34[2] = new FrameArtworkPart(new Rect(110.0f, 216.0f, 147.0f, 256.0f), Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), 1.7f, 0.0f, 0L, 16);
                yield CollectionsKt.listOf((Object[])var3_34);
            }
            default -> CollectionsKt.emptyList();
        };
        FrameArtworkPlacement placement = FrameArtworkPartsKt.frameArtworkPlacement((String)frame);
        Iterable $this$map$iv = parts;
        frame = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        iterator = iterator.iterator();
        while (iterator.hasNext()) {
            void var3_36;
            void x$iv;
            long l;
            void part;
            long l2;
            Object item$iv$iv322 = iterator.next();
            FrameArtworkPart v1$iv$iv = (FrameArtworkPart)item$iv$iv322;
            Collection collection = destination$iv$iv;
            long l3 = l2 = part.getPivot-F1C5BW0();
            int item$iv$iv322 = (int)(l2 >> 32);
            f2 = placement.x(Float.intBitsToFloat(item$iv$iv322));
            long l4 = l = part.getPivot-F1C5BW0();
            item$iv$iv322 = (int)l;
            float y$iv = placement.y(Float.intBitsToFloat(item$iv$iv322));
            void item$iv$iv322 = x$iv;
            float val2$iv$iv = y$iv;
            long v1$iv$iv2 = Float.floatToRawIntBits((float)var3_36);
            long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
            collection.add(FrameArtworkPart.copy-iZkvYq4$default$540e28a6((FrameArtworkPart)part, new Rect(placement.x(part.getBounds().getLeft()), placement.y(part.getBounds().getTop()), placement.x(part.getBounds().getRight()), placement.y(part.getBounds().getBottom())), Offset.constructor-impl((long)(v1$iv$iv2 << 32 | v2$iv$iv & 0xFFFFFFFFL)), 0.0f, part.getLift() * placement.getScale(), 0L, 20));
        }
        return (List)var1_33;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static final FrameArtworkPlacement frameArtworkPlacement(String frame) {
        String string2;
        Intrinsics.checkNotNullParameter((Object)frame, (String)"frame");
        switch (string2.hashCode()) {
            case -1378877151: {
                if (string2.equals("kimetsu_no_yaiba")) return new FrameArtworkPlacement(0.8500797f, 18.7815f, 32.051037f);
                return new FrameArtworkPlacement(0.0f, 0.0f, 0.0f, 7);
            }
            case -580880877: {
                if (string2.equals("eminence_in_shadow")) return new FrameArtworkPlacement(0.94896334f, 6.124402f, 11.432217f);
                return new FrameArtworkPlacement(0.0f, 0.0f, 0.0f, 7);
            }
            case -1114806978: {
                if (string2.equals("solo_leveling")) return new FrameArtworkPlacement(0.9800638f, 2.6539075f, 5.920255f);
                return new FrameArtworkPlacement(0.0f, 0.0f, 0.0f, 7);
            }
            case -848643380: {
                if (string2.equals("sailor_moon")) return new FrameArtworkPlacement(0.93141943f, 8.77831f, 13.881978f);
                return new FrameArtworkPlacement(0.0f, 0.0f, 0.0f, 7);
            }
            case -1386464949: {
                if (string2.equals("bleach")) return new FrameArtworkPlacement(0.8835726f, 14.494418f, 20.00638f);
                return new FrameArtworkPlacement(0.0f, 0.0f, 0.0f, 7);
            }
            case -1669147477: {
                if (string2.equals("dragon_ball")) return new FrameArtworkPlacement(0.9322169f, 8.370016f, 11.22807f);
                return new FrameArtworkPlacement(0.0f, 0.0f, 0.0f, 7);
            }
            case -2061876541: {
                if (string2.equals("attack_on_titan")) return new FrameArtworkPlacement(0.8604466f, 17.760765f, 26.130781f);
                return new FrameArtworkPlacement(0.0f, 0.0f, 0.0f, 7);
            }
            case 1941616597: {
                if (!string2.equals("one_piece")) return new FrameArtworkPlacement(0.0f, 0.0f, 0.0f, 7);
                return new FrameArtworkPlacement(0.9449761f, 7.1451354f, 12.657097f);
            }
        }
        return new FrameArtworkPlacement(0.0f, 0.0f, 0.0f, 7);
    }

    /*
     * WARNING - void declaration
     */
    private static final FrameArtworkPart thematicArtworkParts$ornament(Rect rect, float angle, float lift) {
        void var2_2;
        void var1_1;
        void val1$iv$iv;
        Rect rect2;
        long l;
        Rect rect3 = rect;
        long l2 = l = rect3.getCenter-F1C5BW0();
        int n = (int)(l >> 32);
        float f = Float.intBitsToFloat(n);
        Rect this_$iv = rect2;
        float y$iv = rect.getTop() + (this_$iv.getBottom() - this_$iv.getTop()) * 0.2f;
        float f2 = f;
        float val2$iv$iv = y$iv;
        long v1$iv$iv = Float.floatToRawIntBits((float)val1$iv$iv);
        long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
        return new FrameArtworkPart(rect3, Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), (float)var1_1, (float)var2_2, 0L, 16);
    }

    private static /* synthetic */ FrameArtworkPart thematicArtworkParts$ornament$default$1cca2d10(Rect rect, float f, float f2, int n) {
        return FrameArtworkPartsKt.thematicArtworkParts$ornament(rect, f, 0.0f);
    }

    private static final FrameArtworkPart thematicArtworkParts$light(Rect rect, long color) {
        Rect rect2;
        return new FrameArtworkPart(rect2, 0L, 0.0f, 0.0f, ColorKt.Color((long)4294955599L), 14);
    }

    /*
     * WARNING - void declaration
     */
    private static final List<FrameArtworkPart> thematicArtworkParts$sides(float angle, float lift, Long color) {
        long l;
        Rect rect;
        float f;
        float f2;
        long l2;
        long l3;
        Rect rect2;
        long l4;
        float f3;
        Object[] objectArray;
        Object[] objectArray2 = objectArray = new FrameArtworkPart[2];
        int n = 0;
        Rect rect3 = new Rect(0.0f, 38.0f, 65.0f, 231.0f);
        long v1$iv$iv2 = Float.floatToRawIntBits(61.0f);
        long v2$iv$iv2 = Float.floatToRawIntBits(76.0f);
        long l5 = Offset.constructor-impl((long)(v1$iv$iv2 << 32 | v2$iv$iv2 & 0xFFFFFFFFL));
        float f4 = angle;
        float f5 = lift;
        Long l6 = color;
        if (l6 != null) {
            void p02;
            long l7 = ((Number)l6).longValue();
            f3 = f5;
            float v2$iv$iv2 = f4;
            l4 = l5;
            rect2 = rect3;
            Object[] v1$iv$iv2 = objectArray2;
            l3 = ColorKt.Color((long)p02);
            objectArray2 = v1$iv$iv2;
            n = 0;
            rect3 = rect2;
            l5 = l4;
            f4 = v2$iv$iv2;
            f5 = f3;
            l2 = l3;
        } else {
            l2 = Color.Companion.getTransparent-0d7_KjU();
        }
        long l8 = l2;
        float p02 = f5;
        float f6 = f4;
        long l9 = l5;
        Rect v1$iv$iv2 = rect3;
        objectArray2[n] = new FrameArtworkPart(v1$iv$iv2, l9, f6, p02, l8, 0);
        Object[] objectArray3 = objectArray;
        int n2 = 1;
        Rect rect4 = new Rect(191.0f, 38.0f, 256.0f, 231.0f);
        long v1$iv$iv22 = Float.floatToRawIntBits(195.0f);
        long v2$iv$iv3 = Float.floatToRawIntBits(76.0f);
        long l10 = Offset.constructor-impl((long)(v1$iv$iv22 << 32 | v2$iv$iv3 & 0xFFFFFFFFL));
        float f7 = -f2;
        float f8 = -f;
        void v14 = rect;
        if (v14 != null) {
            long p02 = ((Number)v14).longValue();
            f3 = f8;
            float f9 = f7;
            l4 = l10;
            rect2 = rect4;
            Object[] objectArray4 = objectArray3;
            l3 = ColorKt.Color((long)p02);
            objectArray3 = objectArray4;
            n2 = 1;
            rect4 = rect2;
            l10 = l4;
            f7 = f9;
            f8 = f3;
            l = l3;
        } else {
            l = Color.Companion.getTransparent-0d7_KjU();
        }
        long l11 = l;
        f2 = f8;
        f = f7;
        long l12 = l10;
        rect = rect4;
        objectArray3[n2] = new FrameArtworkPart(rect, l12, f, f2, l11, 0);
        return CollectionsKt.listOf((Object[])objectArray);
    }

    private static /* synthetic */ List thematicArtworkParts$sides$default$c0e83bc(float f, float f2, Long l, int n) {
        return FrameArtworkPartsKt.thematicArtworkParts$sides(f, f2, null);
    }
}

