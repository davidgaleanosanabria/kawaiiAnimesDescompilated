package com.darkdeveloper.kawaiianimes.ui.player.platform;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.download.DesktopAppDirs;
import java.io.File;
import java.nio.charset.Charset;
import java.time.Instant;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.FilesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DesktopMediaDiagnosticLog.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/DesktopMediaDiagnosticLog.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\r\u0010\t\u001a\u00020\nH\u0000¢\u0006\u0002\b\u000bR\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopMediaDiagnosticLog;", "", "<init>", "()V", "lock", "record", "", "message", "", "resolveLogFile", "Ljava/io/File;", "resolveLogFile$KawaiiAnimesKMP_composeApp", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nDesktopMediaDiagnosticLog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopMediaDiagnosticLog.kt\ncom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopMediaDiagnosticLog\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,48:1\n1#2:49\n*E\n"})
public final class DesktopMediaDiagnosticLog {
    public static final DesktopMediaDiagnosticLog INSTANCE = new DesktopMediaDiagnosticLog();
    private static final Object lock = new Object();

    @JvmField
    private static int $stable;

    private DesktopMediaDiagnosticLog() {
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:7:0x002b  */
    public final void record(String message) {
        String lowerCase;
        File file;
        Intrinsics.checkNotNullParameter(message, "message");
        String property = System.getProperty("kawaii.env");
        if (property != null) {
            String string = StringsKt.trim(property).toString();
            if (string != null) {
                lowerCase = string.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
        } else {
            lowerCase = null;
        }
        String environment = lowerCase;
        if (Intrinsics.areEqual(lowerCase, "testing") || Intrinsics.areEqual(environment, "dev")) {
            String sanitized = StringsKt.replace$default(StringsKt.replace$default(PlatformPlayer_desktopKt.sanitizeDesktopMpvLog(message), '\r', ' ', false, 4, (Object) null), '\n', ' ', false, 4, (Object) null);
            try {
                Result.Companion companion = Result.Companion;
                DesktopMediaDiagnosticLog desktopMediaDiagnosticLog = this;
                synchronized (lock) {
                    String property2 = System.getProperty("kawaii.media.log.dir");
                    if (property2 == null) {
                        file = null;
                    } else {
                        String str = !StringsKt.isBlank(property2) ? property2 : null;
                        String str2 = str;
                        if (str != null) {
                            file = new File(str2);
                        } else {
                            file = null;
                        }
                    }
                    if (file == null) {
                        DesktopAppDirs desktopAppDirs = DesktopAppDirs.INSTANCE;
                        file = new File(DesktopAppDirs.getAppDir(), "logs");
                    }
                    File file2 = new File(file, "media-diagnostics.log");
                    File parentFile = file2.getParentFile();
                    if (parentFile != null) {
                        parentFile.mkdirs();
                    }
                    if (file2.length() >= 1048576) {
                        File previous = new File(file2.getParentFile(), "media-diagnostics.previous.log");
                        previous.delete();
                        file2.renameTo(previous);
                    }
                    FilesKt.appendText$default(file2, Instant.now() + " " + sanitized + "\n", (Charset) null, 2, (Object) null);
                    Unit unit = Unit.INSTANCE;
                }
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0037  */
    private static File resolveLogFile$KawaiiAnimesKMP_composeApp() {
        File file;
        String property = System.getProperty("kawaii.media.log.dir");
        if (property == null) {
            file = null;
        } else {
            String str = !StringsKt.isBlank(property) ? property : null;
            String p0 = str;
            if (str != null) {
                file = new File(p0);
            } else {
                file = null;
            }
        }
        if (file == null) {
            DesktopAppDirs desktopAppDirs = DesktopAppDirs.INSTANCE;
            file = new File(DesktopAppDirs.getAppDir(), "logs");
        }
        File logDirectory = file;
        return new File(logDirectory, "media-diagnostics.log");
    }
}
