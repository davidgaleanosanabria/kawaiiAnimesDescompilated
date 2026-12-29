package com.darkdeveloper.kawaiianimes.ui.home;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.time.Clock;

/* JADX INFO: compiled from: HomeRefreshBus.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/RefreshOutcome.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\nÊ\u0001\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001a"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/home/RefreshOutcome;", "", "catalogOk", "", "accountOk", "completedAtMs", "", "<init>", "(ZZJ)V", "getCatalogOk", "()Z", "getAccountOk", "getCompletedAtMs", "()J", "success", "getSuccess", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class RefreshOutcome {
    private final boolean catalogOk;
    private final boolean accountOk;
    private final long completedAtMs;

    @JvmField
    public static final int $stable = 0;

    private boolean component1() {
        return this.catalogOk;
    }

    private boolean component2() {
        return this.accountOk;
    }

    private long component3() {
        return this.completedAtMs;
    }

    private static RefreshOutcome copy(boolean catalogOk, boolean accountOk, long completedAtMs) {
        return new RefreshOutcome(catalogOk, accountOk, completedAtMs);
    }

    public final String toString() {
        return "RefreshOutcome(catalogOk=" + this.catalogOk + ", accountOk=" + this.accountOk + ", completedAtMs=" + this.completedAtMs + ")";
    }

    public final int hashCode() {
        return (((Boolean.hashCode(this.catalogOk) * 31) + Boolean.hashCode(this.accountOk)) * 31) + Long.hashCode(this.completedAtMs);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RefreshOutcome)) {
            return false;
        }
        RefreshOutcome refreshOutcome = (RefreshOutcome) other;
        return this.catalogOk == refreshOutcome.catalogOk && this.accountOk == refreshOutcome.accountOk && this.completedAtMs == refreshOutcome.completedAtMs;
    }

    private RefreshOutcome(boolean catalogOk, boolean accountOk, long completedAtMs) {
        this.catalogOk = catalogOk;
        this.accountOk = accountOk;
        this.completedAtMs = completedAtMs;
    }

    public final boolean getCatalogOk() {
        return this.catalogOk;
    }

    public final boolean getAccountOk() {
        return this.accountOk;
    }

    public /* synthetic */ RefreshOutcome(boolean z, boolean z2, long j, int i) {
        this(z, z2, Clock.System.INSTANCE.now().toEpochMilliseconds());
    }

    public final long getCompletedAtMs() {
        return this.completedAtMs;
    }

    public final boolean getSuccess() {
        return this.catalogOk && this.accountOk;
    }

    private static /* synthetic */ RefreshOutcome copy$default$46f6c992(RefreshOutcome refreshOutcome, boolean z, boolean z2, long j, int i) {
        if ((i & 1) != 0) {
            z = refreshOutcome.catalogOk;
        }
        if ((i & 2) != 0) {
            z2 = refreshOutcome.accountOk;
        }
        if ((i & 4) != 0) {
            j = refreshOutcome.completedAtMs;
        }
        return new RefreshOutcome(z, z2, j);
    }
}
