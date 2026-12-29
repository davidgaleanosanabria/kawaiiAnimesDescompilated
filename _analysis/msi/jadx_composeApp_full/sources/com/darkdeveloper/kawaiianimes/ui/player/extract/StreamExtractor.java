package com.darkdeveloper.kawaiianimes.ui.player.extract;

import com.darkdeveloper.kawaiianimes.domain.model.ServerPlayer;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: StreamExtractorService.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/extract/StreamExtractor.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010\u0006¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/extract/StreamExtractor;", "", "extractStream", "Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionResult;", "server", "Lcom/darkdeveloper/kawaiianimes/domain/model/ServerPlayer;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/ServerPlayer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "extractPlaybackFallback", "KawaiiAnimesKMP:composeApp"})
public interface StreamExtractor {
    Object extractStream(ServerPlayer serverPlayer, Continuation<? super ExtractionResult> continuation);

    default Object extractPlaybackFallback(ServerPlayer server, Continuation<? super ExtractionResult> continuation) {
        return extractStream(server, continuation);
    }

    /* JADX INFO: compiled from: StreamExtractorService.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/extract/StreamExtractor$DefaultImpls.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 816)
    public static final class DefaultImpls {
        @Deprecated
        private static Object extractPlaybackFallback(StreamExtractor $this, ServerPlayer server, Continuation<? super ExtractionResult> continuation) {
            return $this.extractPlaybackFallback(server, continuation);
        }
    }
}
