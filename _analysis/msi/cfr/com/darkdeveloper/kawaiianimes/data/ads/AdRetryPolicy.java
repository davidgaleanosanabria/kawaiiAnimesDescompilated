/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.data.ads;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.ads.AdFailure;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005J\u0016\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0010"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/ads/AdRetryPolicy;", "", "<init>", "()V", "MOBILE_MAX_ATTEMPTS", "", "TV_MAX_ATTEMPTS", "maxAttempts", "isTelevision", "", "shouldRetry", "failedAttempts", "isRetryableLoadFailure", "failure", "Lcom/darkdeveloper/kawaiianimes/data/ads/AdFailure;", "wasShowing", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class AdRetryPolicy {
    public static final AdRetryPolicy INSTANCE = new AdRetryPolicy();
    private static int MOBILE_MAX_ATTEMPTS = 5;
    private static int TV_MAX_ATTEMPTS = 1;
    @JvmField
    private static int $stable;

    private AdRetryPolicy() {
    }

    private static int maxAttempts(boolean isTelevision) {
        if (isTelevision) {
            return 1;
        }
        return 5;
    }

    /*
     * WARNING - void declaration
     */
    public static boolean shouldRetry(int failedAttempts, int maxAttempts) {
        void var1_1;
        return failedAttempts < var1_1;
    }

    /*
     * WARNING - void declaration
     */
    public static boolean isRetryableLoadFailure(AdFailure failure2, boolean wasShowing) {
        void var1_1;
        AdFailure adFailure;
        Intrinsics.checkNotNullParameter((Object)((Object)failure2), (String)"failure");
        return adFailure == AdFailure.LOAD && var1_1 == false;
    }
}

