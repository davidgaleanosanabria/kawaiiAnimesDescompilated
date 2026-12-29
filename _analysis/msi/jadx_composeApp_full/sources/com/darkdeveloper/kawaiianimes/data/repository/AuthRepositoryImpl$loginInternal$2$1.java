package com.darkdeveloper.kawaiianimes.data.repository;

import com.darkdeveloper.kawaiianimes.data.remote.dto.AuthResponseDto;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AuthRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$loginInternal$2$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "AuthRepositoryImpl.kt", l = {165, 166}, nl = {165, 167}, i = {0, 0, 1, 1}, s = {"L$0", "L$1", "L$0", "L$1"}, n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240", "$this$launch", "session"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$loginInternal$2$1", v = 2)
@SourceDebugExtension({"SMAP\nAuthRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AuthRepositoryImpl.kt\ncom/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$loginInternal$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,721:1\n1#2:722\n*E\n"})
final class AuthRepositoryImpl$loginInternal$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private Object L$1;
    private int label;
    private /* synthetic */ Object L$0;
    private /* synthetic */ AuthResponseDto $response;
    private /* synthetic */ AuthRepositoryImpl $this_runCatching;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AuthRepositoryImpl$loginInternal$2$1(AuthResponseDto $response, AuthRepositoryImpl $this_runCatching, Continuation<? super AuthRepositoryImpl$loginInternal$2$1> continuation) {
        super(2, continuation);
        this.$response = $response;
        this.$this_runCatching = $this_runCatching;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        Continuation<Unit> authRepositoryImpl$loginInternal$2$1 = new AuthRepositoryImpl$loginInternal$2$1(this.$response, this.$this_runCatching, continuation);
        authRepositoryImpl$loginInternal$2$1.L$0 = value;
        return authRepositoryImpl$loginInternal$2$1;
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x008d  */
    /* JADX WARN: Code duplicated, block: B:18:0x0091  */
    /* JADX WARN: Code duplicated, block: B:21:0x009b  */
    /* JADX WARN: Code duplicated, block: B:22:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:27:0x00d6  */
    public final Object invokeSuspend(Object $result) {
        Object obj;
        Object obj2;
        Object obj3;
        AuthRepositoryImpl.SessionSnapshot session;
        String token;
        Object objCaptureSession;
        CoroutineScope $this$launch = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    AuthRepositoryImpl authRepositoryImpl = this.$this_runCatching;
                    Result.Companion companion = Result.Companion;
                    this.L$0 = SpillingKt.nullOutSpilledVariable($this$launch);
                    this.L$1 = SpillingKt.nullOutSpilledVariable($this$launch);
                    this.label = 1;
                    objCaptureSession = authRepositoryImpl.captureSession(this);
                    if (objCaptureSession == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = Result.constructor-impl((AuthRepositoryImpl.SessionSnapshot) objCaptureSession);
                    obj2 = obj;
                    if (Result.isFailure-impl(obj2)) {
                        obj3 = null;
                    } else {
                        obj3 = obj2;
                    }
                    session = (AuthRepositoryImpl.SessionSnapshot) obj3;
                    if (session != null) {
                        token = session.getToken();
                    } else {
                        token = null;
                    }
                    if (Intrinsics.areEqual(token, this.$response.getToken())) {
                        this.L$0 = SpillingKt.nullOutSpilledVariable($this$launch);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(session);
                        this.label = 2;
                        if (this.$this_runCatching.m246renewPremiumForSessiongIAlus(session, (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objCaptureSession = $result;
                    obj = Result.constructor-impl((AuthRepositoryImpl.SessionSnapshot) objCaptureSession);
                    obj2 = obj;
                    if (Result.isFailure-impl(obj2)) {
                        obj3 = null;
                    } else {
                        obj3 = obj2;
                    }
                    session = (AuthRepositoryImpl.SessionSnapshot) obj3;
                    if (session != null) {
                        token = session.getToken();
                    } else {
                        token = null;
                    }
                    if (Intrinsics.areEqual(token, this.$response.getToken())) {
                        this.L$0 = SpillingKt.nullOutSpilledVariable($this$launch);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(session);
                        this.label = 2;
                        if (this.$this_runCatching.m246renewPremiumForSessiongIAlus(session, (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure($result);
                    ((Result) $result).unbox-impl();
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
