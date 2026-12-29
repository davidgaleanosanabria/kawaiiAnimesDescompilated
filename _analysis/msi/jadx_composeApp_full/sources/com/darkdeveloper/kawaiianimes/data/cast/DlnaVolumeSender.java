package com.darkdeveloper.kawaiianimes.data.cast;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: compiled from: DlnaVolumeSender.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DlnaVolumeSender.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0019BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\"\u0010\u0004\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0006J\u0006\u0010\u0018\u001a\u00020\u000bR,\u0010\u0004\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000eR\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u001a"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/cast/DlnaVolumeSender;", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "send", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "", "failed", "Lkotlin/Function0;", "", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "Lkotlin/jvm/functions/Function2;", "revision", "", "pending", "Lkotlinx/coroutines/channels/Channel;", "Lcom/darkdeveloper/kawaiianimes/data/cast/DlnaVolumeSender$Request;", "job", "Lkotlinx/coroutines/Job;", "submit", "target", "close", "Request", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DlnaVolumeSender {
    private final Function2<Float, Continuation<? super Boolean>, Object> send;
    private final Function0<Unit> failed;
    private long revision;
    private final Channel<Request> pending;
    private final Job job;

    @JvmField
    private static int $stable;

    /* JADX WARN: Multi-variable type inference failed */
    public DlnaVolumeSender(CoroutineScope scope, Function2<? super Float, ? super Continuation<? super Boolean>, ? extends Object> function2, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(function2, "send");
        Intrinsics.checkNotNullParameter(function0, "failed");
        this.send = function2;
        this.failed = function0;
        this.pending = ChannelKt.Channel$default(-1, (BufferOverflow) null, (Function1) null, 6, (Object) null);
        this.job = BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new DlnaVolumeSender$job$1(this, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DlnaVolumeSender.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DlnaVolumeSender$Request.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/cast/DlnaVolumeSender$Request;", "", "value", "", "revision", "", "<init>", "(FJ)V", "getValue", "()F", "getRevision", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp"})
    static final /* data */ class Request {
        private final float value;
        private final long revision;

        private float component1() {
            return this.value;
        }

        private long component2() {
            return this.revision;
        }

        private static Request copy(float value, long revision) {
            return new Request(value, revision);
        }

        public final String toString() {
            return "Request(value=" + this.value + ", revision=" + this.revision + ")";
        }

        public final int hashCode() {
            return (Float.hashCode(this.value) * 31) + Long.hashCode(this.revision);
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Request)) {
                return false;
            }
            Request request = (Request) other;
            return Float.compare(this.value, request.value) == 0 && this.revision == request.revision;
        }

        public Request(float value, long revision) {
            this.value = value;
            this.revision = revision;
        }

        public final float getValue() {
            return this.value;
        }

        public final long getRevision() {
            return this.revision;
        }

        private static /* synthetic */ Request copy$default$1f9622c0(Request request, float f, long j, int i) {
            if ((i & 1) != 0) {
                f = request.value;
            }
            if ((i & 2) != 0) {
                j = request.revision;
            }
            return new Request(f, j);
        }
    }

    public final void submit(float target) {
        Channel<Request> channel = this.pending;
        this.revision++;
        channel.trySend-JP2dKIU(new Request(target, this.revision));
    }

    public final void close() {
        SendChannel.close$default(this.pending, (Throwable) null, 1, (Object) null);
        Job.cancel$default(this.job, (CancellationException) null, 1, (Object) null);
    }
}
