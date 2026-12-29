/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005J\u000e\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\tJ\u0006\u0010\u0011\u001a\u00020\rR\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001e\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00ca\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0012"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopPlayerSessionPreferences;", "", "<init>", "()V", "value", "", "anime4KQuality", "getAnime4KQuality", "()Ljava/lang/String;", "", "isFullscreen", "()Z", "retainAnime4KQuality", "", "qualityKey", "retainFullscreen", "fullscreen", "reset", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class DesktopPlayerSessionPreferences {
    public static final DesktopPlayerSessionPreferences INSTANCE = new DesktopPlayerSessionPreferences();
    private static volatile String anime4KQuality = "OFF";
    private static volatile boolean isFullscreen;
    @JvmField
    private static int $stable;

    private DesktopPlayerSessionPreferences() {
    }

    public static String getAnime4KQuality() {
        return anime4KQuality;
    }

    public static boolean isFullscreen() {
        return isFullscreen;
    }

    public static void retainAnime4KQuality(String qualityKey) {
        String string2;
        Intrinsics.checkNotNullParameter((Object)qualityKey, (String)"qualityKey");
        anime4KQuality = string2;
    }

    public static void retainFullscreen(boolean fullscreen) {
        isFullscreen = fullscreen;
    }

    public static void reset() {
        anime4KQuality = "OFF";
        isFullscreen = false;
    }
}

