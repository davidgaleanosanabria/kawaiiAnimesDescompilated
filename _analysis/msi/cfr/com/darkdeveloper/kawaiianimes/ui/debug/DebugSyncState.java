/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.debug;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0005H\u00c6\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014H\u00d6\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b\u00ca\u0001\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0016"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/debug/DebugSyncState;", "", "isSyncing", "", "error", "", "log", "<init>", "(ZLjava/lang/String;Ljava/lang/String;)V", "()Z", "getError", "()Ljava/lang/String;", "getLog", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class DebugSyncState {
    private final boolean isSyncing;
    private final String error;
    private final String log;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    private DebugSyncState(boolean isSyncing, String error, String log) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)log, (String)"log");
        this.isSyncing = var1_1;
        this.error = var2_2;
        this.log = var3_3;
    }

    public /* synthetic */ DebugSyncState(boolean bl, String string2, String string3, int n) {
        string3 = "";
        this(false, null, string3);
    }

    public final boolean isSyncing() {
        return this.isSyncing;
    }

    private String getError() {
        return this.error;
    }

    public final String getLog() {
        return this.log;
    }

    private boolean component1() {
        return this.isSyncing;
    }

    private String component2() {
        return this.error;
    }

    private String component3() {
        return this.log;
    }

    /*
     * WARNING - void declaration
     */
    public static DebugSyncState copy(boolean isSyncing, String error, String log) {
        void var2_2;
        void var1_1;
        boolean bl;
        Intrinsics.checkNotNullParameter((Object)log, (String)"log");
        return new DebugSyncState(bl, (String)var1_1, (String)var2_2);
    }

    public static /* synthetic */ DebugSyncState copy$default$528316a(DebugSyncState debugSyncState, boolean bl, String string2, String string3, int n) {
        if ((n & 1) != 0) {
            bl = debugSyncState.isSyncing;
        }
        if ((n & 2) != 0) {
            string2 = debugSyncState.error;
        }
        if ((n & 4) != 0) {
            string3 = debugSyncState.log;
        }
        return DebugSyncState.copy(bl, string2, string3);
    }

    public final String toString() {
        return "DebugSyncState(isSyncing=" + this.isSyncing + ", error=" + this.error + ", log=" + this.log + ")";
    }

    public final int hashCode() {
        int n = Boolean.hashCode(this.isSyncing);
        n = n * 31 + (this.error == null ? 0 : this.error.hashCode());
        n = n * 31 + this.log.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        DebugSyncState debugSyncState;
        if (this == other) {
            return true;
        }
        if (!(other instanceof DebugSyncState)) {
            return false;
        }
        debugSyncState = debugSyncState;
        if (this.isSyncing != debugSyncState.isSyncing) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.error, (Object)debugSyncState.error)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.log, (Object)debugSyncState.log);
    }

    public DebugSyncState() {
        this(false, null, null, 7);
    }
}

