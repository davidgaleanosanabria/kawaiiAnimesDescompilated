package com.darkdeveloper.kawaiianimes.data.cast;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: DlnaSeekTracker.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DlnaSeekTracker.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001:\u0002\u0017\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0007J\u0016\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0007J\u0006\u0010\u0010\u001a\u00020\fJ&\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\tÊ\u0001\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0019"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/cast/DlnaSeekTracker;", "", "<init>", "()V", "pending", "Lcom/darkdeveloper/kawaiianimes/data/cast/DlnaSeekTracker$Request;", "targetMs", "", "getTargetMs", "()Ljava/lang/Long;", "begin", "sent", "", "request", "now", "completed", "reset", "observe", "Lcom/darkdeveloper/kawaiianimes/data/cast/DlnaSeekTracker$Result;", "positionMs", "playing", "", "sampledAt", "Request", "Result", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nDlnaSeekTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DlnaSeekTracker.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DlnaSeekTracker\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,50:1\n1#2:51\n*E\n"})
public final class DlnaSeekTracker {
    private Request pending;

    @JvmField
    private static int $stable;

    /* JADX INFO: compiled from: DlnaSeekTracker.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DlnaSeekTracker$Request.class */
    @StabilityInferred(parameters = 0)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001e\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\r\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\r\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016Ê\u0001\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/cast/DlnaSeekTracker$Request;", "", "targetMs", "", "<init>", "(J)V", "getTargetMs", "()J", "sentAt", "getSentAt", "()Ljava/lang/Long;", "setSentAt", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "completedAt", "getCompletedAt", "setCompletedAt", "observations", "", "getObservations", "()I", "setObservations", "(I)V", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final class Request {
        private final long targetMs;
        private Long sentAt;
        private Long completedAt;
        private int observations;

        @JvmField
        private static int $stable;

        public Request(long targetMs) {
            this.targetMs = targetMs;
        }

        public final long getTargetMs() {
            return this.targetMs;
        }

        public final Long getSentAt() {
            return this.sentAt;
        }

        public final void setSentAt(Long l) {
            this.sentAt = l;
        }

        public final Long getCompletedAt() {
            return this.completedAt;
        }

        public final void setCompletedAt(Long l) {
            this.completedAt = l;
        }

        public final int getObservations() {
            return this.observations;
        }

        public final void setObservations(int i) {
            this.observations = i;
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v4 com.darkdeveloper.kawaiianimes.data.cast.DlnaSeekTracker$Result[], still in use, count: 1, list:
  (r0v4 com.darkdeveloper.kawaiianimes.data.cast.DlnaSeekTracker$Result[]) from 0x0046: INVOKE (r0v4 com.darkdeveloper.kawaiianimes.data.cast.DlnaSeekTracker$Result[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[WRAPPED]
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: DlnaSeekTracker.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/DlnaSeekTracker$Result.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/cast/DlnaSeekTracker$Result;", "", "<init>", "(Ljava/lang/String;I)V", "WAITING", "CONFIRMED", "UNCONFIRMED", "KawaiiAnimesKMP:composeApp"})
    public static final class Result {
        WAITING,
        CONFIRMED,
        UNCONFIRMED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(new Result[]{WAITING, CONFIRMED, UNCONFIRMED});

        public static Result[] values() {
            return (Result[]) $VALUES.clone();
        }

        public static Result valueOf(String value) {
            return (Result) Enum.valueOf(Result.class, value);
        }

        private static EnumEntries<Result> getEntries() {
            return $ENTRIES;
        }

        private static final /* synthetic */ Result[] $values() {
            return new Result[]{WAITING, CONFIRMED, UNCONFIRMED};
        }

        private Result() {
            super($enum$name, $enum$ordinal);
        }

        static {
        }
    }

    public final synchronized Long getTargetMs() {
        Request request = this.pending;
        if (request != null) {
            return Long.valueOf(request.getTargetMs());
        }
        return null;
    }

    public final synchronized Request begin(long targetMs) {
        if (this.pending != null) {
            return null;
        }
        Request it = new Request(targetMs);
        this.pending = it;
        return it;
    }

    public final synchronized void sent(Request request, long now) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (this.pending == request) {
            request.setSentAt(Long.valueOf(now));
        }
    }

    public final synchronized void completed(Request request, long now) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (this.pending == request) {
            request.setCompletedAt(Long.valueOf(now));
        }
    }

    public final synchronized void reset() {
        this.pending = null;
    }

    public final synchronized Result observe(long positionMs, boolean playing, long sampledAt, long now) {
        long jCoerceAtLeast;
        Request request = this.pending;
        if (request == null) {
            return Result.WAITING;
        }
        Long completedAt = request.getCompletedAt();
        if (completedAt == null) {
            return Result.WAITING;
        }
        long completed = completedAt.longValue();
        if (sampledAt <= completed) {
            return Result.WAITING;
        }
        request.setObservations(request.getObservations() + 1);
        if (playing) {
            Long sentAt = request.getSentAt();
            jCoerceAtLeast = RangesKt.coerceAtLeast(now - (sentAt != null ? sentAt.longValue() : completed), 0L);
        } else {
            jCoerceAtLeast = 0;
        }
        long elapsed = jCoerceAtLeast;
        if (positionMs < request.getTargetMs() - 2000 || positionMs > request.getTargetMs() + elapsed + 2000) {
            if (now - completed >= 8000 && request.getObservations() >= 2) {
                this.pending = null;
                return Result.UNCONFIRMED;
            }
            return Result.WAITING;
        }
        this.pending = null;
        return Result.CONFIRMED;
    }
}
