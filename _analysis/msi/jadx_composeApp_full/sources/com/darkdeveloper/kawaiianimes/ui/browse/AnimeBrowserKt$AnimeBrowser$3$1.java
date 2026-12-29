package com.darkdeveloper.kawaiianimes.ui.browse;

import androidx.compose.runtime.MutableIntState;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AnimeBrowser.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/browse/AnimeBrowserKt$AnimeBrowser$3$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "AnimeBrowser.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.browse.AnimeBrowserKt$AnimeBrowser$3$1", v = 2)
final class AnimeBrowserKt$AnimeBrowser$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ boolean $toolbarOpen;
    private /* synthetic */ List<Integer> $controls;
    private /* synthetic */ MutableIntState $toolbarIndex$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AnimeBrowserKt$AnimeBrowser$3$1(boolean $toolbarOpen, List<Integer> list, MutableIntState $toolbarIndex$delegate, Continuation<? super AnimeBrowserKt$AnimeBrowser$3$1> continuation) {
        super(2, continuation);
        this.$toolbarOpen = $toolbarOpen;
        this.$controls = list;
        this.$toolbarIndex$delegate = $toolbarIndex$delegate;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new AnimeBrowserKt$AnimeBrowser$3$1(this.$toolbarOpen, this.$controls, this.$toolbarIndex$delegate, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        if (this.$toolbarOpen && !this.$controls.contains(Boxing.boxInt(AnimeBrowserKt.AnimeBrowser$lambda$7(this.$toolbarIndex$delegate)))) {
            this.$toolbarIndex$delegate.setIntValue(1);
        }
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
