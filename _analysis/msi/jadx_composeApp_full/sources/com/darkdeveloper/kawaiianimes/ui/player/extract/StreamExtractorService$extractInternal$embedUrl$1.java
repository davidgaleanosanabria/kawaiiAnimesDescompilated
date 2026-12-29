package com.darkdeveloper.kawaiianimes.ui.player.extract;

import com.darkdeveloper.kawaiianimes.domain.model.ServerPlayer;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: StreamExtractorService.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/extract/StreamExtractorService$extractInternal$embedUrl$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "StreamExtractorService.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.extract.StreamExtractorService$extractInternal$embedUrl$1", v = 2)
final class StreamExtractorService$extractInternal$embedUrl$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    private int label;
    private /* synthetic */ ServerPlayer $server;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StreamExtractorService$extractInternal$embedUrl$1(ServerPlayer $server, Continuation<? super StreamExtractorService$extractInternal$embedUrl$1> continuation) {
        super(2, continuation);
        this.$server = $server;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new StreamExtractorService$extractInternal$embedUrl$1(this.$server, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super String> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        LinkDecoder linkDecoder = LinkDecoder.INSTANCE;
        return LinkDecoder.buildEmbedUrl(this.$server.getServerEmbed(), this.$server.getLink());
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
