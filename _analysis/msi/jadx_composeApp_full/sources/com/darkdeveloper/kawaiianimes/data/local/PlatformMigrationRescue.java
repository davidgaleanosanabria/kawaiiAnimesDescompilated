package com.darkdeveloper.kawaiianimes.data.local;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlatformMigrationRescue.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/local/PlatformMigrationRescue.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005J\b\u0010\n\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005J\u0006\u0010\f\u001a\u00020\bÊ\u0001\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\u0003\u0010\u0002¨\u0006\r"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/local/PlatformMigrationRescue;", "", "<init>", "()V", "getRescueData", "", "getDiagnosticLog", "setDiagnosticLog", "", "msg", "getSyncDiagnosticLog", "setSyncDiagnosticLog", "clear", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class PlatformMigrationRescue {
    public static final PlatformMigrationRescue INSTANCE = new PlatformMigrationRescue();

    @JvmField
    private static int $stable;

    private PlatformMigrationRescue() {
    }

    public static String getRescueData() {
        MigrationRescue migrationRescue = MigrationRescue.INSTANCE;
        return MigrationRescue.getRescueData();
    }

    public static String getDiagnosticLog() {
        MigrationRescue migrationRescue = MigrationRescue.INSTANCE;
        return MigrationRescue.getDiagnosticLog();
    }

    private static void setDiagnosticLog(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        MigrationRescue migrationRescue = MigrationRescue.INSTANCE;
        MigrationRescue.setDiagnosticLog(msg);
    }

    public static String getSyncDiagnosticLog() {
        MigrationRescue migrationRescue = MigrationRescue.INSTANCE;
        return MigrationRescue.getSyncDiagnosticLog();
    }

    public static void setSyncDiagnosticLog(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        MigrationRescue migrationRescue = MigrationRescue.INSTANCE;
        MigrationRescue.setSyncDiagnosticLog(msg);
    }

    public static void clear() {
        MigrationRescue migrationRescue = MigrationRescue.INSTANCE;
        MigrationRescue.clear();
    }
}
