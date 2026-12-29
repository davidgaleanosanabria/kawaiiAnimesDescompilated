package com.darkdeveloper.kawaiianimes.ui.anime.episodes;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

/* JADX INFO: compiled from: DetailNavigation.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone;", "", "Hero", "Toolbar", "Episodes", "Section", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone$Episodes;", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone$Hero;", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone$Section;", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone$Toolbar;", "KawaiiAnimesKMP:composeApp"})
public interface DetailZone {

    /* JADX INFO: compiled from: DetailNavigation.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone$Hero.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0011"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone$Hero;", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone;", "control", "", "<init>", "(I)V", "getControl", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class Hero implements DetailZone {
        private final int control;

        @JvmField
        private static int $stable;

        private int component1() {
            return this.control;
        }

        public static Hero copy(int control) {
            return new Hero(control);
        }

        private static /* synthetic */ Hero copy$default$4d3e063b(Hero hero, int i, int i2) {
            if ((i2 & 1) != 0) {
                i = hero.control;
            }
            return copy(i);
        }

        public final String toString() {
            return "Hero(control=" + this.control + ")";
        }

        public final int hashCode() {
            return Integer.hashCode(this.control);
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Hero) && this.control == ((Hero) other).control;
        }

        public Hero(int control) {
            this.control = control;
        }

        public final int getControl() {
            return this.control;
        }
    }

    /* JADX INFO: compiled from: DetailNavigation.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone$Toolbar.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0011"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone$Toolbar;", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone;", "control", "", "<init>", "(I)V", "getControl", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class Toolbar implements DetailZone {
        private final int control;

        @JvmField
        private static int $stable;

        private int component1() {
            return this.control;
        }

        public static Toolbar copy(int control) {
            return new Toolbar(control);
        }

        private static /* synthetic */ Toolbar copy$default$36ae661f(Toolbar toolbar, int i, int i2) {
            if ((i2 & 1) != 0) {
                i = toolbar.control;
            }
            return copy(i);
        }

        public final String toString() {
            return "Toolbar(control=" + this.control + ")";
        }

        public final int hashCode() {
            return Integer.hashCode(this.control);
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Toolbar) && this.control == ((Toolbar) other).control;
        }

        public Toolbar(int control) {
            this.control = control;
        }

        public final int getControl() {
            return this.control;
        }
    }

    /* JADX INFO: compiled from: DetailNavigation.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone$Episodes.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0011"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone$Episodes;", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone;", "index", "", "<init>", "(I)V", "getIndex", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class Episodes implements DetailZone {
        private final int index;

        @JvmField
        private static int $stable;

        private int component1() {
            return this.index;
        }

        public static Episodes copy(int index) {
            return new Episodes(index);
        }

        private static /* synthetic */ Episodes copy$default$50644efb(Episodes episodes, int i, int i2) {
            if ((i2 & 1) != 0) {
                i = episodes.index;
            }
            return copy(i);
        }

        public final String toString() {
            return "Episodes(index=" + this.index + ")";
        }

        public final int hashCode() {
            return Integer.hashCode(this.index);
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Episodes) && this.index == ((Episodes) other).index;
        }

        public Episodes(int index) {
            this.index = index;
        }

        public final int getIndex() {
            return this.index;
        }
    }

    /* JADX INFO: compiled from: DetailNavigation.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone$Section.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bÊ\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0014"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone$Section;", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone;", "row", "", "index", "<init>", "(II)V", "getRow", "()I", "getIndex", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class Section implements DetailZone {
        private final int row;
        private final int index;

        @JvmField
        private static int $stable;

        private int component1() {
            return this.row;
        }

        private int component2() {
            return this.index;
        }

        private static Section copy(int row, int index) {
            return new Section(row, index);
        }

        public final String toString() {
            return "Section(row=" + this.row + ", index=" + this.index + ")";
        }

        public final int hashCode() {
            return (Integer.hashCode(this.row) * 31) + Integer.hashCode(this.index);
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Section)) {
                return false;
            }
            Section section = (Section) other;
            return this.row == section.row && this.index == section.index;
        }

        public Section(int row, int index) {
            this.row = row;
            this.index = index;
        }

        public final int getRow() {
            return this.row;
        }

        public final int getIndex() {
            return this.index;
        }

        public static /* synthetic */ Section copy$default$4944d5c4(Section section, int i, int i2, int i3) {
            return new Section(section.row, i2);
        }
    }
}
