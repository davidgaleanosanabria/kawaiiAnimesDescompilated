package com.darkdeveloper.kawaiianimes.data.remote.api;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: SessionRejections.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/api/SessionRejections.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0011R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nÊ\u0001\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0013"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/api/SessionRejections;", "", "<init>", "()V", "pending", "Lkotlinx/coroutines/channels/Channel;", "Lcom/darkdeveloper/kawaiianimes/data/remote/api/SessionRejections$Rejection;", "events", "Lkotlinx/coroutines/flow/Flow;", "getEvents", "()Lkotlinx/coroutines/flow/Flow;", "reject", "", "token", "", "error", "Lcom/darkdeveloper/kawaiianimes/data/remote/api/InvalidTokenException;", "(Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/data/remote/api/InvalidTokenException;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Rejection", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class SessionRejections {
    private final Channel<Rejection> pending = ChannelKt.Channel$default(Integer.MAX_VALUE, (BufferOverflow) null, (Function1) null, 6, (Object) null);
    private final Flow<Rejection> events = FlowKt.receiveAsFlow(this.pending);

    @JvmField
    private static int $stable;

    /* JADX INFO: compiled from: SessionRejections.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/api/SessionRejections$Rejection.class */
    @StabilityInferred(parameters = 0)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0015"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/api/SessionRejections$Rejection;", "", "token", "", "error", "Lcom/darkdeveloper/kawaiianimes/data/remote/api/InvalidTokenException;", "<init>", "(Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/data/remote/api/InvalidTokenException;)V", "getToken", "()Ljava/lang/String;", "getError", "()Lcom/darkdeveloper/kawaiianimes/data/remote/api/InvalidTokenException;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class Rejection {
        private final String token;
        private final InvalidTokenException error;

        @JvmField
        private static int $stable;

        private String component1() {
            return this.token;
        }

        private InvalidTokenException component2() {
            return this.error;
        }

        private static Rejection copy(String token, InvalidTokenException error) {
            Intrinsics.checkNotNullParameter(token, "token");
            Intrinsics.checkNotNullParameter(error, "error");
            return new Rejection(token, error);
        }

        public final String toString() {
            return "Rejection(token=" + this.token + ", error=" + this.error + ")";
        }

        public final int hashCode() {
            return (this.token.hashCode() * 31) + this.error.hashCode();
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Rejection)) {
                return false;
            }
            Rejection rejection = (Rejection) other;
            return Intrinsics.areEqual(this.token, rejection.token) && Intrinsics.areEqual(this.error, rejection.error);
        }

        static {
            int i = InvalidTokenException.$stable;
        }

        public Rejection(String token, InvalidTokenException error) {
            Intrinsics.checkNotNullParameter(token, "token");
            Intrinsics.checkNotNullParameter(error, "error");
            this.token = token;
            this.error = error;
        }

        public final String getToken() {
            return this.token;
        }

        public final InvalidTokenException getError() {
            return this.error;
        }

        private static /* synthetic */ Rejection copy$default$24beaf8c(Rejection rejection, String str, InvalidTokenException invalidTokenException, int i) {
            if ((i & 1) != 0) {
                str = rejection.token;
            }
            if ((i & 2) != 0) {
                invalidTokenException = rejection.error;
            }
            String str2 = str;
            InvalidTokenException invalidTokenException2 = invalidTokenException;
            Intrinsics.checkNotNullParameter(str2, "token");
            Intrinsics.checkNotNullParameter(invalidTokenException2, "error");
            return new Rejection(str2, invalidTokenException2);
        }
    }

    public final Flow<Rejection> getEvents() {
        return this.events;
    }

    public final Object reject(String token, InvalidTokenException error, Continuation<? super Unit> continuation) {
        Object objSend = this.pending.send(new Rejection(token, error), continuation);
        return objSend == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSend : Unit.INSTANCE;
    }
}
