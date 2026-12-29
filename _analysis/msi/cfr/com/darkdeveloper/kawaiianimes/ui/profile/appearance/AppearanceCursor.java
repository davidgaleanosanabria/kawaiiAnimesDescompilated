/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.profile.appearance;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceZone;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0005H\u00d6\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f\u00ca\u0001\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0019"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceCursor;", "", "zone", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceZone;", "row", "", "col", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceZone;II)V", "getZone", "()Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceZone;", "getRow", "()I", "getCol", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class AppearanceCursor {
    public static final Companion Companion = new Companion(0);
    private final AppearanceZone zone;
    private final int row;
    private final int col;
    @JvmField
    public static final int $stable;

    /*
     * WARNING - void declaration
     */
    public AppearanceCursor(AppearanceZone zone, int row, int col) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)((Object)zone), (String)"zone");
        this.zone = var1_1;
        this.row = var2_2;
        this.col = var3_3;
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

    private AppearanceZone component1() {
        return this.zone;
    }

    private int component2() {
        return this.row;
    }

    private int component3() {
        return this.col;
    }

    /*
     * WARNING - void declaration
     */
    private static AppearanceCursor copy(AppearanceZone zone, int row, int col) {
        void var2_2;
        void var1_1;
        AppearanceZone appearanceZone;
        Intrinsics.checkNotNullParameter((Object)((Object)zone), (String)"zone");
        return new AppearanceCursor(appearanceZone, (int)var1_1, (int)var2_2);
    }

    public static /* synthetic */ AppearanceCursor copy$default$46ec6d9a(AppearanceCursor object, AppearanceZone appearanceZone, int n, int n2, int n3) {
        appearanceZone = object.zone;
        int n4 = n = object.row;
        n = n2;
        int n5 = n4;
        object = appearanceZone;
        Intrinsics.checkNotNullParameter((Object)object, (String)"zone");
        return new AppearanceCursor((AppearanceZone)((Object)object), n5, n);
    }

    public final String toString() {
        return "AppearanceCursor(zone=" + this.zone + ", row=" + this.row + ", col=" + this.col + ")";
    }

    public final int hashCode() {
        int n = this.zone.hashCode();
        n = n * 31 + Integer.hashCode(this.row);
        n = n * 31 + Integer.hashCode(this.col);
        return n;
    }

    public final boolean equals(Object other) {
        AppearanceCursor appearanceCursor;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppearanceCursor)) {
            return false;
        }
        appearanceCursor = appearanceCursor;
        if (this.zone != appearanceCursor.zone) {
            return false;
        }
        if (this.row != appearanceCursor.row) {
            return false;
        }
        return this.col == appearanceCursor.col;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007\u00a8\u0006\b"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceCursor$Companion;", "", "<init>", "()V", "frame", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceCursor;", "index", "", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public static AppearanceCursor frame(int index) {
            int n;
            return new AppearanceCursor(AppearanceZone.Frames, 0, n);
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

