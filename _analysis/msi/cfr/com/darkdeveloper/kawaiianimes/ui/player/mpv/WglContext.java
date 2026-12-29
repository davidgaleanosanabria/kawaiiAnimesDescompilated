/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  co.touchlab.kermit.BaseLogger
 *  co.touchlab.kermit.Logger
 *  co.touchlab.kermit.Severity
 *  com.sun.jna.Function
 *  com.sun.jna.Memory
 *  com.sun.jna.Native
 *  com.sun.jna.NativeLibrary
 *  com.sun.jna.Pointer
 *  com.sun.jna.platform.win32.GDI32
 *  com.sun.jna.platform.win32.User32
 *  com.sun.jna.platform.win32.WinDef$HDC
 *  com.sun.jna.platform.win32.WinDef$HWND
 *  com.sun.jna.platform.win32.WinGDI$PIXELFORMATDESCRIPTOR$ByReference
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
import com.darkdeveloper.kawaiianimes.ui.player.mpv.GetProcAddressCallback;
import com.darkdeveloper.kawaiianimes.ui.player.mpv.GlContextBridge;
import com.darkdeveloper.kawaiianimes.ui.player.mpv.OpenGL32;
import com.sun.jna.Function;
import com.sun.jna.Memory;
import com.sun.jna.Native;
import com.sun.jna.NativeLibrary;
import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.GDI32;
import com.sun.jna.platform.win32.User32;
import com.sun.jna.platform.win32.WinDef;
import com.sun.jna.platform.win32.WinGDI;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u001eH\u0016J\b\u0010 \u001a\u00020!H\u0016J\u0018\u0010\"\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\r2\u0006\u0010$\u001a\u00020\rH\u0016J\b\u0010%\u001a\u00020\rH\u0016J\b\u0010&\u001a\u00020\rH\u0016J\b\u0010'\u001a\u00020\rH\u0016J \u0010(\u001a\u00020!2\u0006\u0010#\u001a\u00020\r2\u0006\u0010$\u001a\u00020\r2\u0006\u0010)\u001a\u00020\u000bH\u0016J\u0012\u0010*\u001a\u0004\u0018\u00010\u00182\u0006\u0010+\u001a\u00020,H\u0002J\b\u00101\u001a\u00020!H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0018X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0018X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0018X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0018X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010-\u001a\u00020.X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u00100\u00ca\u0001\f\b3\u0012\b\b4\u0012\u0004\b\u0003\u0010\u0000\u00a8\u00062"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/WglContext;", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/GlContextBridge;", "<init>", "()V", "log", "Lco/touchlab/kermit/Logger;", "hwnd", "Lcom/sun/jna/platform/win32/WinDef$HWND;", "hdc", "Lcom/sun/jna/platform/win32/WinDef$HDC;", "hglrc", "Lcom/sun/jna/Pointer;", "fbo", "", "texture", "fboWidth", "fboHeight", "opengl32", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/OpenGL32;", "getOpengl32", "()Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/OpenGL32;", "opengl32$delegate", "Lkotlin/Lazy;", "glGenFramebuffers", "Lcom/sun/jna/Function;", "glDeleteFramebuffers", "glBindFramebuffer", "glFramebufferTexture2D", "glCheckFramebufferStatus", "init", "", "makeCurrent", "detachCurrent", "", "ensureFbo", "width", "height", "getFbo", "getFboWidth", "getFboHeight", "readPixels", "buffer", "getFunction", "name", "", "getProcAddress", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/GetProcAddressCallback;", "getGetProcAddress", "()Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/GetProcAddressCallback;", "destroy", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nWglContext.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WglContext.kt\ncom/darkdeveloper/kawaiianimes/ui/player/mpv/WglContext\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,256:1\n164#2,2:257\n166#2:268\n164#2,2:269\n166#2:280\n164#2,2:281\n166#2:292\n164#2,2:293\n166#2:304\n164#2,2:305\n166#2:316\n164#2,2:317\n166#2:328\n164#2,2:330\n166#2:341\n31#3,9:259\n31#3,9:271\n31#3,9:283\n31#3,9:295\n31#3,9:307\n31#3,9:319\n31#3,9:332\n1#4:329\n*S KotlinDebug\n*F\n+ 1 WglContext.kt\ncom/darkdeveloper/kawaiianimes/ui/player/mpv/WglContext\n*L\n60#1:257,2\n60#1:268\n79#1:269,2\n79#1:280\n83#1:281,2\n83#1:292\n90#1:293,2\n90#1:304\n104#1:305,2\n104#1:316\n120#1:317,2\n120#1:328\n165#1:330,2\n165#1:341\n60#1:259,9\n79#1:271,9\n83#1:283,9\n90#1:295,9\n104#1:307,9\n120#1:319,9\n165#1:332,9\n*E\n"})
public final class WglContext
implements GlContextBridge {
    private final Logger log = Logger.Companion.withTag("WglContext");
    private WinDef.HWND hwnd;
    private WinDef.HDC hdc;
    private Pointer hglrc;
    private int fbo;
    private int texture;
    private int fboWidth;
    private int fboHeight;
    private final Lazy opengl32$delegate = LazyKt.lazy(WglContext::opengl32_delegate$lambda$0);
    private Function glGenFramebuffers;
    private Function glDeleteFramebuffers;
    private Function glBindFramebuffer;
    private Function glFramebufferTexture2D;
    private Function glCheckFramebufferStatus;
    private final GetProcAddressCallback getProcAddress = new GetProcAddressCallback(this){
        final /* synthetic */ WglContext this$0;
        {
            void var1_1;
            this.this$0 = var1_1;
        }

        /*
         * WARNING - void declaration
         */
        public final Pointer invoke(Pointer ctx, String name) {
            Pointer pointer;
            Intrinsics.checkNotNullParameter((Object)name, (String)"name");
            Pointer ptr = WglContext.access$getOpengl32(this.this$0).wglGetProcAddress(name);
            if (ptr != null && Pointer.nativeValue((Pointer)ptr) != 0L) {
                return pointer;
            }
            try {
                void var2_2;
                pointer = (Pointer)NativeLibrary.getInstance((String)"opengl32").getFunction((String)var2_2);
            }
            catch (Throwable throwable) {
                pointer = null;
            }
            return pointer;
        }
    };
    @JvmField
    public static final int $stable = 8;

    private final OpenGL32 getOpengl32() {
        Lazy lazy = this.opengl32$delegate;
        Object object = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"getValue(...)");
        return (OpenGL32)object;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final boolean init() {
        Function function;
        Function function2;
        Function function3;
        Function function4;
        void severity$iv$iv3;
        void this_$iv$iv;
        Logger $this$iv;
        String className = "MPV_WGL_FAKE_WINDOW";
        this.hwnd = User32.INSTANCE.CreateWindowEx(0, "STATIC", className, 0, 0, 0, 1, 1, null, null, null, null);
        if (this.hwnd == null) {
            $this$iv = this.log;
            $this$iv.getTag();
            $this$iv = (BaseLogger)$this$iv;
            Severity severity$iv$iv2 = Severity.Error;
            this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv2);
            return false;
        }
        this.hdc = User32.INSTANCE.GetDC(this.hwnd);
        WinGDI.PIXELFORMATDESCRIPTOR.ByReference pfd = new WinGDI.PIXELFORMATDESCRIPTOR.ByReference();
        new WinGDI.PIXELFORMATDESCRIPTOR.ByReference().nSize = (short)pfd.size();
        pfd.nVersion = 1;
        pfd.dwFlags = 37;
        pfd.iPixelType = 0;
        pfd.cColorBits = (byte)24;
        pfd.cAlphaBits = (byte)8;
        pfd.cDepthBits = (byte)24;
        pfd.iLayerType = 0;
        int pixelFormat = GDI32.INSTANCE.ChoosePixelFormat(this.hdc, pfd);
        if (pixelFormat == 0) {
            $this$iv = this.log;
            $this$iv.getTag();
            $this$iv = (BaseLogger)$this$iv;
            Severity severity$iv$iv3 = Severity.Error;
            this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv3);
            return false;
        }
        if (!GDI32.INSTANCE.SetPixelFormat(this.hdc, (int)severity$iv$iv3, (WinGDI.PIXELFORMATDESCRIPTOR.ByReference)this_$iv$iv)) {
            $this$iv = this.log;
            $this$iv.getTag();
            $this$iv = (BaseLogger)$this$iv;
            Severity severity$iv$iv4 = Severity.Error;
            this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv4);
            return false;
        }
        this.hglrc = this.getOpengl32().wglCreateContext(this.hdc);
        if (this.hglrc == null) {
            $this$iv = this.log;
            $this$iv.getTag();
            $this$iv = (BaseLogger)$this$iv;
            Severity severity$iv$iv5 = Severity.Error;
            this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv5);
            return false;
        }
        this.makeCurrent();
        Function function5 = this.getFunction("glGenFramebuffers");
        if (function5 == null) {
            function5 = this.glGenFramebuffers = this.getFunction("glGenFramebuffersEXT");
        }
        if ((function4 = this.getFunction("glDeleteFramebuffers")) == null) {
            function4 = this.glDeleteFramebuffers = this.getFunction("glDeleteFramebuffersEXT");
        }
        if ((function3 = this.getFunction("glBindFramebuffer")) == null) {
            function3 = this.glBindFramebuffer = this.getFunction("glBindFramebufferEXT");
        }
        if ((function2 = this.getFunction("glFramebufferTexture2D")) == null) {
            function2 = this.glFramebufferTexture2D = this.getFunction("glFramebufferTexture2DEXT");
        }
        if ((function = this.getFunction("glCheckFramebufferStatus")) == null) {
            function = this.glCheckFramebufferStatus = this.getFunction("glCheckFramebufferStatusEXT");
        }
        if (this.glGenFramebuffers == null || this.glBindFramebuffer == null) {
            void var2_7;
            void var1_1;
            $this$iv = this.log;
            $this$iv.getTag();
            $this$iv = (BaseLogger)$this$iv;
            Severity severity$iv$iv6 = Severity.Error;
            var1_1.getConfig().getMinSeverity().compareTo((Enum)var2_7);
            this.getOpengl32().wglMakeCurrent(null, null);
            return false;
        }
        String cfr_ignored_0 = "[WGL-DEBUG] WGL context created successfully: " + this.hglrc;
        this.getOpengl32().wglMakeCurrent(null, null);
        return true;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final boolean makeCurrent() {
        void var1_1;
        if (this.hdc == null || this.hglrc == null) {
            return false;
        }
        boolean ok = this.getOpengl32().wglMakeCurrent(this.hdc, this.hglrc);
        if (!ok) {
            void var3_3;
            void var2_2;
            Logger $this$iv = this.log;
            $this$iv.getTag();
            $this$iv = (BaseLogger)$this$iv;
            Severity severity$iv$iv = Severity.Error;
            var2_2.getConfig().getMinSeverity().compareTo((Enum)var3_3);
        }
        return (boolean)var1_1;
    }

    @Override
    public final void detachCurrent() {
        this.getOpengl32().wglMakeCurrent(null, null);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final boolean ensureFbo(int width2, int height) {
        void var2_3;
        void var1_1;
        Object object;
        Object[] objectArray;
        Object[] objectArray2;
        if (this.fbo != 0 && width2 == this.fboWidth && height == this.fboHeight) {
            return true;
        }
        this.makeCurrent();
        if (this.fbo != 0) {
            Object[] objectArray3;
            objectArray2 = objectArray3 = new Memory(4L);
            objectArray3.setInt(0L, this.fbo);
            Function function = this.glDeleteFramebuffers;
            if (function != null) {
                void arr;
                Object[] objectArray4 = new Object[2];
                objectArray2 = objectArray4;
                objectArray4[0] = Integer.valueOf(1);
                objectArray2[1] = arr;
                function.invoke(Void.class, objectArray2);
            }
            objectArray = objectArray2 = new Memory(4L);
            objectArray2.setInt(0L, this.texture);
            Object[] arr2 = objectArray2;
            this.getOpengl32().glDeleteTextures(1, (Pointer)arr2);
        }
        Memory texBuf = new Memory(4L);
        this.getOpengl32().glGenTextures(1, (Pointer)texBuf);
        this.texture = texBuf.getInt(0L);
        this.getOpengl32().glBindTexture(3553, this.texture);
        this.getOpengl32().glTexImage2D(3553, 0, 32856, width2, height, 0, 6408, 5121, null);
        this.getOpengl32().glTexParameteri(3553, 10241, 9729);
        this.getOpengl32().glTexParameteri(3553, 10240, 9729);
        Object[] fboBuf = new Memory(4L);
        Function function = this.glGenFramebuffers;
        if (function != null) {
            Object[] objectArray5 = new Object[2];
            objectArray = objectArray5;
            objectArray5[0] = 1;
            objectArray[1] = fboBuf;
            function.invoke(Void.class, objectArray);
        }
        this.fbo = fboBuf.getInt(0L);
        Function function2 = this.glBindFramebuffer;
        if (function2 != null) {
            Integer[] integerArray = new Integer[2];
            objectArray2 = integerArray;
            integerArray[0] = 36160;
            objectArray2[1] = this.fbo;
            function2.invoke(Void.class, objectArray2);
        }
        Function function3 = this.glFramebufferTexture2D;
        if (function3 != null) {
            Integer[] integerArray = new Integer[5];
            objectArray2 = integerArray;
            integerArray[0] = 36160;
            objectArray2[1] = 36064;
            objectArray2[2] = 3553;
            objectArray2[3] = this.texture;
            objectArray2[4] = 0;
            function3.invoke(Void.class, objectArray2);
        }
        Function function4 = this.glCheckFramebufferStatus;
        if (function4 != null) {
            Object[] objectArray6 = new Integer[1];
            fboBuf = objectArray6;
            objectArray6[0] = 36160;
            object = function4.invoke(Integer.TYPE, fboBuf);
        } else {
            object = null;
        }
        fboBuf = object;
        Integer n = object instanceof Integer ? (Integer)fboBuf : null;
        int status = n != null ? n : 0;
        if (status != 36053) {
            void var2_4;
            void var1_2;
            Logger $this$iv = this.log;
            $this$iv.getTag();
            BaseLogger width2 = (BaseLogger)$this$iv;
            Severity severity$iv$iv = Severity.Error;
            if (var1_2.getConfig().getMinSeverity().compareTo((Enum)var2_4) <= 0) {
                void var3_6;
                String cfr_ignored_0 = "FBO not complete: " + (int)var3_6;
            }
            return false;
        }
        this.fboWidth = var1_1;
        this.fboHeight = var2_3;
        String cfr_ignored_1 = "[WGL-DEBUG] FBO created: " + (int)var1_1 + "x" + (int)var2_3 + ", fbo=" + this.fbo + ", tex=" + this.texture;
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
        Function function = this.glBindFramebuffer;
        if (function != null) {
            Object[] objectArray = new Integer[2];
            Object[] objectArray2 = objectArray;
            objectArray[0] = 36160;
            objectArray2[1] = this.fbo;
            function.invoke(Void.class, objectArray2);
        }
        this.getOpengl32().glReadPixels(0, 0, (int)var1_1, (int)var2_2, 32993, 33639, (Pointer)var3_3);
    }

    /*
     * WARNING - void declaration
     */
    private final Function getFunction(String name) {
        Function function;
        Pointer ptr = this.getOpengl32().wglGetProcAddress(name);
        if (ptr != null && Pointer.nativeValue((Pointer)ptr) != 0L) {
            void var2_2;
            return Function.getFunction((Pointer)var2_2);
        }
        try {
            function = NativeLibrary.getInstance((String)"opengl32").getFunction((String)function);
        }
        catch (Throwable throwable) {
            function = null;
        }
        return function;
    }

    @Override
    public final GetProcAddressCallback getGetProcAddress() {
        return this.getProcAddress;
    }

    @Override
    public final void destroy() {
        Pointer it;
        Memory memory;
        if (this.fbo != 0) {
            Memory arrFbo;
            Memory memory2;
            this.makeCurrent();
            memory = memory2 = new Memory(4L);
            memory2.setInt(0L, this.fbo);
            Function function = this.glDeleteFramebuffers;
            if (function != null) {
                Memory memory3 = new Object[2];
                memory = memory3;
                memory3[0] = Integer.valueOf(1);
                memory[1] = arrFbo;
                function.invoke(Void.class, (Object[])memory);
            }
            arrFbo = memory = new Memory(4L);
            memory.setInt(0L, this.texture);
            Memory arrTex = memory;
            this.getOpengl32().glDeleteTextures(1, (Pointer)memory2);
            this.fbo = 0;
            this.texture = 0;
        }
        Pointer pointer = this.hglrc;
        if (pointer != null) {
            it = pointer;
            this.getOpengl32().wglMakeCurrent(null, null);
            this.getOpengl32().wglDeleteContext(it);
        }
        WinDef.HWND hWND = this.hwnd;
        if (hWND != null) {
            it = hWND;
            User32.INSTANCE.DestroyWindow((WinDef.HWND)memory);
        }
        this.hglrc = null;
        this.hdc = null;
        this.hwnd = null;
    }

    private static final OpenGL32 opengl32_delegate$lambda$0() {
        return (OpenGL32)Native.load((String)"opengl32", OpenGL32.class);
    }

    public static final /* synthetic */ OpenGL32 access$getOpengl32(WglContext $this) {
        return $this.getOpengl32();
    }
}

