/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sun.jna.Library
 *  kotlin.Metadata
 */
package com.darkdeveloper.kawaiianimes.data.time;

import com.darkdeveloper.kawaiianimes.data.time.Timespec;
import com.sun.jna.Library;
import kotlin.Metadata;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&\u00a8\u0006\u0007\u00c0\u0006\u0003"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/time/LinuxBootClock;", "Lcom/sun/jna/Library;", "clock_gettime", "", "clock", "time", "Lcom/darkdeveloper/kawaiianimes/data/time/Timespec;", "KawaiiAnimesKMP:composeApp"})
public interface LinuxBootClock
extends Library {
    public int clock_gettime(int var1, Timespec var2);
}

