/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.domain.repository;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.repository.SyncStep;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004\u00a2\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b\u00ca\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncState;", "", "<init>", "()V", "Idle", "Syncing", "Success", "Error", "Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncState$Error;", "Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncState$Idle;", "Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncState$Success;", "Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncState$Syncing;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public abstract sealed class SyncState {
    @JvmField
    private static int $stable;

    private SyncState() {
    }

    public /* synthetic */ SyncState(byte by) {
        this();
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u00d6\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fH\u00d6\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00ca\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0011"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncState$Error;", "Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncState;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Error
    extends SyncState {
        private final String message;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public Error(String message) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)message, (String)"message");
            super((byte)0);
            this.message = var1_1;
        }

        private String getMessage() {
            return this.message;
        }

        private String component1() {
            return this.message;
        }

        private static Error copy(String message) {
            String string2;
            Intrinsics.checkNotNullParameter((Object)message, (String)"message");
            return new Error(string2);
        }

        private static /* synthetic */ Error copy$default$cd8953e(Error object, String string2, int n) {
            if ((n & 1) != 0) {
                string2 = ((Error)object).message;
            }
            object = string2;
            Intrinsics.checkNotNullParameter((Object)object, (String)"message");
            return new Error((String)object);
        }

        public final String toString() {
            return "Error(message=" + this.message + ")";
        }

        public final int hashCode() {
            return this.message.hashCode();
        }

        public final boolean equals(Object other) {
            Error error;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            error = error;
            return Intrinsics.areEqual((Object)this.message, (Object)error.message);
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\n\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00d6\u0083\u0004J\n\u0010\b\u001a\u00020\tH\u00d6\u0081\u0004J\n\u0010\n\u001a\u00020\u000bH\u00d6\u0081\u0004\u00ca\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncState$Idle;", "Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Idle
    extends SyncState {
        public static final Idle INSTANCE = new Idle();
        @JvmField
        private static int $stable;

        private Idle() {
            super((byte)0);
        }

        public final String toString() {
            return "Idle";
        }

        public final int hashCode() {
            return -1112075698;
        }

        /*
         * WARNING - void declaration
         */
        public final boolean equals(Object other) {
            void var1_1;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Idle)) {
                return false;
            }
            Idle cfr_ignored_0 = (Idle)var1_1;
            return true;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\n\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00d6\u0083\u0004J\n\u0010\b\u001a\u00020\tH\u00d6\u0081\u0004J\n\u0010\n\u001a\u00020\u000bH\u00d6\u0081\u0004\u00ca\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncState$Success;", "Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Success
    extends SyncState {
        public static final Success INSTANCE = new Success();
        @JvmField
        private static int $stable;

        private Success() {
            super((byte)0);
        }

        public final String toString() {
            return "Success";
        }

        public final int hashCode() {
            return -2000837815;
        }

        /*
         * WARNING - void declaration
         */
        public final boolean equals(Object other) {
            void var1_1;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success cfr_ignored_0 = (Success)var1_1;
            return true;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u00d6\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fH\u00d6\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00ca\u0001\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0012"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncState$Syncing;", "Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncState;", "step", "Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncStep;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncStep;)V", "getStep", "()Lcom/darkdeveloper/kawaiianimes/domain/repository/SyncStep;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Syncing
    extends SyncState {
        private final SyncStep step;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public Syncing(SyncStep step) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)((Object)step), (String)"step");
            super((byte)0);
            this.step = var1_1;
        }

        private /* synthetic */ Syncing(SyncStep syncStep, int n) {
            syncStep = SyncStep.Connecting;
            this(syncStep);
        }

        public final SyncStep getStep() {
            return this.step;
        }

        private SyncStep component1() {
            return this.step;
        }

        private static Syncing copy(SyncStep step) {
            SyncStep syncStep;
            Intrinsics.checkNotNullParameter((Object)((Object)step), (String)"step");
            return new Syncing(syncStep);
        }

        private static /* synthetic */ Syncing copy$default$59ea96db(Syncing object, SyncStep syncStep, int n) {
            if ((n & 1) != 0) {
                syncStep = object.step;
            }
            object = syncStep;
            Intrinsics.checkNotNullParameter((Object)object, (String)"step");
            return new Syncing((SyncStep)((Object)object));
        }

        public final String toString() {
            return "Syncing(step=" + this.step + ")";
        }

        public final int hashCode() {
            return this.step.hashCode();
        }

        public final boolean equals(Object other) {
            Syncing syncing;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Syncing)) {
                return false;
            }
            syncing = syncing;
            return this.step == syncing.step;
        }

        public Syncing() {
            this(null, 1);
        }
    }
}

