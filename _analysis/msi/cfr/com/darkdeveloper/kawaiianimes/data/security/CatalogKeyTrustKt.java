/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.data.security;

import kotlin.Metadata;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0000\u00a8\u0006\u0004"}, d2={"isTrustedCatalogKeyId", "", "keyId", "", "KawaiiAnimesKMP:composeApp"})
public final class CatalogKeyTrustKt {
    private static boolean isTrustedCatalogKeyId(String keyId) {
        String string2;
        CharSequence charSequence = keyId;
        return !(charSequence == null || StringsKt.isBlank((CharSequence)charSequence)) && !StringsKt.startsWith$default((String)string2, (String)"decoy-", (boolean)false, (int)2, null);
    }
}

