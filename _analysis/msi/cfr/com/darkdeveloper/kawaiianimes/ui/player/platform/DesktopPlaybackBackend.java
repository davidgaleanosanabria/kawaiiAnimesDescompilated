/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.ui.player.platform;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b!\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u00a2\u0006\u0004\b\u000e\u0010\u000fJ\f\u0010\u001c\u001a\u00020\r*\u00020\u0003H\u0002J\t\u0010!\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\"\u001a\u00020\u0003H\u00c6\u0003J\t\u0010#\u001a\u00020\u0003H\u00c6\u0003J\t\u0010$\u001a\u00020\u0003H\u00c6\u0003J\t\u0010%\u001a\u00020\u0003H\u00c6\u0003J\t\u0010&\u001a\u00020\u0003H\u00c6\u0003J\t\u0010'\u001a\u00020\u0003H\u00c6\u0003J\t\u0010(\u001a\u00020\u0003H\u00c6\u0003J\t\u0010)\u001a\u00020\u0003H\u00c6\u0003J\t\u0010*\u001a\u00020\rH\u00c6\u0003Jm\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\rH\u00c6\u0001J\u0014\u0010,\u001a\u00020\r2\b\u0010-\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010.\u001a\u00020/H\u00d6\u0081\u0004J\n\u00100\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\f\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001d\u001a\u00020\r8F\u00a2\u0006\u0006\u001a\u0004\b\u001e\u0010\u001bR\u0011\u0010\u001f\u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\b \u0010\u0011\u00ca\u0001\f\b2\u0012\b\b3\u0012\u0004\b\u0003\u0010\u0002\u00a8\u00061"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopPlaybackBackend;", "", "codec", "", "hwdec", "gpuContext", "pixelFormat", "codecProfile", "hardwarePixelFormat", "hwdecInterop", "videoWidth", "videoHeight", "zeroCopy", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getCodec", "()Ljava/lang/String;", "getHwdec", "getGpuContext", "getPixelFormat", "getCodecProfile", "getHardwarePixelFormat", "getHwdecInterop", "getVideoWidth", "getVideoHeight", "getZeroCopy", "()Z", "isKnownMpvValue", "hasUsableLinuxVideoOutput", "getHasUsableLinuxVideoOutput", "linuxFailureMessage", "getLinuxFailureMessage", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class DesktopPlaybackBackend {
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

    /*
     * WARNING - void declaration
     */
    public DesktopPlaybackBackend(String codec, String hwdec, String gpuContext, String pixelFormat, String codecProfile, String hardwarePixelFormat, String hwdecInterop, String videoWidth, String videoHeight, boolean zeroCopy) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)codec, (String)"codec");
        Intrinsics.checkNotNullParameter((Object)hwdec, (String)"hwdec");
        Intrinsics.checkNotNullParameter((Object)gpuContext, (String)"gpuContext");
        Intrinsics.checkNotNullParameter((Object)pixelFormat, (String)"pixelFormat");
        Intrinsics.checkNotNullParameter((Object)codecProfile, (String)"codecProfile");
        Intrinsics.checkNotNullParameter((Object)hardwarePixelFormat, (String)"hardwarePixelFormat");
        Intrinsics.checkNotNullParameter((Object)hwdecInterop, (String)"hwdecInterop");
        Intrinsics.checkNotNullParameter((Object)videoWidth, (String)"videoWidth");
        Intrinsics.checkNotNullParameter((Object)videoHeight, (String)"videoHeight");
        this.codec = var1_1;
        this.hwdec = var2_2;
        this.gpuContext = var3_3;
        this.pixelFormat = pixelFormat;
        this.codecProfile = codecProfile;
        this.hardwarePixelFormat = hardwarePixelFormat;
        this.hwdecInterop = hwdecInterop;
        this.videoWidth = videoWidth;
        this.videoHeight = videoHeight;
        this.zeroCopy = zeroCopy;
    }

    private /* synthetic */ DesktopPlaybackBackend(String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, String string10, boolean bl, int n) {
        if ((n & 0x10) != 0) {
            string6 = "unknown";
        }
        if ((n & 0x20) != 0) {
            string7 = "unknown";
        }
        if ((n & 0x40) != 0) {
            string8 = "unknown";
        }
        if ((n & 0x80) != 0) {
            string9 = "unknown";
        }
        if ((n & 0x100) != 0) {
            string10 = "unknown";
        }
        if ((n & 0x200) != 0) {
            bl = false;
        }
        this(string2, string3, string4, string5, string6, string7, string8, string9, string10, bl);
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
        String string2;
        return !StringsKt.isBlank((CharSequence)$this$isKnownMpvValue) && !StringsKt.equals((String)string2, (String)"unknown", (boolean)true);
    }

    public final boolean getHasUsableLinuxVideoOutput() {
        return DesktopPlaybackBackend.isKnownMpvValue(this.codec) && DesktopPlaybackBackend.isKnownMpvValue(this.gpuContext) && DesktopPlaybackBackend.isKnownMpvValue(this.pixelFormat);
    }

    public final String getLinuxFailureMessage() {
        if (!DesktopPlaybackBackend.isKnownMpvValue(this.gpuContext)) {
            return "No se pudo crear el contexto gr\u00e1fico necesario para mostrar el video. Actualiza el controlador gr\u00e1fico o prueba una sesi\u00f3n X11/XWayland compatible.";
        }
        return "No se pudo inicializar el decodificador de video para este cap\u00edtulo. Actualiza el controlador gr\u00e1fico y vuelve a intentarlo.";
    }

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

    /*
     * WARNING - void declaration
     */
    private static DesktopPlaybackBackend copy(String codec, String hwdec, String gpuContext, String pixelFormat, String codecProfile, String hardwarePixelFormat, String hwdecInterop, String videoWidth, String videoHeight, boolean zeroCopy) {
        void var3_3;
        void var2_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)codec, (String)"codec");
        Intrinsics.checkNotNullParameter((Object)hwdec, (String)"hwdec");
        Intrinsics.checkNotNullParameter((Object)gpuContext, (String)"gpuContext");
        Intrinsics.checkNotNullParameter((Object)pixelFormat, (String)"pixelFormat");
        Intrinsics.checkNotNullParameter((Object)codecProfile, (String)"codecProfile");
        Intrinsics.checkNotNullParameter((Object)hardwarePixelFormat, (String)"hardwarePixelFormat");
        Intrinsics.checkNotNullParameter((Object)hwdecInterop, (String)"hwdecInterop");
        Intrinsics.checkNotNullParameter((Object)videoWidth, (String)"videoWidth");
        Intrinsics.checkNotNullParameter((Object)videoHeight, (String)"videoHeight");
        return new DesktopPlaybackBackend(string2, (String)var1_1, (String)var2_2, (String)var3_3, codecProfile, hardwarePixelFormat, hwdecInterop, videoWidth, videoHeight, zeroCopy);
    }

    private static /* synthetic */ DesktopPlaybackBackend copy$default$60149d3c(DesktopPlaybackBackend object, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, String string10, boolean bl, int n) {
        if ((n & 1) != 0) {
            string2 = ((DesktopPlaybackBackend)object).codec;
        }
        if ((n & 2) != 0) {
            string3 = ((DesktopPlaybackBackend)object).hwdec;
        }
        if ((n & 4) != 0) {
            string4 = ((DesktopPlaybackBackend)object).gpuContext;
        }
        if ((n & 8) != 0) {
            string5 = ((DesktopPlaybackBackend)object).pixelFormat;
        }
        if ((n & 0x10) != 0) {
            string6 = ((DesktopPlaybackBackend)object).codecProfile;
        }
        if ((n & 0x20) != 0) {
            string7 = ((DesktopPlaybackBackend)object).hardwarePixelFormat;
        }
        if ((n & 0x40) != 0) {
            string8 = ((DesktopPlaybackBackend)object).hwdecInterop;
        }
        if ((n & 0x80) != 0) {
            string9 = ((DesktopPlaybackBackend)object).videoWidth;
        }
        if ((n & 0x100) != 0) {
            string10 = ((DesktopPlaybackBackend)object).videoHeight;
        }
        if ((n & 0x200) != 0) {
            bl = ((DesktopPlaybackBackend)object).zeroCopy;
        }
        String string11 = string2;
        String string12 = string3;
        String string13 = string4;
        String string14 = string5;
        String string15 = string6;
        String string16 = string7;
        String string17 = string8;
        String string18 = string9;
        boolean bl2 = bl;
        string9 = string10;
        string8 = string18;
        string7 = string17;
        string6 = string16;
        string5 = string15;
        string4 = string14;
        string3 = string13;
        string2 = string12;
        object = string11;
        Intrinsics.checkNotNullParameter((Object)string11, (String)"codec");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"hwdec");
        Intrinsics.checkNotNullParameter((Object)string3, (String)"gpuContext");
        Intrinsics.checkNotNullParameter((Object)string4, (String)"pixelFormat");
        Intrinsics.checkNotNullParameter((Object)string5, (String)"codecProfile");
        Intrinsics.checkNotNullParameter((Object)string6, (String)"hardwarePixelFormat");
        Intrinsics.checkNotNullParameter((Object)string7, (String)"hwdecInterop");
        Intrinsics.checkNotNullParameter((Object)string8, (String)"videoWidth");
        Intrinsics.checkNotNullParameter((Object)string9, (String)"videoHeight");
        return new DesktopPlaybackBackend((String)object, string2, string3, string4, string5, string6, string7, string8, string9, bl2);
    }

    public final String toString() {
        return "DesktopPlaybackBackend(codec=" + this.codec + ", hwdec=" + this.hwdec + ", gpuContext=" + this.gpuContext + ", pixelFormat=" + this.pixelFormat + ", codecProfile=" + this.codecProfile + ", hardwarePixelFormat=" + this.hardwarePixelFormat + ", hwdecInterop=" + this.hwdecInterop + ", videoWidth=" + this.videoWidth + ", videoHeight=" + this.videoHeight + ", zeroCopy=" + this.zeroCopy + ")";
    }

    public final int hashCode() {
        int n = this.codec.hashCode();
        n = n * 31 + this.hwdec.hashCode();
        n = n * 31 + this.gpuContext.hashCode();
        n = n * 31 + this.pixelFormat.hashCode();
        n = n * 31 + this.codecProfile.hashCode();
        n = n * 31 + this.hardwarePixelFormat.hashCode();
        n = n * 31 + this.hwdecInterop.hashCode();
        n = n * 31 + this.videoWidth.hashCode();
        n = n * 31 + this.videoHeight.hashCode();
        n = n * 31 + Boolean.hashCode(this.zeroCopy);
        return n;
    }

    public final boolean equals(Object other) {
        DesktopPlaybackBackend desktopPlaybackBackend;
        if (this == other) {
            return true;
        }
        if (!(other instanceof DesktopPlaybackBackend)) {
            return false;
        }
        desktopPlaybackBackend = desktopPlaybackBackend;
        if (!Intrinsics.areEqual((Object)this.codec, (Object)desktopPlaybackBackend.codec)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.hwdec, (Object)desktopPlaybackBackend.hwdec)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.gpuContext, (Object)desktopPlaybackBackend.gpuContext)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.pixelFormat, (Object)desktopPlaybackBackend.pixelFormat)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.codecProfile, (Object)desktopPlaybackBackend.codecProfile)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.hardwarePixelFormat, (Object)desktopPlaybackBackend.hardwarePixelFormat)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.hwdecInterop, (Object)desktopPlaybackBackend.hwdecInterop)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.videoWidth, (Object)desktopPlaybackBackend.videoWidth)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.videoHeight, (Object)desktopPlaybackBackend.videoHeight)) {
            return false;
        }
        return this.zeroCopy == desktopPlaybackBackend.zeroCopy;
    }
}

