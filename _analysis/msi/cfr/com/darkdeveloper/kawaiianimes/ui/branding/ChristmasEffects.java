/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.Immutable
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 */
package com.darkdeveloper.kawaiianimes.ui.branding;

import androidx.compose.runtime.Immutable;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\b\u0087\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013H\u00d6\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t\u00ca\u0001\u0002\b\u0018\u00a8\u0006\u0017"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/branding/ChristmasEffects;", "", "decorations", "", "animatedSnow", "showBibleVerses", "<init>", "(ZZZ)V", "getDecorations", "()Z", "getAnimatedSnow", "getShowBibleVerses", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/Immutable;"})
@Immutable
public final class ChristmasEffects {
    public static final Companion Companion = new Companion(0);
    private final boolean decorations;
    private final boolean animatedSnow;
    private final boolean showBibleVerses;
    @JvmField
    private static int $stable;
    private static final ChristmasEffects Off;

    /*
     * WARNING - void declaration
     */
    public ChristmasEffects(boolean decorations, boolean animatedSnow, boolean showBibleVerses) {
        void var3_3;
        void var2_2;
        void var1_1;
        this.decorations = var1_1;
        this.animatedSnow = var2_2;
        this.showBibleVerses = var3_3;
    }

    private /* synthetic */ ChristmasEffects(boolean bl, boolean bl2, boolean bl3, int n) {
        this(false, false, false);
    }

    public final boolean getDecorations() {
        return this.decorations;
    }

    public final boolean getAnimatedSnow() {
        return this.animatedSnow;
    }

    public final boolean getShowBibleVerses() {
        return this.showBibleVerses;
    }

    private boolean component1() {
        return this.decorations;
    }

    private boolean component2() {
        return this.animatedSnow;
    }

    private boolean component3() {
        return this.showBibleVerses;
    }

    /*
     * WARNING - void declaration
     */
    private static ChristmasEffects copy(boolean decorations, boolean animatedSnow, boolean showBibleVerses) {
        void var2_2;
        void var1_1;
        boolean bl;
        return new ChristmasEffects(bl, (boolean)var1_1, (boolean)var2_2);
    }

    private static /* synthetic */ ChristmasEffects copy$default$2f82b5a8(ChristmasEffects christmasEffects, boolean bl, boolean bl2, boolean bl3, int n) {
        if ((n & 1) != 0) {
            bl = christmasEffects.decorations;
        }
        if ((n & 2) != 0) {
            bl2 = christmasEffects.animatedSnow;
        }
        if ((n & 4) != 0) {
            bl3 = christmasEffects.showBibleVerses;
        }
        boolean bl4 = bl;
        boolean bl5 = bl2;
        bl2 = bl3;
        bl = bl5;
        boolean bl6 = bl4;
        return new ChristmasEffects(bl6, bl, bl2);
    }

    public final String toString() {
        return "ChristmasEffects(decorations=" + this.decorations + ", animatedSnow=" + this.animatedSnow + ", showBibleVerses=" + this.showBibleVerses + ")";
    }

    public final int hashCode() {
        int n = Boolean.hashCode(this.decorations);
        n = n * 31 + Boolean.hashCode(this.animatedSnow);
        n = n * 31 + Boolean.hashCode(this.showBibleVerses);
        return n;
    }

    public final boolean equals(Object other) {
        ChristmasEffects christmasEffects;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChristmasEffects)) {
            return false;
        }
        christmasEffects = christmasEffects;
        if (this.decorations != christmasEffects.decorations) {
            return false;
        }
        if (this.animatedSnow != christmasEffects.animatedSnow) {
            return false;
        }
        return this.showBibleVerses == christmasEffects.showBibleVerses;
    }

    public ChristmasEffects() {
        this(false, false, false, 7);
    }

    static {
        Off = new ChristmasEffects(false, false, false, 7);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/branding/ChristmasEffects$Companion;", "", "<init>", "()V", "Off", "Lcom/darkdeveloper/kawaiianimes/ui/branding/ChristmasEffects;", "getOff", "()Lcom/darkdeveloper/kawaiianimes/ui/branding/ChristmasEffects;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public static ChristmasEffects getOff() {
            return Off;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

