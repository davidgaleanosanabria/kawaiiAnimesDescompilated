package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.PremiumDevice;
import com.darkdeveloper.kawaiianimes.domain.model.PremiumSessionStatus;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AuthViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/AuthUiState.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\b\n\u0002\b&\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0007HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fHÆ\u0003J\u000f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050\u0012HÆ\u0003J\t\u00103\u001a\u00020\u0014HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\u008b\u0001\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0003HÆ\u0001J\u0014\u00106\u001a\u00020\u00032\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00108\u001a\u00020\u0014HÖ\u0081\u0004J\n\u00109\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0018R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001aR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0012¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0018Ê\u0001\f\b;\u0012\b\b<\u0012\u0004\b\u0003\u0010\u0000¨\u0006:"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthUiState;", "", "isLoading", "", "error", "", "recoveryStep", "Lcom/darkdeveloper/kawaiianimes/ui/auth/RecoveryStep;", "navigationTarget", "Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthNavEvent;", "premiumLoginPrompt", "premiumLoginStatus", "Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumSessionStatus;", "premiumLoginError", "loginDevices", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumDevice;", "selectedLoginDevices", "", "requiredReplacements", "", "loginNetworkNotice", "<init>", "(ZLjava/lang/String;Lcom/darkdeveloper/kawaiianimes/ui/auth/RecoveryStep;Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthNavEvent;ZLcom/darkdeveloper/kawaiianimes/domain/model/PremiumSessionStatus;Ljava/lang/String;Ljava/util/List;Ljava/util/Set;IZ)V", "()Z", "getError", "()Ljava/lang/String;", "getRecoveryStep", "()Lcom/darkdeveloper/kawaiianimes/ui/auth/RecoveryStep;", "getNavigationTarget", "()Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthNavEvent;", "getPremiumLoginPrompt", "getPremiumLoginStatus", "()Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumSessionStatus;", "getPremiumLoginError", "getLoginDevices", "()Ljava/util/List;", "getSelectedLoginDevices", "()Ljava/util/Set;", "getRequiredReplacements", "()I", "getLoginNetworkNotice", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class AuthUiState {
    private final boolean isLoading;
    private final String error;
    private final RecoveryStep recoveryStep;
    private final AuthNavEvent navigationTarget;
    private final boolean premiumLoginPrompt;
    private final PremiumSessionStatus premiumLoginStatus;
    private final String premiumLoginError;
    private final List<PremiumDevice> loginDevices;
    private final Set<String> selectedLoginDevices;
    private final int requiredReplacements;
    private final boolean loginNetworkNotice;

    @JvmField
    public static final int $stable = PremiumSessionStatus.$stable;

    private boolean component1() {
        return this.isLoading;
    }

    private String component2() {
        return this.error;
    }

    private RecoveryStep component3() {
        return this.recoveryStep;
    }

    private AuthNavEvent component4() {
        return this.navigationTarget;
    }

    private boolean component5() {
        return this.premiumLoginPrompt;
    }

    private PremiumSessionStatus component6() {
        return this.premiumLoginStatus;
    }

    private String component7() {
        return this.premiumLoginError;
    }

    private List<PremiumDevice> component8() {
        return this.loginDevices;
    }

    private Set<String> component9() {
        return this.selectedLoginDevices;
    }

    private int component10() {
        return this.requiredReplacements;
    }

    private boolean component11() {
        return this.loginNetworkNotice;
    }

    private static AuthUiState copy(boolean isLoading, String error, RecoveryStep recoveryStep, AuthNavEvent navigationTarget, boolean premiumLoginPrompt, PremiumSessionStatus premiumLoginStatus, String premiumLoginError, List<PremiumDevice> loginDevices, Set<String> selectedLoginDevices, int requiredReplacements, boolean loginNetworkNotice) {
        Intrinsics.checkNotNullParameter(recoveryStep, "recoveryStep");
        Intrinsics.checkNotNullParameter(loginDevices, "loginDevices");
        Intrinsics.checkNotNullParameter(selectedLoginDevices, "selectedLoginDevices");
        return new AuthUiState(isLoading, error, recoveryStep, navigationTarget, premiumLoginPrompt, premiumLoginStatus, premiumLoginError, loginDevices, selectedLoginDevices, requiredReplacements, loginNetworkNotice);
    }

    public final String toString() {
        return "AuthUiState(isLoading=" + this.isLoading + ", error=" + this.error + ", recoveryStep=" + this.recoveryStep + ", navigationTarget=" + this.navigationTarget + ", premiumLoginPrompt=" + this.premiumLoginPrompt + ", premiumLoginStatus=" + this.premiumLoginStatus + ", premiumLoginError=" + this.premiumLoginError + ", loginDevices=" + this.loginDevices + ", selectedLoginDevices=" + this.selectedLoginDevices + ", requiredReplacements=" + this.requiredReplacements + ", loginNetworkNotice=" + this.loginNetworkNotice + ")";
    }

    public final int hashCode() {
        return (((((((((((((((((((Boolean.hashCode(this.isLoading) * 31) + (this.error == null ? 0 : this.error.hashCode())) * 31) + this.recoveryStep.hashCode()) * 31) + (this.navigationTarget == null ? 0 : this.navigationTarget.hashCode())) * 31) + Boolean.hashCode(this.premiumLoginPrompt)) * 31) + (this.premiumLoginStatus == null ? 0 : this.premiumLoginStatus.hashCode())) * 31) + (this.premiumLoginError == null ? 0 : this.premiumLoginError.hashCode())) * 31) + this.loginDevices.hashCode()) * 31) + this.selectedLoginDevices.hashCode()) * 31) + Integer.hashCode(this.requiredReplacements)) * 31) + Boolean.hashCode(this.loginNetworkNotice);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AuthUiState)) {
            return false;
        }
        AuthUiState authUiState = (AuthUiState) other;
        return this.isLoading == authUiState.isLoading && Intrinsics.areEqual(this.error, authUiState.error) && this.recoveryStep == authUiState.recoveryStep && Intrinsics.areEqual(this.navigationTarget, authUiState.navigationTarget) && this.premiumLoginPrompt == authUiState.premiumLoginPrompt && Intrinsics.areEqual(this.premiumLoginStatus, authUiState.premiumLoginStatus) && Intrinsics.areEqual(this.premiumLoginError, authUiState.premiumLoginError) && Intrinsics.areEqual(this.loginDevices, authUiState.loginDevices) && Intrinsics.areEqual(this.selectedLoginDevices, authUiState.selectedLoginDevices) && this.requiredReplacements == authUiState.requiredReplacements && this.loginNetworkNotice == authUiState.loginNetworkNotice;
    }

    public AuthUiState() {
        this(false, null, null, null, false, null, null, null, null, 0, false, 2047);
    }

    private AuthUiState(boolean isLoading, String error, RecoveryStep recoveryStep, AuthNavEvent navigationTarget, boolean premiumLoginPrompt, PremiumSessionStatus premiumLoginStatus, String premiumLoginError, List<PremiumDevice> list, Set<String> set, int requiredReplacements, boolean loginNetworkNotice) {
        Intrinsics.checkNotNullParameter(recoveryStep, "recoveryStep");
        Intrinsics.checkNotNullParameter(list, "loginDevices");
        Intrinsics.checkNotNullParameter(set, "selectedLoginDevices");
        this.isLoading = isLoading;
        this.error = error;
        this.recoveryStep = recoveryStep;
        this.navigationTarget = navigationTarget;
        this.premiumLoginPrompt = premiumLoginPrompt;
        this.premiumLoginStatus = premiumLoginStatus;
        this.premiumLoginError = premiumLoginError;
        this.loginDevices = list;
        this.selectedLoginDevices = set;
        this.requiredReplacements = requiredReplacements;
        this.loginNetworkNotice = loginNetworkNotice;
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public final String getError() {
        return this.error;
    }

    public /* synthetic */ AuthUiState(boolean z, String str, RecoveryStep recoveryStep, AuthNavEvent authNavEvent, boolean z2, PremiumSessionStatus premiumSessionStatus, String str2, List list, Set set, int i, boolean z3, int i2) {
        this(false, null, RecoveryStep.EMAIL, null, false, null, null, CollectionsKt.emptyList(), SetsKt.emptySet(), 1, false);
    }

    public final RecoveryStep getRecoveryStep() {
        return this.recoveryStep;
    }

    public final AuthNavEvent getNavigationTarget() {
        return this.navigationTarget;
    }

    public final boolean getPremiumLoginPrompt() {
        return this.premiumLoginPrompt;
    }

    public final PremiumSessionStatus getPremiumLoginStatus() {
        return this.premiumLoginStatus;
    }

    public final String getPremiumLoginError() {
        return this.premiumLoginError;
    }

    public final List<PremiumDevice> getLoginDevices() {
        return this.loginDevices;
    }

    public final Set<String> getSelectedLoginDevices() {
        return this.selectedLoginDevices;
    }

    public final int getRequiredReplacements() {
        return this.requiredReplacements;
    }

    public final boolean getLoginNetworkNotice() {
        return this.loginNetworkNotice;
    }

    public static /* synthetic */ AuthUiState copy$default$165b62d1(AuthUiState authUiState, boolean z, String str, RecoveryStep recoveryStep, AuthNavEvent authNavEvent, boolean z2, PremiumSessionStatus premiumSessionStatus, String str2, List list, Set set, int i, boolean z3, int i2) {
        if ((i2 & 1) != 0) {
            z = authUiState.isLoading;
        }
        if ((i2 & 2) != 0) {
            str = authUiState.error;
        }
        if ((i2 & 4) != 0) {
            recoveryStep = authUiState.recoveryStep;
        }
        if ((i2 & 8) != 0) {
            authNavEvent = authUiState.navigationTarget;
        }
        if ((i2 & 16) != 0) {
            z2 = authUiState.premiumLoginPrompt;
        }
        if ((i2 & 32) != 0) {
            premiumSessionStatus = authUiState.premiumLoginStatus;
        }
        if ((i2 & 64) != 0) {
            str2 = authUiState.premiumLoginError;
        }
        if ((i2 & 128) != 0) {
            list = authUiState.loginDevices;
        }
        if ((i2 & 256) != 0) {
            set = authUiState.selectedLoginDevices;
        }
        if ((i2 & 512) != 0) {
            i = authUiState.requiredReplacements;
        }
        if ((i2 & 1024) != 0) {
            z3 = authUiState.loginNetworkNotice;
        }
        RecoveryStep recoveryStep2 = recoveryStep;
        List list2 = list;
        Set set2 = set;
        Intrinsics.checkNotNullParameter(recoveryStep2, "recoveryStep");
        Intrinsics.checkNotNullParameter(list2, "loginDevices");
        Intrinsics.checkNotNullParameter(set2, "selectedLoginDevices");
        return new AuthUiState(z, str, recoveryStep2, authNavEvent, z2, premiumSessionStatus, str2, list2, set2, i, z3);
    }
}
