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
import com.sun.jna.platform.win32.GDI32;
import com.sun.jna.platform.win32.User32;
import com.sun.jna.platform.win32.WinDef;
import com.sun.jna.platform.win32.WinGDI;
import java.io.PrintStream;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: WglContext.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/mpv/WglContext.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u001eH\u0016J\b\u0010 \u001a\u00020!H\u0016J\u0018\u0010\"\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\r2\u0006\u0010$\u001a\u00020\rH\u0016J\b\u0010%\u001a\u00020\rH\u0016J\b\u0010&\u001a\u00020\rH\u0016J\b\u0010'\u001a\u00020\rH\u0016J \u0010(\u001a\u00020!2\u0006\u0010#\u001a\u00020\r2\u0006\u0010$\u001a\u00020\r2\u0006\u0010)\u001a\u00020\u000bH\u0016J\u0012\u0010*\u001a\u0004\u0018\u00010\u00182\u0006\u0010+\u001a\u00020,H\u0002J\b\u00101\u001a\u00020!H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010-\u001a\u00020.X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u00100Ê\u0001\f\b3\u0012\b\b4\u0012\u0004\b\u0003\u0010\u0000¨\u00062"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/WglContext;", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/GlContextBridge;", "<init>", "()V", "log", "Lco/touchlab/kermit/Logger;", "hwnd", "Lcom/sun/jna/platform/win32/WinDef$HWND;", "hdc", "Lcom/sun/jna/platform/win32/WinDef$HDC;", "hglrc", "Lcom/sun/jna/Pointer;", "fbo", "", "texture", "fboWidth", "fboHeight", "opengl32", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/OpenGL32;", "getOpengl32", "()Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/OpenGL32;", "opengl32$delegate", "Lkotlin/Lazy;", "glGenFramebuffers", "Lcom/sun/jna/Function;", "glDeleteFramebuffers", "glBindFramebuffer", "glFramebufferTexture2D", "glCheckFramebufferStatus", "init", "", "makeCurrent", "detachCurrent", "", "ensureFbo", "width", "height", "getFbo", "getFboWidth", "getFboHeight", "readPixels", "buffer", "getFunction", "name", "", "getProcAddress", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/GetProcAddressCallback;", "getGetProcAddress", "()Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/GetProcAddressCallback;", "destroy", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nWglContext.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WglContext.kt\ncom/darkdeveloper/kawaiianimes/ui/player/mpv/WglContext\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,256:1\n164#2,2:257\n166#2:268\n164#2,2:269\n166#2:280\n164#2,2:281\n166#2:292\n164#2,2:293\n166#2:304\n164#2,2:305\n166#2:316\n164#2,2:317\n166#2:328\n164#2,2:330\n166#2:341\n31#3,9:259\n31#3,9:271\n31#3,9:283\n31#3,9:295\n31#3,9:307\n31#3,9:319\n31#3,9:332\n1#4:329\n*S KotlinDebug\n*F\n+ 1 WglContext.kt\ncom/darkdeveloper/kawaiianimes/ui/player/mpv/WglContext\n*L\n60#1:257,2\n60#1:268\n79#1:269,2\n79#1:280\n83#1:281,2\n83#1:292\n90#1:293,2\n90#1:304\n104#1:305,2\n104#1:316\n120#1:317,2\n120#1:328\n165#1:330,2\n165#1:341\n60#1:259,9\n79#1:271,9\n83#1:283,9\n90#1:295,9\n104#1:307,9\n120#1:319,9\n165#1:332,9\n*E\n"})
public final class WglContext implements GlContextBridge {
    private WinDef.HWND hwnd;
    private WinDef.HDC hdc;
    private Pointer hglrc;
    private int fbo;
    private int texture;
    private int fboWidth;
    private int fboHeight;
    private Function glGenFramebuffers;
    private Function glDeleteFramebuffers;
    private Function glBindFramebuffer;
    private Function glFramebufferTexture2D;
    private Function glCheckFramebufferStatus;

    @JvmField
    public static final int $stable = 8;
    private final Logger log = Logger.Companion.withTag("WglContext");

    /* JADX INFO: renamed from: opengl32$delegate, reason: from kotlin metadata */
    private final Lazy opengl32 = LazyKt.lazy(WglContext::opengl32_delegate$lambda$0);
    private final GetProcAddressCallback getProcAddress = new GetProcAddressCallback() { // from class: com.darkdeveloper.kawaiianimes.ui.player.mpv.WglContext$getProcAddress$1
        @Override // com.darkdeveloper.kawaiianimes.ui.player.mpv.GetProcAddressCallback
        public final Pointer invoke(Pointer ctx, String name) {
            Pointer pointer;
            Intrinsics.checkNotNullParameter(name, "name");
            Pointer ptr = this.this$0.getOpengl32().wglGetProcAddress(name);
            if (ptr != null && Pointer.nativeValue(ptr) != 0) {
                return ptr;
            }
            try {
                pointer = (Pointer) NativeLibrary.getInstance("opengl32").getFunction(name);
            } catch (Throwable unused) {
                pointer = null;
            }
            return pointer;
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

    /* JADX INFO: Access modifiers changed from: private */
    public final OpenGL32 getOpengl32() {
        Object value = this.opengl32.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (OpenGL32) value;
    }

    private static final OpenGL32 opengl32_delegate$lambda$0() {
        return (OpenGL32) Native.load("opengl32", OpenGL32.class);
    }

    @Override // com.darkdeveloper.kawaiianimes.ui.player.mpv.GlContextBridge
    public final boolean init() {
        this.hwnd = User32.INSTANCE.CreateWindowEx(0, "STATIC", "MPV_WGL_FAKE_WINDOW", 0, 0, 0, 1, 1, (WinDef.HWND) null, (WinDef.HMENU) null, (WinDef.HINSTANCE) null, (WinDef.LPVOID) null);
        if (this.hwnd == null) {
            BaseLogger baseLogger = this.log;
            baseLogger.getTag();
            BaseLogger this_$iv$iv = baseLogger;
            this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Error);
            return false;
        }
        this.hdc = User32.INSTANCE.GetDC(this.hwnd);
        WinGDI.PIXELFORMATDESCRIPTOR.ByReference pfd = new WinGDI.PIXELFORMATDESCRIPTOR.ByReference();
        ((WinGDI.PIXELFORMATDESCRIPTOR) pfd).nSize = (short) pfd.size();
        ((WinGDI.PIXELFORMATDESCRIPTOR) pfd).nVersion = (short) 1;
        ((WinGDI.PIXELFORMATDESCRIPTOR) pfd).dwFlags = 37;
        ((WinGDI.PIXELFORMATDESCRIPTOR) pfd).iPixelType = (byte) 0;
        ((WinGDI.PIXELFORMATDESCRIPTOR) pfd).cColorBits = (byte) 24;
        ((WinGDI.PIXELFORMATDESCRIPTOR) pfd).cAlphaBits = (byte) 8;
        ((WinGDI.PIXELFORMATDESCRIPTOR) pfd).cDepthBits = (byte) 24;
        ((WinGDI.PIXELFORMATDESCRIPTOR) pfd).iLayerType = (byte) 0;
        int iChoosePixelFormat = GDI32.INSTANCE.ChoosePixelFormat(this.hdc, pfd);
        if (iChoosePixelFormat != 0) {
            if (!GDI32.INSTANCE.SetPixelFormat(this.hdc, iChoosePixelFormat, pfd)) {
                BaseLogger baseLogger2 = this.log;
                baseLogger2.getTag();
                BaseLogger this_$iv$iv2 = baseLogger2;
                this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Error);
                return false;
            }
            this.hglrc = getOpengl32().wglCreateContext(this.hdc);
            if (this.hglrc == null) {
                BaseLogger baseLogger3 = this.log;
                baseLogger3.getTag();
                BaseLogger this_$iv$iv3 = baseLogger3;
                this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Error);
                return false;
            }
            makeCurrent();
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
            if (this.glGenFramebuffers == null || this.glBindFramebuffer == null) {
                BaseLogger baseLogger4 = this.log;
                baseLogger4.getTag();
                BaseLogger this_$iv$iv4 = baseLogger4;
                this_$iv$iv4.getConfig().getMinSeverity().compareTo(Severity.Error);
                getOpengl32().wglMakeCurrent(null, null);
                return false;
            }
            String str = "[WGL-DEBUG] WGL context created successfully: " + this.hglrc;
            PrintStream printStream = System.out;
            getOpengl32().wglMakeCurrent(null, null);
            return true;
        }
        BaseLogger baseLogger5 = this.log;
        baseLogger5.getTag();
        BaseLogger this_$iv$iv5 = baseLogger5;
        this_$iv$iv5.getConfig().getMinSeverity().compareTo(Severity.Error);
        return false;
    }

    @Override // com.darkdeveloper.kawaiianimes.ui.player.mpv.GlContextBridge
    public final boolean makeCurrent() {
        if (this.hdc == null || this.hglrc == null) {
            return false;
        }
        boolean ok = getOpengl32().wglMakeCurrent(this.hdc, this.hglrc);
        if (!ok) {
            BaseLogger baseLogger = this.log;
            baseLogger.getTag();
            BaseLogger this_$iv$iv = baseLogger;
            this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Error);
        }
        return ok;
    }

    @Override // com.darkdeveloper.kawaiianimes.ui.player.mpv.GlContextBridge
    public final void detachCurrent() {
        getOpengl32().wglMakeCurrent(null, null);
    }

    @Override // com.darkdeveloper.kawaiianimes.ui.player.mpv.GlContextBridge
    public final boolean ensureFbo(int width, int height) {
        if (this.fbo != 0 && width == this.fboWidth && height == this.fboHeight) {
            return true;
        }
        makeCurrent();
        if (this.fbo != 0) {
            Memory arr = new Memory(4L);
            arr.setInt(0L, this.fbo);
            Function function = this.glDeleteFramebuffers;
            if (function != null) {
                function.invoke(Void.class, new Object[]{1, arr});
            }
            Memory arr2 = new Memory(4L);
            arr2.setInt(0L, this.texture);
            getOpengl32().glDeleteTextures(1, (Pointer) arr2);
        }
        Memory texBuf = new Memory(4L);
        getOpengl32().glGenTextures(1, (Pointer) texBuf);
        this.texture = texBuf.getInt(0L);
        getOpengl32().glBindTexture(3553, this.texture);
        getOpengl32().glTexImage2D(3553, 0, 32856, width, height, 0, 6408, 5121, null);
        getOpengl32().glTexParameteri(3553, 10241, 9729);
        getOpengl32().glTexParameteri(3553, 10240, 9729);
        Memory fboBuf = new Memory(4L);
        Function function2 = this.glGenFramebuffers;
        if (function2 != null) {
            function2.invoke(Void.class, new Object[]{1, fboBuf});
        }
        this.fbo = fboBuf.getInt(0L);
        Function function3 = this.glBindFramebuffer;
        if (function3 != null) {
            function3.invoke(Void.class, new Integer[]{36160, Integer.valueOf(this.fbo)});
        }
        Function function4 = this.glFramebufferTexture2D;
        if (function4 != null) {
            function4.invoke(Void.class, new Integer[]{36160, 36064, 3553, Integer.valueOf(this.texture), 0});
        }
        Function function5 = this.glCheckFramebufferStatus;
        Object objInvoke = function5 != null ? function5.invoke(Integer.TYPE, new Integer[]{36160}) : null;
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
        String str2 = "[WGL-DEBUG] FBO created: " + width + "x" + height + ", fbo=" + this.fbo + ", tex=" + this.texture;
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
        getOpengl32().glReadPixels(0, 0, width, height, 32993, 33639, buffer);
    }

    private final Function getFunction(String name) {
        Function function;
        Pointer ptr = getOpengl32().wglGetProcAddress(name);
        if (ptr != null && Pointer.nativeValue(ptr) != 0) {
            return Function.getFunction(ptr);
        }
        try {
            function = NativeLibrary.getInstance("opengl32").getFunction(name);
        } catch (Throwable unused) {
            function = null;
        }
        return function;
    }

    @Override // com.darkdeveloper.kawaiianimes.ui.player.mpv.GlContextBridge
    public final GetProcAddressCallback getGetProcAddress() {
        return this.getProcAddress;
    }

    @Override // com.darkdeveloper.kawaiianimes.ui.player.mpv.GlContextBridge
    public final void destroy() {
        if (this.fbo != 0) {
            makeCurrent();
            Memory arrFbo = new Memory(4L);
            arrFbo.setInt(0L, this.fbo);
            Function function = this.glDeleteFramebuffers;
            if (function != null) {
                function.invoke(Void.class, new Object[]{1, arrFbo});
            }
            Memory arrTex = new Memory(4L);
            arrTex.setInt(0L, this.texture);
            getOpengl32().glDeleteTextures(1, (Pointer) arrTex);
            this.fbo = 0;
            this.texture = 0;
        }
        Pointer it = this.hglrc;
        if (it != null) {
            getOpengl32().wglMakeCurrent(null, null);
            getOpengl32().wglDeleteContext(it);
        }
        WinDef.HWND it2 = this.hwnd;
        if (it2 != null) {
            User32.INSTANCE.DestroyWindow(it2);
        }
        this.hglrc = null;
        this.hdc = null;
        this.hwnd = null;
    }
}
