package com.darkdeveloper.kawaiianimes.data.security;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CatalogStartupCoordinator.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/CatalogStartupState.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/security/CatalogStartupState;", "", "Preparing", "Retry", "Ready", "Lcom/darkdeveloper/kawaiianimes/data/security/CatalogStartupState$Preparing;", "Lcom/darkdeveloper/kawaiianimes/data/security/CatalogStartupState$Ready;", "Lcom/darkdeveloper/kawaiianimes/data/security/CatalogStartupState$Retry;", "KawaiiAnimesKMP:composeApp"})
public interface CatalogStartupState {

    /* JADX INFO: compiled from: CatalogStartupCoordinator.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/CatalogStartupState$Preparing.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/security/CatalogStartupState$Preparing;", "Lcom/darkdeveloper/kawaiianimes/data/security/CatalogStartupState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class Preparing implements CatalogStartupState {
        public static final Preparing INSTANCE = new Preparing();

        @JvmField
        private static int $stable;

        public final String toString() {
            return "Preparing";
        }

        public final int hashCode() {
            return -23559695;
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Preparing)) {
                return false;
            }
            return true;
        }

        private Preparing() {
        }
    }

    /* JADX INFO: compiled from: CatalogStartupCoordinator.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/CatalogStartupState$Retry.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0015"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/security/CatalogStartupState$Retry;", "Lcom/darkdeveloper/kawaiianimes/data/security/CatalogStartupState;", "offline", "", "diagnosticCode", "", "<init>", "(ZLjava/lang/String;)V", "getOffline", "()Z", "getDiagnosticCode", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class Retry implements CatalogStartupState {
        private final boolean offline;
        private final String diagnosticCode;

        @JvmField
        private static int $stable;

        private boolean component1() {
            return this.offline;
        }

        private String component2() {
            return this.diagnosticCode;
        }

        private static Retry copy(boolean offline, String diagnosticCode) {
            return new Retry(offline, diagnosticCode);
        }

        public final String toString() {
            return "Retry(offline=" + this.offline + ", diagnosticCode=" + this.diagnosticCode + ")";
        }

        public final int hashCode() {
            return (Boolean.hashCode(this.offline) * 31) + (this.diagnosticCode == null ? 0 : this.diagnosticCode.hashCode());
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Retry)) {
                return false;
            }
            Retry retry = (Retry) other;
            return this.offline == retry.offline && Intrinsics.areEqual(this.diagnosticCode, retry.diagnosticCode);
        }

        public Retry(boolean offline, String diagnosticCode) {
            this.offline = offline;
            this.diagnosticCode = diagnosticCode;
        }

        public /* synthetic */ Retry(boolean z, String str, int i) {
            this(true, null);
        }

        private boolean getOffline() {
            return this.offline;
        }

        private String getDiagnosticCode() {
            return this.diagnosticCode;
        }

        private static /* synthetic */ Retry copy$default$1f694500(Retry retry, boolean z, String str, int i) {
            if ((i & 1) != 0) {
                z = retry.offline;
            }
            if ((i & 2) != 0) {
                str = retry.diagnosticCode;
            }
            return new Retry(z, str);
        }
    }

    /* JADX INFO: compiled from: CatalogStartupCoordinator.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/CatalogStartupState$Ready.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0012"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/security/CatalogStartupState$Ready;", "Lcom/darkdeveloper/kawaiianimes/data/security/CatalogStartupState;", "decision", "Lcom/darkdeveloper/kawaiianimes/data/security/CatalogStartupDecision;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/data/security/CatalogStartupDecision;)V", "getDecision", "()Lcom/darkdeveloper/kawaiianimes/data/security/CatalogStartupDecision;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class Ready implements CatalogStartupState {
        private final CatalogStartupDecision decision;

        @JvmField
        private static int $stable;

        private CatalogStartupDecision component1() {
            return this.decision;
        }

        private static Ready copy(CatalogStartupDecision decision) {
            Intrinsics.checkNotNullParameter(decision, "decision");
            return new Ready(decision);
        }

        public final String toString() {
            return "Ready(decision=" + this.decision + ")";
        }

        public final int hashCode() {
            return this.decision.hashCode();
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Ready) && this.decision == ((Ready) other).decision;
        }

        public Ready(CatalogStartupDecision decision) {
            Intrinsics.checkNotNullParameter(decision, "decision");
            this.decision = decision;
        }

        private CatalogStartupDecision getDecision() {
            return this.decision;
        }

        private static /* synthetic */ Ready copy$default$3df6fc6e(Ready ready, CatalogStartupDecision catalogStartupDecision, int i) {
            if ((i & 1) != 0) {
                catalogStartupDecision = ready.decision;
            }
            CatalogStartupDecision catalogStartupDecision2 = catalogStartupDecision;
            Intrinsics.checkNotNullParameter(catalogStartupDecision2, "decision");
            return new Ready(catalogStartupDecision2);
        }
    }
}
