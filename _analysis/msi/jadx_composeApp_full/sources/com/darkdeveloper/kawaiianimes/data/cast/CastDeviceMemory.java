package com.darkdeveloper.kawaiianimes.data.cast;

import com.darkdeveloper.kawaiianimes.domain.cast.CastDevice;
import kotlin.Metadata;

/* JADX INFO: compiled from: DesktopCastSupport.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/CastDeviceMemory.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/cast/CastDeviceMemory;", "", "read", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastDevice;", "write", "", "device", "KawaiiAnimesKMP:composeApp"})
public interface CastDeviceMemory {
    CastDevice read();

    void write(CastDevice device);
}
