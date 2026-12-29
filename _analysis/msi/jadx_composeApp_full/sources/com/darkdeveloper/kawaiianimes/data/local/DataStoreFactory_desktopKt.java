package com.darkdeveloper.kawaiianimes.data.local;

import com.darkdeveloper.kawaiianimes.data.download.DesktopAppDirs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DataStoreFactory.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/local/DataStoreFactory_desktopKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0006\u0010\u0000\u001a\u00020\u0001¨\u0006\u0002"}, d2 = {"dataStorePath", "", "KawaiiAnimesKMP:composeApp"})
public final class DataStoreFactory_desktopKt {
    public static final String dataStorePath() {
        DesktopAppDirs desktopAppDirs = DesktopAppDirs.INSTANCE;
        String absolutePath = DesktopAppDirs.getAppDir().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }
}
