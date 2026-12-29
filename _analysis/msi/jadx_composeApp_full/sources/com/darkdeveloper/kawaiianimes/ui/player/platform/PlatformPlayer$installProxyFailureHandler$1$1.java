package com.darkdeveloper.kawaiianimes.ui.player.platform;

import com.darkdeveloper.kawaiianimes.ui.player.mpv.LibMpv;
import com.darkdeveloper.kawaiianimes.ui.player.mpv.LibMpvKt;
import com.sun.jna.Pointer;
import java.io.PrintStream;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: PlatformPlayer.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer$installProxyFailureHandler$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "PlatformPlayer.desktop.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer$installProxyFailureHandler$1$1", v = 2)
final class PlatformPlayer$installProxyFailureHandler$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    private /* synthetic */ PlatformPlayer this$0;
    private /* synthetic */ long $generation;
    private /* synthetic */ String $message;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PlatformPlayer$installProxyFailureHandler$1$1(PlatformPlayer $receiver, long $generation, String $message, Continuation<? super PlatformPlayer$installProxyFailureHandler$1$1> continuation) {
        super(2, continuation);
        this.this$0 = $receiver;
        this.$generation = $generation;
        this.$message = $message;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new PlatformPlayer$installProxyFailureHandler$1$1(this.this$0, this.$generation, this.$message, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        LibMpv mpvInst;
        Pointer ctxInst;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        if (this.this$0.isPlaybackGenerationCurrent(this.$generation) && (mpvInst = this.this$0.lib) != null && (ctxInst = this.this$0.mpvHandle) != null) {
            Job job = this.this$0.loadingTimeoutJob;
            if (job != null) {
                Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            String str = "[MPV-PROXY] HLS source failure → stopping mpv: " + this.$message;
            PrintStream printStream = System.out;
            Object obj = this.this$0.lifecycleLock;
            PlatformPlayer platformPlayer = this.this$0;
            long j = this.$generation;
            String str2 = this.$message;
            synchronized (obj) {
                if (platformPlayer.isPlaybackGenerationCurrent(j) && Intrinsics.areEqual(platformPlayer.mpvHandle, ctxInst)) {
                    platformPlayer.playbackPhase = DesktopPlaybackPhase.ERROR;
                    platformPlayer._state.setValue(PlaybackState.copy$default$5b8a5aa((PlaybackState) platformPlayer._state.getValue(), false, false, false, 0L, 0L, 0L, new PlaybackError(-3, str2), false, 184));
                    LibMpvKt.command(mpvInst, ctxInst, "stop");
                }
                Unit unit = Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
