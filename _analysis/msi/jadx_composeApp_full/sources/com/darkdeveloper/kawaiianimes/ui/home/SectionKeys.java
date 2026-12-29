package com.darkdeveloper.kawaiianimes.ui.home;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HomeCarouselSection.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/SectionKeys.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B9\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fÊ\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0011"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/home/SectionKeys;", "", "move", "Lkotlin/Function1;", "", "", "enter", "Lkotlin/Function0;", "atStart", "", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getMove", "()Lkotlin/jvm/functions/Function1;", "getEnter", "()Lkotlin/jvm/functions/Function0;", "getAtStart", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class SectionKeys {
    private final Function1<Integer, Unit> move;
    private final Function0<Unit> enter;
    private final Function0<Boolean> atStart;

    @JvmField
    public static final int $stable = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public SectionKeys(Function1<? super Integer, Unit> function1, Function0<Unit> function0, Function0<Boolean> function2) {
        Intrinsics.checkNotNullParameter(function1, "move");
        Intrinsics.checkNotNullParameter(function0, "enter");
        Intrinsics.checkNotNullParameter(function2, "atStart");
        this.move = function1;
        this.enter = function0;
        this.atStart = function2;
    }

    public /* synthetic */ SectionKeys(Function1 function1, Function0 function0, Function0 function2, int i) {
        this(function1, function0, SectionKeys::_init_$lambda$0);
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
