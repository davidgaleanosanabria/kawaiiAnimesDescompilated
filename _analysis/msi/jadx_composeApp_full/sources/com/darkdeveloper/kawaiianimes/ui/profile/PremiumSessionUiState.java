package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.PremiumSessionStatus;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProfileViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/PremiumSessionUiState.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0007HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fÊ\u0001\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0019"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/profile/PremiumSessionUiState;", "", "status", "Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumSessionStatus;", "loading", "", "error", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumSessionStatus;ZLjava/lang/String;)V", "getStatus", "()Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumSessionStatus;", "getLoading", "()Z", "getError", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class PremiumSessionUiState {
    private final PremiumSessionStatus status;
    private final boolean loading;
    private final String error;

    @JvmField
    public static final int $stable = PremiumSessionStatus.$stable;

    private PremiumSessionStatus component1() {
        return this.status;
    }

    private boolean component2() {
        return this.loading;
    }

    private String component3() {
        return this.error;
    }

    private static PremiumSessionUiState copy(PremiumSessionStatus status, boolean loading, String error) {
        return new PremiumSessionUiState(status, loading, error);
    }

    public final String toString() {
        return "PremiumSessionUiState(status=" + this.status + ", loading=" + this.loading + ", error=" + this.error + ")";
    }

    public final int hashCode() {
        return ((((this.status == null ? 0 : this.status.hashCode()) * 31) + Boolean.hashCode(this.loading)) * 31) + (this.error == null ? 0 : this.error.hashCode());
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremiumSessionUiState)) {
            return false;
        }
        PremiumSessionUiState premiumSessionUiState = (PremiumSessionUiState) other;
        return Intrinsics.areEqual(this.status, premiumSessionUiState.status) && this.loading == premiumSessionUiState.loading && Intrinsics.areEqual(this.error, premiumSessionUiState.error);
    }

    public PremiumSessionUiState() {
        this(null, false, null, 7);
    }

    private PremiumSessionUiState(PremiumSessionStatus status, boolean loading, String error) {
        this.status = status;
        this.loading = loading;
        this.error = error;
    }

    public /* synthetic */ PremiumSessionUiState(PremiumSessionStatus premiumSessionStatus, boolean z, String str, int i) {
        this((i & 1) != 0 ? null : premiumSessionStatus, false, null);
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

    public static /* synthetic */ PremiumSessionUiState copy$default$f98b6b6(PremiumSessionUiState premiumSessionUiState, PremiumSessionStatus premiumSessionStatus, boolean z, String str, int i) {
        return new PremiumSessionUiState(premiumSessionUiState.status, z, str);
    }
}
