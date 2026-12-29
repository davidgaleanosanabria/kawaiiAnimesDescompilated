package com.darkdeveloper.kawaiianimes.data.remote.logging;

import androidx.compose.runtime.internal.StabilityInferred;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Severity;
import io.ktor.client.plugins.logging.Logger;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SafeNetworkLogging.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/logging/SafeNetworkLogger.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0003H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\f\u0012\b\b\r\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u000b"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/logging/SafeNetworkLogger;", "Lio/ktor/client/plugins/logging/Logger;", "tag", "", "<init>", "(Ljava/lang/String;)V", "logger", "Lco/touchlab/kermit/Logger;", "log", "", "message", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nSafeNetworkLogging.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeNetworkLogging.kt\ncom/darkdeveloper/kawaiianimes/data/remote/logging/SafeNetworkLogger\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,49:1\n71#2,2:50\n73#2:61\n31#3,9:52\n*S KotlinDebug\n*F\n+ 1 SafeNetworkLogging.kt\ncom/darkdeveloper/kawaiianimes/data/remote/logging/SafeNetworkLogger\n*L\n14#1:50,2\n14#1:61\n14#1:52,9\n*E\n"})
public final class SafeNetworkLogger implements Logger {
    private final co.touchlab.kermit.Logger logger;

    @JvmField
    private static int $stable;

    public SafeNetworkLogger(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.logger = co.touchlab.kermit.Logger.Companion.withTag(tag);
    }

    public final void log(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        BaseLogger baseLogger = this.logger;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
            SafeNetworkLoggingKt.sanitizeNetworkLog(message);
        }
    }
}
