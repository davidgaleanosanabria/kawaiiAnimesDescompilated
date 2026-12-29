package com.darkdeveloper.kawaiianimes.db;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppMigrationState.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/AppMigrationState.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0015"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/AppMigrationState;", "", "id", "", "source", "", "<init>", "(JLjava/lang/String;)V", "getId", "()J", "getSource", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class AppMigrationState {
    private final long id;
    private final String source;

    @JvmField
    private static int $stable;

    private long component1() {
        return this.id;
    }

    private String component2() {
        return this.source;
    }

    private static AppMigrationState copy(long id, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return new AppMigrationState(id, source);
    }

    public final String toString() {
        long j = this.id;
        String str = this.source;
        return "AppMigrationState(id=" + j + ", source=" + j + ")";
    }

    public final int hashCode() {
        return (Long.hashCode(this.id) * 31) + this.source.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppMigrationState)) {
            return false;
        }
        AppMigrationState appMigrationState = (AppMigrationState) other;
        return this.id == appMigrationState.id && Intrinsics.areEqual(this.source, appMigrationState.source);
    }

    private AppMigrationState(long id, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.id = id;
        this.source = source;
    }

    private long getId() {
        return this.id;
    }

    private String getSource() {
        return this.source;
    }

    private static /* synthetic */ AppMigrationState copy$default$61dcf0fa(AppMigrationState appMigrationState, long j, String str, int i) {
        if ((i & 1) != 0) {
            j = appMigrationState.id;
        }
        if ((i & 2) != 0) {
            str = appMigrationState.source;
        }
        String str2 = str;
        Intrinsics.checkNotNullParameter(str2, "source");
        return new AppMigrationState(j, str2);
    }
}
