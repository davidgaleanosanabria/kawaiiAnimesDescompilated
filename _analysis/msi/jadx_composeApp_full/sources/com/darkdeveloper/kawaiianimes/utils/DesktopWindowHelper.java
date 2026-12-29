package com.darkdeveloper.kawaiianimes.utils;

import androidx.compose.runtime.internal.StabilityInferred;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.sun.jna.Memory;
import com.sun.jna.Native;
import com.sun.jna.NativeLong;
import com.sun.jna.Pointer;
import com.sun.jna.platform.unix.X11;
import com.sun.jna.platform.win32.WinDef;
import com.sun.jna.platform.win32.WinNT;
import java.awt.Frame;
import java.awt.GraphicsConfiguration;
import java.awt.Rectangle;
import java.awt.Window;
import java.io.Closeable;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: DesktopWindowHelper.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/utils/DesktopWindowHelper.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0016\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0007J\u0018\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0007H\u0002J\u0016\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/utils/DesktopWindowHelper;", "", "<init>", "()V", "log", "Lco/touchlab/kermit/Logger;", "isFullscreenMode", "", "savedStyle", "", "savedBounds", "Ljava/awt/Rectangle;", "savedMaximizedState", "applyDarkTitleBar", "", "window", "Ljava/awt/Window;", "applyLinuxDarkTitleBar", "toggleBorderlessFullscreen", "enterFullscreen", "toggleLinuxFullscreen", "updateFullscreenActivation", "isActive", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nDesktopWindowHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopWindowHelper.kt\ncom/darkdeveloper/kawaiianimes/utils/DesktopWindowHelper\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,312:1\n71#2,2:313\n73#2:324\n133#2,2:325\n135#2:336\n133#2,2:337\n135#2:348\n133#2,2:349\n135#2:360\n71#2,2:361\n73#2:372\n133#2,2:373\n135#2:384\n71#2,2:385\n73#2:396\n71#2,2:397\n73#2:408\n164#2,2:409\n166#2:420\n133#2,2:421\n135#2:432\n71#2,2:433\n73#2:444\n133#2,2:445\n135#2:456\n164#2,2:457\n166#2:468\n31#3,9:315\n31#3,9:327\n31#3,9:339\n31#3,9:351\n31#3,9:363\n31#3,9:375\n31#3,9:387\n31#3,9:399\n31#3,9:411\n31#3,9:423\n31#3,9:435\n31#3,9:447\n31#3,9:459\n*S KotlinDebug\n*F\n+ 1 DesktopWindowHelper.kt\ncom/darkdeveloper/kawaiianimes/utils/DesktopWindowHelper\n*L\n60#1:313,2\n60#1:324\n62#1:325,2\n62#1:336\n66#1:337,2\n66#1:348\n73#1:349,2\n73#1:360\n94#1:361,2\n94#1:372\n96#1:373,2\n96#1:384\n153#1:385,2\n153#1:396\n185#1:397,2\n185#1:408\n188#1:409,2\n188#1:420\n196#1:421,2\n196#1:432\n238#1:433,2\n238#1:444\n240#1:445,2\n240#1:456\n243#1:457,2\n243#1:468\n60#1:315,9\n62#1:327,9\n66#1:339,9\n73#1:351,9\n94#1:363,9\n96#1:375,9\n153#1:387,9\n185#1:399,9\n188#1:411,9\n196#1:423,9\n238#1:435,9\n240#1:447,9\n243#1:459,9\n*E\n"})
public final class DesktopWindowHelper {
    public static final DesktopWindowHelper INSTANCE = new DesktopWindowHelper();
    private static final Logger log = Logger.Companion.withTag("DesktopWindowHelper");
    private static boolean isFullscreenMode;
    private static int savedStyle;
    private static Rectangle savedBounds;
    private static int savedMaximizedState;

    private DesktopWindowHelper() {
    }

    public final void applyDarkTitleBar(Window window) {
        Intrinsics.checkNotNullParameter(window, "window");
        if (window.isDisplayable()) {
            DesktopPlatform desktopPlatform = DesktopPlatform.INSTANCE;
            if (!DesktopPlatform.isLinux()) {
                DesktopPlatform desktopPlatform2 = DesktopPlatform.INSTANCE;
                if (DesktopPlatform.isWindows()) {
                    try {
                        WinDef.HWND hwnd = new WinDef.HWND(Native.getWindowPointer(window));
                        DwmApi.Companion companion = DwmApi.INSTANCE;
                        WinNT.HRESULT result = DwmApi.Companion.getINSTANCE().DwmSetWindowAttribute(hwnd, 20, new int[]{1}, 4);
                        if (result.longValue() == 0) {
                            BaseLogger baseLogger = log;
                            baseLogger.getTag();
                            BaseLogger this_$iv$iv = baseLogger;
                            this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug);
                            return;
                        }
                        BaseLogger baseLogger2 = log;
                        baseLogger2.getTag();
                        BaseLogger this_$iv$iv2 = baseLogger2;
                        if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                            String str = "DwmSetWindowAttribute returned: " + result.longValue();
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        BaseLogger baseLogger3 = log;
                        baseLogger3.getTag();
                        BaseLogger this_$iv$iv3 = baseLogger3;
                        this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Warn);
                        return;
                    }
                }
                return;
            }
            X11 x11 = X11.INSTANCE;
            X11.Display displayXOpenDisplay = x11.XOpenDisplay((String) null);
            if (displayXOpenDisplay == null) {
                BaseLogger baseLogger4 = log;
                baseLogger4.getTag();
                baseLogger4.getConfig().getMinSeverity().compareTo(Severity.Warn);
                return;
            }
            try {
                try {
                    X11.Atom atomXInternAtom = x11.XInternAtom(displayXOpenDisplay, "_GTK_THEME_VARIANT", false);
                    X11.Atom atomXInternAtom2 = x11.XInternAtom(displayXOpenDisplay, "UTF8_STRING", false);
                    byte[] bytes = "dark".getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    Pointer pointer = (Closeable) new Memory(bytes.length);
                    try {
                        Pointer pointer2 = (Memory) pointer;
                        pointer2.write(0L, bytes, 0, bytes.length);
                        x11.XChangeProperty(displayXOpenDisplay, new X11.Window(Native.getWindowID(window)), atomXInternAtom, atomXInternAtom2, 8, 0, pointer2, bytes.length);
                        CloseableKt.closeFinally(pointer, (Throwable) null);
                        x11.XFlush(displayXOpenDisplay);
                        BaseLogger baseLogger5 = log;
                        baseLogger5.getTag();
                        baseLogger5.getConfig().getMinSeverity().compareTo(Severity.Debug);
                        x11.XCloseDisplay(displayXOpenDisplay);
                    } catch (Throwable th) {
                        CloseableKt.closeFinally(pointer, (Throwable) null);
                        throw th;
                    }
                } catch (Exception e2) {
                    BaseLogger baseLogger6 = log;
                    Exception exc = e2;
                    baseLogger6.getTag();
                    baseLogger6.getConfig().getMinSeverity().compareTo(Severity.Warn);
                    x11.XCloseDisplay(displayXOpenDisplay);
                }
            } catch (Throwable th2) {
                x11.XCloseDisplay(displayXOpenDisplay);
                throw th2;
            }
        }
    }

    public final void toggleBorderlessFullscreen(Window window, boolean enterFullscreen) {
        Intrinsics.checkNotNullParameter(window, "window");
        DesktopPlatform desktopPlatform = DesktopPlatform.INSTANCE;
        if (!DesktopPlatform.isLinux()) {
            DesktopPlatform desktopPlatform2 = DesktopPlatform.INSTANCE;
            if (DesktopPlatform.isWindows() && window.isDisplayable()) {
                try {
                    WinDef.HWND hwnd = new WinDef.HWND(Native.getWindowPointer(window));
                    if (enterFullscreen) {
                        if (isFullscreenMode) {
                            return;
                        }
                        isFullscreenMode = true;
                        User32.Companion companion = User32.INSTANCE;
                        savedStyle = User32.Companion.getINSTANCE().GetWindowLongA(hwnd, -16);
                        savedBounds = window.getBounds();
                        if (window instanceof Frame) {
                            savedMaximizedState = ((Frame) window).getExtendedState();
                        }
                        int newStyle = savedStyle & (-12582913) & (-262145);
                        User32.Companion companion2 = User32.INSTANCE;
                        User32.Companion.getINSTANCE().SetWindowLongA(hwnd, -16, newStyle);
                        GraphicsConfiguration gc = window.getGraphicsConfiguration();
                        window.setBounds(gc.getBounds());
                        User32.Companion companion3 = User32.INSTANCE;
                        User32.Companion.getINSTANCE().SetWindowPos(hwnd, null, 0, 0, 0, 0, 39);
                        BaseLogger baseLogger = log;
                        baseLogger.getTag();
                        BaseLogger this_$iv$iv = baseLogger;
                        this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug);
                        return;
                    }
                    if (isFullscreenMode) {
                        isFullscreenMode = false;
                        if (savedStyle != 0) {
                            User32.Companion companion4 = User32.INSTANCE;
                            User32.Companion.getINSTANCE().SetWindowLongA(hwnd, -16, savedStyle);
                        }
                        if (!(window instanceof Frame) || savedMaximizedState == 0) {
                            Rectangle bounds = savedBounds;
                            if (bounds != null) {
                                window.setBounds(bounds);
                            }
                        } else {
                            ((Frame) window).setExtendedState(0);
                            ((Frame) window).setExtendedState(savedMaximizedState);
                        }
                        User32.Companion companion5 = User32.INSTANCE;
                        User32.Companion.getINSTANCE().SetWindowPos(hwnd, null, 0, 0, 0, 0, 39);
                        applyDarkTitleBar(window);
                        BaseLogger baseLogger2 = log;
                        baseLogger2.getTag();
                        BaseLogger this_$iv$iv2 = baseLogger2;
                        this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Debug);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    BaseLogger baseLogger3 = log;
                    baseLogger3.getTag();
                    BaseLogger this_$iv$iv3 = baseLogger3;
                    this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Error);
                    return;
                }
            }
            return;
        }
        if (window.isDisplayable()) {
            X11 x11 = X11.INSTANCE;
            X11.Display displayXOpenDisplay = x11.XOpenDisplay((String) null);
            if (displayXOpenDisplay == null) {
                BaseLogger baseLogger4 = log;
                baseLogger4.getTag();
                baseLogger4.getConfig().getMinSeverity().compareTo(Severity.Warn);
                return;
            }
            try {
                try {
                    X11.Window window2 = new X11.Window(Native.getWindowID(window));
                    X11.Window windowXDefaultRootWindow = x11.XDefaultRootWindow(displayXOpenDisplay);
                    X11.Atom atomXInternAtom = x11.XInternAtom(displayXOpenDisplay, "_NET_WM_STATE", false);
                    NativeLong nativeLongXInternAtom = x11.XInternAtom(displayXOpenDisplay, "_NET_WM_STATE_FULLSCREEN", false);
                    X11.XClientMessageEvent xClientMessageEvent = new X11.XClientMessageEvent();
                    xClientMessageEvent.type = 33;
                    xClientMessageEvent.serial = new NativeLong(0L);
                    xClientMessageEvent.send_event = 1;
                    xClientMessageEvent.display = displayXOpenDisplay;
                    xClientMessageEvent.window = window2;
                    xClientMessageEvent.message_type = atomXInternAtom;
                    xClientMessageEvent.format = 32;
                    xClientMessageEvent.data.setType(NativeLong[].class);
                    xClientMessageEvent.data.l[0] = new NativeLong(enterFullscreen ? 1L : 0L);
                    xClientMessageEvent.data.l[1] = nativeLongXInternAtom;
                    xClientMessageEvent.data.l[2] = new NativeLong(0L);
                    xClientMessageEvent.data.l[3] = new NativeLong(1L);
                    xClientMessageEvent.data.l[4] = new NativeLong(0L);
                    xClientMessageEvent.data.write();
                    xClientMessageEvent.write();
                    X11.XEvent xEvent = new X11.XEvent();
                    xEvent.setType(X11.XClientMessageEvent.class);
                    xEvent.xclient = xClientMessageEvent;
                    xEvent.write();
                    boolean z = x11.XSendEvent(displayXOpenDisplay, windowXDefaultRootWindow, 0, new NativeLong(1572864L), xEvent) != 0;
                    x11.XFlush(displayXOpenDisplay);
                    if (z) {
                        isFullscreenMode = enterFullscreen;
                        window.requestFocus();
                        BaseLogger baseLogger5 = log;
                        baseLogger5.getTag();
                        if (baseLogger5.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                            String str = "Linux fullscreen " + (enterFullscreen ? "ON" : "OFF") + " via EWMH";
                        }
                    } else {
                        BaseLogger baseLogger6 = log;
                        baseLogger6.getTag();
                        baseLogger6.getConfig().getMinSeverity().compareTo(Severity.Warn);
                    }
                } finally {
                    x11.XCloseDisplay(displayXOpenDisplay);
                }
            } catch (Exception e2) {
                BaseLogger baseLogger7 = log;
                Exception exc = e2;
                baseLogger7.getTag();
                baseLogger7.getConfig().getMinSeverity().compareTo(Severity.Error);
            }
        }
    }
}
