package com.darkdeveloper.kawaiianimes.ui.player.mpv;

import com.sun.jna.Library;
import com.sun.jna.Pointer;
import com.sun.jna.ptr.IntByReference;
import com.sun.jna.ptr.PointerByReference;
import kotlin.Metadata;

/* JADX INFO: compiled from: CglContext.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/mpv/CGL.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\"\u0010\n\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u0007H&J\u0012\u0010\u000e\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u000bH&J\n\u0010\u000f\u001a\u0004\u0018\u00010\u000bH&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000bH&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u000bH&¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/CGL;", "Lcom/sun/jna/Library;", "CGLChoosePixelFormat", "", "attribs", "", "pix", "Lcom/sun/jna/ptr/PointerByReference;", "npix", "Lcom/sun/jna/ptr/IntByReference;", "CGLCreateContext", "Lcom/sun/jna/Pointer;", "share", "ctx", "CGLSetCurrentContext", "CGLGetCurrentContext", "CGLDestroyContext", "CGLDestroyPixelFormat", "Companion", "KawaiiAnimesKMP:composeApp"})
public interface CGL extends Library {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final int kCGLPFAOpenGLProfile = 99;
    public static final int kCGLOGLPVersion_3_2_Core = 12800;
    public static final int kCGLPFAColorSize = 8;
    public static final int kCGLPFAAlphaSize = 11;
    public static final int kCGLPFAAccelerated = 73;

    int CGLChoosePixelFormat(int[] attribs, PointerByReference pix, IntByReference npix);

    int CGLCreateContext(Pointer pix, Pointer share, PointerByReference ctx);

    int CGLSetCurrentContext(Pointer ctx);

    Pointer CGLGetCurrentContext();

    int CGLDestroyContext(Pointer ctx);

    int CGLDestroyPixelFormat(Pointer pix);

    /* JADX INFO: compiled from: CglContext.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/mpv/CGL$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/CGL$Companion;", "", "<init>", "()V", "kCGLPFAOpenGLProfile", "", "kCGLOGLPVersion_3_2_Core", "kCGLPFAColorSize", "kCGLPFAAlphaSize", "kCGLPFAAccelerated", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int kCGLPFAOpenGLProfile = 99;
        public static final int kCGLOGLPVersion_3_2_Core = 12800;
        public static final int kCGLPFAColorSize = 8;
        public static final int kCGLPFAAlphaSize = 11;
        public static final int kCGLPFAAccelerated = 73;

        private Companion() {
        }
    }
}
