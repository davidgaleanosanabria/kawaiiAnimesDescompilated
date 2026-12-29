package com.darkdeveloper.kawaiianimes.data.security;

import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: PremiumEntitlementManager.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementAuthorizer.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0006\u001a\u00020\u0004H&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0005¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementAuthorizer;", "", "isPremium", "Lkotlinx/coroutines/flow/StateFlow;", "", "()Lkotlinx/coroutines/flow/StateFlow;", "hasValidEntitlement", "KawaiiAnimesKMP:composeApp"})
public interface PremiumEntitlementAuthorizer {
    StateFlow<Boolean> isPremium();

    boolean hasValidEntitlement();
}
