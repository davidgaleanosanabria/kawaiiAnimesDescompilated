package com.darkdeveloper.kawaiianimes.ui.player.mpv;

import androidx.compose.runtime.internal.StabilityInferred;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.sun.jna.Native;
import com.sun.jna.Pointer;
import com.sun.jna.ptr.IntByReference;
import com.sun.jna.ptr.PointerByReference;
import java.io.PrintStream;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CglContext.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/mpv/CglContext.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010&\u001a\u00020\u0014H\u0016J\b\u0010'\u001a\u00020\u0014H\u0016J\b\u0010(\u001a\u00020)H\u0016J\u0018\u0010*\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\n2\u0006\u0010,\u001a\u00020\nH\u0016J\b\u0010-\u001a\u00020\nH\u0016J\b\u0010.\u001a\u00020\nH\u0016J\b\u0010/\u001a\u00020\nH\u0016J \u00100\u001a\u00020)2\u0006\u0010+\u001a\u00020\n2\u0006\u0010,\u001a\u00020\n2\u0006\u00101\u001a\u00020\u0007H\u0016J\b\u00102\u001a\u00020\u0014H\u0016J\u0018\u00103\u001a\u00020)2\u0006\u0010+\u001a\u00020\n2\u0006\u0010,\u001a\u00020\nH\u0016J\u0010\u00104\u001a\u00020\u00142\u0006\u00105\u001a\u000206H\u0016J\b\u0010;\u001a\u00020)H\u0016J\b\u0010<\u001a\u00020)H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001b\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b\u001d\u0010\u001eR\u0010\u0010 \u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010!\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u001a\u001a\u0004\b#\u0010$R\u0014\u00107\u001a\u000208X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:Ê\u0001\f\b>\u0012\b\b?\u0012\u0004\b\u0003\u0010\u0000¨\u0006="}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/CglContext;", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/GlContextBridge;", "<init>", "()V", "log", "Lco/touchlab/kermit/Logger;", "cglContext", "Lcom/sun/jna/Pointer;", "cglPixelFormat", "fbo", "", "texture", "fboWidth", "fboHeight", "pbo", "pboSize", "", "pboWidth", "pboHeight", "pboPending", "", "cgl", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/CGL;", "getCgl", "()Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/CGL;", "cgl$delegate", "Lkotlin/Lazy;", "gl", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/GL;", "getGl", "()Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/GL;", "gl$delegate", "openglHandle", "dl", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/DL;", "getDl", "()Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/DL;", "dl$delegate", "init", "makeCurrent", "detachCurrent", "", "ensureFbo", "width", "height", "getFbo", "getFboWidth", "getFboHeight", "readPixels", "buffer", "supportsPbo", "beginAsyncReadback", "readAsyncResult", "pixels", "", "getProcAddress", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/GetProcAddressCallback;", "getGetProcAddress", "()Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/GetProcAddressCallback;", "finishPendingWork", "destroy", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nCglContext.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CglContext.kt\ncom/darkdeveloper/kawaiianimes/ui/player/mpv/CglContext\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,370:1\n164#2,2:371\n166#2:382\n164#2,2:383\n166#2:394\n164#2,2:395\n166#2:406\n164#2,2:407\n166#2:418\n133#2,2:419\n135#2:430\n133#2,2:431\n135#2:442\n31#3,9:373\n31#3,9:385\n31#3,9:397\n31#3,9:409\n31#3,9:421\n31#3,9:433\n1#4:443\n*S KotlinDebug\n*F\n+ 1 CglContext.kt\ncom/darkdeveloper/kawaiianimes/ui/player/mpv/CglContext\n*L\n61#1:371,2\n61#1:382\n78#1:383,2\n78#1:394\n86#1:395,2\n86#1:406\n148#1:407,2\n148#1:418\n220#1:419,2\n220#1:430\n230#1:431,2\n230#1:442\n61#1:373,9\n78#1:385,9\n86#1:397,9\n148#1:409,9\n220#1:421,9\n230#1:433,9\n*E\n"})
public final class CglContext implements GlContextBridge {
    private Pointer cglContext;
    private Pointer cglPixelFormat;
    private int fbo;
    private int texture;
    private int fboWidth;
    private int fboHeight;
    private int pbo;
    private long pboSize;
    private int pboWidth;
    private int pboHeight;
    private boolean pboPending;
    private Pointer openglHandle;

    @JvmField
    public static final int $stable = 8;
    private final Logger log = Logger.Companion.withTag("CglContext");

    /* JADX INFO: renamed from: cgl$delegate, reason: from kotlin metadata */
    private final Lazy cgl = LazyKt.lazy(CglContext::cgl_delegate$lambda$0);

    /* JADX INFO: renamed from: gl$delegate, reason: from kotlin metadata */
    private final Lazy gl = LazyKt.lazy(CglContext::gl_delegate$lambda$0);

    /* JADX INFO: renamed from: dl$delegate, reason: from kotlin metadata */
    private final Lazy dl = LazyKt.lazy(CglContext::dl_delegate$lambda$0);
    private final GetProcAddressCallback getProcAddress = new GetProcAddressCallback() { // from class: com.darkdeveloper.kawaiianimes.ui.player.mpv.CglContext$getProcAddress$1
        @Override // com.darkdeveloper.kawaiianimes.ui.player.mpv.GetProcAddressCallback
        public final Pointer invoke(Pointer ctx, String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            Pointer handle = this.this$0.openglHandle;
            if (handle == null) {
                return null;
            }
            return this.this$0.getDl().dlsym(handle, name);
        }
    };

    private final CGL getCgl() {
        Object value = this.cgl.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (CGL) value;
    }

    private static final CGL cgl_delegate$lambda$0() {
        return (CGL) Native.load("OpenGL", CGL.class);
    }

    private final GL getGl() {
        Object value = this.gl.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (GL) value;
    }

    private static final GL gl_delegate$lambda$0() {
        return (GL) Native.load("OpenGL", GL.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DL getDl() {
        Object value = this.dl.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DL) value;
    }

    private static final DL dl_delegate$lambda$0() {
        return (DL) Native.load("System", DL.class);
    }

    @Override // com.darkdeveloper.kawaiianimes.ui.player.mpv.GlContextBridge
    public final boolean init() {
        this.openglHandle = getDl().dlopen("/System/Library/Frameworks/OpenGL.framework/OpenGL", 1);
        if (this.openglHandle == null) {
            BaseLogger baseLogger = this.log;
            baseLogger.getTag();
            BaseLogger this_$iv$iv = baseLogger;
            this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Error);
            return false;
        }
        int[] attribs = {99, 12800, 8, 24, 11, 8, 73, 0};
        PointerByReference pixRef = new PointerByReference();
        IntByReference npix = new IntByReference();
        int err = getCgl().CGLChoosePixelFormat(attribs, pixRef, npix);
        if (err != 0) {
            BaseLogger baseLogger2 = this.log;
            baseLogger2.getTag();
            BaseLogger this_$iv$iv2 = baseLogger2;
            if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Error) > 0) {
                return false;
            }
            String str = "CGLChoosePixelFormat failed: " + err;
            return false;
        }
        this.cglPixelFormat = pixRef.getValue();
        PointerByReference ctxRef = new PointerByReference();
        CGL cgl = getCgl();
        Pointer pointer = this.cglPixelFormat;
        Intrinsics.checkNotNull(pointer);
        int err2 = cgl.CGLCreateContext(pointer, null, ctxRef);
        if (err2 == 0) {
            this.cglContext = ctxRef.getValue();
            String str2 = "[CGL-DEBUG] CGL context created: " + ctxRef.getValue();
            PrintStream printStream = System.out;
            return true;
        }
        BaseLogger baseLogger3 = this.log;
        baseLogger3.getTag();
        BaseLogger this_$iv$iv3 = baseLogger3;
        if (this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Error) > 0) {
            return false;
        }
        String str3 = "CGLCreateContext failed: " + err2;
        return false;
    }

    @Override // com.darkdeveloper.kawaiianimes.ui.player.mpv.GlContextBridge
    public final boolean makeCurrent() {
        Pointer ctx = this.cglContext;
        return ctx != null && getCgl().CGLSetCurrentContext(ctx) == 0;
    }

    @Override // com.darkdeveloper.kawaiianimes.ui.player.mpv.GlContextBridge
    public final void detachCurrent() {
        getCgl().CGLSetCurrentContext(null);
    }

    @Override // com.darkdeveloper.kawaiianimes.ui.player.mpv.GlContextBridge
    public final boolean ensureFbo(int width, int height) {
        if (this.fbo != 0 && width == this.fboWidth && height == this.fboHeight) {
            return true;
        }
        makeCurrent();
        if (this.fbo != 0) {
            int[] fboArr = {this.fbo};
            getGl().glDeleteFramebuffers(1, fboArr);
            int[] texArr = {this.texture};
            getGl().glDeleteTextures(1, texArr);
        }
        int[] texBuf = {0};
        getGl().glGenTextures(1, texBuf);
        this.texture = texBuf[0];
        getGl().glBindTexture(3553, this.texture);
        getGl().glTexImage2D(3553, 0, 32856, width, height, 0, 6408, 5121, null);
        getGl().glTexParameteri(3553, 10241, 9729);
        getGl().glTexParameteri(3553, 10240, 9729);
        int[] fboBuf = {0};
        getGl().glGenFramebuffers(1, fboBuf);
        this.fbo = fboBuf[0];
        getGl().glBindFramebuffer(36160, this.fbo);
        getGl().glFramebufferTexture2D(36160, 36064, 3553, this.texture, 0);
        int status = getGl().glCheckFramebufferStatus(36160);
        if (status != 36053) {
            BaseLogger baseLogger = this.log;
            baseLogger.getTag();
            BaseLogger this_$iv$iv = baseLogger;
            if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Error) <= 0) {
                String str = "FBO not complete: " + status;
                return false;
            }
            return false;
        }
        this.fboWidth = width;
        this.fboHeight = height;
        String str2 = "[CGL-DEBUG] FBO created: " + width + "x" + height + ", fbo=" + this.fbo + ", tex=" + this.texture;
        PrintStream printStream = System.out;
        return true;
    }

    @Override // com.darkdeveloper.kawaiianimes.ui.player.mpv.GlContextBridge
    public final int getFbo() {
        return this.fbo;
    }

    @Override // com.darkdeveloper.kawaiianimes.ui.player.mpv.GlContextBridge
    public final int getFboWidth() {
        return this.fboWidth;
    }

    @Override // com.darkdeveloper.kawaiianimes.ui.player.mpv.GlContextBridge
    public final int getFboHeight() {
        return this.fboHeight;
    }

    @Override // com.darkdeveloper.kawaiianimes.ui.player.mpv.GlContextBridge
    public final void readPixels(int width, int height, Pointer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        getGl().glBindFramebuffer(36160, this.fbo);
        getGl().glReadPixels(0, 0, width, height, 32993, 33639, buffer);
    }

    @Override // com.darkdeveloper.kawaiianimes.ui.player.mpv.GlContextBridge
    public final boolean supportsPbo() {
        return true;
    }

    @Override // com.darkdeveloper.kawaiianimes.ui.player.mpv.GlContextBridge
    public final void beginAsyncReadback(int width, int height) {
        long bufSize = (((long) width) * ((long) height)) << 2;
        if (this.pbo == 0 || bufSize != this.pboSize) {
            if (this.pbo != 0) {
                getGl().glDeleteBuffers(1, new int[]{this.pbo});
            }
            int[] pboBuf = {0};
            getGl().glGenBuffers(1, pboBuf);
            this.pbo = pboBuf[0];
            getGl().glBindBuffer(35051, this.pbo);
            getGl().glBufferData(35051, bufSize, null, 35041);
            this.pboSize = bufSize;
            int i = this.pbo;
            String str = "[CGL-PBO] Created PBO id=" + i + " size=" + (bufSize / 1024) + "KB (" + i + "x" + width + ")";
            PrintStream printStream = System.out;
        } else {
            getGl().glBindBuffer(35051, this.pbo);
        }
        getGl().glBindFramebuffer(36160, this.fbo);
        getGl().glReadPixels(0, 0, width, height, 32993, 33639, new Pointer(0L));
        getGl().glBindBuffer(35051, 0);
        this.pboWidth = width;
        this.pboHeight = height;
        this.pboPending = true;
    }

    @Override // com.darkdeveloper.kawaiianimes.ui.player.mpv.GlContextBridge
    public final boolean readAsyncResult(int[] pixels) {
        Intrinsics.checkNotNullParameter(pixels, "pixels");
        if (!this.pboPending || this.pbo == 0) {
            return false;
        }
        this.pboPending = false;
        getGl().glBindBuffer(35051, this.pbo);
        Pointer mapped = getGl().glMapBuffer(35051, 35000);
        if (mapped == null || Intrinsics.areEqual(mapped, Pointer.NULL)) {
            BaseLogger baseLogger = this.log;
            baseLogger.getTag();
            BaseLogger this_$iv$iv = baseLogger;
            this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn);
            getGl().glBindBuffer(35051, 0);
            return false;
        }
        int pixelCount = this.pboWidth * this.pboHeight;
        if (pixels.length < pixelCount) {
            BaseLogger baseLogger2 = this.log;
            baseLogger2.getTag();
            BaseLogger this_$iv$iv2 = baseLogger2;
            if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                String str = "Target buffer too small: " + pixels.length + " < " + pixelCount;
            }
            getGl().glUnmapBuffer(35051);
            getGl().glBindBuffer(35051, 0);
            return false;
        }
        mapped.read(0L, pixels, 0, pixelCount);
        getGl().glUnmapBuffer(35051);
        getGl().glBindBuffer(35051, 0);
        return true;
    }

    @Override // com.darkdeveloper.kawaiianimes.ui.player.mpv.GlContextBridge
    public final GetProcAddressCallback getGetProcAddress() {
        return this.getProcAddress;
    }

    @Override // com.darkdeveloper.kawaiianimes.ui.player.mpv.GlContextBridge
    public final void finishPendingWork() {
        if (this.cglContext == null || !makeCurrent()) {
            return;
        }
        getGl().glFinish();
    }

    @Override // com.darkdeveloper.kawaiianimes.ui.player.mpv.GlContextBridge
    public final void destroy() {
        boolean z = this.cglContext != null && makeCurrent();
        boolean hasCurrentContext = z;
        if (z) {
            getGl().glFinish();
            getGl().glBindBuffer(35051, 0);
            getGl().glBindFramebuffer(36160, 0);
        }
        if (this.pbo != 0) {
            getGl().glDeleteBuffers(1, new int[]{this.pbo});
            this.pbo = 0;
            this.pboSize = 0L;
            this.pboPending = false;
        }
        if (this.fbo != 0) {
            getGl().glDeleteFramebuffers(1, new int[]{this.fbo});
            getGl().glDeleteTextures(1, new int[]{this.texture});
            this.fbo = 0;
            this.texture = 0;
        }
        if (hasCurrentContext) {
            getGl().glFinish();
        }
        Pointer context = this.cglContext;
        detachCurrent();
        if (context != null) {
            getCgl().CGLDestroyContext(context);
        }
        Pointer it = this.cglPixelFormat;
        if (it != null) {
            getCgl().CGLDestroyPixelFormat(it);
        }
        this.cglContext = null;
        this.cglPixelFormat = null;
    }
}
