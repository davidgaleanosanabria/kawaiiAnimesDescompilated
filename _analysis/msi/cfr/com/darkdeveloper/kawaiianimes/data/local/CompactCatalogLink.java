/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.collections.ArraysKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.Charsets
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.data.local;

import androidx.compose.runtime.internal.StabilityInferred;
import java.security.SecureRandom;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J \u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\r"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/local/CompactCatalogLink;", "", "<init>", "()V", "ALPHABET", "", "random", "Ljava/security/SecureRandom;", "encode", "plain", "key", "", "salt", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nCompactCatalogLink.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CompactCatalogLink.kt\ncom/darkdeveloper/kawaiianimes/data/local/CompactCatalogLink\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,48:1\n1092#2,2:49\n1092#2,2:51\n1#3:53\n2133#4,3:54\n*S KotlinDebug\n*F\n+ 1 CompactCatalogLink.kt\ncom/darkdeveloper/kawaiianimes/data/local/CompactCatalogLink\n*L\n16#1:49,2\n17#1:51,2\n22#1:54,3\n*E\n"})
public final class CompactCatalogLink {
    public static final CompactCatalogLink INSTANCE = new CompactCatalogLink();
    private static final String ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private static final SecureRandom random = new SecureRandom();
    @JvmField
    private static int $stable;

    private CompactCatalogLink() {
    }

    /*
     * Unable to fully structure code
     */
    private static String encode(String plain, byte[] key, String salt) {
        block13: {
            block12: {
                Intrinsics.checkNotNullParameter((Object)plain, (String)"plain");
                Intrinsics.checkNotNullParameter((Object)key, (String)"key");
                Intrinsics.checkNotNullParameter((Object)salt, (String)"salt");
                if (!(((byte[])key).length == 32)) {
                    var4_5 = "Failed requirement.";
                    throw new IllegalArgumentException(var4_5.toString());
                }
                if (salt.length() != 3) ** GOTO lbl-1000
                $this$all$iv = salt;
                for (var5_10 = 0; var5_10 < $this$all$iv.length(); ++var5_10) {
                    var6_12 = $this$all$iv.charAt(var5_10);
                    it = var6_12;
                    if (StringsKt.contains$default((CharSequence)"ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789", (char)it, (boolean)false, (int)2, null)) continue;
                    v0 = false;
                    break block12;
                }
                v0 = true;
            }
            if (v0) {
                v1 = true;
            } else lbl-1000:
            // 2 sources

            {
                v1 = false;
            }
            if (!v1) {
                var4_6 = "Failed requirement.";
                throw new IllegalArgumentException(var4_6.toString());
            }
            $this$all$iv = plain;
            for (var5_10 = 0; var5_10 < $this$all$iv.length(); ++var5_10) {
                it = var6_12 = $this$all$iv.charAt(var5_10);
                if (var6_12 < '\u0080') continue;
                v2 = false;
                break block13;
            }
            v2 = true;
        }
        if (!v2) {
            var4_7 = "El identificador de reproducci\u00f3n debe ser ASCII";
            throw new IllegalArgumentException(var4_7.toString());
        }
        $this$encode_u24lambda_u244 = Mac.getInstance("HmacSHA256");
        $this$encode_u24lambda_u244.init(new SecretKeySpec((byte[])key, "HmacSHA256"));
        v3 = ("kawaii-link-v2:" + salt).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"getBytes(...)");
        digest = $this$encode_u24lambda_u244.doFinal(v3);
        Intrinsics.checkNotNull((Object)digest);
        $this$fold$iv = ArraysKt.take((byte[])digest, (int)4);
        accumulator$iv = 0L;
        key = $this$fold$iv.iterator();
        while (key.hasNext()) {
            element$iv = key.next();
            var13_17 = ((Number)element$iv).byteValue();
            var14_19 = accumulator$iv;
            accumulator$iv = var14_19 << 8 | (long)byte & 255L;
        }
        seed = accumulator$iv;
        reversed = StringsKt.reversed((CharSequence)plain).toString();
        left = 0;
        right = StringsKt.getLastIndex((CharSequence)reversed);
        key = new StringBuilder();
        $this$encode_u24lambda_u246 = key;
        var14_20 = reversed.length();
        for (var15_21 = 0; var15_21 < var14_20; ++var15_21) {
            index = var15_21;
            if (((long)index + seed) % 2L == 0L) {
                index = left;
                left = index + 1;
                v4 = reversed.charAt(index);
            } else {
                index = right;
                right = index + -1;
                v4 = reversed.charAt(index);
            }
            $this$encode_u24lambda_u246.append(v4);
        }
        woven = key.toString();
        rotation = ((CharSequence)woven).length() == 0 != false ? 0 : (int)(seed % (long)woven.length());
        v5 = (StringsKt.drop((String)woven, (int)rotation) + StringsKt.take((String)woven, (int)var1_3)).toCharArray();
        Intrinsics.checkNotNullExpressionValue((Object)v5, (String)"toCharArray(...)");
        mixedChars = v5;
        state = seed == 0L ? 2654435769L : seed;
        for (index = ArraysKt.getLastIndex((char[])mixedChars); index > 0; --index) {
            v6 = state;
            state = (v6 ^ v6 << 13) & 0xFFFFFFFFL;
            state = (state ^ state >>> 17) & 0xFFFFFFFFL;
            state = (state ^ state << 5) & 0xFFFFFFFFL;
            other = (int)(state % (long)(index + 1));
            temporary = mixedChars[index];
            mixedChars[index] = mixedChars[other];
            mixedChars[other] = var0_1;
        }
        mixed = StringsKt.concatToString((char[])var3_9);
        middle = mixed.length() / 2;
        return "kp2:" + salt.charAt(0) + StringsKt.take((String)mixed, (int)middle) + salt.charAt(1) + StringsKt.drop((String)mixed, (int)middle) + var2_4.charAt(2);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static /* synthetic */ String encode$default$f079792(CompactCatalogLink var0, String var1_2, byte[] var2_4, String var3_5, int var4_6) {
        block14: {
            block13: {
                var0 = new StringBuilder();
                $this$encode_u24lambda_u240 = var0;
                for (var4_6 = 0; var4_6 < 3; ++var4_6) {
                    $this$encode_u24lambda_u240.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789".charAt(CompactCatalogLink.random.nextInt(62)));
                }
                var3_5 = var0.toString();
                v0 = var1_2;
                v1 = var2_4;
                var2_4 = var3_5;
                var1_2 = v1;
                var0 = v0;
                Intrinsics.checkNotNullParameter((Object)v0, (String)"plain");
                Intrinsics.checkNotNullParameter((Object)var1_2, (String)"key");
                Intrinsics.checkNotNullParameter((Object)var2_4, (String)"salt");
                if (!(((Object)var1_2).length == 32)) {
                    var12_8 = "Failed requirement.";
                    throw new IllegalArgumentException(var12_8.toString());
                }
                if (var2_4.length() != 3) ** GOTO lbl-1000
                var3_5 = (CharSequence)var2_4;
                for (var13_12 = 0; var13_12 < var3_5.length(); ++var13_12) {
                    var4_6 = var3_5.charAt(var13_12);
                    if (StringsKt.contains$default((CharSequence)"ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789", (char)var5_14, (boolean)false, (int)2, null)) continue;
                    v2 = false;
                    break block13;
                }
                v2 = true;
            }
            if (v2) {
                v3 = true;
            } else lbl-1000:
            // 2 sources

            {
                v3 = false;
            }
            if (!v3) {
                var12_9 = "Failed requirement.";
                throw new IllegalArgumentException(var12_9.toString());
            }
            var3_5 = (CharSequence)var0;
            for (var13_12 = 0; var13_12 < var3_5.length(); ++var13_12) {
                var4_6 = var3_5.charAt(var13_12);
                if (var5_14 < 128) continue;
                v4 = false;
                break block14;
            }
            v4 = true;
        }
        if (!v4) {
            var12_10 = "El identificador de reproducci\u00f3n debe ser ASCII";
            throw new IllegalArgumentException(var12_10.toString());
        }
        var13_13 = Mac.getInstance("HmacSHA256");
        var13_13.init(new SecretKeySpec((byte[])var1_2, "HmacSHA256"));
        v5 = ("kawaii-link-v2:" + (String)var2_4).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue((Object)v5, (String)"getBytes(...)");
        v6 = var13_13.doFinal(v5);
        var3_5 = v6;
        Intrinsics.checkNotNull((Object)v6);
        var4_7 = ArraysKt.take((byte[])var3_5, (int)4);
        var17_15 = 0L;
        var1_2 = var4_7.iterator();
        while (var1_2.hasNext()) {
            var3_5 = var1_2.next();
            var21_17 = ((Number)var3_5).byteValue();
            var22_19 = var17_15;
            var17_15 = var22_19 << 8 | (long)var21_17 & 255L;
        }
        var12_11 = var17_15;
        var4_7 = StringsKt.reversed((CharSequence)((CharSequence)var0)).toString();
        var5_14 = 0;
        var0_1 /* !! */  = StringsKt.getLastIndex((CharSequence)((CharSequence)var4_7));
        var3_5 = var1_2 = new StringBuilder();
        var22_20 = var4_7.length();
        for (var23_21 = 0; var23_21 < var22_20; ++var23_21) {
            var6_23 = var23_21;
            if (((long)var6_23 + var12_11) % 2L == 0L) {
                v7 = var5_14;
                var6_23 = v7;
                var5_14 = v7 + '\u0001';
                v8 = var4_7.charAt(var6_23);
            } else {
                var6_23 = var0_1 /* !! */ ;
                var0_1 /* !! */  = var6_23 + -1;
                v8 = var4_7.charAt(var6_23);
            }
            var3_5.append(v8);
        }
        var17_16 = var1_2.toString();
        var1_3 = ((CharSequence)var17_16).length() == 0 != false ? 0 : (int)(var12_11 % (long)var17_16.length());
        v9 = (StringsKt.drop((String)var17_16, (int)var1_3) + StringsKt.take((String)var17_16, (int)var1_3)).toCharArray();
        Intrinsics.checkNotNullExpressionValue((Object)v9, (String)"toCharArray(...)");
        var3_5 = v9;
        var21_18 = var12_11 == 0L ? 2654435769L : var12_11;
        for (var23_21 = ArraysKt.getLastIndex((char[])var3_5); var23_21 > 0; --var23_21) {
            v10 = var21_18;
            var21_18 = (v10 ^ v10 << 13) & 0xFFFFFFFFL;
            var21_18 = (var21_18 ^ var21_18 >>> 17) & 0xFFFFFFFFL;
            var21_18 = (var21_18 ^ var21_18 << 5) & 0xFFFFFFFFL;
            var6_23 = (int)(var21_18 % (long)(var23_21 + 1));
            var0_1 /* !! */  = (int)var3_5[var23_21];
            var3_5[var23_21] = var3_5[var6_23];
            var3_5[var6_23] = var0_1 /* !! */ ;
        }
        var23_22 = StringsKt.concatToString((char[])var3_5);
        var6_23 = var23_22.length() / 2;
        return "kp2:" + var2_4.charAt(0) + StringsKt.take((String)var23_22, (int)var6_23) + var2_4.charAt(1) + StringsKt.drop((String)var23_22, (int)var6_23) + var2_4.charAt(2);
    }
}

