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
package com.darkdeveloper.kawaiianimes.ui.search;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n\u00ca\u0001\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\r"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/search/FieldKeys;", "", "onEscape", "Lkotlin/Function0;", "", "onDown", "onEnter", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getOnEscape", "()Lkotlin/jvm/functions/Function0;", "getOnDown", "getOnEnter", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class FieldKeys {
    private final Function0<Unit> onEscape;
    private final Function0<Unit> onDown;
    private final Function0<Unit> onEnter;
    @JvmField
    public static final int $stable;

    /*
     * WARNING - void declaration
     */
    public FieldKeys(Function0<Unit> onEscape, Function0<Unit> onDown, Function0<Unit> onEnter) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(onEscape, (String)"onEscape");
        Intrinsics.checkNotNullParameter(onDown, (String)"onDown");
        Intrinsics.checkNotNullParameter(onEnter, (String)"onEnter");
        this.onEscape = var1_1;
        this.onDown = var2_2;
        this.onEnter = var3_3;
    }

    public final Function0<Unit> getOnEscape() {
        return this.onEscape;
    }

    public final Function0<Unit> getOnDown() {
        return this.onDown;
    }

    public final Function0<Unit> getOnEnter() {
        return this.onEnter;
    }
}

