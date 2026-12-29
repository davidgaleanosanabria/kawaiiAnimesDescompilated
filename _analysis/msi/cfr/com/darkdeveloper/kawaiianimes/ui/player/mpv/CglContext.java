/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  co.touchlab.kermit.BaseLogger
 *  co.touchlab.kermit.Logger
 *  co.touchlab.kermit.Severity
 *  com.sun.jna.Native
 *  com.sun.jna.Pointer
 *  com.sun.jna.ptr.IntByReference
 *  com.sun.jna.ptr.PointerByReference
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.player.mpv;

import androidx.compose.runtime.internal.StabilityInferred;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.ui.player.mpv.CGL;
import com.darkdeveloper.kawaiianimes.ui.player.mpv.DL;
import com.darkdeveloper.kawaiianimes.ui.player.mpv.GL;
import com.darkdeveloper.kawaiianimes.ui.player.mpv.GetProcAddressCallback;
import com.darkdeveloper.kawaiianimes.ui.player.mpv.GlContextBridge;
import com.sun.jna.Native;
import com.sun.jna.Pointer;
import com.sun.jna.ptr.IntByReference;
import com.sun.jna.ptr.PointerByReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010&\u001a\u00020\u0014H\u0016J\b\u0010'\u001a\u00020\u0014H\u0016J\b\u0010(\u001a\u00020)H\u0016J\u0018\u0010*\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\n2\u0006\u0010,\u001a\u00020\nH\u0016J\b\u0010-\u001a\u00020\nH\u0016J\b\u0010.\u001a\u00020\nH\u0016J\b\u0010/\u001a\u00020\nH\u0016J \u00100\u001a\u00020)2\u0006\u0010+\u001a\u00020\n2\u0006\u0010,\u001a\u00020\n2\u0006\u00101\u001a\u00020\u0007H\u0016J\b\u00102\u001a\u00020\u0014H\u0016J\u0018\u00103\u001a\u00020)2\u0006\u0010+\u001a\u00020\n2\u0006\u0010,\u001a\u00020\nH\u0016J\u0010\u00104\u001a\u00020\u00142\u0006\u00105\u001a\u000206H\u0016J\b\u0010;\u001a\u00020)H\u0016J\b\u0010<\u001a\u00020)H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001b\u001a\u00020\u001c8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b\u001d\u0010\u001eR\u0010\u0010 \u001a\u0004\u0018\u00010\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001b\u0010!\u001a\u00020\"8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b%\u0010\u001a\u001a\u0004\b#\u0010$R\u0014\u00107\u001a\u000208X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b9\u0010:\u00ca\u0001\f\b>\u0012\b\b?\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006="}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/CglContext;", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/GlContextBridge;", "<init>", "()V", "log", "Lco/touchlab/kermit/Logger;", "cglContext", "Lcom/sun/jna/Pointer;", "cglPixelFormat", "fbo", "", "texture", "fboWidth", "fboHeight", "pbo", "pboSize", "", "pboWidth", "pboHeight", "pboPending", "", "cgl", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/CGL;", "getCgl", "()Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/CGL;", "cgl$delegate", "Lkotlin/Lazy;", "gl", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/GL;", "getGl", "()Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/GL;", "gl$delegate", "openglHandle", "dl", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/DL;", "getDl", "()Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/DL;", "dl$delegate", "init", "makeCurrent", "detachCurrent", "", "ensureFbo", "width", "height", "getFbo", "getFboWidth", "getFboHeight", "readPixels", "buffer", "supportsPbo", "beginAsyncReadback", "readAsyncResult", "pixels", "", "getProcAddress", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/GetProcAddressCallback;", "getGetProcAddress", "()Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/GetProcAddressCallback;", "finishPendingWork", "destroy", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nCglContext.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CglContext.kt\ncom/darkdeveloper/kawaiianimes/ui/player/mpv/CglContext\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,370:1\n164#2,2:371\n166#2:382\n164#2,2:383\n166#2:394\n164#2,2:395\n166#2:406\n164#2,2:407\n166#2:418\n133#2,2:419\n135#2:430\n133#2,2:431\n135#2:442\n31#3,9:373\n31#3,9:385\n31#3,9:397\n31#3,9:409\n31#3,9:421\n31#3,9:433\n1#4:443\n*S KotlinDebug\n*F\n+ 1 CglContext.kt\ncom/darkdeveloper/kawaiianimes/ui/player/mpv/CglContext\n*L\n61#1:371,2\n61#1:382\n78#1:383,2\n78#1:394\n86#1:395,2\n86#1:406\n148#1:407,2\n148#1:418\n220#1:419,2\n220#1:430\n230#1:431,2\n230#1:442\n61#1:373,9\n78#1:385,9\n86#1:397,9\n148#1:409,9\n220#1:421,9\n230#1:433,9\n*E\n"})
public final class CglContext
implements GlContextBridge {
    private final Logger log = Logger.Companion.withTag("CglContext");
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
    private final Lazy cgl$delegate = LazyKt.lazy(CglContext::cgl_delegate$lambda$0);
    private final Lazy gl$delegate = LazyKt.lazy(CglContext::gl_delegate$lambda$0);
    private Pointer openglHandle;
    private final Lazy dl$delegate = LazyKt.lazy(CglContext::dl_delegate$lambda$0);
    private final GetProcAddressCallback getProcAddress = new GetProcAddressCallback(this){
        final /* synthetic */ CglContext this$0;
        {
            void var1_1;
            this.this$0 = var1_1;
        }

        /*
         * WARNING - void declaration
         */
        public final Pointer invoke(Pointer ctx, String name) {
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)name, (String)"name");
            Pointer pointer = CglContext.access$getOpenglHandle$p(this.this$0);
            if (pointer == null) {
                return null;
            }
            Pointer handle = pointer;
            return CglContext.access$getDl(this.this$0).dlsym((Pointer)var1_1, (String)var2_2);
        }
    };
    @JvmField
    public static final int $stable = 8;

    private final CGL getCgl() {
        Lazy lazy = this.cgl$delegate;
        Object object = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"getValue(...)");
        return (CGL)object;
    }

    private final GL getGl() {
        Lazy lazy = this.gl$delegate;
        Object object = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"getValue(...)");
        return (GL)object;
    }

    private final DL getDl() {
        Lazy lazy = this.dl$delegate;
        Object object = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"getValue(...)");
        return (DL)object;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final boolean init() {
        void var2_5;
        this.openglHandle = this.getDl().dlopen("/System/Library/Frameworks/OpenGL.framework/OpenGL", 1);
        if (this.openglHandle == null) {
            void this_$iv$iv;
            Logger $this$iv = this.log;
            $this$iv.getTag();
            BaseLogger baseLogger = (BaseLogger)$this$iv;
            Severity severity$iv$iv = Severity.Error;
            this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
            return false;
        }
        int[] nArray = new int[8];
        int[] this_$iv$iv = nArray;
        nArray[0] = 99;
        this_$iv$iv[1] = 12800;
        this_$iv$iv[2] = 8;
        this_$iv$iv[3] = 24;
        this_$iv$iv[4] = 11;
        this_$iv$iv[5] = 8;
        this_$iv$iv[6] = 73;
        this_$iv$iv[7] = 0;
        int[] attribs = this_$iv$iv;
        PointerByReference pixRef = new PointerByReference();
        IntByReference npix = new IntByReference();
        int err = this.getCgl().CGLChoosePixelFormat(attribs, pixRef, npix);
        if (err != 0) {
            Logger $this$iv = this.log;
            $this$iv.getTag();
            $this$iv = (BaseLogger)$this$iv;
            Severity severity$iv$iv = Severity.Error;
            if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                String cfr_ignored_0 = "CGLChoosePixelFormat failed: " + err;
            }
            return false;
        }
        this.cglPixelFormat = this_$iv$iv.getValue();
        PointerByReference ctxRef = new PointerByReference();
        CGL cGL = this.getCgl();
        Pointer pointer = this.cglPixelFormat;
        Intrinsics.checkNotNull((Object)pointer);
        err = cGL.CGLCreateContext(pointer, null, ctxRef);
        if (err != 0) {
            void var3_7;
            Logger $this$iv = this.log;
            $this$iv.getTag();
            $this$iv = (BaseLogger)$this$iv;
            Severity severity$iv$iv = Severity.Error;
            if (var3_7.getConfig().getMinSeverity().compareTo((Enum)var2_5) <= 0) {
                void var1_3;
                String cfr_ignored_1 = "CGLCreateContext failed: " + (int)var1_3;
            }
            return false;
        }
        this.cglContext = var2_5.getValue();
        String cfr_ignored_2 = "[CGL-DEBUG] CGL context created: " + var2_5.getValue();
        return true;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final boolean makeCurrent() {
        void var1_1;
        Pointer pointer = this.cglContext;
        if (pointer == null) {
            return false;
        }
        Pointer ctx = pointer;
        return this.getCgl().CGLSetCurrentContext((Pointer)var1_1) == 0;
    }

    @Override
    public final void detachCurrent() {
        this.getCgl().CGLSetCurrentContext(null);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final boolean ensureFbo(int width, int height) {
        void var2_3;
        void var1_1;
        void fboBuf;
        int[] texBuf;
        int[] texArr;
        if (this.fbo != 0 && width == this.fboWidth && height == this.fboHeight) {
            return true;
        }
        this.makeCurrent();
        if (this.fbo != 0) {
            int[] fboArr;
            int[] nArray = new int[1];
            int[] nArray2 = nArray;
            nArray[0] = this.fbo;
            this.getGl().glDeleteFramebuffers(1, fboArr);
            int[] nArray3 = new int[1];
            fboArr = nArray3;
            nArray3[0] = this.texture;
            this.getGl().glDeleteTextures(1, texArr);
        }
        int[] nArray = new int[1];
        texArr = nArray;
        nArray[0] = 0;
        this.getGl().glGenTextures(1, texBuf);
        this.texture = texBuf[0];
        this.getGl().glBindTexture(3553, this.texture);
        this.getGl().glTexImage2D(3553, 0, 32856, width, height, 0, 6408, 5121, null);
        this.getGl().glTexParameteri(3553, 10241, 9729);
        this.getGl().glTexParameteri(3553, 10240, 9729);
        int[] nArray4 = new int[1];
        texBuf = nArray4;
        nArray4[0] = 0;
        this.getGl().glGenFramebuffers(1, (int[])fboBuf);
        this.fbo = fboBuf[0];
        this.getGl().glBindFramebuffer(36160, this.fbo);
        this.getGl().glFramebufferTexture2D(36160, 36064, 3553, this.texture, 0);
        int status = this.getGl().glCheckFramebufferStatus(36160);
        if (status != 36053) {
            void var2_4;
            void var1_2;
            Logger $this$iv = this.log;
            $this$iv.getTag();
            $this$iv = (BaseLogger)$this$iv;
            Severity severity$iv$iv = Severity.Error;
            if (var1_2.getConfig().getMinSeverity().compareTo((Enum)var2_4) <= 0) {
                void var3_6;
                String cfr_ignored_0 = "FBO not complete: " + (int)var3_6;
            }
            return false;
        }
        this.fboWidth = var1_1;
        this.fboHeight = var2_3;
        String cfr_ignored_1 = "[CGL-DEBUG] FBO created: " + (int)var1_1 + "x" + (int)var2_3 + ", fbo=" + this.fbo + ", tex=" + this.texture;
        return true;
    }

    @Override
    public final int getFbo() {
        return this.fbo;
    }

    @Override
    public final int getFboWidth() {
        return this.fboWidth;
    }

    @Override
    public final int getFboHeight() {
        return this.fboHeight;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final void readPixels(int width, int height, Pointer buffer) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)buffer, (String)"buffer");
        this.getGl().glBindFramebuffer(36160, this.fbo);
        this.getGl().glReadPixels(0, 0, (int)var1_1, (int)var2_2, 32993, 33639, (Pointer)var3_3);
    }

    @Override
    public final boolean supportsPbo() {
        return true;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final void beginAsyncReadback(int width, int height) {
        void var2_2;
        void var1_1;
        long bufSize = (long)width * (long)height << 2;
        if (this.pbo == 0 || bufSize != this.pboSize) {
            void var3_3;
            int[] nArray;
            if (this.pbo != 0) {
                int[] nArray2 = new int[1];
                nArray = nArray2;
                nArray2[0] = this.pbo;
                this.getGl().glDeleteBuffers(1, nArray);
            }
            int[] nArray3 = new int[1];
            nArray = nArray3;
            nArray3[0] = 0;
            int[] pboBuf = nArray;
            this.getGl().glGenBuffers(1, pboBuf);
            this.pbo = pboBuf[0];
            this.getGl().glBindBuffer(35051, this.pbo);
            this.getGl().glBufferData(35051, bufSize, null, 35041);
            this.pboSize = bufSize;
            String cfr_ignored_0 = "[CGL-PBO] Created PBO id=" + this.pbo + " size=" + (long)(var3_3 / 1024L) + "KB (" + width + "x" + height + ")";
        } else {
            this.getGl().glBindBuffer(35051, this.pbo);
        }
        this.getGl().glBindFramebuffer(36160, this.fbo);
        this.getGl().glReadPixels(0, 0, width, height, 32993, 33639, new Pointer(0L));
        this.getGl().glBindBuffer(35051, 0);
        this.pboWidth = var1_1;
        this.pboHeight = var2_2;
        this.pboPending = true;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final boolean readAsyncResult(int[] pixels) {
        void var3_4;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)pixels, (String)"pixels");
        if (!this.pboPending || this.pbo == 0) {
            return false;
        }
        this.pboPending = false;
        this.getGl().glBindBuffer(35051, this.pbo);
        Pointer mapped = this.getGl().glMapBuffer(35051, 35000);
        if (mapped == null || Intrinsics.areEqual((Object)mapped, (Object)Pointer.NULL)) {
            Logger $this$iv = this.log;
            $this$iv.getTag();
            pixels = (BaseLogger)$this$iv;
            Severity severity$iv$iv = Severity.Warn;
            var1_1.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
            this.getGl().glBindBuffer(35051, 0);
            return false;
        }
        int pixelCount = this.pboWidth * this.pboHeight;
        if (((void)var1_1).length < pixelCount) {
            Logger $this$iv = this.log;
            $this$iv.getTag();
            $this$iv = (BaseLogger)$this$iv;
            Severity severity$iv$iv = Severity.Warn;
            if (var2_2.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                String cfr_ignored_0 = "Target buffer too small: " + ((void)var1_1).length + " < " + pixelCount;
            }
            this.getGl().glUnmapBuffer(35051);
            this.getGl().glBindBuffer(35051, 0);
            return false;
        }
        var2_2.read(0L, (int[])var1_1, 0, (int)var3_4);
        this.getGl().glUnmapBuffer(35051);
        this.getGl().glBindBuffer(35051, 0);
        return true;
    }

    @Override
    public final GetProcAddressCallback getGetProcAddress() {
        return this.getProcAddress;
    }

    @Override
    public final void finishPendingWork() {
        if (this.cglContext == null || !this.makeCurrent()) {
            return;
        }
        this.getGl().glFinish();
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final void destroy() {
        int[] nArray;
        boolean hasCurrentContext = this.cglContext != null && this.makeCurrent();
        if (hasCurrentContext) {
            this.getGl().glFinish();
            this.getGl().glBindBuffer(35051, 0);
            this.getGl().glBindFramebuffer(36160, 0);
        }
        if (this.pbo != 0) {
            int[] nArray2 = new int[1];
            nArray = nArray2;
            nArray2[0] = this.pbo;
            this.getGl().glDeleteBuffers(1, nArray);
            this.pbo = 0;
            this.pboSize = 0L;
            this.pboPending = false;
        }
        if (this.fbo != 0) {
            int[] nArray3 = new int[1];
            nArray = nArray3;
            nArray3[0] = this.fbo;
            this.getGl().glDeleteFramebuffers(1, nArray);
            int[] nArray4 = new int[1];
            nArray = nArray4;
            nArray4[0] = this.texture;
            this.getGl().glDeleteTextures(1, nArray);
            this.fbo = 0;
            this.texture = 0;
        }
        if (hasCurrentContext) {
            this.getGl().glFinish();
        }
        Pointer context = this.cglContext;
        this.detachCurrent();
        if (nArray != null) {
            int[] it = nArray;
            this.getCgl().CGLDestroyContext((Pointer)it);
        }
        Pointer pointer = this.cglPixelFormat;
        if (pointer != null) {
            void var1_3;
            Pointer it = pointer;
            this.getCgl().CGLDestroyPixelFormat((Pointer)var1_3);
        }
        this.cglContext = null;
        this.cglPixelFormat = null;
    }

    private static final CGL cgl_delegate$lambda$0() {
        return (CGL)Native.load((String)"OpenGL", CGL.class);
    }

    private static final GL gl_delegate$lambda$0() {
        return (GL)Native.load((String)"OpenGL", GL.class);
    }

    private static final DL dl_delegate$lambda$0() {
        return (DL)Native.load((String)"System", DL.class);
    }

    public static final /* synthetic */ Pointer access$getOpenglHandle$p(CglContext $this) {
        return $this.openglHandle;
    }

    public static final /* synthetic */ DL access$getDl(CglContext $this) {
        return $this.getDl();
    }
}

