package com.darkdeveloper.kawaiianimes.data.security;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CatalogStartupCoordinator.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/CatalogStartupCoordinator$start$1$decision$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/darkdeveloper/kawaiianimes/data/security/CatalogStartupDecision;", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "CatalogStartupCoordinator.kt", l = {61, 61}, nl = {61, -1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.security.CatalogStartupCoordinator$start$1$decision$1", v = 2)
final class CatalogStartupCoordinator$start$1$decision$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CatalogStartupDecision>, Object> {
    private int label;
    private /* synthetic */ CatalogStartupCoordinator this$0;
    private /* synthetic */ boolean $offline;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CatalogStartupCoordinator$start$1$decision$1(CatalogStartupCoordinator $receiver, boolean $offline, Continuation<? super CatalogStartupCoordinator$start$1$decision$1> continuation) {
        super(2, continuation);
        this.this$0 = $receiver;
        this.$offline = $offline;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new CatalogStartupCoordinator$start$1$decision$1(this.this$0, this.$offline, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super CatalogStartupDecision> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0058  */
    /* JADX WARN: Code duplicated, block: B:13:0x005f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:15:0x0061  */
    /* JADX WARN: Code duplicated, block: B:17:0x0082  */
    /* JADX WARN: Code duplicated, block: B:24:? A[RETURN, SYNTHETIC] */
    public final Object invokeSuspend(Object $result) {
        Object objPrepareStartup;
        Object objRestoreStartup;
        CatalogStartupDecision catalogStartupDecision;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                objRestoreStartup = this.this$0.security.restoreStartup(this.this$0.baseUrl, (Continuation) this);
                if (objRestoreStartup == coroutine_suspended) {
                    return coroutine_suspended;
                }
                catalogStartupDecision = (CatalogStartupDecision) objRestoreStartup;
                if (catalogStartupDecision == null) {
                    return catalogStartupDecision;
                }
                if (this.$offline) {
                    return null;
                }
                this.label = 2;
                objPrepareStartup = this.this$0.security.prepareStartup(this.this$0.baseUrl, (Continuation) this);
                if (objPrepareStartup == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return (CatalogStartupDecision) objPrepareStartup;
            case 1:
                ResultKt.throwOnFailure($result);
                objRestoreStartup = $result;
                catalogStartupDecision = (CatalogStartupDecision) objRestoreStartup;
                if (catalogStartupDecision == null) {
                    return catalogStartupDecision;
                }
                if (this.$offline) {
                    return null;
                }
                this.label = 2;
                objPrepareStartup = this.this$0.security.prepareStartup(this.this$0.baseUrl, (Continuation) this);
                if (objPrepareStartup == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return (CatalogStartupDecision) objPrepareStartup;
            case 2:
                ResultKt.throwOnFailure($result);
                objPrepareStartup = $result;
                return (CatalogStartupDecision) objPrepareStartup;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
