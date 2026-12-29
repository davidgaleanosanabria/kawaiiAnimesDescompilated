package com.darkdeveloper.kawaiianimes;

import com.darkdeveloper.kawaiianimes.data.update.UpdateInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: App.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/StartupRuntimeState.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/StartupRuntimeState;", "", "updateInfo", "Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInfo;", "updateChecked", "", "sessionReady", "<init>", "(Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInfo;ZZ)V", "getUpdateInfo", "()Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInfo;", "getUpdateChecked", "()Z", "getSessionReady", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp"})
final /* data */ class StartupRuntimeState {
    private final UpdateInfo updateInfo;
    private final boolean updateChecked;
    private final boolean sessionReady;

    public final String toString() {
        return "StartupRuntimeState(updateInfo=" + this.updateInfo + ", updateChecked=" + this.updateChecked + ", sessionReady=" + this.sessionReady + ")";
    }

    public final int hashCode() {
        return ((((this.updateInfo == null ? 0 : this.updateInfo.hashCode()) * 31) + Boolean.hashCode(this.updateChecked)) * 31) + Boolean.hashCode(this.sessionReady);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StartupRuntimeState)) {
            return false;
        }
        StartupRuntimeState startupRuntimeState = (StartupRuntimeState) other;
        return Intrinsics.areEqual(this.updateInfo, startupRuntimeState.updateInfo) && this.updateChecked == startupRuntimeState.updateChecked && this.sessionReady == startupRuntimeState.sessionReady;
    }

    public StartupRuntimeState() {
        this(null, false, false, 7);
    }

    public StartupRuntimeState(UpdateInfo updateInfo, boolean updateChecked, boolean sessionReady) {
        this.updateInfo = updateInfo;
        this.updateChecked = updateChecked;
        this.sessionReady = sessionReady;
    }

    public /* synthetic */ StartupRuntimeState(UpdateInfo updateInfo, boolean z, boolean z2, int i) {
        this(null, false, false);
    }

    public final UpdateInfo getUpdateInfo() {
        return this.updateInfo;
    }

    public final boolean getUpdateChecked() {
        return this.updateChecked;
    }

    public final boolean getSessionReady() {
        return this.sessionReady;
    }
}
