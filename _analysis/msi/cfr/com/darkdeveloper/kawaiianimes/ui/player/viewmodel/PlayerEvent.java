/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.player.viewmodel;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t\u00a8\u0006\n\u00c0\u0006\u0003"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerEvent;", "", "ShowSnackbar", "AutoNextEpisode", "ShowPointsDialog", "ProceedEpisodeChange", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerEvent$AutoNextEpisode;", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerEvent$ProceedEpisodeChange;", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerEvent$ShowPointsDialog;", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerEvent$ShowSnackbar;", "KawaiiAnimesKMP:composeApp"})
public sealed interface PlayerEvent {

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\n\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00d6\u0083\u0004J\n\u0010\b\u001a\u00020\tH\u00d6\u0081\u0004J\n\u0010\n\u001a\u00020\u000bH\u00d6\u0081\u0004\u00ca\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerEvent$AutoNextEpisode;", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class AutoNextEpisode
    implements PlayerEvent {
        private static AutoNextEpisode INSTANCE;
        @JvmField
        private static int $stable;

        private AutoNextEpisode() {
        }

        public final String toString() {
            return "AutoNextEpisode";
        }

        public final int hashCode() {
            return -437840289;
        }

        /*
         * WARNING - void declaration
         */
        public final boolean equals(Object other) {
            void var1_1;
            if (this == other) {
                return true;
            }
            if (!(other instanceof AutoNextEpisode)) {
                return false;
            }
            AutoNextEpisode cfr_ignored_0 = (AutoNextEpisode)var1_1;
            return true;
        }

        static {
            new AutoNextEpisode();
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u00d6\u0083\u0004J\n\u0010\u000e\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00ca\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0011"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerEvent$ProceedEpisodeChange;", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerEvent;", "targetEpisode", "", "<init>", "(I)V", "getTargetEpisode", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class ProceedEpisodeChange
    implements PlayerEvent {
        private final int targetEpisode;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public ProceedEpisodeChange(int targetEpisode) {
            void var1_1;
            this.targetEpisode = var1_1;
        }

        public final int getTargetEpisode() {
            return this.targetEpisode;
        }

        private int component1() {
            return this.targetEpisode;
        }

        private static ProceedEpisodeChange copy(int targetEpisode) {
            int n;
            return new ProceedEpisodeChange(n);
        }

        private static /* synthetic */ ProceedEpisodeChange copy$default$ad86ebf(ProceedEpisodeChange proceedEpisodeChange, int n, int n2) {
            if ((n2 & 1) != 0) {
                n = proceedEpisodeChange.targetEpisode;
            }
            int n3 = n;
            return new ProceedEpisodeChange(n3);
        }

        public final String toString() {
            return "ProceedEpisodeChange(targetEpisode=" + this.targetEpisode + ")";
        }

        public final int hashCode() {
            return Integer.hashCode(this.targetEpisode);
        }

        public final boolean equals(Object other) {
            ProceedEpisodeChange proceedEpisodeChange;
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProceedEpisodeChange)) {
                return false;
            }
            proceedEpisodeChange = proceedEpisodeChange;
            return this.targetEpisode == proceedEpisodeChange.targetEpisode;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u00d6\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b\u00ca\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0014"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerEvent$ShowPointsDialog;", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerEvent;", "targetEpisode", "", "pointsAvailable", "<init>", "(II)V", "getTargetEpisode", "()I", "getPointsAvailable", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class ShowPointsDialog
    implements PlayerEvent {
        private final int targetEpisode;
        private final int pointsAvailable;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public ShowPointsDialog(int targetEpisode, int pointsAvailable) {
            void var2_2;
            void var1_1;
            this.targetEpisode = var1_1;
            this.pointsAvailable = var2_2;
        }

        public final int getTargetEpisode() {
            return this.targetEpisode;
        }

        public final int getPointsAvailable() {
            return this.pointsAvailable;
        }

        private int component1() {
            return this.targetEpisode;
        }

        private int component2() {
            return this.pointsAvailable;
        }

        /*
         * WARNING - void declaration
         */
        private static ShowPointsDialog copy(int targetEpisode, int pointsAvailable) {
            void var1_1;
            int n;
            return new ShowPointsDialog(n, (int)var1_1);
        }

        private static /* synthetic */ ShowPointsDialog copy$default$25326a7c(ShowPointsDialog showPointsDialog, int n, int n2, int n3) {
            if ((n3 & 1) != 0) {
                n = showPointsDialog.targetEpisode;
            }
            if ((n3 & 2) != 0) {
                n2 = showPointsDialog.pointsAvailable;
            }
            int n4 = n;
            n = n2;
            int n5 = n4;
            return new ShowPointsDialog(n5, n);
        }

        public final String toString() {
            return "ShowPointsDialog(targetEpisode=" + this.targetEpisode + ", pointsAvailable=" + this.pointsAvailable + ")";
        }

        public final int hashCode() {
            int n = Integer.hashCode(this.targetEpisode);
            n = n * 31 + Integer.hashCode(this.pointsAvailable);
            return n;
        }

        public final boolean equals(Object other) {
            ShowPointsDialog showPointsDialog;
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowPointsDialog)) {
                return false;
            }
            showPointsDialog = showPointsDialog;
            if (this.targetEpisode != showPointsDialog.targetEpisode) {
                return false;
            }
            return this.pointsAvailable == showPointsDialog.pointsAvailable;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u00d6\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fH\u00d6\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00ca\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0011"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerEvent$ShowSnackbar;", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerEvent;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class ShowSnackbar
    implements PlayerEvent {
        private final String message;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public ShowSnackbar(String message) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)message, (String)"message");
            this.message = var1_1;
        }

        public final String getMessage() {
            return this.message;
        }

        private String component1() {
            return this.message;
        }

        private static ShowSnackbar copy(String message) {
            String string2;
            Intrinsics.checkNotNullParameter((Object)message, (String)"message");
            return new ShowSnackbar(string2);
        }

        private static /* synthetic */ ShowSnackbar copy$default$5b01c39a(ShowSnackbar object, String string2, int n) {
            if ((n & 1) != 0) {
                string2 = ((ShowSnackbar)object).message;
            }
            object = string2;
            Intrinsics.checkNotNullParameter((Object)object, (String)"message");
            return new ShowSnackbar((String)object);
        }

        public final String toString() {
            return "ShowSnackbar(message=" + this.message + ")";
        }

        public final int hashCode() {
            return this.message.hashCode();
        }

        public final boolean equals(Object other) {
            ShowSnackbar showSnackbar;
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowSnackbar)) {
                return false;
            }
            showSnackbar = showSnackbar;
            return Intrinsics.areEqual((Object)this.message, (Object)showSnackbar.message);
        }
    }
}

