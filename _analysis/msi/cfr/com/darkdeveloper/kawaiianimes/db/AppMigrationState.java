/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.db;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013H\u00d6\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00ca\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0015"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/AppMigrationState;", "", "id", "", "source", "", "<init>", "(JLjava/lang/String;)V", "getId", "()J", "getSource", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class AppMigrationState {
    private final long id;
    private final String source;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    private AppMigrationState(long id, String source) {
        void var3_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)source, (String)"source");
        this.id = var1_1;
        this.source = var3_2;
    }

    private long getId() {
        return this.id;
    }

    private String getSource() {
        return this.source;
    }

    private long component1() {
        return this.id;
    }

    private String component2() {
        return this.source;
    }

    /*
     * WARNING - void declaration
     */
    private static AppMigrationState copy(long id, String source) {
        void var2_1;
        long l;
        Intrinsics.checkNotNullParameter((Object)source, (String)"source");
        return new AppMigrationState(l, (String)var2_1);
    }

    private static /* synthetic */ AppMigrationState copy$default$61dcf0fa(AppMigrationState object, long l, String string2, int n) {
        if ((n & 1) != 0) {
            l = ((AppMigrationState)object).id;
        }
        if ((n & 2) != 0) {
            string2 = ((AppMigrationState)object).source;
        }
        object = string2;
        long l2 = l;
        Intrinsics.checkNotNullParameter((Object)object, (String)"source");
        return new AppMigrationState(l2, (String)object);
    }

    public final String toString() {
        return "AppMigrationState(id=" + this.id + ", source=" + this.source + ")";
    }

    public final int hashCode() {
        int n = Long.hashCode(this.id);
        n = n * 31 + this.source.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        AppMigrationState appMigrationState;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppMigrationState)) {
            return false;
        }
        appMigrationState = appMigrationState;
        if (this.id != appMigrationState.id) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.source, (Object)appMigrationState.source);
    }
}

