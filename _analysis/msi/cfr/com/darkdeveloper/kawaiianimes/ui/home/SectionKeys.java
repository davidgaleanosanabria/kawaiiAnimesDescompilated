/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.home;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B9\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0007\u00a2\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f\u00ca\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0011"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/home/SectionKeys;", "", "move", "Lkotlin/Function1;", "", "", "enter", "Lkotlin/Function0;", "atStart", "", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getMove", "()Lkotlin/jvm/functions/Function1;", "getEnter", "()Lkotlin/jvm/functions/Function0;", "getAtStart", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class SectionKeys {
    private final Function1<Integer, Unit> move;
    private final Function0<Unit> enter;
    private final Function0<Boolean> atStart;
    @JvmField
    public static final int $stable;

    /*
     * WARNING - void declaration
     */
    public SectionKeys(Function1<? super Integer, Unit> move2, Function0<Unit> enter, Function0<Boolean> atStart) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(move2, (String)"move");
        Intrinsics.checkNotNullParameter(enter, (String)"enter");
        Intrinsics.checkNotNullParameter(atStart, (String)"atStart");
        this.move = var1_1;
        this.enter = var2_2;
        this.atStart = var3_3;
    }

    public /* synthetic */ SectionKeys(Function1 function1, Function0 function0, Function0 function02, int n) {
        function02 = SectionKeys::_init_$lambda$0;
        this((Function1<? super Integer, Unit>)function1, (Function0<Unit>)function0, (Function0<Boolean>)function02);
    }

    public final Function1<Integer, Unit> getMove() {
        return this.move;
    }

    public final Function0<Unit> getEnter() {
        return this.enter;
    }

    public final Function0<Boolean> getAtStart() {
        return this.atStart;
    }

    private static final boolean _init_$lambda$0() {
        return false;
    }
}

