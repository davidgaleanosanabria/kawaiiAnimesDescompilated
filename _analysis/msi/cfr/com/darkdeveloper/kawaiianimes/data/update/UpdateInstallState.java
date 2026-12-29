/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.data.update;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0006\u0002\u0003\u0004\u0005\u0006\u0007\u0082\u0001\u0006\b\t\n\u000b\f\r\u00a8\u0006\u000e\u00c0\u0006\u0003"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstallState;", "", "Idle", "Downloading", "PermissionRequired", "ReadyToInstall", "InstallerOpened", "Error", "Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstallState$Downloading;", "Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstallState$Error;", "Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstallState$Idle;", "Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstallState$InstallerOpened;", "Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstallState$PermissionRequired;", "Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstallState$ReadyToInstall;", "KawaiiAnimesKMP:composeApp"})
public sealed interface UpdateInstallState {

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0007J\u001a\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010\u000bJ\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u00d6\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012H\u00d6\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007\u00ca\u0001\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0013"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstallState$Downloading;", "Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstallState;", "progress", "", "<init>", "(Ljava/lang/Integer;)V", "getProgress", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "copy", "(Ljava/lang/Integer;)Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstallState$Downloading;", "equals", "", "other", "", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Downloading
    implements UpdateInstallState {
        private final Integer progress;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        private Downloading(Integer progress) {
            void var1_1;
            this.progress = var1_1;
        }

        public final Integer getProgress() {
            return this.progress;
        }

        private Integer component1() {
            return this.progress;
        }

        private static Downloading copy(Integer progress) {
            Integer n;
            return new Downloading(n);
        }

        private static /* synthetic */ Downloading copy$default$3b418d95(Downloading object, Integer n, int n2) {
            if ((n2 & 1) != 0) {
                n = ((Downloading)object).progress;
            }
            object = n;
            return new Downloading((Integer)object);
        }

        public final String toString() {
            return "Downloading(progress=" + this.progress + ")";
        }

        public final int hashCode() {
            if (this.progress == null) {
                return 0;
            }
            return ((Object)this.progress).hashCode();
        }

        public final boolean equals(Object other) {
            Downloading downloading;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Downloading)) {
                return false;
            }
            downloading = downloading;
            return Intrinsics.areEqual((Object)this.progress, (Object)downloading.progress);
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u00d6\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fH\u00d6\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00ca\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0011"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstallState$Error;", "Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstallState;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Error
    implements UpdateInstallState {
        private final String message;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public Error(String message) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)message, (String)"message");
            this.message = var1_1;
        }

        public final String getMessage() {
            return this.message;
        }

        private String component1() {
            return this.message;
        }

        private static Error copy(String message) {
            String string2;
            Intrinsics.checkNotNullParameter((Object)message, (String)"message");
            return new Error(string2);
        }

        private static /* synthetic */ Error copy$default$5a0e91c6(Error object, String string2, int n) {
            if ((n & 1) != 0) {
                string2 = ((Error)object).message;
            }
            object = string2;
            Intrinsics.checkNotNullParameter((Object)object, (String)"message");
            return new Error((String)object);
        }

        public final String toString() {
            return "Error(message=" + this.message + ")";
        }

        public final int hashCode() {
            return this.message.hashCode();
        }

        public final boolean equals(Object other) {
            Error error;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            error = error;
            return Intrinsics.areEqual((Object)this.message, (Object)error.message);
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\n\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00d6\u0083\u0004J\n\u0010\b\u001a\u00020\tH\u00d6\u0081\u0004J\n\u0010\n\u001a\u00020\u000bH\u00d6\u0081\u0004\u00ca\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstallState$Idle;", "Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstallState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Idle
    implements UpdateInstallState {
        public static final Idle INSTANCE = new Idle();
        @JvmField
        private static int $stable;

        private Idle() {
        }

        public final String toString() {
            return "Idle";
        }

        public final int hashCode() {
            return 1963917658;
        }

        /*
         * WARNING - void declaration
         */
        public final boolean equals(Object other) {
            void var1_1;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Idle)) {
                return false;
            }
            Idle cfr_ignored_0 = (Idle)var1_1;
            return true;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\n\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00d6\u0083\u0004J\n\u0010\b\u001a\u00020\tH\u00d6\u0081\u0004J\n\u0010\n\u001a\u00020\u000bH\u00d6\u0081\u0004\u00ca\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstallState$InstallerOpened;", "Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstallState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class InstallerOpened
    implements UpdateInstallState {
        public static final InstallerOpened INSTANCE = new InstallerOpened();
        @JvmField
        private static int $stable;

        private InstallerOpened() {
        }

        public final String toString() {
            return "InstallerOpened";
        }

        public final int hashCode() {
            return 1801082059;
        }

        /*
         * WARNING - void declaration
         */
        public final boolean equals(Object other) {
            void var1_1;
            if (this == other) {
                return true;
            }
            if (!(other instanceof InstallerOpened)) {
                return false;
            }
            InstallerOpened cfr_ignored_0 = (InstallerOpened)var1_1;
            return true;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\n\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00d6\u0083\u0004J\n\u0010\b\u001a\u00020\tH\u00d6\u0081\u0004J\n\u0010\n\u001a\u00020\u000bH\u00d6\u0081\u0004\u00ca\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstallState$PermissionRequired;", "Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstallState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class PermissionRequired
    implements UpdateInstallState {
        public static final PermissionRequired INSTANCE = new PermissionRequired();
        @JvmField
        private static int $stable;

        private PermissionRequired() {
        }

        public final String toString() {
            return "PermissionRequired";
        }

        public final int hashCode() {
            return 123975060;
        }

        /*
         * WARNING - void declaration
         */
        public final boolean equals(Object other) {
            void var1_1;
            if (this == other) {
                return true;
            }
            if (!(other instanceof PermissionRequired)) {
                return false;
            }
            PermissionRequired cfr_ignored_0 = (PermissionRequired)var1_1;
            return true;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\n\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00d6\u0083\u0004J\n\u0010\b\u001a\u00020\tH\u00d6\u0081\u0004J\n\u0010\n\u001a\u00020\u000bH\u00d6\u0081\u0004\u00ca\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstallState$ReadyToInstall;", "Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstallState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class ReadyToInstall
    implements UpdateInstallState {
        public static final ReadyToInstall INSTANCE = new ReadyToInstall();
        @JvmField
        private static int $stable;

        private ReadyToInstall() {
        }

        public final String toString() {
            return "ReadyToInstall";
        }

        public final int hashCode() {
            return -521863613;
        }

        /*
         * WARNING - void declaration
         */
        public final boolean equals(Object other) {
            void var1_1;
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReadyToInstall)) {
                return false;
            }
            ReadyToInstall cfr_ignored_0 = (ReadyToInstall)var1_1;
            return true;
        }
    }
}

