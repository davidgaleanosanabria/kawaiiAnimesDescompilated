package com.darkdeveloper.kawaiianimes.data.security;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: CatalogStartupCoordinator.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/CatalogStartupCoordinator$start$1$connectionObserver$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "CatalogStartupCoordinator.kt", l = {49}, nl = {52}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.security.CatalogStartupCoordinator$start$1$connectionObserver$1", v = 2)
@SourceDebugExtension({"SMAP\nCatalogStartupCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CatalogStartupCoordinator.kt\ncom/darkdeveloper/kawaiianimes/data/security/CatalogStartupCoordinator$start$1$connectionObserver$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,88:1\n49#2:89\n51#2:93\n45#3:90\n49#3:92\n105#4:91\n*S KotlinDebug\n*F\n+ 1 CatalogStartupCoordinator.kt\ncom/darkdeveloper/kawaiianimes/data/security/CatalogStartupCoordinator$start$1$connectionObserver$1\n*L\n49#1:89\n49#1:93\n49#1:90\n49#1:92\n49#1:91\n*E\n"})
final class CatalogStartupCoordinator$start$1$connectionObserver$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ CatalogStartupCoordinator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CatalogStartupCoordinator$start$1$connectionObserver$1(CatalogStartupCoordinator $receiver, Continuation<? super CatalogStartupCoordinator$start$1$connectionObserver$1> continuation) {
        super(2, continuation);
        this.this$0 = $receiver;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new CatalogStartupCoordinator$start$1$connectionObserver$1(this.this$0, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Flow $this$unsafeTransform$iv$iv = this.this$0.network.getState();
                Flow flowDrop = FlowKt.drop(FlowKt.distinctUntilChanged(new CatalogStartupCoordinator$start$1$connectionObserver$1$invokeSuspend$$inlined$map$1($this$unsafeTransform$iv$iv)), 1);
                final CatalogStartupCoordinator catalogStartupCoordinator = this.this$0;
                this.label = 1;
                if (flowDrop.collect(new FlowCollector() { // from class: com.darkdeveloper.kawaiianimes.data.security.CatalogStartupCoordinator$start$1$connectionObserver$1.2
                    private Object emit$6d3773ff$7191fab0(boolean online) {
                        if (online && (catalogStartupCoordinator.mutableState.getValue() instanceof CatalogStartupState.Retry)) {
                            catalogStartupCoordinator.retrySignal.trySend-JP2dKIU(Unit.INSTANCE);
                        }
                        return Unit.INSTANCE;
                    }

                    public final /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                        if (((Boolean) value).booleanValue() && (catalogStartupCoordinator.mutableState.getValue() instanceof CatalogStartupState.Retry)) {
                            catalogStartupCoordinator.retrySignal.trySend-JP2dKIU(Unit.INSTANCE);
                        }
                        return Unit.INSTANCE;
                    }
                }, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
