package com.darkdeveloper.kawaiianimes.ui.debug;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DebugSyncViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/debug/DebugSyncState.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bÊ\u0001\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0016"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/debug/DebugSyncState;", "", "isSyncing", "", "error", "", "log", "<init>", "(ZLjava/lang/String;Ljava/lang/String;)V", "()Z", "getError", "()Ljava/lang/String;", "getLog", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class DebugSyncState {
    private final boolean isSyncing;
    private final String error;
    private final String log;

    @JvmField
    private static int $stable;

    private boolean component1() {
        return this.isSyncing;
    }

    private String component2() {
        return this.error;
    }

    private String component3() {
        return this.log;
    }

    public static DebugSyncState copy(boolean isSyncing, String error, String log) {
        Intrinsics.checkNotNullParameter(log, "log");
        return new DebugSyncState(isSyncing, error, log);
    }

    public static /* synthetic */ DebugSyncState copy$default$528316a(DebugSyncState debugSyncState, boolean z, String str, String str2, int i) {
        if ((i & 1) != 0) {
            z = debugSyncState.isSyncing;
        }
        if ((i & 2) != 0) {
            str = debugSyncState.error;
        }
        if ((i & 4) != 0) {
            str2 = debugSyncState.log;
        }
        return copy(z, str, str2);
    }

    public final String toString() {
        return "DebugSyncState(isSyncing=" + this.isSyncing + ", error=" + this.error + ", log=" + this.log + ")";
    }

    public final int hashCode() {
        return (((Boolean.hashCode(this.isSyncing) * 31) + (this.error == null ? 0 : this.error.hashCode())) * 31) + this.log.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DebugSyncState)) {
            return false;
        }
        DebugSyncState debugSyncState = (DebugSyncState) other;
        return this.isSyncing == debugSyncState.isSyncing && Intrinsics.areEqual(this.error, debugSyncState.error) && Intrinsics.areEqual(this.log, debugSyncState.log);
    }

    public DebugSyncState() {
        this(false, null, null, 7);
    }

    private DebugSyncState(boolean isSyncing, String error, String log) {
        Intrinsics.checkNotNullParameter(log, "log");
        this.isSyncing = isSyncing;
        this.error = error;
        this.log = log;
    }

    public final boolean isSyncing() {
        return this.isSyncing;
    }

    private String getError() {
        return this.error;
    }

    public /* synthetic */ DebugSyncState(boolean z, String str, String str2, int i) {
        this(false, null, "");
    }

    public final String getLog() {
        return this.log;
    }
}
