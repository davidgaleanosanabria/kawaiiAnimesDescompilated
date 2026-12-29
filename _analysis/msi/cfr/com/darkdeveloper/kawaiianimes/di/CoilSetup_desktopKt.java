/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  coil3.PlatformContext
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  okio.Path
 *  okio.Path$Companion
 */
package com.darkdeveloper.kawaiianimes.di;

import coil3.PlatformContext;
import com.darkdeveloper.kawaiianimes.data.download.DesktopAppDirs;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.Path;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u00a8\u0006\u0004"}, d2={"kawaiiImageCacheDirectory", "Lokio/Path;", "context", "Lcoil3/PlatformContext;", "KawaiiAnimesKMP:composeApp"})
public final class CoilSetup_desktopKt {
    public static final Path kawaiiImageCacheDirectory(PlatformContext context) {
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        String string2 = new File(DesktopAppDirs.INSTANCE.getAppDir(), "cache/images").getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"getAbsolutePath(...)");
        return Path.Companion.get$default((Path.Companion)Path.Companion, (String)string2, (boolean)false, (int)1, null);
    }
}

