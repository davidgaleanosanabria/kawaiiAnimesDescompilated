package com.darkdeveloper.kawaiianimes.ui.player.mpv;

import com.sun.jna.Pointer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GlContextBridge.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/mpv/GlContextBridge.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0015\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0006H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH&J\b\u0010\u000b\u001a\u00020\tH&J\b\u0010\f\u001a\u00020\tH&J\b\u0010\r\u001a\u00020\tH&J \u0010\u000e\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010H&J\b\u0010\u0015\u001a\u00020\u0006H\u0016J\b\u0010\u0016\u001a\u00020\u0006H&J\b\u0010\u0017\u001a\u00020\u0003H\u0016J\u0018\u0010\u0018\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001bH\u0016R\u0012\u0010\u0011\u001a\u00020\u0012X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001cÀ\u0006\u0003"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/GlContextBridge;", "", "init", "", "makeCurrent", "detachCurrent", "", "ensureFbo", "width", "", "height", "getFbo", "getFboWidth", "getFboHeight", "readPixels", "buffer", "Lcom/sun/jna/Pointer;", "getProcAddress", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/GetProcAddressCallback;", "getGetProcAddress", "()Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/GetProcAddressCallback;", "finishPendingWork", "destroy", "supportsPbo", "beginAsyncReadback", "readAsyncResult", "pixels", "", "KawaiiAnimesKMP:composeApp"})
public interface GlContextBridge {
    boolean init();

    boolean makeCurrent();

    void detachCurrent();

    boolean ensureFbo(int width, int height);

    int getFbo();

    int getFboWidth();

    int getFboHeight();

    void readPixels(int width, int height, Pointer buffer);

    GetProcAddressCallback getGetProcAddress();

    void destroy();

    /* JADX INFO: compiled from: GlContextBridge.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/mpv/GlContextBridge$DefaultImpls.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 816)
    public static final class DefaultImpls {
        @Deprecated
        public static void finishPendingWork(GlContextBridge $this) {
            $this.finishPendingWork();
        }

        @Deprecated
        public static boolean supportsPbo(GlContextBridge $this) {
            return $this.supportsPbo();
        }

        @Deprecated
        public static void beginAsyncReadback(GlContextBridge $this, int width, int height) {
            $this.beginAsyncReadback(width, height);
        }

        @Deprecated
        public static boolean readAsyncResult(GlContextBridge $this, int[] pixels) {
            Intrinsics.checkNotNullParameter(pixels, "pixels");
            return $this.readAsyncResult(pixels);
        }
    }

    default void finishPendingWork() {
    }

    default boolean supportsPbo() {
        return false;
    }

    default void beginAsyncReadback(int width, int height) {
    }

    default boolean readAsyncResult(int[] pixels) {
        Intrinsics.checkNotNullParameter(pixels, "pixels");
        return false;
    }
}
