/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015H\u00d6\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f\u00ca\u0001\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/auth/PasswordCheck;", "", "label", "", "met", "", "required", "<init>", "(Ljava/lang/String;ZZ)V", "getLabel", "()Ljava/lang/String;", "getMet", "()Z", "getRequired", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class PasswordCheck {
    private final String label;
    private final boolean met;
    private final boolean required;
    @JvmField
    public static final int $stable;

    /*
     * WARNING - void declaration
     */
    public PasswordCheck(String label, boolean met, boolean required) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)label, (String)"label");
        this.label = var1_1;
        this.met = var2_2;
        this.required = var3_3;
    }

    public final String getLabel() {
        return this.label;
    }

    public final boolean getMet() {
        return this.met;
    }

    public final boolean getRequired() {
        return this.required;
    }

    private String component1() {
        return this.label;
    }

    private boolean component2() {
        return this.met;
    }

    private boolean component3() {
        return this.required;
    }

    /*
     * WARNING - void declaration
     */
    private static PasswordCheck copy(String label, boolean met, boolean required) {
        void var2_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)label, (String)"label");
        return new PasswordCheck(string2, (boolean)var1_1, (boolean)var2_2);
    }

    private static /* synthetic */ PasswordCheck copy$default$164fa200(PasswordCheck object, String string2, boolean bl, boolean bl2, int n) {
        if ((n & 1) != 0) {
            string2 = ((PasswordCheck)object).label;
        }
        if ((n & 2) != 0) {
            bl = ((PasswordCheck)object).met;
        }
        if ((n & 4) != 0) {
            bl2 = ((PasswordCheck)object).required;
        }
        boolean bl3 = bl;
        bl = bl2;
        boolean bl4 = bl3;
        object = string2;
        Intrinsics.checkNotNullParameter((Object)object, (String)"label");
        return new PasswordCheck((String)object, bl4, bl);
    }

    public final String toString() {
        return "PasswordCheck(label=" + this.label + ", met=" + this.met + ", required=" + this.required + ")";
    }

    public final int hashCode() {
        int n = this.label.hashCode();
        n = n * 31 + Boolean.hashCode(this.met);
        n = n * 31 + Boolean.hashCode(this.required);
        return n;
    }

    public final boolean equals(Object other) {
        PasswordCheck passwordCheck;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PasswordCheck)) {
            return false;
        }
        passwordCheck = passwordCheck;
        if (!Intrinsics.areEqual((Object)this.label, (Object)passwordCheck.label)) {
            return false;
        }
        if (this.met != passwordCheck.met) {
            return false;
        }
        return this.required == passwordCheck.required;
    }
}

