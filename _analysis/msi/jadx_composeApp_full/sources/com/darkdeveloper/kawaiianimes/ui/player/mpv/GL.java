package com.darkdeveloper.kawaiianimes.ui.player.mpv;

import com.sun.jna.Library;
import com.sun.jna.Pointer;
import kotlin.Metadata;

/* JADX INFO: compiled from: CglContext.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/mpv/GL.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u0000 42\u00020\u0001:\u00014J\b\u0010\u0002\u001a\u00020\u0003H&J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H&JR\u0010\r\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H&J \u0010\u0017\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0006H&J\u0018\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\bH&J\u0018\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\bH&J\u0018\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0006H&J0\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H&J\u0010\u0010\"\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H&J@\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0016H&J(\u0010&\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006H&J\u0018\u0010'\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\bH&J\u0018\u0010)\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\bH&J\u0018\u0010*\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u0006H&J*\u0010,\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010-\u001a\u00020.2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010/\u001a\u00020\u0006H&J\u001a\u00100\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u0006H&J\u0010\u00102\u001a\u0002032\u0006\u0010\u000b\u001a\u00020\u0006H&¨\u00065À\u0006\u0003"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/GL;", "Lcom/sun/jna/Library;", "glFinish", "", "glGenTextures", "n", "", "textures", "", "glDeleteTextures", "glBindTexture", "target", "texture", "glTexImage2D", "level", "internalFormat", "width", "height", "border", "format", "type", "data", "Lcom/sun/jna/Pointer;", "glTexParameteri", "pname", "param", "glGenFramebuffers", "framebuffers", "glDeleteFramebuffers", "glBindFramebuffer", "framebuffer", "glFramebufferTexture2D", "attachment", "textarget", "glCheckFramebufferStatus", "glReadPixels", "x", "y", "glViewport", "glGenBuffers", "buffers", "glDeleteBuffers", "glBindBuffer", "buffer", "glBufferData", "size", "", "usage", "glMapBuffer", "access", "glUnmapBuffer", "", "Companion", "KawaiiAnimesKMP:composeApp"})
public interface GL extends Library {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final int GL_TEXTURE_2D = 3553;
    public static final int GL_RGBA = 6408;
    public static final int GL_BGRA = 32993;
    public static final int GL_RGBA8 = 32856;
    public static final int GL_UNSIGNED_BYTE = 5121;
    public static final int GL_UNSIGNED_INT_8_8_8_8_REV = 33639;
    public static final int GL_TEXTURE_MIN_FILTER = 10241;
    public static final int GL_TEXTURE_MAG_FILTER = 10240;
    public static final int GL_LINEAR = 9729;
    public static final int GL_FRAMEBUFFER = 36160;
    public static final int GL_COLOR_ATTACHMENT0 = 36064;
    public static final int GL_FRAMEBUFFER_COMPLETE = 36053;
    public static final int GL_PIXEL_PACK_BUFFER = 35051;
    public static final int GL_STREAM_READ = 35041;
    public static final int GL_READ_ONLY = 35000;

    void glFinish();

    void glGenTextures(int n, int[] textures);

    void glDeleteTextures(int n, int[] textures);

    void glBindTexture(int target, int texture);

    void glTexImage2D(int target, int level, int internalFormat, int width, int height, int border, int format, int type, Pointer data);

    void glTexParameteri(int target, int pname, int param);

    void glGenFramebuffers(int n, int[] framebuffers);

    void glDeleteFramebuffers(int n, int[] framebuffers);

    void glBindFramebuffer(int target, int framebuffer);

    void glFramebufferTexture2D(int target, int attachment, int textarget, int texture, int level);

    int glCheckFramebufferStatus(int target);

    void glReadPixels(int x, int y, int width, int height, int format, int type, Pointer data);

    void glViewport(int x, int y, int width, int height);

    void glGenBuffers(int n, int[] buffers);

    void glDeleteBuffers(int n, int[] buffers);

    void glBindBuffer(int target, int buffer);

    void glBufferData(int target, long size, Pointer data, int usage);

    Pointer glMapBuffer(int target, int access);

    boolean glUnmapBuffer(int target);

    /* JADX INFO: compiled from: CglContext.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/mpv/GL$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/GL$Companion;", "", "<init>", "()V", "GL_TEXTURE_2D", "", "GL_RGBA", "GL_BGRA", "GL_RGBA8", "GL_UNSIGNED_BYTE", "GL_UNSIGNED_INT_8_8_8_8_REV", "GL_TEXTURE_MIN_FILTER", "GL_TEXTURE_MAG_FILTER", "GL_LINEAR", "GL_FRAMEBUFFER", "GL_COLOR_ATTACHMENT0", "GL_FRAMEBUFFER_COMPLETE", "GL_PIXEL_PACK_BUFFER", "GL_STREAM_READ", "GL_READ_ONLY", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int GL_TEXTURE_2D = 3553;
        public static final int GL_RGBA = 6408;
        public static final int GL_BGRA = 32993;
        public static final int GL_RGBA8 = 32856;
        public static final int GL_UNSIGNED_BYTE = 5121;
        public static final int GL_UNSIGNED_INT_8_8_8_8_REV = 33639;
        public static final int GL_TEXTURE_MIN_FILTER = 10241;
        public static final int GL_TEXTURE_MAG_FILTER = 10240;
        public static final int GL_LINEAR = 9729;
        public static final int GL_FRAMEBUFFER = 36160;
        public static final int GL_COLOR_ATTACHMENT0 = 36064;
        public static final int GL_FRAMEBUFFER_COMPLETE = 36053;
        public static final int GL_PIXEL_PACK_BUFFER = 35051;
        public static final int GL_STREAM_READ = 35041;
        public static final int GL_READ_ONLY = 35000;

        private Companion() {
        }
    }
}
