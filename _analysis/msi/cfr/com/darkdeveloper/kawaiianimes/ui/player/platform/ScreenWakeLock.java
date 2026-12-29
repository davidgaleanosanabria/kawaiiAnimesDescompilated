/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  co.touchlab.kermit.BaseLogger
 *  co.touchlab.kermit.Logger
 *  co.touchlab.kermit.Severity
 *  com.sun.jna.platform.win32.Kernel32
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.player.platform;

import androidx.compose.runtime.internal.StabilityInferred;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.utils.DesktopOperatingSystem;
import com.darkdeveloper.kawaiianimes.utils.DesktopPlatform;
import com.sun.jna.platform.win32.Kernel32;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001:\u0001\u0016B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0010X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082T\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/ScreenWakeLock;", "", "<init>", "()V", "log", "Lco/touchlab/kermit/Logger;", "process", "Ljava/lang/Process;", "windowsDisplayRequest", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/ScreenWakeLock$WindowsDisplayRequest;", "isAcquired", "", "acquire", "", "release", "ES_SYSTEM_REQUIRED", "", "ES_DISPLAY_REQUIRED", "ES_CONTINUOUS", "START_TIMEOUT_SECONDS", "", "RELEASE_TIMEOUT_MILLIS", "WindowsDisplayRequest", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nScreenWakeLock.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScreenWakeLock.kt\ncom/darkdeveloper/kawaiianimes/ui/player/platform/ScreenWakeLock\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Logger.kt\nco/touchlab/kermit/Logger\n+ 4 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,181:1\n1#2:182\n71#3,2:183\n73#3:194\n133#3,2:195\n135#3:206\n71#3,2:207\n73#3:218\n133#3,2:219\n135#3:230\n31#4,9:185\n31#4,9:197\n31#4,9:209\n31#4,9:221\n*S KotlinDebug\n*F\n+ 1 ScreenWakeLock.kt\ncom/darkdeveloper/kawaiianimes/ui/player/platform/ScreenWakeLock\n*L\n74#1:183,2\n74#1:194\n76#1:195,2\n76#1:206\n98#1:207,2\n98#1:218\n100#1:219,2\n100#1:230\n74#1:185,9\n76#1:197,9\n98#1:209,9\n100#1:221,9\n*E\n"})
public final class ScreenWakeLock {
    public static final ScreenWakeLock INSTANCE = new ScreenWakeLock();
    private static final Logger log = Logger.Companion.withTag("ScreenWakeLock");
    private static Process process;
    private static WindowsDisplayRequest windowsDisplayRequest;
    private static boolean isAcquired;
    private static final int ES_SYSTEM_REQUIRED = 1;
    private static final int ES_DISPLAY_REQUIRED = 2;
    private static final int ES_CONTINUOUS = Integer.MIN_VALUE;
    private static final long START_TIMEOUT_SECONDS = 2L;
    private static final long RELEASE_TIMEOUT_MILLIS = 1000L;
    @JvmField
    private static int $stable;

    private ScreenWakeLock() {
    }

    /*
     * WARNING - void declaration
     */
    public final synchronized void acquire() {
        if (isAcquired) {
            return;
        }
        try {
            void this_$iv$iv;
            switch (WhenMappings.$EnumSwitchMapping$0[DesktopPlatform.INSTANCE.getOperatingSystem().ordinal()]) {
                case 1: {
                    Object appPid = String.valueOf(ProcessHandle.current().pid());
                    String[] stringArray = new String[4];
                    String[] stringArray2 = stringArray;
                    stringArray[0] = "caffeinate";
                    stringArray2[1] = "-d";
                    stringArray2[2] = "-w";
                    stringArray2[3] = appPid;
                    process = new ProcessBuilder(stringArray2).redirectErrorStream(true).start();
                    break;
                }
                case 2: {
                    Object appPid;
                    String[] stringArray2 = appPid = new WindowsDisplayRequest();
                    appPid.acquire();
                    windowsDisplayRequest = appPid;
                    break;
                }
                case 3: 
                case 4: {
                    Object appPid;
                    try {
                        String[] stringArray = new String[6];
                        appPid = stringArray;
                        stringArray[0] = "systemd-inhibit";
                        appPid[1] = "--what=idle";
                        appPid[2] = "--who=KawaiiAnimes";
                        appPid[3] = "--why=Video playback";
                        appPid[4] = "sleep";
                        appPid[5] = "infinity";
                        appPid = new ProcessBuilder((String)appPid).redirectErrorStream(true).start();
                    }
                    catch (Exception exception) {
                        String[] stringArray = new String[3];
                        appPid = stringArray;
                        stringArray[0] = "xdg-screensaver";
                        appPid[1] = "suspend";
                        appPid[2] = "0";
                        appPid = new ProcessBuilder((String)appPid).redirectErrorStream(true).start();
                    }
                    process = appPid;
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
            isAcquired = true;
            Logger $this$iv = log;
            $this$iv.getTag();
            $this$iv = (BaseLogger)$this$iv;
            Severity severity$iv$iv = Severity.Debug;
            if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                String cfr_ignored_0 = "Wake lock acquired (" + DesktopPlatform.INSTANCE.getOperatingSystem() + ")";
            }
            return;
        }
        catch (Exception e) {
            void var3_5;
            void var2_4;
            Logger $this$iv = log;
            $this$iv.getTag();
            $this$iv = (BaseLogger)$this$iv;
            Severity severity$iv$iv = Severity.Warn;
            if (var2_4.getConfig().getMinSeverity().compareTo((Enum)var3_5) <= 0) {
                void var1_2;
                String cfr_ignored_1 = "Failed to acquire wake lock: " + var1_2.getMessage();
            }
            isAcquired = false;
            process = null;
            WindowsDisplayRequest windowsDisplayRequest = ScreenWakeLock.windowsDisplayRequest;
            if (windowsDisplayRequest != null) {
                windowsDisplayRequest.release();
            }
            ScreenWakeLock.windowsDisplayRequest = null;
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    public final synchronized void release() {
        if (!isAcquired) {
            return;
        }
        isAcquired = false;
        try {
            void this_$iv$iv;
            WindowsDisplayRequest windowsDisplayRequest = ScreenWakeLock.windowsDisplayRequest;
            if (windowsDisplayRequest != null) {
                windowsDisplayRequest.release();
            }
            ScreenWakeLock.windowsDisplayRequest = null;
            Process process = ScreenWakeLock.process;
            if (process != null) {
                process.destroyForcibly();
            }
            ScreenWakeLock.process = null;
            Logger $this$iv = log;
            $this$iv.getTag();
            $this$iv = (BaseLogger)$this$iv;
            Severity severity$iv$iv = Severity.Debug;
            if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                String cfr_ignored_0 = "Wake lock released (" + DesktopPlatform.INSTANCE.getOperatingSystem() + ")";
            }
            return;
        }
        catch (Exception e) {
            void var3_5;
            void var2_4;
            Logger $this$iv = log;
            $this$iv.getTag();
            $this$iv = (BaseLogger)$this$iv;
            Severity severity$iv$iv = Severity.Warn;
            if (var2_4.getConfig().getMinSeverity().compareTo((Enum)var3_5) <= 0) {
                void var1_2;
                String cfr_ignored_1 = "Failed to release wake lock: " + var1_2.getMessage();
            }
            return;
        }
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[DesktopOperatingSystem.values().length];
            try {
                nArray[DesktopOperatingSystem.MACOS.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DesktopOperatingSystem.WINDOWS.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DesktopOperatingSystem.LINUX.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DesktopOperatingSystem.UNKNOWN.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u000eJ\b\u0010\u0010\u001a\u00020\u000eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/ScreenWakeLock$WindowsDisplayRequest;", "", "<init>", "()V", "started", "Ljava/util/concurrent/CountDownLatch;", "releaseRequested", "startupFailure", "", "active", "", "worker", "Ljava/lang/Thread;", "acquire", "", "release", "run", "KawaiiAnimesKMP:composeApp"})
    @SourceDebugExtension(value={"SMAP\nScreenWakeLock.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScreenWakeLock.kt\ncom/darkdeveloper/kawaiianimes/ui/player/platform/ScreenWakeLock$WindowsDisplayRequest\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,181:1\n1#2:182\n*E\n"})
    private static final class WindowsDisplayRequest {
        private final CountDownLatch started = new CountDownLatch(1);
        private final CountDownLatch releaseRequested = new CountDownLatch(1);
        private volatile Throwable startupFailure;
        private volatile boolean active;
        private final Thread worker;

        /*
         * WARNING - void declaration
         */
        public WindowsDisplayRequest() {
            void var2_2;
            Thread thread;
            Thread $this$worker_u24lambda_u240 = thread = new Thread(() -> WindowsDisplayRequest.worker$run(this), "Kawaii-Windows-DisplayRequest");
            WindowsDisplayRequest windowsDisplayRequest = this;
            var2_2.setDaemon(true);
            windowsDisplayRequest.worker = thread;
        }

        public final void acquire() {
            this.worker.start();
            if (!this.started.await(2L, TimeUnit.SECONDS)) {
                String string2 = "Windows no respondi\u00f3 al solicitar el wake lock";
                throw new IllegalStateException(string2.toString());
            }
            Object object = this.startupFailure;
            if (object != null) {
                throw new IllegalStateException("Windows rechaz\u00f3 el wake lock", (Throwable)object);
            }
            if (!this.active) {
                object = "Windows no pudo activar el wake lock";
                throw new IllegalStateException(object.toString());
            }
        }

        public final void release() {
            this.releaseRequested.countDown();
            this.worker.join(1000L);
        }

        /*
         * WARNING - void declaration
         */
        private final void run() {
            Kernel32 kernel32;
            try {
                kernel32 = Kernel32.INSTANCE;
            }
            catch (Throwable failure2) {
                this.startupFailure = failure2;
                this.started.countDown();
                return;
            }
            Kernel32 api = kernel32;
            try {
                int n = api.SetThreadExecutionState(-2147483645);
                if (!(n != 0)) {
                    String string2 = "SetThreadExecutionState fall\u00f3 (Win32 " + api.GetLastError() + ")";
                    throw new IllegalStateException(string2.toString());
                }
                this.active = true;
            }
            catch (Throwable failure3) {
                void var2_4;
                this.startupFailure = var2_4;
            }
            finally {
                this.started.countDown();
            }
            if (!this.active) {
                return;
            }
            try {
                this.releaseRequested.await();
            }
            catch (InterruptedException interruptedException) {
                try {
                    Thread.currentThread().interrupt();
                }
                catch (Throwable throwable) {
                    void var1_8;
                    var1_8.SetThreadExecutionState(Integer.MIN_VALUE);
                    this.active = false;
                    throw throwable;
                }
                api.SetThreadExecutionState(Integer.MIN_VALUE);
                this.active = false;
                return;
            }
            api.SetThreadExecutionState(Integer.MIN_VALUE);
            this.active = false;
            return;
        }

        private static final void worker$run(WindowsDisplayRequest windowsDisplayRequest) {
            WindowsDisplayRequest windowsDisplayRequest2;
            Kernel32 kernel32;
            Intrinsics.checkNotNullParameter((Object)windowsDisplayRequest, (String)"<this>");
            try {
                kernel32 = Kernel32.INSTANCE;
            }
            catch (Throwable throwable) {
                windowsDisplayRequest2.startupFailure = throwable;
                windowsDisplayRequest2.started.countDown();
                return;
            }
            Kernel32 kernel322 = kernel32;
            try {
                int n = kernel322.SetThreadExecutionState(-2147483645);
                if (!(n != 0)) {
                    String string2 = "SetThreadExecutionState fall\u00f3 (Win32 " + kernel322.GetLastError() + ")";
                    throw new IllegalStateException(string2.toString());
                }
                windowsDisplayRequest2.active = true;
            }
            catch (Throwable throwable) {
                windowsDisplayRequest2.startupFailure = throwable;
            }
            finally {
                windowsDisplayRequest2.started.countDown();
            }
            if (windowsDisplayRequest2.active) {
                try {
                    windowsDisplayRequest2.releaseRequested.await();
                    return;
                }
                catch (InterruptedException interruptedException) {
                    Thread.currentThread().interrupt();
                    return;
                }
                finally {
                    kernel322.SetThreadExecutionState(Integer.MIN_VALUE);
                    windowsDisplayRequest2.active = false;
                }
            }
        }
    }
}

