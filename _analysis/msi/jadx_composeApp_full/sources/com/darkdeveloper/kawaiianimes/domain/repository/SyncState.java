package com.darkdeveloper.kawaiianimes.domain.repository;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SyncRepository.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/repository/SyncState.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000bÊ\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0000¨\u0006\f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncState;", "", "<init>", "()V", "Idle", "Syncing", "Success", "Error", "Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncState$Error;", "Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncState$Idle;", "Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncState$Success;", "Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncState$Syncing;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public abstract class SyncState {

    @JvmField
    private static int $stable;

    public /* synthetic */ SyncState(byte b) {
        this();
    }

    /* JADX INFO: compiled from: SyncRepository.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/repository/SyncState$Idle.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncState$Idle;", "Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class Idle extends SyncState {
        public static final Idle INSTANCE = new Idle();

        @JvmField
        private static int $stable;

        public final String toString() {
            return "Idle";
        }

        public final int hashCode() {
            return -1112075698;
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Idle)) {
                return false;
            }
            return true;
        }

        private Idle() {
            super((byte) 0);
        }
    }

    private SyncState() {
    }

    /* JADX INFO: compiled from: SyncRepository.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/repository/SyncState$Syncing.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0012"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncState$Syncing;", "Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncState;", "step", "Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncStep;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncStep;)V", "getStep", "()Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncStep;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class Syncing extends SyncState {
        private final SyncStep step;

        @JvmField
        private static int $stable;

        private SyncStep component1() {
            return this.step;
        }

        private static Syncing copy(SyncStep step) {
            Intrinsics.checkNotNullParameter(step, "step");
            return new Syncing(step);
        }

        public final String toString() {
            return "Syncing(step=" + this.step + ")";
        }

        public final int hashCode() {
            return this.step.hashCode();
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Syncing) && this.step == ((Syncing) other).step;
        }

        public Syncing() {
            this(null, 1);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Syncing(SyncStep step) {
            super((byte) 0);
            Intrinsics.checkNotNullParameter(step, "step");
            this.step = step;
        }

        private /* synthetic */ Syncing(SyncStep syncStep, int i) {
            this(SyncStep.Connecting);
        }

        public final SyncStep getStep() {
            return this.step;
        }

        private static /* synthetic */ Syncing copy$default$59ea96db(Syncing syncing, SyncStep syncStep, int i) {
            if ((i & 1) != 0) {
                syncStep = syncing.step;
            }
            SyncStep syncStep2 = syncStep;
            Intrinsics.checkNotNullParameter(syncStep2, "step");
            return new Syncing(syncStep2);
        }
    }

    /* JADX INFO: compiled from: SyncRepository.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/repository/SyncState$Success.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncState$Success;", "Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class Success extends SyncState {
        public static final Success INSTANCE = new Success();

        @JvmField
        private static int $stable;

        public final String toString() {
            return "Success";
        }

        public final int hashCode() {
            return -2000837815;
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            return true;
        }

        private Success() {
            super((byte) 0);
        }
    }

    /* JADX INFO: compiled from: SyncRepository.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/repository/SyncState$Error.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0011"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncState$Error;", "Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncState;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class Error extends SyncState {
        private final String message;

        @JvmField
        private static int $stable;

        private String component1() {
            return this.message;
        }

        private static Error copy(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new Error(message);
        }

        public final String toString() {
            return "Error(message=" + this.message + ")";
        }

        public final int hashCode() {
            return this.message.hashCode();
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && Intrinsics.areEqual(this.message, ((Error) other).message);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(String message) {
            super((byte) 0);
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
        }

        private String getMessage() {
            return this.message;
        }

        private static /* synthetic */ Error copy$default$cd8953e(Error error, String str, int i) {
            if ((i & 1) != 0) {
                str = error.message;
            }
            String str2 = str;
            Intrinsics.checkNotNullParameter(str2, "message");
            return new Error(str2);
        }
    }
}
