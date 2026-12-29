package com.darkdeveloper.kawaiianimes.data.session;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SavedAccountsManager.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/session/SavedAccount.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bÊ\u0001\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0013"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/session/SavedAccount;", "", "email", "", "displayName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getEmail", "()Ljava/lang/String;", "getDisplayName", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class SavedAccount {
    private final String email;
    private final String displayName;

    @JvmField
    public static final int $stable = 0;

    private String component1() {
        return this.email;
    }

    private String component2() {
        return this.displayName;
    }

    private static SavedAccount copy(String email, String displayName) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        return new SavedAccount(email, displayName);
    }

    public final String toString() {
        return "SavedAccount(email=" + this.email + ", displayName=" + this.displayName + ")";
    }

    public final int hashCode() {
        return (this.email.hashCode() * 31) + this.displayName.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SavedAccount)) {
            return false;
        }
        SavedAccount savedAccount = (SavedAccount) other;
        return Intrinsics.areEqual(this.email, savedAccount.email) && Intrinsics.areEqual(this.displayName, savedAccount.displayName);
    }

    public SavedAccount(String email, String displayName) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        this.email = email;
        this.displayName = displayName;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    private static /* synthetic */ SavedAccount copy$default$31d321fc(SavedAccount savedAccount, String str, String str2, int i) {
        if ((i & 1) != 0) {
            str = savedAccount.email;
        }
        if ((i & 2) != 0) {
            str2 = savedAccount.displayName;
        }
        String str3 = str;
        String str4 = str2;
        Intrinsics.checkNotNullParameter(str3, "email");
        Intrinsics.checkNotNullParameter(str4, "displayName");
        return new SavedAccount(str3, str4);
    }
}
