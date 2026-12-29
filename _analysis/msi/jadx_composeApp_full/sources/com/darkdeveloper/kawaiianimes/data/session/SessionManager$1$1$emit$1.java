package com.darkdeveloper.kawaiianimes.data.session;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: SessionManager.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/session/SessionManager$1$1$emit$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
@DebugMetadata(f = "SessionManager.kt", l = {141, 145}, nl = {142, 147}, i = {0, 1}, s = {"L$0", "L$0"}, n = {"it", "it"}, m = "emit", c = "com.darkdeveloper.kawaiianimes.data.session.SessionManager$1$1", v = 2)
final class SessionManager$1$1$emit$1 extends ContinuationImpl {
    Object L$0;
    /* synthetic */ Object result;
    private /* synthetic */ SessionManager.AnonymousClass1.C00151<T> this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    SessionManager$1$1$emit$1(SessionManager.AnonymousClass1.C00151<? super T> c00151, Continuation<? super SessionManager$1$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = c00151;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((Throwable) null, (Continuation<? super Unit>) this);
    }
}
