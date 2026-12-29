package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PasswordStrength.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/PasswordCheck.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fÊ\u0001\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/auth/PasswordCheck;", "", "label", "", "met", "", "required", "<init>", "(Ljava/lang/String;ZZ)V", "getLabel", "()Ljava/lang/String;", "getMet", "()Z", "getRequired", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class PasswordCheck {
    private final String label;
    private final boolean met;
    private final boolean required;

    @JvmField
    public static final int $stable = 0;

    private String component1() {
        return this.label;
    }

    private boolean component2() {
        return this.met;
    }

    private boolean component3() {
        return this.required;
    }

    private static PasswordCheck copy(String label, boolean met, boolean required) {
        Intrinsics.checkNotNullParameter(label, "label");
        return new PasswordCheck(label, met, required);
    }

    public final String toString() {
        return "PasswordCheck(label=" + this.label + ", met=" + this.met + ", required=" + this.required + ")";
    }

    public final int hashCode() {
        return (((this.label.hashCode() * 31) + Boolean.hashCode(this.met)) * 31) + Boolean.hashCode(this.required);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PasswordCheck)) {
            return false;
        }
        PasswordCheck passwordCheck = (PasswordCheck) other;
        return Intrinsics.areEqual(this.label, passwordCheck.label) && this.met == passwordCheck.met && this.required == passwordCheck.required;
    }

    public PasswordCheck(String label, boolean met, boolean required) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.label = label;
        this.met = met;
        this.required = required;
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

    private static /* synthetic */ PasswordCheck copy$default$164fa200(PasswordCheck passwordCheck, String str, boolean z, boolean z2, int i) {
        if ((i & 1) != 0) {
            str = passwordCheck.label;
        }
        if ((i & 2) != 0) {
            z = passwordCheck.met;
        }
        if ((i & 4) != 0) {
            z2 = passwordCheck.required;
        }
        String str2 = str;
        Intrinsics.checkNotNullParameter(str2, "label");
        return new PasswordCheck(str2, z, z2);
    }
}
