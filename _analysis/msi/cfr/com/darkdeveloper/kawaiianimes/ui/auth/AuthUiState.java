/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.SetsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.PremiumDevice;
import com.darkdeveloper.kawaiianimes.domain.model.PremiumSessionStatus;
import com.darkdeveloper.kawaiianimes.ui.auth.AuthNavEvent;
import com.darkdeveloper.kawaiianimes.ui.auth.RecoveryStep;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\b\n\u0002\b&\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0016\u0010\u0017J\t\u0010*\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010,\u001a\u00020\u0007H\u00c6\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\t\u0010.\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\fH\u00c6\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u00c6\u0003J\u000f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050\u0012H\u00c6\u0003J\t\u00103\u001a\u00020\u0014H\u00c6\u0003J\t\u00104\u001a\u00020\u0003H\u00c6\u0003J\u008b\u0001\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0003H\u00c6\u0001J\u0014\u00106\u001a\u00020\u00032\b\u00107\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u00108\u001a\u00020\u0014H\u00d6\u0081\u0004J\n\u00109\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0018R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\n\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001aR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0013\u001a\u00020\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0015\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0018\u00ca\u0001\f\b;\u0012\b\b<\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006:"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthUiState;", "", "isLoading", "", "error", "", "recoveryStep", "Lcom/darkdeveloper/kawaiianimes/ui/auth/RecoveryStep;", "navigationTarget", "Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthNavEvent;", "premiumLoginPrompt", "premiumLoginStatus", "Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumSessionStatus;", "premiumLoginError", "loginDevices", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumDevice;", "selectedLoginDevices", "", "requiredReplacements", "", "loginNetworkNotice", "<init>", "(ZLjava/lang/String;Lcom/darkdeveloper/kawaiianimes/ui/auth/RecoveryStep;Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthNavEvent;ZLcom/darkdeveloper/kawaiianimes/domain/model/PremiumSessionStatus;Ljava/lang/String;Ljava/util/List;Ljava/util/Set;IZ)V", "()Z", "getError", "()Ljava/lang/String;", "getRecoveryStep", "()Lcom/darkdeveloper/kawaiianimes/ui/auth/RecoveryStep;", "getNavigationTarget", "()Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthNavEvent;", "getPremiumLoginPrompt", "getPremiumLoginStatus", "()Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumSessionStatus;", "getPremiumLoginError", "getLoginDevices", "()Ljava/util/List;", "getSelectedLoginDevices", "()Ljava/util/Set;", "getRequiredReplacements", "()I", "getLoginNetworkNotice", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class AuthUiState {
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

    /*
     * WARNING - void declaration
     */
    private AuthUiState(boolean isLoading, String error, RecoveryStep recoveryStep, AuthNavEvent navigationTarget, boolean premiumLoginPrompt, PremiumSessionStatus premiumLoginStatus, String premiumLoginError, List<PremiumDevice> loginDevices, Set<String> selectedLoginDevices, int requiredReplacements, boolean loginNetworkNotice) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)((Object)recoveryStep), (String)"recoveryStep");
        Intrinsics.checkNotNullParameter(loginDevices, (String)"loginDevices");
        Intrinsics.checkNotNullParameter(selectedLoginDevices, (String)"selectedLoginDevices");
        this.isLoading = var1_1;
        this.error = var2_2;
        this.recoveryStep = var3_3;
        this.navigationTarget = navigationTarget;
        this.premiumLoginPrompt = premiumLoginPrompt;
        this.premiumLoginStatus = premiumLoginStatus;
        this.premiumLoginError = premiumLoginError;
        this.loginDevices = loginDevices;
        this.selectedLoginDevices = selectedLoginDevices;
        this.requiredReplacements = requiredReplacements;
        this.loginNetworkNotice = loginNetworkNotice;
    }

    public /* synthetic */ AuthUiState(boolean bl, String string2, RecoveryStep recoveryStep, AuthNavEvent authNavEvent, boolean bl2, PremiumSessionStatus premiumSessionStatus, String string3, List list, Set set, int n, boolean bl3, int n2) {
        recoveryStep = RecoveryStep.EMAIL;
        list = CollectionsKt.emptyList();
        set = SetsKt.emptySet();
        this(false, null, recoveryStep, null, false, null, null, list, set, 1, false);
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public final String getError() {
        return this.error;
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

    /*
     * WARNING - void declaration
     */
    private static AuthUiState copy(boolean isLoading, String error, RecoveryStep recoveryStep, AuthNavEvent navigationTarget, boolean premiumLoginPrompt, PremiumSessionStatus premiumLoginStatus, String premiumLoginError, List<PremiumDevice> loginDevices, Set<String> selectedLoginDevices, int requiredReplacements, boolean loginNetworkNotice) {
        void var3_3;
        void var2_2;
        void var1_1;
        boolean bl;
        Intrinsics.checkNotNullParameter((Object)((Object)recoveryStep), (String)"recoveryStep");
        Intrinsics.checkNotNullParameter(loginDevices, (String)"loginDevices");
        Intrinsics.checkNotNullParameter(selectedLoginDevices, (String)"selectedLoginDevices");
        return new AuthUiState(bl, (String)var1_1, (RecoveryStep)var2_2, (AuthNavEvent)var3_3, premiumLoginPrompt, premiumLoginStatus, premiumLoginError, loginDevices, selectedLoginDevices, requiredReplacements, loginNetworkNotice);
    }

    public static /* synthetic */ AuthUiState copy$default$165b62d1(AuthUiState authUiState, boolean bl, String object, RecoveryStep object2, AuthNavEvent authNavEvent, boolean bl2, PremiumSessionStatus object3, String object4, List collection, Set set, int n, boolean bl3, int n2) {
        if ((n2 & 1) != 0) {
            bl = authUiState.isLoading;
        }
        if ((n2 & 2) != 0) {
            object = authUiState.error;
        }
        if ((n2 & 4) != 0) {
            object2 = authUiState.recoveryStep;
        }
        if ((n2 & 8) != 0) {
            authNavEvent = authUiState.navigationTarget;
        }
        if ((n2 & 0x10) != 0) {
            bl2 = authUiState.premiumLoginPrompt;
        }
        if ((n2 & 0x20) != 0) {
            object3 = authUiState.premiumLoginStatus;
        }
        if ((n2 & 0x40) != 0) {
            object4 = authUiState.premiumLoginError;
        }
        if ((n2 & 0x80) != 0) {
            collection = authUiState.loginDevices;
        }
        if ((n2 & 0x100) != 0) {
            set = authUiState.selectedLoginDevices;
        }
        if ((n2 & 0x200) != 0) {
            n = authUiState.requiredReplacements;
        }
        if ((n2 & 0x400) != 0) {
            bl3 = authUiState.loginNetworkNotice;
        }
        String string2 = object;
        RecoveryStep recoveryStep = object2;
        PremiumSessionStatus premiumSessionStatus = object3;
        String string3 = object4;
        List<PremiumDevice> list = collection;
        int n3 = n;
        n = bl3 ? 1 : 0;
        int n4 = n3;
        collection = set;
        object4 = list;
        object3 = string3;
        PremiumSessionStatus premiumSessionStatus2 = premiumSessionStatus;
        boolean bl4 = bl2;
        object2 = authNavEvent;
        object = recoveryStep;
        String string4 = string2;
        boolean bl5 = bl;
        Intrinsics.checkNotNullParameter((Object)object, (String)"recoveryStep");
        Intrinsics.checkNotNullParameter((Object)object4, (String)"loginDevices");
        Intrinsics.checkNotNullParameter(collection, (String)"selectedLoginDevices");
        return new AuthUiState(bl5, string4, (RecoveryStep)((Object)object), (AuthNavEvent)object2, bl4, premiumSessionStatus2, (String)object3, (List<PremiumDevice>)object4, (Set<String>)collection, n4, n != 0);
    }

    public final String toString() {
        return "AuthUiState(isLoading=" + this.isLoading + ", error=" + this.error + ", recoveryStep=" + this.recoveryStep + ", navigationTarget=" + this.navigationTarget + ", premiumLoginPrompt=" + this.premiumLoginPrompt + ", premiumLoginStatus=" + this.premiumLoginStatus + ", premiumLoginError=" + this.premiumLoginError + ", loginDevices=" + this.loginDevices + ", selectedLoginDevices=" + this.selectedLoginDevices + ", requiredReplacements=" + this.requiredReplacements + ", loginNetworkNotice=" + this.loginNetworkNotice + ")";
    }

    public final int hashCode() {
        int n = Boolean.hashCode(this.isLoading);
        n = n * 31 + (this.error == null ? 0 : this.error.hashCode());
        n = n * 31 + this.recoveryStep.hashCode();
        n = n * 31 + (this.navigationTarget == null ? 0 : this.navigationTarget.hashCode());
        n = n * 31 + Boolean.hashCode(this.premiumLoginPrompt);
        n = n * 31 + (this.premiumLoginStatus == null ? 0 : this.premiumLoginStatus.hashCode());
        n = n * 31 + (this.premiumLoginError == null ? 0 : this.premiumLoginError.hashCode());
        n = n * 31 + ((Object)this.loginDevices).hashCode();
        n = n * 31 + ((Object)this.selectedLoginDevices).hashCode();
        n = n * 31 + Integer.hashCode(this.requiredReplacements);
        n = n * 31 + Boolean.hashCode(this.loginNetworkNotice);
        return n;
    }

    public final boolean equals(Object other) {
        AuthUiState authUiState;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AuthUiState)) {
            return false;
        }
        authUiState = authUiState;
        if (this.isLoading != authUiState.isLoading) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.error, (Object)authUiState.error)) {
            return false;
        }
        if (this.recoveryStep != authUiState.recoveryStep) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.navigationTarget, (Object)authUiState.navigationTarget)) {
            return false;
        }
        if (this.premiumLoginPrompt != authUiState.premiumLoginPrompt) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.premiumLoginStatus, (Object)authUiState.premiumLoginStatus)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.premiumLoginError, (Object)authUiState.premiumLoginError)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.loginDevices, authUiState.loginDevices)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.selectedLoginDevices, authUiState.selectedLoginDevices)) {
            return false;
        }
        if (this.requiredReplacements != authUiState.requiredReplacements) {
            return false;
        }
        return this.loginNetworkNotice == authUiState.loginNetworkNotice;
    }

    public AuthUiState() {
        this(false, null, null, null, false, null, null, null, null, 0, false, 2047);
    }
}

