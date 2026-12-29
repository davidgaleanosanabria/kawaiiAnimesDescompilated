package com.darkdeveloper.kawaiianimes.data.session;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: SessionManager.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/session/SessionManager$validateSessionInternal$initialState$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/darkdeveloper/kawaiianimes/data/session/SessionState;"})
@DebugMetadata(f = "SessionManager.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.session.SessionManager$validateSessionInternal$initialState$1", v = 2)
final class SessionManager$validateSessionInternal$initialState$1 extends SuspendLambda implements Function2<SessionState, Continuation<? super Boolean>, Object> {
    private int label;
    private /* synthetic */ Object L$0;

    SessionManager$validateSessionInternal$initialState$1(Continuation<? super SessionManager$validateSessionInternal$initialState$1> continuation) {
        super(2, continuation);
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        Continuation<Unit> sessionManager$validateSessionInternal$initialState$1 = new SessionManager$validateSessionInternal$initialState$1(continuation);
        sessionManager$validateSessionInternal$initialState$1.L$0 = value;
        return sessionManager$validateSessionInternal$initialState$1;
    }

    private Object invoke(SessionState p1, Continuation<? super Boolean> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        SessionState it = (SessionState) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        return Boxing.boxBoolean(!(it instanceof SessionState.Loading));
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((SessionState) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
