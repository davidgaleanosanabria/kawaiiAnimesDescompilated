package com.darkdeveloper.kawaiianimes.di;

import com.darkdeveloper.kawaiianimes.data.ads.ChristmasGiftResponse;
import com.darkdeveloper.kawaiianimes.data.remote.api.KawaiiApiService;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: SharedModules.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/di/SharedModulesKt$networkModule$1$6$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class SharedModulesKt$networkModule$1$6$1 extends FunctionReferenceImpl implements SuspendFunction, Function1<Continuation<? super ChristmasGiftResponse>, Object> {
    SharedModulesKt$networkModule$1$6$1(Object receiver0) {
        super(1, receiver0, KawaiiApiService.class, "christmasGift", "christmasGift(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    private Object invoke(Continuation<? super ChristmasGiftResponse> continuation) {
        return ((KawaiiApiService) ((CallableReference) this).receiver).christmasGift(continuation);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object $completion) {
        return ((KawaiiApiService) ((CallableReference) this).receiver).christmasGift((Continuation) $completion);
    }
}
