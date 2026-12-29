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
package com.darkdeveloper.kawaiianimes.ui.downloads;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001BO\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\f\u00ca\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0011"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/downloads/HeroActions;", "", "onBack", "Lkotlin/Function0;", "", "onPauseAll", "onResumeAll", "onDeleteAll", "onDeleteWatched", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getOnBack", "()Lkotlin/jvm/functions/Function0;", "getOnPauseAll", "getOnResumeAll", "getOnDeleteAll", "getOnDeleteWatched", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class HeroActions {
    private final Function0<Unit> onBack;
    private final Function0<Unit> onPauseAll;
    private final Function0<Unit> onResumeAll;
    private final Function0<Unit> onDeleteAll;
    private final Function0<Unit> onDeleteWatched;
    @JvmField
    public static final int $stable;

    /*
     * WARNING - void declaration
     */
    public HeroActions(Function0<Unit> onBack, Function0<Unit> onPauseAll, Function0<Unit> onResumeAll, Function0<Unit> onDeleteAll, Function0<Unit> onDeleteWatched) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(onBack, (String)"onBack");
        Intrinsics.checkNotNullParameter(onPauseAll, (String)"onPauseAll");
        Intrinsics.checkNotNullParameter(onResumeAll, (String)"onResumeAll");
        Intrinsics.checkNotNullParameter(onDeleteAll, (String)"onDeleteAll");
        Intrinsics.checkNotNullParameter(onDeleteWatched, (String)"onDeleteWatched");
        this.onBack = var1_1;
        this.onPauseAll = var2_2;
        this.onResumeAll = var3_3;
        this.onDeleteAll = onDeleteAll;
        this.onDeleteWatched = onDeleteWatched;
    }

    private /* synthetic */ HeroActions(Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, int n) {
        if ((n & 0x10) != 0) {
            function05 = HeroActions::_init_$lambda$0;
        }
        this((Function0<Unit>)function0, (Function0<Unit>)function02, (Function0<Unit>)function03, (Function0<Unit>)function04, (Function0<Unit>)function05);
    }

    public final Function0<Unit> getOnBack() {
        return this.onBack;
    }

    public final Function0<Unit> getOnPauseAll() {
        return this.onPauseAll;
    }

    public final Function0<Unit> getOnResumeAll() {
        return this.onResumeAll;
    }

    public final Function0<Unit> getOnDeleteAll() {
        return this.onDeleteAll;
    }

    public final Function0<Unit> getOnDeleteWatched() {
        return this.onDeleteWatched;
    }

    private static final Unit _init_$lambda$0() {
        return Unit.INSTANCE;
    }
}

