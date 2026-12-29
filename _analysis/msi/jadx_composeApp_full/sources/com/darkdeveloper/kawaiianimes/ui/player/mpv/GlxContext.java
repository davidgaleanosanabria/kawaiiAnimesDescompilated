package com.darkdeveloper.kawaiianimes.ui.player.mpv;

import androidx.compose.runtime.internal.StabilityInferred;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.sun.jna.Function;
import com.sun.jna.Memory;
import com.sun.jna.Native;
import com.sun.jna.NativeLibrary;
import com.sun.jna.Pointer;
import java.io.PrintStream;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: GlxContext.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/mpv/GlxContext.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020#H\u0016J\b\u0010%\u001a\u00020&H\u0016J\u0018\u0010'\u001a\u00020#2\u0006\u0010(\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\u000bH\u0016J\b\u0010*\u001a\u00020\u000bH\u0016J\b\u0010+\u001a\u00020\u000bH\u0016J\b\u0010,\u001a\u00020\u000bH\u0016J \u0010-\u001a\u00020&2\u0006\u0010(\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\u0007H\u0016J\u0012\u0010/\u001a\u0004\u0018\u00010\u001b2\u0006\u00100\u001a\u000201H\u0002J\b\u00106\u001a\u00020&H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0017\u0010\u0018R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00102\u001a\u000203X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u00105Ê\u0001\f\b8\u0012\b\b9\u0012\u0004\b\u0003\u0010\u0000¨\u00067"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/GlxContext;", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/GlContextBridge;", "<init>", "()V", "log", "Lco/touchlab/kermit/Logger;", "display", "Lcom/sun/jna/Pointer;", "window", "glxCtx", "fbo", "", "texture", "fboWidth", "fboHeight", "x11", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/X11;", "getX11", "()Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/X11;", "x11$delegate", "Lkotlin/Lazy;", "glx", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/GLX;", "getGlx", "()Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/GLX;", "glx$delegate", "glGenTextures", "Lcom/sun/jna/Function;", "glDeleteTextures", "glGenFramebuffers", "glDeleteFramebuffers", "glBindFramebuffer", "glFramebufferTexture2D", "glCheckFramebufferStatus", "init", "", "makeCurrent", "detachCurrent", "", "ensureFbo", "width", "height", "getFbo", "getFboWidth", "getFboHeight", "readPixels", "buffer", "getFunction", "name", "", "getProcAddress", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/GetProcAddressCallback;", "getGetProcAddress", "()Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/GetProcAddressCallback;", "destroy", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nGlxContext.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GlxContext.kt\ncom/darkdeveloper/kawaiianimes/ui/player/mpv/GlxContext\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,276:1\n164#2,2:277\n166#2:288\n164#2,2:289\n166#2:300\n164#2,2:301\n166#2:312\n164#2,2:313\n166#2:324\n164#2,2:325\n166#2:336\n164#2,2:338\n166#2:349\n31#3,9:279\n31#3,9:291\n31#3,9:303\n31#3,9:315\n31#3,9:327\n31#3,9:340\n1#4:337\n*S KotlinDebug\n*F\n+ 1 GlxContext.kt\ncom/darkdeveloper/kawaiianimes/ui/player/mpv/GlxContext\n*L\n51#1:277,2\n51#1:288\n67#1:289,2\n67#1:300\n77#1:301,2\n77#1:312\n84#1:313,2\n84#1:324\n100#1:325,2\n100#1:336\n154#1:338,2\n154#1:349\n51#1:279,9\n67#1:291,9\n77#1:303,9\n84#1:315,9\n100#1:327,9\n154#1:340,9\n*E\n"})
public final class GlxContext implements GlContextBridge {
    private Pointer display;
    private Pointer window;
    private Pointer glxCtx;
    private int fbo;
    private int texture;
    private int fboWidth;
    private int fboHeight;
    private Function glGenTextures;
    private Function glDeleteTextures;
    private Function glGenFramebuffers;
    private Function glDeleteFramebuffers;
    private Function glBindFramebuffer;
    private Function glFramebufferTexture2D;
    private Function glCheckFramebufferStatus;

    @JvmField
    public static final int $stable = 8;
    private final Logger log = Logger.Companion.withTag("GlxContext");

    /* JADX INFO: renamed from: x11$delegate, reason: from kotlin metadata */
    private final Lazy x11 = LazyKt.lazy(GlxContext::x11_delegate$lambda$0);

    /* JADX INFO: renamed from: glx$delegate, reason: from kotlin metadata */
    private final Lazy glx = LazyKt.lazy(GlxContext::glx_delegate$lambda$0);
    private final GetProcAddressCallback getProcAddress = new GetProcAddressCallback() { // from class: com.darkdeveloper.kawaiianimes.ui.player.mpv.GlxContext$getProcAddress$1
        @Override // com.darkdeveloper.kawaiianimes.ui.player.mpv.GetProcAddressCallback
        public final Pointer invoke(Pointer ctx, String name) {
            Pointer globalVariableAddress;
            Intrinsics.checkNotNullParameter(name, "name");
            Pointer ptr = this.this$0.getGlx().glXGetProcAddress(name);
            if (ptr != null && Pointer.nativeValue(ptr) != 0) {
                return ptr;
            }
            NativeLibrary it = NativeLibrary.getInstance("GL");
            try {
                globalVariableAddress = it.getGlobalVariableAddress(name);
            } catch (Throwable unused) {
                globalVariableAddress = null;
            }
            return globalVariableAddress;
        }
    };

    @Override // com.darkdeveloper.kawaiianimes.ui.player.mpv.GlContextBridge
    public final /* bridge */ void finishPendingWork() {
        super.finishPendingWork();
    }

    @Override // com.darkdeveloper.kawaiianimes.ui.player.mpv.GlContextBridge
    public final /* bridge */ boolean supportsPbo() {
        return super.supportsPbo();
    }

    @Override // com.darkdeveloper.kawaiianimes.ui.player.mpv.GlContextBridge
    public final /* bridge */ void beginAsyncReadback(int width, int height) {
        super.beginAsyncReadback(width, height);
    }

    @Override // com.darkdeveloper.kawaiianimes.ui.player.mpv.GlContextBridge
    public final /* bridge */ boolean readAsyncResult(int[] pixels) {
        return super.readAsyncResult(pixels);
    }

    private final X11 getX11() {
        Object value = this.x11.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (X11) value;
    }

    private static final X11 x11_delegate$lambda$0() {
        return (X11) Native.load("X11", X11.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final GLX getGlx() {
        Object value = this.glx.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (GLX) value;
    }

    private static final GLX glx_delegate$lambda$0() {
        return (GLX) Native.load("GL", GLX.class);
    }

    @Override // com.darkdeveloper.kawaiianimes.ui.player.mpv.GlContextBridge
    public final boolean init() {
        this.display = getX11().XOpenDisplay(null);
        Pointer d = this.display;
        if (d == null) {
            BaseLogger baseLogger = this.log;
            baseLogger.getTag();
            BaseLogger this_$iv$iv = baseLogger;
            this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Error);
            return false;
        }
        Pointer pointerXDefaultRootWindow = getX11().XDefaultRootWindow(d);
        int[] attribs = {4, 12, 24, 5, 0};
        Pointer visInfo = getGlx().glXChooseVisual(d, 0, attribs);
        if (visInfo == null) {
            BaseLogger baseLogger2 = this.log;
            baseLogger2.getTag();
            BaseLogger this_$iv$iv2 = baseLogger2;
            this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Error);
            return false;
        }
        new XVisualInfo(visInfo).read();
        X11 x11 = getX11();
        Pointer pointer = pointerXDefaultRootWindow;
        if (pointer == null) {
            pointer = Pointer.NULL;
        }
        this.window = x11.XCreateSimpleWindow(d, pointer, 0, 0, 1, 1, 0, 0, 0);
        if (this.window == null) {
            BaseLogger baseLogger3 = this.log;
            baseLogger3.getTag();
            BaseLogger this_$iv$iv3 = baseLogger3;
            this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Error);
            return false;
        }
        this.glxCtx = getGlx().glXCreateContext(d, visInfo, null, true);
        if (this.glxCtx == null) {
            BaseLogger baseLogger4 = this.log;
            baseLogger4.getTag();
            BaseLogger this_$iv$iv4 = baseLogger4;
            this_$iv$iv4.getConfig().getMinSeverity().compareTo(Severity.Error);
            return false;
        }
        makeCurrent();
        this.glGenTextures = getFunction("glGenTextures");
        this.glDeleteTextures = getFunction("glDeleteTextures");
        Function function = getFunction("glGenFramebuffers");
        if (function == null) {
            function = getFunction("glGenFramebuffersEXT");
        }
        this.glGenFramebuffers = function;
        Function function2 = getFunction("glDeleteFramebuffers");
        if (function2 == null) {
            function2 = getFunction("glDeleteFramebuffersEXT");
        }
        this.glDeleteFramebuffers = function2;
        Function function3 = getFunction("glBindFramebuffer");
        if (function3 == null) {
            function3 = getFunction("glBindFramebufferEXT");
        }
        this.glBindFramebuffer = function3;
        Function function4 = getFunction("glFramebufferTexture2D");
        if (function4 == null) {
            function4 = getFunction("glFramebufferTexture2DEXT");
        }
        this.glFramebufferTexture2D = function4;
        Function function5 = getFunction("glCheckFramebufferStatus");
        if (function5 == null) {
            function5 = getFunction("glCheckFramebufferStatusEXT");
        }
        this.glCheckFramebufferStatus = function5;
        if (this.glGenFramebuffers != null && this.glBindFramebuffer != null) {
            String str = "[GLX-DEBUG] GLX context created successfully: " + this.glxCtx;
            PrintStream printStream = System.out;
            GLX glx = getGlx();
            Pointer pointer2 = this.display;
            Intrinsics.checkNotNull(pointer2);
            Pointer pointer3 = Pointer.NULL;
            Intrinsics.checkNotNullExpressionValue(pointer3, "NULL");
            Pointer pointer4 = Pointer.NULL;
            Intrinsics.checkNotNullExpressionValue(pointer4, "NULL");
            glx.glXMakeCurrent(pointer2, pointer3, pointer4);
            return true;
        }
        BaseLogger baseLogger5 = this.log;
        baseLogger5.getTag();
        BaseLogger this_$iv$iv5 = baseLogger5;
        this_$iv$iv5.getConfig().getMinSeverity().compareTo(Severity.Error);
        GLX glx2 = getGlx();
        Pointer pointer5 = this.display;
        Intrinsics.checkNotNull(pointer5);
        Pointer pointer6 = Pointer.NULL;
        Intrinsics.checkNotNullExpressionValue(pointer6, "NULL");
        Pointer pointer7 = Pointer.NULL;
        Intrinsics.checkNotNullExpressionValue(pointer7, "NULL");
        glx2.glXMakeCurrent(pointer5, pointer6, pointer7);
        return false;
    }

    @Override // com.darkdeveloper.kawaiianimes.ui.player.mpv.GlContextBridge
    public final boolean makeCurrent() {
        if (this.display == null || this.window == null || this.glxCtx == null) {
            return false;
        }
        GLX glx = getGlx();
        Pointer pointer = this.display;
        Intrinsics.checkNotNull(pointer);
        Pointer pointer2 = this.window;
        Intrinsics.checkNotNull(pointer2);
        Pointer pointer3 = this.glxCtx;
        Intrinsics.checkNotNull(pointer3);
        return glx.glXMakeCurrent(pointer, pointer2, pointer3);
    }

    @Override // com.darkdeveloper.kawaiianimes.ui.player.mpv.GlContextBridge
    public final void detachCurrent() {
        Pointer it = this.display;
        if (it != null) {
            GLX glx = getGlx();
            Pointer pointer = Pointer.NULL;
            Intrinsics.checkNotNullExpressionValue(pointer, "NULL");
            Pointer pointer2 = Pointer.NULL;
            Intrinsics.checkNotNullExpressionValue(pointer2, "NULL");
            glx.glXMakeCurrent(it, pointer, pointer2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.darkdeveloper.kawaiianimes.ui.player.mpv.GlContextBridge
    public final boolean ensureFbo(int width, int height) {
        if (this.fbo != 0 && width == this.fboWidth && height == this.fboHeight) {
            return true;
        }
        makeCurrent();
        if (this.fbo != 0) {
            Function function = this.glDeleteFramebuffers;
            if (function != null) {
                function.invoke(Void.class, new Serializable[]{1, new int[]{this.fbo}});
            }
            Function function2 = this.glDeleteTextures;
            if (function2 != null) {
                function2.invoke(Void.class, new Serializable[]{1, new int[]{this.texture}});
            }
        }
        int[] texBuf = {0};
        Function function3 = this.glGenTextures;
        if (function3 != null) {
            function3.invoke(Void.class, new Serializable[]{1, texBuf});
        }
        this.texture = texBuf[0];
        getGlx().glBindTexture(3553, this.texture);
        getGlx().glTexImage2D(3553, 0, 32856, width, height, 0, 6408, 5121, null);
        getGlx().glTexParameteri(3553, 10241, 9729);
        getGlx().glTexParameteri(3553, 10240, 9729);
        Memory fboBuf = new Memory(4L);
        Function function4 = this.glGenFramebuffers;
        if (function4 != null) {
            function4.invoke(Void.class, new Object[]{1, fboBuf});
        }
        this.fbo = fboBuf.getInt(0L);
        Function function5 = this.glBindFramebuffer;
        if (function5 != null) {
            function5.invoke(Void.class, new Integer[]{36160, Integer.valueOf(this.fbo)});
        }
        Function function6 = this.glFramebufferTexture2D;
        if (function6 != null) {
            function6.invoke(Void.class, new Integer[]{36160, 36064, 3553, Integer.valueOf(this.texture), 0});
        }
        Function function7 = this.glCheckFramebufferStatus;
        Object objInvoke = function7 != null ? function7.invoke(Integer.TYPE, new Integer[]{36160}) : null;
        Integer num = objInvoke instanceof Integer ? (Integer) objInvoke : null;
        int iIntValue = num != null ? num.intValue() : 0;
        int status = iIntValue;
        if (iIntValue != 36053) {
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
        String str2 = "[GLX-DEBUG] FBO created: " + width + "x" + height + ", fbo=" + this.fbo + ", tex=" + this.texture;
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
        Function function = this.glBindFramebuffer;
        if (function != null) {
            function.invoke(Void.class, new Integer[]{36160, Integer.valueOf(this.fbo)});
        }
        getGlx().glReadPixels(0, 0, width, height, 32993, 33639, buffer);
    }

    private final Function getFunction(String name) {
        Function function;
        Pointer ptr = getGlx().glXGetProcAddress(name);
        if (ptr == null || Pointer.nativeValue(ptr) == 0) {
            try {
                function = Function.getFunction("GL", name);
            } catch (Throwable unused) {
                function = null;
            }
            return function;
        }
        return Function.getFunction(ptr);
    }

    @Override // com.darkdeveloper.kawaiianimes.ui.player.mpv.GlContextBridge
    public final GetProcAddressCallback getGetProcAddress() {
        return this.getProcAddress;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.darkdeveloper.kawaiianimes.ui.player.mpv.GlContextBridge
    public final void destroy() {
        if (this.fbo != 0) {
            makeCurrent();
            Function function = this.glDeleteFramebuffers;
            if (function != null) {
                function.invoke(Void.class, new Serializable[]{1, new int[]{this.fbo}});
            }
            Function function2 = this.glDeleteTextures;
            if (function2 != null) {
                function2.invoke(Void.class, new Serializable[]{1, new int[]{this.texture}});
            }
            this.fbo = 0;
            this.texture = 0;
        }
        Pointer d = this.display;
        Pointer it = this.glxCtx;
        if (it != null && d != null) {
            GLX glx = getGlx();
            Pointer pointer = Pointer.NULL;
            Intrinsics.checkNotNullExpressionValue(pointer, "NULL");
            Pointer pointer2 = Pointer.NULL;
            Intrinsics.checkNotNullExpressionValue(pointer2, "NULL");
            glx.glXMakeCurrent(d, pointer, pointer2);
            getGlx().glXDestroyContext(d, it);
        }
        Pointer w = this.window;
        if (w != null && d != null) {
            getX11().XDestroyWindow(d, w);
        }
        if (d != null) {
            getX11().XCloseDisplay(d);
        }
        this.glxCtx = null;
        this.window = null;
        this.display = null;
    }
}
