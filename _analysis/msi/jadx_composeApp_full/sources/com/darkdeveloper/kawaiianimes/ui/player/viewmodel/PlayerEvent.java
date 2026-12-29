package com.darkdeveloper.kawaiianimes.ui.player.viewmodel;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlayerUiState.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerEvent.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerEvent;", "", "ShowSnackbar", "AutoNextEpisode", "ShowPointsDialog", "ProceedEpisodeChange", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerEvent$AutoNextEpisode;", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerEvent$ProceedEpisodeChange;", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerEvent$ShowPointsDialog;", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerEvent$ShowSnackbar;", "KawaiiAnimesKMP:composeApp"})
public interface PlayerEvent {

    /* JADX INFO: compiled from: PlayerUiState.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerEvent$ShowSnackbar.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0011"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerEvent$ShowSnackbar;", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerEvent;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class ShowSnackbar implements PlayerEvent {
        private final String message;

        @JvmField
        private static int $stable;

        private String component1() {
            return this.message;
        }

        private static ShowSnackbar copy(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new ShowSnackbar(message);
        }

        public final String toString() {
            return "ShowSnackbar(message=" + this.message + ")";
        }

        public final int hashCode() {
            return this.message.hashCode();
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowSnackbar) && Intrinsics.areEqual(this.message, ((ShowSnackbar) other).message);
        }

        public ShowSnackbar(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
        }

        public final String getMessage() {
            return this.message;
        }

        private static /* synthetic */ ShowSnackbar copy$default$5b01c39a(ShowSnackbar showSnackbar, String str, int i) {
            if ((i & 1) != 0) {
                str = showSnackbar.message;
            }
            String str2 = str;
            Intrinsics.checkNotNullParameter(str2, "message");
            return new ShowSnackbar(str2);
        }
    }

    /* JADX INFO: compiled from: PlayerUiState.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerEvent$AutoNextEpisode.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004Ê\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerEvent$AutoNextEpisode;", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class AutoNextEpisode implements PlayerEvent {
        private static AutoNextEpisode INSTANCE;

        @JvmField
        private static int $stable;

        public final String toString() {
            return "AutoNextEpisode";
        }

        public final int hashCode() {
            return -437840289;
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AutoNextEpisode)) {
                return false;
            }
            return true;
        }

        static {
            new AutoNextEpisode();
        }

        private AutoNextEpisode() {
        }
    }

    /* JADX INFO: compiled from: PlayerUiState.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerEvent$ShowPointsDialog.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bÊ\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0014"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerEvent$ShowPointsDialog;", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerEvent;", "targetEpisode", "", "pointsAvailable", "<init>", "(II)V", "getTargetEpisode", "()I", "getPointsAvailable", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class ShowPointsDialog implements PlayerEvent {
        private final int targetEpisode;
        private final int pointsAvailable;

        @JvmField
        private static int $stable;

        private int component1() {
            return this.targetEpisode;
        }

        private int component2() {
            return this.pointsAvailable;
        }

        private static ShowPointsDialog copy(int targetEpisode, int pointsAvailable) {
            return new ShowPointsDialog(targetEpisode, pointsAvailable);
        }

        public final String toString() {
            return "ShowPointsDialog(targetEpisode=" + this.targetEpisode + ", pointsAvailable=" + this.pointsAvailable + ")";
        }

        public final int hashCode() {
            return (Integer.hashCode(this.targetEpisode) * 31) + Integer.hashCode(this.pointsAvailable);
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowPointsDialog)) {
                return false;
            }
            ShowPointsDialog showPointsDialog = (ShowPointsDialog) other;
            return this.targetEpisode == showPointsDialog.targetEpisode && this.pointsAvailable == showPointsDialog.pointsAvailable;
        }

        public ShowPointsDialog(int targetEpisode, int pointsAvailable) {
            this.targetEpisode = targetEpisode;
            this.pointsAvailable = pointsAvailable;
        }

        public final int getTargetEpisode() {
            return this.targetEpisode;
        }

        public final int getPointsAvailable() {
            return this.pointsAvailable;
        }

        private static /* synthetic */ ShowPointsDialog copy$default$25326a7c(ShowPointsDialog showPointsDialog, int i, int i2, int i3) {
            if ((i3 & 1) != 0) {
                i = showPointsDialog.targetEpisode;
            }
            if ((i3 & 2) != 0) {
                i2 = showPointsDialog.pointsAvailable;
            }
            return new ShowPointsDialog(i, i2);
        }
    }

    /* JADX INFO: compiled from: PlayerUiState.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerEvent$ProceedEpisodeChange.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0011"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerEvent$ProceedEpisodeChange;", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerEvent;", "targetEpisode", "", "<init>", "(I)V", "getTargetEpisode", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class ProceedEpisodeChange implements PlayerEvent {
        private final int targetEpisode;

        @JvmField
        private static int $stable;

        private int component1() {
            return this.targetEpisode;
        }

        private static ProceedEpisodeChange copy(int targetEpisode) {
            return new ProceedEpisodeChange(targetEpisode);
        }

        public final String toString() {
            return "ProceedEpisodeChange(targetEpisode=" + this.targetEpisode + ")";
        }

        public final int hashCode() {
            return Integer.hashCode(this.targetEpisode);
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ProceedEpisodeChange) && this.targetEpisode == ((ProceedEpisodeChange) other).targetEpisode;
        }

        public ProceedEpisodeChange(int targetEpisode) {
            this.targetEpisode = targetEpisode;
        }

        public final int getTargetEpisode() {
            return this.targetEpisode;
        }

        private static /* synthetic */ ProceedEpisodeChange copy$default$ad86ebf(ProceedEpisodeChange proceedEpisodeChange, int i, int i2) {
            if ((i2 & 1) != 0) {
                i = proceedEpisodeChange.targetEpisode;
            }
            return new ProceedEpisodeChange(i);
        }
    }
}
