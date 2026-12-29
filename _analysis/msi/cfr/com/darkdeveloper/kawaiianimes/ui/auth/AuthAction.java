/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014H\u00d6\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00ca\u0001\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0016"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/auth/AuthAction;", "", "label", "", "onClick", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getLabel", "()Ljava/lang/String;", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class AuthAction {
    private final String label;
    private final Function0<Unit> onClick;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public AuthAction(String label, Function0<Unit> onClick) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)label, (String)"label");
        Intrinsics.checkNotNullParameter(onClick, (String)"onClick");
        this.label = var1_1;
        this.onClick = var2_2;
    }

    public final String getLabel() {
        return this.label;
    }

    public final Function0<Unit> getOnClick() {
        return this.onClick;
    }

    private String component1() {
        return this.label;
    }

    private Function0<Unit> component2() {
        return this.onClick;
    }

    /*
     * WARNING - void declaration
     */
    private static AuthAction copy(String label, Function0<Unit> onClick) {
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)label, (String)"label");
        Intrinsics.checkNotNullParameter(onClick, (String)"onClick");
        return new AuthAction(string2, (Function0<Unit>)var1_1);
    }

    private static /* synthetic */ AuthAction copy$default$221a33f3(AuthAction function0, String function02, Function0 function03, int n) {
        if ((n & 1) != 0) {
            function02 = function0.label;
        }
        if ((n & 2) != 0) {
            function03 = function0.onClick;
        }
        Function0<Unit> function04 = function02;
        function02 = function03;
        function0 = function04;
        Intrinsics.checkNotNullParameter(function04, (String)"label");
        Intrinsics.checkNotNullParameter(function02, (String)"onClick");
        return new AuthAction((String)function0, function02);
    }

    public final String toString() {
        return "AuthAction(label=" + this.label + ", onClick=" + this.onClick + ")";
    }

    public final int hashCode() {
        int n = this.label.hashCode();
        n = n * 31 + this.onClick.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        AuthAction authAction;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AuthAction)) {
            return false;
        }
        authAction = authAction;
        if (!Intrinsics.areEqual((Object)this.label, (Object)authAction.label)) {
            return false;
        }
        return Intrinsics.areEqual(this.onClick, authAction.onClick);
    }
}

