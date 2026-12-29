package com.darkdeveloper.kawaiianimes.ui.search;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DesktopSearchScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/DesktopSearchScreenKt$DesktopSearchScreen$3$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "DesktopSearchScreen.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.search.DesktopSearchScreenKt$DesktopSearchScreen$3$1", v = 2)
final class DesktopSearchScreenKt$DesktopSearchScreen$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ MutableState<SearchZone> $zone$delegate;
    private /* synthetic */ MutableState<String> $focusedKey$delegate;
    private /* synthetic */ MutableIntState $filterIndex$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopSearchScreenKt$DesktopSearchScreen$3$1(MutableState<SearchZone> mutableState, MutableState<String> mutableState2, MutableIntState $filterIndex$delegate, Continuation<? super DesktopSearchScreenKt$DesktopSearchScreen$3$1> continuation) {
        super(2, continuation);
        this.$zone$delegate = mutableState;
        this.$focusedKey$delegate = mutableState2;
        this.$filterIndex$delegate = $filterIndex$delegate;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new DesktopSearchScreenKt$DesktopSearchScreen$3$1(this.$zone$delegate, this.$focusedKey$delegate, this.$filterIndex$delegate, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        SearchMemoryKt.getDefaultSearchMemory().put(DesktopSearchScreenKt.DesktopSearchScreen$lambda$2(this.$zone$delegate), DesktopSearchScreenKt.DesktopSearchScreen$lambda$5(this.$focusedKey$delegate), DesktopSearchScreenKt.DesktopSearchScreen$lambda$8(this.$filterIndex$delegate));
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
