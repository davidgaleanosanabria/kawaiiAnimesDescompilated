/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.data.security;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.security.CatalogStartupDecision;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007\u00a8\u0006\b\u00c0\u0006\u0003"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/security/CatalogStartupState;", "", "Preparing", "Retry", "Ready", "Lcom/darkdeveloper/kawaiianimes/data/security/CatalogStartupState$Preparing;", "Lcom/darkdeveloper/kawaiianimes/data/security/CatalogStartupState$Ready;", "Lcom/darkdeveloper/kawaiianimes/data/security/CatalogStartupState$Retry;", "KawaiiAnimesKMP:composeApp"})
public sealed interface CatalogStartupState {

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\n\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00d6\u0083\u0004J\n\u0010\b\u001a\u00020\tH\u00d6\u0081\u0004J\n\u0010\n\u001a\u00020\u000bH\u00d6\u0081\u0004\u00ca\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/security/CatalogStartupState$Preparing;", "Lcom/darkdeveloper/kawaiianimes/data/security/CatalogStartupState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Preparing
    implements CatalogStartupState {
        public static final Preparing INSTANCE = new Preparing();
        @JvmField
        private static int $stable;

        private Preparing() {
        }

        public final String toString() {
            return "Preparing";
        }

        public final int hashCode() {
            return -23559695;
        }

        /*
         * WARNING - void declaration
         */
        public final boolean equals(Object other) {
            void var1_1;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Preparing)) {
                return false;
            }
            Preparing cfr_ignored_0 = (Preparing)var1_1;
            return true;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u00d6\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fH\u00d6\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00ca\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0012"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/security/CatalogStartupState$Ready;", "Lcom/darkdeveloper/kawaiianimes/data/security/CatalogStartupState;", "decision", "Lcom/darkdeveloper/kawaiianimes/data/security/CatalogStartupDecision;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/data/security/CatalogStartupDecision;)V", "getDecision", "()Lcom/darkdeveloper/kawaiianimes/data/security/CatalogStartupDecision;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Ready
    implements CatalogStartupState {
        private final CatalogStartupDecision decision;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public Ready(CatalogStartupDecision decision2) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)((Object)decision2), (String)"decision");
            this.decision = var1_1;
        }

        private CatalogStartupDecision getDecision() {
            return this.decision;
        }

        private CatalogStartupDecision component1() {
            return this.decision;
        }

        private static Ready copy(CatalogStartupDecision decision2) {
            CatalogStartupDecision catalogStartupDecision;
            Intrinsics.checkNotNullParameter((Object)((Object)decision2), (String)"decision");
            return new Ready(catalogStartupDecision);
        }

        private static /* synthetic */ Ready copy$default$3df6fc6e(Ready object, CatalogStartupDecision catalogStartupDecision, int n) {
            if ((n & 1) != 0) {
                catalogStartupDecision = object.decision;
            }
            object = catalogStartupDecision;
            Intrinsics.checkNotNullParameter((Object)object, (String)"decision");
            return new Ready((CatalogStartupDecision)((Object)object));
        }

        public final String toString() {
            return "Ready(decision=" + this.decision + ")";
        }

        public final int hashCode() {
            return this.decision.hashCode();
        }

        public final boolean equals(Object other) {
            Ready ready;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Ready)) {
                return false;
            }
            ready = ready;
            return this.decision == ready.decision;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0014\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u00d6\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013H\u00d6\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00ca\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0015"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/security/CatalogStartupState$Retry;", "Lcom/darkdeveloper/kawaiianimes/data/security/CatalogStartupState;", "offline", "", "diagnosticCode", "", "<init>", "(ZLjava/lang/String;)V", "getOffline", "()Z", "getDiagnosticCode", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Retry
    implements CatalogStartupState {
        private final boolean offline;
        private final String diagnosticCode;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public Retry(boolean offline, String diagnosticCode) {
            void var2_2;
            void var1_1;
            this.offline = var1_1;
            this.diagnosticCode = var2_2;
        }

        public /* synthetic */ Retry(boolean bl, String string2, int n) {
            this(true, null);
        }

        private boolean getOffline() {
            return this.offline;
        }

        private String getDiagnosticCode() {
            return this.diagnosticCode;
        }

        private boolean component1() {
            return this.offline;
        }

        private String component2() {
            return this.diagnosticCode;
        }

        /*
         * WARNING - void declaration
         */
        private static Retry copy(boolean offline, String diagnosticCode) {
            void var1_1;
            boolean bl;
            return new Retry(bl, (String)var1_1);
        }

        private static /* synthetic */ Retry copy$default$1f694500(Retry retry, boolean bl, String string2, int n) {
            if ((n & 1) != 0) {
                bl = retry.offline;
            }
            if ((n & 2) != 0) {
                string2 = retry.diagnosticCode;
            }
            String string3 = string2;
            boolean bl2 = bl;
            return new Retry(bl2, string3);
        }

        public final String toString() {
            return "Retry(offline=" + this.offline + ", diagnosticCode=" + this.diagnosticCode + ")";
        }

        public final int hashCode() {
            int n = Boolean.hashCode(this.offline);
            n = n * 31 + (this.diagnosticCode == null ? 0 : this.diagnosticCode.hashCode());
            return n;
        }

        public final boolean equals(Object other) {
            Retry retry;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Retry)) {
                return false;
            }
            retry = retry;
            if (this.offline != retry.offline) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.diagnosticCode, (Object)retry.diagnosticCode);
        }
    }
}

