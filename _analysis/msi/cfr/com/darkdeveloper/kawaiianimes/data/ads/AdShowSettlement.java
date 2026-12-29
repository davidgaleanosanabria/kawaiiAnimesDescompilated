/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.data.ads;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.ads.AdFailure;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001BM\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00126\u0010\u0005\u001a2\u0012\u0013\u0012\u00110\u0007\u00a2\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b\u00a2\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00040\u0006\u00a2\u0006\u0004\b\r\u0010\u000eJ\u0006\u0010\u0010\u001a\u00020\u0004J\u000e\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0007J\u0006\u0010\u0013\u001a\u00020\u0004J\u0010\u0010\u0014\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R>\u0010\u0005\u001a2\u0012\u0013\u0012\u00110\u0007\u00a2\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b\u00a2\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00040\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u0015"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/ads/AdShowSettlement;", "", "onRewardEarned", "Lkotlin/Function0;", "", "onFinished", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "rewarded", "Lcom/darkdeveloper/kawaiianimes/data/ads/AdFailure;", "failure", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)V", "finished", "reward", "complete", "completed", "fail", "finish", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class AdShowSettlement {
    private final Function0<Unit> onRewardEarned;
    private final Function2<Boolean, AdFailure, Unit> onFinished;
    private boolean rewarded;
    private boolean finished;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    private AdShowSettlement(Function0<Unit> onRewardEarned, Function2<? super Boolean, ? super AdFailure, Unit> onFinished) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(onRewardEarned, (String)"onRewardEarned");
        Intrinsics.checkNotNullParameter(onFinished, (String)"onFinished");
        this.onRewardEarned = var1_1;
        this.onFinished = var2_2;
    }

    private void reward() {
        if (this.finished || this.rewarded) {
            return;
        }
        this.rewarded = true;
        this.onRewardEarned.invoke();
    }

    /*
     * WARNING - void declaration
     */
    private void complete(boolean completed) {
        if (this.finished) {
            return;
        }
        try {
            void var1_1;
            if (var1_1 != false) {
                AdShowSettlement adShowSettlement = this;
                if (!adShowSettlement.finished) {
                    if (adShowSettlement.rewarded) {
                    } else {
                        adShowSettlement.rewarded = true;
                        adShowSettlement.onRewardEarned.invoke();
                    }
                }
            }
            return;
        }
        finally {
            this.finish(AdFailure.SKIPPED);
        }
    }

    private void fail() {
        this.finish(AdFailure.SHOW);
    }

    /*
     * WARNING - void declaration
     */
    private final void finish(AdFailure failure2) {
        void var1_1;
        if (this.finished) {
            return;
        }
        this.finished = true;
        this.onFinished.invoke((Object)this.rewarded, (Object)var1_1);
    }
}

