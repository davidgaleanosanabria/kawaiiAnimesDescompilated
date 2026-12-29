package com.darkdeveloper.kawaiianimes.data.cast;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DesktopCastManager.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DesktopCastManager$startDiscovery$3$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "DesktopCastManager.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager$startDiscovery$3$1", v = 2)
final class DesktopCastManager$startDiscovery$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ long $generation;
    private /* synthetic */ DesktopCastManager this$0;
    private /* synthetic */ String $location;
    private /* synthetic */ DesktopCastManager.DlnaDevice $device;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopCastManager$startDiscovery$3$1(long $generation, DesktopCastManager $receiver, String $location, DesktopCastManager.DlnaDevice $device, Continuation<? super DesktopCastManager$startDiscovery$3$1> continuation) {
        super(2, continuation);
        this.$generation = $generation;
        this.this$0 = $receiver;
        this.$location = $location;
        this.$device = $device;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new DesktopCastManager$startDiscovery$3$1(this.$generation, this.this$0, this.$location, this.$device, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        if (this.$generation != this.this$0.discoveryGeneration) {
            return Unit.INSTANCE;
        }
        this.this$0.discoveredDevices.put(this.$location, this.$device);
        this.this$0.updateDevices();
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
