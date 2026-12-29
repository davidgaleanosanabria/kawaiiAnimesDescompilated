/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sun.jna.Pointer
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.player.mpv;

import com.darkdeveloper.kawaiianimes.ui.player.mpv.GetProcAddressCallback;
import com.sun.jna.Pointer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0015\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0006H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH&J\b\u0010\u000b\u001a\u00020\tH&J\b\u0010\f\u001a\u00020\tH&J\b\u0010\r\u001a\u00020\tH&J \u0010\u000e\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010H&J\b\u0010\u0015\u001a\u00020\u0006H\u0016J\b\u0010\u0016\u001a\u00020\u0006H&J\b\u0010\u0017\u001a\u00020\u0003H\u0016J\u0018\u0010\u0018\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001bH\u0016R\u0012\u0010\u0011\u001a\u00020\u0012X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014\u00a8\u0006\u001c\u00c0\u0006\u0003"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/GlContextBridge;", "", "init", "", "makeCurrent", "detachCurrent", "", "ensureFbo", "width", "", "height", "getFbo", "getFboWidth", "getFboHeight", "readPixels", "buffer", "Lcom/sun/jna/Pointer;", "getProcAddress", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/GetProcAddressCallback;", "getGetProcAddress", "()Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/GetProcAddressCallback;", "finishPendingWork", "destroy", "supportsPbo", "beginAsyncReadback", "readAsyncResult", "pixels", "", "KawaiiAnimesKMP:composeApp"})
public interface GlContextBridge {
    public boolean init();

    public boolean makeCurrent();

    public void detachCurrent();

    public boolean ensureFbo(int var1, int var2);

    public int getFbo();

    public int getFboWidth();

    public int getFboHeight();

    public void readPixels(int var1, int var2, Pointer var3);

    public GetProcAddressCallback getGetProcAddress();

    default public void finishPendingWork() {
    }

    public void destroy();

    default public boolean supportsPbo() {
        return false;
    }

    default public void beginAsyncReadback(int width, int height) {
    }

    default public boolean readAsyncResult(int[] pixels) {
        Intrinsics.checkNotNullParameter((Object)pixels, (String)"pixels");
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ void access$beginAsyncReadback$jd(GlContextBridge $this, int width, int height) {
        void var2_2;
        void var1_1;
        $this.beginAsyncReadback((int)var1_1, (int)var2_2);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ boolean access$readAsyncResult$jd(GlContextBridge $this, int[] pixels) {
        void var1_1;
        return $this.readAsyncResult((int[])var1_1);
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=816)
    public static final class DefaultImpls {
        @Deprecated
        public static void finishPendingWork(GlContextBridge $this) {
            $this.finishPendingWork();
        }

        @Deprecated
        public static boolean supportsPbo(GlContextBridge $this) {
            return $this.supportsPbo();
        }

        /*
         * WARNING - void declaration
         */
        @Deprecated
        public static void beginAsyncReadback(GlContextBridge $this, int width, int height) {
            void var2_2;
            void var1_1;
            GlContextBridge.access$beginAsyncReadback$jd($this, (int)var1_1, (int)var2_2);
        }

        /*
         * WARNING - void declaration
         */
        @Deprecated
        public static boolean readAsyncResult(GlContextBridge $this, int[] pixels) {
            void var1_1;
            GlContextBridge glContextBridge;
            Intrinsics.checkNotNullParameter((Object)pixels, (String)"pixels");
            return GlContextBridge.access$readAsyncResult$jd(glContextBridge, (int[])var1_1);
        }
    }
}

