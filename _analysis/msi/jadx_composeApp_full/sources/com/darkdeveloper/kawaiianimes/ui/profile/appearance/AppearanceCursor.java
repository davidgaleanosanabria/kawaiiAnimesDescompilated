package com.darkdeveloper.kawaiianimes.ui.profile.appearance;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppearanceEditorState.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceCursor.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fÊ\u0001\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0019"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceCursor;", "", "zone", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceZone;", "row", "", "col", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceZone;II)V", "getZone", "()Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceZone;", "getRow", "()I", "getCol", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class AppearanceCursor {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private final AppearanceZone zone;
    private final int row;
    private final int col;

    @JvmField
    public static final int $stable = 0;

    private AppearanceZone component1() {
        return this.zone;
    }

    private int component2() {
        return this.row;
    }

    private int component3() {
        return this.col;
    }

    private static AppearanceCursor copy(AppearanceZone zone, int row, int col) {
        Intrinsics.checkNotNullParameter(zone, "zone");
        return new AppearanceCursor(zone, row, col);
    }

    public final String toString() {
        return "AppearanceCursor(zone=" + this.zone + ", row=" + this.row + ", col=" + this.col + ")";
    }

    public final int hashCode() {
        return (((this.zone.hashCode() * 31) + Integer.hashCode(this.row)) * 31) + Integer.hashCode(this.col);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppearanceCursor)) {
            return false;
        }
        AppearanceCursor appearanceCursor = (AppearanceCursor) other;
        return this.zone == appearanceCursor.zone && this.row == appearanceCursor.row && this.col == appearanceCursor.col;
    }

    /* JADX INFO: compiled from: AppearanceEditorState.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceCursor$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceCursor$Companion;", "", "<init>", "()V", "frame", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceCursor;", "index", "", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public static AppearanceCursor frame(int index) {
            return new AppearanceCursor(AppearanceZone.Frames, 0, index);
        }
    }

    public AppearanceCursor(AppearanceZone zone, int row, int col) {
        Intrinsics.checkNotNullParameter(zone, "zone");
        this.zone = zone;
        this.row = row;
        this.col = col;
    }

    public final AppearanceZone getZone() {
        return this.zone;
    }

    public final int getRow() {
        return this.row;
    }

    public final int getCol() {
        return this.col;
    }

    public static /* synthetic */ AppearanceCursor copy$default$46ec6d9a(AppearanceCursor appearanceCursor, AppearanceZone appearanceZone, int i, int i2, int i3) {
        AppearanceZone appearanceZone2 = appearanceCursor.zone;
        int i4 = appearanceCursor.row;
        Intrinsics.checkNotNullParameter(appearanceZone2, "zone");
        return new AppearanceCursor(appearanceZone2, i4, i2);
    }
}
