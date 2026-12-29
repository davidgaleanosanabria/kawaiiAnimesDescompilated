package com.darkdeveloper.kawaiianimes.ui.player.platform;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PlatformPlayer.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/DesktopPlaybackBackend.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b!\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\f\u0010\u001c\u001a\u00020\r*\u00020\u0003H\u0002J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\rHÆ\u0003Jm\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0014\u0010,\u001a\u00020\r2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010.\u001a\u00020/HÖ\u0081\u0004J\n\u00100\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001d\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001bR\u0011\u0010\u001f\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b \u0010\u0011Ê\u0001\f\b2\u0012\b\b3\u0012\u0004\b\u0003\u0010\u0002¨\u00061"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopPlaybackBackend;", "", "codec", "", "hwdec", "gpuContext", "pixelFormat", "codecProfile", "hardwarePixelFormat", "hwdecInterop", "videoWidth", "videoHeight", "zeroCopy", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getCodec", "()Ljava/lang/String;", "getHwdec", "getGpuContext", "getPixelFormat", "getCodecProfile", "getHardwarePixelFormat", "getHwdecInterop", "getVideoWidth", "getVideoHeight", "getZeroCopy", "()Z", "isKnownMpvValue", "hasUsableLinuxVideoOutput", "getHasUsableLinuxVideoOutput", "linuxFailureMessage", "getLinuxFailureMessage", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class DesktopPlaybackBackend {
    private final String codec;
    private final String hwdec;
    private final String gpuContext;
    private final String pixelFormat;
    private final String codecProfile;
    private final String hardwarePixelFormat;
    private final String hwdecInterop;
    private final String videoWidth;
    private final String videoHeight;
    private final boolean zeroCopy;

    @JvmField
    private static int $stable;

    private String component1() {
        return this.codec;
    }

    private String component2() {
        return this.hwdec;
    }

    private String component3() {
        return this.gpuContext;
    }

    private String component4() {
        return this.pixelFormat;
    }

    private String component5() {
        return this.codecProfile;
    }

    private String component6() {
        return this.hardwarePixelFormat;
    }

    private String component7() {
        return this.hwdecInterop;
    }

    private String component8() {
        return this.videoWidth;
    }

    private String component9() {
        return this.videoHeight;
    }

    private boolean component10() {
        return this.zeroCopy;
    }

    private static DesktopPlaybackBackend copy(String codec, String hwdec, String gpuContext, String pixelFormat, String codecProfile, String hardwarePixelFormat, String hwdecInterop, String videoWidth, String videoHeight, boolean zeroCopy) {
        Intrinsics.checkNotNullParameter(codec, "codec");
        Intrinsics.checkNotNullParameter(hwdec, "hwdec");
        Intrinsics.checkNotNullParameter(gpuContext, "gpuContext");
        Intrinsics.checkNotNullParameter(pixelFormat, "pixelFormat");
        Intrinsics.checkNotNullParameter(codecProfile, "codecProfile");
        Intrinsics.checkNotNullParameter(hardwarePixelFormat, "hardwarePixelFormat");
        Intrinsics.checkNotNullParameter(hwdecInterop, "hwdecInterop");
        Intrinsics.checkNotNullParameter(videoWidth, "videoWidth");
        Intrinsics.checkNotNullParameter(videoHeight, "videoHeight");
        return new DesktopPlaybackBackend(codec, hwdec, gpuContext, pixelFormat, codecProfile, hardwarePixelFormat, hwdecInterop, videoWidth, videoHeight, zeroCopy);
    }

    public final String toString() {
        return "DesktopPlaybackBackend(codec=" + this.codec + ", hwdec=" + this.hwdec + ", gpuContext=" + this.gpuContext + ", pixelFormat=" + this.pixelFormat + ", codecProfile=" + this.codecProfile + ", hardwarePixelFormat=" + this.hardwarePixelFormat + ", hwdecInterop=" + this.hwdecInterop + ", videoWidth=" + this.videoWidth + ", videoHeight=" + this.videoHeight + ", zeroCopy=" + this.zeroCopy + ")";
    }

    public final int hashCode() {
        return (((((((((((((((((this.codec.hashCode() * 31) + this.hwdec.hashCode()) * 31) + this.gpuContext.hashCode()) * 31) + this.pixelFormat.hashCode()) * 31) + this.codecProfile.hashCode()) * 31) + this.hardwarePixelFormat.hashCode()) * 31) + this.hwdecInterop.hashCode()) * 31) + this.videoWidth.hashCode()) * 31) + this.videoHeight.hashCode()) * 31) + Boolean.hashCode(this.zeroCopy);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DesktopPlaybackBackend)) {
            return false;
        }
        DesktopPlaybackBackend desktopPlaybackBackend = (DesktopPlaybackBackend) other;
        return Intrinsics.areEqual(this.codec, desktopPlaybackBackend.codec) && Intrinsics.areEqual(this.hwdec, desktopPlaybackBackend.hwdec) && Intrinsics.areEqual(this.gpuContext, desktopPlaybackBackend.gpuContext) && Intrinsics.areEqual(this.pixelFormat, desktopPlaybackBackend.pixelFormat) && Intrinsics.areEqual(this.codecProfile, desktopPlaybackBackend.codecProfile) && Intrinsics.areEqual(this.hardwarePixelFormat, desktopPlaybackBackend.hardwarePixelFormat) && Intrinsics.areEqual(this.hwdecInterop, desktopPlaybackBackend.hwdecInterop) && Intrinsics.areEqual(this.videoWidth, desktopPlaybackBackend.videoWidth) && Intrinsics.areEqual(this.videoHeight, desktopPlaybackBackend.videoHeight) && this.zeroCopy == desktopPlaybackBackend.zeroCopy;
    }

    public DesktopPlaybackBackend(String codec, String hwdec, String gpuContext, String pixelFormat, String codecProfile, String hardwarePixelFormat, String hwdecInterop, String videoWidth, String videoHeight, boolean zeroCopy) {
        Intrinsics.checkNotNullParameter(codec, "codec");
        Intrinsics.checkNotNullParameter(hwdec, "hwdec");
        Intrinsics.checkNotNullParameter(gpuContext, "gpuContext");
        Intrinsics.checkNotNullParameter(pixelFormat, "pixelFormat");
        Intrinsics.checkNotNullParameter(codecProfile, "codecProfile");
        Intrinsics.checkNotNullParameter(hardwarePixelFormat, "hardwarePixelFormat");
        Intrinsics.checkNotNullParameter(hwdecInterop, "hwdecInterop");
        Intrinsics.checkNotNullParameter(videoWidth, "videoWidth");
        Intrinsics.checkNotNullParameter(videoHeight, "videoHeight");
        this.codec = codec;
        this.hwdec = hwdec;
        this.gpuContext = gpuContext;
        this.pixelFormat = pixelFormat;
        this.codecProfile = codecProfile;
        this.hardwarePixelFormat = hardwarePixelFormat;
        this.hwdecInterop = hwdecInterop;
        this.videoWidth = videoWidth;
        this.videoHeight = videoHeight;
        this.zeroCopy = zeroCopy;
    }

    private /* synthetic */ DesktopPlaybackBackend(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z, int i) {
        this(str, str2, str3, str4, (i & 16) != 0 ? "unknown" : str5, (i & 32) != 0 ? "unknown" : str6, (i & 64) != 0 ? "unknown" : str7, (i & 128) != 0 ? "unknown" : str8, (i & 256) != 0 ? "unknown" : str9, (i & 512) != 0 ? false : z);
    }

    public final String getCodec() {
        return this.codec;
    }

    public final String getHwdec() {
        return this.hwdec;
    }

    public final String getGpuContext() {
        return this.gpuContext;
    }

    public final String getPixelFormat() {
        return this.pixelFormat;
    }

    private String getCodecProfile() {
        return this.codecProfile;
    }

    private String getHardwarePixelFormat() {
        return this.hardwarePixelFormat;
    }

    private String getHwdecInterop() {
        return this.hwdecInterop;
    }

    private String getVideoWidth() {
        return this.videoWidth;
    }

    private String getVideoHeight() {
        return this.videoHeight;
    }

    private boolean getZeroCopy() {
        return this.zeroCopy;
    }

    private static boolean isKnownMpvValue(String $this$isKnownMpvValue) {
        return (!StringsKt.isBlank($this$isKnownMpvValue)) && !StringsKt.equals($this$isKnownMpvValue, "unknown", true);
    }

    public final boolean getHasUsableLinuxVideoOutput() {
        return isKnownMpvValue(this.codec) && isKnownMpvValue(this.gpuContext) && isKnownMpvValue(this.pixelFormat);
    }

    public final String getLinuxFailureMessage() {
        if (!isKnownMpvValue(this.gpuContext)) {
            return "No se pudo crear el contexto gráfico necesario para mostrar el video. Actualiza el controlador gráfico o prueba una sesión X11/XWayland compatible.";
        }
        return "No se pudo inicializar el decodificador de video para este capítulo. Actualiza el controlador gráfico y vuelve a intentarlo.";
    }

    private static /* synthetic */ DesktopPlaybackBackend copy$default$60149d3c(DesktopPlaybackBackend desktopPlaybackBackend, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z, int i) {
        if ((i & 1) != 0) {
            str = desktopPlaybackBackend.codec;
        }
        if ((i & 2) != 0) {
            str2 = desktopPlaybackBackend.hwdec;
        }
        if ((i & 4) != 0) {
            str3 = desktopPlaybackBackend.gpuContext;
        }
        if ((i & 8) != 0) {
            str4 = desktopPlaybackBackend.pixelFormat;
        }
        if ((i & 16) != 0) {
            str5 = desktopPlaybackBackend.codecProfile;
        }
        if ((i & 32) != 0) {
            str6 = desktopPlaybackBackend.hardwarePixelFormat;
        }
        if ((i & 64) != 0) {
            str7 = desktopPlaybackBackend.hwdecInterop;
        }
        if ((i & 128) != 0) {
            str8 = desktopPlaybackBackend.videoWidth;
        }
        if ((i & 256) != 0) {
            str9 = desktopPlaybackBackend.videoHeight;
        }
        if ((i & 512) != 0) {
            z = desktopPlaybackBackend.zeroCopy;
        }
        String str10 = str;
        String str11 = str2;
        String str12 = str3;
        String str13 = str4;
        String str14 = str5;
        String str15 = str6;
        String str16 = str7;
        String str17 = str8;
        String str18 = str9;
        Intrinsics.checkNotNullParameter(str10, "codec");
        Intrinsics.checkNotNullParameter(str11, "hwdec");
        Intrinsics.checkNotNullParameter(str12, "gpuContext");
        Intrinsics.checkNotNullParameter(str13, "pixelFormat");
        Intrinsics.checkNotNullParameter(str14, "codecProfile");
        Intrinsics.checkNotNullParameter(str15, "hardwarePixelFormat");
        Intrinsics.checkNotNullParameter(str16, "hwdecInterop");
        Intrinsics.checkNotNullParameter(str17, "videoWidth");
        Intrinsics.checkNotNullParameter(str18, "videoHeight");
        return new DesktopPlaybackBackend(str10, str11, str12, str13, str14, str15, str16, str17, str18, z);
    }
}
