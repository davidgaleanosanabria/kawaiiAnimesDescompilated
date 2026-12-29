/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.player.platform;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aH\u00d6\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\b\r\u0010\tR\u0011\u0010\u000e\u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\b\u000f\u0010\tR\u0011\u0010\u0010\u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\b\u0011\u0010\t\u00ca\u0001\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u001c"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxVideoDriverIssue;", "", "gpuName", "", "requiredLibrary", "installCommand", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getGpuName", "()Ljava/lang/String;", "getRequiredLibrary", "getInstallCommand", "description", "getDescription", "message", "getMessage", "recommendation", "getRecommendation", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class LinuxVideoDriverIssue {
    private final String gpuName;
    private final String requiredLibrary;
    private final String installCommand;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public LinuxVideoDriverIssue(String gpuName, String requiredLibrary, String installCommand) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)gpuName, (String)"gpuName");
        Intrinsics.checkNotNullParameter((Object)requiredLibrary, (String)"requiredLibrary");
        Intrinsics.checkNotNullParameter((Object)installCommand, (String)"installCommand");
        this.gpuName = var1_1;
        this.requiredLibrary = var2_2;
        this.installCommand = var3_3;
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

    /*
     * WARNING - void declaration
     */
    private String getDescription() {
        void var2_2;
        StringBuilder stringBuilder;
        StringBuilder $this$_get_description__u24lambda_u240 = stringBuilder = new StringBuilder();
        stringBuilder.append("No se encontr\u00f3 el controlador de video " + this.requiredLibrary + " para " + this.gpuName + ". ");
        $this$_get_description__u24lambda_u240.append("La reproducci\u00f3n por software est\u00e1 desactivada mientras falte este controlador. ");
        var2_2.append("Inst\u00e1lalo y reinicia KawaiiAnimes.");
        return stringBuilder.toString();
    }

    public final String getMessage() {
        StringBuilder stringBuilder;
        LinuxVideoDriverIssue linuxVideoDriverIssue = this;
        StringBuilder stringBuilder2 = stringBuilder = new StringBuilder();
        stringBuilder.append("No se encontr\u00f3 el controlador de video " + linuxVideoDriverIssue.requiredLibrary + " para " + linuxVideoDriverIssue.gpuName + ". ");
        stringBuilder2.append("La reproducci\u00f3n por software est\u00e1 desactivada mientras falte este controlador. ");
        stringBuilder2.append("Inst\u00e1lalo y reinicia KawaiiAnimes.");
        return stringBuilder.toString() + "\n\n" + this.installCommand;
    }

    /*
     * WARNING - void declaration
     */
    public final String getRecommendation() {
        void var2_2;
        StringBuilder stringBuilder;
        StringBuilder $this$_get_recommendation__u24lambda_u240 = stringBuilder = new StringBuilder();
        stringBuilder.append("La reproducci\u00f3n continuar\u00e1 con otra GPU disponible, pero no se encontr\u00f3 ");
        $this$_get_recommendation__u24lambda_u240.append(this.requiredLibrary + " para " + this.gpuName + ". Inst\u00e1lalo para aprovechar esa GPU.\n\n");
        var2_2.append(this.installCommand);
        return stringBuilder.toString();
    }

    private String component1() {
        return this.gpuName;
    }

    private String component2() {
        return this.requiredLibrary;
    }

    private String component3() {
        return this.installCommand;
    }

    /*
     * WARNING - void declaration
     */
    private static LinuxVideoDriverIssue copy(String gpuName, String requiredLibrary, String installCommand) {
        void var2_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)gpuName, (String)"gpuName");
        Intrinsics.checkNotNullParameter((Object)requiredLibrary, (String)"requiredLibrary");
        Intrinsics.checkNotNullParameter((Object)installCommand, (String)"installCommand");
        return new LinuxVideoDriverIssue(string2, (String)var1_1, (String)var2_2);
    }

    private static /* synthetic */ LinuxVideoDriverIssue copy$default$5ed3ca46(LinuxVideoDriverIssue object, String string2, String string3, String string4, int n) {
        if ((n & 1) != 0) {
            string2 = ((LinuxVideoDriverIssue)object).gpuName;
        }
        if ((n & 2) != 0) {
            string3 = ((LinuxVideoDriverIssue)object).requiredLibrary;
        }
        if ((n & 4) != 0) {
            string4 = ((LinuxVideoDriverIssue)object).installCommand;
        }
        String string5 = string2;
        String string6 = string3;
        string3 = string4;
        string2 = string6;
        object = string5;
        Intrinsics.checkNotNullParameter((Object)string5, (String)"gpuName");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"requiredLibrary");
        Intrinsics.checkNotNullParameter((Object)string3, (String)"installCommand");
        return new LinuxVideoDriverIssue((String)object, string2, string3);
    }

    public final String toString() {
        return "LinuxVideoDriverIssue(gpuName=" + this.gpuName + ", requiredLibrary=" + this.requiredLibrary + ", installCommand=" + this.installCommand + ")";
    }

    public final int hashCode() {
        int n = this.gpuName.hashCode();
        n = n * 31 + this.requiredLibrary.hashCode();
        n = n * 31 + this.installCommand.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        LinuxVideoDriverIssue linuxVideoDriverIssue;
        if (this == other) {
            return true;
        }
        if (!(other instanceof LinuxVideoDriverIssue)) {
            return false;
        }
        linuxVideoDriverIssue = linuxVideoDriverIssue;
        if (!Intrinsics.areEqual((Object)this.gpuName, (Object)linuxVideoDriverIssue.gpuName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.requiredLibrary, (Object)linuxVideoDriverIssue.requiredLibrary)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.installCommand, (Object)linuxVideoDriverIssue.installCommand);
    }
}

