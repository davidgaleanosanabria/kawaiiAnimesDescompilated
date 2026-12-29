/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.data.local;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.local.MigrationRescue;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005J\b\u0010\n\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005J\u0006\u0010\f\u001a\u00020\b\u00ca\u0001\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\r"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/local/PlatformMigrationRescue;", "", "<init>", "()V", "getRescueData", "", "getDiagnosticLog", "setDiagnosticLog", "", "msg", "getSyncDiagnosticLog", "setSyncDiagnosticLog", "clear", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class PlatformMigrationRescue {
    public static final PlatformMigrationRescue INSTANCE = new PlatformMigrationRescue();
    @JvmField
    private static int $stable;

    private PlatformMigrationRescue() {
    }

    public static String getRescueData() {
        return MigrationRescue.INSTANCE.getRescueData();
    }

    public static String getDiagnosticLog() {
        return MigrationRescue.INSTANCE.getDiagnosticLog();
    }

    private static void setDiagnosticLog(String msg) {
        String string2;
        Intrinsics.checkNotNullParameter((Object)msg, (String)"msg");
        MigrationRescue.setDiagnosticLog(string2);
    }

    public static String getSyncDiagnosticLog() {
        return MigrationRescue.INSTANCE.getSyncDiagnosticLog();
    }

    public static void setSyncDiagnosticLog(String msg) {
        String string2;
        Intrinsics.checkNotNullParameter((Object)msg, (String)"msg");
        MigrationRescue.setSyncDiagnosticLog(string2);
    }

    public static void clear() {
        MigrationRescue.INSTANCE.clear();
    }
}

