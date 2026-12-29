package com.darkdeveloper.kawaiianimes.ui.downloads;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DownloadsHero.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/HeroActions.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001BO\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fÊ\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0011"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/downloads/HeroActions;", "", "onBack", "Lkotlin/Function0;", "", "onPauseAll", "onResumeAll", "onDeleteAll", "onDeleteWatched", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getOnBack", "()Lkotlin/jvm/functions/Function0;", "getOnPauseAll", "getOnResumeAll", "getOnDeleteAll", "getOnDeleteWatched", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class HeroActions {
    private final Function0<Unit> onBack;
    private final Function0<Unit> onPauseAll;
    private final Function0<Unit> onResumeAll;
    private final Function0<Unit> onDeleteAll;
    private final Function0<Unit> onDeleteWatched;

    @JvmField
    public static final int $stable = 0;

    public HeroActions(Function0<Unit> function0, Function0<Unit> function1, Function0<Unit> function2, Function0<Unit> function3, Function0<Unit> function4) {
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Intrinsics.checkNotNullParameter(function1, "onPauseAll");
        Intrinsics.checkNotNullParameter(function2, "onResumeAll");
        Intrinsics.checkNotNullParameter(function3, "onDeleteAll");
        Intrinsics.checkNotNullParameter(function4, "onDeleteWatched");
        this.onBack = function0;
        this.onPauseAll = function1;
        this.onResumeAll = function2;
        this.onDeleteAll = function3;
        this.onDeleteWatched = function4;
    }

    private /* synthetic */ HeroActions(Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, int i) {
        this(function0, function1, function2, function3, (i & 16) != 0 ? HeroActions::_init_$lambda$0 : function4);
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
