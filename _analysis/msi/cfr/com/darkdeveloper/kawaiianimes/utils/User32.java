/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sun.jna.Library
 *  com.sun.jna.Native
 *  com.sun.jna.platform.win32.WinDef$HWND
 *  com.sun.jna.win32.StdCallLibrary
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.utils;

import com.sun.jna.Library;
import com.sun.jna.Native;
import com.sun.jna.platform.win32.WinDef;
import com.sun.jna.win32.StdCallLibrary;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\bb\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003H&J \u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003H&JB\u0010\t\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003H&\u00a8\u0006\u0012\u00c0\u0006\u0003"}, d2={"Lcom/darkdeveloper/kawaiianimes/utils/User32;", "Lcom/sun/jna/win32/StdCallLibrary;", "GetWindowLongA", "", "hwnd", "Lcom/sun/jna/platform/win32/WinDef$HWND;", "nIndex", "SetWindowLongA", "dwNewLong", "SetWindowPos", "", "hwndInsertAfter", "x", "y", "cx", "cy", "flags", "Companion", "KawaiiAnimesKMP:composeApp"})
interface User32
extends StdCallLibrary {
    public static final Companion Companion = com.darkdeveloper.kawaiianimes.utils.User32$Companion.$$INSTANCE;
    public static final int GWL_STYLE = -16;
    public static final int WS_CAPTION = 0xC00000;
    public static final int WS_THICKFRAME = 262144;
    public static final int SWP_NOSIZE = 1;
    public static final int SWP_NOMOVE = 2;
    public static final int SWP_NOZORDER = 4;
    public static final int SWP_FRAMECHANGED = 32;

    public int GetWindowLongA(WinDef.HWND var1, int var2);

    public int SetWindowLongA(WinDef.HWND var1, int var2, int var3);

    public boolean SetWindowPos(WinDef.HWND var1, WinDef.HWND var2, int var3, int var4, int var5, int var6, int var7);

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0010"}, d2={"Lcom/darkdeveloper/kawaiianimes/utils/User32$Companion;", "", "<init>", "()V", "GWL_STYLE", "", "WS_CAPTION", "WS_THICKFRAME", "SWP_NOSIZE", "SWP_NOMOVE", "SWP_NOZORDER", "SWP_FRAMECHANGED", "INSTANCE", "Lcom/darkdeveloper/kawaiianimes/utils/User32;", "getINSTANCE", "()Lcom/darkdeveloper/kawaiianimes/utils/User32;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE;
        private static final User32 INSTANCE;

        private Companion() {
        }

        public static User32 getINSTANCE() {
            return INSTANCE;
        }

        static {
            $$INSTANCE = new Companion();
            Library library = Native.load((String)"user32", User32.class);
            Intrinsics.checkNotNullExpressionValue((Object)library, (String)"load(...)");
            INSTANCE = (User32)library;
        }
    }
}

