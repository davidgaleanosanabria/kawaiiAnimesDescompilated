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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J8\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0016J\u0014\u0010\u0017\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aH\u00d6\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b\u00ca\u0001\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u001c"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopMediaDiagnostics;", "", "presentationMode", "", "presentationAccelerated", "", "presentationInfo", "decoderBackend", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "getPresentationMode", "()Ljava/lang/String;", "getPresentationAccelerated", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getPresentationInfo", "getDecoderBackend", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopMediaDiagnostics;", "equals", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class DesktopMediaDiagnostics {
    private final String presentationMode;
    private final Boolean presentationAccelerated;
    private final String presentationInfo;
    private final String decoderBackend;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public DesktopMediaDiagnostics(String presentationMode, Boolean presentationAccelerated, String presentationInfo, String decoderBackend) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)presentationMode, (String)"presentationMode");
        Intrinsics.checkNotNullParameter((Object)presentationInfo, (String)"presentationInfo");
        Intrinsics.checkNotNullParameter((Object)decoderBackend, (String)"decoderBackend");
        this.presentationMode = var1_1;
        this.presentationAccelerated = var2_2;
        this.presentationInfo = var3_3;
        this.decoderBackend = decoderBackend;
    }

    private String getPresentationMode() {
        return this.presentationMode;
    }

    private Boolean getPresentationAccelerated() {
        return this.presentationAccelerated;
    }

    private String getPresentationInfo() {
        return this.presentationInfo;
    }

    private String getDecoderBackend() {
        return this.decoderBackend;
    }

    private String component1() {
        return this.presentationMode;
    }

    private Boolean component2() {
        return this.presentationAccelerated;
    }

    private String component3() {
        return this.presentationInfo;
    }

    private String component4() {
        return this.decoderBackend;
    }

    /*
     * WARNING - void declaration
     */
    private static DesktopMediaDiagnostics copy(String presentationMode, Boolean presentationAccelerated, String presentationInfo, String decoderBackend) {
        void var3_3;
        void var2_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)presentationMode, (String)"presentationMode");
        Intrinsics.checkNotNullParameter((Object)presentationInfo, (String)"presentationInfo");
        Intrinsics.checkNotNullParameter((Object)decoderBackend, (String)"decoderBackend");
        return new DesktopMediaDiagnostics(string2, (Boolean)var1_1, (String)var2_2, (String)var3_3);
    }

    private static /* synthetic */ DesktopMediaDiagnostics copy$default$66ed98bf(DesktopMediaDiagnostics object, String object2, Boolean object3, String string2, String string3, int n) {
        if ((n & 1) != 0) {
            object2 = ((DesktopMediaDiagnostics)object).presentationMode;
        }
        if ((n & 2) != 0) {
            object3 = ((DesktopMediaDiagnostics)object).presentationAccelerated;
        }
        if ((n & 4) != 0) {
            string2 = ((DesktopMediaDiagnostics)object).presentationInfo;
        }
        if ((n & 8) != 0) {
            string3 = ((DesktopMediaDiagnostics)object).decoderBackend;
        }
        String string4 = object2;
        Boolean bl = object3;
        String string5 = string2;
        string2 = string3;
        object3 = string5;
        object2 = bl;
        object = string4;
        Intrinsics.checkNotNullParameter((Object)string4, (String)"presentationMode");
        Intrinsics.checkNotNullParameter((Object)object3, (String)"presentationInfo");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"decoderBackend");
        return new DesktopMediaDiagnostics((String)object, (Boolean)object2, (String)object3, string2);
    }

    public final String toString() {
        return "DesktopMediaDiagnostics(presentationMode=" + this.presentationMode + ", presentationAccelerated=" + this.presentationAccelerated + ", presentationInfo=" + this.presentationInfo + ", decoderBackend=" + this.decoderBackend + ")";
    }

    public final int hashCode() {
        int n = this.presentationMode.hashCode();
        n = n * 31 + (this.presentationAccelerated == null ? 0 : ((Object)this.presentationAccelerated).hashCode());
        n = n * 31 + this.presentationInfo.hashCode();
        n = n * 31 + this.decoderBackend.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        DesktopMediaDiagnostics desktopMediaDiagnostics;
        if (this == other) {
            return true;
        }
        if (!(other instanceof DesktopMediaDiagnostics)) {
            return false;
        }
        desktopMediaDiagnostics = desktopMediaDiagnostics;
        if (!Intrinsics.areEqual((Object)this.presentationMode, (Object)desktopMediaDiagnostics.presentationMode)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.presentationAccelerated, (Object)desktopMediaDiagnostics.presentationAccelerated)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.presentationInfo, (Object)desktopMediaDiagnostics.presentationInfo)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.decoderBackend, (Object)desktopMediaDiagnostics.decoderBackend);
    }
}

