/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 */
package com.darkdeveloper.kawaiianimes.data.cast;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001:\u0002\u0017\u0018B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0007J\u0016\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0007J\u0006\u0010\u0010\u001a\u00020\fJ&\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u00078F\u00a2\u0006\u0006\u001a\u0004\b\b\u0010\t\u00ca\u0001\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u0019"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/cast/DlnaSeekTracker;", "", "<init>", "()V", "pending", "Lcom/darkdeveloper/kawaiianimes/data/cast/DlnaSeekTracker$Request;", "targetMs", "", "getTargetMs", "()Ljava/lang/Long;", "begin", "sent", "", "request", "now", "completed", "reset", "observe", "Lcom/darkdeveloper/kawaiianimes/data/cast/DlnaSeekTracker$Result;", "positionMs", "playing", "", "sampledAt", "Request", "Result", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nDlnaSeekTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DlnaSeekTracker.kt\ncom/darkdeveloper/kawaiianimes/data/cast/DlnaSeekTracker\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,50:1\n1#2:51\n*E\n"})
public final class DlnaSeekTracker {
    private Request pending;
    @JvmField
    private static int $stable;

    public final synchronized Long getTargetMs() {
        Request request2 = this.pending;
        if (request2 != null) {
            return request2.getTargetMs();
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    public final synchronized Request begin(long targetMs) {
        void var2_3;
        void var1_1;
        Request request2;
        if (this.pending != null) {
            return null;
        }
        Request it = request2 = new Request((long)var1_1);
        this.pending = var2_3;
        return request2;
    }

    /*
     * WARNING - void declaration
     */
    public final synchronized void sent(Request request2, long now) {
        Intrinsics.checkNotNullParameter((Object)request2, (String)"request");
        if (this.pending == request2) {
            void var2_2;
            void var1_1;
            var1_1.setSentAt((long)var2_2);
        }
    }

    /*
     * WARNING - void declaration
     */
    public final synchronized void completed(Request request2, long now) {
        Intrinsics.checkNotNullParameter((Object)request2, (String)"request");
        if (this.pending == request2) {
            void var2_2;
            void var1_1;
            var1_1.setCompletedAt((long)var2_2);
        }
    }

    public final synchronized void reset() {
        this.pending = null;
    }

    /*
     * WARNING - void declaration
     */
    public final synchronized Result observe(long positionMs, boolean playing, long sampledAt, long now) {
        void var1_1;
        long elapsed;
        void var3_2;
        Request request2 = this.pending;
        if (request2 == null) {
            return Result.WAITING;
        }
        Request request3 = request2;
        Long l = request2.getCompletedAt();
        if (l == null) {
            return Result.WAITING;
        }
        long completed = l;
        if (sampledAt <= completed) {
            return Result.WAITING;
        }
        int n = request3.getObservations();
        request3.setObservations(n + 1);
        if (var3_2 != false) {
            Long l2 = request3.getSentAt();
            v3 = RangesKt.coerceAtLeast((long)(now - (l2 != null ? l2 : completed)), (long)0L);
        } else {
            v3 = elapsed = 0L;
        }
        if (positionMs >= request3.getTargetMs() - 2000L && var1_1 <= request3.getTargetMs() + elapsed + 2000L) {
            this.pending = null;
            return Result.CONFIRMED;
        }
        if (now - completed >= 8000L && request3.getObservations() >= 2) {
            this.pending = null;
            return Result.UNCONFIRMED;
        }
        return Result.WAITING;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001e\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010\r\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010\r\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016\u00ca\u0001\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/cast/DlnaSeekTracker$Request;", "", "targetMs", "", "<init>", "(J)V", "getTargetMs", "()J", "sentAt", "getSentAt", "()Ljava/lang/Long;", "setSentAt", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "completedAt", "getCompletedAt", "setCompletedAt", "observations", "", "getObservations", "()I", "setObservations", "(I)V", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=0)
    public static final class Request {
        private final long targetMs;
        private Long sentAt;
        private Long completedAt;
        private int observations;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public Request(long targetMs) {
            void var1_1;
            this.targetMs = var1_1;
        }

        public final long getTargetMs() {
            return this.targetMs;
        }

        public final Long getSentAt() {
            return this.sentAt;
        }

        /*
         * WARNING - void declaration
         */
        public final void setSentAt(Long l) {
            void var1_1;
            this.sentAt = var1_1;
        }

        public final Long getCompletedAt() {
            return this.completedAt;
        }

        /*
         * WARNING - void declaration
         */
        public final void setCompletedAt(Long l) {
            void var1_1;
            this.completedAt = var1_1;
        }

        public final int getObservations() {
            return this.observations;
        }

        /*
         * WARNING - void declaration
         */
        public final void setObservations(int n) {
            void var1_1;
            this.observations = var1_1;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/cast/DlnaSeekTracker$Result;", "", "<init>", "(Ljava/lang/String;I)V", "WAITING", "CONFIRMED", "UNCONFIRMED", "KawaiiAnimesKMP:composeApp"})
    public static final class Result
    extends Enum<Result> {
        public static final /* enum */ Result WAITING = new Result();
        public static final /* enum */ Result CONFIRMED = new Result();
        public static final /* enum */ Result UNCONFIRMED = new Result();
        private static final /* synthetic */ Result[] $VALUES;
        private static final /* synthetic */ EnumEntries $ENTRIES;

        /*
         * WARNING - void declaration
         */
        private Result() {
            void var2_2;
            void var1_1;
        }

        public static Result[] values() {
            return (Result[])$VALUES.clone();
        }

        public static Result valueOf(String value) {
            String string2;
            return Enum.valueOf(Result.class, string2);
        }

        private static EnumEntries<Result> getEntries() {
            return $ENTRIES;
        }

        private static final /* synthetic */ Result[] $values() {
            Result[] resultArray = new Result[3];
            Result[] resultArray2 = resultArray;
            resultArray[0] = WAITING;
            resultArray2[1] = CONFIRMED;
            resultArray2[2] = UNCONFIRMED;
            return resultArray2;
        }

        static {
            Result[] resultArray = new Result[3];
            Result[] resultArray2 = resultArray;
            resultArray[0] = WAITING;
            resultArray2[1] = CONFIRMED;
            resultArray2[2] = UNCONFIRMED;
            $VALUES = resultArray2;
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])resultArray2);
        }
    }
}

