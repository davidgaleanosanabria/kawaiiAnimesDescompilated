package com.darkdeveloper.kawaiianimes.ui.player.platform;

import com.darkdeveloper.kawaiianimes.data.remote.logging.SafeNetworkLoggingKt;
import com.darkdeveloper.kawaiianimes.utils.DesktopOperatingSystem;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PlatformPlayer.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer_desktopKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000,\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0010\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0000\u001a \u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000bH\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"RESTORE_POSITION_TOLERANCE_MS", "", "HLS_RESTORE_DEMUXER_OFFSET_SECONDS", "", "DESKTOP_POSITION_PUBLISH_INTERVAL_NS", "HLS_EOF_POSITION_TOLERANCE_MS", "LINUX_COMPOSE_OVERLAY_ID", "ANIME4K_SHADER_WARMUP_MS", "ANIME4K_POST_WARMUP_SETTLE_MS", "ANIME4K_PERFORMANCE_SAMPLE_MS", "MPV_LOG_LEVEL", "", "UNIX_HOME_PATH", "Lkotlin/text/Regex;", "WINDOWS_HOME_PATH", "sanitizeDesktopMpvLog", "message", "desktopPlaybackUsesZeroCopy", "", "operatingSystem", "Lcom/darkdeveloper/kawaiianimes/utils/DesktopOperatingSystem;", "gpuContext", "hwdec", "KawaiiAnimesKMP:composeApp"})
public final class PlatformPlayer_desktopKt {
    private static final long RESTORE_POSITION_TOLERANCE_MS = 500;
    private static final int HLS_RESTORE_DEMUXER_OFFSET_SECONDS = 20;
    private static final long DESKTOP_POSITION_PUBLISH_INTERVAL_NS = 250000000;
    private static final long HLS_EOF_POSITION_TOLERANCE_MS = 1500;
    private static final long LINUX_COMPOSE_OVERLAY_ID = 42;
    private static final long ANIME4K_SHADER_WARMUP_MS = 1200;
    private static final long ANIME4K_POST_WARMUP_SETTLE_MS = 1000;
    private static final long ANIME4K_PERFORMANCE_SAMPLE_MS = 5000;
    private static final String MPV_LOG_LEVEL = "v";
    private static final Regex UNIX_HOME_PATH = new Regex("(/home/|/Users/)[^/\\s'\"\\])]+");
    private static final Regex WINDOWS_HOME_PATH = new Regex("(?i)([A-Z]:\\\\Users\\\\)[^\\\\\\s'\"\\])]+");

    /* JADX INFO: compiled from: PlatformPlayer.desktop.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer_desktopKt$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DesktopOperatingSystem.values().length];
            try {
                iArr[DesktopOperatingSystem.WINDOWS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DesktopOperatingSystem.LINUX.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DesktopOperatingSystem.MACOS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DesktopOperatingSystem.UNKNOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final String sanitizeDesktopMpvLog(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        String withoutSecrets = SafeNetworkLoggingKt.sanitizeReleaseLog(message);
        String withoutUnixUser = UNIX_HOME_PATH.replace(withoutSecrets, PlatformPlayer_desktopKt::sanitizeDesktopMpvLog$lambda$0);
        return WINDOWS_HOME_PATH.replace(withoutUnixUser, PlatformPlayer_desktopKt::sanitizeDesktopMpvLog$lambda$1);
    }

    private static final CharSequence sanitizeDesktopMpvLog$lambda$0(MatchResult match) {
        Intrinsics.checkNotNullParameter(match, "match");
        return match.getGroupValues().get(1) + "[redacted-user]";
    }

    private static final CharSequence sanitizeDesktopMpvLog$lambda$1(MatchResult match) {
        Intrinsics.checkNotNullParameter(match, "match");
        return match.getGroupValues().get(1) + "[redacted-user]";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final boolean desktopPlaybackUsesZeroCopy(DesktopOperatingSystem operatingSystem, String gpuContext, String hwdec) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(operatingSystem, "operatingSystem");
        Intrinsics.checkNotNullParameter(gpuContext, "gpuContext");
        Intrinsics.checkNotNullParameter(hwdec, "hwdec");
        String normalizedContext = StringsKt.trim(gpuContext).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(normalizedContext, "toLowerCase(...)");
        String normalizedHwdec = StringsKt.trim(hwdec).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(normalizedHwdec, "toLowerCase(...)");
        if (StringsKt.isBlank(normalizedContext) || Intrinsics.areEqual(normalizedContext, "unknown") || StringsKt.isBlank(normalizedHwdec) || Intrinsics.areEqual(normalizedHwdec, "unknown") || Intrinsics.areEqual(normalizedHwdec, "no") || StringsKt.endsWith$default(normalizedHwdec, "-copy", false, 2, (Object) null)) {
            return false;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[operatingSystem.ordinal()]) {
            case 1:
                return StringsKt.contains$default(normalizedContext, "d3d11", false, 2, (Object) null) && SetsKt.setOf(new String[]{"d3d11va", "dxva2"}).contains(normalizedHwdec);
            case 2:
                return LinuxVideoAccelerationSupport.INSTANCE.isDirectHardwareDecoder$KawaiiAnimesKMP_composeApp(normalizedHwdec);
            case 3:
            case 4:
                return false;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
