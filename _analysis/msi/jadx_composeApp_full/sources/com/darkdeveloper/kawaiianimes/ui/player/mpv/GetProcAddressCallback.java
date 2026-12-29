package com.darkdeveloper.kawaiianimes.ui.player.mpv;

import com.sun.jna.Callback;
import com.sun.jna.Pointer;
import kotlin.Metadata;

/* JADX INFO: compiled from: CglContext.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/mpv/GetProcAddressCallback.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/GetProcAddressCallback;", "Lcom/sun/jna/Callback;", "invoke", "Lcom/sun/jna/Pointer;", "ctx", "name", "", "KawaiiAnimesKMP:composeApp"})
public interface GetProcAddressCallback extends Callback {
    Pointer invoke(Pointer ctx, String name);
}
