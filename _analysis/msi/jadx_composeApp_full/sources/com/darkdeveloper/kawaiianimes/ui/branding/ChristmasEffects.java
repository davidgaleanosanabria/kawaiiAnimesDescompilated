package com.darkdeveloper.kawaiianimes.ui.branding;

import androidx.compose.runtime.Immutable;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

/* JADX INFO: compiled from: ChristmasEffects.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/branding/ChristmasEffects.class */
@Immutable
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\b\u0087\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tÊ\u0001\u0002\b\u0018¨\u0006\u0017"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/branding/ChristmasEffects;", "", "decorations", "", "animatedSnow", "showBibleVerses", "<init>", "(ZZZ)V", "getDecorations", "()Z", "getAnimatedSnow", "getShowBibleVerses", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/Immutable;"})
public final /* data */ class ChristmasEffects {
    private final boolean decorations;
    private final boolean animatedSnow;
    private final boolean showBibleVerses;

    @JvmField
    private static int $stable;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final ChristmasEffects Off = new ChristmasEffects(false, false, false, 7);

    private boolean component1() {
        return this.decorations;
    }

    private boolean component2() {
        return this.animatedSnow;
    }

    private boolean component3() {
        return this.showBibleVerses;
    }

    private static ChristmasEffects copy(boolean decorations, boolean animatedSnow, boolean showBibleVerses) {
        return new ChristmasEffects(decorations, animatedSnow, showBibleVerses);
    }

    public final String toString() {
        return "ChristmasEffects(decorations=" + this.decorations + ", animatedSnow=" + this.animatedSnow + ", showBibleVerses=" + this.showBibleVerses + ")";
    }

    public final int hashCode() {
        return (((Boolean.hashCode(this.decorations) * 31) + Boolean.hashCode(this.animatedSnow)) * 31) + Boolean.hashCode(this.showBibleVerses);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChristmasEffects)) {
            return false;
        }
        ChristmasEffects christmasEffects = (ChristmasEffects) other;
        return this.decorations == christmasEffects.decorations && this.animatedSnow == christmasEffects.animatedSnow && this.showBibleVerses == christmasEffects.showBibleVerses;
    }

    public ChristmasEffects() {
        this(false, false, false, 7);
    }

    public ChristmasEffects(boolean decorations, boolean animatedSnow, boolean showBibleVerses) {
        this.decorations = decorations;
        this.animatedSnow = animatedSnow;
        this.showBibleVerses = showBibleVerses;
    }

    private /* synthetic */ ChristmasEffects(boolean z, boolean z2, boolean z3, int i) {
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

    /* JADX INFO: compiled from: ChristmasEffects.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/branding/ChristmasEffects$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/branding/ChristmasEffects$Companion;", "", "<init>", "()V", "Off", "Lcom/darkdeveloper/kawaiianimes/ui/branding/ChristmasEffects;", "getOff", "()Lcom/darkdeveloper/kawaiianimes/ui/branding/ChristmasEffects;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public static ChristmasEffects getOff() {
            return ChristmasEffects.Off;
        }
    }

    private static /* synthetic */ ChristmasEffects copy$default$2f82b5a8(ChristmasEffects christmasEffects, boolean z, boolean z2, boolean z3, int i) {
        if ((i & 1) != 0) {
            z = christmasEffects.decorations;
        }
        if ((i & 2) != 0) {
            z2 = christmasEffects.animatedSnow;
        }
        if ((i & 4) != 0) {
            z3 = christmasEffects.showBibleVerses;
        }
        return new ChristmasEffects(z, z2, z3);
    }
}
