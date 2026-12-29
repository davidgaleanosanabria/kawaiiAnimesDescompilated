/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.io.FilesKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.ui.player.platform;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.download.DesktopAppDirs;
import com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer_desktopKt;
import java.io.File;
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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\r\u0010\t\u001a\u00020\nH\u0000\u00a2\u0006\u0002\b\u000bR\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopMediaDiagnosticLog;", "", "<init>", "()V", "lock", "record", "", "message", "", "resolveLogFile", "Ljava/io/File;", "resolveLogFile$KawaiiAnimesKMP_composeApp", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nDesktopMediaDiagnosticLog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopMediaDiagnosticLog.kt\ncom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopMediaDiagnosticLog\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,48:1\n1#2:49\n*E\n"})
public final class DesktopMediaDiagnosticLog {
    public static final DesktopMediaDiagnosticLog INSTANCE = new DesktopMediaDiagnosticLog();
    private static final Object lock = new Object();
    @JvmField
    private static int $stable;

    private DesktopMediaDiagnosticLog() {
    }

    /*
     * Unable to fully structure code
     */
    public final void record(String message) {
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        v0 = System.getProperty("kawaii.env");
        if (v0 != null && (v0 = StringsKt.trim((CharSequence)v0).toString()) != null) {
            v1 = v0.toLowerCase(Locale.ROOT);
            v2 = v1;
            Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"toLowerCase(...)");
        } else {
            v2 = environment = null;
        }
        if (!Intrinsics.areEqual(v2, (Object)"testing") && !Intrinsics.areEqual((Object)var2_3, (Object)"dev")) {
            return;
        }
        sanitized = StringsKt.replace$default((String)StringsKt.replace$default((String)PlatformPlayer_desktopKt.sanitizeDesktopMpvLog(message), (char)'\r', (char)' ', (boolean)false, (int)4, null), (char)'\n', (char)' ', (boolean)false, (int)4, null);
        var2_3 = this;
        try {
            var2_3 = DesktopMediaDiagnosticLog.lock;
            synchronized (var2_3) {
                var3_4 = System.getProperty("kawaii.media.log.dir");
                if (var3_4 == null) ** GOTO lbl-1000
                var4_6 = var3_4;
                if ((var3_4 = StringsKt.isBlank((CharSequence)var3_4) == false != false ? var3_4 : null) != null) {
                    var4_6 = var3_4;
                    v3 = new File(var4_6);
                } else lbl-1000:
                // 2 sources

                {
                    v3 = null;
                }
                var3_4 = v3;
                v4 = v3;
                if (v3 == null) {
                    v4 = new File(DesktopAppDirs.INSTANCE.getAppDir(), "logs");
                }
                var3_4 = v4;
                file = new File((File)var3_4, "media-diagnostics.log");
                v5 = file.getParentFile();
                if (v5 != null) {
                    v5.mkdirs();
                }
                if (file.length() >= 0x100000L) {
                    previous = new File(file.getParentFile(), "media-diagnostics.previous.log");
                    previous.delete();
                    file.renameTo(previous);
                }
                FilesKt.appendText$default((File)var3_4, (String)(Instant.now() + " " + (String)var1_1 + "\n"), null, (int)2, null);
            }
            Result.constructor-impl((Object)Unit.INSTANCE);
            return;
        }
        catch (Throwable var1_2) {
            Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var1_2));
            return;
        }
    }

    /*
     * Unable to fully structure code
     */
    private static File resolveLogFile$KawaiiAnimesKMP_composeApp() {
        var0 = System.getProperty("kawaii.media.log.dir");
        if (var0 == null) ** GOTO lbl-1000
        var1_1 = var0;
        if ((var0 = StringsKt.isBlank((CharSequence)var0) == false != false ? var0 : null) != null) {
            p0 = var0;
            v0 = new File(var1_1);
        } else lbl-1000:
        // 2 sources

        {
            v0 = null;
        }
        var0 = v0;
        v1 = v0;
        if (v0 == null) {
            v1 = new File(DesktopAppDirs.INSTANCE.getAppDir(), "logs");
        }
        logDirectory = v1;
        return new File((File)var0, "media-diagnostics.log");
    }
}

