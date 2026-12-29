package com.darkdeveloper.kawaiianimes.ui.player.viewmodel;

import com.darkdeveloper.kawaiianimes.domain.model.ServerPlayer;
import com.darkdeveloper.kawaiianimes.ui.player.extract.ExtractionResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PlayerViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$launchBackgroundExtractionForServers$1$result$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionResult;", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "PlayerViewModel.kt", l = {1145}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$launchBackgroundExtractionForServers$1$result$1", v = 2)
final class PlayerViewModel$launchBackgroundExtractionForServers$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ExtractionResult>, Object> {
    private int label;
    private /* synthetic */ PlayerViewModel this$0;
    private /* synthetic */ ServerPlayer $server;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PlayerViewModel$launchBackgroundExtractionForServers$1$result$1(PlayerViewModel $receiver, ServerPlayer $server, Continuation<? super PlayerViewModel$launchBackgroundExtractionForServers$1$result$1> continuation) {
        super(2, continuation);
        this.this$0 = $receiver;
        this.$server = $server;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new PlayerViewModel$launchBackgroundExtractionForServers$1$result$1(this.this$0, this.$server, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super ExtractionResult> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objExtractStream = this.this$0.extractorService.extractStream(this.$server, (Continuation) this);
                if (objExtractStream == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objExtractStream;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
