package com.darkdeveloper.kawaiianimes;

import com.darkdeveloper.kawaiianimes.domain.service.FirebaseService;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: App.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/AppKt$rememberStartupRuntimeState$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "App.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.AppKt$rememberStartupRuntimeState$1$1", v = 2)
final class AppKt$rememberStartupRuntimeState$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ FirebaseService $firebaseService;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppKt$rememberStartupRuntimeState$1$1(FirebaseService $firebaseService, Continuation<? super AppKt$rememberStartupRuntimeState$1$1> continuation) {
        super(2, continuation);
        this.$firebaseService = $firebaseService;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new AppKt$rememberStartupRuntimeState$1$1(this.$firebaseService, continuation);
    }

    public final Object invokeSuspend(Object $result) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        FirebaseService firebaseService = this.$firebaseService;
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
