/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J3\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001J\u0014\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016H\u00d6\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0007H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00ca\u0001\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0018"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/profile/EditState;", "", "isEditing", "", "isLoading", "avatarLoading", "error", "", "<init>", "(ZZZLjava/lang/String;)V", "()Z", "getAvatarLoading", "getError", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class EditState {
    private final boolean isEditing;
    private final boolean isLoading;
    private final boolean avatarLoading;
    private final String error;
    @JvmField
    public static final int $stable;

    /*
     * WARNING - void declaration
     */
    private EditState(boolean isEditing, boolean isLoading, boolean avatarLoading, String error) {
        void var3_3;
        void var2_2;
        void var1_1;
        this.isEditing = var1_1;
        this.isLoading = var2_2;
        this.avatarLoading = var3_3;
        this.error = error;
    }

    public /* synthetic */ EditState(boolean bl, boolean bl2, boolean bl3, String string2, int n) {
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

    /*
     * WARNING - void declaration
     */
    private static EditState copy(boolean isEditing, boolean isLoading, boolean avatarLoading, String error) {
        void var3_3;
        void var2_2;
        void var1_1;
        boolean bl;
        return new EditState(bl, (boolean)var1_1, (boolean)var2_2, (String)var3_3);
    }

    public static /* synthetic */ EditState copy$default$7ee5c004(EditState editState, boolean bl, boolean bl2, boolean bl3, String string2, int n) {
        if ((n & 1) != 0) {
            bl = editState.isEditing;
        }
        if ((n & 2) != 0) {
            bl2 = editState.isLoading;
        }
        if ((n & 4) != 0) {
            bl3 = editState.avatarLoading;
        }
        if ((n & 8) != 0) {
            string2 = editState.error;
        }
        boolean bl4 = bl;
        boolean bl5 = bl2;
        String string3 = string2;
        bl2 = bl3;
        bl = bl5;
        boolean bl6 = bl4;
        return new EditState(bl6, bl, bl2, string3);
    }

    public final String toString() {
        return "EditState(isEditing=" + this.isEditing + ", isLoading=" + this.isLoading + ", avatarLoading=" + this.avatarLoading + ", error=" + this.error + ")";
    }

    public final int hashCode() {
        int n = Boolean.hashCode(this.isEditing);
        n = n * 31 + Boolean.hashCode(this.isLoading);
        n = n * 31 + Boolean.hashCode(this.avatarLoading);
        n = n * 31 + (this.error == null ? 0 : this.error.hashCode());
        return n;
    }

    public final boolean equals(Object other) {
        EditState editState;
        if (this == other) {
            return true;
        }
        if (!(other instanceof EditState)) {
            return false;
        }
        editState = editState;
        if (this.isEditing != editState.isEditing) {
            return false;
        }
        if (this.isLoading != editState.isLoading) {
            return false;
        }
        if (this.avatarLoading != editState.avatarLoading) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.error, (Object)editState.error);
    }

    public EditState() {
        this(false, false, false, null, 15);
    }
}

