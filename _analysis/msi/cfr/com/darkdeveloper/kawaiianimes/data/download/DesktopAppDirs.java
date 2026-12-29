/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  co.touchlab.kermit.BaseLogger
 *  co.touchlab.kermit.Logger
 *  co.touchlab.kermit.Severity
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.collections.CollectionsKt
 *  kotlin.io.FilesKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.sequences.Sequence
 *  kotlin.sequences.SequencesKt
 *  kotlin.text.Regex
 *  kotlin.text.StringsKt
 */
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
import java.util.Iterator;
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
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0011J\u000e\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u001d\u001a\u00020\u001eJ\u0006\u0010\u001f\u001a\u00020\u001eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\u00078FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\r\u0010\t\u00ca\u0001\f\b!\u0012\b\b\"\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006 "}, d2={"Lcom/darkdeveloper/kawaiianimes/data/download/DesktopAppDirs;", "", "<init>", "()V", "log", "Lco/touchlab/kermit/Logger;", "appDir", "Ljava/io/File;", "getAppDir", "()Ljava/io/File;", "appDir$delegate", "Lkotlin/Lazy;", "downloadsDir", "getDownloadsDir", "downloadsDir$delegate", "downloadDir", "downloadId", "", "segmentFile", "index", "", "segmentsDir", "stableKey", "playlistFile", "segmentIndexFile", "mergedFile", "mp4File", "deleteDownloadFiles", "", "getFreeDiskSpace", "", "getTotalUsedSpace", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nDesktopAppDirs.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopAppDirs.kt\ncom/darkdeveloper/kawaiianimes/data/download/DesktopAppDirs\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Logger.kt\nco/touchlab/kermit/Logger\n+ 5 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,123:1\n1#2:124\n777#3:125\n873#3,2:126\n71#4,2:128\n73#4:139\n102#4,2:140\n104#4:151\n31#5,9:130\n31#5,9:142\n*S KotlinDebug\n*F\n+ 1 DesktopAppDirs.kt\ncom/darkdeveloper/kawaiianimes/data/download/DesktopAppDirs\n*L\n81#1:125\n81#1:126,2\n109#1:128,2\n109#1:139\n31#1:140,2\n31#1:151\n109#1:130,9\n31#1:142,9\n*E\n"})
public final class DesktopAppDirs {
    public static final DesktopAppDirs INSTANCE = new DesktopAppDirs();
    private static final Logger log = Logger.Companion.withTag("DesktopAppDirs");
    private static final Lazy appDir$delegate = LazyKt.lazy(DesktopAppDirs::appDir_delegate$lambda$0);
    private static final Lazy downloadsDir$delegate = LazyKt.lazy(DesktopAppDirs::downloadsDir_delegate$lambda$0);
    @JvmField
    private static int $stable;

    private DesktopAppDirs() {
    }

    public static File getAppDir() {
        Lazy lazy = appDir$delegate;
        return (File)lazy.getValue();
    }

    private static File getDownloadsDir() {
        Lazy lazy = downloadsDir$delegate;
        return (File)lazy.getValue();
    }

    public final File downloadDir(String downloadId) {
        File file;
        Intrinsics.checkNotNullParameter((Object)downloadId, (String)"downloadId");
        File file2 = file = new File(DesktopAppDirs.getDownloadsDir(), (String)((Object)file));
        file.mkdirs();
        return file;
    }

    /*
     * WARNING - void declaration
     */
    public final File segmentFile(String downloadId, int index) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)downloadId, (String)"downloadId");
        return new File(this.downloadDir((String)var1_1), "seg_" + StringsKt.padStart((String)String.valueOf((int)var2_2), (int)6, (char)'0') + ".ts");
    }

    public final File segmentsDir(String downloadId) {
        File file;
        Intrinsics.checkNotNullParameter((Object)downloadId, (String)"downloadId");
        File file2 = file = new File(this.downloadDir((String)((Object)file)), "segments");
        file.mkdirs();
        return file;
    }

    /*
     * WARNING - void declaration
     */
    public final File segmentFile(String downloadId, String stableKey) {
        File file;
        block1: {
            File file2;
            void var3_3;
            Iterator $this$filterTo$iv$iv;
            Intrinsics.checkNotNullParameter((Object)downloadId, (String)"downloadId");
            Intrinsics.checkNotNullParameter((Object)stableKey, (String)"stableKey");
            CharSequence charSequence = (CharSequence)stableKey;
            char[] cArray = new char[1];
            stableKey = cArray;
            cArray[0] = 47;
            stableKey = StringsKt.split$default((CharSequence)charSequence, (char[])stableKey, (boolean)false, (int)0, (int)6, null);
            Collection destination$iv$iv = new ArrayList();
            $this$filterTo$iv$iv = $this$filterTo$iv$iv.iterator();
            while ($this$filterTo$iv$iv.hasNext()) {
                Object element$iv$iv = $this$filterTo$iv$iv.next();
                String string2 = (String)element$iv$iv;
                if (!(!StringsKt.isBlank((CharSequence)string2))) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            Iterable iterable = (List)var3_3;
            String string3 = File.separator;
            Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"separator");
            String safePath = CollectionsKt.joinToString$default((Iterable)iterable, (CharSequence)string3, null, null, (int)0, null, DesktopAppDirs::segmentFile$lambda$1, (int)30, null);
            file2 = file = new File(this.segmentsDir((String)((Object)file2)), (String)((Object)file));
            File file3 = file.getParentFile();
            if (file3 == null) break block1;
            file3.mkdirs();
        }
        return file;
    }

    /*
     * WARNING - void declaration
     */
    public final File playlistFile(String downloadId) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)downloadId, (String)"downloadId");
        return new File(this.downloadDir((String)var1_1), "playlist.m3u8");
    }

    /*
     * WARNING - void declaration
     */
    public final File segmentIndexFile(String downloadId) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)downloadId, (String)"downloadId");
        return new File(this.downloadDir((String)var1_1), "segments.index");
    }

    /*
     * WARNING - void declaration
     */
    private File mergedFile(String downloadId) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)downloadId, (String)"downloadId");
        return new File(this.downloadDir((String)var1_1), "episode.ts");
    }

    /*
     * WARNING - void declaration
     */
    public final File mp4File(String downloadId) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)downloadId, (String)"downloadId");
        return new File(this.downloadDir((String)var1_1), "episode.mp4");
    }

    /*
     * WARNING - void declaration
     */
    public final void deleteDownloadFiles(String downloadId) {
        Intrinsics.checkNotNullParameter((Object)downloadId, (String)"downloadId");
        File dir = this.downloadDir(downloadId);
        if (dir.exists()) {
            void var3_3;
            void var2_2;
            FilesKt.deleteRecursively((File)dir);
            Logger $this$iv = log;
            $this$iv.getTag();
            $this$iv = (BaseLogger)$this$iv;
            Severity severity$iv$iv = Severity.Debug;
            if (var2_2.getConfig().getMinSeverity().compareTo((Enum)var3_3) <= 0) {
                void var1_1;
                String cfr_ignored_0 = "Deleted download files: " + var1_1.getAbsolutePath();
            }
        }
    }

    public final long getFreeDiskSpace() {
        return DesktopAppDirs.getDownloadsDir().getFreeSpace();
    }

    private long getTotalUsedSpace() {
        if (DesktopAppDirs.getDownloadsDir().exists()) {
            Object object = SequencesKt.filter((Sequence)((Sequence)FilesKt.walkTopDown((File)DesktopAppDirs.getDownloadsDir())), DesktopAppDirs::getTotalUsedSpace$lambda$0);
            long l = 0L;
            object = object.iterator();
            while (object.hasNext()) {
                Object e = object.next();
                File file = (File)e;
                long l2 = l;
                long l3 = file.length();
                l = l2 + l3;
            }
            return l;
        }
        return 0L;
    }

    private static final File appDir_delegate$lambda$0() {
        String dirName;
        String this_$iv$iv;
        Object object;
        Object object2;
        String string2;
        block11: {
            block10: {
                string2 = System.getProperty("kawaii.env");
                if (string2 == null) break block10;
                object2 = string2;
                object = string2;
                if ((string2 = !StringsKt.isBlank((CharSequence)string2) ? object2 : null) != null) break block11;
            }
            URL uRL = DesktopAppDirs.class.getResource("DesktopAppDirs.class");
            boolean bl = Intrinsics.areEqual((Object)(uRL != null ? uRL.getProtocol() : null), (Object)"jar");
            string2 = bl ? "production" : "dev";
        }
        String env = string2;
        Logger $this$iv = log;
        $this$iv.getTag();
        Object object3 = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Info;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
            String cfr_ignored_0 = "Resolving desktop data directory. Environment: " + env;
        }
        String string3 = Intrinsics.areEqual((Object)(this_$iv$iv = env), (Object)"testing") ? "KawaiiTester" : (dirName = Intrinsics.areEqual((Object)this_$iv$iv, (Object)"dev") ? "KawaiiAnimes-dev" : "KawaiiAnimes");
        String linuxDirName = Intrinsics.areEqual((Object)object2, (Object)"testing") ? ".kawaiitester" : (Intrinsics.areEqual((Object)object2, (Object)"dev") ? ".kawaiianimes-dev" : ".kawaiianimes");
        File file = switch (WhenMappings.$EnumSwitchMapping$0[DesktopPlatform.INSTANCE.getOperatingSystem().ordinal()]) {
            case 1 -> {
                void var3_3;
                String v3 = System.getenv("APPDATA");
                if (v3 == null) {
                    v3 = System.getProperty("user.home");
                }
                String appData = v3;
                yield new File((String)var3_3, dirName);
            }
            case 2 -> new File(System.getProperty("user.home"), "Library/Application Support/" + (String)object);
            case 3, 4 -> new File(System.getProperty("user.home"), (String)object3);
            default -> throw new NoWhenBranchMatchedException();
        };
        object2 = file;
        object = file;
        object3 = file;
        file.mkdirs();
        return object;
    }

    private static final File downloadsDir_delegate$lambda$0() {
        File file;
        File file2 = file = new File(DesktopAppDirs.getAppDir(), "downloads");
        file.mkdirs();
        return file;
    }

    private static final CharSequence segmentFile$lambda$1(String component) {
        CharSequence charSequence;
        Intrinsics.checkNotNullParameter((Object)component, (String)"component");
        charSequence = charSequence;
        Regex regex = new Regex("[^A-Za-z0-9._-]");
        String string2 = "_";
        return regex.replace(charSequence, string2);
    }

    private static final boolean getTotalUsedSpace$lambda$0(File it) {
        File file;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return file.isFile();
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
                nArray[DesktopOperatingSystem.MACOS.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DesktopOperatingSystem.LINUX.ordinal()] = 3;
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

