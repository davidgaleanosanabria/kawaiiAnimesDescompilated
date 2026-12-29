package com.darkdeveloper.kawaiianimes.data.update;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UpdateInstaller.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/update/UpdateInstallState.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0006\u0002\u0003\u0004\u0005\u0006\u0007\u0082\u0001\u0006\b\t\n\u000b\f\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstallState;", "", "Idle", "Downloading", "PermissionRequired", "ReadyToInstall", "InstallerOpened", "Error", "Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstallState$Downloading;", "Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstallState$Error;", "Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstallState$Idle;", "Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstallState$InstallerOpened;", "Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstallState$PermissionRequired;", "Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstallState$ReadyToInstall;", "KawaiiAnimesKMP:composeApp"})
public interface UpdateInstallState {

    /* JADX INFO: compiled from: UpdateInstaller.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/update/UpdateInstallState$Idle.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstallState$Idle;", "Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstallState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class Idle implements UpdateInstallState {
        public static final Idle INSTANCE = new Idle();

        @JvmField
        private static int $stable;

        public final String toString() {
            return "Idle";
        }

        public final int hashCode() {
            return 1963917658;
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Idle)) {
                return false;
            }
            return true;
        }

        private Idle() {
        }
    }

    /* JADX INFO: compiled from: UpdateInstaller.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/update/UpdateInstallState$Downloading.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001a\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0013"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstallState$Downloading;", "Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstallState;", "progress", "", "<init>", "(Ljava/lang/Integer;)V", "getProgress", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "copy", "(Ljava/lang/Integer;)Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstallState$Downloading;", "equals", "", "other", "", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class Downloading implements UpdateInstallState {
        private final Integer progress;

        @JvmField
        private static int $stable;

        private Integer component1() {
            return this.progress;
        }

        private static Downloading copy(Integer progress) {
            return new Downloading(progress);
        }

        public final String toString() {
            return "Downloading(progress=" + this.progress + ")";
        }

        public final int hashCode() {
            if (this.progress == null) {
                return 0;
            }
            return this.progress.hashCode();
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Downloading) && Intrinsics.areEqual(this.progress, ((Downloading) other).progress);
        }

        private Downloading(Integer progress) {
            this.progress = progress;
        }

        public final Integer getProgress() {
            return this.progress;
        }

        private static /* synthetic */ Downloading copy$default$3b418d95(Downloading downloading, Integer num, int i) {
            if ((i & 1) != 0) {
                num = downloading.progress;
            }
            return new Downloading(num);
        }
    }

    /* JADX INFO: compiled from: UpdateInstaller.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/update/UpdateInstallState$PermissionRequired.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstallState$PermissionRequired;", "Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstallState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class PermissionRequired implements UpdateInstallState {
        public static final PermissionRequired INSTANCE = new PermissionRequired();

        @JvmField
        private static int $stable;

        public final String toString() {
            return "PermissionRequired";
        }

        public final int hashCode() {
            return 123975060;
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PermissionRequired)) {
                return false;
            }
            return true;
        }

        private PermissionRequired() {
        }
    }

    /* JADX INFO: compiled from: UpdateInstaller.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/update/UpdateInstallState$ReadyToInstall.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstallState$ReadyToInstall;", "Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstallState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class ReadyToInstall implements UpdateInstallState {
        public static final ReadyToInstall INSTANCE = new ReadyToInstall();

        @JvmField
        private static int $stable;

        public final String toString() {
            return "ReadyToInstall";
        }

        public final int hashCode() {
            return -521863613;
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReadyToInstall)) {
                return false;
            }
            return true;
        }

        private ReadyToInstall() {
        }
    }

    /* JADX INFO: compiled from: UpdateInstaller.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/update/UpdateInstallState$InstallerOpened.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstallState$InstallerOpened;", "Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstallState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class InstallerOpened implements UpdateInstallState {
        public static final InstallerOpened INSTANCE = new InstallerOpened();

        @JvmField
        private static int $stable;

        public final String toString() {
            return "InstallerOpened";
        }

        public final int hashCode() {
            return 1801082059;
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InstallerOpened)) {
                return false;
            }
            return true;
        }

        private InstallerOpened() {
        }
    }

    /* JADX INFO: compiled from: UpdateInstaller.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/update/UpdateInstallState$Error.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0011"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstallState$Error;", "Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstallState;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class Error implements UpdateInstallState {
        private final String message;

        @JvmField
        private static int $stable;

        private String component1() {
            return this.message;
        }

        private static Error copy(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new Error(message);
        }

        public final String toString() {
            return "Error(message=" + this.message + ")";
        }

        public final int hashCode() {
            return this.message.hashCode();
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && Intrinsics.areEqual(this.message, ((Error) other).message);
        }

        public Error(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
        }

        public final String getMessage() {
            return this.message;
        }

        private static /* synthetic */ Error copy$default$5a0e91c6(Error error, String str, int i) {
            if ((i & 1) != 0) {
                str = error.message;
            }
            String str2 = str;
            Intrinsics.checkNotNullParameter(str2, "message");
            return new Error(str2);
        }
    }
}
