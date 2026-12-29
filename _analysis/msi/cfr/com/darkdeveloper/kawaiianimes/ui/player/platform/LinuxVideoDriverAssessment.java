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
import com.darkdeveloper.kawaiianimes.ui.player.platform.LinuxVideoDriverIssue;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011H\u00d6\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013H\u00d6\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b\u00ca\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0014"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxVideoDriverAssessment;", "", "blockingIssue", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxVideoDriverIssue;", "recommendedIssue", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxVideoDriverIssue;Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxVideoDriverIssue;)V", "getBlockingIssue", "()Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxVideoDriverIssue;", "getRecommendedIssue", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class LinuxVideoDriverAssessment {
    private final LinuxVideoDriverIssue blockingIssue;
    private final LinuxVideoDriverIssue recommendedIssue;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public LinuxVideoDriverAssessment(LinuxVideoDriverIssue blockingIssue, LinuxVideoDriverIssue recommendedIssue) {
        void var2_2;
        void var1_1;
        this.blockingIssue = var1_1;
        this.recommendedIssue = var2_2;
    }

    public final LinuxVideoDriverIssue getBlockingIssue() {
        return this.blockingIssue;
    }

    public final LinuxVideoDriverIssue getRecommendedIssue() {
        return this.recommendedIssue;
    }

    private LinuxVideoDriverIssue component1() {
        return this.blockingIssue;
    }

    private LinuxVideoDriverIssue component2() {
        return this.recommendedIssue;
    }

    /*
     * WARNING - void declaration
     */
    private static LinuxVideoDriverAssessment copy(LinuxVideoDriverIssue blockingIssue, LinuxVideoDriverIssue recommendedIssue) {
        void var1_1;
        LinuxVideoDriverIssue linuxVideoDriverIssue;
        return new LinuxVideoDriverAssessment(linuxVideoDriverIssue, (LinuxVideoDriverIssue)var1_1);
    }

    private static /* synthetic */ LinuxVideoDriverAssessment copy$default$6a439024(LinuxVideoDriverAssessment object, LinuxVideoDriverIssue linuxVideoDriverIssue, LinuxVideoDriverIssue linuxVideoDriverIssue2, int n) {
        if ((n & 1) != 0) {
            linuxVideoDriverIssue = ((LinuxVideoDriverAssessment)object).blockingIssue;
        }
        if ((n & 2) != 0) {
            linuxVideoDriverIssue2 = ((LinuxVideoDriverAssessment)object).recommendedIssue;
        }
        LinuxVideoDriverIssue linuxVideoDriverIssue3 = linuxVideoDriverIssue;
        linuxVideoDriverIssue = linuxVideoDriverIssue2;
        object = linuxVideoDriverIssue3;
        return new LinuxVideoDriverAssessment((LinuxVideoDriverIssue)object, linuxVideoDriverIssue);
    }

    public final String toString() {
        return "LinuxVideoDriverAssessment(blockingIssue=" + this.blockingIssue + ", recommendedIssue=" + this.recommendedIssue + ")";
    }

    public final int hashCode() {
        int n = this.blockingIssue == null ? 0 : this.blockingIssue.hashCode();
        n = n * 31 + (this.recommendedIssue == null ? 0 : this.recommendedIssue.hashCode());
        return n;
    }

    public final boolean equals(Object other) {
        LinuxVideoDriverAssessment linuxVideoDriverAssessment;
        if (this == other) {
            return true;
        }
        if (!(other instanceof LinuxVideoDriverAssessment)) {
            return false;
        }
        linuxVideoDriverAssessment = linuxVideoDriverAssessment;
        if (!Intrinsics.areEqual((Object)this.blockingIssue, (Object)linuxVideoDriverAssessment.blockingIssue)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.recommendedIssue, (Object)linuxVideoDriverAssessment.recommendedIssue);
    }
}

