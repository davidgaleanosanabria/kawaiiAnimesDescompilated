/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.data.session;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011H\u00d6\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b\u00ca\u0001\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0013"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/session/SavedAccount;", "", "email", "", "displayName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getEmail", "()Ljava/lang/String;", "getDisplayName", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class SavedAccount {
    private final String email;
    private final String displayName;
    @JvmField
    public static final int $stable;

    /*
     * WARNING - void declaration
     */
    public SavedAccount(String email, String displayName) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        Intrinsics.checkNotNullParameter((Object)displayName, (String)"displayName");
        this.email = var1_1;
        this.displayName = var2_2;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    private String component1() {
        return this.email;
    }

    private String component2() {
        return this.displayName;
    }

    /*
     * WARNING - void declaration
     */
    private static SavedAccount copy(String email, String displayName) {
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        Intrinsics.checkNotNullParameter((Object)displayName, (String)"displayName");
        return new SavedAccount(string2, (String)var1_1);
    }

    private static /* synthetic */ SavedAccount copy$default$31d321fc(SavedAccount object, String string2, String string3, int n) {
        if ((n & 1) != 0) {
            string2 = ((SavedAccount)object).email;
        }
        if ((n & 2) != 0) {
            string3 = ((SavedAccount)object).displayName;
        }
        String string4 = string2;
        string2 = string3;
        object = string4;
        Intrinsics.checkNotNullParameter((Object)string4, (String)"email");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"displayName");
        return new SavedAccount((String)object, string2);
    }

    public final String toString() {
        return "SavedAccount(email=" + this.email + ", displayName=" + this.displayName + ")";
    }

    public final int hashCode() {
        int n = this.email.hashCode();
        n = n * 31 + this.displayName.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        SavedAccount savedAccount;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SavedAccount)) {
            return false;
        }
        savedAccount = savedAccount;
        if (!Intrinsics.areEqual((Object)this.email, (Object)savedAccount.email)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.displayName, (Object)savedAccount.displayName);
    }
}

