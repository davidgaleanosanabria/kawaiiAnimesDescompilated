package com.darkdeveloper.kawaiianimes.data.security;

import kotlin.Metadata;
import kotlin.UByte;
import kotlin.collections.ArraysKt;
import kotlin.text.StringsKt;
import kotlin.text.UStringsKt;

/* JADX INFO: compiled from: PremiumEntitlementVerifier.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementVerifierKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\u001a\f\u0010\u0006\u001a\u00020\u0003*\u00020\u0007H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0003X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0003X\u0080T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"PREMIUM_ENTITLEMENT_PROTOCOL", "", "PREMIUM_ENTITLEMENT_ISSUER", "", "PREMIUM_ENTITLEMENT_AUDIENCE", "PREMIUM_ENTITLEMENT_KEY_ID", "toHex", "", "KawaiiAnimesKMP:composeApp"})
public final class PremiumEntitlementVerifierKt {
    private static int PREMIUM_ENTITLEMENT_PROTOCOL = 27;
    private static String PREMIUM_ENTITLEMENT_ISSUER = "kawaii-animes-api-v3";
    private static String PREMIUM_ENTITLEMENT_AUDIENCE = "kawaii-animes-app";
    private static String PREMIUM_ENTITLEMENT_KEY_ID = "v3-2026-01";

    private static final String toHex(byte[] $this$toHex) {
        return ArraysKt.joinToString$default($this$toHex, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (v0) -> {
            return toHex$lambda$0(v0);
        }, 30, (Object) null);
    }

    private static final CharSequence toHex$lambda$0(byte b) {
        return StringsKt.padStart(UStringsKt.toString-LxnNnR4(UByte.constructor-impl(b), 16), 2, '0');
    }
}
