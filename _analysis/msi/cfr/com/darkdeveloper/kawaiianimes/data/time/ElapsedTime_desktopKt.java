/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sun.jna.Native
 *  com.sun.jna.Platform
 *  com.sun.jna.platform.win32.Kernel32
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.Metadata
 *  kotlin.jvm.functions.Function0
 */
package com.darkdeveloper.kawaiianimes.data.time;

import com.darkdeveloper.kawaiianimes.data.time.LinuxBootClock;
import com.darkdeveloper.kawaiianimes.data.time.MacContinuousClock;
import com.darkdeveloper.kawaiianimes.data.time.Timebase;
import com.darkdeveloper.kawaiianimes.data.time.Timespec;
import com.sun.jna.Native;
import com.sun.jna.Platform;
import com.sun.jna.platform.win32.Kernel32;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\u001a\u0006\u0010\u0007\u001a\u00020\u0002\"!\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00018BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0003\u0010\u0004\u00a8\u0006\b"}, d2={"nativeElapsed", "Lkotlin/Function0;", "", "getNativeElapsed", "()Lkotlin/jvm/functions/Function0;", "nativeElapsed$delegate", "Lkotlin/Lazy;", "elapsedRealtimeMillis", "KawaiiAnimesKMP:composeApp"})
public final class ElapsedTime_desktopKt {
    private static final Lazy nativeElapsed$delegate = LazyKt.lazy(ElapsedTime_desktopKt::nativeElapsed_delegate$lambda$0);

    private static final Function0<Long> getNativeElapsed() {
        Lazy lazy = nativeElapsed$delegate;
        return (Function0)lazy.getValue();
    }

    public static final long elapsedRealtimeMillis() {
        Lazy lazy = nativeElapsed$delegate;
        return ((Number)((Function0)lazy.getValue()).invoke()).longValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final long nativeElapsed_delegate$lambda$0$0(MacContinuousClock $lib, double $ratio) {
        void var1_1;
        return (long)((double)$lib.mach_continuous_time() * var1_1);
    }

    private static final long nativeElapsed_delegate$lambda$0$1() {
        return Kernel32.INSTANCE.GetTickCount64();
    }

    /*
     * WARNING - void declaration
     */
    private static final long nativeElapsed_delegate$lambda$0$2(LinuxBootClock $lib) {
        void var1_1;
        LinuxBootClock linuxBootClock;
        Timespec time = new Timespec();
        if (!(linuxBootClock.clock_gettime(7, time) == 0)) {
            throw new IllegalStateException("Check failed.");
        }
        return time.seconds.longValue() * 1000L + var1_1.nanos.longValue() / 1000000L;
    }

    /*
     * WARNING - void declaration
     */
    private static final Function0 nativeElapsed_delegate$lambda$0() {
        if (Platform.isMac()) {
            void var2_4;
            Function0 function0;
            void var1_2;
            Timebase info;
            MacContinuousClock lib = (MacContinuousClock)Native.load((String)"System", MacContinuousClock.class);
            if (!(lib.mach_timebase_info(info = new Timebase()) == 0 && info.denom != 0)) {
                throw new IllegalStateException("Check failed.");
            }
            double ratio = (double)info.numer / (double)var1_2.denom / 1000000.0;
            function0 = () -> ElapsedTime_desktopKt.nativeElapsed_delegate$lambda$0$0((MacContinuousClock)function0, (double)var2_4);
            return function0;
        }
        if (Platform.isWindows()) {
            return ElapsedTime_desktopKt::nativeElapsed_delegate$lambda$0$1;
        }
        if (Platform.isLinux()) {
            LinuxBootClock linuxBootClock = (LinuxBootClock)Native.load((String)Platform.C_LIBRARY_NAME, LinuxBootClock.class);
            Function0 function0 = () -> ElapsedTime_desktopKt.nativeElapsed_delegate$lambda$0$2(linuxBootClock);
            return function0;
        }
        throw new IllegalStateException("Unsupported desktop elapsed clock".toString());
    }
}

