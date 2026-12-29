/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 */
package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b\u00a8\u0006\f\u00c0\u0006\u0003"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopPlayerDialog;", "", "Server", "Language", "Cast", "Help", "Points", "Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopPlayerDialog$Cast;", "Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopPlayerDialog$Help;", "Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopPlayerDialog$Language;", "Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopPlayerDialog$Points;", "Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopPlayerDialog$Server;", "KawaiiAnimesKMP:composeApp"})
public sealed interface DesktopPlayerDialog {

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\n\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00d6\u0083\u0004J\n\u0010\b\u001a\u00020\tH\u00d6\u0081\u0004J\n\u0010\n\u001a\u00020\u000bH\u00d6\u0081\u0004\u00ca\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopPlayerDialog$Cast;", "Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopPlayerDialog;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Cast
    implements DesktopPlayerDialog {
        public static final Cast INSTANCE = new Cast();
        @JvmField
        private static int $stable;

        private Cast() {
        }

        public final String toString() {
            return "Cast";
        }

        public final int hashCode() {
            return -1794827185;
        }

        /*
         * WARNING - void declaration
         */
        public final boolean equals(Object other) {
            void var1_1;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Cast)) {
                return false;
            }
            Cast cfr_ignored_0 = (Cast)var1_1;
            return true;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\n\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00d6\u0083\u0004J\n\u0010\b\u001a\u00020\tH\u00d6\u0081\u0004J\n\u0010\n\u001a\u00020\u000bH\u00d6\u0081\u0004\u00ca\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopPlayerDialog$Help;", "Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopPlayerDialog;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Help
    implements DesktopPlayerDialog {
        public static final Help INSTANCE = new Help();
        @JvmField
        private static int $stable;

        private Help() {
        }

        public final String toString() {
            return "Help";
        }

        public final int hashCode() {
            return -1794674607;
        }

        /*
         * WARNING - void declaration
         */
        public final boolean equals(Object other) {
            void var1_1;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Help)) {
                return false;
            }
            Help cfr_ignored_0 = (Help)var1_1;
            return true;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\n\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00d6\u0083\u0004J\n\u0010\b\u001a\u00020\tH\u00d6\u0081\u0004J\n\u0010\n\u001a\u00020\u000bH\u00d6\u0081\u0004\u00ca\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopPlayerDialog$Language;", "Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopPlayerDialog;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Language
    implements DesktopPlayerDialog {
        public static final Language INSTANCE = new Language();
        @JvmField
        private static int $stable;

        private Language() {
        }

        public final String toString() {
            return "Language";
        }

        public final int hashCode() {
            return -1219351448;
        }

        /*
         * WARNING - void declaration
         */
        public final boolean equals(Object other) {
            void var1_1;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Language)) {
                return false;
            }
            Language cfr_ignored_0 = (Language)var1_1;
            return true;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u00d6\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b\u00ca\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0014"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopPlayerDialog$Points;", "Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopPlayerDialog;", "targetEpisode", "", "pointsAvailable", "<init>", "(II)V", "getTargetEpisode", "()I", "getPointsAvailable", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Points
    implements DesktopPlayerDialog {
        private final int targetEpisode;
        private final int pointsAvailable;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public Points(int targetEpisode, int pointsAvailable) {
            void var2_2;
            void var1_1;
            this.targetEpisode = var1_1;
            this.pointsAvailable = var2_2;
        }

        public final int getTargetEpisode() {
            return this.targetEpisode;
        }

        public final int getPointsAvailable() {
            return this.pointsAvailable;
        }

        private int component1() {
            return this.targetEpisode;
        }

        private int component2() {
            return this.pointsAvailable;
        }

        /*
         * WARNING - void declaration
         */
        private static Points copy(int targetEpisode, int pointsAvailable) {
            void var1_1;
            int n;
            return new Points(n, (int)var1_1);
        }

        private static /* synthetic */ Points copy$default$43774934(Points points, int n, int n2, int n3) {
            if ((n3 & 1) != 0) {
                n = points.targetEpisode;
            }
            if ((n3 & 2) != 0) {
                n2 = points.pointsAvailable;
            }
            int n4 = n;
            n = n2;
            int n5 = n4;
            return new Points(n5, n);
        }

        public final String toString() {
            return "Points(targetEpisode=" + this.targetEpisode + ", pointsAvailable=" + this.pointsAvailable + ")";
        }

        public final int hashCode() {
            int n = Integer.hashCode(this.targetEpisode);
            n = n * 31 + Integer.hashCode(this.pointsAvailable);
            return n;
        }

        public final boolean equals(Object other) {
            Points points;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Points)) {
                return false;
            }
            points = points;
            if (this.targetEpisode != points.targetEpisode) {
                return false;
            }
            return this.pointsAvailable == points.pointsAvailable;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\n\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00d6\u0083\u0004J\n\u0010\b\u001a\u00020\tH\u00d6\u0081\u0004J\n\u0010\n\u001a\u00020\u000bH\u00d6\u0081\u0004\u00ca\u0001\f\b\r\u0012\b\b\u000e\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopPlayerDialog$Server;", "Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopPlayerDialog;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Server
    implements DesktopPlayerDialog {
        public static final Server INSTANCE = new Server();
        @JvmField
        private static int $stable;

        private Server() {
        }

        public final String toString() {
            return "Server";
        }

        public final int hashCode() {
            return -2085303213;
        }

        /*
         * WARNING - void declaration
         */
        public final boolean equals(Object other) {
            void var1_1;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Server)) {
                return false;
            }
            Server cfr_ignored_0 = (Server)var1_1;
            return true;
        }
    }
}

