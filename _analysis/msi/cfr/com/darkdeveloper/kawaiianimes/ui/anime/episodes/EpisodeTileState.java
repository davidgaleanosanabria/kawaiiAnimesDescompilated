/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 */
package com.darkdeveloper.kawaiianimes.ui.anime.episodes;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u00a2\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J;\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aH\u00d6\u0081\u0004J\n\u0010\u001b\u001a\u00020\u001cH\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\f\u00ca\u0001\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u001d"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/EpisodeTileState;", "", "viewed", "", "resume", "isNew", "progress", "", "selected", "<init>", "(ZZZFZ)V", "getViewed", "()Z", "getResume", "getProgress", "()F", "getSelected", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class EpisodeTileState {
    private final boolean viewed;
    private final boolean resume;
    private final boolean isNew;
    private final float progress;
    private final boolean selected;
    @JvmField
    public static final int $stable;

    /*
     * WARNING - void declaration
     */
    public EpisodeTileState(boolean viewed, boolean resume, boolean isNew, float progress, boolean selected) {
        void var3_3;
        void var2_2;
        void var1_1;
        this.viewed = var1_1;
        this.resume = var2_2;
        this.isNew = var3_3;
        this.progress = progress;
        this.selected = selected;
    }

    private /* synthetic */ EpisodeTileState(boolean bl, boolean bl2, boolean bl3, float f, boolean bl4, int n) {
        this(false, false, false, 0.0f, false);
    }

    public final boolean getViewed() {
        return this.viewed;
    }

    private boolean getResume() {
        return this.resume;
    }

    public final boolean isNew() {
        return this.isNew;
    }

    public final float getProgress() {
        return this.progress;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    private boolean component1() {
        return this.viewed;
    }

    private boolean component2() {
        return this.resume;
    }

    private boolean component3() {
        return this.isNew;
    }

    private float component4() {
        return this.progress;
    }

    private boolean component5() {
        return this.selected;
    }

    /*
     * WARNING - void declaration
     */
    private static EpisodeTileState copy(boolean viewed, boolean resume, boolean isNew, float progress, boolean selected) {
        void var3_3;
        void var2_2;
        void var1_1;
        boolean bl;
        return new EpisodeTileState(bl, (boolean)var1_1, (boolean)var2_2, (float)var3_3, selected);
    }

    private static /* synthetic */ EpisodeTileState copy$default$29b81534(EpisodeTileState episodeTileState, boolean bl, boolean bl2, boolean bl3, float f, boolean bl4, int n) {
        if ((n & 1) != 0) {
            bl = episodeTileState.viewed;
        }
        if ((n & 2) != 0) {
            bl2 = episodeTileState.resume;
        }
        if ((n & 4) != 0) {
            bl3 = episodeTileState.isNew;
        }
        if ((n & 8) != 0) {
            f = episodeTileState.progress;
        }
        if ((n & 0x10) != 0) {
            bl4 = episodeTileState.selected;
        }
        boolean bl5 = bl;
        boolean bl6 = bl2;
        boolean bl7 = bl4;
        float f2 = f;
        bl2 = bl3;
        bl = bl6;
        boolean bl8 = bl5;
        return new EpisodeTileState(bl8, bl, bl2, f2, bl7);
    }

    public final String toString() {
        return "EpisodeTileState(viewed=" + this.viewed + ", resume=" + this.resume + ", isNew=" + this.isNew + ", progress=" + this.progress + ", selected=" + this.selected + ")";
    }

    public final int hashCode() {
        int n = Boolean.hashCode(this.viewed);
        n = n * 31 + Boolean.hashCode(this.resume);
        n = n * 31 + Boolean.hashCode(this.isNew);
        n = n * 31 + Float.hashCode(this.progress);
        n = n * 31 + Boolean.hashCode(this.selected);
        return n;
    }

    public final boolean equals(Object other) {
        EpisodeTileState episodeTileState;
        if (this == other) {
            return true;
        }
        if (!(other instanceof EpisodeTileState)) {
            return false;
        }
        episodeTileState = episodeTileState;
        if (this.viewed != episodeTileState.viewed) {
            return false;
        }
        if (this.resume != episodeTileState.resume) {
            return false;
        }
        if (this.isNew != episodeTileState.isNew) {
            return false;
        }
        if (Float.compare(this.progress, episodeTileState.progress) != 0) {
            return false;
        }
        return this.selected == episodeTileState.selected;
    }

    public EpisodeTileState() {
        this(false, false, false, 0.0f, false, 31);
    }
}

