package com.darkdeveloper.kawaiianimes.ui.genres;

import androidx.compose.foundation.lazy.grid.LazyGridState;
import com.darkdeveloper.kawaiianimes.ui.browse.GridRevealKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DesktopGenresScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/genres/DesktopGenresScreenKt$GenresContent$2$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "DesktopGenresScreen.kt", l = {108}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.genres.DesktopGenresScreenKt$GenresContent$2$1$1", v = 2)
final class DesktopGenresScreenKt$GenresContent$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ LazyGridState $gridState;
    private /* synthetic */ int $focusedIndex;
    private /* synthetic */ int $columns;
    private /* synthetic */ int $revealMargin;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopGenresScreenKt$GenresContent$2$1$1(LazyGridState $gridState, int $focusedIndex, int $columns, int $revealMargin, Continuation<? super DesktopGenresScreenKt$GenresContent$2$1$1> continuation) {
        super(2, continuation);
        this.$gridState = $gridState;
        this.$focusedIndex = $focusedIndex;
        this.$columns = $columns;
        this.$revealMargin = $revealMargin;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new DesktopGenresScreenKt$GenresContent$2$1$1(this.$gridState, this.$focusedIndex, this.$columns, this.$revealMargin, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                if (GridRevealKt.revealItem(this.$gridState, this.$focusedIndex, this.$columns, this.$revealMargin, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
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
