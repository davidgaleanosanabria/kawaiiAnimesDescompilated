/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sun.jna.Library
 *  com.sun.jna.Pointer
 *  kotlin.Metadata
 */
package com.darkdeveloper.kawaiianimes.ui.player.mpv;

import com.sun.jna.Library;
import com.sun.jna.Pointer;
import kotlin.Metadata;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\bf\u0018\u0000 (2\u00020\u0001:\u0001(J\"\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J,\u0010\t\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\f\u001a\u00020\rH&J \u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003H&J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003H&J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0014\u001a\u00020\u0015H&J\u0018\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0006H&JR\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010\u0003H&J \u0010\"\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u0006H&J@\u0010%\u001a\u00020\u00122\u0006\u0010&\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0003H&\u00a8\u0006)\u00c0\u0006\u0003"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/GLX;", "Lcom/sun/jna/Library;", "glXChooseVisual", "Lcom/sun/jna/Pointer;", "display", "screen", "", "attribList", "", "glXCreateContext", "visInfo", "shareList", "direct", "", "glXMakeCurrent", "drawable", "ctx", "glXDestroyContext", "", "glXGetProcAddress", "name", "", "glBindTexture", "target", "texture", "glTexImage2D", "level", "internalFormat", "width", "height", "border", "format", "type", "data", "glTexParameteri", "pname", "param", "glReadPixels", "x", "y", "Companion", "KawaiiAnimesKMP:composeApp"})
public interface GLX
extends Library {
    public static final Companion Companion = com.darkdeveloper.kawaiianimes.ui.player.mpv.GLX$Companion.$$INSTANCE;
    public static final int GLX_RGBA = 4;
    public static final int GLX_DOUBLEBUFFER = 5;
    public static final int GLX_DEPTH_SIZE = 12;
    public static final int GL_TEXTURE_2D = 3553;
    public static final int GL_RGBA = 6408;
    public static final int GL_BGRA = 32993;
    public static final int GL_RGBA8 = 32856;
    public static final int GL_UNSIGNED_BYTE = 5121;
    public static final int GL_UNSIGNED_INT_8_8_8_8_REV = 33639;
    public static final int GL_TEXTURE_MIN_FILTER = 10241;
    public static final int GL_TEXTURE_MAG_FILTER = 10240;
    public static final int GL_LINEAR = 9729;

    public Pointer glXChooseVisual(Pointer var1, int var2, int[] var3);

    public Pointer glXCreateContext(Pointer var1, Pointer var2, Pointer var3, boolean var4);

    public boolean glXMakeCurrent(Pointer var1, Pointer var2, Pointer var3);

    public void glXDestroyContext(Pointer var1, Pointer var2);

    public Pointer glXGetProcAddress(String var1);

    public void glBindTexture(int var1, int var2);

    public void glTexImage2D(int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, Pointer var9);

    public void glTexParameteri(int var1, int var2, int var3);

    public void glReadPixels(int var1, int var2, int var3, int var4, int var5, int var6, Pointer var7);

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/GLX$Companion;", "", "<init>", "()V", "GLX_RGBA", "", "GLX_DOUBLEBUFFER", "GLX_DEPTH_SIZE", "GL_TEXTURE_2D", "GL_RGBA", "GL_BGRA", "GL_RGBA8", "GL_UNSIGNED_BYTE", "GL_UNSIGNED_INT_8_8_8_8_REV", "GL_TEXTURE_MIN_FILTER", "GL_TEXTURE_MAG_FILTER", "GL_LINEAR", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE;
        public static final int GLX_RGBA = 4;
        public static final int GLX_DOUBLEBUFFER = 5;
        public static final int GLX_DEPTH_SIZE = 12;
        public static final int GL_TEXTURE_2D = 3553;
        public static final int GL_RGBA = 6408;
        public static final int GL_BGRA = 32993;
        public static final int GL_RGBA8 = 32856;
        public static final int GL_UNSIGNED_BYTE = 5121;
        public static final int GL_UNSIGNED_INT_8_8_8_8_REV = 33639;
        public static final int GL_TEXTURE_MIN_FILTER = 10241;
        public static final int GL_TEXTURE_MAG_FILTER = 10240;
        public static final int GL_LINEAR = 9729;

        private Companion() {
        }

        static {
            $$INSTANCE = new Companion();
        }
    }
}

