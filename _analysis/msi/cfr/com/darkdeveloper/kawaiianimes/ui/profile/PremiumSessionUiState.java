/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.PremiumSessionStatus;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J+\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001J\u0014\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017H\u00d6\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0007H\u00d6\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00ca\u0001\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u0019"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/profile/PremiumSessionUiState;", "", "status", "Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumSessionStatus;", "loading", "", "error", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumSessionStatus;ZLjava/lang/String;)V", "getStatus", "()Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumSessionStatus;", "getLoading", "()Z", "getError", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class PremiumSessionUiState {
    private final PremiumSessionStatus status;
    private final boolean loading;
    private final String error;
    @JvmField
    public static final int $stable = PremiumSessionStatus.$stable;

    /*
     * WARNING - void declaration
     */
    private PremiumSessionUiState(PremiumSessionStatus status, boolean loading, String error) {
        void var3_3;
        void var2_2;
        void var1_1;
        this.status = var1_1;
        this.loading = var2_2;
        this.error = var3_3;
    }

    public /* synthetic */ PremiumSessionUiState(PremiumSessionStatus premiumSessionStatus, boolean bl, String string2, int n) {
        if ((n & 1) != 0) {
            premiumSessionStatus = null;
        }
        this(premiumSessionStatus, false, null);
    }

    public final PremiumSessionStatus getStatus() {
        return this.status;
    }

    public final boolean getLoading() {
        return this.loading;
    }

    public final String getError() {
        return this.error;
    }

    private PremiumSessionStatus component1() {
        return this.status;
    }

    private boolean component2() {
        return this.loading;
    }

    private String component3() {
        return this.error;
    }

    /*
     * WARNING - void declaration
     */
    private static PremiumSessionUiState copy(PremiumSessionStatus status, boolean loading, String error) {
        void var2_2;
        void var1_1;
        PremiumSessionStatus premiumSessionStatus;
        return new PremiumSessionUiState(premiumSessionStatus, (boolean)var1_1, (String)var2_2);
    }

    public static /* synthetic */ PremiumSessionUiState copy$default$f98b6b6(PremiumSessionUiState object, PremiumSessionStatus premiumSessionStatus, boolean bl, String string2, int n) {
        premiumSessionStatus = ((PremiumSessionUiState)object).status;
        String string3 = string2;
        boolean bl2 = bl;
        object = premiumSessionStatus;
        return new PremiumSessionUiState((PremiumSessionStatus)object, bl2, string3);
    }

    public final String toString() {
        return "PremiumSessionUiState(status=" + this.status + ", loading=" + this.loading + ", error=" + this.error + ")";
    }

    public final int hashCode() {
        int n = this.status == null ? 0 : this.status.hashCode();
        n = n * 31 + Boolean.hashCode(this.loading);
        n = n * 31 + (this.error == null ? 0 : this.error.hashCode());
        return n;
    }

    public final boolean equals(Object other) {
        PremiumSessionUiState premiumSessionUiState;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremiumSessionUiState)) {
            return false;
        }
        premiumSessionUiState = premiumSessionUiState;
        if (!Intrinsics.areEqual((Object)this.status, (Object)premiumSessionUiState.status)) {
            return false;
        }
        if (this.loading != premiumSessionUiState.loading) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.error, (Object)premiumSessionUiState.error);
    }

    public PremiumSessionUiState() {
        this(null, false, null, 7);
    }
}

