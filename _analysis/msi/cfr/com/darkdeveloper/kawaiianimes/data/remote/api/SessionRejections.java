/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.channels.Channel
 *  kotlinx.coroutines.channels.ChannelKt
 *  kotlinx.coroutines.channels.ReceiveChannel
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowKt
 */
package com.darkdeveloper.kawaiianimes.data.remote.api;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.remote.api.InvalidTokenException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0012B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@\u00a2\u0006\u0002\u0010\u0011R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00ca\u0001\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0013"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/api/SessionRejections;", "", "<init>", "()V", "pending", "Lkotlinx/coroutines/channels/Channel;", "Lcom/darkdeveloper/kawaiianimes/data/remote/api/SessionRejections$Rejection;", "events", "Lkotlinx/coroutines/flow/Flow;", "getEvents", "()Lkotlinx/coroutines/flow/Flow;", "reject", "", "token", "", "error", "Lcom/darkdeveloper/kawaiianimes/data/remote/api/InvalidTokenException;", "(Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/data/remote/api/InvalidTokenException;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Rejection", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class SessionRejections {
    private final Channel<Rejection> pending = ChannelKt.Channel$default((int)Integer.MAX_VALUE, null, null, (int)6, null);
    private final Flow<Rejection> events = FlowKt.receiveAsFlow((ReceiveChannel)((ReceiveChannel)this.pending));
    @JvmField
    private static int $stable;

    public final Flow<Rejection> getEvents() {
        return this.events;
    }

    /*
     * WARNING - void declaration
     */
    public final Object reject(String token, InvalidTokenException error, Continuation<? super Unit> $completion) {
        void var3_3;
        void var2_2;
        void var1_1;
        Object object = this.pending.send((Object)new Rejection((String)var1_1, (InvalidTokenException)var2_2), (Continuation)var3_3);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013H\u00d6\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00ca\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u0015"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/api/SessionRejections$Rejection;", "", "token", "", "error", "Lcom/darkdeveloper/kawaiianimes/data/remote/api/InvalidTokenException;", "<init>", "(Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/data/remote/api/InvalidTokenException;)V", "getToken", "()Ljava/lang/String;", "getError", "()Lcom/darkdeveloper/kawaiianimes/data/remote/api/InvalidTokenException;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=0)
    public static final class Rejection {
        private final String token;
        private final InvalidTokenException error;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public Rejection(String token, InvalidTokenException error) {
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)token, (String)"token");
            Intrinsics.checkNotNullParameter((Object)error, (String)"error");
            this.token = var1_1;
            this.error = var2_2;
        }

        public final String getToken() {
            return this.token;
        }

        public final InvalidTokenException getError() {
            return this.error;
        }

        private String component1() {
            return this.token;
        }

        private InvalidTokenException component2() {
            return this.error;
        }

        /*
         * WARNING - void declaration
         */
        private static Rejection copy(String token, InvalidTokenException error) {
            void var1_1;
            String string2;
            Intrinsics.checkNotNullParameter((Object)token, (String)"token");
            Intrinsics.checkNotNullParameter((Object)error, (String)"error");
            return new Rejection(string2, (InvalidTokenException)var1_1);
        }

        private static /* synthetic */ Rejection copy$default$24beaf8c(Rejection object, String object2, InvalidTokenException invalidTokenException, int n) {
            if ((n & 1) != 0) {
                object2 = ((Rejection)object).token;
            }
            if ((n & 2) != 0) {
                invalidTokenException = ((Rejection)object).error;
            }
            String string2 = object2;
            object2 = invalidTokenException;
            object = string2;
            Intrinsics.checkNotNullParameter((Object)string2, (String)"token");
            Intrinsics.checkNotNullParameter((Object)object2, (String)"error");
            return new Rejection((String)object, (InvalidTokenException)object2);
        }

        public final String toString() {
            return "Rejection(token=" + this.token + ", error=" + this.error + ")";
        }

        public final int hashCode() {
            int n = this.token.hashCode();
            n = n * 31 + this.error.hashCode();
            return n;
        }

        public final boolean equals(Object other) {
            Rejection rejection;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Rejection)) {
                return false;
            }
            rejection = rejection;
            if (!Intrinsics.areEqual((Object)this.token, (Object)rejection.token)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.error, (Object)rejection.error);
        }
    }
}

