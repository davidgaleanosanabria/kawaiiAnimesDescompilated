/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 */
package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b\u00ca\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0014"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileCursor;", "", "row", "", "col", "<init>", "(II)V", "getRow", "()I", "getCol", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class ProfileCursor {
    public static final Companion Companion = new Companion(0);
    private final int row;
    private final int col;
    @JvmField
    private static int $stable;
    private static final ProfileCursor Start;
    private static int ROW_ACTIONS = 0;
    private static int ROW_LISTS = 1;
    private static int FIRST_SHELF_ROW = 2;

    /*
     * WARNING - void declaration
     */
    public ProfileCursor(int row, int col) {
        void var2_2;
        void var1_1;
        this.row = var1_1;
        this.col = var2_2;
    }

    public final int getRow() {
        return this.row;
    }

    public final int getCol() {
        return this.col;
    }

    private int component1() {
        return this.row;
    }

    private int component2() {
        return this.col;
    }

    /*
     * WARNING - void declaration
     */
    private static ProfileCursor copy(int row, int col) {
        void var1_1;
        int n;
        return new ProfileCursor(n, (int)var1_1);
    }

    public static /* synthetic */ ProfileCursor copy$default$1cc07dc(ProfileCursor profileCursor, int n, int n2, int n3) {
        int n4 = profileCursor.row;
        n = n4;
        n = n2;
        int n5 = n4;
        return new ProfileCursor(n5, n);
    }

    public final String toString() {
        return "ProfileCursor(row=" + this.row + ", col=" + this.col + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.row);
        n = n * 31 + Integer.hashCode(this.col);
        return n;
    }

    public final boolean equals(Object other) {
        ProfileCursor profileCursor;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileCursor)) {
            return false;
        }
        profileCursor = profileCursor;
        if (this.row != profileCursor.row) {
            return false;
        }
        return this.col == profileCursor.col;
    }

    static {
        Start = new ProfileCursor(0, 0);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileCursor$Companion;", "", "<init>", "()V", "Start", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileCursor;", "getStart", "()Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileCursor;", "ROW_ACTIONS", "", "ROW_LISTS", "FIRST_SHELF_ROW", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public static ProfileCursor getStart() {
            return Start;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

