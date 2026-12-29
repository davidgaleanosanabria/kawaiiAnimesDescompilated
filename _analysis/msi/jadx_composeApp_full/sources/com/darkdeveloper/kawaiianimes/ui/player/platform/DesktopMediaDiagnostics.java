package com.darkdeveloper.kawaiianimes.ui.player.platform;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlatformPlayer.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/DesktopMediaDiagnostics.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J8\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0014\u0010\u0017\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000bÊ\u0001\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001c"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopMediaDiagnostics;", "", "presentationMode", "", "presentationAccelerated", "", "presentationInfo", "decoderBackend", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "getPresentationMode", "()Ljava/lang/String;", "getPresentationAccelerated", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getPresentationInfo", "getDecoderBackend", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopMediaDiagnostics;", "equals", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class DesktopMediaDiagnostics {
    private final String presentationMode;
    private final Boolean presentationAccelerated;
    private final String presentationInfo;
    private final String decoderBackend;

    @JvmField
    private static int $stable;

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

    private static DesktopMediaDiagnostics copy(String presentationMode, Boolean presentationAccelerated, String presentationInfo, String decoderBackend) {
        Intrinsics.checkNotNullParameter(presentationMode, "presentationMode");
        Intrinsics.checkNotNullParameter(presentationInfo, "presentationInfo");
        Intrinsics.checkNotNullParameter(decoderBackend, "decoderBackend");
        return new DesktopMediaDiagnostics(presentationMode, presentationAccelerated, presentationInfo, decoderBackend);
    }

    public final String toString() {
        return "DesktopMediaDiagnostics(presentationMode=" + this.presentationMode + ", presentationAccelerated=" + this.presentationAccelerated + ", presentationInfo=" + this.presentationInfo + ", decoderBackend=" + this.decoderBackend + ")";
    }

    public final int hashCode() {
        return (((((this.presentationMode.hashCode() * 31) + (this.presentationAccelerated == null ? 0 : this.presentationAccelerated.hashCode())) * 31) + this.presentationInfo.hashCode()) * 31) + this.decoderBackend.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DesktopMediaDiagnostics)) {
            return false;
        }
        DesktopMediaDiagnostics desktopMediaDiagnostics = (DesktopMediaDiagnostics) other;
        return Intrinsics.areEqual(this.presentationMode, desktopMediaDiagnostics.presentationMode) && Intrinsics.areEqual(this.presentationAccelerated, desktopMediaDiagnostics.presentationAccelerated) && Intrinsics.areEqual(this.presentationInfo, desktopMediaDiagnostics.presentationInfo) && Intrinsics.areEqual(this.decoderBackend, desktopMediaDiagnostics.decoderBackend);
    }

    public DesktopMediaDiagnostics(String presentationMode, Boolean presentationAccelerated, String presentationInfo, String decoderBackend) {
        Intrinsics.checkNotNullParameter(presentationMode, "presentationMode");
        Intrinsics.checkNotNullParameter(presentationInfo, "presentationInfo");
        Intrinsics.checkNotNullParameter(decoderBackend, "decoderBackend");
        this.presentationMode = presentationMode;
        this.presentationAccelerated = presentationAccelerated;
        this.presentationInfo = presentationInfo;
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

    private static /* synthetic */ DesktopMediaDiagnostics copy$default$66ed98bf(DesktopMediaDiagnostics desktopMediaDiagnostics, String str, Boolean bool, String str2, String str3, int i) {
        if ((i & 1) != 0) {
            str = desktopMediaDiagnostics.presentationMode;
        }
        if ((i & 2) != 0) {
            bool = desktopMediaDiagnostics.presentationAccelerated;
        }
        if ((i & 4) != 0) {
            str2 = desktopMediaDiagnostics.presentationInfo;
        }
        if ((i & 8) != 0) {
            str3 = desktopMediaDiagnostics.decoderBackend;
        }
        String str4 = str;
        String str5 = str2;
        String str6 = str3;
        Intrinsics.checkNotNullParameter(str4, "presentationMode");
        Intrinsics.checkNotNullParameter(str5, "presentationInfo");
        Intrinsics.checkNotNullParameter(str6, "decoderBackend");
        return new DesktopMediaDiagnostics(str4, bool, str5, str6);
    }
}
