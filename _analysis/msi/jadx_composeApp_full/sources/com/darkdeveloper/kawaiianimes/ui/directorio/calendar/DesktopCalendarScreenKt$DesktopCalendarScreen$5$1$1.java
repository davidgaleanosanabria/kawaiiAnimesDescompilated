package com.darkdeveloper.kawaiianimes.ui.directorio.calendar;

import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.MutableState;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.ui.browse.GridRevealKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DesktopCalendarScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/directorio/calendar/DesktopCalendarScreenKt$DesktopCalendarScreen$5$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "DesktopCalendarScreen.kt", l = {83}, nl = {84}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.directorio.calendar.DesktopCalendarScreenKt$DesktopCalendarScreen$5$1$1", v = 2)
final class DesktopCalendarScreenKt$DesktopCalendarScreen$5$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ List<Anime> $animes;
    private /* synthetic */ LazyGridState $gridState;
    private /* synthetic */ int $focusedIndex;
    private /* synthetic */ int $columns;
    private /* synthetic */ int $revealMargin;
    private /* synthetic */ MutableState<CalendarZone> $zone$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopCalendarScreenKt$DesktopCalendarScreen$5$1$1(List<Anime> list, LazyGridState $gridState, int $focusedIndex, int $columns, int $revealMargin, MutableState<CalendarZone> mutableState, Continuation<? super DesktopCalendarScreenKt$DesktopCalendarScreen$5$1$1> continuation) {
        super(2, continuation);
        this.$animes = list;
        this.$gridState = $gridState;
        this.$focusedIndex = $focusedIndex;
        this.$columns = $columns;
        this.$revealMargin = $revealMargin;
        this.$zone$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new DesktopCalendarScreenKt$DesktopCalendarScreen$5$1$1(this.$animes, this.$gridState, this.$focusedIndex, this.$columns, this.$revealMargin, this.$zone$delegate, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (DesktopCalendarScreenKt.DesktopCalendarScreen$lambda$11(this.$zone$delegate) == CalendarZone.Grid) {
                    if (!this.$animes.isEmpty()) {
                        this.label = 1;
                        if (GridRevealKt.revealItem(this.$gridState, this.$focusedIndex, this.$columns, this.$revealMargin, (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
