package com.darkdeveloper.kawaiianimes.data.time;

import com.sun.jna.Native;
import com.sun.jna.Platform;
import com.sun.jna.platform.win32.Kernel32;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: ElapsedTime.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/time/ElapsedTime_desktopKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\u001a\u0006\u0010\u0007\u001a\u00020\u0002\"!\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\b"}, d2 = {"nativeElapsed", "Lkotlin/Function0;", "", "getNativeElapsed", "()Lkotlin/jvm/functions/Function0;", "nativeElapsed$delegate", "Lkotlin/Lazy;", "elapsedRealtimeMillis", "KawaiiAnimesKMP:composeApp"})
public final class ElapsedTime_desktopKt {
    private static final Lazy nativeElapsed$delegate = LazyKt.lazy(ElapsedTime_desktopKt::nativeElapsed_delegate$lambda$0);

    private static final Function0<Long> getNativeElapsed() {
        return (Function0) nativeElapsed$delegate.getValue();
    }

    private static final Function0 nativeElapsed_delegate$lambda$0() {
        if (Platform.isMac()) {
            MacContinuousClock lib = (MacContinuousClock) Native.load("System", MacContinuousClock.class);
            Timebase info = new Timebase();
            if (!(lib.mach_timebase_info(info) == 0 && info.denom != 0)) {
                throw new IllegalStateException("Check failed.");
            }
            double ratio = (((double) info.numer) / ((double) info.denom)) / 1000000.0d;
            return () -> {
                return nativeElapsed_delegate$lambda$0$0(r0, r1);
            };
        }
        if (Platform.isWindows()) {
            return ElapsedTime_desktopKt::nativeElapsed_delegate$lambda$0$1;
        }
        if (Platform.isLinux()) {
            LinuxBootClock linuxBootClock = (LinuxBootClock) Native.load(Platform.C_LIBRARY_NAME, LinuxBootClock.class);
            return () -> {
                return nativeElapsed_delegate$lambda$0$2(r0);
            };
        }
        throw new IllegalStateException("Unsupported desktop elapsed clock".toString());
    }

    private static final long nativeElapsed_delegate$lambda$0$0(MacContinuousClock $lib, double $ratio) {
        return (long) ($lib.mach_continuous_time() * $ratio);
    }

    private static final long nativeElapsed_delegate$lambda$0$1() {
        return Kernel32.INSTANCE.GetTickCount64();
    }

    private static final long nativeElapsed_delegate$lambda$0$2(LinuxBootClock $lib) {
        Timespec time = new Timespec();
        if ($lib.clock_gettime(7, time) == 0) {
            return (time.seconds.longValue() * 1000) + (time.nanos.longValue() / 1000000);
        }
        throw new IllegalStateException("Check failed.");
    }

    public static final long elapsedRealtimeMillis() {
        return ((Number) ((Function0) nativeElapsed$delegate.getValue()).invoke()).longValue();
    }
}
