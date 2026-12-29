package com.darkdeveloper.kawaiianimes.data.repository;

import com.darkdeveloper.kawaiianimes.data.remote.api.SessionRejections;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: AuthRepositoryImpl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/AuthRepositoryImpl$1$1$emit$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
@DebugMetadata(f = "AuthRepositoryImpl.kt", l = {89, 91}, nl = {89, 91}, i = {0, 0, 1, 1, 1}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"}, n = {"rejection", "$this$emit_u24lambda_u240", "rejection", "session", "$this$emit_u24lambda_u241"}, m = "emit", c = "com.darkdeveloper.kawaiianimes.data.repository.AuthRepositoryImpl$1$1", v = 2)
final class AuthRepositoryImpl$1$1$emit$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    /* synthetic */ Object result;
    private /* synthetic */ AuthRepositoryImpl.AnonymousClass1.C00101<T> this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    AuthRepositoryImpl$1$1$emit$1(AuthRepositoryImpl.AnonymousClass1.C00101<? super T> c00101, Continuation<? super AuthRepositoryImpl$1$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = c00101;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((SessionRejections.Rejection) null, (Continuation<? super Unit>) this);
    }
}
