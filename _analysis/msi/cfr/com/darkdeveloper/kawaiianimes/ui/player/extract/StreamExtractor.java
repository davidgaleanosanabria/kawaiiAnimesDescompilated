/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.coroutines.Continuation
 */
package com.darkdeveloper.kawaiianimes.ui.player.extract;

import com.darkdeveloper.kawaiianimes.domain.model.ServerPlayer;
import com.darkdeveloper.kawaiianimes.ui.player.extract.ExtractionResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0096@\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\b\u00c0\u0006\u0003"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/extract/StreamExtractor;", "", "extractStream", "Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionResult;", "server", "Lcom/darkdeveloper/kawaiianimes/domain/model/ServerPlayer;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/ServerPlayer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "extractPlaybackFallback", "KawaiiAnimesKMP:composeApp"})
public interface StreamExtractor {
    public Object extractStream(ServerPlayer var1, Continuation<? super ExtractionResult> var2);

    /*
     * WARNING - void declaration
     */
    default public Object extractPlaybackFallback(ServerPlayer server, Continuation<? super ExtractionResult> $completion) {
        void var2_2;
        void var1_1;
        return StreamExtractor.extractPlaybackFallback$suspendImpl(this, (ServerPlayer)var1_1, (Continuation<? super ExtractionResult>)var2_2);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ Object extractPlaybackFallback$suspendImpl(StreamExtractor $this, ServerPlayer server, Continuation<? super ExtractionResult> $completion) {
        void var2_2;
        void var1_1;
        return $this.extractStream((ServerPlayer)var1_1, (Continuation<? super ExtractionResult>)var2_2);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ Object access$extractPlaybackFallback$jd(StreamExtractor $this, ServerPlayer server, Continuation $completion) {
        void var2_2;
        void var1_1;
        return $this.extractPlaybackFallback((ServerPlayer)var1_1, (Continuation<? super ExtractionResult>)var2_2);
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=816)
    public static final class DefaultImpls {
        /*
         * WARNING - void declaration
         */
        @Deprecated
        private static Object extractPlaybackFallback(StreamExtractor $this, ServerPlayer server, Continuation<? super ExtractionResult> $completion) {
            void var2_2;
            void var1_1;
            return StreamExtractor.access$extractPlaybackFallback$jd($this, (ServerPlayer)var1_1, (Continuation)var2_2);
        }
    }
}

