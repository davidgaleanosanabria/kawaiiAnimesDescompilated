/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sun.jna.Callback
 *  com.sun.jna.Pointer
 *  kotlin.Metadata
 */
package com.darkdeveloper.kawaiianimes.ui.player.mpv;

import com.sun.jna.Callback;
import com.sun.jna.Pointer;
import kotlin.Metadata;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&\u00a8\u0006\u0007\u00c0\u0006\u0003"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/GetProcAddressCallback;", "Lcom/sun/jna/Callback;", "invoke", "Lcom/sun/jna/Pointer;", "ctx", "name", "", "KawaiiAnimesKMP:composeApp"})
public interface GetProcAddressCallback
extends Callback {
    public Pointer invoke(Pointer var1, String var2);
}

