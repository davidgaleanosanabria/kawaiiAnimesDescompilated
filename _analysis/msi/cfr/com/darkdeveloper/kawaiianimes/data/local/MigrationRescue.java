/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  co.touchlab.kermit.BaseLogger
 *  co.touchlab.kermit.Logger
 *  co.touchlab.kermit.Severity
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.data.local;

import androidx.compose.runtime.internal.StabilityInferred;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0007J\b\u0010\r\u001a\u0004\u0018\u00010\u0007J\u000e\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0007J\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007J\u000e\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0007J\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007J\u0006\u0010\u0013\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0014"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/local/MigrationRescue;", "", "<init>", "()V", "log", "Lco/touchlab/kermit/Logger;", "rescueJson", "", "diagnosticLog", "syncDiagnosticLog", "setRescueData", "", "json", "getRescueData", "setDiagnosticLog", "msg", "getDiagnosticLog", "setSyncDiagnosticLog", "getSyncDiagnosticLog", "clear", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nMigrationRescue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MigrationRescue.kt\ncom/darkdeveloper/kawaiianimes/data/local/MigrationRescue\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,49:1\n71#2,2:50\n73#2:61\n31#3,9:52\n*S KotlinDebug\n*F\n+ 1 MigrationRescue.kt\ncom/darkdeveloper/kawaiianimes/data/local/MigrationRescue\n*L\n25#1:50,2\n25#1:61\n25#1:52,9\n*E\n"})
public final class MigrationRescue {
    public static final MigrationRescue INSTANCE = new MigrationRescue();
    private static final Logger log = Logger.Companion.withTag("MigrationRescue");
    private static String rescueJson;
    private static String diagnosticLog;
    private static String syncDiagnosticLog;
    @JvmField
    private static int $stable;

    private MigrationRescue() {
    }

    /*
     * WARNING - void declaration
     */
    private static void setRescueData(String json) {
        String string2;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)json, (String)"json");
        Logger $this$iv = log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Debug;
        if (var1_1.getConfig().getMinSeverity().compareTo((Enum)var2_2) <= 0) {
            String cfr_ignored_0 = "\ud83c\udd98 Datos de rescate almacenados (" + json.length() + " bytes)";
        }
        rescueJson = string2;
    }

    public static String getRescueData() {
        return rescueJson;
    }

    public static void setDiagnosticLog(String msg) {
        String string2;
        Intrinsics.checkNotNullParameter((Object)msg, (String)"msg");
        diagnosticLog = string2;
    }

    public static String getDiagnosticLog() {
        return diagnosticLog;
    }

    public static void setSyncDiagnosticLog(String msg) {
        String string2;
        Intrinsics.checkNotNullParameter((Object)msg, (String)"msg");
        syncDiagnosticLog = string2;
    }

    public static String getSyncDiagnosticLog() {
        return syncDiagnosticLog;
    }

    public static void clear() {
        rescueJson = null;
        diagnosticLog = null;
        syncDiagnosticLog = null;
    }
}

