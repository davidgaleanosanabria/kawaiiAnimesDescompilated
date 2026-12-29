package com.darkdeveloper.kawaiianimes.utils;

import com.sun.jna.Native;
import com.sun.jna.platform.win32.WinDef;
import com.sun.jna.platform.win32.WinNT;
import com.sun.jna.win32.StdCallLibrary;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DesktopWindowHelper.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/utils/DwmApi.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\bb\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bJ(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007H&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/utils/DwmApi;", "Lcom/sun/jna/win32/StdCallLibrary;", "DwmSetWindowAttribute", "Lcom/sun/jna/platform/win32/WinNT$HRESULT;", "hwnd", "Lcom/sun/jna/platform/win32/WinDef$HWND;", "dwAttribute", "", "pvAttribute", "", "cbAttribute", "Companion", "KawaiiAnimesKMP:composeApp"})
interface DwmApi extends StdCallLibrary {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final int DWMWA_USE_IMMERSIVE_DARK_MODE = 20;

    WinNT.HRESULT DwmSetWindowAttribute(WinDef.HWND hwnd, int dwAttribute, int[] pvAttribute, int cbAttribute);

    /* JADX INFO: compiled from: DesktopWindowHelper.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/utils/DwmApi$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/utils/DwmApi$Companion;", "", "<init>", "()V", "DWMWA_USE_IMMERSIVE_DARK_MODE", "", "INSTANCE", "Lcom/darkdeveloper/kawaiianimes/utils/DwmApi;", "getINSTANCE", "()Lcom/darkdeveloper/kawaiianimes/utils/DwmApi;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final DwmApi INSTANCE;

        private Companion() {
        }

        public static DwmApi getINSTANCE() {
            return INSTANCE;
        }

        static {
            DwmApi dwmApiLoad = Native.load("dwmapi", DwmApi.class);
            Intrinsics.checkNotNullExpressionValue(dwmApiLoad, "load(...)");
            INSTANCE = dwmApiLoad;
        }
    }
}
