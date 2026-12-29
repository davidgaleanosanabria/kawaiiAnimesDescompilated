/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.DelayKt
 *  kotlinx.coroutines.Job
 *  kotlinx.coroutines.JobKt
 *  kotlinx.coroutines.channels.Channel
 *  kotlinx.coroutines.channels.ChannelIterator
 *  kotlinx.coroutines.channels.ChannelKt
 *  kotlinx.coroutines.channels.SendChannel
 */
package com.darkdeveloper.kawaiianimes.data.cast;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelIterator;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.SendChannel;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0019BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\"\u0010\u0004\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u00a2\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0006J\u0006\u0010\u0018\u001a\u00020\u000bR,\u0010\u0004\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u000eR\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u001a"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/cast/DlnaVolumeSender;", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "send", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "", "failed", "Lkotlin/Function0;", "", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "Lkotlin/jvm/functions/Function2;", "revision", "", "pending", "Lkotlinx/coroutines/channels/Channel;", "Lcom/darkdeveloper/kawaiianimes/data/cast/DlnaVolumeSender$Request;", "job", "Lkotlinx/coroutines/Job;", "submit", "target", "close", "Request", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class DlnaVolumeSender {
    private final Function2<Float, Continuation<? super Boolean>, Object> send;
    private final Function0<Unit> failed;
    private long revision;
    private final Channel<Request> pending;
    private final Job job;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public DlnaVolumeSender(CoroutineScope scope, Function2<? super Float, ? super Continuation<? super Boolean>, ? extends Object> send, Function0<Unit> failed) {
        void var1_1;
        void var3_3;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)scope, (String)"scope");
        Intrinsics.checkNotNullParameter(send, (String)"send");
        Intrinsics.checkNotNullParameter(failed, (String)"failed");
        this.send = var2_2;
        this.failed = var3_3;
        this.pending = ChannelKt.Channel$default((int)-1, null, null, (int)6, null);
        this.job = BuildersKt.launch$default((CoroutineScope)var1_1, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            private ChannelIterator L$0$5f790d9c;
            private Object L$1;
            private boolean Z$0;
            private int label;
            private /* synthetic */ DlnaVolumeSender this$0;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                super(2, (Continuation)var2_2);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var4_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        var2_4 = DlnaVolumeSender.access$getPending$p(this.this$0).iterator();
lbl6:
                        // 3 sources

                        while (true) {
                            this.L$0$5f790d9c = var2_4;
                            this.L$1 = null;
                            this.label = 1;
                            v0 = var2_4.hasNext((Continuation)this);
                            if (v0 == var4_3) {
                                return var4_3;
                            }
                            ** GOTO lbl18
                            break;
                        }
                    }
                    case 1: {
                        var2_4 = this.L$0$5f790d9c;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl18:
                        // 2 sources

                        if (!((Boolean)v0).booleanValue()) break;
                        request = (Request)var2_4.next();
                        this.L$0$5f790d9c = var2_4;
                        this.L$1 = request;
                        this.label = 2;
                        v1 = DlnaVolumeSender.access$getSend$p(this.this$0).invoke((Object)Boxing.boxFloat((float)request.getValue()), (Object)this);
                        if (v1 == var4_3) {
                            return var4_3;
                        }
                        ** GOTO lbl32
                    }
                    case 2: {
                        request = (Request)this.L$1;
                        var2_4 = this.L$0$5f790d9c;
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl32:
                        // 2 sources

                        success = (Boolean)v1;
                        JobKt.ensureActive((CoroutineContext)this.getContext());
                        if (!success && request.getRevision() == DlnaVolumeSender.access$getRevision$p(this.this$0)) {
                            DlnaVolumeSender.access$getFailed$p(this.this$0).invoke();
                        }
                        this.L$0$5f790d9c = var2_4;
                        this.L$1 = SpillingKt.nullOutSpilledVariable((Object)var3_5);
                        this.Z$0 = var1_2;
                        this.label = 3;
                        if (DelayKt.delay((long)200L, (Continuation)((Continuation)this)) != var4_3) ** GOTO lbl6
                        return var4_3;
                    }
                    case 3: {
                        (Request)this.L$1;
                        var2_4 = this.L$0$5f790d9c;
                        ResultKt.throwOnFailure((Object)var1_1);
                        ** continue;
                    }
                }
                return Unit.INSTANCE;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    /*
     * WARNING - void declaration
     */
    public final void submit(float target) {
        void var1_1;
        ++this.revision;
        this.pending.trySend-JP2dKIU((Object)new Request((float)var1_1, this.revision));
    }

    public final void close() {
        SendChannel.close$default((SendChannel)((SendChannel)this.pending), null, (int)1, null);
        Job.cancel$default((Job)this.job, null, (int)1, null);
    }

    public static final /* synthetic */ Channel access$getPending$p(DlnaVolumeSender $this) {
        return $this.pending;
    }

    public static final /* synthetic */ Function2 access$getSend$p(DlnaVolumeSender $this) {
        return $this.send;
    }

    public static final /* synthetic */ long access$getRevision$p(DlnaVolumeSender $this) {
        return $this.revision;
    }

    public static final /* synthetic */ Function0 access$getFailed$p(DlnaVolumeSender $this) {
        return $this.failed;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013H\u00d6\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0016"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/cast/DlnaVolumeSender$Request;", "", "value", "", "revision", "", "<init>", "(FJ)V", "getValue", "()F", "getRevision", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private static final class Request {
        private final float value;
        private final long revision;

        /*
         * WARNING - void declaration
         */
        public Request(float value, long revision) {
            void var2_2;
            void var1_1;
            this.value = var1_1;
            this.revision = var2_2;
        }

        public final float getValue() {
            return this.value;
        }

        public final long getRevision() {
            return this.revision;
        }

        private float component1() {
            return this.value;
        }

        private long component2() {
            return this.revision;
        }

        /*
         * WARNING - void declaration
         */
        private static Request copy(float value, long revision) {
            void var1_1;
            float f;
            return new Request(f, (long)var1_1);
        }

        private static /* synthetic */ Request copy$default$1f9622c0(Request request2, float f, long l, int n) {
            if ((n & 1) != 0) {
                f = request2.value;
            }
            if ((n & 2) != 0) {
                l = request2.revision;
            }
            long l2 = l;
            float f2 = f;
            return new Request(f2, l2);
        }

        public final String toString() {
            return "Request(value=" + this.value + ", revision=" + this.revision + ")";
        }

        public final int hashCode() {
            int n = Float.hashCode(this.value);
            n = n * 31 + Long.hashCode(this.revision);
            return n;
        }

        public final boolean equals(Object other) {
            Request request2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Request)) {
                return false;
            }
            request2 = request2;
            if (Float.compare(this.value, request2.value) != 0) {
                return false;
            }
            return this.revision == request2.revision;
        }
    }
}

