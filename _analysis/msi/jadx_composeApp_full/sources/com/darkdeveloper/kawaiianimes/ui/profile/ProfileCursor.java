package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

/* JADX INFO: compiled from: ProfileLogic.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileCursor.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bÊ\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0014"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileCursor;", "", "row", "", "col", "<init>", "(II)V", "getRow", "()I", "getCol", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class ProfileCursor {
    private final int row;
    private final int col;

    @JvmField
    private static int $stable;
    private static int ROW_ACTIONS = 0;
    private static int ROW_LISTS = 1;
    private static int FIRST_SHELF_ROW = 2;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final ProfileCursor Start = new ProfileCursor(0, 0);

    private int component1() {
        return this.row;
    }

    private int component2() {
        return this.col;
    }

    private static ProfileCursor copy(int row, int col) {
        return new ProfileCursor(row, col);
    }

    public final String toString() {
        return "ProfileCursor(row=" + this.row + ", col=" + this.col + ")";
    }

    public final int hashCode() {
        return (Integer.hashCode(this.row) * 31) + Integer.hashCode(this.col);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileCursor)) {
            return false;
        }
        ProfileCursor profileCursor = (ProfileCursor) other;
        return this.row == profileCursor.row && this.col == profileCursor.col;
    }

    /* JADX INFO: compiled from: ProfileLogic.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileCursor$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileCursor$Companion;", "", "<init>", "()V", "Start", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileCursor;", "getStart", "()Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileCursor;", "ROW_ACTIONS", "", "ROW_LISTS", "FIRST_SHELF_ROW", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public static ProfileCursor getStart() {
            return ProfileCursor.Start;
        }
    }

    public ProfileCursor(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public final int getRow() {
        return this.row;
    }

    public final int getCol() {
        return this.col;
    }

    public static /* synthetic */ ProfileCursor copy$default$1cc07dc(ProfileCursor profileCursor, int i, int i2, int i3) {
        return new ProfileCursor(profileCursor.row, i2);
    }
}
