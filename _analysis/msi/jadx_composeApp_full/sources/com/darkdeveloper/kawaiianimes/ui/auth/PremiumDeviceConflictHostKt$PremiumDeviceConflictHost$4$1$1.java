package com.darkdeveloper.kawaiianimes.ui.auth;

import androidx.compose.runtime.MutableState;
import com.darkdeveloper.kawaiianimes.data.remote.api.ApiErrorPolicyKt;
import com.darkdeveloper.kawaiianimes.data.session.SessionManager;
import com.darkdeveloper.kawaiianimes.domain.model.PremiumSessionStatus;
import java.util.Set;
import java.util.concurrent.CancellationException;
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

/* JADX INFO: compiled from: PremiumDeviceConflictHost.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/auth/PremiumDeviceConflictHostKt$PremiumDeviceConflictHost$4$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "PremiumDeviceConflictHost.kt", l = {54}, nl = {55}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.auth.PremiumDeviceConflictHostKt$PremiumDeviceConflictHost$4$1$1", v = 2)
final class PremiumDeviceConflictHostKt$PremiumDeviceConflictHost$4$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ SessionManager $sessionManager;
    private /* synthetic */ PremiumSessionStatus $status;
    private /* synthetic */ Set<String> $devices;
    private /* synthetic */ MutableState<String> $error$delegate;
    private /* synthetic */ MutableState<Boolean> $busy$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PremiumDeviceConflictHostKt$PremiumDeviceConflictHost$4$1$1(SessionManager $sessionManager, PremiumSessionStatus $status, Set<String> set, MutableState<String> mutableState, MutableState<Boolean> mutableState2, Continuation<? super PremiumDeviceConflictHostKt$PremiumDeviceConflictHost$4$1$1> continuation) {
        super(2, continuation);
        this.$sessionManager = $sessionManager;
        this.$status = $status;
        this.$devices = set;
        this.$error$delegate = mutableState;
        this.$busy$delegate = mutableState2;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new PremiumDeviceConflictHostKt$PremiumDeviceConflictHost$4$1$1(this.$sessionManager, this.$status, this.$devices, this.$error$delegate, this.$busy$delegate, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object objM346resolvePremiumDeviceConflict0E7RQCE;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    objM346resolvePremiumDeviceConflict0E7RQCE = this.$sessionManager.m346resolvePremiumDeviceConflict0E7RQCE(this.$status, this.$devices, (Continuation) this);
                    if (objM346resolvePremiumDeviceConflict0E7RQCE == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objM346resolvePremiumDeviceConflict0E7RQCE = ((Result) $result).unbox-impl();
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = objM346resolvePremiumDeviceConflict0E7RQCE;
            MutableState<String> mutableState = this.$error$delegate;
            Throwable it = Result.exceptionOrNull-impl(obj);
            if (it != null) {
                if (it instanceof CancellationException) {
                    throw it;
                }
                mutableState.setValue(ApiErrorPolicyKt.toUserFacingMessage(it, "No se pudo actualizar la lista de dispositivos"));
            }
            PremiumDeviceConflictHostKt.PremiumDeviceConflictHost$lambda$6(this.$busy$delegate, false);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            PremiumDeviceConflictHostKt.PremiumDeviceConflictHost$lambda$6(this.$busy$delegate, false);
            throw th;
        }
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
