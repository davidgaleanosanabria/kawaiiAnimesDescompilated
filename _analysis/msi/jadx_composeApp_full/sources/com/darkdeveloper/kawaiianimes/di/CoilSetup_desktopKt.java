package com.darkdeveloper.kawaiianimes.di;

import coil3.PlatformContext;
import com.darkdeveloper.kawaiianimes.data.download.DesktopAppDirs;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.Path;

/* JADX INFO: compiled from: CoilSetup.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/di/CoilSetup_desktopKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u0004"}, d2 = {"kawaiiImageCacheDirectory", "Lokio/Path;", "context", "Lcoil3/PlatformContext;", "KawaiiAnimesKMP:composeApp"})
public final class CoilSetup_desktopKt {
    public static final Path kawaiiImageCacheDirectory(PlatformContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Path.Companion companion = Path.Companion;
        DesktopAppDirs desktopAppDirs = DesktopAppDirs.INSTANCE;
        String absolutePath = new File(DesktopAppDirs.getAppDir(), "cache/images").getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return Path.Companion.get$default(companion, absolutePath, false, 1, (Object) null);
    }
}
