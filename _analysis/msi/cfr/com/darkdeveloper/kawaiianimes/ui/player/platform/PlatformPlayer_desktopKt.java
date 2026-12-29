/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.collections.SetsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.MatchResult
 *  kotlin.text.Regex
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.ui.player.platform;

import com.darkdeveloper.kawaiianimes.data.remote.logging.SafeNetworkLoggingKt;
import com.darkdeveloper.kawaiianimes.ui.player.platform.LinuxVideoAccelerationSupport;
import com.darkdeveloper.kawaiianimes.utils.DesktopOperatingSystem;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000,\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0010\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0000\u001a \u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000bH\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u000bX\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2={"RESTORE_POSITION_TOLERANCE_MS", "", "HLS_RESTORE_DEMUXER_OFFSET_SECONDS", "", "DESKTOP_POSITION_PUBLISH_INTERVAL_NS", "HLS_EOF_POSITION_TOLERANCE_MS", "LINUX_COMPOSE_OVERLAY_ID", "ANIME4K_SHADER_WARMUP_MS", "ANIME4K_POST_WARMUP_SETTLE_MS", "ANIME4K_PERFORMANCE_SAMPLE_MS", "MPV_LOG_LEVEL", "", "UNIX_HOME_PATH", "Lkotlin/text/Regex;", "WINDOWS_HOME_PATH", "sanitizeDesktopMpvLog", "message", "desktopPlaybackUsesZeroCopy", "", "operatingSystem", "Lcom/darkdeveloper/kawaiianimes/utils/DesktopOperatingSystem;", "gpuContext", "hwdec", "KawaiiAnimesKMP:composeApp"})
public final class PlatformPlayer_desktopKt {
    private static final long RESTORE_POSITION_TOLERANCE_MS = 500L;
    private static final int HLS_RESTORE_DEMUXER_OFFSET_SECONDS = 20;
    private static final long DESKTOP_POSITION_PUBLISH_INTERVAL_NS = 250000000L;
    private static final long HLS_EOF_POSITION_TOLERANCE_MS = 1500L;
    private static final long LINUX_COMPOSE_OVERLAY_ID = 42L;
    private static final long ANIME4K_SHADER_WARMUP_MS = 1200L;
    private static final long ANIME4K_POST_WARMUP_SETTLE_MS = 1000L;
    private static final long ANIME4K_PERFORMANCE_SAMPLE_MS = 5000L;
    private static final String MPV_LOG_LEVEL = "v";
    private static final Regex UNIX_HOME_PATH = new Regex("(/home/|/Users/)[^/\\s'\"\\])]+");
    private static final Regex WINDOWS_HOME_PATH = new Regex("(?i)([A-Z]:\\\\Users\\\\)[^\\\\\\s'\"\\])]+");

    public static final String sanitizeDesktopMpvLog(String message) {
        String string2;
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        String withoutSecrets = SafeNetworkLoggingKt.sanitizeReleaseLog(message);
        String withoutUnixUser = UNIX_HOME_PATH.replace((CharSequence)withoutSecrets, PlatformPlayer_desktopKt::sanitizeDesktopMpvLog$lambda$0);
        return WINDOWS_HOME_PATH.replace((CharSequence)string2, PlatformPlayer_desktopKt::sanitizeDesktopMpvLog$lambda$1);
    }

    /*
     * WARNING - void declaration
     */
    public static final boolean desktopPlaybackUsesZeroCopy(DesktopOperatingSystem operatingSystem, String gpuContext, String hwdec) {
        Object[] objectArray;
        Intrinsics.checkNotNullParameter((Object)((Object)operatingSystem), (String)"operatingSystem");
        Intrinsics.checkNotNullParameter((Object)gpuContext, (String)"gpuContext");
        Intrinsics.checkNotNullParameter((Object)hwdec, (String)"hwdec");
        String string2 = ((Object)StringsKt.trim((CharSequence)gpuContext)).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toLowerCase(...)");
        String normalizedContext = string2;
        String string3 = ((Object)StringsKt.trim((CharSequence)hwdec)).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"toLowerCase(...)");
        String normalizedHwdec = string3;
        if (StringsKt.isBlank((CharSequence)normalizedContext) || Intrinsics.areEqual((Object)normalizedContext, (Object)"unknown")) {
            return false;
        }
        if (StringsKt.isBlank((CharSequence)normalizedHwdec) || Intrinsics.areEqual((Object)normalizedHwdec, (Object)"unknown") || Intrinsics.areEqual((Object)normalizedHwdec, (Object)"no")) {
            return false;
        }
        if (StringsKt.endsWith$default((String)normalizedHwdec, (String)"-copy", (boolean)false, (int)2, null)) {
            return false;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[objectArray.ordinal()]) {
            case 1: {
                void var1_1;
                if (StringsKt.contains$default((CharSequence)((CharSequence)var1_1), (CharSequence)"d3d11", (boolean)false, (int)2, null)) {
                    Object[] objectArray2 = new String[2];
                    objectArray = objectArray2;
                    objectArray2[0] = "d3d11va";
                    objectArray[1] = "dxva2";
                    if (SetsKt.setOf((Object[])objectArray).contains(normalizedHwdec)) {
                        return true;
                    }
                }
                return false;
            }
            case 2: {
                void var2_2;
                return LinuxVideoAccelerationSupport.INSTANCE.isDirectHardwareDecoder$KawaiiAnimesKMP_composeApp((String)var2_2);
            }
            case 3: 
            case 4: {
                return false;
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    private static final CharSequence sanitizeDesktopMpvLog$lambda$0(MatchResult match) {
        MatchResult matchResult;
        Intrinsics.checkNotNullParameter((Object)match, (String)"match");
        return matchResult.getGroupValues().get(1) + "[redacted-user]";
    }

    private static final CharSequence sanitizeDesktopMpvLog$lambda$1(MatchResult match) {
        MatchResult matchResult;
        Intrinsics.checkNotNullParameter((Object)match, (String)"match");
        return matchResult.getGroupValues().get(1) + "[redacted-user]";
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[DesktopOperatingSystem.values().length];
            try {
                nArray[DesktopOperatingSystem.WINDOWS.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DesktopOperatingSystem.LINUX.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DesktopOperatingSystem.MACOS.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DesktopOperatingSystem.UNKNOWN.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

