package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProfileViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/EditState.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rÊ\u0001\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0018"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/profile/EditState;", "", "isEditing", "", "isLoading", "avatarLoading", "error", "", "<init>", "(ZZZLjava/lang/String;)V", "()Z", "getAvatarLoading", "getError", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class EditState {
    private final boolean isEditing;
    private final boolean isLoading;
    private final boolean avatarLoading;
    private final String error;

    @JvmField
    public static final int $stable = 0;

    private boolean component1() {
        return this.isEditing;
    }

    private boolean component2() {
        return this.isLoading;
    }

    private boolean component3() {
        return this.avatarLoading;
    }

    private String component4() {
        return this.error;
    }

    private static EditState copy(boolean isEditing, boolean isLoading, boolean avatarLoading, String error) {
        return new EditState(isEditing, isLoading, avatarLoading, error);
    }

    public final String toString() {
        return "EditState(isEditing=" + this.isEditing + ", isLoading=" + this.isLoading + ", avatarLoading=" + this.avatarLoading + ", error=" + this.error + ")";
    }

    public final int hashCode() {
        return (((((Boolean.hashCode(this.isEditing) * 31) + Boolean.hashCode(this.isLoading)) * 31) + Boolean.hashCode(this.avatarLoading)) * 31) + (this.error == null ? 0 : this.error.hashCode());
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EditState)) {
            return false;
        }
        EditState editState = (EditState) other;
        return this.isEditing == editState.isEditing && this.isLoading == editState.isLoading && this.avatarLoading == editState.avatarLoading && Intrinsics.areEqual(this.error, editState.error);
    }

    public EditState() {
        this(false, false, false, null, 15);
    }

    private EditState(boolean isEditing, boolean isLoading, boolean avatarLoading, String error) {
        this.isEditing = isEditing;
        this.isLoading = isLoading;
        this.avatarLoading = avatarLoading;
        this.error = error;
    }

    public /* synthetic */ EditState(boolean z, boolean z2, boolean z3, String str, int i) {
        this(false, false, false, null);
    }

    public final boolean isEditing() {
        return this.isEditing;
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public final boolean getAvatarLoading() {
        return this.avatarLoading;
    }

    public final String getError() {
        return this.error;
    }

    public static /* synthetic */ EditState copy$default$7ee5c004(EditState editState, boolean z, boolean z2, boolean z3, String str, int i) {
        if ((i & 1) != 0) {
            z = editState.isEditing;
        }
        if ((i & 2) != 0) {
            z2 = editState.isLoading;
        }
        if ((i & 4) != 0) {
            z3 = editState.avatarLoading;
        }
        if ((i & 8) != 0) {
            str = editState.error;
        }
        return new EditState(z, z2, z3, str);
    }
}
