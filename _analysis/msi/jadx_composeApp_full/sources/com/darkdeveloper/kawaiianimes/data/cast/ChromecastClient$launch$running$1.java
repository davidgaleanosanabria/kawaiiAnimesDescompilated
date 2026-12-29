package com.darkdeveloper.kawaiianimes.data.cast;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: ChromecastClient.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/ChromecastClient$launch$running$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "Lcom/darkdeveloper/kawaiianimes/data/cast/ChromecastClient$Receiver;"})
@DebugMetadata(f = "ChromecastClient.kt", l = {155}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.ChromecastClient$launch$running$1", v = 2)
final class ChromecastClient$launch$running$1 extends SuspendLambda implements Function1<Continuation<? super ChromecastClient.Receiver>, Object> {
    private int label;
    private /* synthetic */ ChromecastClient this$0;
    private /* synthetic */ String $appId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChromecastClient$launch$running$1(ChromecastClient $receiver, String $appId, Continuation<? super ChromecastClient$launch$running$1> continuation) {
        super(1, continuation);
        this.this$0 = $receiver;
        this.$appId = $appId;
    }

    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ChromecastClient$launch$running$1(this.this$0, this.$appId, continuation);
    }

    private Object invoke(Continuation<? super ChromecastClient.Receiver> continuation) {
        return create(continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.ChromecastClient$launch$running$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChromecastClient.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/ChromecastClient$launch$running$1$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/darkdeveloper/kawaiianimes/data/cast/ChromecastClient$Receiver;"})
    @DebugMetadata(f = "ChromecastClient.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.ChromecastClient$launch$running$1$1", v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<ChromecastClient.Receiver, Continuation<? super Boolean>, Object> {
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ String $appId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String $appId, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$appId = $appId;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass1 = new AnonymousClass1(this.$appId, continuation);
            anonymousClass1.L$0 = value;
            return anonymousClass1;
        }

        private Object invoke(ChromecastClient.Receiver p1, Continuation<? super Boolean> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            ChromecastClient.Receiver it = (ChromecastClient.Receiver) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            return Boxing.boxBoolean(Intrinsics.areEqual(it != null ? it.getAppId() : null, this.$appId) && it.getTransportId() != null);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((ChromecastClient.Receiver) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objFirst = FlowKt.first(this.this$0._receiver, new AnonymousClass1(this.$appId, null), (Continuation) this);
                return objFirst == coroutine_suspended ? coroutine_suspended : objFirst;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        return create((Continuation) p1).invokeSuspend(Unit.INSTANCE);
    }
}
