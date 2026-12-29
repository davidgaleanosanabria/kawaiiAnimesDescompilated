/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  co.touchlab.kermit.BaseLogger
 *  co.touchlab.kermit.Logger
 *  co.touchlab.kermit.Severity
 *  com.sun.jna.Memory
 *  com.sun.jna.Native
 *  com.sun.jna.NativeLong
 *  com.sun.jna.Pointer
 *  com.sun.jna.platform.unix.X11
 *  com.sun.jna.platform.unix.X11$Atom
 *  com.sun.jna.platform.unix.X11$Display
 *  com.sun.jna.platform.unix.X11$Window
 *  com.sun.jna.platform.unix.X11$XClientMessageEvent
 *  com.sun.jna.platform.unix.X11$XEvent
 *  com.sun.jna.platform.win32.WinDef$HWND
 *  com.sun.jna.platform.win32.WinNT$HRESULT
 *  kotlin.Metadata
 *  kotlin.io.CloseableKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.Charsets
 */
package com.darkdeveloper.kawaiianimes.utils;

import androidx.compose.runtime.internal.StabilityInferred;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.utils.DesktopPlatform;
import com.darkdeveloper.kawaiianimes.utils.DwmApi;
import com.darkdeveloper.kawaiianimes.utils.User32;
import com.sun.jna.Memory;
import com.sun.jna.Native;
import com.sun.jna.NativeLong;
import com.sun.jna.Pointer;
import com.sun.jna.platform.unix.X11;
import com.sun.jna.platform.win32.WinDef;
import com.sun.jna.platform.win32.WinNT;
import java.awt.Component;
import java.awt.Frame;
import java.awt.GraphicsConfiguration;
import java.awt.Rectangle;
import java.awt.Window;
import java.io.Closeable;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0016\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0007J\u0018\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0007H\u0002J\u0016\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/utils/DesktopWindowHelper;", "", "<init>", "()V", "log", "Lco/touchlab/kermit/Logger;", "isFullscreenMode", "", "savedStyle", "", "savedBounds", "Ljava/awt/Rectangle;", "savedMaximizedState", "applyDarkTitleBar", "", "window", "Ljava/awt/Window;", "applyLinuxDarkTitleBar", "toggleBorderlessFullscreen", "enterFullscreen", "toggleLinuxFullscreen", "updateFullscreenActivation", "isActive", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nDesktopWindowHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopWindowHelper.kt\ncom/darkdeveloper/kawaiianimes/utils/DesktopWindowHelper\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,312:1\n71#2,2:313\n73#2:324\n133#2,2:325\n135#2:336\n133#2,2:337\n135#2:348\n133#2,2:349\n135#2:360\n71#2,2:361\n73#2:372\n133#2,2:373\n135#2:384\n71#2,2:385\n73#2:396\n71#2,2:397\n73#2:408\n164#2,2:409\n166#2:420\n133#2,2:421\n135#2:432\n71#2,2:433\n73#2:444\n133#2,2:445\n135#2:456\n164#2,2:457\n166#2:468\n31#3,9:315\n31#3,9:327\n31#3,9:339\n31#3,9:351\n31#3,9:363\n31#3,9:375\n31#3,9:387\n31#3,9:399\n31#3,9:411\n31#3,9:423\n31#3,9:435\n31#3,9:447\n31#3,9:459\n*S KotlinDebug\n*F\n+ 1 DesktopWindowHelper.kt\ncom/darkdeveloper/kawaiianimes/utils/DesktopWindowHelper\n*L\n60#1:313,2\n60#1:324\n62#1:325,2\n62#1:336\n66#1:337,2\n66#1:348\n73#1:349,2\n73#1:360\n94#1:361,2\n94#1:372\n96#1:373,2\n96#1:384\n153#1:385,2\n153#1:396\n185#1:397,2\n185#1:408\n188#1:409,2\n188#1:420\n196#1:421,2\n196#1:432\n238#1:433,2\n238#1:444\n240#1:445,2\n240#1:456\n243#1:457,2\n243#1:468\n60#1:315,9\n62#1:327,9\n66#1:339,9\n73#1:351,9\n94#1:363,9\n96#1:375,9\n153#1:387,9\n185#1:399,9\n188#1:411,9\n196#1:423,9\n238#1:435,9\n240#1:447,9\n243#1:459,9\n*E\n"})
public final class DesktopWindowHelper {
    public static final DesktopWindowHelper INSTANCE = new DesktopWindowHelper();
    private static final Logger log = Logger.Companion.withTag("DesktopWindowHelper");
    private static boolean isFullscreenMode;
    private static int savedStyle;
    private static Rectangle savedBounds;
    private static int savedMaximizedState;

    private DesktopWindowHelper() {
    }

    /*
     * WARNING - void declaration
     */
    public final void applyDarkTitleBar(Window window) {
        block16: {
            Intrinsics.checkNotNullParameter((Object)window, (String)"window");
            if (!((Component)window).isDisplayable()) {
                return;
            }
            if (!DesktopPlatform.INSTANCE.isLinux()) break block16;
            Serializable serializable = window;
            window = this;
            X11 x11 = X11.INSTANCE;
            X11.Display display = x11.XOpenDisplay(null);
            if (display == null) {
                DesktopWindowHelper cfr_ignored_0 = (DesktopWindowHelper)window;
                Logger logger = log;
                logger.getTag();
                BaseLogger baseLogger = (BaseLogger)logger;
                window = Severity.Warn;
                baseLogger.getConfig().getMinSeverity().compareTo((Enum)window);
                return;
            }
            window = display;
            try {
                X11.Atom atom = x11.XInternAtom((X11.Display)window, "_GTK_THEME_VARIANT", false);
                X11.Atom atom2 = x11.XInternAtom((X11.Display)window, "UTF8_STRING", false);
                byte[] byArray = "dark".getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"getBytes(...)");
                byte[] byArray2 = byArray;
                Closeable closeable = (Closeable)new Memory((long)byArray2.length);
                Throwable throwable = null;
                try {
                    Memory memory = (Memory)closeable;
                    memory.write(0L, byArray2, 0, byArray2.length);
                    x11.XChangeProperty((X11.Display)window, new X11.Window(Native.getWindowID((Window)serializable)), atom, atom2, 8, 0, (Pointer)memory, byArray2.length);
                }
                catch (Throwable throwable2) {
                    try {
                        serializable = throwable2;
                        throwable = throwable2;
                        throw serializable;
                    }
                    catch (Throwable throwable3) {
                        CloseableKt.closeFinally((Closeable)closeable, (Throwable)throwable);
                        throw throwable3;
                    }
                }
                CloseableKt.closeFinally((Closeable)closeable, null);
                x11.XFlush((X11.Display)window);
                closeable = log;
                closeable.getTag();
                serializable = (BaseLogger)closeable;
                atom = Severity.Debug;
                serializable.getConfig().getMinSeverity().compareTo((Enum)atom);
                return;
            }
            catch (Exception exception) {
                Logger logger = log;
                logger.getTag();
                BaseLogger baseLogger = (BaseLogger)logger;
                serializable = Severity.Warn;
                baseLogger.getConfig().getMinSeverity().compareTo((Enum)((Object)serializable));
                return;
            }
            finally {
                x11.XCloseDisplay((X11.Display)window);
            }
        }
        if (!DesktopPlatform.INSTANCE.isWindows()) {
            return;
        }
        try {
            Severity severity$iv$iv;
            Logger $this$iv;
            Object hwnd = new WinDef.HWND(Native.getWindowPointer((Window)window));
            WinDef.HWND hWND = hwnd;
            int[] nArray = new int[1];
            hwnd = nArray;
            nArray[0] = 1;
            WinNT.HRESULT result2 = DwmApi.Companion.getINSTANCE().DwmSetWindowAttribute(hWND, 20, (int[])hwnd, 4);
            if (result2.longValue() == 0L) {
                void this_$iv$iv;
                $this$iv = log;
                $this$iv.getTag();
                BaseLogger baseLogger = (BaseLogger)$this$iv;
                severity$iv$iv = Severity.Debug;
                this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                return;
            }
            $this$iv = log;
            $this$iv.getTag();
            BaseLogger this_$iv$iv = (BaseLogger)$this$iv;
            severity$iv$iv = Severity.Warn;
            if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                String cfr_ignored_2 = "DwmSetWindowAttribute returned: " + result2.longValue();
            }
            return;
        }
        catch (Exception e2) {
            void var3_11;
            void var1_3;
            void var2_7;
            void $this$iv;
            Logger result2 = log;
            $this$iv.getTag();
            BaseLogger e2 = (BaseLogger)var2_7;
            Severity severity$iv$iv = Severity.Warn;
            var1_3.getConfig().getMinSeverity().compareTo((Enum)var3_11);
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    public final void toggleBorderlessFullscreen(Window window, boolean enterFullscreen2) {
        BaseLogger this_$iv$iv;
        Intrinsics.checkNotNullParameter((Object)window, (String)"window");
        if (DesktopPlatform.INSTANCE.isLinux()) {
            boolean bl = enterFullscreen2;
            Window enterFullscreen2 = window;
            window = this;
            if (enterFullscreen2.isDisplayable()) {
                X11 x11 = X11.INSTANCE;
                X11.Display display = x11.XOpenDisplay(null);
                if (display == null) {
                    DesktopWindowHelper cfr_ignored_0 = (DesktopWindowHelper)window;
                    Logger logger = log;
                    logger.getTag();
                    enterFullscreen2 = (BaseLogger)logger;
                    window = Severity.Warn;
                    enterFullscreen2.getConfig().getMinSeverity().compareTo((Enum)window);
                    return;
                }
                window = display;
                try {
                    X11.XClientMessageEvent xClientMessageEvent;
                    X11.Window window2 = new X11.Window(Native.getWindowID((Window)enterFullscreen2));
                    X11.Window window3 = x11.XDefaultRootWindow((X11.Display)window);
                    X11.Atom atom = x11.XInternAtom((X11.Display)window, "_NET_WM_STATE", false);
                    X11.Atom atom2 = x11.XInternAtom((X11.Display)window, "_NET_WM_STATE_FULLSCREEN", false);
                    X11.XClientMessageEvent xClientMessageEvent2 = xClientMessageEvent = new X11.XClientMessageEvent();
                    xClientMessageEvent.type = 33;
                    xClientMessageEvent2.serial = new NativeLong(0L);
                    xClientMessageEvent2.send_event = 1;
                    xClientMessageEvent2.display = window;
                    xClientMessageEvent2.window = window2;
                    xClientMessageEvent2.message_type = atom;
                    xClientMessageEvent2.format = 32;
                    xClientMessageEvent2.data.setType(NativeLong[].class);
                    xClientMessageEvent2.data.l[0] = new NativeLong(bl ? 1L : 0L);
                    xClientMessageEvent2.data.l[1] = atom2;
                    xClientMessageEvent2.data.l[2] = new NativeLong(0L);
                    xClientMessageEvent2.data.l[3] = new NativeLong(1L);
                    xClientMessageEvent2.data.l[4] = new NativeLong(0L);
                    xClientMessageEvent2.data.write();
                    xClientMessageEvent2.write();
                    window2 = xClientMessageEvent;
                    xClientMessageEvent2 = new X11.XEvent();
                    atom = xClientMessageEvent2;
                    xClientMessageEvent2.setType(X11.XClientMessageEvent.class);
                    atom.xclient = window2;
                    atom.write();
                    xClientMessageEvent = xClientMessageEvent2;
                    boolean bl2 = x11.XSendEvent((X11.Display)window, window3, 0, new NativeLong(0x180000L), (X11.XEvent)xClientMessageEvent) != 0;
                    x11.XFlush((X11.Display)window);
                    if (bl2) {
                        isFullscreenMode = bl;
                        enterFullscreen2.requestFocus();
                        enterFullscreen2 = log;
                        enterFullscreen2.getTag();
                        enterFullscreen2 = (BaseLogger)enterFullscreen2;
                        window2 = Severity.Debug;
                        if (enterFullscreen2.getConfig().getMinSeverity().compareTo((Enum)window2) <= 0) {
                            String cfr_ignored_1 = "Linux fullscreen " + (bl ? "ON" : "OFF") + " via EWMH";
                        }
                    } else {
                        enterFullscreen2 = log;
                        enterFullscreen2.getTag();
                        enterFullscreen2 = (BaseLogger)enterFullscreen2;
                        window2 = Severity.Warn;
                        enterFullscreen2.getConfig().getMinSeverity().compareTo((Enum)window2);
                    }
                    return;
                }
                catch (Exception exception) {
                    Logger logger = log;
                    logger.getTag();
                    BaseLogger baseLogger = (BaseLogger)logger;
                    Severity severity = Severity.Error;
                    baseLogger.getConfig().getMinSeverity().compareTo((Enum)severity);
                    return;
                }
                finally {
                    x11.XCloseDisplay((X11.Display)window);
                }
            }
            return;
        }
        if (!DesktopPlatform.INSTANCE.isWindows()) {
            return;
        }
        if (!((Component)window).isDisplayable()) {
            return;
        }
        try {
            boolean enterFullscreen2;
            WinDef.HWND hwnd = new WinDef.HWND(Native.getWindowPointer((Window)window));
            if (enterFullscreen2) {
                if (isFullscreenMode) {
                    return;
                }
                isFullscreenMode = true;
                savedStyle = User32.Companion.getINSTANCE().GetWindowLongA(hwnd, -16);
                savedBounds = ((Component)window).getBounds();
                if (window instanceof Frame) {
                    savedMaximizedState = ((Frame)window).getExtendedState();
                }
                int newStyle = savedStyle & 0xFF3FFFFF & 0xFFFBFFFF;
                User32.Companion.getINSTANCE().SetWindowLongA(hwnd, -16, newStyle);
                GraphicsConfiguration gc = ((Component)window).getGraphicsConfiguration();
                ((Window)window).setBounds(gc.getBounds());
                User32.Companion.getINSTANCE().SetWindowPos(hwnd, null, 0, 0, 0, 0, 39);
                Logger $this$iv = log;
                $this$iv.getTag();
                $this$iv = (BaseLogger)$this$iv;
                Severity severity$iv$iv = Severity.Debug;
                this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                return;
            }
            if (!isFullscreenMode) {
                return;
            }
            isFullscreenMode = false;
            if (savedStyle != 0) {
                User32.Companion.getINSTANCE().SetWindowLongA(hwnd, -16, savedStyle);
            }
            if (this_$iv$iv instanceof Frame && savedMaximizedState != 0) {
                ((Frame)this_$iv$iv).setExtendedState(0);
                ((Frame)this_$iv$iv).setExtendedState(savedMaximizedState);
            } else {
                Rectangle bounds = savedBounds;
                if (bounds != null) {
                    this_$iv$iv.setBounds(bounds);
                }
            }
            User32.Companion.getINSTANCE().SetWindowPos(hwnd, null, 0, 0, 0, 0, 39);
            this.applyDarkTitleBar((Window)this_$iv$iv);
            Logger $this$iv = log;
            $this$iv.getTag();
            this_$iv$iv = (BaseLogger)$this$iv;
            Severity severity$iv$iv = Severity.Debug;
            this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
            return;
        }
        catch (Exception e) {
            void var2_7;
            void var1_1;
            void $this$iv;
            void var3_10;
            Logger severity$iv$iv = log;
            Throwable cfr_ignored_3 = (Throwable)var3_10;
            $this$iv.getTag();
            this_$iv$iv = (BaseLogger)$this$iv;
            severity$iv$iv = Severity.Error;
            var1_1.getConfig().getMinSeverity().compareTo((Enum)var2_7);
            return;
        }
    }

    public static void updateFullscreenActivation$4e295b4a(Window window) {
        Intrinsics.checkNotNullParameter((Object)window, (String)"window");
    }
}

