package com.darkdeveloper.kawaiianimes.data.security;

import kotlin.Metadata;

/* JADX INFO: compiled from: PremiumTimeReference.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/PremiumTimeReferenceKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"appPremiumTime", "Lcom/darkdeveloper/kawaiianimes/data/security/PremiumTimeReference;", "getAppPremiumTime", "()Lcom/darkdeveloper/kawaiianimes/data/security/PremiumTimeReference;", "KawaiiAnimesKMP:composeApp"})
public final class PremiumTimeReferenceKt {
    private static final PremiumTimeReference appPremiumTime = new PremiumTimeReference(null, 1);

    public static final PremiumTimeReference getAppPremiumTime() {
        return appPremiumTime;
    }
}
