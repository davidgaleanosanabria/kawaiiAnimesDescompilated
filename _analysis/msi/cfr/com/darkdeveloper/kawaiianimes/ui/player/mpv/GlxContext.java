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
import com.darkdeveloper.kawaiianimes.ui.player.mpv.GLX;
import com.darkdeveloper.kawaiianimes.ui.player.mpv.GetProcAddressCallback;
import com.darkdeveloper.kawaiianimes.ui.player.mpv.GlContextBridge;
import com.darkdeveloper.kawaiianimes.ui.player.mpv.X11;
import com.darkdeveloper.kawaiianimes.ui.player.mpv.XVisualInfo;
import com.sun.jna.Function;
import com.sun.jna.Memory;
import com.sun.jna.Native;
import com.sun.jna.NativeLibrary;
import com.sun.jna.Pointer;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020#H\u0016J\b\u0010%\u001a\u00020&H\u0016J\u0018\u0010'\u001a\u00020#2\u0006\u0010(\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\u000bH\u0016J\b\u0010*\u001a\u00020\u000bH\u0016J\b\u0010+\u001a\u00020\u000bH\u0016J\b\u0010,\u001a\u00020\u000bH\u0016J \u0010-\u001a\u00020&2\u0006\u0010(\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\u0007H\u0016J\u0012\u0010/\u001a\u0004\u0018\u00010\u001b2\u0006\u00100\u001a\u000201H\u0002J\b\u00106\u001a\u00020&H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0017\u0010\u0018R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u001bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010\u001bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\u001bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u00102\u001a\u000203X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b4\u00105\u00ca\u0001\f\b8\u0012\b\b9\u0012\u0004\b\u0003\u0010\u0000\u00a8\u00067"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/GlxContext;", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/GlContextBridge;", "<init>", "()V", "log", "Lco/touchlab/kermit/Logger;", "display", "Lcom/sun/jna/Pointer;", "window", "glxCtx", "fbo", "", "texture", "fboWidth", "fboHeight", "x11", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/X11;", "getX11", "()Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/X11;", "x11$delegate", "Lkotlin/Lazy;", "glx", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/GLX;", "getGlx", "()Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/GLX;", "glx$delegate", "glGenTextures", "Lcom/sun/jna/Function;", "glDeleteTextures", "glGenFramebuffers", "glDeleteFramebuffers", "glBindFramebuffer", "glFramebufferTexture2D", "glCheckFramebufferStatus", "init", "", "makeCurrent", "detachCurrent", "", "ensureFbo", "width", "height", "getFbo", "getFboWidth", "getFboHeight", "readPixels", "buffer", "getFunction", "name", "", "getProcAddress", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/GetProcAddressCallback;", "getGetProcAddress", "()Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/GetProcAddressCallback;", "destroy", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nGlxContext.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GlxContext.kt\ncom/darkdeveloper/kawaiianimes/ui/player/mpv/GlxContext\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,276:1\n164#2,2:277\n166#2:288\n164#2,2:289\n166#2:300\n164#2,2:301\n166#2:312\n164#2,2:313\n166#2:324\n164#2,2:325\n166#2:336\n164#2,2:338\n166#2:349\n31#3,9:279\n31#3,9:291\n31#3,9:303\n31#3,9:315\n31#3,9:327\n31#3,9:340\n1#4:337\n*S KotlinDebug\n*F\n+ 1 GlxContext.kt\ncom/darkdeveloper/kawaiianimes/ui/player/mpv/GlxContext\n*L\n51#1:277,2\n51#1:288\n67#1:289,2\n67#1:300\n77#1:301,2\n77#1:312\n84#1:313,2\n84#1:324\n100#1:325,2\n100#1:336\n154#1:338,2\n154#1:349\n51#1:279,9\n67#1:291,9\n77#1:303,9\n84#1:315,9\n100#1:327,9\n154#1:340,9\n*E\n"})
public final class GlxContext
implements GlContextBridge {
    private final Logger log = Logger.Companion.withTag("GlxContext");
    private Pointer display;
    private Pointer window;
    private Pointer glxCtx;
    private int fbo;
    private int texture;
    private int fboWidth;
    private int fboHeight;
    private final Lazy x11$delegate = LazyKt.lazy(GlxContext::x11_delegate$lambda$0);
    private final Lazy glx$delegate = LazyKt.lazy(GlxContext::glx_delegate$lambda$0);
    private Function glGenTextures;
    private Function glDeleteTextures;
    private Function glGenFramebuffers;
    private Function glDeleteFramebuffers;
    private Function glBindFramebuffer;
    private Function glFramebufferTexture2D;
    private Function glCheckFramebufferStatus;
    private final GetProcAddressCallback getProcAddress = new GetProcAddressCallback(this){
        final /* synthetic */ GlxContext this$0;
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
            Pointer ptr = GlxContext.access$getGlx(this.this$0).glXGetProcAddress(name);
            if (ptr != null && Pointer.nativeValue((Pointer)ptr) != 0L) {
                return ptr;
            }
            NativeLibrary it = NativeLibrary.getInstance((String)"GL");
            try {
                void var2_2;
                pointer = pointer.getGlobalVariableAddress((String)var2_2);
            }
            catch (Throwable throwable) {
                pointer = null;
            }
            return pointer;
        }
    };
    @JvmField
    public static final int $stable = 8;

    private final X11 getX11() {
        Lazy lazy = this.x11$delegate;
        Object object = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"getValue(...)");
        return (X11)object;
    }

    private final GLX getGlx() {
        Lazy lazy = this.glx$delegate;
        Object object = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"getValue(...)");
        return (GLX)object;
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
        BaseLogger this_$iv$iv;
        Severity severity$iv$iv;
        Logger $this$iv;
        void this_$iv$iv2;
        Severity severity$iv$iv2;
        void attribs;
        Pointer pointer = this.display = this.getX11().XOpenDisplay(null);
        if (pointer == null) {
            void this_$iv$iv3;
            GlxContext glxContext = this;
            Logger $this$iv2 = glxContext.log;
            $this$iv2.getTag();
            BaseLogger baseLogger = (BaseLogger)$this$iv2;
            Severity severity$iv$iv3 = Severity.Error;
            this_$iv$iv3.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv3);
            return false;
        }
        Pointer d = pointer;
        Pointer root = this.getX11().XDefaultRootWindow(d);
        int[] nArray = new int[5];
        int[] nArray2 = nArray;
        nArray[0] = 4;
        nArray2[1] = 12;
        nArray2[2] = 24;
        nArray2[3] = 5;
        nArray2[4] = 0;
        Pointer visInfo = this.getGlx().glXChooseVisual(d, 0, (int[])attribs);
        if (visInfo == null) {
            Logger $this$iv3 = this.log;
            $this$iv3.getTag();
            d = (BaseLogger)$this$iv3;
            severity$iv$iv2 = Severity.Error;
            this_$iv$iv2.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv2);
            return false;
        }
        XVisualInfo xVisualInfo = new XVisualInfo(visInfo);
        xVisualInfo.read();
        X11 x11 = this.getX11();
        Severity severity = severity$iv$iv2;
        if (severity == null) {
            severity = Pointer.NULL;
        }
        this.window = x11.XCreateSimpleWindow((Pointer)this_$iv$iv2, (Pointer)severity, 0, 0, 1, 1, 0, 0, 0);
        if (this.window == null) {
            $this$iv = this.log;
            $this$iv.getTag();
            severity$iv$iv2 = (BaseLogger)$this$iv;
            severity$iv$iv = Severity.Error;
            this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
            return false;
        }
        this.glxCtx = this.getGlx().glXCreateContext((Pointer)severity$iv$iv, (Pointer)nArray2, null, true);
        if (this.glxCtx == null) {
            $this$iv = this.log;
            $this$iv.getTag();
            this_$iv$iv = (BaseLogger)$this$iv;
            severity$iv$iv = Severity.Error;
            this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
            return false;
        }
        this.makeCurrent();
        this.glGenTextures = this.getFunction("glGenTextures");
        this.glDeleteTextures = this.getFunction("glDeleteTextures");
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
            void var1_7;
            void var2_9;
            $this$iv = this.log;
            $this$iv.getTag();
            this_$iv$iv = (BaseLogger)$this$iv;
            severity$iv$iv = Severity.Error;
            var2_9.getConfig().getMinSeverity().compareTo((Enum)var1_7);
            GLX gLX = this.getGlx();
            Pointer pointer2 = this.display;
            Intrinsics.checkNotNull((Object)pointer2);
            Pointer pointer3 = Pointer.NULL;
            Intrinsics.checkNotNullExpressionValue((Object)pointer3, (String)"NULL");
            Pointer pointer4 = Pointer.NULL;
            Intrinsics.checkNotNullExpressionValue((Object)pointer4, (String)"NULL");
            gLX.glXMakeCurrent(pointer2, pointer3, pointer4);
            return false;
        }
        String cfr_ignored_0 = "[GLX-DEBUG] GLX context created successfully: " + this.glxCtx;
        GLX gLX = this.getGlx();
        Pointer pointer5 = this.display;
        Intrinsics.checkNotNull((Object)pointer5);
        Pointer pointer6 = Pointer.NULL;
        Intrinsics.checkNotNullExpressionValue((Object)pointer6, (String)"NULL");
        Pointer pointer7 = Pointer.NULL;
        Intrinsics.checkNotNullExpressionValue((Object)pointer7, (String)"NULL");
        gLX.glXMakeCurrent(pointer5, pointer6, pointer7);
        return true;
    }

    @Override
    public final boolean makeCurrent() {
        if (this.display == null || this.window == null || this.glxCtx == null) {
            return false;
        }
        GLX gLX = this.getGlx();
        Pointer pointer = this.display;
        Intrinsics.checkNotNull((Object)pointer);
        Pointer pointer2 = this.window;
        Intrinsics.checkNotNull((Object)pointer2);
        Pointer pointer3 = this.glxCtx;
        Intrinsics.checkNotNull((Object)pointer3);
        return gLX.glXMakeCurrent(pointer, pointer2, pointer3);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final void detachCurrent() {
        Pointer pointer = this.display;
        if (pointer != null) {
            void var1_1;
            Pointer it = pointer;
            GLX gLX = this.getGlx();
            Pointer pointer2 = Pointer.NULL;
            Intrinsics.checkNotNullExpressionValue((Object)pointer2, (String)"NULL");
            Pointer pointer3 = Pointer.NULL;
            Intrinsics.checkNotNullExpressionValue((Object)pointer3, (String)"NULL");
            gLX.glXMakeCurrent((Pointer)var1_1, pointer2, pointer3);
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final boolean ensureFbo(int width2, int height) {
        void var2_3;
        void var1_1;
        Object object;
        void texBuf;
        Object[] objectArray;
        Object[] objectArray2;
        if (this.fbo != 0 && width2 == this.fboWidth && height == this.fboHeight) {
            return true;
        }
        this.makeCurrent();
        if (this.fbo != 0) {
            Function function = this.glDeleteFramebuffers;
            if (function != null) {
                Serializable[] serializableArray = new Serializable[2];
                objectArray2 = serializableArray;
                serializableArray[0] = Integer.valueOf(1);
                int[] nArray = new int[1];
                objectArray = nArray;
                nArray[0] = this.fbo;
                objectArray2[1] = (int)objectArray;
                function.invoke(Void.class, objectArray2);
            }
            Function function2 = this.glDeleteTextures;
            if (function2 != null) {
                Serializable[] serializableArray = new Serializable[2];
                objectArray2 = serializableArray;
                serializableArray[0] = Integer.valueOf(1);
                int[] nArray = new int[1];
                objectArray = nArray;
                nArray[0] = this.texture;
                objectArray2[1] = (int)objectArray;
                function2.invoke(Void.class, objectArray2);
            }
        }
        int[] nArray = new int[1];
        objectArray2 = nArray;
        nArray[0] = 0;
        Function function = this.glGenTextures;
        if (function != null) {
            Serializable[] serializableArray = new Serializable[2];
            objectArray = serializableArray;
            serializableArray[0] = Integer.valueOf(1);
            objectArray[1] = texBuf;
            function.invoke(Void.class, objectArray);
        }
        this.texture = texBuf[0];
        this.getGlx().glBindTexture(3553, this.texture);
        this.getGlx().glTexImage2D(3553, 0, 32856, width2, height, 0, 6408, 5121, null);
        this.getGlx().glTexParameteri(3553, 10241, 9729);
        this.getGlx().glTexParameteri(3553, 10240, 9729);
        Object[] fboBuf = new Memory(4L);
        Function function3 = this.glGenFramebuffers;
        if (function3 != null) {
            Object[] objectArray3 = new Object[2];
            objectArray = objectArray3;
            objectArray3[0] = 1;
            objectArray[1] = fboBuf;
            function3.invoke(Void.class, objectArray);
        }
        this.fbo = fboBuf.getInt(0L);
        Function function4 = this.glBindFramebuffer;
        if (function4 != null) {
            Integer[] integerArray = new Integer[2];
            objectArray = integerArray;
            integerArray[0] = 36160;
            objectArray[1] = this.fbo;
            function4.invoke(Void.class, objectArray);
        }
        Function function5 = this.glFramebufferTexture2D;
        if (function5 != null) {
            Integer[] integerArray = new Integer[5];
            objectArray = integerArray;
            integerArray[0] = 36160;
            objectArray[1] = 36064;
            objectArray[2] = 3553;
            objectArray[3] = this.texture;
            objectArray[4] = 0;
            function5.invoke(Void.class, objectArray);
        }
        Function function6 = this.glCheckFramebufferStatus;
        if (function6 != null) {
            Object[] objectArray4 = new Integer[1];
            fboBuf = objectArray4;
            objectArray4[0] = 36160;
            object = function6.invoke(Integer.TYPE, fboBuf);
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
        String cfr_ignored_1 = "[GLX-DEBUG] FBO created: " + (int)var1_1 + "x" + (int)var2_3 + ", fbo=" + this.fbo + ", tex=" + this.texture;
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
        this.getGlx().glReadPixels(0, 0, (int)var1_1, (int)var2_2, 32993, 33639, (Pointer)var3_3);
    }

    /*
     * WARNING - void declaration
     */
    private final Function getFunction(String name) {
        void var2_2;
        Pointer ptr = this.getGlx().glXGetProcAddress(name);
        if (ptr == null || Pointer.nativeValue((Pointer)ptr) == 0L) {
            Function function;
            try {
                function = Function.getFunction((String)"GL", (String)function);
            }
            catch (Throwable throwable) {
                function = null;
            }
            return function;
        }
        return Function.getFunction((Pointer)var2_2);
    }

    @Override
    public final GetProcAddressCallback getGetProcAddress() {
        return this.getProcAddress;
    }

    @Override
    public final void destroy() {
        Pointer it;
        int[] nArray;
        Object[] objectArray;
        if (this.fbo != 0) {
            this.makeCurrent();
            Function function = this.glDeleteFramebuffers;
            if (function != null) {
                Object[] objectArray2 = new Serializable[2];
                objectArray = objectArray2;
                objectArray2[0] = Integer.valueOf(1);
                int[] nArray2 = new int[1];
                nArray = nArray2;
                nArray2[0] = this.fbo;
                objectArray[1] = nArray;
                function.invoke(Void.class, objectArray);
            }
            Function function2 = this.glDeleteTextures;
            if (function2 != null) {
                Serializable[] serializableArray = new Serializable[2];
                objectArray = serializableArray;
                serializableArray[0] = Integer.valueOf(1);
                int[] nArray3 = new int[1];
                nArray = nArray3;
                nArray3[0] = this.texture;
                objectArray[1] = nArray;
                function2.invoke(Void.class, objectArray);
            }
            this.fbo = 0;
            this.texture = 0;
        }
        Pointer d = this.display;
        Pointer pointer = this.glxCtx;
        if (pointer != null) {
            it = pointer;
            if (d != null) {
                GLX gLX = this.getGlx();
                Pointer pointer2 = Pointer.NULL;
                Intrinsics.checkNotNullExpressionValue((Object)pointer2, (String)"NULL");
                Pointer pointer3 = Pointer.NULL;
                Intrinsics.checkNotNullExpressionValue((Object)pointer3, (String)"NULL");
                gLX.glXMakeCurrent(d, pointer2, pointer3);
                this.getGlx().glXDestroyContext(d, it);
            }
        }
        Pointer w = this.window;
        if (w != null && d != null) {
            this.getX11().XDestroyWindow(d, w);
        }
        void v10 = nArray;
        if (v10 != null) {
            it = v10;
            this.getX11().XCloseDisplay((Pointer)objectArray);
        }
        this.glxCtx = null;
        this.window = null;
        this.display = null;
    }

    private static final X11 x11_delegate$lambda$0() {
        return (X11)Native.load((String)"X11", X11.class);
    }

    private static final GLX glx_delegate$lambda$0() {
        return (GLX)Native.load((String)"GL", GLX.class);
    }

    public static final /* synthetic */ GLX access$getGlx(GlxContext $this) {
        return $this.getGlx();
    }
}

