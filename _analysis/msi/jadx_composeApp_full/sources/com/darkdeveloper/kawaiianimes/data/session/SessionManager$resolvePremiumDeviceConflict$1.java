package com.darkdeveloper.kawaiianimes.data.session;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: SessionManager.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/session/SessionManager$resolvePremiumDeviceConflict$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
@DebugMetadata(f = "SessionManager.kt", l = {108}, nl = {-1}, i = {0, 0}, s = {"L$0", "L$1"}, n = {"conflict", "deviceIds"}, m = "resolvePremiumDeviceConflict-0E7RQCE", c = "com.darkdeveloper.kawaiianimes.data.session.SessionManager", v = 2)
final class SessionManager$resolvePremiumDeviceConflict$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    /* synthetic */ Object result;
    private /* synthetic */ SessionManager this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SessionManager$resolvePremiumDeviceConflict$1(SessionManager this$0, Continuation<? super SessionManager$resolvePremiumDeviceConflict$1> continuation) {
        super(continuation);
        this.this$0 = this$0;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        Object objM346resolvePremiumDeviceConflict0E7RQCE = this.this$0.m346resolvePremiumDeviceConflict0E7RQCE(null, null, (Continuation) this);
        return objM346resolvePremiumDeviceConflict0E7RQCE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM346resolvePremiumDeviceConflict0E7RQCE : Result.box-impl(objM346resolvePremiumDeviceConflict0E7RQCE);
    }
}
