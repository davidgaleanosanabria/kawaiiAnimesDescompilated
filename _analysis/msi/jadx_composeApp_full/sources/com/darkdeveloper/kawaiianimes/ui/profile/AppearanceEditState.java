package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProfileViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/AppearanceEditState.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0006HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rÊ\u0001\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/profile/AppearanceEditState;", "", "open", "", "saving", "error", "", "<init>", "(ZZLjava/lang/String;)V", "getOpen", "()Z", "getSaving", "getError", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class AppearanceEditState {
    private final boolean open;
    private final boolean saving;
    private final String error;

    @JvmField
    private static int $stable;

    private boolean component1() {
        return this.open;
    }

    private boolean component2() {
        return this.saving;
    }

    private String component3() {
        return this.error;
    }

    private static AppearanceEditState copy(boolean open, boolean saving, String error) {
        return new AppearanceEditState(open, saving, error);
    }

    public final String toString() {
        return "AppearanceEditState(open=" + this.open + ", saving=" + this.saving + ", error=" + this.error + ")";
    }

    public final int hashCode() {
        return (((Boolean.hashCode(this.open) * 31) + Boolean.hashCode(this.saving)) * 31) + (this.error == null ? 0 : this.error.hashCode());
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppearanceEditState)) {
            return false;
        }
        AppearanceEditState appearanceEditState = (AppearanceEditState) other;
        return this.open == appearanceEditState.open && this.saving == appearanceEditState.saving && Intrinsics.areEqual(this.error, appearanceEditState.error);
    }

    public AppearanceEditState() {
        this(false, false, null, 7);
    }

    private AppearanceEditState(boolean open, boolean saving, String error) {
        this.open = open;
        this.saving = saving;
        this.error = error;
    }

    public /* synthetic */ AppearanceEditState(boolean z, boolean z2, String str, int i) {
        this((i & 1) != 0 ? false : z, false, null);
    }

    public final boolean getOpen() {
        return this.open;
    }

    public final boolean getSaving() {
        return this.saving;
    }

    public final String getError() {
        return this.error;
    }

    public static /* synthetic */ AppearanceEditState copy$default$c7a2e3a(AppearanceEditState appearanceEditState, boolean z, boolean z2, String str, int i) {
        return new AppearanceEditState(appearanceEditState.open, z2, str);
    }
}
