package com.darkdeveloper.kawaiianimes.data.time;

import com.sun.jna.Library;
import kotlin.Metadata;

/* JADX INFO: compiled from: ElapsedTime.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/time/MacContinuousClock.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/time/MacContinuousClock;", "Lcom/sun/jna/Library;", "mach_continuous_time", "", "mach_timebase_info", "", "info", "Lcom/darkdeveloper/kawaiianimes/data/time/Timebase;", "KawaiiAnimesKMP:composeApp"})
public interface MacContinuousClock extends Library {
    long mach_continuous_time();

    int mach_timebase_info(Timebase info);
}
