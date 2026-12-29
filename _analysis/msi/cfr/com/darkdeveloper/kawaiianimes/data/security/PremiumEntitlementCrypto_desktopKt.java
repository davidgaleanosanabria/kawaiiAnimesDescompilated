/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.data.security;

import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u0016\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\u001a\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0000\u001a\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"PREMIUM_PUBLIC_KEY_DER_BASE64", "", "verifyPremiumEntitlementSignature", "", "signedContent", "", "signature", "premiumEntitlementSha256", "value", "KawaiiAnimesKMP:composeApp"})
public final class PremiumEntitlementCrypto_desktopKt {
    private static final String PREMIUM_PUBLIC_KEY_DER_BASE64 = "MIIBojANBgkqhkiG9w0BAQEFAAOCAY8AMIIBigKCAYEAwKEmtT+xV5P2jitjv5EoBAiP+HgO4g/N7u1ic96psDeTy5ffNPNghB0KWnz3IMG4I0tFDBgZS5ulzSFmzMsPSAZgTDQbQr9kbiW/Or+BtYn8bDuzL0F2IDCiZjiCKwmYXNa5m19KRtD76ntPaWt5cBW9IK6/0AeVUCTRiiayQwX3+8NtNwUi/RSJ2/tliThgrkit73U+u/W1WvpRjXOSCBcPVEGuZ2raDeka0qpWCZTu9eRCU0A04fli0POFlhY4zFYvgQmL5hspHiasBv154sKXbGqvXs/69ZmuCJmx76dFD01RsxV+zTHXyCHLg7oGoXkivSf5xdeWay5aqjC4MWmTPmc90J5jpH8Q+z5QeLIz5T0zVTwfp56iUwnPaPzjwXHcloVtsFYFLI26BKkoZb1yK3bNCZV4szkNEhJ1XHRL8+rxVZv0T7qoU950pysqHZPpW2P43VuBlUW9twNDleanwCilao2J+LldGndaHHh9v2Jt81U7AHQPbKmSL1W9AgMBAAE=";

    /*
     * WARNING - void declaration
     */
    public static final boolean verifyPremiumEntitlementSignature(byte[] signedContent, byte[] signature) {
        Object object;
        Boolean bl;
        Intrinsics.checkNotNullParameter((Object)signedContent, (String)"signedContent");
        Intrinsics.checkNotNullParameter((Object)signature, (String)"signature");
        try {
            void var1_1;
            void var3_4;
            PublicKey publicKey = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.getDecoder().decode(PREMIUM_PUBLIC_KEY_DER_BASE64)));
            Signature $this$verifyPremiumEntitlementSignature_u24lambda_u240_u240 = Signature.getInstance("SHA256withRSA");
            $this$verifyPremiumEntitlementSignature_u24lambda_u240_u240.initVerify((PublicKey)((Object)bl));
            $this$verifyPremiumEntitlementSignature_u24lambda_u240_u240.update((byte[])object);
            object = Result.constructor-impl((Object)var3_4.verify((byte[])var1_1));
        }
        catch (Throwable throwable) {
            object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
        }
        bl = Boolean.FALSE;
        return (Boolean)(Result.isFailure-impl((Object)object) ? bl : (Object)object);
    }

    public static final byte[] premiumEntitlementSha256(byte[] value) {
        byte[] byArray;
        Intrinsics.checkNotNullParameter((Object)value, (String)"value");
        byte[] byArray2 = MessageDigest.getInstance("SHA-256").digest(byArray);
        Intrinsics.checkNotNullExpressionValue((Object)byArray2, (String)"digest(...)");
        return byArray2;
    }
}

