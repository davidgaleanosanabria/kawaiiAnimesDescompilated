package com.darkdeveloper.kawaiianimes.data.download;

import androidx.compose.runtime.internal.StabilityInferred;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.utils.DesktopOperatingSystem;
import com.darkdeveloper.kawaiianimes.utils.DesktopPlatform;
import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DesktopAppDirs.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/download/DesktopAppDirs.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0011J\u000e\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u001d\u001a\u00020\u001eJ\u0006\u0010\u001f\u001a\u00020\u001eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\r\u0010\tÊ\u0001\f\b!\u0012\b\b\"\u0012\u0004\b\u0003\u0010\u0002¨\u0006 "}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/download/DesktopAppDirs;", "", "<init>", "()V", "log", "Lco/touchlab/kermit/Logger;", "appDir", "Ljava/io/File;", "getAppDir", "()Ljava/io/File;", "appDir$delegate", "Lkotlin/Lazy;", "downloadsDir", "getDownloadsDir", "downloadsDir$delegate", "downloadDir", "downloadId", "", "segmentFile", "index", "", "segmentsDir", "stableKey", "playlistFile", "segmentIndexFile", "mergedFile", "mp4File", "deleteDownloadFiles", "", "getFreeDiskSpace", "", "getTotalUsedSpace", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nDesktopAppDirs.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopAppDirs.kt\ncom/darkdeveloper/kawaiianimes/data/download/DesktopAppDirs\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Logger.kt\nco/touchlab/kermit/Logger\n+ 5 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,123:1\n1#2:124\n777#3:125\n873#3,2:126\n71#4,2:128\n73#4:139\n102#4,2:140\n104#4:151\n31#5,9:130\n31#5,9:142\n*S KotlinDebug\n*F\n+ 1 DesktopAppDirs.kt\ncom/darkdeveloper/kawaiianimes/data/download/DesktopAppDirs\n*L\n81#1:125\n81#1:126,2\n109#1:128,2\n109#1:139\n31#1:140,2\n31#1:151\n109#1:130,9\n31#1:142,9\n*E\n"})
public final class DesktopAppDirs {
    public static final DesktopAppDirs INSTANCE = new DesktopAppDirs();
    private static final Logger log = Logger.Companion.withTag("DesktopAppDirs");

    /* JADX INFO: renamed from: appDir$delegate, reason: from kotlin metadata */
    private static final Lazy appDir = LazyKt.lazy(DesktopAppDirs::appDir_delegate$lambda$0);

    /* JADX INFO: renamed from: downloadsDir$delegate, reason: from kotlin metadata */
    private static final Lazy downloadsDir = LazyKt.lazy(DesktopAppDirs::downloadsDir_delegate$lambda$0);

    @JvmField
    private static int $stable;

    /* JADX INFO: compiled from: DesktopAppDirs.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/download/DesktopAppDirs$WhenMappings.class */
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
                iArr[DesktopOperatingSystem.MACOS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DesktopOperatingSystem.LINUX.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DesktopOperatingSystem.UNKNOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private DesktopAppDirs() {
    }

    public static File getAppDir() {
        return (File) appDir.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:14:0x0028  */
    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    /* JADX WARN: Code duplicated, block: B:17:0x0039  */
    /* JADX WARN: Code duplicated, block: B:20:0x0045  */
    /* JADX WARN: Code duplicated, block: B:21:0x004a  */
    private static final File appDir_delegate$lambda$0() throws NoWhenBranchMatchedException {
        URL resource;
        String protocol;
        String str;
        String str2;
        String str3;
        File file;
        String property = System.getProperty("kawaii.env");
        if (property == null) {
            resource = DesktopAppDirs.class.getResource("DesktopAppDirs.class");
            if (resource != null) {
                protocol = resource.getProtocol();
            } else {
                protocol = null;
            }
            if (Intrinsics.areEqual(protocol, "jar")) {
                str = "production";
            } else {
                str = "dev";
            }
        } else {
            str = !StringsKt.isBlank(property) ? property : null;
            if (str == null) {
                resource = DesktopAppDirs.class.getResource("DesktopAppDirs.class");
                if (resource != null) {
                    protocol = resource.getProtocol();
                } else {
                    protocol = null;
                }
                if (Intrinsics.areEqual(protocol, "jar")) {
                    str = "production";
                } else {
                    str = "dev";
                }
            }
        }
        String env = str;
        BaseLogger baseLogger = log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
            String str4 = "Resolving desktop data directory. Environment: " + env;
        }
        if (Intrinsics.areEqual(env, "testing")) {
            str2 = "KawaiiTester";
        } else {
            str2 = Intrinsics.areEqual(env, "dev") ? "KawaiiAnimes-dev" : "KawaiiAnimes";
        }
        String dirName = str2;
        if (Intrinsics.areEqual(env, "testing")) {
            str3 = ".kawaiitester";
        } else {
            str3 = Intrinsics.areEqual(env, "dev") ? ".kawaiianimes-dev" : ".kawaiianimes";
        }
        String linuxDirName = str3;
        DesktopPlatform desktopPlatform = DesktopPlatform.INSTANCE;
        switch (WhenMappings.$EnumSwitchMapping$0[DesktopPlatform.getOperatingSystem().ordinal()]) {
            case 1:
                String property2 = System.getenv("APPDATA");
                if (property2 == null) {
                    property2 = System.getProperty("user.home");
                }
                String appData = property2;
                file = new File(appData, dirName);
                break;
            case 2:
                file = new File(System.getProperty("user.home"), "Library/Application Support/" + dirName);
                break;
            case 3:
            case 4:
                file = new File(System.getProperty("user.home"), linuxDirName);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        File file2 = file;
        file.mkdirs();
        return file2;
    }

    private static File getDownloadsDir() {
        return (File) downloadsDir.getValue();
    }

    private static final File downloadsDir_delegate$lambda$0() {
        File file = new File(getAppDir(), "downloads");
        file.mkdirs();
        return file;
    }

    public final File downloadDir(String downloadId) {
        Intrinsics.checkNotNullParameter(downloadId, "downloadId");
        File file = new File(getDownloadsDir(), downloadId);
        file.mkdirs();
        return file;
    }

    public final File segmentFile(String downloadId, int index) {
        Intrinsics.checkNotNullParameter(downloadId, "downloadId");
        return new File(downloadDir(downloadId), "seg_" + StringsKt.padStart(String.valueOf(index), 6, '0') + ".ts");
    }

    public final File segmentsDir(String downloadId) {
        Intrinsics.checkNotNullParameter(downloadId, "downloadId");
        File file = new File(downloadDir(downloadId), "segments");
        file.mkdirs();
        return file;
    }

    public final File segmentFile(String downloadId, String stableKey) {
        Intrinsics.checkNotNullParameter(downloadId, "downloadId");
        Intrinsics.checkNotNullParameter(stableKey, "stableKey");
        Iterable $this$filterTo$iv$iv = StringsKt.split$default(stableKey, new char[]{'/'}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            if (!StringsKt.isBlank((String) element$iv$iv)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        String str = File.separator;
        Intrinsics.checkNotNullExpressionValue(str, "separator");
        String safePath = CollectionsKt.joinToString$default((List) destination$iv$iv, str, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, DesktopAppDirs::segmentFile$lambda$1, 30, (Object) null);
        File file = new File(segmentsDir(downloadId), safePath);
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        return file;
    }

    private static final CharSequence segmentFile$lambda$1(String component) {
        Intrinsics.checkNotNullParameter(component, "component");
        return new Regex("[^A-Za-z0-9._-]").replace(component, "_");
    }

    public final File playlistFile(String downloadId) {
        Intrinsics.checkNotNullParameter(downloadId, "downloadId");
        return new File(downloadDir(downloadId), "playlist.m3u8");
    }

    public final File segmentIndexFile(String downloadId) {
        Intrinsics.checkNotNullParameter(downloadId, "downloadId");
        return new File(downloadDir(downloadId), "segments.index");
    }

    private File mergedFile(String downloadId) {
        Intrinsics.checkNotNullParameter(downloadId, "downloadId");
        return new File(downloadDir(downloadId), "episode.ts");
    }

    public final File mp4File(String downloadId) {
        Intrinsics.checkNotNullParameter(downloadId, "downloadId");
        return new File(downloadDir(downloadId), "episode.mp4");
    }

    public final void deleteDownloadFiles(String downloadId) {
        Intrinsics.checkNotNullParameter(downloadId, "downloadId");
        File dir = downloadDir(downloadId);
        if (dir.exists()) {
            FilesKt.deleteRecursively(dir);
            BaseLogger baseLogger = log;
            baseLogger.getTag();
            BaseLogger this_$iv$iv = baseLogger;
            if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                String str = "Deleted download files: " + dir.getAbsolutePath();
            }
        }
    }

    public final long getFreeDiskSpace() {
        return getDownloadsDir().getFreeSpace();
    }

    private long getTotalUsedSpace() {
        if (getDownloadsDir().exists()) {
            long length = 0;
            for (File it : SequencesKt.filter(FilesKt.walkTopDown(getDownloadsDir()), DesktopAppDirs::getTotalUsedSpace$lambda$0)) {
                length += it.length();
            }
            return length;
        }
        return 0L;
    }

    private static final boolean getTotalUsedSpace$lambda$0(File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.isFile();
    }
}
