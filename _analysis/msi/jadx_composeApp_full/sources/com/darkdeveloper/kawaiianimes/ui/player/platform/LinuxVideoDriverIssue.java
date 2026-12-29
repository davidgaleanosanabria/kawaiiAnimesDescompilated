package com.darkdeveloper.kawaiianimes.ui.player.platform;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LinuxVideoAccelerationSupport.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/LinuxVideoDriverIssue.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\r\u0010\tR\u0011\u0010\u000e\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\tR\u0011\u0010\u0010\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\tÊ\u0001\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001c"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxVideoDriverIssue;", "", "gpuName", "", "requiredLibrary", "installCommand", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getGpuName", "()Ljava/lang/String;", "getRequiredLibrary", "getInstallCommand", "description", "getDescription", "message", "getMessage", "recommendation", "getRecommendation", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class LinuxVideoDriverIssue {
    private final String gpuName;
    private final String requiredLibrary;
    private final String installCommand;

    @JvmField
    private static int $stable;

    private String component1() {
        return this.gpuName;
    }

    private String component2() {
        return this.requiredLibrary;
    }

    private String component3() {
        return this.installCommand;
    }

    private static LinuxVideoDriverIssue copy(String gpuName, String requiredLibrary, String installCommand) {
        Intrinsics.checkNotNullParameter(gpuName, "gpuName");
        Intrinsics.checkNotNullParameter(requiredLibrary, "requiredLibrary");
        Intrinsics.checkNotNullParameter(installCommand, "installCommand");
        return new LinuxVideoDriverIssue(gpuName, requiredLibrary, installCommand);
    }

    public final String toString() {
        return "LinuxVideoDriverIssue(gpuName=" + this.gpuName + ", requiredLibrary=" + this.requiredLibrary + ", installCommand=" + this.installCommand + ")";
    }

    public final int hashCode() {
        return (((this.gpuName.hashCode() * 31) + this.requiredLibrary.hashCode()) * 31) + this.installCommand.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LinuxVideoDriverIssue)) {
            return false;
        }
        LinuxVideoDriverIssue linuxVideoDriverIssue = (LinuxVideoDriverIssue) other;
        return Intrinsics.areEqual(this.gpuName, linuxVideoDriverIssue.gpuName) && Intrinsics.areEqual(this.requiredLibrary, linuxVideoDriverIssue.requiredLibrary) && Intrinsics.areEqual(this.installCommand, linuxVideoDriverIssue.installCommand);
    }

    public LinuxVideoDriverIssue(String gpuName, String requiredLibrary, String installCommand) {
        Intrinsics.checkNotNullParameter(gpuName, "gpuName");
        Intrinsics.checkNotNullParameter(requiredLibrary, "requiredLibrary");
        Intrinsics.checkNotNullParameter(installCommand, "installCommand");
        this.gpuName = gpuName;
        this.requiredLibrary = requiredLibrary;
        this.installCommand = installCommand;
    }

    public final String getGpuName() {
        return this.gpuName;
    }

    private String getRequiredLibrary() {
        return this.requiredLibrary;
    }

    private String getInstallCommand() {
        return this.installCommand;
    }

    private String getDescription() {
        return ("No se encontró el controlador de video " + this.requiredLibrary + " para " + this.gpuName + ". ") + "La reproducción por software está desactivada mientras falte este controlador. Instálalo y reinicia KawaiiAnimes.";
    }

    public final String getRecommendation() {
        return "La reproducción continuará con otra GPU disponible, pero no se encontró " + (this.requiredLibrary + " para " + this.gpuName + ". Instálalo para aprovechar esa GPU.\n\n") + this.installCommand;
    }

    public final String getMessage() {
        return (("No se encontró el controlador de video " + this.requiredLibrary + " para " + this.gpuName + ". ") + "La reproducción por software está desactivada mientras falte este controlador. Instálalo y reinicia KawaiiAnimes.") + "\n\n" + this.installCommand;
    }

    private static /* synthetic */ LinuxVideoDriverIssue copy$default$5ed3ca46(LinuxVideoDriverIssue linuxVideoDriverIssue, String str, String str2, String str3, int i) {
        if ((i & 1) != 0) {
            str = linuxVideoDriverIssue.gpuName;
        }
        if ((i & 2) != 0) {
            str2 = linuxVideoDriverIssue.requiredLibrary;
        }
        if ((i & 4) != 0) {
            str3 = linuxVideoDriverIssue.installCommand;
        }
        String str4 = str;
        String str5 = str2;
        String str6 = str3;
        Intrinsics.checkNotNullParameter(str4, "gpuName");
        Intrinsics.checkNotNullParameter(str5, "requiredLibrary");
        Intrinsics.checkNotNullParameter(str6, "installCommand");
        return new LinuxVideoDriverIssue(str4, str5, str6);
    }
}
