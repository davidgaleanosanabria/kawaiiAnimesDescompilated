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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t\u00a8\u0006\n\u00c0\u0006\u0003"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone;", "", "Hero", "Toolbar", "Episodes", "Section", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone$Episodes;", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone$Hero;", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone$Section;", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone$Toolbar;", "KawaiiAnimesKMP:composeApp"})
public sealed interface DetailZone {

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u00d6\u0083\u0004J\n\u0010\u000e\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00ca\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0011"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone$Episodes;", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone;", "index", "", "<init>", "(I)V", "getIndex", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Episodes
    implements DetailZone {
        private final int index;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public Episodes(int index) {
            void var1_1;
            this.index = var1_1;
        }

        public final int getIndex() {
            return this.index;
        }

        private int component1() {
            return this.index;
        }

        public static Episodes copy(int index) {
            int n;
            return new Episodes(n);
        }

        private static /* synthetic */ Episodes copy$default$50644efb(Episodes episodes, int n, int n2) {
            if ((n2 & 1) != 0) {
                n = episodes.index;
            }
            return Episodes.copy(n);
        }

        public final String toString() {
            return "Episodes(index=" + this.index + ")";
        }

        public final int hashCode() {
            return Integer.hashCode(this.index);
        }

        public final boolean equals(Object other) {
            Episodes episodes;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Episodes)) {
                return false;
            }
            episodes = episodes;
            return this.index == episodes.index;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u00d6\u0083\u0004J\n\u0010\u000e\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00ca\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0011"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone$Hero;", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone;", "control", "", "<init>", "(I)V", "getControl", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Hero
    implements DetailZone {
        private final int control;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public Hero(int control) {
            void var1_1;
            this.control = var1_1;
        }

        public final int getControl() {
            return this.control;
        }

        private int component1() {
            return this.control;
        }

        public static Hero copy(int control) {
            int n;
            return new Hero(n);
        }

        private static /* synthetic */ Hero copy$default$4d3e063b(Hero hero, int n, int n2) {
            if ((n2 & 1) != 0) {
                n = hero.control;
            }
            return Hero.copy(n);
        }

        public final String toString() {
            return "Hero(control=" + this.control + ")";
        }

        public final int hashCode() {
            return Integer.hashCode(this.control);
        }

        public final boolean equals(Object other) {
            Hero hero;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Hero)) {
                return false;
            }
            hero = hero;
            return this.control == hero.control;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u00d6\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b\u00ca\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0014"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone$Section;", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone;", "row", "", "index", "<init>", "(II)V", "getRow", "()I", "getIndex", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Section
    implements DetailZone {
        private final int row;
        private final int index;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public Section(int row, int index) {
            void var2_2;
            void var1_1;
            this.row = var1_1;
            this.index = var2_2;
        }

        public final int getRow() {
            return this.row;
        }

        public final int getIndex() {
            return this.index;
        }

        private int component1() {
            return this.row;
        }

        private int component2() {
            return this.index;
        }

        /*
         * WARNING - void declaration
         */
        private static Section copy(int row, int index) {
            void var1_1;
            int n;
            return new Section(n, (int)var1_1);
        }

        public static /* synthetic */ Section copy$default$4944d5c4(Section section, int n, int n2, int n3) {
            int n4 = section.row;
            n = n4;
            n = n2;
            int n5 = n4;
            return new Section(n5, n);
        }

        public final String toString() {
            return "Section(row=" + this.row + ", index=" + this.index + ")";
        }

        public final int hashCode() {
            int n = Integer.hashCode(this.row);
            n = n * 31 + Integer.hashCode(this.index);
            return n;
        }

        public final boolean equals(Object other) {
            Section section;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Section)) {
                return false;
            }
            section = section;
            if (this.row != section.row) {
                return false;
            }
            return this.index == section.index;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u00d6\u0083\u0004J\n\u0010\u000e\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00ca\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0011"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone$Toolbar;", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailZone;", "control", "", "<init>", "(I)V", "getControl", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Toolbar
    implements DetailZone {
        private final int control;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public Toolbar(int control) {
            void var1_1;
            this.control = var1_1;
        }

        public final int getControl() {
            return this.control;
        }

        private int component1() {
            return this.control;
        }

        public static Toolbar copy(int control) {
            int n;
            return new Toolbar(n);
        }

        private static /* synthetic */ Toolbar copy$default$36ae661f(Toolbar toolbar, int n, int n2) {
            if ((n2 & 1) != 0) {
                n = toolbar.control;
            }
            return Toolbar.copy(n);
        }

        public final String toString() {
            return "Toolbar(control=" + this.control + ")";
        }

        public final int hashCode() {
            return Integer.hashCode(this.control);
        }

        public final boolean equals(Object other) {
            Toolbar toolbar;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Toolbar)) {
                return false;
            }
            toolbar = toolbar;
            return this.control == toolbar.control;
        }
    }
}

