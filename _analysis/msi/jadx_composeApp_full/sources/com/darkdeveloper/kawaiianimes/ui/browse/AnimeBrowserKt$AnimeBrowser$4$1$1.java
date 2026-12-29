package com.darkdeveloper.kawaiianimes.ui.browse;

import androidx.compose.runtime.MutableIntState;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AnimeBrowser.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/browse/AnimeBrowserKt$AnimeBrowser$4$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "AnimeBrowser.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.browse.AnimeBrowserKt$AnimeBrowser$4$1$1", v = 2)
final class AnimeBrowserKt$AnimeBrowser$4$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ List<Anime> $results;
    private /* synthetic */ MutableIntState $focusedIndex$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AnimeBrowserKt$AnimeBrowser$4$1$1(List<Anime> list, MutableIntState $focusedIndex$delegate, Continuation<? super AnimeBrowserKt$AnimeBrowser$4$1$1> continuation) {
        super(2, continuation);
        this.$results = list;
        this.$focusedIndex$delegate = $focusedIndex$delegate;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new AnimeBrowserKt$AnimeBrowser$4$1$1(this.$results, this.$focusedIndex$delegate, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        this.$focusedIndex$delegate.setIntValue(RangesKt.coerceIn(AnimeBrowserKt.AnimeBrowser$lambda$10(this.$focusedIndex$delegate), 0, RangesKt.coerceAtLeast(this.$results.size() - 1, 0)));
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
