package com.darkdeveloper.kawaiianimes.data.repository;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AuthRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$renewPremiumForSession$request$1$3.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "AuthRepositoryImpl.kt", l = {325}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$renewPremiumForSession$request$1$3", v = 2)
final class AuthRepositoryImpl$renewPremiumForSession$request$1$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends String>>, Object> {
    private int label;
    private /* synthetic */ AuthRepositoryImpl this$0;
    private /* synthetic */ AuthRepositoryImpl.SessionSnapshot $session;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AuthRepositoryImpl$renewPremiumForSession$request$1$3(AuthRepositoryImpl $receiver, AuthRepositoryImpl.SessionSnapshot $session, Continuation<? super AuthRepositoryImpl$renewPremiumForSession$request$1$3> continuation) {
        super(2, continuation);
        this.this$0 = $receiver;
        this.$session = $session;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new AuthRepositoryImpl$renewPremiumForSession$request$1$3(this.this$0, this.$session, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Result<String>> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object objM247renewPremiumIfNeededgIAlus;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                objM247renewPremiumIfNeededgIAlus = this.this$0.m247renewPremiumIfNeededgIAlus(this.$session, (Continuation) this);
                if (objM247renewPremiumIfNeededgIAlus == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objM247renewPremiumIfNeededgIAlus = ((Result) $result).unbox-impl();
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Result.box-impl(objM247renewPremiumIfNeededgIAlus);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
