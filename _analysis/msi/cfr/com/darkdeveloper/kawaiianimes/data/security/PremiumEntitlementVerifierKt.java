/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.UByte
 *  kotlin.collections.ArraysKt
 *  kotlin.text.StringsKt
 *  kotlin.text.UStringsKt
 */
package com.darkdeveloper.kawaiianimes.data.security;

import kotlin.Metadata;
import kotlin.UByte;
import kotlin.collections.ArraysKt;
import kotlin.text.StringsKt;
import kotlin.text.UStringsKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u0016\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\u001a\f\u0010\u0006\u001a\u00020\u0003*\u00020\u0007H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0080T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0003X\u0080T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0003X\u0080T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2={"PREMIUM_ENTITLEMENT_PROTOCOL", "", "PREMIUM_ENTITLEMENT_ISSUER", "", "PREMIUM_ENTITLEMENT_AUDIENCE", "PREMIUM_ENTITLEMENT_KEY_ID", "toHex", "", "KawaiiAnimesKMP:composeApp"})
public final class PremiumEntitlementVerifierKt {
    private static int PREMIUM_ENTITLEMENT_PROTOCOL = 27;
    private static String PREMIUM_ENTITLEMENT_ISSUER = "kawaii-animes-api-v3";
    private static String PREMIUM_ENTITLEMENT_AUDIENCE = "kawaii-animes-app";
    private static String PREMIUM_ENTITLEMENT_KEY_ID = "v3-2026-01";

    private static final String toHex(byte[] $this$toHex) {
        return ArraysKt.joinToString$default((byte[])$this$toHex, (CharSequence)"", null, null, (int)0, null, PremiumEntitlementVerifierKt::toHex$lambda$0, (int)30, null);
    }

    private static final CharSequence toHex$lambda$0(byte by) {
        return StringsKt.padStart((String)UStringsKt.toString-LxnNnR4((byte)UByte.constructor-impl((byte)by), (int)16), (int)2, (char)'0');
    }

    public static final /* synthetic */ String access$toHex(byte[] $receiver) {
        byte[] byArray = $receiver;
        return ArraysKt.joinToString$default((byte[])$receiver, (CharSequence)"", null, null, (int)0, null, PremiumEntitlementVerifierKt::toHex$lambda$0, (int)30, null);
    }
}

