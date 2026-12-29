/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.time.Clock$System
 */
package com.darkdeveloper.kawaiianimes.ui.home;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.time.Clock;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0006H\u00c6\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0014\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017H\u00d6\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\b\u000f\u0010\n\u00ca\u0001\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u001a"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/home/RefreshOutcome;", "", "catalogOk", "", "accountOk", "completedAtMs", "", "<init>", "(ZZJ)V", "getCatalogOk", "()Z", "getAccountOk", "getCompletedAtMs", "()J", "success", "getSuccess", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class RefreshOutcome {
    private final boolean catalogOk;
    private final boolean accountOk;
    private final long completedAtMs;
    @JvmField
    public static final int $stable;

    /*
     * WARNING - void declaration
     */
    private RefreshOutcome(boolean catalogOk, boolean accountOk, long completedAtMs) {
        void var3_3;
        void var2_2;
        void var1_1;
        this.catalogOk = var1_1;
        this.accountOk = var2_2;
        this.completedAtMs = var3_3;
    }

    public /* synthetic */ RefreshOutcome(boolean bl, boolean bl2, long l, int n) {
        l = Clock.System.INSTANCE.now().toEpochMilliseconds();
        this(bl, bl2, l);
    }

    public final boolean getCatalogOk() {
        return this.catalogOk;
    }

    public final boolean getAccountOk() {
        return this.accountOk;
    }

    public final long getCompletedAtMs() {
        return this.completedAtMs;
    }

    public final boolean getSuccess() {
        return this.catalogOk && this.accountOk;
    }

    private boolean component1() {
        return this.catalogOk;
    }

    private boolean component2() {
        return this.accountOk;
    }

    private long component3() {
        return this.completedAtMs;
    }

    /*
     * WARNING - void declaration
     */
    private static RefreshOutcome copy(boolean catalogOk, boolean accountOk, long completedAtMs) {
        void var2_2;
        void var1_1;
        boolean bl;
        return new RefreshOutcome(bl, (boolean)var1_1, (long)var2_2);
    }

    private static /* synthetic */ RefreshOutcome copy$default$46f6c992(RefreshOutcome refreshOutcome, boolean bl, boolean bl2, long l, int n) {
        if ((n & 1) != 0) {
            bl = refreshOutcome.catalogOk;
        }
        if ((n & 2) != 0) {
            bl2 = refreshOutcome.accountOk;
        }
        if ((n & 4) != 0) {
            l = refreshOutcome.completedAtMs;
        }
        boolean bl3 = bl;
        long l2 = l;
        bl = bl2;
        boolean bl4 = bl3;
        return new RefreshOutcome(bl4, bl, l2);
    }

    public final String toString() {
        return "RefreshOutcome(catalogOk=" + this.catalogOk + ", accountOk=" + this.accountOk + ", completedAtMs=" + this.completedAtMs + ")";
    }

    public final int hashCode() {
        int n = Boolean.hashCode(this.catalogOk);
        n = n * 31 + Boolean.hashCode(this.accountOk);
        n = n * 31 + Long.hashCode(this.completedAtMs);
        return n;
    }

    public final boolean equals(Object other) {
        RefreshOutcome refreshOutcome;
        if (this == other) {
            return true;
        }
        if (!(other instanceof RefreshOutcome)) {
            return false;
        }
        refreshOutcome = refreshOutcome;
        if (this.catalogOk != refreshOutcome.catalogOk) {
            return false;
        }
        if (this.accountOk != refreshOutcome.accountOk) {
            return false;
        }
        return this.completedAtMs == refreshOutcome.completedAtMs;
    }
}

