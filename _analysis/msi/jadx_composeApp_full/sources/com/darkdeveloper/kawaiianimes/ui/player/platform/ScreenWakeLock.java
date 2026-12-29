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

/* JADX INFO: compiled from: ScreenWakeLock.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/ScreenWakeLock.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0016B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082T¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/ScreenWakeLock;", "", "<init>", "()V", "log", "Lco/touchlab/kermit/Logger;", "process", "Ljava/lang/Process;", "windowsDisplayRequest", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/ScreenWakeLock$WindowsDisplayRequest;", "isAcquired", "", "acquire", "", "release", "ES_SYSTEM_REQUIRED", "", "ES_DISPLAY_REQUIRED", "ES_CONTINUOUS", "START_TIMEOUT_SECONDS", "", "RELEASE_TIMEOUT_MILLIS", "WindowsDisplayRequest", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nScreenWakeLock.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScreenWakeLock.kt\ncom/darkdeveloper/kawaiianimes/ui/player/platform/ScreenWakeLock\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Logger.kt\nco/touchlab/kermit/Logger\n+ 4 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,181:1\n1#2:182\n71#3,2:183\n73#3:194\n133#3,2:195\n135#3:206\n71#3,2:207\n73#3:218\n133#3,2:219\n135#3:230\n31#4,9:185\n31#4,9:197\n31#4,9:209\n31#4,9:221\n*S KotlinDebug\n*F\n+ 1 ScreenWakeLock.kt\ncom/darkdeveloper/kawaiianimes/ui/player/platform/ScreenWakeLock\n*L\n74#1:183,2\n74#1:194\n76#1:195,2\n76#1:206\n98#1:207,2\n98#1:218\n100#1:219,2\n100#1:230\n74#1:185,9\n76#1:197,9\n98#1:209,9\n100#1:221,9\n*E\n"})
public final class ScreenWakeLock {
    public static final ScreenWakeLock INSTANCE = new ScreenWakeLock();
    private static final Logger log = Logger.Companion.withTag("ScreenWakeLock");
    private static Process process;
    private static WindowsDisplayRequest windowsDisplayRequest;
    private static boolean isAcquired;
    private static final int ES_SYSTEM_REQUIRED = 1;
    private static final int ES_DISPLAY_REQUIRED = 2;
    private static final int ES_CONTINUOUS = Integer.MIN_VALUE;
    private static final long START_TIMEOUT_SECONDS = 2;
    private static final long RELEASE_TIMEOUT_MILLIS = 1000;

    @JvmField
    private static int $stable;

    /* JADX INFO: compiled from: ScreenWakeLock.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/ScreenWakeLock$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DesktopOperatingSystem.values().length];
            try {
                iArr[DesktopOperatingSystem.MACOS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DesktopOperatingSystem.WINDOWS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DesktopOperatingSystem.LINUX.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DesktopOperatingSystem.UNKNOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ScreenWakeLock() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:16:0x0116 A[Catch: Exception -> 0x0124, TryCatch #1 {Exception -> 0x0124, blocks: (B:5:0x0007, B:6:0x0016, B:7:0x0034, B:14:0x00ed, B:16:0x0116, B:8:0x006d, B:9:0x0082, B:11:0x00de, B:12:0x00e5, B:13:0x00ec, B:10:0x00b9), top: B:30:0x0007, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    public final synchronized void acquire() throws NoWhenBranchMatchedException, InterruptedException {
        Process processStart;
        BaseLogger this_$iv$iv;
        if (isAcquired) {
            return;
        }
        try {
            DesktopPlatform desktopPlatform = DesktopPlatform.INSTANCE;
            switch (WhenMappings.$EnumSwitchMapping$0[DesktopPlatform.getOperatingSystem().ordinal()]) {
                case 1:
                    String appPid = String.valueOf(ProcessHandle.current().pid());
                    process = new ProcessBuilder("caffeinate", "-d", "-w", appPid).redirectErrorStream(true).start();
                    isAcquired = true;
                    BaseLogger baseLogger = log;
                    baseLogger.getTag();
                    this_$iv$iv = baseLogger;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                        DesktopPlatform desktopPlatform2 = DesktopPlatform.INSTANCE;
                        String str = "Wake lock acquired (" + DesktopPlatform.getOperatingSystem() + ")";
                        return;
                    }
                    return;
                case 2:
                    WindowsDisplayRequest windowsDisplayRequest2 = new WindowsDisplayRequest();
                    windowsDisplayRequest2.acquire();
                    windowsDisplayRequest = windowsDisplayRequest2;
                    isAcquired = true;
                    BaseLogger baseLogger2 = log;
                    baseLogger2.getTag();
                    this_$iv$iv = baseLogger2;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                        DesktopPlatform desktopPlatform3 = DesktopPlatform.INSTANCE;
                        String str2 = "Wake lock acquired (" + DesktopPlatform.getOperatingSystem() + ")";
                        return;
                    }
                    return;
                case 3:
                case 4:
                    try {
                        processStart = new ProcessBuilder("systemd-inhibit", "--what=idle", "--who=KawaiiAnimes", "--why=Video playback", "sleep", "infinity").redirectErrorStream(true).start();
                        break;
                    } catch (Exception unused) {
                        processStart = new ProcessBuilder("xdg-screensaver", "suspend", "0").redirectErrorStream(true).start();
                    }
                    process = processStart;
                    isAcquired = true;
                    BaseLogger baseLogger3 = log;
                    baseLogger3.getTag();
                    this_$iv$iv = baseLogger3;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                        DesktopPlatform desktopPlatform4 = DesktopPlatform.INSTANCE;
                        String str3 = "Wake lock acquired (" + DesktopPlatform.getOperatingSystem() + ")";
                        return;
                    }
                    return;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } catch (Exception e) {
            BaseLogger baseLogger4 = log;
            baseLogger4.getTag();
            BaseLogger this_$iv$iv2 = baseLogger4;
            if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                String str4 = "Failed to acquire wake lock: " + e.getMessage();
            }
            isAcquired = false;
            process = null;
            WindowsDisplayRequest windowsDisplayRequest3 = windowsDisplayRequest;
            if (windowsDisplayRequest3 != null) {
                windowsDisplayRequest3.release();
            }
            windowsDisplayRequest = null;
        }
    }

    public final synchronized void release() {
        if (isAcquired) {
            isAcquired = false;
            try {
                WindowsDisplayRequest windowsDisplayRequest2 = windowsDisplayRequest;
                if (windowsDisplayRequest2 != null) {
                    windowsDisplayRequest2.release();
                }
                windowsDisplayRequest = null;
                Process process2 = process;
                if (process2 != null) {
                    process2.destroyForcibly();
                }
                process = null;
                BaseLogger baseLogger = log;
                baseLogger.getTag();
                BaseLogger this_$iv$iv = baseLogger;
                if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                    DesktopPlatform desktopPlatform = DesktopPlatform.INSTANCE;
                    String str = "Wake lock released (" + DesktopPlatform.getOperatingSystem() + ")";
                }
            } catch (Exception e) {
                BaseLogger baseLogger2 = log;
                baseLogger2.getTag();
                BaseLogger this_$iv$iv2 = baseLogger2;
                if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                    String str2 = "Failed to release wake lock: " + e.getMessage();
                }
            }
        }
    }

    /* JADX INFO: compiled from: ScreenWakeLock.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/ScreenWakeLock$WindowsDisplayRequest.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u000eJ\b\u0010\u0010\u001a\u00020\u000eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/ScreenWakeLock$WindowsDisplayRequest;", "", "<init>", "()V", "started", "Ljava/util/concurrent/CountDownLatch;", "releaseRequested", "startupFailure", "", "active", "", "worker", "Ljava/lang/Thread;", "acquire", "", "release", "run", "KawaiiAnimesKMP:composeApp"})
    @SourceDebugExtension({"SMAP\nScreenWakeLock.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScreenWakeLock.kt\ncom/darkdeveloper/kawaiianimes/ui/player/platform/ScreenWakeLock$WindowsDisplayRequest\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,181:1\n1#2:182\n*E\n"})
    private static final class WindowsDisplayRequest {
        private final CountDownLatch started = new CountDownLatch(1);
        private final CountDownLatch releaseRequested = new CountDownLatch(1);
        private volatile Throwable startupFailure;
        private volatile boolean active;
        private final Thread worker;

        public WindowsDisplayRequest() {
            Thread $this$worker_u24lambda_u240 = new Thread(() -> {
                worker$run(r3);
            }, "Kawaii-Windows-DisplayRequest");
            $this$worker_u24lambda_u240.setDaemon(true);
            this.worker = $this$worker_u24lambda_u240;
        }

        public final void acquire() {
            this.worker.start();
            if (!this.started.await(ScreenWakeLock.START_TIMEOUT_SECONDS, TimeUnit.SECONDS)) {
                throw new IllegalStateException("Windows no respondió al solicitar el wake lock".toString());
            }
            Throwable failure = this.startupFailure;
            if (failure != null) {
                throw new IllegalStateException("Windows rechazó el wake lock", failure);
            }
            if (!this.active) {
                throw new IllegalStateException("Windows no pudo activar el wake lock".toString());
            }
        }

        public final void release() throws InterruptedException {
            this.releaseRequested.countDown();
            this.worker.join(ScreenWakeLock.RELEASE_TIMEOUT_MILLIS);
        }

        private final void run() {
            try {
                Kernel32 api = Kernel32.INSTANCE;
                try {
                    try {
                        if (!(api.SetThreadExecutionState(-2147483645) != 0)) {
                            throw new IllegalStateException(("SetThreadExecutionState falló (Win32 " + api.GetLastError() + ")").toString());
                        }
                        this.active = true;
                        this.started.countDown();
                        try {
                            if (this.active) {
                                this.releaseRequested.await();
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                        } finally {
                            api.SetThreadExecutionState(ScreenWakeLock.ES_CONTINUOUS);
                            this.active = false;
                        }
                    } catch (Throwable failure) {
                        this.startupFailure = failure;
                        this.started.countDown();
                    }
                } catch (Throwable th) {
                    this.started.countDown();
                    throw th;
                }
            } catch (Throwable failure2) {
                this.startupFailure = failure2;
                this.started.countDown();
            }
        }

        private static final void worker$run(WindowsDisplayRequest windowsDisplayRequest) {
            Intrinsics.checkNotNullParameter(windowsDisplayRequest, "<this>");
            try {
                Kernel32 kernel32 = Kernel32.INSTANCE;
                try {
                    try {
                        if (!(kernel32.SetThreadExecutionState(-2147483645) != 0)) {
                            throw new IllegalStateException(("SetThreadExecutionState falló (Win32 " + kernel32.GetLastError() + ")").toString());
                        }
                        windowsDisplayRequest.active = true;
                        windowsDisplayRequest.started.countDown();
                        if (!windowsDisplayRequest.active) {
                            return;
                        }
                        try {
                            windowsDisplayRequest.releaseRequested.await();
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                        } finally {
                            kernel32.SetThreadExecutionState(ScreenWakeLock.ES_CONTINUOUS);
                            windowsDisplayRequest.active = false;
                        }
                    } catch (Throwable th) {
                        windowsDisplayRequest.startupFailure = th;
                        windowsDisplayRequest.started.countDown();
                    }
                } catch (Throwable th2) {
                    windowsDisplayRequest.started.countDown();
                    throw th2;
                }
            } catch (Throwable th3) {
                windowsDisplayRequest.startupFailure = th3;
                windowsDisplayRequest.started.countDown();
            }
        }
    }
}
