/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.player.extract;

import androidx.compose.runtime.internal.StabilityInferred;
import java.security.Key;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005\u00ca\u0001\f\b\n\u0012\b\b\u000b\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\t"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/extract/AesCrypto;", "", "<init>", "()V", "decryptAesGcm", "", "key", "iv", "ciphertext", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class AesCrypto {
    public static final AesCrypto INSTANCE = new AesCrypto();
    @JvmField
    private static int $stable;

    private AesCrypto() {
    }

    /*
     * WARNING - void declaration
     */
    public static byte[] decryptAesGcm(byte[] key, byte[] iv, byte[] ciphertext) {
        void var2_2;
        void var3_3;
        void var1_1;
        Object object;
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        Intrinsics.checkNotNullParameter((Object)iv, (String)"iv");
        Intrinsics.checkNotNullParameter((Object)ciphertext, (String)"ciphertext");
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        GCMParameterSpec spec = new GCMParameterSpec(128, iv);
        Object secretKey = new SecretKeySpec(key, "AES");
        cipher.init(2, (Key)object, (AlgorithmParameterSpec)var1_1);
        byte[] byArray = var3_3.doFinal((byte[])var2_2);
        Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"doFinal(...)");
        return byArray;
    }
}

