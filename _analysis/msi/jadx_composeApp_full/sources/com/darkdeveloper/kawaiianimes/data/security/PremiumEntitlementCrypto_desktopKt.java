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

/* JADX INFO: compiled from: PremiumEntitlementCrypto.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementCrypto_desktopKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\u001a\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0000\u001a\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"PREMIUM_PUBLIC_KEY_DER_BASE64", "", "verifyPremiumEntitlementSignature", "", "signedContent", "", "signature", "premiumEntitlementSha256", "value", "KawaiiAnimesKMP:composeApp"})
public final class PremiumEntitlementCrypto_desktopKt {
    private static final String PREMIUM_PUBLIC_KEY_DER_BASE64 = "MIIBojANBgkqhkiG9w0BAQEFAAOCAY8AMIIBigKCAYEAwKEmtT+xV5P2jitjv5EoBAiP+HgO4g/N7u1ic96psDeTy5ffNPNghB0KWnz3IMG4I0tFDBgZS5ulzSFmzMsPSAZgTDQbQr9kbiW/Or+BtYn8bDuzL0F2IDCiZjiCKwmYXNa5m19KRtD76ntPaWt5cBW9IK6/0AeVUCTRiiayQwX3+8NtNwUi/RSJ2/tliThgrkit73U+u/W1WvpRjXOSCBcPVEGuZ2raDeka0qpWCZTu9eRCU0A04fli0POFlhY4zFYvgQmL5hspHiasBv154sKXbGqvXs/69ZmuCJmx76dFD01RsxV+zTHXyCHLg7oGoXkivSf5xdeWay5aqjC4MWmTPmc90J5jpH8Q+z5QeLIz5T0zVTwfp56iUwnPaPzjwXHcloVtsFYFLI26BKkoZb1yK3bNCZV4szkNEhJ1XHRL8+rxVZv0T7qoU950pysqHZPpW2P43VuBlUW9twNDleanwCilao2J+LldGndaHHh9v2Jt81U7AHQPbKmSL1W9AgMBAAE=";

    public static final boolean verifyPremiumEntitlementSignature(byte[] signedContent, byte[] signature) {
        Object obj;
        Intrinsics.checkNotNullParameter(signedContent, "signedContent");
        Intrinsics.checkNotNullParameter(signature, "signature");
        try {
            Result.Companion companion = Result.Companion;
            PublicKey publicKey = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.getDecoder().decode(PREMIUM_PUBLIC_KEY_DER_BASE64)));
            Signature $this$verifyPremiumEntitlementSignature_u24lambda_u240_u240 = Signature.getInstance("SHA256withRSA");
            $this$verifyPremiumEntitlementSignature_u24lambda_u240_u240.initVerify(publicKey);
            $this$verifyPremiumEntitlementSignature_u24lambda_u240_u240.update(signedContent);
            obj = Result.constructor-impl(Boolean.valueOf($this$verifyPremiumEntitlementSignature_u24lambda_u240_u240.verify(signature)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return ((Boolean) (Result.isFailure-impl(obj) ? Boolean.FALSE : obj)).booleanValue();
    }

    public static final byte[] premiumEntitlementSha256(byte[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(value);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return bArrDigest;
    }
}
